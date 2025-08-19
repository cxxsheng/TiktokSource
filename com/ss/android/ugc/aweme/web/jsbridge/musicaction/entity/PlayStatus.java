package com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayStatus[] $VALUES;
    public static final PlayStatus FAIL;
    public static final PlayStatus FINISH;
    public static final PlayStatus INIT;
    public static final PlayStatus INITED;
    public static final PlayStatus LOADING;
    public static final PlayStatus PAUSE;
    public static final PlayStatus PLAYING;
    public static final PlayStatus STOP;
    public final String value;

    public static EnumEntries<PlayStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlayStatus[] values() {
        return (PlayStatus[]) $VALUES.clone();
    }

    static {
        PlayStatus playStatus = new PlayStatus("INIT", 0, "init");
        INIT = playStatus;
        PlayStatus playStatus2 = new PlayStatus("INITED", 1, "inited");
        INITED = playStatus2;
        PlayStatus playStatus3 = new PlayStatus("LOADING", 2, "loading");
        LOADING = playStatus3;
        PlayStatus playStatus4 = new PlayStatus("PLAYING", 3, "playing");
        PLAYING = playStatus4;
        PlayStatus playStatus5 = new PlayStatus("PAUSE", 4, "pause");
        PAUSE = playStatus5;
        PlayStatus playStatus6 = new PlayStatus("FINISH", 5, "finish");
        FINISH = playStatus6;
        PlayStatus playStatus7 = new PlayStatus("STOP", 6, "stop");
        STOP = playStatus7;
        PlayStatus playStatus8 = new PlayStatus("FAIL", 7, "fail");
        FAIL = playStatus8;
        PlayStatus[] playStatusArr = {playStatus, playStatus2, playStatus3, playStatus4, playStatus5, playStatus6, playStatus7, playStatus8};
        $VALUES = playStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playStatusArr);
    }

    public static PlayStatus valueOf(String str) {
        return (PlayStatus) Enum.valueOf(PlayStatus.class, str);
    }

    public PlayStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
