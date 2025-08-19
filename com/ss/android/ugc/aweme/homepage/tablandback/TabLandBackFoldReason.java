package com.ss.android.ugc.aweme.homepage.tablandback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class TabLandBackFoldReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandBackFoldReason[] $VALUES;
    public static final TabLandBackFoldReason AUTO;
    public final String desc = "auto";

    public static EnumEntries<TabLandBackFoldReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static TabLandBackFoldReason[] values() {
        return (TabLandBackFoldReason[]) $VALUES.clone();
    }

    static {
        TabLandBackFoldReason tabLandBackFoldReason = new TabLandBackFoldReason();
        AUTO = tabLandBackFoldReason;
        TabLandBackFoldReason[] tabLandBackFoldReasonArr = {tabLandBackFoldReason};
        $VALUES = tabLandBackFoldReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandBackFoldReasonArr);
    }

    public static TabLandBackFoldReason valueOf(String str) {
        return (TabLandBackFoldReason) Enum.valueOf(TabLandBackFoldReason.class, str);
    }
}
