package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import X.C0OKM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LivePromotionPageBottomData implements Serializable {

    @SerializedName("bottom_info")
    public final C0OKM bottomInfo;

    @SerializedName("bottom_recommend_title")
    public final String bottomRecommendTitle;

    @SerializedName("bottom_title")
    public final String bottomTitle;

    public final LivePromotionPageBottomData copy(String str, String str2, C0OKM c0okm) {
        return new LivePromotionPageBottomData(str, str2, c0okm);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivePromotionPageBottomData)) {
            return false;
        }
        LivePromotionPageBottomData livePromotionPageBottomData = (LivePromotionPageBottomData) obj;
        return Intrinsics.areEqual(this.bottomTitle, livePromotionPageBottomData.bottomTitle) && Intrinsics.areEqual(this.bottomRecommendTitle, livePromotionPageBottomData.bottomRecommendTitle) && Intrinsics.areEqual(this.bottomInfo, livePromotionPageBottomData.bottomInfo);
    }

    public int hashCode() {
        String str = this.bottomTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bottomRecommendTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0OKM c0okm = this.bottomInfo;
        return iHashCode2 + (c0okm != null ? c0okm.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePromotionPageBottomData(bottomTitle=");
        sb.append(this.bottomTitle);
        sb.append(", bottomRecommendTitle=");
        sb.append(this.bottomRecommendTitle);
        sb.append(", bottomInfo=");
        sb.append(this.bottomInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0OKM getBottomInfo() {
        return this.bottomInfo;
    }

    public final String getBottomRecommendTitle() {
        return this.bottomRecommendTitle;
    }

    public final String getBottomTitle() {
        return this.bottomTitle;
    }

    public LivePromotionPageBottomData() {
        this(null, null, null);
    }

    public LivePromotionPageBottomData(String str, String str2, C0OKM c0okm) {
        this.bottomTitle = str;
        this.bottomRecommendTitle = str2;
        this.bottomInfo = c0okm;
    }
}
