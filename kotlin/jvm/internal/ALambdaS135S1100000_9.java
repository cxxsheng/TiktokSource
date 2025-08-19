package kotlin.jvm.internal;

import X.C0GGY;
import X.C0GIP;
import X.C0GJP;
import X.C0GK2;
import X.C0GL0;
import X.C0GNG;
import X.C0TRM;
import X.C0TTS;
import X.C1289540jYL;
import X.C1776250wDM;
import X.C1G59;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2313071FZe;
import X.C2317371Fga;
import X.C416920GGh;
import X.C417040GGt;
import X.C417920GKd;
import X.C418330GLs;
import X.C418540GMn;
import X.C419170GOy;
import X.C419180GOz;
import X.C419480GQd;
import X.C419500GQf;
import X.C423120Gbj;
import X.C433190Gry;
import X.C500380Jd3;
import X.C694510R5y;
import X.InterfaceC404740FnB;
import X.InterfaceC417940GKf;
import X.InterfaceC428000Gjb;
import X.InterfaceC737870SqE;
import android.app.Activity;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basicmodule.selectcity.api.CityListApiManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareAwemeDetailsResp;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.moments.MusicOneKeyEnterAlbumAction;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.record.EffectBackToRecordInspireAction;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCUgcFusionToEditPageJumper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeSearchViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftSaveComponent;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow.ImageFilterPanelDialogFragment;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceScene;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.infini.thumb.InfiniThumbnailMobUtils;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.GenericTemplateMusicFetcher;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS135S1100000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(C0GIP c0gip, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gip;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(C0GNG c0gng, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gng;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(C419170GOy c419170GOy, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c419170GOy;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(InterfaceC737870SqE interfaceC737870SqE, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC737870SqE;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = lightningBottomRecordGuideActionPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AiPortraitModelListResponse aiPortraitModelListResponse, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aiPortraitModelListResponse;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AigcProcessResponse aigcProcessResponse, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aigcProcessResponse;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(MyPandaFragment myPandaFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = myPandaFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(EffectBackToRecordInspireAction effectBackToRecordInspireAction, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = effectBackToRecordInspireAction;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(IExternalService iExternalService, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = iExternalService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(BizDataSchemaCompat bizDataSchemaCompat, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = bizDataSchemaCompat;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(CoCreateMobParam coCreateMobParam, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = coCreateMobParam;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(VideoPublishEditModel videoPublishEditModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(EditPageSlideEffectMobModel editPageSlideEffectMobModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editPageSlideEffectMobModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(EditReportModel editReportModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editReportModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(CreationData creationData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(PublishData publishData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = publishData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(GenericEffectListViewModel genericEffectListViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericEffectListViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AwemeDraftPreviewHolder awemeDraftPreviewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraftPreviewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(ImageFilterPanelDialogFragment imageFilterPanelDialogFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageFilterPanelDialogFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aIGCTemplateLoadingBusinessImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = unifyAIGCEditLoadingUIComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = unifyAIGCEditTaskLogicComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aIGCEffectLoadingBusinessImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(InfiniEffectUGCDataComponent infiniEffectUGCDataComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniEffectUGCDataComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniSlideSlipBottomStickerComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(GenericTemplateEntranceScene genericTemplateEntranceScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = genericTemplateEntranceScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(ImageEditingRootScene imageEditingRootScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageEditingRootScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(SingleEmitter singleEmitter, SingleEmitter<List<String>> singleEmitter2, String str) {
        super(1);
        this.$t = str;
        this.l1 = singleEmitter;
        this.s0 = singleEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(Long l, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = l;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, InterfaceC404740FnB interfaceC404740FnB, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC404740FnB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, TEImageFactory.ImageInfo imageInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, LogPbBean logPbBean, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = logPbBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, MusicOneKeyEnterAlbumAction musicOneKeyEnterAlbumAction, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = musicOneKeyEnterAlbumAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, ShortVideoContext shortVideoContext, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = shortVideoContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, ExcludeSearchViewModel excludeSearchViewModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = excludeSearchViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, GenericTemplate genericTemplate, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = genericTemplate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, ImageFilterPanelDialogFragment imageFilterPanelDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageFilterPanelDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = unifyAIGCEditTaskLogicComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, InfiniAILivePhotoComponent infiniAILivePhotoComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = infiniAILivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, LoraPortraitManagerUIScene loraPortraitManagerUIScene, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = loraPortraitManagerUIScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, ImageUrlStruct imageUrlStruct, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = imageUrlStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, Long l, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(String str, String str2, Continuation<? super UploadAIGCConfig> continuation) {
        super(1);
        this.$t = continuation;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(String str, String str2, Function1<? super AwemeDraft, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(String str, JSONArray jSONArray, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONArray;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(Continuation continuation, Continuation<? super Effect> continuation2, String str) {
        super(1);
        this.$t = str;
        this.l1 = continuation;
        this.s0 = continuation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(Function2 function2, Function2<? super Integer, ? super String, Unit> function22, String str) {
        super(1);
        this.$t = str;
        this.l1 = function2;
        this.s0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(Ref.ObjectRef objectRef, Ref.ObjectRef<Creation> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) throws JSONException {
        ((JSONObject) obj).put(aLambdaS135S1100000_9.s0, (JSONArray) aLambdaS135S1100000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final String str = aLambdaS135S1100000_9.s0;
        final Activity activity = (Activity) aLambdaS135S1100000_9.l1;
        execute.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: X.0GqP
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MusicDetailSmartRouterHelper.doRealScheme(");
                sb.append(str);
                sb.append(')');
                ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
                SmartRouter.buildRoute(activity, str).open();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        C0TTS it = (C0TTS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.equals(it.LIZIZ.getCreationId(), aLambdaS135S1100000_9.s0)) {
            ((Ref.BooleanRef) aLambdaS135S1100000_9.l1).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final String str = aLambdaS135S1100000_9.s0;
        final Activity activity = (Activity) aLambdaS135S1100000_9.l1;
        execute.asyncService("MusicDetailInflow", new SimpleServiceLoadCallback() { // from class: X.0GqQ
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MusicDetailSmartRouterHelper.doRealScheme(");
                sb.append(str);
                sb.append(')');
                ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
                SmartRouter.buildRoute(activity, str).open();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS135S1100000_9.s0);
        audio.setBeatModeState((Integer) aLambdaS135S1100000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        final Continuation continuation = (Continuation) obj;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        IExternalService iExternalService = (IExternalService) aLambdaS135S1100000_9.l1;
        final String str = aLambdaS135S1100000_9.s0;
        iExternalService.asyncService(str, new SimpleServiceLoadCallback(str, continuation) { // from class: X.0GSh
            public final Continuation<AsyncAVService> LIZ;
            public final /* synthetic */ String LIZIZ;

            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                super.onDismiss();
                Continuation<AsyncAVService> continuation2 = this.LIZ;
                Object objCreateFailure = ResultKt.createFailure(LIZ("onDismiss"));
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }

            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                super.onFailed();
                Continuation<AsyncAVService> continuation2 = this.LIZ;
                Object objCreateFailure = ResultKt.createFailure(LIZ("onFailed"));
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }

            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                super.onOK();
                Continuation<AsyncAVService> continuation2 = this.LIZ;
                Object objCreateFailure = ResultKt.createFailure(LIZ("onOK"));
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }

            public final Throwable LIZ(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append(":ContinuationServiceLoadCallback#");
                sb.append(str2);
                return new IllegalStateException(StringBuilderCache.release(sb));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                this.LIZ = continuation;
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                Continuation<AsyncAVService> continuation2 = this.LIZ;
                Result.m1866constructorimpl(service);
                continuation2.resumeWith(service);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", (Long) aLambdaS135S1100000_9.l1);
        creativeMobEvent.appendParam("video_url", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        LiveDataWrapper<List<GenericEffectPanelModel>> liveDataWrapper = (LiveDataWrapper) obj;
        GenericEffectListViewModel genericEffectListViewModel = (GenericEffectListViewModel) aLambdaS135S1100000_9.l1;
        String str = aLambdaS135S1100000_9.s0;
        Intrinsics.checkNotNull(liveDataWrapper);
        genericEffectListViewModel.Yk1(str, liveDataWrapper);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(true);
        save.setOnPreSave(new UnifyAIGCEditTaskLogicComponent$saveDraftListener$4$2$3$3$3$1$1((C0GIP) aLambdaS135S1100000_9.l1, aLambdaS135S1100000_9.s0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        C423120Gbj it = (C423120Gbj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((SingleEmitter) aLambdaS135S1100000_9.l1).onSuccess(CollectionsKt__CollectionsJVMKt.listOf(aLambdaS135S1100000_9.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InfiniThumbnailMobUtils.LIZ((CreationData) aLambdaS135S1100000_9.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        InfiniThumbnailMobUtils.LIZ((CreationData) aLambdaS135S1100000_9.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_method", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS135S1100000_9.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        FileUtils.LJIJI(aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        AVMusic aVMusic = (AVMusic) obj;
        GenericTemplateMusicFetcher.LIZ.getClass();
        GenericTemplateMusicFetcher.LIZIZ.put(aLambdaS135S1100000_9.s0, aVMusic);
        Continuation continuation = (Continuation) aLambdaS135S1100000_9.l1;
        Result.m1866constructorimpl(aVMusic);
        continuation.resumeWith(aVMusic);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        ((InterfaceC404740FnB) aLambdaS135S1100000_9.l1).LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("type", aLambdaS135S1100000_9.s0), TuplesKt.to("data", (String) obj)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        PandaNetWithReqParam callProfileApiV2 = (PandaNetWithReqParam) obj;
        Intrinsics.checkNotNullParameter(callProfileApiV2, "$this$callProfileApiV2");
        callProfileApiV2.LIZIZ = new ALambdaS163S1100000_38((MyPandaFragment) aLambdaS135S1100000_9.l1, aLambdaS135S1100000_9.s0, 15);
        callProfileApiV2.LIZJ = new ALambdaS946S0100000_9((MyPandaFragment) aLambdaS135S1100000_9.l1, 24);
        callProfileApiV2.LJ = new ALambdaS946S0100000_9((MyPandaFragment) aLambdaS135S1100000_9.l1, 25);
        callProfileApiV2.LIZ(AFLambdaS422S0000000_9.get$arr$(42));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((EffectBackToRecordInspireAction) aLambdaS135S1100000_9.l1, 297)));
        creation.setCamera(CreationDslKt.camera(new ALambdaS60S1000000_9(aLambdaS135S1100000_9.s0, 18)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(AFLambdaS362S0000000_9.get$arr$(195)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AICreationTaskInfo) aLambdaS135S1100000_9.l1).getDraftId());
        creativeMobEvent.appendParam("enter_from", "query_update");
        creativeMobEvent.appendParam("nle_string", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AICreationTaskInfo) ((Ref.ObjectRef) aLambdaS135S1100000_9.l1).element).getDraftId());
        creativeMobEvent.appendParam("enter_from", "query_update");
        creativeMobEvent.appendParam("nle_string", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getTaskId(), ((AICreationTaskInfo) aLambdaS135S1100000_9.l1).getTaskId()) && Intrinsics.areEqual(it.getDraftId(), ((AICreationTaskInfo) aLambdaS135S1100000_9.l1).getDraftId())) {
            return AICreationTaskInfo.LIZ(it, null, null, 0, aLambdaS135S1100000_9.s0, 0, null, null, false, 16777199);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepConcurrentEndAndReport);
        AIGCPerfMonitorParamProvidersKt.LIZIZ(stepConcurrentEndAndReport, (C0GNG) aLambdaS135S1100000_9.l1);
        stepConcurrentEndAndReport.param("status", 1);
        stepConcurrentEndAndReport.param("error_code", -100017);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadAigcTemplateResource fail msg:");
        sb.append(aLambdaS135S1100000_9.s0);
        stepConcurrentEndAndReport.param("error_msg", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        long jCurrentTimeMillis;
        C0GK2 reportOnly = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(reportOnly, "$this$reportOnly");
        reportOnly.param("step_name", aLambdaS135S1100000_9.s0);
        reportOnly.param("status", -1);
        Long l = (Long) aLambdaS135S1100000_9.l1;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        reportOnly.param("timestamp", jCurrentTimeMillis);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        EditorComposer infiniEditor;
        InfiniComposerDSL infiniEditor2 = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor2, "$this$infiniEditor");
        Creation creation = (Creation) ((Ref.ObjectRef) aLambdaS135S1100000_9.l1).element;
        if (creation != null) {
            infiniEditor = creation.getInfiniEditor();
        } else {
            infiniEditor = null;
        }
        infiniEditor2.copyFrom(infiniEditor);
        infiniEditor2.effect(new ALambdaS63S1000000_12(aLambdaS135S1100000_9.s0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS135S1100000_9.s0;
        String json = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("search_keyword", str);
        LogPbBean logPbBean = (LogPbBean) aLambdaS135S1100000_9.l1;
        if (logPbBean != null) {
            json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, logPbBean);
        }
        creativeMobEvent.appendParam("log_pb", json);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        String str = aLambdaS135S1100000_9.s0;
        String json = "";
        if (str == null) {
            str = "";
        }
        map.put("search_keyword", str);
        if (((LogPbBean) aLambdaS135S1100000_9.l1) != null) {
            json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), (LogPbBean) aLambdaS135S1100000_9.l1);
        }
        map.put("log_pb", json);
        creativeMobEvent.appendParam(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS135S1100000_9.l1).F);
        creativeMobEvent.appendParam("shoot_way", "direct_shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        boolean zSaveDraft;
        SQLiteDatabase writeDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(writeDB, "$this$writeDB");
        DraftSaveComponent draftSaveComponent = DraftSaveComponent.LJFF;
        draftSaveComponent.getClass();
        AwemeDraft awemeDraftQueryDraft = DraftQueryComponent.LJFF.queryDraft(aLambdaS135S1100000_9.s0);
        ((Function1) aLambdaS135S1100000_9.l1).invoke(awemeDraftQueryDraft);
        if (awemeDraftQueryDraft == null) {
            zSaveDraft = false;
        } else {
            zSaveDraft = draftSaveComponent.saveDraft(awemeDraftQueryDraft, (DraftVisibility) null);
        }
        return Boolean.valueOf(zSaveDraft);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String groupIdForMob;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS135S1100000_9.s0);
        bizData.setShootWay("photo_filter_anchor");
        bizData.setEnterFrom("homepage_hot");
        Aweme aweme = ((ImageFilterPanelDialogFragment) aLambdaS135S1100000_9.l1).aweme;
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        bizData.setFromGroupId(groupIdForMob);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            return CityListApiManager.LIZ(0, ((NearbyTabPopupMenuManager) aLambdaS135S1100000_9.l1).LIZ, aLambdaS135S1100000_9.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.tabmenu.ba.NearbyTabPopupMenuManager$reqCityList$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniEffectUGCDataComponent) aLambdaS135S1100000_9.l1).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("event_type", InfiniEffectUGCDataComponent.EventType.START.getValue());
        creativeMobEvent.appendParam("effect_id", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("prop_id", aLambdaS135S1100000_9.s0);
        String creationId = ((CreationData) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setType(InfiniResourceMode.IMAGE);
        String str = aLambdaS135S1100000_9.s0;
        String str2 = "place_holder_download_image_fail";
        if (str == null) {
            str = "place_holder_download_image_fail";
        }
        clip.setFileUri(str);
        String str3 = aLambdaS135S1100000_9.s0;
        if (str3 != null) {
            str2 = str3;
        }
        clip.setFileUrl(str2);
        clip.setOriginWidth(((ImageUrlStruct) aLambdaS135S1100000_9.l1).width);
        clip.setOriginHeight(((ImageUrlStruct) aLambdaS135S1100000_9.l1).height);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC737870SqE) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InterfaceC737870SqE) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("sticker_id", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AIGCMobUtils.LJJJ(aLambdaS135S1100000_9.s0, "resets");
        ((InterfaceC428000Gjb) ((LoraPortraitManagerUIScene) aLambdaS135S1100000_9.l1).o.getValue()).show();
        AIGCMobUtils.LJJLIIJ(aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AIGCMobUtils.LJJJ(aLambdaS135S1100000_9.s0, "delete");
        ((InterfaceC428000Gjb) ((LoraPortraitManagerUIScene) aLambdaS135S1100000_9.l1).n.getValue()).show();
        AIGCMobUtils.LJJLIIIJL(aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS135S1100000_9.s0);
        clip.setFileUri(aLambdaS135S1100000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EditorHelperStatus editorHelperStatus;
        AiPortraitUserModelStruct modelInfoImpl;
        List<AiPortraitModelStruct> modelListImpl;
        Object next;
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AiPortraitModelListResponse aiPortraitModelListResponse = (AiPortraitModelListResponse) aLambdaS135S1100000_9.l1;
        C419480GQd c419480GQd = null;
        if (aiPortraitModelListResponse != null && (modelInfoImpl = aiPortraitModelListResponse.getModelInfoImpl()) != null && (modelListImpl = modelInfoImpl.getModelListImpl()) != null) {
            String str = aLambdaS135S1100000_9.s0;
            Iterator<T> it = modelListImpl.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AiPortraitModelStruct) next).getModeIdImpl(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) next;
            if (aiPortraitModelStruct != null) {
                c419480GQd = new C419480GQd(aiPortraitModelStruct);
            }
        }
        if (setState.LJFF.isRunning()) {
            editorHelperStatus = setState.LJFF;
        } else {
            editorHelperStatus = EditorHelperStatus.GENERATE;
        }
        return C419500GQf.LIZ(setState, c419480GQd, null, null, null, null, editorHelperStatus, null, null, false, false, null, null, null, false, 16094);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        List<AigcGenerationStruct> listEmptyList;
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum;
        if (((Throwable) obj) instanceof CancellationException) {
            C419180GOz c419180GOz = (C419180GOz) ((C419170GOy) aLambdaS135S1100000_9.l1).u0().getRecordList().getValue();
            if (c419180GOz == null || (listEmptyList = c419180GOz.LJI()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String str = aLambdaS135S1100000_9.s0;
            Pair pair = (Pair) ((C419170GOy) aLambdaS135S1100000_9.l1).u0().NQ0().getValue();
            if (pair == null || (aiPortraitTaskStatusEnum = (AiPortraitTaskStatusEnum) pair.getFirst()) == null) {
                aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitFailed;
            }
            AIProfilePortraitMobUtils.LJ(listEmptyList.size(), str, AIProfilePortraitMobUtils.LIZ(aiPortraitTaskStatusEnum, !listEmptyList.isEmpty()), !listEmptyList.isEmpty());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        int statusCodeImpl;
        String taskIdImpl;
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        AigcProcessResponse aigcProcessResponse = (AigcProcessResponse) aLambdaS135S1100000_9.l1;
        int i = 0;
        if (aigcProcessResponse != null) {
            statusCodeImpl = aigcProcessResponse.getStatusCodeImpl();
        } else {
            statusCodeImpl = 0;
        }
        stepEndAndReport.param("error_code", statusCodeImpl);
        stepEndAndReport.param("request_background_state", aLambdaS135S1100000_9.s0);
        AigcProcessResponse aigcProcessResponse2 = (AigcProcessResponse) aLambdaS135S1100000_9.l1;
        if (aigcProcessResponse2 != null && aigcProcessResponse2.getStatusCodeImpl() == 0) {
            i = 1;
        }
        stepEndAndReport.param("status", i ^ 1);
        AigcProcessResponse aigcProcessResponse3 = (AigcProcessResponse) aLambdaS135S1100000_9.l1;
        if (aigcProcessResponse3 == null || (taskIdImpl = aigcProcessResponse3.getTaskIdImpl()) == null) {
            taskIdImpl = "";
        }
        stepEndAndReport.param("task_id", taskIdImpl);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        String str = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", str);
        String str3 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).b;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", str3);
        String str4 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).d;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("content_type", str4);
        String str5 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).a;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("enter_from", str2);
        pairArr[4] = TuplesKt.to("click_area", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        String str = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", str);
        String str3 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).b;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", str3);
        String str4 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).d;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("content_type", str4);
        String str5 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).a;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("enter_from", str2);
        pairArr[4] = TuplesKt.to("to_user_id", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        String str = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", str);
        String str3 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).b;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", str3);
        String str4 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).d;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("content_type", str4);
        String str5 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).a;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("enter_from", str2);
        pairArr[4] = TuplesKt.to("click_area", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        String str = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", str);
        String str3 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).b;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", str3);
        String str4 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).d;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("content_type", str4);
        String str5 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).a;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("enter_from", str2);
        pairArr[4] = TuplesKt.to("to_user_id", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[5];
        String str = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("creation_id", str);
        String str3 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).b;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shoot_way", str3);
        String str4 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).d;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("content_type", str4);
        String str5 = ((CoCreateMobParam) aLambdaS135S1100000_9.l1).a;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("enter_from", str2);
        pairArr[4] = TuplesKt.to("to_user_id", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS135S1100000_9.s0);
        clip.setFileUri(aLambdaS135S1100000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS135S1100000_9.s0);
        clip.setFileUri(aLambdaS135S1100000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS135S1100000_9.s0);
        clip.setFileUri(aLambdaS135S1100000_9.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS135S1100000_9.l1).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_method", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String enterFrom;
        String shootWay;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EditReportModel editReportModel = (EditReportModel) aLambdaS135S1100000_9.l1;
        String contentType = null;
        if (editReportModel != null) {
            enterFrom = editReportModel.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        EditReportModel editReportModel2 = (EditReportModel) aLambdaS135S1100000_9.l1;
        if (editReportModel2 != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditReportModel editReportModel3 = (EditReportModel) aLambdaS135S1100000_9.l1;
        if (editReportModel3 != null) {
            contentType = editReportModel3.getContentType();
        }
        creativeMobEvent.appendParam("content_type", contentType);
        creativeMobEvent.appendParam("creation_id", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((LightningBottomRecordGuideActionPresenter) aLambdaS135S1100000_9.l1).h);
        eventMapBuilderNewBuilder.appendParam("shoot_way", "fast_shoot_again");
        eventMapBuilderNewBuilder.appendParam("creation_id", aLambdaS135S1100000_9.s0);
        eventMapBuilderNewBuilder.appendParam("publish_cnt", execute.publishService().getPublishTaskSize());
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("photo_source", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getPhotoSource());
        creativeMobEvent.appendParam("enter_from", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("enter_method", "publishing");
        String str = ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).awemeId;
        if (str != null && str.length() > 0) {
            creativeMobEvent.appendParam("group_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).awemeId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_source", ((PublishData) aLambdaS135S1100000_9.l1).getMobData().getContentSource());
        creativeMobEvent.appendParam("content_type", ((PublishData) aLambdaS135S1100000_9.l1).getMobData().getContentType());
        creativeMobEvent.appendParam("is_multi_content", ((PublishData) aLambdaS135S1100000_9.l1).getMobData().isMultiContent());
        creativeMobEvent.appendParam("slide_method", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String enterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (TextUtils.isEmpty(((ShortVideoContext) aLambdaS135S1100000_9.l1).getEditReportModel().getEnterFrom())) {
            enterFrom = ((ShortVideoContext) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay();
        } else {
            enterFrom = ((ShortVideoContext) aLambdaS135S1100000_9.l1).getEditReportModel().getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("prop_id", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        UploadAuthKeyConfig config = (UploadAuthKeyConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAuthKey success ");
        sb.append(aLambdaS135S1100000_9.s0);
        sb.append(' ');
        sb.append(config.f);
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
        UploadAIGCConfig uploadAIGCConfig = config.f;
        if (uploadAIGCConfig != null) {
            Continuation continuation = (Continuation) aLambdaS135S1100000_9.l1;
            Result.m1866constructorimpl(uploadAIGCConfig);
            continuation.resumeWith(uploadAIGCConfig);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS135S1100000_9.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aLambdaS135S1100000_9.s0);
            sb2.append(" config.aigcConfig is null");
            Object objCreateFailure = ResultKt.createFailure(new IllegalStateException(StringBuilderCache.release(sb2)));
            Result.m1866constructorimpl(objCreateFailure);
            continuation2.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        TextView textView;
        int iIntValue = ((Number) obj).intValue();
        BriefAwemeDraft mData = ((AwemeDraftPreviewHolder) aLambdaS135S1100000_9.l1).a;
        Intrinsics.checkNotNullExpressionValue(mData, "mData");
        if (C2313071FZe.LIZLLL((AwemeDraft) mData) && (textView = ((AwemeDraftPreviewHolder) aLambdaS135S1100000_9.l1).k) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS135S1100000_9.s0);
            sb.append(' ');
            sb.append(iIntValue);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS893S0100000_9((ImageFilterPanelDialogFragment) aLambdaS135S1100000_9.l1, 759)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS135S1100000_9(aLambdaS135S1100000_9.s0, (ImageFilterPanelDialogFragment) aLambdaS135S1100000_9.l1, 54)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(810)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS937S0100000_53((ImageFilterPanelDialogFragment) aLambdaS135S1100000_9.l1, 122)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS135S1100000_9.l1;
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
        } else {
            strLJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS135S1100000_9.l1;
        if (videoPublishEditModel2 != null) {
            numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel2));
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("aweme_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS135S1100000_9.l1;
        if (videoPublishEditModel3 != null && (editReportModel2 = videoPublishEditModel3.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) aLambdaS135S1100000_9.l1;
        if (videoPublishEditModel4 != null && (editReportModel = videoPublishEditModel4.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (VideoPublishEditModel) aLambdaS135S1100000_9.l1, aLambdaS135S1100000_9.s0);
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, aLambdaS135S1100000_9.s0, creativeMobEvent.builder().toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String shootEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("aweme_type", CreationReviewerExtKt.LJJIJIL((CreationData) aLambdaS135S1100000_9.l1));
        EditReportModel editReportModel = ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel();
        String enterFrom = null;
        if (editReportModel != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        EditReportModel editReportModel2 = ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (CreationData) aLambdaS135S1100000_9.l1, aLambdaS135S1100000_9.s0);
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, aLambdaS135S1100000_9.s0, creativeMobEvent.builder().toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        C418330GLs c418330GLs;
        String str;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C418330GLs c418330GLsLIZLLL;
        if (((Boolean) obj).booleanValue()) {
            ((AIGCTemplateLoadingBusinessImpl) aLambdaS135S1100000_9.l1).LJIILL("terminateAITask: cancel aigc task");
            AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl = (AIGCTemplateLoadingBusinessImpl) aLambdaS135S1100000_9.l1;
            InterfaceC417940GKf interfaceC417940GKf = aIGCTemplateLoadingBusinessImpl.c;
            if (interfaceC417940GKf != null && (c694510R5yLLLLJI = interfaceC417940GKf.LLLLJI()) != null && (c418330GLsLIZLLL = c694510R5yLLLLJI.LIZLLL()) != null) {
                str = null;
                c418330GLs = C418330GLs.LIZ(c418330GLsLIZLLL, null, AIGCLoadingEnum.AIGC_CANCEL, null, UnifyAIGCEditLoadingRetryState.CANCEL, null, null, null, null, 2013);
            } else {
                str = null;
                c418330GLs = new C418330GLs(UnifyAIGCLoadingSceneDisplay.TEMPLATE, AIGCLoadingEnum.AIGC_CANCEL, (String) null, (String) null, (String) null, UnifyAIGCEditLoadingRetryState.CANCEL, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2012);
            }
            aIGCTemplateLoadingBusinessImpl.LJIILLIIL(c418330GLs);
            InterfaceC417940GKf interfaceC417940GKf2 = ((AIGCTemplateLoadingBusinessImpl) aLambdaS135S1100000_9.l1).c;
            if (interfaceC417940GKf2 != null) {
                interfaceC417940GKf2.sK0(aLambdaS135S1100000_9.s0);
            }
            InterfaceC417940GKf interfaceC417940GKf3 = ((AIGCTemplateLoadingBusinessImpl) aLambdaS135S1100000_9.l1).c;
            if (interfaceC417940GKf3 != null) {
                interfaceC417940GKf3.RC0(str, UnifyAIGCLoadingSceneDisplay.TEMPLATE, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        Exception illegalStateException;
        ExceptionResult exceptionResult = (ExceptionResult) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect from effectId onFail: failed to download effect: e = ");
        sb.append(exceptionResult);
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        Continuation continuation = (Continuation) aLambdaS135S1100000_9.l1;
        if (exceptionResult == null || (illegalStateException = exceptionResult.getException()) == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchEffect ");
            sb2.append(aLambdaS135S1100000_9.s0);
            sb2.append(" onFail");
            illegalStateException = new IllegalStateException(StringBuilderCache.release(sb2));
        }
        Object objCreateFailure = ResultKt.createFailure(illegalStateException);
        Result.m1866constructorimpl(objCreateFailure);
        continuation.resumeWith(objCreateFailure);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getTaskId(), ((UnifyAIGCEditLoadingUIComponent) aLambdaS135S1100000_9.l1).q)) {
            C0GGY c0ggy = C0GGY.LIZIZ;
            ((UnifyAIGCEditLoadingUIComponent) aLambdaS135S1100000_9.l1).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTerminatedTaskInfo deletedTaskId ");
            sb.append(((UnifyAIGCEditLoadingUIComponent) aLambdaS135S1100000_9.l1).q);
            sb.append(", id ");
            sb.append(aLambdaS135S1100000_9.s0);
            C1G59.LJIILJJIL(c0ggy, "UnifyAIGCEditLoadingUIComponent", StringBuilderCache.release(sb));
            return AICreationTaskInfo.LIZ(it, null, aLambdaS135S1100000_9.s0, 0, null, 0, null, null, false, 16777211);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String aigcGenerateResourceType;
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getTaskId(), aLambdaS135S1100000_9.s0)) {
            AICreationEditModel aiCreationEditModel = ((UnifyAIGCEditTaskLogicComponent) aLambdaS135S1100000_9.l1).d.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
            } else {
                aigcGenerateResourceType = null;
            }
            if (Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.LivePhoto.getValue())) {
                return AICreationTaskInfo.LIZ(it, null, null, 0, null, 0, null, AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto, false, 16776703);
            }
            return it;
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            EventBus.getDefault().post(C417040GGt.LIZ);
            ((AIGCEffectLoadingBusinessImpl) aLambdaS135S1100000_9.l1).LJJ("terminateAITask: cancel aigc task");
            ((AIGCEffectLoadingBusinessImpl) aLambdaS135S1100000_9.l1).LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_CANCEL, (String) null, (String) null, (String) null, UnifyAIGCEditLoadingRetryState.CANCEL, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2013));
            InterfaceC417940GKf interfaceC417940GKf = ((AIGCEffectLoadingBusinessImpl) aLambdaS135S1100000_9.l1).k;
            if (interfaceC417940GKf != null) {
                interfaceC417940GKf.sK0(aLambdaS135S1100000_9.s0);
            }
            InterfaceC417940GKf interfaceC417940GKf2 = ((AIGCEffectLoadingBusinessImpl) aLambdaS135S1100000_9.l1).k;
            if (interfaceC417940GKf2 != null) {
                interfaceC417940GKf2.RC0(null, UnifyAIGCLoadingSceneDisplay.PROP, false);
            }
            ((AIGCEffectLoadingBusinessImpl) aLambdaS135S1100000_9.l1).n = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((InfiniSlideSlipBottomStickerComponent) aLambdaS135S1100000_9.l1).getCreationData().getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("prop_id", aLambdaS135S1100000_9.s0);
        String creationId = ((InfiniSlideSlipBottomStickerComponent) aLambdaS135S1100000_9.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("eraser_used_type", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        boolean z;
        String imprId;
        FeedShareAwemeDetailsResp feedShareAwemeDetailsResp = (FeedShareAwemeDetailsResp) obj;
        List<Aweme> items = feedShareAwemeDetailsResp.getItems();
        if (items != null && !items.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Aweme aweme = null;
        if (z) {
            ((Function1) aLambdaS135S1100000_9.l1).invoke(null);
        } else {
            List<Aweme> items2 = feedShareAwemeDetailsResp.getItems();
            if (items2 != null) {
                String str = aLambdaS135S1100000_9.s0;
                Aweme aweme2 = null;
                for (Aweme aweme3 : items2) {
                    if (Intrinsics.areEqual(aweme3.getAid(), str)) {
                        aweme2 = aweme3;
                    }
                    com.ss.android.ugc.aweme.feed.model.LogPbBean logPb = feedShareAwemeDetailsResp.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    aweme3.setRequestId(imprId);
                }
                aweme = aweme2;
            }
            ((Function1) aLambdaS135S1100000_9.l1).invoke(aweme);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getTaskId(), aLambdaS135S1100000_9.s0)) {
            InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aLambdaS135S1100000_9.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[bindStaticTaskWithDraft] rebind fromTaskId ");
            sb.append(aLambdaS135S1100000_9.s0);
            sb.append(", id ");
            sb.append(it.getTaskId());
            infiniAILivePhotoComponent.I0(StringBuilderCache.release(sb));
            String creationId = ((InfiniAILivePhotoComponent) aLambdaS135S1100000_9.l1).getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            return AICreationTaskInfo.LIZ(it, null, null, 0, creationId, 0, null, null, false, 16777199);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        AICreationTaskInfo it = (AICreationTaskInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getTaskId(), aLambdaS135S1100000_9.s0)) {
            InfiniAILivePhotoComponent infiniAILivePhotoComponent = (InfiniAILivePhotoComponent) aLambdaS135S1100000_9.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[bindStaticTaskWithDraft] unbind fromTaskId ");
            sb.append(aLambdaS135S1100000_9.s0);
            sb.append(", id ");
            sb.append(it.getTaskId());
            infiniAILivePhotoComponent.I0(StringBuilderCache.release(sb));
            return AICreationTaskInfo.LIZ(it, null, null, 0, "", 0, null, null, false, 16777199);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS135S1100000_9.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS135S1100000_9.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_id", ((ShortVideoContext) aLambdaS135S1100000_9.l1).d);
        creativeMobEvent.appendParam("mv_id", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("prop_id", "");
        creativeMobEvent.appendParam("content_source", "shoot");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS135S1100000_9.l1).F);
        creativeMobEvent.appendParam("publish_cnt", ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getPublishTaskSize());
        C0TRM.LJIILLIIL(null, creativeMobEvent);
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        int statusCode;
        String traceCode;
        Throwable th = (Throwable) obj;
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            statusCode = cronetIOException.getStatusCode();
            traceCode = cronetIOException.traceCode;
            Intrinsics.checkNotNullExpressionValue(traceCode, "traceCode");
        } else {
            statusCode = -1;
            traceCode = "";
        }
        Function2 function2 = (Function2) aLambdaS135S1100000_9.l1;
        if (function2 != null) {
            Integer numValueOf = Integer.valueOf(statusCode);
            String message = th.getMessage();
            if (message == null) {
                message = "network error";
            }
            function2.invoke(numValueOf, message);
        }
        ToolsLogUtil.e(C433190Gry.LIZIZ, "ImuseTemplateEntranceService", "query template fail : t = $");
        TemplateMonitor.LJIILIIL(aLambdaS135S1100000_9.s0, th.toString(), false, Integer.valueOf(statusCode), traceCode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_id", ((ShortVideoContext) aLambdaS135S1100000_9.l1).d);
        creativeMobEvent.appendParam("mv_id", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("prop_id", "");
        creativeMobEvent.appendParam("content_source", "shoot");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS135S1100000_9.l1).F);
        creativeMobEvent.appendParam("publish_cnt", ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getPublishTaskSize());
        C0TRM.LJIILLIIL(null, creativeMobEvent);
        C0TRM.LJIJ(creativeMobEvent);
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String enterFrom;
        String shootWay;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_source", "upload");
        BizDataSchemaCompat bizDataSchemaCompat = (BizDataSchemaCompat) aLambdaS135S1100000_9.l1;
        String shootEnterFrom = null;
        if (bizDataSchemaCompat != null) {
            enterFrom = bizDataSchemaCompat.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        BizDataSchemaCompat bizDataSchemaCompat2 = (BizDataSchemaCompat) aLambdaS135S1100000_9.l1;
        if (bizDataSchemaCompat2 != null) {
            shootWay = bizDataSchemaCompat2.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        BizDataSchemaCompat bizDataSchemaCompat3 = (BizDataSchemaCompat) aLambdaS135S1100000_9.l1;
        if (bizDataSchemaCompat3 != null) {
            shootEnterFrom = bizDataSchemaCompat3.getShootEnterFrom();
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        creativeMobEvent.appendParam("fail_reason", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("yearbook_flashback_cnt_case", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditRootScene) aLambdaS135S1100000_9.l1).LLLLIILL().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((EditRootScene) aLambdaS135S1100000_9.l1).LLLLIILL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((EditRootScene) aLambdaS135S1100000_9.l1).LLLLIILL()));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((EditRootScene) aLambdaS135S1100000_9.l1).LLLLIILL()));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("scene_id", "1002");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((EditPageSlideSlipBottomStickerComponent) aLambdaS135S1100000_9.l1).s0().getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("prop_id", aLambdaS135S1100000_9.s0);
        String creationId = ((EditPageSlideSlipBottomStickerComponent) aLambdaS135S1100000_9.l1).s0().getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String title;
        Long lValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", aLambdaS135S1100000_9.s0);
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS135S1100000_9.l1).getGenericTemplateModel();
        String req_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, title);
        CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS135S1100000_9.l1).getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            lValueOf = Long.valueOf(genericTemplateModel2.getType());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("template_type", lValueOf);
        CKGenericTemplateModel genericTemplateModel3 = ((GenericTemplate) aLambdaS135S1100000_9.l1).getGenericTemplateModel();
        if (genericTemplateModel3 != null) {
            req_id = genericTemplateModel3.getReq_id();
        }
        creativeMobEvent.appendParam("req_id", req_id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String title;
        Long lValueOf;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", aLambdaS135S1100000_9.s0);
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS135S1100000_9.l1).getGenericTemplateModel();
        String req_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, title);
        CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS135S1100000_9.l1).getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            lValueOf = Long.valueOf(genericTemplateModel2.getType());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("template_type", lValueOf);
        CKGenericTemplateModel genericTemplateModel3 = ((GenericTemplate) aLambdaS135S1100000_9.l1).getGenericTemplateModel();
        if (genericTemplateModel3 != null) {
            req_id = genericTemplateModel3.getReq_id();
        }
        creativeMobEvent.appendParam("req_id", req_id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("scene_id", "1002");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS60S1000000_9(aLambdaS135S1100000_9.s0, 11)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((MusicOneKeyEnterAlbumAction) aLambdaS135S1100000_9.l1, 233)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(299)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS937S0100000_53((MusicOneKeyEnterAlbumAction) aLambdaS135S1100000_9.l1, 78)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String shootWay;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS135S1100000_9.l1;
        String str = null;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS135S1100000_9.l1;
        if (shortVideoContext2 != null) {
            str = shortVideoContext2.F;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("content_source", "shoot");
        creativeMobEvent.appendParam("canvas_type", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String shootWay;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS135S1100000_9.l1;
        String str = null;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        ShortVideoContext shortVideoContext2 = (ShortVideoContext) aLambdaS135S1100000_9.l1;
        if (shortVideoContext2 != null) {
            str = shortVideoContext2.F;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("content_source", "shoot");
        creativeMobEvent.appendParam("toast_type", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String json;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        String effectId = ((Effect) aLambdaS135S1100000_9.l1).getEffectId();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        String strLJIIJ = C418540GMn.LJIIJ((Effect) aLambdaS135S1100000_9.l1);
        String effectId2 = ((Effect) aLambdaS135S1100000_9.l1).getEffectId();
        Effect effect = (Effect) aLambdaS135S1100000_9.l1;
        String str = aLambdaS135S1100000_9.s0;
        if (effect != null) {
            json = GsonUtil.toJson(effect);
        } else {
            json = null;
        }
        aiCreationComposer.setAiCreationModel(new AICreationModel(true, effect, effectId, listEmptyList, json, null, effectId2, null, null, null, null, strLJIIJ, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS135S1100000_9.l1);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("photo_source", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getPhotoSource());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("add_type", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ((VideoPublishEditModel) aLambdaS135S1100000_9.l1);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).getEditReportModel().getContentSource());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS135S1100000_9.l1));
        creativeMobEvent.appendParam("enter_from", "video_post_page");
        int i = 1;
        if (iIntValue + iIntValue2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("is_draft", ((VideoPublishEditModel) aLambdaS135S1100000_9.l1).fromDraft() ? 1 : 0);
        creativeMobEvent.appendParam("quit_method", aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String groupIdForMob;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
        Aweme aweme = ((ImageFilterPanelDialogFragment) aLambdaS135S1100000_9.l1).aweme;
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        String creationId = aLambdaS135S1100000_9.s0;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("shoot_way", "photo_filter_anchor");
        c1289540jYL.LIZIZ("enter_from", "homepage_hot");
        c1289540jYL.LIZIZ("from_group_id", groupIdForMob);
        c1289540jYL.LIZIZ("creation_id", creationId);
        for (Map.Entry<String, String> entry : AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams().entrySet()) {
            c1289540jYL.LIZIZ(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        iAVMobServiceProvideMobService.onEventV3("shoot", jSONObjectLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String shootWay = ((GenericTemplateEntranceScene) aLambdaS135S1100000_9.l1).a.getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        String creationId = ((GenericTemplateEntranceScene) aLambdaS135S1100000_9.l1).a.getEditContextModel().getCreationId();
        if (creationId != null) {
            str = creationId;
        }
        creativeMobEvent.appendParam("creation_id", str);
        creativeMobEvent.appendParam("is_multi_content", 1);
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((GenericTemplateEntranceScene) aLambdaS135S1100000_9.l1).a));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((GenericTemplateEntranceScene) aLambdaS135S1100000_9.l1).a));
        creativeMobEvent.appendParam("pic_cnt", ((GenericTemplateEntranceScene) aLambdaS135S1100000_9.l1).a.getEditorData().getMediaCount().LIZIZ);
        creativeMobEvent.appendParam("video_cnt", ((GenericTemplateEntranceScene) aLambdaS135S1100000_9.l1).a.getEditorData().getMediaCount().LIZ);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, aLambdaS135S1100000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS135S1100000_9.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_from", aLambdaS135S1100000_9.s0);
        List<InfiniPackData> packData = ((CreationData) aLambdaS135S1100000_9.l1).getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InfiniPackData) it.next()).getOriginDataList());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((InfiniClipOriginalData) next).getType() == InfiniResourceMode.IMAGE) {
                arrayList2.add(next);
            }
        }
        creativeMobEvent.appendParam("pic_cnt", arrayList2.size());
        List<InfiniPackData> packData2 = ((CreationData) aLambdaS135S1100000_9.l1).getEditorData().getPackData();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = packData2.iterator();
        while (it3.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((InfiniPackData) it3.next()).getOriginDataList());
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (((InfiniClipOriginalData) next2).getType() == InfiniResourceMode.VIDEO) {
                arrayList4.add(next2);
            }
        }
        creativeMobEvent.appendParam("video_cnt", arrayList4.size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("draft_id", ((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL().getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL()));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL()));
        creativeMobEvent.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ(((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL()));
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIIL()));
        creativeMobEvent.appendParam("click_type", aLambdaS135S1100000_9.s0);
        creativeMobEvent.appendParam("is_edited", Boolean.valueOf(((ImageEditingRootScene) aLambdaS135S1100000_9.l1).LLLIZZ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String effectExtra;
        String fromPropId;
        List<String> rawMediaList;
        String aigcFromGroupId;
        String aigcGeneratedMode;
        String aiCreatePage;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String strLJIIJ;
        AICreationEditModel aiCreationEditModel;
        Effect backupEffect;
        AIGCNewPipelineData newPipelineData;
        List<String> modelIdList;
        Effect backupEffect2;
        AICreationEditModel aiCreationEditModel2;
        String aigcGeneratedMode2;
        HashMap map;
        AICreationEditModel aiCreationEditModel3;
        AICreationEditModel aiCreationEditModel4;
        AICreationEditModel aiCreationEditModel5;
        AICreationEditModel aiCreationEditModel6;
        AICreationEditModel aiCreationEditModel7;
        AICreationEditModel aiCreationEditModel8;
        AICreationEditModel aiCreationEditModel9;
        AICreationEditModel aiCreationEditModel10;
        AICreationEditModel aiCreationEditModel11;
        AICreationEditModel aiCreationEditModel12;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        AIGCUgcFusionToolsData fusionToolsData = null;
        if (editPageSlideEffectMobModel2 != null && (aiCreationEditModel12 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
            effectExtra = aiCreationEditModel12.getEffectExtra();
        } else {
            effectExtra = null;
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel3 != null) {
            fromPropId = editPageSlideEffectMobModel3.getFromPropId();
        } else {
            fromPropId = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel4 != null && (aiCreationEditModel11 = editPageSlideEffectMobModel4.getAiCreationEditModel()) != null) {
            rawMediaList = aiCreationEditModel11.getRawMediaList();
        } else {
            rawMediaList = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel5 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel5 != null && (aiCreationEditModel10 = editPageSlideEffectMobModel5.getAiCreationEditModel()) != null) {
            aigcFromGroupId = aiCreationEditModel10.getAigcFromGroupId();
        } else {
            aigcFromGroupId = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel6 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel6 != null && (aiCreationEditModel9 = editPageSlideEffectMobModel6.getAiCreationEditModel()) != null) {
            aigcGeneratedMode = aiCreationEditModel9.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel7 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel7 != null && (aiCreationEditModel8 = editPageSlideEffectMobModel7.getAiCreationEditModel()) != null) {
            aiCreatePage = aiCreationEditModel8.getAiCreatePage();
        } else {
            aiCreatePage = null;
        }
        AICreationQueueInfo aiCreationQueueInfo = null;
        AIGCMobData aIGCMobData = new AIGCMobData(null, null, aigcGeneratedMode, aiCreatePage, null);
        EditPageSlideEffectMobModel editPageSlideEffectMobModel8 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if ((editPageSlideEffectMobModel8 != null && (backupEffect = editPageSlideEffectMobModel8.getEffect()) != null) || ((editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (backupEffect = aiCreationEditModel.getBackupEffect()) != null)) {
            strLJIIJ = C418540GMn.LJIIJ(backupEffect);
        } else {
            strLJIIJ = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel9 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel9 != null && (aiCreationEditModel7 = editPageSlideEffectMobModel9.getAiCreationEditModel()) != null) {
            newPipelineData = aiCreationEditModel7.getNewPipelineData();
        } else {
            newPipelineData = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel10 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel10 != null && (aiCreationEditModel6 = editPageSlideEffectMobModel10.getAiCreationEditModel()) != null) {
            aiCreationQueueInfo = aiCreationEditModel6.getAiCreationQueueInfo();
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel11 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel11 != null && (aiCreationEditModel5 = editPageSlideEffectMobModel11.getAiCreationEditModel()) != null) {
            modelIdList = aiCreationEditModel5.getModelIdList();
        } else {
            modelIdList = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel12 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel12 == null || (backupEffect2 = editPageSlideEffectMobModel12.getEffect()) == null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModel13 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
            if (editPageSlideEffectMobModel13 != null && (aiCreationEditModel2 = editPageSlideEffectMobModel13.getAiCreationEditModel()) != null) {
                backupEffect2 = aiCreationEditModel2.getBackupEffect();
            } else {
                backupEffect2 = null;
            }
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel14 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel14 != null && (aiCreationEditModel4 = editPageSlideEffectMobModel14.getAiCreationEditModel()) != null) {
            aigcGeneratedMode2 = aiCreationEditModel4.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode2 = null;
        }
        String strLIZLLL = aLambdaS135S1100000_9.s0;
        if (strLIZLLL == null) {
            strLIZLLL = C0GJP.LIZLLL();
        }
        if (StringExtKt.isNotNullOrEmpty(effectExtra)) {
            map = new HashMap();
            Intrinsics.checkNotNull(effectExtra);
            map.put("effect_extra", effectExtra);
        } else {
            map = null;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel15 = (EditPageSlideEffectMobModel) aLambdaS135S1100000_9.l1;
        if (editPageSlideEffectMobModel15 != null && (aiCreationEditModel3 = editPageSlideEffectMobModel15.getAiCreationEditModel()) != null) {
            fusionToolsData = aiCreationEditModel3.getFusionToolsData();
        }
        aiCreationComposer.setAiCreationModel(new AICreationModel(false, null, "", listEmptyList, null, null, fromPropId, null, null, null, aIGCMobData, strLJIIJ, rawMediaList, null, map, aigcFromGroupId, null, null, null, null, null, null, null, aiCreationQueueInfo, newPipelineData, null, null, null, null, modelIdList, backupEffect2, aigcGeneratedMode2, strLIZLLL, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, fusionToolsData));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS135S1100000_9 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS135S1100000_9.invoke$37(kotlin.jvm.internal.ALambdaS135S1100000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String shootWay;
        String enterFrom;
        String shootEnterFrom;
        String fromGroupId;
        OneClickFilmConfig oneClickFilmConfig;
        Map<String, String> coreTrackParams;
        Set<Map.Entry<String, String>> setEntrySet;
        Map<String, String> passThrough;
        String enterMethod;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS135S1100000_9.s0);
        BizData bizData = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        String str = "composer";
        if (bizData == null || (shootWay = bizData.getShootWay()) == null) {
            shootWay = "composer";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        BizData bizData2 = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        if (bizData2 == null || (enterFrom = bizData2.getEnterFrom()) == null) {
            enterFrom = "composer";
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        BizData bizData3 = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        if (bizData3 == null || (shootEnterFrom = bizData3.getShootEnterFrom()) == null) {
            shootEnterFrom = "composer";
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        BizData bizData4 = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        if (bizData4 != null && (enterMethod = bizData4.getEnterMethod()) != null) {
            str = enterMethod;
        }
        creativeMobEvent.appendParam("enter_method", str);
        creativeMobEvent.appendParam("last_group_id", ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ());
        BizData bizData5 = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        String str2 = "";
        if (bizData5 == null || (fromGroupId = bizData5.getFromGroupId()) == null) {
            fromGroupId = "";
        }
        creativeMobEvent.appendParam("from_group_id", fromGroupId);
        BizData bizData6 = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        if (bizData6 != null && (passThrough = bizData6.getPassThrough()) != null) {
            for (Map.Entry<String, String> entry : passThrough.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        BizData bizData7 = ((Creation) aLambdaS135S1100000_9.l1).getBizData();
        if (bizData7 != null && (coreTrackParams = bizData7.getCoreTrackParams()) != null && (setEntrySet = coreTrackParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                creativeMobEvent.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        DataConfig dataConfig = ((Creation) aLambdaS135S1100000_9.l1).getDataConfig();
        if (dataConfig != null && (oneClickFilmConfig = dataConfig.getOneClickFilmConfig()) != null) {
            String mvSource = oneClickFilmConfig.getMvSource();
            if (mvSource == null) {
                mvSource = "";
            }
            creativeMobEvent.appendParam("mv_source", mvSource);
            String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) oneClickFilmConfig.getMusicIdList());
            if (str3 != null) {
                str2 = str3;
            }
            creativeMobEvent.appendParam("music_id", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$63(kotlin.jvm.internal.ALambdaS135S1100000_9 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS135S1100000_9.invoke$63(kotlin.jvm.internal.ALambdaS135S1100000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS135S1100000_9 aLambdaS135S1100000_9, Object obj) {
        String modeIdImpl;
        String modeIdImpl2;
        AIGCUGCLORAData aIGCUGCLORADataCopy;
        String aiEntrance;
        String json;
        List<AigcRefImageResource> refImageResources;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        if (AIGCRetryConfig.LIZ() && ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getLoraRetryContext() != null) {
            AICreationRetryContext loraRetryContext = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getLoraRetryContext();
            if (loraRetryContext == null || (modeIdImpl = loraRetryContext.getPublishModelId()) == null) {
                modeIdImpl = C0GJP.LIZLLL();
            }
        } else {
            AiPortraitModelStruct aiPortraitModelStruct = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZIZ.LIZIZ;
            if (aiPortraitModelStruct == null || (modeIdImpl = aiPortraitModelStruct.getModeIdImpl()) == null) {
                modeIdImpl = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZIZ.LIZJ;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishModelId ");
        sb.append(modeIdImpl);
        sb.append(", bizData.modelId ");
        AiPortraitModelStruct aiPortraitModelStruct2 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZIZ.LIZIZ;
        if (aiPortraitModelStruct2 == null || (modeIdImpl2 = aiPortraitModelStruct2.getModeIdImpl()) == null) {
            modeIdImpl2 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZIZ.LIZJ;
        }
        sb.append(modeIdImpl2);
        C417920GKd.LJI("FusionToEditPageJumper", StringBuilderCache.release(sb));
        Effect effect = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getEffect();
        String effectList = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getEffectList();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        String value = AIType.AIUGCLora.getValue();
        AIGCUGCLORAData ugcLoraData = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getUgcLoraData();
        String str = null;
        if (ugcLoraData != null) {
            AIGCUGCLORAData ugcLoraData2 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getUgcLoraData();
            if (ugcLoraData2 != null) {
                refImageResources = ugcLoraData2.getRefImageResources();
            } else {
                refImageResources = null;
            }
            aIGCUGCLORADataCopy = ugcLoraData.copy(ugcLoraData.isLoraUGC, ugcLoraData.needGenerateSticker, ugcLoraData.ugcPrompts, ugcLoraData.queueBackground, ugcLoraData.draftCover, ugcLoraData.hasTriggeredAutoMusic, ugcLoraData.isCreateRole, ugcLoraData.inputWordCount, ugcLoraData.keywordCount, ugcLoraData.aigcGeneratedMode, ugcLoraData.aiTabName, ugcLoraData.originalPropId, ugcLoraData.lokiParamStr, aLambdaS135S1100000_9.s0, ugcLoraData.modelUserType, ugcLoraData.postProcessEffect, ugcLoraData.hasAppliedPostProcessEffect, ugcLoraData.fromCustomKeywords, ugcLoraData.originalUgcPrompts, ugcLoraData.hasRole, ugcLoraData.postResultPath, ugcLoraData.postWatermarkResultPath, refImageResources, ugcLoraData.originalParams, ugcLoraData.postFirstFramePath, ugcLoraData.postProcessEffectUuid, ugcLoraData.postProcessEffectRenderCacheString, ugcLoraData.isPostProcessEffectExtraValid);
        } else {
            aIGCUGCLORADataCopy = null;
        }
        String presetMusic = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getPresetMusic();
        AICreationRetryContext loraRetryContext2 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getLoraRetryContext();
        if (loraRetryContext2 == null || (aiEntrance = loraRetryContext2.getAigcCreateWay()) == null) {
            aiEntrance = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getAiEntrance();
        }
        AIGCMobData aigcMobData = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getAigcMobData();
        if (aigcMobData == null) {
            aigcMobData = new AIGCMobData(null, null, null, "inspiration", null);
        }
        C0GL0 c0gl0 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ;
        ShortVideoContext shortVideoContext = c0gl0.LIZIZ;
        if (shortVideoContext != null) {
            str = shortVideoContext.m5;
        }
        List<String> modelIdList = c0gl0.LIZJ.getModelIdList();
        AICreationRetryContext loraRetryContext3 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getLoraRetryContext();
        String aiEntrance2 = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getAiEntrance();
        String aigcGenerateResourceType = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getAigcGenerateResourceType();
        AIGCUgcFusionToolsData fusionToolsData = ((AIGCUgcFusionToEditPageJumper) aLambdaS135S1100000_9.l1).LIZ.LIZJ.getFusionToolsData();
        String str2 = aLambdaS135S1100000_9.s0;
        if (effect != null) {
            json = GsonUtil.toJson(effect);
        } else {
            json = null;
        }
        aiCreationComposer.setAiCreationModel(new AICreationModel(true, effect, effectList, listEmptyList, json, aiEntrance, str, null, presetMusic, null, aigcMobData, value, null, str2, null, null, null, aIGCUGCLORADataCopy, aiEntrance2, null, null, null, null, null, null, null, null, null, null, modelIdList, null, null, modeIdImpl, null, CollectionsKt__CollectionsKt.emptyList(), aigcGenerateResourceType, null, loraRetryContext3, null, str2, fusionToolsData));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(ShortVideoContext shortVideoContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = shortVideoContext;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(NearbyTabPopupMenuManager nearbyTabPopupMenuManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyTabPopupMenuManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(Effect effect, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AICreationTaskInfo aICreationTaskInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aICreationTaskInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(AIGCUgcFusionToEditPageJumper aIGCUgcFusionToEditPageJumper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aIGCUgcFusionToEditPageJumper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(EditRootScene editRootScene, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editRootScene;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS135S1100000_9(EditPageSlideSlipBottomStickerComponent editPageSlideSlipBottomStickerComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = editPageSlideSlipBottomStickerComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS135S1100000_9(Function1 function1, Function1<? super Aweme, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }
}
