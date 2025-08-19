package com.bytedance.ies.ugc.aweme.classroom.vm.base;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1", f = "BaseStateViewModel.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BaseStateViewModelKt$dropFirstWhen$1 extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Object, Continuation<? super Boolean>, Object> $predicate;
    public final /* synthetic */ Flow<Object> $this_dropFirstWhen;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseStateViewModelKt$dropFirstWhen$1(Flow<Object> flow, Function2<Object, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super BaseStateViewModelKt$dropFirstWhen$1> continuation) {
        super(2, continuation);
        this.$this_dropFirstWhen = flow;
        this.$predicate = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseStateViewModelKt$dropFirstWhen$1 baseStateViewModelKt$dropFirstWhen$1 = new BaseStateViewModelKt$dropFirstWhen$1(this.$this_dropFirstWhen, this.$predicate, continuation);
        baseStateViewModelKt$dropFirstWhen$1.L$0 = obj;
        return baseStateViewModelKt$dropFirstWhen$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<Object> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Flow<Object> flow = this.$this_dropFirstWhen;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(booleanRef, flowCollector, this.$predicate);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> a;
        public final /* synthetic */ Ref.BooleanRef b;
        public final /* synthetic */ FlowCollector<T> c;

        public AnonymousClass1(Ref.BooleanRef booleanRef, FlowCollector flowCollector, Function2 function2) {
            this.a = function2;
            this.b = booleanRef;
            this.c = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1$emit$1
                if (r0 == 0) goto L6e
                r6 = r9
                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1$emit$1 r6 = (com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1$emit$1) r6
                int r2 = r6.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L6e
                int r2 = r2 - r1
                r6.label = r2
            L12:
                java.lang.Object r1 = r6.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r4 = 2
                r3 = 1
                if (r0 == 0) goto L3a
                if (r0 == r3) goto L30
                if (r0 != r4) goto L74
                java.lang.Object r2 = r6.L$0
                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1 r2 = (com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r1)
            L29:
                kotlin.jvm.internal.Ref$BooleanRef r0 = r2.b
                r0.element = r3
            L2d:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L30:
                java.lang.Object r8 = r6.L$1
                java.lang.Object r2 = r6.L$0
                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1 r2 = (com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r1)
                goto L4d
            L3a:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r0 = r7.a
                r6.L$0 = r7
                r6.L$1 = r8
                r6.label = r3
                java.lang.Object r1 = r0.invoke(r8, r6)
                if (r1 != r5) goto L4c
                return r5
            L4c:
                r2 = r7
            L4d:
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r0 = r1.booleanValue()
                if (r0 == 0) goto L5e
                kotlin.jvm.internal.Ref$BooleanRef r1 = r2.b
                boolean r0 = r1.element
                if (r0 != 0) goto L5e
                r1.element = r3
                goto L2d
            L5e:
                kotlinx.coroutines.flow.FlowCollector<T> r1 = r2.c
                r6.L$0 = r2
                r0 = 0
                r6.L$1 = r0
                r6.label = r4
                java.lang.Object r0 = r1.emit(r8, r6)
                if (r0 != r5) goto L29
                return r5
            L6e:
                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1$emit$1 r6 = new com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1$1$emit$1
                r6.<init>(r7, r9)
                goto L12
            L74:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModelKt$dropFirstWhen$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
