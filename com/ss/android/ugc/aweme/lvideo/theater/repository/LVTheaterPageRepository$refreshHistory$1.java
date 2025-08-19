package com.ss.android.ugc.aweme.lvideo.theater.repository;

import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refreshHistory$1", f = "LVTheaterPageRepository.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageRepository$refreshHistory$1 extends SuspendLambda implements Function2<BlockBeanInfo, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<BlockBeanInfo, Unit> $callback;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LVTheaterPageRepository$refreshHistory$1(Function1<? super BlockBeanInfo, Unit> function1, Continuation<? super LVTheaterPageRepository$refreshHistory$1> continuation) {
        super(2, continuation);
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageRepository$refreshHistory$1 lVTheaterPageRepository$refreshHistory$1 = new LVTheaterPageRepository$refreshHistory$1(this.$callback, continuation);
        lVTheaterPageRepository$refreshHistory$1.L$0 = obj;
        return lVTheaterPageRepository$refreshHistory$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(BlockBeanInfo blockBeanInfo, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(blockBeanInfo, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refreshHistory$1$1", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refreshHistory$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<BlockBeanInfo, Unit> $callback;
        public final /* synthetic */ BlockBeanInfo $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super BlockBeanInfo, Unit> function1, BlockBeanInfo blockBeanInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$result = blockBeanInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$result, continuation);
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
                this.$callback.invoke(this.$result);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
            BlockBeanInfo blockBeanInfo = (BlockBeanInfo) this.L$0;
            if (blockBeanInfo == null) {
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContext = CoroutineScopeKt.MainScope().getCoroutineContext();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, blockBeanInfo, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineContext, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
