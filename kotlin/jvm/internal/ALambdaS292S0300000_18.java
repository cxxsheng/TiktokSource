package kotlin.jvm.internal;

import X.AbstractC747520TDv;
import X.C08VT;
import X.C0GNE;
import X.C0QZ9;
import X.C0R93;
import X.C0RVP;
import X.C0SH7;
import X.C0SIA;
import X.C0SM6;
import X.C0T40;
import X.C0T42;
import X.C0T7V;
import X.C0T8B;
import X.C0T8H;
import X.C0TA0;
import X.C0TA1;
import X.C0TAA;
import X.C0TCW;
import X.C0TKQ;
import X.C0TQG;
import X.C0TQM;
import X.C0TQU;
import X.C0TZB;
import X.C0TZP;
import X.C0TZV;
import X.C0U6I;
import X.C0U7G;
import X.C0U7I;
import X.C1267390iyc;
import X.C1375930lng;
import X.C1879630yu6;
import X.C1881640yxL;
import X.C1IGX;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C426490GhA;
import X.C429090GlM;
import X.C500380Jd3;
import X.C502410JgK;
import X.C714730Ru0;
import X.C723090SHw;
import X.C746520T9z;
import X.C751810TUi;
import X.C753110TZi;
import X.C753290Ta0;
import X.C760580Tll;
import X.C762940TpZ;
import X.C768290TyC;
import X.C771070U6k;
import X.C771160U6t;
import X.C771410U7s;
import X.C771420U7t;
import X.InterfaceC1879230ytS;
import X.InterfaceC422920GbP;
import X.InterfaceC679930Qey;
import X.InterfaceC725620SRp;
import X.InterfaceC731710SgI;
import X.InterfaceC741680SwN;
import X.InterfaceC761440Tn9;
import X.InterfaceC768300TyD;
import X.InterfaceC769300Tzp;
import X.InterfaceC771000U6d;
import X.InterfaceC771110U6o;
import X.InterfaceC771180U6v;
import X.InterfaceC771450U7w;
import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.ToolsVideoChapterExp;
import com.ss.android.ugc.aweme.property.VideoQualityDowngradePopup;
import com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ViewContainer;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.bugfixswitch.InfiniSingleVideoSupportContinueUploadSwitch;
import com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.template.TemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.OtherPageSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.PublishPageSettingsManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AdvanceSettingsPanelSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowCommentSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDownloadSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AnchorsSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ChallengeSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ChapterSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.CoCreateSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.DanmukuSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PublishDeclareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.ScheduledPublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncV2PositionOpt;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoTransNoteSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ViewStickerRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ViewStickerRestoreHandler$downloadResource$result$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.component.CKTemplateApplyImpl;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.component.CKTemplateApplyImpl$applyTemplateLifeCycle$2$1;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.template.TemplateBindOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import com.ss.android.ugc.aweme.tools.infini.core.audio.VoiceVolumeChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.control.PixelApplyException;
import com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.GenericTemplateCoreComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask.TemplateApplyNodeTask;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.tools.infini.thumb.main.InfiniThumbsScene;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.aweme.tools.infini.xbiz.CreationXBizEditComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil;
import com.ss.android.ugc.aweme.videoquality.publish.da.VideoQualityBaseMobUtils;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback;
import com.ss.android.ugc.aweme.wavepublish.infini.subtask.VideosUploadSubTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniWaitClickPublishTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniNormalUploadTask;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.CompileType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyMemoryMonitorImage;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import com.ss.ugc.aweme.creative.PublishVideoSyncAppModel;
import com.ss.ugc.aweme.creative.PublishVideoSyncModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.SingleEmitter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public class ALambdaS292S0300000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(C714730Ru0 c714730Ru0, InfiniPixelTemplateComponent infiniPixelTemplateComponent, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l0 = c714730Ru0;
        this.l2 = infiniPixelTemplateComponent;
        this.l1 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(C768290TyC c768290TyC, C1375930lng c1375930lng, InterfaceC768300TyD interfaceC768300TyD, int i) {
        super(0);
        this.$t = i;
        this.l2 = c768290TyC;
        this.l1 = c1375930lng;
        this.l0 = interfaceC768300TyD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(InterfaceC771000U6d interfaceC771000U6d, GenericTemplateCoreComponent genericTemplateCoreComponent, GenericTemplate genericTemplate, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC771000U6d;
        this.l2 = genericTemplateCoreComponent;
        this.l1 = genericTemplate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(C1881640yxL c1881640yxL, InfiniProgressBarApi infiniProgressBarApi, InterfaceC769300Tzp interfaceC769300Tzp, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1881640yxL;
        this.l1 = infiniProgressBarApi;
        this.l0 = interfaceC769300Tzp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(NLEEditor nLEEditor, NLEEditor nLEEditor2, Map<String, String> map, NLEModel nLEModel) {
        super(0);
        this.$t = nLEModel;
        this.l2 = nLEEditor;
        this.l1 = nLEEditor2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(TemplateScene templateScene, TemplateScene templateScene2, Pair<Integer, Integer> pair, List<C1IGX> list) {
        super(0);
        this.$t = list;
        this.l2 = templateScene;
        this.l1 = templateScene2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(NaviScene naviScene, NaviScene naviScene2, Ref.LongRef longRef, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = naviScene;
        this.l0 = naviScene2;
        this.l1 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationData creationData, InfiniPackData infiniPackData, C0T40 c0t40, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l2 = infiniPackData;
        this.l1 = c0t40;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationData creationData, VideoQualityParams videoQualityParams, InfiniComposer infiniComposer, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationData;
        this.l2 = videoQualityParams;
        this.l0 = infiniComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(CreationData creationData, CreationData creationData2, Boolean bool, Pair<String, String> pair) {
        super(0);
        this.$t = pair;
        this.l1 = creationData;
        this.l2 = creationData2;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(EndResult endResult, InterfaceC679930Qey interfaceC679930Qey, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l2 = endResult;
        this.l1 = interfaceC679930Qey;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(PublishModel publishModel, ShortVideoPublishCallback shortVideoPublishCallback, CreateBaseAwemeResponse createBaseAwemeResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishModel;
        this.l2 = shortVideoPublishCallback;
        this.l1 = createBaseAwemeResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(PublishModel publishModel, CreationData creationData, CreateBaseAwemeResponse createBaseAwemeResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishModel;
        this.l0 = creationData;
        this.l2 = createBaseAwemeResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(BasePublishRootScene basePublishRootScene, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l2 = basePublishRootScene;
        this.l1 = layoutInflater;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(PublishPageSettingsManager publishPageSettingsManager, PublishData publishData, PageApi pageApi, int i) {
        super(0);
        this.$t = i;
        this.l2 = publishPageSettingsManager;
        this.l1 = publishData;
        this.l0 = pageApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(ViewStickerRestoreHandler viewStickerRestoreHandler, ViewStickerRestoreHandler viewStickerRestoreHandler2, SingleEmitter<C429090GlM> singleEmitter, C426490GhA c426490GhA) {
        super(0);
        this.$t = c426490GhA;
        this.l2 = viewStickerRestoreHandler;
        this.l0 = viewStickerRestoreHandler2;
        this.l1 = singleEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(CKTemplateApplyImpl cKTemplateApplyImpl, CKTemplateApplyImpl cKTemplateApplyImpl2, C771070U6k c771070U6k, ArrayList<TrackChangeInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l2 = cKTemplateApplyImpl;
        this.l0 = cKTemplateApplyImpl2;
        this.l1 = c771070U6k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CKTemplateApplyImpl cKTemplateApplyImpl, C771410U7s c771410U7s, NPError nPError, int i) {
        super(0);
        this.$t = i;
        this.l2 = cKTemplateApplyImpl;
        this.l0 = c771410U7s;
        this.l1 = nPError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CKTemplateApplyImpl cKTemplateApplyImpl, C771410U7s c771410U7s, TaskStatus taskStatus, int i) {
        super(0);
        this.$t = i;
        this.l2 = cKTemplateApplyImpl;
        this.l0 = c771410U7s;
        this.l1 = taskStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(CKTemplateApplyImpl cKTemplateApplyImpl, CKTemplateApplyImpl cKTemplateApplyImpl2, C771410U7s c771410U7s, ArrayList<TrackChangeInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l2 = cKTemplateApplyImpl;
        this.l0 = cKTemplateApplyImpl2;
        this.l1 = c771410U7s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InterfaceC741680SwN interfaceC741680SwN, PreviewRenderInfo previewRenderInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniWindowsPreviewComponent;
        this.l1 = interfaceC741680SwN;
        this.l0 = previewRenderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2, GenericTemplate genericTemplate, C771160U6t c771160U6t, int i) {
        super(0);
        this.$t = i;
        this.l2 = pixelTemplateApplyTaskV2;
        this.l0 = genericTemplate;
        this.l1 = c771160U6t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2, GenericTemplate genericTemplate, InterfaceC771180U6v interfaceC771180U6v, int i) {
        super(0);
        this.$t = i;
        this.l2 = pixelTemplateApplyTaskV2;
        this.l1 = genericTemplate;
        this.l0 = interfaceC771180U6v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, PackEditorRuntime packEditorRuntime, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniSlideSlipBottomStickerComponent;
        this.l1 = packEditorRuntime;
        this.l0 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(FeedShareGestureProcessorV2 feedShareGestureProcessorV2, FeedShareGestureProcessorV2 feedShareGestureProcessorV22, DynamicLayout dynamicLayout, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = feedShareGestureProcessorV2;
        this.l0 = feedShareGestureProcessorV22;
        this.l1 = dynamicLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(OneClickFilmSlideComponent oneClickFilmSlideComponent, GenericTemplate genericTemplate, C0RVP c0rvp, int i) {
        super(0);
        this.$t = i;
        this.l2 = oneClickFilmSlideComponent;
        this.l1 = genericTemplate;
        this.l0 = c0rvp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(TemplateApplyNodeTask templateApplyNodeTask, C771410U7s c771410U7s, C0R93 c0r93, int i) {
        super(0);
        this.$t = i;
        this.l2 = templateApplyNodeTask;
        this.l0 = c771410U7s;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(InfiniThumbsScene infiniThumbsScene, InterfaceC741680SwN interfaceC741680SwN, InfiniThumbnailContainer infiniThumbnailContainer, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniThumbsScene;
        this.l0 = interfaceC741680SwN;
        this.l1 = infiniThumbnailContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationXBizEditComponent creationXBizEditComponent, BaseOperation baseOperation, PackEditor packEditor, int i) {
        super(0);
        this.$t = i;
        this.l2 = creationXBizEditComponent;
        this.l1 = baseOperation;
        this.l0 = packEditor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(InfiniPublishEndingTaskCallback infiniPublishEndingTaskCallback, CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniPublishEndingTaskCallback;
        this.l1 = createBaseAwemeResponse;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(VideosUploadSubTask videosUploadSubTask, BDVideoInfo bDVideoInfo, C0TZP c0tzp, int i) {
        super(0);
        this.$t = i;
        this.l2 = videosUploadSubTask;
        this.l1 = bDVideoInfo;
        this.l0 = c0tzp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(InfiniWaitClickPublishTask infiniWaitClickPublishTask, C0T42 c0t42, C0R93 c0r93, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniWaitClickPublishTask;
        this.l0 = c0t42;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(Map map, Map<String, Object> map2, CreationData creationData, InfiniPackData infiniPackData) {
        super(0);
        this.$t = infiniPackData;
        this.l2 = map;
        this.l0 = map2;
        this.l1 = creationData;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new ChapterSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new PublishDeclareSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new C0TCW(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new C0TA1(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new C746520T9z(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new AllowDownloadSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new VideoTransNoteSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDR
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new AdvanceSettingsPanelSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDS
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.PUBLISH_EXTEND_AREA;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new C0TCW(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDb
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new C0TA1(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDc
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new C746520T9z(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDd
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new AllowDownloadSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDe
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new ChallengeSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDQ
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.PUBLISH_EXTEND_AREA;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new C0TAA(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDT
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new AllowDuetSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDg
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new AllowShareSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDh
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new AllowCommentSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDi
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new DanmukuSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDj
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new C0TA0(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDU
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        final PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new ScheduledPublishSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDV
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                T t2;
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                PublishData publishData2 = publishData;
                PublishPageSettingsManager publishPageSettingsManager2 = publishPageSettingsManager;
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    if (publishData2.getBusinessType().LIZIZ) {
                        t2 = DisplayPosition.PUBLISH_EXTEND_AREA;
                    } else if (ScheduledPublishShowLocationExperiment.INSTANCE.enableShowPublishPage() && publishPageSettingsManager2.LJ.getFansCount() >= 10000) {
                        t2 = DisplayPosition.PUBLISH_EXTEND_AREA;
                    } else {
                        t2 = DisplayPosition.ADVANCE_SETTINGS_PANEL;
                    }
                    callResult.value = t2;
                }
                return (DisplayPosition) callScope.getCallResult().value;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new PermissionSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDk
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.PUBLISH_EXTEND_AREA;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new ChapterSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDZ
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult();
                    if (ToolsVideoChapterExp.LIZ()) {
                        return DisplayPosition.PUBLISH_EXTEND_AREA;
                    }
                    return DisplayPosition.ADVANCE_SETTINGS_PANEL;
                }
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new CoCreateSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDW
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.PUBLISH_EXTEND_AREA;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new VideoSyncSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDX
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.PUBLISH_EXTEND_AREA;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        final PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new VideoSyncSettingItemV2(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDO
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                if (!((Boolean) VideoSyncV2PositionOpt.LIZ.getValue()).booleanValue()) {
                    return DisplayPosition.PUBLISH_EXTEND_AREA;
                }
                PublishVideoSyncModel publishVideoSyncModel = publishData.getPublishModel().getPublishVideoSyncModel();
                if (publishVideoSyncModel != null) {
                    if (publishPageSettingsManager.LJ.getFansCount() <= 5000) {
                        List<PublishVideoSyncAppModel> limitAppGroups = publishVideoSyncModel.getLimitAppGroups();
                        if (!(limitAppGroups instanceof Collection) || !limitAppGroups.isEmpty()) {
                            Iterator<T> it = limitAppGroups.iterator();
                            while (it.hasNext()) {
                                if (((PublishVideoSyncAppModel) it.next()).getSelected()) {
                                }
                            }
                        }
                        return DisplayPosition.ADVANCE_SETTINGS_PANEL;
                    }
                    return DisplayPosition.PUBLISH_EXTEND_AREA;
                }
                return DisplayPosition.PUBLISH_EXTEND_AREA;
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
        PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        final User user = publishPageSettingsManager.LJ;
        return new PublishDeclareSettingItem(PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDY
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult();
                    if (C019W.LIZ()) {
                        return DisplayPosition.PUBLISH_EXTEND_AREA;
                    }
                    if (C746650TAm.LIZ()) {
                        return DisplayPosition.ADVANCE_SETTINGS_PANEL;
                    }
                    return DisplayPosition.NONE;
                }
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ViewStickerRestoreHandler$downloadResource$result$1.LIZ((ViewStickerRestoreHandler) aLambdaS292S0300000_18.l2, (SingleEmitter) aLambdaS292S0300000_18.l0, (C426490GhA) aLambdaS292S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        VideoQualityChangelogReport.LIZLLL(((InfiniWindowsPreviewComponent) aLambdaS292S0300000_18.l2).getCreationData(), ((InterfaceC741680SwN) aLambdaS292S0300000_18.l1).getData(), (PreviewRenderInfo) aLambdaS292S0300000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS292S0300000_18 aLambdaS292S0300000_18) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) aLambdaS292S0300000_18.l1, ((BasePublishRootScene) aLambdaS292S0300000_18.l2).LLJJIJIL(), (ViewGroup) aLambdaS292S0300000_18.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ((C768290TyC) aLambdaS292S0300000_18.l2).f.setValue((C1375930lng) aLambdaS292S0300000_18.l1);
        ((InterfaceC768300TyD) aLambdaS292S0300000_18.l0).LIZ((C1375930lng) aLambdaS292S0300000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        InterfaceC771000U6d interfaceC771000U6d = (InterfaceC771000U6d) aLambdaS292S0300000_18.l0;
        if (interfaceC771000U6d != null) {
            interfaceC771000U6d.LIZLLL();
        }
        ((GenericTemplateCoreComponent) aLambdaS292S0300000_18.l2).s0((GenericTemplate) aLambdaS292S0300000_18.l1, (InterfaceC771000U6d) aLambdaS292S0300000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        C771420U7t c771420U7t = ((TemplateApplyNodeTask) aLambdaS292S0300000_18.l2).v;
        if (c771420U7t != null) {
            final C771410U7s c771410U7s = (C771410U7s) aLambdaS292S0300000_18.l0;
            final C0R93 c0r93 = (C0R93) aLambdaS292S0300000_18.l1;
            c771420U7t.LIZ(c771410U7s, new InterfaceC1879230ytS() { // from class: X.0U7a
                @Override // X.InterfaceC1879230ytS
                public final void LIZ() {
                }

                @Override // X.InterfaceC1879230ytS
                public final void LIZIZ(GenericTemplate genericTemplate, TaskStatus taskStatus) {
                    Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
                    Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
                }

                @Override // X.InterfaceC1879230ytS
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1879230ytS
                public final void LJFF() {
                }

                @Override // X.InterfaceC1879230ytS
                public final void LJI() {
                    InterfaceC771180U6v interfaceC771180U6v;
                    C771160U6t c771160U6t = c771410U7s.LJ;
                    if (c771160U6t != null && (interfaceC771180U6v = c771160U6t.LIZIZ) != null) {
                        interfaceC771180U6v.LJFF();
                    }
                }

                @Override // X.InterfaceC1879230ytS
                public final void LIZLLL(NPError nPError) {
                    c0r93.LIZIZ(new C771300U7h(nPError), false);
                }

                @Override // X.InterfaceC1879230ytS
                public final void LJ(NPApplyTarget nPApplyTarget, ArrayList<TrackChangeInfo> arrayList) {
                    c0r93.LIZIZ(new C771280U7f(nPApplyTarget, arrayList), false);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new AllowDuetSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        if (creationData != null) {
            VideoQualityChangelogReport.LIZLLL(creationData, (InfiniPackData) aLambdaS292S0300000_18.l1, ((TrackModel) aLambdaS292S0300000_18.l2).getRenderInfo());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        if (creationData != null) {
            VideoQualityChangelogReport.LIZLLL(creationData, (InfiniPackData) aLambdaS292S0300000_18.l1, (PreviewRenderInfo) aLambdaS292S0300000_18.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        if (creationData != null) {
            VideoQualityChangelogReport.LIZLLL(creationData, (InfiniPackData) aLambdaS292S0300000_18.l1, ((TrackModel) aLambdaS292S0300000_18.l2).getRenderInfo());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        if (creationData != null) {
            VideoQualityChangelogReport.LIZLLL(creationData, (InfiniPackData) aLambdaS292S0300000_18.l1, ((TrackModel) aLambdaS292S0300000_18.l2).getRenderInfo());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final C1881640yxL c1881640yxL = (C1881640yxL) aLambdaS292S0300000_18.l2;
        final InfiniProgressBarApi infiniProgressBarApi = (InfiniProgressBarApi) aLambdaS292S0300000_18.l1;
        final InterfaceC769300Tzp interfaceC769300Tzp = (InterfaceC769300Tzp) aLambdaS292S0300000_18.l0;
        return new C08VT() { // from class: X.0Tzo
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int i = C767560Tx1.LIZ[((InfiniWindowsPreviewApi.LoopMode) ((Pair) obj).getFirst()).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        c1881640yxL.LJJIJIIJI();
                        InfiniProgressBarApi infiniProgressBarApi2 = infiniProgressBarApi;
                        if (infiniProgressBarApi2 != null) {
                            infiniProgressBarApi2.Lb(C769330Tzs.LIZ);
                        }
                        InterfaceC769300Tzp interfaceC769300Tzp2 = interfaceC769300Tzp;
                        if (interfaceC769300Tzp2 != null) {
                            interfaceC769300Tzp2.Lb(C769330Tzs.LIZ);
                        }
                        c1881640yxL.LJIL = 0;
                        return;
                    }
                    c1881640yxL.LJJIJIIJI();
                    InfiniProgressBarApi infiniProgressBarApi3 = infiniProgressBarApi;
                    if (infiniProgressBarApi3 != null) {
                        infiniProgressBarApi3.SI(C769280Tzn.LIZ);
                    }
                    InfiniProgressBarApi infiniProgressBarApi4 = infiniProgressBarApi;
                    if (infiniProgressBarApi4 != null) {
                        infiniProgressBarApi4.Lb(C769330Tzs.LIZ);
                    }
                    InterfaceC769300Tzp interfaceC769300Tzp3 = interfaceC769300Tzp;
                    if (interfaceC769300Tzp3 != null) {
                        interfaceC769300Tzp3.Lb(C769330Tzs.LIZ);
                    }
                    c1881640yxL.LJIL = 0;
                    return;
                }
                c1881640yxL.LJJIJ();
                InfiniProgressBarApi infiniProgressBarApi5 = infiniProgressBarApi;
                if (infiniProgressBarApi5 != null) {
                    infiniProgressBarApi5.SI(C769280Tzn.LIZ);
                }
                InfiniProgressBarApi infiniProgressBarApi6 = infiniProgressBarApi;
                if (infiniProgressBarApi6 != null) {
                    infiniProgressBarApi6.Lb(C769310Tzq.LIZ);
                }
                InterfaceC769300Tzp interfaceC769300Tzp4 = interfaceC769300Tzp;
                if (interfaceC769300Tzp4 != null) {
                    interfaceC769300Tzp4.Lb(C769310Tzq.LIZ);
                }
                c1881640yxL.LJIL = 2;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new AllowShareSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        Map map = (Map) aLambdaS292S0300000_18.l2;
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        InfiniPackData infiniPackData = (InfiniPackData) aLambdaS292S0300000_18.l1;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (infiniPackData != null) {
            VideoQualityBaseMobUtils.LIZIZ(map, creationData, infiniPackData, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new AllowCommentSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        return new DanmukuSettingItem(OtherPageSettingsManager.LJFF((PublishData) aLambdaS292S0300000_18.l1, (PageApi) aLambdaS292S0300000_18.l0, (OtherPageSettingsManager) aLambdaS292S0300000_18.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        InfiniPackData infiniPackData = (InfiniPackData) aLambdaS292S0300000_18.l1;
        VideoQualityWatchDog.LJIJJ(creationData, infiniPackData, infiniPackData.getSyntheticData().getSaveLocalOutputPath(), ((InfiniEditSceneSaveAllPackToVideoTask) aLambdaS292S0300000_18.l2).w);
        InfiniImageQualityMobUtil.LJII((CreationData) aLambdaS292S0300000_18.l0, (InfiniPackData) aLambdaS292S0300000_18.l1, "scene_edit", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        VideoPublishEditModel videoPublishEditModel;
        BaseShortVideoContext editModel = ((PublishModel) aLambdaS292S0300000_18.l0).getEditModel();
        if ((editModel instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) editModel) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShortVideoPublishCallback [onSuccess]: imageGroup creationId = ");
            sb.append(videoPublishEditModel.getEditContextModel().getCreationId());
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            ShortVideoPublishCallback shortVideoPublishCallback = (ShortVideoPublishCallback) aLambdaS292S0300000_18.l2;
            shortVideoPublishCallback.queryDraftAsync(videoPublishEditModel, new ALambdaS241S0300000_18(shortVideoPublishCallback, (CreateBaseAwemeResponse) aLambdaS292S0300000_18.l1, videoPublishEditModel, 22));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        TemplateScene.LLJLIL((TemplateScene) aLambdaS292S0300000_18.l2, ((Number) ((Pair) aLambdaS292S0300000_18.l1).getFirst()).intValue(), ((Number) ((Pair) aLambdaS292S0300000_18.l1).getSecond()).intValue(), false, true, (List) aLambdaS292S0300000_18.l0, false, 36);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        PublishPageSettingsManager publishPageSettingsManager = (PublishPageSettingsManager) aLambdaS292S0300000_18.l2;
        ObjectContainer objectContainer = publishPageSettingsManager.LIZJ;
        if (objectContainer != null) {
            PublishData publishData = (PublishData) aLambdaS292S0300000_18.l1;
            PageApi pageApi = (PageApi) aLambdaS292S0300000_18.l0;
            final User user = publishPageSettingsManager.LJ;
            return new AnchorsSettingItem(objectContainer, PublishPageSettingsManager.LJFF(publishData, pageApi, publishPageSettingsManager, new AbstractC747520TDv(user) { // from class: X.0TDf
                @Override // X.AbstractC747520TDv
                public final DisplayPosition LIZ(C0TA9 settingConfig) {
                    Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                    return DisplayPosition.PUBLISH_EXTEND_AREA;
                }
            }));
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LJIIIIZZ.getValue();
        if (interfaceC731710SgI != null) {
            interfaceC731710SgI.Ge((GenericTemplate) aLambdaS292S0300000_18.l1, ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZIZ);
        }
        NPError nPError = new NPError();
        nPError.setCode(-10001);
        ((InterfaceC771180U6v) aLambdaS292S0300000_18.l0).LIZLLL(new PixelApplyException(Integer.valueOf(nPError.getCode()), nPError.getMsg()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        String strSerialize = SerializerUtilKt.serialize((DynamicLayout) aLambdaS292S0300000_18.l0);
        if (strSerialize != null) {
            ((ShareToStoryModel) aLambdaS292S0300000_18.l1).setAnimationJson(strSerialize);
            ((ShareToStoryModel) aLambdaS292S0300000_18.l1).setDynamicLayout(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(GsonUtil.fromJson(strSerialize, Object.class))));
            ((C762940TpZ) aLambdaS292S0300000_18.l2).LIZIZ.LIZJ(strSerialize);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ShareToStoryModel shareToStoryModel = ((FeedShareGestureProcessorV2) aLambdaS292S0300000_18.l2).LIZIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            shareToStoryModel.setAnimationJson(SerializerUtilKt.serialize((DynamicLayout) aLambdaS292S0300000_18.l0));
        }
        ((Function0) aLambdaS292S0300000_18.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ((OneClickFilmSlideComponent) aLambdaS292S0300000_18.l2).U0().onFailed((GenericTemplate) aLambdaS292S0300000_18.l1, null, null);
        C0RVP c0rvp = (C0RVP) aLambdaS292S0300000_18.l0;
        if (c0rvp != null) {
            c0rvp.onFailed((GenericTemplate) aLambdaS292S0300000_18.l1, null, null);
        }
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF((OneClickFilmSlideComponent) aLambdaS292S0300000_18.l2), "模板应用失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        TemplateApplyNodeTask templateApplyNodeTask = (TemplateApplyNodeTask) aLambdaS292S0300000_18.l2;
        C771410U7s c771410U7s = (C771410U7s) aLambdaS292S0300000_18.l0;
        ((InterfaceC422920GbP) templateApplyNodeTask.r.getValue()).LIZ(c771410U7s.LIZJ, c771410U7s.LIZIZ, new ALambdaS292S0300000_18(templateApplyNodeTask, c771410U7s, (C0R93) aLambdaS292S0300000_18.l1, 57), AFLambdaS375S0000000_18.get$arr$(252));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        CreationData creationData;
        EditReportModel editReportModel;
        CreationData creationData2 = (CreationData) aLambdaS292S0300000_18.l1;
        if ((creationData2 == null || (editReportModel = creationData2.getEditReportModel()) == null || editReportModel.getVideoQualityParams() == null) && ((VideoQualityParams) aLambdaS292S0300000_18.l2) == null && (creationData = (CreationData) aLambdaS292S0300000_18.l1) != null) {
            InfiniComposer infiniComposer = (InfiniComposer) aLambdaS292S0300000_18.l0;
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            VideoQualityWatchDog.LJJIJL(creationData, infiniComposer.getPacks());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ((InfiniThumbsScene) aLambdaS292S0300000_18.l2).getUiActions().LIZJ.invoke((InterfaceC741680SwN) aLambdaS292S0300000_18.l0);
        CreativeStyleToastFactory.LIZJ(((InfiniThumbnailContainer) aLambdaS292S0300000_18.l1).getContext(), "已删除图片");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ((InfiniPublishEndingTaskCallback) aLambdaS292S0300000_18.l2).saveVideosCacheForFeed((CreateBaseAwemeResponse) aLambdaS292S0300000_18.l1, (CreationData) aLambdaS292S0300000_18.l0);
        InfiniPublishEndingTaskCallback infiniPublishEndingTaskCallback = (InfiniPublishEndingTaskCallback) aLambdaS292S0300000_18.l2;
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        infiniPublishEndingTaskCallback.updateDraftState(creationData, new ALambdaS241S0300000_18(infiniPublishEndingTaskCallback, (CreateBaseAwemeResponse) aLambdaS292S0300000_18.l1, creationData, 131));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ((InfiniPublishEndingTaskCallback) aLambdaS292S0300000_18.l2).saveVideosCacheForFeed((CreateBaseAwemeResponse) aLambdaS292S0300000_18.l1, (CreationData) aLambdaS292S0300000_18.l0);
        InfiniPublishEndingTaskCallback infiniPublishEndingTaskCallback = (InfiniPublishEndingTaskCallback) aLambdaS292S0300000_18.l2;
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        infiniPublishEndingTaskCallback.updateDraftState(creationData, new ALambdaS241S0300000_18(infiniPublishEndingTaskCallback, (CreateBaseAwemeResponse) aLambdaS292S0300000_18.l1, creationData, 134));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        Object obj;
        Object next;
        ((InfiniWaitClickPublishTask) aLambdaS292S0300000_18.l2).a.LIZIZ("publish_clicked");
        Iterator<T> it = ((C0T42) aLambdaS292S0300000_18.l0).LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof UploadAuthKeyConfig) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof UploadAuthKeyConfig) {
            obj = next;
        }
        ((C0R93) aLambdaS292S0300000_18.l1).LIZIZ(obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        EndResult endResult = (EndResult) aLambdaS292S0300000_18.l2;
        if ((endResult instanceof C502410JgK) && ((C502410JgK) endResult).LIZ.status_code == 0) {
            EventBusWrapper.post(new C0QZ9());
            InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aLambdaS292S0300000_18.l1;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            ((Activity) aLambdaS292S0300000_18.l0).finish();
        } else {
            InterfaceC679930Qey interfaceC679930Qey2 = (InterfaceC679930Qey) aLambdaS292S0300000_18.l1;
            if (interfaceC679930Qey2 != null) {
                interfaceC679930Qey2.dismiss();
            }
            Activity activity = (Activity) aLambdaS292S0300000_18.l0;
            CreativeStyleToastFactory.LIZLLL(activity, activity.getString(R.string.__res_0x7f1174fb), CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        Intent intent = (Intent) aLambdaS292S0300000_18.l0;
        VideoQualityParams videoQualityParams = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        List list = (List) aLambdaS292S0300000_18.l1;
        InfiniComposer infiniComposer = (InfiniComposer) aLambdaS292S0300000_18.l2;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIJIIJI(videoQualityParams, list, infiniComposer.getPacks());
        intent.putExtra("infini_video_quality_params", (Serializable) videoQualityParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        Intent intent = (Intent) aLambdaS292S0300000_18.l0;
        VideoQualityParams videoQualityParams = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        List list = (List) aLambdaS292S0300000_18.l1;
        InfiniComposer infiniComposer = (InfiniComposer) aLambdaS292S0300000_18.l2;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIJIIJI(videoQualityParams, list, infiniComposer.getPacks());
        intent.putExtra("infini_video_quality_params", (Serializable) videoQualityParams);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        long jLongValue;
        String str;
        Activity activity = ((NaviScene) aLambdaS292S0300000_18.l2).getActivity();
        if (activity != null) {
            NaviScene naviScene = (NaviScene) aLambdaS292S0300000_18.l2;
            Ref.LongRef longRef = (Ref.LongRef) aLambdaS292S0300000_18.l0;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS292S0300000_18.l1;
            DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(naviScene.LLJLLL().getAwemeId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            String enterFrom = naviScene.LLLFF().getEnterFrom();
            Long lValueOf2 = Long.valueOf(longRef.element);
            String str2 = (String) objectRef.element;
            if (naviScene.LLJLLIL().LIZ()) {
                str = "picture";
            } else {
                str = "template";
            }
            CoverDiagnosePanel.LIZIZ(activity, null, lValueOf, false, enterFrom, lValueOf2, str2, str, naviScene.LLLILZJ(), null, null, 1536);
            naviScene.r = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        Intent intent = (Intent) aLambdaS292S0300000_18.l0;
        VideoQualityParams videoQualityParams = new VideoQualityParams(null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
        List list = (List) aLambdaS292S0300000_18.l1;
        InfiniComposer infiniComposer = (InfiniComposer) aLambdaS292S0300000_18.l2;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIJIIJI(videoQualityParams, list, infiniComposer.getPacks());
        intent.putExtra("infini_video_quality_params", (Serializable) videoQualityParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        List list = (List) ((CKTemplateApplyImpl) aLambdaS292S0300000_18.l2).LJI.getValue();
        C771410U7s c771410U7s = (C771410U7s) aLambdaS292S0300000_18.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC771450U7w) obj).LJI(c771410U7s.LIZLLL)) {
                arrayList.add(obj);
            }
        }
        C771410U7s c771410U7s2 = (C771410U7s) aLambdaS292S0300000_18.l0;
        NPError nPError = (NPError) aLambdaS292S0300000_18.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC771450U7w) it.next()).LJ(c771410U7s2, nPError);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        C771410U7s c771410U7s = (C771410U7s) aLambdaS292S0300000_18.l0;
        ArrayList arrayList = (ArrayList) aLambdaS292S0300000_18.l1;
        List list = (List) ((CKTemplateApplyImpl) aLambdaS292S0300000_18.l2).LJI.getValue();
        C771410U7s c771410U7s2 = (C771410U7s) aLambdaS292S0300000_18.l0;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC771450U7w) obj).LJI(c771410U7s2.LIZLLL)) {
                arrayList2.add(obj);
            }
        }
        CKTemplateApplyImpl$applyTemplateLifeCycle$2$1.LJII(c771410U7s, arrayList2, 0, arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        List list = (List) ((CKTemplateApplyImpl) aLambdaS292S0300000_18.l2).LJII.getValue();
        C771070U6k c771070U6k = (C771070U6k) aLambdaS292S0300000_18.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC771450U7w) obj).LJI(c771070U6k.LIZJ)) {
                arrayList.add(obj);
            }
        }
        C771070U6k c771070U6k2 = (C771070U6k) aLambdaS292S0300000_18.l0;
        ArrayList<TrackChangeInfo> arrayList2 = (ArrayList) aLambdaS292S0300000_18.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC771450U7w) it.next()).LJFF(c771070U6k2, arrayList2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        List list = (List) ((CKTemplateApplyImpl) aLambdaS292S0300000_18.l2).LJI.getValue();
        C771410U7s c771410U7s = (C771410U7s) aLambdaS292S0300000_18.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC771450U7w) obj).LJI(c771410U7s.LIZLLL)) {
                arrayList.add(obj);
            }
        }
        C771410U7s c771410U7s2 = (C771410U7s) aLambdaS292S0300000_18.l0;
        TaskStatus taskStatus = (TaskStatus) aLambdaS292S0300000_18.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC771450U7w) it.next()).LIZLLL(c771410U7s2, taskStatus);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        C0U7G c0u7g = (C0U7G) ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LJII.getValue();
        if (c0u7g != null) {
            c0u7g.Xe(new C771410U7s(C2268221DjV.LIZ().LJJIJL().LIZIZ(((BaseShortVideoContext) ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LJFF.getValue()).getEditContextModel().getCreationId(), DraftResourceType.IMAGE_TEMPLATE), (GenericTemplate) aLambdaS292S0300000_18.l0, new C0U6I(new NPApplyTarget(((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZLLL.LIZ.LJIIIZ()), ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZIZ, C0U7I.LIZIZ, null, 24), (C771160U6t) aLambdaS292S0300000_18.l1, null, 96));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZIZ.getEditor().LIZIZ();
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LJIIIIZZ.getValue();
        if (interfaceC731710SgI != null) {
            interfaceC731710SgI.Ge((GenericTemplate) aLambdaS292S0300000_18.l1, ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZIZ);
        }
        NPError nPError = new NPError();
        nPError.setCode(-10001);
        ((InterfaceC771180U6v) aLambdaS292S0300000_18.l0).LIZLLL(new PixelApplyException(Integer.valueOf(nPError.getCode()), nPError.getMsg()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        C0U7G c0u7g = (C0U7G) ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LJII.getValue();
        if (c0u7g != null) {
            c0u7g.Xe(new C771410U7s(C2268221DjV.LIZ().LJJIJL().LIZIZ(((BaseShortVideoContext) ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LJFF.getValue()).getEditContextModel().getCreationId(), DraftResourceType.IMAGE_TEMPLATE), (GenericTemplate) aLambdaS292S0300000_18.l0, new C0U6I(new NPApplyTarget(((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZLLL.LIZ.LJIIIZ()), ((PixelTemplateApplyTaskV2) aLambdaS292S0300000_18.l2).LIZIZ, C0U7I.LIZIZ, null, 24), (C771160U6t) aLambdaS292S0300000_18.l1, null, 96));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        Integer num;
        Integer num2 = ((C714730Ru0) aLambdaS292S0300000_18.l0).LIZIZ;
        if (num2 != null && num2.intValue() == 9 && (num = ((C714730Ru0) aLambdaS292S0300000_18.l0).LIZJ) != null && num.intValue() == 3) {
            ((InfiniPixelTemplateComponent) aLambdaS292S0300000_18.l2).D0().LJJIIZI(System.currentTimeMillis(), C760580Tll.LJIILLIIL((InterfaceC741680SwN) aLambdaS292S0300000_18.l1), EnableEditSlideApplyMemoryMonitorImage.LIZ());
            EditEffectPanelPerfMonitor editEffectPanelPerfMonitorD0 = ((InfiniPixelTemplateComponent) aLambdaS292S0300000_18.l2).D0();
            GenericTemplate genericTemplateLJIILLIIL = C760580Tll.LJIILLIIL((InterfaceC741680SwN) aLambdaS292S0300000_18.l1);
            System.currentTimeMillis();
            editEffectPanelPerfMonitorD0.LJIJ(genericTemplateLJIILLIIL, null, null);
            if (C760580Tll.LJII((InterfaceC741680SwN) aLambdaS292S0300000_18.l1)) {
                ((InfiniPixelTemplateComponent) aLambdaS292S0300000_18.l2).sn0((InterfaceC741680SwN) aLambdaS292S0300000_18.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        if (((Boolean) InfiniSingleVideoSupportContinueUploadSwitch.LIZ.getValue()).booleanValue() && C0TKQ.LIZIZ((CreationData) aLambdaS292S0300000_18.l0, (InfiniPackData) aLambdaS292S0300000_18.l2)) {
            ((C0T40) aLambdaS292S0300000_18.l1).LIZJ.LIZJ = true;
            return new InfiniNormalUploadTask(new C753110TZi(((InfiniPackData) aLambdaS292S0300000_18.l2).getSyntheticData().getParallelUploadOutputFile()));
        }
        return new C753290Ta0();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        if (((PublishModel) aLambdaS292S0300000_18.l1).getPublishType() != 10) {
            List<InfiniPackData> listLIZ = C0T7V.LIZ((CreationData) aLambdaS292S0300000_18.l0);
            CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
            CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) aLambdaS292S0300000_18.l2;
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                InfiniPackData infiniPackData = (InfiniPackData) it.next();
                if (infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                    InfiniImageQualityMobUtil.LJI(creationData, "scene_publish", (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList()), infiniPackData.getSyntheticData(), infiniPackData, createBaseAwemeResponse.itemAwemeId);
                } else {
                    InfiniImageQualityMobUtil.LJII(creationData, infiniPackData, "scene_publish", createBaseAwemeResponse.itemAwemeId);
                }
            }
        }
        CreationData creationData2 = (CreationData) aLambdaS292S0300000_18.l0;
        Intrinsics.checkNotNullParameter(creationData2, "creationData");
        ((Boolean) VideoQualityDowngradePopup.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        C0TZV c0tzv = ((VideosUploadSubTask) aLambdaS292S0300000_18.l2).LJII;
        if (c0tzv != null) {
            ((VideosUploadSubTask) aLambdaS292S0300000_18.l2).LIZLLL(c0tzv, AFLambdaS375S0000000_18.get$arr$(342));
        }
        BDVideoUploader bDVideoUploader = ((VideosUploadSubTask) aLambdaS292S0300000_18.l2).LJFF;
        if (bDVideoUploader != null) {
            bDVideoUploader.close();
        }
        BDVideoInfo bDVideoInfo = (BDVideoInfo) aLambdaS292S0300000_18.l1;
        if (bDVideoInfo == null) {
            bDVideoInfo = new BDVideoInfo("", "", -23305L, "", "", "", "");
        }
        C751810TUi c751810TUi = ((VideosUploadSubTask) aLambdaS292S0300000_18.l2).LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(bDVideoInfo.mErrorCode);
        sb.append(',');
        sb.append(bDVideoInfo.mErrorMsg);
        c751810TUi.LIZ(StringBuilderCache.release(sb));
        ((C0TZP) aLambdaS292S0300000_18.l0).LIZ((int) bDVideoInfo.mErrorCode, new UploadException(bDVideoInfo));
        ((VideosUploadSubTask) aLambdaS292S0300000_18.l2).LJIIIZ.set(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS292S0300000_18 r4) {
        /*
            java.lang.Object r0 = r4.l0
            android.app.Activity r0 = (android.app.Activity) r0
            r3 = 0
            if (r0 == 0) goto L82
            X.1Dsn r0 = X.C429830GmY.LIZ(r0)
            if (r0 == 0) goto L82
            java.util.List r0 = r0.N1()
            if (r0 == 0) goto L82
            java.util.Iterator r2 = r0.iterator()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene
            if (r0 == 0) goto L17
        L25:
            com.bytedance.scene.Scene r1 = (com.bytedance.scene.Scene) r1
        L27:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene
            if (r0 == 0) goto L78
            com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene r1 = (com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene) r1
            if (r1 == 0) goto L78
            com.ss.android.ugc.aweme.tools.infini.core.InfiniEditPageScene r0 = r1.i
            if (r0 == 0) goto L73
            X.0m4k r0 = com.bytedance.als.dsl.AlsDSLKt.LIZLLL(r0)
            java.lang.Object r2 = r4.l2
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            com.bytedance.objectcontainer.ObjectContainer r1 = r0.LJFF()
            if (r1 == 0) goto L65
            java.lang.Class<com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi> r0 = com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi.class
            java.lang.Object r0 = r1.LJII(r3, r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi) r0
            X.0SwN r0 = r0.r5()
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto L65
            com.bytedance.ies.nle.editor_jni.NLEEditor r0 = r0.LIZ
            if (r0 == 0) goto L65
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r0.LJIIIZ()
            if (r0 == 0) goto L65
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L67
        L65:
            java.lang.String r0 = ""
        L67:
            r2.element = r0
            java.lang.Object r0 = r4.l1
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
        L70:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L73:
            java.lang.String r0 = "rootScene"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L78:
            java.lang.Object r0 = r4.l1
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            goto L70
        L80:
            r1 = r3
            goto L25
        L82:
            r1 = r3
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS292S0300000_18.invoke$1(kotlin.jvm.internal.ALambdaS292S0300000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final String uuid;
        InfiniPackData data;
        String creationId = ((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).s0().getCreationData());
        List<C0TQU> listLJFF = C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).getCreationData(), false, false);
        final Boolean boolValueOf = Boolean.valueOf(((TemplateBindOperation) ((BaseOperation) aLambdaS292S0300000_18.l1)).LJIIIIZZ());
        InterfaceC741680SwN interfaceC741680SwNT0 = ((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).t0((PackEditor) aLambdaS292S0300000_18.l0);
        if (interfaceC741680SwNT0 != null && (data = interfaceC741680SwNT0.getData()) != null) {
            uuid = data.getUuid();
        } else {
            uuid = null;
        }
        final String str = "error";
        if (uuid == null) {
            uuid = "error";
        }
        String str2 = ((TemplateBindOperation) ((BaseOperation) aLambdaS292S0300000_18.l1)).LIZLLL;
        if (str2 != null) {
            str = str2;
        }
        final Boolean boolValueOf2 = Boolean.valueOf(CreationReviewerExtKt.LJZL(((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).s0().getCreationData()));
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(boolValueOf, uuid, str, boolValueOf2) { // from class: X.0T8J

            @SerializedName("pack_id")
            public final String LIZJ;

            @SerializedName("template_id")
            public final String LIZLLL;

            @SerializedName("has_effect_music")
            public final Boolean LJ;

            {
                this.LIZJ = uuid;
                this.LIZLLL = str;
                this.LJ = boolValueOf2;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        final String uuid;
        InfiniPackData data;
        String creationId = ((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).s0().getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        C0TQM c0tqmLJIIL = C0TQG.LJIIL(((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).s0().getCreationData());
        List<C0TQU> listLJFF = C0TQG.LJFF(((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).getCreationData(), false, false);
        final Boolean boolValueOf = Boolean.valueOf(((TemplateBindOperation) ((BaseOperation) aLambdaS292S0300000_18.l1)).LJIIIIZZ());
        InterfaceC741680SwN interfaceC741680SwNT0 = ((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).t0((PackEditor) aLambdaS292S0300000_18.l0);
        if (interfaceC741680SwNT0 != null && (data = interfaceC741680SwNT0.getData()) != null) {
            uuid = data.getUuid();
        } else {
            uuid = null;
        }
        final String str = "error";
        if (uuid == null) {
            uuid = "error";
        }
        String str2 = ((TemplateBindOperation) ((BaseOperation) aLambdaS292S0300000_18.l1)).LIZLLL;
        if (str2 != null) {
            str = str2;
        }
        final Boolean boolValueOf2 = Boolean.valueOf(CreationReviewerExtKt.LJZL(((CreationXBizEditComponent) aLambdaS292S0300000_18.l2).s0().getCreationData()));
        return new C0T8B(creationId, c0tqmLJIIL, listLJFF, new C0T8H(boolValueOf, uuid, str, boolValueOf2) { // from class: X.0T8K

            @SerializedName("pack_id")
            public final String LIZJ;

            @SerializedName("template_id")
            public final String LIZLLL;

            @SerializedName("has_effect_music")
            public final Boolean LJ;

            {
                this.LIZJ = uuid;
                this.LIZLLL = str;
                this.LJ = boolValueOf2;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        boolean z;
        long j;
        C723090SHw musicInfo;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).W1(null);
        ((PackEditorRuntime) aLambdaS292S0300000_18.l1).LJIJI();
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2;
        infiniSlideSlipBottomStickerComponent.R1(infiniSlideSlipBottomStickerComponent.x4);
        ((PackEditorRuntime) aLambdaS292S0300000_18.l1).LIZLLL().LJJIJIIJI(((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).A4);
        if (((PackEditorRuntime) aLambdaS292S0300000_18.l1).LJIIJJI().LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION) != null) {
            if (EnableEditKitAudio.LIZ()) {
                InterfaceC725620SRp interfaceC725620SRpO0 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).O0();
                if (interfaceC725620SRpO0 != null) {
                    interfaceC725620SRpO0.dr(new C0SIA(VoiceVolumeChangeType.LIZ, ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).A4));
                }
            } else {
                InfiniMusicPanelComponentApi infiniMusicPanelComponentApiG1 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).g1();
                if (infiniMusicPanelComponentApiG1 != null) {
                    infiniMusicPanelComponentApiG1.c01(((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).A4, true, false);
                }
            }
        }
        Effect effect = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).o4;
        if (effect != null && GenericTemplateExtKt.isTemplateTypeOfGeneric(effect)) {
            z = true;
        } else {
            z = false;
        }
        ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).YD0(null);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = (InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2;
        infiniSlideSlipBottomStickerComponent2.w4 = null;
        InterfaceC771110U6o interfaceC771110U6oW0 = infiniSlideSlipBottomStickerComponent2.W0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).p2);
        sb.append(" switchGenericTemplate");
        interfaceC771110U6oW0.hI(StringBuilderCache.release(sb), true);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent3 = (InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2;
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) infiniSlideSlipBottomStickerComponent3.P.getValue(infiniSlideSlipBottomStickerComponent3, InfiniSlideSlipBottomStickerComponent.W4[27]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.VU0(true, ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).d1().r5(), new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("特效")));
        }
        C0GNE c0gneC1 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).c1();
        if (c0gneC1 != null) {
            c0gneC1.UR((InterfaceC741680SwN) aLambdaS292S0300000_18.l0, "remove generic template for cancel");
        }
        C0SH7 c0sh7H1 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).h1();
        if (c0sh7H1 != null) {
            c0sh7H1.X3();
        }
        InfiniMusicPanelComponentApi infiniMusicPanelComponentApiG12 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).g1();
        if (infiniMusicPanelComponentApiG12 != null) {
            infiniMusicPanelComponentApiG12.XQ0();
        }
        if (InfiniPackDataReviewerExtKt.LJJLIIIIJ(((InterfaceC741680SwN) aLambdaS292S0300000_18.l0).getData()) && z) {
            C0SH7 c0sh7H12 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).h1();
            if (c0sh7H12 != null && c0sh7H12.b00() && (musicInfo = ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).getCreationData().getEditorData().getAudioData().getMusicInfo()) != null && (infiniMusicPlayInfo = musicInfo.LIZJ) != null) {
                j = infiniMusicPlayInfo.LIZIZ;
            } else {
                j = 5000;
            }
            ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).U0().jy().getEditor().LJIILL().LIZLLL(Math.min(j, 30000), ((InterfaceC741680SwN) aLambdaS292S0300000_18.l0).getData().getUuid(), false);
        }
        if (CreationReviewerExtKt.h(((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).getCreationData()) && ((InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2).getCreationData().getEditorData().getAudioData().getMusic() == null) {
            InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent4 = (InfiniSlideSlipBottomStickerComponent) aLambdaS292S0300000_18.l2;
            C0SM6 c0sm6 = (C0SM6) infiniSlideSlipBottomStickerComponent4.findReadyComponent(infiniSlideSlipBottomStickerComponent4, C0SM6.class);
            if (c0sm6 != null) {
                c0sm6.sh(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x016f, code lost:
    
        r15 = "即梦AI | 一键生图";
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[Catch: Exception -> 0x01bd, TryCatch #1 {Exception -> 0x01bd, blocks: (B:6:0x001e, B:8:0x0028, B:10:0x002e, B:11:0x0030, B:13:0x0036, B:19:0x0042, B:40:0x009d, B:43:0x00ab, B:45:0x00b1, B:46:0x00b5, B:48:0x00bb, B:53:0x00ca, B:59:0x00e1, B:63:0x00ed, B:65:0x00f7, B:69:0x0107, B:70:0x0112, B:81:0x0169, B:75:0x011d, B:77:0x0125, B:80:0x012d, B:85:0x0174, B:87:0x017a, B:89:0x0187, B:56:0x00d1, B:90:0x018d, B:92:0x0198, B:93:0x019c, B:96:0x01a4, B:98:0x01aa, B:100:0x01b9, B:39:0x0091, B:20:0x0046, B:22:0x004c, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:31:0x0065, B:34:0x006f, B:37:0x008a), top: B:107:0x001e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed A[Catch: Exception -> 0x01bd, TryCatch #1 {Exception -> 0x01bd, blocks: (B:6:0x001e, B:8:0x0028, B:10:0x002e, B:11:0x0030, B:13:0x0036, B:19:0x0042, B:40:0x009d, B:43:0x00ab, B:45:0x00b1, B:46:0x00b5, B:48:0x00bb, B:53:0x00ca, B:59:0x00e1, B:63:0x00ed, B:65:0x00f7, B:69:0x0107, B:70:0x0112, B:81:0x0169, B:75:0x011d, B:77:0x0125, B:80:0x012d, B:85:0x0174, B:87:0x017a, B:89:0x0187, B:56:0x00d1, B:90:0x018d, B:92:0x0198, B:93:0x019c, B:96:0x01a4, B:98:0x01aa, B:100:0x01b9, B:39:0x0091, B:20:0x0046, B:22:0x004c, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:31:0x0065, B:34:0x006f, B:37:0x008a), top: B:107:0x001e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018d A[Catch: Exception -> 0x01bd, TryCatch #1 {Exception -> 0x01bd, blocks: (B:6:0x001e, B:8:0x0028, B:10:0x002e, B:11:0x0030, B:13:0x0036, B:19:0x0042, B:40:0x009d, B:43:0x00ab, B:45:0x00b1, B:46:0x00b5, B:48:0x00bb, B:53:0x00ca, B:59:0x00e1, B:63:0x00ed, B:65:0x00f7, B:69:0x0107, B:70:0x0112, B:81:0x0169, B:75:0x011d, B:77:0x0125, B:80:0x012d, B:85:0x0174, B:87:0x017a, B:89:0x0187, B:56:0x00d1, B:90:0x018d, B:92:0x0198, B:93:0x019c, B:96:0x01a4, B:98:0x01aa, B:100:0x01b9, B:39:0x0091, B:20:0x0046, B:22:0x004c, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:31:0x0065, B:34:0x006f, B:37:0x008a), top: B:107:0x001e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0198 A[Catch: Exception -> 0x01bd, TryCatch #1 {Exception -> 0x01bd, blocks: (B:6:0x001e, B:8:0x0028, B:10:0x002e, B:11:0x0030, B:13:0x0036, B:19:0x0042, B:40:0x009d, B:43:0x00ab, B:45:0x00b1, B:46:0x00b5, B:48:0x00bb, B:53:0x00ca, B:59:0x00e1, B:63:0x00ed, B:65:0x00f7, B:69:0x0107, B:70:0x0112, B:81:0x0169, B:75:0x011d, B:77:0x0125, B:80:0x012d, B:85:0x0174, B:87:0x017a, B:89:0x0187, B:56:0x00d1, B:90:0x018d, B:92:0x0198, B:93:0x019c, B:96:0x01a4, B:98:0x01aa, B:100:0x01b9, B:39:0x0091, B:20:0x0046, B:22:0x004c, B:24:0x0052, B:26:0x0056, B:28:0x005c, B:31:0x0065, B:34:0x006f, B:37:0x008a), top: B:107:0x001e, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$65(kotlin.jvm.internal.ALambdaS292S0300000_18 r27) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS292S0300000_18.invoke$65(kotlin.jvm.internal.ALambdaS292S0300000_18):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        boolean z;
        boolean zLJIIIZ;
        boolean zLJIJJ;
        Long lValueOf;
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        CreationData creationData = (CreationData) aLambdaS292S0300000_18.l0;
        InfiniPackData pack = (InfiniPackData) aLambdaS292S0300000_18.l1;
        C0TZB c0tzb = (C0TZB) aLambdaS292S0300000_18.l2;
        NLEVideoEncodeSettings nLEVideoEncodeSettings = c0tzb.LJI;
        SynthetiseResult synthetiseResult = c0tzb.LJII;
        CompileType compileType = c0tzb.LIZIZ.LIZ;
        boolean z2 = true;
        if (compileType == CompileType.IMAGE) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(pack, "pack");
        VideoQualityWatchDog.LJIL(creationData, pack, true, z);
        if (nLEVideoEncodeSettings != null) {
            VideoQualityWatchDog.LJJI(nLEVideoEncodeSettings, synthetiseResult, creationData, pack);
        }
        UploadData.Video videoUploadData = pack.getSyntheticData().getVideoUploadData();
        List listLJFF = VideoQualityWatchDog.LJFF(creationData);
        List<InfiniClipOriginalData> originDataList = pack.getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        Iterator<T> it = originDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniClipOriginalData) it.next()).getOriginResourcePath());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(videoUploadData.getWidth());
        sb.append('*');
        sb.append(videoUploadData.getHeight());
        String strRelease = StringBuilderCache.release(sb);
        String strValueOf = String.valueOf(videoUploadData.getBitrate());
        long size = videoUploadData.getSize() / 1024;
        if (nLEVideoEncodeSettings != null) {
            zLJIIIZ = nLEVideoEncodeSettings.LJIIIZ();
            zLJIJJ = nLEVideoEncodeSettings.LJIJJ();
        } else {
            zLJIIIZ = false;
            zLJIJJ = false;
        }
        String uuid = pack.getUuid();
        if (nLEVideoEncodeSettings == null) {
            z2 = false;
        }
        boolean zIsHDR = videoUploadData.isHDR();
        String strValueOf2 = String.valueOf(videoUploadData.getColorSpace());
        int bitDepth = videoUploadData.getBitDepth();
        String strValueOf3 = String.valueOf(videoUploadData.getFps());
        if (videoUploadData.getDuration() != null) {
            lValueOf = Long.valueOf(r1.intValue());
        } else {
            lValueOf = null;
        }
        listLJFF.add(new PublishStageVideoSceneParams(false, zLJIIIZ, 0, zLJIJJ, null, null, null, null, null, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, false, null, 0L, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0, 0, strRelease, strValueOf, strValueOf3, null, null, null, mutableList, Long.valueOf(size), uuid, Boolean.valueOf(z2), Boolean.valueOf(zIsHDR), strValueOf2, Integer.valueOf(bitDepth), lValueOf, String.valueOf(videoUploadData.getCodecType()), null, null, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS292S0300000_18 aLambdaS292S0300000_18) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        ArrayList<NLEVideoAnimation> arrayListLJJLIL;
        String strLIZ;
        DynamicLayout dynamicLayout;
        List<ImageView> listFindAllView;
        NLEVideoAnimation nLEVideoAnimation;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
        Constraints constraints;
        Align top;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
        NLEModel nLEModelLJIIIZ = ((NLEEditor) aLambdaS292S0300000_18.l2).LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null && (!arrayListLJJLIIIJL.isEmpty())) {
            Map map = (Map) aLambdaS292S0300000_18.l1;
            NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJL);
            if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (!arrayListLJJLIIIJLLLLLLLZ.isEmpty()) && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLJJLIL = nLETrackSlot.LJJLIL()) != null && (!arrayListLJJLIL.isEmpty())) {
                NLEVideoAnimation nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL);
                if (nLEVideoAnimation2 != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                    strLIZ = nLESegmentVideoAnimationLJJJIL2.LIZ();
                } else {
                    strLIZ = null;
                }
                String strLIZ2 = C1267390iyc.LIZ(strLIZ);
                if (strLIZ2 != null && (dynamicLayout = SerializerUtilKt.toDynamicLayout(strLIZ2)) != null) {
                    com.ss.android.ugc.aweme.services.share_story.layout.View viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer");
                    if (viewFindViewById != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
                        top.setOffset(Float.valueOf(-100.0f));
                    }
                    ViewContainer container = dynamicLayout.getContainer();
                    if (container != null && (listFindAllView = DynamicLayoutExtKt.findAllView(container, ImageView.class)) != null) {
                        for (ImageView imageView : listFindAllView) {
                            String uri = ImageViewExtraExtKt.getURI(imageView);
                            if (uri != null && (!StringsKt__StringsKt.isBlank(uri))) {
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null);
                                imageView.setUrl(strReplace$default);
                                imageView.setExtra(null);
                                map.put(uri, strReplace$default);
                            }
                        }
                        String strSerialize = SerializerUtilKt.serialize(dynamicLayout);
                        if (strSerialize != null && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null) {
                            nLESegmentVideoAnimationLJJJIL.LJ(strSerialize);
                        }
                    }
                }
            }
        }
        if (!((Map) aLambdaS292S0300000_18.l1).isEmpty()) {
            ((NLEEditor) aLambdaS292S0300000_18.l2).LIZJ();
            ((NLEEditor) aLambdaS292S0300000_18.l2).LJFF();
            ((NLEEditor) aLambdaS292S0300000_18.l2).LJIJ(0L, 0L);
            ((NLEModel) aLambdaS292S0300000_18.l0).setExtra("forward_to_daily_extra_resources", FormatExtensionKtKt.toJSONString((Map) aLambdaS292S0300000_18.l1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationData creationData, InfiniPackData infiniPackData, PreviewRenderInfo previewRenderInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
        this.l2 = previewRenderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationData creationData, InfiniPackData infiniPackData, C0TZB c0tzb, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
        this.l2 = c0tzb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(Activity activity, Activity activity2, CountDownLatch countDownLatch, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = activity;
        this.l1 = activity2;
        this.l2 = countDownLatch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS292S0300000_18(Intent intent, Intent intent2, List<C1879630yu6> list, InfiniComposer infiniComposer) {
        super(0);
        this.$t = infiniComposer;
        this.l0 = intent;
        this.l1 = intent2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationData creationData, InfiniPackData infiniPackData, InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
        this.l2 = infiniEditSceneSaveAllPackToVideoTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(CreationData creationData, InfiniPackData infiniPackData, TrackModel trackModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
        this.l2 = trackModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(PublishData publishData, PageApi pageApi, OtherPageSettingsManager otherPageSettingsManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = publishData;
        this.l0 = pageApi;
        this.l2 = otherPageSettingsManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS292S0300000_18(ShareToStoryModel shareToStoryModel, DynamicLayout dynamicLayout, C762940TpZ c762940TpZ, int i) {
        super(0);
        this.$t = i;
        this.l1 = shareToStoryModel;
        this.l0 = dynamicLayout;
        this.l2 = c762940TpZ;
    }
}
