package com.ss.android.ugc.aweme.album.importpipeline.tasks.video;

import X.C1108550eqQ;
import X.C1879630yu6;
import X.C1879660yu9;
import X.C1879850yuS;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C756160Ted;
import X.InterfaceC1880320yvD;
import X.InterfaceC1880350yvG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VideoCompileTask extends AbstractTarotTask<C1879630yu6> {
    public CutOptimizedCompressVideoHelper LIZJ;
    public volatile CountDownLatch LIZLLL;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return "VideoCompileTask";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCompileTask(C1879850yuS inputTarotTask) {
        super(inputTarotTask);
        Intrinsics.checkNotNullParameter(inputTarotTask, "inputTarotTask");
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask, X.InterfaceC1880260yv7
    public final void LIZ(final TaskCallback<C1879630yu6> taskCallback, final C1880290yvA taskContext, C1880220yv3 pipelineContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        InterfaceC1880320yvD interfaceC1880320yvD = new InterfaceC1880320yvD() { // from class: X.0yvV
            @Override // X.InterfaceC1880320yvD
            public final void onCancel() {
                VideoCompileTask videoCompileTask = this.LIZ;
                CountDownLatch countDownLatch = videoCompileTask.LIZLLL;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                videoCompileTask.LIZLLL = null;
                CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = videoCompileTask.LIZJ;
                if (cutOptimizedCompressVideoHelper != null) {
                    cutOptimizedCompressVideoHelper.LIZJ();
                }
                videoCompileTask.LIZJ = null;
                this.LIZ.LIZIZ().LIZ(taskContext);
                taskCallback.onCancel();
            }
        };
        synchronized (taskContext) {
            taskContext.LIZIZ.add(interfaceC1880320yvD);
            z = taskContext.LIZJ;
        }
        if (z) {
            interfaceC1880320yvD.onCancel();
        }
        super.LIZ(taskCallback, taskContext, pipelineContext);
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, final int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            C756160Ted c756160Ted = c1879630yu62.LIZIZ;
            if (c756160Ted.LJIILL != 0 && !c756160Ted.LJIIL && !c1879630yu62.LJI().LIZIZ.LJIIL) {
                Object value = DefaultSchedules.LJFF.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((Executor) value).execute(new Runnable() { // from class: X.0yvU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ().LIZJ(taskContext);
                        try {
                            VideoCompileTask videoCompileTask = this.a;
                            if (videoCompileTask.LIZJ == null) {
                                videoCompileTask.LIZJ = new CutOptimizedCompressVideoHelper();
                            }
                            VideoCompileTask videoCompileTask2 = this.a;
                            C1880290yvA c1880290yvA = taskContext;
                            C1880220yv3 c1880220yv3 = pipelineContext;
                            TaskCallback<C1879630yu6> taskCallback2 = taskCallback;
                            CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = videoCompileTask2.LIZJ;
                            Intrinsics.checkNotNull(cutOptimizedCompressVideoHelper);
                            videoCompileTask2.LJ(c1880290yvA, c1880220yv3, taskCallback2, cutOptimizedCompressVideoHelper, c1879630yu62, i);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.vi.VideoCompileTask$handleResult$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            this.a.LIZIZ().LIZIZ(taskContext, e);
                        }
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip compile with meta info: ");
            sb.append(c1879630yu62.LIZIZ);
            C1879660yu9.LIZ("VideoCompileTask", StringBuilderCache.release(sb));
            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
            C1108550eqQ.LIZ(new VideoCompileTask$handleResult$1(taskCallback), 0.4f, 1.0f);
            taskCallback.onResult(i, c1879630yu62);
            InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
            if (interfaceC1880350yvG == null) {
                return;
            }
            interfaceC1880350yvG.LIZIZ(pipelineContext, "VideoCompileTask");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final X.C1880290yvA r17, final X.C1880220yv3 r18, final com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback<X.C1879630yu6> r19, com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper r20, final X.C1879630yu6 r21, final int r22) throws java.lang.InterruptedException {
        /*
            r16 = this;
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r2 = 1
            r0.<init>(r2)
            r7 = r16
            r7.LIZLLL = r0
            long r5 = java.lang.System.currentTimeMillis()
            r14 = r21
            X.0yu5 r9 = r14.LJI()
            int r1 = X.C0RYX.LIZ()
            X.0Ted r0 = r9.LIZIZ
            int r3 = r0.LJII
            r4 = 0
            if (r1 <= 0) goto L9b
            if (r3 <= r1) goto Lab
        L21:
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = X.C1FEZ.LIZ()
            java.io.File r0 = r0.sv()
            java.lang.String r11 = r0.getPath()
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r0 = X.C678290QcK.LIZ(r9)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            X.1ANJ r8 = X.C1ANK.LIZ(r1, r11, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start path:"
            r1.append(r0)
            java.lang.String r0 = r9.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "VideoCompileTask"
            X.C1879660yu9.LIZ(r3, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "needCompile path:"
            r1.append(r0)
            java.lang.String r0 = r9.LIZ
            r1.append(r0)
            java.lang.String r0 = ", meta:"
            r1.append(r0)
            X.0Ted r0 = r9.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", output:"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1879660yu9.LIZ(r3, r0)
            java.lang.String[] r1 = new java.lang.String[r2]
            java.lang.String r0 = r9.LIZ
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1[r4] = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r1)
            com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask$compile$1 r4 = new com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask$compile$1
            r15 = r22
            r13 = r19
            r10 = r18
            r12 = r17
            r4.<init>()
            r1 = r20
            r1.LIZIZ(r0, r8, r4)
            goto Lae
        L9b:
            r1 = 51
            r0 = 75
            if (r1 > r3) goto Lab
            if (r3 >= r0) goto La7
            int r1 = r3 / 2
            goto L21
        La7:
            int r1 = r3 / 3
            goto L21
        Lab:
            r1 = r3
            goto L21
        Lae:
            java.util.concurrent.CountDownLatch r0 = r7.LIZLLL     // Catch: java.lang.InterruptedException -> Lb6
            if (r0 == 0) goto Lc7
            r0.await()     // Catch: java.lang.InterruptedException -> Lb6
            goto Lc7
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.al.imp2.tas.vi.vid190"
            java.lang.String r2 = "com4"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0GKw r0 = X.C418110GKw.LIZIZ
            X.C1G59.LJIIIZ(r0, r4)
        Lc7:
            r0 = 0
            r7.LIZLLL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask.LJ(X.0yvA, X.0yv3, com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback, com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper, X.0yu6, int):void");
    }
}
