package com.bytedance.ug.sdk.luckydog.api.task.taskmanager;

import O.O;
import X.C150M;
import X.C20300814Ot;
import X.C20475914xW;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.model.TaskCacheClearCase;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS166S1100000_41;
import kotlin.jvm.internal.ALambdaS264S0300000_41;
import kotlin.jvm.internal.ALambdaS315S0300000_41;
import kotlin.jvm.internal.ALambdaS54S2100000_41;
import kotlin.jvm.internal.ALambdaS68S1300000_41;
import kotlin.jvm.internal.ALambdaS7S3200000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.ALambdaS92S1000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class ActionTaskManager extends EmptyLifecycleCallback {
    public static final ActionTaskManager INSTANCE;
    public static final /* synthetic */ KProperty[] a;
    public static final String b;
    public static final AtomicBoolean c;
    public static final AtomicBoolean d;
    public static final AtomicBoolean e;
    public static final AtomicLong f;
    public static final AtomicLong g;
    public static final Lazy h;
    public static final ConcurrentHashMap<String, BaseActionTaskExecutor> i;
    public static final ConcurrentHashMap<String, Pair<Long, CacheTaskModel>> j;
    public static final ActionTaskManager$executeCallback$1 k;

    public static ConcurrentHashMap LJJI() {
        Lazy lazy = h;
        KProperty[] kPropertyArr = a;
        return (ConcurrentHashMap) lazy.getValue();
    }

    public final ConcurrentHashMap<String, BaseActionTaskExecutor> getRunningExecutor() {
        return i;
    }

    public final ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> getExecutorsMap() {
        return LJJI();
    }

    public final long getTime() {
        TimeManager timeManagerInst = TimeManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
        long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
        if (currentTimeStamp == 0) {
            return System.currentTimeMillis();
        }
        return currentTimeStamp;
    }

    public final void debugClearAll() {
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            LuckyDogLogger.d(b, "清除所有任务和缓存");
            for (Map.Entry<String, BaseActionTaskExecutor> entry : i.entrySet()) {
                Intrinsics.checkExpressionValueIsNotNull(entry, "itor.next()");
                Map.Entry<String, BaseActionTaskExecutor> entry2 = entry;
                BaseActionTaskExecutor value = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                String taskType = value.getTaskType();
                if (Intrinsics.areEqual(taskType, "nounique_task_type") || Intrinsics.areEqual(taskType, "unique_task_type") || Intrinsics.areEqual(taskType, "custom_unique_task_type")) {
                    entry2.getValue().stop();
                }
            }
            i.clear();
            j.clear();
            LJJIJIIJIL(new JSONObject());
            LuckyDogLogger.d(b, "清除所有任务和缓存成功");
        }
    }

    public final JSONObject getCachedTask() {
        try {
            TaskManagerConstants taskManagerConstants = TaskManagerConstants.INSTANCE;
            taskManagerConstants.getClass();
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance(TaskManagerConstants.LIZIZ);
            taskManagerConstants.getClass();
            String pref = sharePrefHelper.getPref(TaskManagerConstants.LIZJ, "");
            if (TextUtils.isEmpty(pref)) {
                return new JSONObject();
            }
            return new JSONObject(pref);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "getCachedTask", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, ExtsKt.LIZ("getCachedTask()", th.getLocalizedMessage()), th);
            return new JSONObject();
        }
    }

    public final void debugPauseAll() {
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            LuckyDogLogger.d(b, "暂停所有任务");
            for (Map.Entry<String, BaseActionTaskExecutor> entry : i.entrySet()) {
                Intrinsics.checkExpressionValueIsNotNull(entry, "itor.next()");
                Map.Entry<String, BaseActionTaskExecutor> entry2 = entry;
                BaseActionTaskExecutor value = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                String taskType = value.getTaskType();
                if (Intrinsics.areEqual(taskType, "nounique_task_type") || Intrinsics.areEqual(taskType, "unique_task_type") || Intrinsics.areEqual(taskType, "custom_unique_task_type")) {
                    entry2.getValue().pause();
                }
            }
            i.clear();
            LuckyDogLogger.d(b, "暂停所有任务时把内存中的缓存全部存进SP");
            for (Map.Entry<String, Pair<Long, CacheTaskModel>> entry3 : j.entrySet()) {
                String key = entry3.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                LJJIJIIJI(key, entry3.getValue().getSecond());
            }
            LuckyDogLogger.d(b, "暂停所有任务完成");
        }
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager$executeCallback$1] */
    static {
        boolean z;
        boolean z2;
        boolean z3 = true;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ActionTaskManager.class), "executorMap", "getExecutorMap()Ljava/util/concurrent/ConcurrentHashMap;");
        Reflection.property1(propertyReference1Impl);
        a = new KProperty[]{propertyReference1Impl};
        ActionTaskManager actionTaskManager = new ActionTaskManager();
        INSTANCE = actionTaskManager;
        b = "ActionTaskManager";
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        c = atomicBoolean;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        d = atomicBoolean2;
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(true);
        e = atomicBoolean3;
        AtomicLong atomicLong = new AtomicLong(172800000L);
        f = atomicLong;
        AtomicLong atomicLong2 = new AtomicLong(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        g = atomicLong2;
        LifecycleSDK.registerAppLifecycleCallback(actionTaskManager);
        TaskManagerConstants.INSTANCE.getClass();
        String pref = SharePrefHelper.getInstance(TaskManagerConstants.LIZIZ).getPref(TaskManagerConstants.LIZLLL, "");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(pref)) {
            try {
                JSONObject jSONObject = new JSONObject(pref);
                if (jSONObject.optInt("cold_start_restore_enable") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                atomicBoolean.set(z);
                if (jSONObject.optInt("enter_back_save_enable") == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                atomicBoolean2.set(z2);
                if (jSONObject.optInt("task_manager_enable") != 1) {
                    z3 = false;
                }
                atomicBoolean3.set(z3);
                atomicLong.set(jSONObject.optLong("expire_interval_ms"));
                atomicLong2.set(jSONObject.optLong("cache_interval_ms"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i(b, th.getLocalizedMessage(), th);
            }
        }
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init onCall! coldStartRestoreEnable: ");
        sb.append(c.get());
        sb.append(", enterBackSaveEnable: ");
        sb.append(d.get());
        sb.append(", taskManagerEnable: ");
        sb.append(e.get());
        sb.append(", EXPIRE_INTERVAL: ");
        sb.append(f.get());
        sb.append(", CACHE_INTERVAL: ");
        sb.append(g.get());
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        h = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(86));
        i = new ConcurrentHashMap<>();
        j = new ConcurrentHashMap<>();
        k = new IExecuteCallback() { // from class: com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager$executeCallback$1
            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback
            public final synchronized void onComplete(ActionTaskModel actionTaskModel) {
                String taskType = actionTaskModel.getTaskType();
                String globalTaskId = actionTaskModel.getGlobalTaskId();
                ActionTaskManager actionTaskManager2 = ActionTaskManager.INSTANCE;
                Object[] objArr = {taskType, globalTaskId};
                actionTaskManager2.getClass();
                if (ActionTaskManager.LJJII(objArr)) {
                    return;
                }
                String str2 = ActionTaskManager.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("taskType = ");
                sb2.append(taskType);
                sb2.append(", globalTaskId = ");
                sb2.append(globalTaskId);
                sb2.append(" 的任务触发【完成】回调");
                LuckyDogLogger.i(str2, StringBuilderCache.release(sb2));
                actionTaskManager2.LJIJI(globalTaskId);
                JSONObject jSONObject2 = new JSONObject();
                try {
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager$executeCallback$1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogMonitor.onMonitorEvent("task_manager_task_create_time_is_null", new JSONObject());
                    LuckyDogLogger.e(ActionTaskManager.b, ExtsKt.LIZ("onComplete", th2.getLocalizedMessage()), th2);
                }
                if (actionTaskModel.getCreateTime() != null) {
                    long time = actionTaskManager2.getTime();
                    Long createTime = actionTaskModel.getCreateTime();
                    if (createTime == null) {
                        Intrinsics.throwNpe();
                    }
                    jSONObject2.put("task_duration", (time - createTime.longValue()) / 1000);
                    ActionTaskManager actionTaskManager3 = ActionTaskManager.INSTANCE;
                    actionTaskManager3.getClass();
                    ActionTaskManager.LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_complete", jSONObject2);
                    actionTaskManager3.LJJIIJ(globalTaskId);
                    return;
                }
                ActionTaskManager actionTaskManager32 = ActionTaskManager.INSTANCE;
                actionTaskManager32.getClass();
                ActionTaskManager.LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_complete", jSONObject2);
                actionTaskManager32.LJJIIJ(globalTaskId);
                return;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback
            public final void onUpdate(ActionTaskModel actionTaskModel) {
                BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ;
                long jLongValue;
                Long first;
                String taskType = actionTaskModel.getTaskType();
                String globalTaskId = actionTaskModel.getGlobalTaskId();
                Object cacheJson = actionTaskModel.getCacheJson();
                ActionTaskManager actionTaskManager2 = ActionTaskManager.INSTANCE;
                String str2 = ActionTaskManager.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("taskType = ");
                sb2.append(taskType);
                sb2.append(", globalTaskId = ");
                sb2.append(globalTaskId);
                sb2.append(" 的任务触发【更新】回调, 更新数据 = ");
                if (cacheJson == null) {
                    cacheJson = "nil";
                }
                sb2.append(cacheJson);
                LuckyDogLogger.i(str2, StringBuilderCache.release(sb2));
                try {
                    Object[] objArr = {taskType, globalTaskId};
                    actionTaskManager2.getClass();
                    if (!ActionTaskManager.LJJII(objArr) && (baseActionTaskExecutorLJJIJLIJ = ActionTaskManager.LJJIJLIJ(globalTaskId)) != null && baseActionTaskExecutorLJJIJLIJ.needPersistence()) {
                        CacheTaskModel cacheTaskModel = new CacheTaskModel("", actionTaskManager2.getTime() + ActionTaskManager.f.get(), actionTaskModel);
                        ConcurrentHashMap<String, Pair<Long, CacheTaskModel>> concurrentHashMap = ActionTaskManager.j;
                        Pair<Long, CacheTaskModel> pair = concurrentHashMap.get(globalTaskId);
                        if (pair == null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("内存中没有globalTaskId = ");
                            sb3.append(globalTaskId);
                            sb3.append(" 的缓存任务 直接开始本地持久化存储");
                            LuckyDogLogger.i(str2, StringBuilderCache.release(sb3));
                            actionTaskManager2.LJJIJIIJI(globalTaskId, cacheTaskModel);
                            concurrentHashMap.put(globalTaskId, new Pair<>(Long.valueOf(actionTaskManager2.getTime() + ActionTaskManager.g.get()), cacheTaskModel));
                            return;
                        }
                        if (actionTaskManager2.getTime() >= pair.getFirst().longValue()) {
                            LuckyDogLogger.i(str2, "超过内存缓存的时限 开始本地持久化存储");
                            actionTaskManager2.LJJIJIIJI(globalTaskId, cacheTaskModel);
                            concurrentHashMap.put(globalTaskId, new Pair<>(Long.valueOf(actionTaskManager2.getTime() + ActionTaskManager.g.get()), cacheTaskModel));
                            return;
                        }
                        LuckyDogLogger.i(str2, "还没到内存缓存的时限, 值更新内存中的内容但不更新上次存储时间, 等待下一次update");
                        Pair<Long, CacheTaskModel> pair2 = concurrentHashMap.get(globalTaskId);
                        if (pair2 != null && (first = pair2.getFirst()) != null) {
                            jLongValue = first.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        concurrentHashMap.put(globalTaskId, new Pair<>(Long.valueOf(jLongValue), cacheTaskModel));
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager$executeCallback$1", "ou", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e(ActionTaskManager.b, ExtsKt.LIZ("onUpdate", th2.getLocalizedMessage()), th2);
                }
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback
            public final synchronized void onFailure(ActionTaskModel actionTaskModel, String str2) {
                Object objCreateFailure;
                String taskType = actionTaskModel.getTaskType();
                String globalTaskId = actionTaskModel.getGlobalTaskId();
                Object[] objArr = {taskType, globalTaskId};
                ActionTaskManager.INSTANCE.getClass();
                if (ActionTaskManager.LJJII(objArr)) {
                    return;
                }
                String str3 = ActionTaskManager.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("taskType = ");
                sb2.append(taskType);
                sb2.append(", globalTaskId = ");
                sb2.append(globalTaskId);
                sb2.append(" 的任务触发【失败】回调");
                LuckyDogLogger.i(str3, StringBuilderCache.release(sb2));
                JSONObject jSONObject2 = new JSONObject();
                try {
                    objCreateFailure = jSONObject2.put(MiPushCommandMessage.KEY_REASON, str2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager$executeCallback$1", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    LuckyDogLogger.e(ActionTaskManager.b, ExtsKt.LIZ("onFailure", thM1869exceptionOrNullimpl.getLocalizedMessage()), thM1869exceptionOrNullimpl);
                }
                ActionTaskManager actionTaskManager2 = ActionTaskManager.INSTANCE;
                actionTaskManager2.getClass();
                ActionTaskManager.LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_failure", jSONObject2);
                actionTaskManager2.LJIJI(globalTaskId);
                actionTaskManager2.LJJIIJ(globalTaskId);
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback
            public final synchronized void onOpenResult(ActionTaskModel actionTaskModel, boolean z4, String str2, boolean z5) {
                String taskType = actionTaskModel.getTaskType();
                String globalTaskId = actionTaskModel.getGlobalTaskId();
                Object[] objArr = {taskType, globalTaskId};
                ActionTaskManager.INSTANCE.getClass();
                if (ActionTaskManager.LJJII(objArr)) {
                    return;
                }
                String str3 = ActionTaskManager.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("taskType = ");
                sb2.append(taskType);
                sb2.append(", globalTaskId = ");
                sb2.append(globalTaskId);
                sb2.append(" 的任务触发【开启结果】回调, 开启成功 = ");
                sb2.append(z4);
                sb2.append(", 失败原因 = ");
                sb2.append(str2);
                sb2.append(", 是否清存储: ");
                sb2.append(z5);
                LuckyDogLogger.i(str3, StringBuilderCache.release(sb2));
                ExtsKt.onTrue(z4, new ALambdaS925S0100000_41(actionTaskModel, 23));
                ExtsKt.onFalse(z4, new ALambdaS54S2100000_41(globalTaskId, str2, actionTaskModel, 0));
                ExtsKt.onTrue(z5, new ALambdaS92S1000000_41(globalTaskId, 3));
            }
        };
    }

    public static BaseActionTaskExecutor LJJIJLIJ(String str) {
        return i.get(str);
    }

    public final void LJIJI(String str) {
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("释放执行类的实例: globalTaskId:");
        sb.append(str);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        i.remove(str);
        j.remove(str);
    }

    public final boolean LJIJJLI(ActionTaskModel actionTaskModel) throws JSONException {
        BaseActionTaskExecutor baseActionTaskExecutorLJJIFFI = LJJIFFI(actionTaskModel, "cache");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        ALambdaS315S0300000_41 aLambdaS315S0300000_41 = new ALambdaS315S0300000_41(actionTaskModel, baseActionTaskExecutorLJJIFFI, booleanRef, 12);
        Long l = actionTaskModel.LJIIJJI;
        if (l != null && getTime() > l.longValue()) {
            actionTaskModel.LJIIL = Integer.valueOf(TaskCacheClearCase.CASE_VALID_EXPIRE.getValue());
            LJIJJ(actionTaskModel, baseActionTaskExecutorLJJIFFI);
        } else {
            aLambdaS315S0300000_41.invoke();
        }
        return booleanRef.element;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r1.remove();
        LJJIJIIJIL(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJJIIJ(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            org.json.JSONObject r2 = r3.getCachedTask()     // Catch: java.lang.Throwable -> L23
            java.util.Iterator r1 = r2.keys()     // Catch: java.lang.Throwable -> L23
        L9:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L21
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L23
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L23
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L9
            r1.remove()     // Catch: java.lang.Throwable -> L23
            r3.LJJIJIIJIL(r2)     // Catch: java.lang.Throwable -> L23
        L21:
            monitor-exit(r3)
            return
        L23:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.LJJIIJ(java.lang.String):void");
    }

    public final synchronized void LJJIJIIJIL(JSONObject jSONObject) {
        try {
            TaskManagerConstants.INSTANCE.getClass();
            SharePrefHelper.getInstance(TaskManagerConstants.LIZIZ).setPref(TaskManagerConstants.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "saca", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, ExtsKt.LIZ("saveCache", th.getLocalizedMessage()), th);
        }
    }

    public final void LJJIJL(String str) {
        BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ = LJJIJLIJ(str);
        if (baseActionTaskExecutorLJJIJLIJ != null) {
            baseActionTaskExecutorLJJIJLIJ.stop();
        }
        LJJIIJ(str);
        LJIJI(str);
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop task globalTaskId = ");
        sb.append(str);
        sb.append(" 的任务被动停止了");
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
    }

    public final boolean isActivityTaskSchema(String str) {
        LuckyDogLogger.i(b, O.C("isActivityTaskSchema call, url = ", str));
        boolean zAreEqual = false;
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                zAreEqual = Intrinsics.areEqual(uri.getPath(), "/activity_task");
                return zAreEqual;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "isActivityTaskSchema", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e(b, ExtsKt.LIZ("isActivityTaskSchema", th.getLocalizedMessage()), th);
            }
        }
        return zAreEqual;
    }

    public static CacheTaskModel LJJ(String str) {
        Object objCreateFailure;
        try {
            Object objFromJson = new Gson().fromJson(str, CacheTaskModel.class);
            ((CacheTaskModel) objFromJson).LIZ().setFrom("cache");
            objCreateFailure = (CacheTaskModel) objFromJson;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "gcacmod", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LuckyDogLogger.e(b, "发生JsonSyntaxException: cacheStr: ".concat(str), thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (CacheTaskModel) objCreateFailure;
    }

    public static boolean LJJII(Object... objArr) {
        try {
            for (Object obj : objArr) {
                if (obj == null) {
                    LuckyDogLogger.e(b, ExtsKt.LIZ("hasNull", "java null object were assign to notNull kotlin param"), new Throwable(""));
                    LuckyDogMonitor.onMonitorEvent("task_manager_monitor_not_null_object_error", new JSONObject());
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "hasNull", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, th.getLocalizedMessage());
        }
        return false;
    }

    public final synchronized void debugRegisterClazz(ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> concurrentHashMap) {
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            LuckyDogLogger.e(b, "注册debug工具的执行类");
            try {
                for (Map.Entry<String, Class<? extends BaseActionTaskExecutor>> entry : concurrentHashMap.entrySet()) {
                    String key = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                    Class<? extends BaseActionTaskExecutor> value = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                    registerClazz(key, value, false);
                }
                LuckyDogLogger.i(b, "注册debug工具的执行类成功");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "debugRegisterClazz", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e(b, ExtsKt.LIZ("debugRegisterClazz", th.getLocalizedMessage()), th);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        String str = b;
        LuckyDogLogger.i(str, "退到后台 主动持久化一波在内存中的任务");
        if (!d.get()) {
            LuckyDogLogger.i(str, "进入后台存储开关关闭 取消持久化");
            return;
        }
        ConcurrentHashMap<String, Pair<Long, CacheTaskModel>> concurrentHashMap = j;
        if (concurrentHashMap.entrySet().size() == 0) {
            LuckyDogLogger.i(str, "内存中没有缓存任何任务, 跳过");
            return;
        }
        for (Map.Entry<String, Pair<Long, CacheTaskModel>> entry : concurrentHashMap.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
            LJJIJIIJI(key, entry.getValue().getSecond());
        }
        j.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x009f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r2 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.b
            java.lang.String r1 = "尝试从持久化存储中自动恢复taskType = "
            java.lang.String r0 = " 的任务, taskType=null即所有任务"
            java.lang.String r0 = O.O.C(r1, r11, r0)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            org.json.JSONObject r7 = r10.getCachedTask()     // Catch: java.lang.Throwable -> Laf
            java.util.Iterator r9 = r7.keys()     // Catch: java.lang.Throwable -> Laf
        L15:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> Laf
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> Laf
            if (r0 != 0) goto L29
            java.lang.String r0 = ""
        L29:
            com.bytedance.ug.sdk.luckydog.api.task.taskmanager.CacheTaskModel r2 = LJJ(r0)     // Catch: java.lang.Throwable -> Laf
            if (r2 == 0) goto L15
            com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel r6 = r2.LIZ()     // Catch: java.lang.Throwable -> Laf
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Laf
            r8.<init>()     // Catch: java.lang.Throwable -> Laf
            java.lang.Long r1 = r6.LJIIJJI     // Catch: java.lang.Throwable -> Laf
            if (r11 == 0) goto L49
            java.lang.String r0 = r6.getTaskType()     // Catch: java.lang.Throwable -> Laf
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)     // Catch: java.lang.Throwable -> Laf
            r0 = r0 ^ 1
            if (r0 == 0) goto L49
            goto L15
        L49:
            java.lang.String r0 = r2.LIZJ()     // Catch: java.lang.Throwable -> Laf
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Laf
            if (r0 != 0) goto L5b
            java.lang.String r1 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.b     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = "identifier不为空, 不自动恢复"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)     // Catch: java.lang.Throwable -> Laf
            goto L15
        L5b:
            java.lang.String r0 = "cache"
            com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor r5 = r10.LJJIFFI(r6, r0)     // Catch: java.lang.Throwable -> Laf
            if (r1 == 0) goto L7f
            long r3 = r10.getTime()     // Catch: java.lang.Throwable -> Laf
            long r1 = r1.longValue()     // Catch: java.lang.Throwable -> Laf
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L98
            com.bytedance.ug.sdk.luckydog.api.model.TaskCacheClearCase r0 = com.bytedance.ug.sdk.luckydog.api.model.TaskCacheClearCase.CASE_VALID_EXPIRE     // Catch: java.lang.Throwable -> Laf
            int r0 = r0.getValue()     // Catch: java.lang.Throwable -> Laf
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Laf
            r6.LJIIL = r0     // Catch: java.lang.Throwable -> Laf
        L7b:
            r10.LJIJJ(r6, r5)     // Catch: java.lang.Throwable -> Laf
            goto L15
        L7f:
            long r3 = r10.getTime()     // Catch: java.lang.Throwable -> Laf
            long r1 = r2.LIZIZ()     // Catch: java.lang.Throwable -> Laf
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L98
            com.bytedance.ug.sdk.luckydog.api.model.TaskCacheClearCase r0 = com.bytedance.ug.sdk.luckydog.api.model.TaskCacheClearCase.CASE_CACHE_EXPIRE     // Catch: java.lang.Throwable -> Laf
            int r0 = r0.getValue()     // Catch: java.lang.Throwable -> Laf
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Laf
            r6.LJIIL = r0     // Catch: java.lang.Throwable -> Laf
            goto L7b
        L98:
            java.lang.String r0 = "luckydog_task_manager_begin_open"
            LJJIIJZLJL(r6, r0, r8)     // Catch: java.lang.Throwable -> Laf
            if (r5 == 0) goto L15
            com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager r0 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.INSTANCE     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = r6.getGlobalTaskId()     // Catch: java.lang.Throwable -> Laf
            LJIJ(r5, r0)     // Catch: java.lang.Throwable -> Laf
            com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager$executeCallback$1 r0 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.k     // Catch: java.lang.Throwable -> Laf
            r5.resume(r6, r0)     // Catch: java.lang.Throwable -> Laf
            goto L15
        Laf:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager"
            java.lang.String r2 = "restoreCacheTask"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.b
            java.lang.String r0 = r4.getLocalizedMessage()
            java.lang.String r0 = com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt.LIZ(r2, r0)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r1, r0, r4)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.LJJIJ(java.lang.String):void");
    }

    public final void handleSchema(String str) {
        String str2;
        String str3 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("任务管理器成功匹配path, 开始解析schema: ");
        sb.append(str);
        LuckyDogLogger.i(str3, StringBuilderCache.release(sb));
        C20475914xW.LIZIZ.set(false);
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("luckydog_target_page");
            String str4 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("luckydog_task_type");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            String queryParameter3 = uri.getQueryParameter("luckydog_unique_type");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            String queryParameter4 = uri.getQueryParameter("luckydog_activity_id");
            if (queryParameter4 == null) {
                queryParameter4 = "";
            }
            String queryParameter5 = uri.getQueryParameter("luckydog_task_token");
            if (queryParameter5 == null) {
                queryParameter5 = "";
            }
            String queryParameter6 = uri.getQueryParameter("luckydog_task_id");
            if (queryParameter6 == null) {
                queryParameter6 = "";
            }
            String queryParameter7 = uri.getQueryParameter("luckydog_global_task_id");
            if (queryParameter7 == null) {
                queryParameter7 = "";
            }
            JSONObject jSONObject = new JSONObject();
            for (String str5 : uri.getQueryParameterNames()) {
                jSONObject.put(str5, uri.getQueryParameter(str5));
            }
            String queryParameter8 = uri.getQueryParameter("luckydog_api_extra");
            if (queryParameter8 == null) {
                queryParameter8 = "";
            }
            String queryParameter9 = uri.getQueryParameter("luckydog_reflow_schema_append_extra");
            if (queryParameter9 == null) {
                queryParameter9 = "";
            }
            String queryParameter10 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
            if (queryParameter10 != null) {
                str4 = queryParameter10;
            }
            if (TextUtils.isEmpty(queryParameter3)) {
                str2 = queryParameter2;
            } else {
                str2 = queryParameter3;
            }
            ActionTaskModel actionTaskModel = new ActionTaskModel(queryParameter7, queryParameter2, queryParameter6, queryParameter5, queryParameter, queryParameter4, str4, jSONObject, null, "schema", str2, queryParameter8, queryParameter9, 6656);
            LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_receive", null);
            String str6 = b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("任务管理器解析schema参数: globalTaskId: ");
            sb2.append(queryParameter7);
            sb2.append(", taskId: ");
            sb2.append(queryParameter6);
            sb2.append(", taskType: ");
            sb2.append(queryParameter2);
            sb2.append(", uniqueType: ");
            sb2.append(queryParameter3);
            sb2.append(" actId: ");
            sb2.append(queryParameter4);
            sb2.append(", token: ");
            sb2.append(queryParameter5);
            sb2.append(" targetPage: ");
            sb2.append(queryParameter);
            sb2.append(", extra:");
            sb2.append(str4);
            LuckyDogLogger.i(str6, StringBuilderCache.release(sb2));
            try {
                LJIL(actionTaskModel);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "hsc", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e(b, ExtsKt.LIZ("handleSchema", th.getLocalizedMessage()), th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, X.14Ot] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.14Ot] */
    public final void LJIL(ActionTaskModel actionTaskModel) {
        Constructor constructor;
        BaseActionTaskExecutor baseActionTaskExecutor;
        Object objCreateFailure;
        String taskType = actionTaskModel.getTaskType();
        if (TextUtils.isEmpty(actionTaskModel.LJIILIIL)) {
            actionTaskModel.LJIILIIL = taskType;
        }
        String str = actionTaskModel.LJIILIIL;
        if (str == null) {
            str = taskType;
        }
        String globalTaskId = actionTaskModel.getGlobalTaskId();
        actionTaskModel.setCreateTime(Long.valueOf(getTime()));
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("任务管理器开始分发任务：taskType: ");
        sb.append(taskType);
        sb.append(", uniqueType: ");
        sb.append(str);
        sb.append(", globalTaskId: ");
        sb.append(globalTaskId);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        String taskType2 = actionTaskModel.getTaskType();
        String globalTaskId2 = actionTaskModel.getGlobalTaskId();
        String globalTaskId3 = actionTaskModel.getGlobalTaskId();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C20300814Ot(true, 1, "");
        BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ = LJJIJLIJ(globalTaskId3);
        if (baseActionTaskExecutorLJJIJLIJ != null) {
            boolean zStopOldWhenGlobalTaskIdConflict = baseActionTaskExecutorLJJIJLIJ.stopOldWhenGlobalTaskIdConflict();
            ExtsKt.onFalse(zStopOldWhenGlobalTaskIdConflict, new ALambdaS264S0300000_41(baseActionTaskExecutorLJJIJLIJ, actionTaskModel, objectRef, 0));
            ExtsKt.onTrue(zStopOldWhenGlobalTaskIdConflict, new ALambdaS166S1100000_41(baseActionTaskExecutorLJJIJLIJ, globalTaskId3, 2));
        }
        C20300814Ot c20300814Ot = (C20300814Ot) objectRef.element;
        if (c20300814Ot.LIZ) {
            if (!e.get()) {
                c20300814Ot = new C20300814Ot(false, 100001, "switch_off");
            } else if (!TextUtils.isEmpty(actionTaskModel.LIZLLL) && !TextUtils.isEmpty(taskType2) && !TextUtils.isEmpty(globalTaskId2)) {
                if (!LJJI().containsKey(taskType2)) {
                    c20300814Ot = new C20300814Ot(false, 100003, "not_register");
                } else {
                    String taskType3 = actionTaskModel.getTaskType();
                    String str3 = actionTaskModel.LJIILIIL;
                    if (str3 == null) {
                        str3 = taskType3;
                    }
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = new C20300814Ot(true, 1, "");
                    Iterator<Map.Entry<String, BaseActionTaskExecutor>> it = i.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry<String, BaseActionTaskExecutor> next = it.next();
                        Intrinsics.checkExpressionValueIsNotNull(next, "entryIterator.next()");
                        BaseActionTaskExecutor value = next.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                        BaseActionTaskExecutor baseActionTaskExecutor2 = value;
                        if (Intrinsics.areEqual(baseActionTaskExecutor2.getTaskType(), taskType3) && Intrinsics.areEqual(baseActionTaskExecutor2.getSelfActionModel().LJIILIIL, str3) && baseActionTaskExecutor2.isUnique()) {
                            boolean zStopOldWhenUniqueConflict = baseActionTaskExecutor2.stopOldWhenUniqueConflict();
                            ExtsKt.onFalse(zStopOldWhenUniqueConflict, new ALambdaS264S0300000_41(baseActionTaskExecutor2, actionTaskModel, objectRef2, 1));
                            ExtsKt.onTrue(zStopOldWhenUniqueConflict, new ALambdaS925S0100000_41(baseActionTaskExecutor2, 25));
                            break;
                        }
                    }
                    c20300814Ot = (C20300814Ot) objectRef2.element;
                }
            } else {
                c20300814Ot = new C20300814Ot(false, 100002, "params_lack");
            }
        }
        if (!c20300814Ot.LIZ) {
            String str4 = b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("任务分发失败, errorcode: ");
            sb2.append(c20300814Ot.LIZIZ);
            sb2.append(", reason: ");
            sb2.append(c20300814Ot.LIZJ);
            LuckyDogLogger.e(str4, StringBuilderCache.release(sb2));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MiPushCommandMessage.KEY_REASON, c20300814Ot.LIZJ);
                INSTANCE.getClass();
                LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_failure", jSONObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "executeTaskNew", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                LuckyDogLogger.e(b, thM1869exceptionOrNullimpl.getLocalizedMessage());
            }
            LuckyDogSDKApiManager.getInstance().LJIIIIZZ(LuckyDogApiConfigManager.INSTANCE.getAppContext(), actionTaskModel.getTargetPage(), null);
            return;
        }
        LuckyDogLogger.e(b, "任务分发成功 开始实例化任务并执行任务逻辑");
        LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_begin_open", null);
        try {
            Class cls = (Class) LJJI().get(taskType);
            if (cls != null && (constructor = cls.getConstructor(new Class[0])) != null && (baseActionTaskExecutor = (BaseActionTaskExecutor) constructor.newInstance(new Object[0])) != null) {
                baseActionTaskExecutor.beforeOpenTargetPage(actionTaskModel);
                if (!Intrinsics.areEqual(taskType, "luckydog_task_open")) {
                    LuckyDogSDKApiManager.getInstance().LJIIIIZZ(LuckyDogApiConfigManager.INSTANCE.getAppContext(), actionTaskModel.getTargetPage(), null);
                }
                INSTANCE.getClass();
                LJIJ(baseActionTaskExecutor, globalTaskId);
                baseActionTaskExecutor.execute(actionTaskModel, k);
                return;
            }
            LuckyDogSDKApiManager.getInstance().LJIIIIZZ(LuckyDogApiConfigManager.INSTANCE.getAppContext(), actionTaskModel.getTargetPage(), null);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "executeTaskNew", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, ExtsKt.LIZ("executeTask", th2.getLocalizedMessage()), th2);
        }
    }

    public static void LJIJ(BaseActionTaskExecutor baseActionTaskExecutor, String str) {
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("保存执行类的实例: globalTaskId: ");
        sb.append(str);
        sb.append(", 实例: ");
        sb.append(baseActionTaskExecutor.toString());
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        i.put(str, baseActionTaskExecutor);
    }

    public static boolean LJJIII(String str, String str2) {
        for (Map.Entry<String, BaseActionTaskExecutor> entry : i.entrySet()) {
            Intrinsics.checkExpressionValueIsNotNull(entry, "entryIterator.next()");
            BaseActionTaskExecutor value = entry.getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
            BaseActionTaskExecutor baseActionTaskExecutor = value;
            if (Intrinsics.areEqual(baseActionTaskExecutor.getTaskType(), str) && Intrinsics.areEqual(baseActionTaskExecutor.getSelfActionModel().LJIILIIL, str2)) {
                return true;
            }
        }
        return false;
    }

    public final void stashTask(String str, ActionTaskModel actionTaskModel) {
        String globalTaskId = actionTaskModel.getGlobalTaskId();
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("业务主动stash identifier=");
        sb.append(str);
        sb.append(" 的任务, 先pause再存");
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ = LJJIJLIJ(globalTaskId);
        if (baseActionTaskExecutorLJJIJLIJ != null) {
            baseActionTaskExecutorLJJIJLIJ.pause();
        }
        LJIJI(globalTaskId);
        LJJIJIIJI(globalTaskId, new CacheTaskModel(str, getTime() + f.get(), actionTaskModel));
    }

    public final void LJIJJ(ActionTaskModel actionTaskModel, BaseActionTaskExecutor baseActionTaskExecutor) throws JSONException {
        String str = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("globalTaskId等于");
        sb.append(actionTaskModel.getGlobalTaskId());
        sb.append(" 的任务过期了 不恢复执行 从存储中删除 当前getTime():");
        sb.append(getTime());
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        LJJIIJ(actionTaskModel.getGlobalTaskId());
        jSONObject.put(MiPushCommandMessage.KEY_REASON, "task expired");
        LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_failure", jSONObject);
        if (baseActionTaskExecutor != null) {
            baseActionTaskExecutor.onClearExpiredCache(actionTaskModel, actionTaskModel.LJIIL);
        }
    }

    public final synchronized void LJJIJIIJI(String str, CacheTaskModel cacheTaskModel) {
        try {
            LuckyDogLogger.i(b, "开始持久化存储, globalTaskId: " + str + ", 存储结构是: " + cacheTaskModel);
            String json = new Gson().toJson(cacheTaskModel, CacheTaskModel.class);
            JSONObject cachedTask = getCachedTask();
            cachedTask.put(str, json);
            TaskManagerConstants taskManagerConstants = TaskManagerConstants.INSTANCE;
            taskManagerConstants.getClass();
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance(TaskManagerConstants.LIZIZ);
            taskManagerConstants.getClass();
            sharePrefHelper.setPref(TaskManagerConstants.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(cachedTask));
            cacheTaskModel.getClass();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "saca", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, th.getLocalizedMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor] */
    /* JADX WARN: Type inference failed for: r0v23 */
    @Deprecated(message = "use executeTaskNew instead")
    public final synchronized BaseActionTaskExecutor LJJIFFI(ActionTaskModel actionTaskModel, String str) {
        BaseActionTaskExecutor baseActionTaskExecutor;
        Object objCreateFailure;
        Constructor constructor;
        ?? r0;
        String taskType = actionTaskModel.getTaskType();
        String globalTaskId = actionTaskModel.getGlobalTaskId();
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("任务管理器开始通过taskType实例化执行类: taskType:");
        sb.append(taskType);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        baseActionTaskExecutor = null;
        try {
            INSTANCE.getClass();
            if (LJJI().containsKey(taskType)) {
                Class cls = (Class) LJJI().get(taskType);
                boolean zStopOldWhenGlobalTaskIdConflict = false;
                if (cls != null) {
                    constructor = cls.getConstructor(new Class[0]);
                } else {
                    constructor = null;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (constructor == null) {
                    r0 = 0;
                } else {
                    r0 = (BaseActionTaskExecutor) constructor.newInstance(new Object[0]);
                }
                objectRef.element = r0;
                if (r0 != 0) {
                    zStopOldWhenGlobalTaskIdConflict = r0.stopOldWhenGlobalTaskIdConflict();
                }
                BaseActionTaskExecutor baseActionTaskExecutorLJJIJLIJ = LJJIJLIJ(globalTaskId);
                if (baseActionTaskExecutorLJJIJLIJ != null) {
                    ExtsKt.onFalse(zStopOldWhenGlobalTaskIdConflict, new ALambdaS7S3200000_41(objectRef, taskType, globalTaskId, actionTaskModel, str, 0));
                    ExtsKt.onTrue(zStopOldWhenGlobalTaskIdConflict, new ALambdaS7S3200000_41(baseActionTaskExecutorLJJIJLIJ, taskType, globalTaskId, actionTaskModel, str, 1));
                }
                objCreateFailure = (BaseActionTaskExecutor) objectRef.element;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("taskType:");
                sb2.append(taskType);
                sb2.append(" 未注册");
                LuckyDogLogger.e(str2, StringBuilderCache.release(sb2));
                LJJIIZI(str, "not_register", actionTaskModel);
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "getInstanceByType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LuckyDogLogger.e(b, ExtsKt.LIZ("getInstanceByType", thM1869exceptionOrNullimpl.getLocalizedMessage()), thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        BaseActionTaskExecutor baseActionTaskExecutor2 = (BaseActionTaskExecutor) objCreateFailure;
        if (baseActionTaskExecutor2 == null) {
            LuckyDogLogger.e("没有找到'" + taskType + "'对应的Class类, 检查是否注册");
        } else {
            baseActionTaskExecutor = baseActionTaskExecutor2;
        }
        return baseActionTaskExecutor;
    }

    @Deprecated(message = "use executeTaskNew")
    public final void executeTask(final ActionTaskModel actionTaskModel, ITaskDispatchCallback iTaskDispatchCallback) {
        final String taskType = actionTaskModel.getTaskType();
        if (TextUtils.isEmpty(actionTaskModel.LJIILIIL)) {
            actionTaskModel.LJIILIIL = taskType;
        }
        String str = actionTaskModel.LJIILIIL;
        if (str == null) {
            str = taskType;
        }
        final String globalTaskId = actionTaskModel.getGlobalTaskId();
        actionTaskModel.setFrom("host");
        actionTaskModel.setCreateTime(Long.valueOf(getTime()));
        String str2 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("任务管理器开始执行任务：taskType: ");
        sb.append(taskType);
        sb.append(", uniqueType: ");
        sb.append(str);
        sb.append(", globalTaskId: ");
        sb.append(globalTaskId);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_begin_open", null);
        if (!e.get()) {
            LuckyDogLogger.i(str2, "taskManagerEnable = false, 任务管理器开关关闭 不执行");
            LJJIIZI("host", "switch_off", actionTaskModel);
            if (iTaskDispatchCallback != null) {
                iTaskDispatchCallback.onDispatchFail("switch is off return");
                return;
            }
            return;
        }
        try {
            final BaseActionTaskExecutor baseActionTaskExecutorLJJIFFI = LJJIFFI(actionTaskModel, "host");
            if (baseActionTaskExecutorLJJIFFI == null) {
                if (iTaskDispatchCallback != null) {
                    iTaskDispatchCallback.onDispatchFail("executor not register or globalTaskId conflict");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not find executor or globalTaskId conflict happened, globalTaskId = ");
                sb2.append(globalTaskId);
                LuckyDogLogger.e(str2, StringBuilderCache.release(sb2));
                return;
            }
            LuckyDogLogger.i(str2, "实例化执行类成功");
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = false;
            if (baseActionTaskExecutorLJJIFFI.isUnique() && LJJIII(taskType, str)) {
                boolean zStopOldWhenUniqueConflict = baseActionTaskExecutorLJJIFFI.stopOldWhenUniqueConflict();
                ExtsKt.onTrue(zStopOldWhenUniqueConflict, new ALambdaS92S1000000_41(str, 4));
                ExtsKt.onFalse(zStopOldWhenUniqueConflict, new ALambdaS68S1300000_41((String) null, actionTaskModel, booleanRef, baseActionTaskExecutorLJJIFFI, 1));
            }
            boolean z = booleanRef.element;
            ExtsKt.onFalse(z, new Function1<Boolean, Unit>() { // from class: com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager.executeTask.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    bool.booleanValue();
                    baseActionTaskExecutorLJJIFFI.beforeOpenTargetPage(actionTaskModel);
                    if (!Intrinsics.areEqual(taskType, "luckydog_task_open")) {
                        LuckyDogSDKApiManager.getInstance().LJIIIIZZ(LuckyDogApiConfigManager.INSTANCE.getAppContext(), actionTaskModel.getTargetPage(), null);
                    }
                    ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
                    String str3 = globalTaskId;
                    BaseActionTaskExecutor baseActionTaskExecutor = baseActionTaskExecutorLJJIFFI;
                    actionTaskManager.getClass();
                    ActionTaskManager.LJIJ(baseActionTaskExecutor, str3);
                    baseActionTaskExecutorLJJIFFI.execute(actionTaskModel, ActionTaskManager.k);
                    return Unit.INSTANCE;
                }
            });
            ExtsKt.onTrue(z, new ALambdaS925S0100000_41(iTaskDispatchCallback, 24));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "exeta", "java/lang/Throwable", ProfileManager.VERSION);
            if (iTaskDispatchCallback != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("exception caught: ");
                sb3.append(th.getLocalizedMessage());
                iTaskDispatchCallback.onDispatchFail(StringBuilderCache.release(sb3));
            }
            LuckyDogLogger.e(b, ExtsKt.LIZ("executeTask", th.getLocalizedMessage()), th);
        }
    }

    @Deprecated(message = "method will be deprecated after use executeTaskNew")
    public static void LJJIIZI(String str, String str2, ActionTaskModel actionTaskModel) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str2);
            jSONObject.put("from", str);
            LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_open_fail", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "reportTaskOpenFail", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, ExtsKt.LIZ("reportTaskOpenFail", th.getLocalizedMessage()), th);
        }
    }

    public static void LJJIIJZLJL(ActionTaskModel actionTaskModel, String str, JSONObject jSONObject) {
        String globalTaskId;
        String taskType;
        String str2;
        String activityId;
        String taskId;
        String from;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "reportTaskManagerMonitor", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e(b, ExtsKt.LIZ("reportTaskManagerMonitor", th.getLocalizedMessage()), th);
                return;
            }
        }
        String str3 = "";
        if (actionTaskModel == null || (globalTaskId = actionTaskModel.getGlobalTaskId()) == null) {
            globalTaskId = "";
        }
        jSONObject.put("global_task_id", globalTaskId);
        if (TextUtils.isEmpty(jSONObject.optString("from"))) {
            if (actionTaskModel == null || (from = actionTaskModel.getFrom()) == null) {
                from = "";
            }
            jSONObject.put("from", from);
        }
        if (actionTaskModel == null || (taskType = actionTaskModel.getTaskType()) == null) {
            taskType = "";
        }
        jSONObject.put("task_type", taskType);
        if (actionTaskModel == null || (str2 = actionTaskModel.LJIILIIL) == null) {
            str2 = "";
        }
        jSONObject.put("unique_type", str2);
        if (actionTaskModel == null || (activityId = actionTaskModel.getActivityId()) == null) {
            activityId = "";
        }
        jSONObject.put("act_id", activityId);
        if (actionTaskModel != null && (taskId = actionTaskModel.getTaskId()) != null) {
            str3 = taskId;
        }
        jSONObject.put("task_id", str3);
        SharePrefHelper sharePrefHelper = C150M.LIZ;
        C150M.LJFF(str, globalTaskId, jSONObject);
        LuckyDogAppLog.onAppLogEvent(str, jSONObject);
    }

    public final synchronized void registerClazz(String str, Class<? extends BaseActionTaskExecutor> cls, boolean z) {
        String str2;
        try {
            str2 = b;
            LuckyDogLogger.i(str2, O.C("主动注册新的 tasktype：", str, ", Clazz:", cls.getSimpleName(), ", isReplace: ", Boolean.valueOf(z)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "registerClazz", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, ExtsKt.LIZ("registerClazz", th.getLocalizedMessage()), th);
        }
        if (LJJI().containsKey(str) && !z) {
            if (LJJI().containsKey(str) && (!Intrinsics.areEqual((Class) LJJI().get(str), cls))) {
                LuckyDogMonitor.onMonitorEvent("task_manager_monitor_register_different_clazz", new JSONObject());
            }
            LuckyDogLogger.i(str2, O.C("注册 ", str, " 失败"));
            return;
        }
        LJJI().put(str, cls);
        LuckyDogLogger.i(str2, O.C("注册 ", str, " 成功"));
        ExtsKt.onFalse(z, new ALambdaS92S1000000_41(str, 5));
    }

    public final void LJJIJIL(String str, String str2, String str3, ITaskDispatchCallback iTaskDispatchCallback) {
        String str4 = b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("业务主动恢复 identifier = ");
        sb.append(str);
        sb.append(", taskType = ");
        sb.append(str2);
        sb.append(", uniqueType = ");
        sb.append(str3);
        sb.append(" 的任务");
        LuckyDogLogger.i(str4, StringBuilderCache.release(sb));
        try {
            JSONObject cachedTask = getCachedTask();
            Iterator<String> itKeys = cachedTask.keys();
            boolean zLJIJJLI = false;
            while (itKeys.hasNext()) {
                String strOptString = cachedTask.optString(itKeys.next());
                if (strOptString == null) {
                    strOptString = "";
                }
                CacheTaskModel cacheTaskModelLJJ = LJJ(strOptString);
                if (cacheTaskModelLJJ != null) {
                    ActionTaskModel actionTaskModelLIZ = cacheTaskModelLJJ.LIZ();
                    if (TextUtils.isEmpty(cacheTaskModelLJJ.LIZJ())) {
                        LuckyDogLogger.i(b, "identifier为空 只在冷启自动恢复 手动触发略过");
                    } else if (str != null) {
                        if (Intrinsics.areEqual(cacheTaskModelLJJ.LIZJ(), str)) {
                            zLJIJJLI = LJIJJLI(actionTaskModelLIZ);
                        }
                    } else if (str2 != null) {
                        if (Intrinsics.areEqual(cacheTaskModelLJJ.LIZ().getTaskType(), str2)) {
                            zLJIJJLI = LJIJJLI(actionTaskModelLIZ);
                        }
                    } else if (str3 != null && Intrinsics.areEqual(str3, cacheTaskModelLJJ.LIZ().LJIILIIL)) {
                        zLJIJJLI = LJIJJLI(actionTaskModelLIZ);
                    }
                }
            }
            ExtsKt.onFalse(zLJIJJLI, new ALambdaS54S2100000_41(str, str2, iTaskDispatchCallback, 1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager", "stashPopTask", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(b, ExtsKt.LIZ("stashPopTask", th.getLocalizedMessage()), th);
            if (iTaskDispatchCallback != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stashPop failed: ");
                sb2.append(th.getLocalizedMessage());
                iTaskDispatchCallback.onDispatchFail(StringBuilderCache.release(sb2));
            }
        }
    }

    public static void stashPopTaskById$default(ActionTaskManager actionTaskManager, String str, ITaskDispatchCallback iTaskDispatchCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            iTaskDispatchCallback = null;
        }
        actionTaskManager.LJJIJIL(str, null, null, iTaskDispatchCallback);
    }

    public static void stashPopTaskByType$default(ActionTaskManager actionTaskManager, String str, ITaskDispatchCallback iTaskDispatchCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            iTaskDispatchCallback = null;
        }
        actionTaskManager.LJJIJIL(null, str, null, iTaskDispatchCallback);
    }
}
