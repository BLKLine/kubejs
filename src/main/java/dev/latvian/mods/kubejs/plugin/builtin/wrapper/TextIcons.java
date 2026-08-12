package dev.latvian.mods.kubejs.plugin.builtin.wrapper;

import dev.latvian.mods.kubejs.KubeJS;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;

public interface TextIcons {
	Identifier FONT = KubeJS.id("icons");
	Style STYLE = Style.EMPTY.withFont(new FontDescription.Resource(FONT)).applyFormat(ChatFormatting.WHITE);

	Component CRAFTING = Component.literal("A").setStyle(STYLE);
	Component LOGO = Component.literal("K").setStyle(STYLE);
	Component VSCODE = Component.literal("V").setStyle(STYLE);

	// ponytail: BAT 26.2 isn't published; ascii stand-ins until jarJar can return.
	Component SMALL_SPACE = Component.literal(" ");
	Component ERROR = Component.literal("!");
	Component PLUS = Component.literal("+");
	Component MINUS = Component.literal("-");
	Component TILDE = Component.literal("~");
	Component COPY = Component.literal("C");
	Component ID = Component.literal("#");
	Component INFO = Component.literal("i");
	Component CAMERA = Component.literal("*");
	Component NO = Component.literal("X");
	Component YES = Component.literal("Y");
	Component PROTOTYPE_COMPONENT = Component.literal("P");
	Component PATCHED_COMPONENT = Component.literal("Q");
	Component FIRE = Component.literal("F");
	Component TAG = Component.literal("#");
	Component WARN = Component.literal("!");

	Component NAME = Component.empty().append(LOGO).append(SMALL_SPACE).append(Component.literal(KubeJS.MOD_NAME));

	String ALL_ICONS = "AKV";

	static Component smallSpace() {
		return SMALL_SPACE;
	}

	static Component error() {
		return ERROR;
	}

	static Component plus() {
		return PLUS;
	}

	static Component minus() {
		return MINUS;
	}

	static Component tilde() {
		return TILDE;
	}

	static Component crafting() {
		return CRAFTING;
	}

	static Component copy() {
		return COPY;
	}

	static Component id() {
		return ID;
	}

	static Component info() {
		return INFO;
	}

	static Component logo() {
		return LOGO;
	}

	static Component camera() {
		return CAMERA;
	}

	static Component no() {
		return NO;
	}

	static Component prototypeComponent() {
		return PROTOTYPE_COMPONENT;
	}

	static Component patchedComponent() {
		return PATCHED_COMPONENT;
	}

	static Component fire() {
		return FIRE;
	}

	static Component tag() {
		return TAG;
	}

	static Component vscode() {
		return VSCODE;
	}

	static Component warn() {
		return WARN;
	}

	static Component yes() {
		return YES;
	}

	static Component yes(boolean yes) {
		return yes ? YES : NO;
	}
}
