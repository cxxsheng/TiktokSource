package com.ss.android.ugc.aweme.poi.rate.api;

import X.C411310Fxm;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiRateResponse extends BaseResponse {

    @SerializedName("poi_rate")
    public final C411310Fxm a;

    @SerializedName("poi_rate_prompt")
    public final String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRateResponse)) {
            return false;
        }
        PoiRateResponse poiRateResponse = (PoiRateResponse) obj;
        return Intrinsics.areEqual(this.a, poiRateResponse.a) && Intrinsics.areEqual(this.b, poiRateResponse.b);
    }

    public final int hashCode() {
        C411310Fxm c411310Fxm = this.a;
        int iHashCode = (c411310Fxm == null ? 0 : c411310Fxm.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRateResponse(poiRateStruct=");
        sb.append(this.a);
        sb.append(", poiRatePrompt=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final C411310Fxm LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public PoiRateResponse(C411310Fxm c411310Fxm, String str) {
        this.a = c411310Fxm;
        this.b = str;
    }
}
