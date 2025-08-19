package com.bytedance.android.livesdk.livecommerce.eventcenter.ability;

import androidx.core.view.MotionEventCompat;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1", f = "LiveListTabResortAbility.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super Pair<? extends Long, ? extends String>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow $this_transform;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveListTabResortAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1(Flow flow, Continuation continuation, LiveListTabResortAbility liveListTabResortAbility) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = liveListTabResortAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1 liveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1 = new LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        liveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1.L$0 = obj;
        return liveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Pair<? extends Long, ? extends String>> flowCollector, Continuation<? super Unit> continuation) {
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
            Flow flow = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, this.this$0);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<Pair<? extends Long, ? extends String>> a;
        public final /* synthetic */ LiveListTabResortAbility b;

        @DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1$1", f = "LiveListTabResortAbility.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
        /* renamed from: com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00751 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public C00751(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, LiveListTabResortAbility liveListTabResortAbility) {
            this.b = liveListTabResortAbility;
            this.a = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1.AnonymousClass1.C00751
                if (r0 == 0) goto Laa
                r7 = r14
                com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1$1$1 r7 = (com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1.AnonymousClass1.C00751) r7
                int r2 = r7.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto Laa
                int r2 = r2 - r1
                r7.label = r2
            L12:
                java.lang.Object r1 = r7.result
                java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r7.label
                r6 = 1
                if (r0 == 0) goto L25
                if (r0 != r6) goto Lb1
                kotlin.ResultKt.throwOnFailure(r1)
            L22:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L25:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector<kotlin.Pair<? extends java.lang.Long, ? extends java.lang.String>> r5 = r12.a
                kotlin.Pair r13 = (kotlin.Pair) r13
                java.lang.Object r4 = r13.getFirst()
                java.lang.Object r0 = r13.getSecond()
                java.util.Map r0 = (java.util.Map) r0
                r3 = 0
                if (r0 == 0) goto L50
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r11 = r0.iterator()
                boolean r0 = r11.hasNext()
                if (r0 != 0) goto L5d
                r9 = r3
            L48:
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                if (r9 == 0) goto L50
                java.lang.Object r3 = r9.getKey()
            L50:
                kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
                r7.label = r6
                java.lang.Object r0 = r5.emit(r0, r7)
                if (r0 != r8) goto L22
                return r8
            L5d:
                java.lang.Object r9 = r11.next()
                boolean r0 = r11.hasNext()
                if (r0 == 0) goto L48
                r0 = r9
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                float r2 = java.lang.Float.parseFloat(r0)
                com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility r0 = r12.b
                X.1Glf r0 = r0.LIZLLL()
                float r0 = r0.LIZIZ()
                float r2 = r2 * r0
            L7f:
                java.lang.Object r10 = r11.next()
                r0 = r10
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                float r1 = java.lang.Float.parseFloat(r0)
                com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility r0 = r12.b
                X.1Glf r0 = r0.LIZLLL()
                float r0 = r0.LIZIZ()
                float r1 = r1 * r0
                int r0 = java.lang.Float.compare(r2, r1)
                if (r0 >= 0) goto La3
                r9 = r10
                r2 = r1
            La3:
                boolean r0 = r11.hasNext()
                if (r0 != 0) goto L7f
                goto L48
            Laa:
                com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1$1$1 r7 = new com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1$1$1
                r7.<init>(r14)
                goto L12
            Lb1:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListTabResortAbility$updateRequestCategoryName$1$invokeSuspend$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
