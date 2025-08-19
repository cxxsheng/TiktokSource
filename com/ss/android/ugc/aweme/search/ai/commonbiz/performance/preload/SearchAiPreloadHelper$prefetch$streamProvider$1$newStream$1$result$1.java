package com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.performance.preload.SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1", f = "SearchAiPreloadHelper.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $path;
    public final /* synthetic */ Map<String, Object> $requestParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1(String str, Map<String, ? extends Object> map, Continuation<? super SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$requestParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1(this.$path, this.$requestParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                String str = this.$path;
                Map<String, Object> map = this.$requestParams;
                this.label = 1;
                obj = realApiLIZ.fetch(str, map, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ((JsonObject) obj).toString();
        } catch (NetworkNotAvailabeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.pe.pre1.SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1", "invokeSuspend", "com/bytedance/frameworks/baselib/network/http/exception/NetworkNotAvailabeException", ProfileManager.VERSION);
            return "";
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.commonbiz.pe.pre1.SearchAiPreloadHelper$prefetch$streamProvider$1$newStream$1$result$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LJIIL("SearchCommonCustomCrash", e2);
            return "";
        }
    }
}
