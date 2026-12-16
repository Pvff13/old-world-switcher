package com.oldworldswitcher;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.runelite.http.api.worlds.World;
import net.runelite.http.api.worlds.WorldType;

/** Decides which worlds the Hide worlds settings leave out of the list. */
class WorldFilter
{
	// a world number, or a range such as 301-310
	private static final Pattern RANGE = Pattern.compile("(\\d{1,5})(?:\\s*-\\s*(\\d{1,5}))?");

	private final OldWorldSwitcherConfig config;
	private final List<int[]> ranges;

	WorldFilter(OldWorldSwitcherConfig config)
	{
		this.config = config;
		this.ranges = parse(config.hiddenWorlds());
	}

	List<World> visible(List<World> worlds)
	{
		List<World> out = new ArrayList<>();
		for (World w : worlds)
		{
			if (!hidden(w))
			{
				out.add(w);
			}
		}
		return out;
	}

	private boolean hidden(World w)
	{
		for (int[] r : ranges)
		{
			if (w.getId() >= r[0] && w.getId() <= r[1])
			{
				return true;
			}
		}
		if (TileType.isMembers(w) ? config.hideMembers() : config.hideFree())
		{
			return true;
		}
		return config.hidePvp() && is(w, WorldType.PVP, WorldType.HIGH_RISK, WorldType.BOUNTY)
			|| config.hideDeadman() && is(w, WorldType.DEADMAN)
			|| config.hideHardcore() && is(w, WorldType.HARDCORE_MAIN)
			|| config.hideSkillTotal() && is(w, WorldType.SKILL_TOTAL)
			|| config.hideTournament() && is(w, WorldType.TOURNAMENT, WorldType.SEASONAL)
			|| config.hideSpeedrunning() && is(w, WorldType.QUEST_SPEEDRUNNING)
			|| config.hideFreshStart() && is(w, WorldType.FRESH_START_WORLD)
			|| config.hideBeta() && is(w, WorldType.BETA_WORLD)
			|| config.hideNoSave() && is(w, WorldType.NOSAVE_MODE);
	}

	private static boolean is(World w, WorldType... types)
	{
		if (w.getTypes() != null)
		{
			for (WorldType t : types)
			{
				if (w.getTypes().contains(t))
				{
					return true;
				}
			}
		}
		return false;
	}

	static List<int[]> parse(String text)
	{
		List<int[]> out = new ArrayList<>();
		Matcher m = RANGE.matcher(text == null ? "" : text);
		while (m.find())
		{
			int a = Integer.parseInt(m.group(1));
			int b = m.group(2) == null ? a : Integer.parseInt(m.group(2));
			out.add(new int[]{Math.min(a, b), Math.max(a, b)});
		}
		return out;
	}
}
