package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider;

import O.O;
import X.AbstractC1172060gUr;
import X.C1172120gUx;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.absettings.AfterFeedParamsSettings;
import com.ss.android.ugc.aweme.discover.absettings.DisableDoubleColumnExperiment;
import com.ss.android.ugc.aweme.discover.absettings.DisableNewHotSpotExperiment;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreForceCountAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchMusicFormatLuna;
import com.ss.android.ugc.aweme.discover.absettings.SearchParamExtraFixExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchPoiResultActivtyIndependenceExp;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchDslSimplify;
import com.ss.android.ugc.aweme.discover.mixfeed.rank.SearchMixOutFeedRankDepend;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.NewGeneralSmartPostFeatureOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.PreSearchIdListCountEpt;
import com.ss.android.ugc.aweme.discover.model.SearchMiddlePageInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchIdaptCardEnterFromSetting;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.utils.PreSearchIdList;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.IParamCollectorRegistry;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_AutoMultiColumn;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_ClientExtra;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_ImageShrink;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.poi.SearchAddRealtimeUserActionsExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.poi.SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab.DynamicTabCombineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hubble.api.ab.SearchAppDualLinesSettings;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.nearby.INearbyDataProvider;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.search.abtest.SearchPartShowResultClickOptEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.AvoidUserChapter;
import com.ss.android.ugc.aweme.search.abtest.experiment.EnableSearchAiLeftTab;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralSearchLoadmoreReRankExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.PadSearchColumnSwitchTypeExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchModifyFromGroupIdExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DisableServerForecastExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchDoubleColumnGsRsFeatureExp;
import com.ss.android.ugc.aweme.search.components.absettings.DefaultSearchKeywordProviderExperiment;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchLynxCardTemplateDowngradeConfig;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.generalabstract.exp.SearchAbstractPanelVlmExp;
import com.ss.android.ugc.aweme.search.helper.SearchPartShowCheckHelper;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.contentfilter.ContentFilterResultParam;
import com.ss.android.ugc.aweme.search.op.standard.DeviceScoreCacheManager;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService;
import com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchParamsRefactorHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1172120gUx paramsCollector) {
        Intrinsics.checkNotNullParameter(paramsCollector, "paramsCollector");
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUL
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"keyword"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                String value = env.LIZIZ;
                if (value == null) {
                    SearchResultParam searchResultParam = env.LJIJ;
                    if (searchResultParam != null) {
                        value = searchResultParam.getKeyword();
                    } else {
                        value = null;
                    }
                    if (DefaultSearchKeywordProviderExperiment.LIZIZ) {
                        if (value == null || value.length() == 0) {
                            CachalotALog.LJII("SearchParamsProvider_Keyword", "keywordFromSearchResultParam is empty, retry from view model", null);
                            FragmentActivity fragmentActivity = env.LJIIZILJ;
                            if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || (value = ((SearchEditTextViewModel) ViewModelProviders.of(fragmentActivity).get(SearchEditTextViewModel.class)).Yk1().getValue()) == null) {
                                value = "";
                            }
                        }
                    } else if (value == null) {
                        value = "";
                    }
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("keyword", value));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gV0
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            /* JADX WARN: Code restructure failed: missing block: B:66:0x00e1, code lost:
            
                if (r1 == r4.intValue()) goto L68;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x00d5  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r7, java.util.Map r8) {
                /*
                    Method dump skipped, instructions count: 292
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1172150gV0.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZCF
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"previous_searchid", "switch_tab_from"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String previousTabForPressPredict;
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                HashMap map = null;
                if (env.LJII == NewRequestType.FIRST_BRUSH) {
                    Object obj = ((LinkedHashMap) dependParams).get("search_source");
                    SearchResultParam searchResultParam = env.LJIJ;
                    if (searchResultParam != null) {
                        previousTabForPressPredict = searchResultParam.getPreviousTabForPressPredict();
                    } else {
                        previousTabForPressPredict = null;
                    }
                    if (Intrinsics.areEqual(obj, "switch_tab") && (fragmentActivity = env.LJIIZILJ) != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                        map = new HashMap();
                        C0ZDW c0zdw = (C0ZDW) ViewModelProviders.of(fragmentActivity).get(C0ZDW.class);
                        if (DefaultPathUtils.INSTANCE.isNotNullOrEmpty(previousTabForPressPredict)) {
                            String str = c0zdw.c;
                            if (str != null) {
                                map.put("previous_searchid", str);
                            }
                            if (previousTabForPressPredict != null) {
                                map.put("switch_tab_from", previousTabForPressPredict);
                            }
                        } else {
                            String str2 = c0zdw.a;
                            if (str2 != null && str2.length() != 0) {
                                String str3 = c0zdw.c;
                                if (str3 != null) {
                                    map.put("previous_searchid", str3);
                                }
                                String str4 = c0zdw.a;
                                if (str4 != null) {
                                    map.put("switch_tab_from", str4);
                                    return map;
                                }
                            }
                        }
                    }
                }
                return map;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUI
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"nice_search_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (C0ZBW.LIZ(env.LJIILLIIL)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nice_search_type", "poi"));
                }
                String str = env.LJIILLIIL;
                if (str == null) {
                    str = "";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nice_search_type", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUD
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"disable_server_forecast"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C0ZBW.LIZ(env.LJIILLIIL)) {
                    if (Intrinsics.areEqual(env.LJI, Boolean.TRUE)) {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("disable_server_forecast", ProfileManager.VERSION));
                    }
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("disable_server_forecast", String.valueOf(((Number) DisableServerForecastExperiment.LIZ.getValue()).intValue())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUq
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_server_extra"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "poi"};
            }

            public static void LJFF(C1172020gUn c1172020gUn, JSONObject jSONObject) {
                try {
                    Result.m1866constructorimpl(jSONObject.put("ugc_extra_info", String.valueOf(C2359731HIq.LIZIZ.LJII(new C1172530gVc(c1172020gUn.LJJ, c1172020gUn.LJIJ, c1172020gUn.LIZLLL())))));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.imp3.sea263", "appendUGCTopicExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            public static void LJ(C1172020gUn c1172020gUn, JSONObject jSONObject) {
                String str;
                String str2 = c1172020gUn.LJIILIIL;
                if (Intrinsics.areEqual(str2, "search_in_hubble_feed") || Intrinsics.areEqual(str2, "search_in_hubble_result_page")) {
                    try {
                        if (Intrinsics.areEqual(c1172020gUn.LJJIJ, Boolean.TRUE)) {
                            String str3 = c1172020gUn.LJJJ;
                            boolean z = false;
                            if (str3 == null || StringsKt__StringsKt.isBlank(str3) || (str = c1172020gUn.LJJJI) == null || StringsKt__StringsKt.isBlank(str)) {
                                z = true;
                            }
                            String str4 = c1172020gUn.LJJJ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            jSONObject.put("ai_search_enter_config", O.C("{\"is_new_task\":", Boolean.valueOf(z), ",\"source\":17,\"doc_key\":\"", str4, "\"}"));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.imp3.sea263", "appendParamsToExtraInHubble", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r12, java.util.Map r13) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 320
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1172050gUq.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU8
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"custom_style"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String customStyle;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (searchEnterParam != null && (customStyle = searchEnterParam.getCustomStyle()) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("custom_style", customStyle));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUK
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"enter_from"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String searchEnterFromPage;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (Intrinsics.areEqual(env.LJIILLIIL, "homepage_search_result")) {
                    if (Intrinsics.areEqual(env.LJIILIIL, "search_in_hubble_feed")) {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "homepage_search_home"));
                    }
                    return MapsKt__MapsKt.emptyMap();
                }
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam != null && (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", searchEnterFromPage));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUE
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"enter_from_second"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r6, java.util.Map r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "env"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "dependParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r1 = r6.LJIILIIL
                    java.lang.String r0 = "homepage_search_result"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto L19
                    java.util.Map r3 = kotlin.collections.MapsKt.emptyMap()
                L18:
                    return r3
                L19:
                    java.lang.String r0 = r6.LJIILLIIL
                    boolean r0 = X.C0ZBW.LIZ(r0)
                    java.lang.String r4 = "enter_from_second"
                    r3 = 0
                    if (r0 == 0) goto L52
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r2 = r6.LJIJ
                    if (r2 == 0) goto L18
                    org.json.JSONObject r1 = r2.getLynxExtra()
                    if (r1 == 0) goto L45
                    java.lang.String r0 = ""
                    java.lang.String r1 = r1.optString(r4, r0)
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 != 0) goto L45
                L3a:
                    if (r1 == 0) goto L18
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r1)
                    java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r0)
                    return r3
                L45:
                    if (r2 == 0) goto L18
                    com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r2.getSearchEnterParam()
                    if (r0 == 0) goto L18
                    java.lang.String r1 = r0.getEnterFromSecond()
                    goto L3a
                L52:
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r6.LJIJ
                    if (r0 == 0) goto L18
                    java.lang.String r0 = r0.getSearchEnterFromSecond()
                    if (r0 == 0) goto L18
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r0)
                    java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r0)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1171670gUE.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBS
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{MiPushMessage.KEY_EXTRA};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String extra;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII != NewRequestType.FIRST_BRUSH) {
                    return null;
                }
                if (SearchParamExtraFixExperiment.LIZIZ) {
                    SearchResultParam searchResultParam = env.LJIJ;
                    if (searchResultParam == null || (extra = searchResultParam.getExtra()) == null) {
                        SearchEnterParam searchEnterParam = env.LJIJI;
                        if (searchEnterParam == null) {
                            return null;
                        }
                        extra = searchEnterParam.getExtra();
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, extra));
                }
                SearchEnterParam searchEnterParam2 = env.LJIJI;
                if (searchEnterParam2 == null) {
                    return null;
                }
                extra = searchEnterParam2.getExtra();
                if (extra == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, extra));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBf
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"filter_selected", "is_filter_search"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                FilterOption filterOption;
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam != null) {
                    filterOption = searchResultParam.getFilterOption();
                } else {
                    filterOption = null;
                }
                FilterOption filterOptionLIZ = C1179720ghD.LIZ(filterOption);
                Pair[] pairArr = new Pair[2];
                if (filterOptionLIZ.isFilterSearch()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[0] = TuplesKt.to("is_filter_search", str);
                pairArr[1] = TuplesKt.to("filter_selected", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(filterOptionLIZ.getFilterSelected()));
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTx
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"extra_comment_search"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                String extraCommentSearch;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!Intrinsics.areEqual(env.LJIILLIIL, "general") || (str = (String) ((LinkedHashMap) dependParams).get("search_source")) == null) {
                    return null;
                }
                int iHashCode = str.hashCode();
                if (iHashCode != 57432968) {
                    if (iHashCode != 741773598) {
                        if (iHashCode != 823287051 || !str.equals("comment_search_second")) {
                            return null;
                        }
                    } else if (!str.equals("comment_named_entity_search")) {
                        return null;
                    }
                } else if (!str.equals("comment_search")) {
                    return null;
                }
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam == null || (extraCommentSearch = searchResultParam.getExtraCommentSearch()) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("extra_comment_search", extraCommentSearch));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBX
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_engine_extra"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r11, java.util.Map r12) throws org.json.JSONException {
                /*
                    r10 = this;
                    java.lang.String r0 = "env"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "dependParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = r11.LJIILLIIL
                    boolean r0 = X.C0ZBW.LIZ(r0)
                    r9 = 0
                    if (r0 == 0) goto L2a
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r11.LJIJ
                    if (r0 == 0) goto L28
                    java.lang.String r1 = r0.getClientEngineExtra()
                L1b:
                    if (r1 == 0) goto L27
                    java.lang.String r0 = "client_engine_extra"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    java.util.Map r9 = kotlin.collections.MapsKt.mapOf(r0)
                L27:
                    return r9
                L28:
                    r1 = r9
                    goto L1b
                L2a:
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r11.LJIJ
                    if (r0 == 0) goto L3e
                    java.lang.String r1 = r0.getClientEngineExtra()
                L32:
                    java.lang.String r7 = "1"
                    java.lang.String r6 = "java/lang/Exception"
                    java.lang.String r5 = "gcliengex"
                    java.lang.String r4 = "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.imp3.sea149"
                    r8 = 1
                    if (r1 == 0) goto L47
                    goto L40
                L3e:
                    r1 = r9
                    goto L32
                L40:
                    int r0 = r1.length()     // Catch: java.lang.Exception -> L58
                    if (r0 == 0) goto L47
                    goto L49
                L47:
                    r0 = 1
                    goto L4a
                L49:
                    r0 = 0
                L4a:
                    if (r0 == 0) goto L52
                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L58
                    r3.<init>()     // Catch: java.lang.Exception -> L58
                    goto L6c
                L52:
                    org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L58
                    r3.<init>(r1)     // Catch: java.lang.Exception -> L58
                    goto L6c
                L58:
                    r2 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
                    java.lang.String r0 = "parse clientEngineExtra error, "
                    java.lang.String r1 = O.O.C(r0, r1)
                    java.lang.String r0 = "SearchParamsProvider_ClientEngineExtra"
                    com.ss.ugc.android.cachalot.core.util.CachalotALog.LIZJ(r0, r1, r2)
                    org.json.JSONObject r3 = new org.json.JSONObject
                    r3.<init>()
                L6c:
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r1 = r11.LJII
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType.FIRST_BRUSH
                    if (r1 != r0) goto L85
                    com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r11.LJIJ
                    if (r0 == 0) goto L85
                    com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.getSearchEnterParam()
                    if (r0 == 0) goto L85
                    java.lang.String r2 = r0.getChallengeHashtagId()
                L80:
                    int r1 = X.C011L.LIZ
                    if (r2 == 0) goto L90
                    goto L87
                L85:
                    r2 = r9
                    goto L80
                L87:
                    java.lang.String r0 = "challenge_id"
                    org.json.JSONObject r0 = r3.put(r0, r2)     // Catch: java.lang.Exception -> L98
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L98
                L90:
                    if (r1 != r8) goto L9f
                    java.lang.String r0 = "disable_lbs_check"
                    r3.put(r0, r8)     // Catch: java.lang.Exception -> L98
                    goto L9f
                L98:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                    com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
                L9f:
                    java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0ZBX.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUj
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"count", "client_force_count"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                int iIntValue;
                int i;
                NewRequestType newRequestType;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Integer num = env.LJJJJIZL;
                if (num != null) {
                    iIntValue = num.intValue();
                } else if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    iIntValue = 12;
                } else {
                    NewRequestType newRequestType2 = env.LJII;
                    if (newRequestType2 == null || ((i = C899640ZAx.LIZ[newRequestType2.ordinal()]) != 1 && (i == 2 || i != 3))) {
                        iIntValue = 20;
                    } else {
                        iIntValue = 10;
                    }
                }
                linkedHashMap.put("count", String.valueOf(iIntValue));
                String str = env.LJIILLIIL;
                if (str != null) {
                    SearchLoadMoreForceCountAB searchLoadMoreForceCountAB = SearchLoadMoreForceCountAB.LIZ;
                    if (SearchLoadMoreForceCountAB.LIZ(str).LIZ() == 1 && (newRequestType = env.LJII) != null) {
                        int i2 = C899640ZAx.LIZ[newRequestType.ordinal()];
                        if (i2 != 1 && i2 != 2) {
                            if (i2 == 3) {
                                numValueOf = Integer.valueOf(SearchLoadMoreForceCountAB.LIZ(str).LIZIZ());
                            }
                        } else {
                            numValueOf = Integer.valueOf(SearchLoadMoreForceCountAB.LIZ(str).LIZLLL());
                        }
                        if (numValueOf != null) {
                            linkedHashMap.put("client_force_count", String.valueOf(numValueOf.intValue()));
                        }
                    }
                }
                return linkedHashMap;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUQ
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"cursor"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
            
                r0 = 0;
             */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r4, java.util.Map r5) {
                /*
                    r3 = this;
                    java.lang.String r0 = "env"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "dependParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r1 = r4.LJIILIIL
                    java.lang.String r0 = "homepage_search_result"
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    r2 = 0
                    if (r0 != 0) goto L3c
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r1 = r4.LJII
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType.FIRST_BRUSH
                    if (r1 == r0) goto L23
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType.PULL_REFRESH
                    if (r1 == r0) goto L23
                    com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType.RAW_REQUEST
                    if (r1 != r0) goto L3c
                L23:
                    r0 = 0
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    if (r0 == 0) goto L3c
                    int r0 = r0.intValue()
                    java.lang.String r1 = "cursor"
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
                L3c:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1171790gUQ.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVK
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_rerank_info", "loadmore_rerank"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String generalFeature;
                String generalFeature2;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                HashMap map = new HashMap();
                String str = env.LJIILLIIL;
                if (Intrinsics.areEqual(str, "general")) {
                    map.put("loadmore_rerank", String.valueOf(GeneralSearchLoadmoreReRankExperiment.LIZ()));
                    String str2 = env.LJIILLIIL;
                    if (str2 != null && (generalFeature2 = ISearchSmartPagingService.Companion.instance().getGeneralFeature(str2)) != null) {
                        map.put("search_rerank_info", generalFeature2);
                    }
                } else {
                    if (C0ZBW.LIZ(env.LJIILLIIL)) {
                        generalFeature = ISearchSmartPagingService.Companion.instance().getGeneralFeature("poi");
                    } else if (str != null) {
                        generalFeature = ISearchSmartPagingService.Companion.instance().getGeneralFeature(str);
                    }
                    if (generalFeature != null) {
                        map.put("search_rerank_info", generalFeature);
                        return map;
                    }
                }
                return map;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVJ
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"realtime_feature_channel"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.Object LJ() {
                /*
                    com.ss.android.ugc.aweme.discover.mixfeed.strategy.GeneralFeedFeatureConfigEpt$Config r3 = com.ss.android.ugc.aweme.discover.mixfeed.strategy.GeneralFeedFeatureConfigEpt.LIZ
                    r0 = 0
                    if (r3 == 0) goto L45
                    boolean r2 = r3.getEnableFeatureUpload()
                    r1 = 1
                    if (r2 != r1) goto L45
                Lc:
                    r5 = 0
                    if (r1 == 0) goto L47
                    int r4 = r3.getFeatureSequenceFeedLength()
                    com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.interface.FantaSequenceFeatureProvider r2 = com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProviderImpl.LIZLLL()
                    java.lang.String r1 = "long_feed_feature_sequence"
                    java.lang.Object r3 = r2.LIZIZ(r1)
                    boolean r1 = r3 instanceof org.json.JSONArray
                    if (r1 == 0) goto L47
                    org.json.JSONArray r3 = (org.json.JSONArray) r3
                    if (r3 == 0) goto L47
                    org.json.JSONArray r5 = new org.json.JSONArray
                    r5.<init>()
                    int r1 = r3.length()
                    if (r4 >= r1) goto L35
                    int r0 = r3.length()
                    int r0 = r0 - r4
                L35:
                    int r2 = r3.length()
                L39:
                    if (r0 >= r2) goto L47
                    java.lang.Object r1 = r3.opt(r0)
                    r5.put(r1)
                    int r0 = r0 + 1
                    goto L39
                L45:
                    r1 = 0
                    goto Lc
                L47:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1172340gVJ.LJ():java.lang.Object");
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) throws JSONException {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                JSONObject jSONObject = null;
                final String generalFeature = null;
                if (!NewGeneralSmartPostFeatureOpt.LIZ()) {
                    return null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                HashMap map = new HashMap();
                String str = env.LJIILLIIL;
                if (Intrinsics.areEqual(str, "general")) {
                    try {
                        String str2 = env.LJIILLIIL;
                        if (str2 != null) {
                            ISearchSmartPostService.LIZ.getClass();
                            jSONObject = ISearchSmartPostService.Companion.LIZ().LIZ(str2);
                        }
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.putOpt("long_feed_feature_sequence", LJ());
                        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        map.put("realtime_feature_channel", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        Task.call(new Callable() { // from class: X.01xs
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                int length;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("cost_time", jCurrentTimeMillis2);
                                String str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                if (str3 != null) {
                                    length = str3.length();
                                } else {
                                    length = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("post_length", length);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_smart_post_feature_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_RealtimeFeatureChannel", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_RealtimeFeatureChannel$mobSmartPostCostTime$1", "call", "()V", "0");
                                return Unit.INSTANCE;
                            }
                        }, ThreadPoolHelper.getBackgroundExecutor());
                        return map;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.imp3.SearchParamsProvider_RealtimeFeatureChannel", "gp", "java/lang/Exception", ProfileManager.VERSION);
                        return map;
                    }
                }
                if (C0ZBW.LIZ(env.LJIILLIIL)) {
                    ISearchSmartPostService.LIZ.getClass();
                    generalFeature = ISearchSmartPostService.Companion.LIZ().getGeneralFeature("poi");
                } else if (str != null) {
                    ISearchSmartPostService.LIZ.getClass();
                    generalFeature = ISearchSmartPostService.Companion.LIZ().getGeneralFeature(str);
                }
                if (generalFeature != null) {
                    map.put("realtime_feature_channel", generalFeature);
                }
                final long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                Task.call(new Callable() { // from class: X.01xs
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int length;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("cost_time", jCurrentTimeMillis3);
                        String str3 = generalFeature;
                        if (str3 != null) {
                            length = str3.length();
                        } else {
                            length = 0;
                        }
                        eventMapBuilderNewBuilder.appendParam("post_length", length);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_smart_post_feature_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_RealtimeFeatureChannel", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls.SearchParamsProvider_RealtimeFeatureChannel$mobSmartPostCostTime$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                }, ThreadPoolHelper.getBackgroundExecutor());
                return map;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gV5
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"pre_search_id_list"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (NewGeneralSmartPostFeatureOpt.LIZ() && ((Number) PreSearchIdListCountEpt.LIZ.getValue()).intValue() > 0) {
                    HashMap map = new HashMap();
                    map.put("pre_search_id_list", PreSearchIdList.LIZIZ.toString());
                    return map;
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUc
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_after_locate"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (Intrinsics.areEqual(env.LIZLLL, Boolean.TRUE)) {
                    str = "true";
                } else {
                    str = "false";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_after_locate", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTq
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"anchor_item_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String strIsAnchor;
                String groupId;
                SearchEnterParam searchEnterParam;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchEnterParam searchEnterParam2 = env.LJIJI;
                if (searchEnterParam2 != null) {
                    strIsAnchor = searchEnterParam2.isAnchor();
                } else {
                    strIsAnchor = null;
                }
                if (!Intrinsics.areEqual(strIsAnchor, ProfileManager.VERSION) || (searchEnterParam = env.LJIJI) == null || (groupId = searchEnterParam.getGroupId()) == null) {
                    groupId = "";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("anchor_item_id", groupId));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUC
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"from_group_id", "from_author_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String authorId;
                String groupId;
                String groupId2;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (C0ZBW.LIZ(env.LJIILLIIL) && searchEnterParam != null && (groupId2 = searchEnterParam.getGroupId()) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_group_id", groupId2));
                }
                String str = "";
                if (searchEnterParam == null || (authorId = searchEnterParam.getAuthorId()) == null) {
                    authorId = "";
                }
                if (!SearchModifyFromGroupIdExperiment.LIZ() ? !(searchEnterParam == null || (groupId = searchEnterParam.getGroupId()) == null) : !(searchEnterParam == null || (groupId = searchEnterParam.getAwemeId()) == null)) {
                    str = groupId;
                }
                return MapsKt__MapsKt.mapOf(TuplesKt.to("from_group_id", str), TuplesKt.to("from_author_id", authorId));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTn
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"keyword"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_coin"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String searchFrom;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchResultParam searchResultParam = env.LJIJ;
                String str = (String) ((LinkedHashMap) dependParams).get("keyword");
                ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
                if (searchResultParam != null) {
                    searchFrom = searchResultParam.getSearchFrom();
                } else {
                    searchFrom = null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_coin", String.valueOf(iSearchGoldServiceLLLLZI.hasSearchCoinTask(searchResultParam, searchFrom, str) ? 1 : 0)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU2
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"tab_guide_extra"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Map<String, String> mapRemove;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                String str = env.LJIILLIIL;
                if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || str == null || (mapRemove = ((C1178320gex) ViewModelProviders.of(fragmentActivity).get(C1178320gex.class)).a.remove(str)) == null) {
                    return null;
                }
                SearchJson.LIZ.getClass();
                String strLJI = SearchJson.LJI(mapRemove);
                if (strLJI == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_guide_extra", strLJI));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUS
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_pull_refresh"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (env.LJII == NewRequestType.PULL_REFRESH) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_pull_refresh", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUB
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"life_groupon_track_param", "common_trans_info"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                NearbyPageType nearbyPageType;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String enterSearchFrom = null;
                if (!C0ZBW.LIZ(env.LJIILLIIL) && !Intrinsics.areEqual(env.LJIILLIIL, "general")) {
                    return null;
                }
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam != null) {
                    nearbyPageType = searchResultParam.nearbyPageType;
                } else {
                    nearbyPageType = null;
                }
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (searchEnterParam != null) {
                    enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                }
                HashMap map = new HashMap();
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                String strLJ = c2401111IsM.LJIJJLI().LJ(nearbyPageType);
                if (strLJ != null || (SearchPartShowResultClickOptEnable.LIZ() && nearbyPageType == null && SearchIdaptCardEnterFromSetting.LIZ(enterSearchFrom) && (strLJ = c2401111IsM.LJIJJLI().LJ(NearbyPageType.TAB_GROUP_BUY)) != null)) {
                    map.put("life_groupon_track_param", strLJ);
                }
                String strLIZLLL = c2401111IsM.LJIJJLI().LIZLLL(nearbyPageType);
                if (strLIZLLL == null) {
                    if (SearchPartShowResultClickOptEnable.LIZ() && nearbyPageType == null && SearchIdaptCardEnterFromSetting.LIZ(enterSearchFrom)) {
                        c2401111IsM.LJIJJLI().LIZLLL(NearbyPageType.TAB_GROUP_BUY);
                    }
                    return map;
                }
                map.put("common_trans_info", strLIZLLL);
                return map;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUb
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"need_filter_settings"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                int i;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String str = env.LJIILLIIL;
                if (str != null) {
                    i = !FilterSettingsModel.LIZLLL(str) ? 1 : 0;
                } else {
                    i = 0;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("need_filter_settings", String.valueOf(i)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTv
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"suggest_words_log_extra"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam != null && (str = searchResultParam.suggestWordsExtra) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("suggest_words_log_extra", str));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVF
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"params_to_engine"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r10, java.util.Map r11) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 243
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1172300gVF.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZDZ
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"hot_search"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String str = "0";
                if (C0ZBW.LIZ(env.LJIILLIIL)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hot_search", "0"));
                }
                Object obj = ((LinkedHashMap) dependParams).get("search_source");
                if (Intrinsics.areEqual(obj, "hot_search_section_search") || Intrinsics.areEqual(obj, "default_search_keyword")) {
                    str = ProfileManager.VERSION;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hot_search", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBZ
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"pre_general_search_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                FragmentActivity fragmentActivity;
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                NewRequestType newRequestType = env.LJII;
                if ((newRequestType != NewRequestType.FIRST_BRUSH && newRequestType != NewRequestType.PULL_REFRESH) || (fragmentActivity = env.LJIIZILJ) == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || (str = ((C0ZDW) ViewModelProviders.of(fragmentActivity).get(C0ZDW.class)).g) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_general_search_id", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUv
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"address_book_access"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ())));
                }
                C1178600gfP c1178600gfP = C1178600gfP.LIZ;
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                boolean zLIZ = C1178600gfP.LIZ(c1178600gfP.LIZJ(fragmentActivity));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isContactPermissionGranted: ");
                sb.append(zLIZ);
                sb.append(", context: ");
                sb.append(fragmentActivity);
                CachalotALog.LJ("LocationPermissionPerfOpt", StringBuilderCache.release(sb));
                if (zLIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "2";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("address_book_access", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVI
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"bcm_chain"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                NewRequestType newRequestType = env.LJII;
                if ((newRequestType != NewRequestType.FIRST_BRUSH && newRequestType != NewRequestType.PULL_REFRESH) || !SearchBcmChainSettings.LIZ() || (strLIZIZ = C1211500hWT.LIZIZ()) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bcm_chain", strLIZIZ));
            }
        });
        paramsCollector.LIZJ(SearchParamsProvider_ClientExtra.LIZIZ);
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBc
            public static Pair<Integer, Integer> LIZJ;

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_height", "client_width"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (LIZJ == null) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    LIZJ = new Pair<>(Integer.valueOf(UnitUtils.px2dp(ScreenUtils.getScreenWidth(applicationContext))), Integer.valueOf(UnitUtils.px2dp(ScreenUtils.getScreenHeight(applicationContext))));
                }
                Pair<Integer, Integer> pair = LIZJ;
                if (pair != null) {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("client_width", String.valueOf(pair.getFirst().intValue())), TuplesKt.to("client_height", String.valueOf(pair.getSecond().intValue())));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBd
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_history_need_store"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                Integer num = 1;
                if ((!C0ZBW.LIZ(env.LJIILLIIL) && env.LJII != NewRequestType.FIRST_BRUSH) || num == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("client_history_need_store", String.valueOf(num.intValue())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUM
            public static final float LIZJ;

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"device_score"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            static {
                float orUpdateDeviceScore;
                try {
                    orUpdateDeviceScore = DeviceScoreCacheManager.getOrUpdateDeviceScore();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.imp3.SearchParamsProvider_DeviceScore", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                    CachalotALog.LIZJ("SearchParamsProvider_DeviceScore", "Fail to getByteBenchDeviceScore", e);
                    EnsureManager.ensureNotReachHere(e, "Fail to getByteBenchDeviceScore");
                    orUpdateDeviceScore = -1.0f;
                }
                LIZJ = orUpdateDeviceScore;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("device_score", String.valueOf(LIZJ)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBL
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"disable_double_column"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("disable_double_column", String.valueOf(DisableDoubleColumnExperiment.LIZ())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUZ
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"disable_general_performance_opt_from_client"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C1171890gUa.LIZ) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("disable_general_performance_opt_from_client", ProfileManager.VERSION));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU6
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"disable_hotspot_new_card"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("disable_hotspot_new_card", String.valueOf(((Number) DisableNewHotSpotExperiment.LIZ.getValue()).intValue())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gV2
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"effect_sdk_version"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("effect_sdk_version", IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion()));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUt
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"enable_history"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C2397761Imx.LIZIZ.hasViewHistoryPermission()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enable_history", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBI
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"front_ad_first_showtime"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String frontAdFirstShowtime;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                NewRequestType newRequestType = env.LJII;
                if ((newRequestType != NewRequestType.LOAD_MORE && newRequestType != NewRequestType.PULL_REFRESH) || (frontAdFirstShowtime = SearchAdDataUtils.getFrontAdFirstShowtime()) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("front_ad_first_showtime", frontAdFirstShowtime));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBw
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"general_search_layout_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("general_search_layout_type", String.valueOf(MixMultiColumnExperiment.LIZ())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBF
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"goods_info_count", "goods_info_version"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                C881820Ybp c881820Ybp = C881810Ybo.LIZ;
                return MapsKt__MapsKt.mapOf(TuplesKt.to("goods_info_count", String.valueOf(c881820Ybp.LIZ())), TuplesKt.to("goods_info_version", String.valueOf(c881820Ybp.LIZJ())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUm
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"init_search_id", "init_search_keyword", "init_search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                HashMap map = null;
                if (fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                    C0ZDW c0zdwLIZ = C888640Ymp.LIZ(fragmentActivity);
                    map = new HashMap();
                    String str = c0zdwLIZ.f;
                    if (str != null) {
                        map.put("init_search_id", str);
                    }
                    String str2 = c0zdwLIZ.e;
                    if (str2 != null) {
                        map.put("init_search_keyword", str2);
                    }
                    String str3 = c0zdwLIZ.d;
                    if (str3 != null) {
                        map.put("init_search_source", str3);
                    }
                }
                return map;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTy
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"instant_address"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!Intrinsics.areEqual(env.LJIILLIIL, "life_service_video") && !Intrinsics.areEqual(env.LJIILLIIL, "life_service_live") && (str = env.LJIJJ) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("instant_address", str));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBh
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_accessibility"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C1199890hDk.LIZIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_accessibility", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBx
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_adapt_elder"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_adapt_elder", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUl
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_mute_status"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (MuteModeService.LIZIZ.LIZIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_mute_status", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTp
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_quality_style"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C860140Xhx.LIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_quality_style", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUH
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"large_font_mode"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("large_font_mode", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBE
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"load_more_ad_info"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                C890720YqB c890720YqBLJIIJJI;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII != NewRequestType.LOAD_MORE || (c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI()) == null || (strLIZJ = c890720YqBLJIIJJI.LIZJ()) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("load_more_ad_info", strLIZJ));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUu
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"location_permission", "location_access"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                C1178600gfP c1178600gfP = C1178600gfP.LIZ;
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                boolean zLIZIZ = C1178600gfP.LIZIZ(c1178600gfP.LIZJ(fragmentActivity));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isLocationPermissionGranted: ");
                sb.append(zLIZIZ);
                sb.append(", context: ");
                sb.append(fragmentActivity);
                CachalotALog.LJ("LocationPermissionPerfOpt", StringBuilderCache.release(sb));
                if (zLIZIZ) {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("location_permission", ProfileManager.VERSION), TuplesKt.to("location_access", ProfileManager.VERSION));
                }
                return MapsKt__MapsKt.mapOf(TuplesKt.to("location_permission", "0"), TuplesKt.to("location_access", "2"));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBg
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"music_format_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("music_format_type", SearchMusicFormatLuna.LIZ.getValue()));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUV
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"nearby_extra_data"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String strLLLLLLLLL;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII != NewRequestType.FIRST_BRUSH || (strLLLLLLLLL = C2401111IsM.LIZIZ.LLLLLLLLL()) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nearby_extra_data", strLLLLLLLLL));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUJ
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"no_trace_search_switch"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("no_trace_search_switch", C1IUN.LIZJ.w()));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZDa
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"pre_search_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII != NewRequestType.PULL_REFRESH || (str = C1176270gbe.LJIILLIIL) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("pre_search_id", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVG
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"previous_source", "previous_search_ts", "previous_search_query"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                C1172320gVH c1172320gVHLIZJ;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                NewRequestType newRequestType = env.LJII;
                if ((newRequestType == NewRequestType.FIRST_BRUSH || newRequestType == NewRequestType.PULL_REFRESH) && (c1172320gVHLIZJ = C1176270gbe.LIZJ()) != null) {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("previous_source", c1172320gVHLIZJ.LIZIZ), TuplesKt.to("previous_search_ts", String.valueOf(c1172320gVHLIZJ.LIZJ)), TuplesKt.to("previous_search_query", c1172320gVHLIZJ.LIZ));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBO
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"simplify_mix_card_data"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (SearchDslSimplify.LIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("simplify_mix_card_data", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBY
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"recent_items"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "homepage_search_result", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    strLIZ = "[]";
                } else {
                    NewRequestType newRequestType = env.LJII;
                    if ((newRequestType != NewRequestType.LOAD_MORE && newRequestType != NewRequestType.PULL_REFRESH) || (strLIZ = SearchMixOutFeedRankDepend.a.LIZ()) == null) {
                        return null;
                    }
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recent_items", strLIZ));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUF
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_session_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (TextUtils.equals(env.LJIILIIL, "search_in_hubble_feed")) {
                    if (env.LJFF != null) {
                        DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    } else {
                        DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_session_id", ""));
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_session_id", C1IUN.LIZJ.getSearchSessionId()));
            }
        });
        paramsCollector.LIZJ(SearchParamsProvider_ImageShrink.LIZIZ);
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUG
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"start_session"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (C1IUN.LIZJ.LLLZLL()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("start_session", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUR
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_scene", "token"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                SearchServiceToken searchServiceToken = env.LJIILJJIL;
                if (searchServiceToken != null) {
                    HashMap map = new HashMap();
                    if (Intrinsics.areEqual(searchServiceToken.LIZ, "search")) {
                        map.put("search_scene", "douyin_search");
                    }
                    map.put("token", searchServiceToken.LIZ);
                    return map;
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUP
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"query_correct_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Integer num;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                int iIntValue = 1;
                if (C0ZBW.LIZ(env.LJIILLIIL)) {
                    iIntValue = !Intrinsics.areEqual(((LinkedHashMap) dependParams).get("search_source"), "correct_word") ? 1 : 0;
                } else if (env.LJII == NewRequestType.FIRST_BRUSH) {
                    Object obj = ((LinkedHashMap) dependParams).get("search_source");
                    if (Intrinsics.areEqual(obj, "correct_word")) {
                        iIntValue = 0;
                    } else if (Intrinsics.areEqual(obj, "tab_search") && (num = env.LJIJJLI) != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    Integer num2 = env.LJIJJLI;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("query_correct_type", String.valueOf(iIntValue)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBD
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"keyword"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"double_column_mode", "double_column_mode_scene", "double_switch_to_single_times", "feed_tab_from", "previous_layout_type", "previous_input_keyword"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Boolean boolValueOf;
                MultiColumnViewModel multiColumnViewModel;
                Integer numValueOf;
                NextLiveData<Integer> nextLiveData;
                Integer value;
                String str;
                String value2;
                Integer numValueOf2;
                Integer value3;
                NextLiveData<Integer> nextLiveData2;
                String strCurrentShowTab;
                SearchEditTextViewModel searchEditTextViewModel;
                com.bytedance.ies.sdk.widgets.NextLiveData<String> nextLiveDataYk1;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (NewHubbleHomePageSearchPlan.LIZ()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("double_column_mode", "2");
                    return linkedHashMap;
                }
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam == null) {
                    return null;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                FilterOption filterOption = searchResultParam.getFilterOption();
                if (filterOption != null) {
                    boolValueOf = Boolean.valueOf(filterOption.hasSelection());
                } else {
                    boolValueOf = null;
                }
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                if (fragmentActivity != null) {
                    multiColumnViewModel = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class);
                } else {
                    multiColumnViewModel = null;
                }
                if (((Number) PadSearchColumnSwitchTypeExp.LIZ.getValue()).intValue() == 1 && SearchAutoMultiColumnExperiment.LIZ() && C1211300hW9.LIZLLL()) {
                    SearchRequestTrigger searchRequestTrigger = env.LIZ;
                    if (searchRequestTrigger != SearchRequestTrigger.SWITCH_COLUMN_TYPE && searchRequestTrigger != SearchRequestTrigger.LOAD_MORE && searchRequestTrigger != SearchRequestTrigger.INNER_LOAD_MORE) {
                        numValueOf = 2;
                    } else {
                        numValueOf = Integer.valueOf(searchResultParam.getDoubleColumnMode());
                    }
                } else {
                    String searchSource = searchResultParam.getSearchSource();
                    if (searchSource != null && searchSource.equals("tab_search") && multiColumnViewModel != null && (nextLiveData = multiColumnViewModel.b) != null && (value = nextLiveData.getValue()) != null) {
                        searchResultParam.setDoubleColumnMode(value.intValue());
                    }
                    numValueOf = Integer.valueOf(searchResultParam.getDoubleColumnMode());
                }
                FragmentActivity fragmentActivity2 = env.LJIIZILJ;
                String str2 = (String) ((LinkedHashMap) dependParams).get("keyword");
                NewRequestType newRequestType = env.LJII;
                if (multiColumnViewModel == null || (str = multiColumnViewModel.i) == null) {
                    str = "";
                }
                linkedHashMap2.put("previous_input_keyword", str);
                if (fragmentActivity2 == null || (searchEditTextViewModel = (SearchEditTextViewModel) ViewModelProviders.of(fragmentActivity2).get(SearchEditTextViewModel.class)) == null || (nextLiveDataYk1 = searchEditTextViewModel.Yk1()) == null || (value2 = nextLiveDataYk1.getValue()) == null) {
                    value2 = "";
                }
                if (SearchDoubleColumnGsRsFeatureExp.LIZIZ && fragmentActivity2 != null) {
                    if (multiColumnViewModel != null) {
                        boolean zZk1 = multiColumnViewModel.Zk1(searchResultParam);
                        if (CollectionsKt___CollectionsKt.contains(multiColumnViewModel.k, searchResultParam.getSearchSource()) && TextUtils.equals(value2, multiColumnViewModel.j)) {
                            searchResultParam.setDoubleColumnModeScene(searchResultParam.getSearchSource());
                        } else if (!zZk1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[updateDoubleColumnModeScene] 非GS rs 下复搜或者手动单双列切换场景 ");
                            sb.append(searchResultParam.getSearchSource());
                            C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb));
                            searchResultParam.setDoubleColumnModeScene("");
                        } else if (TextUtils.equals(searchResultParam.getSearchSource(), "guide_search")) {
                            C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] GS场景");
                            searchResultParam.setDoubleColumnModeScene("guide_search");
                        } else if (!TextUtils.equals(searchResultParam.getSearchSource(), "switch_column_type") && !TextUtils.equals(searchResultParam.getSearchSource(), "back_to_single_column")) {
                            if (newRequestType == NewRequestType.PULL_REFRESH) {
                                C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 下拉刷新场景");
                                searchResultParam.setDoubleColumnModeScene("pull_fresh");
                            } else if (TextUtils.equals(searchResultParam.getSearchSource(), "tab_search")) {
                                C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 筛选场景");
                                searchResultParam.setDoubleColumnModeScene("tab_search");
                            } else {
                                C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 复搜场景");
                                searchResultParam.setDoubleColumnModeScene("normal_search");
                            }
                        } else {
                            C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 切换单双列场景，server无需读此字段，对齐iOS传值，避免理解有歧义");
                            searchResultParam.setDoubleColumnModeScene(searchResultParam.getSearchSource());
                        }
                        searchResultParam.setDoubleSingleSwitchTimes(multiColumnViewModel.el1());
                        numValueOf2 = Integer.valueOf(multiColumnViewModel.el1());
                    }
                    numValueOf2 = null;
                } else {
                    if (multiColumnViewModel != null) {
                        if (!multiColumnViewModel.Yk1(str2)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[updateDoubleColumnModeScene] 非复搜或者手动单双列切换场景 ");
                            sb2.append(searchResultParam.getSearchSource());
                            C1181120gjT.LIZ("MultiColumnViewModel", StringBuilderCache.release(sb2));
                            searchResultParam.setDoubleColumnModeScene("");
                        } else if (!TextUtils.equals(searchResultParam.getSearchSource(), "switch_column_type") && !TextUtils.equals(searchResultParam.getSearchSource(), "back_to_single_column")) {
                            if (newRequestType == NewRequestType.PULL_REFRESH) {
                                C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 下拉刷新场景");
                                searchResultParam.setDoubleColumnModeScene("pull_fresh");
                            } else if (TextUtils.equals(searchResultParam.getSearchSource(), "tab_search")) {
                                C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 筛选场景");
                                searchResultParam.setDoubleColumnModeScene("tab_search");
                            } else {
                                C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 复搜场景");
                                searchResultParam.setDoubleColumnModeScene("normal_search");
                            }
                        } else {
                            C1181120gjT.LIZ("MultiColumnViewModel", "[updateDoubleColumnModeScene] 切换单双列场景，server无需读此字段，对齐iOS传值，避免理解有歧义");
                            searchResultParam.setDoubleColumnModeScene(searchResultParam.getSearchSource());
                        }
                        searchResultParam.setDoubleSingleSwitchTimes(multiColumnViewModel.el1());
                        numValueOf2 = Integer.valueOf(multiColumnViewModel.el1());
                    }
                    numValueOf2 = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[getParams] doubleSingleSwitchTimes:");
                sb3.append(numValueOf2);
                C1181120gjT.LIZ("SearchParamsProvider_DoubleColumnMode", StringBuilderCache.release(sb3));
                String doubleColumnModeScene = searchResultParam.getDoubleColumnModeScene();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[getParams] doubleColumnMode:");
                sb4.append(numValueOf);
                sb4.append(" doubleColumnModeScene:");
                sb4.append(doubleColumnModeScene);
                sb4.append(" hasSelection:");
                sb4.append(boolValueOf);
                C1181120gjT.LIZ("SearchParamsProvider_DoubleColumnMode", StringBuilderCache.release(sb4));
                linkedHashMap2.put("double_column_mode", numValueOf.toString());
                if (doubleColumnModeScene != null) {
                    linkedHashMap2.put("double_column_mode_scene", doubleColumnModeScene);
                }
                GlobalDoodleConfig globalDoodleConfig = env.LJJIIJ;
                if (globalDoodleConfig != null) {
                    value3 = Integer.valueOf(globalDoodleConfig.getDoubleColumnButtonStyle());
                } else if (multiColumnViewModel != null && (nextLiveData2 = multiColumnViewModel.b) != null) {
                    value3 = nextLiveData2.getValue();
                } else {
                    value3 = null;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[getParams] doubleColumn:");
                sb5.append(value3);
                C1181120gjT.LIZ("SearchParamsProvider_DoubleColumnMode", StringBuilderCache.release(sb5));
                linkedHashMap2.put("double_switch_to_single_times", String.valueOf(numValueOf2));
                linkedHashMap2.put("previous_layout_type", String.valueOf(value3));
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
                    return linkedHashMap2;
                }
                searchResultParam.setFeedTabFrom(strCurrentShowTab);
                linkedHashMap2.put("feed_tab_from", strCurrentShowTab);
                return linkedHashMap2;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUz
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"lynx_ssr_props"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) throws JSONException {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                JSONObject jSONObject = new JSONObject();
                if (PadCommonServiceImpl.LIZJ().isPad()) {
                    str = "android_pad";
                } else {
                    str = "android";
                }
                jSONObject.put("devicePlatform", str);
                jSONObject.put("screenWidth", UIUtils.px2dip(applicationContext, UIUtils.getScreenWidth(applicationContext)));
                jSONObject.put("screenHeight", UIUtils.px2dip(applicationContext, UIUtils.getScreenHeight(applicationContext)));
                jSONObject.put("fontScale", Float.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lynx_ssr_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTm
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_server_params"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String clientServerParams;
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (searchEnterParam != null) {
                    clientServerParams = searchEnterParam.getClientServerParams();
                } else {
                    clientServerParams = null;
                }
                if (C1020003s3.LIZIZ(clientServerParams) && (fragmentActivity = env.LJIIZILJ) != null) {
                    clientServerParams = ((C1178160geh) ViewModelProviders.of(fragmentActivity).get(C1178160geh.class)).f;
                }
                if (clientServerParams == null || C1020003s3.LIZIZ(clientServerParams)) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("client_server_params", clientServerParams));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTw
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_server_pass_for_once"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String clientServerPassForOnce;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam == null || (clientServerPassForOnce = searchResultParam.getClientServerPassForOnce()) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("client_server_pass_for_once", clientServerPassForOnce));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTu
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"hit_cachalot"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("hit_cachalot", ProfileManager.VERSION));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZCV
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"keyword"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_empty_search"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                Object obj = ((LinkedHashMap) dependParams).get("keyword");
                C1164630gIs c1164630gIsLJIJI = C1168140gOX.LJIJI(env.LJIIZILJ);
                if (SearchPoiResultActivtyIndependenceExp.INSTANCE.isOpen()) {
                    if (Intrinsics.areEqual(C1168140gOX.LJIJJ(env.LJIJI), obj) && !c1164630gIsLJIJI.d) {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_empty_search", ProfileManager.VERSION));
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_empty_search", "0"));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBT
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_from_life_7page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (SearchPartShowCheckHelper.INSTANCE.fromLife7Page(env.LJIJI)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_from_life_7page", ProfileManager.VERSION));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBb
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_part_show_status"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                boolean z;
                Map<String, String> lifeLogicExtra;
                String str;
                int iHashCode;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                ShowState showStateInvoke = null;
                if (!SearchPartShowCheckHelper.INSTANCE.fromLife7Page(env.LJIJI)) {
                    return null;
                }
                SearchEnterParam searchEnterParam = env.LJIJI;
                int i = 0;
                int i2 = 1;
                if (searchEnterParam != null && (lifeLogicExtra = searchEnterParam.getLifeLogicExtra()) != null && (str = lifeLogicExtra.get("search_scene")) != null && ((iHashCode = str.hashCode()) == -1465004183 ? str.equals("fullpage_search") : iHashCode == -105915314 ? str.equals("fullpage_search_to_detailpage") : iHashCode == 461392121 && str.equals("searchbar_to_fullpage_search"))) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_part_show_status", ProfileManager.VERSION));
                }
                C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(env.LJIIZILJ);
                if (c1163530gH6LIZ != null) {
                    Function0<? extends ShowState> function0 = c1163530gH6LIZ.g;
                    if (function0 != null) {
                        showStateInvoke = function0.invoke();
                    }
                    if (showStateInvoke == ShowState.STATE_PART) {
                        i = 1;
                    }
                    i2 = i;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_part_show_status", String.valueOf(i2)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTg
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"life_channel"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String strLJIL = C1168140gOX.LJIL(env.LJIJI);
                if (strLJIL != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_channel", strLJIL));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTh
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"life_theme"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C1168140gOX.LJJII(env.LJIJI)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_theme", "light"));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTi
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"mall_city_code"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String lifeHomepageFreshType;
                String intermediatePageParams;
                String str;
                Map<String, String> linkedHashMap;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String str2 = env.LJIL;
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mall_city_code", str2));
                }
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (searchEnterParam != null) {
                    lifeHomepageFreshType = searchEnterParam.getLifeHomepageFreshType();
                } else {
                    lifeHomepageFreshType = null;
                }
                if (!TextUtils.isEmpty(lifeHomepageFreshType)) {
                    INearbyDataProvider nearbyDataProvider = NearbyServiceImpl.LIZIZ().getNearbyDataProvider();
                    if (nearbyDataProvider == null || (linkedHashMap = nearbyDataProvider.getDataForSearch(lifeHomepageFreshType)) == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    String str3 = linkedHashMap.get("poi_city");
                    if (str3 != null && !TextUtils.isEmpty(str3)) {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mall_city_code", str3));
                    }
                }
                SearchEnterParam searchEnterParam2 = env.LJIJI;
                if (searchEnterParam2 == null || (intermediatePageParams = searchEnterParam2.getIntermediatePageParams()) == null || intermediatePageParams.length() <= 0 || (str = (String) ((LinkedHashMap) C02JM.LIZ(intermediatePageParams)).get("poi_city")) == null || TextUtils.isEmpty(str)) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mall_city_code", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTf
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"origin_enter_from"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String str = "life_channel";
                if (SearchPartShowCheckHelper.INSTANCE.fromLife7Page(env.LJIJI)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("origin_enter_from", "life_channel"));
                }
                SearchEnterParam searchEnterParam = env.LJIJI;
                String lifeHomepageFreshType = null;
                if (searchEnterParam != null) {
                    lifeHomepageFreshType = searchEnterParam.getLifeHomepageFreshType();
                }
                if (!Intrinsics.areEqual(lifeHomepageFreshType, "life")) {
                    if (Intrinsics.areEqual(lifeHomepageFreshType, "full")) {
                        str = "local_channel";
                    } else {
                        str = "";
                    }
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("origin_enter_from", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU7
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"realtime_user_actions"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!((Boolean) SearchAddRealtimeUserActionsExp.LIZ.getValue()).booleanValue() || !C1168140gOX.LJIILJJIL(env.LJIJI)) {
                    return null;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                try {
                    BuildersKt__BuildersKt.runBlocking$default(null, new SearchParamsProvider_RealtimeUserActions$getPoiRealtimeUserActions$1(objectRef, null), 1, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.imp3.p.SearchParamsProvider_RealtimeUserActions", "getPoiRealtimeUserActions", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                T t2 = objectRef.element;
                if (t2 == 0) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("realtime_user_actions", t2));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTl
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"sale_channel"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String saleChannel;
                String lifeHomepageFreshType;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (searchEnterParam != null) {
                    saleChannel = searchEnterParam.getSaleChannel();
                } else {
                    saleChannel = null;
                }
                SearchEnterParam searchEnterParam2 = env.LJIJI;
                if (searchEnterParam2 != null) {
                    lifeHomepageFreshType = searchEnterParam2.getLifeHomepageFreshType();
                } else {
                    lifeHomepageFreshType = null;
                }
                if (TextUtils.isEmpty(saleChannel) && !TextUtils.isEmpty(lifeHomepageFreshType)) {
                    Map<String, String> dataForSearch = NearbyServiceImpl.LIZIZ().getNearbyDataProvider().getDataForSearch(lifeHomepageFreshType);
                    if (dataForSearch == null) {
                        dataForSearch = new LinkedHashMap<>();
                    }
                    saleChannel = dataForSearch.get("sale_channel");
                }
                if (saleChannel == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sale_channel", saleChannel));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBQ
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_channel"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"poi", "life_service_video", "life_service_live"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                String str = env.LJIILLIIL;
                if (Intrinsics.areEqual(str, "life_service_live")) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_channel", "aweme_lifeservice_live"));
                }
                if (Intrinsics.areEqual(str, "life_service_video")) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_channel", "aweme_lifeservice_video"));
                }
                if (C1168140gOX.LJIILJJIL(env.LJIJI)) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_channel", "aweme_lifeservice_mall"));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBK
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"session_first_search"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (Intrinsics.areEqual(env.LJJ, Boolean.TRUE)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("session_first_search", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU4
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"sort_params"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                ContentFilterResultParam contentFilterResultParam;
                String sortParams;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam != null && (contentFilterResultParam = searchResultParam.getContentFilterResultParam()) != null && (sortParams = contentFilterResultParam.getSortParams()) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sort_params", sortParams));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBe
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source", "poi"));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBJ
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"target_poi_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                C1178820gfl c1178820gfl;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                if (fragmentActivity != null && (c1178820gfl = (C1178820gfl) ViewModelProviders.of(fragmentActivity).get(C1178820gfl.class)) != null) {
                    str = c1178820gfl.a;
                } else {
                    str = null;
                }
                Object obj = ((LinkedHashMap) dependParams).get("search_source");
                if ((!Intrinsics.areEqual(obj, "tab_search") && !Intrinsics.areEqual(obj, "click_mall_filter")) || str == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("target_poi_id", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUX
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"video_tab_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"life_service_video"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("video_tab_type", "cachalot"));
            }
        });
        paramsCollector.LIZJ(SearchParamsProvider_AutoMultiColumn.LIZIZ);
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBR
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"middle_tab_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!C1168140gOX.LJIILJJIL(env.LJIJI)) {
                    Map<String, C0ZDI> map = C1163810gHY.LIZ;
                    String strLIZIZ = C1162890gG4.LIZIZ(env.LJIIZILJ);
                    SearchMiddlePageInfo.Companion.getClass();
                    if (Intrinsics.areEqual(strLIZIZ, SearchMiddlePageInfo.POI_TAB_SCENE)) {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("middle_tab_type", "poi"));
                    }
                    return null;
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUT
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"send_back_list"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                List<String> list;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII == NewRequestType.PULL_REFRESH && (list = env.LJJIIZ) != null) {
                    SearchJson.LIZ.getClass();
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("send_back_list", SearchJson.LJI(list)));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBN
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"backtrace"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                JsonElement jsonElement;
                String asString;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                JsonObject jsonObject = env.LJJIIJZLJL;
                if (jsonObject != null && (jsonElement = jsonObject.get("backtrace")) != null && (asString = jsonElement.getAsString()) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("backtrace", asString));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBM
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_challenge_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                int asInt;
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII != NewRequestType.PULL_REFRESH) {
                    return null;
                }
                JsonObject jsonObject = env.LJJIIJZLJL;
                if (jsonObject != null && (jsonElement = jsonObject.get("is_challenge_page")) != null) {
                    asInt = jsonElement.getAsInt();
                } else {
                    asInt = 0;
                }
                Integer numValueOf = Integer.valueOf(asInt);
                if (numValueOf == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_challenge_page", String.valueOf(numValueOf.intValue())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUU
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZIZ;
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi", "homepage_search_result"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII == NewRequestType.LOAD_MORE) {
                    Map<String, String> map = env.LJJIFFI;
                    if (map == null) {
                        return env.LJJI;
                    }
                    return map;
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBG
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"double_column_experience_optimize"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", UGCMonitor.TYPE_VIDEO};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("double_column_experience_optimize", String.valueOf(DoubleColumnExperienceOptimize.LIZ())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBU
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_double_column_left"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                int isDoubleColumnLeft;
                GlobalDoodleConfig globalDoodleConfig;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!C0ZBW.LIZ(env.LJIILLIIL) && env.LJII == NewRequestType.LOAD_MORE && (globalDoodleConfig = env.LJJIIJ) != null) {
                    isDoubleColumnLeft = globalDoodleConfig.getIsDoubleColumnLeft();
                } else {
                    isDoubleColumnLeft = 0;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_double_column_left", String.valueOf(isDoubleColumnLeft)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBV
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"extra_server_client_params"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "life_service_video", "life_service_live", "poi"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                GlobalDoodleConfig globalDoodleConfig;
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!C0ZBW.LIZ(env.LJIILLIIL) && env.LJII == NewRequestType.LOAD_MORE && (globalDoodleConfig = env.LJJIIJ) != null && (str = globalDoodleConfig.extraServerClientParams) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("extra_server_client_params", str));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTo
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_pass_params"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "poi", "life_service_live", "life_service_video"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String jSONString;
                String jSONString2;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                Map<String, String> map = env.LJJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[doRequest.getPassThroughParams] result: ");
                if (map != null) {
                    jSONString = FormatExtensionKtKt.toJSONString(map);
                } else {
                    jSONString = null;
                }
                sb.append(jSONString);
                C1181120gjT.LIZ("PassThrough", StringBuilderCache.release(sb));
                if (map == null || (jSONString2 = FormatExtensionKtKt.toJSONString(map)) == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_pass_params", jSONString2));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUN
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZIZ;
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String jSONString;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                Map<String, String> map = env.LJJIII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[doRequest.getRawRequestParams] result: ");
                if (map != null) {
                    jSONString = FormatExtensionKtKt.toJSONString(map);
                } else {
                    jSONString = null;
                }
                sb.append(jSONString);
                C1181120gjT.LIZ("RawRequest", StringBuilderCache.release(sb));
                return map;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUh
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"search_source"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"client_prefetch_type", "prefetch_id", "prefetch_ack_timeout"};
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
            @Override // X.InterfaceC1172110gUw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZIZ(X.C1172020gUn r7, java.util.Map r8) {
                /*
                    r6 = this;
                    java.lang.String r0 = "env"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "dependParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r5 = r7.LJ
                    java.lang.String r4 = r7.LJFF
                    r1 = 0
                    if (r5 == 0) goto L8b
                    if (r4 == 0) goto L8b
                    java.lang.String r0 = "search_source"
                    java.util.LinkedHashMap r8 = (java.util.LinkedHashMap) r8
                    java.lang.Object r2 = r8.get(r0)
                    if (r2 != 0) goto L1f
                    java.lang.String r2 = ""
                L1f:
                    java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Integer>>> r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictRequestAckTimeoutExperiment.LIZ
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchPredictRequestAckTimeoutExperiment.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    java.util.Map r0 = (java.util.Map) r0
                    java.lang.Object r3 = r0.get(r5)
                    boolean r0 = r3 instanceof java.util.Map
                    if (r0 == 0) goto L8c
                    java.util.Map r3 = (java.util.Map) r3
                    if (r3 == 0) goto L8c
                    java.lang.Object r2 = r3.get(r2)
                    if (r2 != 0) goto L41
                    java.lang.String r0 = "default"
                    java.lang.Object r2 = r3.get(r0)
                L41:
                    boolean r0 = r2 instanceof java.util.Map
                    if (r0 == 0) goto L4f
                    java.util.Map r2 = (java.util.Map) r2
                    if (r2 == 0) goto L4f
                    java.lang.String r0 = "server"
                    java.lang.Object r1 = r2.get(r0)
                L4f:
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L8c
                    java.lang.Number r1 = (java.lang.Number) r1
                    if (r1 == 0) goto L8c
                    int r0 = r1.intValue()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    if (r0 == 0) goto L8c
                    int r0 = r0.intValue()
                L65:
                    java.lang.String r3 = java.lang.String.valueOf(r0)
                    r0 = 3
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    java.lang.String r0 = "client_prefetch_type"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r5)
                    r0 = 0
                    r2[r0] = r1
                    java.lang.String r0 = "prefetch_id"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
                    r0 = 1
                    r2[r0] = r1
                    java.lang.String r0 = "prefetch_ack_timeout"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
                    r0 = 2
                    r2[r0] = r1
                    java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
                L8b:
                    return r1
                L8c:
                    r0 = 7
                    goto L65
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1171960gUh.LIZIZ(X.0gUn, java.util.Map):java.util.Map");
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVV
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_album_style", "avoid_user_chapter", "enable_ai_head_tab"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                return MapsKt__MapsKt.mapOf(TuplesKt.to("search_album_style", String.valueOf(SearchAlbumStyleAB.LIZIZ())), TuplesKt.to("avoid_user_chapter", String.valueOf(((Number) AvoidUserChapter.LIZ.getValue()).intValue())), TuplesKt.to("enable_ai_head_tab", String.valueOf(((Number) EnableSearchAiLeftTab.LIZ.getValue()).intValue())));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVX
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"mall_source_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "goods"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String string;
                IHybridECSdkService hybridECSdkService;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService == null || (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) == null || (string = Integer.valueOf(hybridECSdkService.getHomePageMallSource()).toString()) == null) {
                    string = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mall_source_type", string));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUe
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"template_extra_info"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                String strLIZ;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (TextUtils.equals(env.LJIILIIL, "homepage_search_result")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (C893360YuR.LIZ() && (str = env.LJIILLIIL) != null && (strLIZ = SearchLynxCardTemplateDowngradeConfig.LIZ(str)) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("template_extra_info", strLIZ));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTt
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"dy_tab_adjust"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                SearchEnterParam searchEnterParam;
                String dyTabAdjust;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!DynamicTabCombineExp.LIZ() || (searchEnterParam = env.LJIJI) == null || (dyTabAdjust = searchEnterParam.getDyTabAdjust()) == null || dyTabAdjust.length() <= 0) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("dy_tab_adjust", dyTabAdjust));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTr
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"fixed_tab_map"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) throws JSONException {
                String searchStyle;
                String fixedTabMap;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!DynamicTabCombineExp.LIZ()) {
                    return null;
                }
                SearchEnterParam searchEnterParam = env.LJIJI;
                if (searchEnterParam != null) {
                    searchStyle = searchEnterParam.getSearchStyle();
                } else {
                    searchStyle = null;
                }
                if (C1168140gOX.LJIIIIZZ(searchStyle)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("2", "experience");
                    fixedTabMap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    SearchEnterParam searchEnterParam2 = env.LJIJI;
                    if (searchEnterParam2 == null) {
                        return null;
                    }
                    fixedTabMap = searchEnterParam2.getFixedTabMap();
                }
                if (fixedTabMap == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("fixed_tab_map", fixedTabMap));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU9
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"exit_guide_id_list"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (DynamicTabCombineExp.LIZ()) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("exit_guide_id_list", TabGuideHelper.LIZIZ(false).toString()));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTs
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"dynamic_tab_combine"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (DynamicTabCombineExp.LIZ()) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("dynamic_tab_combine", ProfileManager.VERSION));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUs
            @Override // X.AbstractC1172060gUr, X.InterfaceC1172110gUw
            public final String[] LIZ() {
                return new String[]{"from_group_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"afterfeed_play_progress", "afterfeed_video_id", "afterfeed_item_id"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                boolean z;
                long j;
                Video video;
                VideoUrlModel playAddr;
                String uri;
                PlayProgressStruct playProgressStruct;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (((Number) AfterFeedParamsSettings.LIZ.getValue()).intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Aweme awemeById = null;
                if (!z) {
                    return null;
                }
                String str = (String) ((LinkedHashMap) dependParams).get("from_group_id");
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) != null && (playProgressStruct = awemeById.playProgress) != null) {
                    j = playProgressStruct.playProgress;
                } else {
                    j = 0;
                }
                long j2 = j / 1000;
                if (awemeById != null && (video = awemeById.getVideo()) != null && (playAddr = video.getPlayAddr()) != null && (uri = playAddr.getUri()) != null) {
                    str2 = uri;
                }
                return MapsKt__MapsKt.mapOf(TuplesKt.to("afterfeed_play_progress", String.valueOf(j2)), TuplesKt.to("afterfeed_video_id", str2), TuplesKt.to("afterfeed_item_id", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBP
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"ai_search_impression_server_log"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                FragmentActivity fragmentActivity = env.LJIIZILJ;
                if (fragmentActivity != null) {
                    C888790Yn4 c888790Yn4 = (C888790Yn4) ViewModelProviders.of(fragmentActivity).get(C888790Yn4.class);
                    String str = env.LJIILLIIL;
                    if (str != null) {
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ai_search_impression_server_log", c888790Yn4.Yk1(str).toString()));
                    }
                    return null;
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gVY
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"history_search_query"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"homepage_search_result"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) throws JSONException {
                boolean z;
                JSONArray jSONArray;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                int iIntValue = ((Number) SearchAppDualLinesSettings.LIZ.getValue()).intValue();
                C1IUN c1iun = C1IUN.LIZJ;
                int i = 0;
                if (c1iun.LLJI() != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || iIntValue <= 0) {
                    return null;
                }
                JSONArray jSONArrayLLJI = c1iun.LLJI();
                Intrinsics.checkNotNull(jSONArrayLLJI);
                if (iIntValue >= jSONArrayLLJI.length()) {
                    iIntValue = jSONArrayLLJI.length();
                }
                new JSONArray();
                if (jSONArrayLLJI.length() != 0 && iIntValue > 0) {
                    jSONArray = new JSONArray();
                    do {
                        JSONObject jSONObject = new JSONObject();
                        Object obj = jSONArrayLLJI.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj;
                        jSONObject.put("time", jSONObject2.optLong("timeStamp"));
                        jSONObject.put("query", jSONObject2.optString("word"));
                        jSONArray.put(i, jSONObject.put("type", jSONObject2.optString("type")));
                        i++;
                    } while (i < iIntValue);
                } else {
                    jSONArray = new JSONArray();
                }
                String string = GsonProtectorUtils.parse(new JsonParser(), jSONArray.toString()).getAsJsonArray().toString();
                if (string == null) {
                    return null;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("history_search_query", string));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUW
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"biz_config_priority_in_deep_mode"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (env.LJII != NewRequestType.LOAD_MORE && C227900na.LIZ) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("biz_config_priority_in_deep_mode", ProfileManager.VERSION));
                }
                return MapsKt__MapsKt.emptyMap();
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUA
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"ai_search_deepmode"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general", "search_in_hubble_feed", "search_in_hubble_result_page", "fullpage_general"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (NewHubbleHomePageSearchPlan.LIZ()) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ai_search_deepmode", String.valueOf(env.LJJIIZI)));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTk
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"enter_page_type"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String enterPageType;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                SearchResultParam searchResultParam = env.LJIJ;
                if (searchResultParam != null && (enterPageType = searchResultParam.getEnterPageType()) != null) {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_page_type", enterPageType));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUf
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"image_uri", "image_width", "image_height", "need_chunk"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                UrlModel urlModel = env.LJJIJIIJI;
                if (urlModel == null) {
                    return null;
                }
                Pair[] pairArr = new Pair[4];
                String uri = urlModel.getUri();
                if (uri == null) {
                    uri = "";
                }
                pairArr[0] = TuplesKt.to("image_uri", uri);
                pairArr[1] = TuplesKt.to("image_width", urlModel.getWidth().toString());
                pairArr[2] = TuplesKt.to("image_height", urlModel.getHeight().toString());
                pairArr[3] = TuplesKt.to("need_chunk", "0");
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU0
            public static final Map<String, String> LIZJ = new LinkedHashMap();

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"new_search_framework_params"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                String searchSessionId;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (Intrinsics.areEqual(env.LIZLLL(), "search_in_hubble_feed")) {
                    str = "recommend_feed";
                } else {
                    str = "search_new_result_page";
                }
                linkedHashMap.put("new_search_framework_page", str);
                Map<String, String> map = LIZJ;
                Object obj = ((LinkedHashMap) map).get(env.LIZLLL());
                if (TextUtils.equals(env.LIZLLL(), "search_in_hubble_feed")) {
                    if (env.LJFF != null) {
                        DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    } else {
                        DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    }
                    searchSessionId = null;
                } else {
                    searchSessionId = C1IUN.LIZJ.getSearchSessionId();
                }
                linkedHashMap.put("is_new_session", Integer.valueOf(!Intrinsics.areEqual(obj, searchSessionId) ? 1 : 0));
                if (env.LJFF == null && searchSessionId != null) {
                    map.put(env.LIZLLL(), searchSessionId);
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("new_search_framework_params", FormatExtensionKtKt.toJSONString(linkedHashMap)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTz
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"history_search_log"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"search_in_hubble_feed", "search_in_hubble_result_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                int size;
                int size2;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                if (Intrinsics.areEqual(env.LIZLLL(), "search_in_hubble_feed")) {
                    DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    if (env.LJFF == null) {
                        size2 = listEmptyList.size() - 1;
                    } else {
                        size2 = listEmptyList.size();
                    }
                    if (env.LJFF != null) {
                        DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    } else {
                        while (i < size2) {
                            arrayList.add(listEmptyList.get(i));
                            i++;
                        }
                    }
                } else {
                    DefaultHubbleSearchServiceImpl.LJIIL().LJIIJ();
                    List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    if (env.LJFF == null) {
                        size = listEmptyList2.size() - 1;
                    } else {
                        size = listEmptyList2.size();
                    }
                    while (i < size) {
                        arrayList.add(((SearchData) listEmptyList2.get(i)).getKeyword());
                        i++;
                    }
                }
                linkedHashMap.put("history_query", arrayList);
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("history_search_log", FormatExtensionKtKt.toJSONString(linkedHashMap)));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUi
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"ai_chat_original_page"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"search_hash", "author_uid", "layout_style", "ai_chat_message_use_native", "need_integration_card", "is_new_framework_v2", "is_hubble_show_double_column"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!TextUtils.equals(env.LJIILIIL, "ai_chat_original_page")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                String str = env.LJJIJIL;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = env.LJJIJL;
                if (str3 != null) {
                    str2 = str3;
                }
                String str4 = env.LJJIJLIJ;
                if (str4 == null) {
                    str4 = "im_style";
                }
                String str5 = env.LJJJIL;
                String str6 = "0";
                if (str5 == null) {
                    str5 = "0";
                }
                String str7 = env.LJJJJ;
                if (str7 != null) {
                    str6 = str7;
                }
                return MapsKt__MapsKt.mapOf(TuplesKt.to("search_hash", str), TuplesKt.to("author_uid", str2), TuplesKt.to("layout_style", str4), TuplesKt.to("ai_chat_message_use_native", str5), TuplesKt.to("need_integration_card", ProfileManager.VERSION), TuplesKt.to("is_new_framework_v2", str6), TuplesKt.to("is_hubble_show_double_column", env.LJJIZ));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gU1
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"is_new_search_history_framework"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"search_in_hubble_result_page", "search_in_hubble_feed"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (!TextUtils.equals(env.LJIILIIL, "search_in_hubble_result_page") && !TextUtils.equals(env.LJIILIIL, "search_in_hubble_feed")) {
                    return MapsKt__MapsKt.emptyMap();
                }
                Integer num = env.LJJJJL;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_new_search_history_framework", String.valueOf(iIntValue)));
            }
        });
        Set services = ServiceManager.get().getServices(IParamCollectorRegistry.class);
        if (services != null) {
            Iterator it = services.iterator();
            while (it.hasNext()) {
                ((IParamCollectorRegistry) it.next()).LIZ(paramsCollector);
            }
        }
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZBH
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"inner_abstract_ai_bot"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (GeneralSearchAiRefineExp.LIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("inner_abstract_ai_bot", str));
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gTj
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"force_use_ai"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String string;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (C1163010gGG.LIZIZ(env.LJIJI)) {
                    SearchResultParam searchResultParam = env.LJIJ;
                    if (searchResultParam == null || (string = Integer.valueOf(searchResultParam.getDeepThink()).toString()) == null) {
                        string = "";
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("force_use_ai", string));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0ZIB
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"show_ai_head_tab"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                return new String[]{"general"};
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                FragmentActivity fragmentActivity;
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (EnableSearchAiLeftTab.LIZ() && (fragmentActivity = env.LJIIZILJ) != null) {
                    if (C1168140gOX.LJIIJ(fragmentActivity) && !ComplianceServiceProvider.businessService().isGuestMode()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_ai_head_tab", str));
                }
                return null;
            }
        });
        paramsCollector.LIZJ(new AbstractC1172060gUr() { // from class: X.0gUd
            @Override // X.InterfaceC1172110gUw
            public final String[] LIZJ() {
                return new String[]{"vlm_config"};
            }

            @Override // X.InterfaceC1172110gUw
            public final String[] LIZLLL() {
                InterfaceC1172110gUw.LIZ.getClass();
                return C1171770gUO.LIZJ;
            }

            @Override // X.InterfaceC1172110gUw
            public final Map LIZIZ(C1172020gUn env, Map dependParams) {
                String str;
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(dependParams, "dependParams");
                if (SearchAbstractPanelVlmExp.LIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("vlm_config", str));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02ec A[Catch: Exception -> 0x030b, TryCatch #0 {Exception -> 0x030b, blocks: (B:247:0x02ec, B:248:0x02f1, B:250:0x0303, B:244:0x02e0, B:246:0x02e6), top: B:255:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1172030gUo r11, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r12, X.C0ZHL r13) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper.LIZ(X.0gUo, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, X.0ZHL):void");
    }
}
