package com.bytedance.android.shopping.infeed.data.idl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HeaderBannerItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HeaderBannerItemType[] $VALUES;
    public static final HeaderBannerItemType CoverVideo;
    public static final HeaderBannerItemType Image;
    public static final HeaderBannerItemType LivePlayback;

    public static EnumEntries<HeaderBannerItemType> getEntries() {
        return $ENTRIES;
    }

    public static HeaderBannerItemType[] values() {
        return (HeaderBannerItemType[]) $VALUES.clone();
    }

    static {
        HeaderBannerItemType headerBannerItemType = new HeaderBannerItemType("Image", 0);
        Image = headerBannerItemType;
        HeaderBannerItemType headerBannerItemType2 = new HeaderBannerItemType("LivePlayback", 1);
        LivePlayback = headerBannerItemType2;
        HeaderBannerItemType headerBannerItemType3 = new HeaderBannerItemType("CoverVideo", 2);
        CoverVideo = headerBannerItemType3;
        HeaderBannerItemType[] headerBannerItemTypeArr = {headerBannerItemType, headerBannerItemType2, headerBannerItemType3};
        $VALUES = headerBannerItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(headerBannerItemTypeArr);
    }

    public static HeaderBannerItemType valueOf(String str) {
        return (HeaderBannerItemType) Enum.valueOf(HeaderBannerItemType.class, str);
    }

    public HeaderBannerItemType(String str, int i) {
    }
}
