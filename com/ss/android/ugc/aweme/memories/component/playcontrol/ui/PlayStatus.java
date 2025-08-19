package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayStatus[] $VALUES;
    public static final PlayStatus PLAY;
    public static final PlayStatus STOP;

    public static EnumEntries<PlayStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlayStatus[] values() {
        return (PlayStatus[]) $VALUES.clone();
    }

    static {
        PlayStatus playStatus = new PlayStatus("STOP", 0);
        STOP = playStatus;
        PlayStatus playStatus2 = new PlayStatus("PLAY", 1);
        PLAY = playStatus2;
        PlayStatus[] playStatusArr = {playStatus, playStatus2};
        $VALUES = playStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playStatusArr);
    }

    public static PlayStatus valueOf(String str) {
        return (PlayStatus) Enum.valueOf(PlayStatus.class, str);
    }

    public PlayStatus(String str, int i) {
    }
}
