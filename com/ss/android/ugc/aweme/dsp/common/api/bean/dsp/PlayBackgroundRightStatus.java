package com.ss.android.ugc.aweme.dsp.common.api.bean.dsp;

import X.C2195071Aoo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlayBackgroundRightStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayBackgroundRightStatus[] $VALUES;
    public static final C2195071Aoo Companion;
    public static final PlayBackgroundRightStatus HAS_BACKGROUND_PLAY_COPYRIGHT;
    public static final PlayBackgroundRightStatus HAS_FOREGROUND_PLAY_COPYRIGHT;
    public final boolean canPlayBackground;

    public static EnumEntries<PlayBackgroundRightStatus> getEntries() {
        return $ENTRIES;
    }

    public final boolean getCanPlayBackground() {
        return this.canPlayBackground;
    }

    public final boolean canPlayBackground() {
        if (this == HAS_BACKGROUND_PLAY_COPYRIGHT) {
            return true;
        }
        return false;
    }

    public static PlayBackgroundRightStatus[] values() {
        return (PlayBackgroundRightStatus[]) $VALUES.clone();
    }

    static {
        PlayBackgroundRightStatus playBackgroundRightStatus = new PlayBackgroundRightStatus("HAS_BACKGROUND_PLAY_COPYRIGHT", 0, true);
        HAS_BACKGROUND_PLAY_COPYRIGHT = playBackgroundRightStatus;
        PlayBackgroundRightStatus playBackgroundRightStatus2 = new PlayBackgroundRightStatus("HAS_FOREGROUND_PLAY_COPYRIGHT", 1, false);
        HAS_FOREGROUND_PLAY_COPYRIGHT = playBackgroundRightStatus2;
        PlayBackgroundRightStatus[] playBackgroundRightStatusArr = {playBackgroundRightStatus, playBackgroundRightStatus2};
        $VALUES = playBackgroundRightStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playBackgroundRightStatusArr);
        Companion = new C2195071Aoo();
    }

    public static PlayBackgroundRightStatus valueOf(String str) {
        return (PlayBackgroundRightStatus) Enum.valueOf(PlayBackgroundRightStatus.class, str);
    }

    public PlayBackgroundRightStatus(String str, int i, boolean z) {
        this.canPlayBackground = z;
    }
}
