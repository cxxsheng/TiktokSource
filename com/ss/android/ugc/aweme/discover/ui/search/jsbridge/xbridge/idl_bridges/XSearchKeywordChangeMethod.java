package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC1178780gfh;
import X.C0ZHI;
import X.C0ZHL;
import X.C1168140gOX;
import X.C1170340gS5;
import X.C1170490gSK;
import X.C1170520gSN;
import X.C1176270gbe;
import X.C867790XuI;
import X.C874120YAt;
import X.C883510YeY;
import X.C886210Yiu;
import X.InterfaceC1178770gfg;
import X.InterfaceC1178870gfq;
import X.InterfaceC1190580gyj;
import X.InterfaceC1190660gyr;
import android.os.Bundle;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.model.QueryContentType;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.settings.SearchHistoricalIncludedInResultPageSettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class XSearchKeywordChangeMethod extends AbstractC1178780gfh implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 216));

    /* JADX WARN: Removed duplicated region for block: B:116:0x0348 A[Catch: Exception -> 0x0f74, TryCatch #9 {Exception -> 0x0f74, blocks: (B:84:0x02b2, B:86:0x02be, B:88:0x02c3, B:89:0x02c6, B:91:0x02cc, B:93:0x02d1, B:95:0x02d9, B:96:0x02dc, B:98:0x02e2, B:99:0x02e5, B:101:0x02eb, B:103:0x02f0, B:104:0x02f3, B:106:0x030b, B:107:0x030f, B:109:0x0329, B:110:0x032d, B:112:0x0332, B:113:0x0339, B:114:0x0342, B:116:0x0348, B:118:0x0350, B:119:0x0354, B:121:0x035d), top: B:417:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x035d A[Catch: Exception -> 0x0f74, TryCatch #9 {Exception -> 0x0f74, blocks: (B:84:0x02b2, B:86:0x02be, B:88:0x02c3, B:89:0x02c6, B:91:0x02cc, B:93:0x02d1, B:95:0x02d9, B:96:0x02dc, B:98:0x02e2, B:99:0x02e5, B:101:0x02eb, B:103:0x02f0, B:104:0x02f3, B:106:0x030b, B:107:0x030f, B:109:0x0329, B:110:0x032d, B:112:0x0332, B:113:0x0339, B:114:0x0342, B:116:0x0348, B:118:0x0350, B:119:0x0354, B:121:0x035d), top: B:417:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0f95  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02ab  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Long, java.lang.Object, java.lang.String] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(X.InterfaceC1178770gfg r194, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.InterfaceC1178860gfp> r195, com.bytedance.ies.xbridge.XBridgePlatformType r196) {
        /*
            Method dump skipped, instructions count: 4006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XSearchKeywordChangeMethod.handle(X.0gfg, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public final FragmentActivity LIZJ() {
        return (FragmentActivity) this.d.getValue();
    }

    public final void LJFF(SearchResultParam searchResultParam) {
        Fragment curFragment;
        C0ZHI c0zhi;
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        Object next;
        String keyword;
        IMainActivity iMainActivity;
        InterfaceC1190660gyr interfaceC1190660gyrDf;
        InterfaceC1190580gyj interfaceC1190580gyj;
        String keyword2;
        InterfaceC1178870gfq interfaceC1178870gfq;
        String str = "";
        String searchFrom = null;
        if (LIZJ() instanceof InterfaceC1178870gfq) {
            KeyEventDispatcher.Component componentLIZJ = LIZJ();
            if ((componentLIZJ instanceof InterfaceC1178870gfq) && (interfaceC1178870gfq = (InterfaceC1178870gfq) componentLIZJ) != null) {
                interfaceC1190660gyrDf = interfaceC1178870gfq.df(AbilityId.SEARCH_ABILITY.getId());
            } else {
                interfaceC1190660gyrDf = null;
            }
            if ((interfaceC1190660gyrDf instanceof InterfaceC1190580gyj) && (interfaceC1190580gyj = (InterfaceC1190580gyj) interfaceC1190660gyrDf) != null) {
                if (searchResultParam != null && (keyword2 = searchResultParam.getKeyword()) != null) {
                    str = keyword2;
                }
                if (searchResultParam != null) {
                    searchFrom = searchResultParam.getSearchFrom();
                }
                interfaceC1190580gyj.LJFF(new SearchData(str, null, new NextLiveData(Boolean.FALSE), new NextLiveData(Boolean.FALSE), 0, null, null, null, searchFrom, System.currentTimeMillis(), System.currentTimeMillis(), null, QueryContentType.TEXT, false, false, false, false, null, false, 0, null, null, false, null, C867790XuI.LIZ(), null, null, null));
                return;
            }
            return;
        }
        if (!(LIZJ() instanceof IMainActivity) || !NewHubbleHomePageSearchPlan.LIZ()) {
            return;
        }
        KeyEventDispatcher.Component componentLIZJ2 = LIZJ();
        if ((componentLIZJ2 instanceof IMainActivity) && (iMainActivity = (IMainActivity) componentLIZJ2) != null) {
            curFragment = iMainActivity.getCurFragment();
        } else {
            curFragment = null;
        }
        if (!(curFragment instanceof TabSearchModuleFeedFragment) || (c0zhi = (C0ZHI) curFragment) == null || (c0zhl = c0zhi.e) == null || (c874120YAt = c0zhl.LIZLLL) == null) {
            return;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1190580gyj) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1190580gyj)) {
            next = null;
        }
        InterfaceC1190580gyj interfaceC1190580gyj2 = (InterfaceC1190580gyj) next;
        if (interfaceC1190580gyj2 == null) {
            return;
        }
        if (searchResultParam != null && (keyword = searchResultParam.getKeyword()) != null) {
            str = keyword;
        }
        if (searchResultParam != null) {
            searchFrom = searchResultParam.getSearchFrom();
        }
        interfaceC1190580gyj2.LJFF(new SearchData(str, null, new NextLiveData(Boolean.FALSE), new NextLiveData(Boolean.FALSE), 0, null, null, null, searchFrom, System.currentTimeMillis(), System.currentTimeMillis(), null, QueryContentType.TEXT, false, false, false, false, null, false, 0, null, null, false, null, C867790XuI.LIZ(), null, null, null));
    }

    public final void LJII(String str, String str2, InterfaceC1178770gfg interfaceC1178770gfg) throws JSONException {
        Object next;
        C1170340gS5.LIZ.getClass();
        List listLIZIZ = C1170340gS5.LIZIZ();
        String str3 = null;
        if (listLIZIZ != null) {
            Iterator it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TabFeedModel) next).tabType, str2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TabFeedModel tabFeedModel = (TabFeedModel) next;
            if (tabFeedModel != null) {
                str3 = tabFeedModel.tabName;
            }
        }
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(str);
        SearchEnterParam searchEnterParam = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, str3, true, true, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, str2, null, -1, null, null, null, null, null, null, null, null, null, -1, 0, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, str, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
        C1176270gbe.LJI(true);
        C1176270gbe.LIZIZ = true;
        String enterMethod = interfaceC1178770gfg.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        C1176270gbe.LIZLLL = enterMethod;
        String addressPanelSchema = interfaceC1178770gfg.getAddressPanelSchema();
        if (addressPanelSchema != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("addressPanelSchema", addressPanelSchema);
            C1176270gbe.LJII = linkedHashMap;
        }
        C1170490gSK.LIZLLL(LIZJ(), searchResultParam, searchEnterParam, null, null, 0L, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(SearchEnterParam searchEnterParam, String str, String str2, String str3, SearchResultParam searchResultParam) throws JSONException {
        Bundle bundle;
        long j;
        SearchEnterParam searchEnterParamCopy;
        String str4 = str;
        if (C1168140gOX.LJII(searchEnterParam)) {
            str4 = null;
        }
        if (SearchHistoricalIncludedInResultPageSettings.LIZ()) {
            Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
            bundle = null;
            j = 0;
            searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, searchEnterParam.enterSearchFrom, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, str2, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, searchEnterParam.searchHint, searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, searchEnterParam.shouldDismissSearchResultPageWhenBack, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, str4, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, searchEnterParam.targetTabName, searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, searchEnterParam.wordsContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, 4, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, searchEnterParam.isChallengeHashtag, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, searchEnterParam.pendantParams, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, searchEnterParam.mobParamsExtra, C886210Yiu.LIZLLL(LIZJ()), searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, C1170520gSN.LIZ(searchEnterParam), searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, str3, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
        } else {
            Lazy<Keva> lazy2 = MultiColumnViewModel.f9482m;
            bundle = null;
            j = 0;
            searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, searchEnterParam.enterSearchFrom, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, str2, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, searchEnterParam.searchHint, searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, searchEnterParam.shouldDismissSearchResultPageWhenBack, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, str4, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, searchEnterParam.targetTabName, searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, searchEnterParam.wordsContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, 4, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, searchEnterParam.isChallengeHashtag, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, searchEnterParam.pendantParams, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, searchEnterParam.mobParamsExtra, C886210Yiu.LIZLLL(LIZJ()), searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, C1170520gSN.LIZ(searchEnterParam), searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, searchEnterParam.keyword, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
        }
        C1170490gSK.LIZLLL(LIZJ(), searchResultParam, searchEnterParamCopy, bundle, bundle, j, 56);
    }

    public final void LJI(InterfaceC1178770gfg interfaceC1178770gfg, String str, String str2, String str3, String str4, SearchEnterParam searchEnterParam, String str5, String str6, String str7, MultiColumnViewModel multiColumnViewModel) throws JSONException {
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setEnterMethod(str);
        searchResultParam.setSearchFrom(str);
        searchResultParam.setKeyword(str2);
        searchResultParam.setLastSearchGroupId(interfaceC1178770gfg.getLastSearchGroupId());
        searchResultParam.setLastSearchDocType(interfaceC1178770gfg.getLastSearchDocType());
        searchResultParam.setClientEngineExtra(str3);
        searchResultParam.setClientServerPassForOnce(str4);
        String searchStyle = searchEnterParam.getSearchStyle();
        Integer numValueOf = null;
        if (C1168140gOX.LJII(searchEnterParam)) {
            searchStyle = null;
        }
        if (SearchMultiColumnOptV1.LIZ()) {
            numValueOf = Integer.valueOf(SearchMultiColumnUtils.LIZJ(LIZJ(), "general"));
        } else if (multiColumnViewModel != null && (nextLiveDataFl1 = multiColumnViewModel.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
            numValueOf = Integer.valueOf(value.LIZ);
        }
        SearchEnterParam searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, searchEnterParam.enterSearchFrom, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, str7, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, searchEnterParam.searchHint, searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, true, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, searchStyle, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, str5, searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, searchEnterParam.wordsContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, searchEnterParam.closeTransition, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, searchEnterParam.isChallengeHashtag, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, searchEnterParam.pendantParams, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, interfaceC1178770gfg.getTransEventExtra(), numValueOf, searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, C1170520gSN.LIZ(searchEnterParam), searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, searchEnterParam.keyword, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            searchEnterParamCopy = searchEnterParamCopy.copy(searchEnterParamCopy.sugHint, searchEnterParamCopy.enterSearchFrom, searchEnterParamCopy.enterBarFrom, searchEnterParamCopy.enterFromSecond, searchEnterParamCopy.previousPage, searchEnterParamCopy.groupId, searchEnterParamCopy.enterGroupId, searchEnterParamCopy.trendingWordsFrom, searchEnterParamCopy.poiId, searchEnterParamCopy.isAnchor, searchEnterParamCopy.anchorId, searchEnterParamCopy.authorId, searchEnterParamCopy.ruleId, searchEnterParamCopy.authorName, searchEnterParamCopy.showContent, searchEnterParamCopy.showContentGid, searchEnterParamCopy.displayHint, searchEnterParamCopy.searchHint, searchEnterParamCopy.searchHintIcon, searchEnterParamCopy.hintIconText, searchEnterParamCopy.hintIconTagType, searchEnterParamCopy.hintIconRecommendReason, searchEnterParamCopy.searchHintWordId, searchEnterParamCopy.searchHintWordLogId, searchEnterParamCopy.shouldShowScanView, searchEnterParamCopy.shouldShowSug, searchEnterParamCopy.shouldDismissSearchResultPageWhenBack, searchEnterParamCopy.shouldHideSearchTitleBar, searchEnterParamCopy.pageTitle, searchEnterParamCopy.onlyShowTargetTable, searchEnterParamCopy.forceUseOldSearchResultPage, searchEnterParamCopy.shouldHideTabList, searchEnterParamCopy.videoPhWord, searchEnterParamCopy.videoPhWordInfo, searchEnterParamCopy.hotListKeyword, searchEnterParamCopy.hotListParam, searchEnterParamCopy.feedPlayDuration, searchEnterParamCopy.feedPlayDurationForTotal, searchEnterParamCopy.commentSearchId, searchEnterParamCopy.searchStyle, searchEnterParamCopy.passThroughMarketingInfo, searchEnterParamCopy.intermediatePageParams, searchEnterParamCopy.skipHistoryWordStoreEnterMethod, searchEnterParamCopy.showKeyboard, searchEnterParamCopy.targetTabName, searchEnterParamCopy.commentText, searchEnterParamCopy.isEntity, searchEnterParamCopy.widgetType, searchEnterParamCopy.widgetId, searchEnterParamCopy.addWidgetType, searchEnterParamCopy.addWidgetFromTokenType, searchEnterParamCopy.widgetFromTokenType, searchEnterParamCopy.widgetToolType, searchEnterParamCopy.widgetInstallType, searchEnterParamCopy.wordsContent, searchEnterParamCopy.widgetSearchExtra, searchEnterParamCopy.tabStatus, searchEnterParamCopy.initialTabStatus, searchEnterParamCopy.closeTransition, searchEnterParamCopy.closeLastActFadeAnim, searchEnterParamCopy.entranceChannelLogData, searchEnterParamCopy.sendPullSearchSuccess, searchEnterParamCopy.extra, searchEnterParamCopy.showLoadingWhenLoadPlugin, searchEnterParamCopy.isChallengeHashtag, searchEnterParamCopy.ecomSceneId, searchEnterParamCopy.homepageMallSearchStyle, searchEnterParamCopy.homepageMallSearchButton, searchEnterParamCopy.ecommercePassThroughParams, searchEnterParamCopy.apiParam, searchEnterParamCopy.searchJson, searchEnterParamCopy.searchConfig, searchEnterParamCopy.entranceTab, searchEnterParamCopy.ecomMarketAddress, searchEnterParamCopy.shouldKeepOneCommodityTab, searchEnterParamCopy.shouldShieldSommodityToolbarFunction, searchEnterParamCopy.searchChannel, searchEnterParamCopy.pendantParams, searchEnterParamCopy.searchCount, searchEnterParamCopy.lastScene, searchEnterParamCopy.commentPanelIsOpened, searchEnterParamCopy.fromGid, searchEnterParamCopy.fromGroupId, searchEnterParamCopy.groupResultId, searchEnterParamCopy.wordSource, searchEnterParamCopy.reason, searchEnterParamCopy.pictureUrl, searchEnterParamCopy.pageName, searchEnterParamCopy.nationalTaskParams, searchEnterParamCopy.mobParamsExtra, searchEnterParamCopy.generalSearchMultiColumnCount, searchEnterParamCopy.videoInfoExtra, searchEnterParamCopy.sugExtra, searchEnterParamCopy.pageType, searchEnterParamCopy.floatScreen, searchEnterParamCopy.shouldSetBackgroundWhenPartShow, searchEnterParamCopy.isLife7Page, searchEnterParamCopy.showLifeFloatingBar, searchEnterParamCopy.customStyle, str2, searchEnterParamCopy.isHalfScreenPhotoSearch, searchEnterParamCopy.spuId, searchEnterParamCopy.awemeLifeChannel, searchEnterParamCopy.richSugPoiId, searchEnterParamCopy.challengeHashtagId, searchEnterParamCopy.awemeId, searchEnterParamCopy.clientEngineExtra, searchEnterParamCopy.clientServerExtra, searchEnterParamCopy.experienceExtra, searchEnterParamCopy.sourceBtmToken, searchEnterParamCopy.preEnterMethod, searchEnterParamCopy.gsTouchPrefetch, searchEnterParamCopy.intermediatePrefetch, searchEnterParamCopy.coinTouchPrefetch, searchEnterParamCopy.hotTouchPrefetch, searchEnterParamCopy.liveStatusTouchPrefetch, searchEnterParamCopy.penetrateParams, searchEnterParamCopy.wordsPosition, searchEnterParamCopy.isFirstOpenContainerPage, searchEnterParamCopy.isHalfScreen, searchEnterParamCopy.lifeHomepageFreshType, searchEnterParamCopy.saleChannel, searchEnterParamCopy.isMoreCompilation, searchEnterParamCopy.lifeHistoryKey, searchEnterParamCopy.isLifeActivity, searchEnterParamCopy.clientServerParams, searchEnterParamCopy.lifeLogConfig, searchEnterParamCopy.lifePageConfigKey, searchEnterParamCopy.defaultLifeTab, searchEnterParamCopy.clickTime, searchEnterParamCopy.routerTime, searchEnterParamCopy.searchFrom, searchEnterParamCopy.enterMethod, searchEnterParamCopy.transitionAnimationType, searchEnterParamCopy.danmuIsShow, searchEnterParamCopy.fixedTabMap, searchEnterParamCopy.productType, searchEnterParamCopy.seriesInfo, searchEnterParamCopy.pageUiConfig, searchEnterParamCopy.passThroughParams, searchEnterParamCopy.coldBack2Feed, searchEnterParamCopy.openVosPanel, searchEnterParamCopy.searchEventParamsExtra, searchEnterParamCopy.searchHybridInfoString, searchEnterParamCopy.aiVoiceString, searchEnterParamCopy.hubbleNewFrameworkParamString, searchEnterParamCopy.lifeLogicExtra, searchEnterParamCopy.lifeMallDiscounts);
        }
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        Intrinsics.checkNotNull(searchResultParam);
        searchEnterParamCopy.setCloseTransition(4);
        C1170490gSK.LIZLLL(fragmentActivityLIZJ, searchResultParam, searchEnterParamCopy, null, null, 0L, 56);
    }
}
