package com.ss.android.ugc.aweme.tools.beauty.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class BeautyExclusiveFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BeautyExclusiveFlag[] $VALUES;
    public static final BeautyExclusiveFlag EXCLUDE;
    public static final BeautyExclusiveFlag NONE;
    public static final BeautyExclusiveFlag OVER;
    public final int flag;

    public static EnumEntries<BeautyExclusiveFlag> getEntries() {
        return $ENTRIES;
    }

    public final int getFlag() {
        return this.flag;
    }

    public static BeautyExclusiveFlag[] values() {
        return (BeautyExclusiveFlag[]) $VALUES.clone();
    }

    static {
        BeautyExclusiveFlag beautyExclusiveFlag = new BeautyExclusiveFlag("NONE", 0, 0);
        NONE = beautyExclusiveFlag;
        BeautyExclusiveFlag beautyExclusiveFlag2 = new BeautyExclusiveFlag("OVER", 1, 1);
        OVER = beautyExclusiveFlag2;
        BeautyExclusiveFlag beautyExclusiveFlag3 = new BeautyExclusiveFlag("EXCLUDE", 2, -1);
        EXCLUDE = beautyExclusiveFlag3;
        BeautyExclusiveFlag[] beautyExclusiveFlagArr = {beautyExclusiveFlag, beautyExclusiveFlag2, beautyExclusiveFlag3};
        $VALUES = beautyExclusiveFlagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(beautyExclusiveFlagArr);
    }

    public static BeautyExclusiveFlag valueOf(String str) {
        return (BeautyExclusiveFlag) Enum.valueOf(BeautyExclusiveFlag.class, str);
    }

    public BeautyExclusiveFlag(String str, int i, int i2) {
        this.flag = i2;
    }
}
