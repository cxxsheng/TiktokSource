package com.ss.android.ugc.aweme.recentdelete;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RestoreWorkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RestoreWorkType[] $VALUES;
    public static final RestoreWorkType POST;
    public static final RestoreWorkType PRIVATE;
    public static final RestoreWorkType STORY;
    public final int value;

    public static EnumEntries<RestoreWorkType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RestoreWorkType[] values() {
        return (RestoreWorkType[]) $VALUES.clone();
    }

    static {
        RestoreWorkType restoreWorkType = new RestoreWorkType("POST", 0, 0);
        POST = restoreWorkType;
        RestoreWorkType restoreWorkType2 = new RestoreWorkType("STORY", 1, 1);
        STORY = restoreWorkType2;
        RestoreWorkType restoreWorkType3 = new RestoreWorkType("PRIVATE", 2, 2);
        PRIVATE = restoreWorkType3;
        RestoreWorkType[] restoreWorkTypeArr = {restoreWorkType, restoreWorkType2, restoreWorkType3};
        $VALUES = restoreWorkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(restoreWorkTypeArr);
    }

    public static RestoreWorkType valueOf(String str) {
        return (RestoreWorkType) Enum.valueOf(RestoreWorkType.class, str);
    }

    public RestoreWorkType(String str, int i, int i2) {
        this.value = i2;
    }
}
