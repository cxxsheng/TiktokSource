package com.ss.android.ugc.aweme.lego;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.TriggerTypeCache;
import com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig;
import com.ss.android.ugc.aweme.lego.business.dynamic.UrgencyProvider;
import com.ss.android.ugc.aweme.lego.business.execution.BootFinishCpuReceiver;
import com.ss.android.ugc.aweme.lego.business.execution.EnvInstrumentation;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.lego.common.BootStateMachine;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import com.ss.android.ugc.aweme.lego.common.MainHandler;
import com.ss.android.ugc.aweme.lego.common.RuntimeState;
import com.ss.android.ugc.aweme.lego.component.ExceptionLogger;
import com.ss.android.ugc.aweme.lego.component.ExceptionMsg;
import com.ss.android.ugc.aweme.lego.component.LegoConfig;
import com.ss.android.ugc.aweme.lego.component.RuntimeStateLogger;
import com.ss.android.ugc.aweme.lego.component.StageObserver;
import com.ss.android.ugc.aweme.lego.condition.AppBackgroundCondition;
import com.ss.android.ugc.aweme.lego.condition.BootFinishCondition;
import com.ss.android.ugc.aweme.lego.condition.FirstFrameCondition;
import com.ss.android.ugc.aweme.lego.condition.NoUICondition;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.android.ugc.aweme.lego.experiment.EnvRunningCosts;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionHigh0Init;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionHigh1Init;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionNormalDefaultInit;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionNormalLowInit;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionValue;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LegoCommitOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraLock;
import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOptExperimentUrgencyEnable;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.landing.LandingPageFinder;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.lego.process.ProcessProvider;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.aweme.lego.processor.InflateProcessor;
import com.ss.android.ugc.aweme.lego.processor.RequestProcessor;
import com.ss.android.ugc.aweme.lego.processor.ServiceProcessor;
import com.ss.android.ugc.aweme.lego.processor.TaskProcessor;
import com.ss.android.ugc.aweme.lego.tracer.LogTracer;
import com.ss.android.ugc.aweme.lego.tracer.ReportHelper;
import com.ss.android.ugc.aweme.lego.tracer.TaskRunningTracer;
import com.ss.android.ugc.aweme.lego.tracer.TaskSessionTracer;
import com.ss.android.ugc.aweme.lego.utils.ExecuteUtils;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import com.ss.android.ugc.nimbleworker.experiment.NimbleWorkerExperiment;
import com.ss.android.ugc.nimbleworker.scheduler.Instrumentation;
import com.ss.android.ugc.nimbleworker.scheduler.config.IntervalSchedulerConfig;
import com.ss.android.ugc.nimbleworker.scheduler.helper.LockHelper;
import com.ss.android.ugc.nimbleworker.stage.task.StageTaskWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class Lego {
    public static Context context;
    public static volatile boolean isDebug;
    public static boolean isDebugFile;
    public static boolean isDebugS;
    public static LegoConfig legoConfig;
    public static LegoInterceptor legoInterceptor;
    public static RuntimeStateLogger runtimeStateLogger;
    public static final Lego INSTANCE = new Lego();
    public static long delayRequestIdle = 60000;
    public static final AtomicBoolean firstRender = new AtomicBoolean(false);
    public static final AtomicBoolean bootFinishOnce = new AtomicBoolean(false);

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RequestType.values().length];
            try {
                iArr[RequestType.P0.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.Lego$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Deprecated(message = "Do not use.", replaceWith = @ReplaceWith(expression = "toggleExecutionLevel(PageExecutionType)", imports = {}))
    public final void toggleExecutionLevel(String scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public final long getDelayRequestIdleTime() {
        return delayRequestIdle;
    }

    public final LegoInterceptor getLegoInterceptor$lego_release() {
        return legoInterceptor;
    }

    public final RuntimeStateLogger getRuntimeStateLogger() {
        return runtimeStateLogger;
    }

    public final boolean isDebug() {
        return isDebug;
    }

    public final boolean isDebugFile() {
        return isDebugFile;
    }

    public final boolean isDebugS() {
        return isDebugS;
    }

    public static final class AsyncCommitRunnable implements Runnable {
        public static final Companion Companion = new Companion();
        public CallbackRunnable _d_p;
        public final List<Pair<Task<?>, Integer>>[] cache;

        @JvmStatic
        public static final void commit(List<Pair<Task<?>, Integer>>[] listArr) {
            Companion.commit(listArr);
        }

        @Override // java.lang.Runnable
        public void run() {
            Companion.commit(this.cache);
        }

        public AsyncCommitRunnable(List<Pair<Task<?>, Integer>>[] listArr) {
            this.cache = listArr;
        }

        public static final class Companion {
            @JvmStatic
            public final void commit(List<Pair<Task<?>, Integer>>[] listArr) {
                if (listArr != null) {
                    for (List<Pair<Task<?>, Integer>> list : listArr) {
                        if (list != null) {
                            for (Pair<Task<?>, Integer> pair : list) {
                                if (pair != null) {
                                    NimbleWorker.execute(pair.getFirst(), pair.getSecond().intValue());
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "Transaction", imports = {}))
    public static final class InflateTransaction extends Transaction {
        public InflateTransaction() {
            super(null);
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public /* bridge */ /* synthetic */ Transaction addInflate(Class cls) throws IllegalAccessException, InstantiationException {
            addInflate((Class<? extends LegoInflate>) cls);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public InflateTransaction addInflate(Class<? extends LegoInflate> name) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(name, "name");
            super.addInflate(name);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lego.Lego.InflateTransaction");
            return this;
        }
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "Transaction", imports = {}))
    public static final class RequestTransaction extends Transaction {
        public RequestTransaction() {
            super(null);
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public /* bridge */ /* synthetic */ Transaction addRequest(LegoRequest legoRequest) {
            addRequest(legoRequest);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public RequestTransaction addRequest(LegoRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            super.addRequest(request);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lego.Lego.RequestTransaction");
            return this;
        }
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "Transaction", imports = {}))
    public static final class ServiceTransaction extends Transaction {
        public ServiceTransaction() {
            super(null);
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public /* bridge */ /* synthetic */ Transaction addService(Class cls) throws IllegalAccessException, InstantiationException {
            addService((Class<? extends LegoService>) cls);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public ServiceTransaction addService(Class<? extends LegoService> name) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(name, "name");
            super.addService(name);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lego.Lego.ServiceTransaction");
            return this;
        }
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "Transaction", imports = {}))
    public static final class TaskTransaction extends Transaction {
        public TaskTransaction() {
            super(null);
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public /* bridge */ /* synthetic */ Transaction addTask(LegoTask legoTask) {
            addTask(legoTask);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.Lego.Transaction
        public TaskTransaction addTask(LegoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            super.addTask(task);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.lego.Lego.TaskTransaction");
            return this;
        }
    }

    public static class Transaction {
        public List<Pair<Task<?>, Integer>>[] cache;
        public final Lazy commitOpt$delegate;
        public List<Pair<Task<?>, Integer>> optCache;
        public final String scene;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[WorkType.values().length];
                try {
                    iArr[WorkType.MAIN.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[WorkType.BACKGROUND.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[WorkType.SPARSE.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[WorkType.BOOT_FINISH.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[WorkType.IDLE.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[WorkType.APP_BACKGROUND.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[RequestType.values().length];
                try {
                    iArr2[RequestType.P0.ordinal()] = 1;
                } catch (NoSuchFieldError e7) {
                    CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr2[RequestType.NORMAL.ordinal()] = 2;
                } catch (NoSuchFieldError e8) {
                    CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr2[RequestType.SPARSE.ordinal()] = 3;
                } catch (NoSuchFieldError e9) {
                    CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr2[RequestType.IDLE.ordinal()] = 4;
                } catch (NoSuchFieldError e10) {
                    CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.leg1.Lego$Transaction$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public Transaction() {
            this(null);
        }

        private final boolean getCommitOpt() {
            return ((Boolean) this.commitOpt$delegate.getValue()).booleanValue();
        }

        public final void commit() {
            if (getCommitOpt()) {
                List<Pair<Task<?>, Integer>> list = this.optCache;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        if (pair != null) {
                            NimbleWorker.execute((Task<?>) pair.getFirst(), ((Number) pair.getSecond()).intValue());
                        }
                    }
                }
                this.optCache = null;
                return;
            }
            if (LegoCommitOptExperiment.INSTANCE.getCommitAsyncOpt()) {
                List<Pair<Task<?>, Integer>>[] listArr = this.cache;
                if (listArr != null) {
                    List<Pair<Task<?>, Integer>> list2 = listArr[TriggerType.TASK_MAIN.ordinal()];
                    if (list2 != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            Pair pair2 = (Pair) it2.next();
                            if (pair2 != null) {
                                NimbleWorker.execute((Task<?>) pair2.getFirst(), ((Number) pair2.getSecond()).intValue());
                            }
                        }
                    }
                    listArr[TriggerType.TASK_MAIN.ordinal()] = null;
                    NimbleWorker.executeInBackground(new AsyncCommitRunnable(listArr), ResourceType.THREAD_REALTIME);
                }
            } else {
                AsyncCommitRunnable.Companion.commit(this.cache);
            }
            this.cache = null;
        }

        @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "add(LegoRequest)", imports = {}))
        public Transaction addRequest(LegoRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            add(request);
            return this;
        }

        @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "add(LegoTask)", imports = {}))
        public Transaction addTask(LegoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            add(task);
            return this;
        }

        @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "add(LegoInflate)", imports = {}))
        public Transaction addInflate(Class<? extends LegoInflate> name) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(name, "name");
            LegoInflate legoInflateNewInstance = name.newInstance();
            Intrinsics.checkNotNullExpressionValue(legoInflateNewInstance, "newInstance(...)");
            add(legoInflateNewInstance);
            return this;
        }

        @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "add(LegoService)", imports = {}))
        public Transaction addService(Class<? extends LegoService> name) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(name, "name");
            LegoService legoServiceNewInstance = name.newInstance();
            Intrinsics.checkNotNullExpressionValue(legoServiceNewInstance, "newInstance(...)");
            add(legoServiceNewInstance);
            return this;
        }

        public final Transaction add(LegoComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
            if (component instanceof LegoTask) {
                add((LegoTask) component);
            } else {
                if (component instanceof LegoInflate) {
                    add((LegoInflate) component);
                    return this;
                }
                if (component instanceof LegoRequest) {
                    add((LegoRequest) component);
                    return this;
                }
                if (component instanceof LegoService) {
                    add((LegoService) component);
                    return this;
                }
            }
            return this;
        }

        public Transaction(String str) {
            this.scene = str;
            this.commitOpt$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 161));
            if (getCommitOpt()) {
                this.optCache = new ArrayList();
                return;
            }
            TriggerTypeCache.Companion companion = TriggerTypeCache.Companion;
            this.cache = new List[companion.values().length];
            for (TriggerType triggerType : companion.values()) {
                List<Pair<Task<?>, Integer>>[] listArr = this.cache;
                Intrinsics.checkNotNull(listArr);
                listArr[triggerType.ordinal()] = new ArrayList();
            }
        }

        public final Transaction add(LegoInflate inflate) {
            Intrinsics.checkNotNullParameter(inflate, "inflate");
            InflateProcessor inflateProcessor = InflateProcessor.INSTANCE;
            String strKey = inflate.key();
            Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
            inflateProcessor.addProvider(strKey, inflate);
            Task<?> executeTask = ExecuteUtils.getExecuteTask(inflate, Lego.INSTANCE.getLegoConfig$lego_release().dynamicConfig());
            if (executeTask != null) {
                if (getCommitOpt()) {
                    List<Pair<Task<?>, Integer>> list = this.optCache;
                    Intrinsics.checkNotNull(list);
                    list.add(new Pair<>(executeTask, 0));
                } else {
                    List<Pair<Task<?>, Integer>>[] listArr = this.cache;
                    Intrinsics.checkNotNull(listArr);
                    List<Pair<Task<?>, Integer>> list2 = listArr[TriggerType.INFLATE.ordinal()];
                    Intrinsics.checkNotNull(list2);
                    list2.add(new Pair<>(executeTask, 0));
                    return this;
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.lego.Lego.Transaction add(com.ss.android.ugc.aweme.lego.LegoRequest r8) {
            /*
                r7 = this;
                java.lang.String r0 = "request"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
                com.ss.android.ugc.aweme.lego.component.LegoConfig r0 = r0.getLegoConfig$lego_release()
                com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConfig r0 = r0.dynamicConfig()
                com.ss.android.ugc.nimbleworker.Task r3 = com.ss.android.ugc.aweme.lego.utils.ExecuteUtils.getExecuteTask(r8, r0)
                if (r3 == 0) goto L3f
                boolean r0 = r7.getCommitOpt()
                r6 = 0
                r4 = 2
                r2 = 1
                if (r0 == 0) goto L42
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>> r5 = r7.optCache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                kotlin.Pair r4 = new kotlin.Pair
                com.ss.android.ugc.aweme.lego.RequestType r0 = r8.type()
                if (r0 == 0) goto L40
                int[] r1 = com.ss.android.ugc.aweme.lego.Lego.Transaction.WhenMappings.$EnumSwitchMapping$1
                int r0 = r0.ordinal()
                r0 = r1[r0]
                if (r0 != r2) goto L40
            L35:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                r4.<init>(r3, r0)
                r5.add(r4)
            L3f:
                return r7
            L40:
                r6 = 2
                goto L35
            L42:
                com.ss.android.ugc.aweme.lego.RequestType r0 = r8.type()
                if (r0 == 0) goto Lbc
                int[] r1 = com.ss.android.ugc.aweme.lego.Lego.Transaction.WhenMappings.$EnumSwitchMapping$1
                int r0 = r0.ordinal()
                r1 = r1[r0]
                if (r1 == r2) goto Lab
                if (r1 == r4) goto L9a
                r0 = 3
                if (r1 == r0) goto L89
                r0 = 4
                if (r1 != r0) goto Lbc
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r7.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.REQUEST_IDLE
                int r0 = r0.ordinal()
                r5 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            L6a:
                kotlin.Pair r4 = new kotlin.Pair
                com.ss.android.ugc.aweme.lego.RequestType r0 = r8.type()
                if (r0 == 0) goto L87
                int[] r1 = com.ss.android.ugc.aweme.lego.Lego.Transaction.WhenMappings.$EnumSwitchMapping$1
                int r0 = r0.ordinal()
                r0 = r1[r0]
                if (r0 != r2) goto L87
            L7c:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                r4.<init>(r3, r0)
                r5.add(r4)
                return r7
            L87:
                r6 = 2
                goto L7c
            L89:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r7.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.REQUEST_SPARSE
                int r0 = r0.ordinal()
                r5 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                goto L6a
            L9a:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r7.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.REQUEST_NORMAL
                int r0 = r0.ordinal()
                r5 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                goto L6a
            Lab:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r7.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.REQUEST_P0
                int r0 = r0.ordinal()
                r5 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                goto L6a
            Lbc:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r7.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.REQUEST_SPARSE
                int r0 = r0.ordinal()
                r5 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                goto L6a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.Lego.Transaction.add(com.ss.android.ugc.aweme.lego.LegoRequest):com.ss.android.ugc.aweme.lego.Lego$Transaction");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.lego.Lego.Transaction add(com.ss.android.ugc.aweme.lego.LegoService r6) {
            /*
                r5 = this;
                java.lang.String r0 = "service"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                com.ss.android.ugc.aweme.lego.processor.ServiceProcessor r2 = com.ss.android.ugc.aweme.lego.processor.ServiceProcessor.INSTANCE
                java.lang.String r1 = r6.key()
                java.lang.String r0 = "key(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r2.addProvider(r1, r6)
                com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
                com.ss.android.ugc.aweme.lego.component.LegoConfig r0 = r0.getLegoConfig$lego_release()
                com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConfig r0 = r0.dynamicConfig()
                com.ss.android.ugc.nimbleworker.Task r2 = com.ss.android.ugc.aweme.lego.utils.ExecuteUtils.getExecuteTask(r6, r0)
                if (r2 == 0) goto L3b
                boolean r0 = r5.getCommitOpt()
                r4 = 0
                if (r0 == 0) goto L3c
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>> r3 = r5.optCache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                kotlin.Pair r1 = new kotlin.Pair
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                r1.<init>(r2, r0)
                r3.add(r1)
            L3b:
                return r5
            L3c:
                com.ss.android.ugc.aweme.lego.WorkType r0 = r6.type()
                if (r0 == 0) goto L4d
                int[] r1 = com.ss.android.ugc.aweme.lego.Lego.Transaction.WhenMappings.$EnumSwitchMapping$0
                int r0 = r0.ordinal()
                r0 = r1[r0]
                switch(r0) {
                    case 1: goto Lbf;
                    case 2: goto Lae;
                    case 3: goto L9d;
                    case 4: goto L8c;
                    case 5: goto L7b;
                    case 6: goto L6a;
                    default: goto L4d;
                }
            L4d:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_BOOT_FINISH
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            L5d:
                kotlin.Pair r1 = new kotlin.Pair
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                r1.<init>(r2, r0)
                r3.add(r1)
                return r5
            L6a:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_APP_BACKGROUND
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L5d
            L7b:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_IDLE
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L5d
            L8c:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_BOOT_FINISH
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L5d
            L9d:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_SPARSE
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L5d
            Lae:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_BACKGROUND
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L5d
            Lbf:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r5.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.SERVICE_MAIN
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L5d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.Lego.Transaction.add(com.ss.android.ugc.aweme.lego.LegoService):com.ss.android.ugc.aweme.lego.Lego$Transaction");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.lego.Lego.Transaction add(com.ss.android.ugc.aweme.lego.LegoTask r5) {
            /*
                r4 = this;
                java.lang.String r0 = "task"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
                com.ss.android.ugc.aweme.lego.component.LegoConfig r0 = r0.getLegoConfig$lego_release()
                com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConfig r0 = r0.dynamicConfig()
                com.ss.android.ugc.nimbleworker.Task r2 = com.ss.android.ugc.aweme.lego.utils.ExecuteUtils.getExecuteTask(r5, r0)
                if (r2 == 0) goto L30
                boolean r0 = r4.getCommitOpt()
                if (r0 == 0) goto L31
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>> r3 = r4.optCache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                kotlin.Pair r1 = new kotlin.Pair
                boolean r0 = r5.serialExecute()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.<init>(r2, r0)
                r3.add(r1)
            L30:
                return r4
            L31:
                com.ss.android.ugc.aweme.lego.WorkType r0 = r5.type()
                if (r0 == 0) goto L42
                int[] r1 = com.ss.android.ugc.aweme.lego.Lego.Transaction.WhenMappings.$EnumSwitchMapping$0
                int r0 = r0.ordinal()
                r0 = r1[r0]
                switch(r0) {
                    case 1: goto Lb8;
                    case 2: goto La7;
                    case 3: goto L96;
                    case 4: goto L85;
                    case 5: goto L74;
                    case 6: goto L63;
                    default: goto L42;
                }
            L42:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_BOOT_FINISH
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            L52:
                kotlin.Pair r1 = new kotlin.Pair
                boolean r0 = r5.serialExecute()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.<init>(r2, r0)
                r3.add(r1)
                return r4
            L63:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_APP_BACKGROUND
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L52
            L74:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_IDLE
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L52
            L85:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_BOOT_FINISH
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L52
            L96:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_SPARSE
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L52
            La7:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_BACKGROUND
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L52
            Lb8:
                java.util.List<kotlin.Pair<com.ss.android.ugc.nimbleworker.Task<?>, java.lang.Integer>>[] r1 = r4.cache
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.lego.TriggerType r0 = com.ss.android.ugc.aweme.lego.TriggerType.TASK_MAIN
                int r0 = r0.ordinal()
                r3 = r1[r0]
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                goto L52
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.Lego.Transaction.add(com.ss.android.ugc.aweme.lego.LegoTask):com.ss.android.ugc.aweme.lego.Lego$Transaction");
        }
    }

    private final NimbleConfig nimbleConfig() {
        return new NimbleConfig() { // from class: com.ss.android.ugc.aweme.lego.Lego.nimbleConfig.1
            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig
            public NimbleConfig.EnvConfig getEnvConfig() {
                return Lego.INSTANCE.envConfig();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig
            public NimbleConfig.ExecutorProvider getExecutorProvider() {
                return Lego.INSTANCE.executorProvider();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig
            public Executor getLoopRunner() {
                return LegoExecutor.INSTANCE.getExecutorP0$lego_release();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig
            public LockHelper.IThreadScheduler getThreadScheduler() {
                return Lego.INSTANCE.getLegoConfig$lego_release().getThreadScheduler();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig
            public int getMainTid() {
                if (ResourceExtraLock.INSTANCE.getEnableLock() && ProcessRuntime.INSTANCE.checkProcess(1)) {
                    return Process.myTid();
                }
                return -1;
            }
        };
    }

    public final void bootReset() {
        BootStateMachine.INSTANCE.bootReset$lego_release();
    }

    public final NimbleConfig.EnvConfig envConfig() {
        return new NimbleConfig.EnvConfig() { // from class: com.ss.android.ugc.aweme.lego.Lego.envConfig.1
            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
            public IntervalSchedulerConfig getHigh0Config() {
                return Lego.INSTANCE.envIntervalSchedulerConfig(ExecutionHigh0Init.INSTANCE);
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
            public IntervalSchedulerConfig getHigh1Config() {
                return Lego.INSTANCE.envIntervalSchedulerConfig(ExecutionHigh1Init.INSTANCE);
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
            public IntervalSchedulerConfig getNormalDefaultConfig() {
                return Lego.INSTANCE.envIntervalSchedulerConfig(ExecutionNormalDefaultInit.INSTANCE);
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.EnvConfig
            public IntervalSchedulerConfig getNormalLowConfig() {
                return Lego.INSTANCE.envIntervalSchedulerConfig(ExecutionNormalLowInit.INSTANCE);
            }
        };
    }

    public final NimbleConfig.ExecutorProvider executorProvider() {
        return new NimbleConfig.ExecutorProvider() { // from class: com.ss.android.ugc.aweme.lego.Lego.executorProvider.1
            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getCpuExecutor() {
                return LegoExecutor.INSTANCE.getExecutorWork$lego_release();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getLocalIOExecutor() {
                return LegoExecutor.INSTANCE.getExecutorP0$lego_release();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getRemoteIOExecutor() {
                return LegoExecutor.INSTANCE.getExecutorP0$lego_release();
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getThreadHighExecutor() {
                Executor threadHighExecutor = Lego.INSTANCE.getLegoConfig$lego_release().getThreadHighExecutor();
                if (threadHighExecutor == null) {
                    return getRemoteIOExecutor();
                }
                return threadHighExecutor;
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getThreadLowExecutor() {
                Executor threadLowExecutor = Lego.INSTANCE.getLegoConfig$lego_release().getThreadLowExecutor();
                if (threadLowExecutor == null) {
                    return getRemoteIOExecutor();
                }
                return threadLowExecutor;
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getThreadNormalExecutor() {
                Executor threadNormalExecutor = Lego.INSTANCE.getLegoConfig$lego_release().getThreadNormalExecutor();
                if (threadNormalExecutor == null) {
                    return getRemoteIOExecutor();
                }
                return threadNormalExecutor;
            }

            @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
            public Executor getThreadRealtimeExecutor() {
                Executor threadRealtimeExecutor = Lego.INSTANCE.getLegoConfig$lego_release().getThreadRealtimeExecutor();
                if (threadRealtimeExecutor == null) {
                    return getRemoteIOExecutor();
                }
                return threadRealtimeExecutor;
            }
        };
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "transaction()", imports = {}))
    public final InflateTransaction inflateTransaction() {
        return new InflateTransaction();
    }

    public final boolean isBootFinish() {
        return BootStateMachine.INSTANCE.isBootFinish$lego_release();
    }

    public final boolean isColdBoot() {
        return BootStateMachine.INSTANCE.isColdBoot();
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "transaction()", imports = {}))
    public final RequestTransaction requestTransaction() {
        return new RequestTransaction();
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "transaction()", imports = {}))
    public final ServiceTransaction serviceTransaction() {
        return new ServiceTransaction();
    }

    public final void setCurrentProcessInMainProcess() {
        ProcessRuntime.INSTANCE.setCurProcess$lego_release(1);
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "transaction()", imports = {}))
    public final TaskTransaction taskTransaction() {
        return new TaskTransaction();
    }

    public final Transaction transaction() {
        return new Transaction(null);
    }

    public final Context getContext() {
        Context context2 = context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }
        return context2;
    }

    public final LegoConfig getLegoConfig$lego_release() {
        LegoConfig legoConfig2 = legoConfig;
        if (legoConfig2 != null) {
            return legoConfig2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legoConfig");
        return null;
    }

    private final Executor loopRunner() {
        return NewThreadPoolHelper.INSTANCE.newThreadPool(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ExemptThreadFactory("NimbleWorkerLoop", false, false), new RejectedExecutionHandler() { // from class: com.ss.android.ugc.aweme.lego.Lego.loopRunner.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        });
    }

    public final void firstRenderWithTimeout() {
        if (firstRender.compareAndSet(false, true)) {
            FirstFrameCondition.INSTANCE.update(1);
            StageObserver stageObserver = getLegoConfig$lego_release().stageObserver();
            if (stageObserver != null) {
                RunnableSessionExperiment runnableSessionExperiment = RunnableSessionExperiment.INSTANCE;
                if (runnableSessionExperiment.getEnableFirstFrameSchedule()) {
                    NimbleWorker.sessionStart("_FirstFrame_");
                }
                stageObserver.onFirstRenderWithTimeout();
                if (runnableSessionExperiment.getEnableFirstFrameSchedule()) {
                    NimbleWorker.sessionEnd();
                }
            }
        }
    }

    public final void bootFinish() {
        BootStateMachine.INSTANCE.bootFinish$lego_release();
        if (bootFinishOnce.compareAndSet(false, true)) {
            ReportHelper.INSTANCE.setAppFirstFrame();
            LandingPageChecker.getInstance().forceFlushWithoutReschedule();
            BootFinishCpuReceiver.INSTANCE.start();
            NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: com.ss.android.ugc.aweme.lego.Lego.bootFinish.1
                @Override // com.ss.android.ugc.nimbleworker.Worker
                public final Worker.Result<Boolean> doWork() {
                    UrgencyProvider urgencyProvider;
                    if (TaskScheduleOptExperimentUrgencyEnable.INSTANCE.getValue() && (urgencyProvider = Lego.INSTANCE.getLegoConfig$lego_release().getUrgencyProvider()) != null) {
                        urgencyProvider.init();
                    }
                    NimbleWorker.present("BOOT_FINISH_FOR_PROCESS");
                    NoUICondition.INSTANCE.updateOnce(1);
                    BootFinishCondition.INSTANCE.update(1);
                    return null;
                }
            }, ResourceType.THREAD_NORMAL);
            AppBackgroundCondition.INSTANCE.start();
            MainHandler mainHandler = MainHandler.INSTANCE;
            mainHandler.activeMainIdleCondition$lego_release();
            mainHandler.activeDelayIdleCondition$lego_release();
            toggleExecutionLevel(PageExecutionType.FIRST_FRAME_HIGH_0, 1);
            toggleExecutionLevel(PageExecutionType.FIRST_FRAME_HIGH_1, 1);
            mainHandler.afterSchedulerConfig$lego_release();
            mainHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.Lego.bootFinish.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LegoPreloadManager.handlePreload("bootfinish_after_n");
                }
            }, 0L);
            mainHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.Lego.bootFinish.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LegoPreloadManager.handlePreload("bootfinish_2");
                }
            }, 2000L);
            mainHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.Lego.bootFinish.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LegoPreloadManager.handlePreload("bootfinish_4");
                }
            }, 4000L);
            mainHandler.mainIdle$lego_release();
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.Lego.bootFinish.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MainHandler.INSTANCE.mainIdle$lego_release();
                }
            }, 60000L);
        }
    }

    public final void setDebug(boolean z) {
        isDebug = z;
    }

    public final void setDebugFile(boolean z) {
        isDebugFile = z;
    }

    public final void setDebugS(boolean z) {
        isDebugS = z;
    }

    public final void setDelayRequestIdle(long j) {
        delayRequestIdle = j;
    }

    public final void setLegoInterceptor$lego_release(LegoInterceptor legoInterceptor2) {
        legoInterceptor = legoInterceptor2;
    }

    public final void setRuntimeStateLogger(RuntimeStateLogger runtimeStateLogger2) {
        runtimeStateLogger = runtimeStateLogger2;
    }

    public final void setStageCheckPoint(int i) {
        NimbleWorker.setStageCheckPoint(i);
    }

    public final void addInterceptor(LegoInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        legoInterceptor = interceptor;
    }

    public final void setLegoConfig$lego_release(LegoConfig legoConfig2) {
        Intrinsics.checkNotNullParameter(legoConfig2, "<set-?>");
        legoConfig = legoConfig2;
    }

    public final void addActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InflateProcessor.INSTANCE.addActivity(activity);
    }

    public final void ensureTask(LegoRunStateTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TaskProcessor.INSTANCE.ensureTask(task);
    }

    public final boolean taskRunning(LegoRunStateTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return TaskProcessor.INSTANCE.isRunningTask(task);
    }

    public final Transaction transaction(String str) {
        return new Transaction(str);
    }

    public final boolean checkProcess(LegoComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        ProcessRuntime processRuntime = ProcessRuntime.INSTANCE;
        if (!processRuntime.getUnexpectedProcess$lego_release() && !processRuntime.checkProcess$lego_release(component)) {
            return false;
        }
        return true;
    }

    public final void commit(LegoTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Task<?> executeTask = ExecuteUtils.getExecuteTask(task, getLegoConfig$lego_release().dynamicConfig());
        if (executeTask != null) {
            NimbleWorker.execute(executeTask, task.serialExecute() ? 1 : 0);
        }
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "getComponent(LegoInflate)", imports = {}))
    public final <T> T getInflate(Class<? extends LegoInflate> name) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(name, "name");
        LegoInflate legoInflateNewInstance = name.newInstance();
        Intrinsics.checkNotNullExpressionValue(legoInflateNewInstance, "newInstance(...)");
        return (T) getComponent(legoInflateNewInstance);
    }

    @Deprecated(message = "Do not use", replaceWith = @ReplaceWith(expression = "getComponent(LegoService)", imports = {}))
    public final <T> T getService(Class<? extends LegoService> name) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(name, "name");
        LegoService legoServiceNewInstance = name.newInstance();
        Intrinsics.checkNotNullExpressionValue(legoServiceNewInstance, "newInstance(...)");
        return (T) getComponent(legoServiceNewInstance);
    }

    public final void commit(LegoRequest request) {
        int i;
        Intrinsics.checkNotNullParameter(request, "request");
        Task<?> executeTask = ExecuteUtils.getExecuteTask(request, getLegoConfig$lego_release().dynamicConfig());
        if (executeTask != null) {
            RequestType requestTypeType = request.type();
            if (requestTypeType != null && WhenMappings.$EnumSwitchMapping$0[requestTypeType.ordinal()] == 1) {
                i = 0;
            } else {
                i = 2;
            }
            NimbleWorker.execute(executeTask, i);
        }
    }

    public final IntervalSchedulerConfig envIntervalSchedulerConfig(ExecutionValueProvider executionValueProvider) {
        ExecutionValue executionValueValue = executionValueProvider.value();
        if (executionValueValue == null || executionValueValue.getInterval() <= -1 || executionValueValue.getExpiration() <= -1 || executionValueValue.getLimit() <= -2) {
            return null;
        }
        return new IntervalSchedulerConfig(null, executionValueValue.getDynamic(), executionValueValue.getInterval(), executionValueValue.getExpiration(), executionValueValue.getLimit(), executionValueValue.getIntervalExpiration());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T getComponent(LegoComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (component instanceof LegoInflate) {
            InflateProcessor inflateProcessor = InflateProcessor.INSTANCE;
            String strKey = component.key();
            Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
            return (T) inflateProcessor.getInflate(strKey);
        }
        if (!(component instanceof LegoService)) {
            return component;
        }
        ServiceProcessor serviceProcessor = ServiceProcessor.INSTANCE;
        String strKey2 = component.key();
        Intrinsics.checkNotNullExpressionValue(strKey2, "key(...)");
        return (T) serviceProcessor.getService(strKey2);
    }

    public final void commit(LegoService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        ServiceProcessor serviceProcessor = ServiceProcessor.INSTANCE;
        String strKey = service.key();
        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
        serviceProcessor.addProvider(strKey, service);
        Task<?> executeTask = ExecuteUtils.getExecuteTask(service, getLegoConfig$lego_release().dynamicConfig());
        if (executeTask != null) {
            NimbleWorker.execute(executeTask);
        }
    }

    public final int getSerialInStageTaskTransform(LegoComponent legoComponent) {
        if (legoComponent instanceof LegoTask) {
            if (!((LegoTask) legoComponent).serialExecute()) {
                return 0;
            }
            return 1;
        }
        if (legoComponent instanceof LegoRequest) {
            if (((LegoRequest) legoComponent).type() == RequestType.P0) {
                return 0;
            }
            return 2;
        }
        if (legoComponent instanceof LegoInflate) {
            InflateProcessor inflateProcessor = InflateProcessor.INSTANCE;
            String strKey = legoComponent.key();
            Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
            inflateProcessor.addProvider(strKey, (LegoInflate) legoComponent);
            return 0;
        }
        if (!(legoComponent instanceof LegoService)) {
            return 0;
        }
        ServiceProcessor serviceProcessor = ServiceProcessor.INSTANCE;
        String strKey2 = legoComponent.key();
        Intrinsics.checkNotNullExpressionValue(strKey2, "key(...)");
        serviceProcessor.addProvider(strKey2, (LegoService) legoComponent);
        return 0;
    }

    public final void commit(LegoInflate inflate) {
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        InflateProcessor inflateProcessor = InflateProcessor.INSTANCE;
        String strKey = inflate.key();
        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
        inflateProcessor.addProvider(strKey, inflate);
        Task<?> executeTask = ExecuteUtils.getExecuteTask(inflate, getLegoConfig$lego_release().dynamicConfig());
        if (executeTask != null) {
            NimbleWorker.execute(executeTask);
        }
    }

    public final void init(final LegoConfig legoConfig2) {
        ExceptionLogger exceptionLogger;
        List<LandingPageFinder> listLandingPageFinders;
        Intrinsics.checkNotNullParameter(legoConfig2, "legoConfig");
        context = legoConfig2.context();
        setLegoConfig$lego_release(legoConfig2);
        Context context2 = context;
        Context context3 = null;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        String curProcessName = ProcessUtils.getCurProcessName(context2);
        RuntimeStateLogger runtimeStateLogger2 = runtimeStateLogger;
        if (runtimeStateLogger2 != null) {
            runtimeStateLogger2.log(RuntimeState.COLD_BOOT_BEGIN);
        }
        ProcessRuntime processRuntime = ProcessRuntime.INSTANCE;
        processRuntime.setCurProcess$lego_release(legoConfig2.processProvider().processId());
        LegoCommitOptExperiment legoCommitOptExperiment = LegoCommitOptExperiment.INSTANCE;
        NimbleWorkerExperiment.enableEnumCache = legoCommitOptExperiment.getEnableEnumCache();
        NimbleWorkerExperiment.threadSwitchRevert = legoCommitOptExperiment.getThreadSwitchRevert();
        MainHandler mainHandler = MainHandler.INSTANCE;
        mainHandler.ensureBootFinish$lego_release();
        mainHandler.resourceExtraTimeout$lego_release();
        mainHandler.report1Min$lego_release();
        mainHandler.report2Min$lego_release();
        mainHandler.report5Min$lego_release();
        Context context4 = context;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        mainHandler.registerActivityLifecycleCallbacks$lego_release((Application) context4);
        EnvInstrumentation.INSTANCE.setConfig(legoConfig2);
        Instrumentation instrumentation = Instrumentation.get();
        EnvDetectWindow envDetectWindow = EnvDetectWindow.INSTANCE;
        instrumentation.setWindow(envDetectWindow.getWindow());
        Instrumentation.get().setUpdateDuration(envDetectWindow.getUpdateDuration());
        Instrumentation instrumentation2 = Instrumentation.get();
        EnvRunningCosts envRunningCosts = EnvRunningCosts.INSTANCE;
        instrumentation2.setRunningCosts(envRunningCosts.getImmediately(), envRunningCosts.getNormalHigh(), envRunningCosts.getNormalHighType1(), envRunningCosts.getNormalHighType0(), envRunningCosts.getNormalDefault(), envRunningCosts.getNormalLow());
        NimbleWorker.init(nimbleConfig());
        UrgencyProvider urgencyProvider = legoConfig2.getUrgencyProvider();
        if (urgencyProvider != null) {
            TaskScheduleConfig.INSTANCE.setUrgencyProvider(urgencyProvider);
        }
        NimbleWorker.setTaskScheduleProvider(TaskScheduleConfig.INSTANCE);
        if (isDebug) {
            NimbleWorker.addTaskTracer(new LogTracer());
        }
        LocalConfig.enableDebug = isDebugS;
        if (LocalConfig.enableDebug) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("App Start(");
            sb.append(SystemClock.uptimeMillis());
            sb.append(')');
            DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
        }
        if (TaskSessionTracer.Companion.getEnable()) {
            NimbleWorker.addTaskTracer(new TaskSessionTracer());
        }
        if (ReportExperiment.INSTANCE.getEnableCollection()) {
            NimbleWorker.addTaskTracer(new TaskRunningTracer());
        }
        if (isDebugFile && processRuntime.checkProcess(1)) {
            LocalConfig.enableDebugFile = true;
            DebugFile.start(new DebugFile.Provider() { // from class: com.ss.android.ugc.aweme.lego.Lego.init.2
                @Override // com.ss.android.ugc.nimbleworker.debug.DebugFile.Provider
                public final Context getContext() {
                    Context context5 = Lego.context;
                    if (context5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        return null;
                    }
                    return context5;
                }
            });
        }
        NimbleWorker.setStageTaskTransformer(new NimbleWorker.StageTaskTransformer() { // from class: com.ss.android.ugc.aweme.lego.Lego.init.3
            @Override // com.ss.android.ugc.nimbleworker.NimbleWorker.StageTaskTransformer
            public final void execute(Task<?> task) {
                if (task != null) {
                    LegoConfig legoConfig3 = legoConfig2;
                    if (task instanceof StageTaskWrapper) {
                        StageTaskWrapper stageTaskWrapper = (StageTaskWrapper) task;
                        Task task2 = stageTaskWrapper.getTask();
                        if (task2 instanceof LegoComponent) {
                            LegoComponent legoComponent = (LegoComponent) task2;
                            Task<?> executeTask = ExecuteUtils.getExecuteTask(legoComponent, legoConfig3.dynamicConfig());
                            if (executeTask != null) {
                                NimbleWorker.execute(executeTask, Lego.INSTANCE.getSerialInStageTaskTransform(legoComponent), stageTaskWrapper.getOrder());
                                return;
                            }
                            return;
                        }
                        NimbleWorker.execute(task2, 0, stageTaskWrapper.getOrder());
                        return;
                    }
                    if (task instanceof LegoComponent) {
                        LegoComponent legoComponent2 = (LegoComponent) task;
                        Task<?> executeTask2 = ExecuteUtils.getExecuteTask(legoComponent2, legoConfig3.dynamicConfig());
                        if (executeTask2 == null) {
                            return;
                        }
                        NimbleWorker.execute(executeTask2, Lego.INSTANCE.getSerialInStageTaskTransform(legoComponent2));
                        return;
                    }
                    NimbleWorker.execute(task);
                }
            }
        });
        ServiceProcessor serviceProcessor = ServiceProcessor.INSTANCE;
        Context context5 = context;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context5 = null;
        }
        serviceProcessor.init(context5);
        TaskProcessor taskProcessor = TaskProcessor.INSTANCE;
        Context context6 = context;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context6 = null;
        }
        taskProcessor.init(context6);
        InflateProcessor inflateProcessor = InflateProcessor.INSTANCE;
        Context context7 = context;
        if (context7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context7 = null;
        }
        inflateProcessor.init(context7);
        RequestProcessor requestProcessor = RequestProcessor.INSTANCE;
        Context context8 = context;
        if (context8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context3 = context8;
        }
        requestProcessor.init(context3);
        if (processRuntime.checkProcess(1) && LandingPageOptExperiment.INSTANCE.getInOpt() && (listLandingPageFinders = legoConfig2.landingPageFinders()) != null && (!listLandingPageFinders.isEmpty())) {
            Iterator<T> it = listLandingPageFinders.iterator();
            while (it.hasNext()) {
                LandingPageChecker.getInstance().addFinder((LandingPageFinder) it.next());
            }
            LandingPageChecker.getInstance().setLandingPageUpdateListener(legoConfig2.landingPageUpdateListener());
            LegoExecutor.INSTANCE.getExecutorP0$lego_release().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.Lego$init$4$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LandingPageChecker.getInstance().check();
                    List<Runnable> listLadingPageCheckFinishCallbacks = legoConfig2.ladingPageCheckFinishCallbacks();
                    if (listLadingPageCheckFinishCallbacks != null && (!listLadingPageCheckFinishCallbacks.isEmpty())) {
                        Iterator<T> it2 = listLadingPageCheckFinishCallbacks.iterator();
                        while (it2.hasNext()) {
                            ((Runnable) it2.next()).run();
                        }
                    }
                }
            });
        }
        if (legoConfig2.processProvider().processType() == ProcessProvider.ProcessType.WILD) {
            if (!isDebug) {
                ExceptionLogger exceptionLogger2 = legoConfig2.exceptionLogger();
                if (exceptionLogger2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unexpected process init.process name ");
                    sb2.append(curProcessName);
                    exceptionLogger2.logException(new ExceptionMsg(0, StringBuilderCache.release(sb2)));
                }
                ProcessRuntime.INSTANCE.setUnexpectedProcess$lego_release(true);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("unexpected process init, process name ");
                sb3.append(curProcessName);
                throw new RuntimeException(StringBuilderCache.release(sb3));
            }
        }
        if (legoConfig2.processProvider().processType() == ProcessProvider.ProcessType.PRISON && (exceptionLogger = legoConfig2.exceptionLogger()) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("prison process init.process name ");
            sb4.append(curProcessName);
            exceptionLogger.logException(new ExceptionMsg(1, StringBuilderCache.release(sb4)));
        }
    }

    @Deprecated(message = "Do not use")
    public final Lego addProvider(Class<? extends LegoService> name, LegoService service) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        ServiceProcessor serviceProcessor = ServiceProcessor.INSTANCE;
        String strKey = service.key();
        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
        serviceProcessor.addProvider(strKey, service);
        return this;
    }

    @Deprecated(message = "Do not use")
    public final Lego addProvider(Class<? extends LegoInflate> name, LegoInflate inflate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inflate, "inflate");
        InflateProcessor inflateProcessor = InflateProcessor.INSTANCE;
        String strKey = inflate.key();
        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
        inflateProcessor.addProvider(strKey, inflate);
        return this;
    }

    public final void toggleExecutionLevel(PageExecutionType type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (i <= 0) {
            NimbleWorker.resetScheduler(type.getScheduleType(), new IntervalSchedulerConfig(type.getScene(), null, -1L, -1L, -2, -1L));
            return;
        }
        ExecutionValue executionValueValue = type.getValueProvider().value();
        if (executionValueValue == null) {
            return;
        }
        if ((executionValueValue.getInterval() <= -1 && executionValueValue.getExpiration() <= -1 && executionValueValue.getLimit() <= -2) || executionValueValue.getIntervalExpiration() <= 0) {
            return;
        }
        NimbleWorker.updateScheduler(type.getScheduleType(), new IntervalSchedulerConfig(type.getScene(), executionValueValue.getDynamic(), executionValueValue.getInterval(), executionValueValue.getExpiration(), executionValueValue.getLimit(), executionValueValue.getIntervalExpiration()));
    }
}
