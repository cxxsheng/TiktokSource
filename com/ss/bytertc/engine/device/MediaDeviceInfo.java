package com.ss.bytertc.engine.device;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class MediaDeviceInfo {
    public DeviceError error;
    public String message;
    public DeviceState state;
    public DeviceType type;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[type=");
        sb.append(this.type);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", msg=");
        sb.append(this.message);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public MediaDeviceInfo(DeviceType deviceType, DeviceState deviceState, DeviceError deviceError, String str) {
        this.type = deviceType;
        this.state = deviceState;
        this.error = deviceError;
        this.message = str;
    }
}
