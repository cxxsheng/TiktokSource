package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import X.C0VE7;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod$getShareInfoTask$1", f = "IntegratedLoginMethod.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class IntegratedLoginMethod$getShareInfoTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C0VE7>>, Object> {
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ IntegratedLoginMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegratedLoginMethod$getShareInfoTask$1(IntegratedLoginMethod integratedLoginMethod, LifecycleOwner lifecycleOwner, Continuation<? super IntegratedLoginMethod$getShareInfoTask$1> continuation) {
        super(2, continuation);
        this.this$0 = integratedLoginMethod;
        this.$lifecycleOwner = lifecycleOwner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IntegratedLoginMethod$getShareInfoTask$1 integratedLoginMethod$getShareInfoTask$1 = new IntegratedLoginMethod$getShareInfoTask$1(this.this$0, this.$lifecycleOwner, continuation);
        integratedLoginMethod$getShareInfoTask$1.L$0 = obj;
        return integratedLoginMethod$getShareInfoTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C0VE7>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C0VE7>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C0VE7>> continuation) {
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.this$0.LIZLLL() && ((Number) AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ.getValue()).intValue() == 1) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
            ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(coroutineScope, this.this$0, 14);
            this.label = 1;
            obj = AccountIntegratedLoginUtils.LIZIZ(lifecycleOwner, true, null, aLambdaS544S0200000_19, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
