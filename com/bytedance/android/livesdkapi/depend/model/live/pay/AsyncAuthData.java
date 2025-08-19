package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0ABD;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public class AsyncAuthData implements C0ABD {

    @SerializedName("async_authentication_ab_type")
    public long asyncAuthAB;

    @SerializedName("keep_alive_time_stamp")
    public long keepAliveTime;

    @SerializedName("async_authentication_operate")
    public long needRefreshStream;

    @SerializedName("buffer")
    public long tempWatchBuffer;

    public long getAsyncAuthAB() {
        return this.asyncAuthAB;
    }

    public long getKeepAliveTime() {
        return this.keepAliveTime;
    }

    public long getNeedRefreshStream() {
        return this.needRefreshStream;
    }

    public long getTempWatchBuffer() {
        return this.tempWatchBuffer;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncAuthData{keepAliveTime=");
        sb.append(this.keepAliveTime);
        sb.append(", needRefreshStream=");
        sb.append(this.needRefreshStream);
        sb.append(", asyncAuthAB=");
        sb.append(this.asyncAuthAB);
        sb.append(", tempWatchBuffer=");
        sb.append(this.tempWatchBuffer);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0ABD
    public void setKeepAliveTime(long j) {
        this.keepAliveTime = j;
    }
}
