package com.ss.android.ugc.aweme.hotspot.service;

import X.AbstractC1533550ptu;
import X.AbstractC1559250qZM;
import X.C022H;
import X.C038M;
import X.C05O4;
import X.C0BTC;
import X.C0Y7Q;
import X.C0YZM;
import X.C1013240cMh;
import X.C1121870fBu;
import X.C1270860j4D;
import X.C1293090je4;
import X.C1320190kLm;
import X.C1320440kMB;
import X.C1320450kMC;
import X.C1320510kMI;
import X.C1572290quO;
import X.C19P7;
import X.C19PF;
import X.C19PN;
import X.C1BTA;
import X.C1D2X;
import X.C2202291B1c;
import X.C552720LfH;
import X.C631950Ojm;
import X.C775840UOt;
import X.C858920Xfz;
import X.C858930Xg0;
import X.C960080ayx;
import X.InterfaceC1193530h3U;
import X.InterfaceC898180Z5h;
import Y.AObjectS135S0000000_44;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.lynx.lynx_adapter.annotation.LynxPropWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.behavior.LynxProp;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardDisplayInfo;
import com.ss.android.ugc.aweme.discover.model.HotSpotShootModel;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.HotSearchInfoStruct;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.hotspot.ab.HotSearchVideoGuideTouchPreloadConfigAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotCacheDirAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBackgroundAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelInitAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelPlayerAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotFirstSkyLightShow;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotPrefetchSearchAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotShootSameAIStyleAB;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotHotSoonCommonBottomBarAb;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotPushGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotSearchAITabAb;
import com.ss.android.ugc.aweme.hotspot.ab.HotspotWidgetCombineGuideExperiment;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCleanAB;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelPushOptAB;
import com.ss.android.ugc.aweme.hotspot.ab.hotspot_search.HotSpotSearchAIPullRefreshAB;
import com.ss.android.ugc.aweme.hotspot.ab.hotspot_search.HotSpotSearchTabPreloadAB;
import com.ss.android.ugc.aweme.hotspot.component.HotSpotLandingComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.widget.HotspotGuideHelperV2;
import com.ss.android.ugc.aweme.hotspot.model.HotSpotBoardDisplayInfoImpl;
import com.ss.android.ugc.aweme.hotspot.ui.HotSpotBrandViewHolder;
import com.ss.android.ugc.aweme.hotspot.ui.HotSpotTopNLabel;
import com.ss.android.ugc.aweme.hotspot.ui.HotSpotTopNLabelWithOutPadding;
import com.ss.android.ugc.aweme.hotspot.ui.SpotNewBrandDogTagView;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotShootUtils;
import com.ss.android.ugc.aweme.hotspot.xtab.common.FoldSkyLightOnceStatus;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotspotBackgroundPrefetch;
import com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment;
import com.ss.android.ugc.aweme.hotspot.xtab.data.HotSpotChannelDataPreload;
import com.ss.android.ugc.aweme.hotspot.yellowbar.lynx.ShowSearchBubbleMethod;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.DetailPagePanelHotspotModule;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedCommentBottomHotListV2Module;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedFollowBottomHotListModule;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedLayerMaskBottomHotListV2Module;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedLayerMaskBottomHotListV3Module;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.JXFeedBottomHotListV2Module;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.SearchOuterHotspotModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class HotSpotFeedService implements IHotSpotFeedService {
    public static HotSpotFeedService LIZIZ() {
        return new HotSpotFeedService();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean enableHotSpotXtab() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean hotspotXTabUseMustSee() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean needHotListCard() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean useNewBrand() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final InterfaceC898180Z5h getHotSpotLabelHelper() {
        return new InterfaceC898180Z5h() { // from class: X.0Ffb
            @Override // X.InterfaceC898180Z5h
            public final boolean LIZJ(Aweme aweme) {
                HotListStruct hotListStruct;
                if (aweme == null || !LIZLLL(aweme) || (hotListStruct = aweme.getHotListStruct()) == null || hotListStruct.getRank() <= 0) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC898180Z5h
            public final boolean LIZ(Aweme aweme) {
                HotListStruct hotListStruct;
                HotListStruct hotListStruct2;
                if (aweme == null || !LIZLLL(aweme) || (hotListStruct = aweme.getHotListStruct()) == null || hotListStruct.getRank() <= 0 || (hotListStruct2 = aweme.getHotListStruct()) == null || !hotListStruct2.isCanShowHotSpotLabel()) {
                    return false;
                }
                return true;
            }

            public static boolean LIZLLL(Aweme aweme) {
                HotSearchInfoStruct hotSearchInfoStruct;
                HashMap<String, String> logExtra;
                String str;
                Integer intOrNull;
                int iIntValue;
                HashMap<String, String> extra;
                String str2;
                Integer intOrNull2;
                if (aweme == null) {
                    return false;
                }
                HotListStruct hotListStruct = aweme.getHotListStruct();
                if (hotListStruct != null && (extra = hotListStruct.getExtra()) != null && (str2 = extra.get("entrance_relativity")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                    iIntValue = intOrNull2.intValue();
                    if (iIntValue == 0) {
                        if (aweme == null) {
                            return false;
                        }
                        hotSearchInfoStruct = aweme.getHotSearchInfoStruct();
                        return hotSearchInfoStruct != null ? false : false;
                    }
                } else {
                    hotSearchInfoStruct = aweme.getHotSearchInfoStruct();
                    if (hotSearchInfoStruct != null || (logExtra = hotSearchInfoStruct.getLogExtra()) == null || (str = logExtra.get("entrance_relativity")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
                        return false;
                    }
                    iIntValue = intOrNull.intValue();
                }
                if (iIntValue != 100) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC898180Z5h
            public final int LIZIZ(int i, List list) {
                int i2 = 0;
                if (list != null && !list.isEmpty() && i > 0) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        Aweme aweme = (Aweme) obj;
                        HotListStruct hotListStruct = aweme.getHotListStruct();
                        if (hotListStruct != null && hotListStruct.getRank() > 0 && !aweme.isTop() && aweme.getOriginAuthor() == null && aweme.getMusicStarter() == null && aweme.getMusicStarter() == null && !aweme.isEffectDesigner()) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList2);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Aweme aweme2 = (Aweme) it.next();
                        if (i2 >= i) {
                            break;
                        }
                        HotListStruct hotListStruct2 = aweme2.getHotListStruct();
                        if (hotListStruct2 != null && LIZJ(aweme2)) {
                            hotListStruct2.setCanShowHotSpotLabel(true);
                            i2++;
                        }
                    }
                }
                return i2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final C0YZM getHotspotGuideHelper() {
        return HotspotGuideHelperV2.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isHotSpotChannelShowing() {
        return C1121870fBu.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createDetailPagePanelHotspotModule() {
        return new DetailPagePanelHotspotModule();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createFeedLayerMaskQModule() {
        return new FeedLayerMaskBottomHotListV2Module();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createFeedLayerMaskQModuleV2() {
        return new FeedLayerMaskBottomHotListV3Module();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createHotSpotListQModule() {
        return new FeedBottomHotListV2Module(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createSearchOuterHotspotModule() {
        return new SearchOuterHotspotModule();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final BaseComponent<? extends ViewModel> getLandingComponent() {
        return new HotSpotLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isHotSpotShootSameAIStyleEnable() {
        return HotSpotShootSameAIStyleAB.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final long getClientAIPrefetchDelayTime() {
        C960080ayx c960080ayxLIZ = HotSpotPrefetchSearchAB.LIZ();
        if (c960080ayxLIZ != null) {
            return c960080ayxLIZ.LIZ();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final C19P7 getHotSpotYellowBarPreloadConfig() {
        C19P7 c19p7 = HotSearchVideoGuideTouchPreloadConfigAB.LIZ;
        return (C19P7) HotSearchVideoGuideTouchPreloadConfigAB.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableHotSoonCommonBottomBar() {
        return ((Boolean) HotspotHotSoonCommonBottomBarAb.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableHotspotSearchAIPullRefresh() {
        Lazy lazy = HotSpotSearchAIPullRefreshAB.LIZ;
        return ((Boolean) HotSpotSearchAIPullRefreshAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableHotspotSearchAITab() {
        Lazy lazy = HotspotSearchAITabAb.LIZ;
        return ((Boolean) HotspotSearchAITabAb.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableSearchPrefetch() {
        C960080ayx c960080ayx = HotSpotPrefetchSearchAB.LIZ;
        return ((Boolean) HotSpotPrefetchSearchAB.LIZJ.getValue()).booleanValue();
    }

    public static IHotSpotFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHotSpotFeedService.class, false);
        if (serviceFromMap != null) {
            return (IHotSpotFeedService) serviceFromMap;
        }
        return new HotSpotFeedService();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final int getHotspotCacheMaxSize() {
        C631950Ojm c631950Ojm = (C631950Ojm) HotSpotCacheDirAB.LIZIZ.getValue();
        if (c631950Ojm != null) {
            return c631950Ojm.LIZIZ();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableCustomChannelBackground() {
        C552720LfH c552720LfH = (C552720LfH) HotSpotChannelBackgroundAB.LIZJ.getValue();
        if (c552720LfH != null) {
            return c552720LfH.LIZ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableHotCombineWidgetGuide() {
        C775840UOt c775840UOt;
        if (HotspotWidgetCombineGuideExperiment.LIZ() || ((c775840UOt = (C775840UOt) HotspotPushGuideExperiment.LIZIZ.getValue()) != null && c775840UOt.LIZIZ())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableHotspotCacheDir() {
        C631950Ojm c631950Ojm = (C631950Ojm) HotSpotCacheDirAB.LIZIZ.getValue();
        if (c631950Ojm != null && c631950Ojm.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isHotSearchBillboardEnable() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(6))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final Fragment getHotSpotXTabFragment() {
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "FullFeedExtensionsFactoryKey", "homepage_trending");
        C552720LfH c552720LfH = (C552720LfH) HotSpotChannelBackgroundAB.LIZJ.getValue();
        if (c552720LfH != null && c552720LfH.LIZ()) {
            HotspotBackgroundPrefetch.LIZ.getClass();
            HotspotBackgroundPrefetch.LIZ(null);
        }
        SkyLightFullFeedFragment skyLightFullFeedFragment = new SkyLightFullFeedFragment() { // from class: X.1B1S
            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/hotspot/xtab/common/HotSpotChannelRefactorFragment";
            }

            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "HotSpotChannelRefactorFragment";
            }

            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment
            public final C1008750cFS RV() {
                return new C1008750cFS(SV()) { // from class: X.0cMi
                    public final FullFeedExtensionsFactory e;
                    public final Lazy f;
                    public boolean g;

                    @Override // X.C1008750cFS
                    public final Object clone() {
                        return super.clone();
                    }

                    @Override // X.C1008750cFS, X.C0G80
                    public final /* bridge */ /* synthetic */ void handleData(Object obj) throws JSONException {
                        handleData((FeedItemList) obj);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ext);
                        Intrinsics.checkNotNullParameter(ext, "ext");
                        this.e = ext;
                        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(645));
                        this.g = true;
                    }

                    @Override // X.AbstractC1023460cdB, X.C0G80
                    public final boolean sendRequest(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        boolean zSendRequest = super.sendRequest(Arrays.copyOf(params, params.length));
                        if (HotSpotChannelCacheAB.LIZ() && this.mListQueryType == 1 && this.g) {
                            C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0cbY
                                /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
                                @Override // java.util.concurrent.Callable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.Object call() {
                                    /*
                                        r5 = this;
                                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotCacheOptimizeAB.LIZ
                                        boolean r0 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheAB.LIZ()
                                        r4 = 2
                                        r3 = 1
                                        if (r0 == 0) goto L2d
                                        kotlin.Lazy r1 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotCacheOptimizeAB.LIZ
                                        java.lang.Object r0 = r1.getValue()
                                        java.lang.Number r0 = (java.lang.Number) r0
                                        int r0 = r0.intValue()
                                        if (r0 == r3) goto L24
                                        java.lang.Object r0 = r1.getValue()
                                        java.lang.Number r0 = (java.lang.Number) r0
                                        int r0 = r0.intValue()
                                        if (r0 != r4) goto L2d
                                    L24:
                                        r0 = 1
                                    L25:
                                        if (r0 == 0) goto L88
                                        X.0cba r0 = X.C1022470cba.LIZ
                                        r0.getClass()
                                        goto L2f
                                    L2d:
                                        r0 = 0
                                        goto L25
                                    L2f:
                                        java.util.concurrent.atomic.AtomicReference<java.util.concurrent.CountDownLatch> r0 = X.C1022470cba.LIZJ     // Catch: java.lang.Throwable -> L6d
                                        java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L6d
                                        java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0     // Catch: java.lang.Throwable -> L6d
                                        r0.await()     // Catch: java.lang.Throwable -> L6d
                                        X.0cMm r2 = X.C1022470cba.LIZIZ     // Catch: java.lang.Throwable -> L6d
                                        if (r2 == 0) goto L67
                                        boolean r0 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelCacheAB.LIZ()     // Catch: java.lang.Throwable -> L6d
                                        if (r0 == 0) goto L53
                                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.hotspot.ab.HotSpotCacheOptimizeAB.LIZ     // Catch: java.lang.Throwable -> L6d
                                        java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6d
                                        java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L6d
                                        int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L6d
                                        if (r0 != r4) goto L53
                                        goto L54
                                    L53:
                                        r3 = 0
                                    L54:
                                        if (r3 == 0) goto L67
                                        boolean r0 = r2 instanceof X.C1013280cMl     // Catch: java.lang.Throwable -> L6d
                                        if (r0 == 0) goto L67
                                        com.ss.android.ugc.aweme.video.IPlayerManager r1 = X.C1690690tzM.LIZJ()     // Catch: java.lang.Throwable -> L6d
                                        X.0cMl r2 = (X.C1013280cMl) r2     // Catch: java.lang.Throwable -> L6d
                                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ     // Catch: java.lang.Throwable -> L6d
                                        com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3 r1 = (com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3) r1     // Catch: java.lang.Throwable -> L6d
                                        r1.LLFFF(r0)     // Catch: java.lang.Throwable -> L6d
                                    L67:
                                        X.0cMm r1 = X.C1022470cba.LIZIZ     // Catch: java.lang.Throwable -> L6d
                                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L6d
                                        goto L80
                                    L6d:
                                        r4 = move-exception
                                        java.lang.String r3 = "java/lang/Throwable"
                                        java.lang.String r2 = "1"
                                        java.lang.String r1 = "c.s.a.u.aw.hot.xt.ca.rep.HotSpotChannelDiskCacheManager"
                                        java.lang.String r0 = "gca"
                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                                        kotlin.Result.m1866constructorimpl(r1)
                                    L80:
                                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                                        if (r0 == 0) goto L87
                                        r1 = 0
                                    L87:
                                        return r1
                                    L88:
                                        com.ss.android.ugc.aweme.hotspot.xtab.cache.repository.HotSpotChannelDiskCache r0 = com.ss.android.ugc.aweme.hotspot.xtab.cache.repository.HotSpotChannelDiskCache.LIZ
                                        X.0cMm r1 = r0.LIZ()
                                        return r1
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1022450cbY.call():java.lang.Object");
                                }
                            }, 2147483646);
                        }
                        return zSendRequest;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C1008750cFS
                    /* renamed from: LJIIJJI */
                    public final void handleData(FeedItemList feedItemList) throws JSONException {
                        FeedItemList feedItemList2;
                        List<Aweme> items;
                        List<Aweme> items2;
                        List<Aweme> listEmptyList;
                        List<Aweme> items3;
                        List<String> list;
                        List<Aweme> items4 = null;
                        if (this.mListQueryType == 1) {
                            if (feedItemList != null) {
                                items3 = feedItemList.getItems();
                            } else {
                                items3 = null;
                            }
                            if (this.g) {
                                list = C811902za.LIZ;
                            } else {
                                ((ArrayList) C811902za.LIZ).clear();
                                list = C811902za.LIZIZ;
                            }
                            list.clear();
                            if (items3 != null) {
                                Iterator<T> it = items3.iterator();
                                while (it.hasNext()) {
                                    String aid = ((Aweme) it.next()).getAid();
                                    if (aid != null) {
                                        list.add(aid);
                                    }
                                }
                            }
                        }
                        if (HotSpotChannelCacheAB.LIZ() && this.mListQueryType == 1 && this.g && (feedItemList2 = (FeedItemList) this.mData) != null && (items = feedItemList2.getItems()) != null && (!items.isEmpty()) && feedItemList != null && (items2 = feedItemList.getItems()) != null) {
                            FeedItemList feedItemList3 = (FeedItemList) this.mData;
                            if (feedItemList3 == null || (listEmptyList = feedItemList3.getItems()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            items2.addAll(0, listEmptyList);
                        }
                        super.handleData(feedItemList);
                        FeedItemList feedItemList4 = (FeedItemList) this.mData;
                        if (feedItemList4 != null) {
                            items4 = feedItemList4.getItems();
                        }
                        C811902za.LIZJ = items4;
                        if (this.mListQueryType == 1 && this.g) {
                            this.g = false;
                        }
                    }

                    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
                    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
                    public final void handleMsg(Message message) {
                        Object obj;
                        String string;
                        if (HotSpotChannelCacheAB.LIZ()) {
                            boolean z = false;
                            if (message != null && message.what == 2147483646) {
                                C2202291B1c.LIZJ(HotSpotChannelLaunchState.CACHE_DATA_BACK);
                                AbstractC1013290cMm abstractC1013290cMm = null;
                                if (this.mData != 0) {
                                    C1013240cMh.LIZIZ(2, null, null);
                                    return;
                                }
                                Bundle routeParams = ((IHomePageRouteService) this.f.getValue()).getRouteParams();
                                if (routeParams != null && (string = routeParams.getString("seed_gid_list")) != null && string.length() > 0) {
                                    z = true;
                                }
                                int iIntValue = -1;
                                if (z) {
                                    C1013240cMh.LIZIZ(-1, null, null);
                                    return;
                                }
                                if (message != null) {
                                    obj = message.obj;
                                } else {
                                    obj = null;
                                }
                                if (obj instanceof AbstractC1013290cMm) {
                                    abstractC1013290cMm = (AbstractC1013290cMm) obj;
                                }
                                if (abstractC1013290cMm instanceof C1013280cMl) {
                                    C1013280cMl c1013280cMl = (C1013280cMl) abstractC1013290cMm;
                                    String aid = c1013280cMl.LIZ.getAid();
                                    Integer numValueOf = Integer.valueOf(c1013280cMl.LIZIZ);
                                    CrashlyticsWrapper.log(4, "HotSpotChannelDiskCache", "HotSpotChannelCacheSuccess");
                                    if (numValueOf != null) {
                                        iIntValue = numValueOf.intValue();
                                    }
                                    C1013240cMh.LIZJ(1, iIntValue, aid);
                                    HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactoryLIZ = C1009350cGQ.LIZ(this.a);
                                    if (hotSpotXTabExtensionsFactoryLIZ != null) {
                                        hotSpotXTabExtensionsFactoryLIZ.b = c1013280cMl.LIZ.getAid();
                                    }
                                    ?? feedItemList = new FeedItemList();
                                    feedItemList.setItems(CollectionsKt__CollectionsJVMKt.listOf(c1013280cMl.LIZ));
                                    this.mData = feedItemList;
                                    List<InterfaceC410620Fwf> list = this.mNotifyListeners;
                                    if (list != null) {
                                        Iterator<T> it = list.iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC410620Fwf) it.next()).onSuccess();
                                        }
                                    }
                                }
                                if (!(abstractC1013290cMm instanceof C1013270cMk)) {
                                    return;
                                }
                                C1013270cMk c1013270cMk = (C1013270cMk) abstractC1013290cMm;
                                C1013240cMh.LIZIZ(c1013270cMk.LIZ, Integer.valueOf(c1013270cMk.LIZIZ), c1013270cMk.LIZJ);
                                return;
                            }
                        }
                        super.handleMsg(message);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroy() {
                HotSpotXTabExtensionsFactory hotSpotXTabExtensionsFactory;
                super.onDestroy();
                HotspotBackgroundPrefetch.LIZ.getClass();
                HotspotBackgroundPrefetch.LIZIZ = null;
                ((ArrayList) C811902za.LIZ).clear();
                ((ArrayList) C811902za.LIZIZ).clear();
                C811902za.LIZJ = null;
                C1B1Y.LIZ = false;
                C1B1Y.LIZIZ = FoldSkyLightOnceStatus.NOT_SET;
                C1B1Y.LIZJ = false;
                if (((Boolean) HotSpotChannelCleanAB.LIZ.getValue()).booleanValue()) {
                    HotSpotChannelDataPreload.LIZ = true;
                    C2202291B1c.LIZJ.clear();
                    C2202291B1c.LJ.clear();
                    C2202291B1c.LIZLLL = false;
                    if (HotSpotChannelPushOptAB.LIZ()) {
                        FullFeedExtensionsFactory fullFeedExtensionsFactorySV = SV();
                        if ((fullFeedExtensionsFactorySV instanceof HotSpotXTabExtensionsFactory) && (hotSpotXTabExtensionsFactory = (HotSpotXTabExtensionsFactory) fullFeedExtensionsFactorySV) != null) {
                            hotSpotXTabExtensionsFactory.a = false;
                            hotSpotXTabExtensionsFactory.b = null;
                            hotSpotXTabExtensionsFactory.d = ((Boolean) HotSpotFirstSkyLightShow.LIZIZ.getValue()).booleanValue();
                            hotSpotXTabExtensionsFactory.f = true;
                            hotSpotXTabExtensionsFactory.g = true;
                            hotSpotXTabExtensionsFactory.h = 0;
                            hotSpotXTabExtensionsFactory.i = true;
                        }
                        C1B1T.LIZ.getClass();
                        C1B1T.LIZLLL = null;
                        C1B1T.LJ = null;
                        C1B1T.LJFF = null;
                        C1B1T.LJI = null;
                        C1B1T.LJII = true;
                        C1B1T.LJIIIIZZ = false;
                        C1B1T.LJIIIZ = false;
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment, X.C1B2O
            public final void handlePageStop(boolean z) {
                super.handlePageStop(z);
                BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
            }

            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment, X.C1B2O
            public final void handlePageResume(boolean z) {
                super.handlePageResume(z);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            }

            @Override // com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment, X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle2) {
                super.onCreate(bundle2);
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.FRAGMENT_GET);
                if (TextUtils.isEmpty(C2202291B1c.LIZIZ)) {
                    C2202291B1c.LIZIZ = "slide";
                }
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.FRAGMENT_CREATE);
                if (HotSpotChannelPlayerAB.LIZIZ) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LL();
                }
                if (((Boolean) HotSpotChannelInitAB.LIZ.getValue()).booleanValue()) {
                    HotSpotChannelDataPreload.LIZIZ(0);
                }
                BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b293805", (String) null);
            }
        };
        skyLightFullFeedFragment.setArguments(bundle);
        return skyLightFullFeedFragment;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isClientAIPrefetchSearch() {
        boolean z;
        C960080ayx c960080ayxLIZ = HotSpotPrefetchSearchAB.LIZ();
        if (c960080ayxLIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isClientAIPrefetch ");
        if ((c960080ayxLIZ.LIZJ() & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if ((c960080ayxLIZ.LIZJ() & 4) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableClickSearchPrefetch() {
        boolean z;
        C960080ayx c960080ayxLIZ = HotSpotPrefetchSearchAB.LIZ();
        if (c960080ayxLIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isClickPrefetch ");
        if ((c960080ayxLIZ.LIZJ() & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if ((c960080ayxLIZ.LIZJ() & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnablePressSearchPrefetch() {
        boolean z;
        C960080ayx c960080ayxLIZ = HotSpotPrefetchSearchAB.LIZ();
        if (c960080ayxLIZ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPressPrefetch ");
        if ((c960080ayxLIZ.LIZJ() & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if ((c960080ayxLIZ.LIZJ() & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final Map<String, Integer> getHotSpotFeedBottomViewLayoutIds() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("bottom_yellow_bar_container", Integer.valueOf(R.id.b___res_0x7f0a1320)), TuplesKt.to("normal_container", Integer.valueOf(R.id.r_a_res_0x7f0a78d4)), TuplesKt.to("head_icon_container", Integer.valueOf(R.id.kj9)), TuplesKt.to("head_icon", Integer.valueOf(R.id.kj8)), TuplesKt.to("hot_word_live_ic", Integer.valueOf(R.id.ks9)), TuplesKt.to("head_crown_icon", Integer.valueOf(R.id.kj3)), TuplesKt.to("hot_spot_rank_container", Integer.valueOf(R.id.ksp)), TuplesKt.to("hot_spot_rank_container_new", Integer.valueOf(R.id.ksq)), TuplesKt.to("head_text", Integer.valueOf(R.id.kk0)), TuplesKt.to("title_text", Integer.valueOf(R.id.v02)), TuplesKt.to("tail_text", Integer.valueOf(R.id.z0q)), TuplesKt.to("tail_icon", Integer.valueOf(R.id.z0k)), TuplesKt.to("normal_container_text", Integer.valueOf(R.id.r_b_res_0x7f0a78d5)));
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createCommentHotSpotListQModule(String str) {
        return new FeedCommentBottomHotListV2Module(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createFollowHotSpotListQModule(String str) {
        return new FeedFollowBottomHotListModule(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final HotSpotBoardDisplayInfo createHotSpotBoardDisplayInfo(String str) {
        return new HotSpotBoardDisplayInfoImpl(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void changeRelateStateByHotSpotHelper(boolean z) {
        Boolean bool = C1270860j4D.LIZ;
        C1270860j4D.LIZ = Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final C19PF createHotSpotBrandViewHolder(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        return new HotSpotBrandViewHolder(viewStub);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final C0Y7Q createHotSpotDogTagView(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        int i = SpotNewBrandDogTagView.j;
        return new SpotNewBrandDogTagView(container);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createHotSpotListQModule(String str) {
        return new FeedBottomHotListV2Module(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final C19PN createHotSpotTopWidget(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        int i = HotSpotTopNLabel.g;
        return new HotSpotTopNLabel(container);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final LynxUIWrapper<? extends View> createLynxStrokeView(final C1572290quO context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1533550ptu<C05O4>(context) { // from class: X.19PQ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @LynxProp(name = "text")
            public final void data(String str) {
                boolean z;
                if (str == null) {
                    return;
                }
                HotSpotTopNLabelWithOutPadding hotSpotTopNLabelWithOutPadding = getMInnerView().a;
                hotSpotTopNLabelWithOutPadding.getClass();
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Object value = hotSpotTopNLabelWithOutPadding.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((View) value).setVisibility(8);
                } else {
                    Object value2 = hotSpotTopNLabelWithOutPadding.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((View) value2).setVisibility(0);
                }
                Object value3 = hotSpotTopNLabelWithOutPadding.LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((TextView) value3).setText(str);
            }

            @LynxProp(name = "rank")
            public final void rank(int i) {
                HotSpotTopNLabelWithOutPadding hotSpotTopNLabelWithOutPadding = getMInnerView().a;
                if (i <= 0) {
                    Object value = hotSpotTopNLabelWithOutPadding.LJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((View) value).setVisibility(8);
                    Object value2 = hotSpotTopNLabelWithOutPadding.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((View) value2).setVisibility(8);
                    return;
                }
                Object value3 = hotSpotTopNLabelWithOutPadding.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((View) value3).setVisibility(0);
                Object value4 = hotSpotTopNLabelWithOutPadding.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                ((View) value4).setVisibility(0);
                Object value5 = hotSpotTopNLabelWithOutPadding.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                ((TextView) value5).setText(String.valueOf(i));
            }

            @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
            public final View createView(Context context2, Object obj) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new C05O4(context2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final HotSearchItem getCurSpot(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1320190kLm.LIZJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final InterfaceC1193530h3U getHotSpotTabLayout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0BTC(context);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final Map<String, String> getMap(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1320190kLm.LJ(context, false);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isHotSpotListQModule(QUIModule qUIModule) {
        if (qUIModule == null || !(qUIModule instanceof FeedBottomHotListV2Module)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isTrendingNew(HotSearchItem hotSearchItem) {
        if (hotSearchItem == null) {
            return false;
        }
        return hotSearchItem.isTrending();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final List<IBridgeMethod> registerHotSpotModuleBridge(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return CollectionsKt__CollectionsJVMKt.listOf(new ShowSearchBubbleMethod(factory));
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final List<AbstractC1559250qZM> getHotSpotLynxBehaviour(ContextProviderFactory contextProviderFactory) {
        new Object() { // from class: X.19PJ
        };
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1559250qZM[]{new AbstractC1559250qZM() { // from class: X.19PG
            @Override // X.AbstractC1559250qZM
            public final LynxUIWrapper<? extends View> LIZ(C1572290quO context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1533550ptu<C1326950kWg>(context) { // from class: X.0kWh
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @LynxPropWrapper(name = "schema-config")
                    public final void setSchemaConfig(ReadableMapWrapper readableMapWrapper) {
                        if (readableMapWrapper == null) {
                            return;
                        }
                        getMInnerView().setSchemaConfig$hotspotfeed_release(readableMapWrapper);
                    }

                    @LynxPropWrapper(name = "session-id")
                    public final void setSessionId(String str) {
                        if (str == null) {
                            return;
                        }
                        getMInnerView().LIZ(str);
                    }

                    @LynxPropWrapper(name = "right-margin")
                    public final void setLeftMargin(Integer num) {
                        if (num != null) {
                            num.intValue();
                            getMInnerView().setLeftMargin$hotspotfeed_release(UnitUtils.dp2px(num.intValue()));
                        }
                    }

                    @LynxPropWrapper(name = "left-margin")
                    public final void setRightMargin(Integer num) {
                        if (num != null) {
                            num.intValue();
                            getMInnerView().setRightMargin$hotspotfeed_release(UnitUtils.dp2px(num.intValue()));
                        }
                    }

                    @LynxPropWrapper(name = "height")
                    public final void setVideoHeight(Integer num) {
                        if (num != null) {
                            num.intValue();
                            getMInnerView().setHolderHeight$hotspotfeed_release(UnitUtils.dp2px(num.intValue()));
                        }
                    }

                    @LynxPropWrapper(name = "item-space")
                    public final void setVideoMargin(Integer num) {
                        if (num != null) {
                            num.intValue();
                            getMInnerView().setItemSpace$hotspotfeed_release(UnitUtils.dp2px(num.intValue()));
                        }
                    }

                    @LynxPropWrapper(name = "width")
                    public final void setVideoWidth(Integer num) {
                        if (num != null) {
                            num.intValue();
                            getMInnerView().setHolderWidth$hotspotfeed_release(UnitUtils.dp2px(num.intValue()));
                        }
                    }

                    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
                    public final View createView(Context context2, Object obj) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new C1326950kWg(context2);
                    }
                };
            }
        }, new AbstractC1559250qZM() { // from class: X.0quG
            @Override // X.AbstractC1559250qZM
            public final LynxUIWrapper<? extends View> LIZ(C1572290quO context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new AbstractC1533550ptu<C301060BkL>(context) { // from class: X.0BkP
                    @LynxPropWrapper(name = "active-border-color")
                    public final void setActiveBorderColor(Integer num) {
                        if (num != null) {
                            num.intValue();
                        }
                    }

                    @LynxPropWrapper(name = "active-border-width")
                    public final void setActiveBorderWidth(Float f) {
                        if (f != null) {
                            f.floatValue();
                        }
                    }

                    @LynxPropWrapper(name = "img-active-padding")
                    public final void setImagePadding(Float f) {
                        if (f != null) {
                            f.floatValue();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @LynxPropWrapper(name = "data")
                    public final void setData(Object obj) {
                        if (obj == null) {
                            return;
                        }
                        getMInnerView().setData(GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), obj));
                    }

                    @LynxPropWrapper(name = "img-scale")
                    public final void setImageActiveScale(Float f) {
                        if (f != null) {
                            f.floatValue();
                            getMInnerView().setImgScale(f.floatValue());
                        }
                    }

                    @LynxPropWrapper(name = "img-active-height")
                    public final void setImageHeight(Float f) {
                        if (f != null) {
                            f.floatValue();
                            getMInnerView().setImgHeight(UIUtils.dip2Px(this.LJ, f.floatValue()));
                        }
                    }

                    @LynxPropWrapper(name = "img-radius")
                    public final void setImageRadius(Float f) {
                        if (f != null) {
                            f.floatValue();
                            getMInnerView().setImgRadius(UIUtils.dip2Px(this.LJ, f.floatValue()));
                        }
                    }

                    @LynxPropWrapper(name = "img-active-width")
                    public final void setImageWidth(Float f) {
                        if (f != null) {
                            f.floatValue();
                            getMInnerView().setImgWidth(UIUtils.dip2Px(this.LJ, f.floatValue()));
                        }
                    }

                    @LynxPropWrapper(name = "init-selected-index")
                    public final void setInitSelectedIndex(Integer num) {
                        if (num != null) {
                            num.intValue();
                            getMInnerView().setInitIndex(num.intValue());
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0BkS] */
                    @Override // com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper
                    public final View createView(Context c, Object obj) {
                        Intrinsics.checkNotNullParameter(c, "c");
                        return new C301060BkL(c, new InterfaceC301110BkQ() { // from class: X.0BkS
                            @Override // X.InterfaceC301110BkQ
                            public final void LIZ(int i, C0DDM c0ddm) {
                                HashMap map = new HashMap();
                                map.put("curr_index", Integer.valueOf(i));
                                map.put("curr_item", GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), c0ddm));
                                this.LIZ.LJ.LIZ.LIZ(new C301140BkT("endchange", map));
                            }
                        });
                    }
                };
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isTrendingPageHideAnchor(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        Integer type;
        if (aweme != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if ((anchorInfo == null || (type = anchorInfo.getType()) == null || type.intValue() != 10000) && (relationLabel = aweme.getRelationLabel()) != null && C1D2X.LIZ(relationLabel)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isTrendingPageHideAnchorV2(Aweme aweme) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        RelationDynamicLabel relationLabel;
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || commonAnchorBasicInfoStruct.type == 10000 || (relationLabel = aweme.getRelationLabel()) == null || !C1D2X.LIZ(relationLabel)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final String getAllSceneHotSpotMap(Aweme aweme) {
        HashMap<String, String> map;
        HashMap<String, String> extra;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aweme != null) {
            HotListStruct hotListStruct = aweme.getHotListStruct();
            if (hotListStruct != null && (extra = hotListStruct.getExtra()) != null) {
                linkedHashMap.putAll(extra);
            }
            List<BottomBarInfo> list = aweme.commonBarInfo;
            if (list != null) {
                for (BottomBarInfo bottomBarInfo : list) {
                    if (Intrinsics.areEqual(bottomBarInfo.id, BottomBarName.TRENDING_PAGE.getNameValue()) && (map = bottomBarInfo.tracerInfo) != null) {
                        linkedHashMap.putAll(map);
                    }
                }
            }
        }
        AhaUtil.Companion.getClass();
        String strMap2json = Json.INSTANCE.map2json(linkedHashMap);
        if (strMap2json != null && (!Intrinsics.areEqual(strMap2json, "{}"))) {
            return strMap2json;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean isEnableHotspotSearchTabPreload(String str) {
        List<String> listLIZIZ;
        HotSpotSearchTabPreloadAB hotSpotSearchTabPreloadAB = HotSpotSearchTabPreloadAB.LIZ;
        if (str != null) {
            hotSpotSearchTabPreloadAB.getClass();
            if (str.length() != 0) {
                hotSpotSearchTabPreloadAB.getClass();
                Lazy lazy = HotSpotSearchTabPreloadAB.LIZJ;
                if (Intrinsics.areEqual(((C038M) lazy.getValue()).LIZ(), Boolean.TRUE) && (listLIZIZ = ((C038M) lazy.getValue()).LIZIZ()) != null && listLIZIZ.contains(str)) {
                    return true;
                }
                return false;
            }
        }
        hotSpotSearchTabPreloadAB.getClass();
        return Intrinsics.areEqual(((C038M) HotSpotSearchTabPreloadAB.LIZJ.getValue()).LIZ(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean handleScannedHotSearchUri(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        final String strLIZIZ = C022H.LIZIZ(result, "id");
        if (TextUtils.isEmpty(strLIZIZ)) {
            return false;
        }
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(6))).booleanValue()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HotSpotFeedService_handleScannedHotSearchUri");
            transmitHandler.post(new Runnable() { // from class: X.07pt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    String str = strLIZIZ;
                    Intrinsics.checkNotNull(str);
                    int i = Integer.parseInt(str);
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f118c1a).show();
                                        return;
                                    }
                                    return;
                                }
                                DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f118c19).show();
                                return;
                            }
                            DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f118c17).show();
                            return;
                        }
                        DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f118c1b).show();
                        return;
                    }
                    DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f118c1c).show();
                }
            });
            EventBus.getDefault().post(new HandleSuccessEvent(2, 0, null, 6, null));
            return true;
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse(result));
        intent.putExtra("type", strLIZIZ);
        intent.putExtra("edition_uid", C022H.LIZIZ(result, "edition_uid"));
        if (currentActivity != null) {
            C1293090je4.LIZ(currentActivity, intent);
        }
        EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final QUIModule createJXHotSpotListQModule(String str, Integer num) {
        return new JXFeedBottomHotListV2Module(str, num);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final boolean matchForHotSpot(String str, String str2) {
        return C1320510kMI.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void launchHotSpot(Context context, HotSpotParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1320450kMC.LIZJ(context, param, null, 60);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void launchTrendingBoard(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1293090je4.LIZ(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void shootSameStyle(Activity activity, HotSpotShootModel hotSpotShootModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        HotSpotShootUtils.LJ(activity, hotSpotShootModel, true, true);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final Intent intent(Context context, HotSpotParam param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        return C1320450kMC.LIZ(context, param, str, false, null, false);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void launchHotSpot(Context context, HotSpotParam param, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, C1320450kMC.LIZ(context, param, null, false, null, z));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void mobEnterHomepageTrending(String str, String str2, String str3) {
        String str4;
        Set<String> setKeySet;
        String string;
        String str5 = "";
        if (C1BTA.LIZIZ.LJJIIJ("homepage_pad_hot")) {
            HashMap<String, String> map = C2202291B1c.LIZ;
            Bundle routeParams = HomePageRouteServiceImpl.LJIIIIZZ().getRouteParams();
            if (routeParams != null && (setKeySet = routeParams.keySet()) != null) {
                for (String str6 : setKeySet) {
                    Object obj = routeParams.get(str6);
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    map.put(str6, string);
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("enter_method", str3);
            eventMapBuilderNewBuilder.appendParam("tab_type", str);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_trending", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService", "com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService", "mobEnterHomepageTrending", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            map.clear();
        }
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        HashMap<String, String> map2 = C2202291B1c.LJ;
        map2.put("enter_from", str4);
        if (str3 != null) {
            str5 = str3;
        }
        map2.put("enter_method", str5);
        C1013240cMh.LIZ = str2;
        C1013240cMh.LIZIZ = str3;
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final HotSpotParam buildParam(HotListStruct hotListStruct, String str, Aweme aweme, String str2) {
        return new C1320440kMB(hotListStruct, str, aweme, str2).LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final Intent intent(Context context, HotSpotParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        return C1320450kMC.LIZ(context, param, str, z, null, false);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void hotSpotDiscussCommentBindView(Context context, Aweme aweme, ViewGroup rootView, View.OnClickListener clickListener, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C858930Xg0.LIZ(context, aweme, rootView, clickListener, str);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void hotSpotLatestProgressCommentBindView(Context context, Aweme aweme, ViewGroup rootView, View.OnClickListener clickListener, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C858920Xfz.LIZ(context, aweme, rootView, clickListener, str);
    }

    @Override // com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService
    public final void launchHotSpot(Context context, HotSpotParam param, String str, boolean z, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, C1320450kMC.LIZ(context, param, str, z, str2, z2));
        }
    }
}
