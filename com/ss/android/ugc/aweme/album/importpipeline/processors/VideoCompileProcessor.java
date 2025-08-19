package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1880290yvA;
import X.InterfaceC1880320yvD;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public final class VideoCompileProcessor extends SyncProcessor<C1879630yu6> {
    public final String LJ;
    public CutOptimizedCompressVideoHelper LJFF;
    public volatile CountDownLatch LJI;

    @Override // X.InterfaceC376410Eia
    public final TarotProcessorScene LIZ() {
        return TarotProcessorScene.VideoCompileProcessorScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCompileProcessor(CoroutineScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = TarotProcessorScene.VideoCompileProcessorScene.getScene();
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    public final Unit LJ(final C1880290yvA c1880290yvA) {
        boolean z;
        InterfaceC1880320yvD interfaceC1880320yvD = new InterfaceC1880320yvD() { // from class: X.0yvW
            @Override // X.InterfaceC1880320yvD
            public final void onCancel() {
                VideoCompileProcessor videoCompileProcessor = this.LIZ;
                CountDownLatch countDownLatch = videoCompileProcessor.LJI;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                videoCompileProcessor.LJI = null;
                CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = videoCompileProcessor.LJFF;
                if (cutOptimizedCompressVideoHelper != null) {
                    cutOptimizedCompressVideoHelper.LIZJ();
                }
                videoCompileProcessor.LJFF = null;
                this.LIZ.LIZIZ().LIZ(c1880290yvA);
            }
        };
        c1880290yvA.getClass();
        synchronized (c1880290yvA) {
            c1880290yvA.LIZIZ.add(interfaceC1880320yvD);
            z = c1880290yvA.LIZJ;
        }
        if (z) {
            interfaceC1880320yvD.onCancel();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final X.C1880290yvA r16, final X.C1880220yv3 r17, com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper r18, final X.C1879630yu6 r19, final X.InterfaceC376400EiZ<X.C1879630yu6> r20) throws java.lang.InterruptedException {
        /*
            r15 = this;
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r2 = 1
            r0.<init>(r2)
            r7 = r15
            r7.LJI = r0
            long r5 = java.lang.System.currentTimeMillis()
            r13 = r19
            X.0yu5 r9 = r13.LJI()
            int r1 = X.C0RYX.LIZ()
            X.0Ted r0 = r9.LIZIZ
            int r3 = r0.LJII
            r4 = 0
            if (r1 <= 0) goto L9a
            if (r3 <= r1) goto Laa
        L20:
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
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VideoCompileTask"
            X.C1879660yu9.LIZ(r0, r1)
            java.lang.String r3 = r7.LJ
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
            com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$compile$1 r4 = new com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$compile$1
            r14 = r20
            r10 = r17
            r12 = r16
            r4.<init>()
            r1 = r18
            r1.LIZIZ(r0, r8, r4)
            goto Lad
        L9a:
            r1 = 51
            r0 = 75
            if (r1 > r3) goto Laa
            if (r3 >= r0) goto La6
            int r1 = r3 / 2
            goto L20
        La6:
            int r1 = r3 / 3
            goto L20
        Laa:
            r1 = r3
            goto L20
        Lad:
            java.util.concurrent.CountDownLatch r0 = r7.LJI     // Catch: java.lang.InterruptedException -> Lb5
            if (r0 == 0) goto Lc6
            r0.await()     // Catch: java.lang.InterruptedException -> Lb5
            goto Lc6
        Lb5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.al.imp2.processors.VideoCompileProcessor"
            java.lang.String r2 = "com4"
            java.lang.String r1 = "java/lang/InterruptedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0GKw r0 = X.C418110GKw.LIZIZ
            X.C1G59.LJIIIZ(r0, r4)
        Lc6:
            r0 = 0
            r7.LJI = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor.LJI(X.0yvA, X.0yv3, com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper, X.0yu6, X.0EiZ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.v2.SyncProcessor
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C1880290yvA r7, X.C1880220yv3 r8, X.C1879630yu6 r9, X.InterfaceC376400EiZ<X.C1879630yu6> r10, kotlin.coroutines.Continuation<? super X.C1879630yu6> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$1
            if (r0 == 0) goto L61
            r3 = r11
            com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$1 r3 = (com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L61
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r1 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r4 = 1
            if (r0 == 0) goto L25
            if (r0 != r4) goto L67
            java.lang.Object r9 = r3.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L24:
            return r9
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r9 != 0) goto L2b
            return r9
        L2b:
            X.0Ted r1 = r9.LIZIZ
            int r0 = r1.LJIILL
            if (r0 == 0) goto L6f
            boolean r0 = r1.LJIIL
            if (r0 != 0) goto L6f
            X.0yu5 r0 = r9.LJI()
            X.0Ted r0 = r0.LIZIZ
            boolean r0 = r0.LJIIL
            if (r0 != 0) goto L6f
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules.LJFF
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.concurrent.Executor r1 = (java.util.concurrent.Executor) r1
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.ExecutorsKt.from(r1)
            com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$2 r5 = new com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$2
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r3.L$0 = r9
            r3.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r3)
            if (r0 != r2) goto L24
            return r2
        L61:
            com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$1 r3 = new com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$1
            r3.<init>(r6, r11)
            goto L12
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L6f:
            java.lang.String r2 = r6.LJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "skip compile with meta info: "
            r1.append(r0)
            X.0Ted r0 = r9.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1879660yu9.LIZ(r2, r0)
            X.0yvG r1 = r8.LJFF
            if (r1 == 0) goto L8f
            java.lang.String r0 = r6.LJ
            r1.LIZIZ(r8, r0)
        L8f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor.LIZLLL(X.0yvA, X.0yv3, X.0yu6, X.0EiZ, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
