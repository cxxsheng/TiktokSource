package com.ss.android.ugc.aweme.aigc;

import X.C0GF6;
import X.C0GFI;
import X.C0GI7;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import X.C676260QXt;
import X.C677850Qbc;
import X.C765500Tth;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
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
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1", f = "AIGCTaskProcessor.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcRequestMeta $aigcRequestMeta;
    public final /* synthetic */ C0GF6 $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $deviceScore;
    public final /* synthetic */ JSONObject $effectParams;
    public final /* synthetic */ Boolean $isSyncGenerate;
    public final /* synthetic */ String $loraModelId;
    public final /* synthetic */ List<AigcMedia> $originalImageResources;
    public final /* synthetic */ AIGCUnifyLocalRequestParams $reqParams;
    public final /* synthetic */ String $stickerId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1(AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams, JSONObject jSONObject, String str, String str2, List<AigcMedia> list, String str3, Boolean bool, String str4, AigcRequestMeta aigcRequestMeta, C0GF6 c0gf6, Context context, Continuation<? super AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1> continuation) {
        super(2, continuation);
        this.$reqParams = aIGCUnifyLocalRequestParams;
        this.$effectParams = jSONObject;
        this.$deviceScore = str;
        this.$loraModelId = str2;
        this.$originalImageResources = list;
        this.$creationId = str3;
        this.$isSyncGenerate = bool;
        this.$stickerId = str4;
        this.$aigcRequestMeta = aigcRequestMeta;
        this.$callback = c0gf6;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1(this.$reqParams, this.$effectParams, this.$deviceScore, this.$loraModelId, this.$originalImageResources, this.$creationId, this.$isSyncGenerate, this.$stickerId, this.$aigcRequestMeta, this.$callback, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1$1", f = "AIGCTaskProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor$submitAigcLivePhotoProcessTask$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GF6 $callback;
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, C0GF6 c0gf6, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$callback = c0gf6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.$context;
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = "网络异常，请稍后重试";
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
                this.$callback.LIZLLL(-1, null, UploadTaskException.NetError.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r2v23, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        String aigcType;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (!NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ())) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$callback, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify: submitAigcProcessTask start");
                Effect effect = this.$reqParams.getEffect();
                if ((effect == null || (aigcType = C418540GMn.LJIIJ(effect)) == null) && (aigcType = this.$reqParams.getAigcType()) == null) {
                    aigcType = "";
                }
                String strLIZ = C0GI7.LIZ(this.$reqParams, this.$effectParams, Boxing.boxBoolean(false), this.$deviceScore, this.$loraModelId);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (this.$originalImageResources != null) {
                    objectRef.element = new ArrayList();
                    for (AigcMedia aigcMedia : this.$originalImageResources) {
                        ((List) objectRef.element).add(new LocalAigcResource(AigcMediaEnum.AigcMediaImage, AigcMediaMaterialEnum.AigcMediaMaterialUrl, aigcMedia.getPath(), null, aigcMedia.getExtra(), null, null, 0));
                    }
                }
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.$creationId, DraftResourceType.ROOT);
                C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
                String aigcGenerateResourceType = this.$reqParams.getAigcGenerateResourceType();
                boolean z2 = !Intrinsics.areEqual(this.$isSyncGenerate, Boxing.boxBoolean(true));
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                if (!UnifyAIGCEffectConfig.LJIILJJIL(this.$stickerId) || !Intrinsics.areEqual(this.$isSyncGenerate, Boxing.boxBoolean(true))) {
                    z = false;
                }
                c0gfiLIZ.LIZ(strLIZIZ, this.$stickerId, aigcType, "ai_live_photo", aigcGenerateResourceType, Boxing.boxBoolean(z2), Boxing.boxBoolean(false), strLIZ, (List) objectRef.element, null, Boxing.boxBoolean(z), null, null, null, false, this.$aigcRequestMeta, false, AFLambdaS422S0000000_9.get$arr$(5), this.$callback, this.$reqParams.getModelIdList(), null);
                C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "aigc_unify: submit lora aigcProcessTask end");
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
