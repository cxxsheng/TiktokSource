package com.ss.android.ugc.aweme.account.lego;

import X.C0VE7;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$refreshShareInfoTask$1", f = "FetchIntegratedLoginDataTask.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FetchIntegratedLoginDataTask$refreshShareInfoTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C0VE7>>, Object> {
    public int label;

    public FetchIntegratedLoginDataTask$refreshShareInfoTask$1(Continuation<? super FetchIntegratedLoginDataTask$refreshShareInfoTask$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FetchIntegratedLoginDataTask$refreshShareInfoTask$1(continuation);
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
            FetchIntegratedLoginDataTask.i++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch share data, from refreshShareInfoTask, refresh count ");
            sb.append(FetchIntegratedLoginDataTask.i);
            AccountLog.LIZJ("IntegratedFetchTask", StringBuilderCache.release(sb));
            LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.Companion.get();
            AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(307);
            this.label = 1;
            obj = AccountIntegratedLoginUtils.LIZIZ(lifecycleOwner, false, null, aFLambdaS317S0000000_19, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
