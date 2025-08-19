package com.ss.android.ugc.aweme.trends.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class MusicCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicCardStatus[] $VALUES;
    public static final MusicCardStatus BIND;
    public static final MusicCardStatus LOADING;
    public static final MusicCardStatus NONE;
    public static final MusicCardStatus PRE_BIND;

    public static EnumEntries<MusicCardStatus> getEntries() {
        return $ENTRIES;
    }

    public static MusicCardStatus[] values() {
        return (MusicCardStatus[]) $VALUES.clone();
    }

    static {
        MusicCardStatus musicCardStatus = new MusicCardStatus("NONE", 0);
        NONE = musicCardStatus;
        MusicCardStatus musicCardStatus2 = new MusicCardStatus("LOADING", 1);
        LOADING = musicCardStatus2;
        MusicCardStatus musicCardStatus3 = new MusicCardStatus("PRE_BIND", 2);
        PRE_BIND = musicCardStatus3;
        MusicCardStatus musicCardStatus4 = new MusicCardStatus("BIND", 3);
        BIND = musicCardStatus4;
        MusicCardStatus[] musicCardStatusArr = {musicCardStatus, musicCardStatus2, musicCardStatus3, musicCardStatus4};
        $VALUES = musicCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicCardStatusArr);
    }

    public static MusicCardStatus valueOf(String str) {
        return (MusicCardStatus) Enum.valueOf(MusicCardStatus.class, str);
    }

    public MusicCardStatus(String str, int i) {
    }
}
