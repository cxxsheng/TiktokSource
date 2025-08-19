package com.ss.android.ugc.aweme.im.sdk.core;

import X.C1848800y6N;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$fetchUserAndUpdateAsync$4", f = "IMUserRepository.kt", i = {}, l = {1570}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserRepository$fetchUserAndUpdateAsync$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<IMUser, Unit> $callback;
    public final /* synthetic */ String $currentUid;
    public final /* synthetic */ boolean $isMainThread;
    public final /* synthetic */ UserRequestParam $p;
    public final /* synthetic */ long $startTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMUserRepository$fetchUserAndUpdateAsync$4(Function1<? super IMUser, Unit> function1, UserRequestParam userRequestParam, boolean z, long j, String str, Continuation<? super IMUserRepository$fetchUserAndUpdateAsync$4> continuation) {
        super(2, continuation);
        this.$callback = function1;
        this.$p = userRequestParam;
        this.$isMainThread = z;
        this.$startTime = j;
        this.$currentUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserRepository$fetchUserAndUpdateAsync$4(this.$callback, this.$p, this.$isMainThread, this.$startTime, this.$currentUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            IMUserRepository.LIZ.getClass();
            CoroutineContext coroutineContextLJJIIJ = IMUserRepository.LJJIIJ(false);
            IMUserRepository$fetchUserAndUpdateAsync$4$netUser$1 iMUserRepository$fetchUserAndUpdateAsync$4$netUser$1 = new IMUserRepository$fetchUserAndUpdateAsync$4$netUser$1(this.$p, this.$currentUid, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextLJJIIJ, iMUserRepository$fetchUserAndUpdateAsync$4$netUser$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        Function1<IMUser, Unit> function1 = this.$callback;
        UserRequestParam userRequestParam = this.$p;
        String str = userRequestParam.LJ;
        UserRequestParam.Scene scene = userRequestParam.LJI;
        boolean z3 = this.$isMainThread;
        if (obj != null) {
            i = 1;
        } else {
            i = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
        if (function1 != 0) {
            function1.invoke(obj);
        }
        String str2 = C1848800y6N.LIZ;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        if (function1 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1848800y6N.LLIIIL(z, str, scene, "net", false, z3, jCurrentTimeMillis, z2, 1, i);
        return Unit.INSTANCE;
    }
}
