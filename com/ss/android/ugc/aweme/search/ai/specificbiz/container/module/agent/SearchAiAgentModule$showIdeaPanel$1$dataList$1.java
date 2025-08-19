package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent;

import X.C840420WrF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule$showIdeaPanel$1$dataList$1", f = "SearchAiAgentModule.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchAiAgentModule$showIdeaPanel$1$dataList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C840420WrF>>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ String $gid;
    public int label;
    public final /* synthetic */ SearchAiAgentModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiAgentModule$showIdeaPanel$1$dataList$1(String str, String str2, SearchAiAgentModule searchAiAgentModule, Continuation<? super SearchAiAgentModule$showIdeaPanel$1$dataList$1> continuation) {
        super(2, continuation);
        this.$gid = str;
        this.$conversationId = str2;
        this.this$0 = searchAiAgentModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiAgentModule$showIdeaPanel$1$dataList$1(this.$gid, this.$conversationId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C840420WrF>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C840420WrF>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C840420WrF>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        List listLIZJ = null;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                Map<String, Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("gid", this.$gid), TuplesKt.to("conversation_id", this.$conversationId), TuplesKt.to("source", "feed_avatar_above"));
                this.label = 1;
                obj = realApiLIZ.fetch("/aweme/v1/search/gpt/aisearch/get_feed_rs", mapMapOf, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String string = ((JsonObject) obj).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.this$0.getClass();
            listLIZJ = SearchAiAgentModule.LIZJ(string);
            return listLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.agent.SearchAiAgentModule$showIdeaPanel$1$dataList$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
            return listLIZJ;
        }
    }
}
