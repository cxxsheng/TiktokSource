package com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl;

import X.C12FX;
import X.C1544500qBZ;
import X.C1881240ywh;
import X.C1881250ywi;
import X.C1881280ywl;
import X.C19766112Fc;
import X.C19766212Fd;
import X.C19766412Ff;
import X.C19768312Fy;
import X.C19768412Fz;
import X.HandlerC19766312Fe;
import X.InterfaceC1314020kBp;
import X.InterfaceC1881260ywj;
import X.InterfaceC19767012Fl;
import X.RunnableC19766912Fk;
import Y.ACallableS67S0300000_39;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainer;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXGroundContainerProvider;
import com.ss.android.ugc.aweme.ad_xplayer_impl.AdXPlayerContainerV2;
import com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.XGroundAdEntrance;
import com.ss.android.ugc.aweme.ad_xplayer_impl.ui.CloudGameAdActivity;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerComplianceView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerCountDownView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadGameView;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class XGroundAdEntrance implements InterfaceC1314020kBp, InterfaceC1881260ywj {
    public final Activity a;
    public final C19766412Ff b;
    public final boolean c;
    public XGroundPlayer d;
    public InterfaceC19767012Fl e;
    public int f;
    public boolean g;
    public final RunnableC19766912Fk h;
    public final Lazy i;
    public C12FX j;
    public FragmentActivity k;
    public final C19766112Fc l;

    @Override // X.InterfaceC1314020kBp
    public final void LIZ() {
        ALog.i("XGroundAdEntrance", "onPageUnselected");
        this.g = false;
    }

    @Override // X.InterfaceC1314020kBp
    public final void LIZJ() {
        ALog.i("XGroundAdEntrance", "release ad model");
        C1881280ywl.LIZ.LIZ = null;
    }

    @Override // X.InterfaceC1314020kBp
    public final void onPageSelected() {
        ALog.i("XGroundAdEntrance", "onPageSelected");
        LIZLLL();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("xplayer_show", C19768312Fy.LIZIZ());
        }
    }

    public final void LIZLLL() {
        AdXPlayerContainerV2 adXPlayerContainerV2;
        AdXGroundContainer adXGroundContainer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindXPlayerContainer, ");
        sb.append(this.b);
        ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb));
        C1881280ywl.LIZ.LIZ = this.b;
        this.e = AdXGroundContainerProvider.LIZJ.getValue().LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("container:");
        sb2.append(this.e);
        ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb2));
        InterfaceC19767012Fl interfaceC19767012Fl = this.e;
        if ((interfaceC19767012Fl instanceof AdXGroundContainer) && (adXGroundContainer = (AdXGroundContainer) interfaceC19767012Fl) != null) {
            adXGroundContainer.f = this.d;
        }
        if ((interfaceC19767012Fl instanceof AdXPlayerContainerV2) && (adXPlayerContainerV2 = (AdXPlayerContainerV2) interfaceC19767012Fl) != null) {
            XGroundPlayer xGroundPlayer = this.d;
            adXPlayerContainerV2.e = xGroundPlayer;
            if (xGroundPlayer != null && xGroundPlayer.isNewAdGame()) {
                C19768412Fz c19768412Fz = adXPlayerContainerV2.w;
                if (c19768412Fz == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVisibleHelper");
                    c19768412Fz = null;
                }
                c19768412Fz.LIZJ = true;
                ImageView imageView = c19768412Fz.LIZLLL;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                c19768412Fz.LIZLLL = null;
                AdXPlayerCountDownView adXPlayerCountDownView = c19768412Fz.LJII;
                if (adXPlayerCountDownView != null) {
                    adXPlayerCountDownView.setVisibility(8);
                }
                c19768412Fz.LJII = null;
                AdXPlayerComplianceView adXPlayerComplianceView = c19768412Fz.LJIIJJI;
                if (adXPlayerComplianceView != null) {
                    adXPlayerComplianceView.setVisibility(8);
                }
                c19768412Fz.LJIIJJI = null;
                AdXPlayerDownloadGameView adXPlayerDownloadGameView = c19768412Fz.LJIILL;
                if (adXPlayerDownloadGameView != null) {
                    adXPlayerDownloadGameView.setVisibility(8);
                }
                c19768412Fz.LJIILL = null;
            }
        }
    }

    @Override // X.InterfaceC1314020kBp
    public final void bind() {
        boolean z;
        String str;
        ALog.i("XGroundAdEntrance", "bind");
        if (this.c) {
            boolean z2 = false;
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.plugin.xground.player")) {
                z = true;
            } else {
                z = false;
            }
            if (NetworkUtils.isNetworkAvailable(this.a) && NetworkUtils.getNetworkType(this.a).getValue() >= NetworkUtils.NetworkType.WIFI.getValue()) {
                z2 = true;
            }
            String creativeId = String.valueOf(this.b.LIZJ);
            String gameId = String.valueOf(this.b.LIZ);
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            if (!z) {
                str = "xplayer_plugin_failed";
            } else {
                str = "xplayer_fallback_failed";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("creative_id", creativeId);
            linkedHashMap.put("game_id", gameId);
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Map(str, linkedHashMap);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceFallback reason: isPluginInstalled: ");
            sb.append(z);
            sb.append(", isNetworkTypeAllowed: ");
            sb.append(z2);
            AdALogHelper.LIZJ("AdXGround", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1314020kBp
    public final void unbind() {
        Looper looper;
        ALog.i("XGroundAdEntrance", "unbind");
        QmiHandler.removeCallbacks2((Handler) this.i.getValue(), this.h);
        LJ(null);
        InterfaceC19767012Fl interfaceC19767012Fl = this.e;
        if (interfaceC19767012Fl != null) {
            interfaceC19767012Fl.release();
        }
        this.e = null;
        this.f = 0;
        AdXPlayerService.Companion.get().clearXPlayerEventListener();
        FragmentActivity fragmentActivity = this.k;
        C12FX c12fx = this.j;
        if (c12fx != null && fragmentActivity != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(fragmentActivity, c12fx);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad_.ut.adx", "unRegisterNetworkReceiver$ad_xplayer_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("AdXPlayerUtils", Log.getStackTraceString(th));
            }
        }
        this.j = null;
        this.k = null;
        C1881250ywi c1881250ywi = C1881240ywh.LIZ;
        c1881250ywi.LIZIZ(this);
        C19766212Fd c19766212Fd = C19766212Fd.i;
        if (c19766212Fd.f) {
            try {
                c19766212Fd.LIZIZ(0L);
                c19766212Fd.e = false;
                HandlerC19766312Fe handlerC19766312Fe = c19766212Fd.b;
                if (handlerC19766312Fe != null) {
                    QmiHandler.removeCallbacksAndMessages2(handlerC19766312Fe, null);
                }
                c1881250ywi.LIZIZ(c19766212Fd);
                HandlerC19766312Fe handlerC19766312Fe2 = c19766212Fd.b;
                if (handlerC19766312Fe2 != null && (looper = handlerC19766312Fe2.getLooper()) != null) {
                    ThreadMethodProxy.quit(looper);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.do.dow16", "rel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c19766212Fd.b = null;
            c19766212Fd.a = null;
            ((CopyOnWriteArrayList) c19766212Fd.d).clear();
            c19766212Fd.e = false;
            c19766212Fd.f = false;
        }
    }

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) {
        Integer numValueOf;
        if (playerEvent != null && (numValueOf = Integer.valueOf(playerEvent.LIZ)) != null && numValueOf.intValue() == 286261252) {
            LJ(new Runnable() { // from class: X.12Fm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AdALogHelper.LJIIIIZZ("XGroundAdEntrance", "RELOAD_GAME");
                    InterfaceC19767012Fl interfaceC19767012Fl = this.a.e;
                    if (interfaceC19767012Fl != null) {
                        interfaceC19767012Fl.release();
                    }
                    XGroundAdEntrance xGroundAdEntrance = this.a;
                    xGroundAdEntrance.e = null;
                    xGroundAdEntrance.LIZIZ(true);
                }
            });
        }
    }

    @Override // X.InterfaceC1314020kBp
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSlideVisibleToUser, visible:");
        sb.append(z);
        ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb));
        if (z) {
            XGroundPlayerService.Companion.getAsync(new XGroundPlayerListener() { // from class: X.12FZ
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerListener
                public final void onFailed(int i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("xground plugin onFailed, code:");
                    sb2.append(i);
                    ALog.i("XGroundAdEntrance", StringBuilderCache.release(sb2));
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerListener
                public final void LIZ(XGroundPlayerService xGroundPlayerService) {
                    Application application;
                    Application application2;
                    Intrinsics.checkNotNullParameter(xGroundPlayerService, "xGroundPlayerService");
                    ALog.i("XGroundAdEntrance", "xground plugin onSuccess");
                    FragmentActivity fragmentActivity = this.LIZ.k;
                    if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
                        ALog.w("XGroundAdEntrance", "last activity finish");
                        FragmentActivity fragmentActivity2 = this.LIZ.k;
                        if (fragmentActivity2 != null) {
                            fragmentActivity2.finish();
                        }
                        this.LIZ.k = null;
                    }
                    Activity activity = this.LIZ.a;
                    if (activity != null && (application2 = activity.getApplication()) != null) {
                        application2.unregisterActivityLifecycleCallbacks(this.LIZ.l);
                    }
                    Activity activity2 = this.LIZ.a;
                    if (activity2 != null && (application = activity2.getApplication()) != null) {
                        application.registerActivityLifecycleCallbacks(this.LIZ.l);
                    }
                    Intent intent = new Intent(this.LIZ.a, (Class<?>) CloudGameAdActivity.class);
                    intent.putExtra("k_i_l", this.LIZ.b.LIZIZ);
                    Activity activity3 = this.LIZ.a;
                    if (activity3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent);
                    }
                    XGroundPlayerService.DefaultImpls.onSlardarEvent$default(XGroundPlayerService.Companion.get(), "xplay_ad_start_activity", null, null, null, 14, null);
                }
            });
            return;
        }
        InterfaceC19767012Fl interfaceC19767012Fl = this.e;
        if (interfaceC19767012Fl != null) {
            interfaceC19767012Fl.G3(false);
        }
        unbind();
    }

    public final void LJ(Runnable runnable) {
        ALog.i("XGroundAdEntrance", "releasePlayer");
        XGroundPlayer xGroundPlayer = this.d;
        if (xGroundPlayer != null) {
            View view = xGroundPlayer.getView();
            if (view.getParent() instanceof ViewGroup) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            Task.callInBackground(new ACallableS67S0300000_39(xGroundPlayer, this, runnable, 0));
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12Fk] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.12Fc] */
    public XGroundAdEntrance(Activity activity, C19766412Ff adModel, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        this.a = activity;
        this.b = adModel;
        this.c = z;
        this.h = new Runnable() { // from class: X.12Fk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XGroundPlayer xGroundPlayer;
                XGroundAdEntrance xGroundAdEntrance = this.a;
                if (xGroundAdEntrance.f >= 30 || ((xGroundPlayer = xGroundAdEntrance.d) != null && xGroundPlayer.isInitialized())) {
                    ALog.i("XGroundAdEntrance", "start visible to User");
                    InterfaceC19767012Fl interfaceC19767012Fl = this.a.e;
                    if (interfaceC19767012Fl != null) {
                        interfaceC19767012Fl.G3(true);
                        return;
                    }
                    return;
                }
                ALog.i("XGroundAdEntrance", "has retry check player status");
                XGroundAdEntrance xGroundAdEntrance2 = this.a;
                xGroundAdEntrance2.f++;
                ((Handler) xGroundAdEntrance2.i.getValue()).postDelayed(this, 1000L);
            }
        };
        this.i = LazyKt__LazyJVMKt.lazy((XGroundAdEntrance$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.XGroundAdEntrance$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XGroundAdEntrance$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        if (z) {
            AdALogHelper.LIZJ("Fallback", "forceFallback jump initPlayerService");
        }
        this.l = new Application.ActivityLifecycleCallbacks() { // from class: X.12Fc
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity2) {
                Application application;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if ((activity2 instanceof CloudGameAdActivity) && (application = activity2.getApplication()) != null) {
                    application.unregisterActivityLifecycleCallbacks(this);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 instanceof CloudGameAdActivity) {
                    this.a.getClass();
                    ALog.i("XGroundAdEntrance", "onStart");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 instanceof CloudGameAdActivity) {
                    this.a.getClass();
                    ALog.i("XGroundAdEntrance", "onStop");
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onActivityPaused(android.app.Activity r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "activity"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    boolean r0 = r6 instanceof com.ss.android.ugc.aweme.ad_xplayer_impl.ui.CloudGameAdActivity
                    if (r0 == 0) goto L4e
                    com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.XGroundAdEntrance r4 = r5.a
                    r4.getClass()
                    java.lang.String r3 = "XGroundAdEntrance"
                    java.lang.String r0 = "onPause"
                    com.ss.android.agilelogger.ALog.i(r3, r0)
                    X.12Fl r0 = r4.e
                    if (r0 == 0) goto L1c
                    r0.onPause()
                L1c:
                    com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer r0 = r4.d
                    r2 = 0
                    if (r0 == 0) goto L4f
                    boolean r1 = r0.isInitialized()
                    r0 = 1
                    if (r1 != r0) goto L4f
                L28:
                    r1 = 0
                    if (r0 == 0) goto L3a
                    com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer r0 = r4.d
                    if (r0 == 0) goto L3a
                    r0.pause()
                    r0.enableAudio(r2)
                    java.lang.String r0 = "XPlayer pause"
                    com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LIZJ(r3, r0)
                L3a:
                    boolean r0 = r6.isFinishing()
                    if (r0 == 0) goto L4e
                    com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.XGroundAdEntrance r0 = r5.a
                    r0.LJ(r1)
                    com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.XGroundAdEntrance r0 = r5.a
                    X.12Fl r0 = r0.e
                    if (r0 == 0) goto L4e
                    r0.close()
                L4e:
                    return
                L4f:
                    r0 = 0
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19766112Fc.onActivityPaused(android.app.Activity):void");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity2) {
                InterfaceC19767012Fl interfaceC19767012Fl;
                XGroundPlayer xGroundPlayer;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 instanceof CloudGameAdActivity) {
                    XGroundAdEntrance xGroundAdEntrance = this.a;
                    xGroundAdEntrance.getClass();
                    ALog.i("XGroundAdEntrance", "onResume");
                    InterfaceC19767012Fl interfaceC19767012Fl2 = xGroundAdEntrance.e;
                    if (interfaceC19767012Fl2 != null) {
                        interfaceC19767012Fl2.onResume();
                    }
                    XGroundPlayer xGroundPlayer2 = xGroundAdEntrance.d;
                    if (xGroundPlayer2 != null && xGroundPlayer2.isInitialized() && (interfaceC19767012Fl = xGroundAdEntrance.e) != null && !interfaceC19767012Fl.Nw() && (xGroundPlayer = xGroundAdEntrance.d) != null) {
                        xGroundPlayer.resume();
                        xGroundPlayer.enableAudio(true);
                        AdALogHelper.LIZJ("XGroundAdEntrance", "XPlayer resume");
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0283 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0128  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0224 A[Catch: all -> 0x0263, TryCatch #1 {all -> 0x0263, blocks: (B:45:0x0197, B:47:0x01a3, B:48:0x01a7, B:50:0x0206, B:52:0x020e, B:56:0x0253, B:55:0x023d, B:54:0x0224), top: B:101:0x0197 }] */
            /* JADX WARN: Type inference failed for: r4v7, types: [X.12FX, android.content.BroadcastReceiver] */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onActivityCreated(android.app.Activity r26, android.os.Bundle r27) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 939
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19766112Fc.onActivityCreated(android.app.Activity, android.os.Bundle):void");
            }
        };
    }
}
