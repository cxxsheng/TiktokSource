package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class NewMsgNotifyOptConfig {

    @SerializedName("recent_link_downgrade_opt")
    public boolean LIZIZ;

    @SerializedName("times")
    public int LIZ = 5;

    @SerializedName("delay_get_user_msg_time")
    public long LIZJ = 60000;

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMsgNotifyOptConfig(times=");
        sb.append(this.LIZ);
        sb.append(", recentLinkDowngradeOpt=");
        sb.append(this.LIZIZ);
        sb.append(", delayGetUserMsgTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
