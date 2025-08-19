package com.ss.android.ugc.aweme.account.service;

import X.C800990VNm;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VerifyFaceLiveResponse extends BaseResponse {

    @SerializedName("data")
    public final C800990VNm a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VerifyFaceLiveResponse) && Intrinsics.areEqual(this.a, ((VerifyFaceLiveResponse) obj).a);
    }

    public final int hashCode() {
        C800990VNm c800990VNm = this.a;
        if (c800990VNm == null) {
            return 0;
        }
        return c800990VNm.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifyFaceLiveResponse(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C800990VNm LJJLIIIJLJLI() {
        return this.a;
    }

    public VerifyFaceLiveResponse(C800990VNm c800990VNm) {
        this.a = c800990VNm;
    }
}
