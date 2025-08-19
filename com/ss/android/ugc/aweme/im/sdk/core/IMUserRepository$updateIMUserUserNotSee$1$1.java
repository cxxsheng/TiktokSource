package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FF8;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS10S1001000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$updateIMUserUserNotSee$1$1", f = "IMUserRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$updateIMUserUserNotSee$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $blockStatus;
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ String $secUid;
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserRepository$updateIMUserUserNotSee$1$1(String str, String str2, int i, String str3, Continuation<? super IMUserRepository$updateIMUserUserNotSee$1$1> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.$secUid = str2;
        this.$blockStatus = i;
        this.$currentUid = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$updateIMUserUserNotSee$1$1(this.$uid, this.$secUid, this.$blockStatus, this.$currentUid, continuation);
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
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = this.$uid;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            String str = this.$secUid;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZIZ = str;
            userRequestParam.LJFF = true;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "IMUserRepository-updateIMUserUserNotSee";
            IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS10S1001000_4(this.$blockStatus, this.$currentUid, 0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
