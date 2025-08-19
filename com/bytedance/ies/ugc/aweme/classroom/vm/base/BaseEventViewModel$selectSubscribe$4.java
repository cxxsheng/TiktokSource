package com.bytedance.ies.ugc.aweme.classroom.vm.base;

import X.AbstractC374180Eez;
import X.C2333308yO;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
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
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4", f = "BaseEventViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseEventViewModel$selectSubscribe$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $enableDiff;
    public final /* synthetic */ KProperty1<Object, Object> $prop1;
    public final /* synthetic */ KProperty1<Object, Object> $prop2;
    public final /* synthetic */ boolean $skipInitial;
    public final /* synthetic */ Lifecycle.State $state;
    public final /* synthetic */ Function3<Object, Object, Continuation<? super Unit>, Object> $subscribe;
    public final /* synthetic */ LifecycleOwner $this_selectSubscribe;
    public final /* synthetic */ CoroutineDispatcher $upstreamDispatcher;
    public int label;
    public final /* synthetic */ AbstractC374180Eez<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseEventViewModel$selectSubscribe$4(LifecycleOwner lifecycleOwner, Lifecycle.State state, AbstractC374180Eez<Object> abstractC374180Eez, boolean z, boolean z2, CoroutineDispatcher coroutineDispatcher, KProperty1<Object, Object> kProperty1, KProperty1<Object, Object> kProperty12, Function3<Object, Object, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super BaseEventViewModel$selectSubscribe$4> continuation) {
        super(2, continuation);
        this.$this_selectSubscribe = lifecycleOwner;
        this.$state = state;
        this.this$0 = abstractC374180Eez;
        this.$skipInitial = z;
        this.$enableDiff = z2;
        this.$upstreamDispatcher = coroutineDispatcher;
        this.$prop1 = kProperty1;
        this.$prop2 = kProperty12;
        this.$subscribe = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseEventViewModel$selectSubscribe$4(this.$this_selectSubscribe, this.$state, this.this$0, this.$skipInitial, this.$enableDiff, this.$upstreamDispatcher, this.$prop1, this.$prop2, this.$subscribe, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            LifecycleOwner lifecycleOwner = this.$this_selectSubscribe;
            Lifecycle.State state = this.$state;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$skipInitial, this.$enableDiff, this.$upstreamDispatcher, this.$prop1, this.$prop2, this.$subscribe, null);
            this.label = 1;
            if (C2333308yO.LIZ(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1", f = "BaseEventViewModel.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $enableDiff;
        public final /* synthetic */ KProperty1<Object, Object> $prop1;
        public final /* synthetic */ KProperty1<Object, Object> $prop2;
        public final /* synthetic */ boolean $skipInitial;
        public final /* synthetic */ Function3<Object, Object, Continuation<? super Unit>, Object> $subscribe;
        public final /* synthetic */ CoroutineDispatcher $upstreamDispatcher;
        public int label;
        public final /* synthetic */ AbstractC374180Eez<Object> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AbstractC374180Eez<Object> abstractC374180Eez, boolean z, boolean z2, CoroutineDispatcher coroutineDispatcher, KProperty1<Object, Object> kProperty1, KProperty1<Object, Object> kProperty12, Function3<Object, Object, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = abstractC374180Eez;
            this.$skipInitial = z;
            this.$enableDiff = z2;
            this.$upstreamDispatcher = coroutineDispatcher;
            this.$prop1 = kProperty1;
            this.$prop2 = kProperty12;
            this.$subscribe = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$skipInitial, this.$enableDiff, this.$upstreamDispatcher, this.$prop1, this.$prop2, this.$subscribe, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                AbstractC374180Eez<Object> abstractC374180Eez = this.this$0;
                final Flow flowFl1 = abstractC374180Eez.fl1(abstractC374180Eez.Yk1(), this.$skipInitial);
                final KProperty1<Object, Object> kProperty1 = this.$prop1;
                final KProperty1<Object, Object> kProperty12 = this.$prop2;
                Flow<Pair<Object, Object>> flowDistinctUntilChanged = new Flow<Pair<Object, Object>>() { // from class: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Pair<Object, Object>> flowCollector, Continuation continuation) {
                        Object objCollect = flowFl1.collect(new AnonymousClass2(flowCollector, kProperty1, kProperty12), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ KProperty1 b;
                        public final /* synthetic */ KProperty1 c;

                        @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "BaseEventViewModel.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                        /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(FlowCollector flowCollector, KProperty1 kProperty1, KProperty1 kProperty12) {
                            this.a = flowCollector;
                            this.b = kProperty1;
                            this.c = kProperty12;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                            /*
                                r7 = this;
                                boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L44
                                r6 = r9
                                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r6 = (com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r6
                                int r2 = r6.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L44
                                int r2 = r2 - r1
                                r6.label = r2
                            L12:
                                java.lang.Object r1 = r6.result
                                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r6.label
                                r4 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r4) goto L4a
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r3 = r7.a
                                kotlin.Pair r2 = new kotlin.Pair
                                kotlin.reflect.KProperty1 r0 = r7.b
                                java.lang.Object r1 = r0.get(r8)
                                kotlin.reflect.KProperty1 r0 = r7.c
                                java.lang.Object r0 = r0.get(r8)
                                r2.<init>(r1, r0)
                                r6.label = r4
                                java.lang.Object r0 = r3.emit(r2, r6)
                                if (r0 != r5) goto L22
                                return r5
                            L44:
                                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r6 = new com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                                r6.<init>(r9)
                                goto L12
                            L4a:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$4$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                if (this.$enableDiff) {
                    flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flowDistinctUntilChanged);
                }
                Flow flowFlowOn = FlowKt.flowOn(flowDistinctUntilChanged, this.$upstreamDispatcher);
                final Function3<Object, Object, Continuation<? super Unit>, Object> function3 = this.$subscribe;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.08wB
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Pair pair = (Pair) obj2;
                        Object objInvoke = function3.invoke(pair.getFirst(), pair.getSecond(), continuation);
                        if (objInvoke != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objInvoke;
                    }
                };
                this.label = 1;
                if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
