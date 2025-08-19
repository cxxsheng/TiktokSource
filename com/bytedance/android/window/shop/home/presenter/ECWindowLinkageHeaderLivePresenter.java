package com.bytedance.android.window.shop.home.presenter;

import X.AbstractC609590Noo;
import X.C0XNL;
import X.C357840Dtj;
import X.C609480Nod;
import X.C609550Nok;
import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowLinkageHeaderLivePresenter extends AbstractC609590Noo implements View.OnClickListener, ByteXGenericLifecycleObserver {
    public final Function0<Integer> h;
    public ViewGroup i;
    public SimpleDraweeView j;
    public Float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7334m;
    public final C609550Nok n;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public ECWindowLinkageHeaderLivePresenter() {
        this(null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() throws JSONException {
        q0();
        this.l = true;
    }

    public final boolean o0() {
        if (!Intrinsics.areEqual(a0().u.getValue(), Boolean.FALSE) && LiveUtil.INSTANCE.isLivePluginInstalled()) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        WindowV3LiveRoomVO value = a0().n.getValue();
        if (value != null) {
            n0(value);
        }
        this.l = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IVideoFloatWindowAdapter liveWindowService;
        a0().N.LJIIJJI.clear();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
        d0().getLifecycle().removeObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ((ECWindowJsbPlugin) this.f7334m.getValue()).LIZ();
        a0().N.LIZIZ(false);
        d0().getLifecycle().removeObserver(this);
    }

    public final void q0() throws JSONException {
        String roomId;
        C609480Nod c609480Nod = a0().N;
        IECLivePlayerClient iECLivePlayerClient = c609480Nod.LIZLLL;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.release();
        }
        Integer numValueOf = null;
        c609480Nod.LIZLLL = null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("author_id", a0().i.getAuthorId());
        WindowV3LiveRoomVO value = a0().n.getValue();
        if (value == null || (roomId = value.getRoomId()) == null) {
            roomId = "";
        }
        jSONObject.put("room_id", roomId);
        IECLivePlayerClient iECLivePlayerClient2 = a0().N.LIZLLL;
        if (iECLivePlayerClient2 != null) {
            numValueOf = Integer.valueOf(iECLivePlayerClient2.hashCode());
        }
        jSONObject.put("client_code", numValueOf);
        jSONObject.put("store_type", "window");
        ECMonitorService.Companion.monitorEvent("store_header_live_stop", jSONObject, new JSONObject(), new JSONObject());
    }

    public ECWindowLinkageHeaderLivePresenter(Function0<Integer> function0) {
        this.h = function0;
        this.f7334m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 673));
        this.n = new C609550Nok(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            k0(this, view);
        } else {
            OperateMonitor.onClick(view, ECWindowLinkageHeaderLivePresenter.class.getName());
            k0(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!o0()) {
            return;
        }
        this.i = (ViewGroup) getQuery().find(R.id.geb).view();
        this.j = (SimpleDraweeView) getQuery().find(R.id.j35).view();
        ((ECWindowJsbPlugin) this.f7334m.getValue()).LIZJ();
        a0().n.LJ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 303));
        d0().getLifecycle().addObserver(this);
    }

    public final void n0(WindowV3LiveRoomVO windowV3LiveRoomVO) {
        String roomId;
        Integer numValueOf;
        if (!o0()) {
            return;
        }
        ViewGroup viewGroup = null;
        if (LiveUtil.INSTANCE.isLivePluginInstalled()) {
            SimpleDraweeView simpleDraweeView = this.j;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView = null;
            }
            simpleDraweeView.setVisibility(0);
            IECPlayerView iECPlayerViewM0 = m0(windowV3LiveRoomVO);
            if (iECPlayerViewM0 != null) {
                if (iECPlayerViewM0.getPlayerClient().isPlaying()) {
                    p0(iECPlayerViewM0.getPlayerClient().getLifecycleOwner());
                    this.n.LIZ = true;
                    Boolean value = a0().u.getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(value, bool)) {
                        a0().u.setValue(bool);
                    }
                    SimpleDraweeView simpleDraweeView2 = this.j;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                        simpleDraweeView2 = null;
                    }
                    simpleDraweeView2.setVisibility(8);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("author_id", a0().i.getAuthorId());
                WindowV3LiveRoomVO value2 = a0().n.getValue();
                if (value2 == null || (roomId = value2.getRoomId()) == null) {
                    roomId = "";
                }
                jSONObject.put("room_id", roomId);
                IECLivePlayerClient iECLivePlayerClient = a0().N.LIZLLL;
                if (iECLivePlayerClient != null) {
                    numValueOf = Integer.valueOf(iECLivePlayerClient.hashCode());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("client_code", numValueOf);
                jSONObject.put("store_type", "window");
                ECMonitorService.Companion.monitorEvent("store_header_live_start", jSONObject, new JSONObject(), null);
            }
        }
        ECUrlModel cover = windowV3LiveRoomVO.getCover();
        if (cover != null) {
            SimpleDraweeView simpleDraweeView3 = this.j;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView3 = null;
            }
            ECFrescoHelper.bindImage(simpleDraweeView3, cover);
        }
        a0().P = new ALambdaS1001S0100000_14(this, 19);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
        } else {
            viewGroup = viewGroup2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
    }

    public final void p0(LifecycleOwner lifecycleOwner) {
        C609480Nod c609480Nod = a0().N;
        Context context = getQContext().context();
        C609550Nok listener = this.n;
        c609480Nod.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IECLivePlayerClient iECLivePlayerClient = c609480Nod.LIZLLL;
        if (iECLivePlayerClient != null) {
            IECRoomEventHub eventHub = iECLivePlayerClient.getEventHub();
            eventHub.getPlayPrepared().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 383));
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 384));
            eventHub.getStopped().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 385));
            eventHub.getReleased().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 386));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 387));
            eventHub.getLiveEnd().observe(lifecycleOwner, new AObjectS71S0200000_14(c609480Nod, listener, 30));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 388));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient] */
    public final IECPlayerView m0(WindowV3LiveRoomVO windowV3LiveRoomVO) {
        boolean z;
        IECPlayerViewService playerViewService;
        IECPlayerView playView$default;
        IECLivePlayerClient iECLivePlayerClient;
        IECLivePlayerClient iECLivePlayerClient2;
        String streamData;
        WindowManager windowManager;
        Display defaultDisplay;
        int i;
        IVideoFloatWindowAdapter liveWindowService;
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.isFloatWindowShowing()) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup viewGroup = null;
        if (z) {
            SimpleDraweeView simpleDraweeView = this.j;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                simpleDraweeView = null;
            }
            simpleDraweeView.setVisibility(8);
            return null;
        }
        C609480Nod c609480Nod = a0().N;
        String roomId = windowV3LiveRoomVO.getRoomId();
        if (roomId != null) {
            long j = Long.parseLong(roomId);
            IAdapterService iAdapterService2 = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService2 != null && (playerViewService = iAdapterService2.getPlayerViewService()) != null && (playView$default = IECPlayerViewService.DefaultImpls.getPlayView$default(playerViewService, getQContext().context(), null, 0, String.valueOf(j), "ec_feed_window", true, true, null, null, 384, null)) != null) {
                playView$default.setScaleType(2);
                playView$default.getView().setVisibility(0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                layoutParams.setMargins(0, 0, 0, C357840Dtj.LIZIZ(80));
                Object systemService = getQContext().context().getSystemService("window");
                if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    if (point.x > 0 && point.y > 0 && (i = point.x) > 0) {
                        layoutParams.width = i;
                        layoutParams.height = (int) ((i * 16.0f) / 9.0f);
                    }
                }
                String playerClient = "java/lang/Exception";
                String playerClient2 = "c.b.a.wi.sho1.hom.pre.ecw2";
                if (playView$default.getPlayerClient().isPlaying()) {
                    try {
                        playerClient2 = playView$default.getPlayerClient();
                        iECLivePlayerClient = playerClient2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, playerClient2, "gplcli", "java/lang/Exception", ProfileManager.VERSION);
                        iECLivePlayerClient = null;
                    }
                    if (!c609480Nod.LJ()) {
                        c609480Nod.LIZLLL = iECLivePlayerClient;
                        if (iECLivePlayerClient != null) {
                            iECLivePlayerClient.resumePlay();
                        }
                        if (c609480Nod.LJFF()) {
                            c609480Nod.LJII(true);
                        }
                    }
                } else {
                    try {
                        playerClient = playView$default.getPlayerClient();
                        iECLivePlayerClient2 = playerClient;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.hom.pre.ecw2", "gplcli", playerClient, ProfileManager.VERSION);
                        iECLivePlayerClient2 = null;
                    }
                    String str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION_CONFIG().get("ec_feed_window");
                    if (str == null) {
                        str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION().get("ec_feed_window");
                    }
                    ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 441);
                    c609480Nod.LIZLLL = iECLivePlayerClient2;
                    ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
                    WindowV3LiveRoomVO windowV3LiveRoomVO2 = c609480Nod.LJ;
                    if (windowV3LiveRoomVO2 == null || (streamData = windowV3LiveRoomVO2.getStreamData()) == null) {
                        streamData = "";
                    }
                    builder.streamData(streamData);
                    if (str != null) {
                        builder.resolution(str);
                    }
                    builder.streamType(ECLiveMode.MEDIA);
                    builder.mute(c609480Nod.LJFF());
                    builder.preview(true);
                    ECLiveRequest eCLiveRequestBuild = builder.build();
                    if (iECLivePlayerClient2 != null) {
                        iECLivePlayerClient2.stream(eCLiveRequestBuild, aLambdaS898S0100000_14);
                    }
                }
                ViewGroup viewGroup2 = this.i;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
                    viewGroup2 = null;
                }
                if (viewGroup2.getChildCount() > 1) {
                    ViewGroup viewGroup3 = this.i;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
                        viewGroup3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                }
                ViewGroup viewGroup4 = this.i;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveSceneContainer");
                } else {
                    viewGroup = viewGroup4;
                }
                viewGroup.addView(playView$default.getView(), layoutParams);
                return playView$default;
            }
        }
        return null;
    }

    public static void k0(ECWindowLinkageHeaderLivePresenter eCWindowLinkageHeaderLivePresenter, View view) {
        String simpleName;
        eCWindowLinkageHeaderLivePresenter.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(eCWindowLinkageHeaderLivePresenter.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.pre.ecw2", "com_bytedance_android_window_shop_home_presenter_ECWindowLinkageHeaderLivePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
