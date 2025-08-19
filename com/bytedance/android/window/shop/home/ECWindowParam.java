package com.bytedance.android.window.shop.home;

import X.C337620D5h;
import X.C610320Npz;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.common.param.ECWindowShareParam;
import com.bytedance.android.ec.window.base.common.taskgraph.PipelinePool;
import com.bytedance.android.ec.window.base.shop.WindowFansClubInfo;
import com.bytedance.android.window.shop.home.tab.common.WindowTabRequestParamKey;
import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowParam implements Serializable {
    public static final C610320Npz Companion = new Object() { // from class: X.0Npz
    };
    public ECAdLogExtra adLogExtra;
    public final String authorId;
    public String backUrl;
    public String bcm;
    public final ECUrlModel brandTag;
    public String btmPageId;
    public Integer customIdType;
    public String customIds;
    public String ecomJsonStr;
    public String ecomPitayaJsonStr;
    public int enableCommonAdTrack;
    public String enterFrom;
    public String enterMethod;
    public String enterStoreEvent;
    public String entranceClassName;
    public String entranceLocation;
    public String extraSchema;
    public Integer extraSchemaType;
    public WindowFansClubInfo fansClubInfo;
    public Integer followStatus;
    public String forceInsertInfo;
    public boolean fromProfile;
    public boolean hasHeaderLive;
    public long headerInterfaceTime;
    public boolean isCroppedStyle;
    public boolean isEcShare;
    public boolean isFirstFrameReported;
    public int isFromAd;
    public boolean isFromWindowInner;
    public boolean isLuban;
    public boolean isSplitStyle;
    public boolean isTopMode;
    public long lifecycleMonitorId;
    public final String liveAnchorId;
    public boolean liveDefaultMute;
    public Integer liveStyle;
    public WindowMonitor monitor;
    public final String pageName;
    public final String pageType;
    public final Map<String, Object> passThroughParams;
    public PipelinePool.PipelineId pipelineId;
    public String preGroupId;
    public String preProductId;
    public String preRoomId;
    public String preSceneType;
    public String productId;
    public Map<String, ? extends Object> queryParams;
    public final ConcurrentHashMap<WindowTabRequestParamKey, TabNavigationParams> requestParamHolder;
    public String searchParams;
    public final String secAuthorId;
    public String shareContent;
    public final Lazy shareInfo$delegate;
    public String shareObject;
    public boolean showCouponSkeleton;
    public String sourceProductId;
    public Integer sourceType;
    public Long startGapTime;
    public long startTime;
    public boolean statusBarDarkFont;
    public String storeGroupType;
    public String storeSourceMethod;
    public String storeSourcePage;
    public String targetCategory;
    public String targetChildCategory;
    public WindowLayoutType targetLayoutType;
    public Integer targetSort;
    public Long targetSortType;
    public String targetSubCategoryId;
    public Integer targetTabType;
    public final String tempId;
    public String tmpId;
    public String token;
    public boolean useLynxCard;
    public String whichAccount;
    public ECWindowJobKeys windowJobKeys;
    public final String windowSessionId;

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getBackUrl() {
        return this.backUrl;
    }

    public final String getBcm() {
        return this.bcm;
    }

    public final ECUrlModel getBrandTag() {
        return this.brandTag;
    }

    public final String getBtmPageId() {
        return this.btmPageId;
    }

    public final Integer getCustomIdType() {
        return this.customIdType;
    }

    public final String getCustomIds() {
        return this.customIds;
    }

    public final String getEcomJsonStr() {
        return this.ecomJsonStr;
    }

    public final String getEcomPitayaJsonStr() {
        return this.ecomPitayaJsonStr;
    }

    public final int getEnableCommonAdTrack() {
        return this.enableCommonAdTrack;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterStoreEvent() {
        return this.enterStoreEvent;
    }

    public final String getEntranceClassName() {
        return this.entranceClassName;
    }

    public final String getEntranceLocation() {
        return this.entranceLocation;
    }

    public final String getExtraSchema() {
        return this.extraSchema;
    }

    public final Integer getExtraSchemaType() {
        return this.extraSchemaType;
    }

    public final WindowFansClubInfo getFansClubInfo() {
        return this.fansClubInfo;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final String getForceInsertInfo() {
        return this.forceInsertInfo;
    }

    public final boolean getFromProfile() {
        return this.fromProfile;
    }

    public final boolean getHasHeaderLive() {
        return this.hasHeaderLive;
    }

    public final long getHeaderInterfaceTime() {
        return this.headerInterfaceTime;
    }

    public final long getLifecycleMonitorId() {
        return this.lifecycleMonitorId;
    }

    public final String getLiveAnchorId() {
        return this.liveAnchorId;
    }

    public final boolean getLiveDefaultMute() {
        return this.liveDefaultMute;
    }

    public final Integer getLiveStyle() {
        return this.liveStyle;
    }

    public final WindowMonitor getMonitor() {
        return this.monitor;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final Map<String, Object> getPassThroughParams() {
        return this.passThroughParams;
    }

    public final PipelinePool.PipelineId getPipelineId() {
        return this.pipelineId;
    }

    public final String getPreGroupId() {
        return this.preGroupId;
    }

    public final String getPreProductId() {
        return this.preProductId;
    }

    public final String getPreRoomId() {
        return this.preRoomId;
    }

    public final String getPreSceneType() {
        return this.preSceneType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Map<String, Object> getQueryParams() {
        return this.queryParams;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getShareContent() {
        return this.shareContent;
    }

    public final String getShareObject() {
        return this.shareObject;
    }

    public final boolean getShowCouponSkeleton() {
        return this.showCouponSkeleton;
    }

    public final String getSourceProductId() {
        return this.sourceProductId;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final Long getStartGapTime() {
        return this.startGapTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final boolean getStatusBarDarkFont() {
        return this.statusBarDarkFont;
    }

    public final String getStoreGroupType() {
        return this.storeGroupType;
    }

    public final String getStoreSourceMethod() {
        return this.storeSourceMethod;
    }

    public final String getStoreSourcePage() {
        return this.storeSourcePage;
    }

    public final String getTargetCategory() {
        return this.targetCategory;
    }

    public final String getTargetChildCategory() {
        return this.targetChildCategory;
    }

    public final WindowLayoutType getTargetLayoutType() {
        return this.targetLayoutType;
    }

    public final Integer getTargetSort() {
        return this.targetSort;
    }

    public final Long getTargetSortType() {
        return this.targetSortType;
    }

    public final String getTargetSubCategoryId() {
        return this.targetSubCategoryId;
    }

    public final Integer getTargetTabType() {
        return this.targetTabType;
    }

    public final String getTempId() {
        return this.tempId;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean getUseLynxCard() {
        return this.useLynxCard;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final ECWindowJobKeys getWindowJobKeys() {
        return this.windowJobKeys;
    }

    public final String getWindowSessionId() {
        return this.windowSessionId;
    }

    public final boolean isCroppedStyle() {
        return this.isCroppedStyle;
    }

    public final boolean isEcShare() {
        return this.isEcShare;
    }

    public final boolean isFirstFrameReported() {
        return this.isFirstFrameReported;
    }

    public final int isFromAd() {
        return this.isFromAd;
    }

    public final boolean isFromWindowInner() {
        return this.isFromWindowInner;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isSplitStyle() {
        return this.isSplitStyle;
    }

    public final boolean isTopMode() {
        return this.isTopMode;
    }

    public final ECWindowShareParam getShareInfo() {
        return (ECWindowShareParam) this.shareInfo$delegate.getValue();
    }

    public final boolean isPreview() {
        if (!C337620D5h.LIZJ(this.tmpId) && !C337620D5h.LIZJ(this.token)) {
            return false;
        }
        return true;
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setBackUrl(String str) {
        this.backUrl = str;
    }

    public final void setBcm(String str) {
        this.bcm = str;
    }

    public final void setBtmPageId(String str) {
        this.btmPageId = str;
    }

    public final void setCroppedStyle(boolean z) {
        this.isCroppedStyle = z;
    }

    public final void setCustomIdType(Integer num) {
        this.customIdType = num;
    }

    public final void setCustomIds(String str) {
        this.customIds = str;
    }

    public final void setEcShare(boolean z) {
        this.isEcShare = z;
    }

    public final void setEcomJsonStr(String str) {
        this.ecomJsonStr = str;
    }

    public final void setEcomPitayaJsonStr(String str) {
        this.ecomPitayaJsonStr = str;
    }

    public final void setEnableCommonAdTrack(int i) {
        this.enableCommonAdTrack = i;
    }

    public final void setEnterStoreEvent(String str) {
        this.enterStoreEvent = str;
    }

    public final void setEntranceClassName(String str) {
        this.entranceClassName = str;
    }

    public final void setExtraSchema(String str) {
        this.extraSchema = str;
    }

    public final void setExtraSchemaType(Integer num) {
        this.extraSchemaType = num;
    }

    public final void setFansClubInfo(WindowFansClubInfo windowFansClubInfo) {
        this.fansClubInfo = windowFansClubInfo;
    }

    public final void setFirstFrameReported(boolean z) {
        this.isFirstFrameReported = z;
    }

    public final void setFollowStatus(Integer num) {
        this.followStatus = num;
    }

    public final void setForceInsertInfo(String str) {
        this.forceInsertInfo = str;
    }

    public final void setFromAd(int i) {
        this.isFromAd = i;
    }

    public final void setFromProfile(boolean z) {
        this.fromProfile = z;
    }

    public final void setFromWindowInner(boolean z) {
        this.isFromWindowInner = z;
    }

    public final void setHasHeaderLive(boolean z) {
        this.hasHeaderLive = z;
    }

    public final void setHeaderInterfaceTime(long j) {
        this.headerInterfaceTime = j;
    }

    public final void setLifecycleMonitorId(long j) {
        this.lifecycleMonitorId = j;
    }

    public final void setLiveDefaultMute(boolean z) {
        this.liveDefaultMute = z;
    }

    public final void setLiveStyle(Integer num) {
        this.liveStyle = num;
    }

    public final void setLuban(boolean z) {
        this.isLuban = z;
    }

    public final void setMonitor(WindowMonitor windowMonitor) {
        this.monitor = windowMonitor;
    }

    public final void setPipelineId(PipelinePool.PipelineId pipelineId) {
        this.pipelineId = pipelineId;
    }

    public final void setPreSceneType(String str) {
        this.preSceneType = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setQueryParams(Map<String, ? extends Object> map) {
        this.queryParams = map;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setShareContent(String str) {
        this.shareContent = str;
    }

    public final void setShareObject(String str) {
        this.shareObject = str;
    }

    public final void setShowCouponSkeleton(boolean z) {
        this.showCouponSkeleton = z;
    }

    public final void setSourceProductId(String str) {
        this.sourceProductId = str;
    }

    public final void setSourceType(Integer num) {
        this.sourceType = num;
    }

    public final void setSplitStyle(boolean z) {
        this.isSplitStyle = z;
    }

    public final void setStartGapTime(Long l) {
        this.startGapTime = l;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatusBarDarkFont(boolean z) {
        this.statusBarDarkFont = z;
    }

    public final void setStoreGroupType(String str) {
        this.storeGroupType = str;
    }

    public final void setStoreSourceMethod(String str) {
        this.storeSourceMethod = str;
    }

    public final void setStoreSourcePage(String str) {
        this.storeSourcePage = str;
    }

    public final void setTargetCategory(String str) {
        this.targetCategory = str;
    }

    public final void setTargetChildCategory(String str) {
        this.targetChildCategory = str;
    }

    public final void setTargetLayoutType(WindowLayoutType windowLayoutType) {
        this.targetLayoutType = windowLayoutType;
    }

    public final void setTargetSort(Integer num) {
        this.targetSort = num;
    }

    public final void setTargetSortType(Long l) {
        this.targetSortType = l;
    }

    public final void setTargetSubCategoryId(String str) {
        this.targetSubCategoryId = str;
    }

    public final void setTargetTabType(Integer num) {
        this.targetTabType = num;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setTopMode(boolean z) {
        this.isTopMode = z;
    }

    public final void setUseLynxCard(boolean z) {
        this.useLynxCard = z;
    }

    public final void setWhichAccount(String str) {
        this.whichAccount = str;
    }

    public final void setWindowJobKeys(ECWindowJobKeys eCWindowJobKeys) {
        this.windowJobKeys = eCWindowJobKeys;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setEntranceLocation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entranceLocation = str;
    }

    public final void setPreGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preGroupId = str;
    }

    public final void setPreProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preProductId = str;
    }

    public final void setPreRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preRoomId = str;
    }

    public final <T> T getPassThroughParam(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.passThroughParams.get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final TabNavigationParams removeAnchorParam(WindowTabRequestParamKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.requestParamHolder.remove(key);
    }

    public final void addAnchorParam(WindowTabRequestParamKey key, TabNavigationParams anchorParam) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(anchorParam, "anchorParam");
        this.requestParamHolder.put(key, anchorParam);
    }

    public final void putPassThroughParam(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.passThroughParams.put(key, value);
    }

    public ECWindowParam(String authorId, String secAuthorId) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.windowSessionId = string;
        this.passThroughParams = new LinkedHashMap();
        this.shareInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(458));
        this.lifecycleMonitorId = -1L;
        this.enterFrom = "open_url";
        this.pageName = "store_page";
        this.enterMethod = "click_comment";
        this.entranceLocation = "open_url";
        this.followStatus = -1;
        this.requestParamHolder = new ConcurrentHashMap<>();
        this.liveDefaultMute = true;
        this.preGroupId = "";
        this.preProductId = "";
        this.preRoomId = "";
    }
}
