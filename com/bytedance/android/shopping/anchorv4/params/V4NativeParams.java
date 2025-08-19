package com.bytedance.android.shopping.anchorv4.params;

import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv4.components.WindowConfig;
import com.bytedance.android.shopping.anchorv4.productlist.api.ProductListParams;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.ECShareFission;
import com.bytedance.android.shopping.api.anchorv3.WireFrameSchemaInfo;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class V4NativeParams implements Serializable {
    public final ECAdLogParams adLogParams;
    public final String adUiControlParams;
    public final ECAnchorV3ExtraData anchorV3ExtraData;
    public final boolean asyncInflate;
    public final String bcmParams;
    public final String carrierType;
    public final String clearScreenUpon;
    public final String covImageUri;
    public final Map<String, String> detailApiImagesConstraint;
    public final boolean disableLiveWindow;
    public final String firstCid;
    public final String fractionListenerId;
    public final String frameCovImage;
    public final boolean fromLive;
    public boolean fromLiveCartList;
    public boolean fromProductList;
    public final boolean fullMode;
    public final Integer height;
    public final boolean isFromFeedProductGuessULike;
    public final String itemId;
    public final String liveHotSaleComponent;
    public final String liveRoomId;
    public final String maskColor;
    public final String pageStateListenerExtra;
    public final String pageStateListenerId;
    public final int panelHeight;
    public final Integer panelHeightPercent;

    @SerializedName("pdp_event_transparent_id")
    public final String pdpEventTransparentId;
    public final String pendantParams;
    public final String productId;
    public final ProductListParams productListParams;
    public final ECSceneTransitionData sceneTransitionData;
    public final ECShareFission shareFission;
    public final String shopId;
    public final boolean showShareBtnAnimation;
    public final int showSkuPanel;
    public final String sourceBtmToken;
    public final String sourcePage;
    public final Map<String, String> storeRecommendApiImageConstraints;
    public final AdNationalTaskInfo taskInfo;
    public final Lazy taskRequestParams$delegate;
    public final String topLabelText;
    public final Integer touTiaoAppId;
    public final String userId;
    public final String v3EventsAdditions;
    public final Integer width;
    public final WindowConfig windowConfig;
    public final WireFrameSchemaInfo wireFrameSchemaInfo;

    public final V4NativeParams copy(boolean z, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, String str6, boolean z4, String str7, String str8, String str9, ECShareFission eCShareFission, ECAdLogParams eCAdLogParams, Map<String, String> map, Map<String, String> map2, boolean z5, String str10, String str11, boolean z6, String str12, ECSceneTransitionData eCSceneTransitionData, WireFrameSchemaInfo wireFrameSchemaInfo, boolean z7, int i, String str13, WindowConfig windowConfig, String str14, String str15, String str16, Integer num, Integer num2, ECAnchorV3ExtraData eCAnchorV3ExtraData, String str17, String str18, int i2, AdNationalTaskInfo adNationalTaskInfo, String str19, String str20, String str21, Integer num3, boolean z8, ProductListParams productListParams, String str22, Integer num4, String str23) {
        return new V4NativeParams(z, z2, z3, str, str2, str3, str4, str5, str6, z4, str7, str8, str9, eCShareFission, eCAdLogParams, map, map2, z5, str10, str11, z6, str12, eCSceneTransitionData, wireFrameSchemaInfo, z7, i, str13, windowConfig, str14, str15, str16, num, num2, eCAnchorV3ExtraData, str17, str18, i2, adNationalTaskInfo, str19, str20, str21, num3, z8, productListParams, str22, num4, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V4NativeParams)) {
            return false;
        }
        V4NativeParams v4NativeParams = (V4NativeParams) obj;
        return this.fullMode == v4NativeParams.fullMode && this.fromLive == v4NativeParams.fromLive && this.fromLiveCartList == v4NativeParams.fromLiveCartList && Intrinsics.areEqual(this.productId, v4NativeParams.productId) && Intrinsics.areEqual(this.itemId, v4NativeParams.itemId) && Intrinsics.areEqual(this.shopId, v4NativeParams.shopId) && Intrinsics.areEqual(this.firstCid, v4NativeParams.firstCid) && Intrinsics.areEqual(this.liveRoomId, v4NativeParams.liveRoomId) && Intrinsics.areEqual(this.v3EventsAdditions, v4NativeParams.v3EventsAdditions) && this.disableLiveWindow == v4NativeParams.disableLiveWindow && Intrinsics.areEqual(this.sourcePage, v4NativeParams.sourcePage) && Intrinsics.areEqual(this.carrierType, v4NativeParams.carrierType) && Intrinsics.areEqual(this.liveHotSaleComponent, v4NativeParams.liveHotSaleComponent) && Intrinsics.areEqual(this.shareFission, v4NativeParams.shareFission) && Intrinsics.areEqual(this.adLogParams, v4NativeParams.adLogParams) && Intrinsics.areEqual(this.detailApiImagesConstraint, v4NativeParams.detailApiImagesConstraint) && Intrinsics.areEqual(this.storeRecommendApiImageConstraints, v4NativeParams.storeRecommendApiImageConstraints) && this.isFromFeedProductGuessULike == v4NativeParams.isFromFeedProductGuessULike && Intrinsics.areEqual(this.frameCovImage, v4NativeParams.frameCovImage) && Intrinsics.areEqual(this.covImageUri, v4NativeParams.covImageUri) && this.showShareBtnAnimation == v4NativeParams.showShareBtnAnimation && Intrinsics.areEqual(this.maskColor, v4NativeParams.maskColor) && Intrinsics.areEqual(this.sceneTransitionData, v4NativeParams.sceneTransitionData) && Intrinsics.areEqual(this.wireFrameSchemaInfo, v4NativeParams.wireFrameSchemaInfo) && this.asyncInflate == v4NativeParams.asyncInflate && this.showSkuPanel == v4NativeParams.showSkuPanel && Intrinsics.areEqual(this.adUiControlParams, v4NativeParams.adUiControlParams) && Intrinsics.areEqual(this.windowConfig, v4NativeParams.windowConfig) && Intrinsics.areEqual(this.fractionListenerId, v4NativeParams.fractionListenerId) && Intrinsics.areEqual(this.pageStateListenerId, v4NativeParams.pageStateListenerId) && Intrinsics.areEqual(this.pageStateListenerExtra, v4NativeParams.pageStateListenerExtra) && Intrinsics.areEqual(this.width, v4NativeParams.width) && Intrinsics.areEqual(this.height, v4NativeParams.height) && Intrinsics.areEqual(this.anchorV3ExtraData, v4NativeParams.anchorV3ExtraData) && Intrinsics.areEqual(this.userId, v4NativeParams.userId) && Intrinsics.areEqual(this.clearScreenUpon, v4NativeParams.clearScreenUpon) && this.panelHeight == v4NativeParams.panelHeight && Intrinsics.areEqual(this.taskInfo, v4NativeParams.taskInfo) && Intrinsics.areEqual(this.sourceBtmToken, v4NativeParams.sourceBtmToken) && Intrinsics.areEqual(this.bcmParams, v4NativeParams.bcmParams) && Intrinsics.areEqual(this.topLabelText, v4NativeParams.topLabelText) && Intrinsics.areEqual(this.panelHeightPercent, v4NativeParams.panelHeightPercent) && this.fromProductList == v4NativeParams.fromProductList && Intrinsics.areEqual(this.productListParams, v4NativeParams.productListParams) && Intrinsics.areEqual(this.pendantParams, v4NativeParams.pendantParams) && Intrinsics.areEqual(this.touTiaoAppId, v4NativeParams.touTiaoAppId) && Intrinsics.areEqual(this.pdpEventTransparentId, v4NativeParams.pdpEventTransparentId);
    }

    public int hashCode() {
        int i = (((((this.fullMode ? 1231 : 1237) * 31) + (this.fromLive ? 1231 : 1237)) * 31) + (this.fromLiveCartList ? 1231 : 1237)) * 31;
        String str = this.productId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstCid;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.liveRoomId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.v3EventsAdditions;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.disableLiveWindow ? 1231 : 1237)) * 31;
        String str7 = this.sourcePage;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.carrierType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.liveHotSaleComponent;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        ECShareFission eCShareFission = this.shareFission;
        int iHashCode10 = (iHashCode9 + (eCShareFission == null ? 0 : eCShareFission.hashCode())) * 31;
        ECAdLogParams eCAdLogParams = this.adLogParams;
        int iHashCode11 = (iHashCode10 + (eCAdLogParams == null ? 0 : eCAdLogParams.hashCode())) * 31;
        Map<String, String> map = this.detailApiImagesConstraint;
        int iHashCode12 = (iHashCode11 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.storeRecommendApiImageConstraints;
        int iHashCode13 = (((iHashCode12 + (map2 == null ? 0 : map2.hashCode())) * 31) + (this.isFromFeedProductGuessULike ? 1231 : 1237)) * 31;
        String str10 = this.frameCovImage;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.covImageUri;
        int iHashCode15 = (((iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31) + (this.showShareBtnAnimation ? 1231 : 1237)) * 31;
        String str12 = this.maskColor;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        ECSceneTransitionData eCSceneTransitionData = this.sceneTransitionData;
        int iHashCode17 = (iHashCode16 + (eCSceneTransitionData == null ? 0 : eCSceneTransitionData.hashCode())) * 31;
        WireFrameSchemaInfo wireFrameSchemaInfo = this.wireFrameSchemaInfo;
        int iHashCode18 = (((((iHashCode17 + (wireFrameSchemaInfo == null ? 0 : wireFrameSchemaInfo.hashCode())) * 31) + (this.asyncInflate ? 1231 : 1237)) * 31) + this.showSkuPanel) * 31;
        String str13 = this.adUiControlParams;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        WindowConfig windowConfig = this.windowConfig;
        int iHashCode20 = (iHashCode19 + (windowConfig == null ? 0 : windowConfig.hashCode())) * 31;
        String str14 = this.fractionListenerId;
        int iHashCode21 = (iHashCode20 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.pageStateListenerId;
        int iHashCode22 = (iHashCode21 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.pageStateListenerExtra;
        int iHashCode23 = (iHashCode22 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode24 = (iHashCode23 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode25 = (iHashCode24 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ECAnchorV3ExtraData eCAnchorV3ExtraData = this.anchorV3ExtraData;
        int iHashCode26 = (iHashCode25 + (eCAnchorV3ExtraData == null ? 0 : eCAnchorV3ExtraData.hashCode())) * 31;
        String str17 = this.userId;
        int iHashCode27 = (iHashCode26 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.clearScreenUpon;
        int iHashCode28 = (((iHashCode27 + (str18 == null ? 0 : str18.hashCode())) * 31) + this.panelHeight) * 31;
        AdNationalTaskInfo adNationalTaskInfo = this.taskInfo;
        int iHashCode29 = (iHashCode28 + (adNationalTaskInfo == null ? 0 : adNationalTaskInfo.hashCode())) * 31;
        String str19 = this.sourceBtmToken;
        int iHashCode30 = (iHashCode29 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.bcmParams;
        int iHashCode31 = (iHashCode30 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.topLabelText;
        int iHashCode32 = (iHashCode31 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Integer num3 = this.panelHeightPercent;
        int iHashCode33 = (((iHashCode32 + (num3 == null ? 0 : num3.hashCode())) * 31) + (this.fromProductList ? 1231 : 1237)) * 31;
        ProductListParams productListParams = this.productListParams;
        int iHashCode34 = (iHashCode33 + (productListParams == null ? 0 : productListParams.hashCode())) * 31;
        String str22 = this.pendantParams;
        int iHashCode35 = (iHashCode34 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Integer num4 = this.touTiaoAppId;
        int iHashCode36 = (iHashCode35 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str23 = this.pdpEventTransparentId;
        return iHashCode36 + (str23 != null ? str23.hashCode() : 0);
    }

    public String toString() {
        return "V4NativeParams(fullMode=" + this.fullMode + ", fromLive=" + this.fromLive + ", fromLiveCartList=" + this.fromLiveCartList + ", productId=" + this.productId + ", itemId=" + this.itemId + ", shopId=" + this.shopId + ", firstCid=" + this.firstCid + ", liveRoomId=" + this.liveRoomId + ", v3EventsAdditions=" + this.v3EventsAdditions + ", disableLiveWindow=" + this.disableLiveWindow + ", sourcePage=" + this.sourcePage + ", carrierType=" + this.carrierType + ", liveHotSaleComponent=" + this.liveHotSaleComponent + ", shareFission=" + this.shareFission + ", adLogParams=" + this.adLogParams + ", detailApiImagesConstraint=" + this.detailApiImagesConstraint + ", storeRecommendApiImageConstraints=" + this.storeRecommendApiImageConstraints + ", isFromFeedProductGuessULike=" + this.isFromFeedProductGuessULike + ", frameCovImage=" + this.frameCovImage + ", covImageUri=" + this.covImageUri + ", showShareBtnAnimation=" + this.showShareBtnAnimation + ", maskColor=" + this.maskColor + ", sceneTransitionData=" + this.sceneTransitionData + ", wireFrameSchemaInfo=" + this.wireFrameSchemaInfo + ", asyncInflate=" + this.asyncInflate + ", showSkuPanel=" + this.showSkuPanel + ", adUiControlParams=" + this.adUiControlParams + ", windowConfig=" + this.windowConfig + ", fractionListenerId=" + this.fractionListenerId + ", pageStateListenerId=" + this.pageStateListenerId + ", pageStateListenerExtra=" + this.pageStateListenerExtra + ", width=" + this.width + ", height=" + this.height + ", anchorV3ExtraData=" + this.anchorV3ExtraData + ", userId=" + this.userId + ", clearScreenUpon=" + this.clearScreenUpon + ", panelHeight=" + this.panelHeight + ", taskInfo=" + this.taskInfo + ", sourceBtmToken=" + this.sourceBtmToken + ", bcmParams=" + this.bcmParams + ", topLabelText=" + this.topLabelText + ", panelHeightPercent=" + this.panelHeightPercent + ", fromProductList=" + this.fromProductList + ", productListParams=" + this.productListParams + ", pendantParams=" + this.pendantParams + ", touTiaoAppId=" + this.touTiaoAppId + ", pdpEventTransparentId=" + this.pdpEventTransparentId + ')';
    }

    public final ECAdLogParams getAdLogParams() {
        return this.adLogParams;
    }

    public final String getAdUiControlParams() {
        return this.adUiControlParams;
    }

    public final ECAnchorV3ExtraData getAnchorV3ExtraData() {
        return this.anchorV3ExtraData;
    }

    public final boolean getAsyncInflate() {
        return this.asyncInflate;
    }

    public final String getBcmParams() {
        return this.bcmParams;
    }

    public final String getCarrierType() {
        return this.carrierType;
    }

    public final String getClearScreenUpon() {
        return this.clearScreenUpon;
    }

    public final String getCovImageUri() {
        return this.covImageUri;
    }

    public final Map<String, String> getDetailApiImagesConstraint() {
        return this.detailApiImagesConstraint;
    }

    public final boolean getDisableLiveWindow() {
        return this.disableLiveWindow;
    }

    public final String getFirstCid() {
        return this.firstCid;
    }

    public final String getFractionListenerId() {
        return this.fractionListenerId;
    }

    public final String getFrameCovImage() {
        return this.frameCovImage;
    }

    public final boolean getFromLive() {
        return this.fromLive;
    }

    public final boolean getFromLiveCartList() {
        return this.fromLiveCartList;
    }

    public final boolean getFromProductList() {
        return this.fromProductList;
    }

    public final boolean getFullMode() {
        return this.fullMode;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLiveHotSaleComponent() {
        return this.liveHotSaleComponent;
    }

    public final String getLiveRoomId() {
        return this.liveRoomId;
    }

    public final String getMaskColor() {
        return this.maskColor;
    }

    public final String getPageStateListenerExtra() {
        return this.pageStateListenerExtra;
    }

    public final String getPageStateListenerId() {
        return this.pageStateListenerId;
    }

    public final int getPanelHeight() {
        return this.panelHeight;
    }

    public final Integer getPanelHeightPercent() {
        return this.panelHeightPercent;
    }

    public final String getPdpEventTransparentId() {
        return this.pdpEventTransparentId;
    }

    public final String getPendantParams() {
        return this.pendantParams;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final ProductListParams getProductListParams() {
        return this.productListParams;
    }

    public final ECSceneTransitionData getSceneTransitionData() {
        return this.sceneTransitionData;
    }

    public final ECShareFission getShareFission() {
        return this.shareFission;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShowShareBtnAnimation() {
        return this.showShareBtnAnimation;
    }

    public final int getShowSkuPanel() {
        return this.showSkuPanel;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Map<String, String> getStoreRecommendApiImageConstraints() {
        return this.storeRecommendApiImageConstraints;
    }

    public final AdNationalTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public final String getTopLabelText() {
        return this.topLabelText;
    }

    public final Integer getTouTiaoAppId() {
        return this.touTiaoAppId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final WindowConfig getWindowConfig() {
        return this.windowConfig;
    }

    public final WireFrameSchemaInfo getWireFrameSchemaInfo() {
        return this.wireFrameSchemaInfo;
    }

    public final boolean isFromFeedProductGuessULike() {
        return this.isFromFeedProductGuessULike;
    }

    public final JSONObject getTaskRequestParams() {
        return (JSONObject) this.taskRequestParams$delegate.getValue();
    }

    public V4NativeParams() {
        this(false, false, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, null, null, false, null, null, null, true, 0, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, false, null, null, 0, null);
    }

    public final void setFromLiveCartList(boolean z) {
        this.fromLiveCartList = z;
    }

    public final void setFromProductList(boolean z) {
        this.fromProductList = z;
    }

    public V4NativeParams(boolean z, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, String str6, boolean z4, String str7, String str8, String str9, ECShareFission eCShareFission, ECAdLogParams eCAdLogParams, Map<String, String> map, Map<String, String> map2, boolean z5, String str10, String str11, boolean z6, String str12, ECSceneTransitionData eCSceneTransitionData, WireFrameSchemaInfo wireFrameSchemaInfo, boolean z7, int i, String str13, WindowConfig windowConfig, String str14, String str15, String str16, Integer num, Integer num2, ECAnchorV3ExtraData eCAnchorV3ExtraData, String str17, String str18, int i2, AdNationalTaskInfo adNationalTaskInfo, String str19, String str20, String str21, Integer num3, boolean z8, ProductListParams productListParams, String str22, Integer num4, String str23) {
        this.fullMode = z;
        this.fromLive = z2;
        this.fromLiveCartList = z3;
        this.productId = str;
        this.itemId = str2;
        this.shopId = str3;
        this.firstCid = str4;
        this.liveRoomId = str5;
        this.v3EventsAdditions = str6;
        this.disableLiveWindow = z4;
        this.sourcePage = str7;
        this.carrierType = str8;
        this.liveHotSaleComponent = str9;
        this.shareFission = eCShareFission;
        this.adLogParams = eCAdLogParams;
        this.detailApiImagesConstraint = map;
        this.storeRecommendApiImageConstraints = map2;
        this.isFromFeedProductGuessULike = z5;
        this.frameCovImage = str10;
        this.covImageUri = str11;
        this.showShareBtnAnimation = z6;
        this.maskColor = str12;
        this.sceneTransitionData = eCSceneTransitionData;
        this.wireFrameSchemaInfo = wireFrameSchemaInfo;
        this.asyncInflate = z7;
        this.showSkuPanel = i;
        this.adUiControlParams = str13;
        this.windowConfig = windowConfig;
        this.fractionListenerId = str14;
        this.pageStateListenerId = str15;
        this.pageStateListenerExtra = str16;
        this.width = num;
        this.height = num2;
        this.anchorV3ExtraData = eCAnchorV3ExtraData;
        this.userId = str17;
        this.clearScreenUpon = str18;
        this.panelHeight = i2;
        this.taskInfo = adNationalTaskInfo;
        this.sourceBtmToken = str19;
        this.bcmParams = str20;
        this.topLabelText = str21;
        this.panelHeightPercent = num3;
        this.fromProductList = z8;
        this.productListParams = productListParams;
        this.pendantParams = str22;
        this.touTiaoAppId = num4;
        this.pdpEventTransparentId = str23;
        this.taskRequestParams$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 389));
    }
}
