package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class OnCastPlayResultInfo {

    @SerializedName("live_support_seek")
    public boolean LIZ;

    @SerializedName("code")
    public int LIZIZ;

    public final int getCode() {
        return this.LIZIZ;
    }

    public final boolean getLiveSupportSeek() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnCastPlayResultInfo(useBdlinkAndLivePlayer=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCode(int i) {
        this.LIZIZ = i;
    }

    public final void setLiveSupportSeek(boolean z) {
        this.LIZ = z;
    }
}
