package com.ss.android.ugc.aweme.legoImp.task;

import X.C1016850cSW;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.ClearCovodeTask;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ClearCovodeTask implements LegoTask {
    public final Lazy a;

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
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0XfS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String absolutePath;
                File[] fileArrListFiles;
                if (this.a.a.getValue() != null && ((File) this.a.a.getValue()).getParentFile() != null) {
                    File parentFile = ((File) this.a.a.getValue()).getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        return;
                    }
                    File parentFile2 = ((File) this.a.a.getValue()).getParentFile();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ClearCovode: ");
                    if (parentFile2 != null) {
                        absolutePath = parentFile2.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb.append(absolutePath);
                    ALog.i("covode_clear", StringBuilderCache.release(sb));
                    if (parentFile2 == null || (fileArrListFiles = parentFile2.listFiles()) == null) {
                        return;
                    }
                    ClearCovodeTask clearCovodeTask = this.a;
                    for (File file : fileArrListFiles) {
                        if (!Intrinsics.areEqual(file.getName(), ((File) clearCovodeTask.a.getValue()).getName())) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("delete: ");
                            sb2.append(file.getAbsolutePath());
                            ALog.i("covode_clear", StringBuilderCache.release(sb2));
                            Intrinsics.checkNotNull(file);
                            FilesKt__UtilsKt.deleteRecursively(file);
                        }
                    }
                }
            }
        });
    }

    public ClearCovodeTask(C1016850cSW config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(config, 419));
    }
}
