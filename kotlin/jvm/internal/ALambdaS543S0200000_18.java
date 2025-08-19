package kotlin.jvm.internal;

import X.AbstractC2401761ItP;
import X.AbstractC704760Rdv;
import X.C0GEE;
import X.C0L9S;
import X.C0R63;
import X.C0R93;
import X.C0S7R;
import X.C0SRG;
import X.C0T42;
import X.C0T7U;
import X.C0T8B;
import X.C0T8H;
import X.C0TDI;
import X.C0TEQ;
import X.C0TGL;
import X.C0TMY;
import X.C0TQG;
import X.C0TQM;
import X.C0TQO;
import X.C0TQS;
import X.C0TQU;
import X.C0TRE;
import X.C0TSQ;
import X.C0TSS;
import X.C0TXF;
import X.C0TZC;
import X.C0TZP;
import X.C0U02;
import X.C0U6A;
import X.C0U6I;
import X.C0U7G;
import X.C0U7Z;
import X.C0U87;
import X.C0UA5;
import X.C0UAC;
import X.C0UCH;
import X.C1264904qS;
import X.C1265004qT;
import X.C1371270lgA;
import X.C1377300lpt;
import X.C1395270mIs;
import X.C1881640yxL;
import X.C1DRD;
import X.C1EKF;
import X.C1FEY;
import X.C1G59;
import X.C1GAI;
import X.C1ICE;
import X.C1ICO;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2402041Itr;
import X.C2402051Its;
import X.C426320Ggt;
import X.C426490GhA;
import X.C427920GjT;
import X.C429090GlM;
import X.C500380Jd3;
import X.C502410JgK;
import X.C545170LJo;
import X.C545560LLb;
import X.C692320Qyx;
import X.C698670RLy;
import X.C704800Rdz;
import X.C707310Ri2;
import X.C714730Ru0;
import X.C718210Rzc;
import X.C723090SHw;
import X.C724850SOq;
import X.C725320SQl;
import X.C731310Sfe;
import X.C745680T6t;
import X.C747490TDs;
import X.C749630TLy;
import X.C750600TPr;
import X.C751390TSs;
import X.C751810TUi;
import X.C751820TUj;
import X.C752040TVf;
import X.C753290Ta0;
import X.C753780Tan;
import X.C754470Tbu;
import X.C754640TcB;
import X.C755800Te3;
import X.C756600TfL;
import X.C757090Tg8;
import X.C758170Ths;
import X.C760360TlP;
import X.C761100Tmb;
import X.C767920Txb;
import X.C769040TzP;
import X.C770330U3o;
import X.C771070U6k;
import X.C771410U7s;
import X.C771420U7t;
import X.C772590UCg;
import X.C970540bFp;
import X.InterfaceC1879230ytS;
import X.InterfaceC428000Gjb;
import X.InterfaceC731390Sfm;
import X.InterfaceC741680SwN;
import X.InterfaceC754030TbC;
import X.InterfaceC754040TbD;
import X.InterfaceC756950Tfu;
import X.InterfaceC768300TyD;
import X.InterfaceC769030TzO;
import X.InterfaceC769300Tzp;
import X.InterfaceC771450U7w;
import Y.ACListenerS545S0100000_18;
import Y.AObjectS352S0200000_18;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.cutsame.util.VEUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.nle.editor_jni.INLEBrushRuntime;
import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEFilterRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSessionDataSourceAdapter;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.INLEMultiEditorMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublicWrapper;
import com.bytedance.ies.nle.mediapublic.nlesession.NLESingleEditorMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.wave.core.DispatchPath;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl;
import com.ss.android.ugc.aweme.download.SaveSettingsKevaService;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.PublishDraftManager;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.photo.jump.InfiniComposerShootPhotoBuilder;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.CoverAutoCutFrameExp;
import com.ss.android.ugc.aweme.property.FixInfiniPlayerOnStartGetPreviewFrameFail;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.RecentUseViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.SaveSettingsChoicePanel;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsPerformanceMobTask;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsUseMobTask;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz.CreationXBizPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.MetadataCacheManagerImpl;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.upload.terminal.WaitClickPublishTimeCounter;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeLoadingDialog;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.mob.InfiniPageMobParamsDelegate;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.EffectTextConfigRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.security.fragment.XBizLocalCheckFragment;
import com.ss.android.ugc.aweme.tools.imagetemplate.SimpleImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.imagetemplate.preview.PreviewScene;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.component.CKTemplateApplyImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.template.TemplateBindOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.CoverSelectorOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.debugtool.ThrottleManager;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.logic.EraseSourceResourceManager;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.GenericTemplateCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.packsclipschange.PacksClipsChangeLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.tools.infini.im.InfiniIMShareComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.InfiniImageTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.business.ImageTemplateFirstFrameComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV2;
import com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.simplepublish.SimplePublishComponent;
import com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbsComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAIEnhanceConfig;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.TrimEditPanelScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiClipLogicStrategy;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropTouchLayer;
import com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.aweme.videoquality.processor.OptimizedRatioOutputSizeStrategy;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityMaterialType;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.aweme.wavepublish.UploadTask;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.CloudCompileManager;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.InfiniCloudCompileManager;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishImageOutputSizeProcessor;
import com.ss.android.ugc.aweme.wavepublish.infini.subtask.VideosUploadSubTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniNormalUploadTask;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MultiMaterialsUploadTosEmptyFixSwitch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditSlideGenericPerfMonitor;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.android.vesdk.VEUtils;
import com.ss.bduploader.BDVideoUploader;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.creative.PublishStageImageSceneParams;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.SourceStageRecordSegmentParams;
import com.ss.ugc.aweme.creative.SourceStageShootLivePhotoParams;
import com.ss.ugc.aweme.creative.SourceStageShootSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityDowngradeParams;
import com.ss.ugc.aweme.creative.VideoQualityMultiToOne;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.SingleEmitter;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class ALambdaS543S0200000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(C426320Ggt c426320Ggt, C426320Ggt<VideoPublishEditModel> c426320Ggt2, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = c426320Ggt;
        this.l0 = c426320Ggt2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C0R93 c0r93, C0T42 c0t42, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0r93;
        this.l0 = c0t42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C0R93 c0r93, CloudCompileManager cloudCompileManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0r93;
        this.l1 = cloudCompileManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C0R93 c0r93, InfiniCloudCompileManager infiniCloudCompileManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0r93;
        this.l1 = infiniCloudCompileManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C0S7R c0s7r, SimpleImageTemplateComponent simpleImageTemplateComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0s7r;
        this.l1 = simpleImageTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C725320SQl c725320SQl, NLEModel nLEModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = c725320SQl;
        this.l0 = nLEModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InterfaceC741680SwN interfaceC741680SwN, EraseSourceResourceManager eraseSourceResourceManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC741680SwN;
        this.l1 = eraseSourceResourceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(C0TDI c0tdi, C0TDI c0tdi2, BasePublishSettingItem<API> basePublishSettingItem) {
        super(0);
        this.$t = basePublishSettingItem;
        this.l0 = c0tdi;
        this.l1 = c0tdi2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C753290Ta0 c753290Ta0, BDVideoUploader bDVideoUploader, int i) {
        super(0);
        this.$t = i;
        this.l1 = c753290Ta0;
        this.l0 = bDVideoUploader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C753780Tan c753780Tan, C0TZP c0tzp, int i) {
        super(0);
        this.$t = i;
        this.l1 = c753780Tan;
        this.l0 = c0tzp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InterfaceC756950Tfu interfaceC756950Tfu, InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC756950Tfu;
        this.l1 = infiniWindowsPreviewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InterfaceC768300TyD interfaceC768300TyD, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC768300TyD;
        this.l1 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C0UAC c0uac, CommonUiState commonUiState, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0uac;
        this.l0 = commonUiState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(C1881640yxL c1881640yxL, InfiniWindowsPreviewApi infiniWindowsPreviewApi, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1881640yxL;
        this.l0 = infiniWindowsPreviewApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(Activity activity, CreateAwemeResponse.AfterPublishAlertTip afterPublishAlertTip, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = afterPublishAlertTip;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(Context context, DialogInterface.OnClickListener onClickListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(Context context, ImagePublishBigCoverContainer imagePublishBigCoverContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = imagePublishBigCoverContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(Context context, Context context2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(Intent intent, InfiniComposer infiniComposer, int i) {
        super(0);
        this.$t = i;
        this.l0 = intent;
        this.l1 = infiniComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(View view, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(FragmentActivity fragmentActivity, SimplePublishComponent simplePublishComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = simplePublishComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(NLEEditor nLEEditor, GenericTemplateUIComponent genericTemplateUIComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEEditor;
        this.l1 = genericTemplateUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(NLEEditor nLEEditor, SlotEditComponent slotEditComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = nLEEditor;
        this.l1 = slotEditComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(ObjectContainer objectContainer, InfiniImageTemplateComponent infiniImageTemplateComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectContainer;
        this.l1 = infiniImageTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(ObjectContainer objectContainer, UnifyEditorTrimPanelComponent unifyEditorTrimPanelComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectContainer;
        this.l1 = unifyEditorTrimPanelComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CheckPointServiceImpl checkPointServiceImpl, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkPointServiceImpl;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(AwemeDraft awemeDraft, DraftPathService draftPathService, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.l1 = draftPathService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(AwemeDraft awemeDraft, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeDraft;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(BaseShortVideoContext baseShortVideoContext, BaseShortVideoContext baseShortVideoContext2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = baseShortVideoContext;
        this.l1 = baseShortVideoContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l1 = createBaseAwemeResponse;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(ShortVideoContext shortVideoContext, InfiniComposerShootPhotoBuilder infiniComposerShootPhotoBuilder, int i) {
        super(0);
        this.$t = i;
        this.l0 = shortVideoContext;
        this.l1 = infiniComposerShootPhotoBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(RecentUseViewModel recentUseViewModel, RecentUseViewModel recentUseViewModel2, List<C1371270lgA> list) {
        super(0);
        this.$t = list;
        this.l1 = recentUseViewModel;
        this.l0 = recentUseViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationData creationData, C0TZC c0tzc, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = c0tzc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationData creationData, InfiniComposer infiniComposer, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationData creationData, CreationXBizPublishComponent creationXBizPublishComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = creationXBizPublishComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(CreationData creationData, CreationData creationData2, List<C761100Tmb> list) {
        super(0);
        this.$t = list;
        this.l0 = creationData;
        this.l1 = creationData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(CreationData creationData, CreationData creationData2, Pair<String, String> pair) {
        super(0);
        this.$t = pair;
        this.l1 = creationData;
        this.l0 = creationData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, CommonItemView commonItemView, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishAdvancedSettingsPanelManager;
        this.l0 = commonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(EndResult endResult, PublishModel publishModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = endResult;
        this.l0 = publishModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(PublishConfigModel publishConfigModel, CloudCompileManager cloudCompileManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishConfigModel;
        this.l1 = cloudCompileManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(PublishConfigModel publishConfigModel, InfiniCloudCompileManager infiniCloudCompileManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishConfigModel;
        this.l1 = infiniCloudCompileManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(TitleSensitivityChecker titleSensitivityChecker, ImagesPublishFragment imagesPublishFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = titleSensitivityChecker;
        this.l1 = imagesPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(PublishData publishData, LoginManager loginManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishData;
        this.l0 = loginManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(PublishData publishData, PublishData publishData2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = publishData;
        this.l1 = publishData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(SaveSettingsChoicePanel saveSettingsChoicePanel, C1264904qS c1264904qS, int i) {
        super(0);
        this.$t = i;
        this.l1 = saveSettingsChoicePanel;
        this.l0 = c1264904qS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(DraftAndPublishComponent draftAndPublishComponent, DraftAndPublishApi.PublishFrom publishFrom, int i) {
        super(0);
        this.$t = i;
        this.l1 = draftAndPublishComponent;
        this.l0 = publishFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(OtherLogicComponent otherLogicComponent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = otherLogicComponent;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(SettingsListV2Component settingsListV2Component, SettingsListV2Component settingsListV2Component2, List<C747490TDs> list) {
        super(0);
        this.$t = list;
        this.l1 = settingsListV2Component;
        this.l0 = settingsListV2Component2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(MetadataCacheManagerImpl metadataCacheManagerImpl, C0TMY c0tmy, int i) {
        super(0);
        this.$t = i;
        this.l1 = metadataCacheManagerImpl;
        this.l0 = c0tmy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(SearchPropMobEvent searchPropMobEvent, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchPropMobEvent;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(EffectTextConfigRestoreHandler effectTextConfigRestoreHandler, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectTextConfigRestoreHandler;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(PreviewScene previewScene, C0S7R c0s7r, int i) {
        super(0);
        this.$t = i;
        this.l1 = previewScene;
        this.l0 = c0s7r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = aDVEditorLegacyLogicComponent;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CKTemplateApplyImpl cKTemplateApplyImpl, C771070U6k c771070U6k, int i) {
        super(0);
        this.$t = i;
        this.l1 = cKTemplateApplyImpl;
        this.l0 = c771070U6k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CKTemplateApplyImpl cKTemplateApplyImpl, C771410U7s c771410U7s, int i) {
        super(0);
        this.$t = i;
        this.l1 = cKTemplateApplyImpl;
        this.l0 = c771410U7s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniMultiNLEHelper infiniMultiNLEHelper, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniMultiNLEHelper;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniWindowsPreviewApi infiniWindowsPreviewApi, InfiniProgressBarApi infiniProgressBarApi, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniWindowsPreviewApi;
        this.l1 = infiniProgressBarApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniWindowsPreviewComponent;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InfiniWindowsPreviewComponent.PlayProgressListener playProgressListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniWindowsPreviewComponent;
        this.l1 = playProgressListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2, Pair<? extends AbstractC2401761ItP, Boolean> pair) {
        super(0);
        this.$t = pair;
        this.l1 = infiniWindowsPreviewComponent;
        this.l0 = infiniWindowsPreviewComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(CoverSelectorOperateUIComponent coverSelectorOperateUIComponent, CoverSelectorOperateUIComponent coverSelectorOperateUIComponent2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = coverSelectorOperateUIComponent;
        this.l0 = coverSelectorOperateUIComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(InfiniSlideLogicComponent infiniSlideLogicComponent, InfiniSlideLogicComponent<C0UA5> infiniSlideLogicComponent2, C714730Ru0 c714730Ru0) {
        super(0);
        this.$t = c714730Ru0;
        this.l1 = infiniSlideLogicComponent;
        this.l0 = infiniSlideLogicComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(GenericTemplateCoreComponent genericTemplateCoreComponent, CKGenericTemplateModel cKGenericTemplateModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplateCoreComponent;
        this.l0 = cKGenericTemplateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(PacksClipsChangeLogicComponent packsClipsChangeLogicComponent, ClipComposer clipComposer, int i) {
        super(0);
        this.$t = i;
        this.l1 = packsClipsChangeLogicComponent;
        this.l0 = clipComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(GenericTemplateUIComponent genericTemplateUIComponent, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplateUIComponent;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniIMShareComponent infiniIMShareComponent, C755800Te3 c755800Te3, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniIMShareComponent;
        this.l0 = c755800Te3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniImageTemplateComponent infiniImageTemplateComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniImageTemplateComponent;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniPixelTemplateComponent infiniPixelTemplateComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniPixelTemplateComponent;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniPixelTemplateComponent infiniPixelTemplateComponent, C0U6A c0u6a, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniPixelTemplateComponent;
        this.l0 = c0u6a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(InfiniPixelTemplateComponent infiniPixelTemplateComponent, InfiniPixelTemplateComponent infiniPixelTemplateComponent2, Pair<? extends InterfaceC741680SwN, C731310Sfe> pair) {
        super(0);
        this.$t = pair;
        this.l1 = infiniPixelTemplateComponent;
        this.l0 = infiniPixelTemplateComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniLivePhotoComponentV2 infiniLivePhotoComponentV2, InfiniPackLivePhotoData infiniPackLivePhotoData, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniLivePhotoComponentV2;
        this.l0 = infiniPackLivePhotoData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniNativeTextEditComponent infiniNativeTextEditComponent, NativeTextTemplateModel nativeTextTemplateModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniNativeTextEditComponent;
        this.l0 = nativeTextTemplateModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(InfiniThumbsComponent infiniThumbsComponent, InfiniThumbsComponent infiniThumbsComponent2, List<C761100Tmb> list) {
        super(0);
        this.$t = list;
        this.l1 = infiniThumbsComponent;
        this.l0 = infiniThumbsComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniThumbsScene infiniThumbsScene, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniThumbsScene;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(UnifyEditorTrimPanelComponent unifyEditorTrimPanelComponent, ObjectContainer objectContainer, int i) {
        super(0);
        this.$t = i;
        this.l1 = unifyEditorTrimPanelComponent;
        this.l0 = objectContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(UnifyEditorCropTouchLayer unifyEditorCropTouchLayer, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = unifyEditorCropTouchLayer;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationXBizEditComponent creationXBizEditComponent, C698670RLy c698670RLy, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationXBizEditComponent;
        this.l0 = c698670RLy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationXBizEditComponent creationXBizEditComponent, C723090SHw c723090SHw, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationXBizEditComponent;
        this.l0 = c723090SHw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationXBizEditComponent creationXBizEditComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationXBizEditComponent;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(OptimizedRatioOutputSizeStrategy optimizedRatioOutputSizeStrategy, C757090Tg8 c757090Tg8, int i) {
        super(0);
        this.$t = i;
        this.l1 = optimizedRatioOutputSizeStrategy;
        this.l0 = c757090Tg8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(UploadTask uploadTask, BDVideoUploader bDVideoUploader, int i) {
        super(0);
        this.$t = i;
        this.l1 = uploadTask;
        this.l0 = bDVideoUploader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CloudCompileManager cloudCompileManager, InterfaceC754030TbC interfaceC754030TbC, int i) {
        super(0);
        this.$t = i;
        this.l1 = cloudCompileManager;
        this.l0 = interfaceC754030TbC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniCloudCompileManager infiniCloudCompileManager, InterfaceC754040TbD interfaceC754040TbD, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniCloudCompileManager;
        this.l0 = interfaceC754040TbD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniPublishImageOutputSizeProcessor infiniPublishImageOutputSizeProcessor, C757090Tg8 c757090Tg8, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniPublishImageOutputSizeProcessor;
        this.l0 = c757090Tg8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(VideosUploadSubTask videosUploadSubTask, BDVideoUploader bDVideoUploader, int i) {
        super(0);
        this.$t = i;
        this.l1 = videosUploadSubTask;
        this.l0 = bDVideoUploader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniNormalUploadTask infiniNormalUploadTask, BDVideoUploader bDVideoUploader, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniNormalUploadTask;
        this.l0 = bDVideoUploader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(SingleEmitter singleEmitter, SingleEmitter<C429090GlM> singleEmitter2, C426490GhA c426490GhA) {
        super(0);
        this.$t = c426490GhA;
        this.l0 = singleEmitter;
        this.l1 = singleEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(SingleEmitter singleEmitter, SingleEmitter<CreationData> singleEmitter2, BaseShortVideoContext baseShortVideoContext) {
        super(0);
        this.$t = baseShortVideoContext;
        this.l0 = singleEmitter;
        this.l1 = singleEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(Function2 function2, Function2<? super String, Object, Unit> function22, List<C0TRE> list) {
        super(0);
        this.$t = list;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(Ref.LongRef longRef, ThrottleManager throttleManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = longRef;
        this.l1 = throttleManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(Ref.ObjectRef objectRef, Ref.ObjectRef<Dialog> objectRef2, Context context) {
        super(0);
        this.$t = context;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(Ref.ObjectRef objectRef, Ref.ObjectRef<Bitmap> objectRef2, Pair<String, Bitmap> pair) {
        super(0);
        this.$t = pair;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((CheckPointServiceImpl) aLambdaS543S0200000_18.l1).commitSaveCheckPointToDraft((Activity) aLambdaS543S0200000_18.l0, true, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        final C0R93 c0r93 = (C0R93) aLambdaS543S0200000_18.l0;
        final CloudCompileManager cloudCompileManager = (CloudCompileManager) aLambdaS543S0200000_18.l1;
        return new C0R93() { // from class: X.0Tb3
            public volatile boolean LIZ;

            @Override // X.C0R93
            public final void LIZ(Object info, DispatchPath dispatchPath) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(dispatchPath, "dispatchPath");
                c0r93.LIZ(info, dispatchPath);
            }

            @Override // X.C0R93
            public final void LIZIZ(Object obj, boolean z) {
                if (this.LIZ) {
                    return;
                }
                this.LIZ = true;
                cloudCompileManager.LJIIIIZZ();
                c0r93.LIZIZ(obj, z);
            }

            @Override // X.C0R93
            public final void LIZJ(int i, Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.LIZ) {
                    return;
                }
                this.LIZ = true;
                cloudCompileManager.LJIIIIZZ();
                c0r93.LIZJ(i, t2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        final C0R93 c0r93 = (C0R93) aLambdaS543S0200000_18.l0;
        final InfiniCloudCompileManager infiniCloudCompileManager = (InfiniCloudCompileManager) aLambdaS543S0200000_18.l1;
        return new C0R93() { // from class: X.0Tb4
            public volatile boolean LIZ;

            @Override // X.C0R93
            public final void LIZ(Object info, DispatchPath dispatchPath) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(dispatchPath, "dispatchPath");
                c0r93.LIZ(info, dispatchPath);
            }

            @Override // X.C0R93
            public final void LIZIZ(Object obj, boolean z) {
                if (this.LIZ) {
                    return;
                }
                this.LIZ = true;
                infiniCloudCompileManager.LJIIIIZZ();
                c0r93.LIZIZ(obj, z);
            }

            @Override // X.C0R93
            public final void LIZJ(int i, Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.LIZ) {
                    return;
                }
                this.LIZ = true;
                infiniCloudCompileManager.LJIIIIZZ();
                c0r93.LIZJ(i, t2);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        PublishHelper.LIZ(((DraftAndPublishComponent) aLambdaS543S0200000_18.l1).a, (DraftAndPublishApi.PublishFrom) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS543S0200000_18 aLambdaS543S0200000_18) throws Exception {
        ((OtherLogicComponent) aLambdaS543S0200000_18.l1).s0((Bundle) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1).V.setValue((Pair) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new InfiniWindowsPreviewComponent.PlayProgressListener((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1, (InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new InfiniWindowsPreviewComponent.PlayProgressListener((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1, (InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new InfiniWindowsPreviewComponent.PlayProgressListener((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1, (InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new InfiniWindowsPreviewComponent.PlayProgressListener((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1, (InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((RecentUseViewModel) aLambdaS543S0200000_18.l1).g.setValue((List) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new AObjectS352S0200000_18((InfiniWindowsPreviewApi) aLambdaS543S0200000_18.l0, (InfiniProgressBarApi) aLambdaS543S0200000_18.l1, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new AObjectS352S0200000_18((C1881640yxL) aLambdaS543S0200000_18.l1, (InfiniWindowsPreviewApi) aLambdaS543S0200000_18.l0, 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((AbsUnifyEditorFunctionalItem) aLambdaS543S0200000_18.l1).a.Gx((C767920Txb) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((VideosUploadSubTask) aLambdaS543S0200000_18.l1).LJIIJ.LIZIZ("allowMergeUpload");
        ((BDVideoUploader) aLambdaS543S0200000_18.l0).allowMergeUpload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C751820TUj.LIZLLL((FragmentActivity) aLambdaS543S0200000_18.l0);
        ((Function0) aLambdaS543S0200000_18.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS543S0200000_18.l0;
        Intrinsics.checkNotNull(singleEmitter);
        C0GEE.LIZIZ(singleEmitter, (BaseShortVideoContext) aLambdaS543S0200000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS543S0200000_18.l0;
        Intrinsics.checkNotNull(singleEmitter);
        C0GEE.LIZIZ(singleEmitter, (BaseShortVideoContext) aLambdaS543S0200000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        new SettingsPerformanceMobTask(((SettingsListV2Component) aLambdaS543S0200000_18.l1).t0().a.getBusinessType().LIZ, (List) aLambdaS543S0200000_18.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        new SettingsUseMobTask(((SettingsListV2Component) aLambdaS543S0200000_18.l1).t0().a.getBusinessType().LIZ, (List) aLambdaS543S0200000_18.l0).run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.shortvideo.view.AwemeLoadingDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS543S0200000_18.l1;
        Context context = (Context) aLambdaS543S0200000_18.l0;
        objectRef.element = AwemeLoadingDialog.show(context, context.getString(R.string.__res_0x7f117668));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.shortvideo.view.AwemeLoadingDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS543S0200000_18.l1;
        Context context = (Context) aLambdaS543S0200000_18.l0;
        objectRef.element = AwemeLoadingDialog.show(context, context.getString(R.string.__res_0x7f117668));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        CreativeMonitorExperiment.LJII("tns_video_push_words_cancel_ck", new ALambdaS491S0200000_18((PublishData) aLambdaS543S0200000_18.l1, (LoginManager) aLambdaS543S0200000_18.l0, 94));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        return new ItemTouchHelper(new C770330U3o((Context) aLambdaS543S0200000_18.l0, (ImagePublishBigCoverContainer) aLambdaS543S0200000_18.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        SmartRouter.buildRoute((Activity) aLambdaS543S0200000_18.l0, ((CreateAwemeResponse.AfterPublishAlertTip) aLambdaS543S0200000_18.l1).linkUrl).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((SingleEmitter) aLambdaS543S0200000_18.l0).onSuccess(C752040TVf.LIZ(null, ((C426490GhA) aLambdaS543S0200000_18.l1).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((EffectTextConfigRestoreHandler) aLambdaS543S0200000_18.l1).LIZ.LJI((LifecycleOwner) ((Context) aLambdaS543S0200000_18.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C0S7R c0s7r = (C0S7R) aLambdaS543S0200000_18.l0;
        if (c0s7r != null) {
            c0s7r.LIZ(TemplateListCallback.TemplateResult.USER_CANCEL);
        }
        ((SimpleImageTemplateComponent) aLambdaS543S0200000_18.l1).s0("cancel by user cancel");
        ((SimpleImageTemplateComponent) aLambdaS543S0200000_18.l1).t0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (FixInfiniPlayerOnStartGetPreviewFrameFail.LIZ()) {
            ((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l0).U0(((InfiniWindowsPreviewComponent.PlayProgressListener) aLambdaS543S0200000_18.l1).LIZ, PreviewFrameConfig.TaskFrom.ON_FIRST_FRAME_RENDER);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        PublicationExamineController publicationExamineController = PublicationExamineController.LIZ;
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS543S0200000_18.l0;
        publicationExamineController.getClass();
        PublicationExamineController.LIZLLL(baseShortVideoContext);
        ((Function0) aLambdaS543S0200000_18.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        MapModeKtxKt.runOnUiThread((CoverSelectorOperateUIComponent) aLambdaS543S0200000_18.l1, 0L, new ALambdaS849S0100000_18((Function0) aLambdaS543S0200000_18.l0, (Function0<Unit>) 487));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C707310Ri2 c707310Ri2WB0 = ((C0UAC) aLambdaS543S0200000_18.l1).wB0();
        CommonUiState commonUiState = (CommonUiState) aLambdaS543S0200000_18.l0;
        Intrinsics.checkNotNull(commonUiState);
        c707310Ri2WB0.getClass();
        Intrinsics.checkNotNullParameter(commonUiState, "<set-?>");
        c707310Ri2WB0.LJIJ = commonUiState;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            ((OneClickFilmSlideComponent) aLambdaS543S0200000_18.l1).u0((C772590UCg) aLambdaS543S0200000_18.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C0U02 c0u02E0 = ((InfiniImageTemplateComponent) aLambdaS543S0200000_18.l1).E0();
        if (c0u02E0 != null) {
            c0u02E0.sn0((InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (((AtomicInteger) aLambdaS543S0200000_18.l1).decrementAndGet() == 0) {
            ((C0U7Z) aLambdaS543S0200000_18.l0).success();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((InfiniThumbsScene) aLambdaS543S0200000_18.l1).getUiActions().LJI.invoke((InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Context context;
        InfiniAIEnhanceConfig infiniAIEnhanceConfig = (InfiniAIEnhanceConfig) aLambdaS543S0200000_18.l1;
        View view = (View) aLambdaS543S0200000_18.l0;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        infiniAIEnhanceConfig.LJJJJL(context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((WaitClickPublishTimeCounter) ((UploadTask) aLambdaS543S0200000_18.l1).e.getValue()).LIZIZ();
        ((BDVideoUploader) aLambdaS543S0200000_18.l0).allowMergeUpload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C0R93 c0r93 = (C0R93) aLambdaS543S0200000_18.l1;
        Iterator<T> it = ((C0T42) aLambdaS543S0200000_18.l0).LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof UploadAuthKeyConfig) {
                if (next != null) {
                    c0r93.LIZIZ(next, false);
                    return Unit.INSTANCE;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((CloudCompileManager) aLambdaS543S0200000_18.l1).LJFF.add((InterfaceC754030TbC) aLambdaS543S0200000_18.l0);
        if (((CloudCompileManager) aLambdaS543S0200000_18.l1).LIZLLL == CloudCompileManager.CompileStage.AUTH_CHECK_DONE) {
            ((InterfaceC754030TbC) aLambdaS543S0200000_18.l0).onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((InfiniCloudCompileManager) aLambdaS543S0200000_18.l1).LJFF.add((InterfaceC754040TbD) aLambdaS543S0200000_18.l0);
        if (((InfiniCloudCompileManager) aLambdaS543S0200000_18.l1).LIZLLL == InfiniCloudCompileManager.CompileStage.AUTH_CHECK_DONE) {
            ((InterfaceC754040TbD) aLambdaS543S0200000_18.l0).onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIII(new C0TEQ(((InfiniPublishImageOutputSizeProcessor) aLambdaS543S0200000_18.l1).LIZ).LIZIZ(0), new int[]{((C757090Tg8) aLambdaS543S0200000_18.l0).getOutputSize().getWidth(), ((C757090Tg8) aLambdaS543S0200000_18.l0).getOutputSize().getHeight()});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((SaveSettingsChoicePanel) aLambdaS543S0200000_18.l1).mobChooseDownloadPath("cloud");
        Lazy<SaveSettingsKevaService> lazy = SaveSettingsKevaService.LIZIZ;
        C758170Ths.LIZ().LJ(2);
        C758170Ths.LIZ().LIZLLL();
        C1264904qS c1264904qS = (C1264904qS) aLambdaS543S0200000_18.l0;
        List<C1265004qT> list = ((SaveSettingsChoicePanel) aLambdaS543S0200000_18.l1).queryListData();
        c1264904qS.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        c1264904qS.a = list;
        c1264904qS.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((InfiniNormalUploadTask) aLambdaS543S0200000_18.l1).l = SystemClock.uptimeMillis();
        ((WaitClickPublishTimeCounter) ((InfiniNormalUploadTask) aLambdaS543S0200000_18.l1).f13707m.getValue()).LIZIZ();
        ((BDVideoUploader) aLambdaS543S0200000_18.l0).allowMergeUpload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((C753290Ta0) aLambdaS543S0200000_18.l1).l = SystemClock.uptimeMillis();
        ((WaitClickPublishTimeCounter) ((C753290Ta0) aLambdaS543S0200000_18.l1).e.getValue()).LIZIZ();
        ((BDVideoUploader) aLambdaS543S0200000_18.l0).allowMergeUpload();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((SaveSettingsChoicePanel) aLambdaS543S0200000_18.l1).mobChooseDownloadPath("both");
        Lazy<SaveSettingsKevaService> lazy = SaveSettingsKevaService.LIZIZ;
        C758170Ths.LIZ().LJ(3);
        C758170Ths.LIZ().LIZLLL();
        C1264904qS c1264904qS = (C1264904qS) aLambdaS543S0200000_18.l0;
        List<C1265004qT> list = ((SaveSettingsChoicePanel) aLambdaS543S0200000_18.l1).queryListData();
        c1264904qS.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        c1264904qS.a = list;
        c1264904qS.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((CreationData) aLambdaS543S0200000_18.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI((CreationData) aLambdaS543S0200000_18.l0), (List) aLambdaS543S0200000_18.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        VideoPublishEditModel videoPublishEditModel;
        boolean z = true;
        if (!((AwemeDraft) aLambdaS543S0200000_18.l0).LLJJL() && ((((AwemeDraft) aLambdaS543S0200000_18.l0).LJIJJ() == null || ((videoPublishEditModel = (VideoPublishEditModel) aLambdaS543S0200000_18.l1) != null && VideoPublishEditModelExtKt.LJLIIL(videoPublishEditModel))) && !((AwemeDraft) aLambdaS543S0200000_18.l0).LJJLIIIJJIZ())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((PreviewScene) aLambdaS543S0200000_18.l1).p.LIZ();
        ((PreviewScene) aLambdaS543S0200000_18.l1).q.LIZ();
        C0S7R c0s7r = (C0S7R) aLambdaS543S0200000_18.l0;
        if (c0s7r != null) {
            c0s7r.LIZ(TemplateListCallback.TemplateResult.USER_CANCEL);
        }
        ((PreviewScene) aLambdaS543S0200000_18.l1).LLJJIJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l0).getActivity().getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        final InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = (InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l0;
        final InfiniWindowsPreviewComponent.PlayProgressListener playProgressListener = (InfiniWindowsPreviewComponent.PlayProgressListener) aLambdaS543S0200000_18.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent$PlayProgressListener$onFirstFrameRender$5$drawListener$1
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2 = infiniWindowsPreviewComponent;
                if (infiniWindowsPreviewComponent2.x1) {
                    return;
                }
                infiniWindowsPreviewComponent2.x1 = true;
                infiniWindowsPreviewComponent2.getCreationData().getEditorData().getTimeStamp().recordChoreographerFirstDoFrameTime(System.currentTimeMillis());
                C1395270mIs.LIZJ(0L, new ALambdaS137S0400000_18(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this, infiniWindowsPreviewComponent, playProgressListener, 1));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        boolean z;
        InfiniMultiNLEHelper infiniMultiNLEHelper = ((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1).i;
        if (infiniMultiNLEHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
            infiniMultiNLEHelper = null;
        }
        if ((infiniMultiNLEHelper.LJI instanceof NLESingleEditorMediaSessionPublic) && !Intrinsics.areEqual(((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1).r5(), (InterfaceC741680SwN) aLambdaS543S0200000_18.l0)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        INLEPlayer iNLEPlayerLJIIJ;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
        INLEMediaSession iNLEMediaSessionLJIIIZ;
        C725320SQl c725320SQl = (C725320SQl) aLambdaS543S0200000_18.l1;
        if (c725320SQl != null && (iNLEMultiEditorMediaSession = c725320SQl.LIZIZ) != null && (iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(0)) != null) {
            iNLEMediaSessionLJIIIZ.LJIIIZ((NLEModel) aLambdaS543S0200000_18.l0);
        }
        C725320SQl c725320SQl2 = (C725320SQl) aLambdaS543S0200000_18.l1;
        if (c725320SQl2 != null && (iNLEPlayerLJIIJ = c725320SQl2.LJIIJ()) != null) {
            iNLEPlayerLJIIJ.preload();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS543S0200000_18.l0;
        if (jCurrentTimeMillis - longRef.element < ((ThrottleManager) aLambdaS543S0200000_18.l1).LIZ) {
            return Boolean.FALSE;
        }
        longRef.element = System.currentTimeMillis();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String message;
        InterfaceC768300TyD interfaceC768300TyD = (InterfaceC768300TyD) aLambdaS543S0200000_18.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSourceInfo:loadBitmap, onFailed: ");
        Throwable th = (Throwable) aLambdaS543S0200000_18.l1;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        interfaceC768300TyD.onFailed(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((InterfaceC741680SwN) aLambdaS543S0200000_18.l0).getEditor().LJIIJ().LLFZ(((EraseSourceResourceManager) aLambdaS543S0200000_18.l1).LIZIZ.Ae().LJJIJLIJ().indexOf((InterfaceC741680SwN) aLambdaS543S0200000_18.l0), PreviewFrameConfig.TaskFrom.AI_ERASE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((PacksClipsChangeLogicComponent) aLambdaS543S0200000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((PacksClipsChangeLogicComponent) aLambdaS543S0200000_18.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(((ClipComposer) aLambdaS543S0200000_18.l0).getFileUri(), "note_template_update", null)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C1G59.LJI(C970540bFp.LIZIZ, "IM share wait for effect id timeout! share without ugc id");
        ((C760360TlP) AVServiceImpl.LIZIZ().shareMsgService()).LIZ(C2274291DtI.LJ((InfiniIMShareComponent) aLambdaS543S0200000_18.l1), (C755800Te3) aLambdaS543S0200000_18.l0);
        CreativeMonitorExperiment.LJII("effect_ugc_timeout_in_im_share", new ALambdaS902S0100000_18((InfiniIMShareComponent) aLambdaS543S0200000_18.l1, 670));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitorQ0;
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) ((ObjectContainer) aLambdaS543S0200000_18.l0).LJIILIIL(null, InfiniSlideSlipBottomStickerComponent.class);
        if (infiniSlideSlipBottomStickerComponent == null || (editEffectPanelPerfMonitorQ0 = infiniSlideSlipBottomStickerComponent.Q0()) == null) {
            return new EditEffectPanelPerfMonitor(new InfiniPageMobParamsDelegate(((InfiniImageTemplateComponent) aLambdaS543S0200000_18.l1).getCreationData(), "pixel_mix_image_template_list"), true);
        }
        return editEffectPanelPerfMonitorQ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (CoverAutoCutFrameExp.LIZ()) {
            AutoCutManager autoCutManager = AutoCutManager.LIZ;
            AutoCutManager.LIZLLL((Bitmap) ((Ref.ObjectRef) aLambdaS543S0200000_18.l0).element, Intrinsics.areEqual(((Pair) aLambdaS543S0200000_18.l1).getFirst(), "lv_sync"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((ImageTemplateFirstFrameComponent) aLambdaS543S0200000_18.l1).j.LJI((InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
        ImageTemplateFirstFrameComponent imageTemplateFirstFrameComponent = (ImageTemplateFirstFrameComponent) aLambdaS543S0200000_18.l1;
        InterfaceC769300Tzp interfaceC769300Tzp = (InterfaceC769300Tzp) imageTemplateFirstFrameComponent.h.getValue(imageTemplateFirstFrameComponent, ImageTemplateFirstFrameComponent.n[5]);
        if (interfaceC769300Tzp != null) {
            interfaceC769300Tzp.Ne();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        CreationData creationData = ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).getCreationData();
        C0U6A c0u6a = (C0U6A) aLambdaS543S0200000_18.l0;
        NoteMobUtils.LJJLIIIIJ(creationData, "confirm", c0u6a.LIZ, c0u6a.LIZIZ, c0u6a.LIZJ);
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1;
        infiniPixelTemplateComponent.getClass();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(infiniPixelTemplateComponent, 710));
        ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).A0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String strLJJIJIIJI;
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS543S0200000_18.l1;
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        PublishDraftManager.LIZJ(aLambdaS543S0200000_18.l0, strLJJIJIIJI, "uploadFrames");
        if (!PublishScheduler.nextPublishTaskExist()) {
            C545560LLb.LIZJ.LJIIJ("OriginFramesUploader CleanRecordIntermediateFile");
            C2268221DjV.LIZ().LJIILLIIL().cleanInvalidIntermediateFile("publish_page");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        EditReportModel editReportModel = ((CreationData) aLambdaS543S0200000_18.l0).getEditReportModel();
        if (editReportModel == null || editReportModel.getVideoQualityParams() == null) {
            CreationData creationData = (CreationData) aLambdaS543S0200000_18.l0;
            InfiniComposer infiniComposer = (InfiniComposer) aLambdaS543S0200000_18.l1;
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJJIJL(creationData, infiniComposer.getPacks());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS543S0200000_18.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11775d));
        InfiniNextApi infiniNextApiS0 = ((SimplePublishComponent) aLambdaS543S0200000_18.l1).s0();
        if (infiniNextApiS0 != null) {
            infiniNextApiS0.Rs(System.currentTimeMillis(), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS543S0200000_18.l0;
        CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f11775d));
        InfiniNextApi infiniNextApiS0 = ((SimplePublishComponent) aLambdaS543S0200000_18.l1).s0();
        if (infiniNextApiS0 != null) {
            infiniNextApiS0.Rs(System.currentTimeMillis(), true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((InfiniThumbsComponent) aLambdaS543S0200000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniThumbsComponent) aLambdaS543S0200000_18.l1).getCreationData()), (List) aLambdaS543S0200000_18.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        boolean z;
        ObjectContainer objectContainer = (ObjectContainer) aLambdaS543S0200000_18.l0;
        if (CreationReviewerExtKt.g(((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).getCreationData()) && !CreationReviewerExtKt.a(((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).getCreationData())) {
            z = true;
        } else {
            z = false;
        }
        TrimEditPanelScene trimEditPanelScene = new TrimEditPanelScene(objectContainer, z);
        ((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).attachStateAndAction(trimEditPanelScene);
        return trimEditPanelScene;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        FragmentActivity fragmentActivity = ((PublishAdvancedSettingsPanelManager) aLambdaS543S0200000_18.l1).LIZ;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = (PublishAdvancedSettingsPanelManager) aLambdaS543S0200000_18.l1;
        privacyPermissionService.tryShowSecretPermissionDialogWhenClickAdvance(fragmentActivity, supportFragmentManager, publishAdvancedSettingsPanelManager.LIZIZ, new ALambdaS491S0200000_18(publishAdvancedSettingsPanelManager, (CommonItemView) aLambdaS543S0200000_18.l0, 50));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        InterfaceC769030TzO actionListener = ((UnifyEditorCropTouchLayer) aLambdaS543S0200000_18.l1).getActionListener();
        if (actionListener != null) {
            C769040TzP c769040TzP = ((UnifyEditorCropTouchLayer) aLambdaS543S0200000_18.l1).f13597J;
            Intrinsics.checkNotNull(c769040TzP);
            ((MotionEvent) aLambdaS543S0200000_18.l0).getRawX();
            ((MotionEvent) aLambdaS543S0200000_18.l0).getRawY();
            actionListener.LJ(c769040TzP);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS543S0200000_18.l0).getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (HashTagMobHelper) C0R63.LIZ((ViewGroup) aLambdaS543S0200000_18.l1, fragmentActivity, null).get(HashTagMobHelper.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C756600TfL.LIZ("OptimizedRatioOutputSizeStrategy non-canvasPhoto newOutputSize");
        int[] iArrLIZ = C0TSS.LIZ(((OptimizedRatioOutputSizeStrategy) aLambdaS543S0200000_18.l1).LIZIZ.LIZ);
        if (iArrLIZ != null) {
            C757090Tg8 c757090Tg8 = (C757090Tg8) aLambdaS543S0200000_18.l0;
            c757090Tg8.setOutputSize(C0TSS.LIZIZ(c757090Tg8.getOutputSize().getWidth(), ((C757090Tg8) aLambdaS543S0200000_18.l0).getOutputSize().getHeight(), iArrLIZ[0], iArrLIZ[1]));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS543S0200000_18 r6) {
        /*
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker r0 = (com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker) r0
            java.lang.Boolean r0 = r0.LIZ
            if (r0 == 0) goto L49
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L49
            kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment r1 = (com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment) r1
            r0 = 566(0x236, float:7.93E-43)
            r2.<init>(r1, r0)
            java.lang.String r0 = "tns_video_push_words_sh"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r2)
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment r0 = (com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment) r0
            androidx.fragment.app.FragmentActivity r5 = r0.getActivity()
            java.lang.Object r4 = r6.l0
            com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker r4 = (com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker) r4
            kotlin.jvm.internal.ALambdaS849S0100000_18 r3 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment r1 = (com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment) r1
            r0 = 152(0x98, float:2.13E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS840S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS840S0100000_9
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment r1 = (com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment) r1
            r0 = 236(0xec, float:3.31E-43)
            r2.<init>(r1, r0)
            X.C0TKF.LIZ(r5, r4, r3, r2)
        L46:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L49:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment r0 = (com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment) r0
            r0.vV()
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS543S0200000_18.invoke$10(kotlin.jvm.internal.ALambdaS543S0200000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (((PublishConfigModel) aLambdaS543S0200000_18.l0).LJJLIIIJLJLI()) {
            ((CloudCompileManager) aLambdaS543S0200000_18.l1).getClass();
            CloudCompileManager.LJ("remoteVideoResourceId 可用");
            CloudCompileManager cloudCompileManager = (CloudCompileManager) aLambdaS543S0200000_18.l1;
            cloudCompileManager.LIZLLL = CloudCompileManager.CompileStage.AUTH_CHECK_DONE;
            Iterator<InterfaceC754030TbC> it = cloudCompileManager.LJFF.iterator();
            while (it.hasNext()) {
                it.next().onSuccess();
            }
        } else {
            ((CloudCompileManager) aLambdaS543S0200000_18.l1).getClass();
            CloudCompileManager.LJ("remoteVideoResourceId 不可用");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (((PublishConfigModel) aLambdaS543S0200000_18.l0).LJJLIIIJLJLI()) {
            ((InfiniCloudCompileManager) aLambdaS543S0200000_18.l1).getClass();
            InfiniCloudCompileManager.LJ("remoteVideoResourceId 可用");
            InfiniCloudCompileManager infiniCloudCompileManager = (InfiniCloudCompileManager) aLambdaS543S0200000_18.l1;
            infiniCloudCompileManager.LIZLLL = InfiniCloudCompileManager.CompileStage.AUTH_CHECK_DONE;
            Iterator<InterfaceC754040TbD> it = infiniCloudCompileManager.LJFF.iterator();
            while (it.hasNext()) {
                it.next().onSuccess();
            }
        } else {
            ((InfiniCloudCompileManager) aLambdaS543S0200000_18.l1).getClass();
            InfiniCloudCompileManager.LJ("remoteVideoResourceId 不可用");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; C753780Tan.LJ((C753780Tan) aLambdaS543S0200000_18.l1) && i < ((Number) MultiMaterialsUploadTosEmptyFixSwitch.LIZ.getValue()).intValue(); i++) {
            ((C753780Tan) aLambdaS543S0200000_18.l1).LJI.LIZIZ("dealTosUploadSuccess: checkMaterials error sleep+retry");
            try {
                Thread.sleep(100L);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.subtask.ImagesUploadSubTask$dealTosUploadSuccess$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C751810TUi c751810TUi = ((C753780Tan) aLambdaS543S0200000_18.l1).LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealTosUploadSuccess: checkMaterials done ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append("ms");
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        C753780Tan.LIZLLL((C753780Tan) aLambdaS543S0200000_18.l1, (C0TZP) aLambdaS543S0200000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        TextPaint paint;
        String string = ((Context) aLambdaS543S0200000_18.l1).getString(R.string.__res_0x7f112678);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Pair pair = new Pair(29, 37);
        Context context = (Context) aLambdaS543S0200000_18.l1;
        C1DRD c1drd = new C1DRD();
        Context context2 = (Context) aLambdaS543S0200000_18.l1;
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aLambdaS543S0200000_18.l0;
        String string2 = context2.getString(R.string.__res_0x7f11267a);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string2;
        c2260271DSc.LIZ = string;
        c1drd.LIZIZ(context2.getString(R.string.__res_0x7f112679), new ACListenerS545S0100000_18(onClickListener, 1));
        c1drd.LIZ(context2.getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0TfR
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1508, c1drd);
        Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
        if (buttonLIZLLL != null && (paint = buttonLIZLLL.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
        if (textViewLIZ != null) {
            DraftMonitorLog.LJIIJ(textViewLIZ, string, pair);
        }
        interfaceC428000GjbLIZ.show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String str;
        String creationId = ((CreationData) aLambdaS543S0200000_18.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQO c0tqoLJIILJJIL = C0TQG.LJIILJJIL((CreationData) aLambdaS543S0200000_18.l0);
        C750600TPr c750600TPrLJIIJ = C0TQG.LJIIJ((CreationData) aLambdaS543S0200000_18.l0);
        List<C0TQU> listLJFF = C0TQG.LJFF((CreationData) aLambdaS543S0200000_18.l0, false, false);
        CreationXBizPublishComponent creationXBizPublishComponent = (CreationXBizPublishComponent) aLambdaS543S0200000_18.l1;
        switch (C0T7U.LIZ[((PublishPageParams) creationXBizPublishComponent.c.getValue(creationXBizPublishComponent, CreationXBizPublishComponent.f[0])).c.ordinal()]) {
            case 1:
                str = "outer";
                break;
            case 2:
                str = "reedit";
                break;
            case 3:
                str = "album";
                break;
            case 4:
                str = "draft";
                break;
            case 5:
                str = "save_edit";
                break;
            case 6:
                str = "edit";
                break;
            case 7:
                str = "unknown";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return new C745680T6t(creationId, c0tqoLJIILJJIL, c750600TPrLJIIJ, listLJFF, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        MetadataCacheManagerImpl metadataCacheManagerImpl = (MetadataCacheManagerImpl) aLambdaS543S0200000_18.l1;
        Object obj = metadataCacheManagerImpl.LIZIZ;
        C0TMY c0tmy = (C0TMY) aLambdaS543S0200000_18.l0;
        synchronized (obj) {
            if (metadataCacheManagerImpl.LIZ.get(c0tmy.LIZJ) == null) {
                metadataCacheManagerImpl.LIZ.put(c0tmy.LIZ, MetadataCacheManagerImpl.LIZJ);
                MetadataCacheManagerImpl metadataCacheManagerImpl2 = (MetadataCacheManagerImpl) aLambdaS543S0200000_18.l1;
                C0TMY c0tmy2 = (C0TMY) aLambdaS543S0200000_18.l0;
                metadataCacheManagerImpl2.getClass();
                C749630TLy c749630TLyLJFF = MetadataCacheManagerImpl.LJFF(c0tmy2);
                if (c749630TLyLJFF != null) {
                    ((MetadataCacheManagerImpl) aLambdaS543S0200000_18.l1).LIZ.put(((C0TMY) aLambdaS543S0200000_18.l0).LIZ, c749630TLyLJFF);
                } else {
                    ((MetadataCacheManagerImpl) aLambdaS543S0200000_18.l1).LIZ.remove(((C0TMY) aLambdaS543S0200000_18.l0).LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ArrayList arrayList = new ArrayList();
        MetadataCacheManagerImpl metadataCacheManagerImpl = (MetadataCacheManagerImpl) aLambdaS543S0200000_18.l1;
        Object obj = metadataCacheManagerImpl.LIZIZ;
        List list = (List) aLambdaS543S0200000_18.l0;
        synchronized (obj) {
            for (C0TMY c0tmy : SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(list), new ALambdaS902S0100000_18(metadataCacheManagerImpl, 373))) {
                arrayList.add(c0tmy);
                metadataCacheManagerImpl.LIZ.put(c0tmy.LIZ, MetadataCacheManagerImpl.LIZJ);
            }
        }
        MetadataCacheManagerImpl metadataCacheManagerImpl2 = (MetadataCacheManagerImpl) aLambdaS543S0200000_18.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0TMY c0tmy2 = (C0TMY) it.next();
            metadataCacheManagerImpl2.getClass();
            C749630TLy c749630TLyLJFF = MetadataCacheManagerImpl.LJFF(c0tmy2);
            if (c749630TLyLJFF != null) {
                metadataCacheManagerImpl2.LIZ.put(c0tmy2.LIZ, c749630TLyLJFF);
            } else {
                metadataCacheManagerImpl2.LIZ.remove(c0tmy2.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Intent intent = (Intent) aLambdaS543S0200000_18.l0;
        VideoQualityParams videoQualityParams = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        InfiniComposer infiniComposer = (InfiniComposer) aLambdaS543S0200000_18.l1;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIJIL(videoQualityParams, infiniComposer.getPacks());
        intent.putExtra("infini_video_quality_params", (Serializable) videoQualityParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Intent intent = (Intent) aLambdaS543S0200000_18.l0;
        VideoQualityParams videoQualityParams = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        InfiniComposer infiniComposer = (InfiniComposer) aLambdaS543S0200000_18.l1;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIJIL(videoQualityParams, infiniComposer.getPacks());
        intent.putExtra("infini_video_quality_params", (Serializable) videoQualityParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        CreateAwemeResponse createAwemeResponse;
        CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) ((EndResult) aLambdaS543S0200000_18.l1)).LIZ;
        Aweme aweme = null;
        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null) {
            aweme = createAwemeResponse.aweme;
        }
        XBizLocalCheckFragment xBizLocalCheckFragment = XBizLocalCheckFragment.c;
        if (xBizLocalCheckFragment != null) {
            String creationId = ((PublishModel) aLambdaS543S0200000_18.l0).getCreationId();
            BaseShortVideoContext editModel = ((PublishModel) aLambdaS543S0200000_18.l0).getEditModel();
            C0TQG.LJIIZILJ("Creation.XBizLocalCheckFragment", new ALambdaS105S1000000_7(creationId, 96));
            Context context = xBizLocalCheckFragment.getContext();
            if (context != null) {
                C751390TSs c751390TSs = XBizLocalCheckFragment.PublishSuccessCheckDialog.Companion;
                ALambdaS69S1000000_18 aLambdaS69S1000000_18 = new ALambdaS69S1000000_18(creationId, 15);
                c751390TSs.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XBizLocalCheckFragment.PublishSuccessCheckDialog(context, editModel, aweme, false, aLambdaS69S1000000_18));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String title;
        ((CKTemplateApplyImpl) aLambdaS543S0200000_18.l1).LIZ().LIZ((C771410U7s) aLambdaS543S0200000_18.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[applyTemplate] start applyTemplate ");
        CKGenericTemplateModel genericTemplateModel = ((C771410U7s) aLambdaS543S0200000_18.l0).LIZJ.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        C771420U7t c771420U7t = (C771420U7t) ((CKTemplateApplyImpl) aLambdaS543S0200000_18.l1).LJIIJ.getValue();
        final C771410U7s c771410U7s = (C771410U7s) aLambdaS543S0200000_18.l0;
        final CKTemplateApplyImpl cKTemplateApplyImpl = (CKTemplateApplyImpl) aLambdaS543S0200000_18.l1;
        c771420U7t.LIZ(c771410U7s, new InterfaceC1879230ytS() { // from class: X.0U78
            @Override // X.InterfaceC1879230ytS
            public final void LIZ() {
            }

            @Override // X.InterfaceC1879230ytS
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1879230ytS
            public final void LJFF() {
            }

            @Override // X.InterfaceC1879230ytS
            public final void LJI() {
                String title2;
                C0U6P c0u6p;
                C0U6Q c0u6q;
                InterfaceC771180U6v interfaceC771180U6v;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[applyTemplate] applyTemplate processBeforeApplyWithPreprocess ");
                CKGenericTemplateModel genericTemplateModel2 = c771410U7s.LIZJ.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    title2 = genericTemplateModel2.getTitle();
                } else {
                    title2 = null;
                }
                sb2.append(title2);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                C771160U6t c771160U6t = c771410U7s.LJ;
                if (c771160U6t != null && (interfaceC771180U6v = c771160U6t.LIZIZ) != null) {
                    interfaceC771180U6v.LJFF();
                }
                C771410U7s c771410U7s2 = c771410U7s;
                if ((c771410U7s2.LIZLLL.LIZJ instanceof AbstractC770990U6c) && (c0u6p = c771410U7s2.LJFF) != null && (c0u6q = c0u6p.LIZ) != null) {
                    c0u6q.LJFF(c771410U7s2.LJI);
                }
            }

            @Override // X.InterfaceC1879230ytS
            public final void LIZLLL(NPError nPError) {
                String title2;
                String msg;
                Integer numValueOf;
                C0U6Q c0u6q;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[applyTemplate] applyTemplate onFailure ");
                CKGenericTemplateModel genericTemplateModel2 = c771410U7s.LIZJ.getGenericTemplateModel();
                String msg2 = null;
                if (genericTemplateModel2 != null) {
                    title2 = genericTemplateModel2.getTitle();
                } else {
                    title2 = null;
                }
                sb2.append(title2);
                sb2.append(' ');
                if (nPError != null) {
                    msg = nPError.getMsg();
                } else {
                    msg = null;
                }
                sb2.append(msg);
                sb2.append(' ');
                if (nPError != null) {
                    numValueOf = Integer.valueOf(nPError.getCode());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                C0U6P c0u6p = c771410U7s.LJFF;
                if (c0u6p != null && (c0u6q = c0u6p.LIZ) != null) {
                    if (nPError != null) {
                        msg2 = nPError.getMsg();
                    }
                    c0u6q.LJ(msg2);
                }
                cKTemplateApplyImpl.LIZ().LJ(c771410U7s, nPError);
            }

            @Override // X.InterfaceC1879230ytS
            public final void LIZIZ(GenericTemplate genericTemplate, TaskStatus taskStatus) {
                String title2;
                Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
                Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[applyTemplate] applyTemplate onUpdateSlideGenericTemplateModel ");
                CKGenericTemplateModel genericTemplateModel2 = c771410U7s.LIZJ.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    title2 = genericTemplateModel2.getTitle();
                } else {
                    title2 = null;
                }
                sb2.append(title2);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                cKTemplateApplyImpl.LIZ().LIZLLL(c771410U7s, taskStatus);
            }

            @Override // X.InterfaceC1879230ytS
            public final void LJ(NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
                String title2;
                C0U6Q c0u6q;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[applyTemplate] applyTemplate onSuccess ");
                CKGenericTemplateModel genericTemplateModel2 = c771410U7s.LIZJ.getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    title2 = genericTemplateModel2.getTitle();
                } else {
                    title2 = null;
                }
                sb2.append(title2);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                C0U6P c0u6p = c771410U7s.LJFF;
                if (c0u6p != null && (c0u6q = c0u6p.LIZ) != null) {
                    c0u6q.LIZJ();
                }
                cKTemplateApplyImpl.LIZ().LIZJ(c771410U7s, arrayList);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        List list = (List) ((CKTemplateApplyImpl) aLambdaS543S0200000_18.l1).LJI.getValue();
        C771410U7s c771410U7s = (C771410U7s) aLambdaS543S0200000_18.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC771450U7w) obj).LJI(c771410U7s.LIZLLL)) {
                arrayList.add(obj);
            }
        }
        C771410U7s c771410U7s2 = (C771410U7s) aLambdaS543S0200000_18.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC771450U7w) it.next()).LIZ(c771410U7s2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        List list = (List) ((CKTemplateApplyImpl) aLambdaS543S0200000_18.l1).LJII.getValue();
        C771070U6k c771070U6k = (C771070U6k) aLambdaS543S0200000_18.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC771450U7w) obj).LJI(c771070U6k.LIZJ)) {
                arrayList.add(obj);
            }
        }
        C771070U6k c771070U6k2 = (C771070U6k) aLambdaS543S0200000_18.l0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC771450U7w) it.next()).LIZIZ(c771070U6k2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        final int iIndexOf = ((InfiniMultiNLEHelper) aLambdaS543S0200000_18.l1).LIZIZ.LJJIJLIJ().indexOf((InterfaceC741680SwN) aLambdaS543S0200000_18.l0);
        InfiniMultiNLEHelper infiniMultiNLEHelper = (InfiniMultiNLEHelper) aLambdaS543S0200000_18.l1;
        HashMap<InterfaceC741680SwN, C725320SQl> map = infiniMultiNLEHelper.LJIIIIZZ;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS543S0200000_18.l0;
        C725320SQl c725320SQl = map.get(interfaceC741680SwN);
        if (c725320SQl == null) {
            if (infiniMultiNLEHelper.LIZIZ.LJIIIIZZ()) {
                INLEMultiEditorMediaSession iNLEMultiEditorMediaSession = infiniMultiNLEHelper.LJI;
                Intrinsics.checkNotNull(iNLEMultiEditorMediaSession, "null cannot be cast to non-null type com.bytedance.ies.nle.mediapublic.nlesession.NLESingleEditorMediaSessionPublic");
                final NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic = (NLESingleEditorMediaSessionPublic) iNLEMultiEditorMediaSession;
                final INLEMediaSessionDataSourceAdapter iNLEMediaSessionDataSourceAdapter = infiniMultiNLEHelper.LJII;
                final boolean zLIZIZ = infiniMultiNLEHelper.LIZIZ();
                final boolean zLIZJ = infiniMultiNLEHelper.LIZJ();
                c725320SQl = new C725320SQl(iIndexOf, nLESingleEditorMediaSessionPublic, iNLEMediaSessionDataSourceAdapter, zLIZIZ, zLIZJ) { // from class: X.0f0a
                    public final NLESingleEditorMediaSessionPublic LIZJ;
                    public final INLEMediaSessionDataSourceAdapter LIZLLL;
                    public final boolean LJ;
                    public final boolean LJFF;
                    public C1114500f01 LJI;

                    @Override // X.C725320SQl
                    public final INLEMediaRuntime LJI() {
                        C1114500f01 c1114500f01LJIILIIL = LJIILIIL();
                        if (c1114500f01LJIILIIL != null) {
                            return c1114500f01LJIILIIL.LJI();
                        }
                        return null;
                    }

                    @Override // X.C725320SQl
                    public final INLEMediaSettings LJII() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("mediaSettingApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJFF();
                        }
                        return null;
                    }

                    @Override // X.C725320SQl
                    public final INLEPlayer LJIIIIZZ() {
                        C1114500f01 c1114500f01LJIILIIL = LJIILIIL();
                        if (c1114500f01LJIILIIL != null) {
                            return c1114500f01LJIILIIL.LJIIIIZZ();
                        }
                        return null;
                    }

                    @Override // X.C725320SQl
                    public final INLEStickerRuntime LJIIIZ() {
                        C1114500f01 c1114500f01LJIILIIL = LJIILIIL();
                        if (c1114500f01LJIILIIL != null) {
                            return c1114500f01LJIILIIL.LIZJ();
                        }
                        return null;
                    }

                    public final C1114500f01 LJIILIIL() {
                        if (this.LIZ == this.LIZIZ.LJFF()) {
                            return (C1114500f01) this.LIZJ.LJIIIZ(this.LIZ);
                        }
                        return null;
                    }

                    @Override // X.C725320SQl
                    public final INLEBrushRuntime LIZ() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("brushApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJIIL();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("brushApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEEffectRuntime LIZIZ() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("effectApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LIZLLL();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getEffectApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEExporter LIZJ() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("exporterApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJIIJ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getExporterApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEFilterRuntime LIZLLL() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("filterApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getFilterApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEMediaRuntime LJ() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("mediaRuntimeApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJI();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getMediaRuntimeApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEMediaSettings LJFF() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("mediaSettingApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJFF();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getMediaSettingApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEPlayer LJIIJ() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("playerApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LJIIIIZZ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getPlayerApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    @Override // X.C725320SQl
                    public final INLEStickerRuntime LJIIJJI() {
                        C1114500f01 c1114500f01LJIIL = LJIIL("stickerApi");
                        if (c1114500f01LJIIL != null) {
                            return c1114500f01LJIIL.LIZJ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getStickerApi position ");
                        sb.append(this.LIZ);
                        sb.append(" null");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }

                    public final C1114500f01 LJIIL(String str) {
                        INLEMediaSession iNLEMediaSessionLJIIIZ;
                        C1114500f01 c1114500f01;
                        INLEMediaSettings iNLEMediaSettingsLJFF;
                        if (this.LIZ == this.LIZIZ.LJFF()) {
                            iNLEMediaSessionLJIIIZ = this.LIZJ.LJIIIZ(this.LIZ);
                        } else {
                            C0SR1 tag = new AbstractC725420SQv() { // from class: X.0SR1
                            };
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getting non-playing api, from[");
                            sb.append(str);
                            sb.append("] getting [");
                            sb.append(this.LIZ);
                            sb.append("] cur[");
                            sb.append(this.LIZJ.LJFF());
                            sb.append(']');
                            String strRelease = StringBuilderCache.release(sb);
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            ToolsLogger.LIZ.LJIIIIZZ(C0SRI.LIZIZ, "session", strRelease);
                            NLESingleEditorMediaSessionPublic nLESingleEditorMediaSessionPublic2 = this.LIZJ;
                            INLEMediaSessionDataSourceAdapter adapter = this.LIZLLL;
                            nLESingleEditorMediaSessionPublic2.getClass();
                            Intrinsics.checkNotNullParameter(adapter, "adapter");
                            C1114500f01 c1114500f012 = new C1114500f01(new NLEMediaSessionPublicWrapper(adapter.LIZ(), null), null);
                            this.LJI = c1114500f012;
                            INLEMediaSettings iNLEMediaSettingsLJFF2 = c1114500f012.LJFF();
                            if (iNLEMediaSettingsLJFF2 != null) {
                                ((C1114540f05) iNLEMediaSettingsLJFF2).LJLJLLL(this.LJ);
                            }
                            C1114500f01 c1114500f013 = this.LJI;
                            if (c1114500f013 != null && (iNLEMediaSettingsLJFF = c1114500f013.LJFF()) != null) {
                                ((C1114540f05) iNLEMediaSettingsLJFF).LJL(this.LJFF);
                            }
                            int i = this.LIZ;
                            if (i != -1 && (c1114500f01 = this.LJI) != null) {
                                c1114500f01.LJIIIZ(this.LIZLLL.LIZJ(i));
                            }
                            iNLEMediaSessionLJIIIZ = this.LJI;
                        }
                        return (C1114500f01) iNLEMediaSessionLJIIIZ;
                    }

                    {
                        Intrinsics.checkNotNullParameter(nLESingleEditorMediaSessionPublic, "singleSession2");
                        Intrinsics.checkNotNullParameter(iNLEMediaSessionDataSourceAdapter, "sessionAdapter");
                        this.LIZJ = nLESingleEditorMediaSessionPublic;
                        this.LIZLLL = iNLEMediaSessionDataSourceAdapter;
                        this.LJ = zLIZIZ;
                        this.LJFF = zLIZJ;
                    }
                };
            } else {
                c725320SQl = new C725320SQl(iIndexOf, infiniMultiNLEHelper.LJI);
            }
            map.put(interfaceC741680SwN, c725320SQl);
        }
        C725320SQl c725320SQl2 = c725320SQl;
        c725320SQl2.LIZ = iIndexOf;
        return c725320SQl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C725320SQl c725320SQlInvoke;
        NLEModel nLEModelLJIIIZ;
        INLEMultiEditorMediaSession iNLEMultiEditorMediaSession;
        INLEMediaSession iNLEMediaSessionLJIIIZ;
        PackEditorRuntime editor;
        NLEEditor nLEEditor;
        PackEditorRuntime editor2;
        Function0<C725320SQl> function0;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((InterfaceC756950Tfu) aLambdaS543S0200000_18.l0).LJJIJLIJ());
        InfiniMultiNLEHelper infiniMultiNLEHelper = null;
        if (interfaceC741680SwN != null && (editor2 = interfaceC741680SwN.getEditor()) != null && (function0 = editor2.LJIJJ) != null) {
            c725320SQlInvoke = function0.invoke();
        } else {
            c725320SQlInvoke = null;
        }
        InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((InterfaceC756950Tfu) aLambdaS543S0200000_18.l0).LJJIJLIJ());
        if (interfaceC741680SwN2 != null && (editor = interfaceC741680SwN2.getEditor()) != null && (nLEEditor = editor.LIZ) != null) {
            nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        } else {
            nLEModelLJIIIZ = null;
        }
        if (c725320SQlInvoke != null && (iNLEMultiEditorMediaSession = c725320SQlInvoke.LIZIZ) != null && (iNLEMediaSessionLJIIIZ = iNLEMultiEditorMediaSession.LJIIIZ(0)) != null) {
            iNLEMediaSessionLJIIIZ.LJIIIZ(nLEModelLJIIIZ);
        }
        InfiniMultiNLEHelper infiniMultiNLEHelper2 = ((InfiniWindowsPreviewComponent) aLambdaS543S0200000_18.l1).i;
        if (infiniMultiNLEHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleHelper");
        } else {
            infiniMultiNLEHelper = infiniMultiNLEHelper2;
        }
        infiniMultiNLEHelper.LJI.LJII(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C0U7G c0u7gA0 = ((GenericTemplateCoreComponent) aLambdaS543S0200000_18.l1).A0();
        if (c0u7gA0 != null) {
            c0u7gA0.G8(new C771070U6k(null, new GenericTemplate((CKGenericTemplateModel) aLambdaS543S0200000_18.l0), new C0U6I(((GenericTemplateCoreComponent) aLambdaS543S0200000_18.l1).I0(), ((GenericTemplateCoreComponent) aLambdaS543S0200000_18.l1).D0().r5(), ((GenericTemplateCoreComponent) aLambdaS543S0200000_18.l1).x0(), null, 24), null, 24));
        }
        ((GenericTemplateCoreComponent) aLambdaS543S0200000_18.l1).b = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).setState(new ALambdaS902S0100000_18((Long) aLambdaS543S0200000_18.l0, 644));
        GenericTemplateUIComponent genericTemplateUIComponent = (GenericTemplateUIComponent) aLambdaS543S0200000_18.l1;
        if (genericTemplateUIComponent.d1(genericTemplateUIComponent.ik().r5())) {
            if (((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).ik().isPlaying()) {
                ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).ik().mj(C1377300lpt.LIZIZ);
            }
            ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).setState(AFLambdaS375S0000000_18.get$arr$(244));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        int iLIZ;
        NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS543S0200000_18.l0).LJIIIZ();
        if (nLEModelLJIIIZ != null && ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).getState().LJIILL != (iLIZ = C724850SOq.LIZ(nLEModelLJIIIZ.LJJJLL().LJJLIIIJILLIZJL()))) {
            if (iLIZ > ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).getState().LJIILL) {
                ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).b1();
            }
            ((GenericTemplateUIComponent) aLambdaS543S0200000_18.l1).setState(new ALambdaS33S0001000_18(iLIZ, 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        int i;
        List<C0U87> list = ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).x;
        if (list != null) {
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS543S0200000_18.l0;
            Iterator<C0U87> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, interfaceC741680SwN)) {
                    break;
                }
                i++;
            }
            i = -1;
        } else {
            i = -1;
        }
        ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).setState(new ALambdaS33S0001000_18(i, 7));
        C0UCH c0uchN0 = ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).N0();
        if (c0uchN0 != null) {
            c0uchN0.Ne();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((InfiniLivePhotoComponentV2) aLambdaS543S0200000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniLivePhotoComponentV2) aLambdaS543S0200000_18.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(((InfiniPackLivePhotoData) aLambdaS543S0200000_18.l0).getImageSource(), "live_mode_change", ((InfiniPackLivePhotoData) aLambdaS543S0200000_18.l0).getOriginPath())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((InfiniLivePhotoComponentV2) aLambdaS543S0200000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI(((InfiniLivePhotoComponentV2) aLambdaS543S0200000_18.l1).getCreationData()), CollectionsKt__CollectionsJVMKt.listOf(new C761100Tmb(((InfiniPackLivePhotoData) aLambdaS543S0200000_18.l0).getImageSource(), "live_mode_change", ((InfiniPackLivePhotoData) aLambdaS543S0200000_18.l0).getOriginPath())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Long lValueOf;
        String creationId = ((InfiniNativeTextEditComponent) aLambdaS543S0200000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((InfiniNativeTextEditComponent) aLambdaS543S0200000_18.l1).getCreationData());
        List<C0TQU> listLJFF = C0TQG.LJFF(((InfiniNativeTextEditComponent) aLambdaS543S0200000_18.l1).getCreationData(), false, false);
        NativeTextTemplateModel nativeTextTemplateModel = (NativeTextTemplateModel) aLambdaS543S0200000_18.l0;
        if (nativeTextTemplateModel != null) {
            lValueOf = Long.valueOf(nativeTextTemplateModel.getTemplateId());
        } else {
            lValueOf = null;
        }
        final String strValueOf = String.valueOf(lValueOf);
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(strValueOf) { // from class: X.0T8L

            @SerializedName("template_id")
            public final String LIZJ;

            {
                super("native_text", Boolean.TRUE);
                this.LIZJ = strValueOf;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        int iLIZ;
        NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS543S0200000_18.l0).LJIIIZ();
        if (nLEModelLJIIIZ != null && ((SlotEditComponent) aLambdaS543S0200000_18.l1).getState().LJIIIZ != (iLIZ = C724850SOq.LIZ(nLEModelLJIIIZ.LJJJLL().LJJLIIIJILLIZJL()))) {
            if (iLIZ > ((SlotEditComponent) aLambdaS543S0200000_18.l1).getState().LJIIIZ) {
                ((SlotEditComponent) aLambdaS543S0200000_18.l1).Nt();
            }
            ((SlotEditComponent) aLambdaS543S0200000_18.l1).setState(new ALambdaS31S0001000_16(iLIZ, 22));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        boolean z;
        if (!C0TSQ.LIZJ(((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).getCreationData()) && CreationReviewerExtKt.LLZZLLIL(((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).getCreationData())) {
            ObjectContainer objectContainer = (ObjectContainer) aLambdaS543S0200000_18.l0;
            Activity activityLJ = C2274291DtI.LJ((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) activityLJ;
            UnifyEditorTrimPanelComponent unifyEditorTrimPanelComponent = (UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1;
            MutableStateContainer<C1EKF> sceneStatesContainer = unifyEditorTrimPanelComponent.getSceneStatesContainer();
            if (!CreationReviewerExtKt.LLZZZIL(((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).getCreationData()) && !CreationReviewerExtKt.a(((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1).getCreationData())) {
                z = false;
            } else {
                z = true;
            }
            return new UnifyEditorTrimMultiClipLogicStrategy(objectContainer, fragmentActivity, unifyEditorTrimPanelComponent, sceneStatesContainer, z);
        }
        ObjectContainer objectContainer2 = (ObjectContainer) aLambdaS543S0200000_18.l0;
        Activity activityLJ2 = C2274291DtI.LJ((UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1);
        Intrinsics.checkNotNull(activityLJ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        UnifyEditorTrimPanelComponent unifyEditorTrimPanelComponent2 = (UnifyEditorTrimPanelComponent) aLambdaS543S0200000_18.l1;
        return new UnifyEditorTrimMultiPackLogicStrategy(objectContainer2, (FragmentActivity) activityLJ2, unifyEditorTrimPanelComponent2, unifyEditorTrimPanelComponent2.getSceneStatesContainer());
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData());
        List<C0TQU> listLJFF = C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).getCreationData(), false, false);
        final Boolean boolValueOf = Boolean.valueOf(((TemplateBindOperation) ((BaseOperation) aLambdaS543S0200000_18.l0)).LJIIIIZZ());
        final String str = ((TemplateBindOperation) ((BaseOperation) aLambdaS543S0200000_18.l0)).LIZLLL;
        if (str == null) {
            str = "error";
        }
        final Integer numValueOf = Integer.valueOf(CreationReviewerExtKt.LJLJI(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).getCreationData()));
        final Boolean boolValueOf2 = Boolean.valueOf(CreationReviewerExtKt.LJZL(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData()));
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(boolValueOf, str, numValueOf, boolValueOf2) { // from class: X.0T8I

            @SerializedName("template_id")
            public final String LIZJ;

            @SerializedName("smart_video_type")
            public final Integer LIZLLL;

            @SerializedName("has_effect_music")
            public final Boolean LJ;

            {
                this.LIZJ = str;
                this.LIZLLL = numValueOf;
                this.LJ = boolValueOf2;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData());
        List<C0TQU> listLJFF = C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).getCreationData(), false, false);
        final String uuid = ((InterfaceC741680SwN) aLambdaS543S0200000_18.l0).getData().getUuid();
        final String strLJIJ = C0TQG.LJIJ(((InterfaceC741680SwN) aLambdaS543S0200000_18.l0).getMode());
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(uuid, strLJIJ) { // from class: X.0T8G

            @SerializedName("pack_id")
            public final String LIZJ;

            @SerializedName("pack_mode")
            public final String LIZLLL;

            {
                super("pack_mode_change", Boolean.TRUE);
                this.LIZJ = uuid;
                this.LIZLLL = strLJIJ;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        final String musicId;
        AVMusic aVMusic;
        String creationId = ((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).s0().getCreationData());
        boolean z = false;
        List<C0TQU> listLJFF = C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).getCreationData(), false, false);
        if (((C723090SHw) aLambdaS543S0200000_18.l0) != null) {
            z = true;
        }
        final Boolean boolValueOf = Boolean.valueOf(z);
        C723090SHw c723090SHw = (C723090SHw) aLambdaS543S0200000_18.l0;
        if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
            musicId = aVMusic.getMusicId();
        } else {
            musicId = null;
        }
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(boolValueOf, musicId) { // from class: X.0T8D

            @SerializedName("music_id")
            public final String LIZJ;

            {
                this.LIZJ = musicId;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String creationId = ((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        CreationData creationData = ((CreationXBizEditComponent) aLambdaS543S0200000_18.l1).getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String shootWay = creationData.getEditReportModel().getShootWay();
        String str = "error";
        if (shootWay == null) {
            shootWay = "error";
        }
        String enterFrom = creationData.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        C0TQS c0tqs = new C0TQS(shootWay, str, C0TQG.LIZIZ(creationData));
        C761100Tmb c761100Tmb = new C761100Tmb(((C698670RLy) aLambdaS543S0200000_18.l0).LIZLLL, "shoot", null);
        C698670RLy c698670RLy = (C698670RLy) aLambdaS543S0200000_18.l0;
        c761100Tmb.LJIILLIIL(Integer.valueOf(c698670RLy.LIZ));
        c761100Tmb.LJIIJJI(Integer.valueOf(c698670RLy.LIZIZ));
        return new C1ICE(creationId, c0tqs, "hd_photo", null, CollectionsKt__CollectionsJVMKt.listOf(c761100Tmb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        TextPaint paint;
        String string = ((Context) aLambdaS543S0200000_18.l0).getString(R.string.__res_0x7f112678);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Pair pair = new Pair(29, 37);
        Context context = (Context) aLambdaS543S0200000_18.l0;
        C1DRD c1drd = new C1DRD();
        Context context2 = (Context) aLambdaS543S0200000_18.l0;
        Function0 function0 = (Function0) aLambdaS543S0200000_18.l1;
        String string2 = context2.getString(R.string.__res_0x7f11267a);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string2;
        c2260271DSc.LIZ = string;
        c1drd.LIZIZ(context2.getString(R.string.__res_0x7f11b4d9), new DialogInterface.OnClickListener() { // from class: X.0TfQ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        if (function0 != null) {
            c1drd.LIZ(context2.getString(R.string.__res_0x7f112677), new ACListenerS545S0100000_18(function0, 0));
        }
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1508, c1drd);
        Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
        if (buttonLIZLLL != null && (paint = buttonLIZLLL.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
        if (textViewLIZ != null) {
            DraftMonitorLog.LJIIJ(textViewLIZ, string, pair);
        }
        interfaceC428000GjbLIZ.show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        List<ImageUrlStruct> list;
        CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) aLambdaS543S0200000_18.l1;
        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null && (aweme = createAwemeResponse.aweme) != null && (list = aweme.images) != null) {
            CreationData creationData = (CreationData) aLambdaS543S0200000_18.l0;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ImageUrlStruct imageUrlStruct = (ImageUrlStruct) obj;
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), i);
                if (imageUrlStruct.video != null && infiniPackData != null && !TextUtils.isEmpty(C0TGL.LIZJ(infiniPackData).getVideoId()) && !TextUtils.isEmpty(C0TGL.LIZJ(infiniPackData).getOutputPath())) {
                    LocalVideoPlayerManager.LIZLLL().LJII(C0TGL.LIZJ(infiniPackData).getOutputPath(), Integer.valueOf(C0TGL.LIZJ(infiniPackData).getWidth()), Integer.valueOf(C0TGL.LIZJ(infiniPackData).getHeight()), aweme, imageUrlStruct);
                }
                i = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        CreationData creationData = (CreationData) aLambdaS543S0200000_18.l0;
        C0TZC c0tzc = (C0TZC) aLambdaS543S0200000_18.l1;
        InfiniPackData pack = c0tzc.LIZIZ.LIZIZ;
        NLEVideoEncodeSettings nLEVideoEncodeSettings = c0tzc.LJ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        boolean z = true;
        VideoQualityWatchDog.LJIL(creationData, pack, true, true);
        String originResourcePath = null;
        if (nLEVideoEncodeSettings != null) {
            VideoQualityWatchDog.LJJI(nLEVideoEncodeSettings, null, creationData, pack);
        }
        final UploadData.Image imageUploadData = pack.getSyntheticData().getImageUploadData();
        List listLIZLLL = VideoQualityWatchDog.LIZLLL(creationData);
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) pack.getOriginDataList());
        if (infiniClipOriginalData != null) {
            originResourcePath = infiniClipOriginalData.getOriginResourcePath();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(imageUploadData.getWidth());
        sb.append('*');
        sb.append(imageUploadData.getHeight());
        String strRelease = StringBuilderCache.release(sb);
        long size = imageUploadData.getSize() / 1024;
        String uuid = pack.getUuid();
        if (nLEVideoEncodeSettings == null) {
            z = false;
        }
        listLIZLLL.add(new PublishStageImageSceneParams(null, strRelease, originResourcePath, Long.valueOf(size), uuid, Boolean.valueOf(z), imageUploadData.getColorSpace(), imageUploadData.getMimeType(), null));
        VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0T7d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Result.m1866constructorimpl(C2268221DjV.LIZ().LJLIIL().LJ(imageUploadData.getOutputPath(), VqScoreFrom.COMPILE_FILE));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchPublishImageResult$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        C2268221DjV.LIZ().LJJZ().LIZ(C718210Rzc.LIZ((PublishData) aLambdaS543S0200000_18.l0), true);
        ((PublishData) aLambdaS543S0200000_18.l0).getPublishModel().setShootCameraSource(0);
        PublishData publishData = (PublishData) aLambdaS543S0200000_18.l0;
        if (publishData instanceof EditModelPublishData) {
            VideoPublishEditModel editModel = ((EditModelPublishData) publishData).getEditModel();
            editModel.isSendToMultiUser = false;
            editModel.setEditPageIMShare(false);
        } else if (publishData instanceof CreationDataPublishData) {
            ((CreationDataPublishData) publishData).getCreationData();
        } else {
            throw new IllegalStateException();
        }
        PublishData publishData2 = (PublishData) aLambdaS543S0200000_18.l0;
        Function0 function0 = (Function0) aLambdaS543S0200000_18.l1;
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.start("tool_performance_click_to_publish", "start");
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(new ALambdaS849S0100000_18(publishData2, 962));
        aVPerformance.step("tool_performance_click_to_publish", "prepareGoPublish");
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        AVLocationBundle aVLocationBundleLIZIZ = C1GAI.LIZIZ(9, applicationLIZIZ);
        if (aVLocationBundleLIZIZ != null) {
            publishData2.getPositionData().setLatitude(String.valueOf(aVLocationBundleLIZIZ.getLatitude()));
            publishData2.getPositionData().setLongitude(String.valueOf(aVLocationBundleLIZIZ.getLongitude()));
        }
        function0.invoke();
        aVPerformance.step("tool_performance_click_to_publish", "shortCutPublishSchoolCircle");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074 A[PHI: r3
      0x0074: PHI (r3v2 X.0CXm) = (r3v1 X.0CXm), (r3v4 X.0CXm) binds: [B:24:0x00bc, B:13:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS543S0200000_18 r11) {
        /*
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            java.lang.Object r0 = r11.l0
            X.0TDI r0 = (X.C0TDI) r0
            X.0TDv r5 = r0.LIZLLL
            java.lang.Object r0 = r11.l1
            com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem r0 = (com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem) r0
            X.0TA9 r6 = r0.LJIJ()
            r5.getClass()
            java.lang.String r0 = "settingConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.aweme.paas.CallScope r11 = new com.ss.aweme.paas.CallScope
            r11.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r11.getHasMatched()
            if (r0 != 0) goto Lc3
            com.ss.aweme.paas.CallResult r4 = r11.getCallResult()
            X.0CXm r0 = X.C747940TFl.LIZ
            com.ss.android.ugc.aweme.publish.settings.PublishSettingName r10 = r6.LIZ
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.Map<com.ss.android.ugc.aweme.publish.settings.PublishSettingName, X.0CXm> r1 = X.C747940TFl.LIZIZ
            java.lang.Object r3 = r1.get(r10)
            X.0CXm r3 = (X.C319470CXm) r3
            java.lang.String r7 = "PublishSettingCommonConfigManager"
            r9 = 0
            java.lang.String r8 = "getConfigSync: "
            if (r3 != 0) goto L91
            X.0CXm r3 = X.C747940TFl.LIZ(r10)
            if (r3 != 0) goto L8f
            X.0CXm r0 = X.C747940TFl.LIZ
        L4a:
            r1.put(r10, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r8)
            java.lang.String r0 = r10.getUniqueName()
            r1.append(r0)
            java.lang.String r0 = " get from ab, fansCountLimit="
            r1.append(r0)
            if (r3 == 0) goto L66
            java.lang.Integer r9 = r3.LIZ()
        L66:
            r1.append(r9)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0GHI r0 = X.C0GHI.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r0, r7, r1)
            if (r3 == 0) goto Lbf
        L74:
            java.lang.Integer r3 = r3.LIZ()
            if (r3 == 0) goto Lbf
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.LIZ
            int r1 = r0.getFansCount()
            int r0 = r3.intValue()
            if (r1 < r0) goto L8c
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r0 = com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition.PUBLISH_EXTEND_AREA
        L88:
            r2.<init>(r0)
            return r2
        L8c:
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r0 = com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition.ADVANCE_SETTINGS_PANEL
            goto L88
        L8f:
            r0 = r3
            goto L4a
        L91:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r8)
            java.lang.String r0 = r10.getUniqueName()
            r1.append(r0)
            java.lang.String r0 = " get from cache, fansCountLimit="
            r1.append(r0)
            java.lang.Integer r0 = r3.LIZ()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0GHI r0 = X.C0GHI.LIZIZ
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r0, r7, r1)
            X.0CXm r0 = X.C747940TFl.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lbf
            goto L74
        Lbf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r4.value = r0
        Lc3:
            r11.getCallResult()
            com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r0 = r5.LIZ(r6)
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS543S0200000_18.invoke$4(kotlin.jvm.internal.ALambdaS543S0200000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Boolean boolIsPortrait;
        HashMap map = new HashMap();
        SearchPropMobEvent searchPropMobEvent = (SearchPropMobEvent) aLambdaS543S0200000_18.l1;
        CreationData creationData = (CreationData) aLambdaS543S0200000_18.l0;
        SearchPropMobEvent.GenericEffectShow genericEffectShow = (SearchPropMobEvent.GenericEffectShow) searchPropMobEvent;
        map.put("search_id", genericEffectShow.getSearchId());
        map.put("search_method", genericEffectShow.getSearchMethod());
        map.put("is_panel_unfold", genericEffectShow.getPanelUnfold());
        map.put("draft_id", String.valueOf(creationData.getEditReportModel().getDraftId()));
        String effectId = genericEffectShow.getEffect().getEffectId();
        if (effectId == null) {
            effectId = "";
        }
        map.put("prop_id", effectId);
        map.put("impr_position", String.valueOf(genericEffectShow.getIndex()));
        map.put("tab_name", "search");
        map.put("enter_method", "click_main_panel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("编辑页_prop_panel_面板_");
        sb.append(genericEffectShow.getSearchMethod());
        map.put("prop_selected_from", StringBuilderCache.release(sb));
        boolean zLIZ = C692320Qyx.LIZ();
        String str = ProfileManager.VERSION;
        if (zLIZ) {
            map.put("is_teen_mode", ProfileManager.VERSION);
        }
        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(creationData);
        if (mvMobModelLJJLIIIJLLLLLLLZ != null && (boolIsPortrait = mvMobModelLJJLIIIJLLLLLLLZ.isPortrait()) != null) {
            if (boolIsPortrait.booleanValue()) {
                str = "0";
            }
            map.put("is_non_portrait", str);
        }
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Effect effect;
        Integer num;
        String tabType;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect2 = ((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).H0;
        if (effect2 == null || !GenericTemplateExtKt.isTemplateTypeOfGeneric(effect2)) {
            Integer num2 = ((C714730Ru0) aLambdaS543S0200000_18.l0).LIZIZ;
            if (num2 != null && num2.intValue() == 9 && (num = ((C714730Ru0) aLambdaS543S0200000_18.l0).LIZJ) != null && num.intValue() == 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                EditSlideGenericPerfMonitor.LIZLLL(((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).H0, jCurrentTimeMillis);
                InterfaceC741680SwN interfaceC741680SwN = ((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).W;
                if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                    tabType = editPageSlideEffectMobModel.getTabType();
                } else {
                    tabType = null;
                }
                ThreadExtensionKt.LIZIZ(new ALambdaS36S1100100_18((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1, (InfiniSlideLogicComponent<C0UA5>) jCurrentTimeMillis, (long) tabType, (String) 2));
                InfiniSlideLogicComponent infiniSlideLogicComponent = (InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1;
                InterfaceC731390Sfm interfaceC731390Sfm = (InterfaceC731390Sfm) infiniSlideLogicComponent.findReadyComponent(infiniSlideLogicComponent, InterfaceC731390Sfm.class);
                if (interfaceC731390Sfm != null && interfaceC731390Sfm.Ex0() && !((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).x0().isPlaying()) {
                    ((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).x0().rW(C2402041Itr.LIZIZ);
                }
                ((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).f13318O.LJI(Boolean.TRUE);
            } else {
                Integer num3 = ((C714730Ru0) aLambdaS543S0200000_18.l0).LIZIZ;
                if (num3 != null && num3.intValue() == 3) {
                    Effect effect3 = ((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).H0;
                    if (effect3 != null) {
                        EffectPlatformExtension.LJFF(effect3, "edit", true);
                    }
                } else {
                    Integer num4 = ((C714730Ru0) aLambdaS543S0200000_18.l0).LIZIZ;
                    if (num4 != null && num4.intValue() == 4 && (effect = ((InfiniSlideLogicComponent) aLambdaS543S0200000_18.l1).H0) != null) {
                        EffectPlatformExtension.LJFF(effect, "edit", false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        if (!((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).U0().isPlaying()) {
            ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).U0().rW(C2402051Its.LIZIZ);
        }
        ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).G = ((C731310Sfe) ((Pair) aLambdaS543S0200000_18.l0).getSecond()).LIZLLL;
        ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).H = ((C731310Sfe) ((Pair) aLambdaS543S0200000_18.l0).getSecond()).LJIIIIZZ - ((C731310Sfe) ((Pair) aLambdaS543S0200000_18.l0).getSecond()).LJII;
        ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).I = ((C731310Sfe) ((Pair) aLambdaS543S0200000_18.l0).getSecond()).LJIIIZ - ((C731310Sfe) ((Pair) aLambdaS543S0200000_18.l0).getSecond()).LJI;
        ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).f13396J = ((C731310Sfe) ((Pair) aLambdaS543S0200000_18.l0).getSecond()).LJIIJ;
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1;
        infiniPixelTemplateComponent.K = infiniPixelTemplateComponent.dc() + ((InfiniPixelTemplateComponent) aLambdaS543S0200000_18.l1).U;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        boolean z;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS543S0200000_18.l1;
        List<EditVideoSegment> videoSegment = ((EditPreviewInfo) aLambdaS543S0200000_18.l0).getVideoList();
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoSegment, 10));
        Iterator<T> it = videoSegment.iterator();
        while (it.hasNext()) {
            arrayList.add(((EditVideoSegment) it.next()).getVideoPath());
        }
        VideoQualityParams videoQualityParamsLJIIJJI = VideoQualityWatchDog.LJIIJJI(shortVideoContext);
        List<SourceStageRecordSegmentParams> sourceRecordParamsList = videoQualityParamsLJIIJJI.getSourceRecordParamsList();
        if (sourceRecordParamsList == null) {
            sourceRecordParamsList = new ArrayList<>();
            videoQualityParamsLJIIJJI.setSourceRecordParamsList(sourceRecordParamsList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : sourceRecordParamsList) {
            if (CollectionsKt___CollectionsKt.contains(arrayList, ((SourceStageRecordSegmentParams) obj).getMaterialId())) {
                arrayList2.add(obj);
            }
        }
        List<SourceStageImportSceneParams> sourceImportParamsList = VideoQualityWatchDog.LJIIJJI(shortVideoContext).getSourceImportParamsList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : sourceImportParamsList) {
            if (CollectionsKt___CollectionsKt.contains(arrayList, ((SourceStageImportSceneParams) obj2).getMaterialId())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((SourceStageImportSceneParams) it2.next()).getMaterialId());
        }
        VideoQualityParams videoQualityParamsLJIIJJI2 = VideoQualityWatchDog.LJIIJJI(shortVideoContext);
        List<SourceStageRecordSegmentParams> sourceRecordParamsList2 = videoQualityParamsLJIIJJI2.getSourceRecordParamsList();
        if (sourceRecordParamsList2 == null) {
            sourceRecordParamsList2 = new ArrayList<>();
            videoQualityParamsLJIIJJI2.setSourceRecordParamsList(sourceRecordParamsList2);
        }
        sourceRecordParamsList2.clear();
        sourceRecordParamsList2.addAll(arrayList2);
        List<SourceStageImportSceneParams> sourceImportParamsList2 = VideoQualityWatchDog.LJIIJJI(shortVideoContext).getSourceImportParamsList();
        sourceImportParamsList2.clear();
        sourceImportParamsList2.addAll(arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : videoSegment) {
            if (true ^ arrayList4.contains(((EditVideoSegment) obj3).getVideoPath())) {
                arrayList5.add(obj3);
            }
        }
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            final EditVideoSegment editVideoSegment = (EditVideoSegment) it3.next();
            String videoPath = editVideoSegment.getVideoPath();
            VideoQualityMaterialType videoQualityMaterialType = VideoQualityMaterialType.VIDEO;
            final SourceStageRecordSegmentParams sourceStageRecordSegmentParams = new SourceStageRecordSegmentParams(videoPath, editVideoSegment.getVideoFileInfo().getFps(), editVideoSegment.getVideoFileInfo().getResolution(), editVideoSegment.getVideoFileInfo().getBitrate(), 0L, videoQualityMaterialType.getLabel());
            sourceRecordParamsList2.add(sourceStageRecordSegmentParams);
            String videoPath2 = editVideoSegment.getVideoPath();
            String videoPath3 = editVideoSegment.getVideoPath();
            final SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, editVideoSegment.getVideoFileInfo().getResolution(), String.valueOf(editVideoSegment.getVideoFileInfo().getBitrate()), String.valueOf(editVideoSegment.getVideoFileInfo().getFps()), null, null, null, null, videoPath2, videoQualityMaterialType.getLabel(), null, null, videoPath3, null);
            sourceImportParamsList2.add(sourceStageImportSceneParams);
            ExecutorService executorService2 = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0Tbr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService executorService3 = VideoQualityWatchDog.LIZ;
                    EditVideoSegment editVideoSegment2 = editVideoSegment;
                    SourceStageRecordSegmentParams sourceStageRecordSegmentParams2 = sourceStageRecordSegmentParams;
                    SourceStageImportSceneParams sourceStageImportSceneParams2 = sourceStageImportSceneParams;
                    try {
                        if (editVideoSegment2.getVideoFileInfo().getBitrate() == 0) {
                            VideoFileInfo videoFileInfoLJIIL = EditPageModelExtension.LJIIL(editVideoSegment2.getVideoPath());
                            sourceStageRecordSegmentParams2.setRuntimeShotOutputBitrate(videoFileInfoLJIIL.getBitrate());
                            sourceStageRecordSegmentParams2.setRuntimeShotOutputFps(videoFileInfoLJIIL.getFps());
                            sourceStageImportSceneParams2.setFileSourceBitrate(String.valueOf(videoFileInfoLJIIL.getBitrate()));
                            sourceStageImportSceneParams2.setFileSourceFps(String.valueOf(videoFileInfoLJIIL.getFps()));
                        }
                        long length = C1898770zOy.LIZ(editVideoSegment2.getVideoPath(), true).length() / 1024;
                        sourceStageRecordSegmentParams2.setRuntimeShotOutputFileSize(length);
                        sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(length));
                        Result.m1866constructorimpl(Long.valueOf(length));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchSourceRecordOutput$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
        List<VideoQualityDowngradeParams> downgradeParams = VideoQualityWatchDog.LJIIJJI(shortVideoContext).getDowngradeParams();
        downgradeParams.clear();
        Iterator<T> it4 = videoSegment.iterator();
        while (it4.hasNext()) {
            String videoPath4 = ((EditVideoSegment) it4.next()).getVideoPath();
            if (RecordVideoSizeManager.LIZIZ() != 1 && !RecordVideoSizeManager.LIZLLL) {
                z = false;
            } else {
                z = true;
            }
            VideoQualityDowngradeParams videoQualityDowngradeParams = new VideoQualityDowngradeParams(videoPath4, Boolean.valueOf(z), null, null, null, Boolean.valueOf(RecordVideoSizeManager.LJFF));
            if (Intrinsics.areEqual(videoQualityDowngradeParams.getHasPreEditDowngrade(), Boolean.TRUE)) {
                AbstractC704760Rdv c704800Rdz = RecordVideoSizeManager.LJ;
                if (c704800Rdz == null) {
                    c704800Rdz = new C704800Rdz();
                }
                videoQualityDowngradeParams.setPreEditDowngradeReason(c704800Rdz.LIZ);
            }
            downgradeParams.add(videoQualityDowngradeParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String strLJLILLLLZI;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV reversedAVFile;
        String strLJ;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLEResourceAV reversedAVFile2;
        String strLJ2;
        if (!((AwemeDraft) aLambdaS543S0200000_18.l0).LLJILJILJ() && (strLJLILLLLZI = ((AwemeDraft) aLambdaS543S0200000_18.l0).LJLILLLLZI()) != null && !StringsKt__StringsKt.isBlank(strLJLILLLLZI)) {
            String str = C1FEY.LIZIZ;
            String strLIZ = C427920GjT.LIZ(((DraftPathService) aLambdaS543S0200000_18.l1).LIZLLL(DraftResourceType.MULTI_EDIT));
            NLEEditor nLEEditorLIZ = C0SRG.LIZ();
            nLEEditorLIZ.LJIILIIL(((AwemeDraft) aLambdaS543S0200000_18.l0).LJLILLLLZI());
            NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
            if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    if (C0TXF.LJ(next)) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
                        if (arrayListLJJLIIIJLLLLLLLZ2 != null) {
                            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                            while (it2.hasNext()) {
                                NLETrackSlot next2 = it2.next();
                                if (next2.LJJLIIIJILLIZJL() != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL())) != null && (reversedAVFile = nLESegmentVideoDynamicCast.getReversedAVFile()) != null && (strLJ = reversedAVFile.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                                    Intrinsics.checkNotNull(str);
                                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJ, strLIZ, str, false, 4, (Object) null);
                                    if (!Intrinsics.areEqual(strLJ, strReplace$default) && FileUtils.LIZJ(strReplace$default)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strReplace$default));
                                    }
                                }
                            }
                        }
                    } else if (C0TXF.LIZJ(next) && (arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ()) != null) {
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it3.hasNext()) {
                            NLETrackSlot next3 = it3.next();
                            if (next3.LJJLIIIJILLIZJL() != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next3.LJJLIIIJILLIZJL())) != null && (reversedAVFile2 = nLESegmentAudioDynamicCast.getReversedAVFile()) != null && (strLJ2 = reversedAVFile2.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ2)) {
                                Intrinsics.checkNotNull(str);
                                String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strLJ2, strLIZ, str, false, 4, (Object) null);
                                if (!Intrinsics.areEqual(strLJ2, strReplace$default2) && FileUtils.LIZJ(strReplace$default2)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strReplace$default2));
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String strLJLILLLLZI;
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceAV reversedAVFile;
        String strLJ;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLEResourceAV reversedAVFile2;
        String strLJ2;
        if (!((AwemeDraft) aLambdaS543S0200000_18.l0).LLJILJILJ() && (strLJLILLLLZI = ((AwemeDraft) aLambdaS543S0200000_18.l0).LJLILLLLZI()) != null && !StringsKt__StringsKt.isBlank(strLJLILLLLZI)) {
            String str = C1FEY.LIZIZ;
            String strLIZ = C427920GjT.LIZ(((DraftPathService) aLambdaS543S0200000_18.l1).LIZLLL(DraftResourceType.MULTI_EDIT));
            NLEEditor nLEEditorLIZ = C0SRG.LIZ();
            nLEEditorLIZ.LJIILIIL(((AwemeDraft) aLambdaS543S0200000_18.l0).LJLILLLLZI());
            NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
            if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null) {
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    if (C0TXF.LJ(next)) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
                        if (arrayListLJJLIIIJLLLLLLLZ2 != null) {
                            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                            while (it2.hasNext()) {
                                NLETrackSlot next2 = it2.next();
                                if (next2.LJJLIIIJILLIZJL() != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL())) != null && (reversedAVFile = nLESegmentVideoDynamicCast.getReversedAVFile()) != null && (strLJ = reversedAVFile.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                                    Intrinsics.checkNotNull(str);
                                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJ, strLIZ, str, false, 4, (Object) null);
                                    if (!Intrinsics.areEqual(strLJ, strReplace$default) && FileUtils.LIZJ(strReplace$default)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strReplace$default));
                                    }
                                }
                            }
                        }
                    } else if (C0TXF.LIZJ(next) && (arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ()) != null) {
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it3.hasNext()) {
                            NLETrackSlot next3 = it3.next();
                            if (next3.LJJLIIIJILLIZJL() != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next3.LJJLIIIJILLIZJL())) != null && (reversedAVFile2 = nLESegmentAudioDynamicCast.getReversedAVFile()) != null && (strLJ2 = reversedAVFile2.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ2)) {
                                Intrinsics.checkNotNull(str);
                                String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strLJ2, strLIZ, str, false, 4, (Object) null);
                                if (!Intrinsics.areEqual(strLJ2, strReplace$default2) && FileUtils.LIZJ(strReplace$default2)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strReplace$default2));
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        VideoQualityMaterialType videoQualityMaterialType;
        String strValueOf;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        CreationData creationData = ((ADVEditorLegacyLogicComponent) aLambdaS543S0200000_18.l1).getCreationData();
        List<InfiniClipOriginalData> clips = ((InterfaceC741680SwN) aLambdaS543S0200000_18.l0).getData().getOriginDataList();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(clips, "clips");
        C756600TfL.LIZLLL("AdvancedEdit watchSourceImportList");
        VideoQualityWatchDog.LJIIJ(creationData).getSourceRecordParamsList().clear();
        for (final InfiniClipOriginalData infiniClipOriginalData : clips) {
            if (infiniClipOriginalData.getFrom() == InfiniResourceFrom.SHOOT) {
                String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                String label = VideoQualityMaterialType.VIDEO.getLabel();
                int originFps = infiniClipOriginalData.getOriginFps();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(infiniClipOriginalData.getOriginWidth());
                sb.append('*');
                sb.append(infiniClipOriginalData.getOriginHeight());
                final SourceStageRecordSegmentParams sourceStageRecordSegmentParams = new SourceStageRecordSegmentParams(originResourcePath, originFps, StringBuilderCache.release(sb), infiniClipOriginalData.getOriginBitrate(), 0L, label);
                ExecutorService executorService2 = VideoQualityWatchDog.LIZ;
                VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0Tbw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            sourceStageRecordSegmentParams.setRuntimeShotOutputFileSize(C1898770zOy.LIZ(infiniClipOriginalData.getOriginAbsolutePath(), true).length() / 1024);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchSourceImportListForAdvancedEdit$1$1$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            }
        }
        List<SourceStageImportSceneParams> originalImportParamsList = VideoQualityWatchDog.LJIIJ(creationData).getOriginalImportParamsList();
        originalImportParamsList.clear();
        for (InfiniClipOriginalData infiniClipOriginalData2 : clips) {
            if (infiniClipOriginalData2.getFrom() != InfiniResourceFrom.SHOOT) {
                SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
                sourceStageImportSceneParams.setMaterialId(infiniClipOriginalData2.getOriginResourcePath());
                InfiniResourceMode type = infiniClipOriginalData2.getType();
                InfiniResourceMode infiniResourceMode = InfiniResourceMode.IMAGE;
                if (type == infiniResourceMode) {
                    videoQualityMaterialType = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType = VideoQualityMaterialType.VIDEO;
                }
                sourceStageImportSceneParams.setMaterialType(videoQualityMaterialType.getLabel());
                sourceStageImportSceneParams.setRuntimeIsFastImport(infiniClipOriginalData2.isFastImport());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(infiniClipOriginalData2.getOriginWidth());
                sb2.append('*');
                sb2.append(infiniClipOriginalData2.getOriginHeight());
                sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb2));
                if (infiniClipOriginalData2.getType() == infiniResourceMode) {
                    strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                } else {
                    strValueOf = String.valueOf(infiniClipOriginalData2.getOriginBitrate());
                }
                sourceStageImportSceneParams.setFileSourceBitrate(strValueOf);
                sourceStageImportSceneParams.setFileSourceFps(String.valueOf(infiniClipOriginalData2.getOriginFps()));
                sourceStageImportSceneParams.setFileSourceFileSize(Long.valueOf(infiniClipOriginalData2.getOriginFileSize() / 1024));
                originalImportParamsList.add(sourceStageImportSceneParams);
            }
        }
        List<SourceStageImportSceneParams> sourceImportParamsList = VideoQualityWatchDog.LJIIJ(creationData).getSourceImportParamsList();
        sourceImportParamsList.clear();
        sourceImportParamsList.addAll(originalImportParamsList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        Object next;
        Object next2;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS543S0200000_18.l0;
        List<ClipComposer> result = ((PackComposer) CollectionsKt___CollectionsKt.first((List) ((InfiniComposerShootPhotoBuilder) aLambdaS543S0200000_18.l1).LIZJ.getPacks())).getClips();
        Intrinsics.checkNotNullParameter(result, "result");
        if (shortVideoContext != null) {
            List<SourceStageImportSceneParams> sourceImportParamsList = VideoQualityWatchDog.LJIIJJI(shortVideoContext).getSourceImportParamsList();
            sourceImportParamsList.clear();
            VideoQualityParams videoQualityParamsLJIIJJI = VideoQualityWatchDog.LJIIJJI(shortVideoContext);
            final SourceStageShootLivePhotoParams sourceShootLivePhotoParams = videoQualityParamsLJIIJJI.getSourceShootLivePhotoParams();
            if (sourceShootLivePhotoParams == null) {
                sourceShootLivePhotoParams = new SourceStageShootLivePhotoParams(null, null);
                videoQualityParamsLJIIJJI.setSourceShootLivePhotoParams(sourceShootLivePhotoParams);
            }
            Iterator<T> it = result.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ClipComposer) next).getType() == InfiniResourceMode.IMAGE) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            final ClipComposer clipComposer = (ClipComposer) next;
            ExecutorService executorService2 = VideoQualityWatchDog.LIZ;
            if (clipComposer != null) {
                String fileUri = clipComposer.getFileUri();
                VideoQualityMaterialType videoQualityMaterialType = VideoQualityMaterialType.LIVEPHOTO_IMAGE;
                String label = videoQualityMaterialType.getLabel();
                boolean zIsHDR = clipComposer.isHDR();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(clipComposer.getOriginWidth());
                sb.append('*');
                sb.append(clipComposer.getOriginHeight());
                long j = 1024;
                sourceShootLivePhotoParams.setRuntimeLivePhotoShootParams(new SourceStageShootSceneParams(zIsHDR, StringBuilderCache.release(sb), null, fileUri, label, Long.valueOf(clipComposer.getOriginFileSize() / j), null));
                final SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
                sourceStageImportSceneParams.setMaterialId(clipComposer.getFileUri());
                sourceStageImportSceneParams.setMaterialType(videoQualityMaterialType.getLabel());
                sourceStageImportSceneParams.setRuntimeIsFastImport(true);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(clipComposer.getOriginWidth());
                sb2.append('*');
                sb2.append(clipComposer.getOriginHeight());
                sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb2));
                sourceStageImportSceneParams.setFileSourceBitrate(GeckoXAdapter.INVALID_BUCKET_ID);
                sourceStageImportSceneParams.setFileSourceFps(GeckoXAdapter.INVALID_BUCKET_ID);
                sourceStageImportSceneParams.setFileSourceFileSize(Long.valueOf(clipComposer.getOriginFileSize() / j));
                sourceStageImportSceneParams.setMaterialPathEdited(clipComposer.getFileUrl());
                sourceImportParamsList.add(sourceStageImportSceneParams);
                C2268221DjV.LIZ().LJLIIL().LIZJ(clipComposer.getFileUrl(), VqScoreFrom.LIVE_PHOTO);
                VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0Tbt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SourceStageShootLivePhotoParams sourceStageShootLivePhotoParams = sourceShootLivePhotoParams;
                        ClipComposer clipComposer2 = clipComposer;
                        SourceStageImportSceneParams sourceStageImportSceneParams2 = sourceStageImportSceneParams;
                        try {
                            if (clipComposer2.getOriginFileSize() == 0) {
                                long length = C1898770zOy.LIZ(clipComposer2.getFileUrl(), true).length() / 1024;
                                SourceStageShootSceneParams runtimeLivePhotoShootParams = sourceStageShootLivePhotoParams.getRuntimeLivePhotoShootParams();
                                if (runtimeLivePhotoShootParams != null) {
                                    runtimeLivePhotoShootParams.setRuntimeFileSize(Long.valueOf(length));
                                }
                                sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(length));
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchSourceShootLivephoto$1$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            }
            Iterator<T> it2 = result.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((ClipComposer) next2).getType() == InfiniResourceMode.VIDEO) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            final ClipComposer clipComposer2 = (ClipComposer) next2;
            if (clipComposer2 != null) {
                String fileUri2 = clipComposer2.getFileUri();
                VideoQualityMaterialType videoQualityMaterialType2 = VideoQualityMaterialType.LIVEPHOTO_VIDEO;
                String label2 = videoQualityMaterialType2.getLabel();
                int originFps = clipComposer2.getOriginFps();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(clipComposer2.getOriginWidth());
                sb3.append('*');
                sb3.append(clipComposer2.getOriginHeight());
                long j2 = 1024;
                sourceShootLivePhotoParams.setRuntimeLivePhotoRecordParams(new SourceStageRecordSegmentParams(fileUri2, originFps, StringBuilderCache.release(sb3), clipComposer2.getOriginBitrate(), clipComposer2.getOriginFileSize() / j2, label2));
                final SourceStageImportSceneParams sourceStageImportSceneParams2 = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
                sourceStageImportSceneParams2.setMaterialId(clipComposer2.getFileUri());
                sourceStageImportSceneParams2.setMaterialType(videoQualityMaterialType2.getLabel());
                sourceStageImportSceneParams2.setRuntimeIsFastImport(true);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(clipComposer2.getOriginWidth());
                sb4.append('*');
                sb4.append(clipComposer2.getOriginHeight());
                sourceStageImportSceneParams2.setFileSourceResolution(StringBuilderCache.release(sb4));
                sourceStageImportSceneParams2.setFileSourceBitrate(String.valueOf(clipComposer2.getOriginBitrate()));
                sourceStageImportSceneParams2.setFileSourceFps(String.valueOf(clipComposer2.getOriginFps()));
                sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(clipComposer2.getOriginFileSize() / j2));
                sourceStageImportSceneParams2.setMaterialPathEdited(clipComposer2.getFileUrl());
                sourceImportParamsList.add(sourceStageImportSceneParams2);
                VideoQualityWatchDog.LJIILJJIL(new Runnable() { // from class: X.0Tbq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        SourceStageShootLivePhotoParams sourceStageShootLivePhotoParams = sourceShootLivePhotoParams;
                        ClipComposer clipComposer3 = clipComposer2;
                        SourceStageImportSceneParams sourceStageImportSceneParams3 = sourceStageImportSceneParams2;
                        try {
                            if (clipComposer3.getOriginFileSize() == 0) {
                                long length = C1898770zOy.LIZ(clipComposer3.getFileUrl(), true).length() / 1024;
                                SourceStageRecordSegmentParams runtimeLivePhotoRecordParams = sourceStageShootLivePhotoParams.getRuntimeLivePhotoRecordParams();
                                if (runtimeLivePhotoRecordParams != null) {
                                    runtimeLivePhotoRecordParams.setRuntimeShotOutputFileSize(length);
                                }
                                sourceStageImportSceneParams3.setFileSourceFileSize(Long.valueOf(length));
                            }
                            if (clipComposer3.getOriginBitrate() == 0) {
                                VEUtils vEUtils = VEUtils.LIZ;
                                String strInVideo = clipComposer3.getFileUrl();
                                vEUtils.getClass();
                                Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
                                VEUtils.VEVideoFileInfo videoFileInfo = com.ss.android.vesdk.VEUtils.getVideoFileInfo(strInVideo);
                                SourceStageRecordSegmentParams runtimeLivePhotoRecordParams2 = sourceStageShootLivePhotoParams.getRuntimeLivePhotoRecordParams();
                                int i4 = 0;
                                if (runtimeLivePhotoRecordParams2 != null) {
                                    if (videoFileInfo == null) {
                                        i3 = 0;
                                    } else {
                                        i3 = videoFileInfo.bitrate;
                                    }
                                    runtimeLivePhotoRecordParams2.setRuntimeShotOutputBitrate(i3);
                                }
                                SourceStageRecordSegmentParams runtimeLivePhotoRecordParams3 = sourceStageShootLivePhotoParams.getRuntimeLivePhotoRecordParams();
                                if (runtimeLivePhotoRecordParams3 != null) {
                                    if (videoFileInfo == null) {
                                        i2 = 0;
                                    } else {
                                        i2 = videoFileInfo.fps;
                                    }
                                    runtimeLivePhotoRecordParams3.setRuntimeShotOutputFps(i2);
                                }
                                if (videoFileInfo == null) {
                                    i = 0;
                                } else {
                                    i = videoFileInfo.bitrate;
                                }
                                sourceStageImportSceneParams3.setFileSourceBitrate(String.valueOf(i));
                                if (videoFileInfo != null) {
                                    i4 = videoFileInfo.fps;
                                }
                                sourceStageImportSceneParams3.setFileSourceFps(String.valueOf(i4));
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vid11.wat8.VideoQualityWatchDog$watchSourceShootLivephoto$1$4$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$34(kotlin.jvm.internal.ALambdaS543S0200000_18 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS543S0200000_18.invoke$34(kotlin.jvm.internal.ALambdaS543S0200000_18):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:4)(1:6)|5|(2:164|7)|(1:16)(15:11|(0)(1:15)|18|159|19|(1:41)(9:27|(1:29)|30|(1:32)|33|(1:35)|161|36|(1:38))|166|42|48|49|(1:54)(1:53)|55|(4:72|(1:74)|75|(1:(3:99|100|101)(1:(0)))(0))(4:57|(1:59)(1:63)|60|(2:62|(4:65|163|66|(0)(4:82|(2:84|102)|103|(2:(1:109)|(6:111|(3:122|(1:124)(3:127|(1:(1:145))(2:131|(2:(2:134|(1:136)(1:137))|138))|146)|125)(1:121)|126|147|148|(2:150|(1:152)))(0))(1:107)))(0))(0))|157|158)|17|18|159|19|(7:21|41|166|42|48|49|(4:51|54|55|(0)(0))(0))(0)|157|158|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a1, code lost:
    
        r13 = "";
        r17 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f9 A[Catch: Exception -> 0x02a6, TryCatch #2 {Exception -> 0x02a6, blocks: (B:66:0x00ed, B:80:0x0120, B:82:0x0126, B:103:0x016e, B:105:0x0178, B:111:0x018b, B:113:0x01aa, B:115:0x01b0, B:117:0x01b6, B:119:0x01bc, B:121:0x01c2, B:126:0x0243, B:148:0x0289, B:150:0x028f, B:152:0x029e, B:122:0x01f9, B:124:0x0201, B:125:0x0211, B:127:0x024b, B:139:0x026e, B:141:0x0274, B:143:0x027a, B:146:0x0282, B:131:0x0257, B:134:0x025f, B:70:0x00f6, B:72:0x0104, B:74:0x010f, B:75:0x0113, B:77:0x0119, B:89:0x0137, B:91:0x013d, B:94:0x0145, B:97:0x0153, B:99:0x0159, B:101:0x0168, B:86:0x012f), top: B:163:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0 A[Catch: Exception -> 0x02a4, TRY_ENTER, TryCatch #3 {Exception -> 0x02a4, blocks: (B:7:0x0021, B:9:0x0027, B:11:0x002d, B:13:0x0031, B:18:0x003d, B:48:0x00b0, B:51:0x00c0, B:57:0x00cf, B:59:0x00d5, B:60:0x00d9, B:62:0x00df, B:47:0x00a4), top: B:164:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cf A[Catch: Exception -> 0x02a4, TRY_ENTER, TryCatch #3 {Exception -> 0x02a4, blocks: (B:7:0x0021, B:9:0x0027, B:11:0x002d, B:13:0x0031, B:18:0x003d, B:48:0x00b0, B:51:0x00c0, B:57:0x00cf, B:59:0x00d5, B:60:0x00d9, B:62:0x00df, B:47:0x00a4), top: B:164:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0104 A[Catch: Exception -> 0x02a6, TryCatch #2 {Exception -> 0x02a6, blocks: (B:66:0x00ed, B:80:0x0120, B:82:0x0126, B:103:0x016e, B:105:0x0178, B:111:0x018b, B:113:0x01aa, B:115:0x01b0, B:117:0x01b6, B:119:0x01bc, B:121:0x01c2, B:126:0x0243, B:148:0x0289, B:150:0x028f, B:152:0x029e, B:122:0x01f9, B:124:0x0201, B:125:0x0211, B:127:0x024b, B:139:0x026e, B:141:0x0274, B:143:0x027a, B:146:0x0282, B:131:0x0257, B:134:0x025f, B:70:0x00f6, B:72:0x0104, B:74:0x010f, B:75:0x0113, B:77:0x0119, B:89:0x0137, B:91:0x013d, B:94:0x0145, B:97:0x0153, B:99:0x0159, B:101:0x0168, B:86:0x012f), top: B:163:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0159 A[Catch: Exception -> 0x02a6, TRY_LEAVE, TryCatch #2 {Exception -> 0x02a6, blocks: (B:66:0x00ed, B:80:0x0120, B:82:0x0126, B:103:0x016e, B:105:0x0178, B:111:0x018b, B:113:0x01aa, B:115:0x01b0, B:117:0x01b6, B:119:0x01bc, B:121:0x01c2, B:126:0x0243, B:148:0x0289, B:150:0x028f, B:152:0x029e, B:122:0x01f9, B:124:0x0201, B:125:0x0211, B:127:0x024b, B:139:0x026e, B:141:0x0274, B:143:0x027a, B:146:0x0282, B:131:0x0257, B:134:0x025f, B:70:0x00f6, B:72:0x0104, B:74:0x010f, B:75:0x0113, B:77:0x0119, B:89:0x0137, B:91:0x013d, B:94:0x0145, B:97:0x0153, B:99:0x0159, B:101:0x0168, B:86:0x012f), top: B:163:0x00ed }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$80(kotlin.jvm.internal.ALambdaS543S0200000_18 r33) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS543S0200000_18.invoke$80(kotlin.jvm.internal.ALambdaS543S0200000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS543S0200000_18 aLambdaS543S0200000_18) {
        String str;
        String str2;
        String str3;
        C754640TcB c754640TcB;
        String str4;
        C754640TcB c754640TcB2;
        String str5;
        C754640TcB c754640TcB3;
        C754470Tbu c754470Tbu;
        VideoQualityMultiToOne videoQualityMultiToOne;
        String str6;
        Integer numValueOf;
        Integer numValueOf2;
        String str7;
        Function2 function2 = (Function2) aLambdaS543S0200000_18.l1;
        List list = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            Integer numValueOf3 = null;
            if (!it.hasNext()) {
                break;
            }
            C754470Tbu c754470Tbu2 = ((C0TRE) it.next()).LJII;
            if (c754470Tbu2 != null) {
                numValueOf3 = Integer.valueOf(c754470Tbu2.LIZIZ ? 1 : 0);
            }
            arrayList.add(numValueOf3);
        }
        function2.invoke("has_pre_edit_downgrade", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function22 = (Function2) aLambdaS543S0200000_18.l1;
        List list2 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            C754470Tbu c754470Tbu3 = ((C0TRE) it2.next()).LJII;
            if (c754470Tbu3 != null) {
                str7 = c754470Tbu3.LIZJ;
            } else {
                str7 = null;
            }
            arrayList2.add(str7);
        }
        function22.invoke("pre_edit_downgrade_reason", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function23 = (Function2) aLambdaS543S0200000_18.l1;
        List list3 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            C754470Tbu c754470Tbu4 = ((C0TRE) it3.next()).LJII;
            if (c754470Tbu4 != null) {
                numValueOf2 = Integer.valueOf(c754470Tbu4.LJI ? 1 : 0);
            } else {
                numValueOf2 = null;
            }
            arrayList3.add(numValueOf2);
        }
        function23.invoke("has_pre_edit_super", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function24 = (Function2) aLambdaS543S0200000_18.l1;
        List list4 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            C754470Tbu c754470Tbu5 = ((C0TRE) it4.next()).LJII;
            if (c754470Tbu5 != null) {
                numValueOf = Integer.valueOf(c754470Tbu5.LIZLLL ? 1 : 0);
            } else {
                numValueOf = null;
            }
            arrayList4.add(numValueOf);
        }
        function24.invoke("has_after_edit_downgrade", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function25 = (Function2) aLambdaS543S0200000_18.l1;
        List list5 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            C754470Tbu c754470Tbu6 = ((C0TRE) it5.next()).LJII;
            if (c754470Tbu6 != null) {
                str6 = c754470Tbu6.LJ;
            } else {
                str6 = null;
            }
            arrayList5.add(str6);
        }
        function25.invoke("after_edit_downgrade_reason", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C0TRE c0tre = (C0TRE) CollectionsKt___CollectionsKt.firstOrNull((List) aLambdaS543S0200000_18.l0);
        if (c0tre != null && (c754470Tbu = c0tre.LJII) != null && (videoQualityMultiToOne = c754470Tbu.LJFF) != null) {
            Function2 function26 = (Function2) aLambdaS543S0200000_18.l1;
            function26.invoke("multi_to_one", 1);
            function26.invoke("multi_to_one_reason", videoQualityMultiToOne.getReason());
        }
        Function2 function27 = (Function2) aLambdaS543S0200000_18.l1;
        List list6 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
        Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            C754470Tbu c754470Tbu7 = ((C0TRE) it6.next()).LJII;
            if (c754470Tbu7 != null && (c754640TcB3 = c754470Tbu7.LJIIIIZZ) != null) {
                str5 = c754640TcB3.LIZ;
            } else {
                str5 = null;
            }
            arrayList6.add(str5);
        }
        function27.invoke("wysiwyg_init_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function28 = (Function2) aLambdaS543S0200000_18.l1;
        List list7 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
        Iterator it7 = list7.iterator();
        while (it7.hasNext()) {
            C754470Tbu c754470Tbu8 = ((C0TRE) it7.next()).LJII;
            if (c754470Tbu8 != null && (c754640TcB2 = c754470Tbu8.LJIIIIZZ) != null) {
                str4 = c754640TcB2.LIZIZ;
            } else {
                str4 = null;
            }
            arrayList7.add(str4);
        }
        function28.invoke("wysiwyg_canvas_export_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function29 = (Function2) aLambdaS543S0200000_18.l1;
        List list8 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
        Iterator it8 = list8.iterator();
        while (it8.hasNext()) {
            C754470Tbu c754470Tbu9 = ((C0TRE) it8.next()).LJII;
            if (c754470Tbu9 != null && (c754640TcB = c754470Tbu9.LJIIIIZZ) != null) {
                str3 = c754640TcB.LIZLLL;
            } else {
                str3 = null;
            }
            arrayList8.add(str3);
        }
        function29.invoke("wysiwyg_down_sample_size", CollectionsKt___CollectionsKt.joinToString$default(arrayList8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function210 = (Function2) aLambdaS543S0200000_18.l1;
        List list9 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list9, 10));
        Iterator it9 = list9.iterator();
        while (it9.hasNext()) {
            C754470Tbu c754470Tbu10 = ((C0TRE) it9.next()).LJII;
            if (c754470Tbu10 != null) {
                str2 = c754470Tbu10.LJIIJ;
            } else {
                str2 = null;
            }
            arrayList9.add(str2);
        }
        function210.invoke("edit_template_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList9, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Function2 function211 = (Function2) aLambdaS543S0200000_18.l1;
        List list10 = (List) aLambdaS543S0200000_18.l0;
        ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10));
        Iterator it10 = list10.iterator();
        while (it10.hasNext()) {
            C754470Tbu c754470Tbu11 = ((C0TRE) it10.next()).LJII;
            if (c754470Tbu11 != null) {
                str = c754470Tbu11.LJIIJJI;
            } else {
                str = null;
            }
            arrayList10.add(str);
        }
        function211.invoke("effect_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList10, ";", null, null, 0, null, null, 62, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(AtomicInteger atomicInteger, C0U7Z c0u7z, int i) {
        super(0);
        this.$t = i;
        this.l1 = atomicInteger;
        this.l0 = c0u7z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(InfiniAIEnhanceConfig infiniAIEnhanceConfig, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAIEnhanceConfig;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS543S0200000_18(MetadataCacheManagerImpl metadataCacheManagerImpl, MetadataCacheManagerImpl metadataCacheManagerImpl2, List<C0TMY> list) {
        super(0);
        this.$t = list;
        this.l1 = metadataCacheManagerImpl;
        this.l0 = metadataCacheManagerImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(CreationXBizEditComponent creationXBizEditComponent, BaseOperation baseOperation, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationXBizEditComponent;
        this.l0 = baseOperation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(ShortVideoContext shortVideoContext, EditPreviewInfo editPreviewInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = shortVideoContext;
        this.l0 = editPreviewInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(AbsUnifyEditorFunctionalItem absUnifyEditorFunctionalItem, C767920Txb c767920Txb, int i) {
        super(0);
        this.$t = i;
        this.l1 = absUnifyEditorFunctionalItem;
        this.l0 = c767920Txb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(ImageTemplateFirstFrameComponent imageTemplateFirstFrameComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageTemplateFirstFrameComponent;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS543S0200000_18(OneClickFilmSlideComponent oneClickFilmSlideComponent, C772590UCg c772590UCg, int i) {
        super(0);
        this.$t = i;
        this.l1 = oneClickFilmSlideComponent;
        this.l0 = c772590UCg;
    }
}
