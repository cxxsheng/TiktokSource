package com.bytedance.ies.ugc.aweme.classroom.lesson;

import X.C383960Eul;
import X.InterfaceC844280WxT;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1", f = "InitRequestPresenter.kt", i = {}, l = {489}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InitRequestPresenter$subscribeListViewModelRefreshResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C383960Eul<InterfaceC844280WxT>, Unit> $onError;
    public final /* synthetic */ Function1<EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> $onRefreshSuccess;
    public final /* synthetic */ ClassroomEzLessonListViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InitRequestPresenter$subscribeListViewModelRefreshResult$1(ClassroomEzLessonListViewModel classroomEzLessonListViewModel, Function1<? super EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> function1, Function1<? super C383960Eul<InterfaceC844280WxT>, Unit> function12, Continuation<? super InitRequestPresenter$subscribeListViewModelRefreshResult$1> continuation) {
        super(2, continuation);
        this.$viewModel = classroomEzLessonListViewModel;
        this.$onRefreshSuccess = function1;
        this.$onError = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InitRequestPresenter$subscribeListViewModelRefreshResult$1(this.$viewModel, this.$onRefreshSuccess, this.$onError, continuation);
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$onRefreshSuccess, this.$onError, null);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1", f = "InitRequestPresenter.kt", i = {0, 0}, l = {600}, m = "invokeSuspend", n = {"$this$coroutineScope", "job"}, s = {"L$0", "L$1"})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<C383960Eul<InterfaceC844280WxT>, Unit> $onError;
        public final /* synthetic */ Function1<EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> $onRefreshSuccess;
        public final /* synthetic */ ClassroomEzLessonListViewModel $viewModel;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(ClassroomEzLessonListViewModel classroomEzLessonListViewModel, Function1<? super EzPagingEvent.Success.Refresh<InterfaceC844280WxT>, Unit> function1, Function1<? super C383960Eul<InterfaceC844280WxT>, Unit> function12, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$viewModel = classroomEzLessonListViewModel;
            this.$onRefreshSuccess = function1;
            this.$onError = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$onRefreshSuccess, this.$onError, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
        /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlinx.coroutines.Job] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r11.label
                r3 = 1
                r10 = 0
                if (r0 == 0) goto L1e
                if (r0 != r3) goto L16
                java.lang.Object r2 = r11.L$1
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L14
                goto L64
            L14:
                r1 = move-exception
                goto L73
            L16:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L1e:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
                r2.<init>()
                com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomEzLessonListViewModel r6 = r11.$viewModel     // Catch: java.lang.Throwable -> L72
                kotlin.jvm.functions.Function1<com.bytedance.ies.ezlist.paging.EzPagingEvent$Success$Refresh<X.0WxT>, kotlin.Unit> r7 = r11.$onRefreshSuccess     // Catch: java.lang.Throwable -> L72
                kotlin.jvm.functions.Function1<X.0Eul<X.0WxT>, kotlin.Unit> r9 = r11.$onError     // Catch: java.lang.Throwable -> L72
                r11.L$0 = r1     // Catch: java.lang.Throwable -> L72
                r11.L$1 = r2     // Catch: java.lang.Throwable -> L72
                r11.L$2 = r6     // Catch: java.lang.Throwable -> L72
                r11.L$3 = r7     // Catch: java.lang.Throwable -> L72
                r11.L$4 = r9     // Catch: java.lang.Throwable -> L72
                r11.label = r3     // Catch: java.lang.Throwable -> L72
                kotlinx.coroutines.CancellableContinuationImpl r8 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> L72
                kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r11)     // Catch: java.lang.Throwable -> L72
                r8.<init>(r0, r3)     // Catch: java.lang.Throwable -> L72
                r8.initCancellability()     // Catch: java.lang.Throwable -> L72
                com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1 r5 = new com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1$1$1$1     // Catch: java.lang.Throwable -> L72
                r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L72
                r0 = 7
                kotlinx.coroutines.Job r0 = X.C373940Eeb.LIZ(r1, r10, r10, r5, r0)     // Catch: java.lang.Throwable -> L72
                r2.element = r0     // Catch: java.lang.Throwable -> L72
                java.lang.Object r1 = r8.getResult()     // Catch: java.lang.Throwable -> L72
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L72
                if (r1 != r0) goto L61
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r11)     // Catch: java.lang.Throwable -> L72
            L61:
                if (r1 != r4) goto L64
                return r4
            L64:
                T r0 = r2.element
                kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
                if (r0 == 0) goto L6d
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r10, r3, r10)
            L6d:
                r2.element = r10
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L72:
                r1 = move-exception
            L73:
                T r0 = r2.element
                kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
                if (r0 == 0) goto L7c
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r10, r3, r10)
            L7c:
                r2.element = r10
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$subscribeListViewModelRefreshResult$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
