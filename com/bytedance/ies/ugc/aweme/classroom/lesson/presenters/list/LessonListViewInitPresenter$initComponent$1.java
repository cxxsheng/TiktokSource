package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C0XGX;
import X.C2333308yO;
import X.C847730X7g;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.ui.adapter.ClassroomListAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter$initComponent$1", f = "LessonListViewInitPresenter.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LessonListViewInitPresenter$initComponent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LessonListViewInitPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListViewInitPresenter$initComponent$1(LessonListViewInitPresenter lessonListViewInitPresenter, Continuation<? super LessonListViewInitPresenter$initComponent$1> continuation) {
        super(2, continuation);
        this.this$0 = lessonListViewInitPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LessonListViewInitPresenter$initComponent$1(this.this$0, continuation);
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

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter$initComponent$1$1", f = "LessonListViewInitPresenter.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter$initComponent$1$1, reason: invalid class name */
    /* loaded from: classes14.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LessonListViewInitPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LessonListViewInitPresenter lessonListViewInitPresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lessonListViewInitPresenter;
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
                final ClassroomListAdapter classroomListAdapter = (ClassroomListAdapter) this.this$0.z.getValue();
                ClassroomEzLessonListViewModel classroomEzLessonListViewModelV0 = this.this$0.v0();
                this.label = 1;
                classroomListAdapter.LLLLLLL(classroomEzLessonListViewModelV0);
                C847730X7g c847730X7g = classroomListAdapter.b.LIZ;
                if (c847730X7g != null) {
                    EzListViewModel ezListViewModel = classroomListAdapter.e;
                    if (ezListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        ezListViewModel = null;
                    }
                    classroomListAdapter.j = new C0XGX<>(ezListViewModel, c847730X7g.LIZ, c847730X7g.LIZIZ);
                }
                final SharedFlow<S> sharedFlow = classroomEzLessonListViewModelV0.a.LIZJ;
                Object objCollect = FlowKt.distinctUntilChanged(new Flow<EzPagingEvent<Object>>() { // from class: com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super EzPagingEvent<Object>> flowCollector, Continuation continuation) {
                        Object objCollect2 = sharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        if (objCollect2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect2;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;

                        @DebugMetadata(c = "com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1$2", f = "EzListAdapter.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1$2$1, reason: invalid class name */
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

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L37
                                r4 = r7
                                com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1$2$1 r4 = (com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L37
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L3d
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                X.0EfI r6 = (X.C374370EfI) r6
                                com.bytedance.ies.ezlist.paging.EzPagingEvent<T> r0 = r6.b
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L37:
                                com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1$2$1 r4 = new com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L3d:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModelCancellable$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }).collect(new FlowCollector() { // from class: X.0X7Z
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        classroomListAdapter.onPagingEvent((EzPagingEvent) obj2);
                        return Unit.INSTANCE;
                    }
                }, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
