package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class AdGroupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdGroupType[] $VALUES;
    public static final AdGroupType FEEDS_LIVE;
    public static final AdGroupType LANDING_PAGE;
    public static final AdGroupType VIDEO_LIVE;
    public final int type;

    public static EnumEntries<AdGroupType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AdGroupType[] values() {
        return (AdGroupType[]) $VALUES.clone();
    }

    static {
        AdGroupType adGroupType = new AdGroupType("LANDING_PAGE", 0, 102);
        LANDING_PAGE = adGroupType;
        AdGroupType adGroupType2 = new AdGroupType("VIDEO_LIVE", 1, 303);
        VIDEO_LIVE = adGroupType2;
        AdGroupType adGroupType3 = new AdGroupType("FEEDS_LIVE", 2, 304);
        FEEDS_LIVE = adGroupType3;
        AdGroupType[] adGroupTypeArr = {adGroupType, adGroupType2, adGroupType3};
        $VALUES = adGroupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adGroupTypeArr);
    }

    public static AdGroupType valueOf(String str) {
        return (AdGroupType) Enum.valueOf(AdGroupType.class, str);
    }

    public AdGroupType(String str, int i, int i2) {
        this.type = i2;
    }
}
