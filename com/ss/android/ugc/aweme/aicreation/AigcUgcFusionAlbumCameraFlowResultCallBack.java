package com.ss.android.ugc.aweme.aicreation;

import X.C0GMJ;
import X.C0GMS;
import X.C0GMT;
import X.C0GMU;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.flow.result.AigcRecordPhotoCheckedResult;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcUgcFusionAlbumCameraFlowResultCallBack implements IFlowResultCallback {
    public final Activity a;
    public final IComposerService b;
    public final AIGCUgcFusionToolsData c;
    public final Effect d;
    public final AiPortraitModelListResponse e;
    public final AICreationRetryContext f;
    public final ShortVideoContext g;
    public final String h;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final String getCallbackTag() {
        return "AigcUgcFusionAlbumCameraFlowResult";
    }

    public AigcUgcFusionAlbumCameraFlowResultCallBack(Activity activity, Intent intent, IComposerService composerService) {
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData;
        Effect effect;
        AiPortraitModelListResponse aiPortraitModelListResponse;
        Serializable serializableExtra;
        AICreationRetryContext aICreationRetryContext;
        ShortVideoContext shortVideoContext;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composerService, "composerService");
        this.a = activity;
        this.b = composerService;
        if (intent != null) {
            aIGCUgcFusionToolsData = (AIGCUgcFusionToolsData) intent.getParcelableExtra("aigc_ugc_fusion_tools_data");
        } else {
            aIGCUgcFusionToolsData = null;
        }
        this.c = aIGCUgcFusionToolsData;
        if (intent != null) {
            effect = (Effect) intent.getParcelableExtra("ai_creation_queue_effect");
        } else {
            effect = null;
        }
        this.d = effect instanceof Effect ? effect : null;
        if (intent != null) {
            aiPortraitModelListResponse = (AiPortraitModelListResponse) intent.getParcelableExtra("ai_creation_multi_lora_portrait_data");
        } else {
            aiPortraitModelListResponse = null;
        }
        this.e = aiPortraitModelListResponse;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("retry_context");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof AICreationRetryContext) {
            aICreationRetryContext = (AICreationRetryContext) serializableExtra;
        } else {
            aICreationRetryContext = null;
        }
        this.f = aICreationRetryContext;
        if (intent != null) {
            shortVideoContext = (ShortVideoContext) intent.getParcelableExtra("key_short_video_context");
        } else {
            shortVideoContext = null;
        }
        this.g = shortVideoContext;
        this.h = intent != null ? intent.getStringExtra("aigc_ugc_fusion_tools_generate_type") : null;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
        int i2;
        String path;
        AIGCUgcFusionToolsData.Flow fusionFlow;
        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        if (flowPage == FlowPage.CAMERA && Intrinsics.areEqual(actionTag, "AIGCUgcFusionPageCameraFlowControl") && (iFlowResult instanceof AigcRecordPhotoCheckedResult)) {
            AigcRecordPhotoCheckedResult aigcRecordPhotoCheckedResult = (AigcRecordPhotoCheckedResult) iFlowResult;
            if (!aigcRecordPhotoCheckedResult.getResult().isEmpty() && z) {
                AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.c;
                Parcelable parcelable = null;
                if (aIGCUgcFusionToolsData != null && (fusionFlow = aIGCUgcFusionToolsData.getFusionFlow()) != null) {
                    i2 = C0GMJ.LIZ[fusionFlow.ordinal()];
                } else {
                    i2 = -1;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                Activity activity = this.a;
                                ALambdaS585S0200000_9 aLambdaS585S0200000_9 = new ALambdaS585S0200000_9(this, iFlowResult, 0);
                                ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(this, 20);
                                if (activity instanceof FragmentActivity) {
                                    AICreationCheckResult aICreationCheckResult = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull((List) aigcRecordPhotoCheckedResult.getResult());
                                    if (aICreationCheckResult != null && (path = aICreationCheckResult.getPath()) != null) {
                                        aLambdaS585S0200000_9.invoke(activity, path);
                                        return;
                                    } else {
                                        aLambdaS840S0100000_9.invoke();
                                        return;
                                    }
                                }
                                aLambdaS840S0100000_9.invoke();
                                return;
                            }
                            return;
                        }
                        Activity activity2 = this.a;
                        ShortVideoContext shortVideoContext = this.g;
                        Effect effect = this.d;
                        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = this.c;
                        new C0GMS(C0GMT.LIZ(activity2, shortVideoContext, effect, null, null, null, this.e, null, this.f, aIGCUgcFusionToolsData2.copy(aIGCUgcFusionToolsData2.fromFusionToolsPage, aIGCUgcFusionToolsData2.fusionFlow, aIGCUgcFusionToolsData2.needGenerateSticker, AIGCUgcFusionToolsData.ContentType.Medias, aIGCUgcFusionToolsData2.aigcUgcPrompts, aIGCUgcFusionToolsData2.refImageResources, aIGCUgcFusionToolsData2.referenceEffectId, aIGCUgcFusionToolsData2.needIntentDetect, aIGCUgcFusionToolsData2.isHelperWrite, aIGCUgcFusionToolsData2.intentWorkFlow, aIGCUgcFusionToolsData2.postProcessResources, aIGCUgcFusionToolsData2.aiAutoExtraInfo, aIGCUgcFusionToolsData2.preloadPostFirstProcessEffect, aIGCUgcFusionToolsData2.aigcUgcFusionPreloadPostFirstProcessEffect, aIGCUgcFusionToolsData2.resultAlgorithmLabel, aIGCUgcFusionToolsData2.isAiProcessUgcFusion, aIGCUgcFusionToolsData2.highlightUgcPrompts, aIGCUgcFusionToolsData2.saveLocalMedias, aIGCUgcFusionToolsData2.needRequestMultiSlotTemplate), 760), new C0GMU((AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull((List) aigcRecordPhotoCheckedResult.getResult()))).LIZ();
                        return;
                    }
                    AICreationCheckResult aICreationCheckResult2 = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull((List) aigcRecordPhotoCheckedResult.getResult());
                    if (aICreationCheckResult2 != null && aICreationCheckResult2.getFaceCount().intValue() > 1) {
                        Activity activity3 = this.a;
                        C677850Qbc c677850Qbc = new C677850Qbc();
                        c677850Qbc.LIZ.LIZ = "暂不支持多人像照片";
                        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
                        CreativeStyleToastFactory.LIZ(activity3, c677850Qbc).show();
                        return;
                    }
                    Activity activity4 = this.a;
                    Intent intent = new Intent();
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) aigcRecordPhotoCheckedResult.getResult());
                    if (objFirstOrNull instanceof Parcelable) {
                        parcelable = (Parcelable) objFirstOrNull;
                    }
                    intent.putExtra("aigc_ugc_fusion_tools_album_check_res", parcelable);
                    activity4.setResult(203, intent);
                    this.a.finish();
                    return;
                }
                Activity activity5 = this.a;
                Intent intent2 = new Intent();
                Object objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) aigcRecordPhotoCheckedResult.getResult());
                if (objFirstOrNull2 instanceof Parcelable) {
                    parcelable = (Parcelable) objFirstOrNull2;
                }
                intent2.putExtra("aigc_ugc_fusion_tools_album_check_res", parcelable);
                activity5.setResult(205, intent2);
                this.a.finish();
                return;
            }
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(this, 19));
        }
    }
}
