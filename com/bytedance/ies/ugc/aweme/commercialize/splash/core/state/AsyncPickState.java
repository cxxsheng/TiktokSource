package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.C1007470cDO;
import X.C1259950imc;
import X.C1279030jHO;
import X.C18MI;
import X.C18NE;
import X.C18NF;
import X.C18NG;
import X.C18NI;
import X.C18T0;
import X.C18TJ;
import X.C18U6;
import X.C18U7;
import X.C18UB;
import X.C18UC;
import X.C18UD;
import X.C18UI;
import X.C18UK;
import X.C18UY;
import X.C18V1;
import X.C18VE;
import X.C18VJ;
import X.C19893412ll;
import X.C19909912oQ;
import X.C21288018Cl;
import X.C21335318Uq;
import X.C21426618mT;
import X.C934830aKE;
import X.C997103oM;
import X.InterfaceC21333718Ua;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.DependProvider;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AsyncPickState;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.LiveStateChecker;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.interceptor.SplashAdInterceptorManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.ies.ugc.aweme.commercialize.splash.monitor.SplashAdBootMonitorTask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ad.splash.api.SplashLiveEnum;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor;
import com.ss.android.ad.splash.monitor.OriginSplashBootMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS76S0010000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public final class AsyncPickState extends C18UC {
    public final LiveStateChecker LJIIJJI;
    public final Lazy LJIIL;
    public final C18UB LJIILIIL;
    public final long LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public long LJIIZILJ;

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final String LJIILIIL() {
        return "AsyncPickState";
    }

    @Override // X.C18UC, X.C18VH
    public final void LIZIZ() {
        SplashAdLogger.PICK.i("AsyncPickState", "onFragmentCreate change to Insert State");
        LJJII();
    }

    public final void LJIJJ() {
        this.LJ.LJI(new C18V1("pickFallback", (Integer) null, 6));
    }

    public final void LJIJ() {
        C18VJ c18vjLIZ;
        if (!this.LJIILL) {
            this.LJIILL = true;
            SplashAdLogger.PICK.i("AsyncPickState", "addLoadMaskAndInterceptPlay");
            DependProvider dependProviderLJIIJJI = LJIIJJI();
            if (dependProviderLJIIJJI != null && (c18vjLIZ = dependProviderLJIIJJI.LIZ()) != null) {
                c18vjLIZ.LIZ();
            }
        }
    }

    public final void LJIJJLI() {
        this.LIZJ.getClass();
        C21335318Uq.LIZ(false);
        NormalSplashAdBootMonitor.LIZ(false);
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new SplashAdBootMonitorTask());
        transaction.commit();
        OriginSplashBootMonitor.LIZ(false);
        C18UY.LJIIJ();
    }

    public final void LJJII() {
        C18UK c18uk = this.LIZJ.LIZIZ;
        if (c18uk.LJFF) {
            SplashAdLogger.PICK.i("AsyncPickState", "tryInsert has normal splash ad");
            return;
        }
        C1279030jHO c1279030jHO = this.LIZLLL;
        if (!c1279030jHO.LIZLLL) {
            SplashAdLogger.PICK.i("AsyncPickState", "tryInsert fragment not created");
            return;
        }
        if (!c1279030jHO.LJ) {
            SplashAdLogger.PICK.i("AsyncPickState", "tryInsert activity not resumed");
        } else if (c18uk.LIZ()) {
            SplashAdLogger.PICK.i("AsyncPickState", "tryInsert no topview id");
            this.LJ.LJII();
        }
    }

    @Override // X.C18UC, X.C18VH
    public final void onActivityResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SplashAdLogger.PICK.i("AsyncPickState", "onResume change to Insert State");
        LJJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.18UB] */
    public AsyncPickState(C18VE provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJIIJJI = new LiveStateChecker();
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(57));
        this.LJIILIIL = new Runnable() { // from class: X.18UB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIZ.name();
                SplashAdLogger.PICK.i("AsyncPickState", "realtime_pick_timeout");
                this.a.LJIJJLI();
                this.a.getClass();
                AsyncPickState.LJIJI(-1);
                this.a.LJIJJ();
            }
        };
        long longValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        try {
            longValue = SettingsManager.getInstance().getLongValue("splash_ad_realtime_timeout", ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ab.spl58", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LJIILJJIL = longValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(int r5) {
        /*
            java.lang.String r3 = "AsyncPickState"
            r4 = 1
            if (r5 != r4) goto L42
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashAdService()
            io.reactivex.subjects.BehaviorSubject r1 = r0.LJJIJ()
            com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType.DEFAULT
            r1.onNext(r0)
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger r1 = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.PICK
            java.lang.String r0 = "tryStartSplashAdActivity(), post DEFAULT"
            r1.i(r3, r0)
        L19:
            X.C18UY.LJIIIZ()
        L1c:
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger r2 = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.PICK
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "挑选结束，是否是品牌普通开屏 "
            r1.append(r0)
            if (r5 != 0) goto L40
            r0 = 1
        L2a:
            r1.append(r0)
            java.lang.String r0 = " ,是否有topView "
            r1.append(r0)
            if (r5 == r4) goto L35
            r4 = 0
        L35:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r3, r0)
            return
        L40:
            r0 = 0
            goto L2a
        L42:
            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashAdService r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashAdService()
            io.reactivex.subjects.BehaviorSubject r1 = r0.LJJIJ()
            com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType.NO_RESULT
            r1.onNext(r0)
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger r1 = com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.PICK
            java.lang.String r0 = "tryStartSplashAdActivity(), post NO_RESULT"
            r1.i(r3, r0)
            r0 = -1
            if (r5 == r0) goto L1c
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AsyncPickState.LJIJI(int):void");
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILL(C18UI bundle) {
        WeakReference<Activity> weakReference;
        Activity activity;
        C18NI c18ni;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C18TJ.LIZLLL = this.LIZJ.LIZIZ.LIZIZ;
        C18TJ.LJI = true;
        C18TJ.LIZ = "";
        C18TJ.LIZIZ = -1;
        C18TJ.LJFF = -1;
        C18TJ.LIZJ = -2;
        C18TJ.LJII = false;
        C18TJ.LJIIIIZZ = false;
        C18NF.LIZIZ = true;
        C18NG c18ng = C18NE.LIZ;
        if (c18ng != null && (c18ni = c18ng.LIZ) != null) {
            c18ni.LIZIZ = true;
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        splashAdLogger.i("AsyncPickState", "tryPick");
        WeakReference<Activity> weakReference2 = this.LIZLLL.LJII;
        Activity applicationContext = null;
        if ((weakReference2 == null || (applicationContext = weakReference2.get()) == null) && !this.LIZLLL.LIZIZ) {
            EnsureManager.ensureNotReachHere("splash_apm_activity_null");
        }
        C1279030jHO c1279030jHO = this.LIZLLL;
        if (c1279030jHO.LIZIZ) {
            WeakReference<Activity> weakReference3 = c1279030jHO.LJIIIIZZ;
            if (weakReference3 != null && (activity = weakReference3.get()) != null) {
                applicationContext = activity;
            } else if (applicationContext == null) {
                splashAdLogger.e("AsyncPickState", "activity is null");
                C18TJ.LJFF("activity_null", false);
                EnsureManager.ensureNotReachHere("splash_apm_activity_null_v2");
                this.LJ.LIZ(0);
                return;
            }
            C18UK c18uk = this.LIZJ.LIZIZ;
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LIZLLL("method_splash_try_show_ad_duration", false);
            splashAdLogger.i("AsyncPickState", "抖音从onCreateBefore触发pick");
            boolean zLJJI = LJJI(1, applicationContext);
            c1259950imc.LJI("method_splash_try_show_ad_duration", false);
            c18uk.LJIIJJI = zLJJI;
            return;
        }
        if (applicationContext == null && ((weakReference = c1279030jHO.LJIIIIZZ) == null || (applicationContext = weakReference.get()) == null)) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        this.LIZJ.LIZIZ.LJIIJJI = LJJI(2, applicationContext);
    }

    public final void LJJIFFI(C18U6 c18u6) {
        String str;
        String str2;
        String str3;
        this.LIZJ.LIZIZ.LJIIL = c18u6;
        if (TopViewFeedModuleDelayOpt.LIZLLL().LIZJ() > 0) {
            this.LIZJ.LIZIZ.LJIILJJIL = SplashAdDataManagerSelector.LIZ.LJIILIIL(c18u6.LIZJ, false);
        }
        this.LIZJ.getClass();
        C21335318Uq.LIZ(true);
        String str4 = c18u6.LIZJ;
        MobTracePoint.Mob mob = MobTracePoint.Mob.PICK_SUCCESS;
        C18NE.LIZ(new MobTracePoint(mob));
        if (str4 == null) {
            str = "";
        } else {
            str = str4;
        }
        C18NF.LIZ(str, new MobTracePoint(mob));
        if (str4 == null) {
            str2 = "";
        } else {
            str2 = str4;
        }
        C18NF.LIZ(str2, new C19893412ll("first_frame"));
        if (str4 == null) {
            str3 = "";
        } else {
            str3 = str4;
        }
        C18NF.LIZIZ(str3, new C18MI("Async", 10503));
        SplashAdDataManagerSelector splashAdDataManagerSelector = SplashAdDataManagerSelector.LIZ;
        if (str4 == null) {
            str4 = "";
        }
        C18TJ.LJII(splashAdDataManagerSelector.LJIIIZ(str4));
        OriginSplashBootMonitor.LIZ(true);
        NormalSplashAdBootMonitor.LIZ(false);
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new SplashAdBootMonitorTask());
        transaction.commit();
        LJJII();
    }

    @Override // X.C18UC, com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AbsSplashState
    public final void LJIILLIIL(SplashStateMachine.SplashState toStateName, long j) {
        Intrinsics.checkNotNullParameter(toStateName, "toStateName");
        super.LJIILLIIL(toStateName, j);
        ThreadUtils.LIZ(this.LJIILIIL);
        this.LJIILLIIL = false;
    }

    public final void LJJ(int i, int i2) {
        if (!this.LJIILLIIL) {
            C18NE.LIZ(new C21288018Cl("bpd", Long.valueOf(System.currentTimeMillis() - this.LJIIZILJ)));
            C18NE.LIZ(new C21288018Cl("bst", Integer.valueOf(i)));
            C18NE.LIZ(new C21288018Cl("bpet", Integer.valueOf(i2)));
            this.LJIILLIIL = true;
        }
    }

    public final void LJIL(Context context, C18U6 c18u6) {
        Activity activity;
        C18UK c18uk = this.LIZJ.LIZIZ;
        c18uk.LJFF = true;
        c18uk.LJIIL = c18u6;
        C21335318Uq.LIZ(true);
        C18NE.LIZ(new MobTracePoint(MobTracePoint.Mob.PICK_SUCCESS));
        String simpleName = "";
        C18NF.LIZIZ("", new C18MI("Async", 10503));
        NormalSplashAdBootMonitor.LIZ(true);
        C18UY.LJIIJ();
        OriginSplashBootMonitor.LIZ(false);
        SplashAdServices.LJ().LJI();
        C1279030jHO c1279030jHO = this.LIZLLL;
        boolean z = c1279030jHO.LIZIZ;
        WeakReference<Activity> weakReference = c1279030jHO.LJII;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            simpleName = activity.getClass().getSimpleName();
        }
        C934830aKE.LIZ(simpleName, z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ.LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.18U9] */
    public final boolean LJJI(int i, final Context context) {
        boolean z;
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        splashAdLogger.i("AsyncPickState", "start");
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZJ.LIZIZ.LJ) {
            C18TJ.LJFF("splash_showing", false);
            splashAdLogger.i("AsyncPickState", "preCheck isSplashShowing");
        } else {
            Map<String, C18T0> map = SplashAdInterceptorManager.LIZ;
            if (!SplashAdInterceptorManager.LJFF(z, context, new ALambdaS76S0010000_44(z, 0))) {
                C18U7 c18u7 = NormalSplashAdBootMonitor.LIZ;
                c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_pre_pick_duration");
                c18u7.LIZ(SystemClock.uptimeMillis(), "splash_pick_model_duration");
                C18U7 c18u72 = OriginSplashBootMonitor.LIZ;
                c18u72.LIZJ(SystemClock.uptimeMillis(), "splash_pre_pick_duration");
                c18u72.LIZ(SystemClock.uptimeMillis(), "splash_pick_model_duration");
                this.LJIIZILJ = System.currentTimeMillis();
                this.LJIILL = false;
                final boolean z2 = this.LIZLLL.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPick isColdStart:");
                sb.append(z2);
                splashAdLogger.i("AsyncPickState", StringBuilderCache.release(sb));
                C21426618mT.LIZ("品牌开屏", "开始触发挑选广告");
                if (C19909912oQ.LIZ) {
                    C19909912oQ.LJIIJJI = System.currentTimeMillis();
                }
                C1007470cDO c1007470cDO = new C1007470cDO();
                c1007470cDO.LJFF("method", "shouldShowSplashAd");
                c1007470cDO.LJFF("stage", "return true");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("test_for_stock", c1007470cDO.LIZ, "com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AsyncPickState", "com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.AsyncPickState", "startPick", "(Landroid/content/Context;)Z", "0");
                this.LIZJ.LIZIZ.LIZLLL = true;
                if (!z2) {
                    SplashAdRealtimeHelper.LJ();
                }
                ThreadUtils.LIZJ(this.LJIILJJIL, this.LJIILIIL);
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = -2;
                C18NE.LIZ(new MobTracePoint(MobTracePoint.Mob.PICK_ENTRY));
                C18NE.LIZ(new C19893412ll("pick_to_mask"));
                ((C18UD) this.LJIIL.getValue()).LJFF(new InterfaceC21333718Ua() { // from class: X.18U9
                    @Override // X.InterfaceC21333718Ua
                    public final void LIZ(InterfaceC1569450qpo interfaceC1569450qpo) {
                        int i2;
                        String string;
                        final C18U6 c18u6LIZ = C934510aJi.LIZ(interfaceC1569450qpo, z2, true);
                        Ref.IntRef intRef2 = intRef;
                        int i3 = 0;
                        if (c18u6LIZ.LJIIIZ) {
                            i2 = 0;
                        } else if (c18u6LIZ.LJIIJ) {
                            i2 = 1;
                        } else {
                            i2 = -1;
                        }
                        intRef2.element = i2;
                        this.LJJ(i2, 1);
                        boolean z3 = z2;
                        Map<String, C18YD> map2 = RealtimeSplashRequestOptHelper.LIZ;
                        if (z3 && interfaceC1569450qpo != null && (string = Long.valueOf(interfaceC1569450qpo.getId()).toString()) != null) {
                            if (((ArrayList) RealtimeSplashRequestOptHelper.LJFF).contains(string)) {
                                i3 = 1;
                            } else if (((ArrayList) RealtimeSplashRequestOptHelper.LJI).contains(string)) {
                                i3 = 2;
                            }
                            C18NE.LIZ(new C21288218Cn("opt_cache_type", Integer.valueOf(i3)));
                        }
                        if (!this.LJFF) {
                            SplashAdLogger splashAdLogger2 = SplashAdLogger.PICK;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("RealtimeCallback: not available:");
                            sb2.append(intRef.element);
                            splashAdLogger2.i("AsyncPickState", StringBuilderCache.release(sb2));
                            return;
                        }
                        SplashAdLogger splashAdLogger3 = SplashAdLogger.PICK;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("RealtimeCallback: splashType:");
                        sb3.append(intRef.element);
                        splashAdLogger3.i("AsyncPickState", StringBuilderCache.release(sb3));
                        if (interfaceC1569450qpo != null) {
                            C18NE.LIZJ(C18TQ.LIZIZ(interfaceC1569450qpo, z2, true));
                        }
                        final AsyncPickState asyncPickState = this;
                        final Context context2 = context;
                        asyncPickState.getClass();
                        if (c18u6LIZ.LJIIIZ) {
                            asyncPickState.LJIJ();
                            LiveStateChecker liveStateChecker = asyncPickState.LJIIJJI;
                            InterfaceC934490aJg interfaceC934490aJg = new InterfaceC934490aJg() { // from class: X.18UU
                                @Override // X.InterfaceC934490aJg
                                public final void onFallback() {
                                    asyncPickState.LJIL(context2, c18u6LIZ);
                                    asyncPickState.getClass();
                                    AsyncPickState.LJIJI(0);
                                }

                                @Override // X.InterfaceC934490aJg
                                public final void LIZ(C934460aJd liveState) {
                                    Intrinsics.checkNotNullParameter(liveState, "liveState");
                                    if (liveState.LIZIZ()) {
                                        if (liveState.LIZ()) {
                                            SplashAdLogger.PICK.i("AsyncPickState", "直播间开播");
                                            InterfaceC1569450qpo interfaceC1569450qpo2 = c18u6LIZ.LJIILLIIL;
                                            if (interfaceC1569450qpo2 != null) {
                                                interfaceC1569450qpo2.LJJIIJ(SplashLiveEnum.LIVE_STATUS_LIVING);
                                            }
                                        } else {
                                            SplashAdLogger.PICK.i("AsyncPickState", "直播间未开播");
                                            InterfaceC1569450qpo interfaceC1569450qpo3 = c18u6LIZ.LJIILLIIL;
                                            if (interfaceC1569450qpo3 != null) {
                                                interfaceC1569450qpo3.LJJIIJ(SplashLiveEnum.LIVE_STATUS_CLOSED);
                                            }
                                        }
                                    } else {
                                        SplashAdLogger splashAdLogger4 = SplashAdLogger.PICK;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("请求异常：");
                                        sb4.append(liveState.LIZIZ);
                                        splashAdLogger4.i(StringBuilderCache.release(sb4));
                                    }
                                    asyncPickState.LJIL(context2, c18u6LIZ);
                                    asyncPickState.getClass();
                                    AsyncPickState.LJIJI(0);
                                    C18UY.LJI(c18u6LIZ, liveState);
                                }
                            };
                            liveStateChecker.getClass();
                            LiveStateChecker.LIZIZ(c18u6LIZ, interfaceC934490aJg);
                        } else if (c18u6LIZ.LJIIJ) {
                            asyncPickState.LJIJ();
                            LiveStateChecker liveStateChecker2 = asyncPickState.LJIIJJI;
                            InterfaceC934490aJg interfaceC934490aJg2 = new InterfaceC934490aJg(context2, c18u6LIZ) { // from class: X.18UW
                                public final /* synthetic */ C18U6 LIZIZ;

                                @Override // X.InterfaceC934490aJg
                                public final void onFallback() {
                                    this.LIZ.LJJIFFI(this.LIZIZ);
                                    this.LIZ.getClass();
                                    AsyncPickState.LJIJI(1);
                                }

                                @Override // X.InterfaceC934490aJg
                                public final void LIZ(C934460aJd liveState) {
                                    long jLongValue;
                                    Intrinsics.checkNotNullParameter(liveState, "liveState");
                                    if (liveState.LIZIZ()) {
                                        this.LIZIZ.LJIIL = true;
                                        if (liveState.LIZ()) {
                                            SplashAdLogger.PICK.i("直播间开播");
                                            C18U6 c18u6 = this.LIZIZ;
                                            Long l = liveState.LIZ;
                                            if (l != null) {
                                                jLongValue = l.longValue();
                                            } else {
                                                jLongValue = 0;
                                            }
                                            c18u6.LJIILIIL = jLongValue;
                                            InterfaceC1569450qpo interfaceC1569450qpo2 = this.LIZIZ.LJIILLIIL;
                                            if (interfaceC1569450qpo2 != null) {
                                                interfaceC1569450qpo2.LJJIIJ(SplashLiveEnum.LIVE_STATUS_LIVING);
                                            }
                                        } else {
                                            SplashAdLogger.PICK.i("直播间未开播");
                                            InterfaceC1569450qpo interfaceC1569450qpo3 = this.LIZIZ.LJIILLIIL;
                                            if (interfaceC1569450qpo3 != null) {
                                                interfaceC1569450qpo3.LJJIIJ(SplashLiveEnum.LIVE_STATUS_CLOSED);
                                            }
                                        }
                                    } else {
                                        SplashAdLogger splashAdLogger4 = SplashAdLogger.PICK;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("请求异常：");
                                        sb4.append(liveState.LIZIZ);
                                        splashAdLogger4.i(StringBuilderCache.release(sb4));
                                    }
                                    this.LIZ.LJJIFFI(this.LIZIZ);
                                    this.LIZ.getClass();
                                    AsyncPickState.LJIJI(1);
                                    C18UY.LJI(this.LIZIZ, liveState);
                                }

                                {
                                    this.LIZIZ = c18u6LIZ;
                                }
                            };
                            liveStateChecker2.getClass();
                            LiveStateChecker.LIZIZ(c18u6LIZ, interfaceC934490aJg2);
                        } else {
                            C18NE.LIZ(new C18MI("SDK", 10500));
                            C18NF.LIZIZ("", new C18MI("Async", 10503));
                            asyncPickState.LJIJJLI();
                            AsyncPickState.LJIJI(-1);
                            asyncPickState.LJIJJ();
                        }
                        ThreadUtils.LIZ(this.LJIILIIL);
                    }
                });
                if (!z2) {
                    SplashAdRealtimeManager.LJII();
                }
                LJJ(intRef.element, 0);
                int i2 = intRef.element;
                if (i2 == -2) {
                    LJIJ();
                    return false;
                }
                if (i2 == 0) {
                    return true;
                }
                return false;
            }
        }
        LJIJJ();
        return false;
    }
}
