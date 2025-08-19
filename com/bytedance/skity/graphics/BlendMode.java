package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class BlendMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlendMode[] $VALUES;
    public static final BlendMode Clear;
    public static final BlendMode Dst;
    public static final BlendMode DstATop;
    public static final BlendMode DstIn;
    public static final BlendMode DstOut;
    public static final BlendMode DstOver;
    public static final BlendMode Plus;
    public static final BlendMode Src;
    public static final BlendMode SrcATop;
    public static final BlendMode SrcIn;
    public static final BlendMode SrcOut;
    public static final BlendMode SrcOver;
    public static final BlendMode Xor;

    public static EnumEntries<BlendMode> getEntries() {
        return $ENTRIES;
    }

    public static BlendMode[] values() {
        return (BlendMode[]) $VALUES.clone();
    }

    static {
        BlendMode blendMode = new BlendMode("Clear", 0);
        Clear = blendMode;
        BlendMode blendMode2 = new BlendMode("Src", 1);
        Src = blendMode2;
        BlendMode blendMode3 = new BlendMode("Dst", 2);
        Dst = blendMode3;
        BlendMode blendMode4 = new BlendMode("SrcOver", 3);
        SrcOver = blendMode4;
        BlendMode blendMode5 = new BlendMode("DstOver", 4);
        DstOver = blendMode5;
        BlendMode blendMode6 = new BlendMode("SrcIn", 5);
        SrcIn = blendMode6;
        BlendMode blendMode7 = new BlendMode("DstIn", 6);
        DstIn = blendMode7;
        BlendMode blendMode8 = new BlendMode("SrcOut", 7);
        SrcOut = blendMode8;
        BlendMode blendMode9 = new BlendMode("DstOut", 8);
        DstOut = blendMode9;
        BlendMode blendMode10 = new BlendMode("SrcATop", 9);
        SrcATop = blendMode10;
        BlendMode blendMode11 = new BlendMode("DstATop", 10);
        DstATop = blendMode11;
        BlendMode blendMode12 = new BlendMode("Xor", 11);
        Xor = blendMode12;
        BlendMode blendMode13 = new BlendMode("Plus", 12);
        Plus = blendMode13;
        BlendMode[] blendModeArr = {blendMode, blendMode2, blendMode3, blendMode4, blendMode5, blendMode6, blendMode7, blendMode8, blendMode9, blendMode10, blendMode11, blendMode12, blendMode13};
        $VALUES = blendModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blendModeArr);
    }

    public static BlendMode valueOf(String str) {
        return (BlendMode) Enum.valueOf(BlendMode.class, str);
    }

    public BlendMode(String str, int i) {
    }
}
