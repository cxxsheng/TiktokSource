package com.bytedance.android.shopping.store.home.presenter;

import X.C0D5C;
import X.C0DU9;
import X.C0NRZ;
import X.C0NVU;
import X.C0O0X;
import X.C0XNL;
import X.C357840Dtj;
import X.C362780E4b;
import X.C598120NRf;
import X.C599500NWn;
import X.C601810NcG;
import X.C602170Ncq;
import X.C602640Ndb;
import X.InterfaceC602670Nde;
import Y.AObjectS147S0100000_7;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.common.p005const.LiveStyles;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.ec.store.view.ECHeaderSlideIndicator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.store.home.presenter.ECShopHeaderLivePresenter;
import com.bytedance.android.shopping.store.live.SwitchLiveTabSource;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.push.BuildConfig;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECShopHeaderLivePresenter extends ECShopBasePresenter implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public SimpleDraweeView A;
    public ViewGroup B;
    public View C;
    public View D;
    public View E;
    public View F;
    public View G;
    public View H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f7228J;
    public ECHeaderSlideIndicator K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7229O;
    public final C601810NcG P;
    public int Q;
    public final Lazy R;
    public Triple<Integer, Integer, Integer> r;
    public Float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7230t;
    public boolean u;
    public IBottomRightCardManager v;
    public IECLiveHybridComponent w;
    public ViewGroup x;
    public ViewGroup y;
    public ViewGroup z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException, NumberFormatException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final C602640Ndb Y0() {
        return d0().p2;
    }

    public final void a1() {
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(d0().f.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJJJI(d0().f);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
        E0().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws JSONException {
        e1();
        this.L = true;
        if (this.M) {
            d0().getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        e1();
        IBottomRightCardManager iBottomRightCardManager = this.v;
        if (iBottomRightCardManager != null) {
            iBottomRightCardManager.onDestroy();
        }
        this.v = null;
        Y0().LIZJ(false);
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter
    public final View K0() {
        View view = getView();
        while (view.getParent() instanceof ViewGroup) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            if (((View) parent).getId() == R.id.g_w_res_0x7f0a32c5) {
                Object parent2 = view.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                return (View) parent2;
            }
            Object parent3 = view.getParent();
            Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.View");
            view = (View) parent3;
        }
        return super.K0();
    }

    public final void c1() {
        ECLogService.INSTANCE.tag("点击进直播间").d("openLiveWithAnimation");
        if (d0().dl1()) {
            d0().D = SwitchLiveTabSource.CLICK_LIVE_PREVIEW;
        }
        d0().z.setValue(new C602170Ncq(5, (ShopStatus) null, 6));
    }

    public final void e1() throws JSONException {
        String roomId;
        Y0().LJIIL();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("author_id", d0().f.getStoreAccountParam().getUserId());
        StoreV3LiveRoomVO value = d0().s.getValue();
        if (value == null || (roomId = value.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("room_id", roomId);
        jSONObject.put("client_code", Y0().LIZIZ());
        jSONObject.put("store_type", "shop");
        ECMonitorService.Companion.monitorEvent("store_header_live_stop", jSONObject, new JSONObject(), new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b1() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopHeaderLivePresenter.b1():void");
    }

    public final void i1() throws JSONException, Resources.NotFoundException {
        Triple<Integer, Integer, Integer> triple;
        int i;
        if (this.N || (triple = this.r) == null) {
            return;
        }
        ViewGroup viewGroup = null;
        int dimensionPixelSize = PluginResourcesKt.pluginContext(getQContext().context(), true).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070552);
        Integer value = d0().x1.getValue();
        if (value != null) {
            int iIntValue = Integer.valueOf(-value.intValue()).intValue();
            if (iIntValue < C357840Dtj.LIZIZ(2)) {
                this.M = false;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 0);
            if (iCoerceAtLeast > triple.getFirst().intValue() && iCoerceAtLeast < triple.getSecond().intValue()) {
                i = R.string.__res_0x7f112954;
            } else {
                if (iCoerceAtLeast > triple.getSecond().intValue() && iCoerceAtLeast < triple.getThird().intValue()) {
                    Integer value2 = d0().P.getValue();
                    if (value2 == null || value2.intValue() != 1) {
                        ECHeaderSlideIndicator eCHeaderSlideIndicator = this.K;
                        if (eCHeaderSlideIndicator == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("slideIndicator");
                        } else {
                            ExtensionsKt.gone(eCHeaderSlideIndicator);
                        }
                        b1();
                        d1(!d0().L1 ? 1 : 0);
                        this.N = true;
                    }
                } else if (iCoerceAtLeast > triple.getThird().intValue()) {
                    Integer value3 = d0().P.getValue();
                    if (value3 == null || value3.intValue() != 1) {
                        ECHeaderSlideIndicator eCHeaderSlideIndicator2 = this.K;
                        if (eCHeaderSlideIndicator2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("slideIndicator");
                        } else {
                            ExtensionsKt.gone(eCHeaderSlideIndicator2);
                        }
                        b1();
                        d1(2);
                        this.N = true;
                    }
                } else {
                    i = R.string.__res_0x7f112951;
                }
                i = R.string.__res_0x7f112953;
            }
            ECHeaderSlideIndicator eCHeaderSlideIndicator3 = this.K;
            if (eCHeaderSlideIndicator3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slideIndicator");
                eCHeaderSlideIndicator3 = null;
            }
            eCHeaderSlideIndicator3.getTextView().setText(getQContext().context().getString(i));
            ViewGroup viewGroup2 = this.x;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
            } else {
                viewGroup = viewGroup2;
            }
            C0DU9.LIZLLL(viewGroup, dimensionPixelSize + iCoerceAtLeast);
            Integer value4 = d0().x1.getValue();
            if (value4 != null && (-value4.intValue()) > 0) {
                h1(false);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws JSONException, NumberFormatException {
        StoreV3LiveRoomVO value = d0().s.getValue();
        ShopStatus shopStatus = null;
        if (value != null) {
            String title = value.getTitle();
            if (title != null) {
                TextView textView = this.I;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                    textView = null;
                }
                textView.setText(title);
            }
            if (value.getCoverImageRequest() != null) {
                SimpleDraweeView simpleDraweeView = this.A;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                ImageExtensionsKt.LJIJJLI(simpleDraweeView, value.getCoverImageRequest());
            } else {
                ECUrlModel cover = value.getCover();
                if (cover != null) {
                    SimpleDraweeView simpleDraweeView2 = this.A;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                        simpleDraweeView2 = null;
                    }
                    ECFrescoHelper.bindImage(simpleDraweeView2, cover);
                }
            }
            Integer liveStyle = d0().f.getStoreUIParam().getLiveStyle();
            int type = LiveStyles.FLOATWINDOW.getType();
            if (liveStyle != null && liveStyle.intValue() == type) {
                Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                C0NRZ.LIZ().LIZ(d0().f.getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS539S0200000_14(this, value, 92));
            } else {
                Q0(value);
            }
            if (!d0().Cl1()) {
                Lazy<ECTaskManager> lazy2 = ECTaskManager.LIZIZ;
                C0NRZ.LIZ().LIZ(d0().f.getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(this, 393));
            }
        }
        if (this.M) {
            ECLogService.INSTANCE.tag("点击进直播间").d("STATE_COLLAPSED");
            d0().z.setValue(new C602170Ncq(4, shopStatus, 6));
        } else {
            h1(true);
        }
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.0NcP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.M = false;
            }
        });
        this.u = false;
        if (q0() >= 0.95f && this.M) {
            C602640Ndb.LJIIIIZZ(Y0());
            Y0().LJIIJJI = true;
        }
        this.L = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0NcG] */
    public ECShopHeaderLivePresenter(Fragment fragment) {
        super(fragment);
        this.P = new InterfaceC602670Nde() { // from class: X.0NcG
            public boolean LIZ;

            @Override // X.InterfaceC602670Nde
            public final void LIZ() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.A;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
            }

            @Override // X.InterfaceC602670Nde
            public final void onFirstFrame() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.A;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(8);
                this.LIZIZ.a1();
            }

            @Override // X.InterfaceC602670Nde
            public final void onPlayComplete() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.A;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
            }

            @Override // X.InterfaceC602670Nde
            public final void onStopped() {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.A;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
            }

            @Override // X.InterfaceC602670Nde
            public final void LIZIZ(boolean z) {
                if (!this.LIZ) {
                    if (!Intrinsics.areEqual(this.LIZIZ.d0().f7289t.getValue(), Boolean.valueOf(z))) {
                        this.LIZIZ.d0().f7289t.setValue(Boolean.valueOf(z));
                    }
                    this.LIZ = true;
                }
            }

            @Override // X.InterfaceC602670Nde
            public final void LIZLLL(boolean z) throws JSONException {
                if (z) {
                    this.LIZIZ.e1();
                    SimpleDraweeView simpleDraweeView = this.LIZIZ.A;
                    if (simpleDraweeView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                        simpleDraweeView = null;
                    }
                    simpleDraweeView.setVisibility(0);
                }
                if (Intrinsics.areEqual(this.LIZIZ.d0().f7289t.getValue(), Boolean.valueOf(z))) {
                    this.LIZIZ.d0().f7289t.setValue(Boolean.valueOf(!z));
                }
            }

            @Override // X.InterfaceC602670Nde
            public final void LIZJ(String str) {
                SimpleDraweeView simpleDraweeView = this.LIZIZ.A;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(0);
                ECShopHeaderLivePresenter eCShopHeaderLivePresenter = this.LIZIZ;
                eCShopHeaderLivePresenter.getClass();
                CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                MonitorScenes monitorScenes = MonitorScenes.EC_STORE_LIVE_FAIL_MONITOR;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("store_type", "shop");
                linkedHashMap.put("error_msg", String.valueOf(str));
                commerceMonitorManager.createAndReportMonitor(monitorScenes, null, linkedHashMap, null);
                if (SettingKeys.getSHOP_LIVE_TRY_AGAIN_SWITCH()) {
                    int i = eCShopHeaderLivePresenter.Q;
                    eCShopHeaderLivePresenter.Q = i + 1;
                    if (i < 3) {
                        eCShopHeaderLivePresenter.Y0().LJIIL();
                        StoreV3LiveRoomVO value = eCShopHeaderLivePresenter.d0().s.getValue();
                        if (value != null) {
                            eCShopHeaderLivePresenter.Y0().LJII = new ALambdaS539S0200000_14(eCShopHeaderLivePresenter, value, 91);
                        }
                    }
                }
            }
        };
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(708));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            R0(this, view);
        } else {
            OperateMonitor.onClick(view, ECShopHeaderLivePresenter.class.getName());
            R0(this, view);
        }
    }

    public final String U0(String str) {
        StoreV3LiveRoomVO value = d0().s.getValue();
        if (value != null && value.getHasLiveTab()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shop_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final void h1(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        View view = this.H;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBlockInfoArea");
            view = null;
        }
        if (view.getVisibility() != i) {
            View view3 = this.C;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soundBtn");
                view3 = null;
            }
            view3.setVisibility(i);
            View view4 = this.H;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomBlockInfoArea");
            } else {
                view2 = view4;
            }
            view2.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!Intrinsics.areEqual(d0().f7289t.getValue(), Boolean.FALSE) && LiveUtil.INSTANCE.isLivePluginInstalled()) {
            d0().f7289t.LIZIZ(i0(), new AObjectS152S0100000_14(this, 50), false);
            d0().C.LIZIZ(i0(), new AObjectS152S0100000_14(this, 51), false);
            d0().x2.LIZIZ(i0(), new AObjectS147S0100000_7(this, 137), false);
        }
    }

    public final void Q0(StoreV3LiveRoomVO storeV3LiveRoomVO) throws JSONException, NumberFormatException {
        String roomId;
        if (!LiveUtil.INSTANCE.isLivePluginInstalled()) {
            return;
        }
        SimpleDraweeView simpleDraweeView = this.A;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveCover");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(0);
        IECPlayerView iECPlayerViewS0 = S0(storeV3LiveRoomVO);
        if (iECPlayerViewS0 == null) {
            return;
        }
        if (iECPlayerViewS0.getPlayerClient().isPlaying()) {
            Y0().LJIIJJI(iECPlayerViewS0.getPlayerClient().getLifecycleOwner(), getQContext().context(), this.P);
            Boolean value = d0().f7289t.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                d0().f7289t.setValue(bool);
            }
            SimpleDraweeView simpleDraweeView2 = this.A;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView2 = null;
            }
            simpleDraweeView2.setVisibility(8);
            a1();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("author_id", d0().f.getStoreAccountParam().getUserId());
        StoreV3LiveRoomVO value2 = d0().s.getValue();
        if (value2 == null || (roomId = value2.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("room_id", roomId);
        jSONObject.put("client_code", Y0().LIZIZ());
        jSONObject.put("store_type", "shop");
        ECMonitorService.Companion.monitorEvent("store_header_live_start", jSONObject, new JSONObject(), null);
    }

    public final void d1(int i) {
        Integer liveType;
        String string = null;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c4706.d3124", null);
        btmItemBuilder.withView(getView());
        String strObtainEventBtmParams = btmItemBuilder.obtainEventBtmParams();
        String str = "click";
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    str = "draw";
                }
            } else {
                str = BuildConfig.BUILD_TYPE;
            }
        }
        ECStoreViewModel eCStoreViewModelD0 = d0();
        Pair<String, String>[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from_merge", "store_page");
        pairArr[1] = TuplesKt.to("enter_method", U0("live_cell"));
        pairArr[2] = TuplesKt.to("click_type", str);
        pairArr[3] = TuplesKt.to("btm_id", strObtainEventBtmParams);
        pairArr[4] = TuplesKt.to("pass_through_log_data", d0().pl1());
        StoreV3LiveRoomVO value = d0().s.getValue();
        if (value != null && (liveType = value.getLiveType()) != null) {
            string = liveType.toString();
        }
        pairArr[5] = TuplesKt.to("live_type", string);
        eCStoreViewModelD0.doEventAction("livesdk_livecell_click", pairArr);
    }

    public final IECPlayerView S0(StoreV3LiveRoomVO storeV3LiveRoomVO) throws NumberFormatException {
        C598120NRf c598120NRf;
        String roomId;
        IECPlayerViewService playerViewService;
        IECPlayerView playView;
        ILiveCommerceService iLiveCommerceService;
        int i;
        IECLivePlayerClient playerClient = null;
        if (C0D5C.LIZIZ() || ((c598120NRf = d0().W) != null && c598120NRf.LIZLLL == TabEnum.LIVE_TAB.getType())) {
            SimpleDraweeView simpleDraweeView = this.A;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView = null;
            }
            simpleDraweeView.setVisibility(8);
            return null;
        }
        ViewGroup viewGroup = this.y;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
            viewGroup = null;
        }
        if (storeV3LiveRoomVO != null && (roomId = storeV3LiveRoomVO.getRoomId()) != null) {
            long j = Long.parseLong(roomId);
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (playerViewService = iAdapterService.getPlayerViewService()) != null && (playView = playerViewService.getPlayView(getQContext().context(), null, 0, String.valueOf(j), "ec_feed_shop", true, true, IECPlayerViewService.RenderViewType.SURFACE_VIEW, 1L)) != null) {
                playView.setScaleType(2);
                playView.getView().setVisibility(0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                Point pointScreenSize = ECUIExtensionsKt.screenSize(getQContext().context());
                if (pointScreenSize != null && (i = pointScreenSize.x) > 0) {
                    layoutParams.width = i;
                    layoutParams.height = (int) ((i * 16.0f) / 9.0f);
                }
                if (playView.getPlayerClient().isPlaying()) {
                    C602640Ndb c602640NdbY0 = Y0();
                    try {
                        playerClient = playView.getPlayerClient();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopHeaderLivePresenter", "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                    if (!c602640NdbY0.LJFF()) {
                        c602640NdbY0.LIZLLL = playerClient;
                        if (playerClient != null) {
                            playerClient.resumePlay();
                        }
                        if (c602640NdbY0.LJI()) {
                            C602640Ndb.LJIIIIZZ(c602640NdbY0);
                        }
                    }
                } else {
                    IAdapterService iAdapterService2 = (IAdapterService) eCSdk.getService(IAdapterService.class);
                    if (iAdapterService2 != null && (iLiveCommerceService = (ILiveCommerceService) eCSdk.getService(ILiveCommerceService.class)) != null && iLiveCommerceService.isEnterLiveRoom()) {
                        iAdapterService2.muteLiveRoom();
                    }
                    C602640Ndb c602640NdbY02 = Y0();
                    try {
                        playerClient = playView.getPlayerClient();
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hom.pre.ECShopHeaderLivePresenter", "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2);
                    }
                    String str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION_CONFIG().get("ec_feed_shop");
                    if (str == null) {
                        str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION().get("ec_feed_shop");
                    }
                    c602640NdbY02.LJIILIIL(playerClient, str, new ALambdaS898S0100000_14(this, 292));
                }
                if (viewGroup.getChildCount() > 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 0);
                }
                viewGroup.addView(playView.getView(), layoutParams);
                return playView;
            }
        }
        return null;
    }

    public final boolean Z0(String str) throws JSONException {
        String roomId;
        String creativeId;
        String logExtra;
        String creativeId2;
        String logExtra2;
        String strTakeIfNotEmpty;
        if (!StringsKt__StringsKt.isBlank(str) && !ECAppInfoService.INSTANCE.isSaas()) {
            this.M = true;
            IECStoreHostService iECStoreHostService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECStoreHostService();
            StoreV3LiveRoomVO value = d0().s.getValue();
            if (value != null && iECStoreHostService != null && (roomId = value.getRoomId()) != null && !StringsKt__StringsKt.isBlank(roomId)) {
                ViewGroup viewGroup = null;
                if (1 != 0) {
                    Bundle bundle = new Bundle();
                    Uri uri = Uri.parse(str);
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str2 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (queryParameter != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(queryParameter)) != null) {
                            bundle.putString(str2, strTakeIfNotEmpty);
                            if (Intrinsics.areEqual(str2, "is_reenter") && Intrinsics.areEqual(strTakeIfNotEmpty, ProfileManager.VERSION)) {
                                bundle.putBoolean("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", true);
                            }
                        }
                    }
                    bundle.putBoolean("use_custom_animation", true);
                    String queryParameter2 = uri.getQueryParameter("source_btm_token");
                    if (queryParameter2 == null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(this.a);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        queryParameter2 = btmSDK.createJumpSourceBtmToken("c4706.d3124", pageFinderVia, null);
                    }
                    if (d0().f.getAdLogExtra() != null) {
                        bundle.putBoolean("enter_from_effect_ad", true);
                        HashMap map = new HashMap();
                        ECAdLogExtra adLogExtra = d0().f.getAdLogExtra();
                        String str3 = "";
                        if (adLogExtra == null || (creativeId = adLogExtra.getCreativeId()) == null) {
                            creativeId = "";
                        }
                        map.put("value", creativeId);
                        ECAdLogExtra adLogExtra2 = d0().f.getAdLogExtra();
                        if (adLogExtra2 != null && (logExtra2 = adLogExtra2.getLogExtra()) != null) {
                            str3 = logExtra2;
                        }
                        map.put("log_extra", str3);
                        map.put("is_other_channel", "effective_ad");
                        JSONObject jSONObject = new JSONObject();
                        ECAdLogExtra adLogExtra3 = d0().f.getAdLogExtra();
                        if (adLogExtra3 != null) {
                            logExtra = adLogExtra3.getLogExtra();
                        } else {
                            logExtra = null;
                        }
                        jSONObject.put("logExtra", logExtra);
                        ECAdLogExtra adLogExtra4 = d0().f.getAdLogExtra();
                        if (adLogExtra4 != null) {
                            creativeId2 = adLogExtra4.getCreativeId();
                        } else {
                            creativeId2 = null;
                        }
                        jSONObject.put("creativeID", creativeId2);
                        map.put("IESLiveEffectAdTrackExtraServiceKey", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        bundle.putSerializable("live_effect_ad_log_extra_map", map);
                    }
                    ECLogService.INSTANCE.tag("点击进直播间").d("openLiveWithAnimation2");
                    C0O0X.LIZ = true;
                    C0O0X.LIZIZ(getQContext().context());
                    Intrinsics.checkNotNull(iECStoreHostService);
                    Context context = getQContext().context();
                    ViewGroup viewGroup2 = this.y;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
                    } else {
                        viewGroup = viewGroup2;
                    }
                    String roomId2 = value.getRoomId();
                    Intrinsics.checkNotNull(roomId2);
                    iECStoreHostService.enterLiveRoomWithAnim(context, viewGroup, roomId2, value.getStreamData(), "store_page", bundle, queryParameter2);
                    return true;
                }
            }
        }
        return false;
    }

    public static void R0(ECShopHeaderLivePresenter eCShopHeaderLivePresenter, View v) {
        eCShopHeaderLivePresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId()) && !eCShopHeaderLivePresenter.d0().f.isPreview()) {
            int id = v.getId();
            if (id == R.id.y8v) {
                C602640Ndb c602640NdbY0 = eCShopHeaderLivePresenter.Y0();
                if (c602640NdbY0.LJI()) {
                    C602640Ndb.LJIILJJIL(c602640NdbY0);
                } else {
                    C602640Ndb.LJIIIIZZ(c602640NdbY0);
                }
            } else if (id == R.id.g_b_res_0x7f0a32b0) {
                eCShopHeaderLivePresenter.c1();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCShopHeaderLivePresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.ECShopHeaderLivePresenter", "com_bytedance_android_shopping_store_home_presenter_ECShopHeaderLivePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String M0(java.lang.String r15, java.lang.String r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.ECShopHeaderLivePresenter.M0(java.lang.String, java.lang.String):java.lang.String");
    }
}
