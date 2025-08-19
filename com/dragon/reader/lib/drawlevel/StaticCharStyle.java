package com.dragon.reader.lib.drawlevel;

/* loaded from: classes43.dex */
public final class StaticCharStyle extends CharStyle {
    public final boolean LIZJ;
    public final IThemeColor LIZLLL;

    @Override // com.dragon.reader.lib.drawlevel.CharStyle
    public final IThemeColor getColor() {
        return this.LIZLLL;
    }

    @Override // com.dragon.reader.lib.drawlevel.CharStyle
    public final Boolean isBold() {
        return Boolean.valueOf(this.LIZJ);
    }

    public StaticCharStyle(boolean z, IThemeColor iThemeColor) {
        super(Boolean.valueOf(z), iThemeColor);
        this.LIZJ = z;
        this.LIZLLL = iThemeColor;
    }
}
