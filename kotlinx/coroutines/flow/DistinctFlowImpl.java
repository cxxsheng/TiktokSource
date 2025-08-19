package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* loaded from: classes6.dex */
public final class DistinctFlowImpl<T> implements Flow<T> {
    public final Function2<Object, Object, Boolean> areEquivalent;
    public final Function1<T, Object> keySelector;
    public final Flow<T> upstream;

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (T) NullSurrogateKt.NULL;
        Object objCollect = this.upstream.collect(new AnonymousClass2(this, objectRef, flowCollector), continuation);
        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCollect;
        }
        return Unit.INSTANCE;
    }

    /* renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<T> $collector;
        public final /* synthetic */ Ref.ObjectRef<Object> $previousKey;
        public final /* synthetic */ DistinctFlowImpl<T> this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(DistinctFlowImpl<T> distinctFlowImpl, Ref.ObjectRef<Object> objectRef, FlowCollector<? super T> flowCollector) {
            this.this$0 = distinctFlowImpl;
            this.$previousKey = objectRef;
            this.$collector = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                if (r0 == 0) goto L5a
                r4 = r8
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r4 = (kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L5a
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r5 = 1
                if (r0 == 0) goto L25
                if (r0 != r5) goto L60
                kotlin.ResultKt.throwOnFailure(r1)
            L22:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L25:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.DistinctFlowImpl<T> r0 = r6.this$0
                kotlin.jvm.functions.Function1<T, java.lang.Object> r0 = r0.keySelector
                java.lang.Object r2 = r0.invoke(r7)
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r0 = r6.$previousKey
                T r1 = r0.element
                kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
                if (r1 == r0) goto L4b
                kotlinx.coroutines.flow.DistinctFlowImpl<T> r0 = r6.this$0
                kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Boolean> r0 = r0.areEquivalent
                java.lang.Object r0 = r0.invoke(r1, r2)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L4b
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L4b:
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r0 = r6.$previousKey
                r0.element = r2
                kotlinx.coroutines.flow.FlowCollector<T> r0 = r6.$collector
                r4.label = r5
                java.lang.Object r0 = r0.emit(r7, r4)
                if (r0 != r3) goto L22
                return r3
            L5a:
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r4 = new kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                r4.<init>(r6, r8)
                goto L12
            L60:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.DistinctFlowImpl.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(Flow<? extends T> flow, Function1<? super T, ? extends Object> function1, Function2<Object, Object, Boolean> function2) {
        this.upstream = flow;
        this.keySelector = function1;
        this.areEquivalent = function2;
    }
}
