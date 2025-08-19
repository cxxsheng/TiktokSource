package com.ss.android.ugc.aweme.service;

import X.C1BKP;
import X.C1BQY;
import X.C1BQZ;
import X.C1BT2;
import X.C1BT3;
import X.C2208771BQa;
import X.C2209671BTm;
import X.C2248291CsS;
import X.C782350Ufm;
import X.C837710Wms;
import X.InterfaceC1021830caY;
import X.InterfaceC1340580ksf;
import X.InterfaceC2306861FBh;
import X.InterfaceC2308771FIq;
import X.InterfaceC2386531INs;
import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.legacy.api.IMaterialAbilityService;
import com.bytedance.android.ug.legacy.material.MaterialAbilityServiceImpl;
import com.bytedance.android.ug.legacy.material.MaterialHalScreenComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IC2FeedService;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.api.IHomepageDetailService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.service.C2FeedServiceImpl;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.experiment.HpEdgeLeftSideGestureExclusionExp;
import com.ss.android.ugc.aweme.experiment.HpNavigationBarErrorCheckerEnable;
import com.ss.android.ugc.aweme.experiment.HpStatusBarErrorCheckerEnable;
import com.ss.android.ugc.aweme.experiment.HpTabAutoRecoveryNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.BottomTabFragmentCleanExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.HomepageFragmentRecyclePitayaExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.TopTabFragmentCleanExp;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.gateway.MPFMonitorColdLandingTabComponent;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.CommonTaskPageServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ICommonTaskPageService;
import com.ss.android.ugc.aweme.homepage.antiburn.MPFAntiBurnComponent;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnRemoveManufacturerExp;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.combine.MPFHomeCombineComponent;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.controller.MPFHomeControllerGuideComponent;
import com.ss.android.ugc.aweme.homepage.cta.MFTopCornerComponent;
import com.ss.android.ugc.aweme.homepage.dot.MFTopTabBadgeStyleComponent;
import com.ss.android.ugc.aweme.homepage.dot.MPFBottomTabTipsComponent;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MFEditPanelComponent;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MPFBottom2TabReplaceComponent;
import com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent;
import com.ss.android.ugc.aweme.homepage.experiment.HomeActivityLottieEffectControlExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageControllerExpr;
import com.ss.android.ugc.aweme.homepage.experiment.HpMfWaterMaskExper;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray.MPFGrayOpComponent;
import com.ss.android.ugc.aweme.homepage.tab.MPFTabChangeComponent;
import com.ss.android.ugc.aweme.homepage.tab.MainTopTabInnerProxy;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabDotCheckAB;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFHomeTabRecoveryComponent;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFHomeTabRecoveryComponentNew;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFTabSwitchLoadingComponent;
import com.ss.android.ugc.aweme.homepage.tab.container.MFDarkMaskComponent;
import com.ss.android.ugc.aweme.homepage.tab.container.MFHomeContainerComponent;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieHambOptExp;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottiePreloadExp;
import com.ss.android.ugc.aweme.homepage.tab.lottie.MPFTabLottieComponent;
import com.ss.android.ugc.aweme.homepage.tab.mob.Entrance;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.mob.HpGuideComponentMobHelperProxy;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.HomeStateSeriesExp;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.MPFStateSeriesComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFSnapShotAlignComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tabclean.MPFFragmentRecyclePitayaComponent;
import com.ss.android.ugc.aweme.homepage.tabclean.MPFTabFragmentCleanComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity.MABackPressComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment.MPFDialogManagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot.MRMainShowTimeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity.MASideBarComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFBarContainerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFErrorHandlerTriggerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFGestureExclusionComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFGuideComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomepageStayTimeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFLandTabComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFNavigationBarErrorCheckerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageChangeComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageStateComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFScrollGestureMobComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFStatusBarErrorCheckerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFTabDataComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFViewPagerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.HomeSideBarAbilityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.HomeSideBarLogicComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFBarContainerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFBottomTabClickFinishComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFColdLandingComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFGuideComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeBubbleComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePizzaComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomeRedDotMonitorComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFLandingDefaultComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPageComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPageStateComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFScrollMonitorComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MAHomeActivityComponent;
import com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity.MARelaunchComponent;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.ui.HomePageTabUiConfigManagerInnerProxy;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.main.MPFOnNewIntentComponent;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicContainerComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant.PendantViewServiceImpl;
import com.ss.android.ugc.pendant.atom.IPendantViewService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeStructApiBridgeServiceImpl implements IHomeStructApiBridgeService {
    public static volatile HomeStructApiBridgeServiceImpl LIZ;

    public static HomeStructApiBridgeServiceImpl LJIJJ() {
        if (LIZ == null) {
            synchronized (HomeStructApiBridgeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeStructApiBridgeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC2386531INs LJI() {
        return new InterfaceC2386531INs() { // from class: X.1BVP
            public static final HashMap<String, Integer> LIZIZ = new HashMap<>();
            public static final Map<String, String> LIZJ;
            public static final Map<String, String> LIZLLL;

            @Override // X.InterfaceC2386531INs
            public final long LJJIJIL() {
                if (MLConstants.LIZ <= 0) {
                    return 0L;
                }
                return System.currentTimeMillis() - MLConstants.LIZ;
            }

            @Override // X.InterfaceC2386531INs
            public final int LIZIZ() {
                String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI("homepage_mall");
                String str = "homepage_home";
                if (!Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
                    if (Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
                        str = "root";
                    } else {
                        str = "";
                    }
                }
                return LJIIZILJ("homepage_mall", str);
            }

            @Override // X.InterfaceC2386531INs
            public final EventMapBuilder LJI() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
                eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
                eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
                return eventMapBuilderNewBuilder;
            }

            static {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("homepage_hot", "enter_homepage_hot");
                linkedHashMap.put("homepage_square", "enter_homepage_square");
                linkedHashMap.put("homepage_familiar", "enter_homepage_familiar");
                linkedHashMap.put("homepage_follow", "enter_homepage_follow");
                linkedHashMap.put("homepage_mall", "enter_homepage_ecom");
                linkedHashMap.put("homepage_nearby", "enter_homepage_fresh");
                linkedHashMap.put("homepage_groupon", "enter_homepage_life");
                linkedHashMap.put("homepage_hangout", "enter_homepage_hangout");
                linkedHashMap.put("homepage_pad_hot", "enter_homepage_trending");
                linkedHashMap.put("homepage_tablive", "enter_homepage_tablive");
                linkedHashMap.put("homepage_novel_lite", "event_enter_homepage_novel_lite");
                linkedHashMap.put("homepage_shopping_lite", "enter_homepage_ec");
                linkedHashMap.put("homepage_video_hotsoon", "enter_homepage_video_hotsoon");
                linkedHashMap.put("homepage_notification", "enter_homepage_message");
                C1CYZ.LIZIZ.LJFF(linkedHashMap);
                LIZJ = linkedHashMap;
                LIZLLL = new LinkedHashMap();
            }

            public static boolean LJJIL(String str) {
                if (!Intrinsics.areEqual(str, "homepage_hot_container") && !Intrinsics.areEqual(str, "homepage_hot")) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC2386531INs
            public final String LJIILL(String tabId) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                String str = (String) ((LinkedHashMap) LIZLLL).get(tabId);
                if (str == null) {
                    return "default_landing";
                }
                return str;
            }

            @Override // X.InterfaceC2386531INs
            public final int LJJ(String parentTabId) {
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "root")) {
                    return 0;
                }
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    return 1;
                }
                return 2;
            }

            @Override // X.InterfaceC2386531INs
            public final String LJJIIZ(String tabId) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                String str = (String) ((LinkedHashMap) LIZJ).get(tabId);
                if (str == null) {
                    return null;
                }
                return str;
            }

            @Override // X.InterfaceC2386531INs
            public final int LJJIJIIJIL(String tabId) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                HashMap<String, Integer> map = LIZIZ;
                int iIntValue = 0;
                if (!map.containsKey(tabId)) {
                    map.put(tabId, 0);
                }
                Integer num = map.get(tabId);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                int i = iIntValue + 1;
                map.put(tabId, Integer.valueOf(i));
                Integer num2 = map.get(tabId);
                if (num2 != null) {
                    return num2.intValue();
                }
                return i;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJIILIIL(java.lang.String r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    X.1D5G r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
                    r1 = 0
                    if (r0 == 0) goto L53
                    X.0cbU r0 = r0.uu0()
                    if (r0 == 0) goto L53
                    java.lang.String r0 = r0.LIZ
                L14:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                    if (r0 != 0) goto L40
                    X.1D5G r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
                    if (r0 == 0) goto L28
                    X.0cbU r0 = r0.uu0()
                    if (r0 == 0) goto L28
                    java.lang.String r1 = r0.LIZ
                L28:
                    java.lang.String r0 = "homepage_hot_container"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L50
                    java.lang.String r0 = "homepage_hot"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 != 0) goto L40
                    java.lang.String r0 = "homepage_square"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto L50
                L40:
                    X.1D5G r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
                    if (r0 == 0) goto L50
                    X.0cbU r0 = r0.uu0()
                    if (r0 == 0) goto L50
                    java.lang.String r0 = r0.LIZIZ
                    if (r0 != 0) goto L52
                L50:
                    java.lang.String r0 = ""
                L52:
                    return r0
                L53:
                    r0 = r1
                    goto L14
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LJIILIIL(java.lang.String):java.lang.String");
            }

            @Override // X.InterfaceC2386531INs
            public final Map<String, Object> LJIILLIIL(String tabId) {
                String str;
                AbstractC1022410cbU abstractC1022410cbUUu0;
                Map<String, ? extends Object> map;
                AbstractC1022410cbU abstractC1022410cbUUu02;
                AbstractC1022410cbU abstractC1022410cbUUu03;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                if (!MsgReachFrameConfigAB.LIZ()) {
                    return MapsKt__MapsKt.emptyMap();
                }
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                String str2 = null;
                if (mPFHomeTabBubbleAbility != null && (abstractC1022410cbUUu03 = mPFHomeTabBubbleAbility.uu0()) != null) {
                    str = abstractC1022410cbUUu03.LIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, tabId)) {
                    C1D5G mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility2 != null && (abstractC1022410cbUUu02 = mPFHomeTabBubbleAbility2.uu0()) != null) {
                        str2 = abstractC1022410cbUUu02.LIZ;
                    }
                    if (!Intrinsics.areEqual(str2, "homepage_hot_container") || (!Intrinsics.areEqual(tabId, "homepage_hot") && !Intrinsics.areEqual(tabId, "homepage_square"))) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                }
                C1D5G mPFHomeTabBubbleAbility3 = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility3 == null || (abstractC1022410cbUUu0 = mPFHomeTabBubbleAbility3.uu0()) == null || (map = abstractC1022410cbUUu0.LJIIL) == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return map;
            }

            @Override // X.InterfaceC2386531INs
            public final Map<String, Object> LJIJ(Aweme aweme) {
                String str;
                int size;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (aweme != null) {
                    String aid = aweme.getAid();
                    String str2 = "";
                    if (aid == null) {
                        aid = "";
                    }
                    C899303Wq.LIZ(linkedHashMap, "group_id", aid);
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid != null) {
                        str2 = authorUid;
                    }
                    C899303Wq.LIZ(linkedHashMap, "author_id", str2);
                    if (C098S.LIZIZ(Boolean.valueOf(aweme.isAd()))) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    C899303Wq.LIZ(linkedHashMap, "aweme_is_ad", str);
                    C899303Wq.LIZ(linkedHashMap, "aweme_type", String.valueOf(aweme.getAwemeType()));
                    List<ImageUrlStruct> list = aweme.images;
                    if (list != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    C899303Wq.LIZ(linkedHashMap, "aweme_pic_cnt", Integer.valueOf(size));
                    C899303Wq.LIZ(linkedHashMap, "clue_is_biz_account", AdAppendLogUtils.LJIIIIZZ().LJFF(aweme));
                }
                return linkedHashMap;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
            @Override // X.InterfaceC2386531INs
            public final int LJJI(String parentTabId) {
                int tabPosition;
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                int tabCount = -1;
                if (Intrinsics.areEqual(parentTabId, "root")) {
                    return -1;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        if (topTabAbility.getTabPosition("homepage_hot") > 0) {
                            tabPosition = topTabAbility.getTabPosition("homepage_hot");
                        } else {
                            tabPosition = topTabAbility.getTabPosition("homepage_hot_container");
                        }
                        tabCount = topTabAbility.getTabCount() - tabPosition;
                    }
                    callResult.value = Integer.valueOf(tabCount);
                }
                return ((Number) callScope.getCallResult().value).intValue();
            }

            @Override // X.InterfaceC2386531INs
            public final String LJJIJL(String tabId) {
                String str;
                AbstractC1022410cbU abstractC1022410cbUUu0;
                AbstractC1022410cbU abstractC1022410cbUUu02;
                AbstractC1022410cbU abstractC1022410cbUUu03;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                String str2 = null;
                if (mPFHomeTabBubbleAbility != null && (abstractC1022410cbUUu03 = mPFHomeTabBubbleAbility.uu0()) != null) {
                    str = abstractC1022410cbUUu03.LIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, tabId)) {
                    C1D5G mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility2 != null && (abstractC1022410cbUUu02 = mPFHomeTabBubbleAbility2.uu0()) != null) {
                        str2 = abstractC1022410cbUUu02.LIZ;
                    }
                    if (!Intrinsics.areEqual(str2, "homepage_hot_container") || (!Intrinsics.areEqual(tabId, "homepage_hot") && !Intrinsics.areEqual(tabId, "homepage_square"))) {
                        return "";
                    }
                }
                C1D5G mPFHomeTabBubbleAbility3 = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility3 == null || (abstractC1022410cbUUu0 = mPFHomeTabBubbleAbility3.uu0()) == null) {
                    return "";
                }
                InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                return HomepageGuideComponentMobHelper.LIZ(abstractC1022410cbUUu0);
            }

            @Override // X.InterfaceC2386531INs
            public final long LJJIJLIJ(String tabId) {
                String str;
                long jLongValue;
                Long lRm;
                AbstractC1022410cbU abstractC1022410cbUUu0;
                AbstractC1022410cbU abstractC1022410cbUUu02;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                String str2 = null;
                if (mPFHomeTabBubbleAbility != null && (abstractC1022410cbUUu02 = mPFHomeTabBubbleAbility.uu0()) != null) {
                    str = abstractC1022410cbUUu02.LIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, tabId)) {
                    C1D5G mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility2 != null && (abstractC1022410cbUUu0 = mPFHomeTabBubbleAbility2.uu0()) != null) {
                        str2 = abstractC1022410cbUUu0.LIZ;
                    }
                    if (Intrinsics.areEqual(str2, "homepage_hot_container")) {
                        if (!Intrinsics.areEqual(tabId, "homepage_hot") && !Intrinsics.areEqual(tabId, "homepage_square")) {
                            return -1L;
                        }
                    } else {
                        return -1L;
                    }
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C1D5G mPFHomeTabBubbleAbility3 = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility3 != null && (lRm = mPFHomeTabBubbleAbility3.rm()) != null) {
                    jLongValue = lRm.longValue();
                } else {
                    jLongValue = 0;
                }
                return jElapsedRealtime - jLongValue;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> LJJIJ(android.os.Bundle r7) {
                /*
                    r6 = this;
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>()
                    r4 = 0
                    java.lang.String r1 = "group_id"
                    if (r7 == 0) goto L7f
                    java.lang.String r0 = r7.getString(r1)
                Le:
                    X.C899303Wq.LIZ(r5, r1, r0)
                    java.lang.String r1 = "author_id"
                    if (r7 == 0) goto L7d
                    java.lang.String r0 = r7.getString(r1)
                L19:
                    X.C899303Wq.LIZ(r5, r1, r0)
                    java.lang.String r1 = "aweme_is_ad"
                    if (r7 == 0) goto L7b
                    boolean r0 = r7.containsKey(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L28:
                    boolean r0 = X.C098S.LIZIZ(r0)
                    if (r0 == 0) goto L43
                    if (r7 == 0) goto L79
                    boolean r0 = r7.getBoolean(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                L38:
                    boolean r0 = X.C098S.LIZIZ(r0)
                    if (r0 == 0) goto L76
                    java.lang.String r0 = "1"
                L40:
                    X.C899303Wq.LIZ(r5, r1, r0)
                L43:
                    r3 = -1
                    java.lang.String r2 = "aweme_type"
                    if (r7 == 0) goto L74
                    int r0 = r7.getInt(r2, r3)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    int r0 = r1.intValue()
                    if (r0 < 0) goto L74
                    java.lang.String r0 = r1.toString()
                L5a:
                    X.C899303Wq.LIZ(r5, r2, r0)
                    java.lang.String r2 = "aweme_pic_cnt"
                    if (r7 == 0) goto L70
                    int r0 = r7.getInt(r2, r3)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    int r0 = r1.intValue()
                    if (r0 < 0) goto L70
                    r4 = r1
                L70:
                    X.C899303Wq.LIZ(r5, r2, r4)
                    return r5
                L74:
                    r0 = r4
                    goto L5a
                L76:
                    java.lang.String r0 = "0"
                    goto L40
                L79:
                    r0 = r4
                    goto L38
                L7b:
                    r0 = r4
                    goto L28
                L7d:
                    r0 = r4
                    goto L19
                L7f:
                    r0 = r4
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LJJIJ(android.os.Bundle):java.util.Map");
            }

            @Override // X.InterfaceC2386531INs
            public final void LJ(String enterMethod, String tabId) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                LIZLLL.put(tabId, enterMethod);
            }

            @Override // X.InterfaceC2386531INs
            public final TabRouteConfig LJFF(String tabId, String enterMethod) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                return (TabRouteConfig) ((LinkedHashMap) C1BNC.LIZ).get(tabId);
            }

            @Override // X.InterfaceC2386531INs
            public final String LJIL(String tabId, String parentTabId) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "root")) {
                    return "";
                }
                return ActivityTopicTabServiceImpl.LJJIII().LJIIIIZZ(tabId);
            }

            public static boolean LJJIZ(String str, boolean z) {
                String strCurrentShowTab;
                if (Intrinsics.areEqual(str, "homepage_home")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (z) {
                        z = true;
                        if ((strCurrentShowTab != null && strCurrentShowTab.length() != 0) || !Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
                return z;
            }

            @Override // X.InterfaceC2386531INs
            public final String LJII(String tabId, String parentTabId) {
                C1BVO c1bvoLIZ;
                String str;
                String componentId;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    C1BVT c1bvtLIZ = C1BWF.LIZ();
                    if (c1bvtLIZ != null && (componentId = c1bvtLIZ.getComponentId(tabId)) != null) {
                        return componentId;
                    }
                } else if (Intrinsics.areEqual(parentTabId, "root") && (c1bvoLIZ = C1BWM.LIZ()) != null && (str = (String) ((ConcurrentHashMap) c1bvoLIZ.LIZ).get(tabId)) != null) {
                    return str;
                }
                return "";
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[PHI: r0
              0x0036: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v10 java.lang.String) binds: [B:14:0x0033, B:7:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJIIJ(java.lang.String r3, java.lang.String r4) {
                /*
                    r2 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "parentTabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    java.lang.String r1 = ""
                    if (r0 == 0) goto L21
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L20
                    java.lang.String r0 = r0.getBadgeText(r3)
                    if (r0 != 0) goto L36
                L20:
                    return r1
                L21:
                    java.lang.String r0 = "root"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    if (r0 == 0) goto L20
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto L20
                    java.lang.String r0 = r0.getBadgeText(r3)
                    if (r0 != 0) goto L36
                    return r1
                L36:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LJIIJ(java.lang.String, java.lang.String):java.lang.String");
            }

            @Override // X.InterfaceC2386531INs
            public final int LJIIJJI(String tabId, String parentTabId) {
                C1BVO c1bvoLIZ;
                Integer num;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    C1BVT c1bvtLIZ = C1BWF.LIZ();
                    if (c1bvtLIZ != null) {
                        return c1bvtLIZ.LJII(tabId);
                    }
                    return 0;
                }
                if (Intrinsics.areEqual(parentTabId, "root") && (c1bvoLIZ = C1BWM.LIZ()) != null && (num = (Integer) ((ConcurrentHashMap) c1bvoLIZ.LIZJ).get(tabId)) != null) {
                    return num.intValue();
                }
                return 0;
            }

            @Override // X.InterfaceC2386531INs
            public final int LJIILJJIL(String tabId, String parentTabId) {
                IHomeBottomTabAbility bottomTabAbility;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && topTabAbility.getBadgeStyle(tabId) > 0) {
                        return 1;
                    }
                    return 0;
                }
                if (Intrinsics.areEqual(parentTabId, "root") && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && bottomTabAbility.getBadgeStyle(tabId) > 0) {
                    return 1;
                }
                return 0;
                return 0;
            }

            @Override // X.InterfaceC2386531INs
            public final String LJIJJLI(String tabId, String parentTabId) {
                IHomeBottomTabAbility bottomTabAbility;
                int badgeCount;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        badgeCount = topTabAbility.getBadgeCount(tabId);
                    } else {
                        return "";
                    }
                } else if (Intrinsics.areEqual(parentTabId, "root") && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    badgeCount = bottomTabAbility.getBadgeCount(tabId);
                } else {
                    return "";
                }
                if (badgeCount > 0) {
                    return String.valueOf(badgeCount);
                }
                return "";
            }

            @Override // X.InterfaceC2386531INs
            public final Integer LJJIFFI(String tabId, String parentTabId) {
                IHomeBottomTabAbility bottomTabAbility;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility == null) {
                        return null;
                    }
                    return topTabAbility.getBadgeBackgroundStyle(tabId);
                }
                if (!Intrinsics.areEqual(parentTabId, "root") || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
                    return null;
                }
                return bottomTabAbility.getBadgeBackgroundStyle(tabId);
            }

            @Override // X.InterfaceC2386531INs
            public final Map<String, String> getExtraWhenTabStayTimeMob(String tabId, C1BKW publicMobParams) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
                if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(tabId), "homepage_bottom")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        return bottomTabAbility.getExtraWhenTabStayTimeMob(tabId, publicMobParams);
                    }
                    return null;
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    return topTabAbility.getExtraWhenTabStayTimeMob(tabId, publicMobParams);
                }
                return null;
            }

            @Override // X.InterfaceC2386531INs
            public final void LIZLLL(String tabId, String parentTabId) {
                C1BVO c1bvoLIZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    C1BVT c1bvtLIZ = C1BWF.LIZ();
                    if (c1bvtLIZ != null) {
                        c1bvtLIZ.LJFF(tabId);
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(parentTabId, "root") || (c1bvoLIZ = C1BWM.LIZ()) == null) {
                    return;
                }
                ((ConcurrentHashMap) c1bvoLIZ.LIZ).remove(tabId);
                ((ConcurrentHashMap) c1bvoLIZ.LIZLLL).remove(tabId);
                ((ConcurrentHashMap) c1bvoLIZ.LIZJ).remove(tabId);
                ((ConcurrentHashMap) c1bvoLIZ.LIZIZ).remove(tabId);
            }

            @Override // X.InterfaceC2386531INs
            public final String LJIIIIZZ(String tabId, String parentTabId) {
                C2307701FEn curShowingLottieInfo;
                String str;
                C2307701FEn curShowingLottieInfo2;
                String str2;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (curShowingLottieInfo2 = topTabAbility.getCurShowingLottieInfo(tabId)) != null && (str2 = curShowingLottieInfo2.LIZ) != null) {
                        return str2;
                    }
                } else if (Intrinsics.areEqual(parentTabId, "root")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null && (curShowingLottieInfo = bottomTabAbility.getCurShowingLottieInfo(tabId)) != null && (str = curShowingLottieInfo.LIZ) != null) {
                        return str;
                    }
                } else {
                    return "unknown";
                }
                return "";
            }

            @Override // X.InterfaceC2386531INs
            public final String LJIIIZ(String tabId, String parentTabId) {
                IHomeBottomTabAbility bottomTabAbility;
                C1BVU c1bvuLJJLIIIJLLLLLLLZ;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    C1BV7 c1bv7LIZIZ = C1BWF.LIZIZ();
                    if (c1bv7LIZIZ != null && (c1bvuLJJLIIIJLLLLLLLZ = c1bv7LIZIZ.LJJLIIIJLLLLLLLZ(tabId)) != null && (numValueOf = Integer.valueOf(c1bvuLJJLIIIJLLLLLLLZ.getStyle())) != null && numValueOf.intValue() != 0) {
                        if (numValueOf.intValue() == 1) {
                            return "deformation_avatar";
                        }
                        if (numValueOf.intValue() == 3 || numValueOf.intValue() == 2) {
                            return "deformation_lottie";
                        }
                    }
                    return "";
                }
                if (Intrinsics.areEqual(parentTabId, "root") && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
                    if (bottomTabAbility.isAvatarShowing(tabId) || bottomTabAbility.isAvatarAnimShowing(tabId)) {
                        return "deformation_avatar";
                    }
                    if (bottomTabAbility.isAnimShowing(tabId)) {
                        return "deformation_lottie";
                    }
                }
                return "";
            }

            @Override // X.InterfaceC2386531INs
            public final int LJIIZILJ(String tabId, String parentTabId) {
                IHomeBottomTabAbility bottomTabAbility;
                C1BVU c1bvuLJJLIIIJLLLLLLLZ;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    C1BV7 c1bv7LIZIZ = C1BWF.LIZIZ();
                    if (c1bv7LIZIZ != null && (c1bvuLJJLIIIJLLLLLLLZ = c1bv7LIZIZ.LJJLIIIJLLLLLLLZ(tabId)) != null && (numValueOf = Integer.valueOf(c1bvuLJJLIIIJLLLLLLLZ.getStyle())) != null && numValueOf.intValue() != 0) {
                        return 1;
                    }
                } else if (Intrinsics.areEqual(parentTabId, "root") && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (bottomTabAbility.isAvatarShowing(tabId) || bottomTabAbility.isAvatarAnimShowing(tabId) || bottomTabAbility.isAnimShowing(tabId))) {
                    return 1;
                }
                return 0;
            }

            @Override // X.InterfaceC2386531INs
            public final String LJIJI(String tabId, String parentTabId) {
                String tabId2;
                ITopTabAbility topTabAbility;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "root")) {
                    if (!Intrinsics.areEqual(tabId, "homepage_home") || (topTabAbility = EzHomePage.getTopTabAbility()) == null) {
                        return null;
                    }
                    return topTabAbility.currentShowTab(false);
                }
                if (!Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    return null;
                }
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 != null) {
                    tabId2 = topTabAbility2.getTabId(topTabAbility2.getTabPosition(tabId), true);
                } else {
                    tabId2 = null;
                }
                if (Intrinsics.areEqual(tabId2, tabId)) {
                    return null;
                }
                return tabId2;
            }

            @Override // X.InterfaceC2386531INs
            public final int LJIJJ(String tabId, String parentTabId) {
                Integer numValueOf;
                int tabPosition;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "root")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        tabPosition = bottomTabAbility.getTabPosition(tabId) + 1;
                    } else {
                        tabPosition = -1;
                    }
                    numValueOf = Integer.valueOf(tabPosition);
                } else {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility == null) {
                        return -1;
                    }
                    if (!Intrinsics.areEqual(parentTabId, "homepage_home")) {
                        tabId = parentTabId;
                    }
                    numValueOf = Integer.valueOf(topTabAbility.getTabCount() - topTabAbility.getTabPosition(tabId));
                }
                if (numValueOf == null) {
                    return -1;
                }
                return numValueOf.intValue();
            }

            /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> LJJII(java.lang.String r2, java.lang.String r3) {
                /*
                    r1 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r0 = "parentTabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    boolean r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB.LIZ()
                    if (r0 == 0) goto L47
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto L29
                    X.1BVT r0 = X.C1BWF.LIZ()
                    if (r0 == 0) goto L24
                    java.util.Map r0 = r0.LJIIIZ(r2)
                L22:
                    if (r0 != 0) goto L28
                L24:
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                L28:
                    return r0
                L29:
                    java.lang.String r0 = "root"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto L42
                    X.1BVO r0 = X.C1BWM.LIZ()
                    if (r0 == 0) goto L24
                    java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> r0 = r0.LIZIZ
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
                    java.lang.Object r0 = r0.get(r2)
                    java.util.Map r0 = (java.util.Map) r0
                    goto L22
                L42:
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                    goto L22
                L47:
                    java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LJJII(java.lang.String, java.lang.String):java.util.Map");
            }

            @Override // X.InterfaceC2386531INs
            public final long LJJIII(String tabId, String parentTabId) {
                C1BVO c1bvoLIZ;
                Long l;
                long jLongValue;
                long jElapsedRealtime;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    C1BVT c1bvtLIZ = C1BWF.LIZ();
                    if (c1bvtLIZ != null) {
                        jLongValue = c1bvtLIZ.LIZIZ(tabId);
                        if (jLongValue > 0) {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                        } else {
                            return -1L;
                        }
                    } else {
                        return -1L;
                    }
                } else if (Intrinsics.areEqual(parentTabId, "root") && (c1bvoLIZ = C1BWM.LIZ()) != null && (l = (Long) ((ConcurrentHashMap) c1bvoLIZ.LIZLLL).get(tabId)) != null) {
                    jLongValue = l.longValue();
                    if (jLongValue > 0) {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    } else {
                        return -1L;
                    }
                } else {
                    return -1L;
                }
                return jElapsedRealtime - jLongValue;
            }

            @Override // X.InterfaceC2386531INs
            public final int LJJIIZI(String tabId, String parentTabId) {
                int tabPosition;
                Integer numValueOf;
                int tabPosition2;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "root")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        tabPosition2 = bottomTabAbility.getTabPosition(tabId) + 1;
                    } else {
                        tabPosition2 = -1;
                    }
                    numValueOf = Integer.valueOf(tabPosition2);
                } else {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility == null) {
                        return -1;
                    }
                    if (!Intrinsics.areEqual(parentTabId, "homepage_home")) {
                        tabId = parentTabId;
                    }
                    C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                    String strLJ = C2208461BOv.LJ("homepage_home", true);
                    int tabCount = topTabAbility.getTabCount();
                    if (strLJ == null) {
                        tabPosition = tabCount - topTabAbility.getTabPosition(tabId);
                    } else {
                        int tabPosition3 = tabCount - topTabAbility.getTabPosition(tabId);
                        int tabPosition4 = tabCount - topTabAbility.getTabPosition(strLJ);
                        if (tabPosition4 < 0) {
                            return tabPosition3;
                        }
                        if (tabPosition3 >= tabPosition4) {
                            tabPosition = (tabPosition3 - tabPosition4) + 1;
                        } else {
                            tabPosition = tabPosition3 - tabPosition4;
                        }
                    }
                    numValueOf = Integer.valueOf(tabPosition);
                }
                if (numValueOf == null) {
                    return -1;
                }
                return numValueOf.intValue();
            }

            @Override // X.InterfaceC2386531INs
            public final String LJJIJIIJI(String tabId, String parentTabId) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (Intrinsics.areEqual(parentTabId, "homepage_home")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        numValueOf = Integer.valueOf(topTabAbility.getBadgeStyle(tabId));
                    } else {
                        return "";
                    }
                } else if (Intrinsics.areEqual(parentTabId, "root")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle(tabId));
                    } else {
                        return "";
                    }
                } else {
                    numValueOf = -1;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        return "badge_dot_default";
                    }
                    if (numValueOf.intValue() == 3) {
                        return "badge_text";
                    }
                    if (numValueOf.intValue() == 2) {
                        return "badge_number";
                    }
                    return "";
                }
                return "";
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0117  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x017d  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x018c  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0198  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x019e  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x01a4  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x01ac  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01d7  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x01da  */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1BVQ LIZJ(java.lang.String r28, java.lang.String r29) {
                /*
                    Method dump skipped, instructions count: 738
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LIZJ(java.lang.String, java.lang.String):X.1BVQ");
            }

            @Override // X.InterfaceC2386531INs
            public final boolean LIZ(String str, String str2, String str3) {
                if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
                    return false;
                }
                if (Intrinsics.areEqual(str, str2)) {
                    return true;
                }
                return LIZ(str, LJIJI(str2, str3), str2);
            }

            @Override // X.InterfaceC2386531INs
            public final Map<String, String> getExtraMobParams(String tabId, MainPageMobEvent event, C1BKW publicMobParams) {
                Map<String, String> extraMobParams;
                Map<String, String> extraMobParams2;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
                if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(tabId), "homepage_bottom")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility == null || (extraMobParams2 = bottomTabAbility.getExtraMobParams(tabId, event, publicMobParams)) == null) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    return extraMobParams2;
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null && (extraMobParams = topTabAbility.getExtraMobParams(tabId, event, publicMobParams)) != null) {
                    return extraMobParams;
                }
                return MapsKt__MapsKt.emptyMap();
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.model.Aweme LJIIL(int r4, java.lang.String r5, java.lang.String r6) {
                /*
                    r3 = this;
                    java.lang.String r0 = "fromTabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "parentTabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                    r2 = 0
                    if (r0 == 0) goto L32
                    com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                    com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
                    if (r0 == 0) goto L82
                    androidx.fragment.app.Fragment r1 = r0.v71(r4)
                L1f:
                    boolean r0 = r1 instanceof X.InterfaceC1681770tky
                    if (r0 == 0) goto L31
                    X.0tky r1 = (X.InterfaceC1681770tky) r1
                    if (r1 == 0) goto L31
                    com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getViewHolder()
                    if (r0 == 0) goto L31
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
                L31:
                    return r2
                L32:
                    java.lang.String r0 = "root"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                    if (r0 == 0) goto L66
                    X.1BSL r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getIMPFPageAbility()
                    if (r1 == 0) goto L82
                    java.lang.String r0 = X.C2208711BPu.LIZJ(r5)
                    androidx.fragment.app.Fragment r1 = r1.hb0(r0)
                    if (r1 == 0) goto L82
                    boolean r0 = r1 instanceof X.InterfaceC2209291BSa
                    if (r0 == 0) goto L5b
                    com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                    com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
                    if (r0 == 0) goto L82
                    androidx.fragment.app.Fragment r1 = r0.Pc1()
                    goto L1f
                L5b:
                    boolean r0 = r1 instanceof X.C1BXO
                    if (r0 == 0) goto L1f
                    X.1BXO r1 = (X.C1BXO) r1
                    androidx.fragment.app.Fragment r1 = r1.LLILII()
                    goto L1f
                L66:
                    com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                    com.ss.android.ugc.aweme.ability.IMFPageAbility r1 = r0.getIMFPageAbility()
                    if (r1 == 0) goto L80
                    r0 = 0
                    androidx.fragment.app.Fragment r1 = r1.Xo0(r0)
                L73:
                    boolean r0 = r1 instanceof X.InterfaceC1109440err
                    if (r0 == 0) goto L82
                    X.0err r1 = (X.InterfaceC1109440err) r1
                    if (r1 == 0) goto L82
                    androidx.fragment.app.Fragment r1 = r1.getFragment(r4)
                    goto L1f
                L80:
                    r1 = r2
                    goto L73
                L82:
                    r1 = r2
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LJIIL(int, java.lang.String, java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
            }

            @Override // X.InterfaceC2386531INs
            public final String LJJIIJZLJL(String tabId, String parentTabId, boolean z) {
                String strWW0;
                Activity topActivity;
                Intent intent;
                Activity topActivity2;
                Intent intent2;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
                if (LJJIZ(parentTabId, z)) {
                    if (AppContextManager.INSTANCE.isLegou() && Intrinsics.areEqual(tabId, "homepage_home") && (topActivity2 = ActivityStack.getTopActivity()) != null && (intent2 = topActivity2.getIntent()) != null && intent2.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB")) {
                        return "push";
                    }
                    C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                    String strLIZLLL = C2208461BOv.LIZLLL(parentTabId);
                    if (!Intrinsics.areEqual(tabId, "homepage_home") && !Intrinsics.areEqual(tabId, strLIZLLL)) {
                        if (LJJIL(tabId) && LJJIL(strLIZLLL)) {
                            return "default_landing";
                        }
                        if (Intrinsics.areEqual(tabId, "homepage_notification") && (topActivity = ActivityStack.getTopActivity()) != null && (intent = topActivity.getIntent()) != null && intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB")) {
                            return "outside_push";
                        }
                    } else {
                        return "default_landing";
                    }
                }
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null && (strWW0 = mPFTabChangeAbility.WW0(parentTabId)) != null) {
                    return strWW0;
                }
                return "click";
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x006b A[PHI: r1
              0x006b: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:38:0x0085, B:29:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0071 A[RETURN] */
            @Override // X.InterfaceC2386531INs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJJIIJ(java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9) {
                /*
                    r5 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "fromTabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "parentTabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    boolean r0 = LJJIZ(r8, r9)
                    java.lang.String r3 = "homepage_home"
                    r2 = 1
                    if (r0 == 0) goto L59
                    X.1BOv r0 = X.C2208461BOv.LIZ
                    java.lang.String r4 = X.C2208461BOv.LIZLLL(r8)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
                    java.lang.String r1 = "default_landing"
                    if (r0 != 0) goto L58
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
                    if (r0 != 0) goto L58
                    boolean r0 = LJJIL(r6)
                    if (r0 == 0) goto L39
                    boolean r0 = LJJIL(r4)
                    if (r0 == 0) goto L39
                    return r1
                L39:
                    java.lang.String r0 = "homepage_notification"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                    if (r0 == 0) goto L59
                    android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
                    if (r0 == 0) goto L59
                    android.content.Intent r1 = r0.getIntent()
                    if (r1 == 0) goto L59
                    java.lang.String r0 = "com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB"
                    boolean r0 = r1.hasExtra(r0)
                    if (r0 != r2) goto L59
                    java.lang.String r0 = "outside_push"
                    return r0
                L58:
                    return r1
                L59:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
                    if (r0 == 0) goto L72
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L87
                    java.lang.String r1 = r0.getEnterFrom(r7, r2)
                L69:
                    if (r1 == 0) goto L87
                L6b:
                    int r0 = r1.length()
                    if (r0 == 0) goto L87
                    return r1
                L72:
                    java.lang.String r0 = "root"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
                    if (r0 == 0) goto L85
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto L87
                    java.lang.String r1 = r0.getEnterFrom(r7, r2)
                    goto L69
                L85:
                    r1 = r7
                    goto L6b
                L87:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BVP.LJJIIJ(java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC1021830caY LJII() {
        return MainTopTabInnerProxy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final Class<? extends CommonPageFragment> LJIIIIZZ() {
        return MainPageFragment.class;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC2306861FBh LJIIIZ() {
        return HpGuideComponentMobHelperProxy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC2308771FIq LJIIJ() {
        return HomePageTabUiConfigManagerInnerProxy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final InterfaceC1340580ksf LJIILL() {
        return C2248291CsS.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean LIZ() {
        return SurfaceSnapShotAB.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponentGroup<? extends ViewModel> LIZLLL() {
        return new BaseComponentGroup<C2209671BTm>() { // from class: X.035K
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MFBaseBusinessGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                IC2FeedService iC2FeedServiceLIZLLL;
                IPendantViewService iPendantViewServiceLIZJ;
                IC2FeedService iC2FeedServiceLIZLLL2;
                IC2FeedService iC2FeedServiceLIZLLL3;
                if (SurfaceSnapShotAB.LIZIZ()) {
                    LIZ(new MFSnapShotAlignComponent());
                }
                LIZ(new MFTopTabComponent());
                LIZ(new MFTopCornerComponent());
                LIZ(new MFViewPagerComponent());
                LIZIZ(HomepageDetailService.LIZ().LJJIIJ());
                if (!C038Y.LIZ) {
                    LIZIZ(HomepageDetailService.LIZ().LJIJJLI());
                }
                LIZ(new MFLandTabComponent());
                LIZ(new MFSwipeRefreshComponent());
                LIZ(new MFHomeActivityComponent());
                LIZ(new MFHomeContainerComponent());
                LIZ(new MFHomepageStayTimeComponent());
                LIZ(new MFPinTopComponent());
                LIZ(new MFEditPanelComponent());
                LIZ(new MFTabDataComponent());
                LIZ(new MFGuideComponent());
                LIZ(new MFBarContainerComponent());
                LIZ(new MFPageStateComponent());
                LIZ(new MFPageChangeComponent());
                BaseComponent<ViewModel> mFTaskPageComponent = GoldBoosterDowngradeImpl.LIZ().getMFTaskPageComponent();
                if (mFTaskPageComponent != null) {
                    LIZ(mFTaskPageComponent);
                }
                Object objLJIIIIZZ = C1BTL.LIZIZ.LJIIIIZZ();
                if (objLJIIIIZZ != null && (objLJIIIIZZ instanceof BaseComponent)) {
                    BaseComponent component = (BaseComponent) objLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(component, "component");
                    LIZ(component);
                }
                LIZ(new MFErrorHandlerTriggerComponent());
                if (((Boolean) HpStatusBarErrorCheckerEnable.LIZ.getValue()).booleanValue()) {
                    LIZ(new MFStatusBarErrorCheckerComponent());
                }
                if (((Boolean) HpNavigationBarErrorCheckerEnable.LIZ.getValue()).booleanValue()) {
                    LIZ(new MFNavigationBarErrorCheckerComponent());
                }
                if (C2FeedSwitchPreviewEntry.LIZIZ()) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2FeedService.class, false);
                    if (serviceFromMap != null) {
                        iC2FeedServiceLIZLLL3 = (IC2FeedService) serviceFromMap;
                    } else {
                        iC2FeedServiceLIZLLL3 = C2FeedServiceImpl.LIZLLL();
                    }
                    LIZIZ(iC2FeedServiceLIZLLL3.LIZ());
                }
                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IC2FeedService.class, false);
                if (serviceFromMap2 != null) {
                    iC2FeedServiceLIZLLL = (IC2FeedService) serviceFromMap2;
                } else {
                    iC2FeedServiceLIZLLL = C2FeedServiceImpl.LIZLLL();
                }
                LIZIZ(iC2FeedServiceLIZLLL.LIZIZ());
                if (C2CommonParamExp.LIZ()) {
                    Object serviceFromMap3 = MonsterSingleTon.getServiceFromMap(IC2FeedService.class, false);
                    if (serviceFromMap3 != null) {
                        iC2FeedServiceLIZLLL2 = (IC2FeedService) serviceFromMap3;
                    } else {
                        iC2FeedServiceLIZLLL2 = C2FeedServiceImpl.LIZLLL();
                    }
                    LIZIZ(iC2FeedServiceLIZLLL2.LIZJ());
                }
                Object serviceFromMap4 = MonsterSingleTon.getServiceFromMap(IPendantViewService.class, false);
                if (serviceFromMap4 != null) {
                    iPendantViewServiceLIZJ = (IPendantViewService) serviceFromMap4;
                } else {
                    iPendantViewServiceLIZJ = PendantViewServiceImpl.LIZJ();
                }
                LIZIZ(iPendantViewServiceLIZJ.LIZ());
                AnonymousClass0367 anonymousClass0367 = AnonymousClass0367.LIZIZ;
                if (anonymousClass0367.LIZLLL()) {
                    LIZIZ(anonymousClass0367.LIZ());
                }
                LIZ(new MFScrollGestureMobComponent());
                if (((String[]) HpMfWaterMaskExper.LIZIZ.getValue()).length != 0) {
                    LIZ(new MFDarkMaskComponent());
                }
                if (((Boolean) HpEdgeLeftSideGestureExclusionExp.LIZ.getValue()).booleanValue()) {
                    LIZ(new MFGestureExclusionComponent());
                }
                if (HpBadgeAdapterBackgroundExp.LIZIZ()) {
                    LIZ(new MFTopTabBadgeStyleComponent());
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJ() {
        return new MARelaunchComponent();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJFF() {
        return new MAHomeActivityComponent();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIILIIL() {
        return new MRMainShowTimeComponent();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIILJJIL() {
        return new MASideBarComponent();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponentGroup<? extends ViewModel> LJIILLIIL() {
        return new BaseComponentGroup<C782350Ufm>() { // from class: X.0363
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MPFBaseBusinessGroup";
            }

            /* JADX WARN: Type inference failed for: r0v120, types: [T, kotlin.Unit] */
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                IMaterialAbilityService iMaterialAbilityServiceLIZLLL;
                IPendantViewService iPendantViewServiceLIZJ;
                ICommonTaskPageService iCommonTaskPageServiceLIZIZ;
                BaseComponent baseComponent;
                LIZ(new MPFColdLandingComponent());
                LIZ(new MPFTabChangeComponent());
                LIZ(new MPFBottomTabComponent());
                if (HomeTopTabFragLoadDelay.LIZ()) {
                    LIZ(new MPFTabSwitchLoadingComponent());
                }
                LIZ(new MPFBottomTabTipsComponent());
                if (((Boolean) HpTabAutoRecoveryNew.LIZ.getValue()).booleanValue()) {
                    LIZ(new MPFHomeTabRecoveryComponentNew());
                } else {
                    LIZ(new MPFHomeTabRecoveryComponent());
                }
                LIZ(new HomeSideBarEntranceLogicContainerComponent());
                if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
                    LIZ(new HomeSideBarLogicComponent());
                }
                IHomepageDetailService iHomepageDetailServiceLIZ = HomepageDetailService.LIZ();
                if (C0XT5.LIZ()) {
                    LIZ(new HomeSideBarAbilityComponent());
                }
                LIZIZ(iHomepageDetailServiceLIZ.LJIJJ());
                Object objLIZJ = IPadBottomTabService.LIZ.getInstance().LIZJ();
                if (objLIZJ != null && (objLIZJ instanceof BaseComponent)) {
                    BaseComponent component = (BaseComponent) objLIZJ;
                    Intrinsics.checkNotNullParameter(component, "component");
                    LIZ(component);
                }
                LIZ(new MPFBottomTabClickFinishComponent());
                LIZIZ(iHomepageDetailServiceLIZ.LJIIJJI());
                LIZIZ(iHomepageDetailServiceLIZ.LJIILL());
                DefaultHomePageFlavorService.LJIJJ().LJII();
                BaseComponent<ViewModel> mPFMallComponent = C1027220cjF.LIZIZ().getMPFMallComponent();
                if (mPFMallComponent != null) {
                    LIZ(mPFMallComponent);
                }
                HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIILJJIL();
                ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
                if (iLegouGoldBoosterBizService != null) {
                    iLegouGoldBoosterBizService.LIZLLL();
                }
                Object objLIZLLL = LVTServiceImpl.LJJI().LIZLLL();
                if ((objLIZLLL instanceof BaseComponent) && (baseComponent = (BaseComponent) objLIZLLL) != null) {
                    LIZ(baseComponent);
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                LIZ(new MPFHomeBubbleComponent());
                LIZIZ(iHomepageDetailServiceLIZ.LJJIIZI());
                LIZIZ(iHomepageDetailServiceLIZ.LJIILIIL());
                if (DefaultHomePageFlavorService.LJIJJ().LIZJ()) {
                    LIZIZ(iHomepageDetailServiceLIZ.LJIIIIZZ());
                }
                DefaultHomePageFlavorService.LJIJJ().LJI();
                LIZ(new MPFGuideComponent());
                DefaultHomePageFlavorService.LJIJJ().LJFF();
                LIZIZ(iHomepageDetailServiceLIZ.LJJIFFI());
                LIZ(new MPFBarContainerComponent());
                LIZIZ(iHomepageDetailServiceLIZ.LJIL());
                LIZ(new MPFLandingDefaultComponent());
                LIZIZ(iHomepageDetailServiceLIZ.LJJIII());
                LIZ(new MPFPageComponent());
                LIZ(new MPFPageStateComponent());
                LIZIZ(iHomepageDetailServiceLIZ.LJIIL());
                if (DefaultHomePageFlavorService.LJIJJ().LIZIZ()) {
                    LIZ(new MPFHomePageControllerComponent());
                    LIZ(new MPFHomeControllerGuideComponent());
                }
                LIZ(new MPFHomePizzaComponent());
                if (AnonymousClass0364.LIZIZ.LIZ()) {
                    LIZ(new MPFHomeCombineComponent());
                }
                if (((Boolean) TabDotCheckAB.LIZ.getValue()).booleanValue()) {
                    LIZ(new MPFHomeRedDotMonitorComponent());
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMaterialAbilityService.class, false);
                if (serviceFromMap != null) {
                    iMaterialAbilityServiceLIZLLL = (IMaterialAbilityService) serviceFromMap;
                } else {
                    iMaterialAbilityServiceLIZLLL = MaterialAbilityServiceImpl.LIZLLL();
                }
                MaterialHalScreenComponent materialHalScreenComponentLIZJ = iMaterialAbilityServiceLIZLLL.LIZJ();
                if (materialHalScreenComponentLIZJ != null) {
                    LIZ(materialHalScreenComponentLIZJ);
                }
                MPFOnNewIntentComponent mPFOnNewIntentComponentLIZ = MainPageServiceImpl.LIZJ().LIZ();
                if (mPFOnNewIntentComponentLIZ != null) {
                    LIZ(mPFOnNewIntentComponentLIZ);
                }
                if (DefaultHomePageFlavorService.LJIJJ().LJIIJJI()) {
                    LIZ(new MPFTabLandBackComponent());
                }
                DefaultHomePageFlavorService.LJIJJ().LJIILJJIL();
                LIZ(new MPFBottom2TabReplaceComponent());
                DefaultHomePageFlavorService.LJIJJ().LJIILIIL();
                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IPendantViewService.class, false);
                if (serviceFromMap2 != null) {
                    iPendantViewServiceLIZJ = (IPendantViewService) serviceFromMap2;
                } else {
                    iPendantViewServiceLIZJ = PendantViewServiceImpl.LIZJ();
                }
                LIZIZ(iPendantViewServiceLIZJ.LIZIZ());
                Object serviceFromMap3 = MonsterSingleTon.getServiceFromMap(ICommonTaskPageService.class, false);
                if (serviceFromMap3 != null) {
                    iCommonTaskPageServiceLIZIZ = (ICommonTaskPageService) serviceFromMap3;
                } else {
                    iCommonTaskPageServiceLIZIZ = CommonTaskPageServiceImpl.LIZIZ();
                }
                LIZIZ(iCommonTaskPageServiceLIZIZ.LIZ());
                if (DefaultHomePageFlavorService.LJIJJ().LJIJ()) {
                    LIZ(new MPFScrollMonitorComponent());
                }
                AnonymousClass0367 anonymousClass0367 = AnonymousClass0367.LIZIZ;
                if (anonymousClass0367.LIZIZ()) {
                    LIZIZ(anonymousClass0367.LIZJ());
                }
                if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                    LIZ(new MPFGrayOpComponent());
                }
                BaseComponent<?> sideBarShowRedDotComponent = C12V0.LIZIZ.getSideBarShowRedDotComponent();
                if (sideBarShowRedDotComponent != null) {
                    LIZ(sideBarShowRedDotComponent);
                }
                if (HomeTabLottiePreloadExp.LIZ() || HomeTabLottieHambOptExp.LIZ() || HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
                    LIZ(new MPFTabLottieComponent());
                }
                if (TopTabFragmentCleanExp.LIZ().LJII() || BottomTabFragmentCleanExp.LIZ().LJI()) {
                    LIZ(new MPFTabFragmentCleanComponent());
                }
                if (Intrinsics.areEqual(HomepageFragmentRecyclePitayaExp.LIZ().LIZIZ(), Boolean.TRUE)) {
                    LIZ(new MPFFragmentRecyclePitayaComponent());
                }
                if (HomeStateSeriesExp.LIZ()) {
                    LIZ(new MPFStateSeriesComponent());
                }
                if (ScreenInBurnStrategyV6Experiment.LIZ()) {
                    LIZ(new MPFAntiBurnComponent());
                }
                BaseComponent<? extends ViewModel> mPFHotSwitchComponent = LargeFontModeService.LIZ().getMPFHotSwitchComponent();
                if (mPFHotSwitchComponent != null) {
                    LIZ(mPFHotSwitchComponent);
                }
                LIZ(new MPFMonitorColdLandingTabComponent());
                IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
                if (iPadCommonServiceDelegate.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                    Object objLJIJ = iPadCommonServiceDelegate.LJIJ();
                    Intrinsics.checkNotNull(objLJIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tetris.BaseComponent<androidx.lifecycle.ViewModel>");
                    LIZ((BaseComponent) objLJIJ);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIIZILJ() {
        return new MPFDialogManagerComponent();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final BaseComponent<? extends ViewModel> LJIJ() {
        return new MABackPressComponent();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean isPad() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean LJIIJJI() {
        C837710Wms c837710WmsLIZ = AntiBurnRemoveManufacturerExp.LIZ();
        if (c837710WmsLIZ != null && c837710WmsLIZ.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final boolean LIZIZ() {
        if (HomePageControllerExpr.LIZ() && !C2FeedSwitchPreviewEntry.LIZIZ() && !FeedC2RecommendServiceImpl.LIZ().showBottomEntrance()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final IHomePageUIConfigProcessor LJIJI() {
        return HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LIZJ(AFLambdaS344S0000000_46.get$arr$(549));
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final void LIZJ(Entrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        C1BT3 c1bt3 = C1BT2.LIZ;
        C1BT2.LIZ.LIZJ(entrance);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeStructApiBridgeService
    public final C1BKP LJIIL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        int iHashCode = tabId.hashCode();
        if (iHashCode != -1289597002) {
            if (iHashCode != 910467728) {
                if (iHashCode == 910603205 && tabId.equals("homepage_mall")) {
                    return C2208771BQa.LIZJ;
                }
                return null;
            }
            if (tabId.equals("homepage_home")) {
                return C1BQY.LIZJ;
            }
            return null;
        }
        if (tabId.equals("homepage_familiar")) {
            return C1BQZ.LIZJ;
        }
        return null;
    }
}
