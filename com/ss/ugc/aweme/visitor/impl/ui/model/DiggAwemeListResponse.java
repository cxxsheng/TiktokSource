package com.ss.ugc.aweme.visitor.impl.ui.model;

import X.C407460FrZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DiggAwemeListResponse extends BaseResponse {

    @SerializedName("data")
    public final C407460FrZ a;

    @SerializedName("log_pb")
    public final LogPbBean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiggAwemeListResponse)) {
            return false;
        }
        DiggAwemeListResponse diggAwemeListResponse = (DiggAwemeListResponse) obj;
        return Intrinsics.areEqual(this.a, diggAwemeListResponse.a) && Intrinsics.areEqual(this.b, diggAwemeListResponse.b);
    }

    public final int hashCode() {
        C407460FrZ c407460FrZ = this.a;
        int iHashCode = (c407460FrZ == null ? 0 : c407460FrZ.hashCode()) * 31;
        LogPbBean logPbBean = this.b;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggAwemeListResponse(data=");
        sb.append(this.a);
        sb.append(", logPb=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C407460FrZ LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.b;
    }

    public DiggAwemeListResponse() {
        this(null, null);
    }

    public DiggAwemeListResponse(C407460FrZ c407460FrZ, LogPbBean logPbBean) {
        this.a = c407460FrZ;
        this.b = logPbBean;
    }
}
