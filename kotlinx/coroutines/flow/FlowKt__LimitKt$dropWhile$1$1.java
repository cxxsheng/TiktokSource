package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class FlowKt__LimitKt$dropWhile$1$1<T> implements FlowCollector {
    public final /* synthetic */ Ref.BooleanRef $matched;
    public final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> $predicate;
    public final /* synthetic */ FlowCollector<T> $this_unsafeFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$dropWhile$1$1(Ref.BooleanRef booleanRef, FlowCollector<? super T> flowCollector, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        this.$matched = booleanRef;
        this.$this_unsafeFlow = flowCollector;
        this.$predicate = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            if (r0 == 0) goto L75
            r4 = r9
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r4 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L75
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r5 = 3
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L35
            if (r0 == r2) goto L83
            if (r0 == r1) goto L2b
            if (r0 != r5) goto L7b
            kotlin.ResultKt.throwOnFailure(r6)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            java.lang.Object r8 = r4.L$1
            java.lang.Object r1 = r4.L$0
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1 r1 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L59
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.Ref$BooleanRef r0 = r7.$matched
            boolean r0 = r0.element
            if (r0 == 0) goto L49
            kotlinx.coroutines.flow.FlowCollector<T> r0 = r7.$this_unsafeFlow
            r4.label = r2
            java.lang.Object r0 = r0.emit(r8, r4)
            if (r0 != r3) goto L86
            return r3
        L49:
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r0 = r7.$predicate
            r4.L$0 = r7
            r4.L$1 = r8
            r4.label = r1
            java.lang.Object r6 = r0.invoke(r8, r4)
            if (r6 != r3) goto L58
            return r3
        L58:
            r1 = r7
        L59:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r0 = r6.booleanValue()
            if (r0 != 0) goto L89
            kotlin.jvm.internal.Ref$BooleanRef r0 = r1.$matched
            r0.element = r2
            kotlinx.coroutines.flow.FlowCollector<T> r1 = r1.$this_unsafeFlow
            r0 = 0
            r4.L$0 = r0
            r4.L$1 = r0
            r4.label = r5
            java.lang.Object r0 = r1.emit(r8, r4)
            if (r0 != r3) goto L28
            return r3
        L75:
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r4 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            r4.<init>(r7, r9)
            goto L12
        L7b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L83:
            kotlin.ResultKt.throwOnFailure(r6)
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L89:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
