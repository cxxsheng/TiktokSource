package com.ss.ugc.aweme.visitor.impl.ui.model;

import X.C437901gM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UserProfileInfoResponse extends BaseResponse {

    @SerializedName("data")
    public final C437901gM a;

    @SerializedName("log_pb")
    public final LogPbBean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserProfileInfoResponse)) {
            return false;
        }
        UserProfileInfoResponse userProfileInfoResponse = (UserProfileInfoResponse) obj;
        return Intrinsics.areEqual(this.a, userProfileInfoResponse.a) && Intrinsics.areEqual(this.b, userProfileInfoResponse.b);
    }

    public final int hashCode() {
        C437901gM c437901gM = this.a;
        int iHashCode = (c437901gM == null ? 0 : c437901gM.hashCode()) * 31;
        LogPbBean logPbBean = this.b;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserProfileInfoResponse(data=");
        sb.append(this.a);
        sb.append(", logPb=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C437901gM LJJLIIIJLJLI() {
        return this.a;
    }

    public final LogPbBean getLogPb() {
        return this.b;
    }

    public UserProfileInfoResponse() {
        this(null, null);
    }

    public UserProfileInfoResponse(C437901gM c437901gM, LogPbBean logPbBean) {
        this.a = c437901gM;
        this.b = logPbBean;
    }
}
