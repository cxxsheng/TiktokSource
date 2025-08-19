package com.bytedance.android.shopping.anchorv3.repository.api;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.params.V4ServerParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV3PromotionRequestParam extends PdpPackRequestParam {
    public String addressId;
    public final JSONObject aggParams;
    public final String authorId;
    public final String authorOpenId;
    public final String bizCampaignType;
    public String cachedEcomScenedId;
    public transient JSONObject cachedMetaParamsJson;
    public transient JSONObject cachedRequestAdditionsJson;
    public final String channelId;
    public final Integer channelType;
    public final boolean clientCacheDisable;
    public String creativeId;
    public Map<String, String> detailApiImagesConstraint;
    public final String ecomEntranceForm;
    public Boolean fullResp;
    public final Integer goodPriceCardGuessLikeOpt;
    public final Integer goodPriceCardMainOpt;
    public final List<String> goodPriceParam;
    public final Integer height;
    public final List<String> identifiers;
    public final Integer internalFeedAB;
    public final boolean isAds;
    public Boolean isFromVideo;
    public boolean isPerfOpt;
    public final Boolean isPreload;
    public final boolean isStar;
    public final String itemId;
    public final LubanParam lubanParam;
    public String metaParam;
    public final String nGroupBuyToken;
    public Map<String, String> packApiImagesConstraint;
    public String productId;
    public final String promotionId;
    public final List<String> promotionIds;
    public final String rankId;
    public final String requestAdditions;
    public String roomId;
    public final Integer sameProductScene;
    public final String secAuthorId;
    public final String secUserId;
    public final String sourcePage;
    public final String sourceType;
    public Map<String, String> storeRecommendApiImageConstraints;
    public final String userId;
    public final V4ServerParams v4ServerParams;
    public final Integer width;

    public final AnchorV3PromotionRequestParam copy(List<String> list, String str, String str2, String secAuthorId, String str3, String sourcePage, LubanParam lubanParam, String userId, String secUserId, String str4, String str5, Integer num, Integer num2, String str6, Integer num3, String str7, String str8, String str9, Boolean bool, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, String str10, String str11, V4ServerParams v4ServerParams, Integer num4, Boolean bool2, String str12, Integer num5, List<String> list2, boolean z, JSONObject jSONObject, String authorOpenId, boolean z2, boolean z3, List<String> list3, Integer num6, Integer num7, String str13, Boolean bool3, String str14, String str15) {
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(authorOpenId, "authorOpenId");
        return new AnchorV3PromotionRequestParam(list, str, str2, secAuthorId, str3, sourcePage, lubanParam, userId, secUserId, str4, str5, num, num2, str6, num3, str7, str8, str9, bool, map, map2, map3, str10, str11, v4ServerParams, num4, bool2, str12, num5, list2, z, jSONObject, authorOpenId, z2, z3, list3, num6, num7, str13, bool3, str14, str15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV3PromotionRequestParam)) {
            return false;
        }
        AnchorV3PromotionRequestParam anchorV3PromotionRequestParam = (AnchorV3PromotionRequestParam) obj;
        return Intrinsics.areEqual(this.promotionIds, anchorV3PromotionRequestParam.promotionIds) && Intrinsics.areEqual(this.promotionId, anchorV3PromotionRequestParam.promotionId) && Intrinsics.areEqual(this.itemId, anchorV3PromotionRequestParam.itemId) && Intrinsics.areEqual(this.secAuthorId, anchorV3PromotionRequestParam.secAuthorId) && Intrinsics.areEqual(this.metaParam, anchorV3PromotionRequestParam.metaParam) && Intrinsics.areEqual(this.sourcePage, anchorV3PromotionRequestParam.sourcePage) && Intrinsics.areEqual(this.lubanParam, anchorV3PromotionRequestParam.lubanParam) && Intrinsics.areEqual(this.userId, anchorV3PromotionRequestParam.userId) && Intrinsics.areEqual(this.secUserId, anchorV3PromotionRequestParam.secUserId) && Intrinsics.areEqual(this.requestAdditions, anchorV3PromotionRequestParam.requestAdditions) && Intrinsics.areEqual(this.authorId, anchorV3PromotionRequestParam.authorId) && Intrinsics.areEqual(this.width, anchorV3PromotionRequestParam.width) && Intrinsics.areEqual(this.height, anchorV3PromotionRequestParam.height) && Intrinsics.areEqual(this.rankId, anchorV3PromotionRequestParam.rankId) && Intrinsics.areEqual(this.internalFeedAB, anchorV3PromotionRequestParam.internalFeedAB) && Intrinsics.areEqual(this.sourceType, anchorV3PromotionRequestParam.sourceType) && Intrinsics.areEqual(this.addressId, anchorV3PromotionRequestParam.addressId) && Intrinsics.areEqual(this.roomId, anchorV3PromotionRequestParam.roomId) && Intrinsics.areEqual(this.isFromVideo, anchorV3PromotionRequestParam.isFromVideo) && Intrinsics.areEqual(this.packApiImagesConstraint, anchorV3PromotionRequestParam.packApiImagesConstraint) && Intrinsics.areEqual(this.detailApiImagesConstraint, anchorV3PromotionRequestParam.detailApiImagesConstraint) && Intrinsics.areEqual(this.storeRecommendApiImageConstraints, anchorV3PromotionRequestParam.storeRecommendApiImageConstraints) && Intrinsics.areEqual(this.productId, anchorV3PromotionRequestParam.productId) && Intrinsics.areEqual(this.creativeId, anchorV3PromotionRequestParam.creativeId) && Intrinsics.areEqual(this.v4ServerParams, anchorV3PromotionRequestParam.v4ServerParams) && Intrinsics.areEqual(this.sameProductScene, anchorV3PromotionRequestParam.sameProductScene) && Intrinsics.areEqual(this.isPreload, anchorV3PromotionRequestParam.isPreload) && Intrinsics.areEqual(this.channelId, anchorV3PromotionRequestParam.channelId) && Intrinsics.areEqual(this.channelType, anchorV3PromotionRequestParam.channelType) && Intrinsics.areEqual(this.identifiers, anchorV3PromotionRequestParam.identifiers) && this.clientCacheDisable == anchorV3PromotionRequestParam.clientCacheDisable && Intrinsics.areEqual(this.aggParams, anchorV3PromotionRequestParam.aggParams) && Intrinsics.areEqual(this.authorOpenId, anchorV3PromotionRequestParam.authorOpenId) && this.isStar == anchorV3PromotionRequestParam.isStar && this.isAds == anchorV3PromotionRequestParam.isAds && Intrinsics.areEqual(this.goodPriceParam, anchorV3PromotionRequestParam.goodPriceParam) && Intrinsics.areEqual(this.goodPriceCardGuessLikeOpt, anchorV3PromotionRequestParam.goodPriceCardGuessLikeOpt) && Intrinsics.areEqual(this.goodPriceCardMainOpt, anchorV3PromotionRequestParam.goodPriceCardMainOpt) && Intrinsics.areEqual(this.bizCampaignType, anchorV3PromotionRequestParam.bizCampaignType) && Intrinsics.areEqual(this.fullResp, anchorV3PromotionRequestParam.fullResp) && Intrinsics.areEqual(this.nGroupBuyToken, anchorV3PromotionRequestParam.nGroupBuyToken) && Intrinsics.areEqual(this.ecomEntranceForm, anchorV3PromotionRequestParam.ecomEntranceForm);
    }

    public int hashCode() {
        List<String> list = this.promotionIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.promotionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itemId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.secAuthorId.hashCode()) * 31;
        String str3 = this.metaParam;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.sourcePage.hashCode()) * 31;
        LubanParam lubanParam = this.lubanParam;
        int iHashCode5 = (((((iHashCode4 + (lubanParam == null ? 0 : lubanParam.hashCode())) * 31) + this.userId.hashCode()) * 31) + this.secUserId.hashCode()) * 31;
        String str4 = this.requestAdditions;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.authorId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.rankId;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.internalFeedAB;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str7 = this.sourceType;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.addressId;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.roomId;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isFromVideo;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.packApiImagesConstraint;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.detailApiImagesConstraint;
        int iHashCode17 = (iHashCode16 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.storeRecommendApiImageConstraints;
        int iHashCode18 = (iHashCode17 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str10 = this.productId;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.creativeId;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        V4ServerParams v4ServerParams = this.v4ServerParams;
        int iHashCode21 = (iHashCode20 + (v4ServerParams == null ? 0 : v4ServerParams.hashCode())) * 31;
        Integer num4 = this.sameProductScene;
        int iHashCode22 = (iHashCode21 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool2 = this.isPreload;
        int iHashCode23 = (iHashCode22 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str12 = this.channelId;
        int iHashCode24 = (iHashCode23 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num5 = this.channelType;
        int iHashCode25 = (iHashCode24 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List<String> list2 = this.identifiers;
        int iHashCode26 = (((iHashCode25 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.clientCacheDisable ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.aggParams;
        int iHashCode27 = (((((((iHashCode26 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.authorOpenId.hashCode()) * 31) + (this.isStar ? 1231 : 1237)) * 31) + (this.isAds ? 1231 : 1237)) * 31;
        List<String> list3 = this.goodPriceParam;
        int iHashCode28 = (iHashCode27 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num6 = this.goodPriceCardGuessLikeOpt;
        int iHashCode29 = (iHashCode28 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.goodPriceCardMainOpt;
        int iHashCode30 = (iHashCode29 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str13 = this.bizCampaignType;
        int iHashCode31 = (iHashCode30 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool3 = this.fullResp;
        int iHashCode32 = (iHashCode31 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str14 = this.nGroupBuyToken;
        int iHashCode33 = (iHashCode32 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.ecomEntranceForm;
        return iHashCode33 + (str15 != null ? str15.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV3PromotionRequestParam(promotionIds=" + this.promotionIds + ", promotionId=" + this.promotionId + ", itemId=" + this.itemId + ", secAuthorId=" + this.secAuthorId + ", metaParam=" + this.metaParam + ", sourcePage=" + this.sourcePage + ", lubanParam=" + this.lubanParam + ", userId=" + this.userId + ", secUserId=" + this.secUserId + ", requestAdditions=" + this.requestAdditions + ", authorId=" + this.authorId + ", width=" + this.width + ", height=" + this.height + ", rankId=" + this.rankId + ", internalFeedAB=" + this.internalFeedAB + ", sourceType=" + this.sourceType + ", addressId=" + this.addressId + ", roomId=" + this.roomId + ", isFromVideo=" + this.isFromVideo + ", packApiImagesConstraint=" + this.packApiImagesConstraint + ", detailApiImagesConstraint=" + this.detailApiImagesConstraint + ", storeRecommendApiImageConstraints=" + this.storeRecommendApiImageConstraints + ", productId=" + this.productId + ", creativeId=" + this.creativeId + ", v4ServerParams=" + this.v4ServerParams + ", sameProductScene=" + this.sameProductScene + ", isPreload=" + this.isPreload + ", channelId=" + this.channelId + ", channelType=" + this.channelType + ", identifiers=" + this.identifiers + ", clientCacheDisable=" + this.clientCacheDisable + ", aggParams=" + this.aggParams + ", authorOpenId=" + this.authorOpenId + ", isStar=" + this.isStar + ", isAds=" + this.isAds + ", goodPriceParam=" + this.goodPriceParam + ", goodPriceCardGuessLikeOpt=" + this.goodPriceCardGuessLikeOpt + ", goodPriceCardMainOpt=" + this.goodPriceCardMainOpt + ", bizCampaignType=" + this.bizCampaignType + ", fullResp=" + this.fullResp + ", nGroupBuyToken=" + this.nGroupBuyToken + ", ecomEntranceForm=" + this.ecomEntranceForm + ')';
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final JSONObject getAggParams() {
        return this.aggParams;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorOpenId() {
        return this.authorOpenId;
    }

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final String getCachedEcomScenedId() {
        return this.cachedEcomScenedId;
    }

    public final JSONObject getCachedRequestAdditionsJson() {
        return this.cachedRequestAdditionsJson;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final boolean getClientCacheDisable() {
        return this.clientCacheDisable;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final Map<String, String> getDetailApiImagesConstraint() {
        return this.detailApiImagesConstraint;
    }

    public final String getEcomEntranceForm() {
        return this.ecomEntranceForm;
    }

    public final Boolean getFullResp() {
        return this.fullResp;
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

    public final Integer getHeight() {
        return this.height;
    }

    public final List<String> getIdentifiers() {
        return this.identifiers;
    }

    public final Integer getInternalFeedAB() {
        return this.internalFeedAB;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final LubanParam getLubanParam() {
        return this.lubanParam;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getNGroupBuyToken() {
        return this.nGroupBuyToken;
    }

    public final Map<String, String> getPackApiImagesConstraint() {
        return this.packApiImagesConstraint;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final List<String> getPromotionIds() {
        return this.promotionIds;
    }

    public final String getRankId() {
        return this.rankId;
    }

    /* renamed from: getRequestAdditions, reason: collision with other method in class */
    public final String m331getRequestAdditions() {
        return this.requestAdditions;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final Integer getSameProductScene() {
        return this.sameProductScene;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final Map<String, String> getStoreRecommendApiImageConstraints() {
        return this.storeRecommendApiImageConstraints;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final V4ServerParams getV4ServerParams() {
        return this.v4ServerParams;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final boolean isAds() {
        return this.isAds;
    }

    public final Boolean isFromVideo() {
        return this.isFromVideo;
    }

    public final boolean isPerfOpt() {
        return this.isPerfOpt;
    }

    public final Boolean isPreload() {
        return this.isPreload;
    }

    public final boolean isStar() {
        return this.isStar;
    }

    public final int getCpsReportType() {
        JSONObject requestAdditions = getRequestAdditions();
        if (requestAdditions == null) {
            return 1;
        }
        return requestAdditions.optInt("cps_report_type", 1);
    }

    public final String getCpsTrack() {
        JSONObject requestAdditions = getRequestAdditions();
        if (requestAdditions == null) {
            return null;
        }
        return requestAdditions.optString("cps_track", null);
    }

    public final String getInflowMetaParam() {
        JSONObject requestAdditions = getRequestAdditions();
        if (requestAdditions == null) {
            return null;
        }
        return requestAdditions.optString("inflow_meta_param", null);
    }

    public final String getMarketChannel() {
        JSONObject requestAdditions = getRequestAdditions();
        if (requestAdditions == null) {
            return null;
        }
        return requestAdditions.optString("marketing_channel", null);
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    /* renamed from: isPreload, reason: collision with other method in class */
    public boolean mo332isPreload() {
        return Intrinsics.areEqual(this.isPreload, Boolean.TRUE);
    }

    private final JSONObject getMetaParamsJson() {
        if (this.isPerfOpt) {
            if (this.cachedMetaParamsJson == null) {
                this.cachedMetaParamsJson = AnchorV3ParamKt.toJSONObjectOrNull(this.metaParam);
            }
            return this.cachedMetaParamsJson;
        }
        return AnchorV3ParamKt.toJSONObjectOrNull(this.metaParam);
    }

    private final JSONObject getRequestAdditions() {
        if (this.isPerfOpt) {
            if (this.cachedRequestAdditionsJson == null) {
                this.cachedRequestAdditionsJson = AnchorV3ParamKt.toJSONObjectOrNull(this.requestAdditions);
            }
            return this.cachedRequestAdditionsJson;
        }
        return AnchorV3ParamKt.toJSONObjectOrNull(this.requestAdditions);
    }

    public final String getEnterFrom() {
        String strOptString;
        JSONObject requestAdditions = getRequestAdditions();
        if (requestAdditions == null || (strOptString = requestAdditions.optString("enter_from", null)) == null) {
            return this.sourcePage;
        }
        return strOptString;
    }

    public final boolean fromLive() {
        String strOptString;
        JSONObject metaParamsJson = getMetaParamsJson();
        if ((metaParamsJson != null && (strOptString = metaParamsJson.optString("live_room_id")) != null && AnchorV3ParamKt.isNotNullOrEmpty(strOptString)) || TextUtils.equals(this.sourcePage, "live")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public String getEcomSceneId() {
        String strOptString;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        if (this.isPerfOpt) {
            String str = this.cachedEcomScenedId;
            if (str == null) {
                return "";
            }
            return str;
        }
        JSONObject metaParamsJson = getMetaParamsJson();
        if (metaParamsJson == null || (strOptString = metaParamsJson.optString("entrance_info")) == null || (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(strOptString)) == null || (strOptString2 = jSONObjectOrNull.optString("ecom_scene_id")) == null) {
            return "";
        }
        return strOptString2;
    }

    public AnchorV3PromotionRequestParam() {
        this(null, null, null, "", null, "", null, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, null, false, null, "", false, false, null, 0, 0, null, null, null, null);
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public AnchorV3PromotionRequestParam getSimplifiedCacheKey() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.promotionIds;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        arrayList.add(this.userId);
        String str = this.authorId;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        arrayList.add(str);
        arrayList.add(getEnterFrom());
        String marketChannel = getMarketChannel();
        if (marketChannel != null) {
            str2 = marketChannel;
        }
        arrayList.add(str2);
        arrayList.add(getEcomSceneId());
        return new AnchorV3PromotionRequestParam(null, null, null, "", null, "", null, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, Boolean.FALSE, null, 0, arrayList, false, null, "", false, false, null, 0, 0, null, null, null, null);
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public JSONObject asJsonDescription() throws JSONException {
        String strJoinToString$default;
        String strJoinToString$default2;
        String strJoinToString$default3;
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.promotionIds;
        String strJoinToString$default4 = null;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("promotion_ids", strJoinToString$default);
        jSONObject.put("item_id", this.itemId);
        jSONObject.put("sec_author_id", this.secAuthorId);
        jSONObject.put("meta_param", this.metaParam);
        jSONObject.put("source_page", this.sourcePage);
        jSONObject.put("luban_param", this.lubanParam);
        jSONObject.put("user_id", this.userId);
        jSONObject.put("sec_user_id", this.secUserId);
        jSONObject.put("request_additions", this.requestAdditions);
        jSONObject.put("author_id", this.authorId);
        jSONObject.put("width", this.width);
        jSONObject.put("height", this.height);
        jSONObject.put("rank_id", this.rankId);
        jSONObject.put("internal_feed_ab", this.internalFeedAB);
        jSONObject.put("source_type", this.sourceType);
        jSONObject.put("address_id", this.addressId);
        jSONObject.put("room_id", this.roomId);
        jSONObject.put("product_id", this.productId);
        jSONObject.put("creative_id", this.creativeId);
        jSONObject.put("promotion_id", this.promotionId);
        jSONObject.put("v4_server_params", GsonUtil.toJson(this.v4ServerParams));
        Map<String, String> map = this.packApiImagesConstraint;
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append(entry.getValue());
                arrayList.add(StringBuilderCache.release(sb));
            }
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default2 = null;
        }
        jSONObject.put("pack_image_constraints", strJoinToString$default2);
        Map<String, String> map2 = this.detailApiImagesConstraint;
        if (map2 != null) {
            ArrayList arrayList2 = new ArrayList(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(entry2.getKey());
                sb2.append(entry2.getValue());
                arrayList2.add(StringBuilderCache.release(sb2));
            }
            strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default3 = null;
        }
        jSONObject.put("detail_image_constraints", strJoinToString$default3);
        Map<String, String> map3 = this.storeRecommendApiImageConstraints;
        if (map3 != null) {
            ArrayList arrayList3 = new ArrayList(map3.size());
            for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(entry3.getKey());
                sb3.append(entry3.getValue());
                arrayList3.add(StringBuilderCache.release(sb3));
            }
            strJoinToString$default4 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        jSONObject.put("store_recommend_image_constraints", strJoinToString$default4);
        jSONObject.put("channel_id", this.channelId);
        jSONObject.put("channel_type", this.channelType);
        return jSONObject;
    }

    public final void setAddressId(String str) {
        this.addressId = str;
    }

    public final void setCachedEcomScenedId(String str) {
        this.cachedEcomScenedId = str;
    }

    public final void setCachedRequestAdditionsJson(JSONObject jSONObject) {
        this.cachedRequestAdditionsJson = jSONObject;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setDetailApiImagesConstraint(Map<String, String> map) {
        this.detailApiImagesConstraint = map;
    }

    public final void setFromVideo(Boolean bool) {
        this.isFromVideo = bool;
    }

    public final void setFullResp(Boolean bool) {
        this.fullResp = bool;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setPackApiImagesConstraint(Map<String, String> map) {
        this.packApiImagesConstraint = map;
    }

    public final void setPerfOpt(boolean z) {
        this.isPerfOpt = z;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setStoreRecommendApiImageConstraints(Map<String, String> map) {
        this.storeRecommendApiImageConstraints = map;
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateClientStorage(String str) {
        V4ServerParams v4ServerParams = this.v4ServerParams;
        if (v4ServerParams != null) {
            v4ServerParams.setClientStorageJStr(str);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateFullResp(boolean z) {
        this.fullResp = Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateAddressDetail(String addressList) throws JSONException {
        Intrinsics.checkNotNullParameter(addressList, "addressList");
        updateMarketAddress(new ALambdaS58S1000000_7(addressList, 5));
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateIsAuth(boolean z) {
        String str;
        V4ServerParams v4ServerParams = this.v4ServerParams;
        if (v4ServerParams != null) {
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            v4ServerParams.setAuth(str);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateShopRecommendTabIndex(Integer num) {
        if (num != null) {
            num.intValue();
            V4ServerParams v4ServerParams = this.v4ServerParams;
            if (v4ServerParams != null) {
                v4ServerParams.setShopRecommendTabIndex(num);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateNormalSkuId(String str) {
        String str2;
        V4ServerParams v4ServerParams = this.v4ServerParams;
        if (v4ServerParams != null) {
            v4ServerParams.setNormalSkuId(str);
        }
        V4ServerParams v4ServerParams2 = this.v4ServerParams;
        if (v4ServerParams2 != null) {
            if (AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            v4ServerParams2.setSkuSwitch(str2);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateSkuSwitch(String str) {
        String str2;
        try {
            V4ServerParams v4ServerParams = this.v4ServerParams;
            if (v4ServerParams != null) {
                if (AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                v4ServerParams.setSkuSwitch(str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.anc41", "uskusw", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void updateMarketAddress(Function1<? super JSONObject, Unit> function1) throws JSONException {
        JSONObject jSONObjectOrNull;
        String str = this.metaParam;
        if (str != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str)) != null) {
            JSONObject jSONObjectOrNull2 = AnchorV3ParamKt.toJSONObjectOrNull(jSONObjectOrNull.optString("market_address"));
            if (jSONObjectOrNull2 == null) {
                jSONObjectOrNull2 = new JSONObject();
            }
            function1.invoke(jSONObjectOrNull2);
            jSONObjectOrNull.put("market_address", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2));
            this.metaParam = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateSelectedIds(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                V4ServerParams v4ServerParams = this.v4ServerParams;
                if (v4ServerParams != null) {
                    v4ServerParams.setSelectedIds(new JSONArray((Collection) list).toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.rep.api.anc41", "usel1ids", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam
    public void updateAddressId(String str, Integer num) throws JSONException {
        this.addressId = str;
        if (str != null && num != null) {
            updateMarketAddress(new ALambdaS133S1100000_7(str, num, 3));
        }
    }

    public AnchorV3PromotionRequestParam(List<String> list, String str, String str2, String secAuthorId, String str3, String sourcePage, LubanParam lubanParam, String userId, String secUserId, String str4, String str5, Integer num, Integer num2, String str6, Integer num3, String str7, String str8, String str9, Boolean bool, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, String str10, String str11, V4ServerParams v4ServerParams, Integer num4, Boolean bool2, String str12, Integer num5, List<String> list2, boolean z, JSONObject jSONObject, String authorOpenId, boolean z2, boolean z3, List<String> list3, Integer num6, Integer num7, String str13, Boolean bool3, String str14, String str15) {
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(authorOpenId, "authorOpenId");
        this.promotionIds = list;
        this.promotionId = str;
        this.itemId = str2;
        this.secAuthorId = secAuthorId;
        this.metaParam = str3;
        this.sourcePage = sourcePage;
        this.lubanParam = lubanParam;
        this.userId = userId;
        this.secUserId = secUserId;
        this.requestAdditions = str4;
        this.authorId = str5;
        this.width = num;
        this.height = num2;
        this.rankId = str6;
        this.internalFeedAB = num3;
        this.sourceType = str7;
        this.addressId = str8;
        this.roomId = str9;
        this.isFromVideo = bool;
        this.packApiImagesConstraint = map;
        this.detailApiImagesConstraint = map2;
        this.storeRecommendApiImageConstraints = map3;
        this.productId = str10;
        this.creativeId = str11;
        this.v4ServerParams = v4ServerParams;
        this.sameProductScene = num4;
        this.isPreload = bool2;
        this.channelId = str12;
        this.channelType = num5;
        this.identifiers = list2;
        this.clientCacheDisable = z;
        this.aggParams = jSONObject;
        this.authorOpenId = authorOpenId;
        this.isStar = z2;
        this.isAds = z3;
        this.goodPriceParam = list3;
        this.goodPriceCardGuessLikeOpt = num6;
        this.goodPriceCardMainOpt = num7;
        this.bizCampaignType = str13;
        this.fullResp = bool3;
        this.nGroupBuyToken = str14;
        this.ecomEntranceForm = str15;
    }
}
