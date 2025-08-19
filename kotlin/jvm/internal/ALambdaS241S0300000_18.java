package kotlin.jvm.internal;

import X.AbstractActivityC765790TuA;
import X.AbstractC2274651Dts;
import X.AbstractC716790RxK;
import X.AbstractC745160T4t;
import X.AbstractC745520T6d;
import X.AbstractC762950Tpa;
import X.AbstractC765740Tu5;
import X.AbstractC765770Tu8;
import X.C0GHI;
import X.C0GW1;
import X.C0S1H;
import X.C0SM6;
import X.C0T54;
import X.C0T5O;
import X.C0T5U;
import X.C0T70;
import X.C0TEN;
import X.C0TF3;
import X.C0TIK;
import X.C0TKB;
import X.C0TSE;
import X.C0TW1;
import X.C0TWT;
import X.C0U0Q;
import X.C0U10;
import X.C0U1K;
import X.C0U1L;
import X.C0U1M;
import X.C0U1Z;
import X.C0U34;
import X.C0U50;
import X.C0U51;
import X.C0U52;
import X.C0U5C;
import X.C0U5G;
import X.C0U9U;
import X.C0UBN;
import X.C1299204vz;
import X.C1396460mKn;
import X.C1400705Tm;
import X.C1438210nQ8;
import X.C1793080weV;
import X.C1879630yu6;
import X.C1898770zOy;
import X.C1901180zSr;
import X.C1G59;
import X.C21442218oz;
import X.C2255171D8m;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C417920GKd;
import X.C419420GPx;
import X.C424860GeX;
import X.C426320Ggt;
import X.C426560GhH;
import X.C500380Jd3;
import X.C503050JhM;
import X.C540660L2f;
import X.C545340LKf;
import X.C545560LLb;
import X.C678010Qbs;
import X.C678370QcS;
import X.C701690RXo;
import X.C703540Rbx;
import X.C716760RxH;
import X.C718210Rzc;
import X.C722610SGa;
import X.C739860StR;
import X.C745140T4r;
import X.C745170T4u;
import X.C745180T4v;
import X.C745420T5t;
import X.C746740TAv;
import X.C747060TCb;
import X.C751210TSa;
import X.C751810TUi;
import X.C752070TVi;
import X.C753240TZv;
import X.C754840TcV;
import X.C754870TcY;
import X.C758340Ti9;
import X.C760480Tlb;
import X.C761330Tmy;
import X.C761380Tn3;
import X.C761460TnB;
import X.C762940TpZ;
import X.C763150Tpu;
import X.C763960TrD;
import X.C764150TrW;
import X.C764220Trd;
import X.C765690Tu0;
import X.C765800TuB;
import X.C766140Tuj;
import X.C767570Tx2;
import X.C767620Tx7;
import X.C767630Tx8;
import X.C768020Txl;
import X.C768970TzI;
import X.C769130TzY;
import X.C769520U0l;
import X.C769620U0v;
import X.C769950U2c;
import X.C770850U5o;
import X.InterfaceC1386410m4a;
import X.InterfaceC383470Ety;
import X.InterfaceC428940Gl7;
import X.InterfaceC679930Qey;
import X.InterfaceC729650Scy;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC747050TCa;
import X.InterfaceC748890TJc;
import X.InterfaceC753170TZo;
import X.InterfaceC760890TmG;
import X.InterfaceC761650TnU;
import X.InterfaceC769630U0w;
import X.InterfaceC771270U7e;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.Visibility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.editpageprepublish.EditPagePrePublishController;
import com.ss.android.ugc.aweme.editpageprepublish.InfiniEditPagePrePublishController;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageOriginInfo;
import com.ss.android.ugc.aweme.images.ImagePublishInfo;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.jingxuan.JingXuanReeditVideoDownloadComponent;
import com.ss.android.ugc.aweme.jingxuan.JingXuanSingleVideoPublishCoverComponent;
import com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishRoot;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.FuncNoticeType;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineMob;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.NativeTextTemplate;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CheckTitleSensitivityResult;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.NewCoverEditRootScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleResourceManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ClipEditPreviewScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackground;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniCanvasBackgroundData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniVideoTransNoteData;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover.ImagesPublishCoverComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditVideoDownloadComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.ImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishTaskError;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper;
import com.ss.android.ugc.aweme.social.camera.component.InfiniBottomBarPublishQuickStoryComponent;
import com.ss.android.ugc.aweme.social.camera.publish.BottomBarPublishStrategy;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.text.NativeTextJumper;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.bean.TemplateData;
import com.ss.android.ugc.aweme.tools.imagetemplate.preview.PreviewScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.root.ImageTemplateRootScene;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListComponent;
import com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniBottomBarGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniCustomBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniMomentStyleBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniNoteBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniSkipEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.group.InfiniBottomBarNextComponent;
import com.ss.android.ugc.aweme.tools.infini.bottombar.group.InfiniBottomBarNextScene;
import com.ss.android.ugc.aweme.tools.infini.brush.InfiniBrushUIComponent;
import com.ss.android.ugc.aweme.tools.infini.canvasbg.InfiniCanvasBackgroundComponent;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.SolidInfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.GenericEffectCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.entrance.InfiniSlideEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.forward.InfiniShareToStoryComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarComponent;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniImageAdjustComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.InfiniImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.HDCommonEditorNode;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditComponent;
import com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniPlayControlComponentV3;
import com.ss.android.ugc.aweme.tools.infini.selectframe.download.SelectFrameVideoDownloadComponent;
import com.ss.android.ugc.aweme.tools.infini.selectframe.preview.SelectFramePreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.selectframe.thumb.SelectFramePackUpdateComponent;
import com.ss.android.ugc.aweme.tools.infini.selectframe.tracker.SelectFrameTrackerComponent;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyImagesDraftRestorer;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditEnterType;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditEvent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorRootComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.crop.UnifyEditorCropPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.navigation.UnifyEditorNavigationComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.sidebar.UnifyEditorSidebarComponent;
import com.ss.android.ugc.aweme.tools.moment.smartvideo.custom.UploadLoadingActivity;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.aweme.wavepublish.normal.OldPublishPerformanceTea;
import com.ss.android.ugc.cut_ui.CutResultData;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.recorder.text.RecordTextInputUIComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.ss.ugc.aweme.common.BindAwemeModel;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.MusicModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes11.dex */
public class ALambdaS241S0300000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C678010Qbs c678010Qbs, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c678010Qbs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C0U9U c0u9u, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c0u9u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, JingXuanVideoPublishRoot jingXuanVideoPublishRoot, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = jingXuanVideoPublishRoot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, NewCoverEditRootScene newCoverEditRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = newCoverEditRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, FeatureTabScene featureTabScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = featureTabScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, BasePublishRootScene basePublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = basePublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ImagesPublishRootScene imagesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = imagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidImagesPublishRootScene solidImagesPublishRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidImagesPublishRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ImageTemplateRootScene imageTemplateRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = imageTemplateRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, InfiniBusinessRootComponent infiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = infiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = solidInfiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, InfiniSlideGroupComponent infiniSlideGroupComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = infiniSlideGroupComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, InfiniThumbsScene infiniThumbsScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = infiniThumbsScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, UnifyEditorPanelRootScene unifyEditorPanelRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = unifyEditorPanelRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(C426560GhH c426560GhH, C426560GhH c426560GhH2, Ref.ObjectRef<Cursor> objectRef, Ref.ObjectRef<Integer> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l2 = c426560GhH;
        this.l1 = c426560GhH2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InterfaceC741680SwN interfaceC741680SwN, Ref.IntRef intRef, InfiniNoteThumbnailComponent infiniNoteThumbnailComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC741680SwN;
        this.l1 = intRef;
        this.l2 = infiniNoteThumbnailComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InterfaceC741680SwN interfaceC741680SwN, Ref.IntRef intRef, InfiniThumbsComponent infiniThumbsComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC741680SwN;
        this.l1 = intRef;
        this.l2 = infiniThumbsComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InterfaceC747050TCa interfaceC747050TCa, C747060TCb c747060TCb, C746740TAv c746740TAv, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC747050TCa;
        this.l2 = c747060TCb;
        this.l1 = c746740TAv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(C754840TcV c754840TcV, C754840TcV c754840TcV2, AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = c754840TcV;
        this.l0 = c754840TcV2;
        this.l1 = appletXiguaPublishSaveInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C758340Ti9 c758340Ti9, Integer num, Integer num2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c758340Ti9;
        this.l0 = num;
        this.l1 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C762940TpZ c762940TpZ, DynamicLayout dynamicLayout, ShareToStoryModel shareToStoryModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = c762940TpZ;
        this.l0 = dynamicLayout;
        this.l1 = shareToStoryModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(AbstractActivityC765790TuA abstractActivityC765790TuA, FrameLayout frameLayout, NewCoverMob newCoverMob, int i) {
        super(1);
        this.$t = i;
        this.l2 = abstractActivityC765790TuA;
        this.l1 = frameLayout;
        this.l0 = newCoverMob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C0U50 c0u50, C0U5C c0u5c, C0U51 c0u51, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0u50;
        this.l1 = c0u5c;
        this.l0 = c0u51;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(C1793080weV c1793080weV, C426560GhH c426560GhH, DraftDatabaseService draftDatabaseService, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1793080weV;
        this.l1 = c426560GhH;
        this.l2 = draftDatabaseService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Activity activity, ChapterLaunchConfig chapterLaunchConfig, IAVPublishService.ReeditChapterCallback reeditChapterCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = chapterLaunchConfig;
        this.l1 = reeditChapterCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Activity activity, VideoPublishEditModel videoPublishEditModel, C0S1H c0s1h, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = videoPublishEditModel;
        this.l2 = c0s1h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Context context, AVMusic aVMusic, InterfaceC679930Qey interfaceC679930Qey, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = aVMusic;
        this.l1 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Context context, BottomBarPublishStrategy bottomBarPublishStrategy, DraftAndPublishApi.PublishFrom publishFrom, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = bottomBarPublishStrategy;
        this.l1 = publishFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Asset asset, Ref.IntRef intRef, C703540Rbx c703540Rbx, int i) {
        super(1);
        this.$t = i;
        this.l0 = asset;
        this.l1 = intRef;
        this.l2 = c703540Rbx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(SimpleDraftSaveHandler simpleDraftSaveHandler, SimpleDraftSaveHandler simpleDraftSaveHandler2, C426320Ggt<VideoPublishEditModel> c426320Ggt, C0TW1 c0tw1) {
        super(1);
        this.$t = c0tw1;
        this.l2 = simpleDraftSaveHandler;
        this.l1 = simpleDraftSaveHandler2;
        this.l0 = c426320Ggt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(InfiniEditPagePrePublishController infiniEditPagePrePublishController, InfiniEditPagePrePublishController infiniEditPagePrePublishController2, Function1<? super Integer, Unit> function1, Function2<? super String, ? super Integer, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = infiniEditPagePrePublishController;
        this.l1 = infiniEditPagePrePublishController2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask, CreationData creationData, Executor executor, int i) {
        super(1);
        this.$t = i;
        this.l2 = absInfiniEditSceneSaveLocalTask;
        this.l1 = creationData;
        this.l0 = executor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(ClipComposer clipComposer, InterfaceC741680SwN interfaceC741680SwN, HDCommonEditorNode hDCommonEditorNode, int i) {
        super(1);
        this.$t = i;
        this.l0 = clipComposer;
        this.l1 = interfaceC741680SwN;
        this.l2 = hDCommonEditorNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(AVMusic aVMusic, MusicModel musicModel, LegacyImagesDraftRestorer legacyImagesDraftRestorer, int i) {
        super(1);
        this.$t = i;
        this.l0 = aVMusic;
        this.l1 = musicModel;
        this.l2 = legacyImagesDraftRestorer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(BaseShortVideoContext baseShortVideoContext, PublicationExamineConfig publicationExamineConfig, PublicationExamineMob.BlockType blockType, int i) {
        super(1);
        this.$t = i;
        this.l2 = baseShortVideoContext;
        this.l1 = publicationExamineConfig;
        this.l0 = blockType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(ShortVideoPublishCallback shortVideoPublishCallback, CreateBaseAwemeResponse createBaseAwemeResponse, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoPublishCallback;
        this.l0 = createBaseAwemeResponse;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(XiguaShortVideoPublishCallback xiguaShortVideoPublishCallback, CreateBaseAwemeResponse createBaseAwemeResponse, VideoPublishEditModel videoPublishEditModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = xiguaShortVideoPublishCallback;
        this.l0 = createBaseAwemeResponse;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(VideoPublishEditModel videoPublishEditModel, Activity activity, C0S1H c0s1h, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.l0 = activity;
        this.l2 = c0s1h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(PreviewNleResourceManager previewNleResourceManager, C765800TuB c765800TuB, NewCoverMob newCoverMob, int i) {
        super(1);
        this.$t = i;
        this.l2 = previewNleResourceManager;
        this.l0 = c765800TuB;
        this.l1 = newCoverMob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(ClipEditPreviewScene clipEditPreviewScene, CoverClipParams coverClipParams, NleCoverEditDraftModel nleCoverEditDraftModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = clipEditPreviewScene;
        this.l0 = coverClipParams;
        this.l1 = nleCoverEditDraftModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(UGCFusionPostProcessResource uGCFusionPostProcessResource, InfiniSlideAigcUgcFusionComponent infiniSlideAigcUgcFusionComponent, AICreationTaskInfo aICreationTaskInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = uGCFusionPostProcessResource;
        this.l2 = infiniSlideAigcUgcFusionComponent;
        this.l1 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(CreationData creationData, InfiniPackData infiniPackData, PreviewRenderInfo previewRenderInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
        this.l2 = previewRenderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(InfiniPackData infiniPackData, InfiniPackData infiniPackData2, NewMomentEnterEditParam newMomentEnterEditParam, Function2<? super CreationData, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = infiniPackData;
        this.l1 = infiniPackData2;
        this.l0 = newMomentEnterEditParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InfiniVideoTransNoteData infiniVideoTransNoteData, InfiniSelectFrameEnterMethod infiniSelectFrameEnterMethod, InfiniThumbsComponent infiniThumbsComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniVideoTransNoteData;
        this.l1 = infiniSelectFrameEnterMethod;
        this.l2 = infiniThumbsComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(PublishModel publishModel, VideoPublishEditModel videoPublishEditModel, AutoRetryInfo autoRetryInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishModel;
        this.l0 = videoPublishEditModel;
        this.l2 = autoRetryInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(TitleSensitivityChecker titleSensitivityChecker, TitleSensitivityChecker titleSensitivityChecker2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l2 = titleSensitivityChecker;
        this.l0 = titleSensitivityChecker2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(PublishData publishData, Activity activity, InfiniEditPagePrePublishController infiniEditPagePrePublishController, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishData;
        this.l0 = activity;
        this.l2 = infiniEditPagePrePublishController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(PublishData publishData, DraftAndPublishApi draftAndPublishApi, InterfaceC748890TJc interfaceC748890TJc, int i) {
        super(1);
        this.$t = i;
        this.l2 = publishData;
        this.l1 = draftAndPublishApi;
        this.l0 = interfaceC748890TJc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(DraftAndPublishComponent draftAndPublishComponent, DraftAndPublishApi.SaveDraftFrom saveDraftFrom, InterfaceC679930Qey interfaceC679930Qey, int i) {
        super(1);
        this.$t = i;
        this.l2 = draftAndPublishComponent;
        this.l0 = saveDraftFrom;
        this.l1 = interfaceC679930Qey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(ReeditVideoDownloadComponent reeditVideoDownloadComponent, ReeditVideoDownloadComponent reeditVideoDownloadComponent2, CreationData creationData, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = reeditVideoDownloadComponent;
        this.l0 = reeditVideoDownloadComponent2;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(InfiniBottomBarGroupComponent infiniBottomBarGroupComponent, InfiniBottomBarGroupComponent infiniBottomBarGroupComponent2, AbstractC2274651Dts abstractC2274651Dts, ArrayList<Integer> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = infiniBottomBarGroupComponent;
        this.l0 = infiniBottomBarGroupComponent2;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent, InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent2, InterfaceC741680SwN interfaceC741680SwN, Function1<? super List<InfiniCanvasBackground>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = infiniCanvasBackgroundComponent;
        this.l0 = infiniCanvasBackgroundComponent2;
        this.l1 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InfiniNativeTextEditComponent infiniNativeTextEditComponent, NativeTextTemplateModel nativeTextTemplateModel, InfiniNativeTextData infiniNativeTextData, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniNativeTextEditComponent;
        this.l1 = nativeTextTemplateModel;
        this.l0 = infiniNativeTextData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(UnifyEditorCropPanelComponent unifyEditorCropPanelComponent, UnifyEditorCropPanelComponent unifyEditorCropPanelComponent2, Ref.ObjectRef<C767620Tx7> objectRef, C764220Trd c764220Trd) {
        super(1);
        this.$t = c764220Trd;
        this.l2 = unifyEditorCropPanelComponent;
        this.l1 = unifyEditorCropPanelComponent2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(UnifyEditorCropPreviewComponent unifyEditorCropPreviewComponent, InfiniClipOriginalData infiniClipOriginalData, C767630Tx8 c767630Tx8, int i) {
        super(1);
        this.$t = i;
        this.l2 = unifyEditorCropPreviewComponent;
        this.l1 = infiniClipOriginalData;
        this.l0 = c767630Tx8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(UploadLoadingActivity uploadLoadingActivity, UploadLoadingActivity uploadLoadingActivity2, Pair<Integer, Integer> pair, MvThemeCreationData mvThemeCreationData) {
        super(1);
        this.$t = mvThemeCreationData;
        this.l2 = uploadLoadingActivity;
        this.l1 = uploadLoadingActivity2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InfiniPublishEndingTaskCallback infiniPublishEndingTaskCallback, CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniPublishEndingTaskCallback;
        this.l1 = createBaseAwemeResponse;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(OldPublishPerformanceTea oldPublishPerformanceTea, Object obj, AbstractC745160T4t abstractC745160T4t, int i) {
        super(1);
        this.$t = i;
        this.l2 = oldPublishPerformanceTea;
        this.l1 = obj;
        this.l0 = abstractC745160T4t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(OldPublishPerformanceTea oldPublishPerformanceTea, Object obj, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.l2 = oldPublishPerformanceTea;
        this.l1 = obj;
        this.l0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(CutResultData cutResultData, CutResultData cutResultData2, Pair<Integer, Integer> pair, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        super(1);
        this.$t = vEVideoFileInfo;
        this.l0 = cutResultData;
        this.l1 = cutResultData2;
        this.l2 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(EditPageSlideSlipBottomStickerComponent editPageSlideSlipBottomStickerComponent, Effect effect, C0S1H c0s1h, int i) {
        super(1);
        this.$t = i;
        this.l2 = editPageSlideSlipBottomStickerComponent;
        this.l1 = effect;
        this.l0 = c0s1h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(RecordTextInputUIComponent recordTextInputUIComponent, NativeTextTemplateModel nativeTextTemplateModel, NativeTextContentData nativeTextContentData, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordTextInputUIComponent;
        this.l1 = nativeTextTemplateModel;
        this.l0 = nativeTextContentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Object obj, C0T5O c0t5o, AbstractC745520T6d abstractC745520T6d, int i) {
        super(1);
        this.$t = i;
        this.l2 = obj;
        this.l1 = c0t5o;
        this.l0 = abstractC745520T6d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Object obj, C0T5O c0t5o, Object obj2, int i) {
        super(1);
        this.$t = i;
        this.l2 = obj;
        this.l0 = c0t5o;
        this.l1 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(ArrayList arrayList, ArrayList<MediaItem> arrayList2, Pair<Integer, Integer> pair, MvThemeCreationData mvThemeCreationData) {
        super(1);
        this.$t = mvThemeCreationData;
        this.l0 = arrayList;
        this.l2 = arrayList2;
        this.l1 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(List list, List<? extends InterfaceC741680SwN> list2, UnifyEditorRootComponent unifyEditorRootComponent, Ref.ObjectRef<InterfaceC741680SwN> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = unifyEditorRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(Function0 function0, Function0<Unit> function02, InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent, InterfaceC741680SwN interfaceC741680SwN) {
        super(1);
        this.$t = interfaceC741680SwN;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = infiniCanvasBackgroundComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(Function2 function2, Function2<? super String, ? super Integer, Unit> function22, Ref.IntRef intRef, InfiniEditPagePrePublishController infiniEditPagePrePublishController) {
        super(1);
        this.$t = infiniEditPagePrePublishController;
        this.l0 = function2;
        this.l1 = function22;
        this.l2 = intRef;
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
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C0T5U it = (C0T5U) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onCustomEvent(aLambdaS241S0300000_18.l2, (C0T5O) aLambdaS241S0300000_18.l0, aLambdaS241S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C0T5U it = (C0T5U) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onOtherEvent(aLambdaS241S0300000_18.l2, (C0T5O) aLambdaS241S0300000_18.l1, (AbstractC745520T6d) aLambdaS241S0300000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSlideEntranceComponent infiniSlideEntranceComponent = new InfiniSlideEntranceComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniSlideEntranceComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideEntranceComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String str = (String) obj;
        C762940TpZ c762940TpZ = (C762940TpZ) aLambdaS241S0300000_18.l2;
        AbstractC762950Tpa abstractC762950Tpa = c762940TpZ.LJIIIIZZ;
        if (abstractC762950Tpa != null) {
            DynamicLayout dynamicLayout = (DynamicLayout) aLambdaS241S0300000_18.l0;
            abstractC762950Tpa.LJII(dynamicLayout, str, new ALambdaS292S0300000_18((ShareToStoryModel) aLambdaS241S0300000_18.l1, dynamicLayout, c762940TpZ, 53));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = new InfiniPixelTemplateComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniPixelTemplateComponent.afterInit$als_release(jUptimeMillis);
        return infiniPixelTemplateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((JingXuanVideoPublishRoot) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SelectFramePreviewComponent selectFramePreviewComponent = new SelectFramePreviewComponent((C678010Qbs) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        selectFramePreviewComponent.afterInit$als_release(jUptimeMillis);
        return selectFramePreviewComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SelectFrameTrackerComponent selectFrameTrackerComponent = new SelectFrameTrackerComponent((C678010Qbs) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        selectFrameTrackerComponent.afterInit$als_release(jUptimeMillis);
        return selectFrameTrackerComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((JingXuanVideoPublishRoot) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UnifyEditorCropPanelComponent unifyEditorCropPanelComponent = new UnifyEditorCropPanelComponent(it, (UnifyEditorPanelRootScene) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        unifyEditorCropPanelComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorCropPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UnifyAdjustRangeUIComponent unifyAdjustRangeUIComponent = new UnifyAdjustRangeUIComponent(it, (UnifyEditorPanelRootScene) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        unifyAdjustRangeUIComponent.afterInit$als_release(jUptimeMillis);
        return unifyAdjustRangeUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        JingXuanSingleVideoPublishCoverComponent jingXuanSingleVideoPublishCoverComponent = new JingXuanSingleVideoPublishCoverComponent((JingXuanVideoPublishRoot) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        jingXuanSingleVideoPublishCoverComponent.afterInit$als_release(jUptimeMillis);
        return jingXuanSingleVideoPublishCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((InfiniPublishEndingTaskCallback) aLambdaS241S0300000_18.l2).afterSlidesPublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l1, (CreationData) aLambdaS241S0300000_18.l0, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((InfiniPublishEndingTaskCallback) aLambdaS241S0300000_18.l2).afterSlidesPublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l1, (CreationData) aLambdaS241S0300000_18.l0, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((InfiniPublishEndingTaskCallback) aLambdaS241S0300000_18.l2).afterVideoPublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l1, (CreationData) aLambdaS241S0300000_18.l0, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((InfiniPublishEndingTaskCallback) aLambdaS241S0300000_18.l2).afterImagesPublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l1, (CreationData) aLambdaS241S0300000_18.l0, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((JingXuanVideoPublishRoot) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        JingXuanReeditVideoDownloadComponent jingXuanReeditVideoDownloadComponent = new JingXuanReeditVideoDownloadComponent((JingXuanVideoPublishRoot) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        jingXuanReeditVideoDownloadComponent.afterInit$als_release(jUptimeMillis);
        return jingXuanReeditVideoDownloadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((ShortVideoPublishCallback) aLambdaS241S0300000_18.l2).handleAfterVideoPublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l0, (VideoPublishEditModel) aLambdaS241S0300000_18.l1, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((ShortVideoPublishCallback) aLambdaS241S0300000_18.l2).handleAfterImagePublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l0, (VideoPublishEditModel) aLambdaS241S0300000_18.l1, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((XiguaShortVideoPublishCallback) aLambdaS241S0300000_18.l2).handleAfterVideoPublished((CreateBaseAwemeResponse) aLambdaS241S0300000_18.l0, (VideoPublishEditModel) aLambdaS241S0300000_18.l1, (AwemeDraft) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769520U0l c769520U0l = new C769520U0l((NewCoverEditRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c769520U0l.afterInit$als_release(jUptimeMillis);
        return c769520U0l;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C765690Tu0 c765690Tu0 = new C765690Tu0((NewCoverEditRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c765690Tu0.afterInit$als_release(jUptimeMillis);
        return c765690Tu0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0U0Q c0u0q = new C0U0Q((NewCoverEditRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c0u0q.afterInit$als_release(jUptimeMillis);
        return c0u0q;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766140Tuj c766140Tuj = new C766140Tuj((NewCoverEditRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c766140Tuj.afterInit$als_release(jUptimeMillis);
        return c766140Tuj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((ClipEditPreviewScene) aLambdaS241S0300000_18.l2).LLJZIJLIL((CoverClipParams) aLambdaS241S0300000_18.l0, (NleCoverEditDraftModel) aLambdaS241S0300000_18.l1);
        ((ClipEditPreviewScene) aLambdaS241S0300000_18.l2).o = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C764150TrW c764150TrW = new C764150TrW((BasePublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c764150TrW.afterInit$als_release(jUptimeMillis);
        return c764150TrW;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0U1Z c0u1z = new C0U1Z(it, (ImagesPublishRootScene) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c0u1z.afterInit$als_release(jUptimeMillis);
        return c0u1z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((ImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ImagesPublishCoverComponent imagesPublishCoverComponent = new ImagesPublishCoverComponent((ImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        imagesPublishCoverComponent.afterInit$als_release(jUptimeMillis);
        return imagesPublishCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((ImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((ImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((ImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0U1Z c0u1z = new C0U1Z(it, (SolidImagesPublishRootScene) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c0u1z.afterInit$als_release(jUptimeMillis);
        return c0u1z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C769950U2c c769950U2c = new C769950U2c((SolidImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c769950U2c.afterInit$als_release(jUptimeMillis);
        return c769950U2c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ImagesPublishCoverComponent imagesPublishCoverComponent = new ImagesPublishCoverComponent((SolidImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        imagesPublishCoverComponent.afterInit$als_release(jUptimeMillis);
        return imagesPublishCoverComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        TitleEditorComponent titleEditorComponent = new TitleEditorComponent((SolidImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        titleEditorComponent.afterInit$als_release(jUptimeMillis);
        return titleEditorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SettingsListV2Component settingsListV2Component = new SettingsListV2Component((SolidImagesPublishRootScene) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        settingsListV2Component.afterInit$als_release(jUptimeMillis);
        return settingsListV2Component;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        PublishHelper.LJIILL((Context) aLambdaS241S0300000_18.l0, ((BottomBarPublishStrategy) aLambdaS241S0300000_18.l2).a.LIZIZ, (DraftAndPublishApi.PublishFrom) aLambdaS241S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomBarPublishQuickStoryComponent infiniBottomBarPublishQuickStoryComponent = new InfiniBottomBarPublishQuickStoryComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBottomBarPublishQuickStoryComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomBarPublishQuickStoryComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C770850U5o c770850U5o = new C770850U5o(it, (ImageTemplateRootScene) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c770850U5o.afterInit$als_release(jUptimeMillis);
        return c770850U5o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = new InfiniMomentStyleBottomBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniMomentStyleBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return infiniMomentStyleBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomBarNextComponent infiniBottomBarNextComponent = new InfiniBottomBarNextComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBottomBarNextComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomBarNextComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateUIComponent genericTemplateUIComponent = new GenericTemplateUIComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        genericTemplateUIComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        boolean z = EditPagePrePublishController.LIZ;
        EditPagePrePublishController.LJIIIZ((Activity) aLambdaS241S0300000_18.l0, (VideoPublishEditModel) aLambdaS241S0300000_18.l1, (C0S1H) aLambdaS241S0300000_18.l2, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OneClickFilmProgressBarComponent oneClickFilmProgressBarComponent = new OneClickFilmProgressBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        oneClickFilmProgressBarComponent.afterInit$als_release(jUptimeMillis);
        return oneClickFilmProgressBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateEntranceComponent genericTemplateEntranceComponent = new GenericTemplateEntranceComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        genericTemplateEntranceComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateEntranceComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = new InfiniMomentStyleBottomBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniMomentStyleBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return infiniMomentStyleBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomBarComponent infiniBottomBarComponent = new InfiniBottomBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SelectFrameVideoDownloadComponent selectFrameVideoDownloadComponent = new SelectFrameVideoDownloadComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        selectFrameVideoDownloadComponent.afterInit$als_release(jUptimeMillis);
        return selectFrameVideoDownloadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomBarGroupComponent infiniBottomBarGroupComponent = new InfiniBottomBarGroupComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniImageAdjustComponent infiniImageAdjustComponent = new InfiniImageAdjustComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniImageAdjustComponent.afterInit$als_release(jUptimeMillis);
        return infiniImageAdjustComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniShareToStoryComponent infiniShareToStoryComponent = new InfiniShareToStoryComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniShareToStoryComponent.afterInit$als_release(jUptimeMillis);
        return infiniShareToStoryComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBrushUIComponent infiniBrushUIComponent = new InfiniBrushUIComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBrushUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniBrushUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniImageTemplateComponent infiniImageTemplateComponent = new InfiniImageTemplateComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniImageTemplateComponent.afterInit$als_release(jUptimeMillis);
        return infiniImageTemplateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OneClickFilmProgressBarComponent oneClickFilmProgressBarComponent = new OneClickFilmProgressBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        oneClickFilmProgressBarComponent.afterInit$als_release(jUptimeMillis);
        return oneClickFilmProgressBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateUIComponent genericTemplateUIComponent = new GenericTemplateUIComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        genericTemplateUIComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        GenericTemplateEntranceComponent genericTemplateEntranceComponent = new GenericTemplateEntranceComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        genericTemplateEntranceComponent.afterInit$als_release(jUptimeMillis);
        return genericTemplateEntranceComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMomentStyleBottomBarComponent infiniMomentStyleBottomBarComponent = new InfiniMomentStyleBottomBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniMomentStyleBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return infiniMomentStyleBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomBarComponent infiniBottomBarComponent = new InfiniBottomBarComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SelectFrameVideoDownloadComponent selectFrameVideoDownloadComponent = new SelectFrameVideoDownloadComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        selectFrameVideoDownloadComponent.afterInit$als_release(jUptimeMillis);
        return selectFrameVideoDownloadComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBottomBarGroupComponent infiniBottomBarGroupComponent = new InfiniBottomBarGroupComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBottomBarGroupComponent.afterInit$als_release(jUptimeMillis);
        return infiniBottomBarGroupComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniImageAdjustComponent infiniImageAdjustComponent = new InfiniImageAdjustComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniImageAdjustComponent.afterInit$als_release(jUptimeMillis);
        return infiniImageAdjustComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniBrushUIComponent infiniBrushUIComponent = new InfiniBrushUIComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniBrushUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniBrushUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniImageTemplateComponent infiniImageTemplateComponent = new InfiniImageTemplateComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniImageTemplateComponent.afterInit$als_release(jUptimeMillis);
        return infiniImageTemplateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CoverSelectorOperateUIComponent coverSelectorOperateUIComponent = new CoverSelectorOperateUIComponent((AbstractC2274651Dts) aLambdaS241S0300000_18.l1, it);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        coverSelectorOperateUIComponent.afterInit$als_release(jUptimeMillis);
        return coverSelectorOperateUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CoverTextRootComponent coverTextRootComponent = new CoverTextRootComponent(it, (C0U9U) aLambdaS241S0300000_18.l1);
        ((C0U9U) aLambdaS241S0300000_18.l1).b = coverTextRootComponent;
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        coverTextRootComponent.afterInit$als_release(jUptimeMillis);
        return coverTextRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CoverTemplateComponent coverTemplateComponent = new CoverTemplateComponent(it, (C0U9U) aLambdaS241S0300000_18.l1);
        ((C0U9U) aLambdaS241S0300000_18.l1).a = coverTemplateComponent;
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        coverTemplateComponent.afterInit$als_release(jUptimeMillis);
        return coverTemplateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSlideGroupComponent infiniSlideGroupComponent = (InfiniSlideGroupComponent) aLambdaS241S0300000_18.l1;
        GenericEffectCoreComponent genericEffectCoreComponent = new GenericEffectCoreComponent(infiniSlideGroupComponent.k, it, infiniSlideGroupComponent.j);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        genericEffectCoreComponent.afterInit$als_release(jUptimeMillis);
        return genericEffectCoreComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        ClipComposer clipComposer = (ClipComposer) aLambdaS241S0300000_18.l0;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS241S0300000_18.l1;
        HDCommonEditorNode hDCommonEditorNode = (HDCommonEditorNode) aLambdaS241S0300000_18.l2;
        updateClipList.LIZLLL(null, clipComposer, interfaceC741680SwN, hDCommonEditorNode.LJI, hDCommonEditorNode.LJII, hDCommonEditorNode.LJIIIIZZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        long jLongValue;
        String awemeId;
        Long frameTimeInVideo;
        C761460TnB buildInfiniSelectFrameParams = (C761460TnB) obj;
        Intrinsics.checkNotNullParameter(buildInfiniSelectFrameParams, "$this$buildInfiniSelectFrameParams");
        InfiniVideoTransNoteData infiniVideoTransNoteData = (InfiniVideoTransNoteData) aLambdaS241S0300000_18.l0;
        if (infiniVideoTransNoteData != null && (frameTimeInVideo = infiniVideoTransNoteData.getFrameTimeInVideo()) != null) {
            jLongValue = frameTimeInVideo.longValue();
        } else {
            jLongValue = 0;
        }
        buildInfiniSelectFrameParams.LIZIZ = jLongValue;
        buildInfiniSelectFrameParams.LIZLLL = (InfiniSelectFrameEnterMethod) aLambdaS241S0300000_18.l1;
        BindAwemeModel bindAwemeModel = ((InfiniThumbsComponent) aLambdaS241S0300000_18.l2).getCreationData().getPublishModel().getBindAwemeModel();
        if (bindAwemeModel != null) {
            awemeId = bindAwemeModel.getAwemeId();
        } else {
            awemeId = null;
        }
        buildInfiniSelectFrameParams.LIZJ = awemeId;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ObjectContainer objectContainer = ((InfiniThumbsScene) aLambdaS241S0300000_18.l1).b;
        if (objectContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diContainer");
            objectContainer = null;
        }
        SelectFramePackUpdateComponent selectFramePackUpdateComponent = new SelectFramePackUpdateComponent(objectContainer);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        selectFramePackUpdateComponent.afterInit$als_release(jUptimeMillis);
        return selectFramePackUpdateComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UnifyEditorSidebarComponent unifyEditorSidebarComponent = new UnifyEditorSidebarComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, new ALambdaS902S0100000_18(it, 814));
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        unifyEditorSidebarComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorSidebarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        UnifyEditorPanelRootScene unifyEditorPanelRootScene = (UnifyEditorPanelRootScene) aLambdaS241S0300000_18.l1;
        UnifyEditorNavigationComponent unifyEditorNavigationComponent = new UnifyEditorNavigationComponent(it, unifyEditorPanelRootScene, new ALambdaS491S0200000_18(it, unifyEditorPanelRootScene, 257));
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        unifyEditorNavigationComponent.afterInit$als_release(jUptimeMillis);
        return unifyEditorNavigationComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS241S0300000_18((CutResultData) aLambdaS241S0300000_18.l0, (CutResultData) aLambdaS241S0300000_18.l1, (Pair<Integer, Integer>) aLambdaS241S0300000_18.l2, (VEUtils.VEVideoFileInfo) 126));
        pack.setType(InfiniPackMode.SINGLE_VIDEO);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        ArrayList arrayList = (ArrayList) aLambdaS241S0300000_18.l0;
        Pair pair = (Pair) aLambdaS241S0300000_18.l2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            pack.clip(new ALambdaS491S0200000_18((MediaItem) it.next(), (MediaItem) pair, (Pair<Integer, Integer>) 269));
        }
        pack.setType(InfiniPackMode.SINGLE_VIDEO);
        pack.mvThemeComposer(new ALambdaS902S0100000_18((MvThemeCreationData) aLambdaS241S0300000_18.l1, 918));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", C753240TZv.LIZ((BaseShortVideoContext) aLambdaS241S0300000_18.l2));
        creativeMobEvent.appendParam("type", ((PublicationExamineConfig) aLambdaS241S0300000_18.l1).getItemType());
        creativeMobEvent.appendParam("toast_type", ((PublicationExamineMob.BlockType) aLambdaS241S0300000_18.l0).getMobType());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        Iterator it = ((List) aLambdaS241S0300000_18.l1).iterator();
        while (it.hasNext()) {
            pack.clip(new ALambdaS96S0400000_18((InfiniComposerImportBuilder) aLambdaS241S0300000_18.l2, (InfiniComposerImportBuilder) it.next(), (C1879630yu6) aLambdaS241S0300000_18.l0, (C424860GeX) aLambdaS241S0300000_18.l1, (List<? extends C1879630yu6>) 2));
        }
        pack.setType(InfiniPackMode.MULTI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InfiniChapterEditData infiniChapterEditData = (InfiniChapterEditData) obj;
        Activity activity = (Activity) aLambdaS241S0300000_18.l0;
        Intrinsics.checkNotNull(infiniChapterEditData);
        C1438210nQ8.LIZ((Activity) aLambdaS241S0300000_18.l0, C752070TVi.LIZ(activity, infiniChapterEditData, ((ChapterLaunchConfig) aLambdaS241S0300000_18.l2).getEnterFrom(), false, null), new ALambdaS207S0101000_18(10001, (IAVPublishService.ReeditChapterCallback) aLambdaS241S0300000_18.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0U1K c0u1k = new C0U1K(((FeatureTabScene) aLambdaS241S0300000_18.l1).LLJJJIL(), ((FeatureTabScene) aLambdaS241S0300000_18.l1).a);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c0u1k.afterInit$als_release(jUptimeMillis);
        return c0u1k;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        LogicComponent c0u1m;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (CoverTextEditorOptimizeExperiment.LIZ()) {
            c0u1m = new C0U1L(((FeatureTabScene) aLambdaS241S0300000_18.l1).a);
        } else {
            c0u1m = new C0U1M(((FeatureTabScene) aLambdaS241S0300000_18.l1).a);
        }
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c0u1m.afterInit$als_release(jUptimeMillis);
        return c0u1m;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        List<C0U52> list;
        C0U50 c0u50 = (C0U50) aLambdaS241S0300000_18.l2;
        if (c0u50.g) {
            list = c0u50.d.i.LIZIZ.get((C0U5C) aLambdaS241S0300000_18.l1);
        } else {
            list = c0u50.d.i.LIZJ.get((C0U5C) aLambdaS241S0300000_18.l1);
        }
        if (list != null) {
            C0U51 c0u51 = (C0U51) aLambdaS241S0300000_18.l0;
            C0U50 c0u502 = (C0U50) aLambdaS241S0300000_18.l2;
            c0u51.b = list;
            c0u502.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C769620U0v builder = (C769620U0v) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZ = (PreviewNleResourceManager) aLambdaS241S0300000_18.l2;
        builder.LIZLLL = (C765800TuB) aLambdaS241S0300000_18.l0;
        NewCoverMob newCoverMob = (NewCoverMob) aLambdaS241S0300000_18.l1;
        Intrinsics.checkNotNullParameter(newCoverMob, "<set-?>");
        builder.LJ = newCoverMob;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C1G59.LJIILIIL(C0GHI.LIZIZ, "TitleSensitivity finish request in time");
        TitleSensitivityChecker titleSensitivityChecker = (TitleSensitivityChecker) aLambdaS241S0300000_18.l2;
        titleSensitivityChecker.LIZIZ = (CheckTitleSensitivityResult) obj;
        titleSensitivityChecker.LIZ();
        ((Function0) aLambdaS241S0300000_18.l0).invoke();
        ((Function0) aLambdaS241S0300000_18.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecordPermissionMob.LIZIZ(ProfileManager.VERSION);
        RecordPermissionMob.LIZJ("deny");
        RecordPermissionMob.LJ();
        InterfaceC747050TCa interfaceC747050TCa = (InterfaceC747050TCa) aLambdaS241S0300000_18.l0;
        if (interfaceC747050TCa != null) {
            interfaceC747050TCa.onClick();
        }
        ((C747060TCb) aLambdaS241S0300000_18.l2).j2((C746740TAv) aLambdaS241S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String newName = (String) obj;
        Intrinsics.checkNotNullParameter(newName, "newName");
        SimpleDraftSaveHandler simpleDraftSaveHandler = (SimpleDraftSaveHandler) aLambdaS241S0300000_18.l2;
        C426320Ggt<VideoPublishEditModel> c426320Ggt = (C426320Ggt) aLambdaS241S0300000_18.l1;
        C0TW1 c0tw1 = (C0TW1) aLambdaS241S0300000_18.l0;
        return simpleDraftSaveHandler.LJFF(c426320Ggt, ((C0TWT) c0tw1).LIZJ, newName, ((C0TWT) c0tw1).LJ, ((C0TWT) c0tw1).LJFF, c0tw1.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        EditPagePrePublishController.LJI("onChangeMusic");
        EditPagePrePublishController.LJ = "";
        EditPagePrePublishController.LIZIZ((VideoPublishEditModel) aLambdaS241S0300000_18.l1, "edit_pre_publish_music_direct_change");
        EditPagePrePublishController.LJIILIIL(true);
        EditPagePrePublishController.LJIIIZ((Activity) aLambdaS241S0300000_18.l0, (VideoPublishEditModel) aLambdaS241S0300000_18.l1, (C0S1H) aLambdaS241S0300000_18.l2, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ImageTemplateRootScene imageTemplateRootScene = (ImageTemplateRootScene) aLambdaS241S0300000_18.l1;
        TemplateListComponent templateListComponent = new TemplateListComponent(it, imageTemplateRootScene, R.id.i79, (ImageTemplateParams) imageTemplateRootScene.c.getValue(), null);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        templateListComponent.afterInit$als_release(jUptimeMillis);
        return templateListComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ((Function0) aLambdaS241S0300000_18.l0).invoke();
        ((InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2).d.put((InterfaceC741680SwN) aLambdaS241S0300000_18.l1, Boolean.FALSE);
        C1G59.LIZJ(C761330Tmy.LIZIZ, "bmp failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniThumbsComponent infiniThumbsComponent = new InfiniThumbsComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, EditorPerfOptSwitch.LIZ().getEditThumbnailComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniThumbsComponent.afterInit$als_release(jUptimeMillis);
        return infiniThumbsComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = new InfiniNoteThumbnailComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, EditorPerfOptSwitch.LIZ().getEditNoteThumbnailComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniNoteThumbnailComponent.afterInit$als_release(jUptimeMillis);
        return infiniNoteThumbnailComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPlayControlComponentV3 infiniPlayControlComponentV3 = new InfiniPlayControlComponentV3(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, EditorPerfOptSwitch.LIZ().getEditPlayControlComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniPlayControlComponentV3.afterInit$als_release(jUptimeMillis);
        return infiniPlayControlComponentV3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Activity activityLJ = C2274291DtI.LJ((InfiniBusinessRootComponent) aLambdaS241S0300000_18.l1);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C754870TcY c754870TcY = new C754870TcY(it, (AppCompatActivity) activityLJ);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c754870TcY.afterInit$als_release(jUptimeMillis);
        return c754870TcY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        PublishData newPublishData = (PublishData) obj;
        Intrinsics.checkNotNullParameter(newPublishData, "newPublishData");
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        PublishData originPublishData = (PublishData) aLambdaS241S0300000_18.l1;
        Intrinsics.checkNotNullParameter(originPublishData, "originPublishData");
        return PrePublishHelper.LIZLLL((Activity) aLambdaS241S0300000_18.l0, newPublishData, new ALambdaS849S0100000_18((InfiniEditPagePrePublishController) aLambdaS241S0300000_18.l2, 13));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniThumbsComponent infiniThumbsComponent = new InfiniThumbsComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, EditorPerfOptSwitch.LIZ().getEditThumbnailComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniThumbsComponent.afterInit$als_release(jUptimeMillis);
        return infiniThumbsComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniNoteThumbnailComponent infiniNoteThumbnailComponent = new InfiniNoteThumbnailComponent(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, EditorPerfOptSwitch.LIZ().getEditNoteThumbnailComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniNoteThumbnailComponent.afterInit$als_release(jUptimeMillis);
        return infiniNoteThumbnailComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPlayControlComponentV3 infiniPlayControlComponentV3 = new InfiniPlayControlComponentV3(it, (AbstractC2274651Dts) aLambdaS241S0300000_18.l1, EditorPerfOptSwitch.LIZ().getEditPlayControlComponentLazyLoadOpt());
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        infiniPlayControlComponentV3.afterInit$als_release(jUptimeMillis);
        return infiniPlayControlComponentV3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        Activity activityLJ = C2274291DtI.LJ((SolidInfiniBusinessRootComponent) aLambdaS241S0300000_18.l1);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        C754870TcY c754870TcY = new C754870TcY(it, (AppCompatActivity) activityLJ);
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        c754870TcY.afterInit$als_release(jUptimeMillis);
        return c754870TcY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        NewCoverTextRootComponent newCoverTextRootComponent = new NewCoverTextRootComponent(it, (C0U9U) aLambdaS241S0300000_18.l1);
        ((C0U9U) aLambdaS241S0300000_18.l1).c = newCoverTextRootComponent;
        ((AlsComponentBuilder) aLambdaS241S0300000_18.l2).getClass();
        newCoverTextRootComponent.afterInit$als_release(jUptimeMillis);
        return newCoverTextRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS241S0300000_18.l0;
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        function2.invoke(message, Integer.valueOf(((Ref.IntRef) aLambdaS241S0300000_18.l1).element));
        if (th instanceof PrePublishTaskError) {
            C751810TUi c751810TUi = ((InfiniEditPagePrePublishController) aLambdaS241S0300000_18.l2).LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start failed ");
            sb.append(th.getMessage());
            c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        GenericTemplate template = (GenericTemplate) obj;
        Intrinsics.checkNotNullParameter(template, "template");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUgcFusionSlideBottomView download success template ");
        sb.append(((UGCFusionPostProcessResource) aLambdaS241S0300000_18.l0).getId());
        C417920GKd.LJI("InfiniSlideAigcUgcFusionComponent", StringBuilderCache.release(sb));
        if (((InfiniSlideAigcUgcFusionComponent) aLambdaS241S0300000_18.l2).u0(template)) {
            ((InfiniSlideAigcUgcFusionComponent) aLambdaS241S0300000_18.l2).r = template;
        }
        ((InfiniSlideAigcUgcFusionComponent) aLambdaS241S0300000_18.l2).t0((AICreationTaskInfo) aLambdaS241S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        if (updatePackList.LIZJ((InterfaceC741680SwN) aLambdaS241S0300000_18.l0)) {
            ((Ref.IntRef) aLambdaS241S0300000_18.l1).element = Math.min(((InfiniNoteThumbnailComponent) aLambdaS241S0300000_18.l2).vd0().LJJIJLIJ().size() - 1, ((Ref.IntRef) aLambdaS241S0300000_18.l1).element);
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS241S0300000_18.l1;
            intRef.element = Math.max(0, intRef.element);
        }
        return ((InfiniNoteThumbnailComponent) aLambdaS241S0300000_18.l2).vd0().LJJIJLIJ().get(((Ref.IntRef) aLambdaS241S0300000_18.l1).element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        if (updatePackList.LIZJ((InterfaceC741680SwN) aLambdaS241S0300000_18.l0)) {
            ((Ref.IntRef) aLambdaS241S0300000_18.l1).element = Math.min(((InfiniThumbsComponent) aLambdaS241S0300000_18.l2).vd0().LJJIJLIJ().size() - 1, ((Ref.IntRef) aLambdaS241S0300000_18.l1).element);
            Ref.IntRef intRef = (Ref.IntRef) aLambdaS241S0300000_18.l1;
            intRef.element = Math.max(0, intRef.element);
        }
        return ((InfiniThumbsComponent) aLambdaS241S0300000_18.l2).vd0().LJJIJLIJ().get(((Ref.IntRef) aLambdaS241S0300000_18.l1).element);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        Iterator it = ((List) aLambdaS241S0300000_18.l0).iterator();
        while (it.hasNext()) {
            updatePackList.LIZJ((InterfaceC741680SwN) it.next());
        }
        List<? extends Pair<? extends Pair<? extends InterfaceC741680SwN, InfiniPackData>, String>> list = ((UnifyEditorRootComponent) aLambdaS241S0300000_18.l2).f13572J;
        if (list != null) {
            Iterator<? extends Pair<? extends Pair<? extends InterfaceC741680SwN, InfiniPackData>, String>> it2 = list.iterator();
            while (it2.hasNext()) {
                updatePackList.LJ(-1, it2.next().getFirst().getFirst());
            }
        }
        T t2 = ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
        Intrinsics.checkNotNull(t2);
        return (InterfaceC741680SwN) t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C768020Txl setState = (C768020Txl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UnifyEditorCropPanelComponent unifyEditorCropPanelComponent = (UnifyEditorCropPanelComponent) aLambdaS241S0300000_18.l2;
        boolean zD0 = unifyEditorCropPanelComponent.D0(unifyEditorCropPanelComponent.B0().w61());
        C767620Tx7 c767620Tx7 = (C767620Tx7) ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
        if (c767620Tx7 == null) {
            c767620Tx7 = (C767620Tx7) CollectionsKt___CollectionsKt.first((List) ((UnifyEditorCropPanelComponent) aLambdaS241S0300000_18.l2).getState().LJII);
        }
        return C768020Txl.LIZ(setState, 0, zD0, false, false, false, c767620Tx7, ((C764220Trd) aLambdaS241S0300000_18.l0).LIZ, null, 701);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        boolean z;
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C767570Tx2 c767570Tx2 = ((UnifyEditorCropPreviewComponent) aLambdaS241S0300000_18.l2).p;
        Intrinsics.checkNotNull(c767570Tx2);
        int duration = (int) (c767570Tx2.LIZ().getDuration() / 1000);
        ToolsSeekBarState.Action action = ToolsSeekBarState.Action.VIDEO_CHANGE;
        if (((InfiniClipOriginalData) aLambdaS241S0300000_18.l1).getType() == InfiniResourceMode.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        return C768970TzI.LIZ(setState, (C767630Tx8) aLambdaS241S0300000_18.l0, null, 0, duration, action, false, z, null, null, null, null, null, ((UnifyEditorCropPreviewComponent) aLambdaS241S0300000_18.l2).x0().k20(), false, false, 28578);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InfiniPackMode infiniPackMode;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        ArrayList<MediaItem> arrayList = ((UploadLoadingActivity) aLambdaS241S0300000_18.l2).s;
        if (arrayList != null) {
            Pair pair = (Pair) aLambdaS241S0300000_18.l1;
            Iterator<MediaItem> it = arrayList.iterator();
            while (it.hasNext()) {
                pack.clip(new ALambdaS491S0200000_18(it.next(), (MediaItem) pair, (Pair<Integer, Integer>) 268));
            }
        }
        ArrayList<MediaItem> arrayList2 = ((UploadLoadingActivity) aLambdaS241S0300000_18.l2).s;
        if (arrayList2 != null && arrayList2.size() > 1) {
            infiniPackMode = InfiniPackMode.MULTI;
        } else {
            infiniPackMode = InfiniPackMode.SINGLE_VIDEO;
        }
        pack.setType(infiniPackMode);
        pack.mvThemeComposer(new ALambdaS902S0100000_18((MvThemeCreationData) aLambdaS241S0300000_18.l0, 914));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String originResourcePath;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS241S0300000_18.l0).getEditContextModel().getCreationId());
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniPackData) aLambdaS241S0300000_18.l1).getOriginDataList());
        if (infiniClipOriginalData == null || (originResourcePath = infiniClipOriginalData.getOriginResourcePath()) == null) {
            originResourcePath = "";
        }
        creativeMobEvent.appendParam("changelogs", C761380Tn3.LIZJ(C761380Tn3.LIZ(originResourcePath, ((InfiniPackData) aLambdaS241S0300000_18.l1).getUuid(), ((PreviewRenderInfo) aLambdaS241S0300000_18.l2).getBuzFrom(), C761380Tn3.LIZIZ((PreviewRenderInfo) aLambdaS241S0300000_18.l2))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        UploadSaveModel saveModel;
        UploadSaveModel saveModel2;
        C419420GPx it = (C419420GPx) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ != 0) {
            com.ss.ugc.aweme.creative.PublishModel publishModel = ((CreationData) aLambdaS241S0300000_18.l1).getPublishModel();
            if (publishModel != null && (saveModel2 = publishModel.getSaveModel()) != null) {
                saveModel2.setWatermarkStrategy(0);
            }
            com.ss.ugc.aweme.creative.PublishModel publishModel2 = ((CreationData) aLambdaS241S0300000_18.l1).getPublishModel();
            if (publishModel2 != null && (saveModel = publishModel2.getSaveModel()) != null) {
                saveModel.setWaterMark(false);
            }
        }
        AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask = (AbsInfiniEditSceneSaveLocalTask) aLambdaS241S0300000_18.l2;
        C745420T5t c745420T5t = absInfiniEditSceneSaveLocalTask.f11929t;
        c745420T5t.LIZIZ = it.LIZ;
        String str = it.LIZJ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c745420T5t.LIZJ = str;
        c745420T5t.LIZLLL = System.currentTimeMillis() - absInfiniEditSceneSaveLocalTask.f11929t.LJII;
        super/*com.ss.android.ugc.aweme.publish.AbsTask*/.LJII((CreationData) aLambdaS241S0300000_18.l1, (Executor) aLambdaS241S0300000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        final UploadAuthKeyConfig it = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C545560LLb.LIZJ.LJIIJ("AuthKeyTask taskPreStart  taskPreTaskSuccess");
        final C754840TcV c754840TcV = (C754840TcV) aLambdaS241S0300000_18.l2;
        c754840TcV.LIZIZ = it;
        final AppletXiguaPublishSaveInfo saveInfo = (AppletXiguaPublishSaveInfo) aLambdaS241S0300000_18.l0;
        c754840TcV.getClass();
        Intrinsics.checkNotNullParameter(saveInfo, "saveInfo");
        UploadImageConfig uploadImageConfig = it.c;
        Intrinsics.checkNotNullExpressionValue(uploadImageConfig, "getUploadImageConfig(...)");
        UploadSettingConfig uploadSettingConfig = it.b;
        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
        final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(uploadImageConfig, uploadSettingConfig, "CoverImageFuture");
        try {
            bDImageUploaderLJ.setListener(new BDImageUploaderListener() { // from class: X.0Taz
                @Override // com.ss.bduploader.BDImageUploaderListener
                public final int imageUploadCheckNetState(int i, int i2) {
                    return C532740Ko9.LIZIZ("AppletPublishController");
                }

                @Override // com.ss.bduploader.BDImageUploaderListener
                public final void onLog(int i, int i2, String str) {
                    C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", str);
                }

                @Override // com.ss.bduploader.BDImageUploaderListener
                public final void onNotify(int i, long j, BDImageInfo bDImageInfo) {
                    String str;
                    if (i != 0) {
                        if (i != 6) {
                            if (i == 7) {
                                bDImageUploaderLJ.close();
                                C1374160lkp.LIZJ();
                                return;
                            }
                            return;
                        }
                        UploadAuthKeyConfig uploadAuthKeyConfig = it;
                        if (bDImageInfo != null) {
                            str = bDImageInfo.mImageTosKey;
                        } else {
                            str = null;
                        }
                        uploadAuthKeyConfig.LJJZZI(str);
                        c754840TcV.LIZ(saveInfo, true);
                        bDImageUploaderLJ.close();
                        C1374160lkp.LIZJ();
                        return;
                    }
                    C1374160lkp.LIZJ();
                }
            });
            bDImageUploaderLJ.setFilePath(1, new String[]{saveInfo.getCoverPath()});
            bDImageUploaderLJ.start();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.app86", "up", "java/lang/Exception", ProfileManager.VERSION);
            bDImageUploaderLJ.close();
        }
        ((Function0) aLambdaS241S0300000_18.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        Long lLJIIIIZZ;
        C0U34 c0u34 = (C0U34) obj;
        if (c0u34 == null) {
            ((ClipEditPreviewScene) aLambdaS241S0300000_18.l2).LLJZIJLIL((CoverClipParams) aLambdaS241S0300000_18.l0, (NleCoverEditDraftModel) aLambdaS241S0300000_18.l1);
        } else {
            C0U5G c0u5gLIZIZ = c0u34.LIZIZ();
            if (c0u5gLIZIZ != null) {
                lLJIIIIZZ = c0u5gLIZIZ.LJIIIIZZ();
            } else {
                lLJIIIIZZ = null;
            }
            String mediaId = String.valueOf(lLJIIIIZZ);
            ((ClipEditPreviewScene) aLambdaS241S0300000_18.l2).LLJLLIL().getClass();
            Intrinsics.checkNotNullParameter(mediaId, "mediaId");
            if (!C2268221DjV.LIZ().LJLJJL().LJ(mediaId)) {
                final ClipEditPreviewScene clipEditPreviewScene = (ClipEditPreviewScene) aLambdaS241S0300000_18.l2;
                final CoverClipParams coverClipParams = (CoverClipParams) aLambdaS241S0300000_18.l0;
                final NleCoverEditDraftModel nleCoverEditDraftModel = (NleCoverEditDraftModel) aLambdaS241S0300000_18.l1;
                clipEditPreviewScene.LLLII(mediaId, new InterfaceC769630U0w<C0U10>() { // from class: X.0U0q
                    @Override // X.InterfaceC769630U0w
                    public final void onProgress(float f) {
                    }

                    @Override // X.InterfaceC769630U0w
                    public final void onComplete(C0U10 c0u10) {
                        String str;
                        C0U10 c0u102 = c0u10;
                        PreviewNleResourceManager previewNleResourceManagerLLJLLIL = clipEditPreviewScene.LLJLLIL();
                        if (c0u102 != null) {
                            str = c0u102.LIZIZ;
                        } else {
                            str = null;
                        }
                        previewNleResourceManagerLLJLLIL.LIZJ = str;
                        clipEditPreviewScene.LLJZIJLIL(coverClipParams, nleCoverEditDraftModel);
                    }
                });
            } else {
                ((ClipEditPreviewScene) aLambdaS241S0300000_18.l2).LLJZIJLIL((CoverClipParams) aLambdaS241S0300000_18.l0, (NleCoverEditDraftModel) aLambdaS241S0300000_18.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((PublishModel) aLambdaS241S0300000_18.l1).getShootWay());
        if (((VideoPublishEditModel) aLambdaS241S0300000_18.l0).getEditReportModel().getDraftId() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_from_draft", i);
        creativeMobEvent.appendParam("creation_id", ((PublishModel) aLambdaS241S0300000_18.l1).getCreationId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS241S0300000_18.l0));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS241S0300000_18.l0));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS241S0300000_18.l0));
        creativeMobEvent.appendParam("uploading_cnt", ((AutoRetryInfo) aLambdaS241S0300000_18.l2).getCurrentAutoRetriedCount());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String strY50;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InterfaceC744940T3x interfaceC744940T3xLIZJ = C0TEN.LIZJ((PublishData) aLambdaS241S0300000_18.l2);
        DraftAndPublishApi draftAndPublishApi = (DraftAndPublishApi) aLambdaS241S0300000_18.l1;
        if (draftAndPublishApi != null) {
            strY50 = draftAndPublishApi.y50();
        } else {
            strY50 = null;
        }
        creativeMobEvent.appendParam("publish_action_trace_id", strY50);
        InterfaceC748890TJc interfaceC748890TJc = (InterfaceC748890TJc) aLambdaS241S0300000_18.l0;
        if (interfaceC748890TJc != null && interfaceC748890TJc.T70()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_enter_cover", i);
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS241S0300000_18.l2).getMobData().getContentType());
        creativeMobEvent.appendParam("publish_content_type", ((PublishData) aLambdaS241S0300000_18.l2).getMobData().getContentType());
        C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ((PublishData) aLambdaS241S0300000_18.l2));
        NoteMobUtils.LIZJ(creativeMobEvent, interfaceC744940T3xLIZJ);
        creativeMobEvent.appendParam("is_edit_adjustment", interfaceC744940T3xLIZJ.nm() ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("type", ((C758340Ti9) aLambdaS241S0300000_18.l2).LJIIZILJ);
        creativeMobEvent.appendParam("black_frame", (Integer) aLambdaS241S0300000_18.l0);
        creativeMobEvent.appendParam("stickers", ((C758340Ti9) aLambdaS241S0300000_18.l2).LJIILJJIL);
        creativeMobEvent.appendParam("template", ((C758340Ti9) aLambdaS241S0300000_18.l2).LJIILL);
        creativeMobEvent.appendParam("assign_frame", ((C758340Ti9) aLambdaS241S0300000_18.l2).LJIILLIIL);
        creativeMobEvent.appendParam("cover_frame_pts", (Integer) aLambdaS241S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        AVMusic music = (AVMusic) obj;
        Intrinsics.checkNotNullParameter(music, "music");
        if (!C2317371Fga.LJII.LJJJJLI(music)) {
            C701690RXo c701690RXoLJ = C701690RXo.LJ();
            String musicId = music.getMusicId();
            AVMusic aVMusic = c701690RXoLJ.LIZ;
            if (aVMusic != null && TextUtils.equals(aVMusic.getMusicId(), musicId)) {
                c701690RXoLJ.LIZ = null;
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear invalid musicId: ");
                sb.append(musicId);
                C1G59.LJIILJJIL(c0ghi, "music-invalid", StringBuilderCache.release(sb));
            }
            return new C545340LKf(null, null, null, ((Context) aLambdaS241S0300000_18.l0).getString(R.string.__res_0x7f11218f));
        }
        Single singleCreate = Single.create(new C1901180zSr((Context) aLambdaS241S0300000_18.l0, (AVMusic) aLambdaS241S0300000_18.l2, (InterfaceC679930Qey) aLambdaS241S0300000_18.l1));
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return (C545340LKf) singleCreate.blockingGet();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C0UBN c0ubn = (C0UBN) obj;
        ((PreviewScene) aLambdaS241S0300000_18.l2).o.LIZ();
        ((Dialog) aLambdaS241S0300000_18.l1).dismiss();
        ((PreviewScene) aLambdaS241S0300000_18.l2).LLJJJIL().LIZ(new ImageTemplateActivityResult.ChangeTemplate(((TemplateData) aLambdaS241S0300000_18.l0).getTemplateId(), ((TemplateData) aLambdaS241S0300000_18.l0).getMediaId(), ((PreviewScene) aLambdaS241S0300000_18.l2).b.LIZ().getOriginImgPath(), c0ubn.LIZ, c0ubn.LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        List<InfiniCanvasBackground> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        ((InterfaceC741680SwN) aLambdaS241S0300000_18.l1).getData().setCanvasBgData(new InfiniCanvasBackgroundData(null, 0, 0L, null));
        InfiniCanvasBackgroundData canvasBgData = ((InterfaceC741680SwN) aLambdaS241S0300000_18.l1).getData().getCanvasBgData();
        Intrinsics.checkNotNull(canvasBgData);
        canvasBgData.setList(list);
        InfiniCanvasBackgroundData canvasBgData2 = ((InterfaceC741680SwN) aLambdaS241S0300000_18.l1).getData().getCanvasBgData();
        Intrinsics.checkNotNull(canvasBgData2);
        canvasBgData2.setCurIndex(0);
        InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent = (InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS241S0300000_18.l1;
        infiniCanvasBackgroundComponent.getClass();
        InfiniCanvasBackgroundComponent.s0(interfaceC741680SwN);
        if (!Intrinsics.areEqual((InterfaceC741680SwN) aLambdaS241S0300000_18.l1, (InterfaceC741680SwN) aLambdaS241S0300000_18.l0)) {
            ((InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2).x0().uN0((InterfaceC741680SwN) aLambdaS241S0300000_18.l1, "backgroud_color");
        }
        ((InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2).c.LJI(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        PublishModel publishModel = (PublishModel) obj;
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        int prePublishType = publishModel.getPrePublishType();
        PrePublishHelper.LIZ.LIZJ("checkPrePublishTypeSafely");
        if (prePublishType != 1 && prePublishType != 2) {
            ((Function2) aLambdaS241S0300000_18.l0).invoke("last_type_check", Integer.valueOf(publishModel.getPrePublishType()));
        } else {
            ((InfiniEditPagePrePublishController) aLambdaS241S0300000_18.l2).LJI.LIZIZ("start success");
            PreStartPublishServiceFrom preStartPublishServiceFrom = PreStartPublishServiceFrom.EDIT_PAGE;
            Intrinsics.checkNotNull(publishModel);
            PublishScheduler.prestartOnePublsihTask(preStartPublishServiceFrom, publishModel, "infini_editPage");
            ((Function1) aLambdaS241S0300000_18.l1).invoke(Integer.valueOf(publishModel.getPrePublishType()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        boolean z;
        Float second;
        final CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        String creationId = it.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        sb.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
        sb.append("synthesis_");
        sb.append(((InfiniPackData) aLambdaS241S0300000_18.l2).getUuid());
        sb.append("_output.png");
        final String strRelease = StringBuilderCache.release(sb);
        InfiniBaseNLECompiler infiniBaseNLECompilerLJIILL = C2268221DjV.LIZ().LJIIJJI().LJIILL(it, (InfiniPackData) aLambdaS241S0300000_18.l2);
        C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
        InfiniPackData infiniPackData = (InfiniPackData) aLambdaS241S0300000_18.l2;
        if (((NewMomentEnterEditParam) aLambdaS241S0300000_18.l1).getMomentRatio() == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        Pair<Float, Float> translate = ((NewMomentEnterEditParam) aLambdaS241S0300000_18.l1).getTranslate();
        if (translate != null) {
            second = translate.getSecond();
        } else {
            second = null;
        }
        c0tkbLJIIJJI.LJIIIIZZ(infiniBaseNLECompilerLJIILL, infiniPackData, z, second);
        final Function2 function2 = (Function2) aLambdaS241S0300000_18.l0;
        infiniBaseNLECompilerLJIILL.LIZ(strRelease, new INLEListenerCompile() { // from class: X.0Kmr
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileError(int i, int i2, float f, String str) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileProgress(float f) {
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
            public final void onCompileDone() {
                function2.invoke(it, strRelease);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        boolean voiceVolumeDisable;
        double d;
        int iValueOf;
        ImageBeatModel imageBeatModel;
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setPreparedMusic((AVMusic) aLambdaS241S0300000_18.l0);
        MusicModel musicModel = (MusicModel) aLambdaS241S0300000_18.l1;
        if (musicModel != null) {
            voiceVolumeDisable = musicModel.getVoiceVolumeDisable();
        } else {
            voiceVolumeDisable = false;
        }
        audio.setVoiceVolumeDisable(voiceVolumeDisable);
        if (((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LJLIIL() == 3) {
            audio.setVoiceVolume((((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LLILLIZIL() * 2.0f) / 100.0d);
            audio.setMusicVolume((((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LJL() * 2.0f) / 100.0d);
        } else {
            if (((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LJJZZI() != null) {
                d = 1.0d;
            } else {
                d = 0.0d;
            }
            audio.setMusicVolume(d);
        }
        String strLIZ = C722610SGa.LIZ(((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LJJZ());
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getMusicId(...)");
        audio.setAutoLoadMusicId(strLIZ);
        audio.setMusicStart(((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LJJZZIII());
        ImportModel importModel = ((LegacyImagesDraftRestorer) aLambdaS241S0300000_18.l2).LIZ.LIZIZ.LJJIJ().getImport();
        if (importModel != null && (imageBeatModel = importModel.getImageBeatModel()) != null) {
            iValueOf = Integer.valueOf(imageBeatModel.getImageBeatState());
        } else {
            iValueOf = 0;
        }
        audio.setBeatModeState(iValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        String str = ((CutResultData) aLambdaS241S0300000_18.l0).a;
        Intrinsics.checkNotNull(str);
        clip.setFileUri(str);
        String str2 = ((CutResultData) aLambdaS241S0300000_18.l0).a;
        Intrinsics.checkNotNull(str2);
        clip.setFileUrl(str2);
        clip.setOriginWidth(((Number) ((Pair) aLambdaS241S0300000_18.l1).getFirst()).intValue());
        clip.setOriginHeight(((Number) ((Pair) aLambdaS241S0300000_18.l1).getSecond()).intValue());
        clip.setType(InfiniResourceMode.VIDEO);
        VEUtils.VEVideoFileInfo vEVideoFileInfo = (VEUtils.VEVideoFileInfo) aLambdaS241S0300000_18.l2;
        if (vEVideoFileInfo != null) {
            clip.setDuration(vEVideoFileInfo.duration);
            clip.setEndTime(clip.getDuration());
            clip.setOriginRotation(vEVideoFileInfo.rotation);
            clip.setOriginBitrate(vEVideoFileInfo.bitrate);
            clip.setOriginFps(vEVideoFileInfo.fps);
            clip.setOriginCodeId(vEVideoFileInfo.codec);
            clip.setOriginColorSpace(String.valueOf(vEVideoFileInfo.Color_Space));
            clip.setHDR(vEVideoFileInfo.bHDR);
            clip.setLivePhoto(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PublishModel publishModel = ((OldPublishPerformanceTea) aLambdaS241S0300000_18.l2).LJII;
        C745140T4r c745140T4r = null;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        creativeMobEvent.appendParam("shoot_way", publishModel.getShootWay());
        PublishModel publishModel2 = ((OldPublishPerformanceTea) aLambdaS241S0300000_18.l2).LJII;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel2 = null;
        }
        if (publishModel2.isRetry()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("retry_publish", str);
        OldPublishPerformanceTea oldPublishPerformanceTea = (OldPublishPerformanceTea) aLambdaS241S0300000_18.l2;
        Object obj2 = aLambdaS241S0300000_18.l1;
        oldPublishPerformanceTea.getClass();
        creativeMobEvent.appendParam("publish_step", OldPublishPerformanceTea.LJFF(obj2));
        AbstractC745160T4t abstractC745160T4t = (AbstractC745160T4t) aLambdaS241S0300000_18.l0;
        if (abstractC745160T4t instanceof C745180T4v) {
            creativeMobEvent.appendParam("error_code", -39993);
        } else if (abstractC745160T4t instanceof C745170T4u) {
            C745170T4u c745170T4u = (C745170T4u) abstractC745160T4t;
            creativeMobEvent.appendParam("error_code", c745170T4u.LIZ.getCode());
            creativeMobEvent.appendParam("cancel_node_name", c745170T4u.LIZ.getNodeTag().toString());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C745140T4r c745140T4r2 = ((OldPublishPerformanceTea) aLambdaS241S0300000_18.l2).LJI;
        if (c745140T4r2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
        } else {
            c745140T4r = c745140T4r2;
        }
        creativeMobEvent.appendParam("publish_id", c745140T4r.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String str;
        String string;
        UploadVideoConfig uploadVideoConfig;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PublishModel publishModel = ((OldPublishPerformanceTea) aLambdaS241S0300000_18.l2).LJII;
        InterfaceC744940T3x interfaceC744940T3x = null;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        creativeMobEvent.appendParam("shoot_way", publishModel.getShootWay());
        PublishModel publishModel2 = ((OldPublishPerformanceTea) aLambdaS241S0300000_18.l2).LJII;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel2 = null;
        }
        if (publishModel2.isRetry()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("retry_publish", str);
        OldPublishPerformanceTea oldPublishPerformanceTea = (OldPublishPerformanceTea) aLambdaS241S0300000_18.l2;
        Object obj2 = aLambdaS241S0300000_18.l1;
        oldPublishPerformanceTea.getClass();
        creativeMobEvent.appendParam("publish_step", OldPublishPerformanceTea.LJFF(obj2));
        C745140T4r c745140T4r = ((OldPublishPerformanceTea) aLambdaS241S0300000_18.l2).LJI;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        creativeMobEvent.appendParam("publish_id", c745140T4r.LIZ);
        Object obj3 = aLambdaS241S0300000_18.l1;
        OldPublishPerformanceTea oldPublishPerformanceTea2 = (OldPublishPerformanceTea) aLambdaS241S0300000_18.l2;
        Object obj4 = aLambdaS241S0300000_18.l0;
        if (obj3 == PublishNodeTag.COMPILE) {
            InterfaceC744940T3x interfaceC744940T3x2 = oldPublishPerformanceTea2.LJ;
            if (interfaceC744940T3x2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            } else {
                interfaceC744940T3x = interfaceC744940T3x2;
            }
            creativeMobEvent.appendParam("video_editor_type", interfaceC744940T3x.kp());
        } else if (obj3 == PublishNodeTag.AUTH_KEY) {
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.model.VideoCreation");
            VideoCreation videoCreation = (VideoCreation) obj4;
            if (!(videoCreation instanceof UploadAuthKeyConfig) || (uploadVideoConfig = ((UploadAuthKeyConfig) videoCreation).a) == null || (string = uploadVideoConfig.toString()) == null) {
                string = "";
            }
            creativeMobEvent.appendParam("auth_key", string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        NativeTextJumper nativeTextJumper = new NativeTextJumper();
        Context contextLJFF = C2274291DtI.LJFF((RecordTextInputUIComponent) aLambdaS241S0300000_18.l2);
        String localPath = ((NativeTextTemplateModel) aLambdaS241S0300000_18.l1).getLocalPath();
        Intrinsics.checkNotNull(localPath);
        ShortVideoContext shortVideoContext = ((RecordTextInputUIComponent) aLambdaS241S0300000_18.l2).getShortVideoContext();
        NativeTextContentData nativeTextContentData = (NativeTextContentData) aLambdaS241S0300000_18.l0;
        float f = ((RecordTextInputUIComponent) aLambdaS241S0300000_18.l2).getState().LJJII;
        RecordTextInputUIComponent recordTextInputUIComponent = (RecordTextInputUIComponent) aLambdaS241S0300000_18.l2;
        NativeTextTemplateModel nativeTextTemplateModel = (NativeTextTemplateModel) aLambdaS241S0300000_18.l1;
        recordTextInputUIComponent.getClass();
        Intrinsics.checkNotNullParameter(nativeTextTemplateModel, "<this>");
        NativeTextTemplate nativeTextTemplate = new NativeTextTemplate();
        nativeTextTemplate.setHeight(nativeTextTemplateModel.getHeight());
        nativeTextTemplate.setWidth(nativeTextTemplateModel.getWidth());
        nativeTextTemplate.setImageUri(nativeTextTemplateModel.getImageUri());
        nativeTextTemplate.setLocalPath(nativeTextTemplateModel.getLocalPath());
        nativeTextTemplate.setText(nativeTextTemplateModel.getText());
        nativeTextTemplate.setTemplateId(nativeTextTemplateModel.getTemplateId());
        nativeTextTemplate.setPaddingBottom(nativeTextTemplateModel.getPaddingBottom());
        nativeTextTemplate.setPaddingLeft(nativeTextTemplateModel.getPaddingLeft());
        nativeTextTemplate.setPaddingRight(nativeTextTemplateModel.getPaddingRight());
        nativeTextTemplate.setPaddingTop(nativeTextTemplateModel.getPaddingTop());
        String name = nativeTextTemplateModel.getName();
        if (name == null) {
            name = "";
        }
        nativeTextTemplate.setName(name);
        NativeTextJumper.LIZ(nativeTextJumper, contextLJFF, localPath, bitmap, shortVideoContext, new C760480Tlb(nativeTextContentData, f, nativeTextTemplate));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        final AbstractActivityC765790TuA abstractActivityC765790TuA = (AbstractActivityC765790TuA) aLambdaS241S0300000_18.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(ICoverEditData.class, null, new AbstractC716790RxK<ICoverEditData>() { // from class: X.0TvX
            @Override // X.AbstractC716790RxK
            public final ICoverEditData LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC765790TuA.l;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final AbstractActivityC765790TuA abstractActivityC765790TuA2 = (AbstractActivityC765790TuA) aLambdaS241S0300000_18.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(NCChooseEditActivityParams.class, null, new AbstractC716790RxK<NCChooseEditActivityParams>() { // from class: X.0TvW
            @Override // X.AbstractC716790RxK
            public final NCChooseEditActivityParams LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC765790TuA2.B4();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final AbstractActivityC765790TuA abstractActivityC765790TuA3 = (AbstractActivityC765790TuA) aLambdaS241S0300000_18.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C763960TrD.class, null, new AbstractC716790RxK<C763960TrD>() { // from class: X.0TvZ
            @Override // X.AbstractC716790RxK
            public final C763960TrD LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC765790TuA3.k;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final FrameLayout frameLayout = (FrameLayout) aLambdaS241S0300000_18.l1;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(FrameLayout.class, null, new AbstractC716790RxK<FrameLayout>() { // from class: X.0Tvd
            @Override // X.AbstractC716790RxK
            public final FrameLayout LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return frameLayout;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final AbstractActivityC765790TuA abstractActivityC765790TuA4 = (AbstractActivityC765790TuA) aLambdaS241S0300000_18.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(AbstractC765770Tu8.class, null, new AbstractC716790RxK<AbstractC765770Tu8>() { // from class: X.0TvY
            @Override // X.AbstractC716790RxK
            public final AbstractC765770Tu8 LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC765790TuA4.v4();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final NewCoverMob newCoverMob = (NewCoverMob) aLambdaS241S0300000_18.l0;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(NewCoverMob.class, null, new AbstractC716790RxK<NewCoverMob>() { // from class: X.0RtD
            @Override // X.AbstractC716790RxK
            public final NewCoverMob LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return newCoverMob;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final AbstractActivityC765790TuA abstractActivityC765790TuA5 = (AbstractActivityC765790TuA) aLambdaS241S0300000_18.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(MutableSharedFlow.class, null, new AbstractC716790RxK<MutableSharedFlow<AbstractC765740Tu5>>() { // from class: X.0TvN
            @Override // X.AbstractC716790RxK
            public final MutableSharedFlow<AbstractC765740Tu5> LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC765790TuA5.j;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        final AbstractActivityC765790TuA abstractActivityC765790TuA6 = (AbstractActivityC765790TuA) aLambdaS241S0300000_18.l2;
        Intrinsics.checkNotNullExpressionValue(data.LIZLLL(C765800TuB.class, null, new AbstractC716790RxK<C765800TuB>() { // from class: X.0Tva
            @Override // X.AbstractC716790RxK
            public final C765800TuB LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return abstractActivityC765790TuA6.f2292m;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        String coverUrl;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReeditVideoDownloadComponent >>> downloadCoverIfNeed >>> cover bitmap width: ");
            sb.append(bitmap.getWidth());
            sb.append(" height: ");
            sb.append(bitmap.getHeight());
            C739860StR.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(((ReeditVideoDownloadComponent) aLambdaS241S0300000_18.l2).t0().a.getCreationId()));
            sb2.append("reedit_cover_");
            sb2.append(System.currentTimeMillis());
            sb2.append(".png");
            String strRelease = StringBuilderCache.release(sb2);
            C540660L2f.LJII(80, Bitmap.CompressFormat.PNG, bitmap, C1898770zOy.LIZ(strRelease, false));
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) aLambdaS241S0300000_18.l0).getEditorData().getPackData());
            if (infiniPackData != null) {
                infiniPackData.setCoverUrl(strRelease);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ReeditVideoDownloadComponent >>> downloadCoverIfNeed >>> cover url = ");
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) aLambdaS241S0300000_18.l0).getEditorData().getPackData());
            String uuid = null;
            if (infiniPackData2 != null) {
                coverUrl = infiniPackData2.getCoverUrl();
            } else {
                coverUrl = null;
            }
            sb3.append(coverUrl);
            sb3.append(",uuid = ");
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) aLambdaS241S0300000_18.l0).getEditorData().getPackData());
            if (infiniPackData3 != null) {
                uuid = infiniPackData3.getUuid();
            }
            sb3.append(uuid);
            C739860StR.LIZ(StringBuilderCache.release(sb3));
            ((Function0) aLambdaS241S0300000_18.l1).invoke();
        } else {
            ((Function0) aLambdaS241S0300000_18.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        boolean z;
        Object objCreateFailure;
        AwemeDraft updatedDraft = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(updatedDraft, "updatedDraft");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1793080weV c1793080weV = (C1793080weV) aLambdaS241S0300000_18.l0;
        if (c1793080weV != null && c1793080weV.LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        String strLIZIZ = updatedDraft.LIZIZ();
        C426560GhH c426560GhH = (C426560GhH) aLambdaS241S0300000_18.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftDatabaseService [queryVisibleDraft]: check need insert meta info: ");
        sb.append(z);
        sb.append(", primaryKey: ");
        sb.append(strLIZIZ);
        c426560GhH.LIZJ(StringBuilderCache.release(sb));
        if (z) {
            DraftDatabaseService draftDatabaseService = (DraftDatabaseService) aLambdaS241S0300000_18.l2;
            C426560GhH c426560GhH2 = (C426560GhH) aLambdaS241S0300000_18.l1;
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DraftDatabaseService [queryVisibleDraft]: before insert meta info ");
                sb2.append(strLIZIZ);
                c426560GhH2.LIZJ(StringBuilderCache.release(sb2));
                draftDatabaseService.LIZIZ(new ALambdaS143S1100000_18(updatedDraft, strLIZIZ, 33));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DraftDatabaseService [queryVisibleDraft]: after insert meta info ");
                sb3.append(strLIZIZ);
                sb3.append(", cost = ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                c426560GhH2.LIZJ(StringBuilderCache.release(sb3));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.DraftDatabaseService$queryVisibleDraft$queryTask$1$draft$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            C426560GhH c426560GhH3 = (C426560GhH) aLambdaS241S0300000_18.l1;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                c426560GhH3.LIZJ("DraftDatabaseService [queryVisibleDraft]: failure: brief_update_on_query");
                DraftMobUtils.LJ("brief_update_on_query", thM1869exceptionOrNullimpl, updatedDraft);
            }
            C1793080weV c1793080weV2 = (C1793080weV) aLambdaS241S0300000_18.l0;
            if (c1793080weV2 != null) {
                c1793080weV2.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        int iIntValue;
        int iIntValue2;
        String newFilePath = (String) obj;
        Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS194S1100000_18((AIImageExpandUIComponent) aLambdaS241S0300000_18.l2, newFilePath, 9));
        com.bytedance.ies.cutsame.util.VEUtils.LIZ.getClass();
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(newFilePath);
        if (videoFileInfo == null || (iIntValue = videoFileInfo.width) <= 0) {
            iIntValue = ((Number) ((Pair) aLambdaS241S0300000_18.l1).getFirst()).intValue();
        }
        if (videoFileInfo == null || (iIntValue2 = videoFileInfo.height) <= 0) {
            iIntValue2 = ((Number) ((Pair) aLambdaS241S0300000_18.l1).getSecond()).intValue();
        }
        ClipComposer clipComposer = new ClipComposer();
        AIImageExpandUIComponent aIImageExpandUIComponent = (AIImageExpandUIComponent) aLambdaS241S0300000_18.l2;
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) aLambdaS241S0300000_18.l0;
        clipComposer.setFileUrl(newFilePath);
        clipComposer.setFileUri(newFilePath);
        clipComposer.setOriginRotation(0);
        int i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        clipComposer.setDuration(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (CreationReviewerExtKt.LLZZLLIL(aIImageExpandUIComponent.getCreationData())) {
            i = 5000;
        }
        clipComposer.setEndTime(i);
        clipComposer.setType(InfiniResourceMode.IMAGE);
        clipComposer.setOriginWidth(iIntValue);
        clipComposer.setOriginHeight(iIntValue2);
        clipComposer.setLivePhoto(infiniClipOriginalData.getLivePhoto());
        clipComposer.setFrom(infiniClipOriginalData.getFrom());
        return clipComposer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C1G59.LIZJ(C761330Tmy.LIZIZ, "bmp success");
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStoryPublishService().getClass();
        FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
        int[] iArrLJII = C2255171D8m.LIZ.LJII(((C503050JhM) obj).LIZ, false);
        InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent = (InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2;
        ArrayList arrayList = new ArrayList(iArrLJII.length);
        for (int i : iArrLJII) {
            float[] fArr = new float[3];
            Color.colorToHSV(i, fArr);
            infiniCanvasBackgroundComponent.getClass();
            if (fArr[2] > 0.8f || fArr[1] <= 0.0f) {
                float f = fArr[1];
                if (f == 0.0f) {
                    fArr[2] = 0.5f;
                } else if (f > 0.0f) {
                    fArr[1] = f + 0.3f;
                    fArr[2] = 0.8f;
                }
            }
            fArr[1] = Math.min(fArr[1], 0.6f);
            fArr[2] = Math.min(fArr[2], 0.4f);
            arrayList.add(Integer.valueOf(Color.HSVToColor(fArr)));
        }
        InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent2 = (InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2;
        int iIntValue = ((Number) arrayList.get(0)).intValue();
        int iIntValue2 = ((Number) arrayList.get(1)).intValue();
        infiniCanvasBackgroundComponent2.getClass();
        List listU0 = InfiniCanvasBackgroundComponent.u0(iIntValue, iIntValue2, false);
        ((InfiniCanvasBackgroundComponent) aLambdaS241S0300000_18.l2).d.put((InterfaceC741680SwN) aLambdaS241S0300000_18.l0, Boolean.FALSE);
        ((Function1) aLambdaS241S0300000_18.l1).invoke(listU0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0SM6 c0sm6 = (C0SM6) it;
        if (((Pair) aLambdaS241S0300000_18.l1).getFirst() == SlotEditEnterType.MEMORIES_THEME_VIDEO) {
            int i = C769130TzY.LIZ[((SlotEditEvent) ((Pair) aLambdaS241S0300000_18.l1).getSecond()).ordinal()];
            String mvId = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                CreationData creationData = ((MemoriesEditComponent) aLambdaS241S0300000_18.l2).getCreationData();
                                Context context = C2274291DtI.LJFF((MemoriesEditComponent) aLambdaS241S0300000_18.l2);
                                CKGenericTemplateModel cKGenericTemplateModelO91 = ((InterfaceC771270U7e) aLambdaS241S0300000_18.l0).O91();
                                if (cKGenericTemplateModelO91 != null) {
                                    mvId = cKGenericTemplateModelO91.getTemplate_id();
                                }
                                boolean zTh = c0sm6.Th();
                                Intrinsics.checkNotNullParameter(creationData, "creationData");
                                Intrinsics.checkNotNullParameter(context, "context");
                                CreativeMonitorExperiment.LJII("cancel_memory_edit_popup_show", new ALambdaS18S1210000_52(creationData, context, zTh, mvId, 4));
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            CreationData creationData2 = ((MemoriesEditComponent) aLambdaS241S0300000_18.l2).getCreationData();
                            Context context2 = C2274291DtI.LJFF((MemoriesEditComponent) aLambdaS241S0300000_18.l2);
                            CKGenericTemplateModel cKGenericTemplateModelO912 = ((InterfaceC771270U7e) aLambdaS241S0300000_18.l0).O91();
                            if (cKGenericTemplateModelO912 != null) {
                                mvId = cKGenericTemplateModelO912.getTemplate_id();
                            }
                            boolean zTh2 = c0sm6.Th();
                            Intrinsics.checkNotNullParameter(creationData2, "creationData");
                            Intrinsics.checkNotNullParameter(context2, "context");
                            CreativeMonitorExperiment.LJII("cancel_memory_edit_popup_click", new ALambdaS18S1210000_52(creationData2, context2, zTh2, mvId, 3));
                        }
                    } else {
                        CreationData creationData3 = ((MemoriesEditComponent) aLambdaS241S0300000_18.l2).getCreationData();
                        Context context3 = C2274291DtI.LJFF((MemoriesEditComponent) aLambdaS241S0300000_18.l2);
                        CKGenericTemplateModel cKGenericTemplateModelO913 = ((InterfaceC771270U7e) aLambdaS241S0300000_18.l0).O91();
                        if (cKGenericTemplateModelO913 != null) {
                            mvId = cKGenericTemplateModelO913.getTemplate_id();
                        }
                        boolean zTh3 = c0sm6.Th();
                        Intrinsics.checkNotNullParameter(creationData3, "creationData");
                        Intrinsics.checkNotNullParameter(context3, "context");
                        CreativeMonitorExperiment.LJII("cancel_memory_edit_popup_click", new ALambdaS18S1210000_52(creationData3, context3, zTh3, mvId, 2));
                    }
                } else {
                    CreationData creationData4 = ((MemoriesEditComponent) aLambdaS241S0300000_18.l2).getCreationData();
                    Context context4 = C2274291DtI.LJFF((MemoriesEditComponent) aLambdaS241S0300000_18.l2);
                    CKGenericTemplateModel cKGenericTemplateModelO914 = ((InterfaceC771270U7e) aLambdaS241S0300000_18.l0).O91();
                    if (cKGenericTemplateModelO914 != null) {
                        mvId = cKGenericTemplateModelO914.getTemplate_id();
                    }
                    boolean zTh4 = c0sm6.Th();
                    Intrinsics.checkNotNullParameter(creationData4, "creationData");
                    Intrinsics.checkNotNullParameter(context4, "context");
                    CreativeMonitorExperiment.LJII("cancel_memory_edit_page", new ALambdaS18S1210000_52(creationData4, context4, zTh4, mvId, 0));
                }
            } else {
                CreationData creationData5 = ((MemoriesEditComponent) aLambdaS241S0300000_18.l2).getCreationData();
                Context context5 = C2274291DtI.LJFF((MemoriesEditComponent) aLambdaS241S0300000_18.l2);
                PixelPlasticModel pixelPlasticModel = ((MemoriesEditComponent) aLambdaS241S0300000_18.l2).getCreationData().getPixelPlasticModel();
                if (pixelPlasticModel != null) {
                    mvId = pixelPlasticModel.getMvId();
                }
                boolean zLIZIZ = ToolThemeVideoSupportTemplate.LIZIZ();
                Intrinsics.checkNotNullParameter(creationData5, "creationData");
                Intrinsics.checkNotNullParameter(context5, "context");
                CreativeMonitorExperiment.LJII("enter_memory_edit_page", new ALambdaS18S1210000_52(creationData5, context5, zLIZIZ, mvId, 6));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        int i;
        int i2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel model = (VideoPublishEditModel) aLambdaS241S0300000_18.l1;
        Intrinsics.checkNotNullParameter(model, "model");
        creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", model.getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", model.getEditReportModel().getContentType());
        creativeMobEvent.appendParam("enter_from", ((VideoPublishEditModel) aLambdaS241S0300000_18.l1).getEditReportModel().getShootEnterFrom());
        int i3 = 0;
        creativeMobEvent.appendParam("is_infini", 0);
        ImageOriginInfo imageOriginInfo = ((ImageQualityInfo) aLambdaS241S0300000_18.l2).getImageOriginInfo();
        if (imageOriginInfo != null) {
            creativeMobEvent.appendParam("origin_width", imageOriginInfo.getSourceWidth());
            creativeMobEvent.appendParam("origin_height", imageOriginInfo.getSourceHeight());
            creativeMobEvent.appendParam("origin_fileSize", imageOriginInfo.getSourceFileSize());
            creativeMobEvent.appendParam("origin_degree", imageOriginInfo.getSourceDegree());
            creativeMobEvent.appendParam("origin_encode_type", imageOriginInfo.getSourceEncodeType());
            creativeMobEvent.appendParam("origin_color_space", imageOriginInfo.getSourceColorSpace());
        }
        ImagePublishInfo imagePublishInfo = ((ImageQualityInfo) aLambdaS241S0300000_18.l2).getImagePublishInfo();
        if (imagePublishInfo != null) {
            creativeMobEvent.appendParam("encode_width", imagePublishInfo.getWidth());
            creativeMobEvent.appendParam("encode_height", imagePublishInfo.getHeight());
            creativeMobEvent.appendParam("encode_fileSize", imagePublishInfo.getFileSize());
            creativeMobEvent.appendParam("encode_type", imagePublishInfo.getEncodeType());
            creativeMobEvent.appendParam("encode_image_quality", imagePublishInfo.getEncodeQuality());
            creativeMobEvent.appendParam("encode_isreencode", imagePublishInfo.getIsreencode());
            creativeMobEvent.appendParam("encode_color_space", imagePublishInfo.getEncodeColorSpace());
        }
        ImageAdjustInfo imageAdjustInfo = ((ImageEditBean) aLambdaS241S0300000_18.l0).getImageAdjustInfo();
        if (imageAdjustInfo != null && !imageAdjustInfo.isInit()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("use_crop", i);
        if (((ImageEditBean) aLambdaS241S0300000_18.l0).getImageTemplateInfo() != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        creativeMobEvent.appendParam("use_cover_template", i2);
        if (((ImageEditBean) aLambdaS241S0300000_18.l0).hasCropped() || ((ImageEditBean) aLambdaS241S0300000_18.l0).hasStickers() || ((ImageEditBean) aLambdaS241S0300000_18.l0).getFilterInfo().getFilterId().length() > 0 || ((VideoPublishEditModel) aLambdaS241S0300000_18.l1).autoEnhanceOn) {
            i3 = 1;
        }
        creativeMobEvent.appendParam("is_edit", i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$137(kotlin.jvm.internal.ALambdaS241S0300000_18 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS241S0300000_18.invoke$137(kotlin.jvm.internal.ALambdaS241S0300000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS241S0300000_18 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS241S0300000_18.invoke$16(kotlin.jvm.internal.ALambdaS241S0300000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) throws UnsupportedBranchException {
        String str;
        String str2;
        String enterMethodAlbum;
        String str3;
        String str4;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PageApi.PageType pageType = (PageApi.PageType) aLambdaS241S0300000_18.l1;
        PageApi.PageType pageType2 = PageApi.PageType.PUBLISH_PAGE;
        if (pageType == pageType2) {
            str = "video_post_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret()) {
            str2 = "private";
        } else {
            str2 = "public";
        }
        creativeMobEvent.appendParam("account_type", str2);
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS241S0300000_18.l2).getMobData().getContentType());
        creativeMobEvent.appendParam("shoot_way", ((PublishData) aLambdaS241S0300000_18.l2).getMobData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("group_id", C718210Rzc.LIZ((PublishData) aLambdaS241S0300000_18.l2).getEditContextModel().getOriginalGroupId());
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLI(C718210Rzc.LIZ((PublishData) aLambdaS241S0300000_18.l2)));
        creativeMobEvent.appendParam("enter_type", "direct_click");
        if (((PublishData) aLambdaS241S0300000_18.l2).getMobData().getEditReportModel().getEnterMethod().length() > 0) {
            enterMethodAlbum = ((PublishData) aLambdaS241S0300000_18.l2).getMobData().getEditReportModel().getEnterMethod();
        } else if (((PublishData) aLambdaS241S0300000_18.l2).getMobData().getEditReportModel().getEnterMethodAlbum().length() > 0) {
            enterMethodAlbum = ((PublishData) aLambdaS241S0300000_18.l2).getMobData().getEditReportModel().getEnterMethodAlbum();
        } else {
            enterMethodAlbum = "shoot_icon";
        }
        creativeMobEvent.appendParam("enter_method", enterMethodAlbum);
        creativeMobEvent.appendParam("creation_id", ((PublishData) aLambdaS241S0300000_18.l2).getCreationId());
        boolean zIsFromDraft = ((PublishData) aLambdaS241S0300000_18.l2).getFromData().isFromDraft();
        String str5 = ProfileManager.VERSION;
        if (!zIsFromDraft) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_draft", str3);
        creativeMobEvent.appendParam("draft_id", String.valueOf(((PublishData) aLambdaS241S0300000_18.l2).getMobData().getEditReportModel().getDraftId()));
        if (C0T54.LJ((PublishData) aLambdaS241S0300000_18.l2)) {
            if (((PageApi.PageType) aLambdaS241S0300000_18.l1) == pageType2) {
                if (((FuncNoticeType) aLambdaS241S0300000_18.l0) == FuncNoticeType.PAYMENT) {
                    str4 = "paid_open";
                } else {
                    str4 = "null";
                }
                creativeMobEvent.appendParam("is_leadshow", str4);
            }
        } else {
            PublishData publishData = (PublishData) aLambdaS241S0300000_18.l2;
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    if (!CreationReviewerExtKt.LLLLZLLIL(((CreationDataPublishData) publishData).getCreationData())) {
                        str5 = "0";
                    }
                    creativeMobEvent.appendParam("is_note", str5);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                ((EditModelPublishData) publishData).getEditModel();
                throw new UnsupportedBranchException();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0043, code lost:
    
        if (r1 != false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d A[PHI: r12
      0x004d: PHI (r12v9 java.lang.String) = (r12v18 java.lang.String), (r12v19 java.lang.String) binds: [B:8:0x004b, B:6:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$51(kotlin.jvm.internal.ALambdaS241S0300000_18 r16, java.lang.Object r17) throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException, org.json.JSONException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS241S0300000_18.invoke$51(kotlin.jvm.internal.ALambdaS241S0300000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, android.database.Cursor] */
    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        C426560GhH c426560GhH;
        StringBuilder sb;
        SQLiteDatabase readDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(readDB, "$this$readDB");
        try {
            ((C426560GhH) aLambdaS241S0300000_18.l2).LIZJ("start query legacy draft count");
            T tValueOf = 0;
            ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element = readDB.rawQuery("SELECT count(*) FROM local_draft WHERE user_id = '" + C751210TSa.LJIIJJI() + "' AND meta_info IS NULL", null);
            ((C426560GhH) aLambdaS241S0300000_18.l2).LIZJ("query done");
            Cursor cursor = (Cursor) ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
            if (cursor != null && cursor.moveToFirst()) {
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS241S0300000_18.l0;
                Cursor cursor2 = (Cursor) ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
                if (cursor2 != null) {
                    tValueOf = Integer.valueOf(cursor2.getInt(0));
                }
                objectRef.element = tValueOf;
                Integer num = (Integer) ((Ref.ObjectRef) aLambdaS241S0300000_18.l0).element;
                if (num != null && num.intValue() == 0) {
                    DraftDatabaseService.LIZJ.setValue(false);
                }
            }
            Cursor cursor3 = (Cursor) ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
            if (cursor3 != null) {
                cursor3.close();
            }
            c426560GhH = (C426560GhH) aLambdaS241S0300000_18.l2;
            sb = new StringBuilder("LegacyDraftCount = ");
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.DraftDatabaseService$queryLegacyDraftCount$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C751210TSa.LJIJ(th);
                ((C426560GhH) aLambdaS241S0300000_18.l2).LIZIZ(th.getMessage());
                ((Ref.ObjectRef) aLambdaS241S0300000_18.l0).element = -1;
                Cursor cursor4 = (Cursor) ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
                if (cursor4 != null) {
                    cursor4.close();
                }
                c426560GhH = (C426560GhH) aLambdaS241S0300000_18.l2;
                sb = new StringBuilder("LegacyDraftCount = ");
            } catch (Throwable th2) {
                Cursor cursor5 = (Cursor) ((Ref.ObjectRef) aLambdaS241S0300000_18.l1).element;
                if (cursor5 != null) {
                    cursor5.close();
                }
                ((C426560GhH) aLambdaS241S0300000_18.l2).LIZ("LegacyDraftCount = " + ((Ref.ObjectRef) aLambdaS241S0300000_18.l0).element);
                throw th2;
            }
        }
        sb.append(((Ref.ObjectRef) aLambdaS241S0300000_18.l0).element);
        c426560GhH.LIZ(sb.toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS241S0300000_18 aLambdaS241S0300000_18, Object obj) {
        AlsComponentBuilder attach = (AlsComponentBuilder) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        InfiniBottomBarGroupComponent infiniBottomBarGroupComponent = (InfiniBottomBarGroupComponent) aLambdaS241S0300000_18.l2;
        if (((InterfaceC729650Scy) infiniBottomBarGroupComponent.k.getValue(infiniBottomBarGroupComponent, InfiniBottomBarGroupComponent.v[1])).RU()) {
            Visibility visibility = Visibility.HIDE;
            AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS241S0300000_18.l0;
            AttachOption attachOption = AttachOption.IMMEDIATE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register slotUIComponent ");
            sb.append(InfiniCustomBottomBarComponent.class.getName());
            sb.append(" api ");
            sb.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            attach.LIZ.LIZIZ(null, attachOption, null, C0TSE.class, InfiniCustomBottomBarComponent.class, C678370QcS.class, R.id.koz, visibility, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts, 285));
        } else if (CreationReviewerExtKt.j0(((InfiniBottomBarGroupComponent) aLambdaS241S0300000_18.l2).l)) {
            Visibility visibility2 = Visibility.HIDE;
            AbstractC2274651Dts abstractC2274651Dts2 = (AbstractC2274651Dts) aLambdaS241S0300000_18.l0;
            AttachOption attachOption2 = AttachOption.IMMEDIATE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register slotUIComponent ");
            sb2.append(InfiniMomentStyleBottomBarComponent.class.getName());
            sb2.append(" api ");
            sb2.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            attach.LIZ.LIZIZ(null, attachOption2, null, C0TSE.class, InfiniMomentStyleBottomBarComponent.class, C1396460mKn.class, R.id.koz, visibility2, new ALambdaS241S0300000_18(new C0GW1(), attach, abstractC2274651Dts2, 63));
        } else if (CreationReviewerExtKt.i(((InfiniBottomBarGroupComponent) aLambdaS241S0300000_18.l2).l)) {
            Visibility visibility3 = Visibility.HIDE;
            AbstractC2274651Dts abstractC2274651Dts3 = (AbstractC2274651Dts) aLambdaS241S0300000_18.l0;
            AttachOption attachOption3 = AttachOption.IMMEDIATE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("register slotUIComponent ");
            sb3.append(InfiniSkipEditBottomBarComponent.class.getName());
            sb3.append(" api ");
            sb3.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
            attach.LIZ.LIZIZ(null, attachOption3, null, C0TSE.class, InfiniSkipEditBottomBarComponent.class, C1400705Tm.class, R.id.koz, visibility3, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts3, 286));
        } else if (CreationReviewerExtKt.LLLZ(((InfiniBottomBarGroupComponent) aLambdaS241S0300000_18.l2).l)) {
            Visibility visibility4 = Visibility.HIDE;
            AbstractC2274651Dts abstractC2274651Dts4 = (AbstractC2274651Dts) aLambdaS241S0300000_18.l0;
            AttachOption attachOption4 = AttachOption.IMMEDIATE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("register slotUIComponent ");
            sb4.append(InfiniNoteBottomBarComponent.class.getName());
            sb4.append(" api ");
            sb4.append(C0TSE.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb4));
            attach.LIZ.LIZIZ(null, attachOption4, null, C0TSE.class, InfiniNoteBottomBarComponent.class, C1299204vz.class, R.id.koz, visibility4, new ALambdaS239S0300000_16(new C0GW1(), attach, abstractC2274651Dts4, 287));
        } else {
            ((InfiniBottomBarGroupComponent) aLambdaS241S0300000_18.l2).D0("group_bind_qs");
            InterfaceC1386410m4a interfaceC1386410m4aLJ = C763150Tpu.LIZIZ.LJ();
            if (interfaceC1386410m4aLJ != null) {
                interfaceC1386410m4aLJ.LJ(attach, (AbstractC2274651Dts) aLambdaS241S0300000_18.l0);
            }
            Visibility visibility5 = Visibility.SHOW;
            AbstractC2274651Dts abstractC2274651Dts5 = (AbstractC2274651Dts) aLambdaS241S0300000_18.l0;
            AttachOption attachOption5 = AttachOption.IMMEDIATE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("register slotUIComponent ");
            sb5.append(InfiniBottomBarNextComponent.class.getName());
            sb5.append(" api ");
            sb5.append(InterfaceC761650TnU.class.getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb5));
            attach.LIZ.LIZIZ(null, attachOption5, null, InterfaceC761650TnU.class, InfiniBottomBarNextComponent.class, InfiniBottomBarNextScene.class, R.id.ko0, visibility5, new ALambdaS241S0300000_18(new C0GW1(), attach, abstractC2274651Dts5, 64));
            ((ArrayList) aLambdaS241S0300000_18.l1).remove(Integer.valueOf(R.id.ko0));
        }
        ArrayList arrayList = (ArrayList) aLambdaS241S0300000_18.l1;
        AbstractC2274651Dts abstractC2274651Dts6 = (AbstractC2274651Dts) aLambdaS241S0300000_18.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View viewFindViewById = abstractC2274651Dts6.findViewById(((Number) it.next()).intValue());
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02f7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$110(kotlin.jvm.internal.ALambdaS241S0300000_18 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS241S0300000_18.invoke$110(kotlin.jvm.internal.ALambdaS241S0300000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS241S0300000_18 r15, java.lang.Object r16) throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS241S0300000_18.invoke$37(kotlin.jvm.internal.ALambdaS241S0300000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(InterfaceC741680SwN interfaceC741680SwN, InfiniCanvasBackgroundComponent infiniCanvasBackgroundComponent, InterfaceC741680SwN interfaceC741680SwN2, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC741680SwN;
        this.l2 = infiniCanvasBackgroundComponent;
        this.l0 = interfaceC741680SwN2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(List list, List<? extends C1879630yu6> list2, InfiniComposerImportBuilder infiniComposerImportBuilder, C424860GeX c424860GeX) {
        super(1);
        this.$t = c424860GeX;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = infiniComposerImportBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(Pair pair, MemoriesEditComponent memoriesEditComponent, InterfaceC771270U7e interfaceC771270U7e, int i) {
        super(1);
        this.$t = i;
        this.l1 = pair;
        this.l2 = memoriesEditComponent;
        this.l0 = interfaceC771270U7e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(VideoPublishEditModel videoPublishEditModel, ImageQualityInfo imageQualityInfo, ImageEditBean imageEditBean, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.l2 = imageQualityInfo;
        this.l0 = imageEditBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS241S0300000_18(Pair pair, Pair<Integer, Integer> pair2, AIImageExpandUIComponent aIImageExpandUIComponent, InfiniClipOriginalData infiniClipOriginalData) {
        super(1);
        this.$t = infiniClipOriginalData;
        this.l1 = pair;
        this.l2 = pair2;
        this.l0 = aIImageExpandUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(PageApi.PageType pageType, PublishData publishData, FuncNoticeType funcNoticeType, int i) {
        super(1);
        this.$t = i;
        this.l1 = pageType;
        this.l2 = publishData;
        this.l0 = funcNoticeType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(AnchorPermissionChecker anchorPermissionChecker, AnchorTransData anchorTransData, AnchorChecker.ExtraData extraData, int i) {
        super(1);
        this.$t = i;
        this.l2 = anchorPermissionChecker;
        this.l1 = anchorTransData;
        this.l0 = extraData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS241S0300000_18(PreviewScene previewScene, Dialog dialog, TemplateData templateData, int i) {
        super(1);
        this.$t = i;
        this.l2 = previewScene;
        this.l1 = dialog;
        this.l0 = templateData;
    }
}
