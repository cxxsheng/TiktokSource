package com.bytedance.kmp.shopping.live.common;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.common.ScatterManager$postInner$1$job$1", f = "ScatterManager.kt", i = {2}, l = {MotionEventCompat.AXIS_GENERIC_16, 48, 188}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ScatterManager$postInner$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    public final /* synthetic */ long $delayMillis;
    public final /* synthetic */ boolean $overlap;
    public final /* synthetic */ String $scene;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ ScatterManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScatterManager$postInner$1$job$1(long j, Function1<? super Continuation<? super Unit>, ? extends Object> function1, ScatterManager scatterManager, boolean z, String str, Continuation<? super ScatterManager$postInner$1$job$1> continuation) {
        super(2, continuation);
        this.$delayMillis = j;
        this.$action = function1;
        this.this$0 = scatterManager;
        this.$overlap = z;
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScatterManager$postInner$1$job$1(this.$delayMillis, this.$action, this.this$0, this.$overlap, this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:22:0x0061, B:23:0x0067, B:25:0x006d, B:27:0x007c, B:29:0x0080, B:21:0x005c), top: B:38:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:22:0x0061, B:23:0x0067, B:25:0x006d, B:27:0x007c, B:29:0x0080, B:21:0x005c), top: B:38:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088 A[SYNTHETIC] */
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
            r7 = 3
            r3 = 2
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L24
            if (r0 == r2) goto L32
            if (r0 == r3) goto L40
            if (r0 != r7) goto L95
            boolean r1 = r9.Z$0
            java.lang.Object r3 = r9.L$2
            java.lang.Object r6 = r9.L$1
            com.bytedance.kmp.shopping.live.common.ScatterManager r6 = (com.bytedance.kmp.shopping.live.common.ScatterManager) r6
            java.lang.Object r5 = r9.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r10)
        L21:
            if (r1 == 0) goto L61
            goto L5c
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
            long r0 = r9.$delayMillis
            r9.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r8) goto L35
            return r8
        L32:
            kotlin.ResultKt.throwOnFailure(r10)
        L35:
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r9.$action
            r9.label = r3
            java.lang.Object r0 = r0.invoke(r9)
            if (r0 != r8) goto L43
            return r8
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
        L43:
            com.bytedance.kmp.shopping.live.common.ScatterManager r6 = r9.this$0
            kotlinx.coroutines.sync.Mutex r5 = r6.LIZLLL
            boolean r1 = r9.$overlap
            java.lang.String r3 = r9.$scene
            r9.L$0 = r5
            r9.L$1 = r6
            r9.L$2 = r3
            r9.Z$0 = r1
            r9.label = r7
            java.lang.Object r0 = r5.lock(r4, r9)
            if (r0 != r8) goto L21
            return r8
        L5c:
            java.util.HashMap<java.lang.String, X.0FGT> r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L90
            r0.remove(r3)     // Catch: java.lang.Throwable -> L90
        L61:
            java.util.List<X.0FGT> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L90
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L90
        L67:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L88
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L90
            r0 = r1
            X.0FGT r0 = (X.C0FGT) r0     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> L90
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)     // Catch: java.lang.Throwable -> L90
            if (r0 == 0) goto L67
        L7c:
            X.0FGT r1 = (X.C0FGT) r1     // Catch: java.lang.Throwable -> L90
            if (r1 == 0) goto L8a
            java.util.List<X.0FGT> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L90
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L90
            r0.remove(r1)     // Catch: java.lang.Throwable -> L90
            goto L8a
        L88:
            r1 = r4
            goto L7c
        L8a:
            r5.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L90:
            r0 = move-exception
            r5.unlock(r4)
            throw r0
        L95:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.common.ScatterManager$postInner$1$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
