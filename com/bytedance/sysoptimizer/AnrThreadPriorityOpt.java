package com.bytedance.sysoptimizer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Debug;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.GetHeldByThreadOpt;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class AnrThreadPriorityOpt {
    public static List<String> sThreadPriortyWhiteList = new ArrayList();
    public static HashMap<Integer, Integer> lastThreadPriortyMap = new HashMap<>();
    public static DebugBroadcastReceiver myBroadcastReceiver = new DebugBroadcastReceiver();
    public static volatile boolean sInit = false;
    public static boolean sDebug = false;
    public static boolean sEnableLockOpt = false;
    public static AnrListener mAnrListener = new AnrListener() { // from class: com.bytedance.sysoptimizer.AnrThreadPriorityOpt.1
        public volatile boolean isOpt;

        @Override // com.bytedance.sysoptimizer.anr.AnrListener
        public void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
            int threadPriority;
            try {
                if (z) {
                    if (!this.isOpt) {
                        this.isOpt = true;
                        HashMap<Integer, Integer> allThreadPriorty = AnrThreadPriorityOpt.getAllThreadPriorty();
                        AnrThreadPriorityOpt.lastThreadPriortyMap = allThreadPriorty;
                        AnrThreadPriorityOpt.setThreadPriorty(allThreadPriorty);
                        if (AnrThreadPriorityOpt.sEnableLockOpt) {
                            try {
                                GetHeldByThreadOpt.ThreadData threadDataForLockMonitor = GetHeldByThreadOpt.getThreadDataForLockMonitor(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
                                if (threadDataForLockMonitor.thread != null && !threadDataForLockMonitor.deadLock && (threadPriority = Process.getThreadPriority(threadDataForLockMonitor.tid)) > -16) {
                                    AnrThreadPriorityOpt.lastThreadPriortyMap.put(Integer.valueOf(threadDataForLockMonitor.tid), Integer.valueOf(threadPriority));
                                    Process.setThreadPriority(threadDataForLockMonitor.tid, -16);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.sys2.AnrThreadPriorityOpt$1", "onAnrChange", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        if (AnrThreadPriorityOpt.sDebug) {
                            AnrThreadPriorityOpt.getAllThreadPriorty();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.isOpt = false;
                AnrThreadPriorityOpt.restoreThreadPriorty(AnrThreadPriorityOpt.lastThreadPriortyMap);
                if (AnrThreadPriorityOpt.sDebug) {
                    AnrThreadPriorityOpt.getAllThreadPriorty();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.AnrThreadPriorityOpt$1", "onAnrChange", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    };

    public static class DebugBroadcastReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver_fork_by_transmit_onReceive(Context context, Intent intent) throws IllegalArgumentException {
            com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public DebugBroadcastReceiver() {
        }

        public void com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver__onReceive$___twin___(Context context, Intent intent) throws IllegalArgumentException {
            String action = intent.getAction();
            if (action != null && action.equals("debug_thread_priorty_intent")) {
                AnrThreadPriorityOpt.getAllThreadPriorty();
            }
        }

        public static void com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(DebugBroadcastReceiver debugBroadcastReceiver, Context context, Intent intent) throws IllegalArgumentException {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(debugBroadcastReceiver, context, intent);
        }

        public static void com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(DebugBroadcastReceiver debugBroadcastReceiver, Context context, Intent intent) throws IllegalArgumentException {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            debugBroadcastReceiver.com_bytedance_sysoptimizer_AnrThreadPriorityOpt$DebugBroadcastReceiver__onReceive$___twin___(context, intent);
        }
    }

    public static HashMap<Integer, Integer> getAllThreadPriorty() throws IllegalArgumentException {
        File[] fileArrListFiles;
        Debug.threadCpuTimeNanos();
        HashMap<Integer, Integer> map = new HashMap<>();
        File file = new File("/proc/self/task");
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    int i = Integer.parseInt(file2.getName());
                    int threadPriority = Process.getThreadPriority(i);
                    if (threadPriority < 0) {
                        if (!sThreadPriortyWhiteList.contains(getThreadName(i))) {
                            map.put(Integer.valueOf(i), Integer.valueOf(threadPriority));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.AnrThreadPriorityOpt", "getAllThreadPriorty", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return map;
    }

    public static void enableLockOpt(Boolean bool) {
        sEnableLockOpt = bool.booleanValue();
    }

    public static String getThreadName(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    return line;
                } finally {
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.AnrThreadPriorityOpt", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "Unknown";
            }
        } else {
            return "Unknown";
        }
    }

    public static void restoreThreadPriorty(HashMap<Integer, Integer> map) {
        if (map != null && map.size() > 0) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                int iIntValue2 = entry.getValue().intValue();
                try {
                    if (Process.getThreadPriority(iIntValue) == 0) {
                        Process.setThreadPriority(iIntValue, iIntValue2);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sys2.AnrThreadPriorityOpt", "restoreThreadPriorty", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            map.clear();
        }
    }

    public static void setThreadPriorty(HashMap<Integer, Integer> map) {
        if (map != null && map.size() > 0) {
            int iMyPid = Process.myPid();
            Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().getKey().intValue();
                if (iMyPid == iIntValue) {
                    try {
                        Process.setThreadPriority(iIntValue, -20);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.AnrThreadPriorityOpt", "setThreadPriorty", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else if (Process.getThreadPriority(iIntValue) < 0) {
                    Process.setThreadPriority(iIntValue, 0);
                }
            }
        }
    }

    public static void localTestDebug(Context context, Boolean bool) {
        if (bool.booleanValue()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("debug_thread_priorty_intent");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, myBroadcastReceiver, intentFilter);
        }
    }

    public static void init(Context context, List<String> list, boolean z) {
        if (!sInit) {
            sInit = true;
            sDebug = z;
            if (list != null) {
                sThreadPriortyWhiteList = list;
            }
            localTestDebug(context, Boolean.valueOf(z));
            AnrManager.getInstance().registerListener(mAnrListener);
        }
    }
}
