package com.ss.android.ugc.aweme.poi.model;

import X.AnonymousClass1615;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiHalfCardInfoResponse extends BaseResponse {

    @SerializedName("poi_half_card_info")
    public final AnonymousClass1615 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiHalfCardInfoResponse) && Intrinsics.areEqual(this.a, ((PoiHalfCardInfoResponse) obj).a);
    }

    public final int hashCode() {
        AnonymousClass1615 anonymousClass1615 = this.a;
        if (anonymousClass1615 == null) {
            return 0;
        }
        return anonymousClass1615.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiHalfCardInfoResponse(poiHalfCardInfo=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PoiHalfCardInfoResponse(AnonymousClass1615 anonymousClass1615) {
        this.a = anonymousClass1615;
    }
}
