package com.bytedance.unitm.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public class ThermalStatusConfig {
    public static final ThermalStatusConfig DEFAULT = new ThermalStatusConfig();
    public boolean enableStatusSourceOem;
    public int statusSource;
    public boolean enableStatusSourceBattery = true;
    public boolean enableStatusSourceAosp = true;
    public long NO_STATUS_CHANGE_NOTIFY_DELTA_TIME = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThermalStatusConfig{statusSource=");
        sb.append(this.statusSource);
        sb.append(", enableStatusSourceBattery=");
        sb.append(this.enableStatusSourceBattery);
        sb.append(", enableStatusSourceAosp=");
        sb.append(this.enableStatusSourceAosp);
        sb.append(", enableStatusSourceOem=");
        sb.append(this.enableStatusSourceOem);
        sb.append(", NO_CHANGE_NOTIFY_DELTA_TIME=");
        sb.append(this.NO_STATUS_CHANGE_NOTIFY_DELTA_TIME);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
