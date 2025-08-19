package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class StaggerPlayerStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StaggerPlayerStatus[] $VALUES;
    public static final StaggerPlayerStatus STATE_PAUSE;
    public static final StaggerPlayerStatus STATE_PLAY_COMPLETED_FIRST_TIME;
    public static final StaggerPlayerStatus STATE_PREPARE;
    public static final StaggerPlayerStatus STATE_PREPARED;
    public static final StaggerPlayerStatus STATE_RELEASE;
    public static final StaggerPlayerStatus STATE_RENDER_FIRST_TIME;
    public static final StaggerPlayerStatus STATE_RENDER_READY;
    public static final StaggerPlayerStatus STATE_RESET;
    public static final StaggerPlayerStatus STATE_RESUME;
    public static final StaggerPlayerStatus STATE_START;
    public static final StaggerPlayerStatus STATE_STOP;

    public static EnumEntries<StaggerPlayerStatus> getEntries() {
        return $ENTRIES;
    }

    public static StaggerPlayerStatus[] values() {
        return (StaggerPlayerStatus[]) $VALUES.clone();
    }

    static {
        StaggerPlayerStatus staggerPlayerStatus = new StaggerPlayerStatus("STATE_RESET", 0);
        STATE_RESET = staggerPlayerStatus;
        StaggerPlayerStatus staggerPlayerStatus2 = new StaggerPlayerStatus("STATE_PREPARE", 1);
        STATE_PREPARE = staggerPlayerStatus2;
        StaggerPlayerStatus staggerPlayerStatus3 = new StaggerPlayerStatus("STATE_PREPARED", 2);
        STATE_PREPARED = staggerPlayerStatus3;
        StaggerPlayerStatus staggerPlayerStatus4 = new StaggerPlayerStatus("STATE_START", 3);
        STATE_START = staggerPlayerStatus4;
        StaggerPlayerStatus staggerPlayerStatus5 = new StaggerPlayerStatus("STATE_RENDER_READY", 4);
        STATE_RENDER_READY = staggerPlayerStatus5;
        StaggerPlayerStatus staggerPlayerStatus6 = new StaggerPlayerStatus("STATE_RENDER_FIRST_TIME", 5);
        STATE_RENDER_FIRST_TIME = staggerPlayerStatus6;
        StaggerPlayerStatus staggerPlayerStatus7 = new StaggerPlayerStatus("STATE_PLAY_COMPLETED_FIRST_TIME", 6);
        STATE_PLAY_COMPLETED_FIRST_TIME = staggerPlayerStatus7;
        StaggerPlayerStatus staggerPlayerStatus8 = new StaggerPlayerStatus("STATE_RESUME", 7);
        STATE_RESUME = staggerPlayerStatus8;
        StaggerPlayerStatus staggerPlayerStatus9 = new StaggerPlayerStatus("STATE_PAUSE", 8);
        STATE_PAUSE = staggerPlayerStatus9;
        StaggerPlayerStatus staggerPlayerStatus10 = new StaggerPlayerStatus("STATE_STOP", 9);
        STATE_STOP = staggerPlayerStatus10;
        StaggerPlayerStatus staggerPlayerStatus11 = new StaggerPlayerStatus("STATE_RELEASE", 10);
        STATE_RELEASE = staggerPlayerStatus11;
        StaggerPlayerStatus[] staggerPlayerStatusArr = {staggerPlayerStatus, staggerPlayerStatus2, staggerPlayerStatus3, staggerPlayerStatus4, staggerPlayerStatus5, staggerPlayerStatus6, staggerPlayerStatus7, staggerPlayerStatus8, staggerPlayerStatus9, staggerPlayerStatus10, staggerPlayerStatus11};
        $VALUES = staggerPlayerStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(staggerPlayerStatusArr);
    }

    public static StaggerPlayerStatus valueOf(String str) {
        return (StaggerPlayerStatus) Enum.valueOf(StaggerPlayerStatus.class, str);
    }

    public StaggerPlayerStatus(String str, int i) {
    }
}
