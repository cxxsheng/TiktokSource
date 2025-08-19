package com.ss.android.ecom.pigeon;

import X.C1099700ec9;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$loginPigeon$userInfoContainer$1", f = "BasePigeonSDKClient.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasePigeonSDKClient$loginPigeon$userInfoContainer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1099700ec9<UserLoginResult>>, Object> {
    public final /* synthetic */ Deferred<C1099700ec9<UserLoginResult>> $userInfoTask;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePigeonSDKClient$loginPigeon$userInfoContainer$1(Deferred<C1099700ec9<UserLoginResult>> deferred, Continuation<? super BasePigeonSDKClient$loginPigeon$userInfoContainer$1> continuation) {
        super(2, continuation);
        this.$userInfoTask = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePigeonSDKClient$loginPigeon$userInfoContainer$1(this.$userInfoTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1099700ec9<UserLoginResult>> continuation) {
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
            Deferred<C1099700ec9<UserLoginResult>> deferred = this.$userInfoTask;
            this.label = 1;
            obj = deferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
