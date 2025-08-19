package com.ss.android.ugc.aweme.poi.bean;

import X.C01X4;
import X.C370401Pf;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiFeedAnchorCardResp extends BaseResponse {

    @SerializedName("card_info")
    public final C01X4 a;

    @SerializedName("card_config")
    public final C370401Pf b;

    @SerializedName("track_params")
    public final Map<String, String> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedAnchorCardResp)) {
            return false;
        }
        PoiFeedAnchorCardResp poiFeedAnchorCardResp = (PoiFeedAnchorCardResp) obj;
        return Intrinsics.areEqual(this.a, poiFeedAnchorCardResp.a) && Intrinsics.areEqual(this.b, poiFeedAnchorCardResp.b) && Intrinsics.areEqual(this.c, poiFeedAnchorCardResp.c);
    }

    public final int hashCode() {
        C01X4 c01x4 = this.a;
        int iHashCode = (c01x4 == null ? 0 : c01x4.hashCode()) * 31;
        C370401Pf c370401Pf = this.b;
        int iHashCode2 = (iHashCode + (c370401Pf == null ? 0 : c370401Pf.hashCode())) * 31;
        Map<String, String> map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedAnchorCardResp(cardInfo=");
        sb.append(this.a);
        sb.append(", cardConfig=");
        sb.append(this.b);
        sb.append(", trackParams=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PoiFeedAnchorCardResp() {
        this(null, null, null);
    }

    public PoiFeedAnchorCardResp(C01X4 c01x4, C370401Pf c370401Pf, Map<String, String> map) {
        this.a = c01x4;
        this.b = c370401Pf;
        this.c = map;
    }
}
