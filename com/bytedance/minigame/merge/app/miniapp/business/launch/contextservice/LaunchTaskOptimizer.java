package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import android.content.res.Resources;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LaunchTaskOptimizer extends LaunchTaskOptService {
    public static final Companion Companion = new Companion();
    public final Lazy delayMillis$delegate;
    public final Lazy doAllTasks$delegate;
    public final Lazy handler$delegate;
    public List<InvokeOnceTask> taskList;

    public static final class Companion {
    }

    public static abstract class InvokeOnceTask implements Runnable {
        public CallbackRunnable _d_p;
        public AtomicBoolean isInvoked;
        public final long startTime;
        public final String taskName;
        public final BdpTask.TaskType taskType;

        public abstract void action();

        public final long getStartTime() {
            return this.startTime;
        }

        public final AtomicBoolean isInvoked() {
            return this.isInvoked;
        }

        /* renamed from: isInvoked, reason: collision with other method in class */
        public final boolean m600isInvoked() {
            return this.isInvoked.get();
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException, NoSuchAlgorithmException {
            if (this.isInvoked.getAndSet(true)) {
                return;
            }
            ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(this, 104);
            if (this.taskType != null) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.nonCancel();
                builder.taskType(this.taskType);
                builder.runnable(new ALambdaS878S0100000_47((Function0) aLambdaS878S0100000_47, 103));
                builder.start();
                return;
            }
            aLambdaS878S0100000_47.invoke();
        }

        public final void setInvoked(AtomicBoolean atomicBoolean) {
            Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
            this.isInvoked = atomicBoolean;
        }

        public InvokeOnceTask(String taskName, BdpTask.TaskType taskType) {
            Intrinsics.checkNotNullParameter(taskName, "taskName");
            this.taskName = taskName;
            this.taskType = taskType;
            this.isInvoked = new AtomicBoolean(false);
            this.startTime = System.currentTimeMillis();
        }
    }

    private final long getDelayMillis() {
        return ((Number) this.delayMillis$delegate.getValue()).longValue();
    }

    private final LaunchTaskOptimizer$doAllTasks$2$1 getDoAllTasks() {
        return (LaunchTaskOptimizer$doAllTasks$2$1) this.doAllTasks$delegate.getValue();
    }

    public final BdpHandler getHandler() {
        return (BdpHandler) this.handler$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void onFp() {
        if (!getDoAllTasks().m600isInvoked()) {
            getHandler().postDelayed(getDoAllTasks(), getDelayMillis());
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void onLcp() {
        if (!getDoAllTasks().m600isInvoked()) {
            getHandler().post(getDoAllTasks());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchTaskOptimizer(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.handler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(68));
        this.taskList = Collections.synchronizedList(new ArrayList());
        this.doAllTasks$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 105));
        this.delayMillis$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(52));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void delayCPUTask(String name, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        delayTask(name, BdpTask.TaskType.CPU, action);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void delayIOTask(String name, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        delayTask(name, BdpTask.TaskType.IO, action);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void delayTask(String name, Function0<Unit> action) throws Resources.NotFoundException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        addTask(name, null, action);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void delayUITask(String name, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        delayTask(name, BdpTask.TaskType.MAIN, action);
    }

    private final void addTask(String str, BdpTask.TaskType taskType, Function0<Unit> function0) throws Resources.NotFoundException, NoSuchAlgorithmException {
        addTask(str, taskType, function0, 5000L);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void delayTask(String name, BdpTask.TaskType type, Function0<Unit> action) throws Resources.NotFoundException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        addTask(name, type, action);
    }

    private final void addTask(final String str, final BdpTask.TaskType taskType, final Function0<Unit> function0, long j) throws Resources.NotFoundException, NoSuchAlgorithmException {
        boolean z;
        InvokeOnceTask invokeOnceTask = new InvokeOnceTask(str, taskType) { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer$addTask$task$1
            public CallbackRunnable _d_p;

            @Override // com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer.InvokeOnceTask
            public void action() {
                if (this.getDelayTaskTriggerTs() == null) {
                    this.setDelayTaskTriggerTs(Long.valueOf(System.currentTimeMillis()));
                }
                function0.invoke();
            }
        };
        List<InvokeOnceTask> taskList = this.taskList;
        Intrinsics.checkNotNullExpressionValue(taskList, "taskList");
        synchronized (taskList) {
            if (!getDoAllTasks().m600isInvoked()) {
                this.taskList.add(invokeOnceTask);
                getHandler().postDelayed(invokeOnceTask, j);
                z = false;
            } else {
                z = true;
            }
        }
        if (z) {
            invokeOnceTask.run();
        }
    }
}
