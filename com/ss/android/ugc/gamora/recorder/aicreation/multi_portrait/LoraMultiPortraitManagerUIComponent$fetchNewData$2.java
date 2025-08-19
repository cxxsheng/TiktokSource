package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C0GHO;
import X.C0GJP;
import X.C2268221DjV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent$fetchNewData$2", f = "LoraMultiPortraitManagerUIPanelComponent.kt", i = {0}, l = {506}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class LoraMultiPortraitManagerUIComponent$fetchNewData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AiPortraitModelListResponse>, Object> {
    public long J$0;
    public int label;
    public final /* synthetic */ LoraMultiPortraitManagerUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitManagerUIComponent$fetchNewData$2(LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, Continuation<? super LoraMultiPortraitManagerUIComponent$fetchNewData$2> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitManagerUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitManagerUIComponent$fetchNewData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AiPortraitModelListResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        int size;
        Integer numBoxInt;
        String modeIdImpl;
        String str;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    jCurrentTimeMillis = this.J$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                jCurrentTimeMillis = System.currentTimeMillis();
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = AigcLoraBusinessServerImpl.LIZJ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) obj;
            Keva keva = C0GJP.LIZ;
            if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
                size = modelListImpl.size();
            } else {
                size = 0;
            }
            C0GJP.LJII(size);
            IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
            if (aiPortraitModelListResponse != null) {
                numBoxInt = Boxing.boxInt(aiPortraitModelListResponse.getStatusCodeImpl());
            } else {
                numBoxInt = null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (aiPortraitModelListResponse == null || (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse)) == null || (modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl()) == null) {
                modeIdImpl = "";
            }
            AICreationLoraPortraitManageParams aICreationLoraPortraitManageParamsT0 = this.this$0.t0();
            if (aICreationLoraPortraitManageParamsT0 != null) {
                str = aICreationLoraPortraitManageParamsT0.d;
            } else {
                str = null;
            }
            iAIGCMobServiceLJJLIIIJJIZ.LIZJ("query", numBoxInt, jCurrentTimeMillis2, modeIdImpl, str);
            return aiPortraitModelListResponse;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIComponent$fetchNewData$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
