package com.ss.android.ugc.aweme.im.extension;

import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4", f = "CoroutineExtension.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoroutineExtensionKt$repeatOnLifecycle$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
    public final /* synthetic */ Lifecycle.State $state;
    public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoroutineExtensionKt$repeatOnLifecycle$4(Lifecycle lifecycle, Lifecycle.State state, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super CoroutineExtensionKt$repeatOnLifecycle$4> continuation) {
        super(2, continuation);
        this.$this_repeatOnLifecycle = lifecycle;
        this.$state = state;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutineExtensionKt$repeatOnLifecycle$4 coroutineExtensionKt$repeatOnLifecycle$4 = new CoroutineExtensionKt$repeatOnLifecycle$4(this.$this_repeatOnLifecycle, this.$state, this.$block, continuation);
        coroutineExtensionKt$repeatOnLifecycle$4.L$0 = obj;
        return coroutineExtensionKt$repeatOnLifecycle$4;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, coroutineScope, this.$block, null);
            this.label = 1;
            if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4$1", f = "CoroutineExtension.kt", i = {0, 0}, l = {90}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CoroutineScope $$this$coroutineScope;
        public final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        public final /* synthetic */ Lifecycle.State $state;
        public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, CoroutineScope coroutineScope, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$$this$coroutineScope = coroutineScope;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
        /* JADX WARN: Type inference failed for: r6v1, types: [T, androidx.lifecycle.LifecycleObserver, com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4$1$1$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                r14 = this;
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r14.label
                r6 = 0
                r4 = 1
                if (r0 == 0) goto L23
                if (r0 != r4) goto L1b
                java.lang.Object r3 = r14.L$1
                kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
                java.lang.Object r8 = r14.L$0
                kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref.ObjectRef) r8
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L18
                goto L8e
            L18:
                r2 = move-exception
                goto La7
            L1b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L23:
                kotlin.ResultKt.throwOnFailure(r15)
                androidx.lifecycle.Lifecycle r0 = r14.$this_repeatOnLifecycle
                androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
                androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.DESTROYED
                if (r1 != r0) goto L33
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L33:
                kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                r8.<init>()
                kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
                r3.<init>()
                androidx.lifecycle.Lifecycle$State r1 = r14.$state     // Catch: java.lang.Throwable -> La6
                androidx.lifecycle.Lifecycle r5 = r14.$this_repeatOnLifecycle     // Catch: java.lang.Throwable -> La6
                kotlinx.coroutines.CoroutineScope r9 = r14.$$this$coroutineScope     // Catch: java.lang.Throwable -> La6
                kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r13 = r14.$block     // Catch: java.lang.Throwable -> La6
                r14.L$0 = r8     // Catch: java.lang.Throwable -> La6
                r14.L$1 = r3     // Catch: java.lang.Throwable -> La6
                r14.L$2 = r1     // Catch: java.lang.Throwable -> La6
                r14.L$3 = r5     // Catch: java.lang.Throwable -> La6
                r14.L$4 = r9     // Catch: java.lang.Throwable -> La6
                r14.L$5 = r13     // Catch: java.lang.Throwable -> La6
                r14.label = r4     // Catch: java.lang.Throwable -> La6
                kotlinx.coroutines.CancellableContinuationImpl r11 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> La6
                kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r14)     // Catch: java.lang.Throwable -> La6
                r11.<init>(r0, r4)     // Catch: java.lang.Throwable -> La6
                r11.initCancellability()     // Catch: java.lang.Throwable -> La6
                androidx.lifecycle.Lifecycle$Event$Companion r0 = androidx.lifecycle.Lifecycle.Event.Companion     // Catch: java.lang.Throwable -> La6
                androidx.lifecycle.Lifecycle$Event r7 = r0.upTo(r1)     // Catch: java.lang.Throwable -> La6
                androidx.lifecycle.Lifecycle$Event r10 = r0.downFrom(r1)     // Catch: java.lang.Throwable -> La6
                r0 = 0
                kotlinx.coroutines.sync.Mutex r12 = kotlinx.coroutines.sync.MutexKt.Mutex$default(r0, r4, r6)     // Catch: java.lang.Throwable -> La6
                com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4$1$1$1 r6 = new com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4$1$1$1     // Catch: java.lang.Throwable -> La6
                r1 = r6
                r6.<init>()     // Catch: java.lang.Throwable -> La6
                r3.element = r6     // Catch: java.lang.Throwable -> La6
                java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> La6
                r5.addObserver(r1)     // Catch: java.lang.Throwable -> La6
                java.lang.Object r1 = r11.getResult()     // Catch: java.lang.Throwable -> La6
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> La6
                if (r1 != r0) goto L8b
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r14)     // Catch: java.lang.Throwable -> La6
            L8b:
                if (r1 != r2) goto L8e
                return r2
            L8e:
                T r1 = r8.element
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                if (r1 == 0) goto L98
                r0 = 0
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r0, r4, r0)
            L98:
                T r1 = r3.element
                androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
                if (r1 == 0) goto La3
                androidx.lifecycle.Lifecycle r0 = r14.$this_repeatOnLifecycle
                r0.removeObserver(r1)
            La3:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            La6:
                r2 = move-exception
            La7:
                T r1 = r8.element
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                if (r1 == 0) goto Lb1
                r0 = 0
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r0, r4, r0)
            Lb1:
                T r1 = r3.element
                androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
                if (r1 == 0) goto Lbc
                androidx.lifecycle.Lifecycle r0 = r14.$this_repeatOnLifecycle
                r0.removeObserver(r1)
            Lbc:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.extension.CoroutineExtensionKt$repeatOnLifecycle$4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
