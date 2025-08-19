package com.ss.android.ugc.tools.infosticker.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class SearchStickerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchStickerState[] $VALUES;
    public static final SearchStickerState SEARCH_STICKER_STICKER_DOWNLOADING;
    public static final SearchStickerState SEARCH_STICKER_STICKER_DOWNLOAD_FAILED;
    public static final SearchStickerState SEARCH_STICKER_STICKER_DOWNLOAD_SUCCESS;
    public static final SearchStickerState SEARCH_STICKER_STICKER_NOT_DOWNLOAD;
    public static final SearchStickerState SEARCH_STICKER_STICKER_UNKNOWN;

    public static EnumEntries<SearchStickerState> getEntries() {
        return $ENTRIES;
    }

    public static SearchStickerState[] values() {
        return (SearchStickerState[]) $VALUES.clone();
    }

    static {
        SearchStickerState searchStickerState = new SearchStickerState("SEARCH_STICKER_STICKER_UNKNOWN", 0);
        SEARCH_STICKER_STICKER_UNKNOWN = searchStickerState;
        SearchStickerState searchStickerState2 = new SearchStickerState("SEARCH_STICKER_STICKER_NOT_DOWNLOAD", 1);
        SEARCH_STICKER_STICKER_NOT_DOWNLOAD = searchStickerState2;
        SearchStickerState searchStickerState3 = new SearchStickerState("SEARCH_STICKER_STICKER_DOWNLOADING", 2);
        SEARCH_STICKER_STICKER_DOWNLOADING = searchStickerState3;
        SearchStickerState searchStickerState4 = new SearchStickerState("SEARCH_STICKER_STICKER_DOWNLOAD_SUCCESS", 3);
        SEARCH_STICKER_STICKER_DOWNLOAD_SUCCESS = searchStickerState4;
        SearchStickerState searchStickerState5 = new SearchStickerState("SEARCH_STICKER_STICKER_DOWNLOAD_FAILED", 4);
        SEARCH_STICKER_STICKER_DOWNLOAD_FAILED = searchStickerState5;
        SearchStickerState[] searchStickerStateArr = {searchStickerState, searchStickerState2, searchStickerState3, searchStickerState4, searchStickerState5};
        $VALUES = searchStickerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchStickerStateArr);
    }

    public static SearchStickerState valueOf(String str) {
        return (SearchStickerState) Enum.valueOf(SearchStickerState.class, str);
    }

    public SearchStickerState(String str, int i) {
    }
}
