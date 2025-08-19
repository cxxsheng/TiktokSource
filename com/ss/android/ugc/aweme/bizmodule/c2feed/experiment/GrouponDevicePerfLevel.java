package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C1002550c5S;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class GrouponDevicePerfLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrouponDevicePerfLevel[] $VALUES;
    public static final C1002550c5S Companion;
    public static final GrouponDevicePerfLevel High;
    public static final GrouponDevicePerfLevel Low;
    public static final GrouponDevicePerfLevel Medium;

    public static EnumEntries<GrouponDevicePerfLevel> getEntries() {
        return $ENTRIES;
    }

    public static GrouponDevicePerfLevel[] values() {
        return (GrouponDevicePerfLevel[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0c5S] */
    static {
        GrouponDevicePerfLevel grouponDevicePerfLevel = new GrouponDevicePerfLevel("Low", 0);
        Low = grouponDevicePerfLevel;
        GrouponDevicePerfLevel grouponDevicePerfLevel2 = new GrouponDevicePerfLevel("Medium", 1);
        Medium = grouponDevicePerfLevel2;
        GrouponDevicePerfLevel grouponDevicePerfLevel3 = new GrouponDevicePerfLevel("High", 2);
        High = grouponDevicePerfLevel3;
        GrouponDevicePerfLevel[] grouponDevicePerfLevelArr = {grouponDevicePerfLevel, grouponDevicePerfLevel2, grouponDevicePerfLevel3};
        $VALUES = grouponDevicePerfLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grouponDevicePerfLevelArr);
        Companion = new Object() { // from class: X.0c5S
        };
    }

    public static GrouponDevicePerfLevel valueOf(String str) {
        return (GrouponDevicePerfLevel) Enum.valueOf(GrouponDevicePerfLevel.class, str);
    }

    public GrouponDevicePerfLevel(String str, int i) {
    }
}
