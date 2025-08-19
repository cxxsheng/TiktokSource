package com.ss.android.ugc.aweme.miniluna.playlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MiniLunaQueueName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MiniLunaQueueName[] $VALUES;
    public static final MiniLunaQueueName ADD_SONG_LIST;
    public static final MiniLunaQueueName DOUYIN_FAVORITE_TRACK_PLAYLIST;
    public static final MiniLunaQueueName FAVORITE_TRACK_PLAYLIST;
    public static final MiniLunaQueueName FEED_FRIEND_PLAYLIST;
    public static final MiniLunaQueueName FEED_LISTEN_ALBUM;
    public static final MiniLunaQueueName FEED_TODAY_PLAYLIST;
    public static final MiniLunaQueueName LATER_LISTEN_PLAYLIST;
    public static final MiniLunaQueueName MINI_DAILY_PLAYLIST;
    public static final MiniLunaQueueName OTHER_PLAYLIST;
    public static final MiniLunaQueueName PUBLISHER_STAR_SINGLE_SONG;
    public static final MiniLunaQueueName SELF_PLAYLIST;
    public final String value;

    public static EnumEntries<MiniLunaQueueName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MiniLunaQueueName[] values() {
        return (MiniLunaQueueName[]) $VALUES.clone();
    }

    static {
        MiniLunaQueueName miniLunaQueueName = new MiniLunaQueueName("DOUYIN_FAVORITE_TRACK_PLAYLIST", 0, "douyin_favorite_track_playlist");
        DOUYIN_FAVORITE_TRACK_PLAYLIST = miniLunaQueueName;
        MiniLunaQueueName miniLunaQueueName2 = new MiniLunaQueueName("FAVORITE_TRACK_PLAYLIST", 1, "favorite_track_playlist");
        FAVORITE_TRACK_PLAYLIST = miniLunaQueueName2;
        MiniLunaQueueName miniLunaQueueName3 = new MiniLunaQueueName("SELF_PLAYLIST", 2, "self_playlist");
        SELF_PLAYLIST = miniLunaQueueName3;
        MiniLunaQueueName miniLunaQueueName4 = new MiniLunaQueueName("OTHER_PLAYLIST", 3, "other_playlist");
        OTHER_PLAYLIST = miniLunaQueueName4;
        MiniLunaQueueName miniLunaQueueName5 = new MiniLunaQueueName("ADD_SONG_LIST", 4, "add_song_list");
        ADD_SONG_LIST = miniLunaQueueName5;
        MiniLunaQueueName miniLunaQueueName6 = new MiniLunaQueueName("LATER_LISTEN_PLAYLIST", 5, "later_listen");
        LATER_LISTEN_PLAYLIST = miniLunaQueueName6;
        MiniLunaQueueName miniLunaQueueName7 = new MiniLunaQueueName("PUBLISHER_STAR_SINGLE_SONG", 6, "publisher_star_single_song");
        PUBLISHER_STAR_SINGLE_SONG = miniLunaQueueName7;
        MiniLunaQueueName miniLunaQueueName8 = new MiniLunaQueueName("FEED_TODAY_PLAYLIST", 7, "feed_today_playlist");
        FEED_TODAY_PLAYLIST = miniLunaQueueName8;
        MiniLunaQueueName miniLunaQueueName9 = new MiniLunaQueueName("FEED_LISTEN_ALBUM", 8, "feed_listen_album");
        FEED_LISTEN_ALBUM = miniLunaQueueName9;
        MiniLunaQueueName miniLunaQueueName10 = new MiniLunaQueueName("MINI_DAILY_PLAYLIST", 9, "mini_daily_playlist");
        MINI_DAILY_PLAYLIST = miniLunaQueueName10;
        MiniLunaQueueName miniLunaQueueName11 = new MiniLunaQueueName("FEED_FRIEND_PLAYLIST", 10, "feed_friend_playlist");
        FEED_FRIEND_PLAYLIST = miniLunaQueueName11;
        MiniLunaQueueName[] miniLunaQueueNameArr = {miniLunaQueueName, miniLunaQueueName2, miniLunaQueueName3, miniLunaQueueName4, miniLunaQueueName5, miniLunaQueueName6, miniLunaQueueName7, miniLunaQueueName8, miniLunaQueueName9, miniLunaQueueName10, miniLunaQueueName11};
        $VALUES = miniLunaQueueNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(miniLunaQueueNameArr);
    }

    public static MiniLunaQueueName valueOf(String str) {
        return (MiniLunaQueueName) Enum.valueOf(MiniLunaQueueName.class, str);
    }

    public MiniLunaQueueName(String str, int i, String str2) {
        this.value = str2;
    }
}
