package com.ss.android.ugc.aweme.teen.albumfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TeenAlbumCollectResponse extends BaseResponse {

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final TeenAlbumCollectResponse copy(LogPbBean logPbBean) {
        return new TeenAlbumCollectResponse(logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenAlbumCollectResponse) && Intrinsics.areEqual(this.logPb, ((TeenAlbumCollectResponse) obj).logPb);
    }

    public int hashCode() {
        LogPbBean logPbBean = this.logPb;
        if (logPbBean == null) {
            return 0;
        }
        return logPbBean.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAlbumCollectResponse(logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public TeenAlbumCollectResponse() {
        this(null);
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public TeenAlbumCollectResponse(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }
}
