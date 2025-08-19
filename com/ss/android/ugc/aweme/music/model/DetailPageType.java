package com.ss.android.ugc.aweme.music.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DetailPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailPageType[] $VALUES;
    public static final DetailPageType MUSIC_DETAIL_PAGE;
    public static final DetailPageType TENDS_DETAIL_PAGE;

    public static EnumEntries<DetailPageType> getEntries() {
        return $ENTRIES;
    }

    public static DetailPageType[] values() {
        return (DetailPageType[]) $VALUES.clone();
    }

    static {
        DetailPageType detailPageType = new DetailPageType("MUSIC_DETAIL_PAGE", 0);
        MUSIC_DETAIL_PAGE = detailPageType;
        DetailPageType detailPageType2 = new DetailPageType("TENDS_DETAIL_PAGE", 1);
        TENDS_DETAIL_PAGE = detailPageType2;
        DetailPageType[] detailPageTypeArr = {detailPageType, detailPageType2};
        $VALUES = detailPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailPageTypeArr);
    }

    public static DetailPageType valueOf(String str) {
        return (DetailPageType) Enum.valueOf(DetailPageType.class, str);
    }

    public DetailPageType(String str, int i) {
    }
}
