package com.ss.android.ugc.aweme.statistic;

import X.AbstractC21677119lm;
import X.C00CP;
import X.C01E2;
import X.C02HD;
import X.C1105300elB;
import X.C1160960gCx;
import X.C21674919lQ;
import X.C21676819lj;
import X.C339401Dh;
import X.C937170aO0;
import X.InterfaceC21684919n2;
import Y.ACallableS428S0100000_41;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.log.RawURLGetter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.CustomHeaderAddIpStrSetting;
import com.ss.android.ugc.aweme.experiment.InitApplogOptExperiment;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class StatisticLoggerIniterKt {
    /* JADX WARN: Type inference failed for: r4v1, types: [X.19ln] */
    public static final void LIZ(final Application application) {
        boolean z;
        Intrinsics.checkNotNullParameter(application, "application");
        try {
            if (((Boolean) C339401Dh.LIZ.getValue()).booleanValue()) {
                LIZIZ(application);
            } else {
                Task.callInBackground(new ACallableS428S0100000_41(application, 14));
            }
            BehaviorSubject<ConfigUpdateEvent> behaviorSubject = C21676819lj.LIZ;
            ?? r4 = new AbstractC21677119lm(application) { // from class: X.19ln
                @Override // X.AbstractC21677119lm
                public final void LIZIZ() {
                    C1221690hmu.LIZ.getClass();
                }

                @Override // X.AbstractC21677119lm
                public final boolean LIZ() {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - C21677319lo.LIZIZ > ((Number) C01KJ.LIZ.getValue()).intValue()) {
                        C21677319lo.LIZ = !C937170aO0.LIZIZ().getBoolean("disable_app_log_frequency_control", false);
                        C21677319lo.LIZIZ = jElapsedRealtime;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DisableLogFrequencyControlExperiment: get from AB: ");
                        sb.append(C21677319lo.LIZ);
                        StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DisableLogFrequencyControlExperiment: get from CACHE: ");
                        sb2.append(C21677319lo.LIZ);
                        StringBuilderCache.release(sb2);
                    }
                    return C21677319lo.LIZ;
                }
            };
            C21674919lQ c21674919lQ = new C21674919lQ();
            if (InitApplogOptExperiment.LIZ() == 1) {
                z = true;
            } else {
                z = false;
            }
            C21676819lj.LIZ(r4, c21674919lQ, z);
            if (ToolUtils.isMainProcess(application) && C937170aO0.LIZIZ().getInt("turn_on_android_tracker_tracer", 0) == 1) {
                Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith(new Continuation() { // from class: X.02fY
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        try {
                            AppContextManager.INSTANCE.getApplicationContext();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.StatisticLoggerIniterKt$initStatisticLogger$3", "the2", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            ALog.i("initStatisticLogger", "initStatisticLogger() 端上AppLog初始化完成，调用通知激励SDK LuckyServiceSDK.onAppLogReady()");
            C1160960gCx c1160960gCx = C1160960gCx.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAppLogReady() called; isAppLogInit = ");
            sb.append(C1160960gCx.LIZIZ);
            ALog.i("AppLogCacheManager", StringBuilderCache.release(sb));
            if (!C1160960gCx.LIZIZ) {
                C1160960gCx.LIZIZ = true;
                C1160960gCx.LIZIZ();
                c1160960gCx.LJ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sta4.sta58", "insta18log1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void LIZIZ(Application application) {
        int iIntValue;
        Integer orNull;
        Integer orNull2;
        Intrinsics.checkNotNullParameter(application, "application");
        Bundle bundle = new Bundle();
        if (ToolUtils.isMainProcess(application)) {
            bundle.putString("web_ua", RawURLGetter.LIZ());
            bundle.putInt("is_android_pad", PadCommonServiceImpl.LIZJ().isPad() ? 1 : 0);
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            boolean zIsFoldDevice = iFoldCommonServiceDelegate.isFoldDevice();
            bundle.putInt("is_android_fold", zIsFoldDevice ? 1 : 0);
            if (zIsFoldDevice && !((Boolean) C01E2.LIZ.getValue()).booleanValue()) {
                bundle.putString("fold_type", String.valueOf(iFoldCommonServiceDelegate.getFoldType()));
                int[] iArrLIZLLL = iFoldCommonServiceDelegate.LIZLLL();
                int iIntValue2 = 0;
                if (iArrLIZLLL != null && (orNull2 = ArraysKt___ArraysKt.getOrNull(iArrLIZLLL, 0)) != null) {
                    iIntValue = orNull2.intValue();
                } else {
                    iIntValue = 0;
                }
                bundle.putFloat("outside_screen_width", iIntValue);
                if (iArrLIZLLL != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArrLIZLLL, 1)) != null) {
                    iIntValue2 = orNull.intValue();
                }
                bundle.putFloat("outside_screen_height", iIntValue2);
            }
        }
        if (ToolUtils.isMainProcess(application)) {
            bundle.putInt("filter_warn", ComplianceServiceProvider.teenModeService().getContentFilterFlag());
        }
        if (((Boolean) CustomHeaderAddIpStrSetting.LIZ.getValue()).booleanValue()) {
            List<String> publicIPv4List = TTNetInit.getPublicIPv4List();
            if (publicIPv4List != null && (!publicIPv4List.isEmpty())) {
                bundle.putString("client_ipv4", CollectionsKt___CollectionsKt.joinToString$default(publicIPv4List, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(263), 31, null));
            }
            List<String> publicIPv6List = TTNetInit.getPublicIPv6List();
            if (publicIPv6List != null && (true ^ publicIPv6List.isEmpty())) {
                bundle.putString("client_ipv6", CollectionsKt___CollectionsKt.joinToString$default(publicIPv6List, null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(264), 31, null));
            }
        }
        AppLog.setCustomerHeader(bundle);
        InterfaceC21684919n2 interfaceC21684919n2 = new InterfaceC21684919n2() { // from class: X.0gF2
            public boolean LIZ = true;
            public boolean LIZIZ = true;

            @Override // X.InterfaceC21684919n2
            public final boolean LIZIZ(C1104700ekD p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return true;
            }

            @Override // X.InterfaceC21684919n2
            public final boolean LIZ(C1104700ekD p0, String p1) {
                boolean zIsLocationEnabled;
                Lazy lazy;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                try {
                    if (LocationStateOptAB.isCacheEnable()) {
                        zIsLocationEnabled = LocationStateHelper.LIZIZ();
                    } else {
                        zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
                    }
                    lazy = LocationStateOptAB.LJ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sta4.loc77", "osen", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (((Boolean) lazy.getValue()).booleanValue() && !this.LIZ && zIsLocationEnabled == this.LIZIZ) {
                    return true;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("loc_switch", zIsLocationEnabled);
                AppLog.setCustomerHeader(bundle2);
                if (((Boolean) lazy.getValue()).booleanValue()) {
                    this.LIZIZ = zIsLocationEnabled;
                    this.LIZ = false;
                    return true;
                }
                return true;
            }
        };
        if (C02HD.LIZ) {
            ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).add(interfaceC21684919n2);
        }
        AccountProxyService.get().interceptorService().getClass();
        if (C00CP.LIZ) {
            InterfaceC21684919n2 interfaceC21684919n22 = new InterfaceC21684919n2() { // from class: X.18Qj
                public String LIZ = AccountProxyService.userService().getCurUserId();
                public boolean LIZIZ = true;

                @Override // X.InterfaceC21684919n2
                public final boolean LIZIZ(C1104700ekD p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return true;
                }

                @Override // X.InterfaceC21684919n2
                public final boolean LIZ(C1104700ekD p0, String p1) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    if (!this.LIZIZ && Intrinsics.areEqual(this.LIZ, AccountProxyService.userService().getCurUserId())) {
                        return true;
                    }
                    this.LIZIZ = false;
                    this.LIZ = AccountProxyService.userService().getCurUserId();
                    Bundle bundle2 = new Bundle();
                    if (AccountProxyService.userService().isLogin()) {
                        bundle2.putInt("enterprise_user_type", AccountProxyService.userService().getEnterpriseUserType(AccountProxyService.userService().getCurUserId()));
                    } else {
                        bundle2.putInt("enterprise_user_type", -1);
                    }
                    AppLog.setCustomerHeader(bundle2);
                    return true;
                }
            };
            if (C02HD.LIZ) {
                ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).add(interfaceC21684919n22);
            }
        }
    }
}
