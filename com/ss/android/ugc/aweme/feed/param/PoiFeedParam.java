package com.ss.android.ugc.aweme.feed.param;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateLabelStruct;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiFeedParam implements Serializable {
    public PoiAddress address;
    public int autoShowPanel;
    public String awemeId;
    public String backendType;
    public String businessId;
    public String businessPoiId;
    public Integer canSwitch;
    public String cardType;
    public CollectTextConfig collectConfig;
    public String collectCount;
    public UrlModel cover;
    public String curPoiLat;
    public String curPoiLng;
    public String detailRank;
    public String districtCode;
    public PoiSchema ditoSchema;
    public String douCityCode;
    public String enterHotItemFeedPage;
    public String enterId;
    public String enterSource;
    public String extraParams;
    public PoiStruct fallbackPoiStruct;
    public int feedLynxCardPosition;
    public String feedLynxCardSyncData;
    public String fromGroupId;
    public boolean fromPoiCityAweme;
    public String genre;
    public boolean hasPoiTalent;
    public int index;
    public String ipName;
    public String ipTheme;
    public boolean isCity;
    public boolean isCollected;
    public boolean isFromOgcCard;
    public boolean isFromTalent;
    public String isImportantPoi;
    public String isIntentionPage;
    public boolean isShowFlippedRestaurant;
    public boolean isShowLynxFeedCard;
    public boolean isShowPoiNews;
    public boolean isShowRoomBook;
    public boolean isShowVideoRank;
    public boolean isTravelTabSelected;
    public boolean isWarmUpStyle;
    public PoiTagRateLabelStruct labelStruct;
    public String mInnerVVCount;
    public Boolean mIsInnerFeedAutoPopUp;
    public UrlModel mTradeDouBottomBarIcon;
    public String mTradeDouBottomBarText;
    public String mTradeDouBottomBarTitle;
    public PoiFeedDouInnerCardConf mTradeInnerCardConf;
    public Integer mTradeInnerFeedColorExp;
    public String mTradeInnerFeedSubtile;
    public Integer mTradeInnerFeedUIExp;
    public Integer mTradeIsNameL3;
    public String mTradeOuterGroupType;
    public Integer mTradeRelatedFoodTextId;
    public String mTradeSortRes;
    public boolean needCache;
    public Integer nextCursor;
    public String objectId;
    public String pagePoiBackendType;
    public String pagePoiDeviceSameCity;
    public String pagePoiId;
    public String poiDeviceSameCity;
    public String poiFeedClickEnterMethod;
    public Map<String, String> poiFeedEnterDetailGrouponParams;
    public Map<String, String> poiFeedEnterDetailParams;
    public Map<String, String> poiFeedExtraParams;
    public Map<String, String> poiFeedGrouponParams;
    public String poiFeedSlideEnterMethod;
    public String poiId;
    public String poiName;
    public String poiPageType;
    public String poiTabType;
    public Integer rankType;
    public String reqSessionId;
    public String scanFrom;
    public int sceneType;
    public Set<Integer> splitList;
    public long streetAwemeId;
    public String streetId;
    public double streetLatitude;
    public double streetLongitude;
    public String streetName;
    public String subClass;
    public String tab;
    public String topAwemeId;
    public String ttLogId;
    public int videoStyle;
    public String viewCount;
    public String relatedPoiId = "";
    public String enterMethod = "";
    public String poiEnterPage = "";
    public String poiEnterMethod = "";
    public String enterFrom = "";
    public String previousEnterFrom = "";
    public String previousEnterMethod = "";
    public String poiModuleName = "";
    public int poiCityAwemeListStyle = 1;
    public String rankCode = "";
    public String rankId = "";
    public String rankPois = "";
    public String awemeList = "";
    public int initCount = 20;
    public int pageCount = 20;
    public Map<String, String> trackerData = new LinkedHashMap();
    public Long totalVV = 0L;
    public String sessionId = "";
    public String fTask = "";
    public String fTaskSceneName = "";
    public String fToken = "";
    public String filterOption = "";
    public int rank = -1;
    public String sortOption = "";
    public String imgShrinkJson = "";
    public String sortId = "";

    public final PoiAddress getAddress() {
        return this.address;
    }

    public final int getAutoShowPanel() {
        return this.autoShowPanel;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getAwemeList() {
        return this.awemeList;
    }

    public final String getBackendType() {
        return this.backendType;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getBusinessPoiId() {
        return this.businessPoiId;
    }

    public final Integer getCanSwitch() {
        return this.canSwitch;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final CollectTextConfig getCollectConfig() {
        return this.collectConfig;
    }

    public final String getCollectCount() {
        return this.collectCount;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getCurPoiLat() {
        return this.curPoiLat;
    }

    public final String getCurPoiLng() {
        return this.curPoiLng;
    }

    public final String getDetailRank() {
        return this.detailRank;
    }

    public final String getDistrictCode() {
        return this.districtCode;
    }

    public final PoiSchema getDitoSchema() {
        return this.ditoSchema;
    }

    public final String getDouCityCode() {
        return this.douCityCode;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterHotItemFeedPage() {
        return this.enterHotItemFeedPage;
    }

    public final String getEnterId() {
        return this.enterId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterSource() {
        return this.enterSource;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final String getFTask() {
        return this.fTask;
    }

    public final String getFTaskSceneName() {
        return this.fTaskSceneName;
    }

    public final String getFToken() {
        return this.fToken;
    }

    public final PoiStruct getFallbackPoiStruct() {
        return this.fallbackPoiStruct;
    }

    public final int getFeedLynxCardPosition() {
        return this.feedLynxCardPosition;
    }

    public final String getFeedLynxCardSyncData() {
        return this.feedLynxCardSyncData;
    }

    public final String getFilterOption() {
        return this.filterOption;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final boolean getFromPoiCityAweme() {
        return this.fromPoiCityAweme;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final boolean getHasPoiTalent() {
        return this.hasPoiTalent;
    }

    public final String getImgShrinkJson() {
        return this.imgShrinkJson;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getInitCount() {
        return this.initCount;
    }

    public final String getIpName() {
        return this.ipName;
    }

    public final String getIpTheme() {
        return this.ipTheme;
    }

    public final PoiTagRateLabelStruct getLabelStruct() {
        return this.labelStruct;
    }

    public final String getMInnerVVCount() {
        return this.mInnerVVCount;
    }

    public final Boolean getMIsInnerFeedAutoPopUp() {
        return this.mIsInnerFeedAutoPopUp;
    }

    public final UrlModel getMTradeDouBottomBarIcon() {
        return this.mTradeDouBottomBarIcon;
    }

    public final String getMTradeDouBottomBarText() {
        return this.mTradeDouBottomBarText;
    }

    public final String getMTradeDouBottomBarTitle() {
        return this.mTradeDouBottomBarTitle;
    }

    public final PoiFeedDouInnerCardConf getMTradeInnerCardConf() {
        return this.mTradeInnerCardConf;
    }

    public final Integer getMTradeInnerFeedColorExp() {
        return this.mTradeInnerFeedColorExp;
    }

    public final String getMTradeInnerFeedSubtile() {
        return this.mTradeInnerFeedSubtile;
    }

    public final Integer getMTradeInnerFeedUIExp() {
        return this.mTradeInnerFeedUIExp;
    }

    public final Integer getMTradeIsNameL3() {
        return this.mTradeIsNameL3;
    }

    public final String getMTradeOuterGroupType() {
        return this.mTradeOuterGroupType;
    }

    public final Integer getMTradeRelatedFoodTextId() {
        return this.mTradeRelatedFoodTextId;
    }

    public final String getMTradeSortRes() {
        return this.mTradeSortRes;
    }

    public final boolean getNeedCache() {
        return this.needCache;
    }

    public final Integer getNextCursor() {
        return this.nextCursor;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final String getPagePoiBackendType() {
        return this.pagePoiBackendType;
    }

    public final String getPagePoiDeviceSameCity() {
        return this.pagePoiDeviceSameCity;
    }

    public final String getPagePoiId() {
        return this.pagePoiId;
    }

    public final int getPoiCityAwemeListStyle() {
        return this.poiCityAwemeListStyle;
    }

    public final String getPoiDeviceSameCity() {
        return this.poiDeviceSameCity;
    }

    public final String getPoiEnterMethod() {
        return this.poiEnterMethod;
    }

    public final String getPoiEnterPage() {
        return this.poiEnterPage;
    }

    public final String getPoiFeedClickEnterMethod() {
        return this.poiFeedClickEnterMethod;
    }

    public final Map<String, String> getPoiFeedEnterDetailGrouponParams() {
        return this.poiFeedEnterDetailGrouponParams;
    }

    public final Map<String, String> getPoiFeedEnterDetailParams() {
        return this.poiFeedEnterDetailParams;
    }

    public final Map<String, String> getPoiFeedExtraParams() {
        return this.poiFeedExtraParams;
    }

    public final Map<String, String> getPoiFeedGrouponParams() {
        return this.poiFeedGrouponParams;
    }

    public final String getPoiFeedSlideEnterMethod() {
        return this.poiFeedSlideEnterMethod;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiModuleName() {
        return this.poiModuleName;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPoiPageType() {
        return this.poiPageType;
    }

    public final String getPoiTabType() {
        return this.poiTabType;
    }

    public final String getPreviousEnterFrom() {
        return this.previousEnterFrom;
    }

    public final String getPreviousEnterMethod() {
        return this.previousEnterMethod;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getRankCode() {
        return this.rankCode;
    }

    public final String getRankId() {
        return this.rankId;
    }

    public final String getRankPois() {
        return this.rankPois;
    }

    public final Integer getRankType() {
        return this.rankType;
    }

    public final String getRelatedPoiId() {
        return this.relatedPoiId;
    }

    public final String getReqSessionId() {
        return this.reqSessionId;
    }

    public final String getScanFrom() {
        return this.scanFrom;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSortId() {
        return this.sortId;
    }

    public final String getSortOption() {
        return this.sortOption;
    }

    public final Set<Integer> getSplitList() {
        return this.splitList;
    }

    public final long getStreetAwemeId() {
        return this.streetAwemeId;
    }

    public final String getStreetId() {
        return this.streetId;
    }

    public final double getStreetLatitude() {
        return this.streetLatitude;
    }

    public final double getStreetLongitude() {
        return this.streetLongitude;
    }

    public final String getStreetName() {
        return this.streetName;
    }

    public final String getSubClass() {
        return this.subClass;
    }

    public final String getTab() {
        return this.tab;
    }

    public final String getTopAwemeId() {
        return this.topAwemeId;
    }

    public final Long getTotalVV() {
        return this.totalVV;
    }

    public final Map<String, String> getTrackerData() {
        return this.trackerData;
    }

    public final String getTtLogId() {
        return this.ttLogId;
    }

    public final int getVideoStyle() {
        return this.videoStyle;
    }

    public final String getViewCount() {
        return this.viewCount;
    }

    public final boolean isCity() {
        return this.isCity;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isFromOgcCard() {
        return this.isFromOgcCard;
    }

    public final boolean isFromTalent() {
        return this.isFromTalent;
    }

    public final String isImportantPoi() {
        return this.isImportantPoi;
    }

    public final String isIntentionPage() {
        return this.isIntentionPage;
    }

    public final boolean isShowFlippedRestaurant() {
        return this.isShowFlippedRestaurant;
    }

    public final boolean isShowLynxFeedCard() {
        return this.isShowLynxFeedCard;
    }

    public final boolean isShowPoiNews() {
        return this.isShowPoiNews;
    }

    public final boolean isShowRoomBook() {
        return this.isShowRoomBook;
    }

    public final boolean isShowVideoRank() {
        return this.isShowVideoRank;
    }

    public final boolean isTravelTabSelected() {
        return this.isTravelTabSelected;
    }

    public final boolean isWarmUpStyle() {
        return this.isWarmUpStyle;
    }

    public final String getCity() {
        String str;
        PoiAddress poiAddress = this.address;
        if (poiAddress == null || (str = poiAddress.city) == null) {
            return "";
        }
        return str;
    }

    public final String getCityCode() {
        String str;
        PoiAddress poiAddress = this.address;
        if (poiAddress == null || (str = poiAddress.cityCode) == null) {
            return "";
        }
        return str;
    }

    public final void setAddress(PoiAddress poiAddress) {
        this.address = poiAddress;
    }

    public final void setAutoShowPanel(int i) {
        this.autoShowPanel = i;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setBackendType(String str) {
        this.backendType = str;
    }

    public final void setBusinessId(String str) {
        this.businessId = str;
    }

    public final void setBusinessPoiId(String str) {
        this.businessPoiId = str;
    }

    public final void setCanSwitch(Integer num) {
        this.canSwitch = num;
    }

    public final void setCardType(String str) {
        this.cardType = str;
    }

    public final void setCity(boolean z) {
        this.isCity = z;
    }

    public final void setCollectConfig(CollectTextConfig collectTextConfig) {
        this.collectConfig = collectTextConfig;
    }

    public final void setCollectCount(String str) {
        this.collectCount = str;
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setCurPoiLat(String str) {
        this.curPoiLat = str;
    }

    public final void setCurPoiLng(String str) {
        this.curPoiLng = str;
    }

    public final void setDetailRank(String str) {
        this.detailRank = str;
    }

    public final void setDistrictCode(String str) {
        this.districtCode = str;
    }

    public final void setDitoSchema(PoiSchema poiSchema) {
        this.ditoSchema = poiSchema;
    }

    public final void setDouCityCode(String str) {
        this.douCityCode = str;
    }

    public final void setEnterHotItemFeedPage(String str) {
        this.enterHotItemFeedPage = str;
    }

    public final void setEnterId(String str) {
        this.enterId = str;
    }

    public final void setEnterSource(String str) {
        this.enterSource = str;
    }

    public final void setExtraParams(String str) {
        this.extraParams = str;
    }

    public final void setFallbackPoiStruct(PoiStruct poiStruct) {
        this.fallbackPoiStruct = poiStruct;
    }

    public final void setFeedLynxCardPosition(int i) {
        this.feedLynxCardPosition = i;
    }

    public final void setFeedLynxCardSyncData(String str) {
        this.feedLynxCardSyncData = str;
    }

    public final void setFromGroupId(String str) {
        this.fromGroupId = str;
    }

    public final void setFromOgcCard(boolean z) {
        this.isFromOgcCard = z;
    }

    public final void setFromPoiCityAweme(boolean z) {
        this.fromPoiCityAweme = z;
    }

    public final void setFromTalent(boolean z) {
        this.isFromTalent = z;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setHasPoiTalent(boolean z) {
        this.hasPoiTalent = z;
    }

    public final void setImportantPoi(String str) {
        this.isImportantPoi = str;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setInitCount(int i) {
        this.initCount = i;
    }

    public final void setIntentionPage(String str) {
        this.isIntentionPage = str;
    }

    public final void setIpName(String str) {
        this.ipName = str;
    }

    public final void setIpTheme(String str) {
        this.ipTheme = str;
    }

    public final void setLabelStruct(PoiTagRateLabelStruct poiTagRateLabelStruct) {
        this.labelStruct = poiTagRateLabelStruct;
    }

    public final void setMInnerVVCount(String str) {
        this.mInnerVVCount = str;
    }

    public final void setMIsInnerFeedAutoPopUp(Boolean bool) {
        this.mIsInnerFeedAutoPopUp = bool;
    }

    public final void setMTradeDouBottomBarIcon(UrlModel urlModel) {
        this.mTradeDouBottomBarIcon = urlModel;
    }

    public final void setMTradeDouBottomBarText(String str) {
        this.mTradeDouBottomBarText = str;
    }

    public final void setMTradeDouBottomBarTitle(String str) {
        this.mTradeDouBottomBarTitle = str;
    }

    public final void setMTradeInnerCardConf(PoiFeedDouInnerCardConf poiFeedDouInnerCardConf) {
        this.mTradeInnerCardConf = poiFeedDouInnerCardConf;
    }

    public final void setMTradeInnerFeedColorExp(Integer num) {
        this.mTradeInnerFeedColorExp = num;
    }

    public final void setMTradeInnerFeedSubtile(String str) {
        this.mTradeInnerFeedSubtile = str;
    }

    public final void setMTradeInnerFeedUIExp(Integer num) {
        this.mTradeInnerFeedUIExp = num;
    }

    public final void setMTradeIsNameL3(Integer num) {
        this.mTradeIsNameL3 = num;
    }

    public final void setMTradeOuterGroupType(String str) {
        this.mTradeOuterGroupType = str;
    }

    public final void setMTradeRelatedFoodTextId(Integer num) {
        this.mTradeRelatedFoodTextId = num;
    }

    public final void setMTradeSortRes(String str) {
        this.mTradeSortRes = str;
    }

    public final void setNeedCache(boolean z) {
        this.needCache = z;
    }

    public final void setNextCursor(Integer num) {
        this.nextCursor = num;
    }

    public final void setObjectId(String str) {
        this.objectId = str;
    }

    public final void setPageCount(int i) {
        this.pageCount = i;
    }

    public final void setPagePoiBackendType(String str) {
        this.pagePoiBackendType = str;
    }

    public final void setPagePoiDeviceSameCity(String str) {
        this.pagePoiDeviceSameCity = str;
    }

    public final void setPagePoiId(String str) {
        this.pagePoiId = str;
    }

    public final void setPoiCityAwemeListStyle(int i) {
        this.poiCityAwemeListStyle = i;
    }

    public final void setPoiDeviceSameCity(String str) {
        this.poiDeviceSameCity = str;
    }

    public final void setPoiFeedClickEnterMethod(String str) {
        this.poiFeedClickEnterMethod = str;
    }

    public final void setPoiFeedEnterDetailGrouponParams(Map<String, String> map) {
        this.poiFeedEnterDetailGrouponParams = map;
    }

    public final void setPoiFeedEnterDetailParams(Map<String, String> map) {
        this.poiFeedEnterDetailParams = map;
    }

    public final void setPoiFeedExtraParams(Map<String, String> map) {
        this.poiFeedExtraParams = map;
    }

    public final void setPoiFeedGrouponParams(Map<String, String> map) {
        this.poiFeedGrouponParams = map;
    }

    public final void setPoiFeedSlideEnterMethod(String str) {
        this.poiFeedSlideEnterMethod = str;
    }

    public final void setPoiId(String str) {
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        this.poiName = str;
    }

    public final void setPoiPageType(String str) {
        this.poiPageType = str;
    }

    public final void setPoiTabType(String str) {
        this.poiTabType = str;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setRankType(Integer num) {
        this.rankType = num;
    }

    public final void setReqSessionId(String str) {
        this.reqSessionId = str;
    }

    public final void setScanFrom(String str) {
        this.scanFrom = str;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setShowFlippedRestaurant(boolean z) {
        this.isShowFlippedRestaurant = z;
    }

    public final void setShowLynxFeedCard(boolean z) {
        this.isShowLynxFeedCard = z;
    }

    public final void setShowPoiNews(boolean z) {
        this.isShowPoiNews = z;
    }

    public final void setShowRoomBook(boolean z) {
        this.isShowRoomBook = z;
    }

    public final void setShowVideoRank(boolean z) {
        this.isShowVideoRank = z;
    }

    public final void setSortId(String str) {
        this.sortId = str;
    }

    public final void setSplitList(Set<Integer> set) {
        this.splitList = set;
    }

    public final void setStreetAwemeId(long j) {
        this.streetAwemeId = j;
    }

    public final void setStreetId(String str) {
        this.streetId = str;
    }

    public final void setStreetLatitude(double d) {
        this.streetLatitude = d;
    }

    public final void setStreetLongitude(double d) {
        this.streetLongitude = d;
    }

    public final void setStreetName(String str) {
        this.streetName = str;
    }

    public final void setSubClass(String str) {
        this.subClass = str;
    }

    public final void setTab(String str) {
        this.tab = str;
    }

    public final void setTopAwemeId(String str) {
        this.topAwemeId = str;
    }

    public final void setTotalVV(Long l) {
        this.totalVV = l;
    }

    public final void setTravelTabSelected(boolean z) {
        this.isTravelTabSelected = z;
    }

    public final void setTtLogId(String str) {
        this.ttLogId = str;
    }

    public final void setVideoStyle(int i) {
        this.videoStyle = i;
    }

    public final void setViewCount(String str) {
        this.viewCount = str;
    }

    public final void setWarmUpStyle(boolean z) {
        this.isWarmUpStyle = z;
    }

    public final void setAwemeList(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.awemeList = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setFTask(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fTask = str;
    }

    public final void setFTaskSceneName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fTaskSceneName = str;
    }

    public final void setFToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fToken = str;
    }

    public final void setFilterOption(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterOption = str;
    }

    public final void setImgShrinkJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgShrinkJson = str;
    }

    public final void setPoiEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiEnterMethod = str;
    }

    public final void setPoiEnterPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiEnterPage = str;
    }

    public final void setPoiModuleName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiModuleName = str;
    }

    public final void setPreviousEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousEnterFrom = str;
    }

    public final void setPreviousEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousEnterMethod = str;
    }

    public final void setRankCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rankCode = str;
    }

    public final void setRankId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rankId = str;
    }

    public final void setRankPois(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rankPois = str;
    }

    public final void setRelatedPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.relatedPoiId = str;
    }

    public final void setSortOption(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sortOption = str;
    }

    public final void setTrackerData(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.trackerData = map;
    }
}
