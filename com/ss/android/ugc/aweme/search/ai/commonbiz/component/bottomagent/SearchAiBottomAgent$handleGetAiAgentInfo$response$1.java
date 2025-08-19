package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent;

import X.C099T;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import defpackage.g2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$response$1", f = "SearchAiBottomAgent.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SearchAiBottomAgent$handleGetAiAgentInfo$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super g2>, Object> {
    public int label;

    public SearchAiBottomAgent$handleGetAiAgentInfo$response$1(Continuation<? super SearchAiBottomAgent$handleGetAiAgentInfo$response$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiBottomAgent$handleGetAiAgentInfo$response$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super g2> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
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
                if (C099T.LIZ()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("disable_agent_action_type_list", "4");
                    string = jsonObject.toString();
                } else {
                    string = null;
                }
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                this.label = 1;
                obj = realApiLIZ.getAiAgentInfo(string, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (g2) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.SearchAiBottomAgent$handleGetAiAgentInfo$response$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
