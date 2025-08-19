package com.bytedance.unitm.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class ThermalStatus {
    public int status = -1;
    public int batteryStatus = -1;
    public int oemStatus = -1;
    public int aospStatus = -1;
    public float batteryTemp = -99.0f;
    public float borderTemp = -99.0f;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThermalStatus{status=");
        sb.append(this.status);
        sb.append(", batteryStatus=");
        sb.append(this.batteryStatus);
        sb.append(", oemStatus=");
        sb.append(this.oemStatus);
        sb.append(", aospStatus=");
        sb.append(this.aospStatus);
        sb.append(", batteryTemp=");
        sb.append(this.batteryTemp);
        sb.append(", borderTemp=");
        sb.append(this.borderTemp);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
