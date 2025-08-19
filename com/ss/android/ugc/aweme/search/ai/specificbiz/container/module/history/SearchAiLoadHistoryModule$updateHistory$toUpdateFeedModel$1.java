package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import X.C1189260gwb;
import X.C1200180hED;
import X.C898510Z6o;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule$updateHistory$toUpdateFeedModel$1", f = "SearchAiLoadHistoryModule.kt", i = {}, l = {620}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class SearchAiLoadHistoryModule$updateHistory$toUpdateFeedModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C898510Z6o>, Object> {
    public final /* synthetic */ long $tsNow;
    public int label;
    public final /* synthetic */ SearchAiLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLoadHistoryModule$updateHistory$toUpdateFeedModel$1(long j, SearchAiLoadHistoryModule searchAiLoadHistoryModule, Continuation<? super SearchAiLoadHistoryModule$updateHistory$toUpdateFeedModel$1> continuation) {
        super(2, continuation);
        this.$tsNow = j;
        this.this$0 = searchAiLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiLoadHistoryModule$updateHistory$toUpdateFeedModel$1(this.$tsNow, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C898510Z6o> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                long j = this.$tsNow;
                if (C1189260gwb.LIZ) {
                    i = 1;
                } else {
                    i = 0;
                }
                this.label = 1;
                obj = C1200180hED.LIZ(realApiLIZ, j, j, i, null, null, null, this, 1016);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (C898510Z6o) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.hi.SearchAiLoadHistoryModule$updateHistory$toUpdateFeedModel$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            SearchAiLoadHistoryModule searchAiLoadHistoryModule = this.this$0;
            String strValueOf = String.valueOf(e.getMessage());
            searchAiLoadHistoryModule.getClass();
            SearchAiLoadHistoryModule.O0(0, strValueOf);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
