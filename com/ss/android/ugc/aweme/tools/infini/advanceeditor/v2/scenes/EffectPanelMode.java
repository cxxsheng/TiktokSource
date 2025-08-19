package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class EffectPanelMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectPanelMode[] $VALUES;
    public static final EffectPanelMode ADD_EFFECT;
    public static final EffectPanelMode REPLACE_EFFECT;

    public static EnumEntries<EffectPanelMode> getEntries() {
        return $ENTRIES;
    }

    public static EffectPanelMode[] values() {
        return (EffectPanelMode[]) $VALUES.clone();
    }

    static {
        EffectPanelMode effectPanelMode = new EffectPanelMode("REPLACE_EFFECT", 0);
        REPLACE_EFFECT = effectPanelMode;
        EffectPanelMode effectPanelMode2 = new EffectPanelMode("ADD_EFFECT", 1);
        ADD_EFFECT = effectPanelMode2;
        EffectPanelMode[] effectPanelModeArr = {effectPanelMode, effectPanelMode2};
        $VALUES = effectPanelModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectPanelModeArr);
    }

    public static EffectPanelMode valueOf(String str) {
        return (EffectPanelMode) Enum.valueOf(EffectPanelMode.class, str);
    }

    public EffectPanelMode(String str, int i) {
    }
}
