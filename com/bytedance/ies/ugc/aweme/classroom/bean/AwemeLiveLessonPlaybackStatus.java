package com.bytedance.ies.ugc.aweme.classroom.bean;

import X.C845350WzC;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class AwemeLiveLessonPlaybackStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeLiveLessonPlaybackStatus[] $VALUES;
    public static final C845350WzC Companion;
    public static final AwemeLiveLessonPlaybackStatus DONE;
    public static final AwemeLiveLessonPlaybackStatus GENERATING;
    public static final AwemeLiveLessonPlaybackStatus UNAVAILABLE;
    public static final AwemeLiveLessonPlaybackStatus UNKNOWN;
    public final int status;

    public static EnumEntries<AwemeLiveLessonPlaybackStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static AwemeLiveLessonPlaybackStatus[] values() {
        return (AwemeLiveLessonPlaybackStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0WzC] */
    static {
        AwemeLiveLessonPlaybackStatus awemeLiveLessonPlaybackStatus = new AwemeLiveLessonPlaybackStatus("UNKNOWN", 0, 0);
        UNKNOWN = awemeLiveLessonPlaybackStatus;
        AwemeLiveLessonPlaybackStatus awemeLiveLessonPlaybackStatus2 = new AwemeLiveLessonPlaybackStatus("UNAVAILABLE", 1, 1);
        UNAVAILABLE = awemeLiveLessonPlaybackStatus2;
        AwemeLiveLessonPlaybackStatus awemeLiveLessonPlaybackStatus3 = new AwemeLiveLessonPlaybackStatus("GENERATING", 2, 2);
        GENERATING = awemeLiveLessonPlaybackStatus3;
        AwemeLiveLessonPlaybackStatus awemeLiveLessonPlaybackStatus4 = new AwemeLiveLessonPlaybackStatus("DONE", 3, 3);
        DONE = awemeLiveLessonPlaybackStatus4;
        AwemeLiveLessonPlaybackStatus[] awemeLiveLessonPlaybackStatusArr = {awemeLiveLessonPlaybackStatus, awemeLiveLessonPlaybackStatus2, awemeLiveLessonPlaybackStatus3, awemeLiveLessonPlaybackStatus4};
        $VALUES = awemeLiveLessonPlaybackStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeLiveLessonPlaybackStatusArr);
        Companion = new Object() { // from class: X.0WzC
        };
    }

    public static AwemeLiveLessonPlaybackStatus valueOf(String str) {
        return (AwemeLiveLessonPlaybackStatus) Enum.valueOf(AwemeLiveLessonPlaybackStatus.class, str);
    }

    public AwemeLiveLessonPlaybackStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
