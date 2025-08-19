package com.ss.android.ugc.aweme.challenge.ui.utils;

import android.app.Activity;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils$Companion$gotoRecord$result$2", f = "CommerceChallengeUtils.kt", i = {}, l = {488}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CommerceChallengeUtils$Companion$gotoRecord$result$2 extends SuspendLambda implements Function1<Continuation<? super RecordConfig.Builder>, Object> {
    public final /* synthetic */ Activity $ameActivity;
    public final /* synthetic */ Challenge $challenge;
    public final /* synthetic */ String $enterFrom;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceChallengeUtils$Companion$gotoRecord$result$2(Activity activity, Challenge challenge, String str, Continuation<? super CommerceChallengeUtils$Companion$gotoRecord$result$2> continuation) {
        super(1, continuation);
        this.$ameActivity = activity;
        this.$challenge = challenge;
        this.$enterFrom = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CommerceChallengeUtils$Companion$gotoRecord$result$2(this.$ameActivity, this.$challenge, this.$enterFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super RecordConfig.Builder> continuation) {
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
            ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9((AsyncService) IExternalService.Companion.asyncSpi(null), 115);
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
            objLJIILJJIL = null;
        }
        IExternalService iExternalService = (IExternalService) objLJIILJJIL;
        if (iExternalService == null) {
            return null;
        }
        CommerceChallengeUtils.Companion companion = CommerceChallengeUtils.LIZ;
        Activity activity = this.$ameActivity;
        Challenge challenge = this.$challenge;
        String str = this.$enterFrom;
        companion.getClass();
        return CommerceChallengeUtils.Companion.LIZIZ(iExternalService, activity, challenge, str);
    }
}
