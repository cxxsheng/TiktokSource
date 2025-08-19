package com.ss.android.ugc.aweme.poi.utils;

import android.text.TextUtils;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes38.dex */
public class PoiBundleBuilder {
    public String activityId;
    public HashMap<String, String> adParams;
    public String anchorId;
    public String anchorRelLogExtraParams;
    public String authorId;
    public long awemeLikeCount;
    public int awemeType;
    public String awemeid;
    public String backendType;
    public String bannerId;
    public String bizCode;
    public String brandId;
    public String carryExtraParams;
    public String challengeId;
    public String cityCode;
    public String coiReqId;
    public String collectionType;
    public String contentSource;
    public String contentType;
    public String couponId;
    public String detailRank;
    public int displayStyle;
    public String distanceKM;
    public String districtCode;
    public String enterFrom;
    public String enterId;
    public String enterMethod;
    public String enterSource;
    public String externalBdpLog;
    public String extraInfo;
    public HashMap<String, String> extraSessionParams;
    public int filterBy;
    public String forwardParams;
    public HashMap<String, String> forwardTypeV3Params;
    public String from;
    public int fromAds;
    public String fromGroupId;
    public String fromPoiId;
    public boolean fromRecommendCard;
    public String fromUserId;
    public String genre;
    public double grouponDistance;
    public String grouponProductId;
    public boolean hasActivity;
    public boolean hasMpSpu;
    public boolean highlightTopRate;
    public String imChatType;
    public String imFeedType;
    public String imGroupOwnerType;
    public String imGroupType;
    public String imPrivateType;
    public String imprId;
    public long impressionId;
    public int inMall;
    public String ipName;
    public String ipTheme;
    public boolean isAnchorPopupShow;
    public boolean isClickPoiMiniAnchor;
    public String isCoupon;
    public String isFamiliarRecommend;
    public boolean isGrouponAnchor;
    public boolean isLifeItem;
    public boolean isMiniShowAnchor;
    public boolean isPreviewMode;
    public String isRecommendCard;
    public String isSpecialCity;
    public String leaderboardType;
    public String lifeBdxTag;
    public String lifeShareExt;
    public String locateRateId;
    public String logPb;
    public String minorTags;
    public String modalViewUrl;
    public Map<String, String> multiPoiMobParam;
    public Map<String, String> nearbyMobParams;
    public int optionType;
    public int order;
    public String outGroupType;
    public String outerGroupId;
    public String pagePoiBackendType;
    public String pagePoiId;
    public String pageType;
    public String poiBackendTypeCode;
    public String poiChannel;
    public Boolean poiDeviceSameCity;
    public String poiId;
    public String poiLabelType;
    public String poiLocationTypeOne;
    public String poiLocationTypeTwo;
    public String poiMapCardShowId;
    public String poiMapPageCardDistanceM;
    public String poiMapSessionId;
    public String poiName;
    public String poiType;
    public String prePageEnterId;
    public String prePoiEnterId;
    public String previousEnterFrom;
    public String previousEnterMethod;
    public String previousModule;
    public String previousPage;
    public String previousPagePoiBackendType;
    public String previousPagePoiId;
    public String previousPageType;
    public String productSubType;
    public String queryType;
    public String rankCode;
    public String rankIndex;
    public String realAwemeId;
    public String relationTag;
    public long replyCommentId;
    public Map<String, String> requestHeaderParams;
    public String requestParams;
    public String scene;
    public int scrollOffset;
    public String scrollToComponent;
    public String scrollToSubview;
    public String searchKeyWord;
    public String searchParams;
    public int serviceIcon;
    public String serviceType;
    public String sessionId;
    public String showId;
    public String sonPoiId;
    public int sortBy;
    public String sortId;
    public int spuPlatformSources;
    public String sticker;
    public String subClass;
    public String suffix;
    public String tab;
    public String tabId;
    public String tabName;
    public int tabRank;
    public String tabScene;
    public String toUserId;
    public String topRateId;
    public HashMap<String, String> ugcMobParams;
    public int ugcSceneType;
    public String clickMethod = "click_label";
    public String fTask = "";
    public String fToken = "";
    public String fSceneName = "";
    public String previousFromPage = "";
    public String commentMode = "";
    public int freshRelationTag = -1;
    public String tagShow = "";
    public String anchorContentJson = "";
    public String fromRoomId = "";
    public int nearbyBubbleType = -1;
    public int anchorPopupViewType = -1;

    public PoiBundle setup() {
        PoiBundle poiBundle = new PoiBundle();
        poiBundle.enterSource = this.enterSource;
        poiBundle.modalViewUrl = this.modalViewUrl;
        poiBundle.fromAds = this.fromAds;
        poiBundle.pagePoiId = this.pagePoiId;
        poiBundle.poiId = this.poiId;
        poiBundle.poiBackendTypeCode = this.poiBackendTypeCode;
        poiBundle.pagePoiBackendType = this.pagePoiBackendType;
        poiBundle.previousPageType = this.previousPageType;
        poiBundle.previousPagePoiId = this.previousPagePoiId;
        poiBundle.outGroupType = this.outGroupType;
        poiBundle.outerGroupId = this.outerGroupId;
        poiBundle.previousPagePoiBackendType = this.previousPagePoiBackendType;
        poiBundle.poiDeviceSameCity = this.poiDeviceSameCity;
        poiBundle.activityId = this.activityId;
        poiBundle.couponId = this.couponId;
        poiBundle.grouponProductId = this.grouponProductId;
        poiBundle.grouponDistance = this.grouponDistance;
        poiBundle.isGrouponAnchor = this.isGrouponAnchor;
        poiBundle.isMiniShowAnchor = this.isMiniShowAnchor;
        poiBundle.isClickPoiMiniAnchor = this.isClickPoiMiniAnchor;
        poiBundle.anchorId = this.anchorId;
        poiBundle.rankIndex = this.rankIndex;
        poiBundle.subClass = this.subClass;
        poiBundle.districtCode = this.districtCode;
        poiBundle.sonPoiId = this.sonPoiId;
        poiBundle.serviceType = this.serviceType;
        poiBundle.enterId = this.enterId;
        poiBundle.isRecommendCard = this.isRecommendCard;
        poiBundle.minorTags = this.minorTags;
        poiBundle.suffix = this.suffix;
        poiBundle.poiType = this.poiType;
        poiBundle.isSpecialCity = this.isSpecialCity;
        poiBundle.poiName = this.poiName;
        String str = this.from;
        poiBundle.from = str;
        poiBundle.previousEnterFrom = this.previousEnterFrom;
        poiBundle.previousEnterMethod = this.previousEnterMethod;
        poiBundle.previousModule = this.previousModule;
        poiBundle.fromExtra = str;
        poiBundle.contentSource = this.contentSource;
        poiBundle.fromRecommendCard = this.fromRecommendCard;
        poiBundle.awemeid = this.awemeid;
        poiBundle.awemeType = this.awemeType;
        poiBundle.awemeLikeCount = this.awemeLikeCount;
        poiBundle.fromGroupId = this.fromGroupId;
        poiBundle.toUserId = this.toUserId;
        poiBundle.fromUserId = this.fromUserId;
        poiBundle.clickMethod = this.clickMethod;
        poiBundle.isPreviewMode = this.isPreviewMode;
        poiBundle.pageType = this.pageType;
        poiBundle.spuPlatformSources = this.spuPlatformSources;
        poiBundle.enterMethod = this.enterMethod;
        poiBundle.serviceIcon = this.serviceIcon;
        poiBundle.imChatType = this.imChatType;
        poiBundle.imGroupType = this.imGroupType;
        poiBundle.imGroupOwnerType = this.imGroupOwnerType;
        poiBundle.imPrivateType = this.imPrivateType;
        poiBundle.imFeedType = this.imFeedType;
        poiBundle.adParams = this.adParams;
        poiBundle.forwardTypeV3Params = this.forwardTypeV3Params;
        if (!TextUtils.isEmpty(this.authorId)) {
            poiBundle.authorId = this.authorId;
        }
        poiBundle.awemeid = this.awemeid;
        poiBundle.extraSessionParams = this.extraSessionParams;
        poiBundle.poiChannel = this.poiChannel;
        poiBundle.searchKeyWord = this.searchKeyWord;
        poiBundle.logPb = this.logPb;
        poiBundle.order = this.order;
        poiBundle.isCoupon = this.isCoupon;
        poiBundle.inMall = this.inMall;
        poiBundle.bannerId = this.bannerId;
        poiBundle.fromPoiId = this.fromPoiId;
        poiBundle.poiLabelType = this.poiLabelType;
        poiBundle.relationTag = this.relationTag;
        poiBundle.contentType = this.contentType;
        poiBundle.displayStyle = this.displayStyle;
        poiBundle.hasActivity = this.hasActivity;
        poiBundle.challengeId = this.challengeId;
        poiBundle.sticker = this.sticker;
        poiBundle.poiLocationTypeOne = this.poiLocationTypeOne;
        poiBundle.poiLocationTypeTwo = this.poiLocationTypeTwo;
        poiBundle.backendType = this.backendType;
        poiBundle.cityCode = this.cityCode;
        poiBundle.previousPage = this.previousPage;
        poiBundle.distanceKm = this.distanceKM;
        poiBundle.queryType = this.queryType;
        poiBundle.searchParams = this.searchParams;
        poiBundle.fTask = this.fTask;
        poiBundle.fToken = this.fToken;
        poiBundle.tagShow = this.tagShow;
        poiBundle.anchorContentJson = this.anchorContentJson;
        poiBundle.hasMpSpu = this.hasMpSpu;
        poiBundle.fSceneName = this.fSceneName;
        poiBundle.previousFromPage = this.previousFromPage;
        poiBundle.tabName = this.tabName;
        poiBundle.commentMode = this.commentMode;
        poiBundle.sessionId = this.sessionId;
        poiBundle.scene = this.scene;
        poiBundle.freshRelationTag = this.freshRelationTag;
        poiBundle.fromRoomId = this.fromRoomId;
        poiBundle.collectionType = this.collectionType;
        poiBundle.imprId = this.imprId;
        poiBundle.replyCommentId = this.replyCommentId;
        poiBundle.lifeExtraInfo = this.extraInfo;
        poiBundle.poiMapSessionId = this.poiMapSessionId;
        poiBundle.poiMapCardShowId = this.poiMapCardShowId;
        poiBundle.poiMapPageCardDistanceM = this.poiMapPageCardDistanceM;
        poiBundle.nearbyBubbleType = this.nearbyBubbleType;
        poiBundle.ugcSceneType = this.ugcSceneType;
        poiBundle.topRateId = this.topRateId;
        poiBundle.locateRateId = this.locateRateId;
        poiBundle.optionType = this.optionType;
        poiBundle.sortBy = this.sortBy;
        poiBundle.filterBy = this.filterBy;
        poiBundle.impressionId = this.impressionId;
        poiBundle.ugcMobParams = this.ugcMobParams;
        poiBundle.highlightTopRate = this.highlightTopRate;
        poiBundle.tab = this.tab;
        poiBundle.genre = this.genre;
        poiBundle.detailRank = this.detailRank;
        poiBundle.rankCode = this.rankCode;
        poiBundle.leaderboardType = this.leaderboardType;
        poiBundle.ipName = this.ipName;
        poiBundle.ipTheme = this.ipTheme;
        poiBundle.isFamiliarRecommend = this.isFamiliarRecommend;
        poiBundle.multiPoiMobParam = this.multiPoiMobParam;
        poiBundle.nearbyMobParams = this.nearbyMobParams;
        poiBundle.sortId = this.sortId;
        poiBundle.prePoiEnterId = this.prePoiEnterId;
        poiBundle.coiReqId = this.coiReqId;
        poiBundle.prePageEnterId = this.prePageEnterId;
        poiBundle.lifeShareExt = this.lifeShareExt;
        poiBundle.requestParams = this.requestParams;
        poiBundle.tabId = this.tabId;
        poiBundle.tabScene = this.tabScene;
        poiBundle.scrollToComponent = this.scrollToComponent;
        poiBundle.scrollToSubview = this.scrollToSubview;
        poiBundle.scrollOffset = this.scrollOffset;
        poiBundle.tabRank = this.tabRank;
        poiBundle.realAwemeId = this.realAwemeId;
        poiBundle.forwardParams = this.forwardParams;
        poiBundle.brandId = this.brandId;
        poiBundle.productSubType = this.productSubType;
        poiBundle.externalBdpLog = this.externalBdpLog;
        poiBundle.anchorPopupViewType = this.anchorPopupViewType;
        poiBundle.isAnchorPopupShow = this.isAnchorPopupShow;
        poiBundle.bizCode = this.bizCode;
        poiBundle.carryExtraParams = this.carryExtraParams;
        poiBundle.lifeBdxTag = this.lifeBdxTag;
        poiBundle.requestHeaderParamsMap = this.requestHeaderParams;
        return poiBundle;
    }

    public PoiBundleBuilder activityId(String str) {
        this.activityId = str;
        return this;
    }

    public PoiBundleBuilder adParams(HashMap<String, String> map) {
        this.adParams = map;
        return this;
    }

    public PoiBundleBuilder anchorContentJson(String str) {
        this.anchorContentJson = str;
        return this;
    }

    public PoiBundleBuilder anchorHasMpSpu(boolean z) {
        this.hasMpSpu = z;
        return this;
    }

    public PoiBundleBuilder anchorId(String str) {
        this.anchorId = str;
        return this;
    }

    public PoiBundleBuilder anchorPopupViewType(int i) {
        this.anchorPopupViewType = i;
        return this;
    }

    public PoiBundleBuilder anchorRelLogExtraParams(String str) {
        this.anchorRelLogExtraParams = str;
        return this;
    }

    public PoiBundleBuilder authorId(String str) {
        this.authorId = str;
        return this;
    }

    public PoiBundleBuilder awemeId(String str) {
        this.awemeid = str;
        return this;
    }

    public PoiBundleBuilder awemeType(int i) {
        this.awemeType = i;
        return this;
    }

    public PoiBundleBuilder backendType(String str) {
        this.backendType = str;
        return this;
    }

    public PoiBundleBuilder bannerId(String str) {
        this.bannerId = str;
        return this;
    }

    public PoiBundleBuilder bizCode(String str) {
        this.bizCode = str;
        return this;
    }

    public PoiBundleBuilder brandId(String str) {
        this.brandId = str;
        return this;
    }

    public PoiBundleBuilder carryExtraParams(String str) {
        this.carryExtraParams = str;
        return this;
    }

    public PoiBundleBuilder challengeId(String str) {
        this.challengeId = str;
        return this;
    }

    public PoiBundleBuilder cityCode(String str) {
        this.cityCode = str;
        return this;
    }

    public PoiBundleBuilder clickMethod(String str) {
        this.clickMethod = str;
        return this;
    }

    public PoiBundleBuilder coiReqId(String str) {
        this.coiReqId = str;
        return this;
    }

    public PoiBundleBuilder collectionType(String str) {
        this.collectionType = str;
        return this;
    }

    public PoiBundleBuilder commentMode(String str) {
        this.commentMode = str;
        return this;
    }

    public PoiBundleBuilder contentSource(String str) {
        this.contentSource = str;
        return this;
    }

    public PoiBundleBuilder contentType(String str) {
        this.contentType = str;
        return this;
    }

    public PoiBundleBuilder couponId(String str) {
        this.couponId = str;
        return this;
    }

    public PoiBundleBuilder detailRank(String str) {
        this.detailRank = str;
        return this;
    }

    public PoiBundleBuilder displayStyle(int i) {
        this.displayStyle = i;
        return this;
    }

    public PoiBundleBuilder distanceKM(String str) {
        this.distanceKM = str;
        return this;
    }

    public PoiBundleBuilder districtCode(String str) {
        this.districtCode = str;
        return this;
    }

    public PoiBundleBuilder enterId(String str) {
        this.enterId = str;
        return this;
    }

    public PoiBundleBuilder enterMethod(String str) {
        this.enterMethod = str;
        return this;
    }

    public PoiBundleBuilder extraInfo(String str) {
        this.extraInfo = str;
        return this;
    }

    public PoiBundleBuilder extraSessionParams(HashMap<String, String> map) {
        this.extraSessionParams = map;
        return this;
    }

    public PoiBundleBuilder fSceneName(String str) {
        this.fSceneName = str;
        return this;
    }

    public PoiBundleBuilder fTask(String str) {
        this.fTask = str;
        return this;
    }

    public PoiBundleBuilder fToken(String str) {
        this.fToken = str;
        return this;
    }

    public PoiBundleBuilder filterBy(int i) {
        this.filterBy = i;
        return this;
    }

    public PoiBundleBuilder forwardParams(String str) {
        this.forwardParams = str;
        return this;
    }

    public PoiBundleBuilder forwardTypeV3Params(HashMap<String, String> map) {
        this.forwardTypeV3Params = map;
        return this;
    }

    public PoiBundleBuilder freshRelationTag(int i) {
        this.freshRelationTag = i;
        return this;
    }

    public PoiBundleBuilder fromAds(int i) {
        this.fromAds = i;
        return this;
    }

    public PoiBundleBuilder fromGroupId(String str) {
        this.fromGroupId = str;
        return this;
    }

    public PoiBundleBuilder fromPage(String str) {
        this.from = str;
        return this;
    }

    public PoiBundleBuilder fromPoiId(String str) {
        this.fromPoiId = str;
        return this;
    }

    public PoiBundleBuilder fromRoomId(String str) {
        this.fromRoomId = str;
        return this;
    }

    public PoiBundleBuilder fromUserId(String str) {
        this.fromUserId = str;
        return this;
    }

    public PoiBundleBuilder genre(String str) {
        this.genre = str;
        return this;
    }

    public PoiBundleBuilder grouponDistance(double d) {
        this.grouponDistance = d;
        return this;
    }

    public PoiBundleBuilder hasActivity(boolean z) {
        this.hasActivity = z;
        return this;
    }

    public PoiBundleBuilder highlightTopRate(boolean z) {
        this.highlightTopRate = z;
        return this;
    }

    public PoiBundleBuilder imChatType(String str) {
        this.imChatType = str;
        return this;
    }

    public PoiBundleBuilder imFeedType(String str) {
        this.imFeedType = str;
        return this;
    }

    public PoiBundleBuilder imGroupOwnerType(String str) {
        this.imGroupOwnerType = str;
        return this;
    }

    public PoiBundleBuilder imGroupType(String str) {
        this.imGroupType = str;
        return this;
    }

    public PoiBundleBuilder imPrivateType(String str) {
        this.imPrivateType = str;
        return this;
    }

    public PoiBundleBuilder imprId(String str) {
        this.imprId = str;
        return this;
    }

    public PoiBundleBuilder impressionId(long j) {
        this.impressionId = j;
        return this;
    }

    public PoiBundleBuilder inMall(int i) {
        this.inMall = i;
        return this;
    }

    public PoiBundleBuilder ipName(String str) {
        this.ipName = str;
        return this;
    }

    public PoiBundleBuilder ipTheme(String str) {
        this.ipTheme = str;
        return this;
    }

    public PoiBundleBuilder isAnchorPopupShow(boolean z) {
        this.isAnchorPopupShow = z;
        return this;
    }

    public PoiBundleBuilder isClickPoiMiniAnchor(boolean z) {
        this.isClickPoiMiniAnchor = z;
        return this;
    }

    public PoiBundleBuilder isCoupon(String str) {
        this.isCoupon = str;
        return this;
    }

    public PoiBundleBuilder isFamiliarRecommend(String str) {
        this.isFamiliarRecommend = str;
        return this;
    }

    public PoiBundleBuilder isGrouponAnchor(boolean z) {
        this.isGrouponAnchor = z;
        return this;
    }

    public PoiBundleBuilder isLifeItem(boolean z) {
        this.isLifeItem = z;
        return this;
    }

    public PoiBundleBuilder isMiniShowAnchor(boolean z) {
        this.isMiniShowAnchor = z;
        return this;
    }

    public PoiBundleBuilder isRecommendCard(String str) {
        this.isRecommendCard = str;
        return this;
    }

    public PoiBundleBuilder isSpecialCity(String str) {
        this.isSpecialCity = str;
        return this;
    }

    public PoiBundleBuilder leaderboardType(String str) {
        this.leaderboardType = str;
        return this;
    }

    public PoiBundleBuilder lifeBdxTag(String str) {
        this.lifeBdxTag = str;
        return this;
    }

    public PoiBundleBuilder locateRateId(String str) {
        this.locateRateId = str;
        return this;
    }

    public PoiBundleBuilder logPb(String str) {
        this.logPb = str;
        return this;
    }

    public PoiBundleBuilder minorTags(String str) {
        this.minorTags = str;
        return this;
    }

    public PoiBundleBuilder multiPoiMobParam(Map<String, String> map) {
        this.multiPoiMobParam = map;
        return this;
    }

    public PoiBundleBuilder nearbyMobParam(Map<String, String> map) {
        this.nearbyMobParams = map;
        return this;
    }

    public PoiBundleBuilder optionType(int i) {
        this.optionType = i;
        return this;
    }

    public PoiBundleBuilder order(int i) {
        this.order = i;
        return this;
    }

    public PoiBundleBuilder outerGroupId(String str) {
        this.outerGroupId = str;
        return this;
    }

    public PoiBundleBuilder outerGroupType(String str) {
        this.outGroupType = str;
        return this;
    }

    public PoiBundleBuilder pagePoiBackendType(String str) {
        this.pagePoiBackendType = str;
        return this;
    }

    public PoiBundleBuilder pagePoiId(String str) {
        this.pagePoiId = str;
        return this;
    }

    public PoiBundleBuilder pageType(String str) {
        this.pageType = str;
        return this;
    }

    public PoiBundleBuilder perviousPagePoiBackendType(String str) {
        this.previousPagePoiBackendType = str;
        return this;
    }

    public PoiBundleBuilder poiBackendTypeCode(String str) {
        this.poiBackendTypeCode = str;
        return this;
    }

    public PoiBundleBuilder poiChannel(String str) {
        this.poiChannel = str;
        return this;
    }

    public PoiBundleBuilder poiDeviceSameCity(Boolean bool) {
        this.poiDeviceSameCity = bool;
        return this;
    }

    public PoiBundleBuilder poiId(String str) {
        this.poiId = str;
        return this;
    }

    public PoiBundleBuilder poiLabelType(String str) {
        this.poiLabelType = str;
        return this;
    }

    public PoiBundleBuilder poiMapCardShowId(String str) {
        this.poiMapCardShowId = str;
        return this;
    }

    public PoiBundleBuilder poiMapPageCardDistanceM(String str) {
        this.poiMapPageCardDistanceM = str;
        return this;
    }

    public PoiBundleBuilder poiMapSessionId(String str) {
        this.poiMapSessionId = str;
        return this;
    }

    public PoiBundleBuilder poiName(String str) {
        this.poiName = str;
        return this;
    }

    public PoiBundleBuilder poiType(String str) {
        this.poiType = str;
        return this;
    }

    public PoiBundleBuilder prePageEnterId(String str) {
        this.prePageEnterId = str;
        return this;
    }

    public PoiBundleBuilder prePoiEnterId(String str) {
        this.prePoiEnterId = str;
        return this;
    }

    public PoiBundleBuilder preview(boolean z) {
        this.isPreviewMode = z;
        return this;
    }

    public PoiBundleBuilder previousEnterFrom(String str) {
        this.previousEnterFrom = str;
        return this;
    }

    public PoiBundleBuilder previousEnterMethod(String str) {
        this.previousEnterMethod = str;
        return this;
    }

    public PoiBundleBuilder previousFromPage(String str) {
        this.previousFromPage = str;
        return this;
    }

    public PoiBundleBuilder previousModule(String str) {
        this.previousModule = str;
        return this;
    }

    public PoiBundleBuilder previousPage(String str) {
        this.previousPage = str;
        return this;
    }

    public PoiBundleBuilder previousPagePoiId(String str) {
        this.previousPagePoiId = str;
        return this;
    }

    public PoiBundleBuilder previousPageType(String str) {
        this.previousPageType = str;
        return this;
    }

    public PoiBundleBuilder productSubType(String str) {
        this.productSubType = str;
        return this;
    }

    public PoiBundleBuilder queryType(String str) {
        this.queryType = str;
        return this;
    }

    public PoiBundleBuilder rankCode(String str) {
        this.rankCode = str;
        return this;
    }

    public PoiBundleBuilder rankIndex(String str) {
        this.rankIndex = str;
        return this;
    }

    public PoiBundleBuilder realAwemeId(String str) {
        this.realAwemeId = str;
        return this;
    }

    public PoiBundleBuilder relationTag(String str) {
        this.relationTag = str;
        return this;
    }

    public PoiBundleBuilder replyCommentId(long j) {
        this.replyCommentId = j;
        return this;
    }

    public PoiBundleBuilder requestHeaderParams(Map<String, String> map) {
        this.requestHeaderParams = map;
        return this;
    }

    public PoiBundleBuilder scene(String str) {
        this.scene = str;
        return this;
    }

    public PoiBundleBuilder scrollOffset(int i) {
        this.scrollOffset = i;
        return this;
    }

    public PoiBundleBuilder scrollToComponent(String str) {
        this.scrollToComponent = str;
        return this;
    }

    public PoiBundleBuilder scrollToSubview(String str) {
        this.scrollToSubview = str;
        return this;
    }

    public PoiBundleBuilder searchKeyWord(String str) {
        this.searchKeyWord = str;
        return this;
    }

    public PoiBundleBuilder searchParams(String str) {
        this.searchParams = str;
        return this;
    }

    public PoiBundleBuilder serviceIcon(int i) {
        this.serviceIcon = i;
        return this;
    }

    public PoiBundleBuilder serviceType(String str) {
        this.serviceType = str;
        return this;
    }

    public PoiBundleBuilder sessionId(String str) {
        this.sessionId = str;
        return this;
    }

    public PoiBundleBuilder setEnterSource(String str) {
        this.enterSource = str;
        return this;
    }

    public PoiBundleBuilder setExternalBdpLog(String str) {
        this.externalBdpLog = str;
        return this;
    }

    public PoiBundleBuilder setLifeShareExt(String str) {
        this.lifeShareExt = str;
        return this;
    }

    public PoiBundleBuilder setRequestParams(String str) {
        this.requestParams = str;
        return this;
    }

    public PoiBundleBuilder showId(String str) {
        this.showId = str;
        return this;
    }

    public PoiBundleBuilder sonPoiId(String str) {
        this.sonPoiId = str;
        return this;
    }

    public PoiBundleBuilder sortBy(int i) {
        this.sortBy = i;
        return this;
    }

    public PoiBundleBuilder sortId(String str) {
        this.sortId = str;
        return this;
    }

    public PoiBundleBuilder spuPlatformSources(int i) {
        this.spuPlatformSources = i;
        return this;
    }

    public PoiBundleBuilder sticker(String str) {
        this.sticker = str;
        return this;
    }

    public PoiBundleBuilder subClass(String str) {
        this.subClass = str;
        return this;
    }

    public PoiBundleBuilder suffix(String str) {
        this.suffix = str;
        return this;
    }

    public PoiBundleBuilder tab(String str) {
        this.tab = str;
        return this;
    }

    public PoiBundleBuilder tabId(String str) {
        this.tabId = str;
        return this;
    }

    public PoiBundleBuilder tabName(String str) {
        this.tabName = str;
        return this;
    }

    public PoiBundleBuilder tabRank(int i) {
        this.tabRank = i;
        return this;
    }

    public PoiBundleBuilder tabScene(String str) {
        this.tabScene = str;
        return this;
    }

    public PoiBundleBuilder tagShow(String str) {
        this.tagShow = str;
        return this;
    }

    public PoiBundleBuilder toUserId(String str) {
        this.toUserId = str;
        return this;
    }

    public PoiBundleBuilder topRateId(String str) {
        this.topRateId = str;
        return this;
    }

    public PoiBundleBuilder ugcMobParams(HashMap<String, String> map) {
        this.ugcMobParams = map;
        return this;
    }

    public PoiBundleBuilder ugcSceneType(int i) {
        this.ugcSceneType = i;
        return this;
    }

    public PoiBundleBuilder fromRecommendCard(Boolean bool) {
        this.fromRecommendCard = bool.booleanValue();
        return this;
    }

    public PoiBundleBuilder grouponProductId(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        this.grouponProductId = str;
        return this;
    }

    public PoiBundleBuilder setModalViewUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        this.modalViewUrl = str;
        return this;
    }

    public PoiBundleBuilder poiBundle(PoiBundle poiBundle) {
        if (poiBundle != null) {
            this.backendType = poiBundle.backendType;
            if (!TextUtils.isEmpty(poiBundle.cityCode)) {
                this.cityCode = poiBundle.cityCode;
            }
        }
        return this;
    }

    public PoiBundleBuilder poiLocationType(String[] strArr) {
        if (strArr != null && strArr.length == 2) {
            this.poiLocationTypeOne = strArr[0];
            this.poiLocationTypeTwo = strArr[1];
        }
        return this;
    }

    public PoiBundleBuilder simplePoiInfoStruct(SimplePoiInfoStruct simplePoiInfoStruct) {
        if (simplePoiInfoStruct != null) {
            this.backendType = simplePoiInfoStruct.getPoiBackendTypeCode();
            if (!TextUtils.isEmpty(simplePoiInfoStruct.getCityCode())) {
                this.cityCode = simplePoiInfoStruct.getCityCode();
            }
        }
        return this;
    }

    public PoiBundleBuilder poiStruct(PoiStruct poiStruct) {
        if (poiStruct != null) {
            this.poiName = poiStruct.poiName;
            this.poiId = poiStruct.poiId;
            this.backendType = poiStruct.getBackendTypeCode();
            if (poiStruct.getAddress() != null) {
                this.cityCode = poiStruct.getAddress().getCityCode();
            }
        }
        return this;
    }
}
