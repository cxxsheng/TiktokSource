package com.ss.android.ugc.aweme.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MusicCoverUnavailableType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicCoverUnavailableType[] $VALUES;
    public static final MusicCoverUnavailableType ACCOUNT_BAN;
    public static final MusicCoverUnavailableType ADVER;
    public static final MusicCoverUnavailableType APOLITICAL_REVIEW_OFFLINE;
    public static final MusicCoverUnavailableType AUDIO_ILTERING;
    public static final MusicCoverUnavailableType AUTHORITY_REASON;
    public static final MusicCoverUnavailableType COPYRIGHT_OFFLINE;
    public static final MusicCoverUnavailableType CREATION_MUSIC;
    public static final MusicCoverUnavailableType LIVE_PLAYBACK;
    public static final MusicCoverUnavailableType NOT_AGREE;
    public static final MusicCoverUnavailableType NO_SOUND;
    public static final MusicCoverUnavailableType OTHER;
    public static final MusicCoverUnavailableType OTHER_OFFLINE;
    public static final MusicCoverUnavailableType POLITICAL_REVIEW_OFFLINE;
    public static final MusicCoverUnavailableType PUMPING_FAILED;
    public static final MusicCoverUnavailableType RPC_REQUEST_FAILED;
    public final int type;

    public static EnumEntries<MusicCoverUnavailableType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MusicCoverUnavailableType[] values() {
        return (MusicCoverUnavailableType[]) $VALUES.clone();
    }

    static {
        MusicCoverUnavailableType musicCoverUnavailableType = new MusicCoverUnavailableType("NO_SOUND", 0, 1);
        NO_SOUND = musicCoverUnavailableType;
        MusicCoverUnavailableType musicCoverUnavailableType2 = new MusicCoverUnavailableType("AUTHORITY_REASON", 1, 2);
        AUTHORITY_REASON = musicCoverUnavailableType2;
        MusicCoverUnavailableType musicCoverUnavailableType3 = new MusicCoverUnavailableType("LIVE_PLAYBACK", 2, 3);
        LIVE_PLAYBACK = musicCoverUnavailableType3;
        MusicCoverUnavailableType musicCoverUnavailableType4 = new MusicCoverUnavailableType("AUDIO_ILTERING", 3, 4);
        AUDIO_ILTERING = musicCoverUnavailableType4;
        MusicCoverUnavailableType musicCoverUnavailableType5 = new MusicCoverUnavailableType("RPC_REQUEST_FAILED", 4, 5);
        RPC_REQUEST_FAILED = musicCoverUnavailableType5;
        MusicCoverUnavailableType musicCoverUnavailableType6 = new MusicCoverUnavailableType("COPYRIGHT_OFFLINE", 5, 6);
        COPYRIGHT_OFFLINE = musicCoverUnavailableType6;
        MusicCoverUnavailableType musicCoverUnavailableType7 = new MusicCoverUnavailableType("APOLITICAL_REVIEW_OFFLINE", 6, 7);
        APOLITICAL_REVIEW_OFFLINE = musicCoverUnavailableType7;
        MusicCoverUnavailableType musicCoverUnavailableType8 = new MusicCoverUnavailableType("POLITICAL_REVIEW_OFFLINE", 7, 8);
        POLITICAL_REVIEW_OFFLINE = musicCoverUnavailableType8;
        MusicCoverUnavailableType musicCoverUnavailableType9 = new MusicCoverUnavailableType("OTHER_OFFLINE", 8, 9);
        OTHER_OFFLINE = musicCoverUnavailableType9;
        MusicCoverUnavailableType musicCoverUnavailableType10 = new MusicCoverUnavailableType("ACCOUNT_BAN", 9, 10);
        ACCOUNT_BAN = musicCoverUnavailableType10;
        MusicCoverUnavailableType musicCoverUnavailableType11 = new MusicCoverUnavailableType("PUMPING_FAILED", 10, 11);
        PUMPING_FAILED = musicCoverUnavailableType11;
        MusicCoverUnavailableType musicCoverUnavailableType12 = new MusicCoverUnavailableType("ADVER", 11, 12);
        ADVER = musicCoverUnavailableType12;
        MusicCoverUnavailableType musicCoverUnavailableType13 = new MusicCoverUnavailableType("NOT_AGREE", 12, 13);
        NOT_AGREE = musicCoverUnavailableType13;
        MusicCoverUnavailableType musicCoverUnavailableType14 = new MusicCoverUnavailableType("OTHER", 13, 14);
        OTHER = musicCoverUnavailableType14;
        MusicCoverUnavailableType musicCoverUnavailableType15 = new MusicCoverUnavailableType("CREATION_MUSIC", 14, 16);
        CREATION_MUSIC = musicCoverUnavailableType15;
        MusicCoverUnavailableType[] musicCoverUnavailableTypeArr = {musicCoverUnavailableType, musicCoverUnavailableType2, musicCoverUnavailableType3, musicCoverUnavailableType4, musicCoverUnavailableType5, musicCoverUnavailableType6, musicCoverUnavailableType7, musicCoverUnavailableType8, musicCoverUnavailableType9, musicCoverUnavailableType10, musicCoverUnavailableType11, musicCoverUnavailableType12, musicCoverUnavailableType13, musicCoverUnavailableType14, musicCoverUnavailableType15};
        $VALUES = musicCoverUnavailableTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicCoverUnavailableTypeArr);
    }

    public static MusicCoverUnavailableType valueOf(String str) {
        return (MusicCoverUnavailableType) Enum.valueOf(MusicCoverUnavailableType.class, str);
    }

    public MusicCoverUnavailableType(String str, int i, int i2) {
        this.type = i2;
    }
}
