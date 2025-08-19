package com.bytedance.android.xr.fusion;

import X.C1541590q6s;
import X.C1791090wbI;
import X.C1814770xDU;
import X.C1817760xIJ;
import X.C1817880xIV;
import X.C1819500xL7;
import X.C1822560xQ3;
import X.C405750Foo;
import X.InterfaceC1296920jkF;
import X.InterfaceC1811220x7l;
import X.InterfaceC1818240xJ5;
import X.InterfaceC1819490xL6;
import X.InterfaceC1822590xQ6;
import Y.ACListenerS61S0100000_24;
import Y.ACListenerS73S0100000_36;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.ab.XrKefuFullScreenDowngradeExp;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.kefu.XrKefuBulletCache;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrDebugUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class AvCallViewDelegateKefuV2 extends IBulletLifeCycle.Base implements InterfaceC1822590xQ6, InterfaceC1296920jkF, InterfaceC1818240xJ5 {
    public final XrAvCallActivity a;
    public final FrameLayout b;
    public final AwemeCallExtraParam.CustomerCallParams c;
    public final boolean d;
    public View e;
    public ViewGroup f;
    public View g;
    public View h;
    public DmtStatusView i;
    public View j;
    public View k;
    public BulletContainerView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f7386m;
    public long n;

    @Override // X.InterfaceC1818240xJ5
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJ(boolean z) {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJI() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final boolean LJIILJJIL() {
        return false;
    }

    @Override // X.InterfaceC1822590xQ6
    public final boolean LJIILL() {
        return false;
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIJJLI(String endReason) {
        Intrinsics.checkNotNullParameter(endReason, "endReason");
    }

    @Override // X.InterfaceC1822590xQ6
    public final IXrFeedShareEventCallback LJJ() {
        return null;
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJI(int i, int i2, Boolean bool, boolean z) {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJJIII() {
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void finish() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onNewIntent(Intent intent) {
    }

    @Override // X.InterfaceC1296920jkF
    public final boolean onPanelSlide(View panel, View leftContentView, float f) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(leftContentView, "leftContentView");
        return false;
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onPause() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onResume() {
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onStop() {
    }

    @Override // X.InterfaceC1296920jkF
    public final boolean onSwipePreCancelConfirm() {
        return false;
    }

    @Override // X.InterfaceC1296920jkF
    public final void onSwipeStateChange(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onWindowFocusChanged(boolean z) {
    }

    public final void LJJIIZI() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DmtStatusView dmtStatusView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = this.e;
        ViewGroup viewGroup2 = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_f);
        } else {
            viewGroup = null;
        }
        this.f = viewGroup;
        View view2 = this.e;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k_i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.e;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.k_g);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view4 = this.e;
        if (view4 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.k_h);
        } else {
            dmtStatusView = null;
        }
        this.i = dmtStatusView;
        View view5 = this.e;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.m7z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view6 = this.e;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.nwp);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view7 = this.e;
        if (view7 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.nwo);
        }
        this.f7386m = viewGroup2;
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onDestroy() {
        if (XrKefuFullScreenDowngradeExp.LIZ()) {
            BulletContainerView bulletContainerView = this.l;
            if (bulletContainerView != null) {
                bulletContainerView.removeLifeCycleListener(this);
                bulletContainerView.setActivityWrapper(null);
                bulletContainerView.release();
            }
        } else if (C1817880xIV.d.containsKey(this.c.getUuid())) {
            BulletContainerView bulletContainerView2 = this.l;
            if (bulletContainerView2 != null) {
                bulletContainerView2.removeLifeCycleListener(this);
                bulletContainerView2.setActivityWrapper(null);
                XrKefuBulletCache.LIZ(bulletContainerView2);
            }
        } else {
            XrKefuBulletCache.LIZIZ();
        }
        EventBusWrapper.unregister(this);
        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
        c1814770xDU.getClass();
        c1814770xDU.d.remove(this);
    }

    @Override // X.InterfaceC1822590xQ6
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFinishCall(C1819500xL7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, AwemeCallExtraParam.CustomerCallParams> map = C1817880xIV.d;
        TypeIntrinsics.asMutableMap(map).remove(this.c.getUuid());
        this.a.finish();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onZoomClick(C405750Foo event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C1814770xDU.f3758Y.LJJIII(this.a, true, (RoundKornerFrameLayout) this.a.findViewById(R.id.root_view), false, true, false, false, new ALambdaS867S0100000_36(this, 115));
        }
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJFF(UpdateAction updateAction, long j) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
    }

    @Override // X.InterfaceC1822590xQ6
    public final void onKeyDown(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public static void LJJIJIIJIL(long j, boolean z) {
        String str;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        eventMapBuilder.appendParam("result", str);
        eventMapBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_customer_service_loading_finish", eventMapBuilder.builder(), "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "logWebLoadFinish", "(ZJ)V", "0");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        View view = this.g;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.h;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        long jElapsedRealtime = 0;
        if (this.n > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        }
        LJJIJIIJIL(jElapsedRealtime, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(com.bytedance.android.xr.fusion.XrAvCallActivity r4, java.lang.String r5) {
        /*
            r3 = this;
            com.bytedance.android.xr.fusion.XrAvCallActivity r1 = r3.a
            java.lang.String r0 = "newAct"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.bytedance.android.xr.business.ab.XrKefuFullScreenDowngradeExp.LIZ()
            if (r0 != 0) goto L4b
            com.bytedance.ies.bullet.ui.common.BulletContainerView r2 = com.bytedance.android.xr.fusion.kefu.XrKefuBulletCache.LIZ
            boolean r0 = r2 instanceof com.bytedance.ies.bullet.ui.common.BulletContainerView
            if (r0 == 0) goto L4b
            if (r2 == 0) goto L4b
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIZ(r2)
            X.C1824850xTk.LIZIZ(r1, r2)
            X.0q6s r1 = new X.0q6s
            r1.<init>(r4)
            X.0wbI r0 = new X.0wbI
            r0.<init>()
            r1.LJFF(r0)
            r2.setActivityWrapper(r1)
            r2.addLifeCycleListener(r2)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIZ(r2)
        L31:
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
            android.view.ViewGroup r0 = r3.f7386m
            if (r0 == 0) goto L41
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L41:
            android.view.ViewGroup r0 = r3.f7386m
            if (r0 == 0) goto L48
            r0.addView(r2)
        L48:
            r3.l = r2
            return
        L4b:
            com.bytedance.ies.bullet.ui.common.BulletContainerView r2 = new com.bytedance.ies.bullet.ui.common.BulletContainerView
            r1 = 0
            r0 = 0
            r2.<init>(r4, r1, r0)
            LJJIJIIJI(r4, r2, r5)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2.LJJIJ(com.bytedance.android.xr.fusion.XrAvCallActivity, java.lang.String):void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        View view2 = this.h;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        long jElapsedRealtime = 0;
        if (this.n > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        }
        LJJIJIIJIL(jElapsedRealtime, false);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_customer_service_loading_fail", new EventMapBuilder().builder(), "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "logWebLoadFailed", "()V", "0");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        DmtStatusView dmtStatusView = this.i;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.i;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this.a));
        }
        DmtStatusView dmtStatusView3 = this.i;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        View view2 = this.h;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.n = SystemClock.elapsedRealtime();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isKefuFullScreenDownGrade->");
        sb.append(XrKefuFullScreenDowngradeExp.LIZ());
        xrRtcLogger.LJI("AvCallViewDelegateKefuV2", StringBuilderCache.release(sb));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("intelligent_customer_service_loading_show", new EventMapBuilder().builder(), "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2", "logWebLoadStart", "()V", "0");
    }

    @Override // X.InterfaceC1822590xQ6
    public final void LJIILLIIL(Intent intent, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1817760xIJ.LIZ();
        try {
            this.b.setAlpha(1.0f);
            this.b.setBackgroundColor(-1);
            this.e = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d451a, this.b);
            this.a.getLifecycle().addObserver(XrtcPreloadHelper.a);
            LJJIIZI();
            View view = this.e;
            if (view != null) {
                view.setBackgroundColor(-1);
            }
            View view2 = this.j;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS73S0100000_36(this, 7));
            }
            View view3 = this.k;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS61S0100000_24(this, 5));
            }
            String strRelease = "";
            if (this.d) {
                StringBuilder sb = StringBuilderCache.get();
                String callPageSchema = this.c.getCallPageSchema();
                if (callPageSchema != null) {
                    strRelease = callPageSchema;
                }
                sb.append(strRelease);
                sb.append("%26is_reload%3D1");
                strRelease = StringBuilderCache.release(sb);
            } else {
                String callPageSchema2 = this.c.getCallPageSchema();
                if (callPageSchema2 != null) {
                    strRelease = callPageSchema2;
                }
            }
            LJJIJ(this.a, strRelease);
            View view4 = this.e;
            if (view4 != null) {
                view4.setBackgroundColor(-1);
            }
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            View view5 = this.e;
            if (view5 != null) {
                TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: com.bytedance.android.xr.fusion.AvCallViewDelegateKefuV2$checkFloatWindow$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
                        AvCallViewDelegateKefuV2 avCallViewDelegateKefuV2 = this.a;
                        c1814770xDU.LJJIII(avCallViewDelegateKefuV2.a, false, (RoundKornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(avCallViewDelegateKefuV2.b, R.id.root_view), false, false, false, false, AFLambdaS334S0000000_36.get$arr$(122));
                    }
                });
            }
            C1814770xDU.f3758Y.LJIJJ(this);
            EventBusWrapper.register(this);
            InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
            XrAvCallActivity activity = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            InterfaceC1811220x7l interfaceC1811220x7l = (InterfaceC1811220x7l) XrHostUtils.LIZLLL.getValue();
            if (interfaceC1811220x7l != null) {
                interfaceC1811220x7l.LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.fus.avc4", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("terminateBeforeRtcInit, ex = ");
            sb2.append(th);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb2), 3);
            XrDebugUtils.LIZIZ(new RuntimeException("[Fatal] onCreate failed", th));
            EnsureManager.ensureNotReachHere(th, "FusionAvCallActivity onCreate exception");
            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
            XrRtcMonitorHelper.LJIL(th.getMessage());
        }
    }

    @Override // X.InterfaceC1818240xJ5
    public final void LJJIIJ(Function0 function0, boolean z, boolean z2) {
        this.a.finish();
    }

    public static void LJJIJIIJI(XrAvCallActivity xrAvCallActivity, BulletContainerView bulletContainerView, String str) {
        if (str == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        if (bulletContainerView != null) {
            C1541590q6s c1541590q6s = new C1541590q6s(xrAvCallActivity);
            c1541590q6s.LJFF(new C1791090wbI());
            bulletContainerView.setActivityWrapper(c1541590q6s);
            bulletContainerView.addLifeCycleListener(bulletContainerView);
            Intrinsics.checkNotNull(uri);
            bulletContainerView.loadUri(uri, new Bundle(), null, null);
            bulletContainerView.setAutoReleasableWhenDetached(false);
        }
    }

    public AvCallViewDelegateKefuV2(XrAvCallActivity activity, FrameLayout activityRootView, AwemeCallExtraParam.CustomerCallParams customerCallParams, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activityRootView, "activityRootView");
        Intrinsics.checkNotNullParameter(customerCallParams, "customerCallParams");
        this.a = activity;
        this.b = activityRootView;
        this.c = customerCallParams;
        this.d = z;
    }
}
