package com.dragon.reader.lib.drawlevel;

/* loaded from: classes43.dex */
public class CharStyle {
    public final Boolean LIZ;
    public final IThemeColor LIZIZ;

    public IThemeColor getColor() {
        return this.LIZIZ;
    }

    public Boolean isBold() {
        return this.LIZ;
    }

    public CharStyle() {
        this(null, null);
    }

    public CharStyle(Boolean bool, IThemeColor iThemeColor) {
        this.LIZ = bool;
        this.LIZIZ = iThemeColor;
    }
}
