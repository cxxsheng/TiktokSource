package com.ss.bytertc.engine.type;

/* loaded from: classes52.dex */
public enum RoomEvent {
    USER_NOTIFY_STOP(-2013),
    FORBIDDEN(-2012);

    public int value;

    public int value() {
        return this.value;
    }

    public static RoomEvent valueOf(int i) {
        if (i != -2013) {
            if (i != -2012) {
                return null;
            }
            return FORBIDDEN;
        }
        return USER_NOTIFY_STOP;
    }

    RoomEvent(int i) {
        this.value = i;
    }
}
