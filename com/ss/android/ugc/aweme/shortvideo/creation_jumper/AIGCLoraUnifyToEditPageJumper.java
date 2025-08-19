package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GGY;
import X.C0GL0;
import X.C0GL4;
import X.C0GM7;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkUtils;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCLoraUnifyToEditPageJumper extends C0GL4<Boolean> {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final C0GM7 LIZIZ;
    public final AICreationModel LIZJ;
    public final Context LIZLLL;
    public final AICreationRetryContext LJ;
    public final ShortVideoContext LJFF;
    public final String LJI;
    public final String LJII;
    public final Effect LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final AIGCMobData LJIIL;
    public final List<AigcRefImageResource> LJIILIIL;
    public final List<String> LJIILJJIL;
    public final String LJIILL;
    public final AIGCUGCLORAData LJIILLIIL;

    public final Boolean LIZIZ() {
        String shootWay;
        String aiTabName;
        String strLJIIJ;
        String strLJJ;
        String aigcGeneratedMode;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        if (this.LIZIZ.LIZIZ.isEmpty()) {
            C1G59.LJII(C0GGY.LIZIZ, "AIGCLoraUnifyToEditPageJumper", "portrait urls empty");
            return Boolean.FALSE;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.LIZLLL);
            return Boolean.FALSE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String aigcGenerateResourceType = this.LIZJ.getAigcGenerateResourceType();
        if (aigcGenerateResourceType != null) {
            linkedHashMap.put("lora_ai_ugc_type", aigcGenerateResourceType);
        }
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        ShortVideoContext shortVideoContext = this.LJFF;
        String enterFrom = null;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        String effectList = this.LIZJ.getEffectList();
        AIGCUGCLORAData ugcLoraData = this.LIZJ.getUgcLoraData();
        if (ugcLoraData != null) {
            aiTabName = ugcLoraData.getAiTabName();
        } else {
            aiTabName = null;
        }
        Effect effect = this.LIZJ.getEffect();
        if (effect == null || (strLJIIJ = C418540GMn.LJIIJ(effect)) == null) {
            strLJIIJ = "lora_ai_ugc";
        }
        Effect effect2 = this.LIZJ.getEffect();
        if (effect2 != null) {
            strLJJ = C418540GMn.LJJ(effect2);
        } else {
            strLJJ = null;
        }
        String aigcCreateWay = this.LIZJ.getAigcCreateWay();
        AIGCUGCLORAData ugcLoraData2 = this.LIZJ.getUgcLoraData();
        if (ugcLoraData2 != null) {
            aigcGeneratedMode = ugcLoraData2.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode = null;
        }
        List<String> list = this.LJIILJJIL;
        String str = this.LJIIJ;
        if (str == null) {
            ShortVideoContext shortVideoContext2 = this.LJFF;
            if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
                enterFrom = editReportModel.getEnterFrom();
            }
        } else {
            enterFrom = str;
        }
        iAIGCMobServiceLJJLIIIJJIZ.LIZLLL(shootWay, enterFrom, effectList, aiTabName, Boolean.FALSE, null, strLJIIJ, strLJJ, aigcCreateWay, null, aigcGeneratedMode, null, list, linkedHashMap);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AILivePhotoWatermarkUtils.LIZIZ();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraUnifyToEditPageJumper$jump$1(this, jCurrentTimeMillis, compositeDisposable, null), 3, null).invokeOnCompletion(new ALambdaS893S0100000_9(compositeDisposable, 499));
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraUnifyToEditPageJumper(C0GL0 commonData, C0GM7 bizData) {
        List<AigcRefImageResource> refImageResources;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        AICreationModel aICreationModel = commonData.LIZJ;
        this.LIZJ = aICreationModel;
        this.LIZLLL = commonData.LIZ;
        this.LJ = aICreationModel.getLoraRetryContext();
        this.LJFF = commonData.LIZIZ;
        this.LJI = commonData.LIZLLL;
        this.LJII = aICreationModel.getEffectList();
        this.LJIIIIZZ = aICreationModel.getEffect();
        this.LJIIIZ = aICreationModel.getPresetMusic();
        this.LJIIJ = commonData.LJI;
        this.LJIIJJI = aICreationModel.getAiEntrance();
        this.LJIIL = aICreationModel.getAigcMobData();
        AIGCUGCLORAData ugcLoraData = aICreationModel.getUgcLoraData();
        if (ugcLoraData != null) {
            refImageResources = ugcLoraData.getRefImageResources();
        } else {
            refImageResources = null;
        }
        this.LJIILIIL = refImageResources;
        this.LJIILJJIL = commonData.LIZJ.getModelIdList();
        this.LJIILL = aICreationModel.getAigcGenerateResourceType();
        AIGCUGCLORAData ugcLoraData2 = aICreationModel.getUgcLoraData();
        if (ugcLoraData2 != null) {
            this.LJIILLIIL = ugcLoraData2;
        } else {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0305  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper r18, android.content.Context r19, java.lang.String r20, java.lang.String r21, java.util.List r22, java.lang.String r23, java.lang.String r24, com.ss.android.ugc.effectmanager.effect.model.Effect r25, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r26, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData r27, com.ss.android.ugc.aweme.shortvideo.AVMusic r28) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper.LIZ(com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCLoraUnifyToEditPageJumper, android.content.Context, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData, com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
    }
}
