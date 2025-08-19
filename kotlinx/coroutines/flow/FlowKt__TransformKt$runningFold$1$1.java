package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class FlowKt__TransformKt$runningFold$1$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.ObjectRef<R> $accumulator;
    public final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> $operation;
    public final /* synthetic */ FlowCollector<R> $this_unsafeFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__TransformKt$runningFold$1$1(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, FlowCollector<? super R> flowCollector) {
        this.$accumulator = objectRef;
        this.$operation = function3;
        this.$this_unsafeFlow = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1
            if (r0 == 0) goto L61
            r6 = r9
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1 r6 = (kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L61
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L34
            if (r0 == r3) goto L28
            if (r0 != r4) goto L67
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r2 = r6.L$1
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L4b
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$ObjectRef<R> r2 = r7.$accumulator
            kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r7.$operation
            T r0 = r2.element
            r6.L$0 = r7
            r6.L$1 = r2
            r6.label = r3
            java.lang.Object r1 = r1.invoke(r0, r8, r6)
            if (r1 != r5) goto L4a
            return r5
        L4a:
            r0 = r7
        L4b:
            r2.element = r1
            kotlinx.coroutines.flow.FlowCollector<R> r2 = r0.$this_unsafeFlow
            kotlin.jvm.internal.Ref$ObjectRef<R> r0 = r0.$accumulator
            T r1 = r0.element
            r0 = 0
            r6.L$0 = r0
            r6.L$1 = r0
            r6.label = r4
            java.lang.Object r0 = r2.emit(r1, r6)
            if (r0 != r5) goto L25
            return r5
        L61:
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1 r6 = new kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1
            r6.<init>(r7, r9)
            goto L12
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
