package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class NearbyUgcDetailBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUgcDetailBizType[] $VALUES;
    public static final NearbyUgcDetailBizType COMMON;
    public static final NearbyUgcDetailBizType UGC_HOT_DEPLOY;
    public static final NearbyUgcDetailBizType UGC_HOT_RANK;
    public final String str;

    public static EnumEntries<NearbyUgcDetailBizType> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static NearbyUgcDetailBizType[] values() {
        return (NearbyUgcDetailBizType[]) $VALUES.clone();
    }

    static {
        NearbyUgcDetailBizType nearbyUgcDetailBizType = new NearbyUgcDetailBizType("COMMON", 0, "common");
        COMMON = nearbyUgcDetailBizType;
        NearbyUgcDetailBizType nearbyUgcDetailBizType2 = new NearbyUgcDetailBizType("UGC_HOT_RANK", 1, "ugc_hot_rank");
        UGC_HOT_RANK = nearbyUgcDetailBizType2;
        NearbyUgcDetailBizType nearbyUgcDetailBizType3 = new NearbyUgcDetailBizType("UGC_HOT_DEPLOY", 2, "ugc_hot_deploy");
        UGC_HOT_DEPLOY = nearbyUgcDetailBizType3;
        NearbyUgcDetailBizType[] nearbyUgcDetailBizTypeArr = {nearbyUgcDetailBizType, nearbyUgcDetailBizType2, nearbyUgcDetailBizType3};
        $VALUES = nearbyUgcDetailBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUgcDetailBizTypeArr);
    }

    public static NearbyUgcDetailBizType valueOf(String str) {
        return (NearbyUgcDetailBizType) Enum.valueOf(NearbyUgcDetailBizType.class, str);
    }

    public NearbyUgcDetailBizType(String str, int i, String str2) {
        this.str = str2;
    }
}
