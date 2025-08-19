package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class MallCarryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallCarryType[] $VALUES;
    public static final MallCarryType EMPTY_CARRY;
    public static final MallCarryType NO_CARRY;
    public static final MallCarryType OPERA_CONFIG_CARRY;
    public static final MallCarryType RECOMMEND_CARRY;
    public static final MallCarryType RECOMMEND_FIRST_HOLE_CARRY;
    public static final MallCarryType SEARCH_CARD_CARRY;
    public static final MallCarryType SEARCH_PAGE_CARRY;
    public static final MallCarryType VIDEO_GOOD_PRODUCT_CARRY;
    public final String type;

    public static EnumEntries<MallCarryType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static MallCarryType[] values() {
        return (MallCarryType[]) $VALUES.clone();
    }

    static {
        MallCarryType mallCarryType = new MallCarryType("NO_CARRY", 0, "0");
        NO_CARRY = mallCarryType;
        MallCarryType mallCarryType2 = new MallCarryType("RECOMMEND_CARRY", 1, ProfileManager.VERSION);
        RECOMMEND_CARRY = mallCarryType2;
        MallCarryType mallCarryType3 = new MallCarryType("VIDEO_GOOD_PRODUCT_CARRY", 2, "2");
        VIDEO_GOOD_PRODUCT_CARRY = mallCarryType3;
        MallCarryType mallCarryType4 = new MallCarryType("OPERA_CONFIG_CARRY", 3, "3");
        OPERA_CONFIG_CARRY = mallCarryType4;
        MallCarryType mallCarryType5 = new MallCarryType("SEARCH_PAGE_CARRY", 4, "4");
        SEARCH_PAGE_CARRY = mallCarryType5;
        MallCarryType mallCarryType6 = new MallCarryType("SEARCH_CARD_CARRY", 5, "5");
        SEARCH_CARD_CARRY = mallCarryType6;
        MallCarryType mallCarryType7 = new MallCarryType("RECOMMEND_FIRST_HOLE_CARRY", 6, "6");
        RECOMMEND_FIRST_HOLE_CARRY = mallCarryType7;
        MallCarryType mallCarryType8 = new MallCarryType("EMPTY_CARRY", 7, "7");
        EMPTY_CARRY = mallCarryType8;
        MallCarryType[] mallCarryTypeArr = {mallCarryType, mallCarryType2, mallCarryType3, mallCarryType4, mallCarryType5, mallCarryType6, mallCarryType7, mallCarryType8};
        $VALUES = mallCarryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallCarryTypeArr);
    }

    public static MallCarryType valueOf(String str) {
        return (MallCarryType) Enum.valueOf(MallCarryType.class, str);
    }

    public MallCarryType(String str, int i, String str2) {
        this.type = str2;
    }
}
