package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C039G;
import X.C0O4K;
import X.C1259950imc;
import X.C1269700j2L;
import X.C1269730j2O;
import X.C14JV;
import X.C2209211BRs;
import X.C464040I1n;
import X.C997103oM;
import X.InterfaceC1009270cGI;
import X.InterfaceC1147250fqq;
import X.InterfaceC1259980imf;
import Y.ARunnableS155S0000000_27;
import android.os.Bundle;
import android.os.Process;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.experiment.ColdBootViewGCExperiment;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MAColdBootLoggerComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(6);
        a = arrayList;
        arrayList.add(new C0O4K(101, -90, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, -90, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(103, -90, State.BEFORE_SUPER_ON_RESUME, false, "beforeSuperOnResume"));
        arrayList.add(new C0O4K(104, -90, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(105, -90, State.ON_WINDOW_FOCUS_CHANGED, false, "onWindowFocusChanged"));
        arrayList.add(new C0O4K(106, 0, State.ON_WINDOW_FOCUS_CHANGED_END, false, "onWindowFocusChangedEnd"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAColdBootLoggerComponent";
    }

    public final String LLFZ(String str) {
        int iJ6;
        InterfaceC1009270cGI interfaceC1009270cGI;
        String strLIZJ = C2209211BRs.LIZ(getActivity()).d.LIZJ(str);
        if (strLIZJ != null) {
            String strLLFZ = LLFZ(strLIZJ);
            if (strLLFZ != null) {
                strLIZJ = strLLFZ;
            }
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, "IFeedListType.XTAB")) {
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            FragmentActivity activity = getActivity();
            companion.getClass();
            ActivityResultCaller activityResultCallerLIZ = IMFPageAbility.Companion.LIZ(activity);
            if ((activityResultCallerLIZ instanceof InterfaceC1009270cGI) && (interfaceC1009270cGI = (InterfaceC1009270cGI) activityResultCallerLIZ) != null) {
                iJ6 = interfaceC1009270cGI.j6();
            } else {
                iJ6 = -1;
            }
            String str2 = (String) ((HashMap) InterfaceC1147250fqq.LIZ).get(Integer.valueOf(iJ6));
            if (str2 == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xTab-");
                sb.append(iJ6);
                return StringBuilderCache.release(sb);
            }
            return str2;
        }
        return strLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) throws Throwable {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJIJI = Lego.INSTANCE.isColdBoot();
            c1259950imc.LJIJJ = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            return;
        }
        if (i == 102) {
            C997103oM.LIZ.LJIILJJIL = System.currentTimeMillis();
            return;
        }
        if (i == 103) {
            C997103oM.LIZ.LJIILL = System.currentTimeMillis();
            return;
        }
        if (i == 104) {
            long jLongValue = ((Number) ColdBootViewGCExperiment.LIZ.getValue()).longValue();
            if (jLongValue >= 0 && C1269700j2L.LIZ.compareAndSet(0, 1)) {
                Jato.startBlockGc("cold_boot_view");
                ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0j2K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C1269700j2L.LIZ.compareAndSet(1, 2)) {
                            Jato.stopBlockGc("cold_boot_view");
                        }
                    }
                }, jLongValue, TimeUnit.MILLISECONDS);
            }
            C997103oM.LIZ.LJIILLIIL = System.currentTimeMillis();
            return;
        }
        if (i == 105) {
            if (bundle != null && bundle.getBoolean("onWindowFocusChanged_hasFocus")) {
                if (C1269700j2L.LIZ.compareAndSet(1, 2)) {
                    Jato.stopBlockGc("cold_boot_view");
                }
                C1259950imc c1259950imc2 = C997103oM.LIZ;
                c1259950imc2.LJI("cold_boot_main_measure_to_focus", false);
                c1259950imc2.LJI("cold_boot_main_resume_to_focus", true);
                if (c1259950imc2.LJ) {
                    c1259950imc2.LJI("main_page_fragment_create_to_focus", false);
                    c1259950imc2.LJI("main_fragment_resume_to_focus", false);
                }
                c1259950imc2.LIZLLL("cold_boot_main_focus_duration", true);
                if ((C464040I1n.LIZ & 256) != 0) {
                    try {
                        Process.setThreadPriority(Process.myPid(), -20);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.AnrMainThreadOptV2", "focusThreadPriority", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                SlowLaunchTracer.LIZIZ.LIZ();
                return;
            }
            return;
        }
        if (i == 106) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIIL(32);
            if (bundle != null && bundle.getBoolean("onWindowFocusChanged_hasFocus")) {
                if (!C14JV.n) {
                    C1259950imc c1259950imc3 = C997103oM.LIZ;
                    if (c1259950imc3.LJ) {
                        C14JV.n = true;
                        c1259950imc3.LJ(C14JV.f4150m, "wait_sp_load");
                    }
                }
                C1259950imc c1259950imc4 = C997103oM.LIZ;
                c1259950imc4.LJI("app_start_to_main_focus", true);
                c1259950imc4.LJI("cold_boot_main_focus_duration", true);
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "report_log_by_landing_tab", 31744, false);
                String strLLFZ = LLFZ("page_feed");
                if (strLLFZ == null) {
                    strLLFZ = "unknown";
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
                if (Intrinsics.areEqual(strLLFZ, "unknown") && SurfaceSnapShotService.INSTANCE.isV3Enable() && SurfaceSnapShotAB.LIZ().getColdBootMobFix()) {
                    strLLFZ = "IFeedListType.RECOMMEND";
                }
                if (zBooleanValue && Intrinsics.areEqual("HUBBLE", strLLFZ)) {
                    if (c1259950imc4.LJ) {
                        c1259950imc4.LJIL.LIZ.add(new InterfaceC1259980imf() { // from class: X.0j2M
                            @Override // X.InterfaceC1259980imf
                            public final boolean LIZ() {
                                return false;
                            }
                        });
                    }
                    c1259950imc4.LIZIZ("cold_boot_landing_tab", strLLFZ);
                    if (!C1259950imc.LJJIIZI && c1259950imc4.LJIIJ("feed_total")) {
                        c1259950imc4.LJIILIIL();
                        C1259950imc.LJJIIZI = true;
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            callScope2.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope2.getCallResult();
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual("IFeedListType.RECOMMEND", strLLFZ)) {
                    c1259950imc4.LIZIZ("cold_boot_landing_tab", strLLFZ);
                    return;
                }
                if (booleanValue) {
                    if (c1259950imc4.LJ) {
                        c1259950imc4.LJIL.LIZ.add(new InterfaceC1259980imf() { // from class: X.0j2N
                            @Override // X.InterfaceC1259980imf
                            public final boolean LIZ() {
                                return false;
                            }
                        });
                    }
                    c1259950imc4.LIZIZ("cold_boot_landing_tab", strLLFZ);
                    if (!C1269730j2O.LIZ) {
                        return;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "Reporter_autoReport");
                    transmitHandler.postDelayed(new ARunnableS155S0000000_27(0), 5000L);
                    return;
                }
                if (zBooleanValue) {
                    if (Intrinsics.areEqual("IFeedListType.HOME_PAGE_MEDIUM_VIDEO", strLLFZ)) {
                        c1259950imc4.LIZIZ("cold_boot_landing_tab", strLLFZ);
                        return;
                    } else if (Intrinsics.areEqual("MALL", strLLFZ)) {
                        c1259950imc4.LIZIZ("cold_boot_landing_tab", strLLFZ);
                        return;
                    }
                }
                c1259950imc4.LJ = false;
                return;
            }
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                CallResult callResult = callScope3.getCallResult();
                C997103oM.LIZ.LJ = false;
                callResult.value = Unit.INSTANCE;
            }
            callScope3.getCallResult();
        }
    }
}
