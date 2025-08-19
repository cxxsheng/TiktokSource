package com.ss.android.ugc.aweme.search.common.bean;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.SugExtra;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchParam implements Serializable {
    public final String authorId;
    public final String authorName;
    public final String awemeId;
    public String baseKeyword;
    public final String clientEngineExtra;
    public final String commonSearchInfo;
    public final String displayHint;
    public final String ecomMarketAddress;
    public final String ecomSceneId;
    public final boolean enablePullToFullPage;
    public final String enterFrom;
    public final String enterFromMethod;
    public String enterFromSecond;
    public final String enterGroupId;
    public String enterMethod;
    public final String entranceTab;
    public String extra;
    public Map<String, ? extends Object> extraRequestParams;
    public final long feedPlayDuration;
    public float floatScreen;
    public final String fromGroupId;
    public String gdLabel;
    public final String groupId;
    public final int hideKeyboard;
    public final int hideSug;
    public String hintIconRecommendReason;
    public String hintIconTagType;
    public String hintIconText;
    public boolean isFilterNeedHideTab;
    public boolean isFromAlienCard;
    public boolean isHideTabs;
    public Boolean isHitABPageAnimationCrowd;
    public final int isSearchButton;
    public String keyword;
    public List<String> keywordList;
    public final String lastScene;
    public String mallExtra;
    public final String middlePageParams;
    public String mobParamsExtra;
    public final boolean needBack2Origin;
    public String needSendCloseExtra;
    public boolean needSendCloseMessage;
    public final String nonFullConfig;
    public String originAiProductInfo;
    public final int pageType;
    public final String passThroughMarketingInfo;
    public String passThroughParams;
    public final Map<String, String> pendantParams;
    public final String previousPage;
    public String promotionExtra;
    public final String roomId;
    public final String searchChannel;
    public SearchConfig searchConfig;
    public SearchEnterParam searchEnterParam;
    public final String searchEntranceStyle;
    public String searchFrom;
    public final String searchHint;
    public String searchHintIcon;
    public String searchHintWordId;
    public String searchHintWordLogId;
    public SearchResultParam searchResultParam;
    public final String searchSource;
    public final String searchStyle;
    public final String secAuthorId;
    public final int shouldHideToolbarFunction;
    public Integer shouldKeepOneCommodityTab;
    public String showContent;
    public String showContentGid;
    public final int showKeyboard;
    public boolean showSugPage;
    public final String sourceBtmToken;
    public final String sugExtra;
    public final String sugHint;
    public String targetTabName;
    public String transEventExtra;
    public final int transitionAnimationType;
    public final String trendingWordsFrom;
    public final String videoInfoExtra;
    public final String videoPhWord;
    public final String videoPhWordInfo;
    public final String wordReason;

    public final ECSearchParam copy(int i, boolean z, String str, String enterFrom, String str2, String str3, String searchFrom, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, Map<String, String> map, String str22, int i2, String str23, String str24, String str25, Boolean bool, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i3, String searchStyle, String middlePageParams, String str36, String str37, String str38, String str39, int i4, int i5, String str40, String str41, boolean z2, int i6, String str42, String str43, float f, boolean z3, String str44, String str45, Integer num, String str46, String str47, String str48, SearchConfig searchConfig, List<String> list, String str49, int i7, String str50, String str51, long j, boolean z4, String str52, String str53, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchFrom, "searchFrom");
        Intrinsics.checkNotNullParameter(searchStyle, "searchStyle");
        Intrinsics.checkNotNullParameter(middlePageParams, "middlePageParams");
        return new ECSearchParam(i, z, str, enterFrom, str2, str3, searchFrom, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, map, str22, i2, str23, str24, str25, bool, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, i3, searchStyle, middlePageParams, str36, str37, str38, str39, i4, i5, str40, str41, z2, i6, str42, str43, f, z3, str44, str45, num, str46, str47, str48, searchConfig, list, str49, i7, str50, str51, j, z4, str52, str53, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECSearchParam)) {
            return false;
        }
        ECSearchParam eCSearchParam = (ECSearchParam) obj;
        return this.pageType == eCSearchParam.pageType && this.enablePullToFullPage == eCSearchParam.enablePullToFullPage && Intrinsics.areEqual(this.keyword, eCSearchParam.keyword) && Intrinsics.areEqual(this.enterFrom, eCSearchParam.enterFrom) && Intrinsics.areEqual(this.enterFromSecond, eCSearchParam.enterFromSecond) && Intrinsics.areEqual(this.enterFromMethod, eCSearchParam.enterFromMethod) && Intrinsics.areEqual(this.searchFrom, eCSearchParam.searchFrom) && Intrinsics.areEqual(this.groupId, eCSearchParam.groupId) && Intrinsics.areEqual(this.showContent, eCSearchParam.showContent) && Intrinsics.areEqual(this.showContentGid, eCSearchParam.showContentGid) && Intrinsics.areEqual(this.displayHint, eCSearchParam.displayHint) && Intrinsics.areEqual(this.searchHint, eCSearchParam.searchHint) && Intrinsics.areEqual(this.searchHintWordId, eCSearchParam.searchHintWordId) && Intrinsics.areEqual(this.searchHintWordLogId, eCSearchParam.searchHintWordLogId) && Intrinsics.areEqual(this.searchHintIcon, eCSearchParam.searchHintIcon) && Intrinsics.areEqual(this.hintIconText, eCSearchParam.hintIconText) && Intrinsics.areEqual(this.hintIconTagType, eCSearchParam.hintIconTagType) && Intrinsics.areEqual(this.hintIconRecommendReason, eCSearchParam.hintIconRecommendReason) && Intrinsics.areEqual(this.trendingWordsFrom, eCSearchParam.trendingWordsFrom) && Intrinsics.areEqual(this.wordReason, eCSearchParam.wordReason) && Intrinsics.areEqual(this.mobParamsExtra, eCSearchParam.mobParamsExtra) && Intrinsics.areEqual(this.passThroughParams, eCSearchParam.passThroughParams) && Intrinsics.areEqual(this.entranceTab, eCSearchParam.entranceTab) && Intrinsics.areEqual(this.ecomMarketAddress, eCSearchParam.ecomMarketAddress) && Intrinsics.areEqual(this.lastScene, eCSearchParam.lastScene) && Intrinsics.areEqual(this.pendantParams, eCSearchParam.pendantParams) && Intrinsics.areEqual(this.enterGroupId, eCSearchParam.enterGroupId) && this.hideKeyboard == eCSearchParam.hideKeyboard && Intrinsics.areEqual(this.extra, eCSearchParam.extra) && Intrinsics.areEqual(this.searchChannel, eCSearchParam.searchChannel) && Intrinsics.areEqual(this.enterMethod, eCSearchParam.enterMethod) && Intrinsics.areEqual(this.isHitABPageAnimationCrowd, eCSearchParam.isHitABPageAnimationCrowd) && Intrinsics.areEqual(this.clientEngineExtra, eCSearchParam.clientEngineExtra) && Intrinsics.areEqual(this.passThroughMarketingInfo, eCSearchParam.passThroughMarketingInfo) && Intrinsics.areEqual(this.commonSearchInfo, eCSearchParam.commonSearchInfo) && Intrinsics.areEqual(this.roomId, eCSearchParam.roomId) && Intrinsics.areEqual(this.authorId, eCSearchParam.authorId) && Intrinsics.areEqual(this.authorName, eCSearchParam.authorName) && Intrinsics.areEqual(this.searchSource, eCSearchParam.searchSource) && Intrinsics.areEqual(this.secAuthorId, eCSearchParam.secAuthorId) && Intrinsics.areEqual(this.ecomSceneId, eCSearchParam.ecomSceneId) && Intrinsics.areEqual(this.searchEntranceStyle, eCSearchParam.searchEntranceStyle) && this.isSearchButton == eCSearchParam.isSearchButton && Intrinsics.areEqual(this.searchStyle, eCSearchParam.searchStyle) && Intrinsics.areEqual(this.middlePageParams, eCSearchParam.middlePageParams) && Intrinsics.areEqual(this.videoPhWord, eCSearchParam.videoPhWord) && Intrinsics.areEqual(this.videoPhWordInfo, eCSearchParam.videoPhWordInfo) && Intrinsics.areEqual(this.videoInfoExtra, eCSearchParam.videoInfoExtra) && Intrinsics.areEqual(this.previousPage, eCSearchParam.previousPage) && this.shouldHideToolbarFunction == eCSearchParam.shouldHideToolbarFunction && this.hideSug == eCSearchParam.hideSug && Intrinsics.areEqual(this.sugHint, eCSearchParam.sugHint) && Intrinsics.areEqual(this.sugExtra, eCSearchParam.sugExtra) && this.needBack2Origin == eCSearchParam.needBack2Origin && this.showKeyboard == eCSearchParam.showKeyboard && Intrinsics.areEqual(this.sourceBtmToken, eCSearchParam.sourceBtmToken) && Intrinsics.areEqual(this.nonFullConfig, eCSearchParam.nonFullConfig) && Float.compare(this.floatScreen, eCSearchParam.floatScreen) == 0 && this.needSendCloseMessage == eCSearchParam.needSendCloseMessage && Intrinsics.areEqual(this.transEventExtra, eCSearchParam.transEventExtra) && Intrinsics.areEqual(this.targetTabName, eCSearchParam.targetTabName) && Intrinsics.areEqual(this.shouldKeepOneCommodityTab, eCSearchParam.shouldKeepOneCommodityTab) && Intrinsics.areEqual(this.needSendCloseExtra, eCSearchParam.needSendCloseExtra) && Intrinsics.areEqual(this.mallExtra, eCSearchParam.mallExtra) && Intrinsics.areEqual(this.gdLabel, eCSearchParam.gdLabel) && Intrinsics.areEqual(this.searchConfig, eCSearchParam.searchConfig) && Intrinsics.areEqual(this.keywordList, eCSearchParam.keywordList) && Intrinsics.areEqual(this.baseKeyword, eCSearchParam.baseKeyword) && this.transitionAnimationType == eCSearchParam.transitionAnimationType && Intrinsics.areEqual(this.fromGroupId, eCSearchParam.fromGroupId) && Intrinsics.areEqual(this.awemeId, eCSearchParam.awemeId) && this.feedPlayDuration == eCSearchParam.feedPlayDuration && this.showSugPage == eCSearchParam.showSugPage && Intrinsics.areEqual(this.promotionExtra, eCSearchParam.promotionExtra) && Intrinsics.areEqual(this.originAiProductInfo, eCSearchParam.originAiProductInfo) && Intrinsics.areEqual(this.extraRequestParams, eCSearchParam.extraRequestParams);
    }

    public int hashCode() {
        int i = ((this.pageType * 31) + (this.enablePullToFullPage ? 1231 : 1237)) * 31;
        String str = this.keyword;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.enterFrom.hashCode()) * 31;
        String str2 = this.enterFromSecond;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFromMethod;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.searchFrom.hashCode()) * 31;
        String str4 = this.groupId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.showContent;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.showContentGid;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.displayHint;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.searchHint;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.searchHintWordId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.searchHintWordLogId;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.searchHintIcon;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.hintIconText;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.hintIconTagType;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.hintIconRecommendReason;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.trendingWordsFrom;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.wordReason;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.mobParamsExtra;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.passThroughParams;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.entranceTab;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.ecomMarketAddress;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.lastScene;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Map<String, String> map = this.pendantParams;
        int iHashCode22 = (iHashCode21 + (map == null ? 0 : map.hashCode())) * 31;
        String str22 = this.enterGroupId;
        int iHashCode23 = (((iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31) + this.hideKeyboard) * 31;
        String str23 = this.extra;
        int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.searchChannel;
        int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.enterMethod;
        int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
        Boolean bool = this.isHitABPageAnimationCrowd;
        int iHashCode27 = (iHashCode26 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str26 = this.clientEngineExtra;
        int iHashCode28 = (iHashCode27 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.passThroughMarketingInfo;
        int iHashCode29 = (iHashCode28 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.commonSearchInfo;
        int iHashCode30 = (iHashCode29 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.roomId;
        int iHashCode31 = (iHashCode30 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.authorId;
        int iHashCode32 = (iHashCode31 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.authorName;
        int iHashCode33 = (iHashCode32 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.searchSource;
        int iHashCode34 = (iHashCode33 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.secAuthorId;
        int iHashCode35 = (iHashCode34 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.ecomSceneId;
        int iHashCode36 = (iHashCode35 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.searchEntranceStyle;
        int iHashCode37 = (((((((iHashCode36 + (str35 == null ? 0 : str35.hashCode())) * 31) + this.isSearchButton) * 31) + this.searchStyle.hashCode()) * 31) + this.middlePageParams.hashCode()) * 31;
        String str36 = this.videoPhWord;
        int iHashCode38 = (iHashCode37 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.videoPhWordInfo;
        int iHashCode39 = (iHashCode38 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.videoInfoExtra;
        int iHashCode40 = (iHashCode39 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.previousPage;
        int iHashCode41 = (((((iHashCode40 + (str39 == null ? 0 : str39.hashCode())) * 31) + this.shouldHideToolbarFunction) * 31) + this.hideSug) * 31;
        String str40 = this.sugHint;
        int iHashCode42 = (iHashCode41 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.sugExtra;
        int iHashCode43 = (((((iHashCode42 + (str41 == null ? 0 : str41.hashCode())) * 31) + (this.needBack2Origin ? 1231 : 1237)) * 31) + this.showKeyboard) * 31;
        String str42 = this.sourceBtmToken;
        int iHashCode44 = (iHashCode43 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.nonFullConfig;
        int iHashCode45 = (((((iHashCode44 + (str43 == null ? 0 : str43.hashCode())) * 31) + Float.floatToIntBits(this.floatScreen)) * 31) + (this.needSendCloseMessage ? 1231 : 1237)) * 31;
        String str44 = this.transEventExtra;
        int iHashCode46 = (iHashCode45 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.targetTabName;
        int iHashCode47 = (iHashCode46 + (str45 == null ? 0 : str45.hashCode())) * 31;
        Integer num = this.shouldKeepOneCommodityTab;
        int iHashCode48 = (iHashCode47 + (num == null ? 0 : num.hashCode())) * 31;
        String str46 = this.needSendCloseExtra;
        int iHashCode49 = (iHashCode48 + (str46 == null ? 0 : str46.hashCode())) * 31;
        String str47 = this.mallExtra;
        int iHashCode50 = (iHashCode49 + (str47 == null ? 0 : str47.hashCode())) * 31;
        String str48 = this.gdLabel;
        int iHashCode51 = (iHashCode50 + (str48 == null ? 0 : str48.hashCode())) * 31;
        SearchConfig searchConfig = this.searchConfig;
        int iHashCode52 = (iHashCode51 + (searchConfig == null ? 0 : searchConfig.hashCode())) * 31;
        List<String> list = this.keywordList;
        int iHashCode53 = (iHashCode52 + (list == null ? 0 : list.hashCode())) * 31;
        String str49 = this.baseKeyword;
        int iHashCode54 = (((iHashCode53 + (str49 == null ? 0 : str49.hashCode())) * 31) + this.transitionAnimationType) * 31;
        String str50 = this.fromGroupId;
        int iHashCode55 = (iHashCode54 + (str50 == null ? 0 : str50.hashCode())) * 31;
        String str51 = this.awemeId;
        int iHashCode56 = str51 == null ? 0 : str51.hashCode();
        long j = this.feedPlayDuration;
        int i2 = (((((iHashCode55 + iHashCode56) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.showSugPage ? 1231 : 1237)) * 31;
        String str52 = this.promotionExtra;
        int iHashCode57 = (i2 + (str52 == null ? 0 : str52.hashCode())) * 31;
        String str53 = this.originAiProductInfo;
        int iHashCode58 = (iHashCode57 + (str53 == null ? 0 : str53.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.extraRequestParams;
        return iHashCode58 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "ECSearchParam(pageType=" + this.pageType + ", enablePullToFullPage=" + this.enablePullToFullPage + ", keyword=" + this.keyword + ", enterFrom=" + this.enterFrom + ", enterFromSecond=" + this.enterFromSecond + ", enterFromMethod=" + this.enterFromMethod + ", searchFrom=" + this.searchFrom + ", groupId=" + this.groupId + ", showContent=" + this.showContent + ", showContentGid=" + this.showContentGid + ", displayHint=" + this.displayHint + ", searchHint=" + this.searchHint + ", searchHintWordId=" + this.searchHintWordId + ", searchHintWordLogId=" + this.searchHintWordLogId + ", searchHintIcon=" + this.searchHintIcon + ", hintIconText=" + this.hintIconText + ", hintIconTagType=" + this.hintIconTagType + ", hintIconRecommendReason=" + this.hintIconRecommendReason + ", trendingWordsFrom=" + this.trendingWordsFrom + ", wordReason=" + this.wordReason + ", mobParamsExtra=" + this.mobParamsExtra + ", passThroughParams=" + this.passThroughParams + ", entranceTab=" + this.entranceTab + ", ecomMarketAddress=" + this.ecomMarketAddress + ", lastScene=" + this.lastScene + ", pendantParams=" + this.pendantParams + ", enterGroupId=" + this.enterGroupId + ", hideKeyboard=" + this.hideKeyboard + ", extra=" + this.extra + ", searchChannel=" + this.searchChannel + ", enterMethod=" + this.enterMethod + ", isHitABPageAnimationCrowd=" + this.isHitABPageAnimationCrowd + ", clientEngineExtra=" + this.clientEngineExtra + ", passThroughMarketingInfo=" + this.passThroughMarketingInfo + ", commonSearchInfo=" + this.commonSearchInfo + ", roomId=" + this.roomId + ", authorId=" + this.authorId + ", authorName=" + this.authorName + ", searchSource=" + this.searchSource + ", secAuthorId=" + this.secAuthorId + ", ecomSceneId=" + this.ecomSceneId + ", searchEntranceStyle=" + this.searchEntranceStyle + ", isSearchButton=" + this.isSearchButton + ", searchStyle=" + this.searchStyle + ", middlePageParams=" + this.middlePageParams + ", videoPhWord=" + this.videoPhWord + ", videoPhWordInfo=" + this.videoPhWordInfo + ", videoInfoExtra=" + this.videoInfoExtra + ", previousPage=" + this.previousPage + ", shouldHideToolbarFunction=" + this.shouldHideToolbarFunction + ", hideSug=" + this.hideSug + ", sugHint=" + this.sugHint + ", sugExtra=" + this.sugExtra + ", needBack2Origin=" + this.needBack2Origin + ", showKeyboard=" + this.showKeyboard + ", sourceBtmToken=" + this.sourceBtmToken + ", nonFullConfig=" + this.nonFullConfig + ", floatScreen=" + this.floatScreen + ", needSendCloseMessage=" + this.needSendCloseMessage + ", transEventExtra=" + this.transEventExtra + ", targetTabName=" + this.targetTabName + ", shouldKeepOneCommodityTab=" + this.shouldKeepOneCommodityTab + ", needSendCloseExtra=" + this.needSendCloseExtra + ", mallExtra=" + this.mallExtra + ", gdLabel=" + this.gdLabel + ", searchConfig=" + this.searchConfig + ", keywordList=" + this.keywordList + ", baseKeyword=" + this.baseKeyword + ", transitionAnimationType=" + this.transitionAnimationType + ", fromGroupId=" + this.fromGroupId + ", awemeId=" + this.awemeId + ", feedPlayDuration=" + this.feedPlayDuration + ", showSugPage=" + this.showSugPage + ", promotionExtra=" + this.promotionExtra + ", originAiProductInfo=" + this.originAiProductInfo + ", extraRequestParams=" + this.extraRequestParams + ')';
    }

    public static final class Builder {
        public String authorId;
        public String awemeId;
        public String baseKeyword;
        public String clientEngineExtra;
        public String commonSearchInfo;
        public String displayHint;
        public String ecomMarketAddress;
        public String ecomSceneId;
        public boolean enablePullToFullPage;
        public String enterFromMethod;
        public String enterFromSecond;
        public String enterGroupId;
        public String enterMethod;
        public String entranceTab;
        public String extra;
        public Map<String, ? extends Object> extraRequestParams;
        public long feedPlayDuration;
        public String fromGid;
        public String fromGroupId;
        public String gdLabel;
        public String groupId;
        public String groupResultId;
        public int hideKeyboard;
        public int hideSug;
        public String hintIconRecommendReason;
        public String hintIconTagType;
        public String hintIconText;
        public boolean isHitABPageAnimationCrowd;
        public int isSearchButton;
        public String keyword;
        public String lastScene;
        public String mallExtra;
        public String mobParamsExtra;
        public boolean needBack2Origin;
        public String needSendCloseExtra;
        public boolean needSendCloseMessage;
        public String nonFullConfig;
        public String originAiProductInfo;
        public String pageName;
        public String passThroughMarketingInfo;
        public String passThroughParams;
        public Map<String, String> pendantParams;
        public String pictureUrl;
        public String previousPage;
        public String promotionExtra;
        public String reason;
        public String roomId;
        public String searchChannel;
        public SearchConfig searchConfig;
        public String searchEntranceStyle;
        public String searchHint;
        public String searchHintIcon;
        public String searchHintWordId;
        public String searchHintWordLogId;
        public String searchSource;
        public String secAuthorId;
        public int shouldHideToolbarFunction;
        public Integer shouldKeepOneCommodityTab;
        public String showContent;
        public String showContentGid;
        public boolean showSugPage;
        public String sourceBtmToken;
        public String sugExtra;
        public String sugHint;
        public String transEventExtra;
        public int transitionAnimationType;
        public String trendingWordsFrom;
        public String videoInfoExtra;
        public String videoPhWord;
        public String videoPhWordInfo;
        public String wordReason;
        public String wordSource;
        public int pageType = 1;
        public String enterFrom = "";
        public String searchFrom = "";
        public String authorName = "";
        public String searchStyle = "commodity_center";
        public String middlePageParams = "";
        public String targetTabName = "goods";
        public List<String> keywordList = new ArrayList();
        public int showKeyboard = 1;
        public float floatScreen = 0.73f;

        public final String getAuthorId() {
            return this.authorId;
        }

        public final String getAuthorName() {
            return this.authorName;
        }

        public final String getAwemeId() {
            return this.awemeId;
        }

        public final String getBaseKeyword() {
            return this.baseKeyword;
        }

        public final String getClientEngineExtra() {
            return this.clientEngineExtra;
        }

        public final String getCommonSearchInfo() {
            return this.commonSearchInfo;
        }

        public final String getDisplayHint() {
            return this.displayHint;
        }

        public final String getEcomMarketAddress() {
            return this.ecomMarketAddress;
        }

        public final String getEcomSceneId() {
            return this.ecomSceneId;
        }

        public final boolean getEnablePullToFullPage() {
            return this.enablePullToFullPage;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterFromMethod() {
            return this.enterFromMethod;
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

        public final String getEntranceTab() {
            return this.entranceTab;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final Map<String, Object> getExtraRequestParams() {
            return this.extraRequestParams;
        }

        public final long getFeedPlayDuration() {
            return this.feedPlayDuration;
        }

        public final float getFloatScreen() {
            return this.floatScreen;
        }

        public final String getFromGid() {
            return this.fromGid;
        }

        public final String getFromGroupId() {
            return this.fromGroupId;
        }

        public final String getGdLabel() {
            return this.gdLabel;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getGroupResultId() {
            return this.groupResultId;
        }

        public final int getHideKeyboard() {
            return this.hideKeyboard;
        }

        public final int getHideSug() {
            return this.hideSug;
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

        public final String getKeyword() {
            return this.keyword;
        }

        public final List<String> getKeywordList() {
            return this.keywordList;
        }

        public final String getLastScene() {
            return this.lastScene;
        }

        public final String getMallExtra() {
            return this.mallExtra;
        }

        public final String getMiddlePageParams() {
            return this.middlePageParams;
        }

        public final String getMobParamsExtra() {
            return this.mobParamsExtra;
        }

        public final boolean getNeedBack2Origin() {
            return this.needBack2Origin;
        }

        public final String getNeedSendCloseExtra() {
            return this.needSendCloseExtra;
        }

        public final boolean getNeedSendCloseMessage() {
            return this.needSendCloseMessage;
        }

        public final String getNonFullConfig() {
            return this.nonFullConfig;
        }

        public final String getOriginAiProductInfo() {
            return this.originAiProductInfo;
        }

        public final String getPageName() {
            return this.pageName;
        }

        public final int getPageType() {
            return this.pageType;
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

        public final String getPictureUrl() {
            return this.pictureUrl;
        }

        public final String getPreviousPage() {
            return this.previousPage;
        }

        public final String getPromotionExtra() {
            return this.promotionExtra;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getRoomId() {
            return this.roomId;
        }

        public final String getSearchChannel() {
            return this.searchChannel;
        }

        public final SearchConfig getSearchConfig() {
            return this.searchConfig;
        }

        public final String getSearchEntranceStyle() {
            return this.searchEntranceStyle;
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

        public final String getSearchSource() {
            return this.searchSource;
        }

        public final String getSearchStyle() {
            return this.searchStyle;
        }

        public final String getSecAuthorId() {
            return this.secAuthorId;
        }

        public final int getShouldHideToolbarFunction() {
            return this.shouldHideToolbarFunction;
        }

        public final Integer getShouldKeepOneCommodityTab() {
            return this.shouldKeepOneCommodityTab;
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

        public final boolean getShowSugPage() {
            return this.showSugPage;
        }

        public final String getSourceBtmToken() {
            return this.sourceBtmToken;
        }

        public final String getSugExtra() {
            return this.sugExtra;
        }

        public final String getSugHint() {
            return this.sugHint;
        }

        public final String getTargetTabName() {
            return this.targetTabName;
        }

        public final String getTransEventExtra() {
            return this.transEventExtra;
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

        public final String getWordReason() {
            return this.wordReason;
        }

        public final String getWordSource() {
            return this.wordSource;
        }

        public final boolean isHitABPageAnimationCrowd() {
            return this.isHitABPageAnimationCrowd;
        }

        public final int isSearchButton() {
            return this.isSearchButton;
        }

        public final ECSearchParam build() {
            int i = this.pageType;
            boolean z = this.enablePullToFullPage;
            String str = this.keyword;
            String str2 = this.enterFrom;
            String str3 = this.enterFromSecond;
            String str4 = this.enterFromMethod;
            String str5 = this.searchFrom;
            String str6 = this.groupId;
            String str7 = this.showContent;
            String str8 = this.showContentGid;
            String str9 = this.displayHint;
            String str10 = this.searchHint;
            String str11 = this.searchHintWordId;
            String str12 = this.searchHintWordLogId;
            String str13 = this.searchHintIcon;
            String str14 = this.hintIconText;
            String str15 = this.hintIconTagType;
            String str16 = this.hintIconRecommendReason;
            String str17 = this.trendingWordsFrom;
            String str18 = this.wordReason;
            String str19 = this.mobParamsExtra;
            String str20 = this.lastScene;
            String str21 = this.passThroughParams;
            String str22 = this.entranceTab;
            String str23 = this.ecomMarketAddress;
            Map<String, String> map = this.pendantParams;
            String str24 = this.enterGroupId;
            int i2 = this.hideKeyboard;
            String str25 = this.extra;
            String str26 = this.searchChannel;
            String str27 = this.enterMethod;
            String str28 = this.clientEngineExtra;
            String str29 = this.passThroughMarketingInfo;
            String str30 = this.commonSearchInfo;
            String str31 = this.roomId;
            String str32 = this.authorId;
            String str33 = this.authorName;
            String str34 = this.searchSource;
            String str35 = this.secAuthorId;
            String str36 = this.ecomSceneId;
            String str37 = this.searchEntranceStyle;
            int i3 = this.isSearchButton;
            String str38 = this.searchStyle;
            String str39 = this.middlePageParams;
            String str40 = this.videoPhWord;
            String str41 = this.videoPhWordInfo;
            String str42 = this.videoInfoExtra;
            String str43 = this.previousPage;
            int i4 = this.shouldHideToolbarFunction;
            int i5 = this.hideSug;
            String str44 = this.sugHint;
            String str45 = this.sugExtra;
            boolean z2 = this.needBack2Origin;
            int i6 = this.showKeyboard;
            String str46 = this.nonFullConfig;
            float f = this.floatScreen;
            boolean z3 = this.needSendCloseMessage;
            String str47 = this.transEventExtra;
            String str48 = this.targetTabName;
            Integer num = this.shouldKeepOneCommodityTab;
            List<String> list = this.keywordList;
            String str49 = this.baseKeyword;
            String str50 = this.needSendCloseExtra;
            String str51 = this.mallExtra;
            String str52 = this.gdLabel;
            SearchConfig searchConfig = this.searchConfig;
            int i7 = this.transitionAnimationType;
            boolean z4 = this.showSugPage;
            String str53 = this.fromGroupId;
            String str54 = this.awemeId;
            long j = this.feedPlayDuration;
            boolean z5 = this.isHitABPageAnimationCrowd;
            ECSearchParam eCSearchParam = new ECSearchParam(i, z, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str21, str22, str23, str20, map, str24, i2, str25, str26, str27, Boolean.valueOf(z5), str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, i3, str38, str39, str40, str41, str42, str43, i4, i5, str44, str45, z2, i6, null, str46, f, z3, str47, str48, num, str50, str51, str52, searchConfig, list, str49, i7, str53, str54, j, z4, this.promotionExtra, this.originAiProductInfo, this.extraRequestParams);
            convertParams(eCSearchParam);
            return eCSearchParam;
        }

        public final void setAuthorId(String str) {
            this.authorId = str;
        }

        public final void setAuthorName(String str) {
            this.authorName = str;
        }

        public final void setAwemeId(String str) {
            this.awemeId = str;
        }

        public final void setBaseKeyword(String str) {
            this.baseKeyword = str;
        }

        public final void setClientEngineExtra(String str) {
            this.clientEngineExtra = str;
        }

        public final void setCommonSearchInfo(String str) {
            this.commonSearchInfo = str;
        }

        public final void setDisplayHint(String str) {
            this.displayHint = str;
        }

        public final void setEcomMarketAddress(String str) {
            this.ecomMarketAddress = str;
        }

        public final void setEcomSceneId(String str) {
            this.ecomSceneId = str;
        }

        public final void setEnablePullToFullPage(boolean z) {
            this.enablePullToFullPage = z;
        }

        public final void setEnterFromMethod(String str) {
            this.enterFromMethod = str;
        }

        public final void setEnterFromSecond(String str) {
            this.enterFromSecond = str;
        }

        public final void setEnterGroupId(String str) {
            this.enterGroupId = str;
        }

        public final void setEnterMethod(String str) {
            this.enterMethod = str;
        }

        public final void setEntranceTab(String str) {
            this.entranceTab = str;
        }

        public final void setExtra(String str) {
            this.extra = str;
        }

        public final void setExtraRequestParams(Map<String, ? extends Object> map) {
            this.extraRequestParams = map;
        }

        public final void setFeedPlayDuration(long j) {
            this.feedPlayDuration = j;
        }

        public final void setFloatScreen(float f) {
            this.floatScreen = f;
        }

        public final void setFromGid(String str) {
            this.fromGid = str;
        }

        public final void setFromGroupId(String str) {
            this.fromGroupId = str;
        }

        public final void setGdLabel(String str) {
            this.gdLabel = str;
        }

        public final void setGroupId(String str) {
            this.groupId = str;
        }

        public final void setGroupResultId(String str) {
            this.groupResultId = str;
        }

        public final void setHideKeyboard(int i) {
            this.hideKeyboard = i;
        }

        public final void setHideSug(int i) {
            this.hideSug = i;
        }

        public final void setHintIconRecommendReason(String str) {
            this.hintIconRecommendReason = str;
        }

        public final void setHintIconTagType(String str) {
            this.hintIconTagType = str;
        }

        public final void setHintIconText(String str) {
            this.hintIconText = str;
        }

        public final void setHitABPageAnimationCrowd(boolean z) {
            this.isHitABPageAnimationCrowd = z;
        }

        public final void setKeyword(String str) {
            this.keyword = str;
        }

        public final void setLastScene(String str) {
            this.lastScene = str;
        }

        public final void setMallExtra(String str) {
            this.mallExtra = str;
        }

        public final void setMobParamsExtra(String str) {
            this.mobParamsExtra = str;
        }

        public final void setNeedBack2Origin(boolean z) {
            this.needBack2Origin = z;
        }

        public final void setNeedSendCloseExtra(String str) {
            this.needSendCloseExtra = str;
        }

        public final void setNeedSendCloseMessage(boolean z) {
            this.needSendCloseMessage = z;
        }

        public final void setNonFullConfig(String str) {
            this.nonFullConfig = str;
        }

        public final void setOriginAiProductInfo(String str) {
            this.originAiProductInfo = str;
        }

        public final void setPageName(String str) {
            this.pageName = str;
        }

        public final void setPageType(int i) {
            this.pageType = i;
        }

        public final void setPassThroughMarketingInfo(String str) {
            this.passThroughMarketingInfo = str;
        }

        public final void setPassThroughParams(String str) {
            this.passThroughParams = str;
        }

        public final void setPendantParams(Map<String, String> map) {
            this.pendantParams = map;
        }

        public final void setPictureUrl(String str) {
            this.pictureUrl = str;
        }

        public final void setPreviousPage(String str) {
            this.previousPage = str;
        }

        public final void setPromotionExtra(String str) {
            this.promotionExtra = str;
        }

        public final void setReason(String str) {
            this.reason = str;
        }

        public final void setRoomId(String str) {
            this.roomId = str;
        }

        public final void setSearchButton(int i) {
            this.isSearchButton = i;
        }

        public final void setSearchChannel(String str) {
            this.searchChannel = str;
        }

        public final void setSearchConfig(SearchConfig searchConfig) {
            this.searchConfig = searchConfig;
        }

        public final void setSearchEntranceStyle(String str) {
            this.searchEntranceStyle = str;
        }

        public final void setSearchHint(String str) {
            this.searchHint = str;
        }

        public final void setSearchHintIcon(String str) {
            this.searchHintIcon = str;
        }

        public final void setSearchHintWordId(String str) {
            this.searchHintWordId = str;
        }

        public final void setSearchHintWordLogId(String str) {
            this.searchHintWordLogId = str;
        }

        public final void setSearchSource(String str) {
            this.searchSource = str;
        }

        public final void setSecAuthorId(String str) {
            this.secAuthorId = str;
        }

        public final void setShouldHideToolbarFunction(int i) {
            this.shouldHideToolbarFunction = i;
        }

        public final void setShouldKeepOneCommodityTab(Integer num) {
            this.shouldKeepOneCommodityTab = num;
        }

        public final void setShowContent(String str) {
            this.showContent = str;
        }

        public final void setShowContentGid(String str) {
            this.showContentGid = str;
        }

        public final void setShowKeyboard(int i) {
            this.showKeyboard = i;
        }

        public final void setShowSugPage(boolean z) {
            this.showSugPage = z;
        }

        public final void setSourceBtmToken(String str) {
            this.sourceBtmToken = str;
        }

        public final void setSugExtra(String str) {
            this.sugExtra = str;
        }

        public final void setSugHint(String str) {
            this.sugHint = str;
        }

        public final void setTransEventExtra(String str) {
            this.transEventExtra = str;
        }

        public final void setTransitionAnimationType(int i) {
            this.transitionAnimationType = i;
        }

        public final void setTrendingWordsFrom(String str) {
            this.trendingWordsFrom = str;
        }

        public final void setVideoInfoExtra(String str) {
            this.videoInfoExtra = str;
        }

        public final void setVideoPhWord(String str) {
            this.videoPhWord = str;
        }

        public final void setVideoPhWordInfo(String str) {
            this.videoPhWordInfo = str;
        }

        public final void setWordReason(String str) {
            this.wordReason = str;
        }

        public final void setWordSource(String str) {
            this.wordSource = str;
        }

        public final void setEnterFrom(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterFrom = str;
        }

        public final void setKeywordList(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.keywordList = list;
        }

        public final void setMiddlePageParams(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.middlePageParams = str;
        }

        public final void setSearchFrom(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.searchFrom = str;
        }

        public final void setSearchStyle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.searchStyle = str;
        }

        public final void setTargetTabName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.targetTabName = str;
        }

        public final void convertParams(ECSearchParam searchParams) {
            boolean z;
            Intrinsics.checkNotNullParameter(searchParams, "searchParams");
            String enterFrom = searchParams.getEnterFrom();
            String enterFromSecond = searchParams.getEnterFromSecond();
            String previousPage = searchParams.getPreviousPage();
            String groupId = searchParams.getGroupId();
            String authorId = searchParams.getAuthorId();
            String authorName = searchParams.getAuthorName();
            String showContent = searchParams.getShowContent();
            String showContentGid = searchParams.getShowContentGid();
            String displayHint = searchParams.getDisplayHint();
            String searchHint = searchParams.getSearchHint();
            String searchHintWordId = searchParams.getSearchHintWordId();
            String searchHintWordLogId = searchParams.getSearchHintWordLogId();
            String searchHintIcon = searchParams.getSearchHintIcon();
            String hintIconText = searchParams.getHintIconText();
            String hintIconTagType = searchParams.getHintIconTagType();
            String hintIconRecommendReason = searchParams.getHintIconRecommendReason();
            String trendingWordsFrom = searchParams.getTrendingWordsFrom();
            String mobParamsExtra = searchParams.getMobParamsExtra();
            String lastScene = searchParams.getLastScene();
            String passThroughParams = searchParams.getPassThroughParams();
            String entranceTab = searchParams.getEntranceTab();
            String ecomMarketAddress = searchParams.getEcomMarketAddress();
            Map<String, String> pendantParams = searchParams.getPendantParams();
            String enterGroupId = searchParams.getEnterGroupId();
            String videoPhWord = searchParams.getVideoPhWord();
            String videoPhWordInfo = searchParams.getVideoPhWordInfo();
            String searchStyle = searchParams.getSearchStyle();
            String middlePageParams = searchParams.getMiddlePageParams();
            String extra = searchParams.getExtra();
            String ecomSceneId = searchParams.getEcomSceneId();
            String searchEntranceStyle = searchParams.getSearchEntranceStyle();
            int iIsSearchButton = searchParams.isSearchButton();
            String searchChannel = searchParams.getSearchChannel();
            String videoInfoExtra = searchParams.getVideoInfoExtra();
            String fromGroupId = searchParams.getFromGroupId();
            String awemeId = searchParams.getAwemeId();
            long feedPlayDuration = searchParams.getFeedPlayDuration();
            if (searchParams.getHideSug() == 0) {
                z = true;
            } else {
                z = false;
            }
            String sugHint = searchParams.getSugHint();
            String sugExtra = searchParams.getSugExtra();
            SugExtra sugExtra2 = null;
            if (sugExtra != null) {
                try {
                    sugExtra2 = (SugExtra) GsonUtil.fromJson(sugExtra, SugExtra.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.be.ecs35", "con1p", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            String passThroughMarketingInfo = searchParams.getPassThroughMarketingInfo();
            boolean needBack2Origin = searchParams.getNeedBack2Origin();
            int showKeyboard = searchParams.getShowKeyboard();
            String keyword = searchParams.getKeyword();
            String targetTabName = searchParams.getTargetTabName();
            if (targetTabName == null) {
                targetTabName = this.targetTabName;
            }
            Integer shouldKeepOneCommodityTab = searchParams.getShouldKeepOneCommodityTab();
            String sourceBtmToken = this.sourceBtmToken;
            if (sourceBtmToken == null) {
                sourceBtmToken = searchParams.getSourceBtmToken();
            }
            SearchConfig searchConfig = searchParams.getSearchConfig();
            String searchFrom = searchParams.getSearchFrom();
            String enterMethod = searchParams.getEnterMethod();
            String str = targetTabName;
            searchParams.setSearchEnterParam(new SearchEnterParam(sugHint, enterFrom, "", enterFromSecond, previousPage, groupId, enterGroupId, trendingWordsFrom, null, null, null, authorId, null, authorName, showContent, showContentGid, displayHint, searchHint, searchHintIcon, hintIconText, hintIconTagType, hintIconRecommendReason, searchHintWordId, searchHintWordLogId, true, z, needBack2Origin, false, null, false, false, false, videoPhWord, videoPhWordInfo, null, null, feedPlayDuration, 0L, null, searchStyle, passThroughMarketingInfo, middlePageParams, null, showKeyboard, str, null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, extra, -1, false, ecomSceneId, searchEntranceStyle, Integer.valueOf(iIsSearchButton), passThroughParams, "", "", searchConfig, entranceTab, ecomMarketAddress, shouldKeepOneCommodityTab, null, searchChannel, pendantParams, 0, lastScene, "", null, fromGroupId, null, null, null, null, null, null, mobParamsExtra, null, videoInfoExtra, sugExtra2, 1, 0.7f, 0, 0, 0, null, keyword, false, null, null, null, null, awemeId, null, null, null, sourceBtmToken, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, searchFrom, enterMethod, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null));
            SearchResultParam searchResultParam = new SearchResultParam();
            searchResultParam.setSearchEnterParam(searchParams.getSearchEnterParam());
            searchResultParam.setKeyword(searchParams.getKeyword());
            searchResultParam.setSearchFrom(searchParams.getSearchFrom());
            searchResultParam.setWordReason(searchParams.getWordReason());
            searchResultParam.setEnterMethod(searchParams.getEnterMethod());
            searchResultParam.setClientEngineExtra(searchParams.getClientEngineExtra());
            searchResultParam.setSaleStyle(searchParams.getHintIconTagType());
            searchResultParam.setSaleType(searchParams.getHintIconRecommendReason());
            searchResultParam.setTransEventExtra(searchParams.getTransEventExtra());
            searchResultParam.setKeywordList(searchParams.getKeywordList());
            searchResultParam.setBaseKeyword(searchParams.getBaseKeyword());
            try {
                String hintIconText2 = searchParams.getHintIconText();
                String str2 = "";
                if (hintIconText2 == null) {
                    hintIconText2 = "";
                }
                String strOptString = new JSONObject(hintIconText2).optString(MiPushMessage.KEY_CONTENT);
                if (strOptString != null) {
                    str2 = strOptString;
                }
                searchResultParam.setSaleTextContent(str2);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.be.ecs35", "con1p", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            searchParams.setSearchResultParam(searchResultParam);
        }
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

    public final String getBaseKeyword() {
        return this.baseKeyword;
    }

    public final String getClientEngineExtra() {
        return this.clientEngineExtra;
    }

    public final String getCommonSearchInfo() {
        return this.commonSearchInfo;
    }

    public final String getDisplayHint() {
        return this.displayHint;
    }

    public final String getEcomMarketAddress() {
        return this.ecomMarketAddress;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final boolean getEnablePullToFullPage() {
        return this.enablePullToFullPage;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMethod() {
        return this.enterFromMethod;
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

    public final String getEntranceTab() {
        return this.entranceTab;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Map<String, Object> getExtraRequestParams() {
        return this.extraRequestParams;
    }

    public final long getFeedPlayDuration() {
        return this.feedPlayDuration;
    }

    public final float getFloatScreen() {
        return this.floatScreen;
    }

    public final String getFromGroupId() {
        return this.fromGroupId;
    }

    public final String getGdLabel() {
        return this.gdLabel;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final int getHideKeyboard() {
        return this.hideKeyboard;
    }

    public final int getHideSug() {
        return this.hideSug;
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

    public final String getKeyword() {
        return this.keyword;
    }

    public final List<String> getKeywordList() {
        return this.keywordList;
    }

    public final String getLastScene() {
        return this.lastScene;
    }

    public final String getMallExtra() {
        return this.mallExtra;
    }

    public final String getMiddlePageParams() {
        return this.middlePageParams;
    }

    public final String getMobParamsExtra() {
        return this.mobParamsExtra;
    }

    public final boolean getNeedBack2Origin() {
        return this.needBack2Origin;
    }

    public final String getNeedSendCloseExtra() {
        return this.needSendCloseExtra;
    }

    public final boolean getNeedSendCloseMessage() {
        return this.needSendCloseMessage;
    }

    public final String getNonFullConfig() {
        return this.nonFullConfig;
    }

    public final String getOriginAiProductInfo() {
        return this.originAiProductInfo;
    }

    public final int getPageType() {
        return this.pageType;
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

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getPromotionExtra() {
        return this.promotionExtra;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final SearchConfig getSearchConfig() {
        return this.searchConfig;
    }

    public final SearchEnterParam getSearchEnterParam() {
        return this.searchEnterParam;
    }

    public final String getSearchEntranceStyle() {
        return this.searchEntranceStyle;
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

    public final SearchResultParam getSearchResultParam() {
        return this.searchResultParam;
    }

    public final String getSearchSource() {
        return this.searchSource;
    }

    public final String getSearchStyle() {
        return this.searchStyle;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final int getShouldHideToolbarFunction() {
        return this.shouldHideToolbarFunction;
    }

    public final Integer getShouldKeepOneCommodityTab() {
        return this.shouldKeepOneCommodityTab;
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

    public final boolean getShowSugPage() {
        return this.showSugPage;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSugExtra() {
        return this.sugExtra;
    }

    public final String getSugHint() {
        return this.sugHint;
    }

    public final String getTargetTabName() {
        return this.targetTabName;
    }

    public final String getTransEventExtra() {
        return this.transEventExtra;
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

    public final String getWordReason() {
        return this.wordReason;
    }

    public final boolean isFilterNeedHideTab() {
        return this.isFilterNeedHideTab;
    }

    public final boolean isFromAlienCard() {
        return this.isFromAlienCard;
    }

    public final boolean isHideTabs() {
        return this.isHideTabs;
    }

    public final Boolean isHitABPageAnimationCrowd() {
        return this.isHitABPageAnimationCrowd;
    }

    public final int isSearchButton() {
        return this.isSearchButton;
    }

    public ECSearchParam(int i, boolean z, String str, String enterFrom, String str2, String str3, String searchFrom, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, Map<String, String> map, String str22, int i2, String str23, String str24, String str25, Boolean bool, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i3, String searchStyle, String middlePageParams, String str36, String str37, String str38, String str39, int i4, int i5, String str40, String str41, boolean z2, int i6, String str42, String str43, float f, boolean z3, String str44, String str45, Integer num, String str46, String str47, String str48, SearchConfig searchConfig, List<String> list, String str49, int i7, String str50, String str51, long j, boolean z4, String str52, String str53, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchFrom, "searchFrom");
        Intrinsics.checkNotNullParameter(searchStyle, "searchStyle");
        Intrinsics.checkNotNullParameter(middlePageParams, "middlePageParams");
        this.pageType = i;
        this.enablePullToFullPage = z;
        this.keyword = str;
        this.enterFrom = enterFrom;
        this.enterFromSecond = str2;
        this.enterFromMethod = str3;
        this.searchFrom = searchFrom;
        this.groupId = str4;
        this.showContent = str5;
        this.showContentGid = str6;
        this.displayHint = str7;
        this.searchHint = str8;
        this.searchHintWordId = str9;
        this.searchHintWordLogId = str10;
        this.searchHintIcon = str11;
        this.hintIconText = str12;
        this.hintIconTagType = str13;
        this.hintIconRecommendReason = str14;
        this.trendingWordsFrom = str15;
        this.wordReason = str16;
        this.mobParamsExtra = str17;
        this.passThroughParams = str18;
        this.entranceTab = str19;
        this.ecomMarketAddress = str20;
        this.lastScene = str21;
        this.pendantParams = map;
        this.enterGroupId = str22;
        this.hideKeyboard = i2;
        this.extra = str23;
        this.searchChannel = str24;
        this.enterMethod = str25;
        this.isHitABPageAnimationCrowd = bool;
        this.clientEngineExtra = str26;
        this.passThroughMarketingInfo = str27;
        this.commonSearchInfo = str28;
        this.roomId = str29;
        this.authorId = str30;
        this.authorName = str31;
        this.searchSource = str32;
        this.secAuthorId = str33;
        this.ecomSceneId = str34;
        this.searchEntranceStyle = str35;
        this.isSearchButton = i3;
        this.searchStyle = searchStyle;
        this.middlePageParams = middlePageParams;
        this.videoPhWord = str36;
        this.videoPhWordInfo = str37;
        this.videoInfoExtra = str38;
        this.previousPage = str39;
        this.shouldHideToolbarFunction = i4;
        this.hideSug = i5;
        this.sugHint = str40;
        this.sugExtra = str41;
        this.needBack2Origin = z2;
        this.showKeyboard = i6;
        this.sourceBtmToken = str42;
        this.nonFullConfig = str43;
        this.floatScreen = f;
        this.needSendCloseMessage = z3;
        this.transEventExtra = str44;
        this.targetTabName = str45;
        this.shouldKeepOneCommodityTab = num;
        this.needSendCloseExtra = str46;
        this.mallExtra = str47;
        this.gdLabel = str48;
        this.searchConfig = searchConfig;
        this.keywordList = list;
        this.baseKeyword = str49;
        this.transitionAnimationType = i7;
        this.fromGroupId = str50;
        this.awemeId = str51;
        this.feedPlayDuration = j;
        this.showSugPage = z4;
        this.promotionExtra = str52;
        this.originAiProductInfo = str53;
        this.extraRequestParams = map2;
    }

    public ECSearchParam() {
        this(1, false, null, "", null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null, 0, null, null, null, null, null, null, null, null, null, "", null, null, null, null, 0, "commodity_center", "", null, null, null, null, 0, 0, null, null, false, 1, null, null, 0.73f, false, null, null, null, null, null, null, null, null, null, 0, null, null, 0L, false, null, null, null);
    }

    public final void setBaseKeyword(String str) {
        this.baseKeyword = str;
    }

    public final void setEnterFromSecond(String str) {
        this.enterFromSecond = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setExtraRequestParams(Map<String, ? extends Object> map) {
        this.extraRequestParams = map;
    }

    public final void setFilterNeedHideTab(boolean z) {
        this.isFilterNeedHideTab = z;
    }

    public final void setFloatScreen(float f) {
        this.floatScreen = f;
    }

    public final void setFromAlienCard(boolean z) {
        this.isFromAlienCard = z;
    }

    public final void setGdLabel(String str) {
        this.gdLabel = str;
    }

    public final void setHideTabs(boolean z) {
        this.isHideTabs = z;
    }

    public final void setHintIconRecommendReason(String str) {
        this.hintIconRecommendReason = str;
    }

    public final void setHintIconTagType(String str) {
        this.hintIconTagType = str;
    }

    public final void setHintIconText(String str) {
        this.hintIconText = str;
    }

    public final void setHitABPageAnimationCrowd(Boolean bool) {
        this.isHitABPageAnimationCrowd = bool;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setKeywordList(List<String> list) {
        this.keywordList = list;
    }

    public final void setMallExtra(String str) {
        this.mallExtra = str;
    }

    public final void setMobParamsExtra(String str) {
        this.mobParamsExtra = str;
    }

    public final void setNeedSendCloseExtra(String str) {
        this.needSendCloseExtra = str;
    }

    public final void setNeedSendCloseMessage(boolean z) {
        this.needSendCloseMessage = z;
    }

    public final void setOriginAiProductInfo(String str) {
        this.originAiProductInfo = str;
    }

    public final void setPassThroughParams(String str) {
        this.passThroughParams = str;
    }

    public final void setPromotionExtra(String str) {
        this.promotionExtra = str;
    }

    public final void setSearchConfig(SearchConfig searchConfig) {
        this.searchConfig = searchConfig;
    }

    public final void setSearchEnterParam(SearchEnterParam searchEnterParam) {
        this.searchEnterParam = searchEnterParam;
    }

    public final void setSearchHintIcon(String str) {
        this.searchHintIcon = str;
    }

    public final void setSearchHintWordId(String str) {
        this.searchHintWordId = str;
    }

    public final void setSearchHintWordLogId(String str) {
        this.searchHintWordLogId = str;
    }

    public final void setSearchResultParam(SearchResultParam searchResultParam) {
        this.searchResultParam = searchResultParam;
    }

    public final void setShouldKeepOneCommodityTab(Integer num) {
        this.shouldKeepOneCommodityTab = num;
    }

    public final void setShowContent(String str) {
        this.showContent = str;
    }

    public final void setShowContentGid(String str) {
        this.showContentGid = str;
    }

    public final void setShowSugPage(boolean z) {
        this.showSugPage = z;
    }

    public final void setTargetTabName(String str) {
        this.targetTabName = str;
    }

    public final void setTransEventExtra(String str) {
        this.transEventExtra = str;
    }

    public final void setSearchFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchFrom = str;
    }
}
