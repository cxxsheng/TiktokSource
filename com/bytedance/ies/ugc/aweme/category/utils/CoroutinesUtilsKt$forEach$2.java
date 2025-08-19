package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ReceiveChannel;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$forEach$2", f = "CoroutinesUtils.kt", i = {0, 0, 1, 1}, l = {173, 174}, m = "invokeSuspend", n = {"scope", "iterator", "scope", "iterator"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes45.dex */
public final class CoroutinesUtilsKt$forEach$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Object, Continuation<? super Boolean>, Object> $block;
    public final /* synthetic */ ReceiveChannel<Object> $channel;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesUtilsKt$forEach$2(ReceiveChannel<Object> receiveChannel, Function2<Object, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super CoroutinesUtilsKt$forEach$2> continuation) {
        super(2, continuation);
        this.$channel = receiveChannel;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesUtilsKt$forEach$2 coroutinesUtilsKt$forEach$2 = new CoroutinesUtilsKt$forEach$2(this.$channel, this.$block, continuation);
        coroutinesUtilsKt$forEach$2.L$0 = obj;
        return coroutinesUtilsKt$forEach$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0065 -> B:7:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L28
            if (r0 == r4) goto L42
            if (r0 != r5) goto L68
            java.lang.Object r3 = r7.L$1
            kotlinx.coroutines.channels.ChannelIterator r3 = (kotlinx.coroutines.channels.ChannelIterator) r3
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L19:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 == 0) goto L35
            r0 = 0
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(r2, r0, r4, r0)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlinx.coroutines.channels.ReceiveChannel<java.lang.Object> r0 = r7.$channel
            kotlinx.coroutines.channels.ChannelIterator r3 = r0.iterator()
        L35:
            r7.L$0 = r2
            r7.L$1 = r3
            r7.label = r4
            java.lang.Object r8 = r3.hasNext(r7)
            if (r8 != r6) goto L4d
            return r6
        L42:
            java.lang.Object r3 = r7.L$1
            kotlinx.coroutines.channels.ChannelIterator r3 = (kotlinx.coroutines.channels.ChannelIterator) r3
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L4d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 == 0) goto L25
            kotlin.jvm.functions.Function2<java.lang.Object, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r1 = r7.$block
            java.lang.Object r0 = r3.next()
            r7.L$0 = r2
            r7.L$1 = r3
            r7.label = r5
            java.lang.Object r8 = r1.invoke(r0, r7)
            if (r8 != r6) goto L19
            return r6
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt$forEach$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
