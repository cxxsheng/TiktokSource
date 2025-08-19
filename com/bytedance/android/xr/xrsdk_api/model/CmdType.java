package com.bytedance.android.xr.xrsdk_api.model;

/* loaded from: classes31.dex */
public enum CmdType {
    NotUsedCmd(0),
    Toast(1),
    StopRing(2),
    Canceled(3),
    Terminal(4),
    RoomUpdate(5);

    public final int value;

    public int getValue() {
        return this.value;
    }

    public static CmdType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return null;
                            }
                            return RoomUpdate;
                        }
                        return Terminal;
                    }
                    return Canceled;
                }
                return StopRing;
            }
            return Toast;
        }
        return NotUsedCmd;
    }

    CmdType(int i) {
        this.value = i;
    }
}
