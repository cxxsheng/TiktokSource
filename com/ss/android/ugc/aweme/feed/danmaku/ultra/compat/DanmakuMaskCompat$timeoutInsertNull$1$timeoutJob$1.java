package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1", f = "DanmakuMaskCompat.kt", i = {0, 1}, l = {90, 94}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes45.dex */
public final class DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ProducerScope<Object> $$this$channelFlow;
    public final /* synthetic */ Ref.LongRef $lastEmissionTime;
    public final /* synthetic */ long $timeoutMillis;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1(long j, Ref.LongRef longRef, ProducerScope<Object> producerScope, Continuation<? super DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1> continuation) {
        super(2, continuation);
        this.$timeoutMillis = j;
        this.$lastEmissionTime = longRef;
        this.$$this$channelFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1 danmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1 = new DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1(this.$timeoutMillis, this.$lastEmissionTime, this.$$this$channelFlow, continuation);
        danmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1.L$0 = obj;
        return danmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003e -> B:7:0x0015). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004b -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r7 = 1
            r6 = 2
            if (r0 == 0) goto L4e
            if (r0 == r7) goto L2a
            if (r0 != r6) goto L59
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L15:
            boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r3)
            if (r0 == 0) goto L56
            long r4 = r9.$timeoutMillis
            long r0 = (long) r6
            long r4 = r4 / r0
            r9.L$0 = r3
            r9.label = r7
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r4, r9)
            if (r0 != r8) goto L31
            return r8
        L2a:
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L31:
            long r4 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.Ref$LongRef r0 = r9.$lastEmissionTime
            long r0 = r0.element
            long r4 = r4 - r0
            long r1 = r9.$timeoutMillis
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L15
            kotlinx.coroutines.channels.ProducerScope<java.lang.Object> r1 = r9.$$this$channelFlow
            r9.L$0 = r3
            r9.label = r6
            r0 = 0
            java.lang.Object r0 = r1.send(r0, r9)
            if (r0 != r8) goto L15
            return r8
        L4e:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            goto L15
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$timeoutInsertNull$1$timeoutJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
