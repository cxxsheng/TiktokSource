package com.ss.android.ugc.aweme.album.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MediaSelectPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaSelectPage[] $VALUES;
    public static final MediaSelectPage ALBUM_PAGE;
    public static final MediaSelectPage ALBUM_SEARCH_PAGE;

    public static EnumEntries<MediaSelectPage> getEntries() {
        return $ENTRIES;
    }

    public static MediaSelectPage[] values() {
        return (MediaSelectPage[]) $VALUES.clone();
    }

    static {
        MediaSelectPage mediaSelectPage = new MediaSelectPage("ALBUM_PAGE", 0);
        ALBUM_PAGE = mediaSelectPage;
        MediaSelectPage mediaSelectPage2 = new MediaSelectPage("ALBUM_SEARCH_PAGE", 1);
        ALBUM_SEARCH_PAGE = mediaSelectPage2;
        MediaSelectPage[] mediaSelectPageArr = {mediaSelectPage, mediaSelectPage2};
        $VALUES = mediaSelectPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaSelectPageArr);
    }

    public static MediaSelectPage valueOf(String str) {
        return (MediaSelectPage) Enum.valueOf(MediaSelectPage.class, str);
    }

    public MediaSelectPage(String str, int i) {
    }
}
