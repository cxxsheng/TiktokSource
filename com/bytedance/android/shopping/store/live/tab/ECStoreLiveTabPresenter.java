package com.bytedance.android.shopping.store.live.tab;

import X.AnonymousClass0301;
import X.C2148208Mz;
import X.C2150608Nx;
import X.C333070Cus;
import X.C357840Dtj;
import X.C599210NVk;
import X.C602080Nch;
import X.C602110Nck;
import X.C602140Ncn;
import X.C602150Nco;
import X.InterfaceC283100AwT;
import X.InterfaceC602120Ncl;
import X.InterfaceC778480UYx;
import X.ViewOnClickListenerC338270D7u;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS152S0100000_14;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.live.api.commerce.IHostCommerceService;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.api.host.store.RoomExitReason;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.live.SwitchLiveTabSource;
import com.bytedance.android.shopping.store.live.event.ShopLiveState;
import com.bytedance.android.shopping.store.live.tab.ECStoreLiveTabPresenter;
import com.bytedance.android.shopping.store.live.view.LiveTabBackButtonComponent;
import com.bytedance.android.shopping.store.live.viewmodel.ECShopLiveTabViewModel;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECStoreLiveTabPresenter extends QFragmentPresenter implements ByteXGenericLifecycleObserver {
    public final ECStoreViewModel a;
    public final ECShopLiveTabViewModel b;
    public final StoreTabConfig c;
    public ShopLiveState.PlayState d;
    public InterfaceC602120Ncl e;
    public C602080Nch f;
    public boolean g;
    public C2150608Nx h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public final ViewOnClickListenerC338270D7u l;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.d == ShopLiveState.PlayState.RESUMABLE_ERROR) {
            LLJLLL();
        }
    }

    public final void LLJLLL() {
        if (this.h != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) getQuery().find(R.id.x81).view(), this.h);
        }
        getQuery().find(R.id.x81).gone();
        LLJLILLLLZIIL();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        getFragment().getLifecycle().removeObserver(this);
        this.j.getValue().getClass();
        this.k.getValue().getClass();
        InterfaceC602120Ncl interfaceC602120Ncl = this.e;
        if (interfaceC602120Ncl != null) {
            interfaceC602120Ncl.release();
        }
        this.e = null;
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [X.0Nch] */
    public final void LLJLILLLLZIIL() {
        String roomId;
        String streamData;
        String streamData2;
        String method;
        String creativeId;
        String logExtra;
        String logExtra2;
        String creativeId2;
        String strTakeIfNotEmpty;
        InterfaceC602120Ncl interfaceC602120NclCreateLiveExternalOperator;
        Object value;
        boolean z;
        Object value2;
        Object value3;
        IVideoFloatWindowAdapter liveWindowService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartRoom, currentState=");
        sb.append(this.d);
        LLJLIL(StringBuilderCache.release(sb));
        ShopLiveState.PlayState playState = this.d;
        ShopLiveState.PlayState playState2 = ShopLiveState.PlayState.START_PLAY;
        if (playState != playState2 && playState != ShopLiveState.PlayState.ERROR) {
            this.d = playState2;
            if (this.a.D != SwitchLiveTabSource.CLICK_FLOAT_LIVE) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStartRoom hascode = ");
                sb2.append(hashCode());
                StringBuilderCache.release(sb2);
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                    liveWindowService.stopShowFloat();
                }
            }
            if (this.e == null) {
                IECStoreHostService iECStoreHostService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECStoreHostService();
                if (iECStoreHostService != null) {
                    Context context = getQContext().context();
                    ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
                    Object shopSetting = 0;
                    if (Intrinsics.areEqual("ec_shop_live_tab_slide", "ec_shop_launch_opt_common_2")) {
                        if (ECShopABSettings.LIZJ == null) {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                                    value3 = shopSetting;
                                }
                                shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                            } else {
                                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                                    shopSetting = value2;
                                }
                            }
                            ECShopABSettings.LIZJ = (Integer) shopSetting;
                        }
                        shopSetting = ECShopABSettings.LIZJ;
                        if (shopSetting == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                        }
                    } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_live_tab_slide", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                                if (obj == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = OptSettingManager.getShopSetting("ec_shop_live_tab_slide", obj, shopSetting);
                            } else {
                                Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_live_tab_slide", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                                if (value4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = value4;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5liv1tab2sli3", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else if (OptSettingManager.autoAnalysisChangedConfig()) {
                        IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_live_tab_slide", shopSetting, true)) == null) {
                            value = shopSetting;
                        }
                        shopSetting = OptSettingManager.getHostSettings("ec_shop_live_tab_slide", value, shopSetting);
                    } else {
                        IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_live_tab_slide", shopSetting, true)) != null) {
                            shopSetting = value4;
                        }
                    }
                    ECShopABSettings.LIZIZ.put("ec_shop_live_tab_slide", shopSetting);
                    if (((Number) shopSetting).intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int iHashCode = getFragment().hashCode();
                    Map<String, ? extends InterfaceC778480UYx> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("external_left_back", this.j.getValue()), TuplesKt.to("ec_shop_live_bottom_guide", this.k.getValue()));
                    int iLIZIZ = this.b.i;
                    if (iLIZIZ <= 0) {
                        iLIZIZ = C357840Dtj.LIZIZ(58);
                    }
                    int statusBarHeight = StatusBarUtils.getStatusBarHeight(getQContext().context());
                    C602140Ncn c602140Ncn = new C602140Ncn();
                    c602140Ncn.LIZ = new C602150Nco(statusBarHeight - C357840Dtj.LIZIZ(5), iLIZIZ);
                    c602140Ncn.LIZIZ = new C602150Nco(statusBarHeight - C357840Dtj.LIZIZ(5), 0);
                    interfaceC602120NclCreateLiveExternalOperator = iECStoreHostService.createLiveExternalOperator(context, z, iHashCode, mapMutableMapOf, c602140Ncn);
                } else {
                    interfaceC602120NclCreateLiveExternalOperator = null;
                }
                this.e = interfaceC602120NclCreateLiveExternalOperator;
            }
            FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.x80).view();
            StoreV3LiveRoomVO value5 = this.a.s.getValue();
            if (value5 != null) {
                roomId = value5.getRoomId();
            } else {
                roomId = null;
            }
            ECStoreViewModel eCStoreViewModel = this.a;
            Fragment fragment = getFragment();
            String str = this.a.E;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            Intrinsics.checkNotNullParameter(eCStoreViewModel, "<this>");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Bundle bundle = new Bundle();
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str3 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str3);
                if (queryParameter != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(queryParameter)) != null) {
                    bundle.putString(str3, strTakeIfNotEmpty);
                    if (Intrinsics.areEqual(str3, "is_reenter") && Intrinsics.areEqual(strTakeIfNotEmpty, ProfileManager.VERSION)) {
                        bundle.putBoolean("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", true);
                    }
                }
            }
            bundle.putBoolean("use_custom_animation", true);
            if (eCStoreViewModel.f.getAdLogExtra() != null) {
                bundle.putBoolean("enter_from_effect_ad", true);
                HashMap map = new HashMap();
                ECAdLogExtra adLogExtra = eCStoreViewModel.f.getAdLogExtra();
                if (adLogExtra == null || (creativeId = adLogExtra.getCreativeId()) == null) {
                    creativeId = "";
                }
                map.put("value", creativeId);
                ECAdLogExtra adLogExtra2 = eCStoreViewModel.f.getAdLogExtra();
                if (adLogExtra2 == null || (logExtra = adLogExtra2.getLogExtra()) == null) {
                    logExtra = "";
                }
                map.put("log_extra", logExtra);
                map.put("is_other_channel", "effective_ad");
                JSONObject jSONObject = new JSONObject();
                ECAdLogExtra adLogExtra3 = eCStoreViewModel.f.getAdLogExtra();
                if (adLogExtra3 != null) {
                    logExtra2 = adLogExtra3.getLogExtra();
                } else {
                    logExtra2 = null;
                }
                jSONObject.put("logExtra", logExtra2);
                ECAdLogExtra adLogExtra4 = eCStoreViewModel.f.getAdLogExtra();
                if (adLogExtra4 != null) {
                    creativeId2 = adLogExtra4.getCreativeId();
                } else {
                    creativeId2 = null;
                }
                jSONObject.put("creativeID", creativeId2);
                map.put("IESLiveEffectAdTrackExtraServiceKey", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                bundle.putSerializable("live_effect_ad_log_extra_map", map);
            }
            StoreV3LiveRoomVO value6 = this.a.s.getValue();
            if (value6 != null) {
                streamData = value6.getStreamData();
            } else {
                streamData = null;
            }
            bundle.putString("live.intent.extra.PULL_SHARE_URL", streamData);
            StoreV3LiveRoomVO value7 = this.a.s.getValue();
            if (value7 != null) {
                streamData2 = value7.getStreamData();
            } else {
                streamData2 = null;
            }
            bundle.putString("live.intent.extra.PULL_STREAM_DATA", streamData2);
            ECStoreViewModel eCStoreViewModel2 = this.a;
            Fragment fragment2 = getFragment();
            String str4 = this.a.E;
            if (str4 != null) {
                str2 = str4;
            }
            Intrinsics.checkNotNullParameter(eCStoreViewModel2, "<this>");
            Intrinsics.checkNotNullParameter(fragment2, "fragment");
            String queryParameter2 = Uri.parse(str2).getQueryParameter("source_btm_token");
            if (queryParameter2 == null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragment2);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                queryParameter2 = btmSDK.createJumpSourceBtmToken("c4706.d3124", pageFinderVia, null);
            }
            SwitchLiveTabSource switchLiveTabSource = this.a.D;
            if (switchLiveTabSource == null || (method = switchLiveTabSource.getMethod()) == null) {
                method = SwitchLiveTabSource.CLICK_TAB.getMethod();
            }
            if (roomId != null) {
                IHostCommerceService iHostCommerceService = (IHostCommerceService) ECSdk.INSTANCE.getService(IHostCommerceService.class);
                if (iHostCommerceService != null) {
                    iHostCommerceService.LIZ(roomId);
                }
                InterfaceC602120Ncl interfaceC602120Ncl = this.e;
                if (interfaceC602120Ncl != null) {
                    Context context2 = getQContext().context();
                    Fragment fragment3 = getFragment();
                    if (this.f == null) {
                        this.f = new InterfaceC283100AwT() { // from class: X.0Nch
                            @Override // X.InterfaceC283100AwT
                            public final void onWidgetLoaded() {
                            }

                            @Override // X.InterfaceC283100AwT
                            public final void onFirstFrame() throws JSONException {
                                Map<String, String> externalMetaInfo;
                                this.LIZ.LLJLIL("onFirsFrame");
                                ECStoreLiveTabPresenter eCStoreLiveTabPresenter = this.LIZ;
                                if (eCStoreLiveTabPresenter.a.D == SwitchLiveTabSource.CLICK_FLOAT_LIVE) {
                                    View view = eCStoreLiveTabPresenter.getView();
                                    final ECStoreLiveTabPresenter eCStoreLiveTabPresenter2 = this.LIZ;
                                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Ncj
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            IVideoFloatWindowAdapter liveWindowService2;
                                            ECStoreLiveTabPresenter eCStoreLiveTabPresenter3 = eCStoreLiveTabPresenter2;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("onStartRoom hascode = ");
                                            sb3.append(hashCode());
                                            StringBuilderCache.release(sb3);
                                            eCStoreLiveTabPresenter3.getClass();
                                            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                                            if (iAdapterService2 != null && (liveWindowService2 = iAdapterService2.getLiveWindowService()) != null) {
                                                liveWindowService2.stopShowFloat();
                                            }
                                        }
                                    });
                                }
                                ECStoreLiveTabPresenter eCStoreLiveTabPresenter3 = this.LIZ;
                                ShopLiveState.PlayState playState3 = ShopLiveState.PlayState.PLAYING;
                                eCStoreLiveTabPresenter3.d = playState3;
                                eCStoreLiveTabPresenter3.a.C.setValue(new ShopLiveState(playState3, ShopLiveState.LiveScene.LIVE_TAB));
                                ECStoreLiveTabPresenter eCStoreLiveTabPresenter4 = this.LIZ;
                                if (!eCStoreLiveTabPresenter4.g) {
                                    eCStoreLiveTabPresenter4.g = true;
                                    StoreTabConfig storeTabConfig = eCStoreLiveTabPresenter4.a.H.get(Integer.valueOf(TabEnum.LIVE_TAB.getType()));
                                    if (storeTabConfig == null) {
                                        storeTabConfig = this.LIZ.c;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    StoreTabConfig storeTabConfig2 = this.LIZ.c;
                                    if (storeTabConfig2 != null && (externalMetaInfo = storeTabConfig2.getExternalMetaInfo()) != null) {
                                        for (Map.Entry<String, String> entry : externalMetaInfo.entrySet()) {
                                            jSONObject2.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(this.LIZ.a.f.getLifecycleMonitorId()));
                                    if (c599500NWnLIZ != null) {
                                        ECStoreViewModel eCStoreViewModel3 = this.LIZ.a;
                                        c599500NWnLIZ.LJJIJLIJ(eCStoreViewModel3, storeTabConfig, eCStoreViewModel3.f, null, jSONObject2, false);
                                    }
                                }
                            }

                            @Override // X.InterfaceC283100AwT
                            public final void LIZ(String str5) {
                                if (this.LIZ.LLJL(str5)) {
                                    this.LIZ.a.Il1();
                                }
                            }

                            @Override // X.InterfaceC283100AwT
                            public final void LJ(String str5) {
                                ECStoreLiveTabPresenter eCStoreLiveTabPresenter = this.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onEnterRoomSuccess， roomId: ");
                                sb3.append(str5);
                                eCStoreLiveTabPresenter.LLJLIL(StringBuilderCache.release(sb3));
                            }

                            @Override // X.InterfaceC283100AwT
                            public final void LIZIZ(String str5) {
                                if (this.LIZ.LLJL(str5)) {
                                    ECStoreViewModel eCStoreViewModel3 = this.LIZ.a;
                                    if (Intrinsics.areEqual(eCStoreViewModel3.O4.getValue(), Boolean.TRUE) || eCStoreViewModel3.O4.getValue() == null) {
                                        eCStoreViewModel3.O4.setValue(Boolean.FALSE);
                                    }
                                    C2148108My c2148108My = (C2148108My) ((C602090Nci) this.LIZ.k.getValue()).LIZLLL.getValue();
                                    if (c2148108My.getVisibility() != 8) {
                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                        valueAnimatorOfFloat.setDuration(200L);
                                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(c2148108My, 12));
                                        valueAnimatorOfFloat.start();
                                    }
                                }
                            }

                            @Override // X.InterfaceC283100AwT
                            public final void LIZLLL(String str5) {
                                String method2;
                                if (this.LIZ.LLJL(str5)) {
                                    this.LIZ.a.Il1();
                                }
                                if (!this.LIZ.LLJL(str5) && ((C602090Nci) this.LIZ.k.getValue()).LIZJ) {
                                    ECStoreLiveTabPresenter eCStoreLiveTabPresenter = this.LIZ;
                                    if (!eCStoreLiveTabPresenter.i) {
                                        eCStoreLiveTabPresenter.i = true;
                                        ECStoreViewModel eCStoreViewModel3 = eCStoreLiveTabPresenter.a;
                                        PageFinder pageFinderVia2 = PageFinder.via(eCStoreLiveTabPresenter.getFragment());
                                        Pair<String, String>[] pairArr = new Pair[3];
                                        pairArr[0] = TuplesKt.to("text", ECStoreSettings.LJI().LIZJ());
                                        SwitchLiveTabSource switchLiveTabSource2 = this.LIZ.a.D;
                                        if (switchLiveTabSource2 == null || (method2 = switchLiveTabSource2.getMethod()) == null) {
                                            method2 = SwitchLiveTabSource.CLICK_TAB.getMethod();
                                        }
                                        pairArr[1] = TuplesKt.to("enter_method", method2);
                                        pairArr[2] = TuplesKt.to("enter_from_merge", "store_page");
                                        eCStoreViewModel3.doEventAction("livesdk_shop_live_component_draw_to_next_slide", "a1.b6269.c568638.d793868", pageFinderVia2, pairArr);
                                    }
                                }
                            }

                            @Override // X.InterfaceC283100AwT
                            public final void LIZJ(String str5, RoomExitReason reason) {
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                ECStoreLiveTabPresenter eCStoreLiveTabPresenter = this.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onRoomExit， roomId: ");
                                sb3.append(str5);
                                sb3.append(", reason: ");
                                sb3.append(reason.name());
                                eCStoreLiveTabPresenter.LLJLIL(StringBuilderCache.release(sb3));
                                IHostCommerceService iHostCommerceService2 = (IHostCommerceService) ECSdk.INSTANCE.getService(IHostCommerceService.class);
                                if (iHostCommerceService2 != null) {
                                    iHostCommerceService2.LIZ(str5);
                                }
                                if (this.LIZ.LLJL(str5)) {
                                    ECStoreLiveTabPresenter eCStoreLiveTabPresenter2 = this.LIZ;
                                    eCStoreLiveTabPresenter2.getClass();
                                    if (reason == RoomExitReason.NEW_ROOM_CREATE) {
                                        eCStoreLiveTabPresenter2.d = ShopLiveState.PlayState.RESUMABLE_ERROR;
                                        return;
                                    }
                                    if (reason != RoomExitReason.NORMAL && reason != RoomExitReason.LIVE_DISTRIBUTION_EXIT) {
                                        if (reason == RoomExitReason.SLIDE) {
                                            return;
                                        }
                                        eCStoreLiveTabPresenter2.LLJJL(str5, reason);
                                        return;
                                    }
                                    eCStoreLiveTabPresenter2.a.C.setValue(new ShopLiveState(ShopLiveState.PlayState.STOP_PLAY, ShopLiveState.LiveScene.LIVE_TAB));
                                    return;
                                }
                                ECStoreLiveTabPresenter eCStoreLiveTabPresenter3 = this.LIZ;
                                eCStoreLiveTabPresenter3.getClass();
                                if (reason != RoomExitReason.ROOM_ERROR && reason != RoomExitReason.REPEAT_ENTER && reason != RoomExitReason.NEW_ROOM_CREATE) {
                                    return;
                                }
                                eCStoreLiveTabPresenter3.LLJJL(str5, reason);
                                eCStoreLiveTabPresenter3.a.Il1();
                            }
                        };
                    }
                    C602080Nch c602080Nch = this.f;
                    Intrinsics.checkNotNull(c602080Nch);
                    interfaceC602120Ncl.LIZ(context2, fragment3, frameLayout, roomId, method, bundle, queryParameter2, c602080Nch);
                }
            }
        }
    }

    public final void LLJLIL(String str) {
        ECLogService.INSTANCE.tag("live_tab_container").i(str);
    }

    public final boolean LLJL(String str) {
        String roomId;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        StoreV3LiveRoomVO value = this.a.s.getValue();
        if (value != null && (roomId = value.getRoomId()) != null) {
            str2 = roomId;
        }
        return TextUtils.equals(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        getFragment().getLifecycle().addObserver(this);
        this.a.G.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 237), false);
        this.a.C.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 238), false);
        this.a.f7286X.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 239), false);
        View view = getQuery().find(R.id.g5p).view();
        C333070Cus.LIZLLL(view, C357840Dtj.LIZIZ(16), StatusBarUtils.getStatusBarHeight(getQContext().context()) + C357840Dtj.LIZIZ(11), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.l);
        LiveTabBackButtonComponent liveTabBackButtonComponent = (LiveTabBackButtonComponent) this.j.getValue();
        ViewOnClickListenerC338270D7u backPressClickListner = this.l;
        liveTabBackButtonComponent.getClass();
        Intrinsics.checkNotNullParameter(backPressClickListner, "backPressClickListner");
        ((C2148208Mz) liveTabBackButtonComponent.LIZIZ.getValue()).setBackButtonClickListener(backPressClickListner);
        this.k.getValue().getClass();
    }

    public final void LLJJL(String str, RoomExitReason roomExitReason) {
        Triple triple;
        String btnText;
        AFLambdaS311S0000000_14 aLambdaS845S0100000_14;
        ShopLiveState.PlayState playState;
        ECUrlModel cover;
        if (roomExitReason == RoomExitReason.LIVE_END) {
            triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f081a91), getQContext().context().getString(R.string.__res_0x7f1128f3), getQContext().context().getString(R.string.__res_0x7f1128f2));
        } else if (roomExitReason == RoomExitReason.USER_PASSIVE_KICTOUT) {
            triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f081a92), getQContext().context().getString(R.string.__res_0x7f1128fc), getQContext().context().getString(R.string.__res_0x7f1128fb));
        } else if (roomExitReason == RoomExitReason.USER_PROACTIVE_LEAVE) {
            triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f081a94), getQContext().context().getString(R.string.__res_0x7f1128ff), getQContext().context().getString(R.string.__res_0x7f1128f2));
        } else if (roomExitReason == RoomExitReason.REPEAT_ENTER) {
            triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f081a94), getQContext().context().getString(R.string.__res_0x7f112901), getQContext().context().getString(R.string.__res_0x7f112900));
        } else {
            triple = new Triple(Integer.valueOf(R.drawable.__res_0x7f081a93), getQContext().context().getString(R.string.__res_0x7f1128f4), getQContext().context().getString(R.string.__res_0x7f1128f2));
        }
        int iIntValue = ((Number) triple.getFirst()).intValue();
        String title = (String) triple.getSecond();
        String subtitle = (String) triple.getThird();
        RoomExitReason roomExitReason2 = RoomExitReason.REPEAT_ENTER;
        if (roomExitReason == roomExitReason2) {
            btnText = getQContext().context().getString(R.string.__res_0x7f1128f0);
        } else {
            btnText = getQContext().context().getString(R.string.__res_0x7f1128f1);
        }
        Intrinsics.checkNotNull(btnText);
        if (roomExitReason == roomExitReason2) {
            aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 470);
            playState = ShopLiveState.PlayState.RESUMABLE_ERROR;
        } else {
            aLambdaS845S0100000_14 = AFLambdaS311S0000000_14.get$arr$(416);
            playState = ShopLiveState.PlayState.ERROR;
            if ((roomExitReason == RoomExitReason.USER_PASSIVE_KICTOUT || roomExitReason == RoomExitReason.USER_PROACTIVE_LEAVE) && str != null) {
                AnonymousClass0301 anonymousClass0301LIZ = C599210NVk.LIZ();
                if (anonymousClass0301LIZ == null) {
                    anonymousClass0301LIZ = new AnonymousClass0301(new HashMap());
                }
                anonymousClass0301LIZ.LIZ().put(str, Long.valueOf(System.currentTimeMillis()));
                ECSPService.INSTANCE.putString("sp_key_shop_invalid_room_ids", ECHybridGsonUtilKt.toJSONString(anonymousClass0301LIZ));
            }
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(aLambdaS845S0100000_14, 918);
        C602110Nck c602110Nck = new C602110Nck(getQContext().context());
        c602110Nck.LIZIZ = Integer.valueOf(iIntValue);
        Intrinsics.checkNotNullParameter(title, "title");
        c602110Nck.LIZJ = title;
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        c602110Nck.LIZLLL = subtitle;
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        c602110Nck.LJ = btnText;
        c602110Nck.LJFF = aCListenerS40S0100000_2;
        C2150608Nx c2150608Nx = new C2150608Nx(c602110Nck.LIZ);
        Integer num = c602110Nck.LIZIZ;
        if (num != null) {
            c2150608Nx.a.setImageResource(num.intValue());
        } else {
            ExtensionsKt.gone(c2150608Nx.a);
        }
        String str2 = c602110Nck.LIZJ;
        if (str2 != null && str2.length() > 0) {
            c2150608Nx.b.setText(c602110Nck.LIZJ);
        } else {
            ExtensionsKt.gone(c2150608Nx.b);
        }
        String str3 = c602110Nck.LIZLLL;
        if (str3 != null && str3.length() > 0) {
            c2150608Nx.c.setText(c602110Nck.LIZLLL);
        } else {
            ExtensionsKt.gone(c2150608Nx.c);
        }
        String str4 = c602110Nck.LJ;
        if (str4 != null && str4.length() > 0 && c602110Nck.LJFF != null) {
            c2150608Nx.d.setText(c602110Nck.LJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2150608Nx.d, c602110Nck.LJFF);
        } else {
            ExtensionsKt.gone(c2150608Nx.d);
        }
        this.h = c2150608Nx;
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.x81).view();
        C2150608Nx c2150608Nx2 = this.h;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.setMargins(0, C357840Dtj.LIZIZ(260), 0, 0);
        viewGroup.addView(c2150608Nx2, layoutParams);
        StoreV3LiveRoomVO value = this.a.s.getValue();
        if (value != null && (cover = value.getCover()) != null) {
            ImageHelper.LIZIZ((GenericDraweeView) getQuery().find(R.id.x85).view(), cover, null, null, null, null, null);
        }
        getQuery().find(R.id.x81).view().setVisibility(0);
        this.d = playState;
        ShopLiveState.PlayState playState2 = ShopLiveState.PlayState.ERROR;
        if (playState == playState2) {
            this.a.C.setValue(new ShopLiveState(playState2, ShopLiveState.LiveScene.LIVE_TAB));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomExit, reason = ");
        sb.append(roomExitReason);
        sb.append(", roomId = ");
        sb.append(str);
        LLJLIL(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreLiveTabPresenter(ECStoreLiveContainerFragment fragment, ECStoreViewModel storeViewModel, ECShopLiveTabViewModel liveTabViewModel, StoreTabConfig storeTabConfig) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(liveTabViewModel, "liveTabViewModel");
        this.a = storeViewModel;
        this.b = liveTabViewModel;
        this.c = storeTabConfig;
        this.d = ShopLiveState.PlayState.INIT;
        new Bundle();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4((Fragment) fragment, 56));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 109));
        this.l = ViewOnClickListenerC338270D7u.a;
    }
}
