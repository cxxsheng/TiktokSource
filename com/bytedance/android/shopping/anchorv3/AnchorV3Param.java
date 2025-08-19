package com.bytedance.android.shopping.anchorv3;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.InnerFlowAdRawData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.FallbackPage;
import com.bytedance.android.shopping.anchorv3.view.SellPointVO;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.android.shopping.feed.model.FullProductFlowConfig;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV3Param implements Serializable {
    public String activityLabel;
    public String activityType;
    public InnerFlowAdRawData adInnerFlowLogExtra;
    public final ECAdLogExtra adLogExtra;
    public final String adType;
    public final String adUiControlParams;
    public ECAnchorV3ExtraData anchorV3ExtraData;
    public String applyCouponIds;
    public final String authorId;
    public final String authorOpenId;
    public final ECBoltParam boltParam;
    public int commentEnterFrom;
    public String commentMonitorName;
    public PromotionProductStruct currentPromotion;
    public final String currentPromotionId;
    public final String eComEntranceFrom;

    @SerializedName("enable_inflow_list")
    public final boolean enableInflowList;
    public final String enterMethod;
    public String entranceInfo;
    public FallbackPage fallbackPage;
    public final Long firstCategoryId;
    public final String firstCategoryName;
    public final Integer followStatus;
    public final String frameCoverImage;
    public final Long frontCategoryId;
    public final String frontCategoryName;
    public String fullPageMonitorName;

    @SerializedName("full_product_flow_config")
    public final FullProductFlowConfig fullProductFlowConfig;
    public final Integer innerLandingImageSearch;
    public boolean isFullScreen;
    public final boolean isLuban;
    public final boolean isOptInflowCode;
    public final String isReceptor;
    public final ECLogExtraData logExtraData;
    public String monitorName;
    public String newMonitorName;
    public final int pageInternalFlowStyle;
    public String pageName;
    public String productId;
    public List<? extends PromotionProductStruct> promotions;
    public String rawCreativeId;
    public final String recommendInfo;
    public final AnchorV3PromotionRequestParam requestParam;
    public final String searchId;
    public final String secAuthorId;
    public SellPointVO sellingPoint;
    public final String sessionId;
    public final int showSkuPanel;
    public final String sourceBtmToken;
    public final String sourceMethod;
    public final AdNationalTaskInfo taskInfo;
    public final ECUIParam uiParam;
    public String v3EventsAdditions;
    public final String videoId;
    public final String whichAccount;

    public final AnchorV3Param copy(AnchorV3PromotionRequestParam requestParam, PromotionProductStruct currentPromotion, String str, List<? extends PromotionProductStruct> list, String str2, String authorId, String secAuthorId, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, String str10, int i, ECUIParam eCUIParam, String str11, String str12, String monitorName, String newMonitorName, String fullPageMonitorName, String commentMonitorName, boolean z2, String str13, ECAnchorV3ExtraData eCAnchorV3ExtraData, ECLogExtraData eCLogExtraData, String str14, String str15, SellPointVO sellPointVO, String str16, String str17, int i2, String str18, String str19, AdNationalTaskInfo adNationalTaskInfo, int i3, String str20, Long l, String str21, Long l2, String str22, String str23, InnerFlowAdRawData innerFlowAdRawData, String str24, String authorOpenId, boolean z3, Integer num2, FullProductFlowConfig fullProductFlowConfig, boolean z4) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(currentPromotion, "currentPromotion");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(newMonitorName, "newMonitorName");
        Intrinsics.checkNotNullParameter(fullPageMonitorName, "fullPageMonitorName");
        Intrinsics.checkNotNullParameter(commentMonitorName, "commentMonitorName");
        Intrinsics.checkNotNullParameter(authorOpenId, "authorOpenId");
        return new AnchorV3Param(requestParam, currentPromotion, str, list, str2, authorId, secAuthorId, eCAdLogExtra, eCBoltParam, num, str3, str4, str5, str6, str7, str8, z, str9, str10, i, eCUIParam, str11, str12, monitorName, newMonitorName, fullPageMonitorName, commentMonitorName, z2, str13, eCAnchorV3ExtraData, eCLogExtraData, str14, str15, sellPointVO, str16, str17, i2, str18, str19, adNationalTaskInfo, i3, str20, l, str21, l2, str22, str23, innerFlowAdRawData, str24, authorOpenId, z3, num2, fullProductFlowConfig, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV3Param)) {
            return false;
        }
        AnchorV3Param anchorV3Param = (AnchorV3Param) obj;
        return Intrinsics.areEqual(this.requestParam, anchorV3Param.requestParam) && Intrinsics.areEqual(this.currentPromotion, anchorV3Param.currentPromotion) && Intrinsics.areEqual(this.productId, anchorV3Param.productId) && Intrinsics.areEqual(this.promotions, anchorV3Param.promotions) && Intrinsics.areEqual(this.currentPromotionId, anchorV3Param.currentPromotionId) && Intrinsics.areEqual(this.authorId, anchorV3Param.authorId) && Intrinsics.areEqual(this.secAuthorId, anchorV3Param.secAuthorId) && Intrinsics.areEqual(this.adLogExtra, anchorV3Param.adLogExtra) && Intrinsics.areEqual(this.boltParam, anchorV3Param.boltParam) && Intrinsics.areEqual(this.followStatus, anchorV3Param.followStatus) && Intrinsics.areEqual(this.enterMethod, anchorV3Param.enterMethod) && Intrinsics.areEqual(this.entranceInfo, anchorV3Param.entranceInfo) && Intrinsics.areEqual(this.sourceBtmToken, anchorV3Param.sourceBtmToken) && Intrinsics.areEqual(this.sourceMethod, anchorV3Param.sourceMethod) && Intrinsics.areEqual(this.searchId, anchorV3Param.searchId) && Intrinsics.areEqual(this.isReceptor, anchorV3Param.isReceptor) && this.isLuban == anchorV3Param.isLuban && Intrinsics.areEqual(this.eComEntranceFrom, anchorV3Param.eComEntranceFrom) && Intrinsics.areEqual(this.v3EventsAdditions, anchorV3Param.v3EventsAdditions) && this.showSkuPanel == anchorV3Param.showSkuPanel && Intrinsics.areEqual(this.uiParam, anchorV3Param.uiParam) && Intrinsics.areEqual(this.applyCouponIds, anchorV3Param.applyCouponIds) && Intrinsics.areEqual(this.whichAccount, anchorV3Param.whichAccount) && Intrinsics.areEqual(this.monitorName, anchorV3Param.monitorName) && Intrinsics.areEqual(this.newMonitorName, anchorV3Param.newMonitorName) && Intrinsics.areEqual(this.fullPageMonitorName, anchorV3Param.fullPageMonitorName) && Intrinsics.areEqual(this.commentMonitorName, anchorV3Param.commentMonitorName) && this.isFullScreen == anchorV3Param.isFullScreen && Intrinsics.areEqual(this.recommendInfo, anchorV3Param.recommendInfo) && Intrinsics.areEqual(this.anchorV3ExtraData, anchorV3Param.anchorV3ExtraData) && Intrinsics.areEqual(this.logExtraData, anchorV3Param.logExtraData) && Intrinsics.areEqual(this.frameCoverImage, anchorV3Param.frameCoverImage) && Intrinsics.areEqual(this.videoId, anchorV3Param.videoId) && Intrinsics.areEqual(this.sellingPoint, anchorV3Param.sellingPoint) && Intrinsics.areEqual(this.activityType, anchorV3Param.activityType) && Intrinsics.areEqual(this.activityLabel, anchorV3Param.activityLabel) && this.commentEnterFrom == anchorV3Param.commentEnterFrom && Intrinsics.areEqual(this.sessionId, anchorV3Param.sessionId) && Intrinsics.areEqual(this.adUiControlParams, anchorV3Param.adUiControlParams) && Intrinsics.areEqual(this.taskInfo, anchorV3Param.taskInfo) && this.pageInternalFlowStyle == anchorV3Param.pageInternalFlowStyle && Intrinsics.areEqual(this.adType, anchorV3Param.adType) && Intrinsics.areEqual(this.frontCategoryId, anchorV3Param.frontCategoryId) && Intrinsics.areEqual(this.frontCategoryName, anchorV3Param.frontCategoryName) && Intrinsics.areEqual(this.firstCategoryId, anchorV3Param.firstCategoryId) && Intrinsics.areEqual(this.firstCategoryName, anchorV3Param.firstCategoryName) && Intrinsics.areEqual(this.pageName, anchorV3Param.pageName) && Intrinsics.areEqual(this.adInnerFlowLogExtra, anchorV3Param.adInnerFlowLogExtra) && Intrinsics.areEqual(this.rawCreativeId, anchorV3Param.rawCreativeId) && Intrinsics.areEqual(this.authorOpenId, anchorV3Param.authorOpenId) && this.isOptInflowCode == anchorV3Param.isOptInflowCode && Intrinsics.areEqual(this.innerLandingImageSearch, anchorV3Param.innerLandingImageSearch) && Intrinsics.areEqual(this.fullProductFlowConfig, anchorV3Param.fullProductFlowConfig) && this.enableInflowList == anchorV3Param.enableInflowList;
    }

    public int hashCode() {
        int iHashCode = ((this.requestParam.hashCode() * 31) + this.currentPromotion.hashCode()) * 31;
        String str = this.productId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<? extends PromotionProductStruct> list = this.promotions;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.currentPromotionId;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.authorId.hashCode()) * 31) + this.secAuthorId.hashCode()) * 31;
        ECAdLogExtra eCAdLogExtra = this.adLogExtra;
        int iHashCode5 = (iHashCode4 + (eCAdLogExtra == null ? 0 : eCAdLogExtra.hashCode())) * 31;
        ECBoltParam eCBoltParam = this.boltParam;
        int iHashCode6 = (iHashCode5 + (eCBoltParam == null ? 0 : eCBoltParam.hashCode())) * 31;
        Integer num = this.followStatus;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.enterMethod;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.entranceInfo;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourceBtmToken;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.sourceMethod;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.searchId;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.isReceptor;
        int iHashCode13 = (((iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31) + (this.isLuban ? 1231 : 1237)) * 31;
        String str9 = this.eComEntranceFrom;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.v3EventsAdditions;
        int iHashCode15 = (((iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.showSkuPanel) * 31;
        ECUIParam eCUIParam = this.uiParam;
        int iHashCode16 = (iHashCode15 + (eCUIParam == null ? 0 : eCUIParam.hashCode())) * 31;
        String str11 = this.applyCouponIds;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.whichAccount;
        int iHashCode18 = (((((((((((iHashCode17 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.monitorName.hashCode()) * 31) + this.newMonitorName.hashCode()) * 31) + this.fullPageMonitorName.hashCode()) * 31) + this.commentMonitorName.hashCode()) * 31) + (this.isFullScreen ? 1231 : 1237)) * 31;
        String str13 = this.recommendInfo;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ECAnchorV3ExtraData eCAnchorV3ExtraData = this.anchorV3ExtraData;
        int iHashCode20 = (iHashCode19 + (eCAnchorV3ExtraData == null ? 0 : eCAnchorV3ExtraData.hashCode())) * 31;
        ECLogExtraData eCLogExtraData = this.logExtraData;
        int iHashCode21 = (iHashCode20 + (eCLogExtraData == null ? 0 : eCLogExtraData.hashCode())) * 31;
        String str14 = this.frameCoverImage;
        int iHashCode22 = (iHashCode21 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.videoId;
        int iHashCode23 = (iHashCode22 + (str15 == null ? 0 : str15.hashCode())) * 31;
        SellPointVO sellPointVO = this.sellingPoint;
        int iHashCode24 = (iHashCode23 + (sellPointVO == null ? 0 : sellPointVO.hashCode())) * 31;
        String str16 = this.activityType;
        int iHashCode25 = (iHashCode24 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.activityLabel;
        int iHashCode26 = (((iHashCode25 + (str17 == null ? 0 : str17.hashCode())) * 31) + this.commentEnterFrom) * 31;
        String str18 = this.sessionId;
        int iHashCode27 = (iHashCode26 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.adUiControlParams;
        int iHashCode28 = (iHashCode27 + (str19 == null ? 0 : str19.hashCode())) * 31;
        AdNationalTaskInfo adNationalTaskInfo = this.taskInfo;
        int iHashCode29 = (((iHashCode28 + (adNationalTaskInfo == null ? 0 : adNationalTaskInfo.hashCode())) * 31) + this.pageInternalFlowStyle) * 31;
        String str20 = this.adType;
        int iHashCode30 = (iHashCode29 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Long l = this.frontCategoryId;
        int iHashCode31 = (iHashCode30 + (l == null ? 0 : l.hashCode())) * 31;
        String str21 = this.frontCategoryName;
        int iHashCode32 = (iHashCode31 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Long l2 = this.firstCategoryId;
        int iHashCode33 = (iHashCode32 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str22 = this.firstCategoryName;
        int iHashCode34 = (iHashCode33 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.pageName;
        int iHashCode35 = (iHashCode34 + (str23 == null ? 0 : str23.hashCode())) * 31;
        InnerFlowAdRawData innerFlowAdRawData = this.adInnerFlowLogExtra;
        int iHashCode36 = (iHashCode35 + (innerFlowAdRawData == null ? 0 : innerFlowAdRawData.hashCode())) * 31;
        String str24 = this.rawCreativeId;
        int iHashCode37 = (((((iHashCode36 + (str24 == null ? 0 : str24.hashCode())) * 31) + this.authorOpenId.hashCode()) * 31) + (this.isOptInflowCode ? 1231 : 1237)) * 31;
        Integer num2 = this.innerLandingImageSearch;
        int iHashCode38 = (iHashCode37 + (num2 == null ? 0 : num2.hashCode())) * 31;
        FullProductFlowConfig fullProductFlowConfig = this.fullProductFlowConfig;
        return ((iHashCode38 + (fullProductFlowConfig != null ? fullProductFlowConfig.hashCode() : 0)) * 31) + (this.enableInflowList ? 1231 : 1237);
    }

    public String toString() {
        return "AnchorV3Param(requestParam=" + this.requestParam + ", currentPromotion=" + this.currentPromotion + ", productId=" + this.productId + ", promotions=" + this.promotions + ", currentPromotionId=" + this.currentPromotionId + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", adLogExtra=" + this.adLogExtra + ", boltParam=" + this.boltParam + ", followStatus=" + this.followStatus + ", enterMethod=" + this.enterMethod + ", entranceInfo=" + this.entranceInfo + ", sourceBtmToken=" + this.sourceBtmToken + ", sourceMethod=" + this.sourceMethod + ", searchId=" + this.searchId + ", isReceptor=" + this.isReceptor + ", isLuban=" + this.isLuban + ", eComEntranceFrom=" + this.eComEntranceFrom + ", v3EventsAdditions=" + this.v3EventsAdditions + ", showSkuPanel=" + this.showSkuPanel + ", uiParam=" + this.uiParam + ", applyCouponIds=" + this.applyCouponIds + ", whichAccount=" + this.whichAccount + ", monitorName=" + this.monitorName + ", newMonitorName=" + this.newMonitorName + ", fullPageMonitorName=" + this.fullPageMonitorName + ", commentMonitorName=" + this.commentMonitorName + ", isFullScreen=" + this.isFullScreen + ", recommendInfo=" + this.recommendInfo + ", anchorV3ExtraData=" + this.anchorV3ExtraData + ", logExtraData=" + this.logExtraData + ", frameCoverImage=" + this.frameCoverImage + ", videoId=" + this.videoId + ", sellingPoint=" + this.sellingPoint + ", activityType=" + this.activityType + ", activityLabel=" + this.activityLabel + ", commentEnterFrom=" + this.commentEnterFrom + ", sessionId=" + this.sessionId + ", adUiControlParams=" + this.adUiControlParams + ", taskInfo=" + this.taskInfo + ", pageInternalFlowStyle=" + this.pageInternalFlowStyle + ", adType=" + this.adType + ", frontCategoryId=" + this.frontCategoryId + ", frontCategoryName=" + this.frontCategoryName + ", firstCategoryId=" + this.firstCategoryId + ", firstCategoryName=" + this.firstCategoryName + ", pageName=" + this.pageName + ", adInnerFlowLogExtra=" + this.adInnerFlowLogExtra + ", rawCreativeId=" + this.rawCreativeId + ", authorOpenId=" + this.authorOpenId + ", isOptInflowCode=" + this.isOptInflowCode + ", innerLandingImageSearch=" + this.innerLandingImageSearch + ", fullProductFlowConfig=" + this.fullProductFlowConfig + ", enableInflowList=" + this.enableInflowList + ')';
    }

    public final String getActivityLabel() {
        return this.activityLabel;
    }

    public final String getActivityType() {
        return this.activityType;
    }

    public final InnerFlowAdRawData getAdInnerFlowLogExtra() {
        return this.adInnerFlowLogExtra;
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAdType() {
        return this.adType;
    }

    public final String getAdUiControlParams() {
        return this.adUiControlParams;
    }

    public final ECAnchorV3ExtraData getAnchorV3ExtraData() {
        return this.anchorV3ExtraData;
    }

    public final String getApplyCouponIds() {
        return this.applyCouponIds;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorOpenId() {
        return this.authorOpenId;
    }

    public final ECBoltParam getBoltParam() {
        return this.boltParam;
    }

    public final int getCommentEnterFrom() {
        return this.commentEnterFrom;
    }

    public final String getCommentMonitorName() {
        return this.commentMonitorName;
    }

    public final PromotionProductStruct getCurrentPromotion() {
        return this.currentPromotion;
    }

    public final String getCurrentPromotionId() {
        return this.currentPromotionId;
    }

    public final String getEComEntranceFrom() {
        return this.eComEntranceFrom;
    }

    public final boolean getEnableInflowList() {
        return this.enableInflowList;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final FallbackPage getFallbackPage() {
        return this.fallbackPage;
    }

    public final Long getFirstCategoryId() {
        return this.firstCategoryId;
    }

    public final String getFirstCategoryName() {
        return this.firstCategoryName;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getFrameCoverImage() {
        return this.frameCoverImage;
    }

    public final Long getFrontCategoryId() {
        return this.frontCategoryId;
    }

    public final String getFrontCategoryName() {
        return this.frontCategoryName;
    }

    public final String getFullPageMonitorName() {
        return this.fullPageMonitorName;
    }

    public final FullProductFlowConfig getFullProductFlowConfig() {
        return this.fullProductFlowConfig;
    }

    public final Integer getInnerLandingImageSearch() {
        return this.innerLandingImageSearch;
    }

    public final ECLogExtraData getLogExtraData() {
        return this.logExtraData;
    }

    public final String getMonitorName() {
        return this.monitorName;
    }

    public final String getNewMonitorName() {
        return this.newMonitorName;
    }

    public final int getPageInternalFlowStyle() {
        return this.pageInternalFlowStyle;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<PromotionProductStruct> getPromotions() {
        return this.promotions;
    }

    public final String getRawCreativeId() {
        return this.rawCreativeId;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final AnchorV3PromotionRequestParam getRequestParam() {
        return this.requestParam;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final SellPointVO getSellingPoint() {
        return this.sellingPoint;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getShowSkuPanel() {
        return this.showSkuPanel;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final AdNationalTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final ECUIParam getUiParam() {
        return this.uiParam;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isOptInflowCode() {
        return this.isOptInflowCode;
    }

    public final String isReceptor() {
        return this.isReceptor;
    }

    public final void setActivityLabel(String str) {
        this.activityLabel = str;
    }

    public final void setActivityType(String str) {
        this.activityType = str;
    }

    public final void setAdInnerFlowLogExtra(InnerFlowAdRawData innerFlowAdRawData) {
        this.adInnerFlowLogExtra = innerFlowAdRawData;
    }

    public final void setAnchorV3ExtraData(ECAnchorV3ExtraData eCAnchorV3ExtraData) {
        this.anchorV3ExtraData = eCAnchorV3ExtraData;
    }

    public final void setApplyCouponIds(String str) {
        this.applyCouponIds = str;
    }

    public final void setCommentEnterFrom(int i) {
        this.commentEnterFrom = i;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setFallbackPage(FallbackPage fallbackPage) {
        this.fallbackPage = fallbackPage;
    }

    public final void setFullScreen(boolean z) {
        this.isFullScreen = z;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotions(List<? extends PromotionProductStruct> list) {
        this.promotions = list;
    }

    public final void setRawCreativeId(String str) {
        this.rawCreativeId = str;
    }

    public final void setSellingPoint(SellPointVO sellPointVO) {
        this.sellingPoint = sellPointVO;
    }

    public final void setV3EventsAdditions(String str) {
        this.v3EventsAdditions = str;
    }

    public final void setCommentMonitorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commentMonitorName = str;
    }

    public final void setCurrentPromotion(PromotionProductStruct promotionProductStruct) {
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<set-?>");
        this.currentPromotion = promotionProductStruct;
    }

    public final void setFullPageMonitorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fullPageMonitorName = str;
    }

    public final void setMonitorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.monitorName = str;
    }

    public final void setNewMonitorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.newMonitorName = str;
    }

    public AnchorV3Param(AnchorV3PromotionRequestParam requestParam, PromotionProductStruct currentPromotion, String str, List<? extends PromotionProductStruct> list, String str2, String authorId, String secAuthorId, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, String str10, int i, ECUIParam eCUIParam, String str11, String str12, String monitorName, String newMonitorName, String fullPageMonitorName, String commentMonitorName, boolean z2, String str13, ECAnchorV3ExtraData eCAnchorV3ExtraData, ECLogExtraData eCLogExtraData, String str14, String str15, SellPointVO sellPointVO, String str16, String str17, int i2, String str18, String str19, AdNationalTaskInfo adNationalTaskInfo, int i3, String str20, Long l, String str21, Long l2, String str22, String str23, InnerFlowAdRawData innerFlowAdRawData, String str24, String authorOpenId, boolean z3, Integer num2, FullProductFlowConfig fullProductFlowConfig, boolean z4) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(currentPromotion, "currentPromotion");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(newMonitorName, "newMonitorName");
        Intrinsics.checkNotNullParameter(fullPageMonitorName, "fullPageMonitorName");
        Intrinsics.checkNotNullParameter(commentMonitorName, "commentMonitorName");
        Intrinsics.checkNotNullParameter(authorOpenId, "authorOpenId");
        this.requestParam = requestParam;
        this.currentPromotion = currentPromotion;
        this.productId = str;
        this.promotions = list;
        this.currentPromotionId = str2;
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.followStatus = num;
        this.enterMethod = str3;
        this.entranceInfo = str4;
        this.sourceBtmToken = str5;
        this.sourceMethod = str6;
        this.searchId = str7;
        this.isReceptor = str8;
        this.isLuban = z;
        this.eComEntranceFrom = str9;
        this.v3EventsAdditions = str10;
        this.showSkuPanel = i;
        this.uiParam = eCUIParam;
        this.applyCouponIds = str11;
        this.whichAccount = str12;
        this.monitorName = monitorName;
        this.newMonitorName = newMonitorName;
        this.fullPageMonitorName = fullPageMonitorName;
        this.commentMonitorName = commentMonitorName;
        this.isFullScreen = z2;
        this.recommendInfo = str13;
        this.anchorV3ExtraData = eCAnchorV3ExtraData;
        this.logExtraData = eCLogExtraData;
        this.frameCoverImage = str14;
        this.videoId = str15;
        this.sellingPoint = sellPointVO;
        this.activityType = str16;
        this.activityLabel = str17;
        this.commentEnterFrom = i2;
        this.sessionId = str18;
        this.adUiControlParams = str19;
        this.taskInfo = adNationalTaskInfo;
        this.pageInternalFlowStyle = i3;
        this.adType = str20;
        this.frontCategoryId = l;
        this.frontCategoryName = str21;
        this.firstCategoryId = l2;
        this.firstCategoryName = str22;
        this.pageName = str23;
        this.adInnerFlowLogExtra = innerFlowAdRawData;
        this.rawCreativeId = str24;
        this.authorOpenId = authorOpenId;
        this.isOptInflowCode = z3;
        this.innerLandingImageSearch = num2;
        this.fullProductFlowConfig = fullProductFlowConfig;
        this.enableInflowList = z4;
    }
}
