package com.ss.android.ugc.aweme.challenge.record;

import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Reflection;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.record.ChallengeRecordManager$externalService$1", f = "ChallengeRecordManager.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChallengeRecordManager$externalService$1 extends SuspendLambda implements Function1<Continuation<? super IExternalService>, Object> {
    public int label;

    public ChallengeRecordManager$externalService$1(Continuation<? super ChallengeRecordManager$externalService$1> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChallengeRecordManager$externalService$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super IExternalService> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objLJIILJJIL;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLJIILJJIL = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9((AsyncService) IExternalService.Companion.asyncSpi(null), 111);
            this.label = 1;
            objLJIILJJIL = CoroutinesUtilsKt.LJIILJJIL(this, aLambdaS893S0100000_9);
            if (objLJIILJJIL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLJIILJJIL);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AsyncService ");
            sb.append(Reflection.getOrCreateKotlinClass(IExternalService.class).getQualifiedName());
            String strRelease = StringBuilderCache.release(sb);
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "CategoryServices: " + strRelease);
        }
        if (Result.m1872isFailureimpl(objLJIILJJIL)) {
            return null;
        }
        return objLJIILJJIL;
    }
}
