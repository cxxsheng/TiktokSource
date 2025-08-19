package com.ss.android.ugc.aweme.shortvideo.creation_jumper;

import X.C0GE0;
import X.C0GJP;
import X.C0GL0;
import X.C0GL4;
import X.C0GM7;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.utils.AILivePhotoWatermarkUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS2S3300000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AIGCLoraSyncJumper extends C0GL4<Boolean> {
    public final C0GM7 LIZIZ;
    public final Context LIZJ;
    public final ShortVideoContext LIZLLL;
    public final String LJ;
    public final Effect LJFF;
    public final AIGCUGCLORAData LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final AIGCMobData LJIIJJI;
    public final List<String> LJIIL;

    public final Boolean LIZIZ() {
        if (this.LIZIZ.LIZIZ.isEmpty()) {
            C1G59.LJII(C0GE0.LIZIZ, "aigc_sync", "portrait urls empty");
            return Boolean.FALSE;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, this.LIZJ);
            return Boolean.FALSE;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C0GJP.LIZ;
        C0GJP.LJIIIIZZ(this.LIZIZ.LIZ);
        AILivePhotoWatermarkUtils.LIZIZ();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIGCLoraSyncJumper$jump$1(this, jCurrentTimeMillis, null), 3, null);
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraSyncJumper(C0GL0 commonData, C0GM7 bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZ;
        this.LIZLLL = commonData.LIZIZ;
        this.LJ = commonData.LIZJ.getEffectList();
        this.LJFF = commonData.LIZJ.getEffect();
        this.LJI = commonData.LIZJ.getUgcLoraData();
        this.LJII = commonData.LIZJ.getPresetMusic();
        this.LJIIIIZZ = commonData.LIZLLL;
        this.LJIIIZ = commonData.LIZJ.getAiEntrance();
        this.LJIIJ = commonData.LIZJ.getAiType();
        this.LJIIJJI = commonData.LIZJ.getAigcMobData();
        this.LJIIL = commonData.LIZJ.getModelIdList();
    }

    public final void LIZ(Context context, Effect effect, String str, String str2, String str3, String str4) {
        String enterMethod;
        String shootWay;
        String string;
        FeatureConfig featureConfig;
        FlowConfig flowConfig;
        Activity topActivity;
        PublishNoLandingStack publishNoLandingStack;
        EditReportModel editReportModel;
        Creation creation;
        Creation creation2;
        String strLJJI;
        FeatureConfig featureConfig2;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorEffect effect2;
        Creation creation3;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        List<String> music;
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(context.getContentResolver(), str2);
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.setEnterFrom("aigc_sync_image");
        infiniComposer.pack(new ALambdaS2S3300000_9(str2, imageInfo, effect, str3, this, str4, 2));
        String str5 = this.LJII;
        if (str5 != null || (effect != null && (music = effect.getMusic()) != null && (str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null)) {
            infiniComposer.audio(new ALambdaS60S1000000_9(str5, 33));
        } else {
            infiniComposer.audio(AFLambdaS362S0000000_9.get$arr$(341));
        }
        CreationData creationData = new CreationData();
        creationData.setRestoreType(0);
        creationData.getEditorData().setEnterFrom("aigc_sync_image");
        creationData.getEditContextModel().setCreationId(str);
        creationData.getPublishModel().setCoverImagePath(str2);
        EditReportModel editReportModel4 = creationData.getEditReportModel();
        ShortVideoContext shortVideoContext = this.LIZLLL;
        if (shortVideoContext == null || (editReportModel3 = shortVideoContext.getEditReportModel()) == null || (enterMethod = editReportModel3.getEnterMethod()) == null) {
            enterMethod = "";
        }
        editReportModel4.setEnterMethod(enterMethod);
        EditReportModel editReportModel5 = creationData.getEditReportModel();
        ShortVideoContext shortVideoContext2 = this.LIZLLL;
        if (shortVideoContext2 != null && (editReportModel2 = shortVideoContext2.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        editReportModel5.setShootWay(shootWay);
        StickerInfo stickerInfo = creationData.getStickerInfo();
        if (effect != null) {
            string = Integer.valueOf(effect.getProvider()).toString();
        } else {
            string = null;
        }
        stickerInfo.setPropProvider(string);
        ShortVideoContext shortVideoContext3 = this.LIZLLL;
        if (shortVideoContext3 != null && (creation3 = shortVideoContext3.U6) != null) {
            featureConfig = creation3.getFeatureConfig();
        } else {
            featureConfig = null;
        }
        creationData.setFeatureConfig(featureConfig);
        if (effect != null && (strLJJI = C418540GMn.LJJI(effect)) != null && strLJJI.length() > 0 && (featureConfig2 = creationData.getFeatureConfig()) != null && (pageEditor = featureConfig2.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (effect2 = feature.getEffect()) != null) {
            effect2.setEnable(EnableMode.ENABLEMOEE_FORCE_OPEN);
        }
        ShortVideoContext shortVideoContext4 = this.LIZLLL;
        if (shortVideoContext4 != null && (creation2 = shortVideoContext4.U6) != null) {
            flowConfig = creation2.getFlowConfig();
        } else {
            flowConfig = null;
        }
        creationData.setFlowConfig(flowConfig);
        ShortVideoContext shortVideoContext5 = this.LIZLLL;
        if (shortVideoContext5 != null && (creation = shortVideoContext5.U6) != null) {
            creationData.setCreation(creation);
        }
        EditReportModel editReportModel6 = creationData.getEditReportModel();
        if (editReportModel6 != null && editReportModel6.getPublishNoLanding()) {
            Creation creation4 = creationData.getCreation();
            if (creation4 == null) {
                creation4 = CreationDslKt.creation(AFLambdaS362S0000000_9.get$arr$(340));
                creationData.setCreation(creation4);
            }
            creation4.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12(this, 809)));
            ShortVideoContext shortVideoContext6 = this.LIZLLL;
            if (shortVideoContext6 == null || (editReportModel = shortVideoContext6.getEditReportModel()) == null || (publishNoLandingStack = editReportModel.getPublishNoLandingStack()) == null) {
                publishNoLandingStack = PublishNoLandingStack.Companion.getPublishNoLandingStack(null);
            }
            creationData.getEditReportModel().setPublishNoLandingStack(publishNoLandingStack);
        }
        if (context instanceof Activity) {
            topActivity = (Activity) context;
        } else {
            topActivity = ActivityStack.getTopActivity();
        }
        if (topActivity != null) {
            C2268221DjV.LIZ().LJJIIJ().LJIILL(topActivity, infiniComposer, creationData, null);
            C1G59.LJIILJJIL(C0GE0.LIZIZ, "aigc_sync", "aigc sync jump to edit");
        }
    }
}
