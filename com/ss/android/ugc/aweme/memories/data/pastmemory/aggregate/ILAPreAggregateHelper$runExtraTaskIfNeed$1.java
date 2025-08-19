package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C09H0;
import android.content.Context;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1", f = "ILAPreAggregateHelper.kt", i = {}, l = {71, 75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAPreAggregateHelper$runExtraTaskIfNeed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAPreAggregateHelper$runExtraTaskIfNeed$1(Context context, Continuation<? super ILAPreAggregateHelper$runExtraTaskIfNeed$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ILAPreAggregateHelper$runExtraTaskIfNeed$1 iLAPreAggregateHelper$runExtraTaskIfNeed$1 = new ILAPreAggregateHelper$runExtraTaskIfNeed$1(this.$context, continuation);
        iLAPreAggregateHelper$runExtraTaskIfNeed$1.L$0 = obj;
        return iLAPreAggregateHelper$runExtraTaskIfNeed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$1", f = "ILAPreAggregateHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ILASDKInitializer.LIZ.LIZIZ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$2", f = "ILAPreAggregateHelper.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r1 = 1
                if (r0 == 0) goto L11
                if (r0 != r1) goto L72
                kotlin.ResultKt.throwOnFailure(r9)
            Le:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L11:
                kotlin.ResultKt.throwOnFailure(r9)
                com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper r0 = com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper.LIZ
                r8.label = r1
                androidx.lifecycle.ProcessLifecycleOwner$Companion r1 = androidx.lifecycle.ProcessLifecycleOwner.Companion
                androidx.lifecycle.LifecycleOwner r0 = r1.get()
                androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
                androidx.lifecycle.Lifecycle$State r0 = r0.getCurrentState()
                androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.STARTED
                int r0 = r0.compareTo(r4)
                if (r0 < 0) goto L33
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
            L30:
                if (r1 != r2) goto Le
                return r2
            L33:
                androidx.lifecycle.LifecycleOwner r0 = r1.get()
                androidx.lifecycle.Lifecycle r3 = r0.getLifecycle()
                kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
                kotlinx.coroutines.MainCoroutineDispatcher r6 = r0.getImmediate()
                kotlin.coroutines.CoroutineContext r0 = r8.getContext()
                boolean r5 = r6.isDispatchNeeded(r0)
                if (r5 != 0) goto L62
                androidx.lifecycle.Lifecycle$State r1 = r3.getCurrentState()
                androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.DESTROYED
                if (r1 == r0) goto L7a
                androidx.lifecycle.Lifecycle$State r0 = r3.getCurrentState()
                int r0 = r0.compareTo(r4)
                if (r0 < 0) goto L62
            L5f:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                goto L30
            L62:
                com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$ensureStart$$inlined$withStarted$1 r7 = new com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$ensureStart$$inlined$withStarted$1
                r7.<init>()
                java.lang.Object r1 = androidx.lifecycle.WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(r3, r4, r5, r6, r7, r8)
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 != r0) goto L5f
                goto L30
            L72:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L7a:
                androidx.lifecycle.LifecycleDestroyedException r0 = new androidx.lifecycle.LifecycleDestroyedException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(null), 3, null);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ILASDKInitializer.LIZ.getClass();
        SharedFlow sharedFlowLIZ = ILASDKInitializer.LIZ();
        C09H0 c09h0 = new C09H0(this.$context);
        this.label = 2;
        if (sharedFlowLIZ.collect(c09h0, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }
}
