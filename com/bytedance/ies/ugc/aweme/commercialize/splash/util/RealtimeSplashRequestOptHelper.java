package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import X.C1520340pYb;
import X.C18YD;
import X.C21333218Tv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RealtimeSplashRequestPreloadOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.ClassWarmer;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.gecko.GeckoOnDemandExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RealtimeSplashRequestOptHelper {
    public static boolean LIZJ;
    public static final Map<String, C18YD> LIZ = new LinkedHashMap();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("host");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(67));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(173));
    public static final List<String> LJFF = new ArrayList();
    public static final List<String> LJI = new ArrayList();

    public static void LIZIZ() {
        Integer num;
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        Keva.getRepo("common_trace_keva_name").getString("component_trace", "");
        CommercializeGlueService.LJJIFFI().LJIL();
        try {
            ClassWarmer.warmClass();
            Result.m1866constructorimpl(0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.uti.rea15", "inenv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Object objCreateFailure = null;
        try {
            if (GeckoGlobalManager.inst().getGlobalSettings() != null) {
                num = 0;
            } else {
                num = null;
            }
            Result.m1866constructorimpl(num);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.com1.spl.uti.rea15", "inenv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            if (GeckoOnDemandExperiment.LIZ != null) {
                objCreateFailure = 0;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ie.u.aw.com1.spl.uti.rea15", "inenv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        BulletSdk.INSTANCE.ensureDefaultBidReady(AppContextManager.INSTANCE.getApplicationContext());
        C1520340pYb.LIZ(LIZIZ, false);
    }

    public static C18YD LIZJ(String str) {
        if (str == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object objLIZJ = linkedHashMap.get(str);
        if (objLIZJ == null) {
            objLIZJ = SplashAdRealtimeManager.LJ().LIZJ(str);
            linkedHashMap.put(str, objLIZJ);
        }
        return (C18YD) objLIZJ;
    }

    public static void LIZ(int i, String type, final Function0 function0) {
        C21333218Tv c21333218Tv = RealtimeSplashRequestPreloadOpt.LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (i == 0 ? ((RealtimeSplashRequestPreloadOpt.LIZJ(type) >>> 0) & 3 & 2) == 2 : !(i != 1 || ((RealtimeSplashRequestPreloadOpt.LIZJ(type) >>> 2) & 3 & 2) != 2)) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0JaH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }));
        } else {
            function0.invoke();
        }
    }

    public static void LIZLLL(List list, Function1 function1, Function2 function2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18YD c18ydLIZJ = LIZJ((String) it.next());
            if (c18ydLIZJ != null) {
                c18ydLIZJ.getLogExtra();
                if (((Boolean) function1.invoke(c18ydLIZJ)).booleanValue()) {
                    if (c18ydLIZJ.LJJJJI()) {
                        Aweme awemeLJIILIIL = SplashAdDataManagerSelector.LIZ.LJIILIIL(c18ydLIZJ.M, false);
                        if (awemeLJIILIIL != null && function2 != null) {
                            function2.invoke(c18ydLIZJ, awemeLJIILIIL);
                        }
                    } else if (c18ydLIZJ.L == 0 && function2 != null) {
                        function2.invoke(c18ydLIZJ, null);
                    }
                }
            }
        }
    }
}
