package com.ss.android.ecom.pigeon.user.http;

import X.C1099700ec9;
import com.ss.android.ecom.pigeon.user.dto.UserInfo;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.user.http.UserApiCenter$getUserInfo$2", f = "UserApiCenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class UserApiCenter$getUserInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1099700ec9<UserInfo>>, Object> {
    public final /* synthetic */ String $pigeonBizType;
    public int label;
    public final /* synthetic */ UserApiCenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserApiCenter$getUserInfo$2(UserApiCenter userApiCenter, String str, Continuation<? super UserApiCenter$getUserInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = userApiCenter;
        this.$pigeonBizType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserApiCenter$getUserInfo$2(this.this$0, this.$pigeonBizType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1099700ec9<UserInfo>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            UserApiCenter userApiCenter = this.this$0;
            return userApiCenter.LIZJ(userApiCenter.LIZLLL.LIZJ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", this.$pigeonBizType))).LIZ(AFLambdaS383S0000000_25.get$arr$(253));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
