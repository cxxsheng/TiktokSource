package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09I5;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$refresh$2", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageRepository$refresh$2 extends SuspendLambda implements Function2<C09I5<? extends BlockListResp>, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LVTheaterPageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageRepository$refresh$2(LVTheaterPageRepository lVTheaterPageRepository, Continuation<? super LVTheaterPageRepository$refresh$2> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTheaterPageRepository$refresh$2(this.this$0, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(C09I5<BlockListResp> c09i5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09i5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(C09I5<? extends BlockListResp> c09i5, Continuation<? super Unit> continuation) {
        return invoke2((C09I5<BlockListResp>) c09i5, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LJIIZILJ = false;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
