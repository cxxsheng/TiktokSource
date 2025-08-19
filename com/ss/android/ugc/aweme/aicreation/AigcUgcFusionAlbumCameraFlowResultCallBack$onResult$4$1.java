package com.ss.android.ugc.aweme.aicreation;

import X.C0GFD;
import X.C0GFR;
import X.C0GM9;
import X.C0GMA;
import X.C2268221DjV;
import X.C418540GMn;
import X.C421900GZl;
import X.C540660L2f;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.AigcRecordPhotoCheckedResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRemoteResource;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1", f = "AICreationEnterAction.kt", i = {0}, l = {748}, m = "invokeSuspend", n = {"resizeImageLocalPath1080P"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $absolutePath;
    public final /* synthetic */ FragmentActivity $fragmentActivity;
    public final /* synthetic */ IFlowResult $result;
    public Object L$0;
    public int label;
    public final /* synthetic */ AigcUgcFusionAlbumCameraFlowResultCallBack this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1(String str, AigcUgcFusionAlbumCameraFlowResultCallBack aigcUgcFusionAlbumCameraFlowResultCallBack, IFlowResult iFlowResult, FragmentActivity fragmentActivity, Continuation<? super AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1> continuation) {
        super(2, continuation);
        this.$absolutePath = str;
        this.this$0 = aigcUgcFusionAlbumCameraFlowResultCallBack;
        this.$result = iFlowResult;
        this.$fragmentActivity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1(this.$absolutePath, this.this$0, this.$result, this.$fragmentActivity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJIIIIZZ;
        String strGenerateResourceExtra;
        String string;
        String effectId;
        String strLJIIJ;
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str = null;
        if (i != 0) {
            if (i == 1) {
                strLJIIIIZZ = (String) this.L$0;
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            C421900GZl c421900GZl = C421900GZl.LIZ;
            String str2 = this.$absolutePath;
            c421900GZl.getClass();
            strLJIIIIZZ = C421900GZl.LJIIIIZZ(1080, str2, false);
            if (strLJIIIIZZ != null) {
                AigcUgcFusionAlbumCameraFlowResultCallBack aigcUgcFusionAlbumCameraFlowResultCallBack = this.this$0;
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLJIIIIZZ);
                this.L$0 = strLJIIIIZZ;
                this.label = 1;
                aigcUgcFusionAlbumCameraFlowResultCallBack.getClass();
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                C2268221DjV.LIZ().LJJJI().LIZIZ().LJIILLIIL(new C0GFD(C0GFR.LIZIZ, 30000L, 60000L, "", null, "", null), listListOf, new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.AigcUgcFusionAlbumCameraFlowResultCallBack$uploadImage$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
                        List<? extends String> uploadRes = list;
                        Intrinsics.checkNotNullParameter(uploadRes, "uploadRes");
                        CancellableContinuation<List<String>> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(uploadRes);
                        cancellableContinuation.resumeWith(uploadRes);
                        return Unit.INSTANCE;
                    }
                }, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.AigcUgcFusionAlbumCameraFlowResultCallBack$uploadImage$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                        Intrinsics.checkNotNullParameter(str3, "<unused var>");
                        CancellableContinuation<List<String>> cancellableContinuation = cancellableContinuationImpl;
                        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        Result.m1866constructorimpl(listEmptyList);
                        cancellableContinuation.resumeWith(listEmptyList);
                        return Unit.INSTANCE;
                    }
                });
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.this$0.a);
            return Unit.INSTANCE;
        }
        String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) result);
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            AICreationCheckResult aICreationCheckResult = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull((List) ((AigcRecordPhotoCheckedResult) this.$result).getResult());
            if (aICreationCheckResult != null) {
                strGenerateResourceExtra = aICreationCheckResult.generateResourceExtra(AigcResourceExtraType.OriginalImage, null, null, C540660L2f.LIZLLL(strLJIIIIZZ));
            } else {
                strGenerateResourceExtra = null;
            }
            C0GM9 c0gm9 = AIGCUgcFusionToEditPageJumper.LJFF;
            AigcUgcFusionAlbumCameraFlowResultCallBack aigcUgcFusionAlbumCameraFlowResultCallBack2 = this.this$0;
            Activity activity = aigcUgcFusionAlbumCameraFlowResultCallBack2.a;
            ShortVideoContext shortVideoContext = aigcUgcFusionAlbumCameraFlowResultCallBack2.g;
            if (shortVideoContext == null || (string = shortVideoContext.F) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            Effect effect = this.this$0.d;
            if (effect == null || (effectId = effect.getEffectId()) == null) {
                effectId = "";
            }
            Effect effect2 = this.this$0.d;
            if (effect2 == null || (strLJIIJ = C418540GMn.LJIIJ(effect2)) == null) {
                strLJIIJ = "ai_effect_ugc";
            }
            String str4 = this.$absolutePath;
            ShortVideoContext shortVideoContext2 = this.this$0.g;
            if (shortVideoContext2 != null) {
                str = shortVideoContext2.m5;
            }
            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new AigcMedia("image", this.$absolutePath, null, null, strGenerateResourceExtra, null, new AigcRemoteResource(1, 1, str3, null, null, null, strGenerateResourceExtra)));
            String str5 = this.this$0.h;
            AIGCMobData aIGCMobData = new AIGCMobData(null, null, null, "inspiration", null);
            AigcUgcFusionAlbumCameraFlowResultCallBack aigcUgcFusionAlbumCameraFlowResultCallBack3 = this.this$0;
            AICreationRetryContext aICreationRetryContext = aigcUgcFusionAlbumCameraFlowResultCallBack3.f;
            AIGCUgcFusionToolsData aIGCUgcFusionToolsData = aigcUgcFusionAlbumCameraFlowResultCallBack3.c;
            new AIGCUgcFusionToEditPageJumper(C0GM9.LIZ(c0gm9, activity, shortVideoContext, string, effect, effectId, strLJIIJ, str4, str, listListOf2, str5, false, null, null, null, aIGCMobData, aICreationRetryContext, aIGCUgcFusionToolsData.copy(aIGCUgcFusionToolsData.fromFusionToolsPage, aIGCUgcFusionToolsData.fusionFlow, Boxing.boxBoolean(false), AIGCUgcFusionToolsData.ContentType.Medias, aIGCUgcFusionToolsData.aigcUgcPrompts, aIGCUgcFusionToolsData.refImageResources, aIGCUgcFusionToolsData.referenceEffectId, aIGCUgcFusionToolsData.needIntentDetect, aIGCUgcFusionToolsData.isHelperWrite, aIGCUgcFusionToolsData.intentWorkFlow, aIGCUgcFusionToolsData.postProcessResources, aIGCUgcFusionToolsData.aiAutoExtraInfo, aIGCUgcFusionToolsData.preloadPostFirstProcessEffect, aIGCUgcFusionToolsData.aigcUgcFusionPreloadPostFirstProcessEffect, aIGCUgcFusionToolsData.resultAlgorithmLabel, aIGCUgcFusionToolsData.isAiProcessUgcFusion, aIGCUgcFusionToolsData.highlightUgcPrompts, aIGCUgcFusionToolsData.saveLocalMedias, aIGCUgcFusionToolsData.needRequestMultiSlotTemplate), null, null, null, null, null, null, null, null, 66992128), new C0GMA(LifecycleOwnerKt.getLifecycleScope(this.$fragmentActivity))).LIZIZ();
            return Unit.INSTANCE;
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.this$0.a);
        return Unit.INSTANCE;
    }
}
