package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class InterestStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterestStatusEnum[] $VALUES;
    public static final InterestStatusEnum EMPTY;
    public static final InterestStatusEnum ERROR;
    public static final InterestStatusEnum HIDE;
    public static final InterestStatusEnum INVALID;
    public static final InterestStatusEnum LOADING;

    public static EnumEntries<InterestStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public static InterestStatusEnum[] values() {
        return (InterestStatusEnum[]) $VALUES.clone();
    }

    static {
        InterestStatusEnum interestStatusEnum = new InterestStatusEnum("LOADING", 0);
        LOADING = interestStatusEnum;
        InterestStatusEnum interestStatusEnum2 = new InterestStatusEnum("EMPTY", 1);
        EMPTY = interestStatusEnum2;
        InterestStatusEnum interestStatusEnum3 = new InterestStatusEnum("ERROR", 2);
        ERROR = interestStatusEnum3;
        InterestStatusEnum interestStatusEnum4 = new InterestStatusEnum("HIDE", 3);
        HIDE = interestStatusEnum4;
        InterestStatusEnum interestStatusEnum5 = new InterestStatusEnum("INVALID", 4);
        INVALID = interestStatusEnum5;
        InterestStatusEnum[] interestStatusEnumArr = {interestStatusEnum, interestStatusEnum2, interestStatusEnum3, interestStatusEnum4, interestStatusEnum5};
        $VALUES = interestStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interestStatusEnumArr);
    }

    public static InterestStatusEnum valueOf(String str) {
        return (InterestStatusEnum) Enum.valueOf(InterestStatusEnum.class, str);
    }

    public InterestStatusEnum(String str, int i) {
    }
}
