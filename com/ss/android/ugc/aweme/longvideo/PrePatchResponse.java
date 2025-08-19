package com.ss.android.ugc.aweme.longvideo;

import X.C361401Lt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PrePatchResponse extends BaseResponse {

    @SerializedName("data")
    public C361401Lt a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrePatchResponse) && Intrinsics.areEqual(this.a, ((PrePatchResponse) obj).a);
    }

    public final int hashCode() {
        C361401Lt c361401Lt = this.a;
        if (c361401Lt == null) {
            return 0;
        }
        return c361401Lt.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrePatchResponse(adData=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PrePatchResponse(C361401Lt c361401Lt) {
        this.a = c361401Lt;
    }
}
