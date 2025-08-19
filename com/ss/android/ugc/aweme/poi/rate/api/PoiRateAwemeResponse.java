package com.ss.android.ugc.aweme.poi.rate.api;

import X.C411310Fxm;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiRateAwemeResponse extends BaseResponse {

    @SerializedName("rate_list")
    public List<C411310Fxm> a;

    @SerializedName("avg_rate_score")
    public String b;

    @SerializedName("cursor")
    public long c;

    @SerializedName("has_more")
    public int d;

    @SerializedName("none_aweme_rate_count")
    public final int e;

    @SerializedName("item_has_more")
    public final int f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiRateAwemeResponse) {
            return CheckNpe.checkEqual(((PoiRateAwemeResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{this.a, this.b, Long.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f)};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("PoiRateAwemeResponse:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int LJJLIIIJLJLI() {
        return this.f;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final List<C411310Fxm> LJJLIIJ() {
        return this.a;
    }

    public final long getCursor() {
        return this.c;
    }

    public final int getHasMore() {
        return this.d;
    }

    public PoiRateAwemeResponse() {
        this(new ArrayList(), "0.0", 0L, 0, 0, 1);
    }

    public final void setHasMore(int i) {
        this.d = 0;
    }

    public final void LJJLJ(List<C411310Fxm> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }

    public PoiRateAwemeResponse(List<C411310Fxm> poiRateList, String avgRateScore, long j, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(poiRateList, "poiRateList");
        Intrinsics.checkNotNullParameter(avgRateScore, "avgRateScore");
        this.a = poiRateList;
        this.b = avgRateScore;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }
}
