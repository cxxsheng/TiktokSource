package com.bytedance.im.core.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class UnreadOptConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("get_opt")
    public boolean LIZIZ;

    @SerializedName("sync_opt")
    public boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnreadOptConfig{enable=");
        sb.append(this.LIZ);
        sb.append(", getOpt=");
        sb.append(this.LIZIZ);
        sb.append(", sync=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
