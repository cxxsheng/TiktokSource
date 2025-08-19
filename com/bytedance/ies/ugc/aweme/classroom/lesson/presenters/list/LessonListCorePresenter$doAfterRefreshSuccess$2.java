package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C2333308yO;
import X.InterfaceC844280WxT;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2", f = "LessonListCorePresenter.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LessonListCorePresenter$doAfterRefreshSuccess$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LessonListCorePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListCorePresenter$doAfterRefreshSuccess$2(LessonListCorePresenter lessonListCorePresenter, Continuation<? super LessonListCorePresenter$doAfterRefreshSuccess$2> continuation) {
        super(2, continuation);
        this.this$0 = lessonListCorePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LessonListCorePresenter$doAfterRefreshSuccess$2(this.this$0, continuation);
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
            LifecycleOwner lifecycleOwnerC0 = this.this$0.c0();
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (C2333308yO.LIZ(lifecycleOwnerC0, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1", f = "LessonListCorePresenter.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LessonListCorePresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LessonListCorePresenter lessonListCorePresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lessonListCorePresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                AtomicBoolean atomicBoolean = this.this$0.v;
                atomicBoolean.compareAndSet(atomicBoolean.get(), false);
                final SharedFlow<S> sharedFlow = this.this$0.v0().a.LIZJ;
                Flow flowTake = FlowKt.take(FlowKt.distinctUntilChanged(new Flow<EzPagingEvent.Success.Refresh<InterfaceC844280WxT>>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super EzPagingEvent.Success.Refresh<InterfaceC844280WxT>> flowCollector, Continuation continuation) {
                        Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "LessonListCorePresenter.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                        /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                        /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                            /*
                                r6 = this;
                                boolean r0 = r8 instanceof com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3d
                                r5 = r8
                                com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r5 = (com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r5
                                int r2 = r5.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3d
                                int r2 = r2 - r1
                                r5.label = r2
                            L12:
                                java.lang.Object r1 = r5.result
                                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r5.label
                                r3 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r3) goto L43
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                                X.0EfI r7 = (X.C374370EfI) r7
                                com.bytedance.ies.ezlist.paging.EzPagingEvent<T> r1 = r7.b
                                boolean r0 = r1 instanceof com.bytedance.ies.ezlist.paging.EzPagingEvent.Success.Refresh
                                if (r0 == 0) goto L22
                                if (r1 == 0) goto L22
                                r5.label = r3
                                java.lang.Object r0 = r2.emit(r1, r5)
                                if (r0 != r4) goto L22
                                return r4
                            L3d:
                                com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r5 = new com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                                r5.<init>(r8)
                                goto L12
                            L43:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListCorePresenter$doAfterRefreshSuccess$2$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }), 1);
                final LessonListCorePresenter lessonListCorePresenter = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Wym
                    /* JADX WARN: Removed duplicated region for block: B:12:0x0061 A[PHI: r0
                      0x0061: PHI (r0v119 java.lang.Long) = (r0v36 java.lang.Long), (r0v42 java.lang.Long), (r0v44 java.lang.Long), (r0v123 java.lang.Long) binds: [B:47:0x00fb, B:27:0x00aa, B:22:0x0099, B:11:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r36, kotlin.coroutines.Continuation r37) {
                        /*
                            Method dump skipped, instructions count: 779
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C845090Wym.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                };
                this.label = 1;
                if (flowTake.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
