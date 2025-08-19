package com.ss.android.ugc.aweme.account.lego;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$startFetch$1", f = "FetchIntegratedLoginDataTask.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FetchIntegratedLoginDataTask$startFetch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TrustedEnvFragmentConfig>>, Object> {
    public final /* synthetic */ boolean $isFromSwitchAccount;
    public final /* synthetic */ List<String> $trustUserFilterList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchIntegratedLoginDataTask$startFetch$1(boolean z, List<String> list, Continuation<? super FetchIntegratedLoginDataTask$startFetch$1> continuation) {
        super(2, continuation);
        this.$isFromSwitchAccount = z;
        this.$trustUserFilterList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FetchIntegratedLoginDataTask$startFetch$1(this.$isFromSwitchAccount, this.$trustUserFilterList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TrustedEnvFragmentConfig>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TrustedEnvFragmentConfig>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TrustedEnvFragmentConfig>> continuation) {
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
            AccountLog.LIZJ("IntegratedFetchTask", "fetch trust data");
            LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.Companion.get();
            boolean z = this.$isFromSwitchAccount;
            List<String> list = this.$trustUserFilterList;
            AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(308);
            this.label = 1;
            obj = AccountIntegratedLoginUtils.LJ(lifecycleOwner, z, list, aFLambdaS317S0000000_19, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
