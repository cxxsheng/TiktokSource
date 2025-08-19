package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import X.C0GFO;
import X.C0GHA;
import X.C417130GHc;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$clientReviewTask$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {394}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$clientReviewTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends AigcProcessResponse, ? extends AigcProcessResponseJson>>, Object> {
    public final /* synthetic */ C0GHA $abilityService;
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ Boolean $needClientReview;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$clientReviewTask$1(Boolean bool, C0GHA c0gha, C0GFD c0gfd, String str, AigcTaskServiceImpl aigcTaskServiceImpl, String str2, Continuation<? super AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$clientReviewTask$1> continuation) {
        super(2, continuation);
        this.$needClientReview = bool;
        this.$abilityService = c0gha;
        this.$commonConfig = c0gfd;
        this.$aigcType = str;
        this.this$0 = aigcTaskServiceImpl;
        this.$taskId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$clientReviewTask$1(this.$needClientReview, this.$abilityService, this.$commonConfig, this.$aigcType, this.this$0, this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends AigcProcessResponse, ? extends AigcProcessResponseJson>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<AigcProcessResponse, AigcProcessResponseJson>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<AigcProcessResponse, AigcProcessResponseJson>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        String taskIdImpl;
        boolean zAreEqual;
        AigcProcessResponseJson aigcProcessResponseJson;
        Object objLJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        AigcProcessResponseJson aigcProcessResponseJson2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objLJ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLJ);
            if (!Intrinsics.areEqual(this.$needClientReview, Boxing.boxBoolean(true))) {
                return null;
            }
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "client_review", null, null);
            C0GHA c0gha = this.$abilityService;
            C0GFD c0gfd = this.$commonConfig;
            String str = this.$aigcType;
            if (str == null) {
                str = "";
            }
            SceneParam sceneParamLIZIZ = C0GFO.LIZIZ(C417130GHc.LIZ(str));
            AigcTaskServiceImpl aigcTaskServiceImpl = this.this$0;
            String taskId = this.$taskId;
            aigcTaskServiceImpl.getClass();
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_id", taskId);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            AigcProcessRequest aigcProcessRequest = new AigcProcessRequest(sceneParamLIZIZ, Boolean.FALSE, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null);
            this.label = 1;
            objLJ = c0gha.LJ(c0gfd, aigcProcessRequest, true, false, this);
            if (objLJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) objLJ;
        C0GFD c0gfd2 = this.$commonConfig;
        if (aigcProcessResponse != null) {
            taskIdImpl = aigcProcessResponse.getTaskIdImpl();
        } else {
            taskIdImpl = null;
        }
        c0gfd2.LJIIIIZZ(taskIdImpl);
        if (aigcProcessResponse != null && aigcProcessResponse.getRespJsonImpl() != null) {
            try {
                AigcProcessResponseJson aigcProcessResponseJson3 = (AigcProcessResponseJson) ((Gson) this.this$0.LIZ.getValue()).fromJson(aigcProcessResponse.getRespJsonImpl(), AigcProcessResponseJson.class);
                Result.m1866constructorimpl(aigcProcessResponseJson3);
                aigcProcessResponseJson = aigcProcessResponseJson3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.AigcTaskServiceImpl$unifyAigcGenerateResponse$taskJob$1$1$clientReviewTask$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                aigcProcessResponseJson = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(aigcProcessResponseJson)) {
                aigcProcessResponseJson2 = aigcProcessResponseJson;
            }
            aigcProcessResponseJson2 = aigcProcessResponseJson2;
        }
        if (aigcProcessResponseJson2 != null) {
            zAreEqual = Intrinsics.areEqual(aigcProcessResponseJson2.isPass(), Boxing.boxBoolean(true));
        } else {
            zAreEqual = false;
        }
        boolean z = !zAreEqual;
        AIGCPerfMonitor aIGCPerfMonitor2 = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "client_review", null, new ALambdaS20S0010000_9(z, 0));
        return new Pair(aigcProcessResponse, aigcProcessResponseJson2);
    }
}
