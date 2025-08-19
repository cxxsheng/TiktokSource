package com.ss.android.ugc.aweme.kiwi.state;

import X.C374010Eei;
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
import kotlin.jvm.functions.Function8;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7", f = "StateRepository.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StateRepository$observePartOfState$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function8<Object, Object, Object, Object, Object, Object, Object, Continuation<? super Unit>, Object> $action;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop1;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop2;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop3;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop4;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop5;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop6;
    public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop7;
    public final /* synthetic */ Lifecycle.State $repeatOnLifecycleState;
    public int label;
    public final /* synthetic */ C374070Eeo<InterfaceC374080Eep> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StateRepository$observePartOfState$7(LifecycleOwner lifecycleOwner, Lifecycle.State state, C374070Eeo<InterfaceC374080Eep> c374070Eeo, KProperty1<InterfaceC374080Eep, Object> kProperty1, KProperty1<InterfaceC374080Eep, Object> kProperty12, KProperty1<InterfaceC374080Eep, Object> kProperty13, KProperty1<InterfaceC374080Eep, Object> kProperty14, KProperty1<InterfaceC374080Eep, Object> kProperty15, KProperty1<InterfaceC374080Eep, Object> kProperty16, KProperty1<InterfaceC374080Eep, Object> kProperty17, Function8<Object, Object, Object, Object, Object, Object, Object, ? super Continuation<? super Unit>, ? extends Object> function8, Continuation<? super StateRepository$observePartOfState$7> continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$repeatOnLifecycleState = state;
        this.this$0 = c374070Eeo;
        this.$prop1 = kProperty1;
        this.$prop2 = kProperty12;
        this.$prop3 = kProperty13;
        this.$prop4 = kProperty14;
        this.$prop5 = kProperty15;
        this.$prop6 = kProperty16;
        this.$prop7 = kProperty17;
        this.$action = function8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StateRepository$observePartOfState$7(this.$lifecycleOwner, this.$repeatOnLifecycleState, this.this$0, this.$prop1, this.$prop2, this.$prop3, this.$prop4, this.$prop5, this.$prop6, this.$prop7, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1", f = "StateRepository.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function8<Object, Object, Object, Object, Object, Object, Object, Continuation<? super Unit>, Object> $action;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop1;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop2;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop3;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop4;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop5;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop6;
        public final /* synthetic */ KProperty1<InterfaceC374080Eep, Object> $prop7;
        public int label;
        public final /* synthetic */ C374070Eeo<InterfaceC374080Eep> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C374070Eeo<InterfaceC374080Eep> c374070Eeo, KProperty1<InterfaceC374080Eep, Object> kProperty1, KProperty1<InterfaceC374080Eep, Object> kProperty12, KProperty1<InterfaceC374080Eep, Object> kProperty13, KProperty1<InterfaceC374080Eep, Object> kProperty14, KProperty1<InterfaceC374080Eep, Object> kProperty15, KProperty1<InterfaceC374080Eep, Object> kProperty16, KProperty1<InterfaceC374080Eep, Object> kProperty17, Function8<Object, Object, Object, Object, Object, Object, Object, ? super Continuation<? super Unit>, ? extends Object> function8, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c374070Eeo;
            this.$prop1 = kProperty1;
            this.$prop2 = kProperty12;
            this.$prop3 = kProperty13;
            this.$prop4 = kProperty14;
            this.$prop5 = kProperty15;
            this.$prop6 = kProperty16;
            this.$prop7 = kProperty17;
            this.$action = function8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$prop1, this.$prop2, this.$prop3, this.$prop4, this.$prop5, this.$prop6, this.$prop7, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$2", f = "StateRepository.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<C374010Eei<Object, Object, Object, Object, Object, Object, Object>, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function8<Object, Object, Object, Object, Object, Object, Object, Continuation<? super Unit>, Object> $action;
            public /* synthetic */ Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(Function8<Object, Object, Object, Object, Object, Object, Object, ? super Continuation<? super Unit>, ? extends Object> function8, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$action = function8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$action, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C374010Eei<Object, Object, Object, Object, Object, Object, Object> c374010Eei, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(c374010Eei, continuation)).invokeSuspend(Unit.INSTANCE);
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
                    C374010Eei c374010Eei = (C374010Eei) this.L$0;
                    Function8<Object, Object, Object, Object, Object, Object, Object, Continuation<? super Unit>, Object> function8 = this.$action;
                    Object obj2 = c374010Eei.LIZ;
                    Object obj3 = c374010Eei.LIZIZ;
                    Object obj4 = c374010Eei.LIZJ;
                    Object obj5 = c374010Eei.LIZLLL;
                    Object obj6 = c374010Eei.LJ;
                    Object obj7 = c374010Eei.LJFF;
                    Object obj8 = c374010Eei.LJI;
                    this.label = 1;
                    if (function8.invoke(obj2, obj3, obj4, obj5, obj6, obj7, obj8, this) == coroutine_suspended) {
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
                final KProperty1<InterfaceC374080Eep, Object> kProperty12 = this.$prop2;
                final KProperty1<InterfaceC374080Eep, Object> kProperty13 = this.$prop3;
                final KProperty1<InterfaceC374080Eep, Object> kProperty14 = this.$prop4;
                final KProperty1<InterfaceC374080Eep, Object> kProperty15 = this.$prop5;
                final KProperty1<InterfaceC374080Eep, Object> kProperty16 = this.$prop6;
                final KProperty1<InterfaceC374080Eep, Object> kProperty17 = this.$prop7;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<C374010Eei<Object, Object, Object, Object, Object, Object, Object>>() { // from class: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super C374010Eei<Object, Object, Object, Object, Object, Object, Object>> flowCollector, Continuation continuation) {
                        Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, kProperty16, kProperty17), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ KProperty1 b;
                        public final /* synthetic */ KProperty1 c;
                        public final /* synthetic */ KProperty1 d;
                        public final /* synthetic */ KProperty1 e;
                        public final /* synthetic */ KProperty1 f;
                        public final /* synthetic */ KProperty1 g;
                        public final /* synthetic */ KProperty1 h;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1$2", f = "StateRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(FlowCollector flowCollector, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, KProperty1 kProperty15, KProperty1 kProperty16, KProperty1 kProperty17) {
                            this.a = flowCollector;
                            this.b = kProperty1;
                            this.c = kProperty12;
                            this.d = kProperty13;
                            this.e = kProperty14;
                            this.f = kProperty15;
                            this.g = kProperty16;
                            this.h = kProperty17;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                            /*
                                r13 = this;
                                boolean r0 = r15 instanceof com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L62
                                r3 = r15
                                com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1$2$1 r3 = (com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                                int r2 = r3.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L62
                                int r2 = r2 - r1
                                r3.label = r2
                            L12:
                                java.lang.Object r1 = r3.result
                                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r3.label
                                r4 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r4) goto L68
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r13.a
                                X.0Eei r5 = new X.0Eei
                                kotlin.reflect.KProperty1 r0 = r13.b
                                java.lang.Object r6 = r0.get(r14)
                                kotlin.reflect.KProperty1 r0 = r13.c
                                java.lang.Object r7 = r0.get(r14)
                                kotlin.reflect.KProperty1 r0 = r13.d
                                java.lang.Object r8 = r0.get(r14)
                                kotlin.reflect.KProperty1 r0 = r13.e
                                java.lang.Object r9 = r0.get(r14)
                                kotlin.reflect.KProperty1 r0 = r13.f
                                java.lang.Object r10 = r0.get(r14)
                                kotlin.reflect.KProperty1 r0 = r13.g
                                java.lang.Object r11 = r0.get(r14)
                                kotlin.reflect.KProperty1 r0 = r13.h
                                java.lang.Object r12 = r0.get(r14)
                                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                                r3.label = r4
                                java.lang.Object r0 = r1.emit(r5, r3)
                                if (r0 != r2) goto L22
                                return r2
                            L62:
                                com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1$2$1 r3 = new com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1$2$1
                                r3.<init>(r15)
                                goto L12
                            L68:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.kiwi.state.StateRepository$observePartOfState$7$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$prop1, this.$prop2, this.$prop3, this.$prop4, this.$prop5, this.$prop6, this.$prop7, this.$action, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.LIZIZ(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
