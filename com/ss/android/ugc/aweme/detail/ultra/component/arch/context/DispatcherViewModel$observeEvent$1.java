package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.C23459091a;
import X.InterfaceC534800KrT;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel$observeEvent$1", f = "DispatcherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DispatcherViewModel$observeEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<InterfaceC534800KrT, Unit> $block;
    public final /* synthetic */ C23459091a $sharedFlow;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatcherViewModel$observeEvent$1(C23459091a c23459091a, Function1<InterfaceC534800KrT, Unit> function1, Continuation<? super DispatcherViewModel$observeEvent$1> continuation) {
        super(2, continuation);
        this.$sharedFlow = c23459091a;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DispatcherViewModel$observeEvent$1 dispatcherViewModel$observeEvent$1 = new DispatcherViewModel$observeEvent$1(this.$sharedFlow, this.$block, continuation);
        dispatcherViewModel$observeEvent$1.L$0 = obj;
        return dispatcherViewModel$observeEvent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel$observeEvent$1$1", f = "DispatcherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel$observeEvent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<InterfaceC534800KrT, Unit> $block;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1<InterfaceC534800KrT, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                Function1<InterfaceC534800KrT, Unit> function1 = this.$block;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type I of com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel.observeEvent");
                function1.invoke(obj2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel$observeEvent$1$2", f = "DispatcherViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel$observeEvent$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Object, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<InterfaceC534800KrT, Unit> $block;
        public final /* synthetic */ C23459091a $sharedFlow;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1<InterfaceC534800KrT, Unit> function1, C23459091a c23459091a, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$sharedFlow = c23459091a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, this.$sharedFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                Function1<InterfaceC534800KrT, Unit> function1 = this.$block;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type I of com.ss.android.ugc.aweme.detail.ultra.component.arch.context.DispatcherViewModel.observeEvent");
                function1.invoke(obj2);
                C23459091a c23459091a = this.$sharedFlow;
                if (c23459091a.LIZJ) {
                    c23459091a.LIZIZ.resetReplayCache();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            FlowKt.launchIn(FlowKt.onEach(this.$sharedFlow.LIZ, new AnonymousClass1(this.$block, null)), coroutineScope);
            C23459091a c23459091a = this.$sharedFlow;
            FlowKt.launchIn(FlowKt.onEach(c23459091a.LIZIZ, new AnonymousClass2(this.$block, c23459091a, null)), coroutineScope);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
