package com.bytedance.locallife.aweme.groupon.bizmodule.search;

import X.C012L;
import X.C1002310c54;
import X.C1003510c70;
import X.C1006140cBF;
import X.C1007020cCf;
import X.C1007870cE2;
import X.C1690660tzJ;
import X.C1B2O;
import X.C2035807rV;
import X.C2133108He;
import X.C2277208pL;
import X.C382901Ua;
import X.C404360FmZ;
import X.C507110Jnu;
import X.C547560LSt;
import X.C635702Tg;
import X.C972340bIj;
import X.C972350bIk;
import X.C972460bIv;
import X.C972830bJW;
import X.C973460bKX;
import X.C973590bKk;
import X.C973600bKl;
import X.C974610bMO;
import X.C975700bO9;
import X.C975750bOE;
import X.C976230bP0;
import X.C977960bRn;
import X.C979750bUg;
import X.C979790bUk;
import X.C980760bWJ;
import X.C981560bXb;
import X.C981620bXh;
import X.C983060ba1;
import X.C983130ba8;
import X.C983940bbR;
import X.C987330bgu;
import X.C987350bgw;
import X.C987360bgx;
import X.C987380bgz;
import X.C987410bh2;
import X.C987470bh8;
import X.C987930bhs;
import X.C987950bhu;
import X.C989620bkb;
import X.C990460blx;
import X.C990600bmB;
import X.C990710bmM;
import X.C997300bwz;
import X.InterfaceC972330bIi;
import X.InterfaceC972360bIl;
import X.InterfaceC972370bIm;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975600bNz;
import X.InterfaceC981650bXk;
import X.InterfaceC987320bgt;
import X.InterfaceC987370bgy;
import X.InterfaceC987430bh4;
import X.InterfaceC987450bh6;
import X.ViewOnClickListenerC1225604k7;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponSearchRefreshInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh.NearbyDualFeedViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.view.NearbyFeedStyleAnimSwitch;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.mob.TopToolEntranceFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.Config;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceSetting;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleInitConfig;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleSwitch;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordPrefetchExp;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2Search extends C981620bXh implements InterfaceC972370bIm, InterfaceC972360bIl, InterfaceC987320bgt, InterfaceC973700bKv {
    public static int A;
    public final LifecycleOwner a;
    public ViewGroup b;
    public final C1007020cCf c;
    public final InterfaceC973680bKt d;
    public final C1B2O e;
    public final NearbyContainerViewModel f;
    public PoiSearchBar g;
    public C990600bmB h;
    public View i;
    public FrameLayout j;
    public final Lazy k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7936m;
    public final NearbyDualFeedViewModel n;
    public final C980760bWJ o;
    public final Lazy p;
    public final Lazy q;
    public final NearbyDiamondVM r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7937t;
    public final ViewOnClickListenerC1225604k7 u;
    public final C987330bgu v;
    public final Lazy w;
    public final C981560bXb x;
    public static int y = -1;
    public static int z = 1;
    public static String B = "";
    public static String C = "";
    public static String D = "";

    public final C987930bhs LLJJJIL() {
        return (C987930bhs) this.p.getValue();
    }

    public final TopToolEntranceManager LLJL() {
        return (TopToolEntranceManager) this.s.getValue();
    }

    @Override // X.InterfaceC987320bgt
    public final void Yo() {
        zn0(null, null, Integer.valueOf(this.f7936m), null);
    }

    @Override // X.InterfaceC987320bgt
    public final FrameLayout dS0() {
        C990600bmB c990600bmB = this.h;
        if (c990600bmB == null) {
            return null;
        }
        return c990600bmB.getTopResourceContainer();
    }

    @Override // X.InterfaceC987320bgt
    public final FrameLayout getTopLeftContainer() {
        FrameLayout frameLayout = this.j;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBarLeftContainer");
            return null;
        }
        return frameLayout;
    }

    public final C972340bIj<C987350bgw, C987410bh2> LLJJJJ() {
        return new C972340bIj<>("search", this, new ALambdaS907S0100000_23(this, 84), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW), LLJJL());
    }

    public final void LLJLLL() {
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.d.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LJIIIIZZ(this.x.d);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.d.LIZ();
        if (interfaceC981650bXkLIZ2 != null) {
            interfaceC981650bXkLIZ2.LIZLLL(this.x);
        }
    }

    @Override // X.InterfaceC987320bgt
    public final View N2() {
        InterfaceC987370bgy interfaceC987370bgy;
        C987380bgz c987380bgz = (C987380bgz) this.k.getValue();
        if (c987380bgz == null || (interfaceC987370bgy = c987380bgz.a) == null) {
            return null;
        }
        return interfaceC987370bgy.N2();
    }

    @Override // X.InterfaceC987320bgt
    public final Integer id1() {
        C990600bmB c990600bmB = this.h;
        if (c990600bmB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
            c990600bmB = null;
        }
        return Integer.valueOf(c990600bmB.getHeight());
    }

    public static List LLJJL() {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(RefreshType.PULL_DOWN, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.CLICK_BOTTOM_NAV, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.CLICK_ITEM, RefreshType.SCROLL_X_ITEM, RefreshType.ENTER_NEARBY, RefreshType.TRIGGER_SEARCH_V1);
        if (C012L.LIZ) {
            arrayListArrayListOf.add(RefreshType.INIT_SEARCH);
            return arrayListArrayListOf;
        }
        arrayListArrayListOf.add(RefreshType.INIT);
        return arrayListArrayListOf;
    }

    @Override // X.InterfaceC972370bIm
    public final C972350bIk<C987350bgw, C987410bh2> LLIZ() {
        return new C972350bIk<>("search", this, new ALambdaS907S0100000_23(this, 92), CollectionsKt__CollectionsKt.arrayListOf(RefreshScene.NOW), LLJJL(), (Function1) null, 96);
    }

    public final void e31() {
        boolean zLIZLLL;
        InterfaceC987370bgy interfaceC987370bgy;
        InterfaceC987450bh6 interfaceC987450bh6LJ = this.d.LJ();
        if (interfaceC987450bh6LJ != null) {
            zLIZLLL = interfaceC987450bh6LJ.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        PoiSearchBar poiSearchBar = this.g;
        C990600bmB c990600bmB = null;
        if (poiSearchBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            poiSearchBar = null;
        }
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig = poiSearchBar.g;
        if (nearbyC2SearchStyleConfig != null && nearbyC2SearchStyleConfig.getStyle() == 0) {
            if (zLIZLLL) {
                poiSearchBar.LIZ(R.id.fl_intput_hint_container).setBackgroundResource(R.drawable.__res_0x7f084a7d);
            } else {
                poiSearchBar.LIZ(R.id.fl_intput_hint_container).setBackgroundResource(R.drawable.__res_0x7f084a7c);
            }
        }
        C990600bmB c990600bmB2 = this.h;
        if (c990600bmB2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
        } else {
            c990600bmB = c990600bmB2;
        }
        if (zLIZLLL) {
            NearbyFeedStyleSwitch nearbyFeedStyleSwitch = c990600bmB.j;
            if (nearbyFeedStyleSwitch != null) {
                nearbyFeedStyleSwitch.setBackgroundResource(R.drawable.__res_0x7f0849d5);
            }
        } else {
            NearbyFeedStyleSwitch nearbyFeedStyleSwitch2 = c990600bmB.j;
            if (nearbyFeedStyleSwitch2 != null) {
                nearbyFeedStyleSwitch2.setBackgroundResource(R.drawable.__res_0x7f0849d4);
            }
        }
        C987380bgz c987380bgz = (C987380bgz) this.k.getValue();
        if (c987380bgz != null && (interfaceC987370bgy = c987380bgz.a) != null) {
            interfaceC987370bgy.LIZ(zLIZLLL);
        }
    }

    public final void onDestroy() {
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.d.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LIZIZ(this.x);
        }
        PoiSearchBar poiSearchBar = this.g;
        if (poiSearchBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            poiSearchBar = null;
        }
        poiSearchBar.LJIIIIZZ(false, this.v);
        NearbyPageType pageType = this.d.getPageType();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(poiSearchBar.z);
        poiSearchBar.getNearbyC2SearchBarService().LIZIZ(pageType).unregister(poiSearchBar);
        C1003510c70 c1003510c70 = poiSearchBar.y;
        if (c1003510c70 != null) {
            DuxPopover duxPopover = c1003510c70.LIZ;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            c1003510c70.LIZ = null;
        }
        poiSearchBar.y = null;
        EventBusWrapper.unregister(poiSearchBar);
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = this.d.LIZ();
        if (interfaceC981650bXkLIZ2 != null) {
            interfaceC981650bXkLIZ2.LIZ(this.x.d);
        }
    }

    public final void onResume() {
        LiveData<Boolean> showSearchLD;
        NearbyContainerViewModel nearbyContainerViewModel;
        LiveData<Boolean> showSwitchBtnLD;
        NearbyContainerViewModel nearbyContainerViewModel2 = this.f;
        if (nearbyContainerViewModel2 != null && (showSearchLD = nearbyContainerViewModel2.getShowSearchLD()) != null && Intrinsics.areEqual(showSearchLD.getValue(), Boolean.TRUE) && (nearbyContainerViewModel = this.f) != null && (showSwitchBtnLD = nearbyContainerViewModel.getShowSwitchBtnLD()) != null && Intrinsics.areEqual(showSwitchBtnLD.getValue(), Boolean.TRUE)) {
            C987950bhu c987950bhu = LLJJJIL().e;
            if (c987950bhu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedStyleMob");
                c987950bhu = null;
            }
            c987950bhu.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("life_homepage_fresh_type", C997300bwz.LIZIZ(c987950bhu.LIZ));
            eventMapBuilderNewBuilder.appendParam("to_type", "full");
            eventMapBuilderNewBuilder.appendParam("current_location_city", NearbyC2CardMobUtils.LJI());
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("fresh_type_switch_show", mapBuilder);
        }
    }

    public final void LLJLL() {
        GrouponCacheSaasData grouponCacheSaasDataLJFF;
        long jLongValue;
        Long activityExpireTime;
        FrameLayout frameLayoutDS0;
        ViewGroup viewGroup;
        MutableLiveData<ElementGuideBubbleStruct> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        LiveData<String> livePlayGid;
        LiveData<Boolean> showSwitchBtnLD;
        LiveData<Boolean> showSearchLD;
        MutableLiveData mutableLiveData3;
        String str;
        NearbyContainerViewModel nearbyContainerViewModel;
        C987380bgz c987380bgz;
        String strLIZLLL;
        String strLIZIZ;
        C990710bmM c990710bmMLIZ;
        C990710bmM c990710bmMLIZ2;
        LinearLayout llSwitchFullContainer;
        LinearLayout llSwitchC2Container;
        LinearLayout llSwitchC2Container2;
        LinearLayout llSwitchFullContainer2;
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            Lazy lazy = GroupBuySearchInboxWordPrefetchExp.LIZ;
            if (!GroupBuySearchInboxWordPrefetchExp.LIZ(this.d.getPageType())) {
                LLJJIJIL(viewGroup2.getContext());
            }
            PoiSearchBar poiSearchBar = this.g;
            if (poiSearchBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                poiSearchBar = null;
            }
            poiSearchBar.getLayout();
            this.i = poiSearchBar;
            PoiSearchBar poiSearchBar2 = this.g;
            if (poiSearchBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                poiSearchBar2 = null;
            }
            this.j = poiSearchBar2.getTopLeftContainer();
            PoiSearchBar poiSearchBar3 = this.g;
            if (poiSearchBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                poiSearchBar3 = null;
            }
            y = poiSearchBar3.getCountToRefresh();
            C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
            boolean zLIZ = NearbyC2MultiTabOptExperiment.LIZ(this.d.getPageType());
            Context context = viewGroup2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InterfaceC973680bKt interfaceC973680bKt = this.d;
            View view = this.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBarView");
                view = null;
            }
            C990600bmB c990600bmB = new C990600bmB(context, interfaceC973680bKt, view, (C987360bgx) this.w.getValue(), (C987380bgz) this.k.getValue());
            if (!zLIZ) {
                NearbyFeedStyleSwitch flSwitch = c990600bmB.getFlSwitch();
                if (flSwitch != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flSwitch, new ACListenerS42S0100000_4(this, 79));
                }
                NearbyFeedStyleAnimSwitch floatAnimSwitch = c990600bmB.getFloatAnimSwitch();
                if (floatAnimSwitch != null && (llSwitchFullContainer2 = floatAnimSwitch.getLlSwitchFullContainer()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llSwitchFullContainer2, new ACListenerS42S0100000_4(this, 80));
                }
                NearbyFeedStyleAnimSwitch floatAnimSwitch2 = c990600bmB.getFloatAnimSwitch();
                if (floatAnimSwitch2 != null && (llSwitchC2Container2 = floatAnimSwitch2.getLlSwitchC2Container()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llSwitchC2Container2, new ACListenerS42S0100000_4(this, 81));
                }
                NearbyFeedStyleAnimSwitch floatAnimSwitch3 = c990600bmB.getFloatAnimSwitch();
                if (floatAnimSwitch3 != null && (llSwitchC2Container = floatAnimSwitch3.getLlSwitchC2Container()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llSwitchC2Container, new ACListenerS42S0100000_4(this, 82));
                }
                NearbyFeedStyleAnimSwitch fillAnimSwitch = c990600bmB.getFillAnimSwitch();
                if (fillAnimSwitch != null && (llSwitchFullContainer = fillAnimSwitch.getLlSwitchFullContainer()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(llSwitchFullContainer, new ACListenerS42S0100000_4(this, 83));
                }
                c990600bmB.setOnSwitchAnimConfirmClick(new ALambdaS835S0100000_4(this, 89));
                C972830bJW<NearbyFeedStyleInitConfig> c972830bJW = NearbyFeedStyleInitConfig.LJIIIIZZ;
                NearbyFeedStyleInitConfig nearbyFeedStyleInitConfigLIZ = c972830bJW.LIZ(this.d.getPageType(), true);
                if (nearbyFeedStyleInitConfigLIZ != null && (c990710bmMLIZ2 = nearbyFeedStyleInitConfigLIZ.LIZ()) != null) {
                    strLIZLLL = c990710bmMLIZ2.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                c990600bmB.setFullTitle(strLIZLLL);
                NearbyFeedStyleInitConfig nearbyFeedStyleInitConfigLIZ2 = c972830bJW.LIZ(this.d.getPageType(), true);
                if (nearbyFeedStyleInitConfigLIZ2 != null && (c990710bmMLIZ = nearbyFeedStyleInitConfigLIZ2.LIZ()) != null) {
                    strLIZIZ = c990710bmMLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                c990600bmB.setC2Title(strLIZIZ);
            }
            if (C1006140cBF.LJIIJ(this.d.getPageType()) != null) {
                NearbyCities.CityBean cityBeanLJIIJ = C1006140cBF.LJIIJ(this.d.getPageType());
                if (cityBeanLJIIJ != null) {
                    str = cityBeanLJIIJ.grouponCityName;
                    if (str != null && str.length() != 0 && (c987380bgz = (C987380bgz) this.k.getValue()) != null) {
                        c987380bgz.al1(str);
                    }
                }
                this.h = c990600bmB;
                viewGroup2.addView(c990600bmB);
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                if (!zLIZ && (nearbyContainerViewModel = this.f) != null) {
                    nearbyContainerViewModel.sendDualSwitchDidMountEvent(new C2035807rV());
                }
            } else {
                NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(this.d.getPageType());
                if (cityBeanLIZIZ != null) {
                    str = cityBeanLIZIZ.grouponCityName;
                    if (str != null) {
                        c987380bgz.al1(str);
                    }
                }
                this.h = c990600bmB;
                viewGroup2.addView(c990600bmB);
                viewGroup2.setClipChildren(false);
                viewGroup2.setClipToPadding(false);
                if (!zLIZ) {
                    nearbyContainerViewModel.sendDualSwitchDidMountEvent(new C2035807rV());
                }
            }
        }
        C980760bWJ c980760bWJ = this.o;
        if (c980760bWJ != null && (mutableLiveData3 = c980760bWJ.e) != null) {
            mutableLiveData3.observe(this.a, new AObjectS161S0100000_23(this, 6));
        }
        this.n.f.observe(this.a, new Observer() { // from class: X.0bgv
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String groupId = ((Aweme) obj).getGroupId();
                if (groupId != null) {
                    NearbyC2Search.B = groupId;
                }
            }
        });
        NearbyContainerViewModel nearbyContainerViewModel2 = this.f;
        if (nearbyContainerViewModel2 != null && (showSearchLD = nearbyContainerViewModel2.getShowSearchLD()) != null) {
            showSearchLD.observe(this.a, new C2277208pL(new ALambdaS907S0100000_23(this, 85)));
        }
        NearbyContainerViewModel nearbyContainerViewModel3 = this.f;
        if (nearbyContainerViewModel3 != null && (showSwitchBtnLD = nearbyContainerViewModel3.getShowSwitchBtnLD()) != null) {
            showSwitchBtnLD.observe(this.a, new C2277208pL(new ALambdaS907S0100000_23(this, 86)));
        }
        NearbyContainerViewModel nearbyContainerViewModel4 = this.f;
        if (nearbyContainerViewModel4 != null && (livePlayGid = nearbyContainerViewModel4.getLivePlayGid()) != null) {
            livePlayGid.observe(this.a, new C2277208pL(new ALambdaS907S0100000_23(this, 87)));
        }
        LLJJJIL().b.observe(this.a, new C2277208pL(new ALambdaS907S0100000_23(this, 88)));
        MutableLiveData<NearbySettingResponse> mutableLiveData4 = this.r.f;
        if (mutableLiveData4 != null) {
            mutableLiveData4.observe(this.e, new C2277208pL(new ALambdaS907S0100000_23(this, 89)));
        }
        C980760bWJ c980760bWJ2 = this.o;
        if (c980760bWJ2 != null && (mutableLiveData2 = c980760bWJ2.j) != null) {
            mutableLiveData2.observe(this.e, new C2277208pL(new ALambdaS907S0100000_23(this, 90)));
        }
        ((C983130ba8) this.q.getValue()).d.observe(this.e, new C2277208pL(new ALambdaS907S0100000_23(this, 91)));
        PoiSearchBar poiSearchBar4 = this.g;
        if (poiSearchBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            poiSearchBar4 = null;
        }
        NearbyPageType pageType = this.d.getPageType();
        poiSearchBar4.getClass();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        poiSearchBar4.getNearbyC2SearchBarService().LIZIZ(pageType).register(poiSearchBar4);
        EventBusWrapper.register(poiSearchBar4);
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.d.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJIIIIZZ(this);
        }
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null && (frameLayoutDS0 = dS0()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutDS0, R.id.i3d)) != null) {
            topToolEntranceManagerLLJL.LIZJ().c.observe(topToolEntranceManagerLLJL.LIZ.getFragment(), new C507110Jnu(new ALambdaS907S0100000_23(topToolEntranceManagerLLJL, 93)));
            topToolEntranceManagerLLJL.LIZJ().d.observe(topToolEntranceManagerLLJL.LIZ.getFragment(), new C507110Jnu(new ALambdaS907S0100000_23(topToolEntranceManagerLLJL, 94)));
            C977960bRn c977960bRnLIZ = C976230bP0.LIZ(topToolEntranceManagerLLJL.LIZ.getFragment());
            if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.i) != null) {
                mutableLiveData.observe(topToolEntranceManagerLLJL.LIZ.getFragment(), new C507110Jnu(new ALambdaS907S0100000_23(topToolEntranceManagerLLJL, 95)));
            }
            topToolEntranceManagerLLJL.LIZIZ = viewGroup;
            MutableLiveData<TopToolsEntranceStruct> mutableLiveData5 = topToolEntranceManagerLLJL.LIZJ().b;
            TopToolsEntranceStruct toolData = ((Config) GrouponTopToolEntranceSetting.LIZIZ.getValue()).getToolData();
            if (toolData != null) {
                toolData.setFromSetting(true);
            } else {
                toolData = null;
            }
            C635702Tg.LIZ(mutableLiveData5, toolData);
        }
        if (ActivityResourceOptExp.LIZ()) {
            C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW2 = NearbyC2SaasFeedCacheManager.LJIJ;
            NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(this.d.getPageType());
            if (nearbyC2SaasFeedCacheManagerLIZ != null && (grouponCacheSaasDataLJFF = nearbyC2SaasFeedCacheManagerLIZ.LJFF(true)) != null) {
                long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
                TabActivityBgStruct tabActivityBg = grouponCacheSaasDataLJFF.getTabActivityBg();
                if (tabActivityBg != null && (activityExpireTime = tabActivityBg.getActivityExpireTime()) != null) {
                    jLongValue = activityExpireTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (seconds < jLongValue) {
                    LLJLILLLLZIIL(grouponCacheSaasDataLJFF.getTabActivityBg(), grouponCacheSaasDataLJFF.getSearchStyleConfig());
                }
            }
        }
    }

    @Override // X.InterfaceC972370bIm
    public final void LJLJL(InterfaceC972330bIi data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC972360bIl
    public final void LLIILII(InterfaceC972330bIi data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC987320bgt
    public final void Us0(int i) {
        View view = this.i;
        if (view != null) {
            UIUtils.updateLayoutMargin(view, -3, i, -3, -3);
        }
    }

    @Override // X.InterfaceC987320bgt
    public final View I11(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!ab0(id)) {
            return null;
        }
        View viewXk1 = xk1(id);
        if (!(viewXk1 instanceof ViewGroup) || viewXk1 == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewXk1, R.id.k1y);
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        TopToolEntranceFmpManager topToolEntranceFmpManager;
        Intrinsics.checkNotNullParameter(params, "params");
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null && (topToolEntranceFmpManager = topToolEntranceManagerLLJL.LJ) != null && topToolEntranceFmpManager.LIZJ <= 0) {
            topToolEntranceFmpManager.LIZJ = System.currentTimeMillis();
        }
    }

    public static C987410bh2 LLJJJJLIIL(C973600bKl c973600bKl) {
        GrouponSearchRefreshInfo grouponSearchRefreshInfo;
        String refreshType;
        Map<Object, Object> refreshParams;
        Object obj = c973600bKl.LIZJ;
        Map<Object, Object> map = null;
        if (obj instanceof GrouponSearchRefreshInfo) {
            grouponSearchRefreshInfo = (GrouponSearchRefreshInfo) obj;
        } else {
            grouponSearchRefreshInfo = null;
        }
        if (grouponSearchRefreshInfo == null || (refreshType = grouponSearchRefreshInfo.getRefreshType()) == null) {
            refreshType = "";
        }
        if (grouponSearchRefreshInfo != null && (refreshParams = grouponSearchRefreshInfo.getRefreshParams()) != null) {
            MapsKt__MapsKt.emptyMap();
            map = refreshParams;
        }
        return new C987410bh2(refreshType, null, null, true, map, 0, 32);
    }

    @Override // X.InterfaceC987320bgt
    public final AbstractEntranceItem Hw0(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null) {
            Iterator it = ((ArrayList) topToolEntranceManagerLLJL.LIZJ).iterator();
            while (it.hasNext()) {
                AbstractEntranceItem abstractEntranceItem = (AbstractEntranceItem) it.next();
                if (abstractEntranceItem.LJFF(id)) {
                    return abstractEntranceItem;
                }
            }
            return null;
        }
        return null;
    }

    public final void LLJLIL(C1690660tzJ c1690660tzJ) {
        long j;
        PoiSearchBar poiSearchBar = this.g;
        if (poiSearchBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            poiSearchBar = null;
        }
        NearbyC2FmpManager nearbyC2FmpManager = (NearbyC2FmpManager) this.f7937t.getValue();
        if (nearbyC2FmpManager != null) {
            j = nearbyC2FmpManager.LJIJI;
        } else {
            j = -1;
        }
        poiSearchBar.setTabEnterTime(j);
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null) {
            Iterator it = ((ArrayList) topToolEntranceManagerLLJL.LIZJ).iterator();
            while (it.hasNext()) {
                ((AbstractEntranceItem) it.next()).LJIJ();
            }
        }
    }

    public final void LLJLLIL(SwitchFeedStyleEvent.ClickArea clickArea) {
        LLJJJIL().al1(clickArea, new HashMap<>());
        ((C983130ba8) this.q.getValue()).a.setValue(Unit.INSTANCE);
        NearbyContainerViewModel nearbyContainerViewModel = this.f;
        if (nearbyContainerViewModel != null) {
            nearbyContainerViewModel.switchFeedStyle(new SwitchFeedStyleEvent(clickArea), null);
        }
    }

    @Override // X.InterfaceC987320bgt
    public final boolean ab0(String id) {
        Boolean boolValueOf;
        boolean z2;
        Intrinsics.checkNotNullParameter(id, "id");
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null) {
            Iterator it = ((ArrayList) topToolEntranceManagerLLJL.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((AbstractEntranceItem) it.next()).LJFF(id)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = null;
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    @Override // X.InterfaceC987320bgt
    public final View xk1(String entranceName) {
        TopToolEntranceManager topToolEntranceManagerLLJL;
        Intrinsics.checkNotNullParameter(entranceName, "entranceName");
        if (Intrinsics.areEqual(entranceName, "activity_entrance")) {
            FrameLayout frameLayoutDS0 = dS0();
            if (frameLayoutDS0 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutDS0, R.id.i2p);
        }
        if (Intrinsics.areEqual(entranceName, "life_search")) {
            C990600bmB c990600bmB = this.h;
            if (c990600bmB == null) {
                return null;
            }
            return c990600bmB.getSearchContainer();
        }
        if (!ab0(entranceName) || (topToolEntranceManagerLLJL = LLJL()) == null) {
            return null;
        }
        return topToolEntranceManagerLLJL.LIZIZ(entranceName);
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(C973460bKX data) {
        HomepageRefreshParams homepageRefreshParams;
        Boolean boolValueOf;
        TopToolEntranceManager topToolEntranceManagerLLJL;
        Intrinsics.checkNotNullParameter(data, "data");
        if (ActivityResourceOptExp.LIZ() && !data.c) {
            return;
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            C987470bh8.LIZ(viewGroup, new C404360FmZ("search_layout", null, 0L, 6));
        }
        HomepageRefreshParams homepageRefreshParams2 = data.d;
        if ((homepageRefreshParams2 != null && homepageRefreshParams2.requestAll()) || ((homepageRefreshParams = data.d) != null && homepageRefreshParams.updateAll())) {
            LLJLILLLLZIIL(data.f, data.g);
        }
        HomepageRefreshParams homepageRefreshParams3 = data.d;
        if (homepageRefreshParams3 != null) {
            boolValueOf = Boolean.valueOf(homepageRefreshParams3.requestDiamond());
        } else {
            boolValueOf = null;
        }
        if (C547560LSt.LIZLLL(boolValueOf, false) && (topToolEntranceManagerLLJL = LLJL()) != null) {
            TopToolsEntranceStruct topToolsEntranceStruct = data.f2756t;
            TopToolEntranceFmpManager topToolEntranceFmpManager = topToolEntranceManagerLLJL.LJ;
            if (topToolEntranceFmpManager != null && topToolEntranceFmpManager.LIZLLL <= 0 && topToolEntranceFmpManager.LIZJ > 0) {
                topToolEntranceFmpManager.LIZLLL = System.currentTimeMillis();
            }
            topToolEntranceManagerLLJL.LIZJ().e.setValue(new Pair<>(null, Boolean.FALSE));
            C635702Tg.LIZ(topToolEntranceManagerLLJL.LIZJ().b, topToolsEntranceStruct);
        }
    }

    public final void LLJJIJIL(Context context) {
        String strLJIIJ;
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfigLIZIZ;
        String str;
        boolean z2;
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfigLIZIZ2;
        if (context == null) {
            return;
        }
        NearbyPageType pageType = this.d.getPageType();
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        String strLJIIJ2 = "homepage_fresh_search_tab";
        if (nearbyPageType == pageType) {
            strLJIIJ = "homepage_fresh_search_tab";
        } else {
            strLJIIJ = C979750bUg.LJIIJ(pageType);
        }
        C972830bJW<NearbyC2StrategyManager> c972830bJW = NearbyC2StrategyManager.LJII;
        boolean z3 = true;
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = c972830bJW.LIZ(this.d.getPageType(), true);
        String str2 = null;
        if (nearbyC2StrategyManagerLIZ != null) {
            nearbyC2SearchStyleConfigLIZIZ = nearbyC2StrategyManagerLIZ.LIZIZ();
        } else {
            nearbyC2SearchStyleConfigLIZIZ = null;
        }
        boolean z4 = NearbyEnterStatusHelper.LIZLLL;
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(this.d.getPageType());
        if (nearbyEnterStatusHelperLIZ != null) {
            str = nearbyEnterStatusHelperLIZ.LIZ().LIZJ;
        } else {
            str = null;
        }
        String strLIZIZ = C997300bwz.LIZIZ(this.d.getPageType());
        NearbyPageType pageType2 = this.d.getPageType();
        C990460blx lifecycleOwner = this.d.getLifecycleOwner();
        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
        boolean zLIZ = GrouponTopToolEntranceExp.LIZ(this.d.getPageType());
        if (!GrouponTopToolEntranceExp.LIZ(this.d.getPageType()) && GrouponTopToolEntranceExp.LIZIZ(this.d.getPageType())) {
            z2 = true;
        } else {
            z2 = false;
        }
        PoiSearchBar poiSearchBar = new PoiSearchBar(context, new C1007870cE2(strLJIIJ, nearbyC2SearchStyleConfigLIZIZ, str, strLIZIZ, pageType2, lifecycleOwner, zLIZ, z2), this.u);
        this.g = poiSearchBar;
        poiSearchBar.setLifecycleOwner(this.a);
        poiSearchBar.LJIIIIZZ(true, this.v);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createSearchBar: pageContext.pageType.searchEnterFrom: ");
        NearbyPageType pageType3 = this.d.getPageType();
        if (nearbyPageType != pageType3) {
            strLJIIJ2 = C979750bUg.LJIIJ(pageType3);
        }
        sb.append(strLJIIJ2);
        sb.append(", NearbyC2StrategyManager.instanceHelper.requireInstance(pageContext.pageType)?.getNearbyC2SearchStyleConfig(): ");
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ2 = c972830bJW.LIZ(this.d.getPageType(), true);
        if (nearbyC2StrategyManagerLIZ2 != null) {
            nearbyC2SearchStyleConfigLIZIZ2 = nearbyC2StrategyManagerLIZ2.LIZIZ();
        } else {
            nearbyC2SearchStyleConfigLIZIZ2 = null;
        }
        sb.append(nearbyC2SearchStyleConfigLIZIZ2);
        sb.append(", NearbyEnterStatusHelper.getInstance(pageContext.pageType)?.getNearbyEnterStatus()?.schemaEnterFrom: ");
        NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ2 = C975750bOE.LIZ(this.d.getPageType());
        if (nearbyEnterStatusHelperLIZ2 != null) {
            str2 = nearbyEnterStatusHelperLIZ2.LIZ().LIZJ;
        }
        sb.append(str2);
        sb.append(", pageContext.pageType.lifeHomepageFreshType: ");
        sb.append(C997300bwz.LIZIZ(this.d.getPageType()));
        sb.append(", pageContext.pageType: ");
        sb.append(this.d.getPageType());
        sb.append(", pageContext: ");
        sb.append(this.d);
        sb.append(", GrouponTopToolEntranceExp.cityNameBtnMove(pageContext.pageType): ");
        sb.append(GrouponTopToolEntranceExp.LIZ(this.d.getPageType()));
        sb.append(", !GrouponTopToolEntranceExp.cityNameBtnMove(pageContext.pageType) && GrouponTopToolEntranceExp.topToolEnable(pageContext.pageType): ");
        if (GrouponTopToolEntranceExp.LIZ(this.d.getPageType()) || !GrouponTopToolEntranceExp.LIZIZ(this.d.getPageType())) {
            z3 = false;
        }
        sb.append(z3);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x029f A[Catch: all -> 0x02c6, TryCatch #2 {all -> 0x02c6, blocks: (B:132:0x026f, B:134:0x0273, B:136:0x0277, B:137:0x027c, B:139:0x029f, B:140:0x02a4, B:143:0x02ac, B:145:0x02b0, B:148:0x02b5, B:150:0x02c0), top: B:176:0x026f }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a4 A[Catch: all -> 0x02c6, TRY_LEAVE, TryCatch #2 {all -> 0x02c6, blocks: (B:132:0x026f, B:134:0x0273, B:136:0x0277, B:137:0x027c, B:139:0x029f, B:140:0x02a4, B:143:0x02ac, B:145:0x02b0, B:148:0x02b5, B:150:0x02c0), top: B:176:0x026f }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c0 A[Catch: all -> 0x02c6, TRY_LEAVE, TryCatch #2 {all -> 0x02c6, blocks: (B:132:0x026f, B:134:0x0273, B:136:0x0277, B:137:0x027c, B:139:0x029f, B:140:0x02a4, B:143:0x02ac, B:145:0x02b0, B:148:0x02b5, B:150:0x02c0), top: B:176:0x026f }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x026f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C987410bh2 LLJJJJJIL(X.C973600bKl r26) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search.LLJJJJJIL(X.0bKl):X.0bh2");
    }

    @Override // X.InterfaceC987320bgt
    public final void Aj1(String id, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null) {
            Iterator it = ((ArrayList) topToolEntranceManagerLLJL.LIZJ).iterator();
            while (it.hasNext()) {
                ((AbstractEntranceItem) it.next()).LIZIZ(id, z2);
            }
        }
    }

    public final void LLJLILLLLZIIL(TabActivityBgStruct tabActivityBgStruct, NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig) {
        List<String> urlListImpl;
        boolean z2;
        UrlStruct lightActivityBgUrl;
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfigLIZIZ = null;
        if (tabActivityBgStruct != null && (lightActivityBgUrl = tabActivityBgStruct.getLightActivityBgUrl()) != null) {
            urlListImpl = lightActivityBgUrl.getUrlListImpl();
        } else {
            urlListImpl = null;
        }
        if (urlListImpl != null && !urlListImpl.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            C990600bmB c990600bmB = this.h;
            if (c990600bmB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
                c990600bmB = null;
            }
            c990600bmB.setActivityEnabled(true);
            if (nearbyC2SearchStyleConfig != null) {
                PoiSearchBar poiSearchBar = this.g;
                if (poiSearchBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                } else {
                    poiSearchBar.LJ(nearbyC2SearchStyleConfig, true);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            PoiSearchBar poiSearchBar2 = this.g;
            if (poiSearchBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                return;
            }
            NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(this.d.getPageType(), true);
            if (nearbyC2StrategyManagerLIZ != null) {
                nearbyC2SearchStyleConfigLIZIZ = nearbyC2StrategyManagerLIZ.LIZIZ();
            }
            poiSearchBar2.LJ(nearbyC2SearchStyleConfigLIZIZ, false);
            return;
        }
        C990600bmB c990600bmB2 = this.h;
        if (c990600bmB2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
            c990600bmB2 = null;
        }
        c990600bmB2.setActivityEnabled(false);
        PoiSearchBar poiSearchBar3 = this.g;
        if (poiSearchBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            poiSearchBar3 = null;
        }
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ2 = NearbyC2StrategyManager.LJII.LIZ(this.d.getPageType(), true);
        if (nearbyC2StrategyManagerLIZ2 != null) {
            nearbyC2SearchStyleConfigLIZIZ = nearbyC2StrategyManagerLIZ2.LIZIZ();
        }
        poiSearchBar3.LJ(nearbyC2SearchStyleConfigLIZIZ, false);
    }

    @Override // X.InterfaceC972360bIl
    public final Object LLJIJIL(C973590bKk<C987410bh2> c973590bKk, C972460bIv c972460bIv, Continuation<? super C987350bgw> continuation) {
        return LJJJJZI(c973590bKk, null, continuation);
    }

    @Override // X.InterfaceC987320bgt
    public final Pair<Boolean, C989620bkb> Fc1(C989620bkb refreshStruct, int i, int i2) {
        Object next;
        Pair<Boolean, C989620bkb> pairLJIIJJI;
        Intrinsics.checkNotNullParameter(refreshStruct, "refreshStruct");
        TopToolEntranceManager topToolEntranceManagerLLJL = LLJL();
        if (topToolEntranceManagerLLJL != null) {
            Iterator it = ((ArrayList) topToolEntranceManagerLLJL.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AbstractEntranceItem) next).LJII() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractEntranceItem abstractEntranceItem = (AbstractEntranceItem) next;
            if (abstractEntranceItem != null && (pairLJIIJJI = abstractEntranceItem.LJIIJJI(refreshStruct)) != null) {
                return pairLJIIJJI;
            }
            return new Pair<>(Boolean.FALSE, refreshStruct);
        }
        return new Pair<>(Boolean.FALSE, refreshStruct);
    }

    @Override // X.InterfaceC972370bIm
    public final Object LJJJJZI(C973590bKk<C987410bh2> c973590bKk, CoroutineContext coroutineContext, Continuation<? super C987350bgw> continuation) {
        NearbyContainerViewModel nearbyContainerViewModel = this.f;
        if (nearbyContainerViewModel != null && !nearbyContainerViewModel.getEnableSearch()) {
            return new InterfaceC972330bIi() { // from class: X.0bgw
                public final boolean a = true;

                @Override // X.InterfaceC972330bIi
                public final void setRefreshEvent(C973600bKl c973600bKl) {
                }

                @Override // X.InterfaceC972330bIi
                public final boolean isSuc() {
                    return this.a;
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2Search refreshType: ");
        sb.append(c973590bKk.LIZJ.LIZ);
        sb.append(",searchGid:");
        sb.append(B);
        sb.append(", event: ");
        sb.append(c973590bKk.LIZ);
        CrashlyticsWrapper.log("NearbyC2", StringBuilderCache.release(sb));
        PoiSearchBar poiSearchBar = null;
        if (c973590bKk.LIZJ.LIZLLL) {
            PoiSearchBar poiSearchBar2 = this.g;
            if (poiSearchBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            } else {
                poiSearchBar = poiSearchBar2;
            }
            C987410bh2 c987410bh2 = c973590bKk.LIZJ;
            poiSearchBar.LJIJJLI(c987410bh2.LIZ, C382901Ua.LIZ(c987410bh2.LJ));
        } else {
            PoiSearchBar poiSearchBar3 = this.g;
            if (poiSearchBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            } else {
                poiSearchBar = poiSearchBar3;
            }
            poiSearchBar.LJIJJ(c973590bKk.LIZJ, B);
        }
        return new InterfaceC972330bIi() { // from class: X.0bgw
            public final boolean a = true;

            @Override // X.InterfaceC972330bIi
            public final void setRefreshEvent(C973600bKl c973600bKl) {
            }

            @Override // X.InterfaceC972330bIi
            public final boolean isSuc() {
                return this.a;
            }
        };
    }

    @Override // X.InterfaceC987320bgt
    public final void zn0(Integer num, Integer num2, Integer num3, Integer num4) {
        C990600bmB c990600bmB = this.h;
        if (c990600bmB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
            c990600bmB = null;
        }
        c990600bmB.setPadding(C547560LSt.LIZIZ(c990600bmB.getPaddingLeft(), num), C547560LSt.LIZIZ(c990600bmB.getPaddingTop(), num2), C547560LSt.LIZIZ(c990600bmB.getPaddingRight(), num3), C547560LSt.LIZIZ(c990600bmB.getPaddingBottom(), num4));
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0bgu] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0bXb] */
    public NearbyC2Search(C990460blx lifecycleOwner, ViewGroup viewGroup, C1007020cCf c1007020cCf, InterfaceC973680bKt pageContext) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.a = lifecycleOwner;
        this.b = viewGroup;
        this.c = c1007020cCf;
        this.d = pageContext;
        C1B2O fragment = pageContext.getFragment();
        this.e = fragment;
        this.f = pageContext.LJII();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 85));
        C2133108He c2133108He = C979790bUk.LIZ;
        if (c2133108He != null) {
            numValueOf = Integer.valueOf(c2133108He.LIZ());
        } else {
            numValueOf = 8;
        }
        this.l = C983060ba1.LIZIZ(numValueOf);
        this.f7936m = C983060ba1.LIZIZ(c2133108He != null ? Integer.valueOf(c2133108He.LIZJ()) : 8);
        this.n = (NearbyDualFeedViewModel) ViewModelProviders.of(fragment).get(NearbyDualFeedViewModel.class);
        this.o = (C980760bWJ) pageContext.LIZJ(C980760bWJ.class);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 81));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 79));
        this.r = (NearbyDiamondVM) ViewModelProviders.of(fragment).get(NearbyDiamondVM.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 86));
        this.f7937t = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 82));
        this.u = ViewOnClickListenerC1225604k7.a;
        this.v = new InterfaceC987430bh4() { // from class: X.0bgu
            @Override // X.InterfaceC987430bh4
            public final void LIZ(long j, long j2) {
                NearbyC2FmpManager nearbyC2FmpManager = (NearbyC2FmpManager) this.LIZ.f7937t.getValue();
                if (nearbyC2FmpManager != null) {
                    for (InterfaceC987530bhE interfaceC987530bhE : nearbyC2FmpManager.LJIILL()) {
                        if (interfaceC987530bhE != null) {
                            interfaceC987530bhE.LJJIJIL(j, j2);
                        }
                    }
                }
            }
        };
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 80));
        final NearbyC2HomepageScrollListener.ScrollType scrollType = NearbyC2HomepageScrollListener.ScrollType.PAGE_SCROLL;
        this.x = new NearbyC2HomepageScrollListener(scrollType) { // from class: X.0bXb
            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener
            public final void LLJJJIL(RecyclerView recyclerView, int i) {
                Integer numValueOf2;
                C981570bXc c981570bXcLJFF;
                NearbyC2Search nearbyC2Search = this.e;
                float f = i;
                InterfaceC981650bXk interfaceC981650bXkLIZ = nearbyC2Search.d.LIZ();
                PoiSearchBar poiSearchBar = null;
                if (interfaceC981650bXkLIZ != null && (c981570bXcLJFF = interfaceC981650bXkLIZ.LJFF()) != null) {
                    numValueOf2 = Integer.valueOf(c981570bXcLJFF.LIZ);
                } else {
                    numValueOf2 = null;
                }
                float fLIZIZ = C547560LSt.LIZIZ(0, numValueOf2);
                PoiSearchBar poiSearchBar2 = nearbyC2Search.g;
                if (poiSearchBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                } else {
                    poiSearchBar = poiSearchBar2;
                }
                if (fLIZIZ >= 0.0f) {
                    C1002150c4o nearbyC2SearchBarService = poiSearchBar.getNearbyC2SearchBarService();
                    Context context = poiSearchBar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    float fLJI = nearbyC2SearchBarService.LJI(context);
                    if (!poiSearchBar.v) {
                        if (f >= fLJI) {
                            poiSearchBar.v = true;
                            poiSearchBar.LIZLLL(poiSearchBar.g);
                            return;
                        }
                        return;
                    }
                    if (f >= fLJI) {
                        return;
                    }
                    poiSearchBar.v = false;
                    poiSearchBar.LIZLLL(poiSearchBar.g);
                    return;
                }
                poiSearchBar.getClass();
            }
        };
    }
}
