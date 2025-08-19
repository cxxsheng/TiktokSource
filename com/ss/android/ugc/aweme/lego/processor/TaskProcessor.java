package com.ss.android.ugc.aweme.lego.processor;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.lego.extensions.RunState;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TaskProcessor implements IProcessor {
    public static final TaskProcessor INSTANCE = new TaskProcessor();
    public static Context context;

    @Override // com.ss.android.ugc.aweme.lego.processor.IProcessor
    public void init(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
    }

    public final boolean isRunningTask(LegoRunStateTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ProcessRuntime processRuntime = ProcessRuntime.INSTANCE;
        if (!processRuntime.getUnexpectedProcess$lego_release() && !processRuntime.checkProcess$lego_release(task)) {
            return false;
        }
        return task.runState().isRunning();
    }

    public final void ensureTask(LegoRunStateTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ProcessRuntime processRuntime = ProcessRuntime.INSTANCE;
        if ((processRuntime.getUnexpectedProcess$lego_release() || processRuntime.checkProcess$lego_release(task)) && !task.runState().isFinished()) {
            Lego lego = Lego.INSTANCE;
            LegoInterceptor legoInterceptor$lego_release = lego.getLegoInterceptor$lego_release();
            if (legoInterceptor$lego_release != null) {
                legoInterceptor$lego_release.begin(task);
            }
            runTask(task);
            LegoInterceptor legoInterceptor$lego_release2 = lego.getLegoInterceptor$lego_release();
            if (legoInterceptor$lego_release2 != null) {
                legoInterceptor$lego_release2.end(task);
            }
        }
    }

    public final void runTask(LegoTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (task) {
            Context context2 = null;
            if (task instanceof LegoRunStateTask) {
                RunState runState = ((LegoRunStateTask) task).runState();
                Intrinsics.checkNotNullExpressionValue(runState, "runState(...)");
                if (runState.isWaiting() && runState.changeToRunning()) {
                    Lego lego = Lego.INSTANCE;
                    LegoInterceptor legoInterceptor$lego_release = lego.getLegoInterceptor$lego_release();
                    if (legoInterceptor$lego_release != null) {
                        legoInterceptor$lego_release.begin(task);
                    }
                    Context context3 = context;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    } else {
                        context2 = context3;
                    }
                    task.run(context2);
                    LegoInterceptor legoInterceptor$lego_release2 = lego.getLegoInterceptor$lego_release();
                    if (legoInterceptor$lego_release2 != null) {
                        legoInterceptor$lego_release2.end(task);
                    }
                }
                runState.changeToFinished();
            } else {
                Lego lego2 = Lego.INSTANCE;
                LegoInterceptor legoInterceptor$lego_release3 = lego2.getLegoInterceptor$lego_release();
                if (legoInterceptor$lego_release3 != null) {
                    legoInterceptor$lego_release3.begin(task);
                }
                Context context4 = context;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context2 = context4;
                }
                task.run(context2);
                LegoInterceptor legoInterceptor$lego_release4 = lego2.getLegoInterceptor$lego_release();
                if (legoInterceptor$lego_release4 != null) {
                    legoInterceptor$lego_release4.end(task);
                }
            }
        }
    }
}
