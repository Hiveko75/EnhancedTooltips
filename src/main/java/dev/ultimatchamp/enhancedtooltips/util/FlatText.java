package dev.ultimatchamp.enhancedtooltips.util;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 26.4 removed Component.toFlatList; this is the same logic: one literal component per styled,
 * non-empty piece of the text, with the given style as the base.
 */
public final class FlatText {
    private FlatText() {
    }

    public static List<Component> toFlatList(Component text) {
        return toFlatList(text, Style.EMPTY);
    }

    public static List<Component> toFlatList(Component text, Style style) {
        List<Component> list = new ArrayList<>();
        text.visitUnbounded((pieceStyle, piece) -> {
            if (!piece.isEmpty()) {
                list.add(Component.literal(piece).withStyle(pieceStyle));
            }
            return Optional.empty();
        }, style);
        return list;
    }
}
