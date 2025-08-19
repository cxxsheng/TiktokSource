package com.bytedance.android.xr.xrsdk_api.model;

/* loaded from: classes31.dex */
public enum VoipStatus {
    VOIP_STATUS_NOT_USED(0),
    CALLING(1),
    RINGING(2),
    ACCEPTED(3),
    ONTHECALL(4),
    TERMINATED(101),
    OCCUPIED(102),
    REFUSED(103),
    CANCELLED(104),
    UNAVAILABLE(105),
    RTCERROR(106),
    CANCELLED_FOR_EACH_OTHER_CALL(107),
    ROOM_DESTROY(998),
    TIMEOUT(999);

    public final int value;

    public int getValue() {
        return this.value;
    }

    public static VoipStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 998) {
                                switch (i) {
                                    case 101:
                                        return TERMINATED;
                                    case 102:
                                        return OCCUPIED;
                                    case 103:
                                        return REFUSED;
                                    case 104:
                                        return CANCELLED;
                                    case 105:
                                        return UNAVAILABLE;
                                    case 106:
                                        return RTCERROR;
                                    default:
                                        return null;
                                }
                            }
                            return ROOM_DESTROY;
                        }
                        return ONTHECALL;
                    }
                    return ACCEPTED;
                }
                return RINGING;
            }
            return CALLING;
        }
        return VOIP_STATUS_NOT_USED;
    }

    VoipStatus(int i) {
        this.value = i;
    }
}
