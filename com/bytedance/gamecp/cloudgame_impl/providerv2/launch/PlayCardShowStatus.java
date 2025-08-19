package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayCardShowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayCardShowStatus[] $VALUES;
    public static final PlayCardShowStatus HIDE;
    public static final PlayCardShowStatus SHOW;
    public static final PlayCardShowStatus WAIT_SHOW;

    public static EnumEntries<PlayCardShowStatus> getEntries() {
        return $ENTRIES;
    }

    public static PlayCardShowStatus[] values() {
        return (PlayCardShowStatus[]) $VALUES.clone();
    }

    static {
        PlayCardShowStatus playCardShowStatus = new PlayCardShowStatus("HIDE", 0);
        HIDE = playCardShowStatus;
        PlayCardShowStatus playCardShowStatus2 = new PlayCardShowStatus("WAIT_SHOW", 1);
        WAIT_SHOW = playCardShowStatus2;
        PlayCardShowStatus playCardShowStatus3 = new PlayCardShowStatus("SHOW", 2);
        SHOW = playCardShowStatus3;
        PlayCardShowStatus[] playCardShowStatusArr = {playCardShowStatus, playCardShowStatus2, playCardShowStatus3};
        $VALUES = playCardShowStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playCardShowStatusArr);
    }

    public static PlayCardShowStatus valueOf(String str) {
        return (PlayCardShowStatus) Enum.valueOf(PlayCardShowStatus.class, str);
    }

    public PlayCardShowStatus(String str, int i) {
    }
}
