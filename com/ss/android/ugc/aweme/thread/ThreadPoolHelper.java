package com.ss.android.ugc.aweme.thread;

import X.C1H2Z;
import X.C2355451H2e;
import X.C2355461H2f;
import X.C2355471H2g;
import X.C2355501H2j;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ThreadPoolHelper {
    public static volatile ExecutorService sBackgroundExecutor;
    public static volatile ExecutorService sDefaultExecutor;
    public static volatile ExecutorService sIOExecutor;
    public static volatile ScheduledExecutorService sScheduledExecutor;
    public static volatile ExecutorService sSerialExecutor;
    public static C2355461H2f sConfig = new C2355461H2f(new C2355471H2g());
    public static C1H2Z sThreadPoolMonitor = new C1H2Z() { // from class: X.1H2i
        @Override // X.C1H2Z
        public final void LIZ(JSONObject jSONObject) {
        }

        @Override // X.C1H2Z
        public final void LIZIZ(JSONObject jSONObject) {
        }

        @Override // X.C1H2Z
        public final void LIZJ(JSONObject jSONObject) {
        }

        @Override // X.C1H2Z
        public final boolean LIZLLL() {
            return false;
        }

        @Override // X.C1H2Z
        public final boolean LJ() {
            return false;
        }

        @Override // X.C1H2Z
        public final void LJFF(JSONObject jSONObject) {
        }

        @Override // X.C1H2Z
        public final boolean LJI() {
            return false;
        }

        @Override // X.C1H2Z
        public final boolean LJII() {
            return false;
        }

        @Override // X.C1H2Z
        public final boolean LJIIIIZZ() {
            return false;
        }

        @Override // X.C1H2Z
        public final void LJIIIZ(JSONObject jSONObject) {
        }
    };
    public static volatile int mIOMaxPoolSize = 0;
    public static volatile boolean mUseIOAsDefault = false;
    public static volatile int KEEP_ALIVE_SECONDS = 30;
    public static volatile int FIXED_KEEP_ALIVE_SECONDS = 30;
    public static volatile int SCHEDULE_KEEP_ALIVE_SECONDS = 15;

    public static C2355461H2f getConfig() {
        return sConfig;
    }

    public static C1H2Z getThreadPoolMonitor() {
        return sThreadPoolMonitor;
    }

    public static ExecutorService getBackgroundExecutor() {
        if (sBackgroundExecutor == null) {
            synchronized (ThreadPoolHelper.class) {
                if (sBackgroundExecutor == null) {
                    sBackgroundExecutor = C2355501H2j.LIZ.LIZ(ThreadPoolOptions.newBuilder(ThreadPoolType.BACKGROUND).build(), true);
                }
            }
        }
        return sBackgroundExecutor;
    }

    public static ExecutorService getDefaultExecutor() {
        if (mUseIOAsDefault) {
            return getIOExecutor();
        }
        if (sDefaultExecutor == null) {
            synchronized (ThreadPoolHelper.class) {
                if (sDefaultExecutor == null) {
                    sDefaultExecutor = C2355501H2j.LIZ.LIZ(ThreadPoolOptions.newBuilder(ThreadPoolType.DEFAULT).build(), true);
                }
            }
        }
        return sDefaultExecutor;
    }

    public static ExecutorService getIOExecutor() {
        int i;
        if (sIOExecutor == null) {
            synchronized (ThreadPoolHelper.class) {
                if (sIOExecutor == null) {
                    C2355451H2e c2355451H2e = C2355501H2j.LIZ;
                    ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.IO);
                    if (mIOMaxPoolSize > 0) {
                        i = mIOMaxPoolSize;
                    } else {
                        i = 128;
                    }
                    builderNewBuilder.LJII = i;
                    sIOExecutor = c2355451H2e.LIZ(builderNewBuilder.build(), true);
                }
            }
        }
        return sIOExecutor;
    }

    public static ScheduledExecutorService getScheduledExecutor() {
        if (sScheduledExecutor == null) {
            synchronized (ThreadPoolHelper.class) {
                if (sScheduledExecutor == null) {
                    C2355451H2e c2355451H2e = C2355501H2j.LIZ;
                    ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SCHEDULED);
                    builderNewBuilder.nThread(1);
                    sScheduledExecutor = (ScheduledExecutorService) c2355451H2e.LIZ(builderNewBuilder.build(), true);
                }
            }
        }
        return sScheduledExecutor;
    }

    public static ExecutorService getSerialExecutor() {
        if (sSerialExecutor == null) {
            synchronized (ThreadPoolHelper.class) {
                if (sSerialExecutor == null) {
                    sSerialExecutor = C2355501H2j.LIZ.LIZ(ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL).build(), true);
                }
            }
        }
        return sSerialExecutor;
    }

    public static void statistics() {
        JSONObject jSONObjectLIZ;
        if (sThreadPoolMonitor.LJIIIIZZ()) {
            C1H2Z c1h2z = sThreadPoolMonitor;
            C2355451H2e c2355451H2e = C2355501H2j.LIZ;
            c2355451H2e.getClass();
            if (getConfig().LIZ) {
                try {
                    jSONObjectLIZ = c2355451H2e.LIZ.LIZ();
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.ThreadPoolProvider", "sta12", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                jSONObjectLIZ = new JSONObject();
            }
            c1h2z.LIZJ(jSONObjectLIZ);
        }
    }

    public static void setConfig(C2355461H2f c2355461H2f) {
        sConfig = c2355461H2f;
    }

    public static void setThreadPoolMonitor(C1H2Z c1h2z) {
        if (c1h2z != null) {
            sThreadPoolMonitor = c1h2z;
        }
    }

    public static ExecutorService createExecutor(ThreadPoolOptions threadPoolOptions) {
        ThreadPoolType threadPoolType = threadPoolOptions.LIZ;
        if (threadPoolType != ThreadPoolType.IO && threadPoolType != ThreadPoolType.DEFAULT && threadPoolType != ThreadPoolType.BACKGROUND) {
            return C2355501H2j.LIZ.LIZ(threadPoolOptions, false);
        }
        throw new IllegalArgumentException();
    }

    public static boolean hitMonitorWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = sConfig.LIZJ.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isCommonThreadPool(ExecutorService executorService) {
        if (sIOExecutor == null || executorService != getIOExecutor()) {
            if (sDefaultExecutor == null || executorService != getDefaultExecutor()) {
                if (sBackgroundExecutor == null || executorService != getBackgroundExecutor()) {
                    if (sScheduledExecutor == null || executorService != getScheduledExecutor()) {
                        if (sSerialExecutor != null && executorService == getSerialExecutor()) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
