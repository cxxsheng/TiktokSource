package com.ss.android.ugc.aweme.search.model;

import X.C1179030gg6;
import X.C867790XuI;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra;
import com.ss.android.ugc.aweme.search.model.hubble.HubbleNewFrameworkSessionHistoryParam;
import com.ss.android.ugc.aweme.search.model.hubble.HubbleQueryVoiceInfo;
import com.ss.android.ugc.aweme.search.model.hubble.SearchHybridInfo;
import com.ss.android.ugc.aweme.search.utils.SearchBarAnimViewInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchEnterParam implements Serializable {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 42;
    public transient SearchTypeCache a;
    public final String addWidgetFromTokenType;
    public final String addWidgetType;
    public final String aiVoiceString;
    public final String anchorId;
    public final String apiParam;
    public final String authorId;
    public final String authorName;
    public final String awemeId;
    public final String awemeLifeChannel;
    public transient JSONObject b;
    public transient SearchHybridInfo c;
    public final String challengeHashtagId;
    public final long clickTime;
    public final String clientEngineExtra;
    public final String clientServerExtra;
    public final String clientServerParams;
    public final boolean closeLastActFadeAnim;
    public int closeTransition;
    public boolean coinTouchPrefetch;
    public final boolean coldBack2Feed;
    public final String commentPanelIsOpened;
    public final String commentSearchId;
    public final String commentText;
    public final String customStyle;
    public transient HubbleNewFrameworkSessionHistoryParam d;
    public final Integer danmuIsShow;
    public final Boolean defaultLifeTab;
    public final String displayHint;
    public String dyTabAdjust;
    public transient HubbleQueryVoiceInfo e;
    public final String ecomMarketAddress;
    public final String ecomSceneId;
    public final String ecommercePassThroughParams;
    public final String enterBarFrom;
    public String enterFromSecond;
    public final String enterGroupId;
    public final String enterMethod;
    public final String enterSearchFrom;
    public final ChannelLogData entranceChannelLogData;
    public final String entranceTab;
    public final AfterFeedExtra experienceExtra;
    public String extra;
    public long feedPlayDuration;
    public final long feedPlayDurationForTotal;
    public final String fixedTabMap;
    public final float floatScreen;
    public final boolean forceUseOldSearchResultPage;
    public final String fromGid;
    public final String fromGroupId;
    public final Integer generalSearchMultiColumnCount;
    public String gidRequest;
    public final String groupId;
    public final String groupResultId;
    public boolean gsTouchPrefetch;
    public final String hintIconRecommendReason;
    public final String hintIconTagType;
    public final String hintIconText;
    public final Integer homepageMallSearchButton;
    public final String homepageMallSearchStyle;
    public final String hotListKeyword;
    public final String hotListParam;
    public boolean hotTouchPrefetch;
    public final String hubbleNewFrameworkParamString;
    public final int initialTabStatus;
    public final String intermediatePageParams;
    public boolean intermediatePrefetch;
    public String isAnchor;
    public final boolean isChallengeHashtag;
    public final int isEntity;
    public boolean isFirstOpenContainerPage;
    public final boolean isHalfScreen;
    public final boolean isHalfScreenPhotoSearch;
    public final int isLife7Page;
    public final Boolean isLifeActivity;
    public final String isMoreCompilation;
    public final String keyword;
    public final String lastScene;
    public final String lifeHistoryKey;
    public final String lifeHomepageFreshType;
    public final String lifeLogConfig;
    public final Map<String, String> lifeLogicExtra;
    public final String lifeMallDiscounts;
    public final String lifePageConfigKey;
    public boolean liveStatusTouchPrefetch;
    public final String mobParamsExtra;
    public final Map<String, String> nationalTaskParams;
    public final boolean onlyShowTargetTable;
    public final boolean openVosPanel;
    public final String pageName;
    public final String pageTitle;
    public final int pageType;
    public final String pageUiConfig;
    public final String passThroughMarketingInfo;
    public final String passThroughParams;
    public final Map<String, String> pendantParams;
    public final SerializableJson penetrateParams;
    public final String pictureUrl;
    public final String poiId;
    public final String preEnterMethod;
    public final String previousPage;
    public final Integer productType;
    public final String reason;
    public String richSugPoiId;
    public final long routerTime;
    public final String ruleId;
    public final String saleChannel;
    public Map<String, SearchBarAnimViewInfo> searchBarTransAnimInfoBundle;
    public final String searchChannel;
    public SearchConfig searchConfig;
    public int searchCount;
    public SearchEventParamsExtra searchEventParamsExtra;
    public final String searchFrom;
    public final String searchHint;
    public final String searchHintIcon;
    public final String searchHintWordId;
    public final String searchHintWordLogId;
    public final String searchHybridInfoString;
    public String searchJson;
    public final String searchStyle;
    public final boolean sendPullSearchSuccess;
    public final String seriesInfo;
    public final boolean shouldDismissSearchResultPageWhenBack;
    public final boolean shouldHideSearchTitleBar;
    public final boolean shouldHideTabList;
    public final Integer shouldKeepOneCommodityTab;
    public final int shouldSetBackgroundWhenPartShow;
    public final Integer shouldShieldSommodityToolbarFunction;
    public final boolean shouldShowScanView;
    public final boolean shouldShowSug;
    public final String showContent;
    public final String showContentGid;
    public final int showKeyboard;
    public final int showLifeFloatingBar;
    public final int showLoadingWhenLoadPlugin;
    public final String skipHistoryWordStoreEnterMethod;
    public final String sourceBtmToken;
    public final String spuId;
    public final SugExtra sugExtra;
    public final String sugHint;
    public final int tabStatus;
    public String targetTabName;
    public final int transitionAnimationType;
    public final String trendingWordsFrom;
    public final String videoInfoExtra;
    public final String videoPhWord;
    public final String videoPhWordInfo;
    public final String widgetFromTokenType;
    public final String widgetId;
    public final String widgetInstallType;
    public final String widgetSearchExtra;
    public final String widgetToolType;
    public final String widgetType;
    public final String wordSource;
    public final String wordsContent;
    public final int wordsPosition;

    @JvmStatic
    public static final C1179030gg6 newBuilder() {
        return Companion.newBuilder();
    }

    public final SearchEnterParam copy(String str, String str2, String enterBarFrom, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z, boolean z2, boolean z3, boolean z4, String str24, boolean z5, boolean z6, boolean z7, String str25, String str26, String str27, String str28, long j, long j2, String str29, String str30, String str31, String intermediatePageParams, String str32, int i, String targetTabName, String str33, int i2, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, int i3, int i4, int i5, boolean z8, ChannelLogData entranceChannelLogData, boolean z9, String str43, int i6, boolean z10, String str44, String str45, Integer num, String str46, String str47, String str48, SearchConfig searchConfig, String str49, String str50, Integer num2, Integer num3, String str51, Map<String, String> map, int i7, String str52, String str53, String str54, String str55, String str56, String str57, String str58, String str59, String str60, Map<String, String> map2, String str61, Integer num4, String str62, SugExtra sugExtra, int i8, float f, int i9, int i10, int i11, String str63, String str64, boolean z11, String str65, String str66, String str67, String str68, String str69, String str70, String str71, AfterFeedExtra afterFeedExtra, String str72, String str73, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, SerializableJson serializableJson, int i12, boolean z17, boolean z18, String str74, String str75, String str76, String str77, Boolean bool, String str78, String str79, String str80, Boolean bool2, long j3, long j4, String str81, String str82, int i13, Integer num5, String str83, Integer num6, String str84, String str85, String str86, boolean z19, boolean z20, SearchEventParamsExtra searchEventParamsExtra, String str87, String str88, String str89, Map<String, String> map3, String str90) {
        Intrinsics.checkNotNullParameter(enterBarFrom, "enterBarFrom");
        Intrinsics.checkNotNullParameter(intermediatePageParams, "intermediatePageParams");
        Intrinsics.checkNotNullParameter(targetTabName, "targetTabName");
        Intrinsics.checkNotNullParameter(entranceChannelLogData, "entranceChannelLogData");
        return new SearchEnterParam(str, str2, enterBarFrom, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, z, z2, z3, z4, str24, z5, z6, z7, str25, str26, str27, str28, j, j2, str29, str30, str31, intermediatePageParams, str32, i, targetTabName, str33, i2, str34, str35, str36, str37, str38, str39, str40, str41, str42, i3, i4, i5, z8, entranceChannelLogData, z9, str43, i6, z10, str44, str45, num, str46, str47, str48, searchConfig, str49, str50, num2, num3, str51, map, i7, str52, str53, str54, str55, str56, str57, str58, str59, str60, map2, str61, num4, str62, sugExtra, i8, f, i9, i10, i11, str63, str64, z11, str65, str66, str67, str68, str69, str70, str71, afterFeedExtra, str72, str73, z12, z13, z14, z15, z16, serializableJson, i12, z17, z18, str74, str75, str76, str77, bool, str78, str79, str80, bool2, j3, j4, str81, str82, i13, num5, str83, num6, str84, str85, str86, z19, z20, searchEventParamsExtra, str87, str88, str89, map3, str90);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchEnterParam)) {
            return false;
        }
        SearchEnterParam searchEnterParam = (SearchEnterParam) obj;
        return Intrinsics.areEqual(this.sugHint, searchEnterParam.sugHint) && Intrinsics.areEqual(this.enterSearchFrom, searchEnterParam.enterSearchFrom) && Intrinsics.areEqual(this.enterBarFrom, searchEnterParam.enterBarFrom) && Intrinsics.areEqual(this.enterFromSecond, searchEnterParam.enterFromSecond) && Intrinsics.areEqual(this.previousPage, searchEnterParam.previousPage) && Intrinsics.areEqual(this.groupId, searchEnterParam.groupId) && Intrinsics.areEqual(this.enterGroupId, searchEnterParam.enterGroupId) && Intrinsics.areEqual(this.trendingWordsFrom, searchEnterParam.trendingWordsFrom) && Intrinsics.areEqual(this.poiId, searchEnterParam.poiId) && Intrinsics.areEqual(this.isAnchor, searchEnterParam.isAnchor) && Intrinsics.areEqual(this.anchorId, searchEnterParam.anchorId) && Intrinsics.areEqual(this.authorId, searchEnterParam.authorId) && Intrinsics.areEqual(this.ruleId, searchEnterParam.ruleId) && Intrinsics.areEqual(this.authorName, searchEnterParam.authorName) && Intrinsics.areEqual(this.showContent, searchEnterParam.showContent) && Intrinsics.areEqual(this.showContentGid, searchEnterParam.showContentGid) && Intrinsics.areEqual(this.displayHint, searchEnterParam.displayHint) && Intrinsics.areEqual(this.searchHint, searchEnterParam.searchHint) && Intrinsics.areEqual(this.searchHintIcon, searchEnterParam.searchHintIcon) && Intrinsics.areEqual(this.hintIconText, searchEnterParam.hintIconText) && Intrinsics.areEqual(this.hintIconTagType, searchEnterParam.hintIconTagType) && Intrinsics.areEqual(this.hintIconRecommendReason, searchEnterParam.hintIconRecommendReason) && Intrinsics.areEqual(this.searchHintWordId, searchEnterParam.searchHintWordId) && Intrinsics.areEqual(this.searchHintWordLogId, searchEnterParam.searchHintWordLogId) && this.shouldShowScanView == searchEnterParam.shouldShowScanView && this.shouldShowSug == searchEnterParam.shouldShowSug && this.shouldDismissSearchResultPageWhenBack == searchEnterParam.shouldDismissSearchResultPageWhenBack && this.shouldHideSearchTitleBar == searchEnterParam.shouldHideSearchTitleBar && Intrinsics.areEqual(this.pageTitle, searchEnterParam.pageTitle) && this.onlyShowTargetTable == searchEnterParam.onlyShowTargetTable && this.forceUseOldSearchResultPage == searchEnterParam.forceUseOldSearchResultPage && this.shouldHideTabList == searchEnterParam.shouldHideTabList && Intrinsics.areEqual(this.videoPhWord, searchEnterParam.videoPhWord) && Intrinsics.areEqual(this.videoPhWordInfo, searchEnterParam.videoPhWordInfo) && Intrinsics.areEqual(this.hotListKeyword, searchEnterParam.hotListKeyword) && Intrinsics.areEqual(this.hotListParam, searchEnterParam.hotListParam) && this.feedPlayDuration == searchEnterParam.feedPlayDuration && this.feedPlayDurationForTotal == searchEnterParam.feedPlayDurationForTotal && Intrinsics.areEqual(this.commentSearchId, searchEnterParam.commentSearchId) && Intrinsics.areEqual(this.searchStyle, searchEnterParam.searchStyle) && Intrinsics.areEqual(this.passThroughMarketingInfo, searchEnterParam.passThroughMarketingInfo) && Intrinsics.areEqual(this.intermediatePageParams, searchEnterParam.intermediatePageParams) && Intrinsics.areEqual(this.skipHistoryWordStoreEnterMethod, searchEnterParam.skipHistoryWordStoreEnterMethod) && this.showKeyboard == searchEnterParam.showKeyboard && Intrinsics.areEqual(this.targetTabName, searchEnterParam.targetTabName) && Intrinsics.areEqual(this.commentText, searchEnterParam.commentText) && this.isEntity == searchEnterParam.isEntity && Intrinsics.areEqual(this.widgetType, searchEnterParam.widgetType) && Intrinsics.areEqual(this.widgetId, searchEnterParam.widgetId) && Intrinsics.areEqual(this.addWidgetType, searchEnterParam.addWidgetType) && Intrinsics.areEqual(this.addWidgetFromTokenType, searchEnterParam.addWidgetFromTokenType) && Intrinsics.areEqual(this.widgetFromTokenType, searchEnterParam.widgetFromTokenType) && Intrinsics.areEqual(this.widgetToolType, searchEnterParam.widgetToolType) && Intrinsics.areEqual(this.widgetInstallType, searchEnterParam.widgetInstallType) && Intrinsics.areEqual(this.wordsContent, searchEnterParam.wordsContent) && Intrinsics.areEqual(this.widgetSearchExtra, searchEnterParam.widgetSearchExtra) && this.tabStatus == searchEnterParam.tabStatus && this.initialTabStatus == searchEnterParam.initialTabStatus && this.closeTransition == searchEnterParam.closeTransition && this.closeLastActFadeAnim == searchEnterParam.closeLastActFadeAnim && Intrinsics.areEqual(this.entranceChannelLogData, searchEnterParam.entranceChannelLogData) && this.sendPullSearchSuccess == searchEnterParam.sendPullSearchSuccess && Intrinsics.areEqual(this.extra, searchEnterParam.extra) && this.showLoadingWhenLoadPlugin == searchEnterParam.showLoadingWhenLoadPlugin && this.isChallengeHashtag == searchEnterParam.isChallengeHashtag && Intrinsics.areEqual(this.ecomSceneId, searchEnterParam.ecomSceneId) && Intrinsics.areEqual(this.homepageMallSearchStyle, searchEnterParam.homepageMallSearchStyle) && Intrinsics.areEqual(this.homepageMallSearchButton, searchEnterParam.homepageMallSearchButton) && Intrinsics.areEqual(this.ecommercePassThroughParams, searchEnterParam.ecommercePassThroughParams) && Intrinsics.areEqual(this.apiParam, searchEnterParam.apiParam) && Intrinsics.areEqual(this.searchJson, searchEnterParam.searchJson) && Intrinsics.areEqual(this.searchConfig, searchEnterParam.searchConfig) && Intrinsics.areEqual(this.entranceTab, searchEnterParam.entranceTab) && Intrinsics.areEqual(this.ecomMarketAddress, searchEnterParam.ecomMarketAddress) && Intrinsics.areEqual(this.shouldKeepOneCommodityTab, searchEnterParam.shouldKeepOneCommodityTab) && Intrinsics.areEqual(this.shouldShieldSommodityToolbarFunction, searchEnterParam.shouldShieldSommodityToolbarFunction) && Intrinsics.areEqual(this.searchChannel, searchEnterParam.searchChannel) && Intrinsics.areEqual(this.pendantParams, searchEnterParam.pendantParams) && this.searchCount == searchEnterParam.searchCount && Intrinsics.areEqual(this.lastScene, searchEnterParam.lastScene) && Intrinsics.areEqual(this.commentPanelIsOpened, searchEnterParam.commentPanelIsOpened) && Intrinsics.areEqual(this.fromGid, searchEnterParam.fromGid) && Intrinsics.areEqual(this.fromGroupId, searchEnterParam.fromGroupId) && Intrinsics.areEqual(this.groupResultId, searchEnterParam.groupResultId) && Intrinsics.areEqual(this.wordSource, searchEnterParam.wordSource) && Intrinsics.areEqual(this.reason, searchEnterParam.reason) && Intrinsics.areEqual(this.pictureUrl, searchEnterParam.pictureUrl) && Intrinsics.areEqual(this.pageName, searchEnterParam.pageName) && Intrinsics.areEqual(this.nationalTaskParams, searchEnterParam.nationalTaskParams) && Intrinsics.areEqual(this.mobParamsExtra, searchEnterParam.mobParamsExtra) && Intrinsics.areEqual(this.generalSearchMultiColumnCount, searchEnterParam.generalSearchMultiColumnCount) && Intrinsics.areEqual(this.videoInfoExtra, searchEnterParam.videoInfoExtra) && Intrinsics.areEqual(this.sugExtra, searchEnterParam.sugExtra) && this.pageType == searchEnterParam.pageType && Float.compare(this.floatScreen, searchEnterParam.floatScreen) == 0 && this.shouldSetBackgroundWhenPartShow == searchEnterParam.shouldSetBackgroundWhenPartShow && this.isLife7Page == searchEnterParam.isLife7Page && this.showLifeFloatingBar == searchEnterParam.showLifeFloatingBar && Intrinsics.areEqual(this.customStyle, searchEnterParam.customStyle) && Intrinsics.areEqual(this.keyword, searchEnterParam.keyword) && this.isHalfScreenPhotoSearch == searchEnterParam.isHalfScreenPhotoSearch && Intrinsics.areEqual(this.spuId, searchEnterParam.spuId) && Intrinsics.areEqual(this.awemeLifeChannel, searchEnterParam.awemeLifeChannel) && Intrinsics.areEqual(this.richSugPoiId, searchEnterParam.richSugPoiId) && Intrinsics.areEqual(this.challengeHashtagId, searchEnterParam.challengeHashtagId) && Intrinsics.areEqual(this.awemeId, searchEnterParam.awemeId) && Intrinsics.areEqual(this.clientEngineExtra, searchEnterParam.clientEngineExtra) && Intrinsics.areEqual(this.clientServerExtra, searchEnterParam.clientServerExtra) && Intrinsics.areEqual(this.experienceExtra, searchEnterParam.experienceExtra) && Intrinsics.areEqual(this.sourceBtmToken, searchEnterParam.sourceBtmToken) && Intrinsics.areEqual(this.preEnterMethod, searchEnterParam.preEnterMethod) && this.gsTouchPrefetch == searchEnterParam.gsTouchPrefetch && this.intermediatePrefetch == searchEnterParam.intermediatePrefetch && this.coinTouchPrefetch == searchEnterParam.coinTouchPrefetch && this.hotTouchPrefetch == searchEnterParam.hotTouchPrefetch && this.liveStatusTouchPrefetch == searchEnterParam.liveStatusTouchPrefetch && Intrinsics.areEqual(this.penetrateParams, searchEnterParam.penetrateParams) && this.wordsPosition == searchEnterParam.wordsPosition && this.isFirstOpenContainerPage == searchEnterParam.isFirstOpenContainerPage && this.isHalfScreen == searchEnterParam.isHalfScreen && Intrinsics.areEqual(this.lifeHomepageFreshType, searchEnterParam.lifeHomepageFreshType) && Intrinsics.areEqual(this.saleChannel, searchEnterParam.saleChannel) && Intrinsics.areEqual(this.isMoreCompilation, searchEnterParam.isMoreCompilation) && Intrinsics.areEqual(this.lifeHistoryKey, searchEnterParam.lifeHistoryKey) && Intrinsics.areEqual(this.isLifeActivity, searchEnterParam.isLifeActivity) && Intrinsics.areEqual(this.clientServerParams, searchEnterParam.clientServerParams) && Intrinsics.areEqual(this.lifeLogConfig, searchEnterParam.lifeLogConfig) && Intrinsics.areEqual(this.lifePageConfigKey, searchEnterParam.lifePageConfigKey) && Intrinsics.areEqual(this.defaultLifeTab, searchEnterParam.defaultLifeTab) && this.clickTime == searchEnterParam.clickTime && this.routerTime == searchEnterParam.routerTime && Intrinsics.areEqual(this.searchFrom, searchEnterParam.searchFrom) && Intrinsics.areEqual(this.enterMethod, searchEnterParam.enterMethod) && this.transitionAnimationType == searchEnterParam.transitionAnimationType && Intrinsics.areEqual(this.danmuIsShow, searchEnterParam.danmuIsShow) && Intrinsics.areEqual(this.fixedTabMap, searchEnterParam.fixedTabMap) && Intrinsics.areEqual(this.productType, searchEnterParam.productType) && Intrinsics.areEqual(this.seriesInfo, searchEnterParam.seriesInfo) && Intrinsics.areEqual(this.pageUiConfig, searchEnterParam.pageUiConfig) && Intrinsics.areEqual(this.passThroughParams, searchEnterParam.passThroughParams) && this.coldBack2Feed == searchEnterParam.coldBack2Feed && this.openVosPanel == searchEnterParam.openVosPanel && Intrinsics.areEqual(this.searchEventParamsExtra, searchEnterParam.searchEventParamsExtra) && Intrinsics.areEqual(this.searchHybridInfoString, searchEnterParam.searchHybridInfoString) && Intrinsics.areEqual(this.aiVoiceString, searchEnterParam.aiVoiceString) && Intrinsics.areEqual(this.hubbleNewFrameworkParamString, searchEnterParam.hubbleNewFrameworkParamString) && Intrinsics.areEqual(this.lifeLogicExtra, searchEnterParam.lifeLogicExtra) && Intrinsics.areEqual(this.lifeMallDiscounts, searchEnterParam.lifeMallDiscounts);
    }

    public int hashCode() {
        String str = this.sugHint;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterSearchFrom;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.enterBarFrom.hashCode()) * 31;
        String str3 = this.enterFromSecond;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.previousPage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.enterGroupId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.trendingWordsFrom;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.poiId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.isAnchor;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.anchorId;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.authorId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.ruleId;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.authorName;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.showContent;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.showContentGid;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.displayHint;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.searchHint;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.searchHintIcon;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.hintIconText;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.hintIconTagType;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.hintIconRecommendReason;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.searchHintWordId;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.searchHintWordLogId;
        int iHashCode23 = (((((((((iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31) + (this.shouldShowScanView ? 1231 : 1237)) * 31) + (this.shouldShowSug ? 1231 : 1237)) * 31) + (this.shouldDismissSearchResultPageWhenBack ? 1231 : 1237)) * 31) + (this.shouldHideSearchTitleBar ? 1231 : 1237)) * 31;
        String str24 = this.pageTitle;
        int iHashCode24 = (((((((iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31) + (this.onlyShowTargetTable ? 1231 : 1237)) * 31) + (this.forceUseOldSearchResultPage ? 1231 : 1237)) * 31) + (this.shouldHideTabList ? 1231 : 1237)) * 31;
        String str25 = this.videoPhWord;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.videoPhWordInfo;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.hotListKeyword;
        int iHashCode27 = (iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.hotListParam;
        int iHashCode28 = (iHashCode27 + (str28 == null ? 0 : str28.hashCode())) * 31;
        long j = this.feedPlayDuration;
        int i = (iHashCode28 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.feedPlayDurationForTotal;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str29 = this.commentSearchId;
        int iHashCode29 = (i2 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.searchStyle;
        int iHashCode30 = (iHashCode29 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.passThroughMarketingInfo;
        int iHashCode31 = (((iHashCode30 + (str31 == null ? 0 : str31.hashCode())) * 31) + this.intermediatePageParams.hashCode()) * 31;
        String str32 = this.skipHistoryWordStoreEnterMethod;
        int iHashCode32 = (((((iHashCode31 + (str32 == null ? 0 : str32.hashCode())) * 31) + this.showKeyboard) * 31) + this.targetTabName.hashCode()) * 31;
        String str33 = this.commentText;
        int iHashCode33 = (((iHashCode32 + (str33 == null ? 0 : str33.hashCode())) * 31) + this.isEntity) * 31;
        String str34 = this.widgetType;
        int iHashCode34 = (iHashCode33 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.widgetId;
        int iHashCode35 = (iHashCode34 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.addWidgetType;
        int iHashCode36 = (iHashCode35 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.addWidgetFromTokenType;
        int iHashCode37 = (iHashCode36 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.widgetFromTokenType;
        int iHashCode38 = (iHashCode37 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.widgetToolType;
        int iHashCode39 = (iHashCode38 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.widgetInstallType;
        int iHashCode40 = (iHashCode39 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.wordsContent;
        int iHashCode41 = (iHashCode40 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.widgetSearchExtra;
        int iHashCode42 = (((((((((((((iHashCode41 + (str42 == null ? 0 : str42.hashCode())) * 31) + this.tabStatus) * 31) + this.initialTabStatus) * 31) + this.closeTransition) * 31) + (this.closeLastActFadeAnim ? 1231 : 1237)) * 31) + this.entranceChannelLogData.hashCode()) * 31) + (this.sendPullSearchSuccess ? 1231 : 1237)) * 31;
        String str43 = this.extra;
        int iHashCode43 = (((((iHashCode42 + (str43 == null ? 0 : str43.hashCode())) * 31) + this.showLoadingWhenLoadPlugin) * 31) + (this.isChallengeHashtag ? 1231 : 1237)) * 31;
        String str44 = this.ecomSceneId;
        int iHashCode44 = (iHashCode43 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.homepageMallSearchStyle;
        int iHashCode45 = (iHashCode44 + (str45 == null ? 0 : str45.hashCode())) * 31;
        Integer num = this.homepageMallSearchButton;
        int iHashCode46 = (iHashCode45 + (num == null ? 0 : num.hashCode())) * 31;
        String str46 = this.ecommercePassThroughParams;
        int iHashCode47 = (iHashCode46 + (str46 == null ? 0 : str46.hashCode())) * 31;
        String str47 = this.apiParam;
        int iHashCode48 = (iHashCode47 + (str47 == null ? 0 : str47.hashCode())) * 31;
        String str48 = this.searchJson;
        int iHashCode49 = (iHashCode48 + (str48 == null ? 0 : str48.hashCode())) * 31;
        SearchConfig searchConfig = this.searchConfig;
        int iHashCode50 = (iHashCode49 + (searchConfig == null ? 0 : searchConfig.hashCode())) * 31;
        String str49 = this.entranceTab;
        int iHashCode51 = (iHashCode50 + (str49 == null ? 0 : str49.hashCode())) * 31;
        String str50 = this.ecomMarketAddress;
        int iHashCode52 = (iHashCode51 + (str50 == null ? 0 : str50.hashCode())) * 31;
        Integer num2 = this.shouldKeepOneCommodityTab;
        int iHashCode53 = (iHashCode52 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.shouldShieldSommodityToolbarFunction;
        int iHashCode54 = (iHashCode53 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str51 = this.searchChannel;
        int iHashCode55 = (iHashCode54 + (str51 == null ? 0 : str51.hashCode())) * 31;
        Map<String, String> map = this.pendantParams;
        int iHashCode56 = (((iHashCode55 + (map == null ? 0 : map.hashCode())) * 31) + this.searchCount) * 31;
        String str52 = this.lastScene;
        int iHashCode57 = (iHashCode56 + (str52 == null ? 0 : str52.hashCode())) * 31;
        String str53 = this.commentPanelIsOpened;
        int iHashCode58 = (iHashCode57 + (str53 == null ? 0 : str53.hashCode())) * 31;
        String str54 = this.fromGid;
        int iHashCode59 = (iHashCode58 + (str54 == null ? 0 : str54.hashCode())) * 31;
        String str55 = this.fromGroupId;
        int iHashCode60 = (iHashCode59 + (str55 == null ? 0 : str55.hashCode())) * 31;
        String str56 = this.groupResultId;
        int iHashCode61 = (iHashCode60 + (str56 == null ? 0 : str56.hashCode())) * 31;
        String str57 = this.wordSource;
        int iHashCode62 = (iHashCode61 + (str57 == null ? 0 : str57.hashCode())) * 31;
        String str58 = this.reason;
        int iHashCode63 = (iHashCode62 + (str58 == null ? 0 : str58.hashCode())) * 31;
        String str59 = this.pictureUrl;
        int iHashCode64 = (iHashCode63 + (str59 == null ? 0 : str59.hashCode())) * 31;
        String str60 = this.pageName;
        int iHashCode65 = (iHashCode64 + (str60 == null ? 0 : str60.hashCode())) * 31;
        Map<String, String> map2 = this.nationalTaskParams;
        int iHashCode66 = (iHashCode65 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str61 = this.mobParamsExtra;
        int iHashCode67 = (iHashCode66 + (str61 == null ? 0 : str61.hashCode())) * 31;
        Integer num4 = this.generalSearchMultiColumnCount;
        int iHashCode68 = (iHashCode67 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str62 = this.videoInfoExtra;
        int iHashCode69 = (iHashCode68 + (str62 == null ? 0 : str62.hashCode())) * 31;
        SugExtra sugExtra = this.sugExtra;
        int iHashCode70 = (((((((((((iHashCode69 + (sugExtra == null ? 0 : sugExtra.hashCode())) * 31) + this.pageType) * 31) + Float.floatToIntBits(this.floatScreen)) * 31) + this.shouldSetBackgroundWhenPartShow) * 31) + this.isLife7Page) * 31) + this.showLifeFloatingBar) * 31;
        String str63 = this.customStyle;
        int iHashCode71 = (iHashCode70 + (str63 == null ? 0 : str63.hashCode())) * 31;
        String str64 = this.keyword;
        int iHashCode72 = (((iHashCode71 + (str64 == null ? 0 : str64.hashCode())) * 31) + (this.isHalfScreenPhotoSearch ? 1231 : 1237)) * 31;
        String str65 = this.spuId;
        int iHashCode73 = (iHashCode72 + (str65 == null ? 0 : str65.hashCode())) * 31;
        String str66 = this.awemeLifeChannel;
        int iHashCode74 = (iHashCode73 + (str66 == null ? 0 : str66.hashCode())) * 31;
        String str67 = this.richSugPoiId;
        int iHashCode75 = (iHashCode74 + (str67 == null ? 0 : str67.hashCode())) * 31;
        String str68 = this.challengeHashtagId;
        int iHashCode76 = (iHashCode75 + (str68 == null ? 0 : str68.hashCode())) * 31;
        String str69 = this.awemeId;
        int iHashCode77 = (iHashCode76 + (str69 == null ? 0 : str69.hashCode())) * 31;
        String str70 = this.clientEngineExtra;
        int iHashCode78 = (iHashCode77 + (str70 == null ? 0 : str70.hashCode())) * 31;
        String str71 = this.clientServerExtra;
        int iHashCode79 = (iHashCode78 + (str71 == null ? 0 : str71.hashCode())) * 31;
        AfterFeedExtra afterFeedExtra = this.experienceExtra;
        int iHashCode80 = (iHashCode79 + (afterFeedExtra == null ? 0 : afterFeedExtra.hashCode())) * 31;
        String str72 = this.sourceBtmToken;
        int iHashCode81 = (iHashCode80 + (str72 == null ? 0 : str72.hashCode())) * 31;
        String str73 = this.preEnterMethod;
        int iHashCode82 = (((((((((((iHashCode81 + (str73 == null ? 0 : str73.hashCode())) * 31) + (this.gsTouchPrefetch ? 1231 : 1237)) * 31) + (this.intermediatePrefetch ? 1231 : 1237)) * 31) + (this.coinTouchPrefetch ? 1231 : 1237)) * 31) + (this.hotTouchPrefetch ? 1231 : 1237)) * 31) + (this.liveStatusTouchPrefetch ? 1231 : 1237)) * 31;
        SerializableJson serializableJson = this.penetrateParams;
        int iHashCode83 = (((((((iHashCode82 + (serializableJson == null ? 0 : serializableJson.hashCode())) * 31) + this.wordsPosition) * 31) + (this.isFirstOpenContainerPage ? 1231 : 1237)) * 31) + (this.isHalfScreen ? 1231 : 1237)) * 31;
        String str74 = this.lifeHomepageFreshType;
        int iHashCode84 = (iHashCode83 + (str74 == null ? 0 : str74.hashCode())) * 31;
        String str75 = this.saleChannel;
        int iHashCode85 = (iHashCode84 + (str75 == null ? 0 : str75.hashCode())) * 31;
        String str76 = this.isMoreCompilation;
        int iHashCode86 = (iHashCode85 + (str76 == null ? 0 : str76.hashCode())) * 31;
        String str77 = this.lifeHistoryKey;
        int iHashCode87 = (iHashCode86 + (str77 == null ? 0 : str77.hashCode())) * 31;
        Boolean bool = this.isLifeActivity;
        int iHashCode88 = (iHashCode87 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str78 = this.clientServerParams;
        int iHashCode89 = (iHashCode88 + (str78 == null ? 0 : str78.hashCode())) * 31;
        String str79 = this.lifeLogConfig;
        int iHashCode90 = (iHashCode89 + (str79 == null ? 0 : str79.hashCode())) * 31;
        String str80 = this.lifePageConfigKey;
        int iHashCode91 = (iHashCode90 + (str80 == null ? 0 : str80.hashCode())) * 31;
        Boolean bool2 = this.defaultLifeTab;
        int iHashCode92 = bool2 == null ? 0 : bool2.hashCode();
        long j3 = this.clickTime;
        int i3 = (((iHashCode91 + iHashCode92) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.routerTime;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str81 = this.searchFrom;
        int iHashCode93 = (i4 + (str81 == null ? 0 : str81.hashCode())) * 31;
        String str82 = this.enterMethod;
        int iHashCode94 = (((iHashCode93 + (str82 == null ? 0 : str82.hashCode())) * 31) + this.transitionAnimationType) * 31;
        Integer num5 = this.danmuIsShow;
        int iHashCode95 = (iHashCode94 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str83 = this.fixedTabMap;
        int iHashCode96 = (iHashCode95 + (str83 == null ? 0 : str83.hashCode())) * 31;
        Integer num6 = this.productType;
        int iHashCode97 = (iHashCode96 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str84 = this.seriesInfo;
        int iHashCode98 = (iHashCode97 + (str84 == null ? 0 : str84.hashCode())) * 31;
        String str85 = this.pageUiConfig;
        int iHashCode99 = (iHashCode98 + (str85 == null ? 0 : str85.hashCode())) * 31;
        String str86 = this.passThroughParams;
        int iHashCode100 = (((((iHashCode99 + (str86 == null ? 0 : str86.hashCode())) * 31) + (this.coldBack2Feed ? 1231 : 1237)) * 31) + (this.openVosPanel ? 1231 : 1237)) * 31;
        SearchEventParamsExtra searchEventParamsExtra = this.searchEventParamsExtra;
        int iHashCode101 = (iHashCode100 + (searchEventParamsExtra == null ? 0 : searchEventParamsExtra.hashCode())) * 31;
        String str87 = this.searchHybridInfoString;
        int iHashCode102 = (iHashCode101 + (str87 == null ? 0 : str87.hashCode())) * 31;
        String str88 = this.aiVoiceString;
        int iHashCode103 = (iHashCode102 + (str88 == null ? 0 : str88.hashCode())) * 31;
        String str89 = this.hubbleNewFrameworkParamString;
        int iHashCode104 = (iHashCode103 + (str89 == null ? 0 : str89.hashCode())) * 31;
        Map<String, String> map3 = this.lifeLogicExtra;
        int iHashCode105 = (iHashCode104 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str90 = this.lifeMallDiscounts;
        return iHashCode105 + (str90 != null ? str90.hashCode() : 0);
    }

    public String toString() {
        return "SearchEnterParam(sugHint=" + this.sugHint + ", enterSearchFrom=" + this.enterSearchFrom + ", enterBarFrom=" + this.enterBarFrom + ", enterFromSecond=" + this.enterFromSecond + ", previousPage=" + this.previousPage + ", groupId=" + this.groupId + ", enterGroupId=" + this.enterGroupId + ", trendingWordsFrom=" + this.trendingWordsFrom + ", poiId=" + this.poiId + ", isAnchor=" + this.isAnchor + ", anchorId=" + this.anchorId + ", authorId=" + this.authorId + ", ruleId=" + this.ruleId + ", authorName=" + this.authorName + ", showContent=" + this.showContent + ", showContentGid=" + this.showContentGid + ", displayHint=" + this.displayHint + ", searchHint=" + this.searchHint + ", searchHintIcon=" + this.searchHintIcon + ", hintIconText=" + this.hintIconText + ", hintIconTagType=" + this.hintIconTagType + ", hintIconRecommendReason=" + this.hintIconRecommendReason + ", searchHintWordId=" + this.searchHintWordId + ", searchHintWordLogId=" + this.searchHintWordLogId + ", shouldShowScanView=" + this.shouldShowScanView + ", shouldShowSug=" + this.shouldShowSug + ", shouldDismissSearchResultPageWhenBack=" + this.shouldDismissSearchResultPageWhenBack + ", shouldHideSearchTitleBar=" + this.shouldHideSearchTitleBar + ", pageTitle=" + this.pageTitle + ", onlyShowTargetTable=" + this.onlyShowTargetTable + ", forceUseOldSearchResultPage=" + this.forceUseOldSearchResultPage + ", shouldHideTabList=" + this.shouldHideTabList + ", videoPhWord=" + this.videoPhWord + ", videoPhWordInfo=" + this.videoPhWordInfo + ", hotListKeyword=" + this.hotListKeyword + ", hotListParam=" + this.hotListParam + ", feedPlayDuration=" + this.feedPlayDuration + ", feedPlayDurationForTotal=" + this.feedPlayDurationForTotal + ", commentSearchId=" + this.commentSearchId + ", searchStyle=" + this.searchStyle + ", passThroughMarketingInfo=" + this.passThroughMarketingInfo + ", intermediatePageParams=" + this.intermediatePageParams + ", skipHistoryWordStoreEnterMethod=" + this.skipHistoryWordStoreEnterMethod + ", showKeyboard=" + this.showKeyboard + ", targetTabName=" + this.targetTabName + ", commentText=" + this.commentText + ", isEntity=" + this.isEntity + ", widgetType=" + this.widgetType + ", widgetId=" + this.widgetId + ", addWidgetType=" + this.addWidgetType + ", addWidgetFromTokenType=" + this.addWidgetFromTokenType + ", widgetFromTokenType=" + this.widgetFromTokenType + ", widgetToolType=" + this.widgetToolType + ", widgetInstallType=" + this.widgetInstallType + ", wordsContent=" + this.wordsContent + ", widgetSearchExtra=" + this.widgetSearchExtra + ", tabStatus=" + this.tabStatus + ", initialTabStatus=" + this.initialTabStatus + ", closeTransition=" + this.closeTransition + ", closeLastActFadeAnim=" + this.closeLastActFadeAnim + ", entranceChannelLogData=" + this.entranceChannelLogData + ", sendPullSearchSuccess=" + this.sendPullSearchSuccess + ", extra=" + this.extra + ", showLoadingWhenLoadPlugin=" + this.showLoadingWhenLoadPlugin + ", isChallengeHashtag=" + this.isChallengeHashtag + ", ecomSceneId=" + this.ecomSceneId + ", homepageMallSearchStyle=" + this.homepageMallSearchStyle + ", homepageMallSearchButton=" + this.homepageMallSearchButton + ", ecommercePassThroughParams=" + this.ecommercePassThroughParams + ", apiParam=" + this.apiParam + ", searchJson=" + this.searchJson + ", searchConfig=" + this.searchConfig + ", entranceTab=" + this.entranceTab + ", ecomMarketAddress=" + this.ecomMarketAddress + ", shouldKeepOneCommodityTab=" + this.shouldKeepOneCommodityTab + ", shouldShieldSommodityToolbarFunction=" + this.shouldShieldSommodityToolbarFunction + ", searchChannel=" + this.searchChannel + ", pendantParams=" + this.pendantParams + ", searchCount=" + this.searchCount + ", lastScene=" + this.lastScene + ", commentPanelIsOpened=" + this.commentPanelIsOpened + ", fromGid=" + this.fromGid + ", fromGroupId=" + this.fromGroupId + ", groupResultId=" + this.groupResultId + ", wordSource=" + this.wordSource + ", reason=" + this.reason + ", pictureUrl=" + this.pictureUrl + ", pageName=" + this.pageName + ", nationalTaskParams=" + this.nationalTaskParams + ", mobParamsExtra=" + this.mobParamsExtra + ", generalSearchMultiColumnCount=" + this.generalSearchMultiColumnCount + ", videoInfoExtra=" + this.videoInfoExtra + ", sugExtra=" + this.sugExtra + ", pageType=" + this.pageType + ", floatScreen=" + this.floatScreen + ", shouldSetBackgroundWhenPartShow=" + this.shouldSetBackgroundWhenPartShow + ", isLife7Page=" + this.isLife7Page + ", showLifeFloatingBar=" + this.showLifeFloatingBar + ", customStyle=" + this.customStyle + ", keyword=" + this.keyword + ", isHalfScreenPhotoSearch=" + this.isHalfScreenPhotoSearch + ", spuId=" + this.spuId + ", awemeLifeChannel=" + this.awemeLifeChannel + ", richSugPoiId=" + this.richSugPoiId + ", challengeHashtagId=" + this.challengeHashtagId + ", awemeId=" + this.awemeId + ", clientEngineExtra=" + this.clientEngineExtra + ", clientServerExtra=" + this.clientServerExtra + ", experienceExtra=" + this.experienceExtra + ", sourceBtmToken=" + this.sourceBtmToken + ", preEnterMethod=" + this.preEnterMethod + ", gsTouchPrefetch=" + this.gsTouchPrefetch + ", intermediatePrefetch=" + this.intermediatePrefetch + ", coinTouchPrefetch=" + this.coinTouchPrefetch + ", hotTouchPrefetch=" + this.hotTouchPrefetch + ", liveStatusTouchPrefetch=" + this.liveStatusTouchPrefetch + ", penetrateParams=" + this.penetrateParams + ", wordsPosition=" + this.wordsPosition + ", isFirstOpenContainerPage=" + this.isFirstOpenContainerPage + ", isHalfScreen=" + this.isHalfScreen + ", lifeHomepageFreshType=" + this.lifeHomepageFreshType + ", saleChannel=" + this.saleChannel + ", isMoreCompilation=" + this.isMoreCompilation + ", lifeHistoryKey=" + this.lifeHistoryKey + ", isLifeActivity=" + this.isLifeActivity + ", clientServerParams=" + this.clientServerParams + ", lifeLogConfig=" + this.lifeLogConfig + ", lifePageConfigKey=" + this.lifePageConfigKey + ", defaultLifeTab=" + this.defaultLifeTab + ", clickTime=" + this.clickTime + ", routerTime=" + this.routerTime + ", searchFrom=" + this.searchFrom + ", enterMethod=" + this.enterMethod + ", transitionAnimationType=" + this.transitionAnimationType + ", danmuIsShow=" + this.danmuIsShow + ", fixedTabMap=" + this.fixedTabMap + ", productType=" + this.productType + ", seriesInfo=" + this.seriesInfo + ", pageUiConfig=" + this.pageUiConfig + ", passThroughParams=" + this.passThroughParams + ", coldBack2Feed=" + this.coldBack2Feed + ", openVosPanel=" + this.openVosPanel + ", searchEventParamsExtra=" + this.searchEventParamsExtra + ", searchHybridInfoString=" + this.searchHybridInfoString + ", aiVoiceString=" + this.aiVoiceString + ", hubbleNewFrameworkParamString=" + this.hubbleNewFrameworkParamString + ", lifeLogicExtra=" + this.lifeLogicExtra + ", lifeMallDiscounts=" + this.lifeMallDiscounts + ')';
    }

    public final String getAddWidgetFromTokenType() {
        return this.addWidgetFromTokenType;
    }

    public final String getAddWidgetType() {
        return this.addWidgetType;
    }

    public final String getAiVoiceString() {
        return this.aiVoiceString;
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getApiParam() {
        return this.apiParam;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getAwemeLifeChannel() {
        return this.awemeLifeChannel;
    }

    public final String getChallengeHashtagId() {
        return this.challengeHashtagId;
    }

    public final long getClickTime() {
        return this.clickTime;
    }

    public final String getClientEngineExtra() {
        return this.clientEngineExtra;
    }

    public final String getClientServerExtra() {
        return this.clientServerExtra;
    }

    public final String getClientServerParams() {
        return this.clientServerParams;
    }

    public final boolean getCloseLastActFadeAnim() {
        return this.closeLastActFadeAnim;
    }

    public final int getCloseTransition() {
        return this.closeTransition;
    }

    public final boolean getCoinTouchPrefetch() {
        return this.coinTouchPrefetch;
    }

    public final boolean getColdBack2Feed() {
        return this.coldBack2Feed;
    }

    public final String getCommentPanelIsOpened() {
        return this.commentPanelIsOpened;
    }

    public final String getCommentSearchId() {
        return this.commentSearchId;
    }

    public final String getCommentText() {
        return this.commentText;
    }

    public final String getCustomStyle() {
        return this.customStyle;
    }

    public final Integer getDanmuIsShow() {
        return this.danmuIsShow;
    }

    public final Boolean getDefaultLifeTab() {
        return this.defaultLifeTab;
    }

    public final String getDisplayHint() {
        return this.displayHint;
    }

    public final String getDyTabAdjust() {
        return this.dyTabAdjust;
    }

    public final String getEcomMarketAddress() {
        return this.ecomMarketAddress;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final String getEcommercePassThroughParams() {
        return this.ecommercePassThroughParams;
    }

    public final String getEnterBarFrom() {
        return this.enterBarFrom;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getEnterGroupId() {
        return this.enterGroupId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterSearchFrom() {
        return this.enterSearchFrom;
    }

    public final ChannelLogData getEntranceChannelLogData() {
        return this.entranceChannelLogData;
    }

    public final String getEntranceTab() {
        return this.entranceTab;
    }

    public final AfterFeedExtra getExperienceExtra() {
        return this.experienceExtra;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final long getFeedPlayDuration() {
        return this.feedPlayDuration;
    }

    public final long getFeedPlayDurationForTotal() {
        return this.feedPlayDurationForTotal;
    }

    public final String getFixedTabMap() {
        return this.fixedTabMap;
    }

    public final float getFloatScreen() {
        return this.floatScreen;
    }

    public final boolean getForceUseOldSearchResultPage() {
        return this.forceUseOldSearchResultPage;
    }

    public final String getFromGid() {
        return this.fromGid;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final Integer getGeneralSearchMultiColumnCount() {
        return this.generalSearchMultiColumnCount;
    }

    public final String getGidRequest() {
        return this.gidRequest;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupResultId() {
        return this.groupResultId;
    }

    public final boolean getGsTouchPrefetch() {
        return this.gsTouchPrefetch;
    }

    public final String getHintIconRecommendReason() {
        return this.hintIconRecommendReason;
    }

    public final String getHintIconTagType() {
        return this.hintIconTagType;
    }

    public final String getHintIconText() {
        return this.hintIconText;
    }

    public final Integer getHomepageMallSearchButton() {
        return this.homepageMallSearchButton;
    }

    public final String getHomepageMallSearchStyle() {
        return this.homepageMallSearchStyle;
    }

    public final String getHotListKeyword() {
        return this.hotListKeyword;
    }

    public final String getHotListParam() {
        return this.hotListParam;
    }

    public final boolean getHotTouchPrefetch() {
        return this.hotTouchPrefetch;
    }

    public final String getHubbleNewFrameworkParamString() {
        return this.hubbleNewFrameworkParamString;
    }

    public final int getInitialTabStatus() {
        return this.initialTabStatus;
    }

    public final String getIntermediatePageParams() {
        return this.intermediatePageParams;
    }

    public final boolean getIntermediatePrefetch() {
        return this.intermediatePrefetch;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getLastScene() {
        return this.lastScene;
    }

    public final String getLifeHistoryKey() {
        return this.lifeHistoryKey;
    }

    public final String getLifeHomepageFreshType() {
        return this.lifeHomepageFreshType;
    }

    public final String getLifeLogConfig() {
        return this.lifeLogConfig;
    }

    public final Map<String, String> getLifeLogicExtra() {
        return this.lifeLogicExtra;
    }

    public final String getLifeMallDiscounts() {
        return this.lifeMallDiscounts;
    }

    public final String getLifePageConfigKey() {
        return this.lifePageConfigKey;
    }

    public final boolean getLiveStatusTouchPrefetch() {
        return this.liveStatusTouchPrefetch;
    }

    public final String getMobParamsExtra() {
        return this.mobParamsExtra;
    }

    public final Map<String, String> getNationalTaskParams() {
        return this.nationalTaskParams;
    }

    public final boolean getOnlyShowTargetTable() {
        return this.onlyShowTargetTable;
    }

    public final boolean getOpenVosPanel() {
        return this.openVosPanel;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final String getPageUiConfig() {
        return this.pageUiConfig;
    }

    public final String getPassThroughMarketingInfo() {
        return this.passThroughMarketingInfo;
    }

    public final String getPassThroughParams() {
        return this.passThroughParams;
    }

    public final Map<String, String> getPendantParams() {
        return this.pendantParams;
    }

    public final SerializableJson getPenetrateParams() {
        return this.penetrateParams;
    }

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPreEnterMethod() {
        return this.preEnterMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Integer getProductType() {
        return this.productType;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getRichSugPoiId() {
        return this.richSugPoiId;
    }

    public final long getRouterTime() {
        return this.routerTime;
    }

    public final String getRuleId() {
        return this.ruleId;
    }

    public final String getSaleChannel() {
        return this.saleChannel;
    }

    public final Map<String, SearchBarAnimViewInfo> getSearchBarTransAnimInfoBundle() {
        return this.searchBarTransAnimInfoBundle;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final SearchConfig getSearchConfig() {
        return this.searchConfig;
    }

    public final int getSearchCount() {
        return this.searchCount;
    }

    public final SearchEventParamsExtra getSearchEventParamsExtra() {
        return this.searchEventParamsExtra;
    }

    public final String getSearchFrom() {
        return this.searchFrom;
    }

    public final String getSearchHint() {
        return this.searchHint;
    }

    public final String getSearchHintIcon() {
        return this.searchHintIcon;
    }

    public final String getSearchHintWordId() {
        return this.searchHintWordId;
    }

    public final String getSearchHintWordLogId() {
        return this.searchHintWordLogId;
    }

    public final String getSearchHybridInfoString() {
        return this.searchHybridInfoString;
    }

    public final String getSearchJson() {
        return this.searchJson;
    }

    public final String getSearchStyle() {
        return this.searchStyle;
    }

    public final boolean getSendPullSearchSuccess() {
        return this.sendPullSearchSuccess;
    }

    public final String getSeriesInfo() {
        return this.seriesInfo;
    }

    public final boolean getShouldDismissSearchResultPageWhenBack() {
        return this.shouldDismissSearchResultPageWhenBack;
    }

    public final boolean getShouldHideSearchTitleBar() {
        return this.shouldHideSearchTitleBar;
    }

    public final boolean getShouldHideTabList() {
        return this.shouldHideTabList;
    }

    public final Integer getShouldKeepOneCommodityTab() {
        return this.shouldKeepOneCommodityTab;
    }

    public final int getShouldSetBackgroundWhenPartShow() {
        return this.shouldSetBackgroundWhenPartShow;
    }

    public final Integer getShouldShieldSommodityToolbarFunction() {
        return this.shouldShieldSommodityToolbarFunction;
    }

    public final boolean getShouldShowScanView() {
        return this.shouldShowScanView;
    }

    public final boolean getShouldShowSug() {
        return this.shouldShowSug;
    }

    public final String getShowContent() {
        return this.showContent;
    }

    public final String getShowContentGid() {
        return this.showContentGid;
    }

    public final int getShowKeyboard() {
        return this.showKeyboard;
    }

    public final int getShowLifeFloatingBar() {
        return this.showLifeFloatingBar;
    }

    public final int getShowLoadingWhenLoadPlugin() {
        return this.showLoadingWhenLoadPlugin;
    }

    public final String getSkipHistoryWordStoreEnterMethod() {
        return this.skipHistoryWordStoreEnterMethod;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public final SugExtra getSugExtra() {
        return this.sugExtra;
    }

    public final String getSugHint() {
        return this.sugHint;
    }

    public final int getTabStatus() {
        return this.tabStatus;
    }

    public final String getTargetTabName() {
        return this.targetTabName;
    }

    public final int getTransitionAnimationType() {
        return this.transitionAnimationType;
    }

    public final String getTrendingWordsFrom() {
        return this.trendingWordsFrom;
    }

    public final String getVideoInfoExtra() {
        return this.videoInfoExtra;
    }

    public final String getVideoPhWord() {
        return this.videoPhWord;
    }

    public final String getVideoPhWordInfo() {
        return this.videoPhWordInfo;
    }

    public final String getWidgetFromTokenType() {
        return this.widgetFromTokenType;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final String getWidgetInstallType() {
        return this.widgetInstallType;
    }

    public final String getWidgetSearchExtra() {
        return this.widgetSearchExtra;
    }

    public final String getWidgetToolType() {
        return this.widgetToolType;
    }

    public final String getWidgetType() {
        return this.widgetType;
    }

    public final String getWordSource() {
        return this.wordSource;
    }

    public final String getWordsContent() {
        return this.wordsContent;
    }

    public final int getWordsPosition() {
        return this.wordsPosition;
    }

    public final String isAnchor() {
        return this.isAnchor;
    }

    public final boolean isChallengeHashtag() {
        return this.isChallengeHashtag;
    }

    public final int isEntity() {
        return this.isEntity;
    }

    public final boolean isFirstOpenContainerPage() {
        return this.isFirstOpenContainerPage;
    }

    public final boolean isHalfScreen() {
        return this.isHalfScreen;
    }

    public final boolean isHalfScreenPhotoSearch() {
        return this.isHalfScreenPhotoSearch;
    }

    public final int isLife7Page() {
        return this.isLife7Page;
    }

    public final Boolean isLifeActivity() {
        return this.isLifeActivity;
    }

    public final String isMoreCompilation() {
        return this.isMoreCompilation;
    }

    public SearchEnterParam(String str, String str2, String enterBarFrom, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z, boolean z2, boolean z3, boolean z4, String str24, boolean z5, boolean z6, boolean z7, String str25, String str26, String str27, String str28, long j, long j2, String str29, String str30, String str31, String intermediatePageParams, String str32, int i, String targetTabName, String str33, int i2, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, int i3, int i4, int i5, boolean z8, ChannelLogData entranceChannelLogData, boolean z9, String str43, int i6, boolean z10, String str44, String str45, Integer num, String str46, String str47, String str48, SearchConfig searchConfig, String str49, String str50, Integer num2, Integer num3, String str51, Map<String, String> map, int i7, String str52, String str53, String str54, String str55, String str56, String str57, String str58, String str59, String str60, Map<String, String> map2, String str61, Integer num4, String str62, SugExtra sugExtra, int i8, float f, int i9, int i10, int i11, String str63, String str64, boolean z11, String str65, String str66, String str67, String str68, String str69, String str70, String str71, AfterFeedExtra afterFeedExtra, String str72, String str73, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, SerializableJson serializableJson, int i12, boolean z17, boolean z18, String str74, String str75, String str76, String str77, Boolean bool, String str78, String str79, String str80, Boolean bool2, long j3, long j4, String str81, String str82, int i13, Integer num5, String str83, Integer num6, String str84, String str85, String str86, boolean z19, boolean z20, SearchEventParamsExtra searchEventParamsExtra, String str87, String str88, String str89, Map<String, String> map3, String str90) {
        Intrinsics.checkNotNullParameter(enterBarFrom, "enterBarFrom");
        Intrinsics.checkNotNullParameter(intermediatePageParams, "intermediatePageParams");
        Intrinsics.checkNotNullParameter(targetTabName, "targetTabName");
        Intrinsics.checkNotNullParameter(entranceChannelLogData, "entranceChannelLogData");
        this.sugHint = str;
        this.enterSearchFrom = str2;
        this.enterBarFrom = enterBarFrom;
        this.enterFromSecond = str3;
        this.previousPage = str4;
        this.groupId = str5;
        this.enterGroupId = str6;
        this.trendingWordsFrom = str7;
        this.poiId = str8;
        this.isAnchor = str9;
        this.anchorId = str10;
        this.authorId = str11;
        this.ruleId = str12;
        this.authorName = str13;
        this.showContent = str14;
        this.showContentGid = str15;
        this.displayHint = str16;
        this.searchHint = str17;
        this.searchHintIcon = str18;
        this.hintIconText = str19;
        this.hintIconTagType = str20;
        this.hintIconRecommendReason = str21;
        this.searchHintWordId = str22;
        this.searchHintWordLogId = str23;
        this.shouldShowScanView = z;
        this.shouldShowSug = z2;
        this.shouldDismissSearchResultPageWhenBack = z3;
        this.shouldHideSearchTitleBar = z4;
        this.pageTitle = str24;
        this.onlyShowTargetTable = z5;
        this.forceUseOldSearchResultPage = z6;
        this.shouldHideTabList = z7;
        this.videoPhWord = str25;
        this.videoPhWordInfo = str26;
        this.hotListKeyword = str27;
        this.hotListParam = str28;
        this.feedPlayDuration = j;
        this.feedPlayDurationForTotal = j2;
        this.commentSearchId = str29;
        this.searchStyle = str30;
        this.passThroughMarketingInfo = str31;
        this.intermediatePageParams = intermediatePageParams;
        this.skipHistoryWordStoreEnterMethod = str32;
        this.showKeyboard = i;
        this.targetTabName = targetTabName;
        this.commentText = str33;
        this.isEntity = i2;
        this.widgetType = str34;
        this.widgetId = str35;
        this.addWidgetType = str36;
        this.addWidgetFromTokenType = str37;
        this.widgetFromTokenType = str38;
        this.widgetToolType = str39;
        this.widgetInstallType = str40;
        this.wordsContent = str41;
        this.widgetSearchExtra = str42;
        this.tabStatus = i3;
        this.initialTabStatus = i4;
        this.closeTransition = i5;
        this.closeLastActFadeAnim = z8;
        this.entranceChannelLogData = entranceChannelLogData;
        this.sendPullSearchSuccess = z9;
        this.extra = str43;
        this.showLoadingWhenLoadPlugin = i6;
        this.isChallengeHashtag = z10;
        this.ecomSceneId = str44;
        this.homepageMallSearchStyle = str45;
        this.homepageMallSearchButton = num;
        this.ecommercePassThroughParams = str46;
        this.apiParam = str47;
        this.searchJson = str48;
        this.searchConfig = searchConfig;
        this.entranceTab = str49;
        this.ecomMarketAddress = str50;
        this.shouldKeepOneCommodityTab = num2;
        this.shouldShieldSommodityToolbarFunction = num3;
        this.searchChannel = str51;
        this.pendantParams = map;
        this.searchCount = i7;
        this.lastScene = str52;
        this.commentPanelIsOpened = str53;
        this.fromGid = str54;
        this.fromGroupId = str55;
        this.groupResultId = str56;
        this.wordSource = str57;
        this.reason = str58;
        this.pictureUrl = str59;
        this.pageName = str60;
        this.nationalTaskParams = map2;
        this.mobParamsExtra = str61;
        this.generalSearchMultiColumnCount = num4;
        this.videoInfoExtra = str62;
        this.sugExtra = sugExtra;
        this.pageType = i8;
        this.floatScreen = f;
        this.shouldSetBackgroundWhenPartShow = i9;
        this.isLife7Page = i10;
        this.showLifeFloatingBar = i11;
        this.customStyle = str63;
        this.keyword = str64;
        this.isHalfScreenPhotoSearch = z11;
        this.spuId = str65;
        this.awemeLifeChannel = str66;
        this.richSugPoiId = str67;
        this.challengeHashtagId = str68;
        this.awemeId = str69;
        this.clientEngineExtra = str70;
        this.clientServerExtra = str71;
        this.experienceExtra = afterFeedExtra;
        this.sourceBtmToken = str72;
        this.preEnterMethod = str73;
        this.gsTouchPrefetch = z12;
        this.intermediatePrefetch = z13;
        this.coinTouchPrefetch = z14;
        this.hotTouchPrefetch = z15;
        this.liveStatusTouchPrefetch = z16;
        this.penetrateParams = serializableJson;
        this.wordsPosition = i12;
        this.isFirstOpenContainerPage = z17;
        this.isHalfScreen = z18;
        this.lifeHomepageFreshType = str74;
        this.saleChannel = str75;
        this.isMoreCompilation = str76;
        this.lifeHistoryKey = str77;
        this.isLifeActivity = bool;
        this.clientServerParams = str78;
        this.lifeLogConfig = str79;
        this.lifePageConfigKey = str80;
        this.defaultLifeTab = bool2;
        this.clickTime = j3;
        this.routerTime = j4;
        this.searchFrom = str81;
        this.enterMethod = str82;
        this.transitionAnimationType = i13;
        this.danmuIsShow = num5;
        this.fixedTabMap = str83;
        this.productType = num6;
        this.seriesInfo = str84;
        this.pageUiConfig = str85;
        this.passThroughParams = str86;
        this.coldBack2Feed = z19;
        this.openVosPanel = z20;
        this.searchEventParamsExtra = searchEventParamsExtra;
        this.searchHybridInfoString = str87;
        this.aiVoiceString = str88;
        this.hubbleNewFrameworkParamString = str89;
        this.lifeLogicExtra = map3;
        this.lifeMallDiscounts = str90;
        this.gidRequest = str5;
    }

    public static final class Companion implements Serializable {
        @JvmStatic
        public final C1179030gg6 newBuilder() {
            return new C1179030gg6();
        }
    }

    public final String consumeGid() {
        String str = this.gidRequest;
        this.gidRequest = null;
        return str;
    }

    public final String consumeIsAnchor() {
        String str = this.isAnchor;
        this.isAnchor = null;
        return str;
    }

    public final boolean isPassiveSearch() {
        boolean z;
        String str = this.keyword;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean autoShowKeyboard() {
        if (!Intrinsics.areEqual(this.enterSearchFrom, "feed_hot_word") && this.showKeyboard == 1) {
            return true;
        }
        return false;
    }

    public final SearchTypeCache getSearchTypeCache() {
        SearchTypeCache searchTypeCache = this.a;
        if (searchTypeCache == null) {
            synchronized (this) {
                searchTypeCache = this.a;
                if (searchTypeCache == null) {
                    searchTypeCache = new SearchTypeCache();
                    this.a = searchTypeCache;
                }
            }
        }
        return searchTypeCache;
    }

    public final HubbleQueryVoiceInfo getAiVoiceInfo() {
        HubbleQueryVoiceInfo hubbleQueryVoiceInfo;
        if (this.e == null) {
            try {
                hubbleQueryVoiceInfo = (HubbleQueryVoiceInfo) GsonUtil.getGson().fromJson(this.aiVoiceString, HubbleQueryVoiceInfo.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea91", "getAiVoiceInfo", "java/lang/Exception", ProfileManager.VERSION);
                hubbleQueryVoiceInfo = null;
            }
            this.e = hubbleQueryVoiceInfo;
        }
        return this.e;
    }

    public final HubbleNewFrameworkSessionHistoryParam getHubbleNewFrameworkSessionHistoryParam() {
        HubbleNewFrameworkSessionHistoryParam hubbleNewFrameworkSessionHistoryParam = null;
        if (!C867790XuI.LIZ()) {
            return null;
        }
        if (this.d == null && this.hubbleNewFrameworkParamString != null) {
            try {
                hubbleNewFrameworkSessionHistoryParam = (HubbleNewFrameworkSessionHistoryParam) GsonUtil.getGson().fromJson(this.hubbleNewFrameworkParamString, HubbleNewFrameworkSessionHistoryParam.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea91", "getHubbleNewFrameworkSessionHistoryParam", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.d = hubbleNewFrameworkSessionHistoryParam;
        }
        return this.d;
    }

    public final String getLifeParams() throws JSONException {
        String string = null;
        try {
            Object obj = new JSONObject(this.lifeLogConfig).get("life_params");
            if (obj == null) {
                return null;
            }
            string = obj.toString();
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea91", "glifp", "java/lang/Exception", ProfileManager.VERSION);
            return string;
        }
    }

    public final String getResultEnterFrom() throws JSONException {
        String string = null;
        try {
            Object obj = new JSONObject(this.lifeLogConfig).get("result_enter_from");
            if (obj == null) {
                return null;
            }
            string = obj.toString();
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea91", "gresenf", "java/lang/Exception", ProfileManager.VERSION);
            return string;
        }
    }

    public final SearchHybridInfo getSearchHybridInfo() {
        SearchHybridInfo searchHybridInfo;
        if (this.c == null) {
            try {
                searchHybridInfo = (SearchHybridInfo) GsonUtil.getGson().fromJson(this.searchHybridInfoString, SearchHybridInfo.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea91", "getSearchHybridInfo", "java/lang/Exception", ProfileManager.VERSION);
                searchHybridInfo = null;
            }
            this.c = searchHybridInfo;
        }
        return this.c;
    }

    public final JSONObject getSeriesInfoJSON() {
        JSONObject jSONObject;
        if (this.b == null) {
            if (this.seriesInfo != null) {
                try {
                    jSONObject = new JSONObject(this.seriesInfo);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mo.sea91", "gser2ijson", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
            this.b = jSONObject;
        }
        return this.b;
    }

    public final boolean isPersonalSearch() {
        if (Intrinsics.areEqual(this.searchStyle, "user_profile")) {
            if (Intrinsics.areEqual(this.enterSearchFrom, "others_homepage") || Intrinsics.areEqual(this.enterSearchFrom, "personal_homepage") || Intrinsics.areEqual(this.enterSearchFrom, "douyinsearch_homepage_my_tab")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public SearchEnterParam() {
        this(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
    }

    public final void setAnchor(String str) {
        this.isAnchor = str;
    }

    public final void setCloseTransition(int i) {
        this.closeTransition = i;
    }

    public final void setCoinTouchPrefetch(boolean z) {
        this.coinTouchPrefetch = z;
    }

    public final void setDyTabAdjust(String str) {
        this.dyTabAdjust = str;
    }

    public final void setEnterFromSecond(String str) {
        this.enterFromSecond = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setFeedPlayDuration(long j) {
        this.feedPlayDuration = j;
    }

    public final void setFirstOpenContainerPage(boolean z) {
        this.isFirstOpenContainerPage = z;
    }

    public final void setGidRequest(String str) {
        this.gidRequest = str;
    }

    public final void setGsTouchPrefetch(boolean z) {
        this.gsTouchPrefetch = z;
    }

    public final void setHotTouchPrefetch(boolean z) {
        this.hotTouchPrefetch = z;
    }

    public final void setIntermediatePrefetch(boolean z) {
        this.intermediatePrefetch = z;
    }

    public final void setLiveStatusTouchPrefetch(boolean z) {
        this.liveStatusTouchPrefetch = z;
    }

    public final void setRichSugPoiId(String str) {
        this.richSugPoiId = str;
    }

    public final void setSearchBarTransAnimInfoBundle(Map<String, SearchBarAnimViewInfo> map) {
        this.searchBarTransAnimInfoBundle = map;
    }

    public final void setSearchConfig(SearchConfig searchConfig) {
        this.searchConfig = searchConfig;
    }

    public final void setSearchCount(int i) {
        this.searchCount = i;
    }

    public final void setSearchEventParamsExtra(SearchEventParamsExtra searchEventParamsExtra) {
        this.searchEventParamsExtra = searchEventParamsExtra;
    }

    public final void setSearchJson(String str) {
        this.searchJson = str;
    }

    public final void setTargetTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetTabName = str;
    }

    public final void parseSearchBarTransAnimInfo(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.utils.SearchBarAnimViewInfo");
            linkedHashMap.put(str, obj);
        }
        this.searchBarTransAnimInfoBundle = linkedHashMap;
    }
}
