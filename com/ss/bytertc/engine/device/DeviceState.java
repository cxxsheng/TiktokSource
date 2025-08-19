package com.ss.bytertc.engine.device;

/* loaded from: classes53.dex */
public enum DeviceState {
    INIT(0),
    START(1),
    STOP(2),
    REMOVE(3);

    public int type;

    public int getId() {
        return this.type;
    }

    public static DeviceState fromId(int i) {
        for (DeviceState deviceState : values()) {
            if (deviceState.getId() == i) {
                return deviceState;
            }
        }
        return null;
    }

    DeviceState(int i) {
        this.type = i;
    }
}
