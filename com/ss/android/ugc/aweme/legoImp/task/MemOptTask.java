package com.ss.android.ugc.aweme.legoImp.task;

import X.C1275880jCJ;
import X.C1276750jDi;
import X.C1278750jGw;
import X.C1289540jYL;
import X.C1ECT;
import X.C1ECV;
import X.C2372541HnN;
import X.C2372561HnP;
import X.C2380691I1g;
import X.C2380701I1h;
import X.C2380711I1i;
import X.C2380721I1j;
import X.C2380731I1k;
import X.C2380741I1l;
import X.C2380751I1m;
import X.C2380761I1n;
import X.C2380781I1p;
import X.C2380791I1q;
import X.C2380821I1t;
import X.C459400Ht9;
import X.C713502ji;
import X.InterfaceC1275890jCK;
import X.InterfaceC713702jk;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastmalloc.FastMalloc;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.bytedance.sysoptimizer.NativeAllocatorOptimizer;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.bytedance.sysoptimizer.allocatorx.JemallocExtend;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.bytedance.sysoptimizer.runtime.DexOptimizer;
import com.douyin.janna.Janna;
import com.douyin.janna.api.CapabilityType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.MemOptTask;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes49.dex */
public class MemOptTask implements LegoTask {
    public static int[] a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    /* loaded from: classes.dex */
    public static abstract class BootFinishTask implements LegoTask {
        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final int targetProcess() {
            return 1;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.BOOT_FINISH;
        }

        public BootFinishTask() {
        }

        public /* synthetic */ BootFinishTask(int i) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class MainThreadTask implements LegoTask {
        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
        public final /* synthetic */ Worker.Result doWork() {
            return LegoTask.CC.$default$doWork(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Condition getCondition() {
            return LegoTask.CC.$default$getCondition(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ int getPriority() {
            return LegoTask.CC.$default$getPriority(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ResourceType getResourceType() {
            return LegoTask.CC.$default$getResourceType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ ScheduleType getScheduleType() {
            return LegoTask.CC.$default$getScheduleType(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ int getState() {
            return LegoTask.CC.$default$getState(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ Worker getWorker() {
            LegoComponent.CC.$default$getWorker(this);
            return this;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
        public final /* synthetic */ String key() {
            return getClass().getSimpleName();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ ProcessType process() {
            return ProcessType.MAIN;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final /* synthetic */ boolean serialExecute() {
            return LegoTask.CC.$default$serialExecute(this);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final int targetProcess() {
            return 1;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
        public final /* synthetic */ TriggerType triggerType() {
            return TriggerType.TASK_BOOT_FINISH;
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask
        public final WorkType type() {
            return WorkType.MAIN;
        }

        public MainThreadTask() {
        }

        public /* synthetic */ MainThreadTask(int i) {
            this();
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    /* renamed from: com.ss.android.ugc.aweme.legoImp.task.MemOptTask$24, reason: invalid class name */
    /* loaded from: classes46.dex */
    public class AnonymousClass24 extends BootFinishTask {
        public AnonymousClass24() {
            super(0);
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(final Context context) {
            ((Application) AppContextManager.INSTANCE.getApplicationContext()).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1ECU
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    boolean zBoostByFrameworkPerfLock;
                    C1ECV c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null);
                    if (c1ecv != null && c1ecv.LIZ) {
                        zBoostByFrameworkPerfLock = PerfLockBooster.boostByFrameworkPerfLock(context, c1ecv.LIZIZ, c1ecv.LIZJ, c1ecv.LIZLLL);
                    } else {
                        zBoostByFrameworkPerfLock = false;
                    }
                    C1ECT c1ect = (C1ECT) ABManager.getInstance().getValueSafely(true, "douyin_qualcom_native_perflock_extend_ab", 31744, C1ECT.class, null);
                    if (c1ect != null && c1ect.LIZ && c1ect.LIZJ) {
                        MemOptTask.LIZLLL(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, context);
                    }
                    if (ABManager.getInstance().getIntValue(true, "douyin_perflock_applog_report_ab", 31744, 0) > 0) {
                        if (c1ecv != null && c1ecv.LIZ) {
                            MemOptTask memOptTask = MemOptTask.this;
                            int i = c1ecv.LIZIZ;
                            String str = c1ecv.LIZJ;
                            int i2 = c1ecv.LIZLLL;
                            memOptTask.getClass();
                            MemOptTask.LIZJ(i, i2, str, true, zBoostByFrameworkPerfLock);
                            return;
                        }
                        MemOptTask.this.getClass();
                        MemOptTask.LIZJ(0, 0, null, false, false);
                    }
                }
            });
        }
    }

    public static void LIZ(BootFinishTask bootFinishTask) {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) bootFinishTask);
        transaction.commit();
    }

    /* renamed from: com.ss.android.ugc.aweme.legoImp.task.MemOptTask$26, reason: invalid class name */
    public class AnonymousClass26 extends BootFinishTask {
        public final /* synthetic */ C2372541HnN a;
        public final /* synthetic */ boolean b;

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(final Context context) {
            final PthreadTimer pthreadTimer = new PthreadTimer("MemOptTask$26");
            final int[] iArr = {0};
            long j = this.a.LJ * 60 * 1000;
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.1HnM
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    String str = this.e.a.LIZIZ;
                    if (str != null) {
                        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        final Context context2 = context;
                        MemOptTask.AnonymousClass26 anonymousClass26 = this.e;
                        final C2372541HnN c2372541HnN = anonymousClass26.a;
                        final boolean z = anonymousClass26.b;
                        C713502ji.LIZ(strArrSplit, new InterfaceC713702jk() { // from class: X.1HnO
                            @Override // X.InterfaceC713702jk
                            public final void LIZ(int i) {
                                int i2;
                                Context context3 = context2;
                                C2372541HnN c2372541HnN2 = c2372541HnN;
                                boolean z2 = z;
                                int i3 = c2372541HnN2.LIZJ;
                                if (z2) {
                                    i2 = -1;
                                } else {
                                    i2 = 1;
                                }
                                PerfLockBooster.doCPUScheduleOptimize(context3, i3, i2, i);
                            }
                        });
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + 1;
                    }
                    if (iArr[0] >= this.e.a.LIZLLL) {
                        pthreadTimer.cancel();
                    }
                }
            }, j, j);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass26(C2372541HnN c2372541HnN, boolean z) {
            super(0);
            this.a = c2372541HnN;
            this.b = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        int[] iArrLJ;
        int[] iArrLJ2;
        int i;
        String str;
        String str2;
        final C2380761I1n c2380761I1n = (C2380761I1n) ABManager.getInstance().getValueSafely(true, "douyin_fastmalloc_ab_settings", 31744, C2380761I1n.class, null);
        if (c2380761I1n != null && c2380761I1n.LIZ) {
            if (c2380761I1n.LIZIZ) {
                LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.1
                    {
                        super(0);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        FastMalloc.LIZ(c2380761I1n.LIZJ);
                    }
                });
            } else {
                FastMalloc.LIZ(c2380761I1n.LIZJ);
            }
        }
        final C2380751I1m c2380751I1m = (C2380751I1m) ABManager.getInstance().getValueSafely(true, "douyin_dex_preload_settings", 31744, C2380751I1m.class, null);
        if (c2380751I1m != null && c2380751I1m.LIZ) {
            if (c2380751I1m.LIZIZ) {
                LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.2
                    {
                        super(0);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        DexOptimizer.disableDexPreload(context2, c2380751I1m.LIZJ);
                        if (c2380751I1m.LIZLLL) {
                            DexOptimizer.optimizeDexFilePreload(context2);
                        }
                    }
                });
            } else {
                DexOptimizer.disableDexPreload(context, c2380751I1m.LIZJ);
                if (c2380751I1m.LIZLLL) {
                    DexOptimizer.optimizeDexFilePreload(context);
                }
            }
        }
        int i2 = 262144;
        if (ABManager.getInstance().getBooleanValue(true, "douyin_native_thread_shrink_immediate", 31744, false)) {
            int intValue = ABManager.getInstance().getIntValue(true, "douyin_native_thread_shrink_immediate_size", 31744, 524288);
            if (intValue < 262144) {
                intValue = 262144;
            }
            NativeAllocatorOptimizer.doShrinkNativeThread(context, intValue);
        }
        if (ABManager.getInstance().getBooleanValue(true, "douyin_native_thread_shrink_when_64bit", 31744, false) && !Process.is64Bit()) {
            int intValue2 = ABManager.getInstance().getIntValue(true, "douyin_native_thread_shrink_immediate_size", 31744, 524288);
            if (intValue2 >= 262144) {
                i2 = intValue2;
            }
            NativeAllocatorOptimizer.doShrinkNativeThread(context, i2);
        }
        int intValue3 = ABManager.getInstance().getIntValue(true, "douyin_heap_optimizer_v2_max_api_ctrl", 31744, 0);
        if (intValue3 > 0) {
            HeapGCOptimizerV2.setHeapOptMaxAPISupport(intValue3);
        }
        final C1276750jDi c1276750jDi = (C1276750jDi) ABManager.getInstance().getValueSafely(true, "douyin_heap_optimizer_v2_absettings", 31744, C1276750jDi.class, null);
        if (c1276750jDi != null && c1276750jDi.LIZ) {
            HeapGCOptimizerV2.optimize(context, c1276750jDi.LIZIZ, c1276750jDi.LIZJ, 0);
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.3
                {
                    super(0);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C1276750jDi c1276750jDi2 = c1276750jDi;
                    HeapGCOptimizerV2.optimize(context2, c1276750jDi2.LIZLLL, c1276750jDi2.LIZJ, c1276750jDi2.LJ);
                    float floatValue = ABManager.getInstance().getFloatValue(true, "douyin_heap_optimizer_v2_max_heapusage_ctl", 31744, 1.0f);
                    if (floatValue < 1.0f) {
                        HeapGCOptimizerV2.setMaxHeapUsageAddGCDiff(context2, floatValue);
                    }
                }
            });
        }
        C2380781I1p c2380781I1p = (C2380781I1p) ABManager.getInstance().getValueSafely(true, "douyin_heap_optimizer_v2_extend_control", 31744, C2380781I1p.class, null);
        if (c2380781I1p != null && c2380781I1p.LIZ) {
            int i3 = c2380781I1p.LIZIZ;
            if ((i3 & 32) != 0) {
                final int i4 = i3 % 48;
                if ((i3 & 11599872) != 0) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            HeapGCOptimizerV2.disableNativeAllocGC(context2, i4);
                        }
                    });
                } else {
                    HeapGCOptimizerV2.disableNativeAllocGC(context, i4);
                }
            }
            int i5 = c2380781I1p.LIZJ;
            if ((i5 & 32) != 0) {
                final int i6 = i5 % 48;
                if ((i5 & 11599872) != 0) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            HeapGCOptimizerV2.disableRequestTrim(context2, i6);
                        }
                    });
                } else {
                    HeapGCOptimizerV2.disableRequestTrim(context, i6);
                }
            }
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_reuse_partial_tlab_ab", 31744, 0) > 0) {
            HeapGCOptimizerV2.reusePartialTLAB(context);
        }
        final int intValue4 = ABManager.getInstance().getIntValue(true, "douyin_graphic_extra_buffer_bf_opt", 31744, 0);
        if (intValue4 != 0) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    NativeAllocatorOptimizer.doSetExtraGraphicBuffer(context2, intValue4);
                }
            });
        }
        final int intValue5 = ABManager.getInstance().getIntValue(true, "douyin_gui_graphic_extra_buffer", 31744, 0);
        if (intValue5 > 0) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    NativeAllocatorOptimizer.doSetGUIExtraGraphicBuffer(context2, intValue5);
                }
            });
        }
        final C1278750jGw c1278750jGw = (C1278750jGw) ABManager.getInstance().getValueSafely(true, "douyin_heap_gc_bootfinish_settings", 31744, C1278750jGw.class, null);
        if (c1278750jGw != null && c1278750jGw.LIZ) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.8
                {
                    super(0);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C1278750jGw c1278750jGw2 = c1278750jGw;
                    HeapGCOptimizer.optimize(context2, c1278750jGw2.LIZIZ, c1278750jGw2.LIZJ, c1278750jGw2.LIZLLL);
                }
            });
        }
        final C2380791I1q c2380791I1q = (C2380791I1q) ABManager.getInstance().getValueSafely(true, "douyin_heap_expand_bootfinish_settings", 31744, C2380791I1q.class, null);
        if (c2380791I1q != null && c2380791I1q.LIZ && c2380791I1q.LIZJ > 0) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.9
                {
                    super(0);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C2380791I1q c2380791I1q2 = c2380791I1q;
                    HeapGCOptimizer.heapExpand(context2, c2380791I1q2.LIZJ, c2380791I1q2.LIZIZ);
                }
            });
        }
        if (NativeAllocatorOptimizer.isJemallocAllocator(context)) {
            final int intValue6 = ABManager.getInstance().getIntValue(true, "douyin_jemalloc_decaytime_opt", 31744, -1);
            if (intValue6 > 0) {
                LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        NativeAllocatorOptimizer.doJemallocDecayOpt(context2, intValue6);
                    }
                });
            }
            int intValue7 = ABManager.getInstance().getIntValue(true, "douyin_hwui_purge_control_ab", 31744, 0);
            if (intValue7 != 0) {
                JemallocExtend.hwuiPurgeCtl(context, intValue7);
            }
            final C2380711I1i c2380711I1i = (C2380711I1i) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_settings", 31744, C2380711I1i.class, null);
            if (c2380711I1i != null && c2380711I1i.LIZ) {
                if (c2380711I1i.LIZIZ) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.12
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            if (c2380711I1i.LIZJ) {
                                JemallocExtend.extendArena(context2);
                            }
                            if (c2380711I1i.LIZLLL) {
                                JemallocExtend.renderThreadExtendArena(context2);
                            }
                        }
                    });
                } else {
                    if (c2380711I1i.LIZJ) {
                        MainThreadTask mainThreadTask = new MainThreadTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.13
                            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                            public final void run(Context context2) {
                                JemallocExtend.extendArena(context2);
                            }
                        };
                        Lego.Transaction transaction = Lego.INSTANCE.transaction();
                        transaction.add((LegoTask) mainThreadTask);
                        transaction.commit();
                    }
                    if (c2380711I1i.LIZLLL) {
                        JemallocExtend.renderThreadExtendArena(context);
                    }
                }
            }
            final C2380741I1l c2380741I1l = (C2380741I1l) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_ex_art", 31744, C2380741I1l.class, null);
            if (c2380741I1l != null && c2380741I1l.LIZ) {
                if (c2380741I1l.LIZIZ) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.14
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocExtend.artThreadExtendArena(context2, c2380741I1l.LIZJ);
                        }
                    });
                } else {
                    JemallocExtend.artThreadExtendArena(context, c2380741I1l.LIZJ);
                }
            }
            final C2380741I1l c2380741I1l2 = (C2380741I1l) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_ex_player", 31744, C2380741I1l.class, null);
            if (c2380741I1l2 != null && c2380741I1l2.LIZ) {
                if (c2380741I1l2.LIZIZ) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.15
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocExtend.playerExtendArena(context2, c2380741I1l2.LIZJ);
                        }
                    });
                } else {
                    JemallocExtend.playerExtendArena(context, c2380741I1l2.LIZJ);
                }
            }
            final C2380741I1l c2380741I1l3 = (C2380741I1l) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_ex_partial_libs", 31744, C2380741I1l.class, null);
            if (c2380741I1l3 != null && c2380741I1l3.LIZ) {
                if (c2380741I1l3.LIZIZ) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.16
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            JemallocExtend.otherCoreLibsExtendArena(context2, c2380741I1l3.LIZJ);
                        }
                    });
                } else {
                    JemallocExtend.otherCoreLibsExtendArena(context, c2380741I1l3.LIZJ);
                }
            }
            final C2380731I1k c2380731I1k = (C2380731I1k) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_ex_specific", 31744, C2380731I1k.class, null);
            if (c2380731I1k != null && c2380731I1k.LIZ && (str2 = c2380731I1k.LIZIZ) != null) {
                if (c2380731I1k.LIZJ) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.17
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            C2380731I1k c2380731I1k2 = c2380731I1k;
                            JemallocExtend.extendArenaSpecific(context2, c2380731I1k2.LIZIZ, c2380731I1k2.LIZLLL);
                        }
                    });
                } else {
                    JemallocExtend.extendArenaSpecific(context, str2, c2380731I1k.LIZLLL);
                }
            }
            final C2380731I1k c2380731I1k2 = (C2380731I1k) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_ex_specific2", 31744, C2380731I1k.class, null);
            if (c2380731I1k2 != null && c2380731I1k2.LIZ && (str = c2380731I1k2.LIZIZ) != null) {
                if (c2380731I1k2.LIZJ) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.18
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            C2380731I1k c2380731I1k3 = c2380731I1k2;
                            JemallocExtend.extendArenaSpecific2(context2, c2380731I1k3.LIZIZ, c2380731I1k3.LIZLLL);
                        }
                    });
                } else {
                    JemallocExtend.extendArenaSpecific2(context, str, c2380731I1k2.LIZLLL);
                }
            }
            final C2380721I1j c2380721I1j = (C2380721I1j) ABManager.getInstance().getValueSafely(true, "douyin_jemalloc_extend_auto_final", 31744, C2380721I1j.class, null);
            if (c2380721I1j != null && c2380721I1j.LIZ && (i = c2380721I1j.LIZIZ) > 0) {
                if (c2380721I1j.LIZLLL) {
                    LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.19
                        {
                            super(0);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context2) {
                            C2380721I1j c2380721I1j2 = c2380721I1j;
                            JemallocExtend.extendMultiArenaToAuto(context2, c2380721I1j2.LIZIZ, c2380721I1j2.LIZJ);
                        }
                    });
                } else {
                    JemallocExtend.extendMultiArenaToAuto(context, i, c2380721I1j.LIZJ);
                }
            }
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_livelogger_object_preloadab", 31744, 0) > 0) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.11
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) throws IllegalAccessException, InstantiationException {
                    try {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.log.LoggerLifeManagerService").newInstance();
                        } catch (IllegalAccessException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.obj", "jus1inob", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        } catch (InstantiationException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem.obj", "jus1inob", "java/lang/InstantiationException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.MemOptTask$11", "ru", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            });
        }
        LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.21
            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(final Context context2) {
                C1275880jCJ.LJII.add(new InterfaceC1275890jCK() { // from class: X.13oH
                    @Override // X.InterfaceC1275890jCK
                    public final void LJJIIZI(String str3) {
                    }

                    @Override // X.InterfaceC1275890jCK
                    public final void LJJIJL(String str3) {
                        C20164113oK c20164113oK;
                        AbstractC20163113oA abstractC20163113oA;
                        C20164113oK c20164113oK2;
                        AbstractC20163113oA abstractC20163113oA2;
                        C20164113oK c20164113oK3;
                        AbstractC20163113oA abstractC20163113oA3;
                        Context context3 = context2;
                        C20165213oV c20165213oV = (C20165213oV) ABManager.getInstance().getValueSafely(true, "douyin_janna_booster_ab_control", 31744, C20165213oV.class, null);
                        if (c20165213oV != null && c20165213oV.LIZ) {
                            Janna janna = C1290030jZ8.LIZ;
                            if (!janna.LIZ) {
                                janna.LIZIZ(context3);
                            }
                            if (c20165213oV.LIZIZ) {
                                CapabilityType capabilityType = CapabilityType.APP_LONG_BOOST;
                                if (janna.LIZJ(capabilityType)) {
                                    long j = c20165213oV.LJ;
                                    if (janna.LIZ && (abstractC20163113oA3 = (c20164113oK3 = janna.LIZIZ).LIZIZ) != null) {
                                        if (!abstractC20163113oA3.LJI(capabilityType)) {
                                            C1282260jMb.LIZ("PlatformAdapter", "startAppLongBoost, not has this capability");
                                        } else {
                                            c20164113oK3.LIZIZ.LJIIZILJ(j);
                                        }
                                    }
                                }
                            }
                            if (c20165213oV.LIZJ) {
                                CapabilityType capabilityType2 = CapabilityType.GPU_BOOST;
                                if (janna.LIZJ(capabilityType2)) {
                                    long j2 = c20165213oV.LJ;
                                    if (janna.LIZ && (abstractC20163113oA2 = (c20164113oK2 = janna.LIZIZ).LIZIZ) != null) {
                                        if (!abstractC20163113oA2.LJI(capabilityType2)) {
                                            C1282260jMb.LIZ("PlatformAdapter", "startGPUBoost, not has this capability");
                                        } else {
                                            c20164113oK2.LIZIZ.LJIJI(j2);
                                        }
                                    }
                                }
                            }
                            if (c20165213oV.LIZLLL) {
                                CapabilityType capabilityType3 = CapabilityType.DDR_BOOST;
                                if (janna.LIZJ(capabilityType3)) {
                                    long j3 = c20165213oV.LJ;
                                    if (janna.LIZ && (abstractC20163113oA = (c20164113oK = janna.LIZIZ).LIZIZ) != null) {
                                        if (!abstractC20163113oA.LJI(capabilityType3)) {
                                            C1282260jMb.LIZ("PlatformAdapter", "startDDRBoost, not has this capability");
                                        } else {
                                            c20164113oK.LIZIZ.LJIJ(j3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                });
            }
        });
        int intValue8 = ABManager.getInstance().getIntValue(true, "douyin_perflock_extend_boost_ab", 31744, 0);
        if (intValue8 > 0) {
            PerfLockBooster.setGlobalExtendBoostLevel(intValue8);
        }
        if (ABManager.getInstance().getBooleanValue(true, "douyin_qualcomm_untrusted_issue_fix_enable", 31744, false)) {
            PerfLockBooster.setsFixQualUnTrustedAppAccessIssue(true);
        }
        C1ECV c1ecv = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null);
        if (c1ecv != null && c1ecv.LIZ) {
            PerfLockBooster.boostByFrameworkPerfLock(context, c1ecv.LIZIZ, c1ecv.LIZJ, c1ecv.LIZLLL);
        }
        final C1ECV c1ecv2 = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_slide_control_ab", 31744, C1ECV.class, null);
        if (c1ecv2 != null && c1ecv2.LIZ) {
            C1275880jCJ.LJII.add(new InterfaceC1275890jCK() { // from class: X.1ECX
                @Override // X.InterfaceC1275890jCK
                public final void LJJIIZI(String str3) {
                }

                @Override // X.InterfaceC1275890jCK
                public final void LJJIJL(String str3) {
                    Context context2 = context;
                    C1ECV c1ecv3 = c1ecv2;
                    PerfLockBooster.boostByFrameworkPerfLock(context2, c1ecv3.LIZIZ, c1ecv3.LIZJ, c1ecv3.LIZLLL);
                }
            });
        }
        C1ECT c1ect = (C1ECT) ABManager.getInstance().getValueSafely(true, "douyin_qualcom_native_perflock_extend_ab", 31744, C1ECT.class, null);
        if (c1ect != null && c1ect.LIZ && c1ect.LIZIZ) {
            C1275880jCJ.LJII.add(new InterfaceC1275890jCK() { // from class: X.1ECY
                @Override // X.InterfaceC1275890jCK
                public final void LJJIIZI(String str3) {
                }

                @Override // X.InterfaceC1275890jCK
                public final void LJJIJL(String str3) {
                    MemOptTask.LIZLLL(LivePhotoEditExperiments.DEFAULT, context);
                }
            });
        }
        if ((ABManager.getInstance().getIntValue(true, "douyin_refined_boost_ab", 31744, 0) & 16) != 0) {
            LIZ(new AnonymousClass24());
        }
        LIZLLL(-1, context);
        C2380691I1g c2380691I1g = (C2380691I1g) ABManager.getInstance().getValueSafely(true, "douyin_mtk_native_perflock_settings", 31744, C2380691I1g.class, null);
        if (c2380691I1g != null && c2380691I1g.LIZ) {
            if (c2380691I1g.LIZIZ != null && PerfLockBooster.isMTKPerdValid(context) && (iArrLJ2 = LJ(c2380691I1g.LIZIZ, 16)) != null && iArrLJ2.length > 0) {
                PerfLockBooster.boostMTKDEVWithParams(context, iArrLJ2, c2380691I1g.LIZLLL);
            }
            if (c2380691I1g.LIZJ != null && PerfLockBooster.isMTKPerfServiceValid(context) && (iArrLJ = LJ(c2380691I1g.LIZJ, 10)) != null && iArrLJ.length > 0) {
                PerfLockBooster.boostMTKByPerfservice(context, iArrLJ, c2380691I1g.LIZLLL);
            }
        }
        final C2372561HnP c2372561HnP = (C2372561HnP) ABManager.getInstance().getValueSafely(true, "douyin_task_schedule_opt_ab", 31744, C2372561HnP.class, null);
        final boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "douyin_task_disable_bindcoure_ab", 31744, false);
        if (c2372561HnP != null && c2372561HnP.LIZ) {
            LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.25
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(final Context context2) {
                    String str3 = c2372561HnP.LIZIZ;
                    if (str3 != null) {
                        String[] strArrSplit = str3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        final C2372561HnP c2372561HnP2 = c2372561HnP;
                        final boolean z = booleanValue;
                        C713502ji.LIZ(strArrSplit, new InterfaceC713702jk() { // from class: X.1HnQ
                            @Override // X.InterfaceC713702jk
                            public final void LIZ(int i7) {
                                int i8;
                                Context context3 = context2;
                                C2372561HnP c2372561HnP3 = c2372561HnP2;
                                boolean z2 = z;
                                int i9 = c2372561HnP3.LIZJ;
                                if (z2) {
                                    i8 = -1;
                                } else {
                                    i8 = 2;
                                }
                                PerfLockBooster.doCPUScheduleOptimize(context3, i9, i8, i7);
                            }
                        });
                    }
                    String str4 = c2372561HnP.LIZLLL;
                    if (str4 != null) {
                        String[] strArrSplit2 = str4.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        final C2372561HnP c2372561HnP3 = c2372561HnP;
                        final boolean z2 = booleanValue;
                        C713502ji.LIZ(strArrSplit2, new InterfaceC713702jk() { // from class: X.1HnR
                            @Override // X.InterfaceC713702jk
                            public final void LIZ(int i7) {
                                int i8;
                                Context context3 = context2;
                                C2372561HnP c2372561HnP4 = c2372561HnP3;
                                boolean z3 = z2;
                                int i9 = c2372561HnP4.LJ;
                                if (z3) {
                                    i8 = -1;
                                } else {
                                    i8 = 1;
                                }
                                PerfLockBooster.doCPUScheduleOptimize(context3, i9, i8, i7);
                            }
                        });
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        }
        C2372541HnN c2372541HnN = (C2372541HnN) ABManager.getInstance().getValueSafely(true, "douyin_task_schedule_opt_after_bf_ab", 31744, C2372541HnN.class, null);
        if (c2372541HnN != null && c2372541HnN.LIZ) {
            LIZ(new AnonymousClass26(c2372541HnN, booleanValue));
        }
        if ((ABManager.getInstance().getIntValue(true, "douyin_low_mem_device_cpuabi_settings", 31744, 1) != 1 || !C459400Ht9.LJFF().equals("false")) && (ABManager.getInstance().getIntValue(true, "douyin_low_mem_device_cpuabi_settings", 31744, 1) != 2 || C459400Ht9.LJ() != 32)) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (ABManager.getInstance().getIntValue(true, "douyin_low_mem_device_cpuabi_settings", 31744, 1) > 0) {
                DeviceInfo.LJIIL(applicationContext);
            }
        }
        AppContextManager.INSTANCE.getApplicationContext();
        ABManager.getInstance().getValueSafely(true, "douyin_low_mem_runtime_settings", 31744, C2380821I1t.class, null);
    }

    public static int[] LJ(String str, int i) {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        int[] iArr = new int[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                iArr[i2] = Integer.parseInt(strArrSplit[i2], i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem21", "pastrtint3arbrad4", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return iArr;
    }

    public static void LIZLLL(final int i, Context context) {
        String str;
        final C2380701I1h c2380701I1h = (C2380701I1h) ABManager.getInstance().getValueSafely(true, "douyin_native_perflock_settings", 31744, C2380701I1h.class, null);
        if (c2380701I1h != null && c2380701I1h.LIZ) {
            if (a == null && (str = c2380701I1h.LIZJ) != null) {
                a = LJ(str, 16);
            }
            if (c2380701I1h.LIZIZ) {
                LIZ(new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.MemOptTask.20
                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        int[] iArr = MemOptTask.a;
                        if (iArr != null && iArr.length > 0) {
                            int i2 = i;
                            if (i2 > 0) {
                                PerfLockBooster.boostDevWithParams(context2, iArr, i2);
                            } else {
                                PerfLockBooster.boostDevWithParams(context2, iArr, c2380701I1h.LIZLLL);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                return;
            }
            int[] iArr = a;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (i > 0) {
                PerfLockBooster.boostDevWithParams(context, iArr, i);
            } else {
                PerfLockBooster.boostDevWithParams(context, iArr, c2380701I1h.LIZLLL);
            }
        }
    }

    public static void LIZJ(int i, int i2, String str, boolean z, boolean z2) {
        int i3;
        C1289540jYL c1289540jYL = new C1289540jYL();
        int i4 = 1;
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        c1289540jYL.LIZ(Integer.valueOf(i3), "is_enable");
        c1289540jYL.LIZIZ(Scene.SCENE_SERVICE, "second");
        c1289540jYL.LIZ(Integer.valueOf(i), "perf_type");
        if (str == null) {
            str = "null";
        }
        c1289540jYL.LIZIZ("paras", str);
        c1289540jYL.LIZ(Integer.valueOf(i2), "timeout");
        c1289540jYL.LIZ(Integer.valueOf(PerfLockBooster.isExtendBoostEnable() ? 1 : 0), "is_extend");
        if (!z2) {
            i4 = 0;
        }
        c1289540jYL.LIZ(Integer.valueOf(i4), "is_success");
        c1289540jYL.LIZ(0, "backup_msg");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_framework_perflock_usage", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.legoImp.task.MemOptTask", "com.ss.android.ugc.aweme.legoImp.task.MemOptTask", "doPerflockApplogReport", "(ZZILjava/lang/String;I)V", "0");
        AppContextManager.INSTANCE.getChannel().equals("local_test");
    }
}
