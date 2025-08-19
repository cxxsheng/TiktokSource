package com.ss.android.ugc.aweme.discover.series;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder$onPlaying$1", f = "SeriesFilingsHolder.kt", i = {}, l = {135, 139}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes15.dex */
public final class SeriesFilingsHolder$onPlaying$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SeriesFilingsHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesFilingsHolder$onPlaying$1(SeriesFilingsHolder seriesFilingsHolder, Continuation<? super SeriesFilingsHolder$onPlaying$1> continuation) {
        super(2, continuation);
        this.this$0 = seriesFilingsHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesFilingsHolder$onPlaying$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0097 A[Catch: CancellationException -> 0x00aa, TryCatch #0 {CancellationException -> 0x00aa, blocks: (B:44:0x008a, B:45:0x008d, B:47:0x0097, B:49:0x009b, B:50:0x00a0, B:51:0x00a5, B:20:0x0048, B:21:0x004b, B:23:0x0053, B:27:0x005a, B:31:0x0063, B:33:0x0067, B:34:0x006a, B:36:0x006e, B:37:0x0071, B:38:0x0076, B:40:0x007c, B:41:0x007f, B:10:0x0021, B:12:0x002f, B:13:0x0032, B:15:0x003b), top: B:56:0x000f }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r10 = 1000(0x3e8, float:1.401E-42)
            r11 = 0
            java.lang.String r7 = "SeriesFilingsHolder"
            r6 = 2
            r2 = 0
            r9 = 1
            if (r0 == 0) goto L1e
            if (r0 == r9) goto L48
            if (r0 != r6) goto L16
            goto L8a
        L16:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1e:
            kotlin.ResultKt.throwOnFailure(r14)
            com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder r4 = r13.this$0     // Catch: java.util.concurrent.CancellationException -> Laa
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.util.concurrent.CancellationException -> Laa
            r4.LJI = r0     // Catch: java.util.concurrent.CancellationException -> Laa
            com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder r12 = r13.this$0     // Catch: java.util.concurrent.CancellationException -> Laa
            com.ss.ugc.aweme.SeriesIcpStruct r0 = r12.LIZJ     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto L44
            int r0 = r0.startTimeSec     // Catch: java.util.concurrent.CancellationException -> Laa
            long r4 = (long) r0     // Catch: java.util.concurrent.CancellationException -> Laa
        L32:
            long r0 = (long) r10     // Catch: java.util.concurrent.CancellationException -> Laa
            long r4 = r4 * r0
            long r0 = r12.LJFF     // Catch: java.util.concurrent.CancellationException -> Laa
            long r4 = r4 - r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L4b
            r13.label = r9     // Catch: java.util.concurrent.CancellationException -> Laa
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r4, r13)     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 != r8) goto L4b
            goto L47
        L44:
            r4 = 0
            goto L32
        L47:
            return r8
        L48:
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.util.concurrent.CancellationException -> Laa
        L4b:
            com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder r5 = r13.this$0     // Catch: java.util.concurrent.CancellationException -> Laa
            r5.LIZLLL = r9     // Catch: java.util.concurrent.CancellationException -> Laa
            com.ss.ugc.aweme.SeriesIcpStruct r0 = r5.LIZJ     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto L56
            java.lang.String r4 = r0.icpNumberSplit     // Catch: java.util.concurrent.CancellationException -> Laa
            goto L57
        L56:
            r4 = r11
        L57:
            r1 = 0
            if (r4 == 0) goto L61
            int r0 = r4.length()     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto L61
            r9 = 0
        L61:
            if (r9 != 0) goto L76
            android.widget.TextView r0 = r5.LIZIZ     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto L6a
            r0.setVisibility(r1)     // Catch: java.util.concurrent.CancellationException -> Laa
        L6a:
            android.widget.TextView r0 = r5.LIZIZ     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto L71
            r0.setText(r4)     // Catch: java.util.concurrent.CancellationException -> Laa
        L71:
            java.lang.String r0 = "showSeriesICP"
            X.C1181130gjU.LIZJ(r7, r0)     // Catch: java.util.concurrent.CancellationException -> Laa
        L76:
            com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder r0 = r13.this$0     // Catch: java.util.concurrent.CancellationException -> Laa
            com.ss.ugc.aweme.SeriesIcpStruct r0 = r0.LIZJ     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto L7f
            int r0 = r0.disappearTimeSec     // Catch: java.util.concurrent.CancellationException -> Laa
            long r2 = (long) r0     // Catch: java.util.concurrent.CancellationException -> Laa
        L7f:
            long r0 = (long) r10     // Catch: java.util.concurrent.CancellationException -> Laa
            long r2 = r2 * r0
            r13.label = r6     // Catch: java.util.concurrent.CancellationException -> Laa
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r13)     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 != r8) goto L8d
            return r8
        L8a:
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.util.concurrent.CancellationException -> Laa
        L8d:
            com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder r1 = r13.this$0     // Catch: java.util.concurrent.CancellationException -> Laa
            android.widget.TextView r0 = r1.LIZIZ     // Catch: java.util.concurrent.CancellationException -> Laa
            boolean r0 = com.bytedance.common.utility.UIUtils.isViewVisible(r0)     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r0 == 0) goto La5
            android.widget.TextView r1 = r1.LIZIZ     // Catch: java.util.concurrent.CancellationException -> Laa
            if (r1 == 0) goto La0
            r0 = 8
            r1.setVisibility(r0)     // Catch: java.util.concurrent.CancellationException -> Laa
        La0:
            java.lang.String r0 = "hideSeriesICP"
            X.C1181130gjU.LIZJ(r7, r0)     // Catch: java.util.concurrent.CancellationException -> Laa
        La5:
            com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder r0 = r13.this$0     // Catch: java.util.concurrent.CancellationException -> Laa
            r0.LIZ = r11     // Catch: java.util.concurrent.CancellationException -> Laa
            goto Lbb
        Laa:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ser32.SeriesFilingsHolder$onPlaying$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/util/concurrent/CancellationException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "job canceled"
            X.C1181130gjU.LIZJ(r7, r0)
        Lbb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder$onPlaying$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
