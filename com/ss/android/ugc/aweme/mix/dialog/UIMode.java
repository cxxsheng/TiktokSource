package com.ss.android.ugc.aweme.mix.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UIMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UIMode[] $VALUES;
    public static final UIMode AUTO;
    public static final UIMode NIGHT;

    public static EnumEntries<UIMode> getEntries() {
        return $ENTRIES;
    }

    public final boolean auto() {
        if (this == AUTO) {
            return true;
        }
        return false;
    }

    public final boolean night() {
        if (this == NIGHT) {
            return true;
        }
        return false;
    }

    public static UIMode[] values() {
        return (UIMode[]) $VALUES.clone();
    }

    static {
        UIMode uIMode = new UIMode("NIGHT", 0);
        NIGHT = uIMode;
        UIMode uIMode2 = new UIMode("AUTO", 1);
        AUTO = uIMode2;
        UIMode[] uIModeArr = {uIMode, uIMode2};
        $VALUES = uIModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uIModeArr);
    }

    public static UIMode valueOf(String str) {
        return (UIMode) Enum.valueOf(UIMode.class, str);
    }

    public UIMode(String str, int i) {
    }
}
