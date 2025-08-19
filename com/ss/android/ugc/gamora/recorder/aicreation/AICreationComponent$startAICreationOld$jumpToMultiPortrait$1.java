package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GHO;
import X.C0GJ5;
import X.C0GJP;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C421590GYg;
import android.app.Activity;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS9S1210000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent$startAICreationOld$jumpToMultiPortrait$1", f = "AICreationComponent.kt", i = {0}, l = {362, 365}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class AICreationComponent$startAICreationOld$jumpToMultiPortrait$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ String $enterFrom;
    public long J$0;
    public int label;
    public final /* synthetic */ AICreationComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationComponent$startAICreationOld$jumpToMultiPortrait$1(String str, Effect effect, AICreationComponent aICreationComponent, Continuation<? super AICreationComponent$startAICreationOld$jumpToMultiPortrait$1> continuation) {
        super(2, continuation);
        this.$enterFrom = str;
        this.$effect = effect;
        this.this$0 = aICreationComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationComponent$startAICreationOld$jumpToMultiPortrait$1(this.$enterFrom, this.$effect, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        int size;
        String modeIdImpl;
        List<AiPortraitModelStruct> modelListImpl;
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
        Keva keva = C0GJP.LIZ;
        AiPortraitUserModelStruct modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl();
        if (modelInfoImpl != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
            size = modelListImpl.size();
        } else {
            size = 0;
        }
        C0GJP.LJII(size);
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        Integer numBoxInt = Boxing.boxInt(aiPortraitModelListResponse.getStatusCodeImpl());
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        AiPortraitModelStruct aiPortraitModelStructLIZIZ = C0GHO.LIZIZ(aiPortraitModelListResponse);
        if (aiPortraitModelStructLIZIZ == null || (modeIdImpl = aiPortraitModelStructLIZIZ.getModeIdImpl()) == null) {
            modeIdImpl = "";
        }
        iAIGCMobServiceLJJLIIIJJIZ.LIZJ("query", numBoxInt, jCurrentTimeMillis2, modeIdImpl, this.$enterFrom);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(aiPortraitModelListResponse, this.$effect, this.$enterFrom, this.this$0, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent$startAICreationOld$jumpToMultiPortrait$1$1", f = "AICreationComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent$startAICreationOld$jumpToMultiPortrait$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ String $enterFrom;
        public final /* synthetic */ AiPortraitModelListResponse $resp;
        public int label;
        public final /* synthetic */ AICreationComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiPortraitModelListResponse aiPortraitModelListResponse, Effect effect, String str, AICreationComponent aICreationComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resp = aiPortraitModelListResponse;
            this.$effect = effect;
            this.$enterFrom = str;
            this.this$0 = aICreationComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resp, this.$effect, this.$enterFrom, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String json;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<AiPortraitModelStruct> listLIZJ = C0GHO.LIZJ(this.$resp);
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Effect effect = this.$effect;
                String str = this.$enterFrom;
                if (effect != null) {
                    json = GsonUtil.toJson(effect);
                } else {
                    json = null;
                }
                AICreationModel aICreationModel = new AICreationModel(true, effect, "", listEmptyList, json, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null);
                final ALambdaS9S1210000_9 aLambdaS9S1210000_9 = new ALambdaS9S1210000_9(this.this$0, aICreationModel, true, this.$enterFrom, 2);
                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                    aLambdaS9S1210000_9.invoke(this.$resp);
                } else {
                    Context contextLJFF = C2274291DtI.LJFF(this.this$0);
                    Intrinsics.checkNotNullParameter(contextLJFF, "<this>");
                    if (C421590GYg.LIZ(contextLJFF) != null) {
                        IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
                        Context contextLJFF2 = C2274291DtI.LJFF(this.this$0);
                        Intrinsics.checkNotNullParameter(contextLJFF2, "<this>");
                        Activity activityLIZ = C421590GYg.LIZ(contextLJFF2);
                        Intrinsics.checkNotNull(activityLIZ);
                        IAIGCLoraService.Business business = IAIGCLoraService.Business.Camera;
                        IAIGCLoraService.ICreateModelCallback iCreateModelCallback = new IAIGCLoraService.ICreateModelCallback() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent.startAICreationOld.jumpToMultiPortrait.1.1.1
                            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                            public void onFailed(Integer num) {
                            }

                            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                            public void onSuccess(String str2, AiPortraitModelListResponse aiPortraitModelListResponse) {
                                aLambdaS9S1210000_9.invoke(aiPortraitModelListResponse);
                            }

                            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
                            public boolean onPause(String str2, Function0<Unit> continuation) {
                                Intrinsics.checkNotNullParameter(continuation, "continuation");
                                continuation.invoke();
                                return false;
                            }
                        };
                        String string = C2274291DtI.LJFF(this.this$0).getString(R.string.__res_0x7f11043c);
                        String str2 = this.$enterFrom;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        Integer LORA_AI_MATERIAL_TYPE_MULTI = C0GJ5.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(LORA_AI_MATERIAL_TYPE_MULTI, "LORA_AI_MATERIAL_TYPE_MULTI");
                        int iIntValue = LORA_AI_MATERIAL_TYPE_MULTI.intValue();
                        String aiEntrance = aICreationModel.getAiEntrance();
                        if (aiEntrance != null) {
                            str3 = aiEntrance;
                        }
                        iAIGCLoraServiceAigcLoraService.createModel(activityLIZ, business, true, iCreateModelCallback, string, new IAIGCLoraService.MultiPortraitMobParam(str2, str3, "", iIntValue, "create_effect", ""), this.$effect.getEffectId());
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
