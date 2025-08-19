package com.ss.android.ugc.gamora.recorder.aicreation;

import X.C0GJ5;
import X.C0GL0;
import X.C0GL4;
import X.C2236181CXl;
import X.C676260QXt;
import X.C677850Qbc;
import X.C8183031m;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCLoraMultiParticipantsJumper extends C0GL4<Unit> {
    public final C8183031m LIZIZ;
    public final Context LIZJ;
    public final AICreationModel LIZLLL;
    public final ShortVideoContext LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;

    public final void LIZJ() {
        Context context = this.LIZJ;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = this.LIZJ.getString(R.string.__res_0x7f111fc1);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
    }

    public final void LIZIZ() {
        String effectList;
        IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
        Context context = this.LIZJ;
        IAIGCLoraService.Business business = IAIGCLoraService.Business.Camera;
        boolean z = this.LJII;
        IAIGCLoraService.ICreateModelCallback iCreateModelCallback = new IAIGCLoraService.ICreateModelCallback() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCLoraMultiParticipantsJumper$jumpToCreateModel$1
            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
            public void onFailed(Integer num) {
            }

            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
            public void onSuccess(String str, AiPortraitModelListResponse aiPortraitModelListResponse) {
                this.this$0.LIZ(aiPortraitModelListResponse);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IAIGCLoraService.ICreateModelCallback
            public boolean onPause(String str, Function0<Unit> continuation) {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                continuation.invoke();
                return false;
            }
        };
        String string = this.LIZJ.getString(R.string.__res_0x7f11043c);
        String str = this.LJFF;
        String str2 = this.LJI;
        Integer LORA_AI_MATERIAL_TYPE_MULTI = C0GJ5.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(LORA_AI_MATERIAL_TYPE_MULTI, "LORA_AI_MATERIAL_TYPE_MULTI");
        int iIntValue = LORA_AI_MATERIAL_TYPE_MULTI.intValue();
        String aiEntrance = this.LIZLLL.getAiEntrance();
        if (aiEntrance == null) {
            aiEntrance = "";
        }
        IAIGCLoraService.MultiPortraitMobParam multiPortraitMobParam = new IAIGCLoraService.MultiPortraitMobParam(str, aiEntrance, str2, iIntValue, "create_effect", "");
        Effect effect = this.LIZLLL.getEffect();
        if (effect == null || (effectList = effect.getEffectId()) == null) {
            effectList = this.LIZLLL.getEffectList();
        }
        iAIGCLoraServiceAigcLoraService.createModel(context, business, z, iCreateModelCallback, string, multiPortraitMobParam, effectList);
    }

    public final void LIZ(AiPortraitModelListResponse aiPortraitModelListResponse) {
        List<ImageUrlStruct> list;
        C2236181CXl.LIZ(this.LJII);
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "ai_creation_model", this.LIZLLL);
        FragmentBundleDataDelegateKt.put(bundle, "short_video_context", this.LJ);
        Aweme aweme = this.LIZIZ.LIZ;
        if (aweme != null) {
            list = aweme.images;
        } else {
            list = null;
        }
        FragmentBundleDataDelegateKt.put(bundle, "preview_images", list);
        FragmentBundleDataDelegateKt.put(bundle, "model_list_response", aiPortraitModelListResponse);
        FragmentBundleDataDelegateKt.put(bundle, "is_dark_mode", Boolean.valueOf(this.LJII));
        FragmentBundleDataDelegateKt.put(bundle, "enter_from", this.LJFF);
        FragmentBundleDataDelegateKt.put(bundle, "tab_name", this.LJIIIIZZ);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZJ, "//tools/ai_creation/multi_lora/choose");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraMultiParticipantsJumper(C0GL0 commonData, C8183031m bizData) {
        boolean zIsNightMode;
        String str;
        EditReportModel editReportModel;
        String shootWay;
        EditReportModel editReportModel2;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
        AICreationModel aICreationModel = commonData.LIZJ;
        this.LIZLLL = aICreationModel;
        ShortVideoContext shortVideoContext = commonData.LIZIZ;
        this.LJ = shortVideoContext;
        String str2 = "AIGCRecordServiceJumper";
        String enterFrom = (shortVideoContext == null || (editReportModel2 = shortVideoContext.getEditReportModel()) == null || (enterFrom = editReportModel2.getEnterFrom()) == null) ? "AIGCRecordServiceJumper" : enterFrom;
        this.LJFF = enterFrom;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null && (shootWay = editReportModel.getShootWay()) != null) {
            str2 = shootWay;
        }
        this.LJI = str2;
        if (Intrinsics.areEqual(enterFrom, "prop_page")) {
            zIsNightMode = TiktokSkinHelper.isNightMode();
        } else {
            zIsNightMode = true;
        }
        this.LJII = zIsNightMode;
        Map<String, String> extra = aICreationModel.getExtra();
        if (extra != null) {
            str = extra.get("extra_inspire_category_name");
        } else {
            str = null;
        }
        this.LJIIIIZZ = str;
    }
}
