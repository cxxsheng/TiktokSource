package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class TomallSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TomallSourceType[] $VALUES;
    public static final TomallSourceType GRASS;
    public static final TomallSourceType IMPLICIT_GRASS;
    public static final TomallSourceType NMIN_GRASS;
    public static final TomallSourceType NO_CARRY;
    public static final TomallSourceType PREDICT_PRODUCT_GRASS;
    public static final TomallSourceType SPECIAL_IMPLICIT_GRASS;
    public final String type;

    public static EnumEntries<TomallSourceType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TomallSourceType[] values() {
        return (TomallSourceType[]) $VALUES.clone();
    }

    static {
        TomallSourceType tomallSourceType = new TomallSourceType("NO_CARRY", 0, "0");
        NO_CARRY = tomallSourceType;
        TomallSourceType tomallSourceType2 = new TomallSourceType("GRASS", 1, ProfileManager.VERSION);
        GRASS = tomallSourceType2;
        TomallSourceType tomallSourceType3 = new TomallSourceType("IMPLICIT_GRASS", 2, "2");
        IMPLICIT_GRASS = tomallSourceType3;
        TomallSourceType tomallSourceType4 = new TomallSourceType("NMIN_GRASS", 3, "3");
        NMIN_GRASS = tomallSourceType4;
        TomallSourceType tomallSourceType5 = new TomallSourceType("SPECIAL_IMPLICIT_GRASS", 4, "4");
        SPECIAL_IMPLICIT_GRASS = tomallSourceType5;
        TomallSourceType tomallSourceType6 = new TomallSourceType("PREDICT_PRODUCT_GRASS", 5, "5");
        PREDICT_PRODUCT_GRASS = tomallSourceType6;
        TomallSourceType[] tomallSourceTypeArr = {tomallSourceType, tomallSourceType2, tomallSourceType3, tomallSourceType4, tomallSourceType5, tomallSourceType6};
        $VALUES = tomallSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tomallSourceTypeArr);
    }

    public static TomallSourceType valueOf(String str) {
        return (TomallSourceType) Enum.valueOf(TomallSourceType.class, str);
    }

    public TomallSourceType(String str, int i, String str2) {
        this.type = str2;
    }
}
