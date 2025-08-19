package com.ss.android.ugc.aweme.detect;

import X.C1G59;
import X.C549030LYk;
import X.C558760Lp1;
import X.InterfaceC549040LYl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$detectImage$1", f = "DetectServiceImpl.kt", i = {0}, l = {195, 215}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class DetectServiceImpl$detectImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC549040LYl $callback;
    public final /* synthetic */ C549030LYk $detectConfig;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ DetectServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectServiceImpl$detectImage$1(DetectServiceImpl detectServiceImpl, C549030LYk c549030LYk, InterfaceC549040LYl interfaceC549040LYl, Continuation<? super DetectServiceImpl$detectImage$1> continuation) {
        super(2, continuation);
        this.this$0 = detectServiceImpl;
        this.$detectConfig = c549030LYk;
        this.$callback = interfaceC549040LYl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DetectServiceImpl$detectImage$1 detectServiceImpl$detectImage$1 = new DetectServiceImpl$detectImage$1(this.this$0, this.$detectConfig, this.$callback, continuation);
        detectServiceImpl$detectImage$1.L$0 = obj;
        return detectServiceImpl$detectImage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        CoroutineScope coroutineScope;
        DetectServiceImpl detectServiceImpl;
        C549030LYk c549030LYk;
        InterfaceC549040LYl interfaceC549040LYl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.detect.DetectServiceImpl$detectImage$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC549040LYl = (InterfaceC549040LYl) this.L$3;
            c549030LYk = (C549030LYk) this.L$2;
            detectServiceImpl = (DetectServiceImpl) this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            detectServiceImpl = this.this$0;
            c549030LYk = this.$detectConfig;
            interfaceC549040LYl = this.$callback;
            Job andSet = detectServiceImpl.LIZJ.getAndSet(null);
            if (andSet != null) {
                this.L$0 = coroutineScope;
                this.L$1 = detectServiceImpl;
                this.L$2 = c549030LYk;
                this.L$3 = interfaceC549040LYl;
                this.label = 1;
                if (JobKt.cancelAndJoin(andSet, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new DetectServiceImpl$detectImage$1$1$job$1(detectServiceImpl, c549030LYk, interfaceC549040LYl, null), 3, null);
        jobLaunch$default.invokeOnCompletion(new ALambdaS486S0200000_13(detectServiceImpl, jobLaunch$default, 29));
        detectServiceImpl.LIZJ.set(jobLaunch$default);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        DetectServiceImpl detectServiceImpl2 = this.this$0;
        InterfaceC549040LYl interfaceC549040LYl2 = this.$callback;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C558760Lp1 c558760Lp1 = C558760Lp1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detectImage error, ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1G59.LJI(c558760Lp1, StringBuilderCache.release(sb));
            if (!detectServiceImpl2.LIZLLL) {
                DetectError detectError = DetectError.DETECT_EXCEPTION;
                this.L$0 = objCreateFailure;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                if (detectServiceImpl2.LJ(interfaceC549040LYl2, detectError, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
