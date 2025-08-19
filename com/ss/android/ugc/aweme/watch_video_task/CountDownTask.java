package com.ss.android.ugc.aweme.watch_video_task;

import X.C1146340fpN;
import X.C1146410fpU;
import X.C1146470fpa;
import X.InterfaceC1146440fpX;
import X.InterfaceC1146480fpb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.watch_video_task.model.TaskState;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CountDownTask implements InterfaceC1146440fpX {
    public Disposable LIZ;
    public C1146340fpN LIZIZ;
    public long LJFF;
    public TaskState LIZJ = TaskState.UNKNOW;
    public final Set<Observer<TaskState>> LIZLLL = new LinkedHashSet();
    public final Set<InterfaceC1146480fpb> LJ = new LinkedHashSet();
    public boolean LJI = true;
    public boolean LJII = true;

    @Override // X.InterfaceC1146440fpX
    public final synchronized void LIZ() {
        LJFF();
    }

    @Override // X.InterfaceC1146440fpX
    public final C1146410fpU LIZIZ() {
        return new C1146410fpU(0L, this.LIZJ);
    }

    @Override // X.InterfaceC1146440fpX
    public final void onDestroy() {
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ = null;
        LIZLLL(TaskState.DESTROY);
    }

    public final synchronized void LIZJ() {
        if (this.LIZJ == TaskState.RESUME) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPause, mTimerDisposable=");
            sb.append(this.LIZ);
            ALog.d("CountDownTask", StringBuilderCache.release(sb));
            LIZLLL(TaskState.PAUSE);
            Disposable disposable = this.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009f A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0008, B:8:0x000c, B:10:0x0015, B:12:0x0019, B:14:0x0028, B:15:0x002a, B:17:0x0041, B:20:0x0047, B:23:0x004f, B:28:0x0059, B:31:0x005f, B:33:0x006d, B:35:0x0077, B:37:0x0081, B:38:0x009f), top: B:44:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJFF() {
        /*
            r10 = this;
            r5 = r10
            monitor-enter(r5)
            com.ss.android.ugc.aweme.watch_video_task.model.TaskState r1 = r5.LIZJ     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.ugc.aweme.watch_video_task.model.TaskState r0 = com.ss.android.ugc.aweme.watch_video_task.model.TaskState.FINISH     // Catch: java.lang.Throwable -> Lcc
            if (r1 != r0) goto L9f
            X.0fpN r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L9f
            r3 = 0
            java.lang.String r0 = r0.LJII     // Catch: java.lang.Throwable -> Lcc
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lcc
            if (r0 != 0) goto L9f
            boolean r0 = r5.LJII     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L9f
            java.lang.String r2 = "CountDownTask"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r0 = "upload start, token="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            X.0fpN r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto L2a
            java.lang.String r3 = r0.LIZIZ     // Catch: java.lang.Throwable -> Lcc
        L2a:
            r1.append(r3)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.agilelogger.ALog.d(r2, r0)     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.ugc.aweme.watch_video_task.model.TaskState r0 = com.ss.android.ugc.aweme.watch_video_task.model.TaskState.SUBMITTING     // Catch: java.lang.Throwable -> Lcc
            r5.LIZLLL(r0)     // Catch: java.lang.Throwable -> Lcc
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lcc
            X.0fpN r4 = r5.LIZIZ     // Catch: java.lang.Throwable -> Lcc
            if (r4 == 0) goto L45
            java.lang.String r6 = r4.LJII     // Catch: java.lang.Throwable -> Lcc
            if (r6 != 0) goto L47
        L45:
            java.lang.String r6 = "/luckycat/aweme/v1/task/done/read_video_bonus"
        L47:
            com.ss.android.ugc.aweme.watch_video_task.TaskUploader$IUploadApi r0 = com.ss.android.ugc.aweme.watch_video_task.TaskUploader.LIZ     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.ugc.aweme.watch_video_task.TaskUploader$IUploadApi r3 = com.ss.android.ugc.aweme.watch_video_task.TaskUploader.LIZ     // Catch: java.lang.Throwable -> Lcc
            if (r3 == 0) goto Lca
            if (r4 == 0) goto L53
            java.lang.String r2 = r4.LJII     // Catch: java.lang.Throwable -> Lcc
            if (r2 != 0) goto L55
        L53:
            java.lang.String r2 = "/luckycat/aweme/v1/task/done/read_video_bonus"
        L55:
            java.lang.String r1 = "token"
            if (r4 == 0) goto L5d
            java.lang.String r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> Lcc
            if (r0 != 0) goto L5f
        L5d:
            java.lang.String r0 = ""
        L5f:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> Lcc
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)     // Catch: java.lang.Throwable -> Lcc
            io.reactivex.Observable r1 = r3.uploadTask(r2, r0)     // Catch: java.lang.Throwable -> Lcc
            if (r1 == 0) goto Lca
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()     // Catch: java.lang.Throwable -> Lcc
            io.reactivex.Observable r1 = r1.subscribeOn(r0)     // Catch: java.lang.Throwable -> Lcc
            if (r1 == 0) goto Lca
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()     // Catch: java.lang.Throwable -> Lcc
            io.reactivex.Observable r3 = r1.observeOn(r0)     // Catch: java.lang.Throwable -> Lcc
            if (r3 == 0) goto Lca
            kotlin.jvm.internal.ALambdaS19S1100100_25 r4 = new kotlin.jvm.internal.ALambdaS19S1100100_25     // Catch: java.lang.Throwable -> Lcc
            r9 = 4
            r4.<init>(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> Lcc
            Y.AConsumerS112S0100000_25 r2 = new Y.AConsumerS112S0100000_25     // Catch: java.lang.Throwable -> Lcc
            r0 = 129(0x81, float:1.81E-43)
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> Lcc
            kotlin.jvm.internal.ALambdaS19S1100100_25 r4 = new kotlin.jvm.internal.ALambdaS19S1100100_25     // Catch: java.lang.Throwable -> Lcc
            r9 = 5
            r4.<init>(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> Lcc
            Y.AConsumerS112S0100000_25 r1 = new Y.AConsumerS112S0100000_25     // Catch: java.lang.Throwable -> Lcc
            r0 = 129(0x81, float:1.81E-43)
            r1.<init>(r4, r0)     // Catch: java.lang.Throwable -> Lcc
            r3.subscribe(r2, r1)     // Catch: java.lang.Throwable -> Lcc
            goto Lca
        L9f:
            java.lang.String r2 = "CountDownTask"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r0 = "uploadTask reject, state="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.ugc.aweme.watch_video_task.model.TaskState r0 = r5.LIZJ     // Catch: java.lang.Throwable -> Lcc
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r0 = ", taskData="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            X.0fpN r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> Lcc
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r0 = ", enableRetryUpload="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            boolean r0 = r5.LJII     // Catch: java.lang.Throwable -> Lcc
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lcc
            com.ss.android.agilelogger.ALog.w(r2, r0)     // Catch: java.lang.Throwable -> Lcc
        Lca:
            monitor-exit(r5)
            return
        Lcc:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watch_video_task.CountDownTask.LJFF():void");
    }

    public final void LJ(C1146470fpa l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.LJ.remove(l);
    }

    public final void LIZLLL(TaskState taskState) {
        this.LIZJ = taskState;
        Iterator<Observer<TaskState>> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onChanged(taskState);
        }
    }
}
