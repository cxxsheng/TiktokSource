package com.bytedance.ies.ugc.aweme.book.book.model;

import X.C414070G5i;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoResponse extends BaseResponse {

    @SerializedName("video_list")
    public final C414070G5i a;

    @SerializedName("log_pb")
    public LogPbBean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoResponse)) {
            return false;
        }
        VideoResponse videoResponse = (VideoResponse) obj;
        return Intrinsics.areEqual(this.a, videoResponse.a) && Intrinsics.areEqual(this.b, videoResponse.b);
    }

    public final int hashCode() {
        C414070G5i c414070G5i = this.a;
        int iHashCode = (c414070G5i == null ? 0 : c414070G5i.hashCode()) * 31;
        LogPbBean logPbBean = this.b;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoResponse(videoList=");
        sb.append(this.a);
        sb.append(", logPB=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C414070G5i LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPB() {
        return this.b;
    }

    public VideoResponse() {
        this(null, null);
    }

    public VideoResponse(C414070G5i c414070G5i, LogPbBean logPbBean) {
        this.a = c414070G5i;
        this.b = logPbBean;
    }
}
