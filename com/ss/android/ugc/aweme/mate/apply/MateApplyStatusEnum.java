package com.ss.android.ugc.aweme.mate.apply;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MateApplyStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MateApplyStatusEnum[] $VALUES;
    public static final MateApplyStatusEnum MATE_APPLY_ADDED_AGREED;
    public static final MateApplyStatusEnum MATE_APPLY_ADDED_EXPIRED;
    public static final MateApplyStatusEnum MATE_APPLY_ADDED_FIRST;
    public static final MateApplyStatusEnum MATE_APPLY_ADD_EXPIRED;
    public static final MateApplyStatusEnum MATE_APPLY_CHECKING;
    public static final MateApplyStatusEnum MATE_APPLY_DEFAULT;
    public static final MateApplyStatusEnum MATE_APPLY_NEED_CHECK;
    public final int value;

    public static EnumEntries<MateApplyStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MateApplyStatusEnum[] values() {
        return (MateApplyStatusEnum[]) $VALUES.clone();
    }

    static {
        MateApplyStatusEnum mateApplyStatusEnum = new MateApplyStatusEnum("MATE_APPLY_DEFAULT", 0, 0);
        MATE_APPLY_DEFAULT = mateApplyStatusEnum;
        MateApplyStatusEnum mateApplyStatusEnum2 = new MateApplyStatusEnum("MATE_APPLY_ADDED_FIRST", 1, 1);
        MATE_APPLY_ADDED_FIRST = mateApplyStatusEnum2;
        MateApplyStatusEnum mateApplyStatusEnum3 = new MateApplyStatusEnum("MATE_APPLY_CHECKING", 2, 4);
        MATE_APPLY_CHECKING = mateApplyStatusEnum3;
        MateApplyStatusEnum mateApplyStatusEnum4 = new MateApplyStatusEnum("MATE_APPLY_ADD_EXPIRED", 3, 5);
        MATE_APPLY_ADD_EXPIRED = mateApplyStatusEnum4;
        MateApplyStatusEnum mateApplyStatusEnum5 = new MateApplyStatusEnum("MATE_APPLY_ADDED_AGREED", 4, 2);
        MATE_APPLY_ADDED_AGREED = mateApplyStatusEnum5;
        MateApplyStatusEnum mateApplyStatusEnum6 = new MateApplyStatusEnum("MATE_APPLY_NEED_CHECK", 5, 3);
        MATE_APPLY_NEED_CHECK = mateApplyStatusEnum6;
        MateApplyStatusEnum mateApplyStatusEnum7 = new MateApplyStatusEnum("MATE_APPLY_ADDED_EXPIRED", 6, 6);
        MATE_APPLY_ADDED_EXPIRED = mateApplyStatusEnum7;
        MateApplyStatusEnum[] mateApplyStatusEnumArr = {mateApplyStatusEnum, mateApplyStatusEnum2, mateApplyStatusEnum3, mateApplyStatusEnum4, mateApplyStatusEnum5, mateApplyStatusEnum6, mateApplyStatusEnum7};
        $VALUES = mateApplyStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mateApplyStatusEnumArr);
    }

    public static MateApplyStatusEnum valueOf(String str) {
        return (MateApplyStatusEnum) Enum.valueOf(MateApplyStatusEnum.class, str);
    }

    public MateApplyStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
