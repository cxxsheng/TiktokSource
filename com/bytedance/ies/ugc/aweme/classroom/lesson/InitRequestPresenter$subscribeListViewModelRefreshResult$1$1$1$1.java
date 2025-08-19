package com.bytedance.ies.ugc.aweme.classroom.lesson;

import X.C383960Eul;
import X.InterfaceC844280WxT;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1", f = "InitRequestPresenter.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $cont;
    public final /* synthetic */ Function1<C383960Eul<InterfaceC844280WxT>, Unit> $onError;
    public final /* synthetic */ Function1<EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> $onRefreshSuccess;
    public final /* synthetic */ ClassroomEzLessonListViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1(ClassroomEzLessonListViewModel classroomEzLessonListViewModel, Function1<? super EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> function1, CancellableContinuation<? super Unit> cancellableContinuation, Function1<? super C383960Eul<InterfaceC844280WxT>, Unit> function12, Continuation<? super InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = classroomEzLessonListViewModel;
        this.$onRefreshSuccess = function1;
        this.$cont = cancellableContinuation;
        this.$onError = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1(this.$viewModel, this.$onRefreshSuccess, this.$cont, this.$onError, continuation);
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
            final SharedFlow<S> sharedFlow = this.$viewModel.a.LIZJ;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<EzPagingEvent<InterfaceC844280WxT>>() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super EzPagingEvent<InterfaceC844280WxT>> flowCollector, Continuation continuation) {
                    Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;

                    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "InitRequestPresenter.kt", i = {}, l = {221}, m = "emit", n = {}, s = {})
                    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

                    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L39
                            r4 = r7
                            com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = (com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r4
                            int r2 = r4.label
                            r1 = -2147483648(0xffffffff80000000, float:-0.0)
                            r0 = r2 & r1
                            if (r0 == 0) goto L39
                            int r2 = r2 - r1
                            r4.label = r2
                        L12:
                            java.lang.Object r1 = r4.result
                            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r0 = r4.label
                            r2 = 1
                            if (r0 == 0) goto L25
                            if (r0 != r2) goto L3f
                            kotlin.ResultKt.throwOnFailure(r1)
                        L22:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L25:
                            kotlin.ResultKt.throwOnFailure(r1)
                            kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                            X.0EfI r6 = (X.C374370EfI) r6
                            com.bytedance.ies.ezlist.paging.EzPagingEvent<T> r0 = r6.b
                            if (r0 == 0) goto L22
                            r4.label = r2
                            java.lang.Object r0 = r1.emit(r0, r4)
                            if (r0 != r3) goto L22
                            return r3
                        L39:
                            com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1$2$1 r4 = new com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1$2$1
                            r4.<init>(r7)
                            goto L12
                        L3f:
                            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r0)
                            throw r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1$invokeSuspend$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            });
            final Function1<EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> function1 = this.$onRefreshSuccess;
            final CancellableContinuation<Unit> cancellableContinuation = this.$cont;
            final Function1<C383960Eul<InterfaceC844280WxT>, Unit> function12 = this.$onError;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Eeu
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    EzPagingEvent ezPagingEvent = (EzPagingEvent) obj2;
                    if (ezPagingEvent instanceof EzPagingEvent.Success.Refresh) {
                        function1.invoke(ezPagingEvent);
                        CancellableContinuation<Unit> cancellableContinuation2 = cancellableContinuation;
                        Unit unit = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit);
                        cancellableContinuation2.resumeWith(unit);
                    } else if ((ezPagingEvent instanceof C383960Eul) && ((C383960Eul) ezPagingEvent).LIZJ == EzPagingLoadType.REFRESH) {
                        function12.invoke(ezPagingEvent);
                        CancellableContinuation<Unit> cancellableContinuation3 = cancellableContinuation;
                        Unit unit2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(unit2);
                        cancellableContinuation3.resumeWith(unit2);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
