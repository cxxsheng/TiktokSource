package com.ss.android.ugc.aweme.o.pip;

import X.AbstractC1683520tnn;
import X.C08LQ;
import X.C08LR;
import X.C08LX;
import X.C11XX;
import X.C1668140tOz;
import X.C1669080tQV;
import X.C1669110tQY;
import X.C1678910tgM;
import X.C1683250tnM;
import X.C1683410tnc;
import X.C1683430tne;
import X.C1683530tno;
import X.C1684220tov;
import X.DialogInterfaceOnShowListenerC1669020tQP;
import X.HandlerC1668540tPd;
import X.InterfaceC1121970fC4;
import X.InterfaceC1683600tnv;
import X.InterfaceC1684060tof;
import X.InterfaceC1684230tow;
import X.InterfaceC20176913qO;
import Y.ACListenerS18S0200000_4;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.o.pip.floatwindow.OFloatWindow;
import com.ss.android.ugc.aweme.o.pip.utils.OPiPKevaUtil;
import com.ss.android.ugc.aweme.pad.PadBaseAbilityServiceKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS609S0200000_33;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class OPiPService implements OIPiPService {
    public static volatile OPiPService LJIILIIL;
    public OFloatWindow LIZIZ;
    public C1683250tnM LIZJ;
    public C1684220tov LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public final C1683410tnc LJII = new InterfaceC1121970fC4() { // from class: X.0tnc
        @Override // X.InterfaceC1121970fC4
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1121970fC4
        public final void LIZ() {
            C1684220tov c1684220tov;
            C09DR player;
            if (AppMonitor.INSTANCE.isAppBackground() && (c1684220tov = this.LIZ.LIZLLL) != null && (player = c1684220tov.getPlayer()) != null) {
                player.pause();
            }
        }

        @Override // X.InterfaceC1121970fC4
        public final void LIZJ() {
            C1121950fC2.LIZJ(this);
            C1121950fC2.LIZ();
            C1121950fC2.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
            C1121950fC2.LIZLLL.add(new WeakReference<>(this));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerAudioFocusListener ");
            sb.append(this);
            StringBuilderCache.release(sb);
        }
    };
    public final C1668140tOz LJIIIIZZ = new InterfaceC20176913qO() { // from class: X.0tOz
        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed() {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        }

        @Override // X.InterfaceC20176913qO
        public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        }

        @Override // X.InterfaceC20176913qO
        public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(int i, int i2) {
            OPiPService oPiPService = this.a;
            if (oPiPService.LJI) {
                oPiPService.LJI = false;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("start_up_duration", SystemClock.elapsedRealtime() - OPiPKevaUtil.LIZ().getLong("pinch_pause", 0L));
                eventMapBuilder.appendParam("create_duration", SystemClock.elapsedRealtime() - OPiPKevaUtil.LIZ().getLong("pinch_pip_create", 0L));
                eventMapBuilder.appendParam("small_window_type", "landscape");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_behavior_data", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobSmallWindowBehavior", "()V", "0");
            }
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            onSurfaceAvailable(i, i2);
        }
    };
    public final HandlerC1668540tPd LJIIIZ;
    public final Lazy LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    public static OPiPService LJ() {
        if (LJIILIIL == null) {
            synchronized (OPiPService.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new OPiPService();
                }
            }
        }
        return LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final InterfaceC1684230tow LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final boolean LJJIFFI() {
        OFloatWindow oFloatWindow = this.LIZIZ;
        if (oFloatWindow == null || !oFloatWindow.LIZJ()) {
            return false;
        }
        return true;
    }

    public static OIPiPService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(OIPiPService.class, false);
        if (serviceFromMap != null) {
            return (OIPiPService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final boolean LIZ() {
        if (OPiPKevaUtil.LIZIZ() && C11XX.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final void LJIL() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OPiPService$checkLastClose$1(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final boolean LJJ() {
        if (!this.LJ) {
            return false;
        }
        this.LJ = false;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!C11XX.LIZ(appContextManager.getApplicationContext())) {
            C1669080tQV.LJ("switch_on_fail", null);
            DuxToast.showText(appContextManager.getApplicationContext(), "后台小窗播放开启失败");
            OPiPKevaUtil.LIZIZ.storeBoolean("pip_key_switch", false);
            return true;
        }
        C1669080tQV.LJ("switch_on_success_setting", null);
        DuxToast.showText(appContextManager.getApplicationContext(), "后台小窗播放已开启");
        OPiPKevaUtil.LIZIZ.storeBoolean("pip_key_switch", true);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0tnc] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tOz] */
    public OPiPService() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0tPd
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                long jLIZIZ;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 10 && this.r.LJJIFFI()) {
                        Lazy lazy = OPiPKevaUtil.LIZ;
                        OFloatWindow oFloatWindow = this.r.LIZIZ;
                        if (oFloatWindow != null) {
                            jLIZIZ = oFloatWindow.LIZIZ();
                        } else {
                            jLIZIZ = 0;
                        }
                        OPiPKevaUtil.LIZ().storeLong("showing_duration", jLIZIZ);
                        sendEmptyMessageDelayed(10, 1000L);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "OPiPService_<init>_H");
        this.LJIIIZ = (HandlerC1668540tPd) transmitHandler;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 732));
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LJIIJJI = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
        this.LJIIL = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final void LJJI(boolean z) {
        OPiPKevaUtil.LIZIZ.storeBoolean("pip_key_switch", z);
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final void LJIJJ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!LJJIFFI()) {
            return;
        }
        OFloatWindow oFloatWindow = this.LIZIZ;
        if (oFloatWindow != null) {
            OFloatWindow.LIZ(oFloatWindow, bundle, 2);
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        C1684220tov c1684220tov = this.LIZLLL;
        if (c1684220tov != null) {
            c1684220tov.release();
        }
        this.LIZLLL = null;
        ComplianceServiceProvider.teenModeService().removeTeenModeStatusListener((C1669110tQY) this.LJIIJ.getValue());
    }

    public final C1683430tne LIZJ(C1683250tnM c1683250tnM) {
        C1683430tne c1683430tne = new C1683430tne();
        c1683430tne.LJIIJ = c1683250tnM.LJIJJLI;
        c1683430tne.LJIIJJI = c1683250tnM.LJIL;
        c1683430tne.LJ = new Triple<>(Integer.valueOf(c1683250tnM.LJIIJJI.LIZ), Integer.valueOf(c1683250tnM.LJIIJJI.LIZIZ), null);
        c1683430tne.LIZ = new ALambdaS859S0100000_28(this, 478);
        c1683430tne.LJFF = c1683250tnM.LJIILIIL;
        c1683430tne.LJIIIIZZ = c1683250tnM.LJIIL;
        c1683430tne.LJI = c1683250tnM.LJIILJJIL;
        c1683430tne.LJII = c1683250tnM.LJIILL;
        c1683430tne.LJIIL = new ALambdaS917S0100000_33(this, BuildConfig.VERSION_CODE);
        c1683430tne.LIZLLL = new ACListenerS18S0200000_4(c1683250tnM, this, 285);
        c1683430tne.LIZIZ = new ALambdaS558S0200000_33(this, c1683250tnM, 64);
        c1683430tne.LIZJ = new ALambdaS506S0200000_33(this, c1683250tnM, 71);
        return c1683430tne;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4 A[PHI: r5
      0x00a4: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:16:0x00a1, B:11:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1684220tov LIZIZ(android.view.ViewGroup r12) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.o.oplayer.DPlayerScene r0 = com.ss.android.ugc.aweme.o.oplayer.DPlayerScene.OPIP
            X.0toI r1 = new X.0toI
            r1.<init>(r0)
            X.0toL r2 = new X.0toL
            r2.<init>()
            X.0tnM r0 = r11.LIZJ
            r4 = 1
            if (r0 == 0) goto La6
            boolean r0 = r0.LJFF
        L13:
            r2.LIZLLL = r0
            r1.LJFF(r2)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.o.pip.experiment.OPiPCoverOptExperiments.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r1.LIZ
            X.0toT r0 = r0.LJIILL
            r0.LIZ = r2
            X.0toX r2 = new X.0toX
            r2.<init>()
            r2.LIZIZ = r4
            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r1.LIZ
            r0.LJIIJJI = r2
            com.ss.android.ugc.aweme.o.pip.ui.OPiPPlayerPresenter r3 = new com.ss.android.ugc.aweme.o.pip.ui.OPiPPlayerPresenter
            kotlin.jvm.internal.ALambdaS864S0100000_33 r2 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 729(0x2d9, float:1.022E-42)
            r2.<init>(r11, r0)
            r3.<init>(r2)
            r1.LIZLLL(r3)
            com.ss.android.ugc.aweme.o.oplayer.modules.control.OControlCleanModePresenter r2 = new com.ss.android.ugc.aweme.o.oplayer.modules.control.OControlCleanModePresenter
            X.0tns r0 = new X.0tns
            r0.<init>()
            r2.<init>(r0)
            r1.LIZLLL(r2)
            X.09DX r3 = new X.09DX
            kotlin.jvm.internal.ALambdaS917S0100000_33 r2 = new kotlin.jvm.internal.ALambdaS917S0100000_33
            r0 = 502(0x1f6, float:7.03E-43)
            r2.<init>(r11, r0)
            r3.<init>(r2)
            r1.LIZLLL(r3)
            X.0tnM r2 = r11.LIZJ
            if (r2 == 0) goto La0
            boolean r0 = r2.LJI
            if (r0 != r4) goto La0
            r5 = 1
        L69:
            boolean r0 = r2.LJII
            if (r0 != r4) goto La4
            r6 = 1
        L6e:
            Y.ACListenerS70S0100000_33 r7 = new Y.ACListenerS70S0100000_33
            r0 = 14
            r7.<init>(r11, r0)
            Y.ACListenerS70S0100000_33 r8 = new Y.ACListenerS70S0100000_33
            r0 = 15
            r8.<init>(r11, r0)
            com.ss.android.ugc.aweme.o.pip.ui.OPiPPlayControlModule r3 = new com.ss.android.ugc.aweme.o.pip.ui.OPiPPlayControlModule
            kotlin.jvm.internal.ALambdaS917S0100000_33 r4 = new kotlin.jvm.internal.ALambdaS917S0100000_33
            r0 = 503(0x1f7, float:7.05E-43)
            r4.<init>(r11, r0)
            kotlin.jvm.internal.ALambdaS864S0100000_33 r9 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 730(0x2da, float:1.023E-42)
            r9.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS864S0100000_33 r10 = new kotlin.jvm.internal.ALambdaS864S0100000_33
            r0 = 731(0x2db, float:1.024E-42)
            r10.<init>(r11, r0)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r1.LIZ(r3)
            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r1.LIZ
            X.0tov r0 = X.C1684210tou.LIZJ(r12, r0)
            return r0
        La0:
            r5 = 0
            if (r2 == 0) goto La4
            goto L69
        La4:
            r6 = 0
            goto L6e
        La6:
            r0 = 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.pip.OPiPService.LIZIZ(android.view.ViewGroup):X.0tov");
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final boolean LJJIII(Map extras) {
        String str;
        Intrinsics.checkNotNullParameter(extras, "extras");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!C11XX.LIZ(appContextManager.getApplicationContext())) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                C1669080tQV.LJ("switch_on_fail", null);
                DuxToast.showText(appContextManager.getApplicationContext(), "跳转失败");
            } else {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
                duxAlertDialogBuilder.title("权限设置");
                duxAlertDialogBuilder.message("后台小窗播放功能需要\n在应用管理中开启悬浮窗权限");
                duxAlertDialogBuilder.negativeButton("下次再说", AFLambdaS446S0000000_33.get$arr$(46));
                duxAlertDialogBuilder.positiveButton("去开启", new ALambdaS609S0200000_33(topActivity, this, 11));
                DialogInterfaceOnShowListenerC1669020tQP onShowListener = new DialogInterface.OnShowListener() { // from class: X.0tQP
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("small_window_enter_method", "more_set");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_open_guide_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobSettingGuideShow", "(Ljava/lang/String;)V", "0");
                    }
                };
                duxAlertDialogBuilder.getClass();
                Intrinsics.checkNotNullParameter(onShowListener, "onShowListener");
                duxAlertDialogBuilder.LIZIZ = onShowListener;
                duxAlertDialogBuilder.show();
            }
            LJJI(true);
            return false;
        }
        boolean z = !OPiPKevaUtil.LIZIZ();
        OPiPKevaUtil.LIZIZ.storeBoolean("pip_key_switch", z);
        if (z) {
            C1669080tQV.LJ("switch_on_success", extras);
            DuxToast.showText(appContextManager.getApplicationContext(), "后台小窗播放已开启");
        } else {
            C1669080tQV.LJ("switch_off", extras);
            DuxToast.showText(appContextManager.getApplicationContext(), "后台小窗播放已关闭");
        }
        if (z) {
            str = "open";
        } else {
            str = "off";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "landscape_mode");
        eventMapBuilder.appendParam("enter_method", "more_set");
        eventMapBuilder.appendParam("to_status", str);
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extras);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_setting", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobPiPStatus", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V", "0");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final void LJJII(C1683250tnM config) throws JSONException {
        Aweme aweme;
        String aid;
        String uid;
        User author;
        InterfaceC1683600tnv interfaceC1683600tnv;
        Aweme aweme2;
        String aid2;
        String uid2;
        User author2;
        InterfaceC1683600tnv interfaceC1683600tnv2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJJIFFI()) {
            return;
        }
        config.getClass();
        View view = null;
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            C1684220tov c1684220tov = this.LIZLLL;
            if (c1684220tov != null) {
                c1684220tov.release();
            }
            this.LIZLLL = null;
            OFloatWindow oFloatWindow = this.LIZIZ;
            if (oFloatWindow != null) {
                view = oFloatWindow.LIZLLL;
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                this.LIZLLL = LIZIZ(viewGroup);
            }
        }
        this.LIZJ = config;
        C1684220tov c1684220tov2 = this.LIZLLL;
        if (c1684220tov2 != null) {
            c1684220tov2.LJIILL(config.LIZIZ);
        }
        OFloatWindow oFloatWindow2 = this.LIZIZ;
        if (oFloatWindow2 != null) {
            C1683430tne config2 = LIZJ(config);
            Intrinsics.checkNotNullParameter(config2, "config");
            oFloatWindow2.LIZ = config2;
        }
        Lazy lazy = OPiPKevaUtil.LIZ;
        Map<String, String> extra = config.LJJII;
        Intrinsics.checkNotNullParameter(extra, "extra");
        OPiPKevaUtil.LIZ().storeString("win_close_extra", FormatExtensionKtKt.toJSONString(extra));
        if (!config.LJJ) {
            String str = config.LJJIFFI;
            String str2 = config.LJJI;
            InterfaceC1684060tof playModel = config.LIZIZ.getPlayModel();
            if ((playModel instanceof InterfaceC1683600tnv) && (interfaceC1683600tnv2 = (InterfaceC1683600tnv) playModel) != null) {
                aweme2 = interfaceC1683600tnv2.getAweme();
            } else {
                aweme2 = null;
            }
            int i = this.LJFF;
            Map<String, String> map = config.LJJII;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("is_small_window", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("no_action_cnt", "999");
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str2);
            if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                aid2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            if (aweme2 == null || (author2 = aweme2.getAuthor()) == null || (uid2 = author2.getUid()) == null) {
                uid2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid2);
            eventMapBuilderNewBuilder.appendParamIfNotNull("window_size", C1669080tQV.LIZ(Integer.valueOf(i)));
            eventMapBuilderNewBuilder.appendParam("small_window_type", "landscape");
            eventMapBuilderNewBuilder.appendParam(map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobVideoChange", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/util/Map;)V", "0");
        }
        String str3 = config.LJJIFFI;
        String str4 = config.LJJI;
        InterfaceC1684060tof playModel2 = config.LIZIZ.getPlayModel();
        if ((playModel2 instanceof InterfaceC1683600tnv) && (interfaceC1683600tnv = (InterfaceC1683600tnv) playModel2) != null) {
            aweme = interfaceC1683600tnv.getAweme();
        } else {
            aweme = null;
        }
        int i2 = this.LJFF;
        Map<String, String> map2 = config.LJJII;
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder2.appendParam("is_small_window", ProfileManager.VERSION);
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder2.appendParam("small_window_enter_method", str4);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", aid);
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", uid);
        eventMapBuilderNewBuilder2.appendParamIfNotNull("window_size", C1669080tQV.LIZ(Integer.valueOf(i2)));
        eventMapBuilderNewBuilder2.appendParam("small_window_type", "landscape");
        eventMapBuilderNewBuilder2.appendParam(map2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_video_play", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "com.ss.android.ugc.aweme.o.pip.utils.OPiPMobUtil", "mobSmallWindowVideoPlay", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/util/Map;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [X.08LQ, X.08LX, android.view.View, android.view.ViewGroup] */
    @Override // com.ss.android.ugc.aweme.o.pip.OIPiPService
    public final AbstractC1683520tnn LJIJJLI(C1683250tnM config) {
        AbstractC1683520tnn c1683530tno;
        boolean z;
        WindowManager windowManager;
        Application application;
        View viewInvoke;
        Integer numValueOf;
        Integer numValueOf2;
        Float third;
        int iIntValue;
        Triple<Integer, Integer, Float> triple;
        Triple<Integer, Integer, Float> triple2;
        Float third2;
        Integer first;
        Triple<Integer, Integer, Float> triple3;
        Integer second;
        Intrinsics.checkNotNullParameter(config, "config");
        if (LJJIFFI() || C1678910tgM.LIZ() || !AppMonitor.INSTANCE.isAppBackground() || !C11XX.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
            c1683530tno = new C1683530tno();
        } else {
            c1683530tno = new AbstractC1683520tnn() { // from class: X.0tnp
            };
        }
        if (c1683530tno instanceof C1683530tno) {
            return c1683530tno;
        }
        Lazy lazy = OPiPKevaUtil.LIZ;
        OPiPKevaUtil.LIZ().storeLong("pinch_pip_create", SystemClock.elapsedRealtime());
        if (!LJJIFFI()) {
            this.LJI = true;
            this.LIZJ = config;
            final OFloatWindow oFloatWindow = new OFloatWindow(LIZJ(config));
            this.LIZIZ = oFloatWindow;
            C1683430tne c1683430tne = oFloatWindow.LIZ;
            if (c1683430tne.LIZ == null || (((triple = c1683430tne.LJ) == null || (first = triple.getFirst()) == null || first.intValue() <= 0 || (triple3 = c1683430tne.LJ) == null || (second = triple3.getSecond()) == null || second.intValue() <= 0) && ((triple2 = c1683430tne.LJ) == null || (third2 = triple2.getThird()) == null || third2.floatValue() <= 0.0f))) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                new Pair(Boolean.FALSE, 1);
            } else if (!C11XX.LIZ(AppContextManager.INSTANCE.getApplicationContext())) {
                new Pair(Boolean.FALSE, 2);
            } else {
                Object systemService = oFloatWindow.LJFF.getSystemService("window");
                if (systemService instanceof WindowManager) {
                    windowManager = (WindowManager) systemService;
                } else {
                    windowManager = null;
                }
                oFloatWindow.LIZIZ = windowManager;
                if (windowManager == null) {
                    new Pair(Boolean.FALSE, 4);
                } else {
                    oFloatWindow.LJ();
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null && (application = topActivity.getApplication()) != null) {
                        application.registerActivityLifecycleCallbacks(oFloatWindow.LJIIJ);
                        final ?? r1 = new C08LQ(oFloatWindow.LJFF) { // from class: X.08LX
                            @Override // android.view.View
                            public final void onConfigurationChanged(Configuration configuration) {
                                super.onConfigurationChanged(configuration);
                                final OFloatWindow oFloatWindow2 = oFloatWindow;
                                if (oFloatWindow2.LIZJ() && configuration != null) {
                                    oFloatWindow2.LJIILJJIL.postDelayed(new Runnable() { // from class: X.08LY
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            oFloatWindow2.LIZLLL(false);
                                        }
                                    }, 200L);
                                }
                            }

                            @Override // X.C08LQ, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.pip.fl.OFloatWindow$assembleContentView$rootContainer$1", "com_ss_android_ugc_aweme_o_pip_floatwindow_OFloatWindow$assembleContentView$rootContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                        r1.setDragListener(new C08LR(r1) { // from class: X.0tnd
                            public final int LIZ;
                            public final /* synthetic */ C08LX LIZJ;

                            @Override // X.C08LR
                            public final void LIZJ() {
                                this.LIZIZ.LJ();
                            }

                            @Override // X.C08LR
                            public final void LJ() {
                                OFloatWindow oFloatWindow2 = this.LIZIZ;
                                if (oFloatWindow2.LIZ.LJIIIZ) {
                                    oFloatWindow2.LIZLLL(true);
                                }
                            }

                            @Override // X.C08LR
                            public final void onClick() {
                                View.OnClickListener onClickListener = this.LIZIZ.LIZ.LIZLLL;
                                if (onClickListener != null) {
                                    onClickListener.onClick(this.LIZJ);
                                }
                            }

                            {
                                this.LIZJ = r1;
                                this.LIZ = UIUtils.getStatusBarHeight(this.LIZIZ.LJFF);
                            }

                            @Override // X.C08LR
                            public final void LIZ(int i, int i2) {
                                this.LIZIZ.getClass();
                                OFloatWindow oFloatWindow2 = this.LIZIZ;
                                WindowManager.LayoutParams layoutParams = oFloatWindow2.LJ;
                                if (layoutParams == null) {
                                    return;
                                }
                                C1683430tne c1683430tne2 = oFloatWindow2.LIZ;
                                int i3 = c1683430tne2.LJFF;
                                int iMin = layoutParams.x + i;
                                int iMin2 = layoutParams.y + i2;
                                if (!c1683430tne2.LJIIIZ) {
                                    iMin = Math.min(Math.max(iMin, i3), (this.LIZIZ.LJIIIZ - i3) - layoutParams.width);
                                    iMin2 = Math.min(Math.max(iMin2, i3), ((this.LIZIZ.LJIIIIZZ - i3) - layoutParams.height) - this.LIZ);
                                }
                                this.LIZIZ.LJFF(Integer.valueOf(iMin), Integer.valueOf(iMin2));
                            }
                        });
                        Function0<? extends View> function0 = oFloatWindow.LIZ.LIZ;
                        if (function0 != null && (viewInvoke = function0.invoke()) != null) {
                            oFloatWindow.LIZLLL = viewInvoke;
                            r1.addView(viewInvoke);
                            oFloatWindow.LIZJ = r1;
                            ViewTreeObserver viewTreeObserver = r1.getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                viewTreeObserver.addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: X.0tnh
                                    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                                    public final void onWindowDetached() {
                                    }

                                    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                                    public final void onWindowAttached() {
                                        if (PadBaseAbilityServiceKt.getPadBaseAbilityService().isPad()) {
                                            final OFloatWindow oFloatWindow2 = oFloatWindow;
                                            oFloatWindow2.LJIILJJIL.postDelayed(new Runnable() { // from class: X.0tnm
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    oFloatWindow2.LIZLLL(false);
                                                }
                                            }, 200L);
                                        }
                                    }
                                });
                            }
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                            layoutParams.format = 1;
                            layoutParams.flags = 552;
                            if (Build.VERSION.SDK_INT >= 26) {
                                layoutParams.type = 2038;
                            } else {
                                layoutParams.type = 2002;
                            }
                            Triple<Integer, Integer, Float> triple4 = oFloatWindow.LIZ.LJ;
                            if (triple4 != null) {
                                numValueOf = triple4.getFirst();
                            } else {
                                numValueOf = null;
                            }
                            Triple<Integer, Integer, Float> triple5 = oFloatWindow.LIZ.LJ;
                            if (triple5 != null) {
                                numValueOf2 = triple5.getSecond();
                            } else {
                                numValueOf2 = null;
                            }
                            Triple<Integer, Integer, Float> triple6 = oFloatWindow.LIZ.LJ;
                            if (triple6 != null) {
                                third = triple6.getThird();
                            } else {
                                third = null;
                            }
                            if (numValueOf == null || numValueOf2 == null) {
                                if (numValueOf != null && third != null) {
                                    numValueOf2 = Integer.valueOf((int) ((numValueOf.intValue() * 1.0f) / third.floatValue()));
                                } else if (numValueOf2 != null && third != null) {
                                    numValueOf = Integer.valueOf((int) (numValueOf2.intValue() * 1.0f * third.floatValue()));
                                }
                            }
                            int iIntValue2 = CameraPositionSearchWaitTime.DEFAULT;
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = CameraPositionSearchWaitTime.DEFAULT;
                            }
                            layoutParams.width = iIntValue;
                            if (numValueOf2 != null) {
                                iIntValue2 = numValueOf2.intValue();
                            }
                            layoutParams.height = iIntValue2;
                            layoutParams.gravity = 8388659;
                            C1683430tne c1683430tne2 = oFloatWindow.LIZ;
                            Integer num = c1683430tne2.LJI;
                            if (num != null) {
                                layoutParams.x = num.intValue();
                            } else {
                                layoutParams.x = (oFloatWindow.LJIIIZ - layoutParams.width) - c1683430tne2.LJFF;
                            }
                            Integer num2 = oFloatWindow.LIZ.LJII;
                            if (num2 != null) {
                                layoutParams.y = num2.intValue();
                            } else {
                                layoutParams.y = 0;
                            }
                            oFloatWindow.LJ = layoutParams;
                            WindowManager windowManager2 = oFloatWindow.LIZIZ;
                            if (windowManager2 != null) {
                                C08LX c08lx = oFloatWindow.LIZJ;
                                WindowViewHook.onWindowViewAdded(new Object[]{c08lx, layoutParams});
                                windowManager2.addView(c08lx, layoutParams);
                            }
                            oFloatWindow.LJII = true;
                            oFloatWindow.LJIILL = Long.valueOf(SystemClock.elapsedRealtime());
                            Function0<Unit> function02 = oFloatWindow.LIZ.LIZIZ;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            oFloatWindow.LJIILJJIL.sendEmptyMessageDelayed(oFloatWindow.LJIIL, oFloatWindow.LJIIJJI);
                            if (oFloatWindow.LIZ.LJIIL != null) {
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("android.intent.action.SCREEN_ON");
                                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                                intentFilter.addAction("android.intent.action.USER_PRESENT");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(oFloatWindow.LJFF, (BroadcastReceiver) oFloatWindow.LJIJ.getValue(), intentFilter);
                                oFloatWindow.LJIIZILJ = true;
                            }
                            C1683430tne c1683430tne3 = oFloatWindow.LIZ;
                            if (c1683430tne3.LJIIJ) {
                                oFloatWindow.LJIILJJIL.sendEmptyMessageDelayed(oFloatWindow.LJIILIIL, c1683430tne3.LJIIJJI);
                            }
                            new Pair(Boolean.TRUE, 0);
                        } else {
                            new Pair(Boolean.FALSE, 1);
                        }
                    } else {
                        new Pair(Boolean.FALSE, 4);
                    }
                }
            }
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), (C1669110tQY) this.LJIIJ.getValue(), false, 2, null);
        }
        sendEmptyMessage(10);
        return c1683530tno;
    }
}
