package com.bytedance.android.xr.business.manager.xr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JoinRoomStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JoinRoomStatus[] $VALUES;
    public static final JoinRoomStatus ERROR;
    public static final JoinRoomStatus INIT;
    public static final JoinRoomStatus JOINED;
    public static final JoinRoomStatus JOINING;
    public static final JoinRoomStatus TRYING;

    public static EnumEntries<JoinRoomStatus> getEntries() {
        return $ENTRIES;
    }

    public static JoinRoomStatus[] values() {
        return (JoinRoomStatus[]) $VALUES.clone();
    }

    static {
        JoinRoomStatus joinRoomStatus = new JoinRoomStatus("INIT", 0);
        INIT = joinRoomStatus;
        JoinRoomStatus joinRoomStatus2 = new JoinRoomStatus("TRYING", 1);
        TRYING = joinRoomStatus2;
        JoinRoomStatus joinRoomStatus3 = new JoinRoomStatus("JOINING", 2);
        JOINING = joinRoomStatus3;
        JoinRoomStatus joinRoomStatus4 = new JoinRoomStatus("JOINED", 3);
        JOINED = joinRoomStatus4;
        JoinRoomStatus joinRoomStatus5 = new JoinRoomStatus("ERROR", 4);
        ERROR = joinRoomStatus5;
        JoinRoomStatus[] joinRoomStatusArr = {joinRoomStatus, joinRoomStatus2, joinRoomStatus3, joinRoomStatus4, joinRoomStatus5};
        $VALUES = joinRoomStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(joinRoomStatusArr);
    }

    public static JoinRoomStatus valueOf(String str) {
        return (JoinRoomStatus) Enum.valueOf(JoinRoomStatus.class, str);
    }

    public JoinRoomStatus(String str, int i) {
    }
}
