package com.ss.android.ugc.aweme.keva;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.keva.ext.fast.KevaMultiProcessFast;
import com.bytedance.keva.ext.fast.KevaMultiProcessFastMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ab.KevaOptAB;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AwemeKeva {
    public static String globalId = UUID.randomUUID().toString();

    public static void removeUnusedSpFiles(Context context) {
        File file = new File(context.getApplicationInfo().dataDir, "shared_prefs");
        if (!file.exists()) {
            return;
        }
        for (String str : file.list()) {
            File file2 = new File(file, str);
            String name = file2.getName();
            if (name.endsWith(".xml") && Keva.isRepoPorted(name.substring(0, name.length() - 4)) && file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public static void reportUsingModeNotMultiProcess(String str) {
        if (!MonitorUtils.getLogTypeSwitch("aweme_keva_monitor_report")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("kv_perf_global_id", globalId);
            jSONObject.put("kv_perf_report_type", 4);
            jSONObject.put("kv_perf_name", str);
            jSONObject.put("kv_perf_value", ToolUtils.getCurProcessName(AppContextManager.INSTANCE.getApplicationContext()));
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report ");
            sb.append(str);
            new RuntimeException(StringBuilderCache.release(sb)).printStackTrace(printWriter);
            jSONObject.put("kv_perf_msg", stringWriter.getBuffer().toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.awe31", "rusimod1not1mulpr", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        MonitorUtils.monitorCommonLog("aweme_keva_monitor_report", jSONObject);
    }

    public static void reportUsingNotInMainProcess(String str) {
        if (!MonitorUtils.getLogTypeSwitch("aweme_keva_monitor_report")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("kv_perf_global_id", globalId);
            jSONObject.put("kv_perf_report_type", 3);
            jSONObject.put("kv_perf_name", str);
            jSONObject.put("kv_perf_value", ToolUtils.getCurProcessName(AppContextManager.INSTANCE.getApplicationContext()));
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report ");
            sb.append(str);
            new RuntimeException(StringBuilderCache.release(sb)).printStackTrace(printWriter);
            jSONObject.put("kv_perf_msg", stringWriter.getBuffer().toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.awe31", "rusinot1inmaipr", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        MonitorUtils.monitorCommonLog("aweme_keva_monitor_report", jSONObject);
    }

    public static void initKeva(Context context) {
        int i;
        KevaSpAopHook.init(context, KevaBakSp.INSTANCE.obtain(context));
        KevaBuilder kevaBuilder = KevaBuilder.getInstance();
        kevaBuilder.setContext(context);
        kevaBuilder.setMonitor(new AwemeKevaMonitor());
        kevaBuilder.setPortedRepoName("aweme_ported_sp_repo");
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() * 2;
        if (iAvailableProcessors > 6) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (ProcessUtils.isMainProcess(context) && (i = context.getSharedPreferences("keva_thread_count_ab", 0).getInt("count", 0)) > 0) {
                iAvailableProcessors = i;
            }
        }
        ThreadPoolExecutor threadPoolExecutorNewThreadPool = NewThreadPoolHelper.INSTANCE.newThreadPool(iAvailableProcessors, iAvailableProcessors, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ExemptThreadFactory("keva", false, false), new ThreadPoolExecutor.AbortPolicy());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorNewThreadPool, true);
        kevaBuilder.setExecutor(threadPoolExecutorNewThreadPool);
        Lazy lazy = KevaOptAB.LIZ;
        if (((Boolean) KevaOptAB.LIZJ.getValue()).booleanValue()) {
            kevaBuilder.setExecutor(new KevaPriorityExecutorWrapper(threadPoolExecutorNewThreadPool));
        }
        KevaMultiProcessFast.init(context, new KevaMultiProcessFastMonitor() { // from class: X.0imP
            @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastMonitor
            public final void monitor(String str, String str2, Throwable th) {
                Ensure.ensureNotReachHereWithLogType("keva_fast_binder_monitor", th, str2);
            }
        });
    }

    public static void reportThrowable(int i, String str, String str2, Object obj, Throwable th) {
        if (!MonitorUtils.getLogTypeSwitch("aweme_keva_monitor_report")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("kv_perf_global_id", globalId);
            jSONObject.put("kv_perf_report_type", 0);
            jSONObject.put("kv_perf_value_type", String.valueOf(i));
            jSONObject.put("kv_perf_name", str);
            jSONObject.put("kv_perf_key", str2);
            jSONObject.put("kv_perf_value", obj);
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
            jSONObject.put("kv_perf_msg", stringWriter.getBuffer().toString());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.kev.awe31", "rthr3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        MonitorUtils.monitorCommonLog("aweme_keva_monitor_report", jSONObject);
    }

    public static void reportWarning(int i, String str, String str2, Object obj, String str3) {
        if (!MonitorUtils.getLogTypeSwitch("aweme_keva_monitor_report")) {
            return;
        }
        HashMap map = new HashMap();
        try {
            map.put("kv_global_id", globalId);
            map.put("kv_report_type", String.valueOf(1));
            map.put("kv_type", String.valueOf(i));
            map.put("kv_name", str);
            if (str2 != null) {
                map.put("kv_key", str2);
            }
            if (obj != null) {
                map.put("kv_value", obj.toString());
            }
            map.put("kv_msg", str3);
            Ensure.ensureNotReachHere(new Exception("keva exception"), str, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kev.awe31", "rwar", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
