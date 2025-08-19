package com.bytedance.ies.ugc.aweme.classroom.vm.base;

import X.AbstractC374180Eez;
import X.C2333308yO;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2", f = "BaseEventViewModel.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseEventViewModel$selectSubscribe$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $enableDiff;
    public final /* synthetic */ KProperty1<Object, Object> $prop;
    public final /* synthetic */ boolean $skipInitial;
    public final /* synthetic */ Lifecycle.State $state;
    public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $subscribe;
    public final /* synthetic */ LifecycleOwner $this_selectSubscribe;
    public final /* synthetic */ CoroutineDispatcher $upstreamDispatcher;
    public int label;
    public final /* synthetic */ AbstractC374180Eez<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseEventViewModel$selectSubscribe$2(LifecycleOwner lifecycleOwner, Lifecycle.State state, AbstractC374180Eez<Object> abstractC374180Eez, boolean z, boolean z2, CoroutineDispatcher coroutineDispatcher, KProperty1<Object, Object> kProperty1, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super BaseEventViewModel$selectSubscribe$2> continuation) {
        super(2, continuation);
        this.$this_selectSubscribe = lifecycleOwner;
        this.$state = state;
        this.this$0 = abstractC374180Eez;
        this.$skipInitial = z;
        this.$enableDiff = z2;
        this.$upstreamDispatcher = coroutineDispatcher;
        this.$prop = kProperty1;
        this.$subscribe = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseEventViewModel$selectSubscribe$2(this.$this_selectSubscribe, this.$state, this.this$0, this.$skipInitial, this.$enableDiff, this.$upstreamDispatcher, this.$prop, this.$subscribe, continuation);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$skipInitial, this.$enableDiff, this.$upstreamDispatcher, this.$prop, this.$subscribe, null);
            this.label = 1;
            if (C2333308yO.LIZ(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1", f = "BaseEventViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $enableDiff;
        public final /* synthetic */ KProperty1<Object, Object> $prop;
        public final /* synthetic */ boolean $skipInitial;
        public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $subscribe;
        public final /* synthetic */ CoroutineDispatcher $upstreamDispatcher;
        public int label;
        public final /* synthetic */ AbstractC374180Eez<Object> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(AbstractC374180Eez<Object> abstractC374180Eez, boolean z, boolean z2, CoroutineDispatcher coroutineDispatcher, KProperty1<Object, Object> kProperty1, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = abstractC374180Eez;
            this.$skipInitial = z;
            this.$enableDiff = z2;
            this.$upstreamDispatcher = coroutineDispatcher;
            this.$prop = kProperty1;
            this.$subscribe = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$skipInitial, this.$enableDiff, this.$upstreamDispatcher, this.$prop, this.$subscribe, continuation);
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
                final KProperty1<Object, Object> kProperty1 = this.$prop;
                Flow<Object> flowDistinctUntilChanged = new Flow<Object>() { // from class: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                        Object objCollect = flowFl1.collect(new AnonymousClass2(flowCollector, kProperty1), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ KProperty1 b;

                        @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "BaseEventViewModel.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                        /* renamed from: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(FlowCollector flowCollector, KProperty1 kProperty1) {
                            this.a = flowCollector;
                            this.b = kProperty1;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3b
                                r4 = r7
                                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = (com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3b
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L41
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                kotlin.reflect.KProperty1 r0 = r5.b
                                java.lang.Object r0 = r0.get(r6)
                                if (r0 == 0) goto L22
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3b:
                                com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = new com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L41:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseEventViewModel$selectSubscribe$2$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                if (this.$enableDiff) {
                    flowDistinctUntilChanged = FlowKt.distinctUntilChanged(flowDistinctUntilChanged);
                }
                Flow flowFlowOn = FlowKt.flowOn(flowDistinctUntilChanged, this.$upstreamDispatcher);
                final Function2<Object, Continuation<? super Unit>, Object> function2 = this.$subscribe;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.08wQ
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(T t2, Continuation<? super Unit> continuation) {
                        Object objInvoke = function2.invoke(t2, continuation);
                        if (objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objInvoke;
                        }
                        return Unit.INSTANCE;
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
