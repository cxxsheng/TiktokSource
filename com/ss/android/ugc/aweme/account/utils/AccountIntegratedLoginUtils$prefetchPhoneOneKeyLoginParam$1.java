package com.ss.android.ugc.aweme.account.utils;

import X.C778530UZc;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils$prefetchPhoneOneKeyLoginParam$1", f = "AccountIntegratedLoginUtils.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AccountIntegratedLoginUtils$prefetchPhoneOneKeyLoginParam$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AccountIntegratedLoginUtils$prefetchPhoneOneKeyLoginParam$1(Continuation<? super AccountIntegratedLoginUtils$prefetchPhoneOneKeyLoginParam$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountIntegratedLoginUtils$prefetchPhoneOneKeyLoginParam$1(continuation);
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
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            GlobalScope globalScope = GlobalScope.INSTANCE;
            BuildersKt__Builders_commonKt.launch$default(globalScope, null, null, new AccountIntegratedLoginUtils$getPhoneOneKeyLoginInfo$2$1(BuildersKt__Builders_commonKt.async$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AccountIntegratedLoginUtils$getPhoneOneKeyLoginInfo$2$getAuthJob$1(null), 2, null), BuildersKt__Builders_commonKt.async$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AccountIntegratedLoginUtils$getPhoneOneKeyLoginInfo$2$getValidateTokenJob$1(null), 2, null), cancellableContinuationImpl, null), 3, null);
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AccountIntegratedLoginUtils.LIZIZ = (C778530UZc) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchPhoneOneKeyLoginParam, integratedLoginPhoneOneKeyParam is ");
        sb.append(AccountIntegratedLoginUtils.LIZIZ);
        AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb));
        AccountIntegratedLoginUtils.LIZJ.set(false);
        return Unit.INSTANCE;
    }
}
