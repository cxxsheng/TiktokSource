package com.ss.android.ugc.aweme.im.format.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SwitchSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchSource[] $VALUES;
    public static final SwitchSource MODE_DIFF;
    public static final SwitchSource USER_CLICK;
    public final String type;

    public static EnumEntries<SwitchSource> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SwitchSource[] values() {
        return (SwitchSource[]) $VALUES.clone();
    }

    static {
        SwitchSource switchSource = new SwitchSource("USER_CLICK", 0, "user_click");
        USER_CLICK = switchSource;
        SwitchSource switchSource2 = new SwitchSource("MODE_DIFF", 1, "mode_diff");
        MODE_DIFF = switchSource2;
        SwitchSource[] switchSourceArr = {switchSource, switchSource2};
        $VALUES = switchSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchSourceArr);
    }

    public static SwitchSource valueOf(String str) {
        return (SwitchSource) Enum.valueOf(SwitchSource.class, str);
    }

    public SwitchSource(String str, int i, String str2) {
        this.type = str2;
    }
}
