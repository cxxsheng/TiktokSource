package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share;

import X.C1211450hWO;
import X.C2340908zc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import java.util.HashMap;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.AiShareInfoPresenter$requestShareInfo$1$shareInfo$1", f = "AiShareInfoPresenter.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AiShareInfoPresenter$requestShareInfo$1$shareInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1211450hWO>, Object> {
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ HashMap<String, String> $extraParams;
    public final /* synthetic */ String $selectedResult;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiShareInfoPresenter$requestShareInfo$1$shareInfo$1(String str, Map<String, String> map, HashMap<String, String> map2, Continuation<? super AiShareInfoPresenter$requestShareInfo$1$shareInfo$1> continuation) {
        super(2, continuation);
        this.$selectedResult = str;
        this.$extra = map;
        this.$extraParams = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiShareInfoPresenter$requestShareInfo$1$shareInfo$1(this.$selectedResult, this.$extra, this.$extraParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1211450hWO> continuation) {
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
                String str = this.$selectedResult;
                Map<String, String> map = this.$extra;
                HashMap<String, String> map2 = this.$extraParams;
                this.label = 1;
                obj = realApiLIZ.getShareInfo(str, 0, map, null, map2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ((C2340908zc) obj).LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.AiShareInfoPresenter$requestShareInfo$1$shareInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
