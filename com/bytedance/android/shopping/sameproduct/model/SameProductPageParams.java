package com.bytedance.android.shopping.sameproduct.model;

import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SameProductPageParams implements Serializable {
    public final String authorId;
    public final String ecomEntranceForm;
    public final String enterFrom;
    public String entranceInfo;
    public final List<String> filterProductIds;
    public final Integer followStatus;
    public final boolean isFromFlowGuessULike;
    public final boolean isFullScreenFlowPage;
    public final String isReceptor;
    public AnchorV3PromotionRequestParam mainCardRequestParam;
    public final String mainProductId;
    public final boolean mainProductIsValid;
    public final String mainProductRecommendInfo;
    public final String mainProductRequestId;
    public final String mainPromotionId;
    public final String metaParams;
    public final String requestAdditions;
    public final int sameProductStyle;
    public final String secAuthorId;
    public final String secUserId;
    public final String shopId;
    public final String userId;
    public final String v3EventsAdditions;
    public final String videoId;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEcomEntranceForm() {
        return this.ecomEntranceForm;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final List<String> getFilterProductIds() {
        return this.filterProductIds;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final AnchorV3PromotionRequestParam getMainCardRequestParam() {
        return this.mainCardRequestParam;
    }

    public final String getMainProductId() {
        return this.mainProductId;
    }

    public final boolean getMainProductIsValid() {
        return this.mainProductIsValid;
    }

    public final String getMainProductRecommendInfo() {
        return this.mainProductRecommendInfo;
    }

    public final String getMainProductRequestId() {
        return this.mainProductRequestId;
    }

    public final String getMainPromotionId() {
        return this.mainPromotionId;
    }

    public final String getMetaParams() {
        return this.metaParams;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final int getSameProductStyle() {
        return this.sameProductStyle;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final boolean isFromFlowGuessULike() {
        return this.isFromFlowGuessULike;
    }

    public final boolean isFullScreenFlowPage() {
        return this.isFullScreenFlowPage;
    }

    public final String isReceptor() {
        return this.isReceptor;
    }

    public SameProductPageParams() {
        this("", "", false, 0, false, false, "", "", "", "", "", "", "", null, "", null, null, null, null, null, null, null, null, null);
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setMainCardRequestParam(AnchorV3PromotionRequestParam anchorV3PromotionRequestParam) {
        this.mainCardRequestParam = anchorV3PromotionRequestParam;
    }

    public SameProductPageParams(String mainProductId, String mainPromotionId, boolean z, int i, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, AnchorV3PromotionRequestParam anchorV3PromotionRequestParam, String str14, String str15, List<String> list) {
        Intrinsics.checkNotNullParameter(mainProductId, "mainProductId");
        Intrinsics.checkNotNullParameter(mainPromotionId, "mainPromotionId");
        this.mainProductId = mainProductId;
        this.mainPromotionId = mainPromotionId;
        this.mainProductIsValid = z;
        this.sameProductStyle = i;
        this.isFromFlowGuessULike = z2;
        this.isFullScreenFlowPage = z3;
        this.authorId = str;
        this.secAuthorId = str2;
        this.userId = str3;
        this.secUserId = str4;
        this.videoId = str5;
        this.shopId = str6;
        this.enterFrom = str7;
        this.followStatus = num;
        this.ecomEntranceForm = str8;
        this.metaParams = str9;
        this.entranceInfo = str10;
        this.requestAdditions = str11;
        this.v3EventsAdditions = str12;
        this.isReceptor = str13;
        this.mainCardRequestParam = anchorV3PromotionRequestParam;
        this.mainProductRequestId = str14;
        this.mainProductRecommendInfo = str15;
        this.filterProductIds = list;
    }
}
