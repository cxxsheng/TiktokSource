package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage;

import X.C1201420hGD;
import X.C1201600hGV;
import X.C439001gX;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.SearchAiFeedMiddleViewModel$fetRS$1$data$1", f = "SearchAiFeedMiddleViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class SearchAiFeedMiddleViewModel$fetRS$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C439001gX>, Object> {
    public int label;
    public final /* synthetic */ C1201600hGV this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiFeedMiddleViewModel$fetRS$1$data$1(C1201600hGV c1201600hGV, Continuation<? super SearchAiFeedMiddleViewModel$fetRS$1$data$1> continuation) {
        super(2, continuation);
        this.this$0 = c1201600hGV;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiFeedMiddleViewModel$fetRS$1$data$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C439001gX> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FeedPauseFeedInfo feedPauseFeedInfo;
        String strLIZ;
        String strLIZJ;
        Integer numLJFF;
        Integer numLIZLLL;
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
                C1201420hGD c1201420hGD = this.this$0.a;
                if (c1201420hGD != null) {
                    feedPauseFeedInfo = c1201420hGD.LJ;
                } else {
                    feedPauseFeedInfo = null;
                }
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                if (feedPauseFeedInfo != null) {
                    strLIZ = feedPauseFeedInfo.LIZ();
                } else {
                    strLIZ = null;
                }
                if (feedPauseFeedInfo != null) {
                    strLIZJ = feedPauseFeedInfo.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (feedPauseFeedInfo != null) {
                    numLJFF = feedPauseFeedInfo.LJFF();
                } else {
                    numLJFF = null;
                }
                if (feedPauseFeedInfo == null) {
                    numLIZLLL = null;
                } else {
                    numLIZLLL = feedPauseFeedInfo.LIZLLL();
                }
                this.label = 1;
                obj = realApiLIZ.getAiFeedRS(strLIZ, strLIZJ, "feed_pause_bar", numLJFF, numLIZLLL, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (C439001gX) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.SearchAiFeedMiddleViewModel$fetRS$1$data$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
