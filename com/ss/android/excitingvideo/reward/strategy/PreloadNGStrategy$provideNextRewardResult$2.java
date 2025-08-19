package com.ss.android.excitingvideo.reward.strategy;

import X.C18O4;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$2", f = "PreloadNGStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PreloadNGStrategy$provideNextRewardResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public final /* synthetic */ INextRewardListener.ResultParams $result;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PreloadNGStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadNGStrategy$provideNextRewardResult$2(PreloadNGStrategy preloadNGStrategy, INextRewardListener.ResultParams resultParams, Continuation<? super PreloadNGStrategy$provideNextRewardResult$2> continuation) {
        super(2, continuation);
        this.this$0 = preloadNGStrategy;
        this.$result = resultParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreloadNGStrategy$provideNextRewardResult$2 preloadNGStrategy$provideNextRewardResult$2 = new PreloadNGStrategy$provideNextRewardResult$2(this.this$0, this.$result, continuation);
        preloadNGStrategy$provideNextRewardResult$2.L$0 = obj;
        return preloadNGStrategy$provideNextRewardResult$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$2$1", f = "PreloadNGStrategy.kt", i = {}, l = {21}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.excitingvideo.reward.strategy.PreloadNGStrategy$provideNextRewardResult$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ INextRewardListener.ResultParams $result;
        public int label;
        public final /* synthetic */ PreloadNGStrategy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PreloadNGStrategy preloadNGStrategy, INextRewardListener.ResultParams resultParams, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = preloadNGStrategy;
            this.$result = resultParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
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
                PreloadNGStrategy preloadNGStrategy = this.this$0;
                C18O4 c18o4 = new C18O4(this.$result.LJ, null, 0, 2);
                this.label = 1;
                if (preloadNGStrategy.LIZLLL(c18o4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.this$0, this.$result, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
