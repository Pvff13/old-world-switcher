package com.oldworldswitcher;

import java.awt.Color;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;

@ConfigGroup(OldWorldSwitcherConfig.GROUP)
public interface OldWorldSwitcherConfig extends Config
{
	String GROUP = "oldworldswitcher";

	@ConfigItem(
		position = 0,
		keyName = "shiftForNew",
		name = "Shift for new switcher",
		description = "Hold Shift while clicking the world button to open the game's new world switcher instead."
	)
	default boolean shiftForNew()
	{
		return true;
	}

	@ConfigItem(
		position = 1,
		keyName = "hotkey",
		name = "Open hotkey",
		description = "Opens the old-style world list on the login screen, in case clicking the world button doesn't."
	)
	default Keybind hotkey()
	{
		return Keybind.NOT_SET;
	}

	@ConfigItem(
		position = 2,
		keyName = "logClicks",
		name = "Log clicks",
		description = "Write every login-screen click position to the client log, to help adjust the world button area if it misses."
	)
	default boolean logClicks()
	{
		return false;
	}

	@ConfigSection(
		name = "Hide worlds",
		description = "Leave worlds out of the list. Applies the next time the list opens.",
		position = 10,
		closedByDefault = true
	)
	String HIDE_SECTION = "hideWorlds";

	@ConfigSection(
		name = "Tile colours",
		description = "Recolour the world tiles. Right-click a colour and reset it to get the original tile back.",
		position = 20,
		closedByDefault = true
	)
	String COLOUR_SECTION = "tileColours";

	@ConfigItem(
		position = 0,
		keyName = "hiddenWorlds",
		name = "World numbers",
		description = "Worlds to hide by number, such as 301, 330-335.",
		section = HIDE_SECTION
	)
	default String hiddenWorlds()
	{
		return "";
	}

	@ConfigItem(
		position = 1,
		keyName = "hideFree",
		name = "Free worlds",
		description = "Hide every free-to-play world.",
		section = HIDE_SECTION
	)
	default boolean hideFree()
	{
		return false;
	}

	@ConfigItem(
		position = 2,
		keyName = "hideMembers",
		name = "Members worlds",
		description = "Hide every members world.",
		section = HIDE_SECTION
	)
	default boolean hideMembers()
	{
		return false;
	}

	@ConfigItem(
		position = 3,
		keyName = "hidePvp",
		name = "PvP and high risk",
		description = "Hide PvP, high risk and Bounty Hunter worlds.",
		section = HIDE_SECTION
	)
	default boolean hidePvp()
	{
		return false;
	}

	@ConfigItem(
		position = 4,
		keyName = "hideDeadman",
		name = "Deadman",
		description = "Hide Deadman worlds.",
		section = HIDE_SECTION
	)
	default boolean hideDeadman()
	{
		return false;
	}

	@ConfigItem(
		position = 5,
		keyName = "hideHardcore",
		name = "Hardcore",
		description = "Hide Hardcore Worlds.",
		section = HIDE_SECTION
	)
	default boolean hideHardcore()
	{
		return false;
	}

	@ConfigItem(
		position = 6,
		keyName = "hideSkillTotal",
		name = "Skill total",
		description = "Hide worlds that need a total level.",
		section = HIDE_SECTION
	)
	default boolean hideSkillTotal()
	{
		return false;
	}

	@ConfigItem(
		position = 7,
		keyName = "hideTournament",
		name = "Leagues and tournament",
		description = "Hide league, seasonal and tournament worlds.",
		section = HIDE_SECTION
	)
	default boolean hideTournament()
	{
		return false;
	}

	@ConfigItem(
		position = 8,
		keyName = "hideSpeedrunning",
		name = "Speedrunning",
		description = "Hide quest speedrunning worlds.",
		section = HIDE_SECTION
	)
	default boolean hideSpeedrunning()
	{
		return false;
	}

	@ConfigItem(
		position = 9,
		keyName = "hideFreshStart",
		name = "Fresh start",
		description = "Hide Fresh Start worlds.",
		section = HIDE_SECTION
	)
	default boolean hideFreshStart()
	{
		return false;
	}

	@ConfigItem(
		position = 10,
		keyName = "hideBeta",
		name = "Beta",
		description = "Hide beta worlds.",
		section = HIDE_SECTION
	)
	default boolean hideBeta()
	{
		return false;
	}

	@ConfigItem(
		position = 11,
		keyName = "hideNoSave",
		name = "No-save",
		description = "Hide worlds that don't save progress.",
		section = HIDE_SECTION
	)
	default boolean hideNoSave()
	{
		return false;
	}

	// No defaults: an unset colour is null, which keeps the original tile.
	@ConfigItem(
		position = 0,
		keyName = "freeColour",
		name = "Free",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color freeColour();

	@ConfigItem(
		position = 1,
		keyName = "membersColour",
		name = "Members",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color membersColour();

	@ConfigItem(
		position = 2,
		keyName = "pvpColour",
		name = "PvP and high risk",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color pvpColour();

	@ConfigItem(
		position = 3,
		keyName = "deadmanColour",
		name = "Deadman",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color deadmanColour();

	@ConfigItem(
		position = 4,
		keyName = "hardcoreColour",
		name = "Hardcore",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color hardcoreColour();

	@ConfigItem(
		position = 5,
		keyName = "tournamentColour",
		name = "Tournament",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color tournamentColour();

	@ConfigItem(
		position = 6,
		keyName = "speedrunningColour",
		name = "Speedrunning",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color speedrunningColour();

	@ConfigItem(
		position = 7,
		keyName = "freshStartColour",
		name = "Fresh start",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color freshStartColour();

	@ConfigItem(
		position = 8,
		keyName = "betaColour",
		name = "Beta",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color betaColour();

	@ConfigItem(
		position = 9,
		keyName = "noSaveColour",
		name = "No-save",
		description = "Tile colour. Reset it to get the original tile back.",
		section = COLOUR_SECTION
	)
	Color noSaveColour();

	// The last sort picked in the list's header; saved by the plugin, not shown in the settings.
	@ConfigItem(
		keyName = "sort",
		name = "Sort",
		description = "The last sort used.",
		hidden = true
	)
	default WorldSort sort()
	{
		return WorldSort.WORLD;
	}

	@ConfigItem(
		keyName = "sort",
		name = "",
		description = ""
	)
	void setSort(WorldSort sort);

	@ConfigItem(
		keyName = "sortAscending",
		name = "Sort ascending",
		description = "The last sort direction used.",
		hidden = true
	)
	default boolean sortAscending()
	{
		return true;
	}

	@ConfigItem(
		keyName = "sortAscending",
		name = "",
		description = ""
	)
	void setSortAscending(boolean ascending);
}
