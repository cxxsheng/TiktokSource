package com.tt.miniapp.monitor.thread;

import android.app.Application;
import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.bdptask.PoolStatus;
import com.bytedance.bdp.appbase.base.bdptask.TaskExecuteStatusListener;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.monitor.thread.ipc.IpcExecuteWarnListener;
import com.tt.miniapp.monitor.thread.ipc.IpcMonitorInterceptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS78S0001000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ThreadMonitor {
    public static final IpcMonitorInterceptor ipcMonitor;
    public static final ThreadMonitor$ipcWarnListener$1 ipcWarnListener;
    public static final AtomicBoolean isCollectHasStart;
    public static final HashMap<BdpTask.TaskType, DurationStatistics> mBdpTaskStatisticsMap;
    public static final GroupConfig mCollectBeatGroupId;
    public static HashMap<Integer, Flow> mCollectFlowMap;
    public static final GroupConfig mCollectTaskGroupId;
    public static final HashMap<String, LooperMonitorHolder> mLooperMap;
    public static volatile boolean mMonitorEnable;
    public static MonitorSettingModel mMonitorSettingModel;
    public static final HashMap<BdpAppContext, LifecycleObserver> mPendingLifecycleMap;
    public static final GroupConfig mPoolTaskScheduleWarnGroupId;
    public static final ThreadMonitor$mTaskExecuteStatusListener$1 mTaskExecuteStatusListener;
    public static final ThreadMonitor INSTANCE = new ThreadMonitor();
    public static final int processors = Math.max(0, Runtime.getRuntime().availableProcessors());
    public static long processStartUpTimeMs = SystemClock.elapsedRealtime();

    @JvmStatic
    public static /* synthetic */ void getMBdpTaskStatisticsMap$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMCollectBeatGroupId$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMCollectFlowMap$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMCollectTaskGroupId$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMLooperMap$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMMonitorEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMMonitorSettingModel$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPendingLifecycleMap$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMPoolTaskScheduleWarnGroupId$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getMTaskExecuteStatusListener$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void isCollectHasStart$annotations() {
    }

    @JvmStatic
    public static final MonitorSettingModel getSettingConfig() {
        MonitorSettingModel monitorSettingModel = mMonitorSettingModel;
        if (monitorSettingModel == null) {
            JSONObject miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("BDP_THREAD_MONITOR");
            if (miniAppSettings == null) {
                miniAppSettings = new JSONObject();
            }
            MonitorSettingModel monitorSettingModelCreate = MonitorSettingModel.Companion.create(miniAppSettings);
            mMonitorSettingModel = monitorSettingModelCreate;
            return monitorSettingModelCreate;
        }
        return monitorSettingModel;
    }

    @JvmStatic
    public static final boolean channelAllow() {
        if (!(!getSettingConfig().collectChannelWhiteList.isEmpty())) {
            return true;
        }
        String channel = BdpAppInfoUtil.getInstance().getChannel();
        Iterator<String> it = getSettingConfig().collectChannelWhiteList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), channel)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final long getCollectIntervalMs() {
        long jMax;
        int startUpIntervalListIndex = getSettingConfig().getStartUpIntervalListIndex();
        MonitorSettingModel settingConfig = getSettingConfig();
        settingConfig.setStartUpIntervalListIndex(settingConfig.getStartUpIntervalListIndex() + 1);
        if (startUpIntervalListIndex >= 0 && startUpIntervalListIndex < getSettingConfig().collectStartUpIntervalMs.size()) {
            Long l = getSettingConfig().collectStartUpIntervalMs.get(startUpIntervalListIndex);
            Intrinsics.checkNotNullExpressionValue(l, "getSettingConfig().collectStartUpIntervalMs[index]");
            jMax = Math.max(0L, l.longValue());
        } else {
            jMax = getSettingConfig().collectIntervalMs;
            if (jMax <= 0) {
                return -1L;
            }
        }
        if (jMax > 0) {
            MonitorSettingModel settingConfig2 = getSettingConfig();
            settingConfig2.setStartUpTotalInterval(settingConfig2.getStartUpTotalInterval() + jMax);
        }
        return jMax;
    }

    @JvmStatic
    public static final void startMonitor() {
        HashMap<String, LooperMonitorHolder> map = mLooperMap;
        synchronized (map) {
            if (!DebugUtil.debug() && getSettingConfig().monitorEnable) {
                if (mMonitorEnable) {
                    return;
                }
                mMonitorEnable = true;
                if (!ProcessUtil.isMainProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
                    Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
                    addLooper(null, "MAIN", looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                }
                BdpPool.setTaskExecuteStatusListener(mTaskExecuteStatusListener);
                for (Map.Entry<String, LooperMonitorHolder> entry : map.entrySet()) {
                    entry.getValue().monitor.startMonitor(entry.getValue());
                }
                IpcMonitorInterceptor ipcMonitorInterceptor = ipcMonitor;
                ipcMonitorInterceptor.executeThresholdMs = getExecuteWarnThresholdMs("IPC");
                ipcMonitorInterceptor.warnListener = ipcWarnListener;
            }
        }
    }

    @JvmStatic
    public static final void stopMonitor() {
        synchronized (mCollectFlowMap) {
            Iterator<Map.Entry<Integer, Flow>> it = mCollectFlowMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().cancel();
            }
            mCollectFlowMap.clear();
        }
        HashMap<String, LooperMonitorHolder> map = mLooperMap;
        synchronized (map) {
            mMonitorEnable = false;
            BdpPool.setTaskExecuteStatusListener(null);
            Iterator<Map.Entry<String, LooperMonitorHolder>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().monitor.stopMonitor();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.tt.miniapp.monitor.thread.ThreadMonitor$ipcWarnListener$1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.tt.miniapp.monitor.thread.ThreadMonitor$mTaskExecuteStatusListener$1] */
    static {
        BdpTask.Companion companion = BdpTask.Companion;
        mCollectTaskGroupId = companion.produceGroup(1);
        mCollectBeatGroupId = companion.produceGroup();
        mPoolTaskScheduleWarnGroupId = companion.produceGroup(1);
        mLooperMap = new HashMap<>();
        mPendingLifecycleMap = new HashMap<>();
        HashMap<BdpTask.TaskType, DurationStatistics> map = new HashMap<>();
        mBdpTaskStatisticsMap = map;
        mCollectFlowMap = new HashMap<>();
        isCollectHasStart = new AtomicBoolean(false);
        ipcWarnListener = new IpcExecuteWarnListener() { // from class: com.tt.miniapp.monitor.thread.ThreadMonitor$ipcWarnListener$1
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0047, code lost:
            
                r12 = r1.getValue().appContext;
             */
            @Override // com.tt.miniapp.monitor.thread.ipc.IpcExecuteWarnListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void warning(java.lang.String r20, java.lang.String r21, long r22, long r24, java.lang.String r26) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 336
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.monitor.thread.ThreadMonitor$ipcWarnListener$1.warning(java.lang.String, java.lang.String, long, long, java.lang.String):void");
            }
        };
        ipcMonitor = new IpcMonitorInterceptor();
        mTaskExecuteStatusListener = new TaskExecuteStatusListener() { // from class: com.tt.miniapp.monitor.thread.ThreadMonitor$mTaskExecuteStatusListener$1
            @Override // com.bytedance.bdp.appbase.base.bdptask.TaskExecuteStatusListener
            public void taskFinish(BdpTask task) {
                DurationStatistics durationStatistics;
                Intrinsics.checkNotNullParameter(task, "task");
                if (!ThreadMonitor.mMonitorEnable || Intrinsics.areEqual(task.group, ThreadMonitor.mCollectTaskGroupId) || Intrinsics.areEqual(task.group, ThreadMonitor.mCollectBeatGroupId) || Intrinsics.areEqual(task.group, ThreadMonitor.mPoolTaskScheduleWarnGroupId) || (durationStatistics = ThreadMonitor.mBdpTaskStatisticsMap.get(task.taskType)) == null) {
                    return;
                }
                Long[] elapsedTimeDurationUs = task.getElapsedTimeDurationUs();
                durationStatistics.updateOnce(elapsedTimeDurationUs[1].longValue(), elapsedTimeDurationUs[2].longValue());
            }

            @Override // com.bytedance.bdp.appbase.base.bdptask.TaskExecuteStatusListener
            public void taskStart(final BdpTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                if (!Intrinsics.areEqual(task.group, ThreadMonitor.mCollectTaskGroupId) && !Intrinsics.areEqual(task.group, ThreadMonitor.mCollectBeatGroupId)) {
                    GroupConfig groupConfig = task.group;
                    GroupConfig groupConfig2 = ThreadMonitor.mPoolTaskScheduleWarnGroupId;
                    if (!Intrinsics.areEqual(groupConfig, groupConfig2)) {
                        final Long[] elapsedTimeDurationUs = task.getElapsedTimeDurationUs();
                        final long scheduleWarnThresholdMs = ThreadMonitor.getScheduleWarnThresholdMs(task.taskType.name());
                        if (scheduleWarnThresholdMs > 0 && elapsedTimeDurationUs[1].longValue() / 1000.0f > scheduleWarnThresholdMs) {
                            final PoolStatus poolStatus = BdpPool.getPoolStatus(task.taskType);
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.group(groupConfig2);
                            builder.onCPU();
                            builder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.monitor.thread.ThreadMonitor$mTaskExecuteStatusListener$1$taskStart$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
                                
                                    r10 = r1.getValue().appContext;
                                 */
                                @Override // kotlin.jvm.functions.Function0
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                                    /*
                                        Method dump skipped, instructions count: 346
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.monitor.thread.ThreadMonitor$mTaskExecuteStatusListener$1$taskStart$1.invoke():java.lang.Object");
                                }
                            });
                            builder.start();
                        }
                    }
                }
            }
        };
        map.put(BdpTask.TaskType.IO, new DurationStatistics());
        map.put(BdpTask.TaskType.CPU, new DurationStatistics());
        map.put(BdpTask.TaskType.OWN, new DurationStatistics());
        map.put(BdpTask.TaskType.LOGIC, new DurationStatistics());
        startMonitor();
    }

    @JvmStatic
    public static final Chain<HashMap<String, CollectInfo>> collectInfoTask(int i) {
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(AFLambdaS465S0000000_51.get$arr$(8));
    }

    @JvmStatic
    public static final boolean allowAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (getSettingConfig().collectAppWhiteList.isEmpty()) {
            return true;
        }
        Iterator<String> it = getSettingConfig().collectAppWhiteList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(appContext.getAppInfo().getAppId(), it.next())) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final long getExecuteWarnThresholdMs(String str) {
        Iterator<ExecuteWarnConfig> it = getSettingConfig().executeWarnConfig.iterator();
        while (it.hasNext()) {
            ExecuteWarnConfig next = it.next();
            if (Intrinsics.areEqual(next.name, str)) {
                return next.executeWarnThresholdMs;
            }
        }
        return -1L;
    }

    @JvmStatic
    public static final long getScheduleWarnThresholdMs(String str) {
        Iterator<ScheduleWarnConfig> it = getSettingConfig().scheduleWarnConfig.iterator();
        while (it.hasNext()) {
            ScheduleWarnConfig next = it.next();
            if (Intrinsics.areEqual(next.name, str)) {
                return next.scheduleWarnThresholdMs;
            }
        }
        return -1L;
    }

    @JvmStatic
    public static final boolean deviceIdAllow(BdpAppContext bdpAppContext) {
        String appId;
        IAppInfo appInfo;
        if (!(!getSettingConfig().collectDidWhiteList.isEmpty())) {
            return true;
        }
        BdpAppInfoUtil bdpAppInfoUtil = BdpAppInfoUtil.getInstance();
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            appId = appInfo.getAppId();
        } else {
            appId = null;
        }
        String deviceId = bdpAppInfoUtil.getDeviceId(appId);
        Iterator<String> it = getSettingConfig().collectDidWhiteList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), deviceId)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final String cacheHolderName(BdpAppContext bdpAppContext, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (bdpAppContext != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append('_');
            sb.append(bdpAppContext.getAppInfo().hashCode());
            return StringBuilderCache.release(sb);
        }
        return name;
    }

    @JvmStatic
    public static final void removeLooper(BdpAppContext bdpAppContext, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap<String, LooperMonitorHolder> map = mLooperMap;
        synchronized (map) {
            LooperMonitorHolder looperMonitorHolderRemove = map.remove(cacheHolderName(bdpAppContext, name));
            if (looperMonitorHolderRemove != null) {
                looperMonitorHolderRemove.release();
            }
            if (bdpAppContext != null) {
                mPendingLifecycleMap.remove(bdpAppContext);
            }
        }
    }

    public final void startCollectInfo(final int i, final long j, final long j2) {
        final Ref.LongRef longRef = new Ref.LongRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(mCollectTaskGroupId);
        builder.priority(-1);
        builder.delayedMillis(j);
        builder.onIO();
        chainCreate.postOnTask(builder);
        chainCreate.map(new ALambdaS987S0100000_51(longRef, 54)).join(new ALambdaS78S0001000_51(i, 1)).map(new Function2<Flow, HashMap<String, CollectInfo>, Unit>() { // from class: com.tt.miniapp.monitor.thread.ThreadMonitor.startCollectInfo.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, HashMap<String, CollectInfo> map) {
                Flow map2 = flow;
                HashMap<String, CollectInfo> it = map;
                Intrinsics.checkNotNullParameter(map2, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                HashMap<Integer, Flow> map3 = ThreadMonitor.mCollectFlowMap;
                int i2 = i;
                synchronized (map3) {
                    ThreadMonitor.mCollectFlowMap.remove(Integer.valueOf(i2));
                }
                ThreadMonitor.uploadMonitorEvent(i, j, j2, longRef.element, it);
                return Unit.INSTANCE;
            }
        }).start(new Function1<Flow, Unit>() { // from class: com.tt.miniapp.monitor.thread.ThreadMonitor.startCollectInfo.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow) {
                Flow it = flow;
                Intrinsics.checkNotNullParameter(it, "it");
                HashMap<Integer, Flow> map = ThreadMonitor.mCollectFlowMap;
                int i2 = i;
                synchronized (map) {
                    ThreadMonitor.mCollectFlowMap.put(Integer.valueOf(i2), it);
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void addLooper(final BdpAppContext bdpAppContext, String name, Looper looper) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(looper, "looper");
        if (!mMonitorEnable) {
            return;
        }
        HashMap<String, LooperMonitorHolder> map = mLooperMap;
        synchronized (map) {
            LooperMonitorHolder looperMonitorHolder = new LooperMonitorHolder(bdpAppContext, name, looper);
            looperMonitorHolder.monitor.setExecuteWarnThreshold(getExecuteWarnThresholdMs(looperMonitorHolder.name));
            map.put(looperMonitorHolder.cacheName, looperMonitorHolder);
            looperMonitorHolder.monitor.startMonitor(looperMonitorHolder);
        }
        if (bdpAppContext != null && deviceIdAllow(bdpAppContext) && channelAllow()) {
            AtomicBoolean atomicBoolean = isCollectHasStart;
            if (!atomicBoolean.get()) {
                if (bdpAppContext.getAppInfo().getAppId() != null) {
                    if (!allowAppContext(bdpAppContext)) {
                        return;
                    }
                    synchronized (atomicBoolean) {
                        if (atomicBoolean.get()) {
                            return;
                        }
                        atomicBoolean.set(true);
                        int startUpIntervalListIndex = getSettingConfig().getStartUpIntervalListIndex();
                        long collectIntervalMs = getCollectIntervalMs();
                        if (collectIntervalMs >= 0) {
                            INSTANCE.startCollectInfo(startUpIntervalListIndex, collectIntervalMs, getSettingConfig().getStartUpTotalInterval());
                            return;
                        }
                        return;
                    }
                }
                HashMap<BdpAppContext, LifecycleObserver> map2 = mPendingLifecycleMap;
                synchronized (map2) {
                    if (map2.containsKey(bdpAppContext)) {
                        return;
                    }
                    ILifecycleObserver iLifecycleObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.monitor.thread.ThreadMonitor$addLooper$3$lifecycle$1
                        @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
                        public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (bdpAppContext.getAppInfo().getAppId() != null) {
                                if (!ThreadMonitor.allowAppContext(bdpAppContext)) {
                                    bdpAppContext.removeLifeObserver(this);
                                    return;
                                }
                                AtomicBoolean atomicBoolean2 = ThreadMonitor.isCollectHasStart;
                                synchronized (atomicBoolean2) {
                                    if (!atomicBoolean2.get()) {
                                        atomicBoolean2.set(true);
                                        int startUpIntervalListIndex2 = ThreadMonitor.getSettingConfig().getStartUpIntervalListIndex();
                                        long collectIntervalMs2 = ThreadMonitor.getCollectIntervalMs();
                                        if (collectIntervalMs2 >= 0) {
                                            ThreadMonitor.INSTANCE.startCollectInfo(startUpIntervalListIndex2, collectIntervalMs2, ThreadMonitor.getSettingConfig().getStartUpTotalInterval());
                                        }
                                    }
                                }
                            } else if (event.compareTo(Lifecycle.Event.ON_START) > 0) {
                                bdpAppContext.removeLifeObserver(this);
                                HashMap<BdpAppContext, LifecycleObserver> map3 = ThreadMonitor.mPendingLifecycleMap;
                                BdpAppContext bdpAppContext2 = bdpAppContext;
                                synchronized (map3) {
                                    map3.remove(bdpAppContext2);
                                }
                            }
                            if (ThreadMonitor.isCollectHasStart.get()) {
                                HashMap<BdpAppContext, LifecycleObserver> map4 = ThreadMonitor.mPendingLifecycleMap;
                                synchronized (map4) {
                                    for (Map.Entry<BdpAppContext, LifecycleObserver> entry : map4.entrySet()) {
                                        entry.getKey().removeLifeObserver(entry.getValue());
                                    }
                                    ThreadMonitor.mPendingLifecycleMap.clear();
                                }
                            }
                        }
                    };
                    map2.put(bdpAppContext, iLifecycleObserver);
                    bdpAppContext.addLifeObserver(iLifecycleObserver);
                }
            }
        }
    }

    @JvmStatic
    public static final void uploadMonitorEvent(int i, long j, long j2, long j3, HashMap<String, CollectInfo> map) {
        int i2;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, CollectInfo>> it = map.entrySet().iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, CollectInfo> next = it.next();
            if (Intrinsics.areEqual(next.getKey(), "IPC")) {
                IpcMonitorInterceptor.IpcCollectInfo ipcCollectInfo = next.getValue().ipcCollectInfo;
                if (ipcCollectInfo != null && DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("uploadMonitorEvent index:");
                    sb.append(i);
                    sb.append(" curTime::");
                    sb.append(j3);
                    sb.append(' ');
                    sb.append(next.getKey());
                    sb.append(" -> aveDurationUs:");
                    sb.append(ipcCollectInfo.avgDurationUs);
                    sb.append(" ipcCount:");
                    sb.append(ipcCollectInfo.ipcCount);
                    sb.append("; maxConcurrent:");
                    sb.append(ipcCollectInfo.maxConcurrent);
                    BdpLogger.d("ThreadMonitor", StringBuilderCache.release(sb));
                }
            } else if (DebugUtil.DEBUGLOG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadMonitorEvent index:");
                sb2.append(i);
                sb2.append(" curTime::");
                sb2.append(j3);
                sb2.append(' ');
                sb2.append(next.getKey());
                sb2.append(" -> scheduleCount:");
                sb2.append(next.getValue().statistics.getScheduleCount());
                sb2.append(" scheduleDurationUs:");
                sb2.append(next.getValue().statistics.getScheduleDurationUs());
                sb2.append("; runCount:");
                sb2.append(next.getValue().statistics.getExecuteCount());
                sb2.append(" runDurUs:");
                sb2.append(next.getValue().statistics.getExecuteDurationUs());
                sb2.append(" maxConcurrent:");
                sb2.append(next.getValue().maxConcurrent);
                BdpLogger.d("ThreadMonitor", StringBuilderCache.release(sb2));
            }
            BdpAppContext bdpAppContext = next.getValue().appContext;
            if (bdpAppContext == null) {
                arrayList.add(next.getValue());
            } else {
                ArrayList arrayList2 = (ArrayList) map2.get(bdpAppContext);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    map2.put(bdpAppContext, arrayList2);
                }
                arrayList2.add(next.getValue());
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            BdpAppContext bdpAppContext2 = (BdpAppContext) entry.getKey();
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_thread_monitor", bdpAppContext2, bdpAppContext2.getAppInfo().getSchemeInfo(), bdpAppContext2.getAppInfo().getMetaInfo());
            builder.kv("processors", Integer.valueOf(processors));
            builder.kv("process_name", ProcessUtil.getCurProcessName(hostApplication));
            builder.kv("process_startup_dur_ms", Long.valueOf(j3 - processStartUpTimeMs));
            builder.kv("collect_interval_ms", Long.valueOf(j));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i);
            sb3.append('-');
            sb3.append(j2 / 1000.0f);
            builder.kv("collect_count", StringBuilderCache.release(sb3));
            builder.kv("setting_version", Integer.valueOf(getSettingConfig().version));
            Long l = ((CollectInfo) ((ArrayList) entry.getValue()).get(i2)).contextStartUpTimeMs;
            if (l != null) {
                builder.kv("miniapp_startup_dur_ms", Long.valueOf(j3 - l.longValue()));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CollectInfo collectInfo = (CollectInfo) it2.next();
                if (Intrinsics.areEqual(collectInfo.name, "IPC")) {
                    IpcMonitorInterceptor.IpcCollectInfo ipcCollectInfo2 = collectInfo.ipcCollectInfo;
                    if (ipcCollectInfo2 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(collectInfo.name);
                        sb4.append("_max_concurrent");
                        builder.kv(StringBuilderCache.release(sb4), Long.valueOf(ipcCollectInfo2.maxConcurrent));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(collectInfo.name);
                        sb5.append("_ipc_count");
                        builder.kv(StringBuilderCache.release(sb5), Long.valueOf(ipcCollectInfo2.ipcCount));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(collectInfo.name);
                        sb6.append("_execute_us");
                        builder.kv(StringBuilderCache.release(sb6), Long.valueOf(ipcCollectInfo2.avgDurationUs));
                    }
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(collectInfo.name);
                    sb7.append("_schedule_us");
                    builder.kv(StringBuilderCache.release(sb7), Long.valueOf(collectInfo.statistics.getScheduleDurationUs()));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(collectInfo.name);
                    sb8.append("_execute_us");
                    builder.kv(StringBuilderCache.release(sb8), Long.valueOf(collectInfo.statistics.getExecuteDurationUs()));
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(collectInfo.name);
                    sb9.append("_task_count");
                    builder.kv(StringBuilderCache.release(sb9), Long.valueOf(collectInfo.statistics.getExecuteCount()));
                    if (Intrinsics.areEqual(collectInfo.name, "OWN") || Intrinsics.areEqual(collectInfo.name, "CPU") || Intrinsics.areEqual(collectInfo.name, "IO")) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append(collectInfo.name);
                        sb10.append("_max_concurrent");
                        builder.kv(StringBuilderCache.release(sb10), Integer.valueOf(collectInfo.maxConcurrent));
                    }
                }
            }
            for (CollectInfo collectInfo2 : (Iterable) entry.getValue()) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(collectInfo2.name);
                sb11.append("_schedule_us");
                builder.kv(StringBuilderCache.release(sb11), Long.valueOf(collectInfo2.statistics.getScheduleDurationUs()));
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(collectInfo2.name);
                sb12.append("_execute_us");
                builder.kv(StringBuilderCache.release(sb12), Long.valueOf(collectInfo2.statistics.getExecuteDurationUs()));
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(collectInfo2.name);
                sb13.append("_task_count");
                builder.kv(StringBuilderCache.release(sb13), Long.valueOf(collectInfo2.statistics.getExecuteCount()));
            }
            builder.flush();
            i2 = 0;
        }
    }
}
