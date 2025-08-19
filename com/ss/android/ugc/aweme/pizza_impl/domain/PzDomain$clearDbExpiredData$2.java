package com.ss.android.ugc.aweme.pizza_impl.domain;

import O.O;
import X.C0UMM;
import X.C1790350wa6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain$clearDbExpiredData$2", f = "PzDomain.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class PzDomain$clearDbExpiredData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public int label;
    public final /* synthetic */ PzDomain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzDomain$clearDbExpiredData$2(PzDomain pzDomain, Continuation<? super PzDomain$clearDbExpiredData$2> continuation) {
        super(2, continuation);
        this.this$0 = pzDomain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzDomain$clearDbExpiredData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        int iLIZLLL;
        long jLJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PzDomain pzDomain = this.this$0;
            try {
                pzDomain.LJ(new C0UMM() { // from class: X.0UMN
                });
                C1790350wa6 c1790350wa6 = pzDomain.LIZIZ;
                if (c1790350wa6 != null) {
                    iLIZLLL = c1790350wa6.LIZLLL();
                    jLJ = c1790350wa6.LJ();
                } else {
                    iLIZLLL = 1000;
                    jLJ = 1296000;
                }
                pzDomain.LIZJ().LIZ(iLIZLLL, jLJ);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.dom.PzDomain$clearDbExpiredData$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            PzDomain pzDomain2 = this.this$0;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, O.C("PzDomain-", pzDomain2.LIZ, "#clearDbExpiredData"));
            }
            return Result.m1865boximpl(objCreateFailure);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
