package com.ss.ugc.android.editor.track.frame;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.VideoFrameCache$executeLoadFromFile$1", f = "VideoFrameCache.kt", i = {0}, l = {246}, m = "invokeSuspend", n = {"task"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class VideoFrameCache$executeLoadFromFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ VideoFrameCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameCache$executeLoadFromFile$1(VideoFrameCache videoFrameCache, Continuation<? super VideoFrameCache$executeLoadFromFile$1> continuation) {
        super(2, continuation);
        this.this$0 = videoFrameCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoFrameCache$executeLoadFromFile$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:28:0x00b9
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:25:0x00ad, B:27:0x00b1), top: B:40:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00af -> B:12:0x0049). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b1 -> B:12:0x0049). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r3 = 1
            if (r0 == 0) goto L1c
            if (r0 != r3) goto L14
            java.lang.Object r2 = r9.L$0
            X.0LVT r2 = (X.C0LVT) r2
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L20
            goto Lad
        L14:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L49
        L20:
            r0 = move-exception
        L21:
            java.lang.String r7 = "c.s.u.a.ed.tr.fra2.VideoFrameCache$executeLoadFromFile$1"
            java.lang.String r6 = "invokeSuspend"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r6, r5, r1)
            java.lang.String r6 = "VideoFrameCache"
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "decode file cache failed: "
            r5.append(r1)
            r5.append(r2)
            java.lang.String r1 = ".path "
            r5.append(r1)
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            X.C721270SAw.LIZLLL(r6, r0)
        L49:
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r5 = r9.this$0
            java.util.LinkedList<X.0LVT> r1 = r5.f
            monitor-enter(r1)
            java.util.LinkedList<X.0LVT> r0 = r5.f     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r2 = r0.poll()     // Catch: java.lang.Throwable -> Lc0
            r0 = r2
            X.0LVT r0 = (X.C0LVT) r0     // Catch: java.lang.Throwable -> Lc0
            if (r0 != 0) goto L5f
            int r0 = r5.g     // Catch: java.lang.Throwable -> Lc0
            int r0 = r0 + (-1)
            r5.g = r0     // Catch: java.lang.Throwable -> Lc0
        L5f:
            X.0LVT r2 = (X.C0LVT) r2     // Catch: java.lang.Throwable -> Lc0
            monitor-exit(r1)
            if (r2 != 0) goto L67
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L67:
            android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lbc
            X.0SUv r8 = X.C726460SUv.LIZ     // Catch: java.lang.Throwable -> Lbc
            android.content.Context r7 = X.C0SYK.LIZ()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r6 = r2.LIZIZ     // Catch: java.lang.Throwable -> Lbc
            X.0LW1 r5 = new X.0LW1     // Catch: java.lang.Throwable -> Lbc
            r5.<init>()     // Catch: java.lang.Throwable -> Lbc
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = r9.this$0     // Catch: java.lang.Throwable -> Lbc
            android.util.Size r0 = r0.a     // Catch: java.lang.Throwable -> Lbc
            int r0 = r0.getWidth()     // Catch: java.lang.Throwable -> Lbc
            r5.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lbc
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r0 = r9.this$0     // Catch: java.lang.Throwable -> Lbc
            android.util.Size r0 = r0.a     // Catch: java.lang.Throwable -> Lbc
            int r0 = r0.getHeight()     // Catch: java.lang.Throwable -> Lbc
            r5.LIZ(r0)     // Catch: java.lang.Throwable -> Lbc
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> Lbc
            r5.LIZJ = r1     // Catch: java.lang.Throwable -> Lbc
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "scaleType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> Lbc
            X.0LW2 r0 = new X.0LW2     // Catch: java.lang.Throwable -> Lbc
            r0.<init>(r5)     // Catch: java.lang.Throwable -> Lbc
            r9.L$0 = r2     // Catch: java.lang.Throwable -> Lbc
            r9.label = r3     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r10 = r8.LIZJ(r7, r6, r0, r9)     // Catch: java.lang.Throwable -> Lbc
            if (r10 != r4) goto Lad
            goto Lbf
        Lad:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10     // Catch: java.lang.Throwable -> Lb9
            if (r10 == 0) goto L49
            com.ss.ugc.android.editor.track.frame.VideoFrameCache r1 = r9.this$0     // Catch: java.lang.Throwable -> Lb9
            X.0LVa r0 = r2.LIZ     // Catch: java.lang.Throwable -> Lb9
            r1.LIZ(r0, r10)     // Catch: java.lang.Throwable -> Lb9
            goto L49
        Lb9:
            r0 = move-exception
            goto L21
        Lbc:
            r0 = move-exception
            goto L21
        Lbf:
            return r4
        Lc0:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.frame.VideoFrameCache$executeLoadFromFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
