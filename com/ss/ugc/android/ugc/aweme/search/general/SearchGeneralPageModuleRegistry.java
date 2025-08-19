package com.ss.ugc.android.ugc.aweme.search.general;

import X.C900840ZFn;
import X.InterfaceC1170300gS1;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadAB;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardQuestionnaireSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotThreeTabAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixAutoPlayMobFixExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixMultiSwitchBottomBarExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMuteExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneCardV2Exp;
import com.ss.android.ugc.aweme.discover.preload.PreloadDynamicComponentAB;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.MixDataHandleModuleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchNewShowExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.monitor.SearchScreenshotAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.hubble.api.ab.FlatListHelperUserTransactionV2;
import com.ss.android.ugc.aweme.search.IPageModuleRegistry;
import com.ss.android.ugc.aweme.search.abtest.experiment.EnableSearchAiLeftTab;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPlayletRecommendAbtest;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageExperiment;
import com.ss.android.ugc.aweme.search.ai.ab.SearchAiGeneralSceneEnableExp;
import com.ss.android.ugc.aweme.search.ai.ab.TopOneChatClickActionExp;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiModuleService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiModuleService;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchGeneralPageModuleRegistry implements IPageModuleRegistry {
    public static volatile SearchGeneralPageModuleRegistry LIZ;

    public static SearchGeneralPageModuleRegistry LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchGeneralPageModuleRegistry.class) {
                if (LIZ == null) {
                    LIZ = new SearchGeneralPageModuleRegistry();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.IPageModuleRegistry
    public final void LIZ() {
        C900840ZFn tabFeedProviderRegister = C900840ZFn.LIZ;
        Intrinsics.checkNotNullParameter(tabFeedProviderRegister, "tabFeedProviderRegister");
        tabFeedProviderRegister.LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZGm
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 1;
            }

            {
                ResponseType responseType;
                if (!C0ZH7.LIZ) {
                    C0ZH7.LIZ = true;
                    Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
                    NetworkConfig networkConfig = new NetworkConfig("/aweme/v2/search/general/single/", "/aweme/v2/search/general/stream/", Boolean.FALSE, null);
                    if (((Boolean) SearchPerformanceHelper.LIZ.getValue()).booleanValue()) {
                        responseType = ResponseType.CHUNK_STREAM;
                    } else {
                        responseType = ResponseType.COMMON;
                    }
                    networkConfig.setResponseType(responseType);
                    Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
                    C0ZHG c0zhg = (C0ZHG) ((LinkedHashMap) map2).get("general_search");
                    if (c0zhg == null) {
                        c0zhg = new C0ZHG();
                        map2.put("general_search", c0zhg);
                    }
                    c0zhg.LIZ("network", networkConfig);
                }
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                boolean z;
                ISearchAiModuleService iSearchAiModuleServiceLIZIZ;
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                TabSearchModuleFeedFragment tabSearchModuleFeedFragment = new TabSearchModuleFeedFragment();
                C0Z2H c0z2h = new C0Z2H("general_search");
                c0z2h.LIZJ = "general_search";
                c0z2h.LJFF = "general_search";
                c0z2h.LIZLLL = "general";
                c0z2h.LJ = tabFeedModel;
                c0z2h.LJI = "general";
                c0z2h.LJII = 3;
                CardConfig cardConfig = new CardConfig();
                cardConfig.setEnablePopularCard(true);
                cardConfig.setEnableBottomDivider(true);
                cardConfig.setEnableTopDivider(true);
                cardConfig.setEnableAmbient(true);
                cardConfig.setUiQualityUpgrade(true);
                cardConfig.setUpdateCardPadding(true);
                cardConfig.setShowSchemaToast(true);
                cardConfig.setReportSearchCardHeight(true);
                cardConfig.setEnableImagePreload(true);
                c0z2h.LJIIIIZZ = cardConfig;
                C0ZH3 c0zh3 = new C0ZH3(C1183200gmp.LIZ);
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("PerformanceEvent", "", null));
                Map<String, Map<String, IModule.IFactory>> map = C0ZHH.LIZ;
                String str = c0z2h.LIZ;
                Map<String, C0ZHG> map2 = C0ZHH.LIZJ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
                C0ZHG c0zhg = (C0ZHG) linkedHashMap.get(str);
                if (c0zhg == null) {
                    c0zhg = new C0ZHG();
                    map2.put(str, c0zhg);
                }
                c0zhg.LIZ("PerformanceEvent", c0zh3);
                c0z2h.LIZ("ViewLayoutModule", "");
                c0z2h.LIZ("feed_view", "general");
                c0z2h.LIZ("GuideSearchModule", "");
                StatusViewConfig statusViewConfig = new StatusViewConfig();
                statusViewConfig.setShouldClearData(true);
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("status_view", "general", null));
                String str2 = c0z2h.LIZ;
                C0ZHG c0zhg2 = (C0ZHG) linkedHashMap.get(str2);
                if (c0zhg2 == null) {
                    c0zhg2 = new C0ZHG();
                    map2.put(str2, c0zhg2);
                }
                c0zhg2.LIZ("status_view", statusViewConfig);
                c0z2h.LIZ("network", "refactor");
                AnonymousClass0338 anonymousClass0338 = new AnonymousClass0338(true, 1);
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("auto_play", "general", null));
                String str3 = c0z2h.LIZ;
                C0ZHG c0zhg3 = (C0ZHG) linkedHashMap.get(str3);
                if (c0zhg3 == null) {
                    c0zhg3 = new C0ZHG();
                    map2.put(str3, c0zhg3);
                }
                c0zhg3.LIZ("auto_play", anonymousClass0338);
                c0z2h.LIZ("dataRepo", "");
                c0z2h.LIZ("dataFetchModule", "");
                c0z2h.LIZ("jumpDetail", "");
                c0z2h.LIZ("CardInteract", "");
                MixDataHandleModuleConfig mixDataHandleModuleConfig = new MixDataHandleModuleConfig(Boolean.valueOf(FlatListHelperUserTransactionV2.LIZ()));
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("dataHandleModule", "general", null));
                String str4 = c0z2h.LIZ;
                C0ZHG c0zhg4 = (C0ZHG) linkedHashMap.get(str4);
                if (c0zhg4 == null) {
                    c0zhg4 = new C0ZHG();
                    map2.put(str4, c0zhg4);
                }
                c0zhg4.LIZ("dataHandleModule", mixDataHandleModuleConfig);
                c0z2h.LIZ("MixBusinessModule", "");
                C0ZH0 c0zh0 = new C0ZH0(null);
                c0zh0.LIZ = CollectionsKt__CollectionsKt.mutableListOf(new C901130ZGq());
                c0zh0.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new C901130ZGq());
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("preload_view_holder", "", null));
                String str5 = c0z2h.LIZ;
                C0ZHG c0zhg5 = (C0ZHG) linkedHashMap.get(str5);
                if (c0zhg5 == null) {
                    c0zhg5 = new C0ZHG();
                    map2.put(str5, c0zhg5);
                }
                c0zhg5.LIZ("preload_view_holder", c0zh0);
                c0z2h.LIZ("filter_settings", "");
                c0z2h.LIZ("PullRefreshModule", "");
                c0z2h.LIZ("AppbarLayoutModule", "");
                c0z2h.LIZ("TopBarLayoutModule", "");
                c0z2h.LIZ("gold_task", "");
                c0z2h.LIZ("CorrectViewModule", "");
                c0z2h.LIZ("easter_egg", "");
                c0z2h.LIZ("update_like", "");
                c0z2h.LIZ("SearchImpressionCollectModule", "");
                c0z2h.LIZ("DynamicTabModule", "");
                c0z2h.LIZ("DeleteItemModule", "");
                SearchAmbientConfig searchAmbientConfig = new SearchAmbientConfig();
                searchAmbientConfig.setUpdateListPaddingTopUiQualityUpgrade(true);
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("ambient", "", null));
                String str6 = c0z2h.LIZ;
                C0ZHG c0zhg6 = (C0ZHG) linkedHashMap.get(str6);
                if (c0zhg6 == null) {
                    c0zhg6 = new C0ZHG();
                    map2.put(str6, c0zhg6);
                }
                c0zhg6.LIZ("ambient", searchAmbientConfig);
                c0z2h.LIZ("PoiLocationModule", "general");
                c0z2h.LIZ("PoiCouponModule", "");
                c0z2h.LIZ("SearchFeelGood", "");
                if (C899020Z8n.LIZ) {
                    c0z2h.LIZ("SearchAiBottomEntranceModule", "");
                }
                IHotSpotFeedService.Companion.getClass();
                IHotSpotFeedService iHotSpotFeedService = C1331610keC.LIZIZ;
                if (iHotSpotFeedService.isEnableHotspotSearchAITab()) {
                    c0z2h.LIZ("HotSpotDynamicTabModule", "");
                }
                c0z2h.LIZ("HandleGlobalDoodle", "");
                c0z2h.LIZ("PatchDataCenter", "");
                c0z2h.LIZ("common_client_ai", "");
                c0z2h.LIZ("ecom_rank_out", "");
                c0z2h.LIZ("SearchMixInnerFeedRankModule", "");
                c0z2h.LIZ("SearchMobEvent", "");
                c0z2h.LIZ("MultiColumnMobModule", "");
                c0z2h.LIZ("search_ad_egg", "");
                c0z2h.LIZ("LynxEnvModule", "");
                if (((Boolean) SearchTopOneCardExp.LIZ.getValue()).booleanValue()) {
                    c0z2h.LIZ("TopOneLoadingTipsModule", "");
                    c0z2h.LIZ("TopOneCardModule", "");
                    if (((Boolean) SearchTopOneCardV2Exp.LIZ.getValue()).booleanValue()) {
                        c0z2h.LIZ("TopOneCardInsertManagerModule", "");
                    }
                }
                if (!OptimizeAutoExperiment.LIZ() || MixMultiColumnExperiment.LIZIZ) {
                    c0z2h.LIZ("MultiColumnModule", "");
                }
                c0z2h.LIZ("MixPopModule", "");
                c0z2h.LIZ("digg_module", "");
                C896660Yzl c896660Yzl = new C896660Yzl();
                ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchSseDataModule", "", null));
                String str7 = c0z2h.LIZ;
                C0ZHG c0zhg7 = (C0ZHG) linkedHashMap.get(str7);
                if (c0zhg7 == null) {
                    c0zhg7 = new C0ZHG();
                    map2.put(str7, c0zhg7);
                }
                c0zhg7.LIZ("SearchSseDataModule", c896660Yzl);
                c0z2h.LIZ("SearchPitayaFeatureModule", "");
                c0z2h.LIZ("SearchAdModule", "");
                c0z2h.LIZ("SearchMixBottomBarConfigModule", "");
                c0z2h.LIZ("SearchTopicBottomBarConfigModule", "");
                c0z2h.LIZ("SearchHotSpotBottomBarConfigModule", "");
                if (SearchMixMultiSwitchBottomBarExperiment.LIZ().enable()) {
                    c0z2h.LIZ("SearchMixMultiColumnBottomBarModule", "");
                }
                if (SearchMixAutoPlayMobFixExperiment.LIZ()) {
                    c0z2h.LIZ("exit_detail", "");
                }
                if (SearchNewShowExperiment.LIZIZ) {
                    c0z2h.LIZ("MobForNewShowModule", "");
                }
                c0z2h.LIZ("search_ad_pop", "");
                if (SearchFeedbackDislikeV2.INSTANCE.get().isOpen()) {
                    c0z2h.LIZ("card_helper", "");
                }
                c0z2h.LIZ("SearchLoginViewModule", "");
                if (((Boolean) SearchMuteExperiment.LJ.getValue()).booleanValue()) {
                    c0z2h.LIZ("SearchMuteModule", "");
                }
                if (C1170560gSR.LIZIZ(fragmentActivity)) {
                    c0z2h.LIZ("SearchPartShowModule", "");
                }
                c0z2h.LIZ("SearchLifeHistoryModule", "");
                Map<String, Object> map3 = C894520YwJ.LIZ;
                if (C894520YwJ.LJ(c0z2h.LIZJ)) {
                    c0z2h.LIZ("DynamicDocumentConfig", "");
                }
                if (SearchMiddleSupportMultiTabsExp.LIZ()) {
                    c0z2h.LIZ("GoodsSearchHistoryModule", "");
                }
                if (((Boolean) GeneralSearchVideoPreloadAB.LIZJ.getValue()).booleanValue()) {
                    c0z2h.LIZ("video_preload", "");
                }
                c0z2h.LIZ("general_common_feature", "");
                if (SearchPrefetchImageExperiment.LIZ() == 2 || SearchPrefetchImageExperiment.LIZ() == 4) {
                    c0z2h.LIZ("preload_resource", "");
                }
                if (PreloadDynamicComponentAB.LIZ("general") != null) {
                    c0z2h.LIZ("preload_dynamic_component", "");
                }
                if (SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
                    c0z2h.LIZ("activity_monitor", "");
                }
                c0z2h.LIZ("passThroughParamsModule", "");
                c0z2h.LIZ("searchResultParamModule", "");
                c0z2h.LIZ("DiscussPanel", "general");
                c0z2h.LIZ("search_page_config", "general");
                VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
                if (config != null && config.enableResBottomEntrance(fragmentActivity)) {
                    c0z2h.LIZ("VosResTriggerModule", "");
                }
                if (C211700ky.LIZ) {
                    c0z2h.LIZ("feed_check_live", "");
                }
                SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ("general_search");
                if (searchOptimizeConfigLIZ != null && searchOptimizeConfigLIZ.hasConfg()) {
                    c0z2h.LIZ("SearchOptimizeModule", "");
                }
                if (((Boolean) SearchScreenshotAB.LIZ.getValue()).booleanValue()) {
                    c0z2h.LIZ("ScreenShootMonitor", "");
                }
                if (iHotSpotFeedService.isEnableHotCombineWidgetGuide()) {
                    c0z2h.LIZ("SearchMixHotSpotGuideModule", "");
                }
                c0z2h.LIZ("ResultDualDurationMobModule", "");
                if (SearchCardQuestionnaireSettings.LIZ()) {
                    c0z2h.LIZ("SearchMixQuestionnaireModule", "");
                }
                if (SearchHotSpotThreeTabAB.LIZ()) {
                    c0z2h.LIZ("TabCoordinatorModule", "");
                }
                c0z2h.LIZ("WebViewModule", "general");
                if (((C892150YsU) SearchPlayletRecommendAbtest.LIZIZ.getValue()).LIZIZ()) {
                    c0z2h.LIZ("search_playlet_recommend", "");
                }
                if (((Boolean) SearchAiGeneralSceneEnableExp.LIZ.getValue()).booleanValue()) {
                    c0z2h.LIZ("SearchAiSseNetwork", "");
                    c0z2h.LIZ("SearchAiNetRequestModule", "");
                    c0z2h.LIZ("SearchAiDataHolderModule", "");
                    c0z2h.LIZ("SearchAiSseDataHandleModule", "");
                    C901200ZGx c901200ZGx = C901190ZGw.LIZ;
                    C897600Z3b c897600Z3b = new C897600Z3b(c901200ZGx.LIZIZ(), true, true, R.color.__res_0x7f0617fd, null, c901200ZGx.LIZJ(), c901200ZGx.LIZJ(), null, null, c901200ZGx.LIZLLL(), null, false, false, 15760);
                    ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiCommandHandleViewModule", "", null));
                    String str8 = c0z2h.LIZ;
                    C0ZHG c0zhg8 = (C0ZHG) linkedHashMap.get(str8);
                    if (c0zhg8 == null) {
                        c0zhg8 = new C0ZHG();
                        map2.put(str8, c0zhg8);
                    }
                    c0zhg8.LIZ("SearchAiCommandHandleViewModule", c897600Z3b);
                    C901180ZGv c901180ZGv = (C901180ZGv) TopOneChatClickActionExp.LIZIZ.getValue();
                    if (Intrinsics.areEqual(c901180ZGv.LIZ(), "none") && Intrinsics.areEqual(c901180ZGv.LIZIZ(), "none")) {
                        z = false;
                    } else {
                        z = true;
                    }
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/aweme/v2/search/general/stream/", "/aweme/v2/search/general/single/"});
                    if (!z) {
                        c901180ZGv = null;
                    }
                    C1193120h2p c1193120h2p = new C1193120h2p(listListOf, true, true, true, z, c901180ZGv, true, 3358);
                    ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiStreamRequestTrigger", "", null));
                    String str9 = c0z2h.LIZ;
                    C0ZHG c0zhg9 = (C0ZHG) linkedHashMap.get(str9);
                    if (c0zhg9 == null) {
                        c0zhg9 = new C0ZHG();
                        map2.put(str9, c0zhg9);
                    }
                    c0zhg9.LIZ("SearchAiStreamRequestTrigger", c1193120h2p);
                    c0z2h.LIZ("card_fold", "");
                    c0z2h.LIZ("SearchAiScreenShotModule", "");
                    c0z2h.LIZ("SearchAiContainerContextModule", "");
                    c0z2h.LIZ("SearchAiStateModule", "");
                    c0z2h.LIZ("AiChatCardCommunicationModule", "");
                    c0z2h.LIZ("card_copy", "");
                    c0z2h.LIZ("SearchAiDynamicModule", "");
                    c0z2h.LIZ("AiChatOperationModule", "");
                    c0z2h.LIZ("AiChatStreamStateModule", "");
                    c0z2h.LIZ("SearchAiEntityModule", "");
                    c0z2h.LIZ("AiChatConversationModule", "");
                    c0z2h.LIZ("IAiChatPerformanceModule", "");
                    C0ZHD c0zhd = new C0ZHD(false, 12);
                    ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiCopilotStateModule", "", null));
                    String str10 = c0z2h.LIZ;
                    C0ZHG c0zhg10 = (C0ZHG) linkedHashMap.get(str10);
                    if (c0zhg10 == null) {
                        c0zhg10 = new C0ZHG();
                        map2.put(str10, c0zhg10);
                    }
                    c0zhg10.LIZ("SearchAiCopilotStateModule", c0zhd);
                    c0z2h.LIZ("SearchAiTTSModule", "");
                    C1204000hKN c1204000hKN = new C1204000hKN(true, true, true, false, false, true, true, "ai_bottom_empty_card", null, Integer.valueOf(c901200ZGx.LIZIZ()), Boolean.valueOf(c901200ZGx.LIZ()), Boolean.TRUE, 280);
                    ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("SearchAiStatusViewModule", "", null));
                    String str11 = c0z2h.LIZ;
                    C0ZHG c0zhg11 = (C0ZHG) linkedHashMap.get(str11);
                    if (c0zhg11 == null) {
                        c0zhg11 = new C0ZHG();
                        map2.put(str11, c0zhg11);
                    }
                    c0zhg11.LIZ("SearchAiStatusViewModule", c1204000hKN);
                    c0z2h.LIZ("HubbleAiCardHelperModule", "");
                    c0z2h.LIZ("SearchAiIntegrationMobEventModule", "");
                    c0z2h.LIZ("AiCommonAbilityModule", "");
                    c0z2h.LIZ("AiChatStreamStateBroadcastModule", "");
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAiModuleService.class, false);
                    if (serviceFromMap != null) {
                        iSearchAiModuleServiceLIZIZ = (ISearchAiModuleService) serviceFromMap;
                    } else {
                        iSearchAiModuleServiceLIZIZ = SearchAiModuleService.LIZIZ();
                    }
                    if (iSearchAiModuleServiceLIZIZ != null && iSearchAiModuleServiceLIZIZ.LIZ(c0z2h.LIZ)) {
                        c0z2h.LIZ("SearchAiOptimizeModule", "");
                    }
                    c0z2h.LIZ("AiExperienceOfflineCard", "");
                    c0z2h.LIZ("AiChatClickModule", "");
                }
                if (EnableSearchAiLeftTab.LIZ()) {
                    c0z2h.LIZ("search_ai_tab", "");
                }
                tabSearchModuleFeedFragment.uV(c0z2h);
                return tabSearchModuleFeedFragment;
            }
        });
    }
}
