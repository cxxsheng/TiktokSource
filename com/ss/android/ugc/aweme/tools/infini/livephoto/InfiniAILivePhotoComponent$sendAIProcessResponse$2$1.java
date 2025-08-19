package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C0GF6;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCLivePhotoServiceTaskBizImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$sendAIProcessResponse$2$1", f = "InfiniAILivePhotoComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAILivePhotoComponent$sendAIProcessResponse$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<AigcProcessResponse> $continuation;
    public final /* synthetic */ String $imagePath;
    public int label;
    public final /* synthetic */ InfiniAILivePhotoComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniAILivePhotoComponent$sendAIProcessResponse$2$1(InfiniAILivePhotoComponent infiniAILivePhotoComponent, String str, Continuation<? super AigcProcessResponse> continuation, Continuation<? super InfiniAILivePhotoComponent$sendAIProcessResponse$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = infiniAILivePhotoComponent;
        this.$imagePath = str;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAILivePhotoComponent$sendAIProcessResponse$2$1(this.this$0, this.$imagePath, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0GI6] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final Continuation<AigcProcessResponse> continuation = this.$continuation;
            final InfiniAILivePhotoComponent infiniAILivePhotoComponent = this.this$0;
            ?? r6 = new C0GF6() { // from class: X.0GI6
                @Override // X.C0GF6
                public final void LIZ() {
                }

                @Override // X.C0GF6
                public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                }

                @Override // X.C0GF6
                public final void LJFF() {
                }

                @Override // X.C0GF6
                public final void LJ(AigcProcessResponse aigcProcessResponse) {
                    Continuation<AigcProcessResponse> continuation2 = continuation;
                    Result.m1866constructorimpl(aigcProcessResponse);
                    continuation2.resumeWith(aigcProcessResponse);
                }

                @Override // X.C0GF6
                public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL;
                    EditPageSlideEffectMobModel editPageSlideEffectMobModel;
                    CustomParams customParamsImpl;
                    SceneParam sceneImpl;
                    if (AIGCRetryConfig.LIZ() && (infiniEditEffectDataLJJJJLL = CreationReviewerExtKt.LJJJJLL(infiniAILivePhotoComponent.getCreationData())) != null && (editPageSlideEffectMobModel = infiniEditEffectDataLJJJJLL.getEditPageSlideEffectMobModel()) != null) {
                        Lazy lazy = RetryManager.LIZ;
                        if (aigcProcessRequest != null && (sceneImpl = aigcProcessRequest.getSceneImpl()) != null) {
                            customParamsImpl = sceneImpl.getCustomParamsImpl();
                        } else {
                            customParamsImpl = null;
                        }
                        AIProcessResultForRetryHandler.LIZ(customParamsImpl, editPageSlideEffectMobModel);
                    }
                }
            };
            AIGCLivePhotoServiceTaskBizImpl aIGCLivePhotoServiceTaskBizImpl = (AIGCLivePhotoServiceTaskBizImpl) infiniAILivePhotoComponent.x.getValue();
            InfiniAILivePhotoComponent infiniAILivePhotoComponent2 = this.this$0;
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$imagePath);
            infiniAILivePhotoComponent2.getClass();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            for (String str : listListOf) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ResourceType", "RegenerateOriginalImage");
                arrayList.add(new AigcMedia("image", str, null, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, null));
            }
            aIGCLivePhotoServiceTaskBizImpl.LIZJ(arrayList, r6);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
