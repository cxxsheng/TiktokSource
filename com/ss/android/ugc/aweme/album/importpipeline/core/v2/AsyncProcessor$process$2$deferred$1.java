package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.C1880220yv3;
import X.C1880290yvA;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2$deferred$1", f = "AsyncProcessor.kt", i = {0}, l = {30, MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {"waitItem"}, s = {"L$2"})
/* loaded from: classes54.dex */
public final class AsyncProcessor$process$2$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public final /* synthetic */ List<Pair<TarotProcessorScene, Deferred<Object>>> $deferredList;
    public final /* synthetic */ T $output;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ C1880290yvA $taskContext;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ AsyncProcessor<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncProcessor$process$2$deferred$1(AsyncProcessor<T> asyncProcessor, List<Pair<TarotProcessorScene, Deferred<Object>>> list, C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, T t2, Continuation<? super AsyncProcessor$process$2$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = asyncProcessor;
        this.$deferredList = list;
        this.$taskContext = c1880290yvA;
        this.$pipelineContext = c1880220yv3;
        this.$output = t2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncProcessor$process$2$deferred$1(this.this$0, this.$deferredList, this.$taskContext, this.$pipelineContext, this.$output, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0032 -> B:14:0x004c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r6 = 2
            r8 = 1
            if (r0 == 0) goto L1d
            if (r0 == r8) goto L3b
            if (r0 != r6) goto L15
            java.lang.Object r3 = r9.L$1
            java.lang.Object r4 = r9.L$0
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor r4 = (com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor) r4
            goto L8f
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1d:
            kotlin.ResultKt.throwOnFailure(r10)
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor<T> r0 = r9.this$0
            java.util.List r0 = r0.LJI()
            java.util.List<kotlin.Pair<com.ss.android.ugc.aweme.album.TarotProcessorScene, kotlinx.coroutines.Deferred<java.lang.Object>>> r7 = r9.$deferredList
            java.util.Iterator r2 = r0.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r4 = r2.next()
            java.util.Iterator r3 = r7.iterator()
            goto L4c
        L3b:
            java.lang.Object r3 = r9.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r9.L$2
            java.lang.Object r2 = r9.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r7 = r9.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r10)
        L4c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r1 = r3.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r0 = r1.getFirst()
            if (r0 != r4) goto L4c
            java.lang.Object r0 = r1.getSecond()
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r9.L$0 = r7
            r9.L$1 = r2
            r9.L$2 = r4
            r9.L$3 = r3
            r9.label = r8
            java.lang.Object r0 = r0.join(r9)
            if (r0 != r5) goto L4c
            return r5
        L75:
            com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor<T> r4 = r9.this$0
            X.0yvA r2 = r9.$taskContext
            X.0yv3 r1 = r9.$pipelineContext
            T r3 = r9.$output
            r9.L$0 = r4     // Catch: java.lang.Throwable -> Lbd
            r9.L$1 = r3     // Catch: java.lang.Throwable -> Lbd
            r0 = 0
            r9.L$2 = r0     // Catch: java.lang.Throwable -> Lbd
            r9.L$3 = r0     // Catch: java.lang.Throwable -> Lbd
            r9.label = r6     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r0 = r4.LIZLLL(r2, r1, r3, r9)     // Catch: java.lang.Throwable -> Lbd
            if (r0 != r5) goto L92
            return r5
        L8f:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> Lbd
        L92:
            X.0UAS r2 = X.C0UAS.LIZIZ     // Catch: java.lang.Throwable -> Lbd
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "tarot processor async task "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            com.ss.android.ugc.aweme.album.TarotProcessorScene r0 = r4.LIZ()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r0.getScene()     // Catch: java.lang.Throwable -> Lbd
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = ", output"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbd
            r1.append(r3)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbd
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r2, r0)     // Catch: java.lang.Throwable -> Lbd
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbd
            goto Ld0
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.al.imp2.co.v2.AsyncProcessor$process$2$deferred$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Ld0:
            kotlin.Result.m1869exceptionOrNullimpl(r0)
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor$process$2$deferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
