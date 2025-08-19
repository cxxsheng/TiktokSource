package com.ss.android.ugc.aweme.aigc;

import X.C0GFD;
import X.C0GFO;
import X.C0GHA;
import X.C417130GHc;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$aigcGenerate$1$1$clientReviewTask$1", f = "AigcTaskServiceImpl.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTaskServiceImpl$aigcGenerate$1$1$clientReviewTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AigcProcessResponse>, Object> {
    public final /* synthetic */ C0GHA $abilityService;
    public final /* synthetic */ String $aigcType;
    public final /* synthetic */ C0GFD $commonConfig;
    public final /* synthetic */ Boolean $needClientReview;
    public final /* synthetic */ AigcProcessResponse $serverResponse;
    public int label;
    public final /* synthetic */ AigcTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTaskServiceImpl$aigcGenerate$1$1$clientReviewTask$1(Boolean bool, C0GHA c0gha, C0GFD c0gfd, String str, AigcTaskServiceImpl aigcTaskServiceImpl, AigcProcessResponse aigcProcessResponse, Continuation<? super AigcTaskServiceImpl$aigcGenerate$1$1$clientReviewTask$1> continuation) {
        super(2, continuation);
        this.$needClientReview = bool;
        this.$abilityService = c0gha;
        this.$commonConfig = c0gfd;
        this.$aigcType = str;
        this.this$0 = aigcTaskServiceImpl;
        this.$serverResponse = aigcProcessResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTaskServiceImpl$aigcGenerate$1$1$clientReviewTask$1(this.$needClientReview, this.$abilityService, this.$commonConfig, this.$aigcType, this.this$0, this.$serverResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AigcProcessResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objLJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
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
            C0GHA c0gha = this.$abilityService;
            C0GFD c0gfd = this.$commonConfig;
            SceneParam sceneParamLIZIZ = C0GFO.LIZIZ(C417130GHc.LIZ(this.$aigcType));
            AigcTaskServiceImpl aigcTaskServiceImpl = this.this$0;
            String taskId = this.$serverResponse.getTaskIdImpl();
            Intrinsics.checkNotNull(taskId);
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
        return objLJ;
    }
}
