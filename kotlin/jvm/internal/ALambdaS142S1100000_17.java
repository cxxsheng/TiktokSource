package kotlin.jvm.internal;

import X.C0S9V;
import X.C0SPM;
import X.C0T54;
import X.C0T70;
import X.C0TEN;
import X.C0TH7;
import X.C1EHE;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C677710QbO;
import X.C711530Roq;
import X.C711590Row;
import X.C712030Rpe;
import X.C712410RqG;
import X.C718210Rzc;
import X.C733610SjM;
import X.C738080SqZ;
import X.C743740Szh;
import X.InterfaceC383470Ety;
import X.InterfaceC718610S0q;
import X.InterfaceC730710Seg;
import X.InterfaceC733940Sjt;
import X.InterfaceC737140Sp3;
import X.InterfaceC737660Spt;
import X.InterfaceC737870SqE;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.adjust.ImageAdjustState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractStickerCheckUtils;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.AVDraftServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.MiniAppShareBgmViewState;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash_mob.InspirationResponse;
import com.ss.android.ugc.aweme.sticker.text.CoverEffectTextMob;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorComponent;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.TextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponentV2;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.aweme.tools.infini.music.soundeffect.ADVEditorSoundEffectPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniLyricStickerDependenciesDelegate;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.share.EditShareComponent;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobHashTagResponse;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerHashTagLogicComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.restore.CutoutTemplateResourceSlotRestoreTask;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.CustomTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.creation.BizData;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class ALambdaS142S1100000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(C0SPM c0spm, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0spm;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(AVDraftServiceImpl aVDraftServiceImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVDraftServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(RecordFlashMobStickerViewModel recordFlashMobStickerViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordFlashMobStickerViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(AVMusic aVMusic, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVMusic;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(VideoPublishEditModel videoPublishEditModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(NewCoverMob newCoverMob, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = newCoverMob;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(CreationData creationData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(PublishData publishData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(EditSubtitleScene editSubtitleScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editSubtitleScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(IEditDataDelegate iEditDataDelegate, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iEditDataDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(CoverEffectTextMob coverEffectTextMob, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = coverEffectTextMob;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aDVEditorTextStickerEditorComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(TextStickerInputLayoutHelper textStickerInputLayoutHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = textStickerInputLayoutHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoTextStickerInputLayoutHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(ADVEditorBottomBarComponentV2 aDVEditorBottomBarComponentV2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aDVEditorBottomBarComponentV2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(InfiniBottomBarComponent infiniBottomBarComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniBottomBarComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(InfiniBottomBarGroupComponent infiniBottomBarGroupComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniBottomBarGroupComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(ADVEditorSoundEffectPanelComponent aDVEditorSoundEffectPanelComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aDVEditorSoundEffectPanelComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(InfiniLyricStickerDependenciesDelegate infiniLyricStickerDependenciesDelegate, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniLyricStickerDependenciesDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(InfiniTagPanelScene infiniTagPanelScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniTagPanelScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(EditRootScene editRootScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editRootScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(EditShareComponent editShareComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editShareComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(ReadTextEffectScene readTextEffectScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = readTextEffectScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(FlashMobStickerHashTagLogicComponent flashMobStickerHashTagLogicComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = flashMobStickerHashTagLogicComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(CutoutTemplateResourceSlotRestoreTask cutoutTemplateResourceSlotRestoreTask, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cutoutTemplateResourceSlotRestoreTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(BaseSticker baseSticker, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseSticker;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(VEVideoEditor vEVideoEditor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = vEVideoEditor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(Ref.FloatRef floatRef, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = floatRef;
        this.s0 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS142S1100000_17.l1).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("cover_template_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS142S1100000_17.l1).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("to_status", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS142S1100000_17.l1).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("text_template_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS142S1100000_17.l1).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("tab_name", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS142S1100000_17.l1).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("text_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS142S1100000_17.l1).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("paragraph_style", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIILIIL = ((CoverEffectTextMob) aLambdaS142S1100000_17.l1).LJIILIIL();
        eventMapBuilderLJIILIIL.appendParam("font", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIILIIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        ImageEditBean it = (ImageEditBean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AVDraftServiceImpl aVDraftServiceImpl = (AVDraftServiceImpl) aLambdaS142S1100000_17.l1;
        String str = aLambdaS142S1100000_17.s0;
        aVDraftServiceImpl.getClass();
        return Boolean.valueOf(AVDraftServiceImpl.LIZ(it, str));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("to_status", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("paragraph_style", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("to_status", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("to_status", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("from", ((C0SPM) aLambdaS142S1100000_17.l1).LIZJ);
        creativeMobEvent.appendParam("focus_set", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ((CreationData) aLambdaS142S1100000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParam("tab_name", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS142S1100000_17.l1);
        eventMapBuilderLJIIIIZZ.appendParam("cover_template_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS142S1100000_17.l1);
        eventMapBuilderLJIIIIZZ.appendParam("cover_template_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        InterfaceC718610S0q it = (InterfaceC718610S0q) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.uL(aLambdaS142S1100000_17.s0, CollectionsKt__CollectionsJVMKt.listOf(((CutoutTemplateResourceSlotRestoreTask) aLambdaS142S1100000_17.l1).a));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        ((Ref.FloatRef) aLambdaS142S1100000_17.l1).element = editorPro.LJ().LIZ().LIZ(aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS142S1100000_17.l1);
        eventMapBuilderLJIIIIZZ.appendParam("action_type ", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        MiniAppShareBgmViewState setState = (MiniAppShareBgmViewState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(TuplesKt.to((AVMusic) aLambdaS142S1100000_17.l1, aLambdaS142S1100000_17.s0), setState.statusCode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = SubtitleMobExtKt.LIZ(((EditSubtitleScene) aLambdaS142S1100000_17.l1).LLLILZJ(), false);
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        EditSubtitleScene editSubtitleScene = (EditSubtitleScene) aLambdaS142S1100000_17.l1;
        BaseJediView.DefaultImpls.LJIJ(editSubtitleScene, editSubtitleScene.LLLJL(), new ALambdaS901S0100000_17(eventMapBuilderLIZ, 169));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        C738080SqZ setState = (C738080SqZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent(((ADVEditorTextStickerEditorComponent) aLambdaS142S1100000_17.l1).u0().ha0(((ADVEditorTextStickerEditorComponent) aLambdaS142S1100000_17.l1).c));
        String str = aLambdaS142S1100000_17.s0;
        if (str == null) {
            str = "PAGE_TAG_KEYBOARD";
        }
        return C738080SqZ.LIZ(setState, uIEvent, new UIEvent(str), null, 51);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = TextStickerInputLayoutHelper.LIZ((TextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("text_interact_type", aLambdaS142S1100000_17.s0);
        MobUtilsKt.LJJIJLIJ(((TextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1).LIZ, eventMapBuilderLIZ);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        InspirationResponse response = (InspirationResponse) obj;
        ((RecordFlashMobStickerViewModel) aLambdaS142S1100000_17.l1).f = response;
        Keva keva = C743740Szh.LIZ;
        String shootWay = aLambdaS142S1100000_17.s0;
        Intrinsics.checkNotNull(response);
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(response, "response");
        C743740Szh.LIZ.storeString(shootWay, GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), response));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        BottomBarMenu bottomBarMenu = (BottomBarMenu) obj;
        if (bottomBarMenu != ((ADVEditorBottomBarComponentV2) aLambdaS142S1100000_17.l1).q.getValue()) {
            ADVEditorBottomBarComponentV2 aDVEditorBottomBarComponentV2 = (ADVEditorBottomBarComponentV2) aLambdaS142S1100000_17.l1;
            aDVEditorBottomBarComponentV2.r = aDVEditorBottomBarComponentV2.q.getValue();
            ((ADVEditorBottomBarComponentV2) aLambdaS142S1100000_17.l1).q.setValue(bottomBarMenu);
            BottomBarMobHelper.LJIIJ(((ADVEditorBottomBarComponentV2) aLambdaS142S1100000_17.l1).getCreationData(), ((ADVEditorBottomBarComponentV2) aLambdaS142S1100000_17.l1).r, bottomBarMenu, aLambdaS142S1100000_17.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CreationData creationData = ((ADVEditorSoundEffectPanelComponent) aLambdaS142S1100000_17.l1).ik().r5().getCreationData();
        if (creationData != null) {
            BottomBarMobHelper.LIZ(creationData, creativeMobEvent);
        }
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        creativeMobEvent.appendParam("tab_name", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("font", aLambdaS142S1100000_17.s0);
        eventMapBuilderLIZ.appendParam("is_subtitle", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        String str = aLambdaS142S1100000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        String str = aLambdaS142S1100000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_from", "video_edit_page");
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("enter_from", "video_edit_page");
        eventMapBuilderLIZ.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        String str = aLambdaS142S1100000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        String str = aLambdaS142S1100000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1);
        String str = aLambdaS142S1100000_17.s0;
        C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str, StringExtKt.isNotNullOrEmpty(str));
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        TagInteractionStickerStruct updateStruct = (TagInteractionStickerStruct) obj;
        Intrinsics.checkNotNullParameter(updateStruct, "$this$updateStruct");
        if (updateStruct.type == 1) {
            String str = aLambdaS142S1100000_17.s0;
            updateStruct.title = str;
            CustomTagInteractionStickerStruct customTagInteractionStickerStruct = updateStruct.customTag;
            Intrinsics.checkNotNull(customTagInteractionStickerStruct);
            customTagInteractionStickerStruct.name = str;
            return updateStruct;
        }
        TagInteractionStickerStruct tagInteractionStickerStructLLJJJ = ((InfiniTagPanelScene) aLambdaS142S1100000_17.l1).LLJJJ();
        String str2 = aLambdaS142S1100000_17.s0;
        tagInteractionStickerStructLLJJJ.title = str2;
        CustomTagInteractionStickerStruct customTagInteractionStickerStruct2 = tagInteractionStickerStructLLJJJ.customTag;
        Intrinsics.checkNotNull(customTagInteractionStickerStruct2);
        customTagInteractionStickerStruct2.name = str2;
        tagInteractionStickerStructLLJJJ.orientation = updateStruct.orientation;
        return tagInteractionStickerStructLLJJJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        NLETrack getTrack = (NLETrack) obj;
        Intrinsics.checkNotNullParameter(getTrack, "$this$getTrack");
        NLETrackType nLETrackTypeLJJLJ = getTrack.LJJLJ();
        NLETrackType nLETrackType = (NLETrackType) aLambdaS142S1100000_17.l1;
        if (nLETrackTypeLJJLJ == nLETrackType && nLETrackType == NLETrackType.VIDEO) {
            return Boolean.TRUE;
        }
        NLETrackType nLETrackTypeLJJLJ2 = getTrack.LJJLJ();
        NLETrackType nLETrackType2 = (NLETrackType) aLambdaS142S1100000_17.l1;
        if (nLETrackTypeLJJLJ2 == nLETrackType2 && nLETrackType2 == NLETrackType.AUDIO) {
            return Boolean.valueOf(Intrinsics.areEqual(C712030Rpe.LIZ(getTrack), aLambdaS142S1100000_17.s0));
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        ChallengeCenter challengeCenterLJJIIZ;
        AVChallenge aVChallenge = (AVChallenge) obj;
        if (aVChallenge != null) {
            ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aLambdaS142S1100000_17.l1;
            readTextEffectScene.P2.put(aLambdaS142S1100000_17.s0, aVChallenge);
            InterfaceC737660Spt interfaceC737660SptLJLJL = readTextEffectScene.a.LIZLLL().LJLJL();
            if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null) {
                challengeCenterLJJIIZ.offerChallenge(IChallengeCenter.Type.READ_TEXT, IChallengeCenter.Status.EDIT, aVChallenge);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        C418520GMl tag = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlashMobStickerHashTag:requestFlashMobHashTag] fetch failed! reason: ");
        sb.append(((Throwable) obj).getMessage());
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((FlashMobStickerHashTagLogicComponent) aLambdaS142S1100000_17.l1).s0(aLambdaS142S1100000_17.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0 = ((InterfaceC730710Seg) it).hf0();
        if (interfaceC737140Sp3Hf0 != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC718610S0q.class, new ALambdaS142S1100000_17((CutoutTemplateResourceSlotRestoreTask) aLambdaS142S1100000_17.l1, aLambdaS142S1100000_17.s0, 67));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        ImageAdjustState setState = (ImageAdjustState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (setState.getEditParams() != null) {
            Integer numValueOf = Integer.valueOf(((Number) setState.getEditParams().peekContent().getFirst()).intValue());
            String str = aLambdaS142S1100000_17.s0;
            ImageAdjustInfo imageAdjustInfo = (ImageAdjustInfo) aLambdaS142S1100000_17.l1;
            if (imageAdjustInfo == null) {
                imageAdjustInfo = new ImageAdjustInfo(1.0f, 0.0f, 0.0f, 0, false, 0.0f, 0.0f);
            }
            return setState.copy(setState.ui, new JediTripeEvent<>(new Triple(numValueOf, str, imageAdjustInfo)), setState.editParams, setState.showPanelEvent, setState.clearAllStickersEvent, setState.creationId, setState.dispatchContainerLayoutParamsEvent, setState.containerLayoutParams);
        }
        return setState;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZ);
        creativeMobEvent.appendParam("draft_id", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZIZ);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("prop_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJFF);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("draft_id", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("prop_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("content_type", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getMobData().getContentSource());
        creativeMobEvent.appendParam("shoot_way", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZJ);
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJFF);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJ);
        creativeMobEvent.appendParam("sticker_type", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJ);
        creativeMobEvent.appendParam("sticker_type", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZJ);
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZ);
        creativeMobEvent.appendParam("is_subtitle", ProfileManager.VERSION);
        creativeMobEvent.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LJFF);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS142S1100000_17.l1).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        boolean z;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1);
        eventMapBuilderLIZ.appendParam("text_interact_type", aLambdaS142S1100000_17.s0);
        InterfaceC737870SqE context = ((VideoTextStickerInputLayoutHelper) aLambdaS142S1100000_17.l1).LIZ.getShortVideoContext();
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(context.getEditReportModel().getAlbumMaterialSource()) && (TextUtils.equals(context.getEditReportModel().getContentType(), "multi_photo") || TextUtils.equals(context.getEditReportModel().getShootWay(), "single_song"))) {
            z = true;
        } else {
            z = false;
        }
        C0T70.LIZIZ(eventMapBuilderLIZ, "photo_source", context.getEditReportModel().getAlbumMaterialSource(), z);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "edit_share_btn");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniBottomBarComponent) aLambdaS142S1100000_17.l1).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniBottomBarComponent) aLambdaS142S1100000_17.l1).getCreationData()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniBottomBarComponent) aLambdaS142S1100000_17.l1).getCreationData()));
        creativeMobEvent.appendParam("panel_type", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "edit_share_btn");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniBottomBarGroupComponent) aLambdaS142S1100000_17.l1).l));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniBottomBarGroupComponent) aLambdaS142S1100000_17.l1).l));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniBottomBarGroupComponent) aLambdaS142S1100000_17.l1).l));
        creativeMobEvent.appendParam("panel_type", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS142S1100000_17.s0;
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, str, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, new UIEvent(new Pair(str, ((NativeTextContentData) aLambdaS142S1100000_17.l1).getExtraList())), null, null, null, null, -33554433, 126975);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", C0TH7.GV((VideoPublishEditModel) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("aweme_type", String.valueOf(VideoPublishEditModelExtKt.LJIIZILJ((VideoPublishEditModel) aLambdaS142S1100000_17.l1)));
        creativeMobEvent.appendParam("material_id", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", C0TH7.GV((CreationData) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("aweme_type", String.valueOf(CreationReviewerExtKt.LJJIJIL((CreationData) aLambdaS142S1100000_17.l1)));
        creativeMobEvent.appendParam("material_id", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        boolean z;
        AVMusic it = (AVMusic) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EditRootScene editRootScene = (EditRootScene) aLambdaS142S1100000_17.l1;
        String str = aLambdaS142S1100000_17.s0;
        if (C0S9V.LIZIZ(editRootScene.LLLLIILL().getVideoLength(), it) && !((EditMusicViewModel) editRootScene.N.getValue()).c) {
            z = true;
        } else {
            z = false;
        }
        if (VideoPublishEditModelExt.LJIIIZ()) {
            editRootScene.LLLLIILLL().j6(it.path, it, -1, true, z, false, false);
        } else {
            AVChooseMusicResult aVChooseMusicResult = new AVChooseMusicResult();
            aVChooseMusicResult.setCancelCurrentMusic(false);
            aVChooseMusicResult.setMusicOrigin(str);
            aVChooseMusicResult.setMusic(it);
            aVChooseMusicResult.setLoopSwitchOn(z);
            editRootScene.LLLLIILLL().a6(aVChooseMusicResult);
        }
        EditStickerAdaptApi editStickerAdaptApiBg1 = editRootScene.Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.nK();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((EditShareComponent) aLambdaS142S1100000_17.l1).t0()));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((EditShareComponent) aLambdaS142S1100000_17.l1).t0()));
        creativeMobEvent.appendParam("is_minimalism", VideoPublishEditModelExt.LJJLIIIIJ(((EditShareComponent) aLambdaS142S1100000_17.l1).t0()) ? 1 : 0);
        creativeMobEvent.appendParam("panel_type", aLambdaS142S1100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        List<String> listLJJLIIIJLLLLLLLZ;
        FlashMobHashTagResponse flashMobHashTagResponse = (FlashMobHashTagResponse) obj;
        C418520GMl tag = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlashMobStickerHashTag:requestFlashMobHashTag] flash mob text:");
        sb.append(aLambdaS142S1100000_17.s0);
        sb.append(" response:");
        sb.append(flashMobHashTagResponse);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ((FlashMobStickerHashTagLogicComponent) aLambdaS142S1100000_17.l1).s0(aLambdaS142S1100000_17.s0, flashMobHashTagResponse);
        InteractStickerCheckUtils interactStickerCheckUtils = InteractStickerCheckUtils.INSTANCE;
        boolean z = false;
        if (flashMobHashTagResponse.LJJLIIIJLJLI() && ((listLJJLIIIJLLLLLLLZ = flashMobHashTagResponse.LJJLIIIJLLLLLLLZ()) == null || listLJJLIIIJLLLLLLLZ.isEmpty())) {
            z = true;
        }
        interactStickerCheckUtils.mobFlashMobApiHashtagCheck(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        FilterParams colorFilter;
        C712410RqG editorPro = (C712410RqG) obj;
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        if (!TextUtils.isEmpty(((VEVideoEditor) aLambdaS142S1100000_17.l1).LJJI) && (colorFilter = editorPro.LJ().getColorFilter()) != null) {
            String str = ((VEVideoEditor) aLambdaS142S1100000_17.l1).LJJI;
            Intrinsics.checkNotNull(str);
            colorFilter.LIZ(str);
        }
        FilterParams filterParams = new FilterParams(FilterParams.Type.COLOR);
        String str2 = aLambdaS142S1100000_17.s0;
        Intrinsics.checkNotNull(str2);
        filterParams.LIZJ(str2, null, "");
        editorPro.LJ().LJJIJIIJI(filterParams);
        ((VEVideoEditor) aLambdaS142S1100000_17.l1).LJJI = aLambdaS142S1100000_17.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("redo_type", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getContentSource());
        creativeMobEvent.appendParam("is_draft", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).Vr() ? 1 : 0);
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).LIZ());
        creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).Om().getVideoCount(), ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).Om().getPhotoCount(), 0));
        creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String propId;
        String creationId;
        String shootWay;
        String stickerType;
        String selectFrom;
        Integer numValueOf;
        String tabName;
        Boolean boolValueOf;
        String mvSource;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobParams stickerMobParams = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        String mvType = null;
        if (stickerMobParams != null) {
            propId = stickerMobParams.getPropId();
        } else {
            propId = null;
        }
        creativeMobEvent.appendParam("prop_id", propId);
        StickerMobParams stickerMobParams2 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams2 != null) {
            creationId = stickerMobParams2.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        StickerMobParams stickerMobParams3 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams3 != null) {
            shootWay = stickerMobParams3.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("adjust_method", aLambdaS142S1100000_17.s0);
        StickerMobParams stickerMobParams4 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams4 != null) {
            stickerType = stickerMobParams4.getStickerType();
        } else {
            stickerType = null;
        }
        creativeMobEvent.appendParam("sticker_type", stickerType);
        StickerMobParams stickerMobParams5 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams5 != null) {
            selectFrom = stickerMobParams5.getSelectFrom();
        } else {
            selectFrom = null;
        }
        creativeMobEvent.appendParam("sticker_select_from", selectFrom);
        StickerMobParams stickerMobParams6 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams6 != null) {
            numValueOf = Integer.valueOf(stickerMobParams6.getPanelPosition());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("impr_position", numValueOf);
        StickerMobParams stickerMobParams7 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams7 != null) {
            tabName = stickerMobParams7.getTabName();
        } else {
            tabName = null;
        }
        creativeMobEvent.appendParam("tab_name", tabName);
        StickerMobParams stickerMobParams8 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams8 != null) {
            boolValueOf = Boolean.valueOf(stickerMobParams8.isMattingImage());
        } else {
            boolValueOf = null;
        }
        creativeMobEvent.appendParam("is_matting_image", boolValueOf);
        StickerMobParams stickerMobParams9 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams9 != null) {
            mvSource = stickerMobParams9.getMvSource();
        } else {
            mvSource = null;
        }
        creativeMobEvent.appendParam("mv_source", mvSource);
        StickerMobParams stickerMobParams10 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams10 != null) {
            mvType = stickerMobParams10.getMvType();
        }
        creativeMobEvent.appendParam("mv_type", mvType);
        if (((BaseSticker) aLambdaS142S1100000_17.l1) instanceof C733610SjM) {
            creativeMobEvent.appendParam("is_subtitle", 1);
        } else {
            creativeMobEvent.appendParam("is_subtitle", 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_method", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("shoot_way", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("entrance", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditReportModel().getShootEntrance());
        creativeMobEvent.appendParam("content_type", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getMobData().getContentSource());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("is_multi_content", ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getMobData().LIZ());
        MobUtilsKt.LJJIJL(creativeMobEvent, ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getShortVideoContext().getEditReportModel(), ((IEditDataDelegate) aLambdaS142S1100000_17.l1).getMobData().getContentType());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("undo_type", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getContentType());
        creativeMobEvent.appendParam("content_source", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).getContentSource());
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).Vr()));
        creativeMobEvent.appendParam("enter_from", "clip_edit_page");
        creativeMobEvent.appendParam("is_multi_content", ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).LIZ());
        creativeMobEvent.appendParam("mix_type", C677710QbO.LIZ(((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).Om().getVideoCount(), ((InterfaceC744940T3x) aLambdaS142S1100000_17.l1).Om().getPhotoCount(), 0));
        creativeMobEvent.appendParam("is_sync_page", AdvancedEditMobHelperKt.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String str;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS142S1100000_17.l1).getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS142S1100000_17.s0);
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getContentType());
        creativeMobEvent.appendParam("content_source", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getContentSource());
        creativeMobEvent.appendParam("shoot_way", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", "publishing");
        creativeMobEvent.appendParam("is_multi_content", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().isMultiContent());
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ((PublishData) aLambdaS142S1100000_17.l1));
        String str2 = "0";
        if (!C0T54.LIZIZ((PublishData) aLambdaS142S1100000_17.l1) && !C0T54.LIZJ((PublishData) aLambdaS142S1100000_17.l1)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_note", str);
        if (C0TEN.LJIIZILJ((PublishData) aLambdaS142S1100000_17.l1)) {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_new_story", str2);
        Creation composerData = ((PublishData) aLambdaS142S1100000_17.l1).getComposerData();
        BizData bizData = null;
        if (composerData != null) {
            bizData = composerData.getBizData();
        }
        if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("click_privacy_setting")) != null) {
            creativeMobEvent.appendParam(map);
        }
        String strLJFF = C0TEN.LJFF((PublishData) aLambdaS142S1100000_17.l1);
        if (strLJFF != null && strLJFF.length() > 0) {
            creativeMobEvent.appendParam("group_id", strLJFF);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("content_source", ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("photo_source", ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getEditReportModel().getPhotoSource());
        creativeMobEvent.appendParam("shoot_way", ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", aLambdaS142S1100000_17.s0);
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS142S1100000_17.l1;
        String str = "default";
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) baseShortVideoContext));
            if (((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS142S1100000_17.l1)).isImageEditMode()) {
                if (((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS142S1100000_17.l1)).getCoverPublishModel().getImageCurrentIndex() != 0) {
                    str = "select";
                }
                creativeMobEvent.appendParam("cover_selected_from", str);
            } else {
                C711590Row.LIZ((VideoPublishEditModel) ((BaseShortVideoContext) aLambdaS142S1100000_17.l1), creativeMobEvent);
            }
        } else if (baseShortVideoContext instanceof CreationData) {
            creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) baseShortVideoContext));
            CoverPublishModel coverPublishModel = ((BaseShortVideoContext) aLambdaS142S1100000_17.l1).getPublishModel().getCoverPublishModel();
            if (coverPublishModel != null && coverPublishModel.getImageCurrentIndex() != 0) {
                str = "select";
            }
            creativeMobEvent.appendParam("cover_selected_from", str);
            creativeMobEvent.appendParam("is_infini", 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJIILJJIL = C0TEN.LJIILJJIL((PublishData) aLambdaS142S1100000_17.l1);
        int iIntValue = pairLJIILJJIL.getFirst().intValue();
        int iIntValue2 = pairLJIILJJIL.getSecond().intValue();
        creativeMobEvent.appendParam("photo_source", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getEditReportModel().getPhotoSource());
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS142S1100000_17.l1).getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getContentSource());
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS142S1100000_17.l1).getMobData().getContentType());
        if (iIntValue + iIntValue2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("add_type", aLambdaS142S1100000_17.s0);
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ((PublishData) aLambdaS142S1100000_17.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C711530Roq mediaCount = ((CreationData) aLambdaS142S1100000_17.l1).getEditorData().getMediaCount();
        creativeMobEvent.appendParam("enter_from", InfiniEditPageMobKt.LIZ((CreationData) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS142S1100000_17.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS142S1100000_17.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS142S1100000_17.l1));
        creativeMobEvent.appendParam("is_multi_content", mediaCount.LIZIZ() ? 1 : 0);
        String str2 = aLambdaS142S1100000_17.s0;
        C0T70.LIZIZ(creativeMobEvent, "enter_method", str2, LoaderUtil.INSTANCE.isNotNullOrEmpty(str2));
        creativeMobEvent.appendParam("is_infini", 1);
        if (CreationReviewerExtKt.LLLLZLLIL((CreationData) aLambdaS142S1100000_17.l1)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_note", str);
        creativeMobEvent.appendParam("is_select_pic_frame", ObjectExtKt.toInt(CreationReviewerExtKt.LLZILL((CreationData) aLambdaS142S1100000_17.l1)));
        creativeMobEvent.appendParam("is_select_video_frame", ObjectExtKt.toInt(CreationReviewerExtKt.LLZL((CreationData) aLambdaS142S1100000_17.l1)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String propId;
        String creationId;
        String shootWay;
        String stickerType;
        String selectFrom;
        Integer numValueOf;
        String tabName;
        Boolean boolValueOf;
        String mvSource;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobParams stickerMobParams = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        String mvType = null;
        if (stickerMobParams != null) {
            propId = stickerMobParams.getPropId();
        } else {
            propId = null;
        }
        creativeMobEvent.appendParam("prop_id", propId);
        StickerMobParams stickerMobParams2 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams2 != null) {
            creationId = stickerMobParams2.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        StickerMobParams stickerMobParams3 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams3 != null) {
            shootWay = stickerMobParams3.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("adjust_method", aLambdaS142S1100000_17.s0);
        StickerMobParams stickerMobParams4 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams4 != null) {
            stickerType = stickerMobParams4.getStickerType();
        } else {
            stickerType = null;
        }
        creativeMobEvent.appendParam("sticker_type", stickerType);
        StickerMobParams stickerMobParams5 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams5 != null) {
            selectFrom = stickerMobParams5.getSelectFrom();
        } else {
            selectFrom = null;
        }
        creativeMobEvent.appendParam("sticker_select_from", selectFrom);
        StickerMobParams stickerMobParams6 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams6 != null) {
            numValueOf = Integer.valueOf(stickerMobParams6.getPanelPosition());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("impr_position", numValueOf);
        StickerMobParams stickerMobParams7 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams7 != null) {
            tabName = stickerMobParams7.getTabName();
        } else {
            tabName = null;
        }
        creativeMobEvent.appendParam("tab_name", tabName);
        StickerMobParams stickerMobParams8 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams8 != null) {
            boolValueOf = Boolean.valueOf(stickerMobParams8.isMattingImage());
        } else {
            boolValueOf = null;
        }
        creativeMobEvent.appendParam("is_matting_image", boolValueOf);
        StickerMobParams stickerMobParams9 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams9 != null) {
            mvSource = stickerMobParams9.getMvSource();
        } else {
            mvSource = null;
        }
        creativeMobEvent.appendParam("mv_source", mvSource);
        StickerMobParams stickerMobParams10 = ((BaseSticker) aLambdaS142S1100000_17.l1).i;
        if (stickerMobParams10 != null) {
            mvType = stickerMobParams10.getMvType();
        }
        creativeMobEvent.appendParam("mv_type", mvType);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS142S1100000_17 aLambdaS142S1100000_17, Object obj) {
        String selectedFrom;
        String strLJIIJJI;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CreationData creationDataLJII = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJII();
        Intrinsics.checkNotNull(creationDataLJII, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext");
        creativeMobEvent.appendParam("creation_id", creationDataLJII.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("music_id", aLambdaS142S1100000_17.s0);
        EditMusicModel editMusicModelLJJIFFI = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJIIIIZZ().LJZL().LJJIFFI();
        Object objValueOf = null;
        if (editMusicModelLJJIFFI != null) {
            selectedFrom = editMusicModelLJJIFFI.getSelectedFrom();
        } else {
            selectedFrom = null;
        }
        creativeMobEvent.appendParam("music_selected_from", selectedFrom);
        creativeMobEvent.appendParam("shoot_way", creationDataLJII.getEditReportModel().getShootWay());
        InterfaceC733940Sjt interfaceC733940SjtLJLJLLL = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJIIIIZZ().LJLJLLL();
        Object objValueOf2 = "";
        if (interfaceC733940SjtLJLJLLL == null || (strLJIIJJI = interfaceC733940SjtLJLJLLL.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        creativeMobEvent.appendParam("prop_id", strLJIIJJI);
        creativeMobEvent.appendParam("is_merge", CreationReviewerExtKt.LLJZIJLIL(((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJII(), ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJII().getEditorData().getAudioData().getMusic()) ? 1 : 0);
        EditMusicModel editMusicModelLJJIFFI2 = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJIIIIZZ().LJZL().LJJIFFI();
        if (editMusicModelLJJIFFI2 != null && editMusicModelLJJIFFI2.getMMusicRecType() > -1) {
            EditMusicModel editMusicModelLJJIFFI3 = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJIIIIZZ().LJZL().LJJIFFI();
            if (editMusicModelLJJIFFI3 != null) {
                objValueOf2 = Integer.valueOf(editMusicModelLJJIFFI3.getMMusicRecType());
            }
            creativeMobEvent.appendParam("music_rec_type", objValueOf2);
        }
        EditMusicModel editMusicModelLJJIFFI4 = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJIIIIZZ().LJZL().LJJIFFI();
        if (editMusicModelLJJIFFI4 != null && editMusicModelLJJIFFI4.getMMusicShowRank() > -1) {
            EditMusicModel editMusicModelLJJIFFI5 = ((InfiniLyricStickerDependenciesDelegate) aLambdaS142S1100000_17.l1).LJIIIIZZ().LJZL().LJJIFFI();
            if (editMusicModelLJJIFFI5 != null) {
                objValueOf = Integer.valueOf(editMusicModelLJJIFFI5.getMMusicShowRank());
            }
            creativeMobEvent.appendParam("music_show_rank", objValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(String str, EditInfoStickerConfigure editInfoStickerConfigure, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = editInfoStickerConfigure;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(String str, FlashMobStickerHashTagLogicComponent flashMobStickerHashTagLogicComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = flashMobStickerHashTagLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(String str, InterfaceC744940T3x interfaceC744940T3x, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC744940T3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(String str, NativeTextContentData nativeTextContentData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = nativeTextContentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(String str, ImageAdjustInfo imageAdjustInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageAdjustInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(NLETrackType nLETrackType, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = nLETrackType;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(BaseShortVideoContext baseShortVideoContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseShortVideoContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS142S1100000_17(EditInfoStickerConfigure editInfoStickerConfigure, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editInfoStickerConfigure;
        this.s0 = str;
    }
}
