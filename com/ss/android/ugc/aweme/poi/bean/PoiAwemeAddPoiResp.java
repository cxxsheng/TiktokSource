package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiAwemeAddPoiResp extends BaseResponse {

    @SerializedName("success")
    public final Boolean a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiAwemeAddPoiResp) && Intrinsics.areEqual(this.a, ((PoiAwemeAddPoiResp) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAwemeAddPoiResp(success=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public PoiAwemeAddPoiResp(Boolean bool) {
        this.a = bool;
    }
}
