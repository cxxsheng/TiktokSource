package com.bytedance.android.scope;

import X.C21233917wU;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.android.scope.ScopeManager$ScopeNode$walkInside$1", f = "ScopeManager.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$sequence", "cur"}, s = {"L$0", "L$1"})
/* loaded from: classes43.dex */
public final class ScopeManager$ScopeNode$walkInside$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super C21233917wU>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayDeque<C21233917wU> $queue;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScopeManager$ScopeNode$walkInside$1(ArrayDeque<C21233917wU> arrayDeque, Continuation<? super ScopeManager$ScopeNode$walkInside$1> continuation) {
        super(2, continuation);
        this.$queue = arrayDeque;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScopeManager$ScopeNode$walkInside$1 scopeManager$ScopeNode$walkInside$1 = new ScopeManager$ScopeNode$walkInside$1(this.$queue, continuation);
        scopeManager$ScopeNode$walkInside$1.L$0 = obj;
        return scopeManager$ScopeNode$walkInside$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super C21233917wU> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:7:0x0021, B:9:0x0025, B:10:0x002b, B:12:0x0031, B:14:0x003b), top: B:29:0x0021 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0069 -> B:6:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r5 = 1
            if (r0 == 0) goto L3f
            if (r0 != r5) goto L71
            java.lang.Object r2 = r8.L$1
            X.17wU r2 = (X.C21233917wU) r2
            java.lang.Object r1 = r8.L$0
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L16:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r2.LIZIZ
            java.util.ArrayDeque<X.17wU> r7 = r8.$queue
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r4 = r0.readLock()
            r4.lock()
            boolean r0 = r2.LIZ     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L47
            java.util.LinkedHashSet<X.17wW> r0 = r2.LJI     // Catch: java.lang.Throwable -> L6c
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L6c
        L2b:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L47
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L6c
            X.17wW r2 = (X.AbstractC21234117wW) r2     // Catch: java.lang.Throwable -> L6c
            boolean r0 = r2 instanceof X.C21233917wU     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L2b
            r7.add(r2)     // Catch: java.lang.Throwable -> L6c
            goto L2b
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r1 = r8.L$0
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            goto L4a
        L47:
            r4.unlock()
        L4a:
            java.util.ArrayDeque<X.17wU> r0 = r8.$queue
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L79
            java.util.ArrayDeque<X.17wU> r0 = r8.$queue
            java.lang.Object r2 = r0.remove()
            X.17wU r2 = (X.C21233917wU) r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r8.L$0 = r1
            r8.L$1 = r2
            r8.label = r5
            java.lang.Object r0 = r1.yield(r2, r8)
            if (r0 != r6) goto L16
            return r6
        L6c:
            r0 = move-exception
            r4.unlock()
            throw r0
        L71:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L79:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.scope.ScopeManager$ScopeNode$walkInside$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
