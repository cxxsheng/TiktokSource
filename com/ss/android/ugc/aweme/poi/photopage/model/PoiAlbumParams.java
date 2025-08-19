package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiAlbumParams implements Serializable {
    public String albumBottomBarParamsString;
    public int anchorIndex;
    public String anchorPagerType;
    public String anchorTab;
    public String anchorTabId;
    public String enterFrom;
    public String enterMethod;
    public String extraMobParams;
    public String extraParams;
    public boolean isHomePoiStyle;
    public boolean needAnchor;
    public List<AlbumTabListModel> photoPageTabList;
    public String poiBackendType;
    public PoiBundle poiBundle;
    public PoiCoinLabel poiCoinLabel;
    public PoiDetail poiDetail;
    public String poiId;
    public String poiName;
    public int poiPicMode;
    public String productId;
    public String screenMode;
    public boolean showMoreIconOnly;
    public boolean showMultiPager;
    public boolean showShareIcon;
    public boolean showSingleLineFilterOnly;
    public boolean showTagLabel;
    public boolean showUploadButton;
    public String topPicStatus;
    public String traceSessionId;
    public boolean useNewStyle;
    public boolean videoDarkMode;

    public final PoiAlbumParams copy(String poiId, String poiName, String enterFrom, String enterMethod, String poiBackendType, String productId, String traceSessionId, int i, String screenMode, boolean z, PoiBundle poiBundle, PoiDetail poiDetail, String anchorTab, boolean z2, int i2, String extraParams, String extraMobParams, PoiCoinLabel poiCoinLabel, String albumBottomBarParamsString, String str, boolean z3, boolean z4, boolean z5, boolean z6, String anchorPagerType, List<AlbumTabListModel> list, boolean z7, boolean z8, boolean z9, String topPicStatus, boolean z10) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(poiName, "poiName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(poiBackendType, "poiBackendType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(anchorTab, "anchorTab");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
        Intrinsics.checkNotNullParameter(albumBottomBarParamsString, "albumBottomBarParamsString");
        Intrinsics.checkNotNullParameter(anchorPagerType, "anchorPagerType");
        Intrinsics.checkNotNullParameter(topPicStatus, "topPicStatus");
        return new PoiAlbumParams(poiId, poiName, enterFrom, enterMethod, poiBackendType, productId, traceSessionId, i, screenMode, z, poiBundle, poiDetail, anchorTab, z2, i2, extraParams, extraMobParams, poiCoinLabel, albumBottomBarParamsString, str, z3, z4, z5, z6, anchorPagerType, list, z7, z8, z9, topPicStatus, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAlbumParams)) {
            return false;
        }
        PoiAlbumParams poiAlbumParams = (PoiAlbumParams) obj;
        return Intrinsics.areEqual(this.poiId, poiAlbumParams.poiId) && Intrinsics.areEqual(this.poiName, poiAlbumParams.poiName) && Intrinsics.areEqual(this.enterFrom, poiAlbumParams.enterFrom) && Intrinsics.areEqual(this.enterMethod, poiAlbumParams.enterMethod) && Intrinsics.areEqual(this.poiBackendType, poiAlbumParams.poiBackendType) && Intrinsics.areEqual(this.productId, poiAlbumParams.productId) && Intrinsics.areEqual(this.traceSessionId, poiAlbumParams.traceSessionId) && this.poiPicMode == poiAlbumParams.poiPicMode && Intrinsics.areEqual(this.screenMode, poiAlbumParams.screenMode) && this.showUploadButton == poiAlbumParams.showUploadButton && Intrinsics.areEqual(this.poiBundle, poiAlbumParams.poiBundle) && Intrinsics.areEqual(this.poiDetail, poiAlbumParams.poiDetail) && Intrinsics.areEqual(this.anchorTab, poiAlbumParams.anchorTab) && this.needAnchor == poiAlbumParams.needAnchor && this.anchorIndex == poiAlbumParams.anchorIndex && Intrinsics.areEqual(this.extraParams, poiAlbumParams.extraParams) && Intrinsics.areEqual(this.extraMobParams, poiAlbumParams.extraMobParams) && Intrinsics.areEqual(this.poiCoinLabel, poiAlbumParams.poiCoinLabel) && Intrinsics.areEqual(this.albumBottomBarParamsString, poiAlbumParams.albumBottomBarParamsString) && Intrinsics.areEqual(this.anchorTabId, poiAlbumParams.anchorTabId) && this.showShareIcon == poiAlbumParams.showShareIcon && this.showTagLabel == poiAlbumParams.showTagLabel && this.showMoreIconOnly == poiAlbumParams.showMoreIconOnly && this.showMultiPager == poiAlbumParams.showMultiPager && Intrinsics.areEqual(this.anchorPagerType, poiAlbumParams.anchorPagerType) && Intrinsics.areEqual(this.photoPageTabList, poiAlbumParams.photoPageTabList) && this.showSingleLineFilterOnly == poiAlbumParams.showSingleLineFilterOnly && this.isHomePoiStyle == poiAlbumParams.isHomePoiStyle && this.useNewStyle == poiAlbumParams.useNewStyle && Intrinsics.areEqual(this.topPicStatus, poiAlbumParams.topPicStatus) && this.videoDarkMode == poiAlbumParams.videoDarkMode;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.poiId.hashCode() * 31) + this.poiName.hashCode()) * 31) + this.enterFrom.hashCode()) * 31) + this.enterMethod.hashCode()) * 31) + this.poiBackendType.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.traceSessionId.hashCode()) * 31) + this.poiPicMode) * 31) + this.screenMode.hashCode()) * 31) + (this.showUploadButton ? 1231 : 1237)) * 31;
        PoiBundle poiBundle = this.poiBundle;
        int iHashCode2 = (iHashCode + (poiBundle == null ? 0 : poiBundle.hashCode())) * 31;
        PoiDetail poiDetail = this.poiDetail;
        int iHashCode3 = (((((((((((iHashCode2 + (poiDetail == null ? 0 : poiDetail.hashCode())) * 31) + this.anchorTab.hashCode()) * 31) + (this.needAnchor ? 1231 : 1237)) * 31) + this.anchorIndex) * 31) + this.extraParams.hashCode()) * 31) + this.extraMobParams.hashCode()) * 31;
        PoiCoinLabel poiCoinLabel = this.poiCoinLabel;
        int iHashCode4 = (((iHashCode3 + (poiCoinLabel == null ? 0 : poiCoinLabel.hashCode())) * 31) + this.albumBottomBarParamsString.hashCode()) * 31;
        String str = this.anchorTabId;
        int iHashCode5 = (((((((((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + (this.showShareIcon ? 1231 : 1237)) * 31) + (this.showTagLabel ? 1231 : 1237)) * 31) + (this.showMoreIconOnly ? 1231 : 1237)) * 31) + (this.showMultiPager ? 1231 : 1237)) * 31) + this.anchorPagerType.hashCode()) * 31;
        List<AlbumTabListModel> list = this.photoPageTabList;
        return ((((((((((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + (this.showSingleLineFilterOnly ? 1231 : 1237)) * 31) + (this.isHomePoiStyle ? 1231 : 1237)) * 31) + (this.useNewStyle ? 1231 : 1237)) * 31) + this.topPicStatus.hashCode()) * 31) + (this.videoDarkMode ? 1231 : 1237);
    }

    public String toString() {
        return "PoiAlbumParams(poiId=" + this.poiId + ", poiName=" + this.poiName + ", enterFrom=" + this.enterFrom + ", enterMethod=" + this.enterMethod + ", poiBackendType=" + this.poiBackendType + ", productId=" + this.productId + ", traceSessionId=" + this.traceSessionId + ", poiPicMode=" + this.poiPicMode + ", screenMode=" + this.screenMode + ", showUploadButton=" + this.showUploadButton + ", poiBundle=" + this.poiBundle + ", poiDetail=" + this.poiDetail + ", anchorTab=" + this.anchorTab + ", needAnchor=" + this.needAnchor + ", anchorIndex=" + this.anchorIndex + ", extraParams=" + this.extraParams + ", extraMobParams=" + this.extraMobParams + ", poiCoinLabel=" + this.poiCoinLabel + ", albumBottomBarParamsString=" + this.albumBottomBarParamsString + ", anchorTabId=" + this.anchorTabId + ", showShareIcon=" + this.showShareIcon + ", showTagLabel=" + this.showTagLabel + ", showMoreIconOnly=" + this.showMoreIconOnly + ", showMultiPager=" + this.showMultiPager + ", anchorPagerType=" + this.anchorPagerType + ", photoPageTabList=" + this.photoPageTabList + ", showSingleLineFilterOnly=" + this.showSingleLineFilterOnly + ", isHomePoiStyle=" + this.isHomePoiStyle + ", useNewStyle=" + this.useNewStyle + ", topPicStatus=" + this.topPicStatus + ", videoDarkMode=" + this.videoDarkMode + ')';
    }

    public final String getAlbumBottomBarParamsString() {
        return this.albumBottomBarParamsString;
    }

    public final int getAnchorIndex() {
        return this.anchorIndex;
    }

    public final String getAnchorPagerType() {
        return this.anchorPagerType;
    }

    public final String getAnchorTab() {
        return this.anchorTab;
    }

    public final String getAnchorTabId() {
        return this.anchorTabId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getExtraMobParams() {
        return this.extraMobParams;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final boolean getNeedAnchor() {
        return this.needAnchor;
    }

    public final List<AlbumTabListModel> getPhotoPageTabList() {
        return this.photoPageTabList;
    }

    public final String getPoiBackendType() {
        return this.poiBackendType;
    }

    public final PoiBundle getPoiBundle() {
        return this.poiBundle;
    }

    public final PoiCoinLabel getPoiCoinLabel() {
        return this.poiCoinLabel;
    }

    public final PoiDetail getPoiDetail() {
        return this.poiDetail;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final int getPoiPicMode() {
        return this.poiPicMode;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getScreenMode() {
        return this.screenMode;
    }

    public final boolean getShowMoreIconOnly() {
        return this.showMoreIconOnly;
    }

    public final boolean getShowMultiPager() {
        return this.showMultiPager;
    }

    public final boolean getShowShareIcon() {
        return this.showShareIcon;
    }

    public final boolean getShowSingleLineFilterOnly() {
        return this.showSingleLineFilterOnly;
    }

    public final boolean getShowTagLabel() {
        return this.showTagLabel;
    }

    public final boolean getShowUploadButton() {
        return this.showUploadButton;
    }

    public final String getTopPicStatus() {
        return this.topPicStatus;
    }

    public final String getTraceSessionId() {
        return this.traceSessionId;
    }

    public final boolean getUseNewStyle() {
        return this.useNewStyle;
    }

    public final boolean getVideoDarkMode() {
        return this.videoDarkMode;
    }

    public final boolean isHomePoiStyle() {
        return this.isHomePoiStyle;
    }

    public PoiAlbumParams() {
        this("", "", "", "", "", "", "", 0, "", false, null, null, "", false, 0, "", "", null, "", null, false, false, false, false, UGCMonitor.TYPE_PHOTO, null, false, false, false, "", true);
    }

    public final void setAnchorIndex(int i) {
        this.anchorIndex = i;
    }

    public final void setAnchorTabId(String str) {
        this.anchorTabId = str;
    }

    public final void setHomePoiStyle(boolean z) {
        this.isHomePoiStyle = z;
    }

    public final void setNeedAnchor(boolean z) {
        this.needAnchor = z;
    }

    public final void setPhotoPageTabList(List<AlbumTabListModel> list) {
        this.photoPageTabList = list;
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.poiBundle = poiBundle;
    }

    public final void setPoiCoinLabel(PoiCoinLabel poiCoinLabel) {
        this.poiCoinLabel = poiCoinLabel;
    }

    public final void setPoiDetail(PoiDetail poiDetail) {
        this.poiDetail = poiDetail;
    }

    public final void setPoiPicMode(int i) {
        this.poiPicMode = i;
    }

    public final void setShowMoreIconOnly(boolean z) {
        this.showMoreIconOnly = z;
    }

    public final void setShowMultiPager(boolean z) {
        this.showMultiPager = z;
    }

    public final void setShowShareIcon(boolean z) {
        this.showShareIcon = z;
    }

    public final void setShowSingleLineFilterOnly(boolean z) {
        this.showSingleLineFilterOnly = z;
    }

    public final void setShowTagLabel(boolean z) {
        this.showTagLabel = z;
    }

    public final void setShowUploadButton(boolean z) {
        this.showUploadButton = z;
    }

    public final void setUseNewStyle(boolean z) {
        this.useNewStyle = z;
    }

    public final void setVideoDarkMode(boolean z) {
        this.videoDarkMode = z;
    }

    public final void setAlbumBottomBarParamsString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.albumBottomBarParamsString = str;
    }

    public final void setAnchorPagerType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorPagerType = str;
    }

    public final void setAnchorTab(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.anchorTab = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setExtraMobParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraMobParams = str;
    }

    public final void setExtraParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraParams = str;
    }

    public final void setPoiBackendType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiBackendType = str;
    }

    public final void setPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiName = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productId = str;
    }

    public final void setScreenMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenMode = str;
    }

    public final void setTopPicStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.topPicStatus = str;
    }

    public final void setTraceSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.traceSessionId = str;
    }

    public PoiAlbumParams(String poiId, String poiName, String enterFrom, String enterMethod, String poiBackendType, String productId, String traceSessionId, int i, String screenMode, boolean z, PoiBundle poiBundle, PoiDetail poiDetail, String anchorTab, boolean z2, int i2, String extraParams, String extraMobParams, PoiCoinLabel poiCoinLabel, String albumBottomBarParamsString, String str, boolean z3, boolean z4, boolean z5, boolean z6, String anchorPagerType, List<AlbumTabListModel> list, boolean z7, boolean z8, boolean z9, String topPicStatus, boolean z10) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(poiName, "poiName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(poiBackendType, "poiBackendType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(anchorTab, "anchorTab");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
        Intrinsics.checkNotNullParameter(albumBottomBarParamsString, "albumBottomBarParamsString");
        Intrinsics.checkNotNullParameter(anchorPagerType, "anchorPagerType");
        Intrinsics.checkNotNullParameter(topPicStatus, "topPicStatus");
        this.poiId = poiId;
        this.poiName = poiName;
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.poiBackendType = poiBackendType;
        this.productId = productId;
        this.traceSessionId = traceSessionId;
        this.poiPicMode = i;
        this.screenMode = screenMode;
        this.showUploadButton = z;
        this.poiBundle = poiBundle;
        this.poiDetail = poiDetail;
        this.anchorTab = anchorTab;
        this.needAnchor = z2;
        this.anchorIndex = i2;
        this.extraParams = extraParams;
        this.extraMobParams = extraMobParams;
        this.poiCoinLabel = poiCoinLabel;
        this.albumBottomBarParamsString = albumBottomBarParamsString;
        this.anchorTabId = str;
        this.showShareIcon = z3;
        this.showTagLabel = z4;
        this.showMoreIconOnly = z5;
        this.showMultiPager = z6;
        this.anchorPagerType = anchorPagerType;
        this.photoPageTabList = list;
        this.showSingleLineFilterOnly = z7;
        this.isHomePoiStyle = z8;
        this.useNewStyle = z9;
        this.topPicStatus = topPicStatus;
        this.videoDarkMode = z10;
    }
}
