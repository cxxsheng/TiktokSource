package com.bytedance.android.shopping.api.anchorv3;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECAwemeItemInfo implements Serializable {
    public final String adType;
    public final JSONObject aggParams;

    @SerializedName("enable_inflow_list")
    public final boolean enableInflowList;
    public final Integer followStatus;

    @SerializedName("full_product_flow_config")
    public final JsonObject fullProductFlowConfig;
    public final Integer goodPriceCardGuessLikeOpt;
    public final Integer goodPriceCardMainOpt;
    public final List<String> goodPriceParam;
    public final Integer innerLandingImageSearch;
    public final boolean isAd;
    public final boolean isAds;
    public final boolean isStar;
    public final String itemId;
    public final int pageInternalFlowStyle;
    public final String rawCreativeId;
    public final String secUid;
    public final boolean shouldEnterProductFeed;
    public final String topLabelText;
    public final String userId;
    public final String userOpenId;

    public final ECAwemeItemInfo copy(String str, String userId, String secUid, Integer num, boolean z, String str2, boolean z2, int i, String str3, JSONObject jSONObject, String str4, String userOpenId, boolean z3, boolean z4, List<String> list, Integer num2, Integer num3, Integer num4, JsonObject jsonObject, boolean z5) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(userOpenId, "userOpenId");
        return new ECAwemeItemInfo(str, userId, secUid, num, z, str2, z2, i, str3, jSONObject, str4, userOpenId, z3, z4, list, num2, num3, num4, jsonObject, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAwemeItemInfo)) {
            return false;
        }
        ECAwemeItemInfo eCAwemeItemInfo = (ECAwemeItemInfo) obj;
        return Intrinsics.areEqual(this.itemId, eCAwemeItemInfo.itemId) && Intrinsics.areEqual(this.userId, eCAwemeItemInfo.userId) && Intrinsics.areEqual(this.secUid, eCAwemeItemInfo.secUid) && Intrinsics.areEqual(this.followStatus, eCAwemeItemInfo.followStatus) && this.isAd == eCAwemeItemInfo.isAd && Intrinsics.areEqual(this.adType, eCAwemeItemInfo.adType) && this.shouldEnterProductFeed == eCAwemeItemInfo.shouldEnterProductFeed && this.pageInternalFlowStyle == eCAwemeItemInfo.pageInternalFlowStyle && Intrinsics.areEqual(this.topLabelText, eCAwemeItemInfo.topLabelText) && Intrinsics.areEqual(this.aggParams, eCAwemeItemInfo.aggParams) && Intrinsics.areEqual(this.rawCreativeId, eCAwemeItemInfo.rawCreativeId) && Intrinsics.areEqual(this.userOpenId, eCAwemeItemInfo.userOpenId) && this.isStar == eCAwemeItemInfo.isStar && this.isAds == eCAwemeItemInfo.isAds && Intrinsics.areEqual(this.goodPriceParam, eCAwemeItemInfo.goodPriceParam) && Intrinsics.areEqual(this.goodPriceCardGuessLikeOpt, eCAwemeItemInfo.goodPriceCardGuessLikeOpt) && Intrinsics.areEqual(this.goodPriceCardMainOpt, eCAwemeItemInfo.goodPriceCardMainOpt) && Intrinsics.areEqual(this.innerLandingImageSearch, eCAwemeItemInfo.innerLandingImageSearch) && Intrinsics.areEqual(this.fullProductFlowConfig, eCAwemeItemInfo.fullProductFlowConfig) && this.enableInflowList == eCAwemeItemInfo.enableInflowList;
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.secUid.hashCode()) * 31;
        Integer num = this.followStatus;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.isAd ? 1231 : 1237)) * 31;
        String str2 = this.adType;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.shouldEnterProductFeed ? 1231 : 1237)) * 31) + this.pageInternalFlowStyle) * 31;
        String str3 = this.topLabelText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JSONObject jSONObject = this.aggParams;
        int iHashCode5 = (iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str4 = this.rawCreativeId;
        int iHashCode6 = (((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.userOpenId.hashCode()) * 31) + (this.isStar ? 1231 : 1237)) * 31) + (this.isAds ? 1231 : 1237)) * 31;
        List<String> list = this.goodPriceParam;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.goodPriceCardGuessLikeOpt;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.goodPriceCardMainOpt;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.innerLandingImageSearch;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        JsonObject jsonObject = this.fullProductFlowConfig;
        return ((iHashCode10 + (jsonObject != null ? jsonObject.hashCode() : 0)) * 31) + (this.enableInflowList ? 1231 : 1237);
    }

    public String toString() {
        return "ECAwemeItemInfo(itemId=" + this.itemId + ", userId=" + this.userId + ", secUid=" + this.secUid + ", followStatus=" + this.followStatus + ", isAd=" + this.isAd + ", adType=" + this.adType + ", shouldEnterProductFeed=" + this.shouldEnterProductFeed + ", pageInternalFlowStyle=" + this.pageInternalFlowStyle + ", topLabelText=" + this.topLabelText + ", aggParams=" + this.aggParams + ", rawCreativeId=" + this.rawCreativeId + ", userOpenId=" + this.userOpenId + ", isStar=" + this.isStar + ", isAds=" + this.isAds + ", goodPriceParam=" + this.goodPriceParam + ", goodPriceCardGuessLikeOpt=" + this.goodPriceCardGuessLikeOpt + ", goodPriceCardMainOpt=" + this.goodPriceCardMainOpt + ", innerLandingImageSearch=" + this.innerLandingImageSearch + ", fullProductFlowConfig=" + this.fullProductFlowConfig + ", enableInflowList=" + this.enableInflowList + ')';
    }

    public final String getAdType() {
        return this.adType;
    }

    public final JSONObject getAggParams() {
        return this.aggParams;
    }

    public final boolean getEnableInflowList() {
        return this.enableInflowList;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final JsonObject getFullProductFlowConfig() {
        return this.fullProductFlowConfig;
    }

    public final Integer getGoodPriceCardGuessLikeOpt() {
        return this.goodPriceCardGuessLikeOpt;
    }

    public final Integer getGoodPriceCardMainOpt() {
        return this.goodPriceCardMainOpt;
    }

    public final List<String> getGoodPriceParam() {
        return this.goodPriceParam;
    }

    public final Integer getInnerLandingImageSearch() {
        return this.innerLandingImageSearch;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getPageInternalFlowStyle() {
        return this.pageInternalFlowStyle;
    }

    public final String getRawCreativeId() {
        return this.rawCreativeId;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final boolean getShouldEnterProductFeed() {
        return this.shouldEnterProductFeed;
    }

    public final String getTopLabelText() {
        return this.topLabelText;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserOpenId() {
        return this.userOpenId;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean isAds() {
        return this.isAds;
    }

    public final boolean isStar() {
        return this.isStar;
    }

    public ECAwemeItemInfo() {
        this(null, "", "", null, false, null, false, 0, null, null, null, "", false, false, null, 0, 0, null, null, false);
    }

    public ECAwemeItemInfo(String str, String userId, String secUid, Integer num, boolean z, String str2, boolean z2, int i, String str3, JSONObject jSONObject, String str4, String userOpenId, boolean z3, boolean z4, List<String> list, Integer num2, Integer num3, Integer num4, JsonObject jsonObject, boolean z5) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(userOpenId, "userOpenId");
        this.itemId = str;
        this.userId = userId;
        this.secUid = secUid;
        this.followStatus = num;
        this.isAd = z;
        this.adType = str2;
        this.shouldEnterProductFeed = z2;
        this.pageInternalFlowStyle = i;
        this.topLabelText = str3;
        this.aggParams = jSONObject;
        this.rawCreativeId = str4;
        this.userOpenId = userOpenId;
        this.isStar = z3;
        this.isAds = z4;
        this.goodPriceParam = list;
        this.goodPriceCardGuessLikeOpt = num2;
        this.goodPriceCardMainOpt = num3;
        this.innerLandingImageSearch = num4;
        this.fullProductFlowConfig = jsonObject;
        this.enableInflowList = z5;
    }
}
