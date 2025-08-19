package com.ss.android.ugc.aweme.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MusicCoverUnavailableReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicCoverUnavailableReason[] $VALUES;
    public static final MusicCoverUnavailableReason ADVER;
    public static final MusicCoverUnavailableReason ADVER_COMPETITION;
    public static final MusicCoverUnavailableReason ADVER_FAKE_ACCOUNT;
    public static final MusicCoverUnavailableReason ADVER_FAKE_ACCOUNT_SPECIAL_AD;
    public static final MusicCoverUnavailableReason ADVER_NON_NATIVE;
    public static final MusicCoverUnavailableReason ADVER_OFFLINE;
    public static final MusicCoverUnavailableReason ADVER_VIDEO;
    public static final MusicCoverUnavailableReason AUTHORITY_REASON_FRIEND_VISIBLE;
    public static final MusicCoverUnavailableReason AUTHORITY_REASON_NO_COPYRIGHT;
    public static final MusicCoverUnavailableReason CREATION_MUSIC;
    public static final MusicCoverUnavailableReason ENABLE;
    public static final MusicCoverUnavailableReason LIVE_PLAYBACK;
    public static final MusicCoverUnavailableReason MUSIC_CARD_NOT_ALLOW_MUSIC;
    public static final MusicCoverUnavailableReason MUSIC_OFFLINE;
    public static final MusicCoverUnavailableReason NOT_AGREE;
    public static final MusicCoverUnavailableReason NO_MUSIC_URL;
    public static final MusicCoverUnavailableReason NO_SOUND;
    public static final MusicCoverUnavailableReason OTHERS;
    public static final MusicCoverUnavailableReason OTHERS_NOT_ALLOW_MUSIC;
    public static final MusicCoverUnavailableReason OTHERS_NO_SOUND;
    public static final MusicCoverUnavailableReason OTHERS_VIDEO_CANNOT_PLAY;
    public static final MusicCoverUnavailableReason PUMPING_FAILED;
    public static final MusicCoverUnavailableReason PUMPING_FAILED_NO_MUSIC;
    public static final MusicCoverUnavailableReason SERVER;
    public static final MusicCoverUnavailableReason SERVER_ACCOUNT_BAN;
    public static final MusicCoverUnavailableReason SERVER_MUSIC_OFFLINE;
    public static final MusicCoverUnavailableReason SERVER_POLITICAL_REVIEW_OFFLINE;
    public final String reason;

    public static EnumEntries<MusicCoverUnavailableReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static MusicCoverUnavailableReason[] values() {
        return (MusicCoverUnavailableReason[]) $VALUES.clone();
    }

    static {
        MusicCoverUnavailableReason musicCoverUnavailableReason = new MusicCoverUnavailableReason("SERVER", 0, "server");
        SERVER = musicCoverUnavailableReason;
        MusicCoverUnavailableReason musicCoverUnavailableReason2 = new MusicCoverUnavailableReason("SERVER_MUSIC_OFFLINE", 1, "server_music_offline");
        SERVER_MUSIC_OFFLINE = musicCoverUnavailableReason2;
        MusicCoverUnavailableReason musicCoverUnavailableReason3 = new MusicCoverUnavailableReason("SERVER_POLITICAL_REVIEW_OFFLINE", 2, "political_review_offline");
        SERVER_POLITICAL_REVIEW_OFFLINE = musicCoverUnavailableReason3;
        MusicCoverUnavailableReason musicCoverUnavailableReason4 = new MusicCoverUnavailableReason("SERVER_ACCOUNT_BAN", 3, "server_account_ban");
        SERVER_ACCOUNT_BAN = musicCoverUnavailableReason4;
        MusicCoverUnavailableReason musicCoverUnavailableReason5 = new MusicCoverUnavailableReason("PUMPING_FAILED", 4, "pumping_failed");
        PUMPING_FAILED = musicCoverUnavailableReason5;
        MusicCoverUnavailableReason musicCoverUnavailableReason6 = new MusicCoverUnavailableReason("PUMPING_FAILED_NO_MUSIC", 5, "pumping_failed");
        PUMPING_FAILED_NO_MUSIC = musicCoverUnavailableReason6;
        MusicCoverUnavailableReason musicCoverUnavailableReason7 = new MusicCoverUnavailableReason("NOT_AGREE", 6, "not_agree");
        NOT_AGREE = musicCoverUnavailableReason7;
        MusicCoverUnavailableReason musicCoverUnavailableReason8 = new MusicCoverUnavailableReason("LIVE_PLAYBACK", 7, "live_playback");
        LIVE_PLAYBACK = musicCoverUnavailableReason8;
        MusicCoverUnavailableReason musicCoverUnavailableReason9 = new MusicCoverUnavailableReason("ADVER_NON_NATIVE", 8, "adver");
        ADVER_NON_NATIVE = musicCoverUnavailableReason9;
        MusicCoverUnavailableReason musicCoverUnavailableReason10 = new MusicCoverUnavailableReason("ADVER_VIDEO", 9, "adver");
        ADVER_VIDEO = musicCoverUnavailableReason10;
        MusicCoverUnavailableReason musicCoverUnavailableReason11 = new MusicCoverUnavailableReason("ADVER_COMPETITION", 10, "adver");
        ADVER_COMPETITION = musicCoverUnavailableReason11;
        MusicCoverUnavailableReason musicCoverUnavailableReason12 = new MusicCoverUnavailableReason("ADVER_FAKE_ACCOUNT", 11, "adver");
        ADVER_FAKE_ACCOUNT = musicCoverUnavailableReason12;
        MusicCoverUnavailableReason musicCoverUnavailableReason13 = new MusicCoverUnavailableReason("ADVER_FAKE_ACCOUNT_SPECIAL_AD", 12, "adver");
        ADVER_FAKE_ACCOUNT_SPECIAL_AD = musicCoverUnavailableReason13;
        MusicCoverUnavailableReason musicCoverUnavailableReason14 = new MusicCoverUnavailableReason("ADVER", 13, "adver");
        ADVER = musicCoverUnavailableReason14;
        MusicCoverUnavailableReason musicCoverUnavailableReason15 = new MusicCoverUnavailableReason("ADVER_OFFLINE", 14, "adver_offline");
        ADVER_OFFLINE = musicCoverUnavailableReason15;
        MusicCoverUnavailableReason musicCoverUnavailableReason16 = new MusicCoverUnavailableReason("NO_SOUND", 15, "no_sound");
        NO_SOUND = musicCoverUnavailableReason16;
        MusicCoverUnavailableReason musicCoverUnavailableReason17 = new MusicCoverUnavailableReason("OTHERS_NO_SOUND", 16, "no_sound");
        OTHERS_NO_SOUND = musicCoverUnavailableReason17;
        MusicCoverUnavailableReason musicCoverUnavailableReason18 = new MusicCoverUnavailableReason("AUTHORITY_REASON_FRIEND_VISIBLE", 17, "authority_reason");
        AUTHORITY_REASON_FRIEND_VISIBLE = musicCoverUnavailableReason18;
        MusicCoverUnavailableReason musicCoverUnavailableReason19 = new MusicCoverUnavailableReason("AUTHORITY_REASON_NO_COPYRIGHT", 18, "authority_reason");
        AUTHORITY_REASON_NO_COPYRIGHT = musicCoverUnavailableReason19;
        MusicCoverUnavailableReason musicCoverUnavailableReason20 = new MusicCoverUnavailableReason("MUSIC_OFFLINE", 19, "music_offline");
        MUSIC_OFFLINE = musicCoverUnavailableReason20;
        MusicCoverUnavailableReason musicCoverUnavailableReason21 = new MusicCoverUnavailableReason("NO_MUSIC_URL", 20, "no_url");
        NO_MUSIC_URL = musicCoverUnavailableReason21;
        MusicCoverUnavailableReason musicCoverUnavailableReason22 = new MusicCoverUnavailableReason("MUSIC_CARD_NOT_ALLOW_MUSIC", 21, "music_card_reason");
        MUSIC_CARD_NOT_ALLOW_MUSIC = musicCoverUnavailableReason22;
        MusicCoverUnavailableReason musicCoverUnavailableReason23 = new MusicCoverUnavailableReason("OTHERS_VIDEO_CANNOT_PLAY", 22, "other");
        OTHERS_VIDEO_CANNOT_PLAY = musicCoverUnavailableReason23;
        MusicCoverUnavailableReason musicCoverUnavailableReason24 = new MusicCoverUnavailableReason("OTHERS_NOT_ALLOW_MUSIC", 23, "other");
        OTHERS_NOT_ALLOW_MUSIC = musicCoverUnavailableReason24;
        MusicCoverUnavailableReason musicCoverUnavailableReason25 = new MusicCoverUnavailableReason("OTHERS", 24, "other");
        OTHERS = musicCoverUnavailableReason25;
        MusicCoverUnavailableReason musicCoverUnavailableReason26 = new MusicCoverUnavailableReason("ENABLE", 25, "enable");
        ENABLE = musicCoverUnavailableReason26;
        MusicCoverUnavailableReason musicCoverUnavailableReason27 = new MusicCoverUnavailableReason("CREATION_MUSIC", 26, "creation_music");
        CREATION_MUSIC = musicCoverUnavailableReason27;
        MusicCoverUnavailableReason[] musicCoverUnavailableReasonArr = {musicCoverUnavailableReason, musicCoverUnavailableReason2, musicCoverUnavailableReason3, musicCoverUnavailableReason4, musicCoverUnavailableReason5, musicCoverUnavailableReason6, musicCoverUnavailableReason7, musicCoverUnavailableReason8, musicCoverUnavailableReason9, musicCoverUnavailableReason10, musicCoverUnavailableReason11, musicCoverUnavailableReason12, musicCoverUnavailableReason13, musicCoverUnavailableReason14, musicCoverUnavailableReason15, musicCoverUnavailableReason16, musicCoverUnavailableReason17, musicCoverUnavailableReason18, musicCoverUnavailableReason19, musicCoverUnavailableReason20, musicCoverUnavailableReason21, musicCoverUnavailableReason22, musicCoverUnavailableReason23, musicCoverUnavailableReason24, musicCoverUnavailableReason25, musicCoverUnavailableReason26, musicCoverUnavailableReason27};
        $VALUES = musicCoverUnavailableReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicCoverUnavailableReasonArr);
    }

    public static MusicCoverUnavailableReason valueOf(String str) {
        return (MusicCoverUnavailableReason) Enum.valueOf(MusicCoverUnavailableReason.class, str);
    }

    public MusicCoverUnavailableReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
