package com.ss.android.ugc.aweme.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class ItemBeautyDownloadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemBeautyDownloadState[] $VALUES;
    public static final ItemBeautyDownloadState DOWNLOADED;
    public static final ItemBeautyDownloadState DOWNLOADING;
    public static final ItemBeautyDownloadState NOT_DOWNLOADED;

    public static EnumEntries<ItemBeautyDownloadState> getEntries() {
        return $ENTRIES;
    }

    public static ItemBeautyDownloadState[] values() {
        return (ItemBeautyDownloadState[]) $VALUES.clone();
    }

    static {
        ItemBeautyDownloadState itemBeautyDownloadState = new ItemBeautyDownloadState("NOT_DOWNLOADED", 0);
        NOT_DOWNLOADED = itemBeautyDownloadState;
        ItemBeautyDownloadState itemBeautyDownloadState2 = new ItemBeautyDownloadState("DOWNLOADING", 1);
        DOWNLOADING = itemBeautyDownloadState2;
        ItemBeautyDownloadState itemBeautyDownloadState3 = new ItemBeautyDownloadState("DOWNLOADED", 2);
        DOWNLOADED = itemBeautyDownloadState3;
        ItemBeautyDownloadState[] itemBeautyDownloadStateArr = {itemBeautyDownloadState, itemBeautyDownloadState2, itemBeautyDownloadState3};
        $VALUES = itemBeautyDownloadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemBeautyDownloadStateArr);
    }

    public static ItemBeautyDownloadState valueOf(String str) {
        return (ItemBeautyDownloadState) Enum.valueOf(ItemBeautyDownloadState.class, str);
    }

    public ItemBeautyDownloadState(String str, int i) {
    }
}
