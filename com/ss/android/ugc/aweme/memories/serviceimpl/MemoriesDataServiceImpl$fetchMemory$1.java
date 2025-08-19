package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.AbstractC1387470m6I;
import X.C0MDU;
import X.C1101130eeS;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.android.HandlerDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$fetchMemory$1", f = "MemoriesDataServiceImpl.kt", i = {}, l = {218, 219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MemoriesDataServiceImpl$fetchMemory$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ WeakReference<IMemoryLoadCallback> $callbackRef;
    public final /* synthetic */ int $fetchCount;
    public final /* synthetic */ boolean $fromInit;
    public final /* synthetic */ C1101130eeS $serviceStatus;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesDataServiceImpl$fetchMemory$1(C1101130eeS c1101130eeS, int i, WeakReference<IMemoryLoadCallback> weakReference, boolean z, Continuation<? super MemoriesDataServiceImpl$fetchMemory$1> continuation) {
        super(2, continuation);
        this.$serviceStatus = c1101130eeS;
        this.$fetchCount = i;
        this.$callbackRef = weakReference;
        this.$fromInit = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesDataServiceImpl$fetchMemory$1(this.$serviceStatus, this.$fetchCount, this.$callbackRef, this.$fromInit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            AbstractC1387470m6I abstractC1387470m6I = this.$serviceStatus.LIZIZ;
            int i2 = this.$fetchCount;
            this.label = 1;
            objLIZLLL = abstractC1387470m6I.LIZLLL(i2, this);
            if (objLIZLLL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HandlerDispatcher handlerDispatcher = C0MDU.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$serviceStatus, (Pair) objLIZLLL, this.$callbackRef, this.$fromInit, null);
        this.label = 2;
        if (BuildersKt.withContext(handlerDispatcher, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$fetchMemory$1$1", f = "MemoriesDataServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesDataServiceImpl$fetchMemory$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ WeakReference<IMemoryLoadCallback> $callbackRef;
        public final /* synthetic */ boolean $fromInit;
        public final /* synthetic */ Pair<Integer, List<Memory>> $result;
        public final /* synthetic */ C1101130eeS $serviceStatus;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C1101130eeS c1101130eeS, Pair<Integer, ? extends List<? extends Memory>> pair, WeakReference<IMemoryLoadCallback> weakReference, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$serviceStatus = c1101130eeS;
            this.$result = pair;
            this.$callbackRef = weakReference;
            this.$fromInit = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$serviceStatus, this.$result, this.$callbackRef, this.$fromInit, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IMemoryLoadCallback iMemoryLoadCallback;
            IMemoryLoadCallback iMemoryLoadCallback2;
            IMemoryLoadCallback iMemoryLoadCallback3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                this.$serviceStatus.LIZJ = false;
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    if (this.$result.getFirst().intValue() != 0 && this.$result.getFirst().intValue() != 1) {
                        WeakReference<IMemoryLoadCallback> weakReference = this.$callbackRef;
                        if (weakReference != null && (iMemoryLoadCallback3 = weakReference.get()) != null) {
                            iMemoryLoadCallback3.onError(new Throwable("fetchMemories error"));
                        }
                    } else {
                        if (this.$result.getSecond().isEmpty()) {
                            WeakReference<IMemoryLoadCallback> weakReference2 = this.$callbackRef;
                            if (weakReference2 != null && (iMemoryLoadCallback2 = weakReference2.get()) != null) {
                                iMemoryLoadCallback2.onEmpty();
                            }
                        } else {
                            WeakReference<IMemoryLoadCallback> weakReference3 = this.$callbackRef;
                            if (weakReference3 != null && (iMemoryLoadCallback = weakReference3.get()) != null) {
                                iMemoryLoadCallback.onResult(this.$result.getSecond());
                            }
                        }
                        List<Aweme> list = MemoriesDataCenter.LIZ;
                        MemoriesDataCenter.LIZ(this.$result.getSecond(), this.$fromInit);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
