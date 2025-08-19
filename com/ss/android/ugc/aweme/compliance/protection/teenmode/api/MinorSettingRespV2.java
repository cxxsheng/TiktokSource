package com.ss.android.ugc.aweme.compliance.protection.teenmode.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MinorSettingRespV2 extends BaseResponse {

    @SerializedName("action")
    public final Integer a;

    @SerializedName("log_pb")
    public final LogPbBean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinorSettingRespV2)) {
            return false;
        }
        MinorSettingRespV2 minorSettingRespV2 = (MinorSettingRespV2) obj;
        return Intrinsics.areEqual(this.a, minorSettingRespV2.a) && Intrinsics.areEqual(this.b, minorSettingRespV2.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        LogPbBean logPbBean = this.b;
        return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorSettingRespV2(action=");
        sb.append(this.a);
        sb.append(", logPb=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public MinorSettingRespV2(Integer num, LogPbBean logPbBean) {
        this.a = num;
        this.b = logPbBean;
    }
}
