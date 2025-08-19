package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GL0;
import X.C0GL4;
import X.C406230Fpa;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.publish.Hotspot;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCEffectAlbumJumper extends C0GL4<Unit> {
    public final C406230Fpa LIZIZ;
    public final String LIZJ;
    public final Activity LIZLLL;
    public final AICreationModel LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final RecordInspireModel LJIILJJIL;
    public final InteractStickerStruct LJIILL;
    public final Map<String, String> LJIILLIIL;
    public final Creation LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final AICreationStickerInfo LJIJJ;
    public final Effect LJIJJLI;
    public final String LJIL;
    public final Map<String, String> LJJ;
    public final AICreationRetryContext LJJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.ss.android.ugc.aweme.services.composer.common.Creation, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.services.outside.IAvOutsideService r0 = com.ss.android.ugc.aweme.AvOutsideServiceImpl.LIZ()
            com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService r0 = r0.abTestService()
            boolean r0 = r0.abAICreationEnable()
            if (r0 != 0) goto L1b
            android.app.Activity r1 = r4.LIZLLL
            r0 = 2131829255(0x7f112207, float:1.9291474E38)
            java.lang.String r0 = X.C739390Ssg.LIZJ(r0)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            return
        L1b:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r4.LJIJJLI
            if (r0 != 0) goto L29
            com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader r1 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LIZ
            java.lang.String r0 = r4.LJIL
            r1.getClass()
            com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LJIIJ(r0)
        L29:
            boolean r0 = com.ss.android.ugc.aweme.property.AICreationMultipleStyles.LIZ()
            if (r0 == 0) goto L36
            r0 = 0
            X.C0G48.LIZ(r0)
            X.C0G48.LIZIZ(r0)
        L36:
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 495(0x1ef, float:6.94E-43)
            r1.<init>(r4, r0)
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = com.ss.android.ugc.aweme.services.composer.common.CreationDslKt.creation(r1)
            r3.element = r1
            X.0Fpa r0 = r4.LIZIZ
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.services.composer.common.Creation, com.ss.android.ugc.aweme.services.composer.common.Creation> r0 = r0.LIZ
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.invoke(r1)
            if (r0 != 0) goto L56
        L54:
            T r0 = r3.element
        L56:
            r3.element = r0
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r2 = r0.getOrNull()
            if (r2 == 0) goto L6a
            java.lang.String r1 = r4.LIZJ
            X.0GbC r0 = new X.0GbC
            r0.<init>()
            r2.asyncService(r1, r0)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumJumper.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectAlbumJumper(C0GL0 commonData, C406230Fpa bizData) {
        Activity activity;
        String shootEnterFrom;
        String str;
        String str2;
        String string;
        String activityMobJson;
        String activityExtraJson;
        RecordInspireModel recordInspireModel;
        InteractStickerStruct interactStickerStructLJIIIZ;
        Map<String, String> passthoughMobParams;
        Creation creation;
        String sentenceId;
        CommerceModel commerceModel;
        String keyword;
        DataConfig dataConfig;
        DataConfigCompat dataConfigCompat;
        Creation creation2;
        Creation creation3;
        PublishComposer publish;
        Hotspot hotspot;
        Creation creation4;
        PublishComposer publish2;
        Hotspot hotspot2;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        EditReportModel editReportModel5;
        String shootWay;
        EditReportModel editReportModel6;
        String enterFrom;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        String str3 = "AIGCEffectAlbumJumper";
        this.LIZJ = "AIGCEffectAlbumJumper";
        Context context = commonData.LIZ;
        AICreationStickerInfo aiCreationStickerInfo = null;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            this.LIZLLL = activity;
            this.LJ = commonData.LIZJ;
            this.LJFF = commonData.LIZLLL;
            ShortVideoContext shortVideoContext = commonData.LIZIZ;
            this.LJI = (shortVideoContext == null || (editReportModel6 = shortVideoContext.getEditReportModel()) == null || (enterFrom = editReportModel6.getEnterFrom()) == null) ? "AIGCEffectAlbumJumper" : enterFrom;
            ShortVideoContext shortVideoContext2 = commonData.LIZIZ;
            if (shortVideoContext2 != null && (editReportModel5 = shortVideoContext2.getEditReportModel()) != null && (shootWay = editReportModel5.getShootWay()) != null) {
                str3 = shootWay;
            }
            this.LJII = str3;
            ShortVideoContext shortVideoContext3 = commonData.LIZIZ;
            if (shortVideoContext3 != null && (editReportModel4 = shortVideoContext3.getEditReportModel()) != null) {
                shootEnterFrom = editReportModel4.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            this.LJIIIIZZ = shootEnterFrom;
            ShortVideoContext shortVideoContext4 = commonData.LIZIZ;
            if (shortVideoContext4 != null) {
                str = shortVideoContext4.b4;
            } else {
                str = null;
            }
            this.LJIIIZ = str;
            if (shortVideoContext4 != null) {
                str2 = shortVideoContext4.d5;
            } else {
                str2 = null;
            }
            this.LJIIJ = str2;
            if (shortVideoContext4 != null) {
                string = Integer.valueOf(shortVideoContext4.X4).toString();
            } else {
                string = null;
            }
            this.LJIIJJI = string;
            ShortVideoContext shortVideoContext5 = commonData.LIZIZ;
            if (shortVideoContext5 != null && (editReportModel3 = shortVideoContext5.getEditReportModel()) != null) {
                activityMobJson = editReportModel3.getActivityMobJson();
            } else {
                activityMobJson = null;
            }
            this.LJIIL = activityMobJson;
            ShortVideoContext shortVideoContext6 = commonData.LIZIZ;
            if (shortVideoContext6 != null && (editReportModel2 = shortVideoContext6.getEditReportModel()) != null) {
                activityExtraJson = editReportModel2.getActivityExtraJson();
            } else {
                activityExtraJson = null;
            }
            this.LJIILIIL = activityExtraJson;
            ShortVideoContext shortVideoContext7 = commonData.LIZIZ;
            if (shortVideoContext7 != null) {
                recordInspireModel = shortVideoContext7.M6;
            } else {
                recordInspireModel = null;
            }
            this.LJIILJJIL = recordInspireModel;
            if (shortVideoContext7 != null) {
                interactStickerStructLJIIIZ = shortVideoContext7.LJIIIZ();
            } else {
                interactStickerStructLJIIIZ = null;
            }
            this.LJIILL = interactStickerStructLJIIIZ;
            ShortVideoContext shortVideoContext8 = commonData.LIZIZ;
            if (shortVideoContext8 != null && (editReportModel = shortVideoContext8.getEditReportModel()) != null) {
                passthoughMobParams = editReportModel.getPassthoughMobParams();
            } else {
                passthoughMobParams = null;
            }
            this.LJIILLIIL = passthoughMobParams;
            ShortVideoContext shortVideoContext9 = commonData.LIZIZ;
            if (shortVideoContext9 != null) {
                creation = shortVideoContext9.U6;
            } else {
                creation = null;
            }
            this.LJIIZILJ = creation;
            if (shortVideoContext9 == null || (creation4 = shortVideoContext9.U6) == null || (publish2 = creation4.getPublish()) == null || (hotspot2 = publish2.getHotspot()) == null || (sentenceId = hotspot2.getHotspotId()) == null) {
                ShortVideoContext shortVideoContext10 = commonData.LIZIZ;
                if (shortVideoContext10 != null && (commerceModel = shortVideoContext10.L0) != null) {
                    sentenceId = commerceModel.getSentenceId();
                } else {
                    sentenceId = null;
                }
            }
            this.LJIJ = sentenceId;
            ShortVideoContext shortVideoContext11 = commonData.LIZIZ;
            if (shortVideoContext11 == null || (creation3 = shortVideoContext11.U6) == null || (publish = creation3.getPublish()) == null || (hotspot = publish.getHotspot()) == null || (keyword = hotspot.getKeyword()) == null) {
                ShortVideoContext shortVideoContext12 = commonData.LIZIZ;
                if (shortVideoContext12 != null) {
                    keyword = shortVideoContext12.Z4;
                } else {
                    keyword = null;
                }
            }
            this.LJIJI = keyword;
            ShortVideoContext shortVideoContext13 = commonData.LIZIZ;
            if (shortVideoContext13 != null && (creation2 = shortVideoContext13.U6) != null) {
                dataConfig = creation2.getDataConfig();
            } else {
                dataConfig = null;
            }
            if ((dataConfig instanceof DataConfigCompat) && (dataConfigCompat = (DataConfigCompat) dataConfig) != null) {
                aiCreationStickerInfo = dataConfigCompat.getAiCreationStickerInfo();
            }
            this.LJIJJ = aiCreationStickerInfo;
            this.LJIJJLI = commonData.LIZJ.getEffect();
            this.LJIL = commonData.LIZJ.getEffectList();
            this.LJJ = commonData.LIZJ.getExtra();
            this.LJJI = commonData.LIZJ.getLoraRetryContext();
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }
}
