package com.oldworldswitcher;

import static org.junit.Assert.assertEquals;
import java.awt.Color;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.runelite.http.api.worlds.World;
import net.runelite.http.api.worlds.WorldType;
import org.junit.Test;

public class WorldFilterTest
{
	private static final List<World> WORLDS = Arrays.asList(
		world(301),
		world(302, WorldType.MEMBERS),
		world(303, WorldType.MEMBERS, WorldType.PVP),
		world(304, WorldType.MEMBERS, WorldType.SKILL_TOTAL),
		world(305, WorldType.MEMBERS, WorldType.HARDCORE_MAIN));

	private static World world(int id, WorldType... types)
	{
		EnumSet<WorldType> t = EnumSet.noneOf(WorldType.class);
		t.addAll(Arrays.asList(types));
		return World.builder().id(id).types(t).build();
	}

	// a config where everything is off or unset except the given values
	static OldWorldSwitcherConfig config(Map<String, Object> values)
	{
		return (OldWorldSwitcherConfig) Proxy.newProxyInstance(WorldFilterTest.class.getClassLoader(),
			new Class<?>[]{OldWorldSwitcherConfig.class}, (proxy, method, args) ->
				values.getOrDefault(method.getName(), method.getReturnType() == boolean.class ? false : null));
	}

	private static List<Integer> shown(String key, Object value)
	{
		return new WorldFilter(config(Collections.singletonMap(key, value))).visible(WORLDS)
			.stream().map(World::getId).collect(Collectors.toList());
	}

	@Test
	public void hidesByType()
	{
		assertEquals(Arrays.asList(301, 302, 303, 304, 305), shown("none", true));
		assertEquals(Arrays.asList(302, 303, 304, 305), shown("hideFree", true));
		assertEquals(Collections.singletonList(301), shown("hideMembers", true));
		assertEquals(Arrays.asList(301, 302, 304, 305), shown("hidePvp", true));
		assertEquals(Arrays.asList(301, 302, 303, 305), shown("hideSkillTotal", true));
		assertEquals(Arrays.asList(301, 302, 303, 304), shown("hideHardcore", true));
	}

	@Test
	public void hidesByNumber()
	{
		assertEquals(Arrays.asList(302, 305), shown("hiddenWorlds", "301, 304 - 303"));
		assertEquals(Arrays.asList(301, 302, 303, 304, 305), shown("hiddenWorlds", "nonsense,,"));
	}

	@Test
	public void coloursFollowTileType()
	{
		OldWorldSwitcherConfig c = config(Collections.singletonMap("hardcoreColour", Color.PINK));
		assertEquals(Color.PINK, TileColours.forFrame(c, 16));
		assertEquals(Color.PINK, TileColours.forFrame(c, 17));
		assertEquals(null, TileColours.forFrame(c, 1));
	}
}
