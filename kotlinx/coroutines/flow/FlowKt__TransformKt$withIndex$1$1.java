package kotlinx.coroutines.flow;

import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class FlowKt__TransformKt$withIndex$1$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.IntRef $index;
    public final /* synthetic */ FlowCollector<IndexedValue<? extends T>> $this_unsafeFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__TransformKt$withIndex$1$1(FlowCollector<? super IndexedValue<? extends T>> flowCollector, Ref.IntRef intRef) {
        this.$this_unsafeFlow = flowCollector;
        this.$index = intRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1$emit$1
            if (r0 == 0) goto L42
            r7 = r10
            kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1$emit$1 r7 = (kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1$emit$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L42
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L25
            if (r0 != r5) goto L48
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L25:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.flow.FlowCollector<kotlin.collections.IndexedValue<? extends T>> r4 = r8.$this_unsafeFlow
            kotlin.collections.IndexedValue r3 = new kotlin.collections.IndexedValue
            kotlin.jvm.internal.Ref$IntRef r2 = r8.$index
            int r1 = r2.element
            int r0 = r1 + 1
            r2.element = r0
            if (r1 < 0) goto L50
            r3.<init>(r1, r9)
            r7.label = r5
            java.lang.Object r0 = r4.emit(r3, r7)
            if (r0 != r6) goto L22
            return r6
        L42:
            kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1$emit$1 r7 = new kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1$emit$1
            r7.<init>(r8, r10)
            goto L12
        L48:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L50:
            java.lang.ArithmeticException r1 = new java.lang.ArithmeticException
            java.lang.String r0 = "Index overflow has happened"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
