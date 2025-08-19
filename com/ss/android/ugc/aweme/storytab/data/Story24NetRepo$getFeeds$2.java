package com.ss.android.ugc.aweme.storytab.data;

import X.C972660bJF;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.data.Story24NetRepo$getFeeds$2", f = "Story24Api.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class Story24NetRepo$getFeeds$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Story24FeedListResp>>, Object> {
    public final /* synthetic */ C972660bJF $param;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story24NetRepo$getFeeds$2(C972660bJF c972660bJF, Continuation<? super Story24NetRepo$getFeeds$2> continuation) {
        super(2, continuation);
        this.$param = c972660bJF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Story24NetRepo$getFeeds$2(this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Story24FeedListResp>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Story24FeedListResp>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Story24FeedListResp>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C972660bJF c972660bJF = this.$param;
                Story24NetRepo story24NetRepo = Story24NetRepo.LIZ;
                Story24Api story24Api = (Story24Api) Story24NetRepo.LIZIZ.getValue();
                Map<String, String> mapLJIILIIL = c972660bJF.LJIILIIL();
                this.label = 1;
                obj = story24Api.getFeeds(1073741824, mapLJIILIIL, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (Story24FeedListResp) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto6.dat.Story24NetRepo$getFeeds$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }
}
