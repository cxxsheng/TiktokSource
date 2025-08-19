package com.ss.android.ugc.aweme.mate.matesimplelist.data;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes54.dex */
public final class MateSimpleListDataVM$special$$inlined$mapNotNull$1 implements Flow<Integer> {
    public final /* synthetic */ Flow a;

    public MateSimpleListDataVM$special$$inlined$mapNotNull$1(Flow flow) {
        this.a = flow;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector<? super Integer> flowCollector, Continuation continuation) {
        Object objCollect = this.a.collect(new AnonymousClass2(flowCollector), continuation);
        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCollect;
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector a;

        @DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1$2", f = "MateSimpleListDataVM.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            public Object L$0;
            public int label;
            public /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector) {
            this.a = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L47
                r4 = r7
                com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1$2$1 r4 = (com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L47
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r2 = 1
                if (r0 == 0) goto L25
                if (r0 != r2) goto L4d
                kotlin.ResultKt.throwOnFailure(r1)
            L22:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L25:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                X.0EcC r6 = (X.C372450EcC) r6
                boolean r0 = r6.LIZ()
                if (r0 == 0) goto L22
                java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r6.LIZIZ
                int r0 = r0.size()
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                if (r0 == 0) goto L22
                r4.label = r2
                java.lang.Object r0 = r1.emit(r0, r4)
                if (r0 != r3) goto L22
                return r3
            L47:
                com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1$2$1 r4 = new com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1$2$1
                r4.<init>(r7)
                goto L12
            L4d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
