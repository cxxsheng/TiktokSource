package com.ss.android.ugc.aweme.thread;

import X.C1280890jKO;
import X.C1H2Z;
import X.C2355461H2f;
import X.C2355471H2g;
import Y.ARunnableS147S0000000_10;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolInjector;
import io.reactivex.Scheduler;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ThreadPoolInjector {
    public static final List<String> MONITOR_WHITE_LIST = Arrays.asList("com.ss.android.linkselector", "com.ss.android.deviceregister", "com.bytedance.frameworks.plugin", "com.crashlytics.android.core");

    public static Consumer<? super Throwable> getErrorHandler() {
        return new Consumer<Throwable>() { // from class: com.ss.android.ugc.aweme.thread.ThreadPoolInjector.1
            @Override // io.reactivex.functions.Consumer
            public void accept(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                ExceptionMonitor.ensureNotReachHere(th);
            }
        };
    }

    public static Function<? super Scheduler, ? extends Scheduler> getIoSchedulerHandler() {
        return new Function() { // from class: X.1H2h
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ThreadPoolInjector.lambda$getIoSchedulerHandler$0((Scheduler) obj);
            }
        };
    }

    public static void injectRxThreadPool() {
        RxJavaPlugins.LIZIZ = getIoSchedulerHandler();
        RxJavaPlugins.LIZJ.set(true);
        RxJavaPlugins.LIZLLL(getErrorHandler());
    }

    public static /* synthetic */ Scheduler lambda$getIoSchedulerHandler$0(Scheduler scheduler) {
        return Schedulers.from(ThreadPoolHelper.getIOExecutor());
    }

    public static OkHttpClient.Builder setDispatcher(OkHttpClient.Builder builder) {
        builder.dispatcher(new Dispatcher(ThreadPoolHelper.getIOExecutor()));
        return builder;
    }

    public static void init(boolean z) {
        long millis;
        long millis2;
        long millis3;
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(ThreadPoolType.IO);
            arrayList.add(ThreadPoolType.DEFAULT);
            arrayList.add(ThreadPoolType.BACKGROUND);
            arrayList.add(ThreadPoolType.SERIAL);
            arrayList.add(ThreadPoolType.FIXED);
        } else {
            arrayList.add(ThreadPoolType.IO);
            arrayList.add(ThreadPoolType.DEFAULT);
            arrayList.add(ThreadPoolType.SERIAL);
            arrayList.add(ThreadPoolType.BACKGROUND);
        }
        C2355471H2g c2355471H2g = new C2355471H2g();
        c2355471H2g.LIZ = z;
        c2355471H2g.LIZIZ = arrayList;
        List<String> list = MONITOR_WHITE_LIST;
        C2355461H2f.LIZ(list);
        c2355471H2g.LIZJ = list;
        if (z) {
            millis = TimeUnit.SECONDS.toMillis(1L);
        } else {
            millis = TimeUnit.MINUTES.toMillis(5L);
        }
        C2355461H2f.LIZIZ(millis);
        c2355471H2g.LIZLLL = millis;
        if (z) {
            millis2 = TimeUnit.SECONDS.toMillis(1L);
        } else {
            millis2 = TimeUnit.MINUTES.toMillis(5L);
        }
        C2355461H2f.LIZIZ(millis2);
        c2355471H2g.LJ = millis2;
        if (z) {
            millis3 = TimeUnit.MINUTES.toMillis(1L);
        } else {
            millis3 = TimeUnit.MINUTES.toMillis(15L);
        }
        C2355461H2f.LIZIZ(millis3);
        c2355471H2g.LJFF = millis3;
        ThreadPoolHelper.setConfig(new C2355461H2f(c2355471H2g));
    }

    public static void inject(boolean z, boolean z2) {
        if (z2) {
            init(z);
            ThreadPoolHelper.setThreadPoolMonitor(new C1H2Z() { // from class: X.0imb
                @Override // X.C1H2Z
                public final boolean LIZLLL() {
                    if (!MonitorUtils.getLogTypeSwitch("task_execute_timeout")) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1H2Z
                public final boolean LJ() {
                    if (!MonitorUtils.getLogTypeSwitch("task_rejected")) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1H2Z
                public final boolean LJI() {
                    if (!MonitorUtils.getLogTypeSwitch("task_blocked")) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1H2Z
                public final boolean LJII() {
                    if (!MonitorUtils.getLogTypeSwitch("task_wait_timeout")) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1H2Z
                public final boolean LJIIIIZZ() {
                    if (!MonitorUtils.getLogTypeSwitch("startup_thread_info")) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1H2Z
                public final void LIZ(JSONObject jSONObject) {
                    TerminalMonitor.monitorCommonLog("task_wait_timeout", jSONObject);
                }

                @Override // X.C1H2Z
                public final void LIZIZ(JSONObject jSONObject) {
                    TerminalMonitor.monitorCommonLog("task_rejected", jSONObject);
                }

                @Override // X.C1H2Z
                public final void LJFF(JSONObject jSONObject) {
                    TerminalMonitor.monitorCommonLog("task_blocked", jSONObject);
                }

                @Override // X.C1H2Z
                public final void LJIIIZ(JSONObject jSONObject) {
                    TerminalMonitor.monitorCommonLog("task_execute_timeout", jSONObject);
                }

                @Override // X.C1H2Z
                public final void LIZJ(JSONObject jSONObject) throws JSONException {
                    try {
                        jSONObject.put("cpu_core_count", Runtime.getRuntime().availableProcessors());
                        jSONObject.put("active_thread_count_in_feed", Thread.getAllStackTraces().size());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.thr15", "mothpooi", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    TerminalMonitor.monitorCommonLog("startup_thread_info", jSONObject);
                }
            });
        }
        C1280890jKO.LIZ = ThreadPoolHelper.getIOExecutor();
        Worker.postWorker(new ARunnableS147S0000000_10(6));
        ThreadPlus.setExecutorService(ThreadPoolHelper.getIOExecutor());
        TTExecutors.setNormalThreadPool(ThreadPoolHelper.getDefaultExecutor());
        injectRxThreadPool();
    }
}
