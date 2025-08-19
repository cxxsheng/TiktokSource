package com.bytedance.android.livesdkapi.distribution;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ExternalRoomExitReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalRoomExitReason[] $VALUES;
    public static final ExternalRoomExitReason FINAL_CLEANUP;
    public static final ExternalRoomExitReason LIVE_DISTRIBUTION_EXIT;
    public static final ExternalRoomExitReason LIVE_END;
    public static final ExternalRoomExitReason NEW_ROOM_CREATE;
    public static final ExternalRoomExitReason NORMAL;
    public static final ExternalRoomExitReason REPEAT_ENTER;
    public static final ExternalRoomExitReason ROOM_ERROR;
    public static final ExternalRoomExitReason SLIDE;
    public static final ExternalRoomExitReason USER_PASSIVE_KICTOUT;
    public static final ExternalRoomExitReason USER_PROACTIVE_LEAVE;

    public static EnumEntries<ExternalRoomExitReason> getEntries() {
        return $ENTRIES;
    }

    public static ExternalRoomExitReason[] values() {
        return (ExternalRoomExitReason[]) $VALUES.clone();
    }

    static {
        ExternalRoomExitReason externalRoomExitReason = new ExternalRoomExitReason("LIVE_DISTRIBUTION_EXIT", 0);
        LIVE_DISTRIBUTION_EXIT = externalRoomExitReason;
        ExternalRoomExitReason externalRoomExitReason2 = new ExternalRoomExitReason("NORMAL", 1);
        NORMAL = externalRoomExitReason2;
        ExternalRoomExitReason externalRoomExitReason3 = new ExternalRoomExitReason("SLIDE", 2);
        SLIDE = externalRoomExitReason3;
        ExternalRoomExitReason externalRoomExitReason4 = new ExternalRoomExitReason("LIVE_END", 3);
        LIVE_END = externalRoomExitReason4;
        ExternalRoomExitReason externalRoomExitReason5 = new ExternalRoomExitReason("FINAL_CLEANUP", 4);
        FINAL_CLEANUP = externalRoomExitReason5;
        ExternalRoomExitReason externalRoomExitReason6 = new ExternalRoomExitReason("NEW_ROOM_CREATE", 5);
        NEW_ROOM_CREATE = externalRoomExitReason6;
        ExternalRoomExitReason externalRoomExitReason7 = new ExternalRoomExitReason("USER_PASSIVE_KICTOUT", 6);
        USER_PASSIVE_KICTOUT = externalRoomExitReason7;
        ExternalRoomExitReason externalRoomExitReason8 = new ExternalRoomExitReason("USER_PROACTIVE_LEAVE", 7);
        USER_PROACTIVE_LEAVE = externalRoomExitReason8;
        ExternalRoomExitReason externalRoomExitReason9 = new ExternalRoomExitReason("REPEAT_ENTER", 8);
        REPEAT_ENTER = externalRoomExitReason9;
        ExternalRoomExitReason externalRoomExitReason10 = new ExternalRoomExitReason("ROOM_ERROR", 9);
        ROOM_ERROR = externalRoomExitReason10;
        ExternalRoomExitReason[] externalRoomExitReasonArr = {externalRoomExitReason, externalRoomExitReason2, externalRoomExitReason3, externalRoomExitReason4, externalRoomExitReason5, externalRoomExitReason6, externalRoomExitReason7, externalRoomExitReason8, externalRoomExitReason9, externalRoomExitReason10};
        $VALUES = externalRoomExitReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalRoomExitReasonArr);
    }

    public static ExternalRoomExitReason valueOf(String str) {
        return (ExternalRoomExitReason) Enum.valueOf(ExternalRoomExitReason.class, str);
    }

    public ExternalRoomExitReason(String str, int i) {
    }
}
