package com.bytedance.monitor.collector;

import X.C0HPU;
import X.C1284740jQb;
import X.C1284780jQf;
import X.C1284790jQg;
import X.C1284800jQh;
import X.C1284810jQi;
import X.C1284820jQj;
import X.C1284860jQn;
import X.C1284890jQq;
import X.C1284900jQr;
import X.C714102jo;
import X.InterfaceC1286030jSg;
import X.InterfaceC1286520jTT;
import X.InterfaceC1286580jTZ;
import X.InterfaceC1286590jTa;
import X.InterfaceC1287160jUV;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.util.Pair;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.ThreadWithHandler;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.apm6.perf.base.model.ThreadStatInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.AbsMonitor;
import com.bytedance.monitor.util.thread.AsyncTaskType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class PerfMonitorManager {
    public static volatile PerfMonitorManager sPerfMonitorManager;
    public static InterfaceC1286580jTZ sSoLoader;
    public static volatile boolean soLoaded;
    public volatile boolean isAutoContributionInited;
    public volatile boolean isConfigReady;
    public boolean isEnableCpuOpt;
    public volatile boolean isEnableStackSampling;
    public volatile boolean isEvilMethodEnable;
    public volatile boolean isHyperMode;
    public volatile boolean isInited;
    public boolean isLockStackFetchOpen;
    public volatile boolean isNeedInitAlog;
    public volatile boolean isStarted;
    public C1284790jQg mAtraceMonitor;
    public BinderMonitor mBinderMonitor;
    public InterfaceC1286520jTT mHyperMonitor;
    public IOMonitor mIOMonitor;
    public C1284740jQb mInitMonitorConfig;
    public C1284810jQi mLooperDispatchMonitor;
    public C1284780jQf mProcMonitor;
    public InterfaceC1287160jUV mProfilerMonitor;
    public ThreadWithHandler mThreadWithHandler;
    public Runnable setRecordSwitchOff = new Runnable() { // from class: X.0jSA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.setRecordSwitch(false);
        }
    };
    public int socketHookMode = 0;
    public final List<AbsMonitor> mMonitorList = new CopyOnWriteArrayList();

    public static void setSoLoader(InterfaceC1286580jTZ interfaceC1286580jTZ) {
    }

    public String dumpSortedStackTrace(long j, long j2) {
        return null;
    }

    public String dumpStackTrace(long j, long j2) {
        return null;
    }

    public InterfaceC1286590jTa getLogInstance() {
        return null;
    }

    public void initProfiler() {
    }

    public void onReady() {
        this.isConfigReady = true;
    }

    public void setHyperMonitor(InterfaceC1286520jTT interfaceC1286520jTT) {
    }

    public void setProfilerMonitor(InterfaceC1287160jUV interfaceC1287160jUV) {
    }

    public synchronized void startHyperMode() {
    }

    public void startStackSampling() {
    }

    public void stopStackSampling() {
    }

    public static boolean isSoLoaded() {
        return soLoaded;
    }

    public C1284810jQi getLooperDispatchMonitor() {
        return this.mLooperDispatchMonitor;
    }

    public C1284740jQb getMonitorConfig() {
        return this.mInitMonitorConfig;
    }

    public int getSocketHookMode() {
        return this.socketHookMode;
    }

    public ThreadWithHandler getThreadWithHandler() {
        return this.mThreadWithHandler;
    }

    public boolean hasInited() {
        return this.isInited;
    }

    public List<C1284800jQh> dumpBinderInfo() {
        if (this.mBinderMonitor != null) {
            return BinderMonitor.LJIIIIZZ();
        }
        return null;
    }

    public void enableAtrace() {
        if (!this.isInited) {
            return;
        }
        enableAtrace(this.mInitMonitorConfig.LJFF);
    }

    public InterfaceC1286030jSg getFrameCallback() {
        C1284810jQi c1284810jQi = this.mLooperDispatchMonitor;
        if (c1284810jQi == null) {
            return null;
        }
        return c1284810jQi.LJFF;
    }

    public synchronized void initALogInstance() {
        this.isNeedInitAlog = true;
    }

    public static PerfMonitorManager getInstance() {
        if (sPerfMonitorManager == null) {
            synchronized (PerfMonitorManager.class) {
                if (sPerfMonitorManager == null) {
                    sPerfMonitorManager = new PerfMonitorManager();
                }
            }
        }
        return sPerfMonitorManager;
    }

    private void initAndEnableBinder() {
        if (this.mBinderMonitor == null) {
            this.mBinderMonitor = new BinderMonitor(this.mInitMonitorConfig.LJI);
            MonitorJni.enableBinderHook();
        }
    }

    private void initAndEnableIO() {
        if (this.mInitMonitorConfig != null && this.mIOMonitor == null) {
            this.mIOMonitor = new IOMonitor(this.mInitMonitorConfig.LJI);
            if (soLoaded) {
                MonitorJni.doEnableIO();
            }
        }
    }

    public void destory() {
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            this.mMonitorList.get(i).LIZ();
        }
        this.mMonitorList.clear();
    }

    public C1284820jQj getLastMessageItem() {
        C1284860jQn c1284860jQn;
        C1284820jQj c1284820jQjLIZIZ;
        C1284810jQi c1284810jQi = this.mLooperDispatchMonitor;
        if (c1284810jQi == null || (c1284860jQn = c1284810jQi.LJIIJ) == null || !c1284810jQi.LJIJI || (c1284820jQjLIZIZ = c1284860jQn.LIZIZ()) == null || c1284820jQjLIZIZ.LIZLLL != 8) {
            return null;
        }
        return c1284810jQi.LJIIJ.LIZIZ();
    }

    public void initEvilMethodContribute() {
        this.isAutoContributionInited = true;
        initAndEnableLock();
        initAndEnableIO();
        initAndEnableBinder();
        setRecordSwitch(false);
    }

    public void start() {
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            this.mMonitorList.get(i).LJ();
        }
        this.isStarted = true;
    }

    public void stop() {
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            this.mMonitorList.get(i).LJFF();
        }
        this.isStarted = false;
    }

    public PerfMonitorManager() {
        ActivityLifeObserver.getInstance().register(new IActivityLifeObserver() { // from class: X.0jRd
            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityPause(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityResume(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onActivityStarted(Activity activity) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onChange(Activity activity, Fragment fragment) {
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onBackground(Activity activity) {
                this.a.stopStackSampling();
            }

            @Override // com.bytedance.services.apm.api.IActivityLifeObserver
            public final void onFront(Activity activity) {
                this.a.startStackSampling();
            }
        });
    }

    private void initAndEnableLock() {
        C1284740jQb c1284740jQb = this.mInitMonitorConfig;
        if (c1284740jQb == null) {
            return;
        }
        if (this.mAtraceMonitor == null) {
            C1284790jQg c1284790jQg = new C1284790jQg(c1284740jQb.LJI);
            this.mAtraceMonitor = c1284790jQg;
            c1284790jQg.LJIIIIZZ(this.mInitMonitorConfig.LJFF);
        }
        this.mAtraceMonitor.getClass();
        C1284790jQg.LJIIIZ();
    }

    public synchronized void closeLockStackFetch() {
        if (!this.isLockStackFetchOpen) {
            return;
        }
        this.isLockStackFetchOpen = false;
        LockMonitorManager.setOpenFetchStack(false);
        if (soLoaded) {
            try {
                MonitorJni.doCloseLockStackTrace();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.collector.PerfMonitorManager", "closeLockStackFetch", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void disableAtrace() {
        C1284790jQg c1284790jQg;
        if (this.isInited && (c1284790jQg = this.mAtraceMonitor) != null) {
            c1284790jQg.getClass();
            try {
                if (soLoaded) {
                    MonitorJni.doDisableAtrace();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.collector.AtraceMonitor", "disableAtrace", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public long dumpAppCPUTime() {
        if (!this.isEnableCpuOpt) {
            return CommonMonitorUtil.getAppCPUTime();
        }
        if (!isSoLoaded()) {
            return 0L;
        }
        try {
            return MonitorJni.doGetAppCpuTime();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.PerfMonitorManager", "dumpAppCPUTime", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public JSONObject dumpInfos() {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            try {
                Pair<String, ?> pairLIZIZ = this.mMonitorList.get(i).LIZIZ();
                if (pairLIZIZ != null) {
                    jSONObject.put((String) pairLIZIZ.first, pairLIZIZ.second);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.collector.PerfMonitorManager", "dumpInfos", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public Map<String, String> dumpInfosAsMap() {
        HashMap map = new HashMap();
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            try {
                Pair<String, ?> pairLIZIZ = this.mMonitorList.get(i).LIZIZ();
                if (pairLIZIZ != null) {
                    map.put(pairLIZIZ.first, String.valueOf(pairLIZIZ.second));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.collector.PerfMonitorManager", "dumpInfosAsMap", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map;
    }

    public void enableLock() {
        if (!this.isInited) {
            return;
        }
        if (this.mAtraceMonitor == null) {
            C1284790jQg c1284790jQg = new C1284790jQg(this.mInitMonitorConfig.LJI);
            this.mAtraceMonitor = c1284790jQg;
            c1284790jQg.LJIIIIZZ(this.mInitMonitorConfig.LJFF);
        }
        this.mAtraceMonitor.getClass();
        C1284790jQg.LJIIIZ();
    }

    public synchronized void stopHyperMode() {
        if (!this.isHyperMode) {
            return;
        }
        MonitorJni.stopHyperMonitor();
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            this.mMonitorList.get(i).LJI();
        }
        this.isHyperMode = false;
    }

    public void setEnableCpuOpt(boolean z) {
        this.isEnableCpuOpt = z;
    }

    public void setEvilMethodEnable(boolean z) {
        this.isEvilMethodEnable = z;
    }

    public int getProcCGroup(int i) {
        return MonitorJni.getProcCGroup(i);
    }

    public void removeCollector(AbsMonitor absMonitor) {
        if (absMonitor != null) {
            this.mMonitorList.remove(absMonitor);
            absMonitor.LIZ();
        }
    }

    public void setProcALogMode(boolean z) {
        C1284780jQf c1284780jQf = this.mProcMonitor;
        if (c1284780jQf != null && z != c1284780jQf.LJI) {
            c1284780jQf.LJI = z;
            c1284780jQf.LJ();
        }
    }

    public void addCollector(AbsMonitor absMonitor) {
        if (absMonitor != null && !this.mMonitorList.contains(absMonitor)) {
            this.mMonitorList.add(absMonitor);
            if (this.isStarted) {
                absMonitor.LJ();
            }
        }
    }

    public void doSetDebugMode(boolean z) {
        try {
            if (!soLoaded) {
                return;
            }
            MonitorJni.doSetDebugMode(z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.PerfMonitorManager", "doSetDebugMode", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void enableAtrace(long j) {
        if (!this.isInited) {
            return;
        }
        if (this.mAtraceMonitor == null) {
            this.mAtraceMonitor = new C1284790jQg(this.mInitMonitorConfig.LJI);
        }
        this.mAtraceMonitor.LJIIIIZZ(j);
    }

    public long dumpTotalCPUTimeByTimeInStat(int i) {
        if (!this.isEnableCpuOpt) {
            return CommonMonitorUtil.getTotalCPUTimeByTimeInStat();
        }
        if (!isSoLoaded()) {
            return 0L;
        }
        try {
            return MonitorJni.getTotalCPUTimeByTimeInStat(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.PerfMonitorManager", "dumpTotalCPUTimeByTimeInStat", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public synchronized void openLockStackFetch(long j) {
        if (this.isLockStackFetchOpen) {
            return;
        }
        this.isLockStackFetchOpen = true;
        LockMonitorManager.setOpenFetchStack(true);
        if (soLoaded) {
            try {
                MonitorJni.doOpenLockStackTrace(j);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.collector.PerfMonitorManager", "openLockStackFetch", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void refreshMonitorConfig(final int i) {
        if (this.isConfigReady) {
            for (final AbsMonitor absMonitor : this.mMonitorList) {
                if (absMonitor != null) {
                    C1284890jQq c1284890jQq = new C1284890jQq(AsyncTaskType.LIGHT_WEIGHT, new Runnable() { // from class: X.0jRo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbsMonitor absMonitor2 = absMonitor;
                            int i2 = absMonitor2.LIZIZ;
                            if (i2 > -1 && i2 == 2) {
                                int i3 = absMonitor2.LIZJ;
                                int i4 = i;
                                if (i3 != i4) {
                                    absMonitor2.LIZJ = i4;
                                    absMonitor2.LJII(i4);
                                }
                            }
                        }
                    }, "refreshConfig");
                    C1284900jQr c1284900jQr = absMonitor.LJ;
                    if (c1284900jQr != null) {
                        c1284900jQr.LJII(c1284890jQq);
                    }
                }
            }
        }
    }

    public void setRecordSwitch(boolean z) {
        if (!this.isAutoContributionInited) {
            return;
        }
        try {
            if (!soLoaded) {
                return;
            }
            ThreadWithHandler threadWithHandler = getThreadWithHandler();
            if (threadWithHandler != null) {
                if (!z) {
                    threadWithHandler.removeCallbacks(this.setRecordSwitchOff);
                } else {
                    threadWithHandler.removeCallbacks(this.setRecordSwitchOff);
                    threadWithHandler.postDelayed(this.setRecordSwitchOff, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            }
            ApmContext.isDebugMode();
            MonitorJni.doSetRecordSwitch(z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.PerfMonitorManager", "setRecordSwitch", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static synchronized boolean loadLibrary(Context context) {
        String str;
        if (!soLoaded) {
            soLoaded = C0HPU.LIZIZ(context, C714102jo.LIZIZ(Process.myPid()));
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Load Result: ");
                if (soLoaded) {
                    str = "Succeed";
                } else {
                    str = "Failed";
                }
                sb.append(str);
                StringBuilderCache.release(sb);
            }
            ByteHook.ConfigBuilder configBuilder = new ByteHook.ConfigBuilder();
            configBuilder.LIZJ = ApmContext.isDebugMode();
            configBuilder.LIZIZ = ByteHook.Mode.AUTOMATIC.getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(configBuilder.build());
        }
        return soLoaded;
    }

    public void updateSocketHookMode(int i) {
        if (this.socketHookMode == i) {
            return;
        }
        this.socketHookMode = i;
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSocketHookMode=");
            sb.append(i);
            sb.append("-soLoad=");
            sb.append(isSoLoaded());
            Logger.i("APM-Socket-AB", StringBuilderCache.release(sb));
        }
        if (isSoLoaded()) {
            if (i > 0) {
                MonitorJni.enableSocketHook(i);
            } else {
                MonitorJni.disableSocketHook();
            }
        }
    }

    public synchronized boolean updateConfig(C1284740jQb c1284740jQb) {
        int i;
        this.mInitMonitorConfig = c1284740jQb;
        if (ApmContext.isDebugMode()) {
            doSetDebugMode(true);
        }
        if (!isSoLoaded()) {
            return false;
        }
        this.isEnableStackSampling = c1284740jQb.LJ;
        if (this.mProcMonitor == null) {
            this.mProcMonitor = new C1284780jQf(c1284740jQb.LJI);
        }
        if (c1284740jQb.LIZIZ) {
            if (this.mBinderMonitor == null) {
                this.mBinderMonitor = new BinderMonitor(c1284740jQb.LJI);
            }
            this.mBinderMonitor.getClass();
            MonitorJni.enableBinderHook();
        }
        if (c1284740jQb.LIZ) {
            if (this.mAtraceMonitor == null) {
                this.mAtraceMonitor = new C1284790jQg(c1284740jQb.LJI);
            }
            this.mAtraceMonitor.LJIIIIZZ(c1284740jQb.LJFF);
            if (c1284740jQb.LIZJ) {
                this.mAtraceMonitor.getClass();
                C1284790jQg.LJIIIZ();
            }
        }
        updateSocketHookMode(c1284740jQb.LJII);
        if (ApmContext.isTrafficSocketEnabled() && (i = c1284740jQb.LJII) > 0) {
            MonitorJni.enableSocketHook(i);
        }
        if (c1284740jQb.LIZLLL && this.mLooperDispatchMonitor == null) {
            MainThreadMonitor.LJJII.LJII();
            this.mLooperDispatchMonitor = new C1284810jQi(c1284740jQb.LJI);
        }
        return true;
    }

    public ThreadStatInfo dumpThreadStatInfo(int i, int i2) {
        return MonitorJni.getThreadStatInfo(i, i2);
    }

    public JSONObject dumpInfos(long j, long j2) {
        return dumpInfos(j, j2, false);
    }

    public synchronized void init(Context context, C1284740jQb c1284740jQb) {
        updateSocketHookMode(c1284740jQb.LJII);
        if (this.isInited) {
            ApmContext.isDebugMode();
            updateConfig(c1284740jQb);
            return;
        }
        if (loadLibrary(context)) {
            try {
                if (soLoaded) {
                    MonitorJni.doInit();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.collector.ProcMonitor", "in", "java/lang/Throwable", ProfileManager.VERSION);
            }
            updateConfig(c1284740jQb);
            this.isInited = true;
        }
    }

    public void dumpInfoToALog(long j, long j2, long j3) {
        if (this.isHyperMode) {
            return;
        }
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            try {
                AbsMonitor absMonitor = this.mMonitorList.get(i);
                if (!(absMonitor instanceof C1284810jQi)) {
                    absMonitor.LIZLLL(j, j2, j3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.collector.PerfMonitorManager", "dumpInfoToALog", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public JSONObject dumpInfos(long j, long j2, boolean z) throws JSONException {
        Pair<String, ?> pairLIZJ;
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < this.mMonitorList.size(); i++) {
            try {
                AbsMonitor absMonitor = this.mMonitorList.get(i);
                if ((!z || !(absMonitor instanceof C1284810jQi)) && (pairLIZJ = absMonitor.LIZJ(j, j2)) != null) {
                    jSONObject.put((String) pairLIZJ.first, pairLIZJ.second);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.collector.PerfMonitorManager", "dumpInfos", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public boolean readProcFile(String str, int[] iArr, Object[] objArr, long[] jArr, float[] fArr) {
        return MonitorJni.readProcFile(str, iArr, objArr, jArr, fArr);
    }
}
