package com.ss.android.ugc.aweme.compliance.protection.teenmode.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MinorSettingResp extends BaseResponse {

    @SerializedName("log_pb")
    public final LogPbBean a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MinorSettingResp) && Intrinsics.areEqual(this.a, ((MinorSettingResp) obj).a);
    }

    public final int hashCode() {
        LogPbBean logPbBean = this.a;
        if (logPbBean == null) {
            return 0;
        }
        return logPbBean.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorSettingResp(logPb=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LogPbBean getLogPb() {
        return this.a;
    }

    public MinorSettingResp(LogPbBean logPbBean) {
        this.a = logPbBean;
    }
}
