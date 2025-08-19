package com.bytedance.android.shopping.store.hybridproduct.holder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PlayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayStatus[] $VALUES;
    public static final PlayStatus FINISH;
    public static final PlayStatus PAUSE;
    public static final PlayStatus PLAY;
    public static final PlayStatus READY;
    public static final PlayStatus STOP;
    public final String status;

    public static EnumEntries<PlayStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static PlayStatus[] values() {
        return (PlayStatus[]) $VALUES.clone();
    }

    static {
        PlayStatus playStatus = new PlayStatus("PLAY", 0, "play");
        PLAY = playStatus;
        PlayStatus playStatus2 = new PlayStatus("STOP", 1, "stop");
        STOP = playStatus2;
        PlayStatus playStatus3 = new PlayStatus("PAUSE", 2, "pause");
        PAUSE = playStatus3;
        PlayStatus playStatus4 = new PlayStatus("READY", 3, "ready");
        READY = playStatus4;
        PlayStatus playStatus5 = new PlayStatus("FINISH", 4, "finish");
        FINISH = playStatus5;
        PlayStatus[] playStatusArr = {playStatus, playStatus2, playStatus3, playStatus4, playStatus5};
        $VALUES = playStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playStatusArr);
    }

    public static PlayStatus valueOf(String str) {
        return (PlayStatus) Enum.valueOf(PlayStatus.class, str);
    }

    public PlayStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
