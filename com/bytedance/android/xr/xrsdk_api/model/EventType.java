package com.bytedance.android.xr.xrsdk_api.model;

/* loaded from: classes31.dex */
public enum EventType {
    EventTypeNotUsed(0),
    Invite(1),
    CancelInvite(2),
    JoinCall(3),
    LeaveCall(4),
    StartRecord(5),
    StopRecord(6),
    Accepted(7),
    SwitchVoice(8),
    CameraOff(9),
    CameraOpen(10),
    RoomDestroy(11);

    public final int value;

    public int getValue() {
        return this.value;
    }

    public static boolean isSupport(int i) {
        if (fromValue(i) != null) {
            return true;
        }
        return false;
    }

    public static EventType fromValue(int i) {
        switch (i) {
            case 0:
                return EventTypeNotUsed;
            case 1:
                return Invite;
            case 2:
                return CancelInvite;
            case 3:
                return JoinCall;
            case 4:
                return LeaveCall;
            case 5:
                return StartRecord;
            case 6:
                return StopRecord;
            case 7:
                return Accepted;
            case 8:
                return SwitchVoice;
            case 9:
                return CameraOff;
            case 10:
                return CameraOpen;
            case 11:
                return RoomDestroy;
            default:
                return null;
        }
    }

    EventType(int i) {
        this.value = i;
    }
}
