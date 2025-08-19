package com.bytedance.android.livesdk.player.listen;

import X.C04YG;
import X.C06SR;
import X.C06SS;
import X.C06ST;
import X.C06SV;
import X.C0XNL;
import X.C2359291HGy;
import X.C270180Abd;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AObjectS65S0200000_3;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ListenLiveEventHandler;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.model.LiveFloatWindowStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ListenLiveOnlyView extends FrameLayout implements Observer<KVData>, ListenLiveEventHandler {
    public final DataCenter a;
    public long b;
    public final String c;
    public String d;
    public final Lazy e;
    public final AObjectS143S0100000_3 f;
    public final C06SR g;
    public final C06SS h;

    public final DataCenter getDataCenter() {
        return this.a;
    }

    private final ILivePlayerClient getPlayerClient() {
        return LivePlatformPlayerManager.getCurrentClient();
    }

    public final C06ST getListenConfig() {
        return (C06ST) this.e.getValue();
    }

    public final ListenLiveStatus getListenLiveStatus() {
        Object obj = this.a.get("cmd_change_listen_live_status", (String) new ListenLiveStatus());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (ListenLiveStatus) obj;
    }

    public final void LIZIZ() {
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (activity.isFinishing() || activity.isDestroyed())) {
            return;
        }
        ToastUtil.centerToast("听播模式切换失败");
        getListenLiveStatus().setOpen(!getListenLiveStatus().isOpen());
        getListenLiveStatus().setChangedFailed(true);
        this.a.lambda$put$1("cmd_change_listen_live_status", getListenLiveStatus());
    }

    public final void LIZJ() {
        LivePlayerView livePlayerView;
        ILivePlayerClient playerClient = getPlayerClient();
        if (playerClient == null) {
            ALogger.d(this.c, "null player client! handleListenLiveSwitch failed! ");
            return;
        }
        IRenderView renderView = playerClient.getRenderView();
        ViewParent parent = null;
        if (renderView != null) {
            parent = renderView.getParent();
        }
        if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
            this.b = System.currentTimeMillis();
            livePlayerView.setVisibility(4);
            setVisibility(0);
            livePlayerView.addOperateInterceptor(this.h);
            getListenLiveStatus().setInChanging(false);
            if (DataCenterExtensionsKt.isPortrait(this.a, true)) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.06SU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int iIntValue;
                        int iIntValue2;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGl1;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
                        C1593530rSe.A.getClass();
                        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                        if (c1593530rSeLIZ != null && (interfaceC1162204ZtHl1 = c1593530rSeLIZ.hl1()) != null) {
                            iIntValue = interfaceC1162204ZtHl1.getValue().intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                        if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtGl1 = c1593530rSeLIZ2.gl1()) != null) {
                            iIntValue2 = interfaceC1162204ZtGl1.getValue().intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        int iLIZIZ = (C06SV.LIZIZ(this.a.getContext()) - (iIntValue + iIntValue2)) - ScreenUtils.getNavBarHeight();
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.o7x), iArr);
                        int i = iArr[1];
                        if (i > iLIZIZ) {
                            this.a.setPadding(0, this.a.getPaddingTop() - ((i - iLIZIZ) + ((int) C06SV.LIZ(this.a.getContext(), 5.0f))), 0, 0);
                        }
                    }
                });
            }
            ALogger.d(this.c, "switch ao resolution success!");
            return;
        }
        ALogger.d(this.c, "null player view! handleListenLiveSwitch failed! ");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        ListenLiveStatus listenLiveStatus;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 193203799 && key.equals("cmd_change_listen_live_status") && (listenLiveStatus = (ListenLiveStatus) kVData.getData(null)) != null) {
            handleListenLiveSwitch(listenLiveStatus);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.lis1.ListenLiveOnlyView", "com_bytedance_android_livesdk_player_listen_ListenLiveOnlyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.model.ListenLiveEventHandler
    public final void logDuration(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason.length() == 0) {
            reason = getListenLiveStatus().getEndReason();
        }
        if (this.b != -1) {
            HashMap map = new HashMap();
            map.put("end_reason", reason);
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.b));
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live";
            c274780Aj3.LJFF = "click";
            iLiveLoggerLIZLLL.sendLog("livesdk_live_listening_duration", map, Room.class, c274780Aj3);
        }
        this.b = -1L;
    }

    @Override // com.bytedance.android.livesdkapi.model.ListenLiveEventHandler
    public final void handleListenLiveSwitch(ListenLiveStatus listenStatus) {
        ViewParent parent;
        LivePlayerView livePlayerView;
        int iIntValue;
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Context context;
        float f;
        Intrinsics.checkNotNullParameter(listenStatus, "listenStatus");
        ILivePlayerClient playerClient = getPlayerClient();
        if (playerClient == null) {
            ALogger.d(this.c, "null player client! handleListenLiveSwitch failed! ");
            return;
        }
        IRenderView renderView = playerClient.getRenderView();
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
            if (listenStatus.isInit()) {
                listenStatus.setInit(false);
                return;
            }
            Integer num = (Integer) this.a.get("data_link_state", (String) 0);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (DataCenterExtensionsKt.isPortrait(this.a, true)) {
                if (!C270180Abd.LIZ(iIntValue, 2) && !C270180Abd.LIZ(iIntValue, 4) && !C270180Abd.LIZ(iIntValue, 16) && !C270180Abd.LIZ(iIntValue, 64) && !C270180Abd.LIZ(iIntValue, 128) && !C270180Abd.LIZ(iIntValue, 256)) {
                    context = getContext();
                    f = 170.0f;
                } else {
                    context = getContext();
                    f = 210.0f;
                }
                setPadding(0, (int) C06SV.LIZ(context, f), 0, 0);
            }
            String strLIZ = getListenConfig().LIZ();
            if (listenStatus.isOpen()) {
                this.d = playerClient.getCurrentResolution();
                listenStatus.setInChanging(true);
                ToastUtil.centerToast("正在切换至听播模式");
                playerClient.switchResolution(getListenConfig().LIZ(), "enter_listen_live", null);
                if (getListenConfig().LIZJ()) {
                    TimonTransmit.android_view_View_postDelayed(this, this.g, getListenConfig().LIZLLL() * 1000);
                }
            } else {
                strLIZ = this.d;
                livePlayerView.setVisibility(0);
                setVisibility(8);
                listenStatus.setInChanging(false);
                playerClient.resetLastSwitchResolutionOperation();
                playerClient.switchResolution(this.d, "exit_listen_live", null);
                livePlayerView.removeOperateInterceptor(this.h);
                if (!listenStatus.getChangedFailed()) {
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    HashMap map = new HashMap();
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZ = "live";
                    c274780Aj3.LJFF = "click";
                    iLiveLoggerLIZLLL.sendLog("livesdk_live_listening_stop", map, Room.class, c274780Aj3);
                    ListenLiveEventHandler.DefaultImpls.logDuration$default(this, null, 1, null);
                }
            }
            listenStatus.setChangedFailed(false);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.M9.LIZ(roomContextLIZLLL, RoomContext.S9[60])) != null) {
                interfaceC1162304Zu.setValue(listenStatus);
            }
            String str2 = this.c;
            StringBuilder sb = StringBuilderCache.get();
            if (listenStatus.isOpen()) {
                str = "open";
            } else {
                str = "close";
            }
            sb.append(str);
            sb.append(" listen live, change resolution to changedResolution : ");
            sb.append(strLIZ);
            sb.append(", normalResolutionKey:");
            sb.append(this.d);
            ALogger.d(str2, StringBuilderCache.release(sb));
            return;
        }
        ALogger.d(this.c, "null player view! handleListenLiveSwitch failed! ");
    }

    public final void LIZ(ViewGroup viewGroup, boolean z) {
        ViewGroup viewGroup2;
        if (viewGroup == null) {
            return;
        }
        if (getParent() != null) {
            ViewParent parent = getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this);
            }
        }
        viewGroup.addView(this);
        if (z) {
            setPadding(0, (int) C06SV.LIZ(getContext(), 170.0f), 0, 0);
        } else {
            setPadding(0, (int) C06SV.LIZ(getContext(), 108.0f), 0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.06SS] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.06SR] */
    public ListenLiveOnlyView(Context context, DataCenter dataCenter) {
        InterfaceC1162204Zt<LiveFloatWindowStatus> interfaceC1162204ZtFo1;
        Observable<LiveFloatWindowStatus> observableOnValueChanged;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = -1L;
        this.c = "listen_live";
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(325));
        AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 122);
        this.f = aObjectS143S0100000_3;
        this.g = new Runnable() { // from class: X.06SR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.getListenLiveStatus().getInChanging()) {
                    return;
                }
                ALogger.d(this.a.c, "change ao resolution time out!");
                this.a.LIZIZ();
            }
        };
        this.h = new LivePlayerView.OperateInterceptor() { // from class: X.06SS
            @Override // com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.OperateInterceptor
            public final boolean interceptSetVisible() {
                ListenLiveStatus listenLiveStatus = (ListenLiveStatus) this.LIZ.getDataCenter().get("cmd_change_listen_live_status", (String) null);
                if (listenLiveStatus == null || !listenLiveStatus.isOpen()) {
                    return false;
                }
                return true;
            }
        };
        View.inflate(context, R.layout.__res_0x7f0d4286, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        setVisibility(8);
        dataCenter.observe("data_is_portrait", this);
        dataCenter.observe("cmd_change_listen_live_status", this);
        dataCenter.observe("data_online_changed_list", this);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtFo1 = roomContextLIZLLL.fo1()) != null && (observableOnValueChanged = interfaceC1162204ZtFo1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 834), 541), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 835), 541));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o7x), new ACListenerS41S0100000_3(this, 210));
        ILivePlayerClient playerClient = getPlayerClient();
        if (playerClient != null) {
            playerClient.getEventHub().getSwitchResolutionResult().observe(playerClient.getLifecycleOwner(), aObjectS143S0100000_3);
            playerClient.getEventHub().getStartPullStream().observeForever(new AObjectS65S0200000_3(this, playerClient, 11));
        } else {
            ALogger.d("listen_live", "null player client! observer switch resolution failed!");
        }
    }
}
