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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.SearchAiLoadHistoryModule$fetchLatestData$2", f = "SearchAiLoadHistoryModule.kt", i = {}, l = {403}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class SearchAiLoadHistoryModule$fetchLatestData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C898510Z6o>, Object> {
    public final /* synthetic */ String $getHistoryScene;
    public final /* synthetic */ Ref.LongRef $tsNow;
    public final /* synthetic */ Ref.LongRef $tsOld;
    public int label;
    public final /* synthetic */ SearchAiLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiLoadHistoryModule$fetchLatestData$2(Ref.LongRef longRef, Ref.LongRef longRef2, String str, SearchAiLoadHistoryModule searchAiLoadHistoryModule, Continuation<? super SearchAiLoadHistoryModule$fetchLatestData$2> continuation) {
        super(2, continuation);
        this.$tsOld = longRef;
        this.$tsNow = longRef2;
        this.$getHistoryScene = str;
        this.this$0 = searchAiLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiLoadHistoryModule$fetchLatestData$2(this.$tsOld, this.$tsNow, this.$getHistoryScene, this.this$0, continuation);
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
                long j = this.$tsOld.element;
                long j2 = this.$tsNow.element;
                if (C1189260gwb.LIZ) {
                    i = 1;
                } else {
                    i = 0;
                }
                String str = this.$getHistoryScene;
                this.label = 1;
                obj = C1200180hED.LIZ(realApiLIZ, j, j2, i, str, null, null, this, 984);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C898510Z6o c898510Z6o = (C898510Z6o) obj;
            this.this$0.N0(c898510Z6o);
            return c898510Z6o;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.hi.SearchAiLoadHistoryModule$fetchLatestData$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.this$0.P0(0);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
