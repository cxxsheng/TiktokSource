package com.ss.android.ugc.aweme.im.sdk.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class DisplayTagSettingSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayTagSettingSource[] $VALUES;
    public static final DisplayTagSettingSource DEFAULT;
    public static final DisplayTagSettingSource EXPIRE_DEFAULT;
    public static final DisplayTagSettingSource SETTING;

    public static EnumEntries<DisplayTagSettingSource> getEntries() {
        return $ENTRIES;
    }

    public static DisplayTagSettingSource[] values() {
        return (DisplayTagSettingSource[]) $VALUES.clone();
    }

    static {
        DisplayTagSettingSource displayTagSettingSource = new DisplayTagSettingSource("SETTING", 0);
        SETTING = displayTagSettingSource;
        DisplayTagSettingSource displayTagSettingSource2 = new DisplayTagSettingSource("DEFAULT", 1);
        DEFAULT = displayTagSettingSource2;
        DisplayTagSettingSource displayTagSettingSource3 = new DisplayTagSettingSource("EXPIRE_DEFAULT", 2);
        EXPIRE_DEFAULT = displayTagSettingSource3;
        DisplayTagSettingSource[] displayTagSettingSourceArr = {displayTagSettingSource, displayTagSettingSource2, displayTagSettingSource3};
        $VALUES = displayTagSettingSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayTagSettingSourceArr);
    }

    public static DisplayTagSettingSource valueOf(String str) {
        return (DisplayTagSettingSource) Enum.valueOf(DisplayTagSettingSource.class, str);
    }

    public DisplayTagSettingSource(String str, int i) {
    }
}
