package com.ss.android.ugc.aweme.video.qos;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public class CUCCQOSSpeedUpConfig {

    @SerializedName("enable_qos_hosts")
    public List<String> qosHosts;

    @SerializedName("enable_qos_ip_counts")
    public int qosIpCounts;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CUCCQOSSpeedUpConfig{qosIpCounts=");
        sb.append(this.qosIpCounts);
        sb.append(", qosHosts=");
        sb.append(this.qosHosts);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
