package com.ss.android.ugc.aweme.account.utils;

import X.C0QXC;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils$prefetchPhoneOneKeyLoginParam$1", f = "AccountPhoneValidateLoginUtils.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AccountPhoneValidateLoginUtils$prefetchPhoneOneKeyLoginParam$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AccountPhoneValidateLoginUtils$prefetchPhoneOneKeyLoginParam$1(Continuation<? super AccountPhoneValidateLoginUtils$prefetchPhoneOneKeyLoginParam$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountPhoneValidateLoginUtils$prefetchPhoneOneKeyLoginParam$1(continuation);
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
            AccountPhoneValidateLoginUtils accountPhoneValidateLoginUtils = AccountPhoneValidateLoginUtils.LIZ;
            this.label = 1;
            obj = accountPhoneValidateLoginUtils.LIZ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AccountPhoneValidateLoginUtils.LIZIZ = (C0QXC) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchPhoneOneKeyLoginParam result: ");
        sb.append(AccountPhoneValidateLoginUtils.LIZIZ);
        AccountLog.LIZJ("AccountValidateLoginUtils", StringBuilderCache.release(sb));
        AccountPhoneValidateLoginUtils.LIZJ.set(false);
        return Unit.INSTANCE;
    }
}
