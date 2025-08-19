package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class FlowKt__LimitKt$take$2$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.IntRef $consumed;
    public final /* synthetic */ int $count;
    public final /* synthetic */ Object $ownershipMarker;
    public final /* synthetic */ FlowCollector<T> $this_unsafeFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$take$2$1(Ref.IntRef intRef, int i, FlowCollector<? super T> flowCollector, Object obj) {
        this.$consumed = intRef;
        this.$count = i;
        this.$this_unsafeFlow = flowCollector;
        this.$ownershipMarker = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            if (r0 == 0) goto L4f
            r6 = r9
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r6 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L28
            if (r0 == r3) goto L5d
            if (r0 != r4) goto L55
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$IntRef r2 = r7.$consumed
            int r0 = r2.element
            int r1 = r0 + 1
            r2.element = r1
            int r0 = r7.$count
            if (r1 >= r0) goto L42
            kotlinx.coroutines.flow.FlowCollector<T> r0 = r7.$this_unsafeFlow
            r6.label = r3
            java.lang.Object r0 = r0.emit(r8, r6)
            if (r0 != r5) goto L60
            return r5
        L42:
            kotlinx.coroutines.flow.FlowCollector<T> r1 = r7.$this_unsafeFlow
            java.lang.Object r0 = r7.$ownershipMarker
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt__LimitKt.emitAbort$FlowKt__LimitKt(r1, r8, r0, r6)
            if (r0 != r5) goto L25
            return r5
        L4f:
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r6 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            r6.<init>(r7, r9)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L5d:
            kotlin.ResultKt.throwOnFailure(r1)
        L60:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
