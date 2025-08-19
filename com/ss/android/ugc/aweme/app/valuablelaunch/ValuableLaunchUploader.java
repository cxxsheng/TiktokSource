package com.ss.android.ugc.aweme.app.valuablelaunch;

import X.C1894850zIe;
import X.InterfaceC1254380idd;
import Y.AConsumerS114S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.valuablelaunch.ValuableLaunchUploader;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ValuableLaunchUploader {
    public static boolean LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;
    public static long LJIIJ;
    public static boolean LJIILIIL;
    public static boolean LJIILJJIL;
    public static final ValuableLaunchUploader LIZ = new ValuableLaunchUploader();
    public static final C1894850zIe LJ = new C1894850zIe();
    public static final C1894850zIe LJFF = new C1894850zIe();
    public static String LJI = "";
    public static String LJII = "";
    public static String LJIIIIZZ = "";
    public static int LJIIIZ = 1;
    public static int LJIIJJI = 1;
    public static String LJIIL = "";

    static {
        LIZJ();
    }

    public static void LIZIZ() {
        String lastUid = AccountProxyService.userService().getLastUid();
        LJIILIIL = AccountProxyService.userService().isNullUid(lastUid);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLoginStatus() called notLoginAfterInstall = ");
        sb.append(LJIILIIL);
        sb.append(", lastUid = ");
        sb.append(lastUid);
        ALog.i("ValuableLaunchUploader", StringBuilderCache.release(sb));
    }

    public final synchronized void LIZ() {
        if (LIZLLL >= LJIIIZ && Math.abs(System.currentTimeMillis() - LIZJ) >= LJIIJ) {
            try {
                LJ("vv_sd");
                ALog.d("ValuableLaunchUploader", "checkIfUploadInfo：upload ug_route_monitor_valuable_launch event");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.va.val", "chifupi", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LIZLLL();
        }
    }

    public final synchronized void LIZLLL() {
        ALog.i("ValuableLaunchUploader", "resetTask() called");
        if (LIZIZ) {
            LJ.cancel();
            LJFF.cancel();
        }
        LIZLLL = 0;
        LIZJ = System.currentTimeMillis();
        LIZIZ = false;
    }

    @JvmStatic
    public static final synchronized void LIZJ() {
        if (LJIILJJIL) {
            ALog.e("ValuableLaunchUploader", "initValuableLaunchMonitor() has Inited");
            return;
        }
        ALog.i("ValuableLaunchUploader", "initValuableLaunchMonitor() called");
        LJIILJJIL = true;
        LIZIZ();
        RouteMonitor.LJJJJLL().LJJJJL(new InterfaceC1254380idd() { // from class: X.0j4O
            @Override // X.InterfaceC1254380idd
            public final boolean LIZLLL(String str) {
                if ((!ValuableLaunchUploader.LIZIZ || !Intrinsics.areEqual("video_play", str)) && !Intrinsics.areEqual(str, "login_success")) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1254380idd
            public void onEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
                ValuableLaunchUploader valuableLaunchUploader = ValuableLaunchUploader.LIZ;
                if (Intrinsics.areEqual(str, "login_success") && ValuableLaunchUploader.LJIILIIL) {
                    ValuableLaunchUploader.LJ("first_login");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkIfFirstLogin() called with: tag = ");
                    sb.append(str);
                    ALog.i("ValuableLaunchUploader", StringBuilderCache.release(sb));
                }
                if (ValuableLaunchUploader.LIZIZ && Intrinsics.areEqual("video_play", str) && jSONObject2 != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (CharSequence) "homepage_hot", false, 2, (Object) null)) {
                        synchronized (valuableLaunchUploader) {
                            ValuableLaunchUploader.LIZLLL++;
                        }
                        valuableLaunchUploader.LIZ();
                    }
                }
            }
        });
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        appMonitor.getAppQuitOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(33), 23));
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(34), 23));
    }

    public static void LJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("uri", LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("session", LJI);
        eventMapBuilderNewBuilder.appendParam("launch_mode", LJII);
        eventMapBuilderNewBuilder.appendParam("rule_type", str);
        eventMapBuilderNewBuilder.appendParam("growth_deepevent", LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("duration", LJIIJ);
        eventMapBuilderNewBuilder.appendParam("vv_count", LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("LandingPageUrl", LJIIL);
        eventMapBuilderNewBuilder.appendParam("EventName", "ug_route_monitor_valuable_launch");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_route_monitor_valuable_launch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.valuablelaunch.ValuableLaunchUploader", "com.ss.android.ugc.aweme.app.valuablelaunch.ValuableLaunchUploader", "uploadEvent", "(Ljava/lang/String;)V", "0");
    }
}
