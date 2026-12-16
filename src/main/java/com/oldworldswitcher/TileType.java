package com.oldworldswitcher;

import java.util.EnumSet;
import net.runelite.http.api.worlds.World;
import net.runelite.http.api.worlds.WorldType;

/**
 * The tile styles of the old switcher. Each has a free and a members frame in the tile sheet, in
 * that order; a world that fits several styles gets the first match in {@link #of}.
 */
enum TileType
{
	NORMAL(0),
	PVP(2),
	DEADMAN(4),
	NO_SAVE(6),
	TOURNAMENT(8),
	SPEEDRUNNING(10),
	FRESH_START(12),
	BETA(14),
	HARDCORE(16);

	final int baseFrame;

	TileType(int baseFrame)
	{
		this.baseFrame = baseFrame;
	}

	static TileType ofFrame(int frame)
	{
		return values()[frame / 2];
	}

	static TileType of(World w)
	{
		EnumSet<WorldType> t = w.getTypes();
		if (t == null)
		{
			return NORMAL;
		}
		if (t.contains(WorldType.BETA_WORLD))
		{
			return BETA;
		}
		if (t.contains(WorldType.DEADMAN))
		{
			return DEADMAN;
		}
		if (t.contains(WorldType.FRESH_START_WORLD))
		{
			return FRESH_START;
		}
		if (t.contains(WorldType.TOURNAMENT))
		{
			return TOURNAMENT;
		}
		if (t.contains(WorldType.QUEST_SPEEDRUNNING))
		{
			return SPEEDRUNNING;
		}
		if (t.contains(WorldType.NOSAVE_MODE))
		{
			return NO_SAVE;
		}
		if (t.contains(WorldType.HARDCORE_MAIN))
		{
			return HARDCORE;
		}
		if (t.contains(WorldType.PVP) || t.contains(WorldType.HIGH_RISK) || t.contains(WorldType.BOUNTY))
		{
			return PVP;
		}
		return NORMAL;
	}

	static boolean isMembers(World w)
	{
		return w.getTypes() != null && w.getTypes().contains(WorldType.MEMBERS);
	}
}
