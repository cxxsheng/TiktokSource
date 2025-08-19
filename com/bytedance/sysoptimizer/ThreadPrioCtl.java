package com.bytedance.sysoptimizer;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class ThreadPrioCtl {
    public static volatile boolean isOptDone;
    public static char[] sComm;
    public static int sFgActivityCount;
    public static long sOptStartTime;
    public static ScheduledExecutorService sScheduledExecutorService;
    public static int sTargetThreadNum;
    public static Map<String, String> sTargetThreadPrioInfo;

    public static void changeThreadPrios() {
        File[] fileArrListFiles;
        int iCurrentTimeMillis;
        if (!isOptDone) {
            synchronized (ThreadPrioCtl.class) {
                if (!isOptDone) {
                    isOptDone = true;
                    File file = new File("/proc/self/task");
                    if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                        int i = 0;
                        for (File file2 : fileArrListFiles) {
                            if (i < sTargetThreadNum) {
                                final int i2 = Integer.parseInt(file2.getName());
                                String threadName = getThreadName(i2);
                                if (sTargetThreadPrioInfo.keySet().contains(threadName)) {
                                    i++;
                                    long j = Long.parseLong(sTargetThreadPrioInfo.get(threadName));
                                    final int i3 = ((int) (255 & j)) - 20;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long j2 = sOptStartTime;
                                    long j3 = ((int) ((j & (-256)) >> 8)) * 1000;
                                    if (jCurrentTimeMillis - j2 <= j3 && (iCurrentTimeMillis = (int) (((j2 + j3) - System.currentTimeMillis()) / 1000)) != 0) {
                                        sScheduledExecutorService.schedule(new Runnable() { // from class: com.bytedance.sysoptimizer.ThreadPrioCtl.1
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public void run() throws SecurityException, IllegalArgumentException {
                                                try {
                                                    Process.setThreadPriority(i2, i3);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.sys2.ThreadPrioCtl$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                        }, iCurrentTimeMillis, TimeUnit.SECONDS);
                                    } else {
                                        try {
                                            Process.setThreadPriority(i2, i3);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.sys2.ThreadPrioCtl", "changeThreadPrios", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public static String getThreadName(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                FileReader fileReader = new FileReader(file);
                try {
                    int i2 = fileReader.read(sComm);
                    if (i2 > 0 && i2 <= 16) {
                        String str = new String(sComm, 0, i2 - 1);
                        fileReader.close();
                        return str;
                    }
                    fileReader.close();
                    return "Unknown";
                } finally {
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.ThreadPrioCtl", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "Unknown";
            }
        } else {
            return "Unknown";
        }
    }

    public static void startOpt(Context context, ScheduledExecutorService scheduledExecutorService, Map<String, String> map, int i) {
        sScheduledExecutorService = scheduledExecutorService;
        sTargetThreadPrioInfo = map;
        sOptStartTime = System.currentTimeMillis();
        sTargetThreadNum = i;
        sComm = new char[16];
        try {
            changeThreadPrios();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ThreadPrioCtl", "startOpt", "java/lang/Exception", ProfileManager.VERSION);
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sysoptimizer.ThreadPrioCtl.2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                int i2 = ThreadPrioCtl.sFgActivityCount - 1;
                ThreadPrioCtl.sFgActivityCount = i2;
                if (i2 == 0) {
                    ThreadPrioCtl.isOptDone = false;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                int i2 = ThreadPrioCtl.sFgActivityCount + 1;
                ThreadPrioCtl.sFgActivityCount = i2;
                if (i2 == 1) {
                    try {
                        ThreadPrioCtl.sScheduledExecutorService.schedule(new Runnable() { // from class: com.bytedance.sysoptimizer.ThreadPrioCtl.2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ThreadPrioCtl.changeThreadPrios();
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.sys2.ThreadPrioCtl$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }, 0L, TimeUnit.SECONDS);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sys2.ThreadPrioCtl$2", "oacsta7", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
    }
}
