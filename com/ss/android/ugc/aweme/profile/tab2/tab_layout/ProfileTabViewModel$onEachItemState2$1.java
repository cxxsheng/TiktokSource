package com.ss.android.ugc.aweme.profile.tab2.tab_layout;

import X.C10SJ;
import X.C373950Eec;
import X.C373980Eef;
import androidx.core.view.MotionEventCompat;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1", f = "ProfileTabViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ProfileTabViewModel$onEachItemState2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function3<Object, Object, Continuation<? super Unit>, Object> $action;
    public final /* synthetic */ KProperty1<C10SJ, Object> $prop1;
    public final /* synthetic */ KProperty1<C10SJ, Object> $prop2;
    public int label;
    public final /* synthetic */ ProfileTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProfileTabViewModel$onEachItemState2$1(ProfileTabViewModel profileTabViewModel, KProperty1<C10SJ, Object> kProperty1, KProperty1<C10SJ, Object> kProperty12, Function3<Object, Object, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super ProfileTabViewModel$onEachItemState2$1> continuation) {
        super(2, continuation);
        this.this$0 = profileTabViewModel;
        this.$prop1 = kProperty1;
        this.$prop2 = kProperty12;
        this.$action = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileTabViewModel$onEachItemState2$1(this.this$0, this.$prop1, this.$prop2, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$1", f = "ProfileTabViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C373950Eec, Continuation<? super Flow<? extends C10SJ>>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(C373950Eec c373950Eec, Continuation<? super Flow<C10SJ>> continuation) {
            return ((BaseContinuationImpl) create(c373950Eec, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(C373950Eec c373950Eec, Continuation<? super Flow<? extends C10SJ>> continuation) {
            return invoke2(c373950Eec, (Continuation<? super Flow<C10SJ>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return FlowKt.asFlow(((C373950Eec) this.L$0).a);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$3", f = "ProfileTabViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<C373980Eef<Object, Object>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function3<Object, Object, Continuation<? super Unit>, Object> $action;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function3<Object, Object, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$action = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$action, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C373980Eef<Object, Object> c373980Eef, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c373980Eef, continuation)).invokeSuspend(Unit.INSTANCE);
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
                C373980Eef c373980Eef = (C373980Eef) this.L$0;
                Object obj2 = c373980Eef.LIZ;
                Object obj3 = c373980Eef.LIZIZ;
                Function3<Object, Object, Continuation<? super Unit>, Object> function3 = this.$action;
                this.label = 1;
                if (function3.invoke(obj2, obj3, this) == coroutine_suspended) {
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
            final Flow flowFlatMapMerge$default = FlowKt__MergeKt.flatMapMerge$default(this.this$0.a.LIZJ, 0, new AnonymousClass1(null), 1, null);
            final KProperty1<C10SJ, Object> kProperty1 = this.$prop1;
            final KProperty1<C10SJ, Object> kProperty12 = this.$prop2;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<C373980Eef<Object, Object>>() { // from class: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super C373980Eef<Object, Object>> flowCollector, Continuation continuation) {
                    Object objCollect = flowFlatMapMerge$default.collect(new AnonymousClass2(flowCollector, kProperty1, kProperty12), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;
                    public final /* synthetic */ KProperty1 b;
                    public final /* synthetic */ KProperty1 c;

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1$2", f = "ProfileTabViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L44
                            r6 = r9
                            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1$2$1 r6 = (com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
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
                            X.0Eef r2 = new X.0Eef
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
                            com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1$2$1 r6 = new com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1$2$1
                            r6.<init>(r9)
                            goto L12
                        L4a:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachItemState2$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            });
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$action, null);
            this.label = 1;
            if (FlowKt.collectLatest(flowDistinctUntilChanged, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
