package com.ss.bytertc.engine.device;

/* loaded from: classes3.dex */
public enum DeviceType {
    MICROPHONE(0),
    SPEAKER(1),
    CAMERA(2);

    public int type;

    public int getId() {
        return this.type;
    }

    public static DeviceType fromId(int i) {
        for (DeviceType deviceType : values()) {
            if (deviceType.getId() == i) {
                return deviceType;
            }
        }
        return null;
    }

    DeviceType(int i) {
        this.type = i;
    }
}
