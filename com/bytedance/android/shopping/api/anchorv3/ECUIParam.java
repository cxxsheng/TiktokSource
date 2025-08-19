package com.bytedance.android.shopping.api.anchorv3;

import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ECUIParam implements Serializable {
    public final String actionType;
    public final boolean autoAddToCart;
    public final boolean autoBuyNow;
    public final Long clickAnchorSystemCurrentTimeMills;
    public final Long clickAnchorTimeStamp;
    public final String clickArea;
    public final boolean clientCacheDisable;
    public final boolean disableLiveWindow;
    public final String firstCid;
    public final String fractionListenerId;
    public final String headerConfig;
    public final String iconType;
    public Integer inflowFeedCardLayoutPos;
    public final boolean isFromFeedAnchor;
    public final String liveHotSaleComponent;
    public final String liveWindowRoomId;
    public final boolean muteSmallWindow;
    public final String pageStateListenerExtra;
    public final String pageStateListenerId;
    public final Integer panelHeight;
    public final Integer panelHeightPercent;
    public final String requestPage;
    public final ECSceneTransitionData sceneTransitionData;
    public final String sellPoint;
    public Integer showInternalListStyle;
    public final String skuId;
    public final Integer splitPercent;
    public final boolean videoPriority;
    public WireFrameSchemaInfo wireFrameSchemaInfo;

    public final String getActionType() {
        return this.actionType;
    }

    public final boolean getAutoAddToCart() {
        return this.autoAddToCart;
    }

    public final boolean getAutoBuyNow() {
        return this.autoBuyNow;
    }

    public final Long getClickAnchorSystemCurrentTimeMills() {
        return this.clickAnchorSystemCurrentTimeMills;
    }

    public final Long getClickAnchorTimeStamp() {
        return this.clickAnchorTimeStamp;
    }

    public final String getClickArea() {
        return this.clickArea;
    }

    public final boolean getClientCacheDisable() {
        return this.clientCacheDisable;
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

    public final String getHeaderConfig() {
        return this.headerConfig;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final Integer getInflowFeedCardLayoutPos() {
        return this.inflowFeedCardLayoutPos;
    }

    public final String getLiveHotSaleComponent() {
        return this.liveHotSaleComponent;
    }

    public final String getLiveWindowRoomId() {
        return this.liveWindowRoomId;
    }

    public final boolean getMuteSmallWindow() {
        return this.muteSmallWindow;
    }

    public final String getPageStateListenerExtra() {
        return this.pageStateListenerExtra;
    }

    public final String getPageStateListenerId() {
        return this.pageStateListenerId;
    }

    public final Integer getPanelHeight() {
        return this.panelHeight;
    }

    public final Integer getPanelHeightPercent() {
        return this.panelHeightPercent;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final ECSceneTransitionData getSceneTransitionData() {
        return this.sceneTransitionData;
    }

    public final String getSellPoint() {
        return this.sellPoint;
    }

    public final Integer getShowInternalListStyle() {
        return this.showInternalListStyle;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final Integer getSplitPercent() {
        return this.splitPercent;
    }

    public final boolean getVideoPriority() {
        return this.videoPriority;
    }

    public final WireFrameSchemaInfo getWireFrameSchemaInfo() {
        return this.wireFrameSchemaInfo;
    }

    public final boolean isFromFeedAnchor() {
        return this.isFromFeedAnchor;
    }

    public ECUIParam() {
        this(null, false, false, null, null, "", null, null, null, null, null, null, null, false, true, null, null, null, null, null, null, null, null, null, null, false, false, false, null);
    }

    public final void setInflowFeedCardLayoutPos(Integer num) {
        this.inflowFeedCardLayoutPos = num;
    }

    public final void setShowInternalListStyle(Integer num) {
        this.showInternalListStyle = num;
    }

    public final void setWireFrameSchemaInfo(WireFrameSchemaInfo wireFrameSchemaInfo) {
        this.wireFrameSchemaInfo = wireFrameSchemaInfo;
    }

    public ECUIParam(String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, Long l, Long l2, String str6, Integer num, Integer num2, Integer num3, boolean z3, boolean z4, Integer num4, ECSceneTransitionData eCSceneTransitionData, String str7, String str8, String str9, WireFrameSchemaInfo wireFrameSchemaInfo, Integer num5, String str10, String str11, String str12, boolean z5, boolean z6, boolean z7, String str13) {
        this.requestPage = str;
        this.disableLiveWindow = z;
        this.isFromFeedAnchor = z2;
        this.actionType = str2;
        this.clickArea = str3;
        this.iconType = str4;
        this.liveWindowRoomId = str5;
        this.clickAnchorTimeStamp = l;
        this.clickAnchorSystemCurrentTimeMills = l2;
        this.sellPoint = str6;
        this.inflowFeedCardLayoutPos = num;
        this.panelHeight = num2;
        this.showInternalListStyle = num3;
        this.muteSmallWindow = z3;
        this.videoPriority = z4;
        this.splitPercent = num4;
        this.sceneTransitionData = eCSceneTransitionData;
        this.fractionListenerId = str7;
        this.pageStateListenerId = str8;
        this.pageStateListenerExtra = str9;
        this.wireFrameSchemaInfo = wireFrameSchemaInfo;
        this.panelHeightPercent = num5;
        this.firstCid = str10;
        this.liveHotSaleComponent = str11;
        this.headerConfig = str12;
        this.clientCacheDisable = z5;
        this.autoBuyNow = z6;
        this.autoAddToCart = z7;
        this.skuId = str13;
    }
}
