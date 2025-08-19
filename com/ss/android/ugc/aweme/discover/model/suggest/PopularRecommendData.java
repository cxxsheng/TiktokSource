package com.ss.android.ugc.aweme.discover.model.suggest;

import X.C886340Yj7;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PopularRecommendData {
    public final PopularRecommendRequestData requestData;
    public final PopularRecommendResponseData responseData;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopularRecommendData)) {
            return false;
        }
        PopularRecommendData popularRecommendData = (PopularRecommendData) obj;
        return Intrinsics.areEqual(this.requestData, popularRecommendData.requestData) && Intrinsics.areEqual(this.responseData, popularRecommendData.responseData);
    }

    public final int hashCode() {
        int iHashCode = this.requestData.hashCode() * 31;
        PopularRecommendResponseData popularRecommendResponseData = this.responseData;
        return iHashCode + (popularRecommendResponseData == null ? 0 : popularRecommendResponseData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopularRecommendData(requestData=");
        sb.append(this.requestData);
        sb.append(", responseData=");
        sb.append(this.responseData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PopularRecommendRequestData LIZ() {
        return this.requestData;
    }

    public final PopularRecommendResponseData LIZIZ() {
        return this.responseData;
    }

    public final RecomWordData LIZJ(int i) {
        if (this.responseData == null) {
            return null;
        }
        String strLJIIIIZZ = this.requestData.LJIIIIZZ();
        String strLJIIL = this.requestData.LJIIL();
        String strLJIILL = this.requestData.LJIILL();
        TrendingSource trendingSource = TrendingSource.VIDEO_AUTOPLAY;
        if (!Intrinsics.areEqual(strLJIILL, trendingSource.getKey())) {
            trendingSource = TrendingSource.CLICK_VIDEO_BACK;
            Intrinsics.areEqual(strLJIILL, trendingSource.getKey());
        }
        C886340Yj7 c886340Yj7 = new C886340Yj7(this.responseData.LIZJ());
        AwemeVideoType awemeVideoTypeLJIILLIIL = this.requestData.LJIILLIIL();
        String strLJIILIIL = this.requestData.LJIILIIL();
        Integer numLJII = this.requestData.LJII();
        String strLJ = this.requestData.LJ();
        String strLIZJ = this.requestData.LIZJ();
        Integer numLIZIZ = this.requestData.LIZIZ();
        boolean zLJIIZILJ = this.requestData.LJIIZILJ();
        return new RecomWordData(0, strLJIIIIZZ, strLJIIL, trendingSource, c886340Yj7, awemeVideoTypeLJIILLIIL, i, null, strLJIILIIL, numLJII, strLIZJ, numLIZIZ, Boolean.valueOf(zLJIIZILJ), strLJ, this.responseData.LIZIZ(), this, 8321);
    }

    public PopularRecommendData(PopularRecommendRequestData requestData, PopularRecommendResponseData popularRecommendResponseData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        this.requestData = requestData;
        this.responseData = popularRecommendResponseData;
    }
}
