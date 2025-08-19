package kotlin.jvm.internal;

import X.C0R93;
import X.C0TAA;
import X.C0TCC;
import X.C0TFA;
import X.C0TU3;
import X.C0TYX;
import X.C0TZS;
import X.C0U9G;
import X.C1079220e57;
import X.C1098190eZi;
import X.C13384055n;
import X.C1DRD;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2402101Itx;
import X.C707310Ri2;
import X.C718210Rzc;
import X.C741020SvJ;
import X.C744300T1l;
import X.C746350T9i;
import X.C746760TAx;
import X.C751720TTz;
import X.C753240TZv;
import X.C754230TbW;
import X.C755800Te3;
import X.C756630TfO;
import X.C760360TlP;
import X.C765440Ttb;
import X.C767620Tx7;
import X.C769070TzS;
import X.C769110TzW;
import X.InterfaceC1373650lk0;
import X.InterfaceC679930Qey;
import X.InterfaceC746150T8o;
import Y.ACListenerS545S0100000_18;
import Y.ACListenerS565S0100000_46;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mob.NewMomentMob;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.share.PublishIMShareComponent;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onDiagnoseCoverSave$1$1;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagHideRecommendExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniSecurityData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.shortvideo.ui.ShareToDailyPermissionDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PublishDeclareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImageThumbnailContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.images.ImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.MultiVideoSaveHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSaveHandler;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.infini.InfiniSinglePhotoAsImageExtractor;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateScene;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.im.InfiniIMShareComponent;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent$realToPublish$2;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.CropEditPanelScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyTrimTimePlayHead;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.hashtag.HorizontalHashTagListAdapter;
import com.ss.android.ugc.aweme.video.hashtag.RecommendHashTagListGuideLayout;
import com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupCompileTask;
import com.ss.android.ugc.aweme.wavepublish.infini.InfiniMixedMaterialsPublisher;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.bduploader.BDImageInfo;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public class ALambdaS955S0100000_18 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(C0R93 c0r93, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(C751720TTz c751720TTz, int i) {
        super(2);
        this.$t = i;
        this.l0 = c751720TTz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(C0TU3 c0tu3, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0tu3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(C754230TbW c754230TbW, int i) {
        super(2);
        this.$t = i;
        this.l0 = c754230TbW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(IEffectService.OnVideoCoverCallback onVideoCoverCallback, int i) {
        super(2);
        this.$t = i;
        this.l0 = onVideoCoverCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(PublishIMShareComponent publishIMShareComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = publishIMShareComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(BaseShortVideoContext baseShortVideoContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseShortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(CutVideoRootScene cutVideoRootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = cutVideoRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(NewTextScene newTextScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = newTextScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(NaviScene naviScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = naviScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(ShareToDailyPermissionDialog shareToDailyPermissionDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareToDailyPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(ImagesPublishCoverComponent imagesPublishCoverComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = imagesPublishCoverComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(ImagesPublishCoverScene imagesPublishCoverScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = imagesPublishCoverScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(HorizontalHashTagScene horizontalHashTagScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = horizontalHashTagScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(TitleEditorComponent titleEditorComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = titleEditorComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(EditAwemePublishFragment editAwemePublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = editAwemePublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(ImagesAdvanceSettingsManager imagesAdvanceSettingsManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = imagesAdvanceSettingsManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(MultiVideoSaveHandler multiVideoSaveHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = multiVideoSaveHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(CutSaveHandler cutSaveHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = cutSaveHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniSinglePhotoAsImageExtractor infiniSinglePhotoAsImageExtractor, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniSinglePhotoAsImageExtractor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(CoverTemplateScene coverTemplateScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = coverTemplateScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(CoverTextRootScene coverTextRootScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = coverTextRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniSlideSlipBottomStickerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniSlideGenericTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(GenericTemplateUIComponent genericTemplateUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = genericTemplateUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniIMShareComponent infiniIMShareComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniIMShareComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(SlotEditComponent slotEditComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = slotEditComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(UnifyAdjustRangeUIScene unifyAdjustRangeUIScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = unifyAdjustRangeUIScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(CropEditPanelScene cropEditPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = cropEditPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(UnifyEditorTrimPanelComponent unifyEditorTrimPanelComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = unifyEditorTrimPanelComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(HorizontalHashTagListAdapter horizontalHashTagListAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = horizontalHashTagListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniMixedMaterialsPublisher infiniMixedMaterialsPublisher, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniMixedMaterialsPublisher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniSingleVideoCompileTask infiniSingleVideoCompileTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniSingleVideoCompileTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(EditPageSlideSlipBottomStickerComponent editPageSlideSlipBottomStickerComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = editPageSlideSlipBottomStickerComponent;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS955S0100000_18 r62, java.lang.Object r63, java.lang.Object r64) {
        /*
            Method dump skipped, instructions count: 2118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS955S0100000_18.invoke$40(kotlin.jvm.internal.ALambdaS955S0100000_18, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = publishAdvancedSettingsPanelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(PublishData publishData, int i) {
        super(2);
        this.$t = i;
        this.l0 = publishData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(C0TAA c0taa, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0taa;
    }

    public static final void invoke$realSaveDraft$0(InfiniIMShareComponent infiniIMShareComponent, InterfaceC679930Qey interfaceC679930Qey) {
        if (infiniIMShareComponent.B0() == null) {
            return;
        }
        InfiniSaveDraftApi infiniSaveDraftApiB0 = infiniIMShareComponent.B0();
        Intrinsics.checkNotNull(infiniSaveDraftApiB0);
        infiniSaveDraftApiB0.OH(DraftSaveFrom.INFINI_CLICK_SAVE_IN_SHARE_PANEL, new ALambdaS490S0200000_17(interfaceC679930Qey, infiniIMShareComponent, 303), new ALambdaS949S0100000_12(interfaceC679930Qey, 55), infiniIMShareComponent.p);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniSlideEffectComponent infiniSlideEffectComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniSlideEffectComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(DanmakuPermissionDialog danmakuPermissionDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = danmakuPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(PublishDeclareSettingItem publishDeclareSettingItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = publishDeclareSettingItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(C0TZS c0tzs, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0tzs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS955S0100000_18(InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = infiniMomentEditBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        PublishDeclareSettingItem publishDeclareSettingItem = (PublishDeclareSettingItem) aLambdaS955S0100000_18.l0;
        publishDeclareSettingItem.LJJIII(publishDeclareSettingItem.LJJIJIIJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        PublicationExamineController.LJIIL(C718210Rzc.LIZ(((C0TAA) aLambdaS955S0100000_18.l0).LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        HashTagMentionEditText contentEditor = (HashTagMentionEditText) obj2;
        Intrinsics.checkNotNullParameter((DmtEditText) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(contentEditor, "contentEditor");
        C746350T9i.LIZIZ(C718210Rzc.LIZ((PublishData) aLambdaS955S0100000_18.l0), contentEditor);
        contentEditor.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        HashTagMentionEditText contentEditor = (HashTagMentionEditText) obj2;
        Intrinsics.checkNotNullParameter((DmtEditText) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(contentEditor, "contentEditor");
        C746350T9i.LIZIZ(C718210Rzc.LIZ((PublishData) aLambdaS955S0100000_18.l0), contentEditor);
        contentEditor.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        PublishSettingPanel publishSettingPanel = ((ImagesAdvanceSettingsManager) aLambdaS955S0100000_18.l0).LJ;
        if (publishSettingPanel != null) {
            publishSettingPanel.update();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            ((IEffectService.OnVideoCoverCallback) aLambdaS955S0100000_18.l0).onGetVideoCoverSuccess(bitmap);
        } else {
            ((IEffectService.OnVideoCoverCallback) aLambdaS955S0100000_18.l0).onGetVideoCoverFailed(-100);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        String srcFilePath = (String) obj;
        String destFilePath = (String) obj2;
        Intrinsics.checkNotNullParameter(srcFilePath, "srcFilePath");
        Intrinsics.checkNotNullParameter(destFilePath, "destFilePath");
        ((MultiVideoSaveHandler) aLambdaS955S0100000_18.l0).LIZ.put(srcFilePath, destFilePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        String srcFilePath = (String) obj;
        String destFilePath = (String) obj2;
        Intrinsics.checkNotNullParameter(srcFilePath, "srcFilePath");
        Intrinsics.checkNotNullParameter(destFilePath, "destFilePath");
        ((MultiVideoSaveHandler) aLambdaS955S0100000_18.l0).LIZ.put(srcFilePath, destFilePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        String srcFilePath = (String) obj;
        String destFilePath = (String) obj2;
        Intrinsics.checkNotNullParameter(srcFilePath, "srcFilePath");
        Intrinsics.checkNotNullParameter(destFilePath, "destFilePath");
        ((CutSaveHandler) aLambdaS955S0100000_18.l0).LIZ.put(srcFilePath, destFilePath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C751720TTz c751720TTz = (C751720TTz) aLambdaS955S0100000_18.l0;
        UploadFrameMonitorHelper.LJIJ(c751720TTz.LIZLLL, msg, c751720TTz.LJ, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TU3 c0tu3 = (C0TU3) aLambdaS955S0100000_18.l0;
        UploadFrameMonitorHelper.LJIJ(c0tu3.LIZLLL, msg, c0tu3.LJ, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        InfiniSinglePhotoAsImageExtractor infiniSinglePhotoAsImageExtractor = (InfiniSinglePhotoAsImageExtractor) aLambdaS955S0100000_18.l0;
        UploadFrameMonitorHelper.LJIJ(infiniSinglePhotoAsImageExtractor.LIZLLL, msg, infiniSinglePhotoAsImageExtractor.LJ, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).intValue();
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).Q0().LJIILJJIL(jLongValue, new LinkedHashMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        InterfaceC1373650lk0 model = (InterfaceC1373650lk0) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(model, "model");
        ((GenericTemplateUIComponent) aLambdaS955S0100000_18.l0).hZ0().LJI(model, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        CreationData creationData = (CreationData) obj;
        String outputPath = (String) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        ((InfiniMomentEditBottomBarComponent) aLambdaS955S0100000_18.l0).t0(creationData, outputPath, "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        C746760TAx c746760TAx = ((PublishAdvancedSettingsPanelManager) aLambdaS955S0100000_18.l0).LIZLLL;
        if (c746760TAx != null) {
            c746760TAx.LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        String strLIZ;
        if (((Boolean) obj2).booleanValue()) {
            BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS955S0100000_18.l0;
            PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
            String openPublicationExamineToken = null;
            if (baseShortVideoContext != null) {
                strLIZ = C753240TZv.LIZ(baseShortVideoContext);
                PublishModel publishModel = baseShortVideoContext.getPublishModel();
                if (publishModel != null) {
                    openPublicationExamineToken = publishModel.getOpenPublicationExamineToken();
                }
            } else {
                strLIZ = null;
            }
            publicationExamineController.getClass();
            PublicationExamineController.LIZ(strLIZ, openPublicationExamineToken);
        }
        ThreadExtensionKt.LIZLLL(0L, AFLambdaS316S0000000_18.get$arr$(26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        C0TFA data = (C0TFA) obj;
        View itemView = (View) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!C13384055n.LIZIZ(itemView, 500L)) {
            ShareToDailyPermissionDialog shareToDailyPermissionDialog = (ShareToDailyPermissionDialog) aLambdaS955S0100000_18.l0;
            shareToDailyPermissionDialog.dismissByScrollDown = false;
            shareToDailyPermissionDialog.dismiss();
            Function1<? super C0TFA, ? extends Object> function1 = ((ShareToDailyPermissionDialog) aLambdaS955S0100000_18.l0).onItemClick;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onItemClick");
                function1 = null;
            }
            function1.invoke(data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        HashTagMentionEditText contentEditor = (HashTagMentionEditText) obj2;
        Intrinsics.checkNotNullParameter((DmtEditText) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(contentEditor, "contentEditor");
        C746350T9i.LIZIZ(C718210Rzc.LIZ(((ImagesPublishCoverComponent) aLambdaS955S0100000_18.l0).F0()), contentEditor);
        contentEditor.LJIIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        ((ImagesPublishCoverScene) aLambdaS955S0100000_18.l0).getUiActions().LJFF.invoke(Integer.valueOf(((Number) obj).intValue()), Boolean.valueOf(((Boolean) obj2).booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String path = (String) obj2;
        Intrinsics.checkNotNullParameter(path, "path");
        ImageThumbnailContainer imageThumbnailContainer = ((EditAwemePublishFragment) aLambdaS955S0100000_18.l0).f12628m;
        if (imageThumbnailContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImagesThumbnailContainer");
            imageThumbnailContainer = null;
        }
        imageThumbnailContainer.LIZ(iIntValue, path);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        C0U9G template = (C0U9G) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(template, "template");
        ((CoverTemplateScene) aLambdaS955S0100000_18.l0).getUiActions().LJIIIZ.invoke(template, Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        final String enterMethod = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (zBooleanValue) {
            Handler handler = (Handler) ((InfiniSlideEffectComponent) aLambdaS955S0100000_18.l0).V.getValue();
            final InfiniSlideEffectComponent infiniSlideEffectComponent = (InfiniSlideEffectComponent) aLambdaS955S0100000_18.l0;
            handler.postDelayed(new Runnable() { // from class: X.0UAJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    ToolsLogUtil.i(c1098190eZi, "fetch check time out");
                    if (!((ArrayList) infiniSlideEffectComponent.u2).isEmpty()) {
                        InfiniSlideEffectComponent infiniSlideEffectComponent2 = infiniSlideEffectComponent;
                        if (infiniSlideEffectComponent2.G3) {
                            BaseSlideLogicComponent.D0(infiniSlideEffectComponent2, false, false, enterMethod, false, 57);
                            ToolsLogUtil.i(c1098190eZi, "fetch check time out, directly refresh data");
                            infiniSlideEffectComponent.c1(false);
                            return;
                        }
                    }
                    if (!infiniSlideEffectComponent.G3) {
                        return;
                    }
                    ToolsLogUtil.i(c1098190eZi, "fetch check time out, show error View");
                    infiniSlideEffectComponent.l.LJI(CommonUiState.ERROR);
                    infiniSlideEffectComponent.c1(false);
                }
            }, 5000L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        C769110TzW data = (C769110TzW) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(data, "data");
        SlotEditComponent slotEditComponent = (SlotEditComponent) aLambdaS955S0100000_18.l0;
        slotEditComponent.d = data;
        long j = data.LIZJ;
        slotEditComponent.ik().mj(C2402101Itx.LIZIZ);
        slotEditComponent.ik().tt0(j * 1000, "seekTime", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C767620Tx7 ratioItem = (C767620Tx7) obj2;
        Intrinsics.checkNotNullParameter(ratioItem, "ratioItem");
        ((CropEditPanelScene) aLambdaS955S0100000_18.l0).getUiActions().LIZ.invoke(Integer.valueOf(iIntValue), ratioItem);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwapSlot from: ");
        sb.append(iIntValue);
        sb.append(" to: ");
        sb.append(iIntValue2);
        C765440Ttb.LIZ(StringBuilderCache.release(sb));
        ((UnifyEditorTrimPanelComponent) aLambdaS955S0100000_18.l0).z0().LJIIJJI(iIntValue, iIntValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        AVChallenge avChallenge = (AVChallenge) obj2;
        Intrinsics.checkNotNullParameter(avChallenge, "avChallenge");
        ((HorizontalHashTagListAdapter) aLambdaS955S0100000_18.l0).f3277m.remove(iIntValue);
        ((HorizontalHashTagListAdapter) aLambdaS955S0100000_18.l0).notifyItemRemoved(iIntValue);
        ((HorizontalHashTagListAdapter) aLambdaS955S0100000_18.l0).p.invoke(Integer.valueOf(iIntValue), avChallenge);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0R93 c0r93 = (C0R93) aLambdaS955S0100000_18.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEImagePublishEditPresenterError:");
        sb.append(msg);
        ImageGroupCompileTask.LIZLLL(c0r93, iIntValue, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        InfiniMixedMaterialsPublisher infiniMixedMaterialsPublisher;
        PublishCallback publishCallback;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C0TCC.LIZ(((InfiniMixedMaterialsPublisher) aLambdaS955S0100000_18.l0).LIZJ.LIZ.getCreationId());
        if (zBooleanValue && (publishCallback = (infiniMixedMaterialsPublisher = (InfiniMixedMaterialsPublisher) aLambdaS955S0100000_18.l0).LJ) != null) {
            publishCallback.onProgress(iIntValue, infiniMixedMaterialsPublisher.LIZ.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        InfiniMixedMaterialsPublisher infiniMixedMaterialsPublisher;
        PublishCallback publishCallback;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C0TCC.LIZ(((InfiniMixedMaterialsPublisher) aLambdaS955S0100000_18.l0).LIZJ.LIZ.getCreationId());
        if (zBooleanValue && (publishCallback = (infiniMixedMaterialsPublisher = (InfiniMixedMaterialsPublisher) aLambdaS955S0100000_18.l0).LJ) != null) {
            publishCallback.onProgress(iIntValue, infiniMixedMaterialsPublisher.LIZ.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        String key = (String) obj;
        String metaInfo = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        C0TYX c0tyx = ((InfiniSingleVideoCompileTask) aLambdaS955S0100000_18.l0).i;
        if (c0tyx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("compiler");
            c0tyx = null;
        }
        c0tyx.LIZJ(key, metaInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        NleCoverEditExportModel nleCoverEditExportModel = (NleCoverEditExportModel) obj;
        Integer num = (Integer) obj2;
        if (nleCoverEditExportModel != null) {
            NaviScene naviScene = (NaviScene) aLambdaS955S0100000_18.l0;
            BuildersKt__Builders_commonKt.launch$default(naviScene.v, null, null, new NaviScene$onDiagnoseCoverSave$1$1(naviScene, nleCoverEditExportModel, null), 3, null);
        }
        ((NaviScene) aLambdaS955S0100000_18.l0).LLLIZZ(nleCoverEditExportModel, num);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        ((Number) obj).intValue();
        AVChallenge avChallenge = (AVChallenge) obj2;
        Intrinsics.checkNotNullParameter(avChallenge, "avChallenge");
        RecommendHashTagListGuideLayout recommendHashTagListGuideLayout = ((HorizontalHashTagScene) aLambdaS955S0100000_18.l0).c;
        RecommendHashTagListGuideLayout recommendHashTagListGuideLayout2 = null;
        if (recommendHashTagListGuideLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideLayout");
            recommendHashTagListGuideLayout = null;
        }
        recommendHashTagListGuideLayout.LIZ();
        ((HorizontalHashTagScene) aLambdaS955S0100000_18.l0).getUiActions().LIZ.invoke(avChallenge);
        if (((Boolean) HashTagHideRecommendExperiment.LIZ.getValue()).booleanValue()) {
            RecommendHashTagListGuideLayout recommendHashTagListGuideLayout3 = ((HorizontalHashTagScene) aLambdaS955S0100000_18.l0).c;
            if (recommendHashTagListGuideLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideLayout");
            } else {
                recommendHashTagListGuideLayout2 = recommendHashTagListGuideLayout3;
            }
            recommendHashTagListGuideLayout2.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        PublishComposer publish;
        AVChallenge aVChallenge = (AVChallenge) obj;
        List avChallenges = (List) obj2;
        Intrinsics.checkNotNullParameter(avChallenges, "avChallenges");
        if (aVChallenge != null) {
            ((TitleEditorComponent) aLambdaS955S0100000_18.l0).Lf0(aVChallenge, false, false);
        }
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) aLambdaS955S0100000_18.l0;
        Iterator it = avChallenges.iterator();
        while (it.hasNext()) {
            titleEditorComponent.Lf0((AVChallenge) it.next(), false, false);
        }
        Creation composerData = ((TitleEditorComponent) aLambdaS955S0100000_18.l0).Q0().getComposerData();
        if (composerData != null && (publish = composerData.getPublish()) != null) {
            publish.setChallenge(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        TextStickerEditText.FillMode model = (TextStickerEditText.FillMode) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        CoverTextRootScene coverTextRootScene = (CoverTextRootScene) aLambdaS955S0100000_18.l0;
        coverTextRootScene.getUiActions().LIZJ.invoke(Integer.valueOf(iIntValue), null, null, null);
        NoteMobUtils.LJJJIL(coverTextRootScene.getUiActions().LJI.invoke().booleanValue(), String.valueOf(iIntValue), coverTextRootScene.getUiActions().LJIIIZ.invoke(), coverTextRootScene.getUiActions().LJIIIIZZ.invoke(), coverTextRootScene.getUiActions().LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        CoverTextRootScene coverTextRootScene = (CoverTextRootScene) aLambdaS955S0100000_18.l0;
        coverTextRootScene.getUiActions().LIZJ.invoke(null, Integer.valueOf(iIntValue), null, null);
        NoteMobUtils.LJJJI(coverTextRootScene.getUiActions().LJI.invoke().booleanValue(), iIntValue2, coverTextRootScene.getUiActions().LJIIIZ.invoke(), coverTextRootScene.getUiActions().LJIIIIZZ.invoke(), coverTextRootScene.getUiActions().LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        List<SlipEffect> insertList = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(insertList, "insertList");
        if (zBooleanValue) {
            ((InfiniSlideEffectComponent) aLambdaS955S0100000_18.l0).wB0().LJIILLIIL = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(insertList, 0);
        } else {
            C707310Ri2 c707310Ri2WB0 = ((InfiniSlideEffectComponent) aLambdaS955S0100000_18.l0).wB0();
            c707310Ri2WB0.getClass();
            c707310Ri2WB0.LJIILL = insertList;
        }
        InfiniSlideEffectComponent infiniSlideEffectComponent = (InfiniSlideEffectComponent) aLambdaS955S0100000_18.l0;
        if (!infiniSlideEffectComponent.G3) {
            BaseSlideLogicComponent.D0(infiniSlideEffectComponent, true, false, infiniSlideEffectComponent.wB0().LIZIZ, false, 58);
            ((InfiniSlideEffectComponent) aLambdaS955S0100000_18.l0).L.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        Number numberValueOf;
        final String enterMethod = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (zBooleanValue) {
            Function0<Float> function0 = ((InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0).d1().LIZJ;
            if (function0 != null) {
                numberValueOf = Float.valueOf(function0.invoke().floatValue());
            } else {
                numberValueOf = 5;
            }
            long jMax = Math.max(numberValueOf.intValue() * 1000, 5000L);
            Handler handler = (Handler) ((InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0).V.getValue();
            final InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent = (InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0;
            handler.postDelayed(new Runnable() { // from class: X.0UAI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                    ToolsLogUtil.i(c1098190eZi, "fetch check time out");
                    if (!((ArrayList) infiniSlideGenericTemplateComponent.o3).isEmpty()) {
                        InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent2 = infiniSlideGenericTemplateComponent;
                        if (infiniSlideGenericTemplateComponent2.r4) {
                            BaseSlideLogicComponent.D0(infiniSlideGenericTemplateComponent2, false, false, enterMethod, false, 57);
                            ToolsLogUtil.i(c1098190eZi, "fetch check time out, directly refresh data");
                            infiniSlideGenericTemplateComponent.k1(false);
                            return;
                        }
                    }
                    if (!infiniSlideGenericTemplateComponent.r4) {
                        return;
                    }
                    ToolsLogUtil.i(c1098190eZi, "fetch check time out, show error View");
                    infiniSlideGenericTemplateComponent.l.LJI(CommonUiState.ERROR);
                    infiniSlideGenericTemplateComponent.k1(false);
                }
            }, jMax);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        List<SlipEffect> insertList = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(insertList, "insertList");
        if (zBooleanValue) {
            ((InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0).wB0().LJIILLIIL = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(insertList, 0);
        } else {
            C707310Ri2 c707310Ri2WB0 = ((InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0).wB0();
            c707310Ri2WB0.getClass();
            c707310Ri2WB0.LJIILL = insertList;
        }
        InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent = (InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0;
        if (!infiniSlideGenericTemplateComponent.r4) {
            BaseSlideLogicComponent.D0(infiniSlideGenericTemplateComponent, true, false, infiniSlideGenericTemplateComponent.wB0().LIZIZ, false, 58);
            ((InfiniSlideGenericTemplateComponent) aLambdaS955S0100000_18.l0).L.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS955S0100000_18 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            X.0lk0 r5 = (X.InterfaceC1373650lk0) r5
            java.lang.Number r6 = (java.lang.Number) r6
            r6.intValue()
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r4 = r4.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent r4 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent) r4
            r4.getClass()
            boolean r0 = r5 instanceof X.C0UCT
            if (r0 == 0) goto L60
            X.0UCT r5 = (X.C0UCT) r5
            boolean r0 = r5.LJ
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r4.P0()
            r1 = 1
            if (r0 == 0) goto L65
            boolean r0 = r0.getUseGenericTemplate()
            if (r0 != r1) goto L65
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r4.P0()
            if (r0 == 0) goto L65
            boolean r0 = r0.isApplied()
            if (r0 != r1) goto L65
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r4.P0()
            r3 = 0
            if (r0 == 0) goto L63
            java.lang.String r1 = r0.getTemplateId()
        L41:
            java.lang.String r0 = r5.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L65
            X.0QfL r2 = r4.q
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent.v2
            r0 = 15
            r0 = r1[r0]
            java.lang.Object r1 = r2.getValue(r4, r0)
            X.0UCb r1 = (X.InterfaceC772540UCb) r1
            if (r1 == 0) goto L60
            com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom r0 = com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom.DEFAULT
            r1.uV0(r5, r3, r0)
        L60:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L63:
            r1 = r3
            goto L41
        L65:
            android.app.Activity r1 = X.C2274291DtI.LJ(r4)
            java.lang.String r0 = "效果生成中"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            goto L60
        L6f:
            android.app.Activity r1 = X.C2274291DtI.LJ(r4)
            java.lang.String r0 = "该模板不支持编辑"
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS955S0100000_18.invoke$38(kotlin.jvm.internal.ALambdaS955S0100000_18, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        NleCoverEditDraftModel nleCoverEditDraftModel;
        NleCoverEditExportModel nleCoverEditExportModel = (NleCoverEditExportModel) obj;
        if (nleCoverEditExportModel != null) {
            nleCoverEditDraftModel = nleCoverEditExportModel.getNleCoverEditDraftModel();
        } else {
            nleCoverEditDraftModel = null;
        }
        if (nleCoverEditDraftModel != null) {
            NleCoverEditDraftModel nleCoverEditDraftModel2 = nleCoverEditExportModel.getNleCoverEditDraftModel();
            if (nleCoverEditDraftModel2 != null) {
                nleCoverEditDraftModel2.setCoverClipParams(((NaviScene) aLambdaS955S0100000_18.l0).LLLFF().getCoverClipParams());
            }
            NaviScene naviScene = (NaviScene) aLambdaS955S0100000_18.l0;
            NleCoverEditDraftModel nleCoverEditDraftModel3 = nleCoverEditExportModel.getNleCoverEditDraftModel();
            Intrinsics.checkNotNull(nleCoverEditDraftModel3);
            naviScene.LLJLIL(true, nleCoverEditDraftModel3);
        } else {
            ((NaviScene) aLambdaS955S0100000_18.l0).LLJLIL(true, null);
        }
        ((NaviScene) aLambdaS955S0100000_18.l0).LLJJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        NleCoverEditDraftModel nleCoverEditDraftModel;
        NleCoverEditExportModel nleCoverEditExportModel = (NleCoverEditExportModel) obj;
        if (nleCoverEditExportModel != null) {
            nleCoverEditDraftModel = nleCoverEditExportModel.getNleCoverEditDraftModel();
        } else {
            nleCoverEditDraftModel = null;
        }
        if (nleCoverEditDraftModel != null) {
            NleCoverEditDraftModel nleCoverEditDraftModel2 = nleCoverEditExportModel.getNleCoverEditDraftModel();
            if (nleCoverEditDraftModel2 != null) {
                nleCoverEditDraftModel2.setCoverClipParams(((NaviScene) aLambdaS955S0100000_18.l0).LLLFF().getCoverClipParams());
            }
            NaviScene naviScene = (NaviScene) aLambdaS955S0100000_18.l0;
            NleCoverEditDraftModel nleCoverEditDraftModel3 = nleCoverEditExportModel.getNleCoverEditDraftModel();
            Intrinsics.checkNotNull(nleCoverEditDraftModel3);
            naviScene.LLJLIL(true, nleCoverEditDraftModel3);
        } else {
            ((NaviScene) aLambdaS955S0100000_18.l0).LLJLIL(true, null);
        }
        ((NaviScene) aLambdaS955S0100000_18.l0).LLJJL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C0TCC.LIZ(((C0TZS) aLambdaS955S0100000_18.l0).LIZJ.LIZ.getCreationId());
        PublishCallback publishCallback = null;
        if (zBooleanValue) {
            PublishCallback publishCallback2 = ((C0TZS) aLambdaS955S0100000_18.l0).LJ;
            if (publishCallback2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishCallback");
            } else {
                publishCallback = publishCallback2;
            }
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel publishModel = ((C0TZS) aLambdaS955S0100000_18.l0).LIZ.LIZIZ;
            publishModel.setSingleVideoPublish(true);
            publishCallback.onProgress(iIntValue, publishModel);
        } else {
            PublishCallback publishCallback3 = ((C0TZS) aLambdaS955S0100000_18.l0).LJ;
            if (publishCallback3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishCallback");
            } else {
                publishCallback = publishCallback3;
            }
            publishCallback.onNoClickProgress(iIntValue, ((C0TZS) aLambdaS955S0100000_18.l0).LIZ.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C754230TbW) aLambdaS955S0100000_18.l0).LIZLLL);
        sb.append(" index:");
        sb.append(iIntValue);
        sb.append(" complete");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C754230TbW c754230TbW = (C754230TbW) aLambdaS955S0100000_18.l0;
        c754230TbW.LJII.put(c754230TbW.LIZ.get(iIntValue), infoNotNull);
        C754230TbW c754230TbW2 = (C754230TbW) aLambdaS955S0100000_18.l0;
        c754230TbW2.LJI.put(c754230TbW2.LIZ.get(iIntValue), 100);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS955S0100000_18 r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            X.0TFA r11 = (X.C0TFA) r11
            android.view.View r12 = (android.view.View) r12
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            boolean r0 = X.C13384055n.LIZIZ(r12, r0)
            if (r0 != 0) goto L5b
            java.lang.Object r1 = r10.l0
            com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog r1 = (com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog) r1
            r0 = 0
            r1.dismissByScrollDown = r0
            r1.dismiss()
            java.lang.Object r0 = r10.l0
            com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog r0 = (com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog) r0
            kotlin.jvm.functions.Function3<? super X.0TFA, ? super java.lang.String, ? super java.lang.String, ? extends java.lang.Object> r9 = r0.onItemClick
            if (r9 != 0) goto L2e
            java.lang.String r0 = "onItemClick"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r9 = 0
        L2e:
            X.0TF7 r1 = com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog.Companion
            java.lang.Object r0 = r10.l0
            com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog r0 = (com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog) r0
            int r0 = r0.fromIndex
            r1.getClass()
            java.lang.String r8 = "private"
            r7 = 3
            java.lang.String r6 = "friend"
            r5 = 2
            java.lang.String r4 = "fans"
            r3 = 1
            java.lang.String r2 = "public"
            if (r0 == 0) goto L66
            if (r0 == r3) goto L64
            if (r0 == r5) goto L62
            if (r0 != r7) goto L66
            r1 = r8
        L4d:
            int r0 = r11.LIZ
            if (r0 == 0) goto L57
            if (r0 == r3) goto L60
            if (r0 == r5) goto L5e
            if (r0 == r7) goto L58
        L57:
            r8 = r2
        L58:
            r9.invoke(r11, r1, r8)
        L5b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5e:
            r8 = r6
            goto L58
        L60:
            r8 = r4
            goto L58
        L62:
            r1 = r6
            goto L4d
        L64:
            r1 = r4
            goto L4d
        L66:
            r1 = r2
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS955S0100000_18.invoke$9(kotlin.jvm.internal.ALambdaS955S0100000_18, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        BaseJediView subscribeEvent = (BaseJediView) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(subscribeEvent, "$this$subscribeEvent");
        Intrinsics.checkNotNullParameter(it, "it");
        CutVideoRootScene cutVideoRootScene = (CutVideoRootScene) aLambdaS955S0100000_18.l0;
        if (cutVideoRootScene.LLJZIJLIL()) {
            Context contextLLJJIJI = cutVideoRootScene.LLJJIJI();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = cutVideoRootScene.LLJJIJI().getString(R.string.__res_0x7f110819);
            c1drd.LIZ(cutVideoRootScene.getString(R.string.__res_0x7f110cca), new ACListenerS545S0100000_18(cutVideoRootScene, 2));
            c1drd.LIZIZ(cutVideoRootScene.getString(R.string.__res_0x7f110ec2), new ACListenerS565S0100000_46(cutVideoRootScene, 12));
            CreativeStyleDialogFactory.LIZ(contextLLJJIJI, 1202, c1drd).show();
        } else {
            CutVideoViewModel cutVideoViewModel = cutVideoRootScene.g;
            if (cutVideoViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel = null;
            }
            ShareContext shareContext = cutVideoViewModel.dl1().LJIIIZ;
            if (shareContext != null && ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_CUT) {
                ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(cutVideoRootScene.getActivity(), shareContext);
            } else {
                cutVideoRootScene.LLJJJIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        String content;
        int length;
        String content2;
        String content3;
        RecCoverTitleBean recCoverTitleBean = (RecCoverTitleBean) obj;
        if (!((Boolean) obj2).booleanValue()) {
            EditText editText = ((NewTextScene) aLambdaS955S0100000_18.l0).e;
            String str = "";
            if (editText != null) {
                if (recCoverTitleBean == null || (content3 = recCoverTitleBean.getContent()) == null) {
                    content3 = "";
                }
                editText.setText(content3);
            }
            Unit unit = null;
            try {
                EditText editText2 = ((NewTextScene) aLambdaS955S0100000_18.l0).e;
                if (editText2 != null) {
                    if (recCoverTitleBean != null && (content2 = recCoverTitleBean.getContent()) != null) {
                        length = content2.length();
                    } else {
                        length = 0;
                    }
                    editText2.setSelection(length);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.fea.tex.new13.NewTextScene$itemClick$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            NewCoverMob newCoverMobLLJLIL = ((NewTextScene) aLambdaS955S0100000_18.l0).LLJLIL();
            if (recCoverTitleBean != null && (content = recCoverTitleBean.getContent()) != null) {
                str = content;
            }
            newCoverMobLLJLIL.getClass();
            NewCoverMob.LJIILL("click_input_text", str);
            ((NewTextScene) aLambdaS955S0100000_18.l0).LLJJL().LJIIIIZZ = 1;
            if (recCoverTitleBean != null && recCoverTitleBean.getContent() != null && (((NewTextScene) aLambdaS955S0100000_18.l0).LLJJL().LJIIJ.isEmpty() || ((NewTextScene) aLambdaS955S0100000_18.l0).LLJJL().LJIIJ.size() < 3)) {
                ((NewTextScene) aLambdaS955S0100000_18.l0).LLJJL().LJIIJ.add(recCoverTitleBean.getContent());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS955S0100000_18 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r4
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.z(r0)
            r2 = 2
            if (r0 == 0) goto Lca
            r1 = 2
        L19:
            java.lang.String r0 = "note_default_expand"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L35
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.C(r0)
            if (r0 == 0) goto L30
        L2f:
            r1 = 3
        L30:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
        L35:
            java.lang.String r0 = "slide_left"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L5d
            if (r4 != 0) goto L5d
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.z(r0)
            if (r0 != 0) goto L84
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.H(r0)
            if (r0 != 0) goto L84
        L5b:
            r1 = r2
            goto L30
        L5d:
            java.lang.String r0 = "slide_right"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L86
            if (r4 != 0) goto L86
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.z(r0)
            if (r0 != 0) goto L84
            java.lang.Object r0 = r3.l0
            com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.H(r0)
            if (r0 != 0) goto L84
            goto L5b
        L84:
            r2 = r1
            goto L5b
        L86:
            java.lang.String r0 = "auto_open"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L91
            if (r4 != 0) goto L91
            goto L2f
        L91:
            java.lang.String r0 = "slide_up"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto La1
            java.lang.String r0 = "click_entrance"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto La4
        La1:
            if (r4 != 0) goto La4
            goto L30
        La4:
            java.lang.String r0 = "single_tap"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Laf
            if (r4 != 0) goto Laf
            goto L30
        Laf:
            java.lang.String r0 = "click_more"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lbb
            if (r4 != 0) goto Lbb
            goto L30
        Lbb:
            java.lang.String r0 = "click_highlight_entrance"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lc7
            if (r4 != 0) goto Lc7
            goto L30
        Lc7:
            r1 = -1
            goto L30
        Lca:
            r1 = 1
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS955S0100000_18.invoke$31(kotlin.jvm.internal.ALambdaS955S0100000_18, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS955S0100000_18 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            X.0lk0 r7 = (X.InterfaceC1373650lk0) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent r1 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent) r1
            java.lang.Class<X.0UCb> r0 = X.InterfaceC772540UCb.class
            X.0Ety r0 = r1.findReadyComponent(r1, r0)
            X.0UCb r0 = (X.InterfaceC772540UCb) r0
            r3 = 0
            if (r0 == 0) goto L8b
            X.0R5y r0 = r0.LO0()
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r0.LIZLLL()
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L8b
            java.lang.Object r0 = r2.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 1
            if (r0 == 0) goto L8b
            int r0 = r0.length()
            if (r0 == 0) goto L8b
            if (r2 == 0) goto L3f
            java.lang.Object r3 = r2.getFirst()
        L3f:
            java.lang.String r0 = r7.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L8b
            if (r2 == 0) goto L8b
            java.lang.Object r0 = r2.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L8b
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent r0 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent) r0
            android.content.Context r4 = X.C2274291DtI.LJFF(r0)
            X.1DRD r3 = new X.1DRD
            r3.<init>()
            java.lang.Object r2 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent r2 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent) r2
            X.1DSc r1 = r3.LIZ
            java.lang.String r0 = "您的编辑操作将被清除"
            r1.LIZIZ = r0
            X.0UCa r1 = new X.0UCa
            r1.<init>()
            java.lang.String r0 = "继续"
            r3.LIZIZ(r0, r1)
            X.0UCw r1 = new android.content.DialogInterface.OnClickListener() { // from class: X.0UCw
                static {
                    /*
                        X.0UCw r0 = new X.0UCw
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0UCw) X.0UCw.a X.0UCw
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC772750UCw.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC772750UCw.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC772750UCw.onClick(android.content.DialogInterface, int):void");
                }
            }
            java.lang.String r0 = "取消"
            r3.LIZ(r0, r1)
            r0 = 4005(0xfa5, float:5.612E-42)
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r4, r0, r3)
            r0.show()
        L88:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8b:
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent r1 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent) r1
            r0 = 0
            r1.W0(r7, r5, r0)
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS955S0100000_18.invoke$37(kotlin.jvm.internal.ALambdaS955S0100000_18, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        float translationX;
        Float fValueOf;
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        UnifyTrimTimePlayHead unifyTrimTimePlayHead = ((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).c;
        if (unifyTrimTimePlayHead != null) {
            translationX = unifyTrimTimePlayHead.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        float f = translationX + fFloatValue;
        UnifyTrimTimePlayHead unifyTrimTimePlayHead2 = ((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).c;
        if (unifyTrimTimePlayHead2 != null) {
            unifyTrimTimePlayHead2.setTranslationX(Math.min(Math.max(f, 0.0f), UnifyAdjustRangeUIScene.p));
        }
        UnifyAdjustRangeUIScene unifyAdjustRangeUIScene = (UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0;
        unifyAdjustRangeUIScene.getClass();
        float fMax = Math.max(f, 0.0f);
        float f2 = UnifyAdjustRangeUIScene.p;
        unifyAdjustRangeUIScene.g = MathKt__MathJVMKt.roundToLong(Math.min(fMax, f2) / ((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).f);
        C769070TzS c769070TzS = C769070TzS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyAdjustRangeUIScene move: timeHeadOffsetTime");
        sb.append(((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).g);
        sb.append(" startTimeInTrack ");
        sb.append(((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).j);
        sb.append(" originStartTime ");
        sb.append(((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).l);
        sb.append("cursorTransX ");
        ((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).getClass();
        sb.append(Math.min(Math.max(f, 0.0f), f2));
        sb.append(" , curX ");
        UnifyTrimTimePlayHead unifyTrimTimePlayHead3 = ((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).c;
        if (unifyTrimTimePlayHead3 != null) {
            fValueOf = Float.valueOf(unifyTrimTimePlayHead3.getX());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        C1G59.LIZJ(c769070TzS, StringBuilderCache.release(sb));
        ((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).getUiActions().LIZ.invoke(Long.valueOf(((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).g), Long.valueOf(((UnifyAdjustRangeUIScene) aLambdaS955S0100000_18.l0).g + r0.j));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("direction, fraction: ");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(fFloatValue);
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        boolean z = false;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        if (((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).LJIILJJIL()) {
                            ((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).z0().switchSticker(false);
                        } else {
                            ((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).LLLLLLLZIL("slide_right", true, false, true, 1);
                        }
                    }
                } else if (((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).LJIILJJIL()) {
                    ((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).z0().switchSticker(true);
                } else {
                    ((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).LLLLLLLZIL("slide_left", true, false, true, 1);
                }
            } else {
                ((EditPageSlideSlipBottomStickerComponent) aLambdaS955S0100000_18.l0).LLLLLLLZIL("slide_down", false, false, true, 1);
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) throws UnsupportedBranchException {
        int iFb1;
        InfiniPackData infiniPackData;
        InfiniPackData infiniPackDataCopy;
        LongPressPanelClickEvent event = (LongPressPanelClickEvent) obj;
        Bundle bundle = (Bundle) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (bundle != null) {
            bundle.putBoolean("is_from_edit_page", false);
        }
        if (bundle != null) {
            bundle.putBoolean("from_long_press_panel", true);
            bundle.putLong("media_im_send_click_time", System.currentTimeMillis());
        }
        int i = C1079220e57.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((PublishIMShareComponent) aLambdaS955S0100000_18.l0).getClass();
            }
        } else {
            if (bundle != null) {
                bundle.putBoolean("hideBottomTips", true);
            }
            PublishIMShareComponent publishIMShareComponent = (PublishIMShareComponent) aLambdaS955S0100000_18.l0;
            if (bundle == null) {
                publishIMShareComponent.getClass();
                C1G59.LIZLLL(ToolsLogBusiness.SendMsg.INSTANCE, "InfiniIMShareApi", "===> bundle is null");
            } else {
                PublishData publishData = publishIMShareComponent.c;
                if (!(publishData instanceof EditModelPublishData)) {
                    if (publishData instanceof CreationDataPublishData) {
                        CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
                        if (!packData.isEmpty()) {
                            if (packData.size() == 1) {
                                infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData);
                            } else {
                                InterfaceC746150T8o interfaceC746150T8o = (InterfaceC746150T8o) publishIMShareComponent.g.getValue(publishIMShareComponent, PublishIMShareComponent.j[1]);
                                if (interfaceC746150T8o != null) {
                                    iFb1 = interfaceC746150T8o.fb1();
                                } else {
                                    iFb1 = 0;
                                }
                                infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(packData, iFb1);
                            }
                            if (infiniPackData != null && (infiniPackDataCopy = infiniPackData.copy(infiniPackData.uuid, infiniPackData.originalData, infiniPackData.originDataList, infiniPackData.externalTracks, infiniPackData._nleString, infiniPackData.coverUrl, infiniPackData.coverOriginUrl, infiniPackData.coverModel, infiniPackData.filterModel, infiniPackData.filterList, infiniPackData.filterData, infiniPackData.advanceEditEffectData, infiniPackData.isUseAdvancedEditAudio, infiniPackData.slotAdjustment, infiniPackData.syntheticData, infiniPackData.resourceMode, infiniPackData.packMode, infiniPackData.packFrameMode, infiniPackData.stickerData, infiniPackData.advanceEditorData, infiniPackData.nativeTextData, infiniPackData.transcodingData, infiniPackData.adjustData, infiniPackData.gestureSupport, infiniPackData.editedData, infiniPackData.audioEffectData, infiniPackData.editPageEffectData, infiniPackData.infiniBeautyData, infiniPackData.subtitleData, infiniPackData.subtitlesTemplate, infiniPackData.packComposerId, infiniPackData.canvasBgData, infiniPackData.securityData, infiniPackData.brushData, infiniPackData.smartBeautyData, infiniPackData.aiImageExpandData, infiniPackData.packType, infiniPackData.mobCutSameData, infiniPackData.livePhotoData, infiniPackData.eraseData, infiniPackData.aiEnhanceData, infiniPackData.aiCommonData, infiniPackData.videoTransNoteData, infiniPackData.aigcSetCoverBySelf, infiniPackData.isBlackFrame)) != null) {
                                CreationData creationDataLIZ = CreationDataDraftExtKt.LIZ(creationData);
                                creationDataLIZ.getEditorData().syncPackData(CollectionsKt__CollectionsKt.arrayListOf(infiniPackDataCopy));
                                C755800Te3 c755800Te3 = new C755800Te3(creationDataLIZ, publishIMShareComponent.f, bundle, System.currentTimeMillis(), infiniPackDataCopy);
                                CreativeMonitorExperiment.LJ("edit_send_message_btn_click");
                                ((C760360TlP) AVServiceImpl.LIZIZ().shareMsgService()).LIZ(C2274291DtI.LJ(publishIMShareComponent), c755800Te3);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    ((EditModelPublishData) publishData).getEditModel();
                    throw new UnsupportedBranchException();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS955S0100000_18 aLambdaS955S0100000_18, Object obj, Object obj2) {
        NewMomentEnterEditParam momentModel;
        ArrayList arrayListArrayListOf;
        int width;
        NewMomentEnterEditParam momentModel2;
        CreationData creationData = (CreationData) obj;
        String outputPath = (String) obj2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        if (C2268221DjV.LIZ().LJJIJ().newMomentSaveLocalWhenPublish()) {
            ((InfiniMomentEditBottomBarComponent) aLambdaS955S0100000_18.l0).t0(creationData, outputPath, "auto");
        }
        creationData.getEditReportModel().setShootWay("close_friends_moment");
        NewMomentEnterEditParam momentModel3 = creationData.getMomentModel();
        if (momentModel3 != null) {
            momentModel3.setFilePath(outputPath);
        }
        InfiniSecurityData safeData = creationData.getSafeData();
        List<TextStickerTextWrap> listLJLJJLL = CreationReviewerExtKt.LJLJJLL(creationData);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJLJJLL, 10));
        Iterator it = ((ArrayList) listLJLJJLL).iterator();
        while (it.hasNext()) {
            arrayList.add(((TextStickerTextWrap) it.next()).getText());
        }
        if (((!arrayList.isEmpty()) || ((momentModel2 = creationData.getMomentModel()) != null && momentModel2.isFromUpload())) && (momentModel = creationData.getMomentModel()) != null && momentModel.getExtraUploadFrames() != null) {
            NewMomentEnterEditParam momentModel4 = creationData.getMomentModel();
            Intrinsics.checkNotNull(momentModel4);
            String extraUploadFrames = momentModel4.getExtraUploadFrames();
            Intrinsics.checkNotNull(extraUploadFrames);
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(extraUploadFrames);
        } else {
            arrayListArrayListOf = null;
        }
        safeData.setImagesExtraUploadFrames(arrayListArrayListOf);
        safeData.setImagesExtraUploadText(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(32, arrayList)));
        InfiniShootModel shootModel = creationData.getShootModel();
        AspectRatioData aspectRatioData = new AspectRatioData(0, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, -1);
        NewMomentEnterEditParam momentModel5 = creationData.getMomentModel();
        int height = -1;
        if (momentModel5 != null) {
            width = momentModel5.getWidth();
        } else {
            width = -1;
        }
        aspectRatioData.setAspectRatioPreviewWidth(width);
        NewMomentEnterEditParam momentModel6 = creationData.getMomentModel();
        if (momentModel6 != null && Float.valueOf(momentModel6.getMomentRatio()) != null && aspectRatioData.getAspectRatioPreviewWidth() != -1) {
            float aspectRatioPreviewWidth = aspectRatioData.getAspectRatioPreviewWidth();
            NewMomentEnterEditParam momentModel7 = creationData.getMomentModel();
            Intrinsics.checkNotNull(momentModel7);
            height = (int) (aspectRatioPreviewWidth / momentModel7.getMomentRatio());
        } else {
            NewMomentEnterEditParam momentModel8 = creationData.getMomentModel();
            if (momentModel8 != null) {
                height = momentModel8.getHeight();
            }
        }
        aspectRatioData.setAspectRatioPreviewHeight(height);
        shootModel.setAspectRatioContext(aspectRatioData);
        InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent = (InfiniMomentEditBottomBarComponent) aLambdaS955S0100000_18.l0;
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) infiniMomentEditBottomBarComponent.f.getValue(infiniMomentEditBottomBarComponent, InfiniMomentEditBottomBarComponent.n[3]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.H70(DraftSaveFrom.MOMENT, AFLambdaS375S0000000_18.get$arr$(260), AFLambdaS431S0000000_18.get$arr$(13), null);
        }
        NewMomentMob.LIZIZ(creationData);
        InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent2 = (InfiniMomentEditBottomBarComponent) aLambdaS955S0100000_18.l0;
        infiniMomentEditBottomBarComponent2.getClass();
        ArrayList arrayList2 = new ArrayList();
        List<StickerItemModel> listP0 = CreationReviewerExtKt.p0(creationData);
        Iterator it2 = ((ArrayList) listP0).iterator();
        while (it2.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it2.next();
            if (stickerItemModel != null) {
                if (stickerItemModel.isTextSticker()) {
                    arrayList2.add(C744300T1l.LJIIIIZZ(((TextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, TextStickerData.class)).getTextWrapList()));
                } else if (stickerItemModel.isTextTemplateSticker()) {
                    arrayList2.add(C741020SvJ.LIZ(((TextTemplateStickerModel) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, TextTemplateStickerModel.class)).getTextList()));
                }
            }
            arrayList2.add("");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//studio/create/?shoot_way=");
        sb.append(creationData.getEditReportModel().getShootWay());
        sb.append("&initial_tab=photo_m");
        StringBuilderCache.release(sb);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new InfiniMomentEditBottomBarComponent$realToPublish$2(infiniMomentEditBottomBarComponent2, outputPath, creationData, listP0, arrayList2, null), 3, null);
        return Unit.INSTANCE;
    }
}
