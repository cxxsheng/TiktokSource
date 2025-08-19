package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LabelType[] $VALUES;
    public static final LabelType Alumni;
    public static final LabelType Birthday;
    public static final LabelType EcomSubscribe;
    public static final LabelType FollowDays;
    public static final LabelType FrequentlyComment;
    public static final LabelType FrequentlyLike;
    public static final LabelType HighValueFan;
    public static final LabelType LiveFans;
    public static final LabelType LiveGift;
    public static final LabelType LiveSubscriptionNotRenewed;
    public static final LabelType PurchaseFans;
    public static final LabelType SameAge;
    public static final LabelType SameBirthday;
    public static final LabelType SameCity;
    public static final LabelType SameInterest;
    public static final LabelType Unknown;
    public static final LabelType WebcastSubscribe;
    public final int value;

    public static EnumEntries<LabelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LabelType[] values() {
        return (LabelType[]) $VALUES.clone();
    }

    static {
        LabelType labelType = new LabelType("Unknown", 0, 0);
        Unknown = labelType;
        LabelType labelType2 = new LabelType("Birthday", 1, 1);
        Birthday = labelType2;
        LabelType labelType3 = new LabelType("SameBirthday", 2, 2);
        SameBirthday = labelType3;
        LabelType labelType4 = new LabelType("Alumni", 3, 3);
        Alumni = labelType4;
        LabelType labelType5 = new LabelType("LiveGift", 4, 4);
        LiveGift = labelType5;
        LabelType labelType6 = new LabelType("FrequentlyComment", 5, 5);
        FrequentlyComment = labelType6;
        LabelType labelType7 = new LabelType("FrequentlyLike", 6, 6);
        FrequentlyLike = labelType7;
        LabelType labelType8 = new LabelType("FollowDays", 7, 7);
        FollowDays = labelType8;
        LabelType labelType9 = new LabelType("SameCity", 8, 8);
        SameCity = labelType9;
        LabelType labelType10 = new LabelType("SameInterest", 9, 9);
        SameInterest = labelType10;
        LabelType labelType11 = new LabelType("SameAge", 10, 10);
        SameAge = labelType11;
        LabelType labelType12 = new LabelType("LiveSubscriptionNotRenewed", 11, 11);
        LiveSubscriptionNotRenewed = labelType12;
        LabelType labelType13 = new LabelType("WebcastSubscribe", 12, 12);
        WebcastSubscribe = labelType13;
        LabelType labelType14 = new LabelType("EcomSubscribe", 13, 13);
        EcomSubscribe = labelType14;
        LabelType labelType15 = new LabelType("LiveFans", 14, 14);
        LiveFans = labelType15;
        LabelType labelType16 = new LabelType("HighValueFan", 15, 15);
        HighValueFan = labelType16;
        LabelType labelType17 = new LabelType("PurchaseFans", 16, 16);
        PurchaseFans = labelType17;
        LabelType[] labelTypeArr = {labelType, labelType2, labelType3, labelType4, labelType5, labelType6, labelType7, labelType8, labelType9, labelType10, labelType11, labelType12, labelType13, labelType14, labelType15, labelType16, labelType17};
        $VALUES = labelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(labelTypeArr);
    }

    public static LabelType valueOf(String str) {
        return (LabelType) Enum.valueOf(LabelType.class, str);
    }

    public LabelType(String str, int i, int i2) {
        this.value = i2;
    }
}
