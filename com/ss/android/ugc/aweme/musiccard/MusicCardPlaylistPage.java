package com.ss.android.ugc.aweme.musiccard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MusicCardPlaylistPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicCardPlaylistPage[] $VALUES;
    public static final MusicCardPlaylistPage PAGE_FEED_ALBUM;
    public static final MusicCardPlaylistPage PAGE_FEED_FRIEND_PLAYLIST;
    public static final MusicCardPlaylistPage PAGE_FEED_LATER_LISTEN_POP;
    public static final MusicCardPlaylistPage PAGE_FEED_LIKE_POP;
    public static final MusicCardPlaylistPage PAGE_FEED_TODAY_PLAYLIST;
    public final String page;

    public static EnumEntries<MusicCardPlaylistPage> getEntries() {
        return $ENTRIES;
    }

    public final String getPage() {
        return this.page;
    }

    public static MusicCardPlaylistPage[] values() {
        return (MusicCardPlaylistPage[]) $VALUES.clone();
    }

    static {
        MusicCardPlaylistPage musicCardPlaylistPage = new MusicCardPlaylistPage("PAGE_FEED_LIKE_POP", 0, "feed_like_pop");
        PAGE_FEED_LIKE_POP = musicCardPlaylistPage;
        MusicCardPlaylistPage musicCardPlaylistPage2 = new MusicCardPlaylistPage("PAGE_FEED_LATER_LISTEN_POP", 1, "feed_later_listen_pop");
        PAGE_FEED_LATER_LISTEN_POP = musicCardPlaylistPage2;
        MusicCardPlaylistPage musicCardPlaylistPage3 = new MusicCardPlaylistPage("PAGE_FEED_TODAY_PLAYLIST", 2, "feed_today_playlist");
        PAGE_FEED_TODAY_PLAYLIST = musicCardPlaylistPage3;
        MusicCardPlaylistPage musicCardPlaylistPage4 = new MusicCardPlaylistPage("PAGE_FEED_ALBUM", 3, "feed_listen_album");
        PAGE_FEED_ALBUM = musicCardPlaylistPage4;
        MusicCardPlaylistPage musicCardPlaylistPage5 = new MusicCardPlaylistPage("PAGE_FEED_FRIEND_PLAYLIST", 4, "feed_friend_playlist");
        PAGE_FEED_FRIEND_PLAYLIST = musicCardPlaylistPage5;
        MusicCardPlaylistPage[] musicCardPlaylistPageArr = {musicCardPlaylistPage, musicCardPlaylistPage2, musicCardPlaylistPage3, musicCardPlaylistPage4, musicCardPlaylistPage5};
        $VALUES = musicCardPlaylistPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicCardPlaylistPageArr);
    }

    public static MusicCardPlaylistPage valueOf(String str) {
        return (MusicCardPlaylistPage) Enum.valueOf(MusicCardPlaylistPage.class, str);
    }

    public MusicCardPlaylistPage(String str, int i, String str2) {
        this.page = str2;
    }
}
