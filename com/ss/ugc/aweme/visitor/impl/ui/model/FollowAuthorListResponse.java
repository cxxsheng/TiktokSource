package com.ss.ugc.aweme.visitor.impl.ui.model;

import X.C407480Frb;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FollowAuthorListResponse extends BaseResponse {

    @SerializedName("data")
    public final C407480Frb a;

    @SerializedName("log_pb")
    public final LogPbBean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowAuthorListResponse)) {
            return false;
        }
        FollowAuthorListResponse followAuthorListResponse = (FollowAuthorListResponse) obj;
        return Intrinsics.areEqual(this.a, followAuthorListResponse.a) && Intrinsics.areEqual(this.b, followAuthorListResponse.b);
    }

    public final int hashCode() {
        C407480Frb c407480Frb = this.a;
        int iHashCode = (c407480Frb == null ? 0 : c407480Frb.hashCode()) * 31;
        LogPbBean logPbBean = this.b;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowAuthorListResponse(data=");
        sb.append(this.a);
        sb.append(", logPb=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C407480Frb LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.b;
    }

    public FollowAuthorListResponse() {
        this(null, null);
    }

    public FollowAuthorListResponse(C407480Frb c407480Frb, LogPbBean logPbBean) {
        this.a = c407480Frb;
        this.b = logPbBean;
    }
}
