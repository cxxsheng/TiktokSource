package com.ss.android.ugc.aweme.search.ai.commonbiz.tts;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayStatus[] $VALUES;
    public static final PlayStatus CAN_PLAY;
    public static final PlayStatus IDLED;
    public static final PlayStatus PAUSED;

    public static EnumEntries<PlayStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlayStatus[] values() {
        return (PlayStatus[]) $VALUES.clone();
    }

    static {
        PlayStatus playStatus = new PlayStatus("CAN_PLAY", 0);
        CAN_PLAY = playStatus;
        PlayStatus playStatus2 = new PlayStatus("PAUSED", 1);
        PAUSED = playStatus2;
        PlayStatus playStatus3 = new PlayStatus("IDLED", 2);
        IDLED = playStatus3;
        PlayStatus[] playStatusArr = {playStatus, playStatus2, playStatus3};
        $VALUES = playStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playStatusArr);
    }

    public static PlayStatus valueOf(String str) {
        return (PlayStatus) Enum.valueOf(PlayStatus.class, str);
    }

    public PlayStatus(String str, int i) {
    }
}
