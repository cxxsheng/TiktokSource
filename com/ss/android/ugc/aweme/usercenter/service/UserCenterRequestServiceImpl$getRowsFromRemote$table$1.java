package com.ss.android.ugc.aweme.usercenter.service;

import X.C379630Enm;
import X.C379670Enq;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserCenterRequestServiceImpl$getRowsFromRemote$table$1", f = "UserCenterRequestServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserCenterRequestServiceImpl$getRowsFromRemote$table$1 extends SuspendLambda implements Function1<Continuation<? super UserCenterResponse<List<? extends C379630Enm>>>, Object> {
    public int label;

    public UserCenterRequestServiceImpl$getRowsFromRemote$table$1(Continuation<? super UserCenterRequestServiceImpl$getRowsFromRemote$table$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserCenterRequestServiceImpl$getRowsFromRemote$table$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super UserCenterResponse<List<? extends C379630Enm>>> continuation) {
        return invoke2((Continuation<? super UserCenterResponse<List<C379630Enm>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super UserCenterResponse<List<C379630Enm>>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            RuntimeException runtimeException = new RuntimeException("table error");
            c379670Enq.getClass();
            return C379670Enq.LIZ(runtimeException);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
