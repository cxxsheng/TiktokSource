package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GHO;
import X.C0GIK;
import X.C0GJP;
import X.C1G59;
import X.C2268221DjV;
import X.C417570GIu;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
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
import org.greenrobot.eventbus.EventBus;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1", f = "AIGCLoraServiceTaskBizImpl.kt", i = {0}, l = {113}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long J$0;
    public int label;

    public AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1(Continuation<? super AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2$1$aigcSyncLoraAiProcessListener$1$onLoraModelCreated$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        int size;
        Integer numBoxInt;
        String modeIdImpl;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ2;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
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
        String modeIdImpl2 = null;
        if (aiPortraitModelListResponse != null) {
            numBoxInt = Boxing.boxInt(aiPortraitModelListResponse.getStatusCodeImpl());
        } else {
            numBoxInt = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (aiPortraitModelListResponse == null || (aiPortraitModelStructLIZIZ2 = C0GHO.LIZIZ(aiPortraitModelListResponse)) == null || (modeIdImpl = aiPortraitModelStructLIZIZ2.getModeIdImpl()) == null) {
            modeIdImpl = "";
        }
        iAIGCMobServiceLJJLIIIJJIZ.LIZJ("query", numBoxInt, jCurrentTimeMillis2, modeIdImpl, "onAllTaskResult");
        String strLIZLLL = C0GJP.LIZLLL();
        if (strLIZLLL == null || strLIZLLL.length() == 0) {
            if (aiPortraitModelListResponse != null && (aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse)) != null) {
                modeIdImpl2 = aiPortraitModelStructLIZIZ.getModeIdImpl();
            }
            C0GJP.LJIIIIZZ(modeIdImpl2);
        }
        C1G59.LJIILJJIL(C0GIK.LIZIZ, "InfiniAICreationNewComponent", "[PortraitRefreshEvent], add portrait model when create lora");
        EventBus.getDefault().post(new C417570GIu(aiPortraitModelListResponse, "add", false));
        return Unit.INSTANCE;
    }
}
