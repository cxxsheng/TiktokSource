package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C0LWF;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ActorScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$actor$1", f = "SerialTaskDispatcher.kt", i = {0, 1, 1, 2}, l = {56, GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL, 60}, m = "invokeSuspend", n = {"$this$actor", "$this$actor", "msg", "$this$actor"}, s = {"L$0", "L$0", "L$1", "L$0"})
/* loaded from: classes6.dex */
public final class SerialTaskDispatcherOld$actor$1 extends SuspendLambda implements Function2<ActorScope<C0LWF>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ SerialTaskDispatcherOld this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerialTaskDispatcherOld$actor$1(SerialTaskDispatcherOld serialTaskDispatcherOld, Continuation continuation) {
        super(2, continuation);
        this.this$0 = serialTaskDispatcherOld;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        SerialTaskDispatcherOld$actor$1 serialTaskDispatcherOld$actor$1 = new SerialTaskDispatcherOld$actor$1(this.this$0, completion);
        serialTaskDispatcherOld$actor$1.L$0 = obj;
        return serialTaskDispatcherOld$actor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ActorScope<C0LWF> actorScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(actorScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004a -> B:8:0x001c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0088 -> B:8:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r6 = 3
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L8b
            if (r0 == r4) goto L29
            if (r0 == r5) goto L65
            if (r0 != r6) goto L9b
            java.lang.Object r8 = r9.L$1
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.channels.ActorScope r3 = (kotlinx.coroutines.channels.ActorScope) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L1c:
            r9.L$0 = r3
            r9.L$1 = r8
            r9.label = r4
            java.lang.Object r10 = r8.hasNext(r9)
            if (r10 != r7) goto L34
            return r7
        L29:
            java.lang.Object r8 = r9.L$1
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.channels.ActorScope r3 = (kotlinx.coroutines.channels.ActorScope) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L34:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r0 = r10.booleanValue()
            if (r0 == 0) goto La3
            java.lang.Object r2 = r8.next()
            X.0LWF r2 = (X.C0LWF) r2
            kotlinx.coroutines.channels.Channel r0 = r3.getChannel()
            boolean r0 = r0.isClosedForSend()
            if (r0 != 0) goto L1c
            com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld r1 = r9.this$0
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            r1.LIZIZ = r0
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r0 = r2.LIZIZ
            r9.L$0 = r3
            r9.L$1 = r2
            r9.L$2 = r8
            r9.label = r5
            java.lang.Object r10 = r0.invoke(r9)
            if (r10 != r7) goto L74
            return r7
        L65:
            java.lang.Object r8 = r9.L$2
            kotlinx.coroutines.channels.ChannelIterator r8 = (kotlinx.coroutines.channels.ChannelIterator) r8
            java.lang.Object r2 = r9.L$1
            X.0LWF r2 = (X.C0LWF) r2
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.channels.ActorScope r3 = (kotlinx.coroutines.channels.ActorScope) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L74:
            kotlinx.coroutines.channels.SendChannel<X.0LWG> r2 = r2.LIZ
            X.0LWG r1 = new X.0LWG
            r1.<init>(r10)
            r9.L$0 = r3
            r9.L$1 = r8
            r0 = 0
            r9.L$2 = r0
            r9.label = r6
            java.lang.Object r0 = r2.send(r1, r9)
            if (r0 != r7) goto L1c
            return r7
        L8b:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r3 = r9.L$0
            kotlinx.coroutines.channels.ActorScope r3 = (kotlinx.coroutines.channels.ActorScope) r3
            kotlinx.coroutines.channels.Channel r0 = r3.getChannel()
            kotlinx.coroutines.channels.ChannelIterator r8 = r0.iterator()
            goto L1c
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.task.SerialTaskDispatcherOld$actor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
