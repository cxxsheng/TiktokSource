package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$getTrustDataTask$1", f = "IntegratedLoginMethod.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class IntegratedLoginMethod$getTrustDataTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TrustedEnvFragmentConfig>>, Object> {
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ IntegratedLoginMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedLoginMethod$getTrustDataTask$1(IntegratedLoginMethod integratedLoginMethod, LifecycleOwner lifecycleOwner, Continuation<? super IntegratedLoginMethod$getTrustDataTask$1> continuation) {
        super(2, continuation);
        this.this$0 = integratedLoginMethod;
        this.$lifecycleOwner = lifecycleOwner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IntegratedLoginMethod$getTrustDataTask$1 integratedLoginMethod$getTrustDataTask$1 = new IntegratedLoginMethod$getTrustDataTask$1(this.this$0, this.$lifecycleOwner, continuation);
        integratedLoginMethod$getTrustDataTask$1.L$0 = obj;
        return integratedLoginMethod$getTrustDataTask$1;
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
        List listEmptyList;
        Bundle extras;
        ArrayList<String> stringArrayList;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!this.this$0.LIZLLL() || !AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ() || (extras = this.this$0.LIZ.getIntent().getExtras()) == null || (stringArrayList = extras.getStringArrayList("trust_user_filter_list")) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(stringArrayList)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            boolean zLIZLLL = this.this$0.LIZLLL();
            ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(coroutineScope, this.this$0, 15);
            this.label = 1;
            obj = AccountIntegratedLoginUtils.LJ(lifecycleOwner, zLIZLLL, listEmptyList, aLambdaS544S0200000_19, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
