package com.ss.android.ugc.aweme.bizmodule.common.innerpush.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class TopBannerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopBannerType[] $VALUES;
    public static final TopBannerType LIVE;
    public final int type = 1;

    public static EnumEntries<TopBannerType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TopBannerType[] values() {
        return (TopBannerType[]) $VALUES.clone();
    }

    static {
        TopBannerType topBannerType = new TopBannerType();
        LIVE = topBannerType;
        TopBannerType[] topBannerTypeArr = {topBannerType};
        $VALUES = topBannerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topBannerTypeArr);
    }

    public static TopBannerType valueOf(String str) {
        return (TopBannerType) Enum.valueOf(TopBannerType.class, str);
    }
}
