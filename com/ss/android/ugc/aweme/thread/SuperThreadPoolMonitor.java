package com.ss.android.ugc.aweme.thread;

import X.C0NFH;
import X.C709802j7;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.os.SystemClock;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.SuperThreadPoolCycleTime;
import com.ss.android.ugc.aweme.experiment.SuperThreadPoolSampling;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SuperThreadPoolMonitor {
    public static long LIZ;
    public static int LIZIZ;
    public static volatile Instrumentation LIZJ;
    public static volatile String LJ;
    public static volatile long LIZLLL = 60;
    public static volatile long LJFF = -1;

    public static void LIZJ() {
        Instrumentation instrumentation = LIZJ;
        if (instrumentation != null) {
            long j = LIZLLL;
            LIZIZ(instrumentation, new JSONObject());
            ThreadPoolHelper.getScheduledExecutor().schedule(new C0NFH(instrumentation, j), j, TimeUnit.SECONDS);
            AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(102), 70));
        }
    }

    public static void LIZ(Instrumentation instrumentation) {
        long jIntValue = ((Number) SuperThreadPoolCycleTime.LIZ.getValue()).intValue();
        float fFloatValue = ((Number) SuperThreadPoolSampling.LIZ.getValue()).floatValue();
        Intrinsics.checkNotNullParameter(instrumentation, "instrumentation");
        if (C709802j7.LIZIZ()) {
            float fNextFloat = new SecureRandom().nextFloat();
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("random: ");
            sb.append(fNextFloat);
            sb.append(" sampling: ");
            sb.append(fFloatValue);
            sb.append(" cycleTime: ");
            sb.append(jIntValue);
            log.d("SuperThreadPoolMonitor", StringBuilderCache.release(sb));
            if (fNextFloat < fFloatValue) {
                log.d("SuperThreadPoolMonitor", "initMonitor");
                LIZ = SystemClock.uptimeMillis();
                LIZJ = instrumentation;
                LIZLLL = jIntValue;
            }
        }
    }

    public static void LIZIZ(Instrumentation instrumentation, JSONObject jSONObject) {
        String name;
        long jUptimeMillis;
        try {
            int threadSize = instrumentation.getThreadSize();
            int releaseSize = instrumentation.getReleaseSize();
            jSONObject.put("release_count", releaseSize - LIZIZ);
            LIZIZ = releaseSize;
            jSONObject.put("alive_count", threadSize);
            jSONObject.put("idle_count", instrumentation.getWaiterSize());
            jSONObject.put("launch_time", SystemClock.uptimeMillis() - LIZ);
            jSONObject.put("pending_size", instrumentation.getPendingSize());
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.isAppBackground()) {
                name = "background";
            } else {
                Activity currentActivity = appMonitor.getCurrentActivity();
                if (currentActivity != null) {
                    name = currentActivity.getClass().getName();
                } else {
                    name = null;
                }
            }
            if (Intrinsics.areEqual(name, LJ)) {
                jUptimeMillis = SystemClock.uptimeMillis() - LJFF;
            } else {
                jUptimeMillis = -1;
            }
            jSONObject.put("cur_page_resume_time", jUptimeMillis);
            jSONObject.put("cur_page", name);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_thread_running_monitor", jSONObject, "com.ss.android.ugc.aweme.thread.SuperThreadPoolMonitor", "com.ss.android.ugc.aweme.thread.SuperThreadPoolMonitor", "reportThreadPoolInfo", "(Lcom/ss/android/ugc/bytex/pthread/base/convergence/executor/Instrumentation;Lorg/json/JSONObject;)V", "0");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.sup7", "rthpooi", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
