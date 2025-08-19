package kotlin.jvm.internal;

import X.C0G77;
import X.C0QOZ;
import X.C0QUF;
import X.C0RE4;
import X.C0RMI;
import X.C0RPX;
import X.C0RRX;
import X.C0T5V;
import X.C0T70;
import X.C163100d8;
import X.C221300mW;
import X.C221400mX;
import X.C2352701GwT;
import X.C425790Gg2;
import X.C430810Go8;
import X.C526060KdN;
import X.C526220Kdd;
import X.C677720QbP;
import X.C684830Qms;
import X.C687470Qr8;
import X.C687760Qrb;
import X.C691130Qx2;
import X.C692320Qyx;
import X.C693630R2o;
import X.C699470RPa;
import X.C699480RPb;
import X.C699720RPz;
import X.C700350RSk;
import X.C700410RSq;
import X.C701330RWe;
import X.C707290Ri0;
import X.C739690StA;
import X.InterfaceC688630Qt0;
import X.InterfaceC705870Rfi;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenForPublishPageResultImpl;
import com.ss.android.ugc.aweme.album.api.impl.InfiniReChosenForEditPageResultImpl;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.widget.FastScrollDispatcher;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.camera.CameraLeakCheckLogicComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.privewedit.ImageEditPreviewComponent;
import com.ss.android.ugc.aweme.property.EffectAndTemplateIssueFix;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.RecordDelayConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.EffectPanelCategory;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.EditPerfMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.EnablePIEMFpsMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordAsyncLoadingScene;
import com.ss.android.ugc.aweme.shortvideo.ui.SensorHandler;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordRootScene$bindComponents$3$6$1$3;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.channel.EffectExchangeMsgResolver;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent;
import com.ss.android.ugc.aweme.sticker.handler.PrivacyNoticeStickerHandler;
import com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.mob.impl.AVUploadPicStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetLoadMob;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipMob;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EnterRecordPreloadModel;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideEffectComponent;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import com.ss.android.ugc.aweme.toolbar.optimize.config.FlashConfig;
import com.ss.android.ugc.aweme.tools.infini.aitext.InfiniAiTextComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.editor.EditMusicController;
import com.ss.android.ugc.gamora.editor.image.ImageEditingMusicController;
import com.ss.android.ugc.gamora.editor.text.TextTopScene;
import com.ss.android.ugc.gamora.editor.text.preview.TextEditingMusicController;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ALambdaS141S1100000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(C526220Kdd c526220Kdd, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c526220Kdd;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(C687470Qr8 c687470Qr8, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c687470Qr8;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(C0RMI c0rmi, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0rmi;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(C700350RSk c700350RSk, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c700350RSk;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(C700410RSq c700410RSq, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c700410RSq;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(InfiniChosenForPublishPageResultImpl infiniChosenForPublishPageResultImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniChosenForPublishPageResultImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(InfiniReChosenForEditPageResultImpl infiniReChosenForEditPageResultImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniReChosenForEditPageResultImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(AvAlbumModel avAlbumModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = avAlbumModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(FastScrollDispatcher fastScrollDispatcher, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = fastScrollDispatcher;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(CameraLeakCheckLogicComponent cameraLeakCheckLogicComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cameraLeakCheckLogicComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(ImageEditPreviewComponent imageEditPreviewComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageEditPreviewComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(ShortVideoContext shortVideoContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = shortVideoContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(EditPerfMobHelper editPerfMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editPerfMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(VideoPublishEditModel videoPublishEditModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(RecordAsyncLoadingScene recordAsyncLoadingScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordAsyncLoadingScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(PublishPerfMobHelper publishPerfMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishPerfMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(EffectExchangeMsgResolver effectExchangeMsgResolver, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = effectExchangeMsgResolver;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(PrivacyNoticeStickerHandler privacyNoticeStickerHandler, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = privacyNoticeStickerHandler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(AVStickerMobHelper aVStickerMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVStickerMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(AVUploadPicStickerMobHelper aVUploadPicStickerMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVUploadPicStickerMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(RecordSlideEffectComponent recordSlideEffectComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordSlideEffectComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(DiyPropMobHelper diyPropMobHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = diyPropMobHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(FlashConfig flashConfig, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = flashConfig;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(InfiniAiTextComponent infiniAiTextComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniAiTextComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(InfiniFilterUIComponent infiniFilterUIComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniFilterUIComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(FilterUIComponent filterUIComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = filterUIComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(GenericTemplateCutComponent genericTemplateCutComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericTemplateCutComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(InfiniMusicPanelComponent infiniMusicPanelComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniMusicPanelComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniPublishMusicPanelComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(BaseMvMediaGoNextImpl baseMvMediaGoNextImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseMvMediaGoNextImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(EditMusicController editMusicController, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editMusicController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(ImageEditingMusicController imageEditingMusicController, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageEditingMusicController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(TextTopScene textTopScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = textTopScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(TextEditingMusicController textEditingMusicController, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = textEditingMusicController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = storyBaseRecordChooseMusicComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1100000_16(String str, String str2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1100000_16(Map map, Map<String, Long> map2, String str) {
        super(1);
        this.$t = str;
        this.l1 = map;
        this.s0 = map2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step(aLambdaS141S1100000_16.s0, (Long) aLambdaS141S1100000_16.l1);
        path.pathEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        IPerfStepMonitor.IBuilder pathStart = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(pathStart, "$this$pathStart");
        pathStart.step(aLambdaS141S1100000_16.s0, (Long) aLambdaS141S1100000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        path.step(aLambdaS141S1100000_16.s0, (Long) aLambdaS141S1100000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.step(aLambdaS141S1100000_16.s0, (Long) aLambdaS141S1100000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniChosenForPublishPageResultImpl) aLambdaS141S1100000_16.l1).LJIIIIZZ(aLambdaS141S1100000_16.s0, it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniReChosenForEditPageResultImpl) aLambdaS141S1100000_16.l1).LJIIIIZZ(aLambdaS141S1100000_16.s0, it);
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<? extends String, ? extends String> mapLIZ = SlideSlipMob.LIZ((ShortVideoContext) aLambdaS141S1100000_16.l1);
        mapLIZ.put("enter_method", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam(mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((FastScrollDispatcher) aLambdaS141S1100000_16.l1).LJFF(aLambdaS141S1100000_16.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((FastScrollDispatcher) aLambdaS141S1100000_16.l1).LJFF(aLambdaS141S1100000_16.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((FastScrollDispatcher) aLambdaS141S1100000_16.l1).LJFF(aLambdaS141S1100000_16.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MvChoosePhotoScene mvChoosePhotoScene = (MvChoosePhotoScene) aLambdaS141S1100000_16.l1;
        creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("next_page", aLambdaS141S1100000_16.s0), TuplesKt.to("pre_page", mvChoosePhotoScene.getPrePage(mvChoosePhotoScene.getAvAlbumModel()))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", 13);
        CameraLeakCheckLogicComponent cameraLeakCheckLogicComponent = (CameraLeakCheckLogicComponent) aLambdaS141S1100000_16.l1;
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) cameraLeakCheckLogicComponent.c.getValue(cameraLeakCheckLogicComponent, CameraLeakCheckLogicComponent.f8853m[0])).F);
        creativeMobEvent.appendParam("extra_msg", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("online", Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", 14);
        CameraLeakCheckLogicComponent cameraLeakCheckLogicComponent = (CameraLeakCheckLogicComponent) aLambdaS141S1100000_16.l1;
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) cameraLeakCheckLogicComponent.c.getValue(cameraLeakCheckLogicComponent, CameraLeakCheckLogicComponent.f8853m[0])).F);
        creativeMobEvent.appendParam("extra_msg", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("online", Boolean.TRUE);
        creativeMobEvent.appendParam("camera_type", "main_camera");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJ(aLambdaS141S1100000_16.s0, ProfileManager.VERSION, null);
        CreativePermissionMob.LJFF(aLambdaS141S1100000_16.s0, "confirm");
        CreativePermissionMob.LJII(aLambdaS141S1100000_16.s0);
        Function0 function0 = (Function0) aLambdaS141S1100000_16.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJ(aLambdaS141S1100000_16.s0, "2", null);
        CreativePermissionMob.LJFF(aLambdaS141S1100000_16.s0, "deny");
        CreativePermissionMob.LJII(aLambdaS141S1100000_16.s0);
        Function0 function0 = (Function0) aLambdaS141S1100000_16.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List permissions = (List) obj;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJ(aLambdaS141S1100000_16.s0, "3", null);
        CreativePermissionMob.LJFF(aLambdaS141S1100000_16.s0, "deny");
        CreativePermissionMob.LJII(aLambdaS141S1100000_16.s0);
        Function1 function1 = (Function1) aLambdaS141S1100000_16.l1;
        if (function1 != null) {
            function1.invoke(permissions);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        String str = aLambdaS141S1100000_16.s0;
        Intrinsics.checkNotNull(str);
        audio.setAutoLoadMusicId(str);
        audio.setSelectedFrom(((ShortVideoContext) aLambdaS141S1100000_16.l1).g);
        audio.setEnableLoop(((ShortVideoContext) aLambdaS141S1100000_16.l1).b.E);
        audio.setMusicRecType(((ShortVideoContext) aLambdaS141S1100000_16.l1).l);
        audio.setImportMusicId(((ShortVideoContext) aLambdaS141S1100000_16.l1).A5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C700410RSq) aLambdaS141S1100000_16.l1).a.F);
        creativeMobEvent.appendParam("shoot_way", ((C700410RSq) aLambdaS141S1100000_16.l1).a.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("to_status", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", RecordPermissionMob.LIZIZ(aLambdaS141S1100000_16.s0));
        creativeMobEvent.appendParam("permission_type", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        if (Intrinsics.areEqual((Boolean) aLambdaS141S1100000_16.l1, Boolean.TRUE)) {
            creativeMobEvent.appendParam("continuous_popup", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJ(aLambdaS141S1100000_16.s0, ProfileManager.VERSION, null);
        CreativePermissionMob.LJFF(aLambdaS141S1100000_16.s0, "confirm");
        CreativePermissionMob.LJII(aLambdaS141S1100000_16.s0);
        Function0 function0 = (Function0) aLambdaS141S1100000_16.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJ(aLambdaS141S1100000_16.s0, "2", null);
        CreativePermissionMob.LJFF(aLambdaS141S1100000_16.s0, "deny");
        CreativePermissionMob.LJII(aLambdaS141S1100000_16.s0);
        Function0 function0 = (Function0) aLambdaS141S1100000_16.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        List permissions = (List) obj;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJ(aLambdaS141S1100000_16.s0, "3", null);
        CreativePermissionMob.LJFF(aLambdaS141S1100000_16.s0, "deny");
        CreativePermissionMob.LJII(aLambdaS141S1100000_16.s0);
        Function1 function1 = (Function1) aLambdaS141S1100000_16.l1;
        if (function1 != null) {
            function1.invoke(permissions);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        JSONObject jSONObject = new JSONObject(aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("duration", jSONObject.optString("duration", ""));
        creativeMobEvent.appendParam("info_ext", jSONObject.optString("info_ext", ""));
        creativeMobEvent.appendParam("from", "effect");
        creativeMobEvent.appendParam("prop_id", ((RecordStickerGreyCoreComponent) aLambdaS141S1100000_16.l1).curGrayEffectId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String strShootWay = ((PrivacyNoticeStickerHandler) aLambdaS141S1100000_16.l1).b.shootWay();
        String str = "";
        if (strShootWay == null) {
            strShootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", strShootWay);
        String str2 = aLambdaS141S1100000_16.s0;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("prop_id", str2);
        String strLIZLLL = ((PrivacyNoticeStickerHandler) aLambdaS141S1100000_16.l1).b.LIZLLL();
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        creativeMobEvent.appendParam("creation_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("creation_id", ((C0RRX) aLambdaS141S1100000_16.l1).LJ.F);
        creativeMobEvent.appendParam("shoot_way", "direct_shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((AVUploadPicStickerMobHelper) aLambdaS141S1100000_16.l1).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((AVUploadPicStickerMobHelper) aLambdaS141S1100000_16.l1).LIZ.F);
        creativeMobEvent.appendParam("prop_id", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((ShortVideoContext) aLambdaS141S1100000_16.l1).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS141S1100000_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - RecordPresetLoadMob.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        RecordStickerLogicComponent it = (RecordStickerLogicComponent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.G3.setRvScrollEndTime(System.currentTimeMillis());
        it.G3.setLastClickEffectId(aLambdaS141S1100000_16.s0);
        it.G3.setLastClickEffectTime((Long) aLambdaS141S1100000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        RecordStickerLogicComponent it = (RecordStickerLogicComponent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.G3.setRvScrollEndTime(System.currentTimeMillis());
        it.G3.setLastClickEffectId(aLambdaS141S1100000_16.s0);
        it.G3.setLastClickEffectTime((Long) aLambdaS141S1100000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((DiyPropMobHelper) aLambdaS141S1100000_16.l1).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((DiyPropMobHelper) aLambdaS141S1100000_16.l1).LIZ.F);
        creativeMobEvent.appendParam("prop_id", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_way", ((DiyPropMobHelper) aLambdaS141S1100000_16.l1).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((DiyPropMobHelper) aLambdaS141S1100000_16.l1).LIZ.F);
        creativeMobEvent.appendParam("prop_id", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ((ShortVideoContext) aLambdaS141S1100000_16.l1);
        eventMapBuilderLIZ.appendParam("enter_from", aLambdaS141S1100000_16.s0);
        eventMapBuilderLIZ.appendParam("enter_method", "click");
        C691130Qx2.LIZ(eventMapBuilderLIZ);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        C2352701GwT setState = (C2352701GwT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Set<String> setPeekContent = ((GenericTemplateCutComponent) aLambdaS141S1100000_16.l1).getState().LJIIIZ.peekContent();
        setPeekContent.add(aLambdaS141S1100000_16.s0);
        return C2352701GwT.LIZ(setState, null, null, null, false, null, 0, 0L, false, null, new C693630R2o(setPeekContent), 1535);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_PHOTO);
        creativeMobEvent.appendParam("upload_type", "mv");
        long j = ((BaseMvMediaGoNextImpl) aLambdaS141S1100000_16.l1).h;
        if (j != 0) {
            creativeMobEvent.appendParam("duration", j);
        }
        creativeMobEvent.appendParam("mv_source_type", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        String str = aLambdaS141S1100000_16.s0;
        Intrinsics.checkNotNull(str);
        audio.setAutoLoadMusicId(str);
        audio.setSelectedFrom(((ShortVideoContext) aLambdaS141S1100000_16.l1).g);
        audio.setEnableLoop(((ShortVideoContext) aLambdaS141S1100000_16.l1).b.E);
        audio.setMusicRecType(((ShortVideoContext) aLambdaS141S1100000_16.l1).l);
        audio.setImportMusicId(((ShortVideoContext) aLambdaS141S1100000_16.l1).A5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C687470Qr8 c687470Qr8 = (C687470Qr8) aLambdaS141S1100000_16.l1;
        ShortVideoContext shortVideoContext = (ShortVideoContext) c687470Qr8.e.getValue(c687470Qr8, C687470Qr8.g[2]);
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("tab_name", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) throws JSONException {
        String string;
        JSONObject creativeMobEvent = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.put("status", "not_set");
        if (TextUtils.isEmpty(aLambdaS141S1100000_16.s0)) {
            creativeMobEvent.put("tab_name", "mp_homepage");
        } else {
            creativeMobEvent.put("tab_name", aLambdaS141S1100000_16.s0);
        }
        Bundle arguments = ((MvChoosePhotoScene) aLambdaS141S1100000_16.l1).getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            creativeMobEvent.put("element_from", string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getEnterMethod(), Intrinsics.areEqual(((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        creativeMobEvent.appendParam("search_params", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("search_id_list", VideoPublishEditModelExt.LJIIZILJ((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        creativeMobEvent.appendParam("search_result_id_list", VideoPublishEditModelExt.LJIJI((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        SearchPageStatus searchPageStatus;
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (((C526220Kdd) aLambdaS141S1100000_16.l1).LIZJ.isEmpty()) {
            searchPageStatus = SearchPageStatus.SEARCH_EMPTY_PAGE;
        } else {
            searchPageStatus = SearchPageStatus.SEARCH_RESULT_PAGE;
        }
        C526060KdN c526060KdN = new C526060KdN(((C526220Kdd) aLambdaS141S1100000_16.l1).LIZJ, true, null, null, 12);
        String str = aLambdaS141S1100000_16.s0;
        return C0QUF.LIZ(setState, c526060KdN, searchPageStatus, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, str, str, null, null, null, 3801084);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EditReportModel editReportModel;
        String shootWay;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContextLIZ = ((C700350RSk) aLambdaS141S1100000_16.l1).LIZLLL.LIZ();
        String str2 = "";
        if (shortVideoContextLIZ == null || (str = shortVideoContextLIZ.F) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        ShortVideoContext shortVideoContextLIZ2 = ((C700350RSk) aLambdaS141S1100000_16.l1).LIZLLL.LIZ();
        if (shortVideoContextLIZ2 != null && (editReportModel = shortVideoContextLIZ2.getEditReportModel()) != null && (shootWay = editReportModel.getShootWay()) != null) {
            str2 = shootWay;
        }
        creativeMobEvent.appendParam("shoot_way", str2);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("shoot_at", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(C425790Gg2.LIZ(((EditPerfMobHelper) aLambdaS141S1100000_16.l1).LIZ(), "pre_page"), C425790Gg2.LIZ(aLambdaS141S1100000_16.s0, "next_page"), C425790Gg2.LIZ(VideoPublishEditModelExtKt.LJIL(((EditPerfMobHelper) aLambdaS141S1100000_16.l1).b), "content_type"), C425790Gg2.LIZ(VideoPublishEditModelExtKt.LJJJJIZL(((EditPerfMobHelper) aLambdaS141S1100000_16.l1).b), "publish_content_type")));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("type", aLambdaS141S1100000_16.s0);
        C739690StA.LIZIZ((VideoPublishEditModel) aLambdaS141S1100000_16.l1, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        SearchPageStatus searchPageStatus;
        C0QUF postState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        if (((C526220Kdd) aLambdaS141S1100000_16.l1).LIZJ.isEmpty()) {
            searchPageStatus = SearchPageStatus.SEARCH_EMPTY_PAGE;
        } else {
            searchPageStatus = SearchPageStatus.SEARCH_RESULT_PAGE;
        }
        C526060KdN c526060KdN = new C526060KdN(((C526220Kdd) aLambdaS141S1100000_16.l1).LIZJ, true, null, null, 12);
        String str = aLambdaS141S1100000_16.s0;
        return C0QUF.LIZ(postState, c526060KdN, searchPageStatus, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, str, str, null, null, null, 3801084);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LIZ(creativeMobEvent, (Context) aLambdaS141S1100000_16.l1);
        boolean zLJ = CreativePermissionManager.LJ(1, (Context) aLambdaS141S1100000_16.l1);
        String str2 = ProfileManager.VERSION;
        if (!zLJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("camera", str);
        if (!CreativePermissionManager.LIZLLL(1, (Context) aLambdaS141S1100000_16.l1)) {
            str2 = "0";
        }
        creativeMobEvent.appendParam("mic", str2);
        creativeMobEvent.appendParam("enter_from", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        RecordPermissionMob.LIZ(creativeMobEvent, (Context) aLambdaS141S1100000_16.l1);
        boolean zLJ = CreativePermissionManager.LJ(1, (Context) aLambdaS141S1100000_16.l1);
        String str2 = ProfileManager.VERSION;
        if (!zLJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("camera", str);
        if (!CreativePermissionManager.LIZLLL(1, (Context) aLambdaS141S1100000_16.l1)) {
            str2 = "0";
        }
        creativeMobEvent.appendParam("mic", str2);
        creativeMobEvent.appendParam("enter_from", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pre_page", ((PublishPerfMobHelper) aLambdaS141S1100000_16.l1).d), TuplesKt.to("next_page", aLambdaS141S1100000_16.s0), TuplesKt.to("content_type", VideoPublishEditModelExtKt.LJIL(((PublishPerfMobHelper) aLambdaS141S1100000_16.l1).a)), TuplesKt.to("publish_content_type", VideoPublishEditModelExtKt.LJJJJIZL(((PublishPerfMobHelper) aLambdaS141S1100000_16.l1).a))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((EffectExchangeMsgResolver) aLambdaS141S1100000_16.l1).a.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((EffectExchangeMsgResolver) aLambdaS141S1100000_16.l1).a.getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", ((EffectExchangeMsgResolver) aLambdaS141S1100000_16.l1).a.getEditReportModel().getContentType());
        creativeMobEvent.appendParam("creation_id", ((EffectExchangeMsgResolver) aLambdaS141S1100000_16.l1).a.F);
        creativeMobEvent.appendParam("ai_text", aLambdaS141S1100000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        int i;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = aLambdaS141S1100000_16.s0;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        FlashMobMobHelper.LIZIZ = str2;
        InteractStickerStruct flashMobStruct = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getFlashMobStruct();
        if (flashMobStruct != null && (flashMobInfoStruct2 = flashMobStruct.flashMobInfo) != null) {
            str = flashMobInfoStruct2.text;
        } else {
            str = null;
        }
        it.appendParam("flash_mob_title", str);
        it.appendParam("shoot_enter_from", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootEnterFrom());
        InteractStickerStruct flashMobStruct2 = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getFlashMobStruct();
        if (flashMobStruct2 != null && (flashMobInfoStruct = flashMobStruct2.flashMobInfo) != null) {
            i = flashMobInfoStruct.type;
        } else {
            i = 0;
        }
        it.appendParam("flash_mob_type", i);
        FlashMobMobHelper.LIZLLL(((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getActivityMobJson(), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVStickerMobHelper aVStickerMobHelper = (AVStickerMobHelper) aLambdaS141S1100000_16.l1;
        String tabType = aLambdaS141S1100000_16.s0;
        aVStickerMobHelper.getClass();
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (Intrinsics.areEqual(tabType, "slide_bar")) {
            return "拍摄页_prop_panel_slider_bar";
        }
        if (TextUtils.equals(it, "Search")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("拍摄页_prop_panel_面板_");
            sb.append(it);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("拍摄页_prop_panel_面板_");
        sb2.append(it);
        return StringBuilderCache.release(sb2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        InterfaceC705870Rfi start = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(start, "$this$start");
        if (EnablePIEMFpsMonitor.LIZ()) {
            start.LJ();
        }
        C707290Ri0.LIZ(start, ((RecordSlideEffectComponent) aLambdaS141S1100000_16.l1).getShortVideoContext());
        C707290Ri0.LIZIZ(start);
        start.param("fetch_count", CategoryEffectFetchByPageExperiment.firstFetchCount());
        start.param("is_first_open", !((RecordSlideEffectComponent) aLambdaS141S1100000_16.l1).y);
        start.param("panel_enter_method", aLambdaS141S1100000_16.s0);
        Long panelInfoInvokeTime = ((RecordSlideEffectComponent) aLambdaS141S1100000_16.l1).getShortVideoContext().LJIILLIIL().getPanelInfoInvokeTime();
        if (panelInfoInvokeTime != null) {
            start.param("dur_preload_panel_info", start.getCurrentTimeMs() - panelInfoInvokeTime.longValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        Map<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InfiniAiTextComponent infiniAiTextComponent = (InfiniAiTextComponent) aLambdaS141S1100000_16.l1;
        Map<String, Map<String, String>> composerMob = ((CreationData) infiniAiTextComponent.b.getValue(infiniAiTextComponent, InfiniAiTextComponent.f13172m[0])).getPassThroughData().getComposerMob();
        if (composerMob != null && (map = composerMob.get(aLambdaS141S1100000_16.s0)) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = ((AvAlbumModel) aLambdaS141S1100000_16.l1).i;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = ((AvAlbumModel) aLambdaS141S1100000_16.l1).c;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("shoot_way", str2);
        creativeMobEvent.appendParam("tab_name", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("entrance_name", ((AvAlbumModel) aLambdaS141S1100000_16.l1).k4);
        AvAlbumMobUtilsKt.LJ(creativeMobEvent, (AvAlbumModel) aLambdaS141S1100000_16.l1);
        AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, (AvAlbumModel) aLambdaS141S1100000_16.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((TextTopScene) aLambdaS141S1100000_16.l1).LLJJL().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("search_params", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("shoot_way", ((TextTopScene) aLambdaS141S1100000_16.l1).LLJJL().getEditReportModel().getShootWay());
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((TextTopScene) aLambdaS141S1100000_16.l1).LLJJL().getEditReportModel().getEnterMethod(), Intrinsics.areEqual(((TextTopScene) aLambdaS141S1100000_16.l1).LLJJL().getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("music_selected_from", "edit_page_auto_load");
        creativeMobEvent.appendParam("shoot_way", ((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getEditReportModel().getShootWay());
        String stickers = ((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getStickers();
        if (stickers == null) {
            stickers = "";
        }
        creativeMobEvent.appendParam("prop_id", stickers);
        if (((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getEditMusicModel().getMMusicRecType() > -1) {
            creativeMobEvent.appendParam("music_rec_type", ((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getEditMusicModel().getMMusicRecType());
        }
        if (((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getEditMusicModel().getMMusicShowRank() > -1) {
            creativeMobEvent.appendParam("music_show_rank", ((ImageEditPreviewComponent) aLambdaS141S1100000_16.l1).W0().getEditMusicModel().getMMusicShowRank());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String shootWay;
        Effect currentEffect;
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C0RMI) aLambdaS141S1100000_16.l1).LJFF.F);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        String str = aLambdaS141S1100000_16.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("music_id", str);
        creativeMobEvent.appendParam("music_selected_from", ((C0RMI) aLambdaS141S1100000_16.l1).LJFF.g);
        EditReportModel editReportModel = ((C0RMI) aLambdaS141S1100000_16.l1).LJFF.getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        InterfaceC688630Qt0 interfaceC688630Qt0Invoke = ((C0RMI) aLambdaS141S1100000_16.l1).LJ.invoke();
        if (interfaceC688630Qt0Invoke != null && (currentEffect = interfaceC688630Qt0Invoke.getCurrentEffect()) != null && (effectId = currentEffect.getEffectId()) != null) {
            str2 = effectId;
        }
        creativeMobEvent.appendParam("prop_id", str2);
        creativeMobEvent.appendParam("is_merge", C701330RWe.LJIJJLI(((C0RMI) aLambdaS141S1100000_16.l1).LJFF) ? 1 : 0);
        creativeMobEvent.appendParam("is_teen_mode", C692320Qyx.LIZ() ? 1 : 0);
        int i = ((C0RMI) aLambdaS141S1100000_16.l1).LJFF.l;
        if (i > -1) {
            creativeMobEvent.appendParam("music_rec_type", i);
        }
        int i2 = ((C0RMI) aLambdaS141S1100000_16.l1).LJFF.f12358m;
        if (i2 > -1) {
            creativeMobEvent.appendParam("music_show_rank", i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (Intrinsics.areEqual(aLambdaS141S1100000_16.s0, "content_clean_click")) {
            creativeMobEvent.appendParam("ai_upload_entrance", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).aiUploadEntrance);
            creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
            creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
            creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditContextModel().getCreationId());
            creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootWay());
            creativeMobEvent.appendParam("mv_id", MobUtilsKt.LJJJJZI((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
            creativeMobEvent.appendParam("mv_request_id", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getSmartVideoExtra().get("mv_request_id"));
            C0T5V.LIZIZ((VideoPublishEditModel) aLambdaS141S1100000_16.l1, creativeMobEvent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_method", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("entrance", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootEntrance());
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        if (((VideoPublishEditModel) aLambdaS141S1100000_16.l1).isInCoverEditPage()) {
            str = "cover_editor_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        MobUtilsKt.LJJIJLIJ((VideoPublishEditModel) aLambdaS141S1100000_16.l1, creativeMobEvent);
        if (((VideoPublishEditModel) aLambdaS141S1100000_16.l1).isKtvMode()) {
            C739690StA.LIZIZ((VideoPublishEditModel) aLambdaS141S1100000_16.l1, creativeMobEvent);
        }
        if (VideoPublishEditModelExt.LJJIJIL((VideoPublishEditModel) aLambdaS141S1100000_16.l1)) {
            creativeMobEvent.appendParam("is_commerce_comment", 1);
        }
        if (((VideoPublishEditModel) aLambdaS141S1100000_16.l1).isQuickShareToEditPage()) {
            creativeMobEvent.appendParam("fast_share_enter_source", "caption");
        }
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS141S1100000_16.l1, creativeMobEvent);
        if (Intrinsics.areEqual(aLambdaS141S1100000_16.s0, "click_button")) {
            C677720QbP.LIZ(creativeMobEvent, (VideoPublishEditModel) aLambdaS141S1100000_16.l1, "text");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[7];
        String creationId = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", creationId);
        pairArr[1] = TuplesKt.to("enter_from", "video_edit_page");
        pairArr[2] = TuplesKt.to("prop_list", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getStickers());
        pairArr[3] = TuplesKt.to("search_params", aLambdaS141S1100000_16.s0);
        String shootWay = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootWay();
        if (shootWay != null) {
            str = shootWay;
        }
        pairArr[4] = TuplesKt.to("shoot_way", str);
        pairArr[5] = TuplesKt.to("search_id_list", VideoPublishEditModelExt.LJIIZILJ((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        pairArr[6] = TuplesKt.to("search_result_id_list", VideoPublishEditModelExt.LJIJI((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        MapsKt__MapsKt.mapOf(pairArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String shootEnterFrom;
        String shootWay;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        ShortVideoContext shortVideoContext = ((RecordAsyncLoadingScene) aLambdaS141S1100000_16.l1).getShortVideoContext();
        String str = null;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        ShortVideoContext shortVideoContext2 = ((RecordAsyncLoadingScene) aLambdaS141S1100000_16.l1).getShortVideoContext();
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        ShortVideoContext shortVideoContext3 = ((RecordAsyncLoadingScene) aLambdaS141S1100000_16.l1).getShortVideoContext();
        if (shortVideoContext3 != null) {
            str = shortVideoContext3.F;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("prop_id", ((RecordAsyncLoadingScene) aLambdaS141S1100000_16.l1).effectId);
        creativeMobEvent.appendParam("status", ((RecordAsyncLoadingScene) aLambdaS141S1100000_16.l1).loadingStatus);
        creativeMobEvent.appendParam("enter_method", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("duration", (System.currentTimeMillis() - ((RecordAsyncLoadingScene) aLambdaS141S1100000_16.l1).startTime) / 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().F);
        creativeMobEvent.appendParam("shoot_way", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("to_status", aLambdaS141S1100000_16.s0);
        String str2 = C687760Qrb.LIZ;
        creativeMobEvent.appendParam("tab_name", C687760Qrb.LIZIZ(((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().x2));
        creativeMobEvent.appendParam("content_type", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().getEditReportModel().getContentType());
        if (((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJ().getCameraFacing() == 1) {
            str = "front";
        } else {
            str = "back";
        }
        creativeMobEvent.appendParam("camera_direction", str);
        creativeMobEvent.appendParam("is_teen_mode", C692320Qyx.LIZ() ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().F);
        creativeMobEvent.appendParam("shoot_way", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("to_status", aLambdaS141S1100000_16.s0);
        String str2 = C687760Qrb.LIZ;
        creativeMobEvent.appendParam("tab_name", C687760Qrb.LIZIZ(((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().x2));
        creativeMobEvent.appendParam("content_type", ((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJI().getEditReportModel().getContentType());
        if (((FlashConfig) aLambdaS141S1100000_16.l1).LJJJJ().getCameraFacing() == 1) {
            str = "front";
        } else {
            str = "back";
        }
        creativeMobEvent.appendParam("camera_direction", str);
        creativeMobEvent.appendParam("is_teen_mode", C692320Qyx.LIZ() ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniFilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InfiniFilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("content_source", ((InfiniFilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniFilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData()));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniFilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData()));
        creativeMobEvent.appendParam("scene_id", "1002");
        ((InfiniFilterUIComponent) aLambdaS141S1100000_16.l1).s0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((FilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((FilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("content_source", ((FilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((FilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData()));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((FilterUIComponent) aLambdaS141S1100000_16.l1).getCreationData()));
        creativeMobEvent.appendParam("scene_id", "1002");
        ((FilterUIComponent) aLambdaS141S1100000_16.l1).t0(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicPanelComponent) aLambdaS141S1100000_16.l1).B.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("music_selected_from", ((InfiniMusicPanelComponent) aLambdaS141S1100000_16.l1).B.getMusicOrigin());
        creativeMobEvent.appendParam("shoot_way", ((InfiniMusicPanelComponent) aLambdaS141S1100000_16.l1).B.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_rec_type", ((InfiniMusicPanelComponent) aLambdaS141S1100000_16.l1).B.getEditorData().getAudioData().getMusicModel().getMMusicRecType());
        creativeMobEvent.appendParam("music_show_rank", ((InfiniMusicPanelComponent) aLambdaS141S1100000_16.l1).B.getEditorData().getAudioData().getMusicModel().getMMusicShowRank());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishMusicPanelComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("music_selected_from", ((InfiniPublishMusicPanelComponent) aLambdaS141S1100000_16.l1).getCreationData().getMusicOrigin());
        creativeMobEvent.appendParam("shoot_way", ((InfiniPublishMusicPanelComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_rec_type", ((InfiniPublishMusicPanelComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditorData().getAudioData().getMusicModel().getMMusicRecType());
        creativeMobEvent.appendParam("music_show_rank", ((InfiniPublishMusicPanelComponent) aLambdaS141S1100000_16.l1).getCreationData().getEditorData().getAudioData().getMusicModel().getMMusicShowRank());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("music_selected_from", ((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditMusicModel().getSelectedFrom());
        creativeMobEvent.appendParam("shoot_way", ((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditReportModel().getShootWay());
        String stickers = ((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getStickers();
        if (stickers == null) {
            stickers = "";
        }
        creativeMobEvent.appendParam("prop_id", stickers);
        creativeMobEvent.appendParam("is_merge", VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(((EditMusicController) aLambdaS141S1100000_16.l1).LJFF()) ? 1 : 0);
        if (((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditMusicModel().getMMusicRecType() > -1) {
            creativeMobEvent.appendParam("music_rec_type", ((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditMusicModel().getMMusicRecType());
        }
        if (((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditMusicModel().getMMusicShowRank() > -1) {
            creativeMobEvent.appendParam("music_show_rank", ((EditMusicController) aLambdaS141S1100000_16.l1).LJFF().getEditMusicModel().getMMusicShowRank());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("music_selected_from", ((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getSelectedFrom());
        creativeMobEvent.appendParam("shoot_way", ((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditReportModel().getShootWay());
        String stickers = ((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getStickers();
        if (stickers == null) {
            stickers = "";
        }
        creativeMobEvent.appendParam("prop_id", stickers);
        creativeMobEvent.appendParam("is_merge", VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c) ? 1 : 0);
        if (((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicRecType() > -1) {
            creativeMobEvent.appendParam("music_rec_type", ((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicRecType());
        }
        if (((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicShowRank() > -1) {
            creativeMobEvent.appendParam("music_show_rank", ((ImageEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicShowRank());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS141S1100000_16.s0);
        creativeMobEvent.appendParam("music_selected_from", ((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getSelectedFrom());
        creativeMobEvent.appendParam("shoot_way", ((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditReportModel().getShootWay());
        String stickers = ((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getStickers();
        if (stickers == null) {
            stickers = "";
        }
        creativeMobEvent.appendParam("prop_id", stickers);
        creativeMobEvent.appendParam("is_merge", VideoPublishEditModelExtKt.LJJLIIIJILLIZJL(((TextEditingMusicController) aLambdaS141S1100000_16.l1).c) ? 1 : 0);
        if (((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicRecType() > -1) {
            creativeMobEvent.appendParam("music_rec_type", ((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicRecType());
        }
        if (((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicShowRank() > -1) {
            creativeMobEvent.appendParam("music_show_rank", ((TextEditingMusicController) aLambdaS141S1100000_16.l1).c.getEditMusicModel().getMMusicShowRank());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        int size;
        int size2;
        List<ImageEditBean> imageAlbumItems;
        List<ImageEditBean> imageAlbumItems2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("ai_upload_entrance", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).aiUploadEntrance);
        creativeMobEvent.appendParam("mv_id", MobUtilsKt.LJJJJZI((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        String str = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getSmartVideoExtra().get("mv_request_id");
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("mv_request_id", str);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS141S1100000_16.l1));
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getShootWay());
        ImageAlbumData imageAlbumData = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems2 = imageAlbumData.getImageAlbumItems()) != null) {
            size = imageAlbumItems2.size();
        } else {
            size = 0;
        }
        creativeMobEvent.appendParam("pic_cnt", size);
        ImageAlbumData imageAlbumData2 = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getImageAlbumData();
        if (imageAlbumData2 != null && (imageAlbumItems = imageAlbumData2.getImageAlbumItems()) != null) {
            size2 = imageAlbumItems.size();
        } else {
            size2 = 0;
        }
        creativeMobEvent.appendParam("picture_cnt", size2);
        creativeMobEvent.appendParam("enter_method", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("enter_from", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getEnterFrom());
        MobUtilsKt.LJJIJIL(creativeMobEvent, ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getCreation());
        creativeMobEvent.appendParam("back_method", aLambdaS141S1100000_16.s0);
        if (VideoPublishEditModelExt.LJJJJJ((VideoPublishEditModel) aLambdaS141S1100000_16.l1) && ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getCommentEnterFrom() != null) {
            String commentEnterFrom = ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getCommentEnterFrom();
            Intrinsics.checkNotNull(commentEnterFrom);
            if (commentEnterFrom.length() > 0) {
                creativeMobEvent.appendParam("comment_enter_from", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getCommentEnterFrom());
                creativeMobEvent.appendParam("comment_enter_method", ((VideoPublishEditModel) aLambdaS141S1100000_16.l1).getEditReportModel().getCommentEnterMethod());
            }
        }
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS141S1100000_16.l1, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        for (Map.Entry entry : ((Map) aLambdaS141S1100000_16.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), ((Number) entry.getValue()).longValue());
        }
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        List<C0QOZ> list = (List) ((Map) PerfStepMonitor.LJ.getValue()).get(aLambdaS141S1100000_16.s0);
        if (list != null) {
            for (C0QOZ c0qoz : list) {
                creativeMobEvent.appendParam(c0qoz.LIZ, c0qoz.LIZIZ);
            }
        }
        PerfStepMonitor perfStepMonitor2 = PerfStepMonitor.LIZ;
        String str = aLambdaS141S1100000_16.s0;
        Lazy lazy = PerfStepMonitor.LJFF;
        Object obj2 = ((HashMap) lazy.getValue()).get(str);
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(obj2, bool)) {
            List list2 = (List) PerfStepMonitor.LIZIZ().get(str);
            if (list2 != null) {
                list2.add(new C0QOZ("cold_start", "0"));
            }
        } else {
            List list3 = (List) PerfStepMonitor.LIZIZ().get(str);
            if (list3 != null) {
                list3.add(new C0QOZ("cold_start", ProfileManager.VERSION));
            }
            ((HashMap) lazy.getValue()).put(str, bool);
        }
        List<C0QOZ> list4 = (List) PerfStepMonitor.LIZIZ().get(aLambdaS141S1100000_16.s0);
        if (list4 != null) {
            for (C0QOZ c0qoz2 : list4) {
                creativeMobEvent.appendParam(c0qoz2.LIZ, c0qoz2.LIZIZ);
            }
        }
        PerfStepMonitor perfStepMonitor3 = PerfStepMonitor.LIZ;
        Map map = (Map) ((Map) PerfStepMonitor.LIZLLL.getValue()).get(aLambdaS141S1100000_16.s0);
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry2.getKey(), ((Number) entry2.getValue()).intValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS141S1100000_16 aLambdaS141S1100000_16, Object obj) {
        String str;
        AFLambdaS371S0000000_16 aFLambdaS371S0000000_16;
        String key;
        ArrayList arrayList;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect;
        List<EffectPanelCategory> panelCategoryList;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraEffect effect2;
        List<EffectPanelCategory> panelCategoryList2;
        EffectPanelCategory effectPanelCategory;
        C0RPX recordStickerLogicComponent = (C0RPX) obj;
        Intrinsics.checkNotNullParameter(recordStickerLogicComponent, "$this$recordStickerLogicComponent");
        String str2 = aLambdaS141S1100000_16.s0;
        Intrinsics.checkNotNull(str2);
        PropInfoData propInfoDataLJIILLIIL = ((MainRecordRootScene) aLambdaS141S1100000_16.l1).getShortVideoContext().LJIILLIIL();
        ReuseMobParamModel reuseMobParamModel = ((MainRecordRootScene) aLambdaS141S1100000_16.l1).getShortVideoContext().G6;
        if (reuseMobParamModel != null && reuseMobParamModel.isEffectReady()) {
            str = ((MainRecordRootScene) aLambdaS141S1100000_16.l1).getShortVideoContext().C1;
        } else {
            str = null;
        }
        boolean z = EnableRecordEffectIconOpti.LIZLLL;
        boolean z2 = EnableRecordEffectIconOpti.LJFF;
        boolean z3 = C699470RPa.LIZ;
        int i = C221300mW.LIZ;
        boolean z4 = C684830Qms.LJFF;
        boolean z5 = C699480RPb.LIZ;
        int i2 = C221400mX.LIZ;
        boolean z6 = C699480RPb.LIZIZ;
        int effectDownloadDelay = RecordDelayConfig.LIZ().getEffectDownloadDelay();
        int effectApplyDelay = RecordDelayConfig.LIZ().getEffectApplyDelay();
        boolean z7 = C699470RPa.LIZIZ;
        EnterRecordPreloadModel enterRecordPreloadModel = EffectPreloadConfig.LIZ().getEnterRecordPreloadModel();
        int i3 = C163100d8.LIZ;
        if (C699470RPa.LIZLLL) {
            aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(286);
        } else {
            aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(287);
        }
        Creation creation = ((MainRecordRootScene) aLambdaS141S1100000_16.l1).getShortVideoContext().U6;
        if (creation != null && (featureConfig2 = creation.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (effect2 = feature2.getEffect()) != null && (panelCategoryList2 = effect2.getPanelCategoryList()) != null && (effectPanelCategory = (EffectPanelCategory) CollectionsKt___CollectionsKt.firstOrNull((List) panelCategoryList2)) != null) {
            key = effectPanelCategory.getKey();
        } else {
            key = null;
        }
        Creation creation2 = ((MainRecordRootScene) aLambdaS141S1100000_16.l1).getShortVideoContext().U6;
        if (creation2 != null && (featureConfig = creation2.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect = feature.getEffect()) != null && (panelCategoryList = effect.getPanelCategoryList()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(panelCategoryList, 10));
            for (EffectPanelCategory effectPanelCategory2 : panelCategoryList) {
                EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
                effectCategoryModel.setKey(effectPanelCategory2.getKey());
                effectCategoryModel.setName(effectPanelCategory2.getName());
                arrayList.add(effectCategoryModel);
            }
        } else {
            arrayList = null;
        }
        C0G77 c0g77 = new C0G77(str2, false, false, false, 0, key, true, propInfoDataLJIILLIIL, i2, new ALambdaS900S0100000_16((MainRecordRootScene) aLambdaS141S1100000_16.l1, 717), new ALambdaS953S0100000_16((MainRecordRootScene) aLambdaS141S1100000_16.l1, 54), new ALambdaS953S0100000_16((MainRecordRootScene) aLambdaS141S1100000_16.l1, 55), true, str, z, z2, z3, i, z4, z5, z6, effectDownloadDelay, effectApplyDelay, z7, enterRecordPreloadModel, i3, aFLambdaS371S0000000_16, AFLambdaS371S0000000_16.get$arr$(288), arrayList, new MainRecordRootScene$bindComponents$3$6$1$3((MainRecordRootScene) aLambdaS141S1100000_16.l1), ((Boolean) EffectAndTemplateIssueFix.LIZ.getValue()).booleanValue(), 94, 0);
        recordStickerLogicComponent.getClass();
        recordStickerLogicComponent.LJFF = c0g77;
        Lazy lazy = SensorHandler.LIZ;
        recordStickerLogicComponent.LJII = null;
        recordStickerLogicComponent.LJIIIIZZ = new C699720RPz();
        if (!C0RE4.LJIJJLI(((MainRecordRootScene) aLambdaS141S1100000_16.l1).getShortVideoContext())) {
            recordStickerLogicComponent.LIZIZ = AFLambdaS314S0000000_16.get$arr$(611);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$71(kotlin.jvm.internal.ALambdaS141S1100000_16 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS141S1100000_16.invoke$71(kotlin.jvm.internal.ALambdaS141S1100000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, MvChoosePhotoScene mvChoosePhotoScene, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = mvChoosePhotoScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1100000_16(String str, String str2, RecordStickerGreyCoreComponent<API> recordStickerGreyCoreComponent) {
        super(1);
        this.$t = recordStickerGreyCoreComponent;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS141S1100000_16(String str, String str2, Function1<? super List<String>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, C0RRX c0rrx, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0rrx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, MainRecordRootScene mainRecordRootScene, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = mainRecordRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S1100000_16(String str, Long l, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = l;
    }
}
