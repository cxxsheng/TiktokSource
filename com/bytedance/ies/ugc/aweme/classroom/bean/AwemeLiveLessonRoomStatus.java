package com.bytedance.ies.ugc.aweme.classroom.bean;

import X.C773840UHb;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AwemeLiveLessonRoomStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeLiveLessonRoomStatus[] $VALUES;
    public static final AwemeLiveLessonRoomStatus AFTER_TEACHING;
    public static final AwemeLiveLessonRoomStatus BEFORE_TEACHING;
    public static final AwemeLiveLessonRoomStatus CLOSE;
    public static final C773840UHb Companion;
    public static final AwemeLiveLessonRoomStatus DURING_TEACHING;
    public static final AwemeLiveLessonRoomStatus INACTIVE;
    public static final AwemeLiveLessonRoomStatus NO_PLAYBACK;
    public static final AwemeLiveLessonRoomStatus PLAYBACK_READY;
    public static final AwemeLiveLessonRoomStatus UNKNOWN;
    public final int status;

    public static EnumEntries<AwemeLiveLessonRoomStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static AwemeLiveLessonRoomStatus[] values() {
        return (AwemeLiveLessonRoomStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0UHb] */
    static {
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus = new AwemeLiveLessonRoomStatus("UNKNOWN", 0, 0);
        UNKNOWN = awemeLiveLessonRoomStatus;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus2 = new AwemeLiveLessonRoomStatus("INACTIVE", 1, 1);
        INACTIVE = awemeLiveLessonRoomStatus2;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus3 = new AwemeLiveLessonRoomStatus("BEFORE_TEACHING", 2, 2);
        BEFORE_TEACHING = awemeLiveLessonRoomStatus3;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus4 = new AwemeLiveLessonRoomStatus("DURING_TEACHING", 3, 3);
        DURING_TEACHING = awemeLiveLessonRoomStatus4;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus5 = new AwemeLiveLessonRoomStatus("AFTER_TEACHING", 4, 4);
        AFTER_TEACHING = awemeLiveLessonRoomStatus5;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus6 = new AwemeLiveLessonRoomStatus("CLOSE", 5, 5);
        CLOSE = awemeLiveLessonRoomStatus6;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus7 = new AwemeLiveLessonRoomStatus("PLAYBACK_READY", 6, 6);
        PLAYBACK_READY = awemeLiveLessonRoomStatus7;
        AwemeLiveLessonRoomStatus awemeLiveLessonRoomStatus8 = new AwemeLiveLessonRoomStatus("NO_PLAYBACK", 7, 7);
        NO_PLAYBACK = awemeLiveLessonRoomStatus8;
        AwemeLiveLessonRoomStatus[] awemeLiveLessonRoomStatusArr = {awemeLiveLessonRoomStatus, awemeLiveLessonRoomStatus2, awemeLiveLessonRoomStatus3, awemeLiveLessonRoomStatus4, awemeLiveLessonRoomStatus5, awemeLiveLessonRoomStatus6, awemeLiveLessonRoomStatus7, awemeLiveLessonRoomStatus8};
        $VALUES = awemeLiveLessonRoomStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeLiveLessonRoomStatusArr);
        Companion = new Object() { // from class: X.0UHb
        };
    }

    public static AwemeLiveLessonRoomStatus valueOf(String str) {
        return (AwemeLiveLessonRoomStatus) Enum.valueOf(AwemeLiveLessonRoomStatus.class, str);
    }

    public AwemeLiveLessonRoomStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
