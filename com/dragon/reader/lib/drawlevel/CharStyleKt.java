package com.dragon.reader.lib.drawlevel;

/* loaded from: classes43.dex */
public final class CharStyleKt {
    public static final IThemeColor getColorOrDefault(CharStyle charStyle, StaticCharStyle staticCharStyle) {
        IThemeColor color = charStyle.getColor();
        if (color == null) {
            return staticCharStyle.LIZLLL;
        }
        return color;
    }

    public static final boolean isBoldOrDefault(CharStyle charStyle, StaticCharStyle staticCharStyle) {
        Boolean boolIsBold = charStyle.isBold();
        if (boolIsBold == null) {
            boolIsBold = staticCharStyle.isBold();
        }
        return boolIsBold.booleanValue();
    }
}
