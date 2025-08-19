package com.ss.android.ugc.aweme.account.lego;

import X.C0VE7;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$startFetchGroupTrust$1", f = "FetchIntegratedLoginDataTask.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FetchIntegratedLoginDataTask$startFetchGroupTrust$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TrustUserResponseModel>>, Object> {
    public final /* synthetic */ List<C0VE7> $shareData;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchIntegratedLoginDataTask$startFetchGroupTrust$1(List<C0VE7> list, Continuation<? super FetchIntegratedLoginDataTask$startFetchGroupTrust$1> continuation) {
        super(2, continuation);
        this.$shareData = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FetchIntegratedLoginDataTask$startFetchGroupTrust$1(this.$shareData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TrustUserResponseModel>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TrustUserResponseModel>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TrustUserResponseModel>> continuation) {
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
            AccountLog.LIZJ("IntegratedFetchTask", "fetch group trust data");
            LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.Companion.get();
            List<C0VE7> list = this.$shareData;
            this.label = 1;
            obj = AccountIntegratedLoginUtils.LIZLLL(lifecycleOwner, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
