package com.ss.android.ugc.aweme.usercenter;

import X.C2396831IlS;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.UserCenterLaunchInitializer$initUserCenter$1", f = "UserCenterLaunchInitializer.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8, MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserCenterLaunchInitializer$initUserCenter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public UserCenterLaunchInitializer$initUserCenter$1(Continuation<? super UserCenterLaunchInitializer$initUserCenter$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserCenterLaunchInitializer$initUserCenter$1(continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            long jLIZLLL = UserCenterConfigDowngradeSettings.LIZ().LIZLLL();
            this.label = 1;
            if (DelayKt.delay(jLIZLLL, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2396831IlS c2396831IlS = C2396831IlS.LIZIZ;
        this.label = 2;
        if (c2396831IlS.LJIIIIZZ(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
