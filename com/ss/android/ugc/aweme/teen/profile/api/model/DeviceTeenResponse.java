package com.ss.android.ugc.aweme.teen.profile.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DeviceTeenResponse extends BaseResponse {

    @SerializedName("age")
    public final int a;

    @SerializedName("gender")
    public final int b;

    @SerializedName("birthday")
    public final String c;

    @SerializedName("age_scope_info")
    public final TeenAgeScopeInfo d;

    @SerializedName("log_pb")
    public final LogPbBean e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceTeenResponse)) {
            return false;
        }
        DeviceTeenResponse deviceTeenResponse = (DeviceTeenResponse) obj;
        return this.a == deviceTeenResponse.a && this.b == deviceTeenResponse.b && Intrinsics.areEqual(this.c, deviceTeenResponse.c) && Intrinsics.areEqual(this.d, deviceTeenResponse.d) && Intrinsics.areEqual(this.e, deviceTeenResponse.e);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        TeenAgeScopeInfo teenAgeScopeInfo = this.d;
        int iHashCode2 = (iHashCode + (teenAgeScopeInfo == null ? 0 : teenAgeScopeInfo.hashCode())) * 31;
        LogPbBean logPbBean = this.e;
        return iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceTeenResponse(age=");
        sb.append(this.a);
        sb.append(", gender=");
        sb.append(this.b);
        sb.append(", birthday=");
        sb.append(this.c);
        sb.append(", ageScopeInfo=");
        sb.append(this.d);
        sb.append(", logPb=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LJJLIIIJLJLI() {
        return this.a;
    }

    public final TeenAgeScopeInfo LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final String LJJLIIJ() {
        return this.c;
    }

    public final int LJJLJ() {
        return this.b;
    }

    public DeviceTeenResponse() {
        this(-1, 0, "", null, null);
    }

    public DeviceTeenResponse(int i, int i2, String str, TeenAgeScopeInfo teenAgeScopeInfo, LogPbBean logPbBean) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = teenAgeScopeInfo;
        this.e = logPbBean;
    }
}
