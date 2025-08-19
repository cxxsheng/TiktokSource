package com.ss.android.ugc.aweme.teen.homepage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TeenContentPreferWeightStateResponse extends BaseResponse {

    @SerializedName("data")
    public final ContentPreferWeightState data;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    public final TeenContentPreferWeightStateResponse copy(ContentPreferWeightState contentPreferWeightState, LogPbBean logPbBean) {
        return new TeenContentPreferWeightStateResponse(contentPreferWeightState, logPbBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenContentPreferWeightStateResponse)) {
            return false;
        }
        TeenContentPreferWeightStateResponse teenContentPreferWeightStateResponse = (TeenContentPreferWeightStateResponse) obj;
        return Intrinsics.areEqual(this.data, teenContentPreferWeightStateResponse.data) && Intrinsics.areEqual(this.logPb, teenContentPreferWeightStateResponse.logPb);
    }

    public int hashCode() {
        ContentPreferWeightState contentPreferWeightState = this.data;
        int iHashCode = (contentPreferWeightState == null ? 0 : contentPreferWeightState.hashCode()) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenContentPreferWeightStateResponse(data=");
        sb.append(this.data);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ContentPreferWeightState getData() {
        return this.data;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public TeenContentPreferWeightStateResponse() {
        this(null, null);
    }

    public TeenContentPreferWeightStateResponse(ContentPreferWeightState contentPreferWeightState, LogPbBean logPbBean) {
        this.data = contentPreferWeightState;
        this.logPb = logPbBean;
    }
}
