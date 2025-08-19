package com.ss.android.ugc.aweme.challenge.utils;

import X.C1338930kq0;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApiUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.utils.ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1", f = "ChallengeRecordUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1 extends SuspendLambda implements Function1<Continuation<? super ChallengeDetail>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $cid;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ C1338930kq0 $requestParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1(C1338930kq0 c1338930kq0, String str, Activity activity, String str2, Continuation<? super ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1> continuation) {
        super(1, continuation);
        this.$requestParams = c1338930kq0;
        this.$cid = str;
        this.$activity = activity;
        this.$enterFrom = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1(this.$requestParams, this.$cid, this.$activity, this.$enterFrom, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ChallengeDetail> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                objCreateFailure = ChallengeApiUtils.LIZIZ(this.$requestParams);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.ut.ChallengeRecordUtils$performOpenRecordWithChallenge$challengeDetail$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String str = this.$cid;
            Activity activity = this.$activity;
            String str2 = this.$enterFrom;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                LogLevel logLevel = LogLevel.VERBOSE;
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "ChallengeDetail: " + ("performOpenRecordWithChallenge queryChallenge " + str + ' ' + activity + ' ' + str2));
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return null;
            }
            return objCreateFailure;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
