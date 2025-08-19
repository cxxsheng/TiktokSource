package com.ss.android.ugc.aweme.closefriends.moment3.feed.data;

import X.C1405910ma2;
import X.C1405930ma4;
import X.C1405960ma7;
import X.InterfaceC1405540mZR;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.feed.data.MomentFeedRepository$fetchNextPage$1", f = "MomentFeedRepository.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MomentFeedRepository$fetchNextPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MomentFeedRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentFeedRepository$fetchNextPage$1(MomentFeedRepository momentFeedRepository, Continuation<? super MomentFeedRepository$fetchNextPage$1> continuation) {
        super(2, continuation);
        this.this$0 = momentFeedRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentFeedRepository$fetchNextPage$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer value;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            InterfaceC1405540mZR interfaceC1405540mZR = this.this$0.LIZIZ;
            this.label = 1;
            obj = interfaceC1405540mZR.LJIILL(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MomentFeedRepository momentFeedRepository = this.this$0;
        momentFeedRepository.getClass();
        obj.getClass();
        if (obj instanceof C1405930ma4) {
            value = 2;
        } else if (obj instanceof C1405910ma2) {
            if (!momentFeedRepository.LIZIZ.isFinished()) {
                i2 = -1;
            }
            value = Integer.valueOf(i2);
        } else if ((obj instanceof C1405960ma7) && momentFeedRepository.LIZIZ.isFinished()) {
            value = 1;
        } else {
            value = momentFeedRepository.LJFF.getValue();
        }
        if (!Intrinsics.areEqual(momentFeedRepository.LJFF.getValue(), value)) {
            momentFeedRepository.LJFF.postValue(value);
        }
        return Unit.INSTANCE;
    }
}
