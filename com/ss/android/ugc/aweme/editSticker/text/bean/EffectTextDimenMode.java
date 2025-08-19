package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C1760860voX;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class EffectTextDimenMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectTextDimenMode[] $VALUES;
    public static final C1760860voX Companion;
    public static final EffectTextDimenMode DIMENSION;
    public static final EffectTextDimenMode MATCH_PARENT;
    public final int mode;

    public static EnumEntries<EffectTextDimenMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static EffectTextDimenMode[] values() {
        return (EffectTextDimenMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0voX] */
    static {
        EffectTextDimenMode effectTextDimenMode = new EffectTextDimenMode("MATCH_PARENT", 0, 0);
        MATCH_PARENT = effectTextDimenMode;
        EffectTextDimenMode effectTextDimenMode2 = new EffectTextDimenMode("DIMENSION", 1, 1);
        DIMENSION = effectTextDimenMode2;
        EffectTextDimenMode[] effectTextDimenModeArr = {effectTextDimenMode, effectTextDimenMode2};
        $VALUES = effectTextDimenModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectTextDimenModeArr);
        Companion = new Object() { // from class: X.0voX
        };
    }

    public static EffectTextDimenMode valueOf(String str) {
        return (EffectTextDimenMode) Enum.valueOf(EffectTextDimenMode.class, str);
    }

    public EffectTextDimenMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
