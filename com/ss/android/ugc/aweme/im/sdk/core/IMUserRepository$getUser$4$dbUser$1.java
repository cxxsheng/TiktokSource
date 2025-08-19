package com.ss.android.ugc.aweme.im.sdk.core;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$getUser$4$dbUser$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$getUser$4$dbUser$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IMUser>, Object> {
    public final /* synthetic */ UserRequestParam $p;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$getUser$4$dbUser$1(UserRequestParam userRequestParam, Continuation<? super IMUserRepository$getUser$4$dbUser$1> continuation) {
        super(2, continuation);
        this.$p = userRequestParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$getUser$4$dbUser$1(this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IMUser> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            UserRequestParam userRequestParam = this.$p;
            String str = userRequestParam.LIZ;
            String str2 = userRequestParam.LIZIZ;
            String str3 = userRequestParam.LJ;
            boolean z = userRequestParam.LJFF;
            iMUserRepository.getClass();
            return IMUserRepository.LJJIJIL(str, str2, str3, z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
