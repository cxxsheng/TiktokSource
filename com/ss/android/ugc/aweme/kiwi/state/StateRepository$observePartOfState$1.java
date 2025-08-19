package com.ss.android.ugc.aweme.kiwi.state;

import X.C373970Eee;
import X.C374070Eeo;
import X.InterfaceC374080Eep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1", f = "StateRepository.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StateRepository$observePartOfState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop1;
    public final /* synthetic */ Lifecycle.State $repeatOnLifecycleState;
    public int label;
    public final /* synthetic */ C374070Eeo<InterfaceC374080Eep> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StateRepository$observePartOfState$1(LifecycleOwner lifecycleOwner, Lifecycle.State state, C374070Eeo<InterfaceC374080Eep> c374070Eeo, KProperty1<InterfaceC374080Eep, Object> kProperty1, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super StateRepository$observePartOfState$1> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$repeatOnLifecycleState = state;
        this.this$0 = c374070Eeo;
        this.$prop1 = kProperty1;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StateRepository$observePartOfState$1(this.$lifecycleOwner, this.$repeatOnLifecycleState, this.this$0, this.$prop1, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1", f = "StateRepository.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop1;
        public int label;
        public final /* synthetic */ C374070Eeo<InterfaceC374080Eep> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C374070Eeo<InterfaceC374080Eep> c374070Eeo, KProperty1<InterfaceC374080Eep, Object> kProperty1, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c374070Eeo;
            this.$prop1 = kProperty1;
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$prop1, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$2", f = "StateRepository.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<C373970Eee<Object>, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $action;
            public /* synthetic */ Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$action = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$action, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C373970Eee<Object> c373970Eee, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(c373970Eee, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    C373970Eee c373970Eee = (C373970Eee) this.L$0;
                    Function2<Object, Continuation<? super Unit>, Object> function2 = this.$action;
                    Object obj2 = c373970Eee.LIZ;
                    this.label = 1;
                    if (function2.invoke(obj2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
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
                final SharedFlow sharedFlow = this.this$0.LIZ.LJI;
                final KProperty1<InterfaceC374080Eep, Object> kProperty1 = this.$prop1;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<C373970Eee<Object>>() { // from class: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super C373970Eee<Object>> flowCollector, Continuation continuation) {
                        Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector, kProperty1), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ KProperty1 b;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1$2", f = "StateRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                            /*
                                r6 = this;
                                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3e
                                r5 = r8
                                com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                                int r2 = r5.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3e
                                int r2 = r2 - r1
                                r5.label = r2
                            L12:
                                java.lang.Object r1 = r5.result
                                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r5.label
                                r3 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r3) goto L44
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                                X.0Eee r1 = new X.0Eee
                                kotlin.reflect.KProperty1 r0 = r6.b
                                java.lang.Object r0 = r0.get(r7)
                                r1.<init>(r0)
                                r5.label = r3
                                java.lang.Object r0 = r2.emit(r1, r5)
                                if (r0 != r4) goto L22
                                return r4
                            L3e:
                                com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1$2$1
                                r5.<init>(r8)
                                goto L12
                            L44:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$1$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                });
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$action, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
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
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            Lifecycle.State state = this.$repeatOnLifecycleState;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$prop1, this.$action, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.LIZIZ(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
