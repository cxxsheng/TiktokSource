package kotlin.jvm.internal;

import X.C091V;
import X.C0G0D;
import X.C0G6C;
import X.C0G6E;
import X.C0G6K;
import X.C0G6M;
import X.C0G6O;
import X.C0G77;
import X.C0G7G;
import X.C0G87;
import X.C0G9G;
import X.C0G9H;
import X.C0GDR;
import X.C0GF6;
import X.C0GK7;
import X.C0GKT;
import X.C0GKV;
import X.C0GKX;
import X.C0GKY;
import X.C0GL5;
import X.C0GL7;
import X.C0GLU;
import X.C0GO5;
import X.C0GOI;
import X.C0GOK;
import X.C0GOW;
import X.C0GOY;
import X.C0GQ9;
import X.C0GU1;
import X.C0GYN;
import X.C0RRS;
import X.C0RWK;
import X.C0TQ4;
import X.C0TQG;
import X.C0TQQ;
import X.C0TQU;
import X.C0U8H;
import X.C0UA5;
import X.C1021060cZJ;
import X.C1301720jrz;
import X.C1332060kev;
import X.C1357810lKS;
import X.C1357860lKX;
import X.C1369710lde;
import X.C1376990lpO;
import X.C1776250wDM;
import X.C1G59;
import X.C1ICM;
import X.C1ICN;
import X.C1ICO;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C331801Aj;
import X.C404380Fmb;
import X.C407860FsD;
import X.C413880G4p;
import X.C416630GFe;
import X.C416640GFf;
import X.C416920GGh;
import X.C417390GIc;
import X.C417570GIu;
import X.C418110GKw;
import X.C418180GLd;
import X.C418190GLe;
import X.C418330GLs;
import X.C418540GMn;
import X.C420070GSk;
import X.C420090GSm;
import X.C420570GUi;
import X.C420690GUu;
import X.C421100GWj;
import X.C421110GWk;
import X.C423110Gbi;
import X.C423870Gcw;
import X.C425060Ger;
import X.C426320Ggt;
import X.C426340Ggv;
import X.C426470Gh8;
import X.C426490GhA;
import X.C429090GlM;
import X.C429110GlO;
import X.C620802Nn;
import X.C635802Th;
import X.C676260QXt;
import X.C677850Qbc;
import X.C694510R5y;
import X.C699860RQn;
import X.C712070Rpi;
import X.C714730Ru0;
import X.C739390Ssg;
import X.C761100Tmb;
import X.InterfaceC1357800lKR;
import X.InterfaceC413960G4x;
import X.InterfaceC414560G7f;
import X.InterfaceC417840GJv;
import X.InterfaceC426510GhC;
import X.InterfaceC679930Qey;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.aigc.AIGCErrorType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionOptimizeTransition;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.net.SplitResultDagNet;
import com.ss.android.ugc.aweme.aigc.node.SplitRequestResultTask;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.album.api.impl.AICreationLoraChosenResultImpl;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.effect.SlideEffectDowngradeCategory;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.message.aigc.UnifyAIGCEffectProcessorImpl;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel;
import com.ss.android.ugc.aweme.pixelplastic.aigc.extension.AigcTemplateCommonExtensionKt;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcCustomKeywordsConfig;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IVideoQualityReportService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.dylite.rapidredsticker.StickerCategoryPostProcessor;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.exclude.ExcludeListViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher;
import com.ss.android.ugc.aweme.sticker.slideslip.CategoryEffectEditSource;
import com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.SingleMvDetailFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.helper.MobHelper;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.external.profile.ui.EffectTemplateCollectionFragment;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateDraftLogic;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent.NewEffectStrategy;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent.OldEffectStrategy;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.MultiModeAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.SynRequestStatus;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEffectMsgHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.AIGCLivePhotoLoadingState;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$cancelAITask$1$1$1$1;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$dealErrorResult$2$1;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCLivePhotoEditorNode;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitSwitchAvatarView;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.effectplatform.model.net.PanelInfoResponse;
import io.reactivex.ObservableEmitter;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS534S0200000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C0G6K c0g6k, C0RWK c0rwk, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0g6k;
        this.l0 = c0rwk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C0GF6 c0gf6, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0gf6;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C0GKX c0gkx, UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0gkx;
        this.l1 = unifyAIGCEditMainComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C0GOK c0gok, LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0gok;
        this.l1 = loraMultiPortraitManagerUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(C0GQ9 c0gq9, C0GQ9 c0gq92, List<AICreationCheckResult> list) {
        super(0);
        this.$t = list;
        this.l1 = c0gq9;
        this.l0 = c0gq92;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C421100GWj c421100GWj, AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = c421100GWj;
        this.l1 = aICreationLoraCustomPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C425060Ger c425060Ger, AigcTemplateAsyncComponent aigcTemplateAsyncComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c425060Ger;
        this.l1 = aigcTemplateAsyncComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C426340Ggv c426340Ggv, DraftLoadFrom draftLoadFrom, int i) {
        super(0);
        this.$t = i;
        this.l1 = c426340Ggv;
        this.l0 = draftLoadFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(C426470Gh8 c426470Gh8, C426470Gh8<InterfaceC426510GhC> c426470Gh82, C429110GlO c429110GlO) {
        super(0);
        this.$t = c429110GlO;
        this.l0 = c426470Gh8;
        this.l1 = c426470Gh82;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(InterfaceC679930Qey interfaceC679930Qey, InterfaceC679930Qey interfaceC679930Qey2, C0GOW<List<AICreationCheckResult>> c0gow) {
        super(0);
        this.$t = c0gow;
        this.l1 = interfaceC679930Qey;
        this.l0 = interfaceC679930Qey2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C714730Ru0 c714730Ru0, UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c714730Ru0;
        this.l1 = unifyAIGCEditEffectComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C0U8H c0u8h, InfiniAICreationNewComponent infiniAICreationNewComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0u8h;
        this.l1 = infiniAICreationNewComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C1369710lde c1369710lde, InspireScene inspireScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1369710lde;
        this.l1 = inspireScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(C1376990lpO c1376990lpO, SplitResultDagNet splitResultDagNet, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1376990lpO;
        this.l1 = splitResultDagNet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(Context context, C0GU1 c0gu1, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c0gu1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(Context context, AICreationTaskInfo aICreationTaskInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(Context context, AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(InfiniChosenResultImpl infiniChosenResultImpl, InfiniChosenResultImpl infiniChosenResultImpl2, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = infiniChosenResultImpl;
        this.l0 = infiniChosenResultImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.l1 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AwemeDraft awemeDraft, ImagesPublishFragment.ShortVideoPublishEntrance shortVideoPublishEntrance, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.l1 = shortVideoPublishEntrance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(MaterialDetail materialDetail, InspireRVAdapter inspireRVAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = materialDetail;
        this.l1 = inspireRVAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(PadChildrenV2ViewModel padChildrenV2ViewModel, C407860FsD c407860FsD, int i) {
        super(0);
        this.$t = i;
        this.l1 = padChildrenV2ViewModel;
        this.l0 = c407860FsD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(AsyncAVService asyncAVService, AsyncAVService asyncAVService2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = asyncAVService;
        this.l0 = asyncAVService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(Creation creation, Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = creation;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(IDraftDataWatcher.DraftDataCallback draftDataCallback, AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.l1 = draftDataCallback;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, AiProfileTaskResponse aiProfileTaskResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = aICreationLoraUploadResultActivity;
        this.l0 = aiProfileTaskResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(ShortVideoContext shortVideoContext, C0G77 c0g77, int i) {
        super(0);
        this.$t = i;
        this.l1 = shortVideoContext;
        this.l0 = c0g77;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(CreationData creationData, CreationData creationData2, C426320Ggt<CreationData> c426320Ggt) {
        super(0);
        this.$t = c426320Ggt;
        this.l0 = creationData;
        this.l1 = creationData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(CreationData creationData, DraftLoadFrom draftLoadFrom, int i) {
        super(0);
        this.$t = i;
        this.l1 = creationData;
        this.l0 = draftLoadFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(CreationData creationData, InfiniPackData infiniPackData, int i) {
        super(0);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = infiniPackData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(CreationData creationData, CreationData creationData2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = creationData;
        this.l1 = creationData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(FavoriteStickerFetcher favoriteStickerFetcher, C413880G4p c413880G4p, int i) {
        super(0);
        this.$t = i;
        this.l1 = favoriteStickerFetcher;
        this.l0 = c413880G4p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(SlidePanelRecentlyUsedFetcher slidePanelRecentlyUsedFetcher, C413880G4p c413880G4p, int i) {
        super(0);
        this.$t = i;
        this.l1 = slidePanelRecentlyUsedFetcher;
        this.l0 = c413880G4p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(SingleMvDetailFragment singleMvDetailFragment, SingleMvDetailFragment singleMvDetailFragment2, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = singleMvDetailFragment;
        this.l0 = singleMvDetailFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(NewMvItem newMvItem, SingleMvDetailFragment singleMvDetailFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = newMvItem;
        this.l1 = singleMvDetailFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(EffectTemplateCollectionFragment effectTemplateCollectionFragment, C1332060kev c1332060kev, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectTemplateCollectionFragment;
        this.l0 = c1332060kev;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(EffectTemplateCollectionFragment effectTemplateCollectionFragment, TemplateCollectEvent templateCollectEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectTemplateCollectionFragment;
        this.l0 = templateCollectEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent, ADVEditorLegacyLogicComponent aDVEditorLegacyLogicComponent2, List<InfiniClipOriginalData> list) {
        super(0);
        this.$t = list;
        this.l1 = aDVEditorLegacyLogicComponent;
        this.l0 = aDVEditorLegacyLogicComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AigcTemplateAsyncComponent aigcTemplateAsyncComponent, C418330GLs c418330GLs, int i) {
        super(0);
        this.$t = i;
        this.l1 = aigcTemplateAsyncComponent;
        this.l0 = c418330GLs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AigcTemplateAsyncComponent aigcTemplateAsyncComponent, AigcClickType aigcClickType, int i) {
        super(0);
        this.$t = i;
        this.l1 = aigcTemplateAsyncComponent;
        this.l0 = aigcClickType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAICreationComponent2 infiniAICreationComponent2, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAICreationComponent2;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAICreationComponent infiniAICreationComponent, C714730Ru0 c714730Ru0, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAICreationComponent;
        this.l0 = c714730Ru0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAICreationComponent infiniAICreationComponent, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAICreationComponent;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, AiProfileTaskResponse aiProfileTaskResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAICreationNewComponent;
        this.l0 = aiProfileTaskResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, Function1<? super Effect, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = infiniAICreationNewComponent;
        this.l0 = infiniAICreationNewComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAILoraPostProcessComponent.NewEffectStrategy newEffectStrategy, C714730Ru0 c714730Ru0, int i) {
        super(0);
        this.$t = i;
        this.l1 = newEffectStrategy;
        this.l0 = c714730Ru0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAILoraPostProcessComponent.NewEffectStrategy newEffectStrategy, InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = newEffectStrategy;
        this.l1 = infiniAILoraPostProcessComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, C714730Ru0 c714730Ru0, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAILoraPostProcessComponent;
        this.l0 = c714730Ru0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAILoraPostProcessComponent;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType, int i) {
        super(0);
        this.$t = i;
        this.l1 = unifyAIGCEditLoadingUIComponent;
        this.l0 = unifyAIGCLoadingSceneType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(UnifyAIGCEditMainComponent unifyAIGCEditMainComponent, C0GKX c0gkx, int i) {
        super(0);
        this.$t = i;
        this.l1 = unifyAIGCEditMainComponent;
        this.l0 = c0gkx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, Continuation<? super C416630GFe> continuation) {
        super(0);
        this.$t = continuation;
        this.l1 = unifyAIGCEditTaskLogicComponent;
        this.l0 = unifyAIGCEditTaskLogicComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, C416640GFf c416640GFf, int i) {
        super(0);
        this.$t = i;
        this.l1 = aIGCEffectLoadingBusinessImpl;
        this.l0 = c416640GFf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, ObjectContainer objectContainer, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniSlideSlipBottomStickerComponent;
        this.l0 = objectContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(InfiniSlideLogicComponent infiniSlideLogicComponent, InfiniSlideLogicComponent<C0UA5> infiniSlideLogicComponent2, ObjectContainer objectContainer) {
        super(0);
        this.$t = objectContainer;
        this.l1 = infiniSlideLogicComponent;
        this.l0 = infiniSlideLogicComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, C416920GGh c416920GGh, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAILivePhotoComponent;
        this.l0 = c416920GGh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, InfiniAILivePhotoComponent infiniAILivePhotoComponent2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = infiniAILivePhotoComponent;
        this.l0 = infiniAILivePhotoComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(AIGCLivePhotoEditorNode aIGCLivePhotoEditorNode, AIGCLivePhotoEditorNode aIGCLivePhotoEditorNode2, List<AIGenerationLivePhotoInfo> list) {
        super(0);
        this.$t = list;
        this.l1 = aIGCLivePhotoEditorNode;
        this.l0 = aIGCLivePhotoEditorNode2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(ExceptionResult exceptionResult, C0GOY c0goy, int i) {
        super(0);
        this.$t = i;
        this.l0 = exceptionResult;
        this.l1 = c0goy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(ExceptionResult exceptionResult, AICreationLoraChosenResultImpl aICreationLoraChosenResultImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = exceptionResult;
        this.l1 = aICreationLoraChosenResultImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(Effect effect, InfiniAICreationComponent infiniAICreationComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = effect;
        this.l1 = infiniAICreationComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InspireScene inspireScene, BaseImageUrlModel baseImageUrlModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = inspireScene;
        this.l0 = baseImageUrlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(PanelInfoResponse panelInfoResponse, NewCoverTextRootComponent newCoverTextRootComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = panelInfoResponse;
        this.l1 = newCoverTextRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(ObservableEmitter observableEmitter, ObservableEmitter<T> observableEmitter2, Throwable th) {
        super(0);
        this.$t = th;
        this.l0 = observableEmitter;
        this.l1 = observableEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(SingleEmitter singleEmitter, SingleEmitter<C429090GlM> singleEmitter2, C426490GhA c426490GhA) {
        super(0);
        this.$t = c426490GhA;
        this.l0 = singleEmitter;
        this.l1 = singleEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Map map, Map<String, Object> map2, LogPbBean logPbBean) {
        super(0);
        this.$t = logPbBean;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function0 function0, Function0<? extends InterfaceC1357800lKR> function02, C0G6K c0g6k) {
        super(0);
        this.$t = c0g6k;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function0 function0, Function0<Unit> function02, TaskCompletionSource<Object> taskCompletionSource) {
        super(0);
        this.$t = taskCompletionSource;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function0 function0, Function0<Unit> function02, ExcludeListViewModel excludeListViewModel) {
        super(0);
        this.$t = excludeListViewModel;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function0 function0, Function0<Unit> function02, CreationData creationData) {
        super(0);
        this.$t = creationData;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function0 function0, Function0<Unit> function02, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent) {
        super(0);
        this.$t = unifyAIGCEditTaskLogicComponent;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function1 function1, Function1<? super List<String>, Unit> function12, AVMusic aVMusic) {
        super(0);
        this.$t = aVMusic;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function1 function1, Function1<? super List<Bitmap>, Unit> function12, List<Bitmap> list) {
        super(0);
        this.$t = list;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function2 function2, Function2<? super C1021060cZJ, ? super Long, ? extends Map<String, ? extends Object>> function22, C1021060cZJ c1021060cZJ) {
        super(0);
        this.$t = c1021060cZJ;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function2 function2, Function2<? super String, Object, Unit> function22, LogPbBean logPbBean) {
        super(0);
        this.$t = logPbBean;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(Ref.LongRef longRef, TextExtraStruct textExtraStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = longRef;
        this.l0 = textExtraStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Ref.ObjectRef objectRef, Ref.ObjectRef<AwemeDraft> objectRef2, Function1<? super AwemeDraft, Unit> function1) {
        super(0);
        this.$t = function1;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function1) aLambdaS534S0200000_9.l0).invoke((List) aLambdaS534S0200000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((AIGCLivePhotoEditorNode) aLambdaS534S0200000_9.l1).LJI((List) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((PadChildrenV2ViewModel) aLambdaS534S0200000_9.l1).c.postValue((C0G9G) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((PadChildrenV2ViewModel) aLambdaS534S0200000_9.l1).b.postValue((C0G9H) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((PadChildrenV2ViewModel) aLambdaS534S0200000_9.l1).d.postValue((C407860FsD) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        return new StickerCategoryPostProcessor((ShortVideoContext) aLambdaS534S0200000_9.l1, (C0G77) aLambdaS534S0200000_9.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((ObservableEmitter) aLambdaS534S0200000_9.l0).tryOnError((Throwable) aLambdaS534S0200000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((IDraftDataWatcher.DraftDataCallback) aLambdaS534S0200000_9.l1).onDraftSave((AwemeDraft) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((IDraftDataWatcher.DraftDataCallback) aLambdaS534S0200000_9.l1).onDraftUpdate((AwemeDraft) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function1) aLambdaS534S0200000_9.l1).invoke((AwemeDraft) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS534S0200000_9 aLambdaS534S0200000_9) throws JSONException {
        InfiniAICreationComponent.a1((InfiniAICreationComponent) aLambdaS534S0200000_9.l1, (Effect) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((InfiniAICreationComponent) aLambdaS534S0200000_9.l1).P0((Effect) aLambdaS534S0200000_9.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((InfiniAICreationComponent2) aLambdaS534S0200000_9.l1).x0((Effect) aLambdaS534S0200000_9.l0, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((MultiModeAIGCEditUpdateHelper) aLambdaS534S0200000_9.l1).LJII((List) aLambdaS534S0200000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((InterfaceC679930Qey) aLambdaS534S0200000_9.l1).T1(30);
        ((C0GOW) aLambdaS534S0200000_9.l0).onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((AsyncAVService) aLambdaS534S0200000_9.l1).uiService().recordService().setAllowCameraReopen(false);
        Function1 function1 = (Function1) aLambdaS534S0200000_9.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((AsyncAVService) aLambdaS534S0200000_9.l1).uiService().recordService().setAllowCameraReopen(false);
        Function1 function1 = (Function1) aLambdaS534S0200000_9.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        CreativeMonitorExperiment.LJII("music_sync_cancel", new ALambdaS114S0101000_9((CreationData) aLambdaS534S0200000_9.l0, 0, 21));
        ((Function0) aLambdaS534S0200000_9.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function0) aLambdaS534S0200000_9.l1).invoke();
        CreativeMonitorExperiment.LJII("music_sync_cancel", new ALambdaS114S0101000_9((CreationData) aLambdaS534S0200000_9.l0, 1, 21));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function1) aLambdaS534S0200000_9.l1).invoke(CollectionsKt__CollectionsJVMKt.listOf(((AVMusic) aLambdaS534S0200000_9.l0).musicName));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        UIUtils.displayToast(((InfiniChosenResultImpl) aLambdaS534S0200000_9.l1).LJIIL(), R.string.__res_0x7f115eab);
        Function1 function1 = (Function1) aLambdaS534S0200000_9.l0;
        if (function1 != null) {
            function1.invoke("");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS534S0200000_9 aLambdaS534S0200000_9) throws Resources.NotFoundException {
        C0GOK c0gok = (C0GOK) aLambdaS534S0200000_9.l0;
        if (c0gok instanceof C417570GIu) {
            ((LoraMultiPortraitManagerUIComponent) aLambdaS534S0200000_9.l1).x0(((C417570GIu) c0gok).LIZIZ, ((C417570GIu) c0gok).LIZJ, ((C417570GIu) c0gok).LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        InspireScene.LLJJIJIL(((InspireScene) aLambdaS534S0200000_9.l1).A, (BaseImageUrlModel) aLambdaS534S0200000_9.l0, null, true);
        InspireScene.LLJJIJIL(((InspireScene) aLambdaS534S0200000_9.l1).B, (BaseImageUrlModel) aLambdaS534S0200000_9.l0, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        InspireScene.LLJJIJIL(((InspireScene) aLambdaS534S0200000_9.l1).A, (BaseImageUrlModel) aLambdaS534S0200000_9.l0, null, false);
        InspireScene.LLJJIJIL(((InspireScene) aLambdaS534S0200000_9.l1).B, (BaseImageUrlModel) aLambdaS534S0200000_9.l0, null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function2) aLambdaS534S0200000_9.l1).invoke("log_pb", C404380Fmb.LIZIZ((LogPbBean) aLambdaS534S0200000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Function2 function2 = (Function2) aLambdaS534S0200000_9.l1;
        if (function2 == null) {
            return null;
        }
        return (Map) function2.invoke((C1021060cZJ) aLambdaS534S0200000_9.l0, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((InterfaceC679930Qey) aLambdaS534S0200000_9.l1).T1(30);
        ((C0GOW) aLambdaS534S0200000_9.l0).onStart();
        return Unit.INSTANCE;
    }

    public static final Object invoke$20(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        return ((Map) aLambdaS534S0200000_9.l1).put("logPb", C404380Fmb.LIZIZ((LogPbBean) aLambdaS534S0200000_9.l0));
    }

    public static final Object invoke$21(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        return ((Map) aLambdaS534S0200000_9.l1).put("logPb", C404380Fmb.LIZIZ((LogPbBean) aLambdaS534S0200000_9.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Function0 function0 = (Function0) aLambdaS534S0200000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((LiveData) ((ExcludeListViewModel) aLambdaS534S0200000_9.l1).d.getValue()).setValue(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Function0 function0 = (Function0) aLambdaS534S0200000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((LiveData) ((ExcludeListViewModel) aLambdaS534S0200000_9.l1).b.getValue()).setValue(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Object obj = (Context) aLambdaS534S0200000_9.l0;
        if (obj instanceof LifecycleOwner) {
            ((C0GU1) aLambdaS534S0200000_9.l1).LJI((LifecycleOwner) obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((SingleEmitter) aLambdaS534S0200000_9.l0).onSuccess(C0GYN.LIZ(-10001, ((C426490GhA) aLambdaS534S0200000_9.l1).LIZJ.get()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Object obj = (Context) aLambdaS534S0200000_9.l0;
        if (obj instanceof LifecycleOwner) {
            ((C0GU1) aLambdaS534S0200000_9.l1).LJI((LifecycleOwner) obj);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((SingleEmitter) aLambdaS534S0200000_9.l0).onSuccess(C0GYN.LIZ(-10001, ((C426490GhA) aLambdaS534S0200000_9.l1).LIZJ.get()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((SingleEmitter) aLambdaS534S0200000_9.l0).onSuccess(C0GYN.LIZ(-10001, ((C426490GhA) aLambdaS534S0200000_9.l1).LIZJ.get()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((SingleEmitter) aLambdaS534S0200000_9.l0).onSuccess(C0GYN.LIZ(-10001, ((C426490GhA) aLambdaS534S0200000_9.l1).LIZJ.get()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((SingleEmitter) aLambdaS534S0200000_9.l0).onSuccess(C0GYN.LIZ(-403, ((C426490GhA) aLambdaS534S0200000_9.l1).LIZJ.get()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((SingleEmitter) aLambdaS534S0200000_9.l0).onSuccess(C0GYN.LIZ(-403, ((C426490GhA) aLambdaS534S0200000_9.l1).LIZJ.get()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        return ((InterfaceC426510GhC) ((C426470Gh8) aLambdaS534S0200000_9.l0).LIZ).LIZ(((C429110GlO) aLambdaS534S0200000_9.l1).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        return ((InterfaceC426510GhC) ((C426470Gh8) aLambdaS534S0200000_9.l0).LIZ).LIZ(((C429110GlO) aLambdaS534S0200000_9.l1).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((C0GF6) aLambdaS534S0200000_9.l1).LIZLLL(-1, null, (Exception) ((Throwable) aLambdaS534S0200000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String strLIZIZ = AigcTemplateCommonExtensionKt.LIZIZ(((C425060Ger) aLambdaS534S0200000_9.l0).LIZIZ, null);
        if (strLIZIZ.length() > 0) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ((AigcTemplateAsyncComponent) aLambdaS534S0200000_9.l1), strLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function0) aLambdaS534S0200000_9.l0).invoke();
        ((TaskCompletionSource) aLambdaS534S0200000_9.l1).trySetResult(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((Function0) aLambdaS534S0200000_9.l0).invoke();
        ((TaskCompletionSource) aLambdaS534S0200000_9.l1).trySetResult(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((C0GLU) ((InfiniAICreationComponent) aLambdaS534S0200000_9.l1).P1.getValue()).LIZ(((C714730Ru0) aLambdaS534S0200000_9.l0).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Exception exc;
        C0GF6 c0gf6 = (C0GF6) aLambdaS534S0200000_9.l1;
        Throwable th = (Throwable) aLambdaS534S0200000_9.l0;
        if (th instanceof Exception) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        c0gf6.LIZLLL(-1, null, exc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        InfiniAICreationNewComponent infiniAICreationNewComponent = (InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1;
        infiniAICreationNewComponent.c.LJI(infiniAICreationNewComponent.D);
        Function1 function1 = (Function1) aLambdaS534S0200000_9.l0;
        Effect effect = ((InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1).D;
        Intrinsics.checkNotNull(effect);
        function1.invoke(effect);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((C0U8H) aLambdaS534S0200000_9.l0).LLLLLLLZIL("auto_open", !((InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1).getCreationData().fromDraft(), false, true, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((C0GLU) ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).l.getValue()).LIZ(((C714730Ru0) aLambdaS534S0200000_9.l0).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Function0 function0 = (Function0) aLambdaS534S0200000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS534S0200000_9.l1).x0();
        C0GO5.LIZIZ(C2274291DtI.LJ((UnifyAIGCEditTaskLogicComponent) aLambdaS534S0200000_9.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Function0 function0 = (Function0) aLambdaS534S0200000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS534S0200000_9.l1).x0();
        C0GO5.LIZIZ(C2274291DtI.LJ((UnifyAIGCEditTaskLogicComponent) aLambdaS534S0200000_9.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        InterfaceC417840GJv interfaceC417840GJvLJIJJ = ((AIGCEffectLoadingBusinessImpl) aLambdaS534S0200000_9.l1).LJIJJ();
        if (interfaceC417840GJvLJIJJ != null) {
            interfaceC417840GJvLJIJJ.vh((C416640GFf) aLambdaS534S0200000_9.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C2317371Fga.LJJIII.LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS534S0200000_9.l0;
        Intrinsics.checkNotNull(awemeDraft);
        draftServiceOld.LJ(DraftSaveFrom.MUSIC.getUniqueCode(), null, awemeDraft);
        C2317371Fga.LJJIII.LJJIIZ();
        String creationId = ((VideoPublishEditModel) aLambdaS534S0200000_9.l1).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        AwemeDraft awemeDraftQueryDraft = draftServiceOld.queryDraft(creationId);
        if (awemeDraftQueryDraft != null) {
            C620802Nn.LIZ(new ALambdaS840S0100000_9(awemeDraftQueryDraft, 503));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String str;
        IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
        NewFaceStickerBean effect = ((MaterialDetail) aLambdaS534S0200000_9.l0).getEffect();
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        InspireCategory inspireCategory = ((InspireRVAdapter) aLambdaS534S0200000_9.l1).b;
        String logid = ((MaterialDetail) aLambdaS534S0200000_9.l0).getLogid();
        InspireRVAdapter inspireRVAdapter = (InspireRVAdapter) aLambdaS534S0200000_9.l1;
        iRecordInspireDetailServiceLJJJJLI.LJJJJI(str, inspireCategory, logid, inspireRVAdapter.a, inspireRVAdapter.LLLLLZ("inspiration_page"), "shoot_icon", ((InspireRVAdapter) aLambdaS534S0200000_9.l1).LLLLLZIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C1369710lde c1369710lde = (C1369710lde) aLambdaS534S0200000_9.l0;
        Context contextRequireSceneContext = ((InspireScene) aLambdaS534S0200000_9.l1).requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        c1369710lde.setSelectColor(C423870Gcw.LIZJ(R.attr.__res_0x7f040749, contextRequireSceneContext));
        C1369710lde c1369710lde2 = (C1369710lde) aLambdaS534S0200000_9.l0;
        Context contextRequireSceneContext2 = ((InspireScene) aLambdaS534S0200000_9.l1).requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext2, "requireSceneContext(...)");
        c1369710lde2.setUnSelectColor(C423870Gcw.LIZJ(R.attr.__res_0x7f040748, contextRequireSceneContext2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C0TQ4.LIZ.LIZIZ((Context) aLambdaS534S0200000_9.l0, (AwemeDraft) aLambdaS534S0200000_9.l1, new DraftLoadFrom(14, true), null, null);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getAigcStickerMobService().LJI("click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            iAICreationQueueServiceAiCreationQueueService.showInnerPushFromPopView((Context) aLambdaS534S0200000_9.l0, 7, CollectionsKt__CollectionsJVMKt.listOf((AICreationTaskInfo) aLambdaS534S0200000_9.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Long lValueOf;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS534S0200000_9.l1;
        String userId = ((TextExtraStruct) aLambdaS534S0200000_9.l0).getUserId();
        if (userId != null) {
            lValueOf = Long.valueOf(Long.parseLong(userId));
        } else {
            lValueOf = null;
        }
        longRef.element = C0G0D.LJII(lValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        List<String> urlListImpl;
        UrlStruct coverImpl;
        AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = (AICreationLoraCustomPanelScene) ((AICreationLoraCustomPanelComponent) aLambdaS534S0200000_9.l1).d.getValue();
        AiPortraitModelStruct aiPortraitModelStruct = ((C0GOI) ((C0GOK) aLambdaS534S0200000_9.l0)).LIZIZ;
        LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView = null;
        if (aiPortraitModelStruct != null && (coverImpl = aiPortraitModelStruct.getCoverImpl()) != null) {
            urlListImpl = coverImpl.getUrlListImpl();
        } else {
            urlListImpl = null;
        }
        LoraMultiPortraitSwitchAvatarView loraMultiPortraitSwitchAvatarView2 = aICreationLoraCustomPanelScene.f12249t;
        if (loraMultiPortraitSwitchAvatarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loraPortraitSwitchView");
        } else {
            loraMultiPortraitSwitchAvatarView = loraMultiPortraitSwitchAvatarView2;
        }
        loraMultiPortraitSwitchAvatarView.LIZ(urlListImpl);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        AwemeDraft awemeDraft = (AwemeDraft) ((Ref.ObjectRef) aLambdaS534S0200000_9.l0).element;
        if (awemeDraft != null) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.getDataWatcher().notifyDraftUpdate(awemeDraft);
        }
        ((Function1) aLambdaS534S0200000_9.l1).invoke(((Ref.ObjectRef) aLambdaS534S0200000_9.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        LocalAigcProcessResponse localAigcProcessResponse;
        C0GF6 c0gf6 = (C0GF6) aLambdaS534S0200000_9.l1;
        Object result = ((UploadTaskException) ((Throwable) aLambdaS534S0200000_9.l0)).getResult();
        if (result instanceof LocalAigcProcessResponse) {
            localAigcProcessResponse = (LocalAigcProcessResponse) result;
        } else {
            localAigcProcessResponse = null;
        }
        c0gf6.LIZLLL(-1, localAigcProcessResponse, (Exception) ((Throwable) aLambdaS534S0200000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((AwemeDraft) aLambdaS534S0200000_9.l0).LLLLLLZ(1);
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.LJ(DraftSaveFrom.IMAGE_PUBLISH.getUniqueCode(), DraftVisibility.VISIBLE, (AwemeDraft) aLambdaS534S0200000_9.l0);
        C1301720jrz.LIZIZ(new ALambdaS840S0100000_9((ImagesPublishFragment.ShortVideoPublishEntrance) aLambdaS534S0200000_9.l1, 235));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((CreationData) aLambdaS534S0200000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICO(creationId, C0TQG.LJIIJJI((CreationData) aLambdaS534S0200000_9.l0), C0TQG.LIZLLL((InfiniPackData) aLambdaS534S0200000_9.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String shootWay;
        String strLIZJ;
        BizData bizData = ((Creation) aLambdaS534S0200000_9.l0).getBizData();
        if (bizData != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        if (Intrinsics.areEqual(shootWay, "im_mango")) {
            strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f112208);
        } else {
            strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f112207);
        }
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS534S0200000_9.l1, strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C1357810lKS c1357810lKS = new C1357810lKS((InterfaceC1357800lKR) ((Function0) aLambdaS534S0200000_9.l0).invoke(), ((C0G6K) aLambdaS534S0200000_9.l1).LIZ.LJJIIJ);
        C0RRS c0rrs = ((C0G6K) aLambdaS534S0200000_9.l1).LJFF;
        if (c0rrs != null) {
            c1357810lKS.addDownloadObserver(c0rrs);
        }
        return c1357810lKS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((C0G6K) aLambdaS534S0200000_9.l1).getClass();
        C0G7G c0g7g = new C0G7G() { // from class: X.0G6N
            @Override // X.C0G7G
            public final void LIZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }
        };
        C0G6K c0g6k = (C0G6K) aLambdaS534S0200000_9.l1;
        boolean z = c0g6k.LJ;
        C0G77 c0g77 = c0g6k.LIZ;
        return new C1357860lKX((C0RWK) aLambdaS534S0200000_9.l0, new ALambdaS840S0100000_9(c0g6k, 255), c0g7g, new ALambdaS840S0100000_9((C0G6K) aLambdaS534S0200000_9.l1, 256), z, c0g77.LJIL, c0g77.LJJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        LocalAigcProcessResponse localAigcProcessResponse;
        C0GF6 c0gf6 = (C0GF6) aLambdaS534S0200000_9.l1;
        Object result = ((UploadTaskException) ((Throwable) aLambdaS534S0200000_9.l0)).getResult();
        if (result instanceof LocalAigcProcessResponse) {
            localAigcProcessResponse = (LocalAigcProcessResponse) result;
        } else {
            localAigcProcessResponse = null;
        }
        c0gf6.LIZLLL(-1, localAigcProcessResponse, (Exception) ((Throwable) aLambdaS534S0200000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        NewMvItem newMvItem = (NewMvItem) aLambdaS534S0200000_9.l0;
        Intrinsics.checkNotNull(newMvItem);
        String str = ((SingleMvDetailFragment) aLambdaS534S0200000_9.l1).d;
        if (str == null) {
            str = "";
        }
        MobHelper.LIZLLL(true, newMvItem, "music_detail", str);
        ((SingleMvDetailFragment) aLambdaS534S0200000_9.l1).wV("favourite");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        NewMvItem newMvItem = (NewMvItem) aLambdaS534S0200000_9.l0;
        Intrinsics.checkNotNull(newMvItem);
        String str = ((SingleMvDetailFragment) aLambdaS534S0200000_9.l1).d;
        if (str == null) {
            str = "";
        }
        MobHelper.LIZLLL(false, newMvItem, "music_detail", str);
        ((SingleMvDetailFragment) aLambdaS534S0200000_9.l1).wV("favourite");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        LocalAigcProcessResponse localAigcProcessResponse;
        C0GF6 c0gf6 = (C0GF6) aLambdaS534S0200000_9.l1;
        Object result = ((UploadTaskException) ((Throwable) aLambdaS534S0200000_9.l0)).getResult();
        if (result instanceof LocalAigcProcessResponse) {
            localAigcProcessResponse = (LocalAigcProcessResponse) result;
        } else {
            localAigcProcessResponse = null;
        }
        c0gf6.LIZLLL(-1, localAigcProcessResponse, (Exception) ((Throwable) aLambdaS534S0200000_9.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        AigcTemplateAsyncComponent aigcTemplateAsyncComponent = (AigcTemplateAsyncComponent) aLambdaS534S0200000_9.l1;
        AigcClickType aigcClickType = (AigcClickType) aLambdaS534S0200000_9.l0;
        KProperty<Object>[] kPropertyArr = AigcTemplateAsyncComponent.v;
        if (aigcTemplateAsyncComponent.getCreationData().fromDraft() && aigcClickType == AigcClickType.NEXT) {
            ((AigcAsyncTemplateDraftLogic) aigcTemplateAsyncComponent.f13174m.getValue()).LJI();
        }
        CreationData creationData = ((AigcTemplateAsyncComponent) aLambdaS534S0200000_9.l1).getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        PixelPlasticModel pixelPlasticModel = creationData.getPixelPlasticModel();
        if (pixelPlasticModel != null) {
            pixelPlasticModel.setPixelPlasticAigcInfo(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C420690GUu c420690GUu = (C420690GUu) ((InfiniAILoraPostProcessComponent.NewEffectStrategy) aLambdaS534S0200000_9.l1).LIZIZ.getValue();
        String str = ((C714730Ru0) aLambdaS534S0200000_9.l0).LIZLLL;
        c420690GUu.getClass();
        if (str != null && str.length() != 0) {
            c420690GUu.b.LIZIZ(null, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C420690GUu c420690GUu = (C420690GUu) ((InfiniAILoraPostProcessComponent.NewEffectStrategy) aLambdaS534S0200000_9.l1).LIZIZ.getValue();
        String str = ((C714730Ru0) aLambdaS534S0200000_9.l0).LIZLLL;
        c420690GUu.getClass();
        if (str != null && str.length() != 0) {
            c420690GUu.b.LIZIZ(null, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String str = ((C714730Ru0) aLambdaS534S0200000_9.l0).LIZLLL;
        if (str != null) {
            C420690GUu c420690GUu = (C420690GUu) ((UnifyAIGCEditEffectComponent) aLambdaS534S0200000_9.l1).q.getValue();
            c420690GUu.getClass();
            if (str.length() != 0) {
                c420690GUu.b.LIZIZ(null, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String str = ((C714730Ru0) aLambdaS534S0200000_9.l0).LIZLLL;
        if (str != null) {
            C420690GUu c420690GUu = (C420690GUu) ((UnifyAIGCEditEffectComponent) aLambdaS534S0200000_9.l1).q.getValue();
            c420690GUu.getClass();
            if (str.length() != 0) {
                c420690GUu.b.LIZIZ(null, str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS534S0200000_9.l1).E0("[queryTaskStatus] queryFail");
        Continuation continuation = (Continuation) aLambdaS534S0200000_9.l0;
        C416630GFe c416630GFe = new C416630GFe(false, false, null, null, null, null, 100);
        Result.m1866constructorimpl(c416630GFe);
        continuation.resumeWith(c416630GFe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: failed to download effect, e = ");
        sb.append((ExceptionResult) aLambdaS534S0200000_9.l0);
        C1G59.LJII(c418110GKw, "AICreationLoraRefImgChosenResultImpl", StringBuilderCache.release(sb));
        Activity activity = ((C0GOY) aLambdaS534S0200000_9.l1).a;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((C0GOY) aLambdaS534S0200000_9.l1).a.getString(R.string.__res_0x7f110425);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        AICreationQueueInfo aiCreationQueueInfo;
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11047b, C2274291DtI.LJ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1));
        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).getCreationData());
        if (aICreationEditModelLJJIFFI != null && (aiCreationQueueInfo = aICreationEditModelLJJIFFI.getAiCreationQueueInfo()) != null) {
            aiCreationQueueInfo.setStatus(5);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniAILivePhotoComponent$cancelAITask$1$1$1$1((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1, null), 3, null);
        Function0 function0 = (Function0) aLambdaS534S0200000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).t0(true);
        C635802Th.LIZ(((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).h, AIGCLivePhotoLoadingState.RESULT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).t0(true);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniAILivePhotoComponent$dealErrorResult$2$1((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1, null), 3, null);
        ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).f.setValue((C416920GGh) aLambdaS534S0200000_9.l0);
        ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).P0();
        ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).T0();
        ((InfiniAILivePhotoComponent) aLambdaS534S0200000_9.l1).Q0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((AIGCLivePhotoEditorNode) aLambdaS534S0200000_9.l1).LJFF().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQQ c0tqqLJIIJJI = C0TQG.LJIIJJI(((AIGCLivePhotoEditorNode) aLambdaS534S0200000_9.l1).LJFF());
        ArrayList arrayList = new ArrayList();
        for (AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo : (List) aLambdaS534S0200000_9.l0) {
            arrayList.add(new C761100Tmb(aIGenerationLivePhotoInfo.getVideoPath(), "aigc_update", null));
            arrayList.add(new C761100Tmb(aIGenerationLivePhotoInfo.getImagePath(), "aigc_update", null));
        }
        return new C1ICO(creationId, c0tqqLJIIJJI, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String string;
        Activity activity = ((C0GQ9) aLambdaS534S0200000_9.l1).c;
        C677850Qbc c677850Qbc = new C677850Qbc();
        AICreationCheckResult aICreationCheckResult = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull((List) aLambdaS534S0200000_9.l0);
        if (aICreationCheckResult == null || (string = aICreationCheckResult.getMessage()) == null) {
            string = ((C0GQ9) aLambdaS534S0200000_9.l1).c.getString(R.string.__res_0x7f1103ce);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        c677850Qbc.LIZ.LIZ = string;
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        boolean z;
        List<PackComposer> packs = ((InfiniComposer) aLambdaS534S0200000_9.l1).getPacks();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packs.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((PackComposer) it.next()).getClips());
        }
        CreationData creationData = (CreationData) aLambdaS534S0200000_9.l0;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ClipComposer clipComposer = (ClipComposer) it2.next();
            IVideoQualityReportService iVideoQualityReportServiceProvideVideoQualityReportService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideVideoQualityReportService();
            String fileUrl = clipComposer.getFileUrl();
            RenderChangeFrom renderChangeFrom = new RenderChangeFrom(RenderBuz.AIGC, RenderOp.REPLACE_TRACK);
            String fileUrl2 = clipComposer.getFileUrl();
            int originWidth = clipComposer.getOriginWidth();
            int originHeight = clipComposer.getOriginHeight();
            if (clipComposer.getType() == InfiniResourceMode.IMAGE) {
                z = true;
            } else {
                z = false;
            }
            iVideoQualityReportServiceProvideVideoQualityReportService.updateSourceImportParamsForAIGC(creationData, fileUrl, renderChangeFrom, fileUrl2, originWidth, originHeight, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS534S0200000_9 r5) {
        /*
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher r0 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher) r0
            kotlin.Lazy<X.0G7E> r0 = r0.LIZ
            java.lang.Object r4 = r0.getValue()
            X.0G7E r4 = (X.C0G7E) r4
            com.ss.android.ugc.aweme.sticker.repository.internals.favorite.DefaultFavoriteStickerEditor r0 = r4.LJIJJLI()
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse>> r1 = r0.e
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher r0 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher) r0
            Y.AObjectS149S0100000_9 r0 = r0.LIZLLL
            r1.observeForever(r0)
            java.lang.Object r0 = r5.l0
            X.0G4p r0 = (X.C413880G4p) r0
            boolean r0 = r0.LJFF
            if (r0 != 0) goto L37
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
        L33:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L5f
        L37:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher r0 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher) r0
            io.reactivex.disposables.Disposable r0 = r0.LIZIZ
            if (r0 == 0) goto L42
            r0.dispose()
        L42:
            java.lang.Object r3 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher r3 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher) r3
            java.lang.Object r0 = r5.l0
            X.0G4p r0 = (X.C413880G4p) r0
            boolean r2 = r0.LJFF
            X.0G50 r1 = new X.0G50
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LJIIIIZZ
            r1.<init>(r0)
            io.reactivex.Single r1 = r4.LJ(r2, r1)
            X.0a5t r0 = io.reactivex.internal.functions.Functions.LIZLLL
            io.reactivex.disposables.Disposable r0 = r1.subscribe(r0, r0)
            r3.LIZIZ = r0
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L62:
            r1 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS534S0200000_9.invoke$37(kotlin.jvm.internal.ALambdaS534S0200000_9):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS534S0200000_9 r5) {
        /*
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher r0 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher) r0
            kotlin.Lazy<X.0G6p> r0 = r0.LIZ
            java.lang.Object r4 = r0.getValue()
            X.0G6p r4 = (X.InterfaceC414400G6p) r4
            androidx.lifecycle.MutableLiveData r1 = r4.LJIIJJI()
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher r0 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher) r0
            Y.AObjectS149S0100000_9 r0 = r0.LJ
            r1.observeForever(r0)
            java.lang.Object r0 = r5.l0
            X.0G4p r0 = (X.C413880G4p) r0
            boolean r0 = r0.LJFF
            r3 = 0
            if (r0 != 0) goto L36
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
        L32:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L55
        L36:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher r0 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher) r0
            io.reactivex.disposables.Disposable r0 = r0.LIZJ
            if (r0 == 0) goto L41
            r0.dispose()
        L41:
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher r2 = (com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.recently.fetcher.SlidePanelRecentlyUsedFetcher) r2
            java.util.List<java.lang.String> r0 = r2.LIZIZ
            io.reactivex.Single r1 = r4.LJIILL(r0)
            if (r1 == 0) goto L53
            X.0a5t r0 = io.reactivex.internal.functions.Functions.LIZLLL
            io.reactivex.disposables.Disposable r3 = r1.subscribe(r0, r0)
        L53:
            r2.LIZJ = r3
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L58:
            r1 = r3
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS534S0200000_9.invoke$38(kotlin.jvm.internal.ALambdaS534S0200000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId;
        List<C0TQU> listEmptyList;
        EditContextModel editContextModel;
        CreationData creationData = ((C426340Ggv) aLambdaS534S0200000_9.l1).LIZIZ;
        C0TQQ c0tqqLJIIJJI = null;
        if (creationData == null || (editContextModel = creationData.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "error";
        }
        CreationData creationData2 = ((C426340Ggv) aLambdaS534S0200000_9.l1).LIZIZ;
        if (creationData2 != null) {
            c0tqqLJIIJJI = C0TQG.LJIIJJI(creationData2);
        }
        CreationData creationData3 = ((C426340Ggv) aLambdaS534S0200000_9.l1).LIZIZ;
        if (creationData3 != null) {
            listEmptyList = C0TQG.LJFF(creationData3, false, false);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C1ICM(creationId, c0tqqLJIIJJI, listEmptyList, Boolean.valueOf(((DraftLoadFrom) aLambdaS534S0200000_9.l0).isManual()), Integer.valueOf(((DraftLoadFrom) aLambdaS534S0200000_9.l0).getEditDraftFrom()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId;
        EditContextModel editContextModel = ((CreationData) aLambdaS534S0200000_9.l1).getEditContextModel();
        if (editContextModel == null || (creationId = editContextModel.getCreationId()) == null) {
            creationId = "error";
        }
        return new C1ICM(creationId, C0TQG.LJIIJJI((CreationData) aLambdaS534S0200000_9.l1), C0TQG.LJFF((CreationData) aLambdaS534S0200000_9.l1, false, false), Boolean.valueOf(((DraftLoadFrom) aLambdaS534S0200000_9.l0).isManual()), Integer.valueOf(((DraftLoadFrom) aLambdaS534S0200000_9.l0).getEditDraftFrom()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((CreationData) aLambdaS534S0200000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICN(creationId, C0TQG.LJIIJJI((CreationData) aLambdaS534S0200000_9.l0), C0TQG.LJFF((CreationData) aLambdaS534S0200000_9.l0, false, false), Boolean.valueOf(((C426320Ggt) aLambdaS534S0200000_9.l1).LIZ.isManual()), Integer.valueOf(((C426320Ggt) aLambdaS534S0200000_9.l1).LIZ.getUniqueCode()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((CreationData) aLambdaS534S0200000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        return new C1ICN(creationId, C0TQG.LJIIJJI((CreationData) aLambdaS534S0200000_9.l0), C0TQG.LJFF((CreationData) aLambdaS534S0200000_9.l0, false, false), Boolean.valueOf(((C426320Ggt) aLambdaS534S0200000_9.l1).LIZ.isManual()), Integer.valueOf(((C426320Ggt) aLambdaS534S0200000_9.l1).LIZ.getUniqueCode()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C761100Tmb c761100Tmb;
        String creationId = ((ADVEditorLegacyLogicComponent) aLambdaS534S0200000_9.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQQ c0tqqLJIIJJI = C0TQG.LJIIJJI(((ADVEditorLegacyLogicComponent) aLambdaS534S0200000_9.l1).getCreationData());
        List<InfiniClipOriginalData> list = (List) aLambdaS534S0200000_9.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (InfiniClipOriginalData infiniClipOriginalData : list) {
            if (infiniClipOriginalData.getDraftDirFilePath().length() != 0 && !TextUtils.equals(infiniClipOriginalData.getDraftDirFilePath(), infiniClipOriginalData.getOriginResourcePath())) {
                c761100Tmb = new C761100Tmb(infiniClipOriginalData.getDraftDirFilePath(), "adv_retake", infiniClipOriginalData.getOriginResourcePath());
            } else {
                c761100Tmb = new C761100Tmb(infiniClipOriginalData.getOriginResourcePath(), "adv_retake", null);
            }
            arrayList.add(c761100Tmb);
        }
        return new C1ICO(creationId, c0tqqLJIIJJI, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C418330GLs c418330GLsLIZLLL = ((AigcTemplateAsyncComponent) aLambdaS534S0200000_9.l1).A0().LLLLJI().LIZLLL();
        if (c418330GLsLIZLLL == null) {
            c418330GLsLIZLLL = (C418330GLs) aLambdaS534S0200000_9.l0;
        }
        C694510R5y<C418330GLs> c694510R5yLLLLJI = ((AigcTemplateAsyncComponent) aLambdaS534S0200000_9.l1).A0().LLLLJI();
        C418330GLs c418330GLs = (C418330GLs) aLambdaS534S0200000_9.l0;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
        if (unifyAIGCLoadingSceneDisplay == null) {
            unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
        }
        AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
        if (aIGCLoadingEnum == null) {
            aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
        }
        String str = c418330GLs.LIZJ;
        if (str == null) {
            str = c418330GLsLIZLLL.LIZJ;
        }
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = c418330GLs.LJFF;
        if (unifyAIGCEditLoadingRetryState == null) {
            unifyAIGCEditLoadingRetryState = c418330GLsLIZLLL.LJFF;
        }
        AigcClickType aigcClickType = c418330GLs.LJI;
        if (aigcClickType == null) {
            aigcClickType = c418330GLsLIZLLL.LJI;
        }
        AICreationTaskInfo aICreationTaskInfo = c418330GLs.LJII;
        if (aICreationTaskInfo == null) {
            aICreationTaskInfo = c418330GLsLIZLLL.LJII;
        }
        Function0<Unit> function0 = c418330GLs.LJIIIIZZ;
        if (function0 == null) {
            function0 = c418330GLsLIZLLL.LJIIIIZZ;
        }
        c694510R5yLLLLJI.LJI(C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, null, 1560));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        InfiniAICreationNewComponent infiniAICreationNewComponent = (InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1;
        AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_ERROR;
        String statusMsgImpl = ((AiProfileTaskResponse) aLambdaS534S0200000_9.l0).getStatusMsgImpl();
        if (statusMsgImpl == null) {
            statusMsgImpl = C2274291DtI.LJ((InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1).getString(R.string.__res_0x7f11b4ee);
            Intrinsics.checkNotNullExpressionValue(statusMsgImpl, "getString(...)");
        }
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.RETRY;
        Lazy lazy = RetryManager.LIZ;
        infiniAICreationNewComponent.o1(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, aIGCLoadingEnum, statusMsgImpl, (String) null, (String) null, unifyAIGCEditLoadingRetryState, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, AIProcessResultForRetryHandler.LIZIZ((AiProfileTaskResponse) aLambdaS534S0200000_9.l0), 1497));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1).getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQQ c0tqqLJIIJJI = C0TQG.LJIIJJI(((InfiniAICreationNewComponent) aLambdaS534S0200000_9.l1).getCreationData());
        List list = (List) aLambdaS534S0200000_9.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C761100Tmb((String) it.next(), "aigc_update", null));
        }
        return new C1ICO(creationId, c0tqqLJIIJJI, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        return new SplitRequestResultTask(AFLambdaS422S0000000_9.get$arr$(7), new C420090GSm(new ALambdaS840S0100000_9((C1376990lpO) aLambdaS534S0200000_9.l0, 41), new ALambdaS840S0100000_9((C1376990lpO) aLambdaS534S0200000_9.l0, 42)), new C420070GSk(new ALambdaS893S0100000_9((C1376990lpO) aLambdaS534S0200000_9.l0, 85), new ALambdaS893S0100000_9((C1376990lpO) aLambdaS534S0200000_9.l0, 86), new ALambdaS893S0100000_9((C1376990lpO) aLambdaS534S0200000_9.l0, 87), new ALambdaS893S0100000_9((C1376990lpO) aLambdaS534S0200000_9.l0, 88), new ALambdaS631S0200000_9((SplitResultDagNet) aLambdaS534S0200000_9.l1, (C1376990lpO) aLambdaS534S0200000_9.l0, 0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent = (InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(infiniAILoraPostProcessComponent, 374));
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = infiniAILoraPostProcessComponent.x0();
        Function2 function2 = null;
        if (infiniWindowsPreviewApiX0 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX0.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = iNLEEffectEditorRuntimeLJI.LIZ();
        } else {
            nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = null;
        }
        final UnifyAIGCEffectMsgHelper unifyAIGCEffectMsgHelper = new UnifyAIGCEffectMsgHelper(nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ, (INLEMediaRuntime) lazy.getValue(), new ALambdaS840S0100000_9(infiniAILoraPostProcessComponent, 373));
        InfiniAILoraPostProcessComponent.NewEffectStrategy newEffectStrategy = (InfiniAILoraPostProcessComponent.NewEffectStrategy) aLambdaS534S0200000_9.l0;
        newEffectStrategy.getClass();
        final InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent2 = InfiniAILoraPostProcessComponent.this;
        ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9(unifyAIGCEffectMsgHelper, (UnifyAIGCEffectMsgHelper) new Function4<Boolean, Boolean, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent$NewEffectStrategy$getOnAIGCStartCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) throws JSONException {
                bool.booleanValue();
                bool2.booleanValue();
                bool3.booleanValue();
                bool4.booleanValue();
                UnifyAIGCEffectMsgHelper unifyAIGCEffectMsgHelper2 = unifyAIGCEffectMsgHelper;
                JSONObject jSONObject = new JSONObject();
                InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent3 = infiniAILoraPostProcessComponent2;
                jSONObject.put("status", "AIGCServerResult");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", "json");
                jSONObject2.put("data", new JSONObject().put("ai_lora_client_effect", infiniAILoraPostProcessComponent3.p));
                jSONArray.put(jSONObject2);
                jSONObject.put("resource", jSONArray);
                unifyAIGCEffectMsgHelper2.LIZJ(jSONObject);
                return Unit.INSTANCE;
            }
        }, (Function4<? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, Unit>) 224);
        InfiniAILoraPostProcessComponent.NewEffectStrategy newEffectStrategy2 = (InfiniAILoraPostProcessComponent.NewEffectStrategy) aLambdaS534S0200000_9.l0;
        newEffectStrategy2.getClass();
        return new C420690GUu(new UnifyAIGCEffectProcessorImpl(aLambdaS482S0200000_9, function2, new ALambdaS482S0200000_9(unifyAIGCEffectMsgHelper, (UnifyAIGCEffectMsgHelper) new ALambdaS946S0100000_9(InfiniAILoraPostProcessComponent.this, 68), (Function2<? super List<AigcMedia>, ? super String, Unit>) 223), 250));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((MultiModeAIGCEditUpdateHelper) aLambdaS534S0200000_9.l1).LIZIZ().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQQ c0tqqLJIIJJI = C0TQG.LJIIJJI(((MultiModeAIGCEditUpdateHelper) aLambdaS534S0200000_9.l1).LIZIZ());
        List list = (List) aLambdaS534S0200000_9.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C761100Tmb(((AigcMedia) it.next()).getPath(), "aigc_update", null));
        }
        return new C1ICO(creationId, c0tqqLJIIJJI, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String creationId = ((MultiModeAIGCEditUpdateHelper) aLambdaS534S0200000_9.l1).LIZIZ().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "error";
        }
        C0TQQ c0tqqLJIIJJI = C0TQG.LJIIJJI(((MultiModeAIGCEditUpdateHelper) aLambdaS534S0200000_9.l1).LIZIZ());
        ArrayList arrayList = new ArrayList();
        for (AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo : (List) aLambdaS534S0200000_9.l0) {
            arrayList.add(new C761100Tmb(aIGenerationLivePhotoInfo.getVideoPath(), "aigc_update", null));
            arrayList.add(new C761100Tmb(aIGenerationLivePhotoInfo.getImagePath(), "aigc_update", null));
        }
        return new C1ICO(creationId, c0tqqLJIIJJI, arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).O0((UnifyAIGCLoadingSceneType) aLambdaS534S0200000_9.l0, true);
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).s0(false);
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).show();
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).X0(UnifyAIGCEditLoadingRetryState.CANCEL, null);
        ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).V0(UnifyAIGCEditLoadingState.CANCEL);
        String cancelType = ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).B0().eD0();
        String enterFrom = ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).getCreationData().getEditReportModel().getEnterFrom();
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        CreativeMonitorExperiment.LJII("cancel_ai_create_show", new ALambdaS21S2000000_9(cancelType, enterFrom, 14));
        InfiniEditEffectData infiniEditEffectDataA0 = ((UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1).A0();
        if (infiniEditEffectDataA0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataA0, AFLambdaS362S0000000_9.get$arr$(512));
        }
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS534S0200000_9.l1;
        unifyAIGCEditLoadingUIComponent.A = false;
        unifyAIGCEditLoadingUIComponent.x0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLocalCheck: failed to download effect, e = ");
        sb.append((ExceptionResult) aLambdaS534S0200000_9.l0);
        C1G59.LJII(c418110GKw, "AICreationLoraChosenResultImpl", StringBuilderCache.release(sb));
        Activity activity = ((AICreationLoraChosenResultImpl) aLambdaS534S0200000_9.l1).a;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((AICreationLoraChosenResultImpl) aLambdaS534S0200000_9.l1).a.getString(R.string.__res_0x7f110425);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        Integer numValueOf;
        Integer numValueOf2;
        String string;
        boolean z;
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly;
        String str;
        InterfaceC679930Qey interfaceC679930Qey = ((AICreationLoraUploadResultActivity) aLambdaS534S0200000_9.l1).u;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create or reset model failed, status_code: ");
        AiProfileTaskResponse aiProfileTaskResponse = (AiProfileTaskResponse) aLambdaS534S0200000_9.l0;
        Integer numValueOf3 = null;
        if (aiProfileTaskResponse != null) {
            numValueOf = Integer.valueOf(aiProfileTaskResponse.getStatusCodeImpl());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1G59.LJII(c1776250wDM, "ai_creation_async", StringBuilderCache.release(sb));
        AICreationLoraUploadResultActivity context = (AICreationLoraUploadResultActivity) aLambdaS534S0200000_9.l1;
        AiProfileTaskResponse aiProfileTaskResponse2 = (AiProfileTaskResponse) aLambdaS534S0200000_9.l0;
        if (aiProfileTaskResponse2 != null) {
            numValueOf2 = Integer.valueOf(aiProfileTaskResponse2.getStatusCodeImpl());
        } else {
            numValueOf2 = null;
        }
        AiProfileTaskResponse aiProfileTaskResponse3 = (AiProfileTaskResponse) aLambdaS534S0200000_9.l0;
        if (aiProfileTaskResponse3 != null) {
            string = aiProfileTaskResponse3.getStatusMsgImpl();
        } else {
            string = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            string = context.getString(R.string.__res_0x7f110447);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (numValueOf2 == null || (numValueOf2.intValue() != 3002418 && numValueOf2.intValue() != 3002393 && numValueOf2.intValue() != 3002391)) {
            string = context.getString(R.string.__res_0x7f110447);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity = (AICreationLoraUploadResultActivity) aLambdaS534S0200000_9.l1;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = string;
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(aICreationLoraUploadResultActivity, c677850Qbc).show();
        AICreationLoraBusinessParams aICreationLoraBusinessParams = ((AICreationLoraUploadResultActivity) aLambdaS534S0200000_9.l1).n;
        if (aICreationLoraBusinessParams != null && (aICreationLoraCreatePortraitOnly = aICreationLoraBusinessParams.e) != null && (str = aICreationLoraCreatePortraitOnly.e) != null) {
            AiProfileTaskResponse aiProfileTaskResponse4 = (AiProfileTaskResponse) aLambdaS534S0200000_9.l0;
            IAIGCLoraService.ICreateModelCallback iCreateModelCallbackLIZ = C091V.LIZ(str);
            if (iCreateModelCallbackLIZ != null) {
                if (aiProfileTaskResponse4 != null) {
                    numValueOf3 = Integer.valueOf(aiProfileTaskResponse4.getStatusCodeImpl());
                }
                iCreateModelCallbackLIZ.onFailed(numValueOf3);
                C091V.LIZJ(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String string;
        C421110GWk keyword = ((C421100GWj) aLambdaS534S0200000_9.l0).getKeyword();
        boolean z = false;
        if (keyword != null) {
            AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene = (AICreationLoraCustomPanelScene) aLambdaS534S0200000_9.l1;
            DmtEditText dmtEditText = aICreationLoraCustomPanelScene.j;
            TextView textView = null;
            if (dmtEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywordsEditText");
                dmtEditText = null;
            }
            Editable text = dmtEditText.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            if (aICreationLoraCustomPanelScene.LLJJJ(string)) {
                if (keyword.LIZIZ.length() + string.length() > AICreationLoraUgcCustomKeywordsConfig.LIZ()) {
                    TextView textView2 = aICreationLoraCustomPanelScene.f12248m;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("inputTipsTextView");
                    } else {
                        textView = textView2;
                    }
                    textView.setText(aICreationLoraCustomPanelScene.getString(R.string.__res_0x7f1103c9, Integer.valueOf(AICreationLoraUgcCustomKeywordsConfig.LIZ())));
                    z = true;
                }
            } else if (keyword.LIZIZ.length() + 1 + string.length() > AICreationLoraUgcCustomKeywordsConfig.LIZ()) {
                TextView textView3 = aICreationLoraCustomPanelScene.f12248m;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("inputTipsTextView");
                } else {
                    textView = textView3;
                }
                textView.setText(aICreationLoraCustomPanelScene.getString(R.string.__res_0x7f1103c9, Integer.valueOf(AICreationLoraUgcCustomKeywordsConfig.LIZ())));
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$39(kotlin.jvm.internal.ALambdaS534S0200000_9 r17) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS534S0200000_9.invoke$39(kotlin.jvm.internal.ALambdaS534S0200000_9):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, com.ss.android.ugc.aweme.inspire.model.InspireListResponse] */
    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        TemplateResponseItem template;
        if (((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).isViewValid()) {
            NewMvItem template2 = ((TemplateCollectEvent) aLambdaS534S0200000_9.l0).getNewMvItem();
            if (!((TemplateCollectEvent) aLambdaS534S0200000_9.l0).isCollect()) {
                C423110Gbi c423110GbiRV = ((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).RV();
                c423110GbiRV.getClass();
                Intrinsics.checkNotNullParameter(template2, "template");
                List<MaterialDetail> material = ((InspireListResponse) c423110GbiRV.mData).getMaterial();
                if (material != null) {
                    Iterator<MaterialDetail> it = material.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        MaterialDetail next = it.next();
                        if (RecordInspireKt.LIZ(next) && (template = next.getTemplate()) != null && template.getId() == template2.getId()) {
                            if (i != -1) {
                                InspireListResponse inspireListResponse = (InspireListResponse) c423110GbiRV.mData;
                                List<MaterialDetail> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) material);
                                mutableList.remove(i);
                                c423110GbiRV.mData = inspireListResponse.copy(inspireListResponse.statusCode, inspireListResponse.statusMsg, mutableList, inspireListResponse.searchList, inspireListResponse.cursor, inspireListResponse.longCursor, inspireListResponse.hasMore, inspireListResponse.searchId, inspireListResponse.searchAttachedInfo, inspireListResponse.extra, inspireListResponse.logPb);
                                if (i != -1) {
                                    ((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).n.notifyItemRangeRemoved(i, 1);
                                }
                            }
                        } else {
                            i++;
                        }
                    }
                }
                if (((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).RV().getItems().isEmpty()) {
                    ((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).showLoadEmpty();
                } else if (((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).RV().getItems().size() < 10) {
                    ((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).loadMore();
                }
            } else {
                EffectTemplateCollectionFragment effectTemplateCollectionFragment = (EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1;
                effectTemplateCollectionFragment.A = true;
                effectTemplateCollectionFragment.SV();
                ((EffectTemplateCollectionFragment) aLambdaS534S0200000_9.l1).MV();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        boolean z;
        Effect effect;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        String effectId = null;
        if (UnifyAIGCEffectConfig.LJFF(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getCreationData()) && ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).a.LJIILIIL(null, C0U8H.class) != null) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZLLL = UnifyAIGCEffectConfig.LIZLLL(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getCreationData());
        if ((!z || !zLIZLLL) && (!UnifyAIGCEffectConfig.LIZJ(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getCreationData()) || !z || !AigcUgcFusionOptimizeTransition.LIZ())) {
            ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).ea0(((C0GKV) ((C0GKX) aLambdaS534S0200000_9.l0)).LIZIZ);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0();
        if (editPageSlideEffectMobModelA0 != null && (effect = editPageSlideEffectMobModelA0.getEffect()) != null) {
            effectId = effect.getEffectId();
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && !CreationReviewerExtKt.LLIZLLLIL(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getCreationData()) && CreationReviewerExtKt.LLJJ(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getCreationData())) {
            ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).T0(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        C0GK7 c0gk7U0;
        Effect effect;
        Effect effectLJJIIZI;
        Effect effect2;
        C0GKY c0gky = (C0GKY) ((C0GKX) aLambdaS534S0200000_9.l0);
        String effectId = null;
        if (!c0gky.LIZ && c0gky.LIZIZ) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0();
            if (editPageSlideEffectMobModelA0 != null && (effect2 = editPageSlideEffectMobModelA0.getEffect()) != null) {
                effectId = effect2.getEffectId();
            }
            if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && (effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0())) != null && C418540GMn.LJJJJIZL(effectLJJIIZI)) {
                if (UnifyAIGCEffectConfig.LJIILL(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getCreationData()) && ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).D0()) {
                    InfiniAICreationComponent2 infiniAICreationComponent2E0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).E0();
                    if (infiniAICreationComponent2E0 != null) {
                        infiniAICreationComponent2E0.rD(true);
                    }
                } else {
                    UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1;
                    unifyAIGCEditMainComponent.W0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_PROGRESS, C0GL7.LIZ(C2274291DtI.LJ(unifyAIGCEditMainComponent), unifyAIGCEditMainComponent.getCreationData()), (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2041));
                }
            } else {
                C0GK7 c0gk7U02 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).u0();
                if (c0gk7U02 != null) {
                    UnifyAIGCEditMainComponent unifyAIGCEditMainComponent2 = (UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1;
                    c0gk7U02.NH(C0GL7.LIZ(C2274291DtI.LJ(unifyAIGCEditMainComponent2), unifyAIGCEditMainComponent2.getCreationData()));
                }
            }
        } else {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig2 = UnifyAIGCEffectConfig.LIZ;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA02 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0();
            if (editPageSlideEffectMobModelA02 != null && (effect = editPageSlideEffectMobModelA02.getEffect()) != null) {
                effectId = effect.getEffectId();
            }
            if (!UnifyAIGCEffectConfig.LJIJJLI(effectId) && (c0gk7U0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).u0()) != null) {
                c0gk7U0.EZ0();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String effectId;
        Effect effectLJJIIZI;
        Integer num;
        Effect effect;
        String string = ((C0GKT) ((C0GKX) aLambdaS534S0200000_9.l0)).LIZ;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = null;
        if (!StringExtKt.isNotNullOrEmpty(string) || string == null) {
            string = C2274291DtI.LJ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getString(R.string.__res_0x7f110447);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0();
        if (editPageSlideEffectMobModelA0 != null && (effect = editPageSlideEffectMobModelA0.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && (effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0())) != null && C418540GMn.LJJJJIZL(effectLJJIIZI)) {
            C0GKT c0gkt = (C0GKT) ((C0GKX) aLambdaS534S0200000_9.l0);
            if (c0gkt.LIZJ == AIGCErrorType.EffectError && (num = c0gkt.LIZIZ) != null && num.intValue() == 4) {
                unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.REUPLOAD;
            }
            ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).W0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, string, (String) null, (String) null, unifyAIGCEditLoadingRetryState, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2009));
        } else {
            C0GK7 c0gk7U0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).u0();
            if (c0gk7U0 != null) {
                c0gk7U0.iB(string);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        final Activity activity = ((InfiniSlideSlipBottomStickerComponent) aLambdaS534S0200000_9.l1).j.getActivity();
        final C0G77 c0g77 = new C0G77(C331801Aj.LIZ(), true, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -4, 3);
        final C0GDR c0gdr = (C0GDR) ((InfiniSlideSlipBottomStickerComponent) aLambdaS534S0200000_9.l1).v2.getValue();
        final ObjectContainer objectContainer = (ObjectContainer) aLambdaS534S0200000_9.l0;
        final InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS534S0200000_9.l1;
        C0G87 c0g87 = new C0G87(objectContainer, infiniSlideSlipBottomStickerComponent, activity, c0g77, c0gdr) { // from class: X.0G83
            public final /* synthetic */ InfiniSlideSlipBottomStickerComponent LJIILIIL;

            @Override // X.C0G87
            public final C0G6K LIZ(final C0G77 configure, C0GDR effectPlatform, InterfaceC1357870lKY musicFetcher, final List defaultCategories) {
                Intrinsics.checkNotNullParameter(configure, "configure");
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
                Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
                C0G6K c0g6k = new C0G6K(configure, effectPlatform, musicFetcher, defaultCategories);
                InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = this.LJIILIIL;
                C0RRS c0rrs = this.LJII;
                if (c0rrs != null) {
                    c0g6k.LJFF = c0rrs;
                }
                c0g6k.LJ = false;
                C0G6M imageTemplateRepository = (C0G6M) infiniSlideSlipBottomStickerComponent2.x2.getValue();
                Intrinsics.checkNotNullParameter(imageTemplateRepository, "imageTemplateRepository");
                c0g6k.LJIIJJI = imageTemplateRepository;
                IGenericTemplateRepository genericTemplateRepository = (IGenericTemplateRepository) infiniSlideSlipBottomStickerComponent2.T2.getValue();
                Intrinsics.checkNotNullParameter(genericTemplateRepository, "genericTemplateRepository");
                c0g6k.LJIIL = genericTemplateRepository;
                c0g6k.LJIIJ = new Function4<Lazy<? extends C0G6O>, Lazy<? extends C0G6C>, Lazy<? extends InterfaceC414560G7f>, Lazy<? extends InterfaceC413960G4x>, C0G6E>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent$stickerDataManager$2$manager$1$provideDefaultStickerRepositoryFactory$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ C0G6E invoke(Lazy<? extends C0G6O> lazy, Lazy<? extends C0G6C> lazy2, Lazy<? extends InterfaceC414560G7f> lazy3, Lazy<? extends InterfaceC413960G4x> lazy4) {
                        Lazy<? extends C0G6O> filter = lazy;
                        Lazy<? extends C0G6C> pin = lazy2;
                        Lazy<? extends InterfaceC414560G7f> categoryPreProcessor = lazy3;
                        Lazy<? extends InterfaceC413960G4x> categoryPostProcessor = lazy4;
                        Intrinsics.checkNotNullParameter(filter, "filter");
                        Intrinsics.checkNotNullParameter(pin, "pin");
                        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
                        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
                        return new CategoryEffectEditSource(filter, pin, categoryPreProcessor, categoryPostProcessor, defaultCategories, configure.LJIIIIZZ, SlideEffectDowngradeCategory.LIZ());
                    }
                };
                return c0g6k;
            }

            {
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            }
        };
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent2 = (InfiniSlideSlipBottomStickerComponent) aLambdaS534S0200000_9.l1;
        C0G6M imageTemplateRepository = (C0G6M) infiniSlideSlipBottomStickerComponent2.x2.getValue();
        Intrinsics.checkNotNullParameter(imageTemplateRepository, "imageTemplateRepository");
        c0g87.LJIIJ = imageTemplateRepository;
        IGenericTemplateRepository genericTemplateRepository = (IGenericTemplateRepository) infiniSlideSlipBottomStickerComponent2.T2.getValue();
        Intrinsics.checkNotNullParameter(genericTemplateRepository, "genericTemplateRepository");
        c0g87.LJIIJJI = genericTemplateRepository;
        c0g87.LJII = new EditLogStickerDownloadObserver();
        c0g87.LJIIIIZZ = new C420570GUi();
        return c0g87.create();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        final Activity activity = ((InfiniSlideLogicComponent) aLambdaS534S0200000_9.l1).u.getActivity();
        final C0G77 c0g77 = new C0G77(C331801Aj.LIZ(), true, false, false, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -4, 3);
        final C0GDR c0gdr = (C0GDR) ((InfiniSlideLogicComponent) aLambdaS534S0200000_9.l1).g1.getValue();
        final ObjectContainer objectContainer = (ObjectContainer) aLambdaS534S0200000_9.l0;
        final InfiniSlideLogicComponent infiniSlideLogicComponent = (InfiniSlideLogicComponent) aLambdaS534S0200000_9.l1;
        C0G87 c0g87 = new C0G87(objectContainer, infiniSlideLogicComponent, activity, c0g77, c0gdr) { // from class: X.0G84
            public final /* synthetic */ InfiniSlideLogicComponent<C0UA5> LJIILIIL;

            @Override // X.C0G87
            public final C0G6K LIZ(final C0G77 configure, C0GDR effectPlatform, InterfaceC1357870lKY musicFetcher, final List defaultCategories) {
                Intrinsics.checkNotNullParameter(configure, "configure");
                Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
                Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
                C0G6K c0g6k = new C0G6K(configure, effectPlatform, musicFetcher, defaultCategories);
                InfiniSlideLogicComponent<C0UA5> infiniSlideLogicComponent2 = this.LJIILIIL;
                C0RRS c0rrs = this.LJII;
                if (c0rrs != null) {
                    c0g6k.LJFF = c0rrs;
                }
                c0g6k.LJ = false;
                IGenericTemplateRepository iGenericTemplateRepositoryP0 = infiniSlideLogicComponent2.P0();
                if (iGenericTemplateRepositoryP0 != null) {
                    c0g6k.LJIIL = iGenericTemplateRepositoryP0;
                }
                IGenericTemplateResourceDownloader genericTemplateDownloader = (IGenericTemplateResourceDownloader) infiniSlideLogicComponent2.u1.getValue();
                Intrinsics.checkNotNullParameter(genericTemplateDownloader, "genericTemplateDownloader");
                c0g6k.LJIILIIL = genericTemplateDownloader;
                c0g6k.LJIIJ = new Function4<Lazy<? extends C0G6O>, Lazy<? extends C0G6C>, Lazy<? extends InterfaceC414560G7f>, Lazy<? extends InterfaceC413960G4x>, C0G6E>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideLogicComponent$stickerDataManager$2$manager$1$provideDefaultStickerRepositoryFactory$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ C0G6E invoke(Lazy<? extends C0G6O> lazy, Lazy<? extends C0G6C> lazy2, Lazy<? extends InterfaceC414560G7f> lazy3, Lazy<? extends InterfaceC413960G4x> lazy4) {
                        Lazy<? extends C0G6O> filter = lazy;
                        Lazy<? extends C0G6C> pin = lazy2;
                        Lazy<? extends InterfaceC414560G7f> categoryPreProcessor = lazy3;
                        Lazy<? extends InterfaceC413960G4x> categoryPostProcessor = lazy4;
                        Intrinsics.checkNotNullParameter(filter, "filter");
                        Intrinsics.checkNotNullParameter(pin, "pin");
                        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
                        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
                        return new CategoryEffectEditSource(filter, pin, categoryPreProcessor, categoryPostProcessor, defaultCategories, configure.LJIIIIZZ, SlideEffectDowngradeCategory.LIZ());
                    }
                };
                return c0g6k;
            }

            {
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            }
        };
        InfiniSlideLogicComponent infiniSlideLogicComponent2 = (InfiniSlideLogicComponent) aLambdaS534S0200000_9.l1;
        IGenericTemplateRepository iGenericTemplateRepositoryP0 = infiniSlideLogicComponent2.P0();
        if (iGenericTemplateRepositoryP0 != null) {
            c0g87.LJIIJJI = iGenericTemplateRepositoryP0;
        }
        IGenericTemplateResourceDownloader genericTemplateDownloader = (IGenericTemplateResourceDownloader) infiniSlideLogicComponent2.u1.getValue();
        Intrinsics.checkNotNullParameter(genericTemplateDownloader, "genericTemplateDownloader");
        c0g87.LJIIL = genericTemplateDownloader;
        c0g87.LJII = new EditLogStickerDownloadObserver();
        c0g87.LJIIIIZZ = new C420570GUi();
        return c0g87.create();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, com.ss.android.ugc.aweme.inspire.model.InspireListResponse] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$59(kotlin.jvm.internal.ALambdaS534S0200000_9 r26) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS534S0200000_9.invoke$59(kotlin.jvm.internal.ALambdaS534S0200000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS534S0200000_9 aLambdaS534S0200000_9) throws JSONException {
        List<Effect> category_effects;
        CategoryEffectModel category_effects2;
        PanelInfoModel responseData = ((PanelInfoResponse) aLambdaS534S0200000_9.l0).getResponseData();
        ((NewCoverTextRootComponent) aLambdaS534S0200000_9.l1).s.setValue(responseData);
        if (responseData != null && (category_effects2 = responseData.getCategory_effects()) != null) {
            category_effects = category_effects2.getCategory_effects();
        } else {
            category_effects = null;
        }
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) aLambdaS534S0200000_9.l1;
        ((ArrayList) newCoverTextRootComponent.r).clear();
        if (category_effects != null && !category_effects.isEmpty()) {
            ((ArrayList) newCoverTextRootComponent.r).addAll(category_effects);
        } else {
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect.setId("placeholder_no_recent_history_text_template");
            effect.setName("暂无最近使用的文字模板");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_placeholder_message", true);
            effect.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            ((ArrayList) newCoverTextRootComponent.r).add(effect);
        }
        newCoverTextRootComponent.setState(new ALambdaS893S0100000_9(newCoverTextRootComponent, 788));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0141 A[PHI: r5
      0x0141: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v4 java.lang.Integer) binds: [B:63:0x013e, B:37:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$76(kotlin.jvm.internal.ALambdaS534S0200000_9 r13) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS534S0200000_9.invoke$76(kotlin.jvm.internal.ALambdaS534S0200000_9):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0125 A[PHI: r5
      0x0125: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v3 java.lang.Integer) binds: [B:50:0x0121, B:25:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$77(kotlin.jvm.internal.ALambdaS534S0200000_9 r14) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS534S0200000_9.invoke$77(kotlin.jvm.internal.ALambdaS534S0200000_9):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        String strB5;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        String strLIZIZ;
        AICreationEditModel aiCreationEditModel2;
        AIGCUGCLORAData ugcLoraData2;
        AICreationEditModel aiCreationEditModel3;
        AIGCUGCLORAData ugcLoraData3;
        C0GL5 oldEffectStrategy;
        InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent = (InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1;
        if (infiniAILoraPostProcessComponent.n == null) {
            if (C418540GMn.LJJJJIZL((Effect) aLambdaS534S0200000_9.l0)) {
                oldEffectStrategy = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).new NewEffectStrategy();
            } else {
                oldEffectStrategy = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).new OldEffectStrategy();
            }
            infiniAILoraPostProcessComponent.n = oldEffectStrategy;
            C0GL5 c0gl5 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).n;
            if (c0gl5 != null) {
                c0gl5.LIZ();
            }
        }
        InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent2 = (InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1;
        infiniAILoraPostProcessComponent2.o = (Effect) aLambdaS534S0200000_9.l0;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = infiniAILoraPostProcessComponent2.u0();
        if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel3 = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData3 = aiCreationEditModel3.getUgcLoraData()) != null) {
            ugcLoraData3.setPostProcessEffect((Effect) aLambdaS534S0200000_9.l0);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).u0();
        if (editPageSlideEffectMobModelU02 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelU02.getAiCreationEditModel()) != null && (ugcLoraData2 = aiCreationEditModel2.getUgcLoraData()) != null) {
            ugcLoraData2.setHasAppliedPostProcessEffect(Boolean.TRUE);
        }
        ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).f13280m = C699860RQn.LJIILJJIL(((Effect) aLambdaS534S0200000_9.l0).getSdk_extra(), "is_full_screen");
        ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).s0(null);
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).x0();
        if (infiniWindowsPreviewApiX0 != null) {
            infiniWindowsPreviewApiX0.rV("ai_lora_post", true);
        }
        C712070Rpi c712070Rpi = new C712070Rpi();
        c712070Rpi.LIZJ = 0L;
        c712070Rpi.LIZLLL = -2L;
        c712070Rpi.LJ = ((Effect) aLambdaS534S0200000_9.l0).getUnzipPath();
        String extra = ((Effect) aLambdaS534S0200000_9.l0).getExtra();
        if (extra == null) {
            extra = "";
        }
        c712070Rpi.LJFF = extra;
        c712070Rpi.LJI = ((Effect) aLambdaS534S0200000_9.l0).getEffectId();
        c712070Rpi.LJIIL = C2268221DjV.LIZ().LJJIJL().LIZIZ(((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).getCreationData().getEditContextModel().getCreationId(), DraftResourceType.ROOT);
        c712070Rpi.LJIILIIL = true;
        c712070Rpi.LJIIJJI = Boolean.TRUE;
        C0GL5 c0gl52 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).n;
        if (c0gl52 != null && (strLIZIZ = c0gl52.LIZIZ()) != null) {
            C0GL5 c0gl53 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).n;
            Intrinsics.checkNotNull(c0gl53);
            c712070Rpi.LJIILJJIL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(c0gl53.LIZJ(), strLIZIZ));
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX02 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).x0();
        if (infiniWindowsPreviewApiX02 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX02.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (strB5 = iNLEEffectEditorRuntimeLJI.b5(c712070Rpi)) != null) {
            InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent3 = (InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1;
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU03 = infiniAILoraPostProcessComponent3.u0();
            if (editPageSlideEffectMobModelU03 != null && (aiCreationEditModel = editPageSlideEffectMobModelU03.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
                ugcLoraData.setPostProcessEffectUuid(strB5);
            }
            EditPageSlideEffectMobModel editPageSlideEffectMobModelU04 = infiniAILoraPostProcessComponent3.u0();
            if (editPageSlideEffectMobModelU04 != null) {
                editPageSlideEffectMobModelU04.setEffectUUidInNle(strB5);
            }
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX03 = ((InfiniAILoraPostProcessComponent) aLambdaS534S0200000_9.l1).x0();
        if (infiniWindowsPreviewApiX03 != null) {
            infiniWindowsPreviewApiX03.rV("ai_lora_post", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String effectId;
        AigcProcessResponse response;
        boolean z;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        LocalAigcProcessResponse localAigcProcessResponse;
        AigcProcessResponse response2;
        Effect effect;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0();
        if (editPageSlideEffectMobModelA0 != null && (effect = editPageSlideEffectMobModelA0.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId)) {
            C417390GIc c417390GIc = (C417390GIc) ((C0GKX) aLambdaS534S0200000_9.l0);
            if (c417390GIc != null && (localAigcProcessResponse = c417390GIc.LIZ) != null && (response2 = localAigcProcessResponse.getResponse()) != null) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$3$1$1((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1, response2, null), 3, null);
            }
        } else {
            UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1;
            LocalAigcProcessResponse localAigcProcessResponse2 = ((C417390GIc) ((C0GKX) aLambdaS534S0200000_9.l0)).LIZ;
            unifyAIGCEditMainComponent.getClass();
            if (localAigcProcessResponse2 != null && (response = localAigcProcessResponse2.getResponse()) != null) {
                C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_unify", "aigc_unify: receive async task state");
                AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson = (AigcAsyncProcessResponseJson) GsonProtectorUtils.fromJson((Gson) unifyAIGCEditMainComponent.y.getValue(), response.getRespJsonImpl(), AigcAsyncProcessResponseJson.class);
                if (response.getStatusCodeImpl() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                String taskIdImpl = response.getTaskIdImpl();
                long waitingMinutes = aigcAsyncProcessResponseJson.getWaitingMinutes() * 60 * 1000;
                String waitTimeTip = aigcAsyncProcessResponseJson.getWaitTimeTip();
                if (waitTimeTip == null) {
                    waitTimeTip = "";
                }
                String strValueOf = String.valueOf(response.getStatusCodeImpl());
                String statusMsgImpl = response.getStatusMsgImpl();
                InterfaceC741680SwN interfaceC741680SwNZ0 = unifyAIGCEditMainComponent.z0();
                if (interfaceC741680SwNZ0 != null && (data = interfaceC741680SwNZ0.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                    editPageSlideEffectMobModel.setCustomizedKeywordsPassCheck(z);
                }
                Effect effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(unifyAIGCEditMainComponent.A0());
                if (effectLJJIIZI != null && C418540GMn.LJJIJL(effectLJJIIZI)) {
                    new C418180GLd(unifyAIGCEditMainComponent.t0(), unifyAIGCEditMainComponent.getCreationData(), unifyAIGCEditMainComponent.A0()).LIZ(waitingMinutes, waitTimeTip, taskIdImpl, "", strValueOf, statusMsgImpl, z);
                } else {
                    new C418190GLe(unifyAIGCEditMainComponent.t0(), unifyAIGCEditMainComponent.getCreationData(), unifyAIGCEditMainComponent.A0()).LIZ(waitingMinutes, waitTimeTip, taskIdImpl, "", strValueOf, statusMsgImpl, z);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS534S0200000_9 aLambdaS534S0200000_9) {
        String effectId;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Integer num;
        Effect effect;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).A0();
        String effectListString = null;
        unifyAIGCEditLoadingRetryState = null;
        unifyAIGCEditLoadingRetryState = null;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = null;
        effectListString = null;
        effectListString = null;
        effectListString = null;
        if (editPageSlideEffectMobModelA0 != null && (effect = editPageSlideEffectMobModelA0.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId)) {
            if (AIGCRetryConfig.LIZ()) {
                LifecycleOwnerKt.getLifecycleScope((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).launchWhenCreated(new UnifyAIGCEditMainComponent$updateAsyncUIOnQueueState$4$1((C0GKX) aLambdaS534S0200000_9.l0, (UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1, null));
            } else {
                C0GKT c0gkt = (C0GKT) ((C0GKX) aLambdaS534S0200000_9.l0);
                if (c0gkt.LIZJ == AIGCErrorType.EffectError && (num = c0gkt.LIZIZ) != null && num.intValue() == 4) {
                    unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.REUPLOAD;
                }
                String string = ((C0GKT) ((C0GKX) aLambdaS534S0200000_9.l0)).LIZ;
                if (!StringExtKt.isNotNullOrEmpty(string) || string == null) {
                    string = C2274291DtI.LJ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).getString(R.string.__res_0x7f110447);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                ((UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1).W0(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, string, (String) null, (String) null, unifyAIGCEditLoadingRetryState, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2009));
            }
        } else {
            UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = (UnifyAIGCEditMainComponent) aLambdaS534S0200000_9.l1;
            C0GKT c0gkt2 = (C0GKT) ((C0GKX) aLambdaS534S0200000_9.l0);
            InterfaceC741680SwN interfaceC741680SwNZ0 = unifyAIGCEditMainComponent.z0();
            if (interfaceC741680SwNZ0 != null && (data2 = interfaceC741680SwNZ0.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                effectListString = editPageSlideEffectMobModel2.getEffectListString();
            }
            String strValueOf = String.valueOf(c0gkt2.LIZIZ);
            String str = c0gkt2.LIZ;
            InterfaceC741680SwN interfaceC741680SwNZ02 = unifyAIGCEditMainComponent.z0();
            if (interfaceC741680SwNZ02 != null && (data = interfaceC741680SwNZ02.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setCustomizedKeywordsPassCheck(false);
            }
            Effect effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(unifyAIGCEditMainComponent.A0());
            if (effectLJJIIZI != null && C418540GMn.LJJIJL(effectLJJIIZI)) {
                new C418180GLd(unifyAIGCEditMainComponent.t0(), unifyAIGCEditMainComponent.getCreationData(), unifyAIGCEditMainComponent.A0()).LIZ(0L, "", effectListString, "", strValueOf, str, false);
            } else {
                new C418190GLe(unifyAIGCEditMainComponent.t0(), unifyAIGCEditMainComponent.getCreationData(), unifyAIGCEditMainComponent.A0()).LIZ(0L, "", effectListString, "", strValueOf, str, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper, MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper2, List<AIGenerationLivePhotoInfo> list) {
        super(0);
        this.$t = list;
        this.l1 = multiModeAIGCEditUpdateHelper;
        this.l0 = multiModeAIGCEditUpdateHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(Function1 function1, Function1<? super AwemeDraft, Unit> function12, AwemeDraft awemeDraft) {
        super(0);
        this.$t = awemeDraft;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(PadChildrenV2ViewModel padChildrenV2ViewModel, C0G9H c0g9h, int i) {
        super(0);
        this.$t = i;
        this.l1 = padChildrenV2ViewModel;
        this.l0 = c0g9h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(PadChildrenV2ViewModel padChildrenV2ViewModel, C0G9G c0g9g, int i) {
        super(0);
        this.$t = i;
        this.l1 = padChildrenV2ViewModel;
        this.l0 = c0g9g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS534S0200000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, InfiniAICreationNewComponent infiniAICreationNewComponent2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = infiniAICreationNewComponent;
        this.l0 = infiniAICreationNewComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniComposer infiniComposer, CreationData creationData, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniComposer;
        this.l0 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent, C0GOK c0gok, int i) {
        super(0);
        this.$t = i;
        this.l1 = aICreationLoraCustomPanelComponent;
        this.l0 = c0gok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS534S0200000_9(InfiniAICreationNewComponent infiniAICreationNewComponent, SynRequestStatus synRequestStatus, int i) {
        super(0);
        this.$t = i;
        this.l1 = infiniAICreationNewComponent;
        this.l0 = synRequestStatus;
    }
}
