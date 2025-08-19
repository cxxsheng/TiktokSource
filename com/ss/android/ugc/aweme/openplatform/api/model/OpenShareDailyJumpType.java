package com.ss.android.ugc.aweme.openplatform.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class OpenShareDailyJumpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenShareDailyJumpType[] $VALUES;
    public static final OpenShareDailyJumpType JUMP_H5;
    public static final OpenShareDailyJumpType JUMP_MICRO_APP;
    public static final OpenShareDailyJumpType JUMP_NONE;

    public static EnumEntries<OpenShareDailyJumpType> getEntries() {
        return $ENTRIES;
    }

    public static OpenShareDailyJumpType[] values() {
        return (OpenShareDailyJumpType[]) $VALUES.clone();
    }

    static {
        OpenShareDailyJumpType openShareDailyJumpType = new OpenShareDailyJumpType("JUMP_NONE", 0);
        JUMP_NONE = openShareDailyJumpType;
        OpenShareDailyJumpType openShareDailyJumpType2 = new OpenShareDailyJumpType("JUMP_MICRO_APP", 1);
        JUMP_MICRO_APP = openShareDailyJumpType2;
        OpenShareDailyJumpType openShareDailyJumpType3 = new OpenShareDailyJumpType("JUMP_H5", 2);
        JUMP_H5 = openShareDailyJumpType3;
        OpenShareDailyJumpType[] openShareDailyJumpTypeArr = {openShareDailyJumpType, openShareDailyJumpType2, openShareDailyJumpType3};
        $VALUES = openShareDailyJumpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openShareDailyJumpTypeArr);
    }

    public static OpenShareDailyJumpType valueOf(String str) {
        return (OpenShareDailyJumpType) Enum.valueOf(OpenShareDailyJumpType.class, str);
    }

    public OpenShareDailyJumpType(String str, int i) {
    }
}
