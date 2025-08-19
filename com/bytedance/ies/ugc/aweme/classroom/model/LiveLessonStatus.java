package com.bytedance.ies.ugc.aweme.classroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LiveLessonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveLessonStatus[] $VALUES;
    public static final LiveLessonStatus FINISH;
    public static final LiveLessonStatus GEN_PLAYBACK;
    public static final LiveLessonStatus HAS_PLAYBACK;
    public static final LiveLessonStatus LIVING;
    public static final LiveLessonStatus NOT_STARTED;
    public static final LiveLessonStatus UNKNOWN;
    public final int status;

    public static EnumEntries<LiveLessonStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static LiveLessonStatus[] values() {
        return (LiveLessonStatus[]) $VALUES.clone();
    }

    static {
        LiveLessonStatus liveLessonStatus = new LiveLessonStatus("UNKNOWN", 0, 0);
        UNKNOWN = liveLessonStatus;
        LiveLessonStatus liveLessonStatus2 = new LiveLessonStatus("NOT_STARTED", 1, 1);
        NOT_STARTED = liveLessonStatus2;
        LiveLessonStatus liveLessonStatus3 = new LiveLessonStatus("LIVING", 2, 2);
        LIVING = liveLessonStatus3;
        LiveLessonStatus liveLessonStatus4 = new LiveLessonStatus("FINISH", 3, 3);
        FINISH = liveLessonStatus4;
        LiveLessonStatus liveLessonStatus5 = new LiveLessonStatus("GEN_PLAYBACK", 4, 4);
        GEN_PLAYBACK = liveLessonStatus5;
        LiveLessonStatus liveLessonStatus6 = new LiveLessonStatus("HAS_PLAYBACK", 5, 5);
        HAS_PLAYBACK = liveLessonStatus6;
        LiveLessonStatus[] liveLessonStatusArr = {liveLessonStatus, liveLessonStatus2, liveLessonStatus3, liveLessonStatus4, liveLessonStatus5, liveLessonStatus6};
        $VALUES = liveLessonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveLessonStatusArr);
    }

    public static LiveLessonStatus valueOf(String str) {
        return (LiveLessonStatus) Enum.valueOf(LiveLessonStatus.class, str);
    }

    public LiveLessonStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
