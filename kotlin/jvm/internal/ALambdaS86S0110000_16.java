package kotlin.jvm.internal;

import X.AbstractC692230Qyo;
import X.C0GW1;
import X.C0QSO;
import X.C0QUF;
import X.C0QZV;
import X.C0R30;
import X.C1289670jYY;
import X.C2269431DlS;
import X.C2274291DtI;
import X.C405840Fox;
import X.C544701xa;
import X.C675900QWj;
import X.C678320QcN;
import X.C678410QcW;
import X.C678420QcX;
import X.C678430QcY;
import X.C680150QfK;
import X.C682280Qil;
import X.C682360Qit;
import X.C685260QnZ;
import X.C687160Qqd;
import X.C690470Qvy;
import X.C692010QyS;
import X.C692220Qyn;
import X.C692300Qyv;
import X.C693740R2z;
import X.C694510R5y;
import X.C694830R7e;
import X.C698670RLy;
import X.C699860RQn;
import X.C701330RWe;
import X.C701690RXo;
import X.C703670RcA;
import X.C704130Rcu;
import X.C769110TzW;
import X.InterfaceC383470Ety;
import X.InterfaceC676270QXu;
import X.InterfaceC685010QnA;
import X.InterfaceC685240QnX;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC688810QtI;
import X.InterfaceC690280Qvf;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import X.InterfaceC700130RRo;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import Y.AObjectS69S0110000_16;
import android.animation.Animator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelViewModel;
import com.bytedance.creativex.recorder.sticker.panel.StickerPanelState;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.ui_component.UI;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionComponentV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.BasicAlbumSelectControlDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.duet.switchmain.DuetSwitchMainUIComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.shootmode.album.CreationAlbumShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.shootmode.photo.PhotoShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordUIRootComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.sticker.panel.guide.VideoStickerGuide;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.RecordSlideLogicComponent;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressComponent;
import com.ss.android.ugc.aweme.toolbar.optimize.config.AntiShakeConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.EarBackConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.LivePhotoConfig;
import com.ss.android.ugc.aweme.toolbar.optimize.config.WideAngleConfig;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniMusicEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniPublishMusicEntranceComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditMusicController;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene$goQuickPublish$1$1;
import com.ss.android.ugc.gamora.editor.text.draft.TextDraftComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.RecordDockBarSceneV2;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotComponent;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public class ALambdaS86S0110000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(C678410QcW c678410QcW, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c678410QcW;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(C678420QcX c678420QcX, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c678420QcX;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(C678430QcY c678430QcY, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c678430QcY;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(C685260QnZ c685260QnZ, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c685260QnZ;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(C698670RLy c698670RLy, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c698670RLy;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(C769110TzW c769110TzW, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c769110TzW;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(AvAlbumModel avAlbumModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = avAlbumModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(MyMediaModel myMediaModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = myMediaModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(AsyncPreviewVideoScene asyncPreviewVideoScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = asyncPreviewVideoScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(AwemeLivePhotoComponent awemeLivePhotoComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeLivePhotoComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(AVMusic aVMusic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = aVMusic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(DuetSwitchMainUIComponent duetSwitchMainUIComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = duetSwitchMainUIComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(VideoPublishEditModel videoPublishEditModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(CreationAlbumShootModeComponent creationAlbumShootModeComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationAlbumShootModeComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(PhotoShootModeComponent photoShootModeComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoShootModeComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(VideoRecordScene videoRecordScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoRecordScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(VideoStickerGuide videoStickerGuide, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoStickerGuide;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(SlideSlipBottomStickerComponent slideSlipBottomStickerComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = slideSlipBottomStickerComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(RecordSlideLogicComponent recordSlideLogicComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordSlideLogicComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(QuickShootControlProgressComponent quickShootControlProgressComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = quickShootControlProgressComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(AntiShakeConfig antiShakeConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = antiShakeConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(EarBackConfig earBackConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = earBackConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(LivePhotoConfig livePhotoConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = livePhotoConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(WideAngleConfig wideAngleConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = wideAngleConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(InfiniMusicEntranceComponent infiniMusicEntranceComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniMusicEntranceComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(InfiniPublishMusicEntranceComponent infiniPublishMusicEntranceComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniPublishMusicEntranceComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(EditTextRootScene editTextRootScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = editTextRootScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(TextDraftComponent textDraftComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = textDraftComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyBaseRecordChooseMusicComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(RecordDockBarSceneV2 recordDockBarSceneV2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordDockBarSceneV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(RecordDockBarSlotComponent recordDockBarSlotComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordDockBarSlotComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(AllInOneRecordControlProgressComponent allInOneRecordControlProgressComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = allInOneRecordControlProgressComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, View view, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, RecordStickerPanelViewModel recordStickerPanelViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = recordStickerPanelViewModel;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        ((TextDraftComponent) aLambdaS86S0110000_16.l0).x0((String) obj, aLambdaS86S0110000_16.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DuetSwitchMainUIComponent) aLambdaS86S0110000_16.l0).z0(aLambdaS86S0110000_16.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        C687160Qqd findTabByTagAndExecute = (C687160Qqd) obj;
        Intrinsics.checkNotNullParameter(findTabByTagAndExecute, "$this$findTabByTagAndExecute");
        if (aLambdaS86S0110000_16.z1) {
            findTabByTagAndExecute.P1((View) aLambdaS86S0110000_16.l0);
        } else {
            findTabByTagAndExecute.E1((View) aLambdaS86S0110000_16.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        boolean z;
        InterfaceC685800QoR it = (InterfaceC685800QoR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!aLambdaS86S0110000_16.z1 && !((CreationAlbumShootModeComponent) aLambdaS86S0110000_16.l0).j) {
            z = true;
        } else {
            z = false;
        }
        it.LJJJLIIL(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        InterfaceC685800QoR it = (InterfaceC685800QoR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CreationAlbumShootModeComponent creationAlbumShootModeComponent = (CreationAlbumShootModeComponent) aLambdaS86S0110000_16.l0;
        boolean z = aLambdaS86S0110000_16.z1;
        creationAlbumShootModeComponent.j = z;
        it.LJJJLIIL(!z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        ((SlideSlipBottomStickerComponent) aLambdaS86S0110000_16.l0).P0().changeFavoriteIcon(!aLambdaS86S0110000_16.z1, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        ((RecordSlideLogicComponent) aLambdaS86S0110000_16.l0).n.LJI(new C405840Fox(!aLambdaS86S0110000_16.z1, true));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new EditTextRootScene$goQuickPublish$1$1((EditTextRootScene) aLambdaS86S0110000_16.l0, (String) obj, aLambdaS86S0110000_16.z1, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        UI c693740R2z;
        StickerPanelState setStateImmediate = (StickerPanelState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        if (aLambdaS86S0110000_16.z1) {
            ((RecordStickerPanelViewModel) aLambdaS86S0110000_16.l0).getClass();
            c693740R2z = new C0R30();
            ((RecordStickerPanelViewModel) aLambdaS86S0110000_16.l0).d.setValue(Boolean.TRUE);
        } else {
            c693740R2z = new C693740R2z();
            ((RecordStickerPanelViewModel) aLambdaS86S0110000_16.l0).d.setValue(Boolean.FALSE);
        }
        return setStateImmediate.copy(c693740R2z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        C0QUF setState = (C0QUF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0QUF.LIZ(setState, null, null, null, null, null, null, null, TuplesKt.to((MyMediaModel) aLambdaS86S0110000_16.l0, Boolean.valueOf(aLambdaS86S0110000_16.z1)), null, false, null, null, null, null, null, null, null, null, null, null, null, null, 4194175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = StickPointMobEventHelper.LIZ();
        eventMapBuilderLIZ.appendParam("content_type", StickPointMobEventHelper.LIZIZ(aLambdaS86S0110000_16.z1));
        eventMapBuilderLIZ.appendParam("content_source", "upload");
        eventMapBuilderLIZ.appendParam("content_duration_ms", ((Ref.LongRef) aLambdaS86S0110000_16.l0).element);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        C687160Qqd findTabByTagAndExecute = (C687160Qqd) obj;
        Intrinsics.checkNotNullParameter(findTabByTagAndExecute, "$this$findTabByTagAndExecute");
        if (aLambdaS86S0110000_16.z1) {
            View view = (View) aLambdaS86S0110000_16.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(findTabByTagAndExecute.e, view);
            findTabByTagAndExecute.e.addView(view);
            findTabByTagAndExecute.e.setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(findTabByTagAndExecute.e, (View) aLambdaS86S0110000_16.l0);
            findTabByTagAndExecute.e.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        C687160Qqd findTabByTagAndExecute = (C687160Qqd) obj;
        Intrinsics.checkNotNullParameter(findTabByTagAndExecute, "$this$findTabByTagAndExecute");
        if (aLambdaS86S0110000_16.z1) {
            findTabByTagAndExecute.d.addView((View) aLambdaS86S0110000_16.l0);
            findTabByTagAndExecute.d.setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(findTabByTagAndExecute.d, (View) aLambdaS86S0110000_16.l0);
            findTabByTagAndExecute.d.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS86S0110000_16.z1) {
            str = "confirm";
        } else {
            str = "deny";
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "permission_result");
        creativeMobEvent.appendParam("status", str);
        creativeMobEvent.appendParam("creation_id", ((RecordPermissionComponent) aLambdaS86S0110000_16.l0).getShortVideoContext().F);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        IPerfStepMonitor.IBuilder.DefaultImpls.step$default(path, "apply_music_end", null, 2, null);
        String mid = ((AVMusic) aLambdaS86S0110000_16.l0).mid;
        Intrinsics.checkNotNullExpressionValue(mid, "mid");
        path.param("music_id", mid);
        path.param("is_preload", aLambdaS86S0110000_16.z1);
        path.pathEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = ((AvAlbumModel) aLambdaS86S0110000_16.l0).i;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        String str4 = ((AvAlbumModel) aLambdaS86S0110000_16.l0).c;
        if (str4 != null) {
            str3 = str4;
        }
        creativeMobEvent.appendParam("shoot_way", str3);
        if (aLambdaS86S0110000_16.z1) {
            str = "click";
        } else {
            str = "slide";
        }
        creativeMobEvent.appendParam("enter_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("hd_image_height", ((C698670RLy) aLambdaS86S0110000_16.l0).LIZIZ);
        creativeMobEvent.appendParam("hd_image_wdith", ((C698670RLy) aLambdaS86S0110000_16.l0).LIZ);
        creativeMobEvent.appendParam("is_after_firstFrame", Boolean.TRUE);
        creativeMobEvent.appendParam("is_edit_enable", Boolean.valueOf(aLambdaS86S0110000_16.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C769110TzW c769110TzW = (C769110TzW) aLambdaS86S0110000_16.l0;
        if (c769110TzW == null || (str = c769110TzW.LIZ) == null) {
            str = "";
        }
        return C0QZV.LIZ(setState, null, new UIEvent(new C0QSO(str, aLambdaS86S0110000_16.z1)), new UIEvent(Unit.INSTANCE), null, null, null, false, 0, 0, null, 2035);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        C0QZV setState = (C0QZV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C769110TzW c769110TzW = (C769110TzW) aLambdaS86S0110000_16.l0;
        if (c769110TzW == null || (str = c769110TzW.LIZ) == null) {
            str = "";
        }
        return C0QZV.LIZ(setState, null, new UIEvent(new C0QSO(str, aLambdaS86S0110000_16.z1)), null, null, null, null, false, 0, 0, null, 2043);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        TextView setRightTextAttrs = (TextView) obj;
        Intrinsics.checkNotNullParameter(setRightTextAttrs, "$this$setRightTextAttrs");
        if (aLambdaS86S0110000_16.z1) {
            ViewGroup.LayoutParams layoutParams = setRightTextAttrs.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = UnitUtils.dp2px(20);
            layoutParams2.rightToRight = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = UnitUtils.dp2px(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(setRightTextAttrs, layoutParams2);
        }
        setRightTextAttrs.setTypeface(Typeface.defaultFromStyle(0));
        setRightTextAttrs.setTextColor(((C678320QcN) aLambdaS86S0110000_16.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        selectControl.mediaSource(AFLambdaS396S0000000_38.get$arr$(522));
        if (aLambdaS86S0110000_16.z1) {
            selectControl.setMinCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getFirst());
            selectControl.setMinPhotoCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getFirst());
            selectControl.setMaxCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getSecond());
            selectControl.setMaxPhotoCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getSecond());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        if (aLambdaS86S0110000_16.z1) {
            selectControl.setMinCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getFirst());
            selectControl.setMaxCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getSecond());
            selectControl.setMinPhotoCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getFirst());
            selectControl.setMaxPhotoCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getSecond());
        } else {
            selectControl.setMinCount(1);
            selectControl.setMaxCount(1);
            selectControl.setMinPhotoCount(1);
            selectControl.setMaxPhotoCount(1);
        }
        selectControl.mediaSource(AFLambdaS396S0000000_38.get$arr$(525));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        BasicAlbumSelectControlDSL selectControl = (BasicAlbumSelectControlDSL) obj;
        Intrinsics.checkNotNullParameter(selectControl, "$this$selectControl");
        if (aLambdaS86S0110000_16.z1) {
            selectControl.setMinCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getFirst());
            selectControl.setMaxCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getSecond());
            selectControl.setMinPhotoCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getFirst());
            selectControl.setMaxPhotoCount((Integer) ((Pair) aLambdaS86S0110000_16.l0).getSecond());
        } else {
            selectControl.setMinCount(1);
            selectControl.setMaxCount(1);
            selectControl.setMinPhotoCount(1);
            selectControl.setMaxPhotoCount(1);
        }
        selectControl.mediaSource(AFLambdaS396S0000000_38.get$arr$(533));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS86S0110000_16.l0));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS86S0110000_16.l0));
        if (aLambdaS86S0110000_16.z1) {
            str = "spread";
        } else {
            str = "fold";
        }
        creativeMobEvent.appendParam("action_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS86S0110000_16.l0));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS86S0110000_16.l0));
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getEditContextModel().getCreationId());
        if (aLambdaS86S0110000_16.z1) {
            str = "spread";
        } else {
            str = "fold";
        }
        creativeMobEvent.appendParam("action_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        String shootWay;
        String str2;
        EditReportModel editReportModel;
        String enterFrom;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C678430QcY) aLambdaS86S0110000_16.l0).d;
        String str3 = "";
        if (shortVideoContext == null || (str = shortVideoContext.F) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        ShortVideoContext shortVideoContext2 = ((C678430QcY) aLambdaS86S0110000_16.l0).d;
        if (shortVideoContext2 == null || (editReportModel2 = shortVideoContext2.getEditReportModel()) == null || (shootWay = editReportModel2.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        ShortVideoContext shortVideoContext3 = ((C678430QcY) aLambdaS86S0110000_16.l0).d;
        if (shortVideoContext3 != null && (editReportModel = shortVideoContext3.getEditReportModel()) != null && (enterFrom = editReportModel.getEnterFrom()) != null) {
            str3 = enterFrom;
        }
        creativeMobEvent.appendParam("enter_from", str3);
        if (aLambdaS86S0110000_16.z1) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        creativeMobEvent.appendParam("is_success", str2);
        creativeMobEvent.appendParam("start_page", "record_pic_exit");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        String shootWay;
        String str2;
        EditReportModel editReportModel;
        String enterFrom;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((C678410QcW) aLambdaS86S0110000_16.l0).d;
        String str3 = "";
        if (shortVideoContext == null || (str = shortVideoContext.F) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        ShortVideoContext shortVideoContext2 = ((C678410QcW) aLambdaS86S0110000_16.l0).d;
        if (shortVideoContext2 == null || (editReportModel2 = shortVideoContext2.getEditReportModel()) == null || (shootWay = editReportModel2.getShootWay()) == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        ShortVideoContext shortVideoContext3 = ((C678410QcW) aLambdaS86S0110000_16.l0).d;
        if (shortVideoContext3 != null && (editReportModel = shortVideoContext3.getEditReportModel()) != null && (enterFrom = editReportModel.getEnterFrom()) != null) {
            str3 = enterFrom;
        }
        creativeMobEvent.appendParam("enter_from", str3);
        if (aLambdaS86S0110000_16.z1) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        creativeMobEvent.appendParam("is_success", str2);
        creativeMobEvent.appendParam("start_page", "record_pic_exit");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        ShortVideoContext shortVideoContext;
        String shootWay;
        String contentSource;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InterfaceC676270QXu interfaceC676270QXu = ((AsyncPreviewVideoScene) aLambdaS86S0110000_16.l0).e;
        if (interfaceC676270QXu != null && (shortVideoContext = interfaceC676270QXu.getShortVideoContext()) != null) {
            creativeMobEvent.appendParam("creation_id", shortVideoContext.F);
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            String contentType = null;
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            creativeMobEvent.appendParam("shoot_way", shootWay);
            EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
            if (editReportModel2 != null) {
                contentSource = editReportModel2.getContentSource();
            } else {
                contentSource = null;
            }
            creativeMobEvent.appendParam("content_source", contentSource);
            EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
            if (editReportModel3 != null) {
                contentType = editReportModel3.getContentType();
            }
            creativeMobEvent.appendParam("content_type", contentType);
        }
        creativeMobEvent.appendParam("enter_from", "album_content_detail");
        if (aLambdaS86S0110000_16.z1) {
            str = "play";
        } else {
            str = "stop";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        InterfaceC700130RRo interfaceC700130RRoB;
        Effect currentEffect;
        InterfaceC685810QoS interfaceC685810QoSZ0;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        InterfaceC685810QoS interfaceC685810QoSZ02;
        InterfaceC688810QtI interfaceC688810QtIIH02;
        C690470Qvy c690470QvyU1;
        C692300Qyv<AVMusic> c692300Qyv;
        InterfaceC685240QnX speedApiComponent = (InterfaceC685240QnX) obj;
        Intrinsics.checkNotNullParameter(speedApiComponent, "speedApiComponent");
        boolean z = false;
        if (C701330RWe.LJJLI(((PhotoShootModeComponent) aLambdaS86S0110000_16.l0).getShortVideoContext())) {
            if (!aLambdaS86S0110000_16.z1) {
                speedApiComponent.tc1(0, false);
            }
        } else {
            PhotoShootModeComponent photoShootModeComponent = (PhotoShootModeComponent) aLambdaS86S0110000_16.l0;
            InterfaceC688630Qt0 interfaceC688630Qt0E0 = photoShootModeComponent.E0();
            if (interfaceC688630Qt0E0 != null && (interfaceC700130RRoB = interfaceC688630Qt0E0.B()) != null && (currentEffect = interfaceC700130RRoB.getCurrentEffect()) != null) {
                if (C699860RQn.LJIL(currentEffect) || ((interfaceC685810QoSZ02 = photoShootModeComponent.z0()) != null && (interfaceC688810QtIIH02 = interfaceC685810QoSZ02.IH0()) != null && (c690470QvyU1 = interfaceC688810QtIIH02.u1()) != null && (c692300Qyv = c690470QvyU1.LJI) != null && c692300Qyv.getValue() != null)) {
                    z = true;
                }
                if ((C699860RQn.LJIJJ(currentEffect) || z) && (interfaceC685810QoSZ0 = photoShootModeComponent.z0()) != null && (interfaceC688810QtIIH0 = interfaceC685810QoSZ0.IH0()) != null) {
                    interfaceC688810QtIIH0.T5(true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((VideoStickerGuide) aLambdaS86S0110000_16.l0).c.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoStickerGuide) aLambdaS86S0110000_16.l0).c.F);
        creativeMobEvent.appendParam("prop_id", ((VideoStickerGuide) aLambdaS86S0110000_16.l0).a.getEffectId());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (aLambdaS86S0110000_16.z1) {
            str = "succeed";
        } else {
            str = "failed";
        }
        creativeMobEvent.appendParam("load_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String shootEnterFrom;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = ((AvAlbumModel) aLambdaS86S0110000_16.l0).c;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("shoot_way", str);
        ShortVideoContext shortVideoContext = ((AvAlbumModel) aLambdaS86S0110000_16.l0).b;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        creativeMobEvent.appendParam("enter_from", ((AvAlbumModel) aLambdaS86S0110000_16.l0).d);
        creativeMobEvent.appendParam("content_type", ((AvAlbumModel) aLambdaS86S0110000_16.l0).h);
        creativeMobEvent.appendParam("creation_id", ((AvAlbumModel) aLambdaS86S0110000_16.l0).i);
        creativeMobEvent.appendParam("content_source", ((AvAlbumModel) aLambdaS86S0110000_16.l0).g);
        creativeMobEvent.appendParam("is_enter_preview", aLambdaS86S0110000_16.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        int i;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        C694830R7e it = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QuickShootControlProgressComponent quickShootControlProgressComponent = (QuickShootControlProgressComponent) aLambdaS86S0110000_16.l0;
        Boolean boolLIZ = it.LIZLLL.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && (((creation = ((QuickShootControlProgressComponent) aLambdaS86S0110000_16.l0).getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || !Intrinsics.areEqual(basic.getClickPhotoLongVideo(), bool)) && !aLambdaS86S0110000_16.z1)) {
            i = 1001;
        } else {
            i = 1000;
        }
        quickShootControlProgressComponent.R7(i, aLambdaS86S0110000_16.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().F);
        creativeMobEvent.appendParam("shoot_way", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("action_type", "click");
        if (aLambdaS86S0110000_16.z1) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().F);
        creativeMobEvent.appendParam("shoot_way", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (aLambdaS86S0110000_16.z1) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("to_status", str);
        creativeMobEvent.appendParam("draft_id", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().getEditReportModel().getDraftId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().F);
        creativeMobEvent.appendParam("shoot_way", ((C685260QnZ) aLambdaS86S0110000_16.l0).LIZJ().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (aLambdaS86S0110000_16.z1) {
            str = "off";
        } else {
            str = "on";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        AntiShakeConfig antiShakeConfig = (AntiShakeConfig) aLambdaS86S0110000_16.l0;
        C680150QfK c680150QfK = antiShakeConfig.p;
        KProperty<?>[] kPropertyArr = AntiShakeConfig.u;
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) c680150QfK.getValue(antiShakeConfig, kPropertyArr[1])).F);
        AntiShakeConfig antiShakeConfig2 = (AntiShakeConfig) aLambdaS86S0110000_16.l0;
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) antiShakeConfig2.p.getValue(antiShakeConfig2, kPropertyArr[1])).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (aLambdaS86S0110000_16.z1) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("to_status", str);
        AntiShakeConfig antiShakeConfig3 = (AntiShakeConfig) aLambdaS86S0110000_16.l0;
        creativeMobEvent.appendParam("draft_id", ((ShortVideoContext) antiShakeConfig3.p.getValue(antiShakeConfig3, kPropertyArr[1])).getEditReportModel().getDraftId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EarBackConfig) aLambdaS86S0110000_16.l0).LJJJJ().F);
        creativeMobEvent.appendParam("shoot_way", ((EarBackConfig) aLambdaS86S0110000_16.l0).LJJJJ().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (!aLambdaS86S0110000_16.z1) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("to_status", str);
        if (((EarBackConfig) aLambdaS86S0110000_16.l0).LJJJJ().LJJIIJ()) {
            str2 = "chorus";
        } else {
            str2 = "pop_music";
        }
        creativeMobEvent.appendParam("content_type", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((LivePhotoConfig) aLambdaS86S0110000_16.l0).LJJJJIZL().getEditReportModel().getShootWay());
        if (aLambdaS86S0110000_16.z1) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("to_status", str);
        creativeMobEvent.appendParam("tab_name", UGCMonitor.TYPE_PHOTO);
        String str2 = ((LivePhotoConfig) aLambdaS86S0110000_16.l0).LJJJJIZL().I;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            String str3 = ((LivePhotoConfig) aLambdaS86S0110000_16.l0).LJJJJIZL().I;
            if (str3 == null) {
                str3 = "";
            }
            creativeMobEvent.appendParam("entrance", str3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        WideAngleConfig wideAngleConfig = (WideAngleConfig) aLambdaS86S0110000_16.l0;
        C680150QfK c680150QfK = wideAngleConfig.p;
        KProperty<?>[] kPropertyArr = WideAngleConfig.u;
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) c680150QfK.getValue(wideAngleConfig, kPropertyArr[1])).F);
        WideAngleConfig wideAngleConfig2 = (WideAngleConfig) aLambdaS86S0110000_16.l0;
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) wideAngleConfig2.p.getValue(wideAngleConfig2, kPropertyArr[1])).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        if (aLambdaS86S0110000_16.z1) {
            str = "off";
        } else {
            str = "on";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String strRelease;
        String str;
        AVChooseMusicResult resultBean = (AVChooseMusicResult) obj;
        Intrinsics.checkNotNullParameter(resultBean, "resultBean");
        if (TextUtils.isEmpty(resultBean.getMusicOrigin())) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("edit_page_");
            sb.append(resultBean.getMusicOrigin());
            strRelease = StringBuilderCache.release(sb);
        }
        resultBean.setMusicOrigin(strRelease);
        resultBean.setAddLyricSticker(aLambdaS86S0110000_16.z1);
        ((EditMusicController) aLambdaS86S0110000_16.l0).a6(resultBean);
        ((EditMusicController) aLambdaS86S0110000_16.l0).LJFF().getEditReportModel().setSearchParams(resultBean.getSearchParams());
        if (resultBean.isFromCutMusic()) {
            ((EditMusicController) aLambdaS86S0110000_16.l0).LJFF().getEditMusicModel().setEditMusicFrom("edit_find_music");
        }
        C701690RXo c701690RXoLJ = C701690RXo.LJ();
        AVMusic music = resultBean.getMusic();
        if (music != null) {
            str = music.mid;
        } else {
            str = null;
        }
        c701690RXoLJ.LJIIIIZZ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) it;
        C692300Qyv c692300QyvHe0 = interfaceC692890Qzs.he0();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c692300QyvHe0.observe(storyBaseRecordChooseMusicComponent, new AObjectS286S0100000_16(storyBaseRecordChooseMusicComponent, 646));
        C694510R5y c694510R5yTJ = interfaceC692890Qzs.tJ();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent2 = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c694510R5yTJ.observe(storyBaseRecordChooseMusicComponent2, new AObjectS286S0100000_16(storyBaseRecordChooseMusicComponent2, 647));
        C692300Qyv c692300QyvDS0 = interfaceC692890Qzs.DS0();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent3 = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c692300QyvDS0.LIZJ(storyBaseRecordChooseMusicComponent3, new AObjectS350S0200000_16(interfaceC692890Qzs, storyBaseRecordChooseMusicComponent3, 69));
        C694510R5y c694510R5yFf1 = interfaceC692890Qzs.ff1();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent4 = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c694510R5yFf1.observe(storyBaseRecordChooseMusicComponent4, new AObjectS286S0100000_16(storyBaseRecordChooseMusicComponent4, 648));
        C692300Qyv c692300QyvNA = interfaceC692890Qzs.nA();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent5 = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c692300QyvNA.observe(storyBaseRecordChooseMusicComponent5, new AObjectS69S0110000_16(storyBaseRecordChooseMusicComponent5, aLambdaS86S0110000_16.z1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        InterfaceC688630Qt0 stickerRootApi = (InterfaceC688630Qt0) obj;
        Intrinsics.checkNotNullParameter(stickerRootApi, "stickerRootApi");
        C694510R5y c694510R5yUh = stickerRootApi.uh();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c694510R5yUh.observe(storyBaseRecordChooseMusicComponent, new AObjectS69S0110000_16(storyBaseRecordChooseMusicComponent, aLambdaS86S0110000_16.z1, 1));
        C694510R5y c694510R5yU7 = stickerRootApi.U7();
        StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent2 = (StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0;
        c694510R5yU7.observe(storyBaseRecordChooseMusicComponent2, new AObjectS286S0100000_16(storyBaseRecordChooseMusicComponent2, 659));
        C692300Qyv<Boolean> c692300QyvEa = ((StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0).ea();
        if (c692300QyvEa != null) {
            c692300QyvEa.observe((StoryBaseRecordChooseMusicComponent) aLambdaS86S0110000_16.l0, new AObjectS286S0100000_16(stickerRootApi, 660));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        Effect effect;
        String effectId;
        Intent intent;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Activity activity = ((RecordDockBarSceneV2) aLambdaS86S0110000_16.l0).getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            effect = (Effect) intent.getParcelableExtra("recommend_sticker_according_to_music");
        } else {
            effect = null;
        }
        creativeMobEvent.appendParam("is_publish_image_tips_show", aLambdaS86S0110000_16.z1 ? 1 : 0);
        creativeMobEvent.appendParam("experiment", 1);
        C682280Qil c682280Qil = (C682280Qil) ((RecordDockBarSceneV2) aLambdaS86S0110000_16.l0).E.getValue();
        String strLIZ = C682360Qit.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentDate(...)");
        creativeMobEvent.appendParam("times", c682280Qil.LIZ(strLIZ, ((RecordDockBarSceneV2) aLambdaS86S0110000_16.l0).getShortVideoContext().d) ? 1 : 0);
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        creativeMobEvent.appendParam("music_id", ((RecordDockBarSceneV2) aLambdaS86S0110000_16.l0).getShortVideoContext().d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        Effect effect;
        String str;
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Intent intent = C2274291DtI.LJ((RecordDockBarSlotComponent) aLambdaS86S0110000_16.l0).getIntent();
        String str2 = null;
        if (intent != null) {
            effect = (Effect) intent.getParcelableExtra("recommend_sticker_according_to_music");
        } else {
            effect = null;
        }
        creativeMobEvent.appendParam("is_publish_image_tips_show", aLambdaS86S0110000_16.z1 ? 1 : 0);
        creativeMobEvent.appendParam("experiment", 1);
        C682280Qil c682280Qil = (C682280Qil) ((RecordDockBarSlotComponent) aLambdaS86S0110000_16.l0).n.getValue();
        String strLIZ = C682360Qit.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getCurrentDate(...)");
        ShortVideoContext shortVideoContext = ((RecordDockBarSlotComponent) aLambdaS86S0110000_16.l0).getShortVideoContext();
        if (shortVideoContext != null) {
            str = shortVideoContext.d;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("times", c682280Qil.LIZ(strLIZ, str) ? 1 : 0);
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        ShortVideoContext shortVideoContext2 = ((RecordDockBarSlotComponent) aLambdaS86S0110000_16.l0).getShortVideoContext();
        if (shortVideoContext2 != null) {
            str2 = shortVideoContext2.d;
        }
        creativeMobEvent.appendParam("music_id", str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        int i;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        C694830R7e it = (C694830R7e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AllInOneRecordControlProgressComponent allInOneRecordControlProgressComponent = (AllInOneRecordControlProgressComponent) aLambdaS86S0110000_16.l0;
        Boolean boolLIZ = it.LIZLLL.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && (((creation = ((AllInOneRecordControlProgressComponent) aLambdaS86S0110000_16.l0).getShortVideoContext().U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (basic = pageCamera.getBasic()) == null || !Intrinsics.areEqual(basic.getClickPhotoLongVideo(), bool)) && !aLambdaS86S0110000_16.z1)) {
            i = 1001;
        } else {
            i = 1000;
        }
        allInOneRecordControlProgressComponent.R7(i, aLambdaS86S0110000_16.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        String activityMobJson;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS86S0110000_16.z1) {
            str = "confirm";
        } else {
            str = "deny";
        }
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "permission_result");
        creativeMobEvent.appendParam("status", str);
        creativeMobEvent.appendParam("creation_id", ((ECRecordPermissionComponentV2) aLambdaS86S0110000_16.l0).getShortVideoContext().F);
        EditReportModel editReportModel = ((ECRecordPermissionComponentV2) aLambdaS86S0110000_16.l0).getShortVideoContext().getEditReportModel();
        if (editReportModel != null) {
            activityMobJson = editReportModel.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        C544701xa.LIZ(activityMobJson, creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = ((C678420QcX) aLambdaS86S0110000_16.l0).d.F;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        String shootWay = ((C678420QcX) aLambdaS86S0110000_16.l0).d.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        String enterFrom = ((C678420QcX) aLambdaS86S0110000_16.l0).d.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str3 = enterFrom;
        }
        creativeMobEvent.appendParam("enter_from", str3);
        if (aLambdaS86S0110000_16.z1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_success", str);
        creativeMobEvent.appendParam("start_page", "record_pic_exit");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", ScanMobHelper.LIZIZ());
        pairArr[1] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ScanMobHelper.LIZJ));
        if (aLambdaS86S0110000_16.z1) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("algorithm_type", str);
        pairArr[3] = TuplesKt.to("tab_name", ScanMobHelper.LIZLLL());
        pairArr[4] = TuplesKt.to("tab_duration", String.valueOf(System.currentTimeMillis() - ScanMobHelper.LJIIIIZZ));
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C675900QWj c675900QWj = (C675900QWj) aLambdaS86S0110000_16.l0;
        Long l = ScanMobHelper.LJII;
        if (l != null) {
            mapMutableMapOf.put("scan_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        if (c675900QWj != null) {
            mapMutableMapOf.put("vesdk_algorithm_qrcode_duration", String.valueOf((int) c675900QWj.LIZ));
            mapMutableMapOf.put("vesdk_algorithm_not_qrcode_duration", String.valueOf((int) c675900QWj.LIZIZ));
            mapMutableMapOf.put("vesdk_algorithm_init_duration", String.valueOf(c675900QWj.LIZJ));
            mapMutableMapOf.put("vesdk_scan_duration", String.valueOf(c675900QWj.LIZLLL));
            mapMutableMapOf.put("vesdk_algorithm_handle_frame", String.valueOf(c675900QWj.LJ));
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIJ(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        if (aLambdaS86S0110000_16.z1) {
            str = "success";
        } else {
            str = "fail";
        }
        creativeMobEvent.appendParam("if_upload_frame", str);
        creativeMobEvent.appendParam("music_id", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditorData().getAudioData().getMusicId());
        EditReportModel editReportModel = ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        MobUtilsKt.LJJIJL(creativeMobEvent, editReportModel, CreationReviewerExtKt.LJJIL(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        creativeMobEvent.appendParamIfNotNull("from_clip_id", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditReportModel().getCoreTrackParams().get("from_clip_id"));
        creativeMobEvent.appendParamIfNotNull("from_material_id", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditReportModel().getCoreTrackParams().get("from_material_id"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIJ(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        if (aLambdaS86S0110000_16.z1) {
            str = "success";
        } else {
            str = "fail";
        }
        creativeMobEvent.appendParam("if_upload_frame", str);
        creativeMobEvent.appendParam("music_id", ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditorData().getAudioData().getMusicId());
        EditReportModel editReportModel = ((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData().getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        MobUtilsKt.LJJIJL(creativeMobEvent, editReportModel, CreationReviewerExtKt.LJJIL(((InfiniMusicEntranceComponent) aLambdaS86S0110000_16.l0).getCreationData()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d));
        creativeMobEvent.appendParam("shoot_way", ((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d));
        if (aLambdaS86S0110000_16.z1) {
            str = "success";
        } else {
            str = "fail";
        }
        creativeMobEvent.appendParam("if_upload_frame", str);
        creativeMobEvent.appendParam("music_id", ((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d.getEditorData().getAudioData().getMusicId());
        creativeMobEvent.appendParam("is_note", CreationReviewerExtKt.LLLLZLLIL(((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d) ? 1 : 0);
        EditReportModel editReportModel = ((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        MobUtilsKt.LJJIJL(creativeMobEvent, editReportModel, CreationReviewerExtKt.LJJIL(((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d));
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        creativeMobEvent.appendParamIfNotNull("from_clip_id", ((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d.getEditReportModel().getCoreTrackParams().get("from_clip_id"));
        creativeMobEvent.appendParamIfNotNull("from_material_id", ((InfiniPublishMusicEntranceComponent) aLambdaS86S0110000_16.l0).d.getEditReportModel().getCoreTrackParams().get("from_material_id"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        ((Number) obj).intValue();
        ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).W0(true);
        ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).h1(true);
        AwemeLivePhotoComponent awemeLivePhotoComponent = (AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0;
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) awemeLivePhotoComponent.findReadyComponent(awemeLivePhotoComponent, InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs != null) {
            interfaceC692890Qzs.iO();
        }
        ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).getCameraApiComponent().gR(new C704130Rcu(true, false, false));
        AwemeLivePhotoComponent awemeLivePhotoComponent2 = (AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0;
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) awemeLivePhotoComponent2.findReadyComponent(awemeLivePhotoComponent2, InterfaceC690730QwO.class);
        if (interfaceC690730QwO != null) {
            AwemeLivePhotoComponent awemeLivePhotoComponent3 = (AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0;
            InterfaceC685010QnA interfaceC685010QnACl0 = interfaceC690730QwO.Cl0();
            if (interfaceC685010QnACl0 != null) {
                interfaceC685010QnACl0.Da(true);
            }
            if (RecordLivePhotoShootButtonStyleB.LIZ() && awemeLivePhotoComponent3.getShortVideoContext().LJIIJJI().isOpen()) {
                interfaceC690730QwO.R7(5, true);
            } else if (C701330RWe.LJJLI(awemeLivePhotoComponent3.getShortVideoContext())) {
                interfaceC690730QwO.R7(1000, true);
            } else {
                interfaceC690730QwO.Pi(4);
                interfaceC690730QwO.R7(1, true);
            }
            interfaceC690730QwO.Tv0(true);
            interfaceC690730QwO.gk(true);
        }
        if (!aLambdaS86S0110000_16.z1) {
            C692010QyS c692010QyS = ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).e;
            T value = c692010QyS.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            final LivePhotoState livePhotoState = (LivePhotoState) value;
            c692010QyS.LIZ(new AbstractC692230Qyo(livePhotoState) { // from class: X.0Qyf
                @Override // X.AbstractC692230Qyo
                public final LivePhotoState LIZ() {
                    int i = C692000QyR.LIZ[this.LIZ.ordinal()];
                    if (i != 1 && i != 2 && i != 3 && i != 4) {
                        return this.LIZ;
                    }
                    return LivePhotoState.NORMAL_SHOOT;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(livePhotoState);
                    Intrinsics.checkNotNullParameter(livePhotoState, "originState");
                }
            });
            ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).i51(true, false, false, true);
        } else {
            C692010QyS c692010QyS2 = ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).e;
            T value2 = c692010QyS2.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            c692010QyS2.LIZ(new C692220Qyn((LivePhotoState) value2));
            ((AwemeLivePhotoComponent) aLambdaS86S0110000_16.l0).P = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        int size;
        List<ImageEditBean> imageAlbumItems;
        List<ImageEditBean> imageAlbumItems2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("ai_upload_entrance", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).aiUploadEntrance);
        creativeMobEvent.appendParam("mv_id", MobUtilsKt.LJJJJZI((VideoPublishEditModel) aLambdaS86S0110000_16.l0));
        String str = ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getSmartVideoExtra().get("mv_request_id");
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("mv_request_id", str);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS86S0110000_16.l0));
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getEditReportModel().getShootWay());
        ImageAlbumData imageAlbumData = ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getImageAlbumData();
        int size2 = 0;
        if (imageAlbumData != null && (imageAlbumItems2 = imageAlbumData.getImageAlbumItems()) != null) {
            size = imageAlbumItems2.size();
        } else {
            size = 0;
        }
        creativeMobEvent.appendParam("pic_cnt", size);
        ImageAlbumData imageAlbumData2 = ((VideoPublishEditModel) aLambdaS86S0110000_16.l0).getImageAlbumData();
        if (imageAlbumData2 != null && (imageAlbumItems = imageAlbumData2.getImageAlbumItems()) != null) {
            size2 = imageAlbumItems.size();
        }
        creativeMobEvent.appendParam("picture_cnt", size2);
        MobUtilsKt.LJJJI((VideoPublishEditModel) aLambdaS86S0110000_16.l0, creativeMobEvent);
        creativeMobEvent.appendParam("exit_method", aLambdaS86S0110000_16.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS86S0110000_16 aLambdaS86S0110000_16, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIIZZ()) {
            VideoRecordScene videoRecordScene = (VideoRecordScene) aLambdaS86S0110000_16.l0;
            AttachOption attachOption = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register component ");
            sb.append(ActivityCallbackRegisterLogicComponent.class.getName());
            sb.append(" api ");
            sb.append(InterfaceC688480Qsl.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC688480Qsl.class, ActivityCallbackRegisterLogicComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, videoRecordScene, 216));
            VideoRecordScene videoRecordScene2 = (VideoRecordScene) aLambdaS86S0110000_16.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register component ");
            sb2.append(RecordLogicCallbackComponent.class.getName());
            sb2.append(" api ");
            sb2.append(InterfaceC688550Qss.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            attach.LIZ.LIZ(null, attachOption, null, InterfaceC688550Qss.class, RecordLogicCallbackComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, videoRecordScene2, 217));
        }
        VideoRecordScene videoRecordScene3 = (VideoRecordScene) aLambdaS86S0110000_16.l0;
        boolean z = aLambdaS86S0110000_16.z1;
        AttachOption attachOption2 = AttachOption.IMMEDIATE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("register component ");
        sb3.append(C703670RcA.class.getName());
        sb3.append(" api ");
        sb3.append(InterfaceC690560Qw7.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
        attach.LIZ.LIZ(null, attachOption2, null, InterfaceC690560Qw7.class, C703670RcA.class, new ALambdaS22S0310000_16(new C0GW1(), attach, videoRecordScene3, z, 3));
        VideoRecordScene videoRecordScene4 = (VideoRecordScene) aLambdaS86S0110000_16.l0;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("register component ");
        sb4.append(RecordUIRootComponent.class.getName());
        sb4.append(" api ");
        sb4.append(InterfaceC690280Qvf.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb4));
        attach.LIZ.LIZ(null, attachOption2, null, InterfaceC690280Qvf.class, RecordUIRootComponent.class, new ALambdaS239S0300000_16(new C0GW1(), attach, videoRecordScene4, 218));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, ECRecordPermissionComponentV2 eCRecordPermissionComponentV2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = eCRecordPermissionComponentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, C675900QWj c675900QWj, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c675900QWj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, RecordPermissionComponent recordPermissionComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = recordPermissionComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S0110000_16(boolean z, boolean z2, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, EditMusicController editMusicController, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = editMusicController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, C678320QcN c678320QcN, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c678320QcN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0110000_16(boolean z, CreationAlbumShootModeComponent creationAlbumShootModeComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = creationAlbumShootModeComponent;
    }
}
