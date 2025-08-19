package com.bytedance.bdp.app.miniapp.business.launch.contextservice;

import X.C2228181C2r;
import X.C2228201C2t;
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
    public static final C2228201C2t Companion = new Object() { // from class: X.1C2t
    };
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public List<InvokeOnceTask> taskList;

    public final double getDeviceOverall() {
        return ((Number) this.c.getValue()).doubleValue();
    }

    public final BdpHandler getHandler() {
        return (BdpHandler) this.a.getValue();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void onLcp() {
        if (!((InvokeOnceTask) this.b.getValue()).c.get()) {
            getHandler().post((InvokeOnceTask) this.b.getValue());
        }
    }

    public static abstract class InvokeOnceTask implements Runnable {
        public CallbackRunnable _d_p;
        public final String a;
        public final BdpTask.TaskType b;
        public final AtomicBoolean c;
        public final long d;

        public abstract void LIZ();

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException, NoSuchAlgorithmException {
            if (this.c.getAndSet(true)) {
                return;
            }
            ALambdaS878S0100000_47 aLambdaS878S0100000_47 = new ALambdaS878S0100000_47(this, 22);
            if (this.b != null) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.nonCancel();
                builder.taskType(this.b);
                builder.runnable(new ALambdaS878S0100000_47((Function0) aLambdaS878S0100000_47, 21));
                builder.start();
                return;
            }
            aLambdaS878S0100000_47.invoke();
        }

        public InvokeOnceTask(String taskName, BdpTask.TaskType taskType) {
            Intrinsics.checkNotNullParameter(taskName, "taskName");
            this.a = taskName;
            this.b = taskType;
            this.c = new AtomicBoolean(false);
            this.d = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void onFp() {
        if (!((InvokeOnceTask) this.b.getValue()).c.get()) {
            getHandler().postDelayed((InvokeOnceTask) this.b.getValue(), ((Number) this.d.getValue()).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchTaskOptimizer(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(40));
        this.taskList = Collections.synchronizedList(new ArrayList());
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 24));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(15));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 23));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 25));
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

    @Override // com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService
    public void delayTask(String name, BdpTask.TaskType type, Function0<Unit> action) throws Resources.NotFoundException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        addTask(name, type, action);
    }

    public final void addTask(final String str, final BdpTask.TaskType taskType, final Function0<Unit> function0) throws Resources.NotFoundException, NoSuchAlgorithmException {
        boolean z;
        long jLongValue = ((Number) this.e.getValue()).longValue();
        InvokeOnceTask invokeOnceTask = new InvokeOnceTask(str, taskType) { // from class: X.1C2s
            public CallbackRunnable _d_p;

            @Override // com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchTaskOptimizer.InvokeOnceTask
            public final void LIZ() {
                if (this.getDelayTaskTriggerTs() == null) {
                    this.setDelayTaskTriggerTs(Long.valueOf(System.currentTimeMillis()));
                }
                function0.invoke();
            }
        };
        List<InvokeOnceTask> taskList = this.taskList;
        Intrinsics.checkNotNullExpressionValue(taskList, "taskList");
        synchronized (taskList) {
            if (!((C2228181C2r) this.b.getValue()).c.get()) {
                this.taskList.add(invokeOnceTask);
                getHandler().postDelayed(invokeOnceTask, jLongValue);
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
