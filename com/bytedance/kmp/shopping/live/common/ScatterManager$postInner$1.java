package com.bytedance.kmp.shopping.live.common;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.common.ScatterManager$postInner$1", f = "ScatterManager.kt", i = {0, 1, 1}, l = {188, 198}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "taskInfo", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class ScatterManager$postInner$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    public final /* synthetic */ long $delayMillis;
    public final /* synthetic */ boolean $overlap;
    public final /* synthetic */ String $scene;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ ScatterManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScatterManager$postInner$1(ScatterManager scatterManager, String str, boolean z, long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super ScatterManager$postInner$1> continuation) {
        super(2, continuation);
        this.this$0 = scatterManager;
        this.$scene = str;
        this.$overlap = z;
        this.$delayMillis = j;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScatterManager$postInner$1(this.this$0, this.$scene, this.$overlap, this.$delayMillis, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:23:0x00bd, B:25:0x00c6), top: B:31:0x00bd }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.common.ScatterManager$postInner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
