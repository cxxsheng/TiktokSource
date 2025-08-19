package com.tt.miniapp.preload;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadTaskHandler {
    public static final Companion Companion = new Companion();
    public final MiniAppContext appContext;
    public final Lazy firstTaskDelay$delegate;
    public final boolean isOnMain;
    public final GroupConfig mGroup;
    public volatile boolean mIsStarted;
    public final BdpTask mTask;
    public final LinkedList<PreloadTask> mTaskQueue;
    public final Lazy taskDelayInterval$delegate;

    public static final class Companion {
    }

    public static abstract class PreloadTask implements Runnable {
        public CallbackRunnable _d_p;
        public final String taskName;

        public final String getTaskName() {
            return this.taskName;
        }

        public PreloadTask(String taskName) {
            Intrinsics.checkNotNullParameter(taskName, "taskName");
            this.taskName = taskName;
        }
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final boolean isOnMain() {
        return this.isOnMain;
    }

    private final long getFirstTaskDelay() {
        return ((Number) this.firstTaskDelay$delegate.getValue()).longValue();
    }

    public final long getTaskDelayInterval() {
        return ((Number) this.taskDelayInterval$delegate.getValue()).longValue();
    }

    public final void start() {
        BdpLogger.i("PreloadTaskHandler", "start");
        if (!this.mIsStarted) {
            this.mIsStarted = true;
            runSchedule(getFirstTaskDelay());
        }
    }

    public final void runSchedule(long j) {
        BdpTask.Builder builderNewBuilder = this.mTask.newBuilder();
        builderNewBuilder.delayedMillis(j);
        builderNewBuilder.runnable(new ALambdaS842S0100000_11(this, 643));
        builderNewBuilder.start();
    }

    public final void post(PreloadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.mIsStarted) {
            this.mTaskQueue.offer(task);
            if (this.mGroup.getTaskCount() == 0) {
                runSchedule(getTaskDelayInterval());
                return;
            }
            return;
        }
        this.mTaskQueue.offer(task);
    }

    public PreloadTaskHandler(MiniAppContext appContext, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.isOnMain = z;
        this.firstTaskDelay$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 642));
        this.taskDelayInterval$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 644));
        this.mTaskQueue = new LinkedList<>();
        GroupConfig groupConfigProduceGroup = BdpTask.Companion.produceGroup(1);
        this.mGroup = groupConfigProduceGroup;
        BdpTask.Builder builder = new BdpTask.Builder();
        if (z) {
            builder.onMain();
        }
        builder.syncSubmit();
        builder.group(groupConfigProduceGroup);
        this.mTask = builder.build();
    }

    public final void reportTaskFinish(final PreloadTask preloadTask, long j) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        BdpAppContextLogger log = this.appContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#reportTaskFinish task=");
        sb.append(preloadTask.getTaskName());
        sb.append(" dur=");
        sb.append(jElapsedRealtime);
        log.i("PreloadTaskHandler", StringBuilderCache.release(sb));
        ((MpTimeLineReporterService) this.appContext.getService(MpTimeLineReporterService.class)).addPoint("preload_task", new Callable() { // from class: com.tt.miniapp.preload.PreloadTaskHandler.reportTaskFinish.1
            @Override // java.util.concurrent.Callable
            public final JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("task_name", preloadTask.getTaskName());
                extraBuilder.kv("duration", Long.valueOf(jElapsedRealtime));
                return extraBuilder.build();
            }
        });
    }
}
