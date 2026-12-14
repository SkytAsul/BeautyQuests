package fr.skytasul.quests.api.editors.parsers;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import fr.skytasul.quests.api.utils.ChatColorUtils;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.md_5.bungee.api.ChatColor;

public class PlainTextParser implements AbstractParser<String> {

	private final boolean parseFormat;

	public PlainTextParser() {
		this(true);
	}

	public PlainTextParser(boolean parseFormat) {
		this.parseFormat = parseFormat;
	}

	@Override
	public @NotNull String parse(@NotNull String string) {
		if (parseFormat)
			string = ChatColorUtils.translateHexColorCodes(ChatColor.translateAlternateColorCodes('&', string));

		return string;
	}

	@Override
	public @Nullable String serialize(@NotNull String value) {
		if (parseFormat) {
			// afaik there is no method to easily pass from § to & so we use Adventure instead
			var component = LegacyComponentSerializer.legacySection().deserialize(value);
			return LegacyComponentSerializer.legacyAmpersand().serialize(component);
		}
		return value;
	}

}
