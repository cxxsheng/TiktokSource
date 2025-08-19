package com.dragon.reader.lib.drawlevel;

/* loaded from: classes43.dex */
public final class SingleThemeColor implements IThemeColor {
    public final int LIZ;

    public SingleThemeColor(int i) {
        this.LIZ = i;
    }

    @Override // com.dragon.reader.lib.drawlevel.IThemeColor
    public final Integer get(int i) {
        return Integer.valueOf(this.LIZ);
    }
}
