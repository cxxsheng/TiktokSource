package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GHO;
import X.C0GJP;
import X.C2268221DjV;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1", f = "AIGCLoraMultiParticipantsJumper.kt", i = {0}, l = {132, 134}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long J$0;
    public int label;
    public final /* synthetic */ AIGCLoraMultiParticipantsJumper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1(AIGCLoraMultiParticipantsJumper aIGCLoraMultiParticipantsJumper, Continuation<? super AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraMultiParticipantsJumper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1$1", f = "AIGCLoraMultiParticipantsJumper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.AIGCLoraMultiParticipantsJumper$fetchModelListFromNetwork$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AiPortraitModelListResponse $resp;
        public final /* synthetic */ long $startTime;
        public int label;
        public final /* synthetic */ AIGCLoraMultiParticipantsJumper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AIGCLoraMultiParticipantsJumper aIGCLoraMultiParticipantsJumper, AiPortraitModelListResponse aiPortraitModelListResponse, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aIGCLoraMultiParticipantsJumper;
            this.$resp = aiPortraitModelListResponse;
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$resp, this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String modeIdImpl;
            int size;
            List<AiPortraitModelStruct> modelListImpl;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AIGCLoraMultiParticipantsJumper aIGCLoraMultiParticipantsJumper = this.this$0;
                AiPortraitModelListResponse aiPortraitModelListResponse = this.$resp;
                long j = this.$startTime;
                aIGCLoraMultiParticipantsJumper.getClass();
                IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
                Integer numValueOf = Integer.valueOf(aiPortraitModelListResponse.getStatusCodeImpl());
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                AiPortraitModelStruct aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse);
                if (aiPortraitModelStructLIZIZ == null || (modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl()) == null) {
                    modeIdImpl = "";
                }
                iAIGCMobServiceLJJLIIIJJIZ.LIZJ("query", numValueOf, jCurrentTimeMillis, modeIdImpl, aIGCLoraMultiParticipantsJumper.LJFF);
                Keva keva = C0GJP.LIZ;
                AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
                if (modelInfoImpl != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
                    size = modelListImpl.size();
                } else {
                    size = 0;
                }
                C0GJP.LJII(size);
                List<AiPortraitModelStruct> listLIZJ = C0GHO.LIZJ(aiPortraitModelListResponse);
                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                    aIGCLoraMultiParticipantsJumper.LIZ(aiPortraitModelListResponse);
                } else {
                    aIGCLoraMultiParticipantsJumper.LIZIZ();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Object objLIZJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZJ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objLIZJ);
        } else {
            ResultKt.throwOnFailure(objLIZJ);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLIZJ = AigcLoraBusinessServerImpl.LIZJ(this);
            if (objLIZJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) objLIZJ;
        if (aiPortraitModelListResponse == null) {
            return Unit.INSTANCE;
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, aiPortraitModelListResponse, jCurrentTimeMillis, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
