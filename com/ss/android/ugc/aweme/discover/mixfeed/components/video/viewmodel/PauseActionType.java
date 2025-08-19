package com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PauseActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PauseActionType[] $VALUES;
    public static final PauseActionType AUTO_PAUSE;
    public static final PauseActionType FORCE_PAUSE;
    public static final PauseActionType MANUAL_PAUSE;

    public static EnumEntries<PauseActionType> getEntries() {
        return $ENTRIES;
    }

    public static PauseActionType[] values() {
        return (PauseActionType[]) $VALUES.clone();
    }

    static {
        PauseActionType pauseActionType = new PauseActionType("AUTO_PAUSE", 0);
        AUTO_PAUSE = pauseActionType;
        PauseActionType pauseActionType2 = new PauseActionType("FORCE_PAUSE", 1);
        FORCE_PAUSE = pauseActionType2;
        PauseActionType pauseActionType3 = new PauseActionType("MANUAL_PAUSE", 2);
        MANUAL_PAUSE = pauseActionType3;
        PauseActionType[] pauseActionTypeArr = {pauseActionType, pauseActionType2, pauseActionType3};
        $VALUES = pauseActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pauseActionTypeArr);
    }

    public static PauseActionType valueOf(String str) {
        return (PauseActionType) Enum.valueOf(PauseActionType.class, str);
    }

    public PauseActionType(String str, int i) {
    }
}
