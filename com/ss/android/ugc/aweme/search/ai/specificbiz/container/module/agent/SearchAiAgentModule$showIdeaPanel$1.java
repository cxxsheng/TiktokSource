package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent;

import X.C840420WrF;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.agent.SearchAiAgentModule$showIdeaPanel$1", f = "SearchAiAgentModule.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SearchAiAgentModule$showIdeaPanel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ String $gid;
    public int label;
    public final /* synthetic */ SearchAiAgentModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiAgentModule$showIdeaPanel$1(SearchAiAgentModule searchAiAgentModule, String str, String str2, Continuation<? super SearchAiAgentModule$showIdeaPanel$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAiAgentModule;
        this.$gid = str;
        this.$conversationId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiAgentModule$showIdeaPanel$1(this.this$0, this.$gid, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            SearchAiAgentModule$showIdeaPanel$1$dataList$1 searchAiAgentModule$showIdeaPanel$1$dataList$1 = new SearchAiAgentModule$showIdeaPanel$1$dataList$1(this.$gid, this.$conversationId, this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, searchAiAgentModule$showIdeaPanel$1$dataList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<C840420WrF> list = (List) obj;
        if (list == null) {
            return Unit.INSTANCE;
        }
        this.this$0.LJ(list);
        return Unit.INSTANCE;
    }
}
