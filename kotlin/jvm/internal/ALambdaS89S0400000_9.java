package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.C086M;
import X.C0GFS;
import X.C0GJ3;
import X.C0GLO;
import X.C0GNG;
import X.C0GQE;
import X.C0GU1;
import X.C0GUM;
import X.C0GW1;
import X.C0R93;
import X.C0TRM;
import X.C1G59;
import X.C1GAI;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C414920G8p;
import X.C416000GCt;
import X.C416440GEl;
import X.C418320GLr;
import X.C418540GMn;
import X.C422910GbO;
import X.C423120Gbj;
import X.C424720GeJ;
import X.C426320Ggt;
import X.C428320Gk7;
import X.C429090GlM;
import X.C429440Glv;
import X.C429910Gmg;
import X.C430130Gn2;
import X.C432790GrK;
import X.C434060GtN;
import X.C701580RXd;
import X.C731830SgU;
import X.C759160TjT;
import X.C761230Tmo;
import X.InterfaceC428940Gl7;
import X.InterfaceC433860Gt3;
import Y.AContinuationS182S0300000_9;
import Y.AObjectS349S0200000_9;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.feature.FeatureDSLComponentBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl;
import com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl$monitorUploadEnd$1;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.core.DraftScope;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ui.RecordServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.frescomonitor.ToolsFrescoMonitorComponent;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcLivePhotoInfoExtra;
import com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum.ImagePublishChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.RecordServiceEnterAlbumAction;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvApi;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.CollectionDelegate;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.utils.NLETemplateKt;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.utils.SimpleRpDraftHelper;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPreviewBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveDraftAsync$1$1;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent$saveInvisibleDraftAsync$1$1;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.control.AIGCTask;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvChooseMediaEntranceService;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observer;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes2.dex */
public class ALambdaS89S0400000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GNG c0gng, Context context, AwemeDraft awemeDraft, AICreationTaskInfo aICreationTaskInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0gng;
        this.l0 = context;
        this.l1 = awemeDraft;
        this.l3 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, EditPageSlideEffectMobModel editPageSlideEffectMobModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.l0 = editPageSlideEffectMobModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniPreviewBusinessRootComponent infiniPreviewBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniPreviewBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, View view, MvChoosePhotoScene mvChoosePhotoScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = view;
        this.l2 = mvChoosePhotoScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, EditPageSlideEffectMobModel editPageSlideEffectMobModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.l0 = editPageSlideEffectMobModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, FeatureDSLComponentBuilder featureDSLComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l3 = featureDSLComponentBuilder;
        this.l2 = abstractC2274651Dts;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(C430130Gn2 c430130Gn2, C430130Gn2 c430130Gn22, C414920G8p c414920G8p, User user, HashMap<String, Integer> map) {
        super(1);
        this.$t = map;
        this.l3 = c430130Gn2;
        this.l0 = c430130Gn22;
        this.l2 = c414920G8p;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(Activity activity, CameraComposer cameraComposer, BizData bizData, DataConfig dataConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = cameraComposer;
        this.l1 = bizData;
        this.l3 = dataConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(AigcTaskServiceImpl aigcTaskServiceImpl, AigcTaskServiceImpl aigcTaskServiceImpl2, List<String> list, AigcRequestOptions aigcRequestOptions, Continuation<? super List<String>> continuation) {
        super(1);
        this.$t = continuation;
        this.l3 = aigcTaskServiceImpl;
        this.l1 = aigcTaskServiceImpl2;
        this.l2 = list;
        this.l0 = aigcRequestOptions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(AwemeDraft awemeDraft, EditPageSlideEffectMobModel editPageSlideEffectMobModel, AICreationQueueInfo aICreationQueueInfo, AIGCUGCLORAData aIGCUGCLORAData, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.l2 = editPageSlideEffectMobModel;
        this.l0 = aICreationQueueInfo;
        this.l3 = aIGCUGCLORAData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(RecordServiceImpl recordServiceImpl, Context context, RecordConfig recordConfig, StickerDownloadConfig stickerDownloadConfig, int i) {
        super(1);
        this.$t = i;
        this.l3 = recordServiceImpl;
        this.l1 = context;
        this.l0 = recordConfig;
        this.l2 = stickerDownloadConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(TmpMaterialDetail tmpMaterialDetail, RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, Aweme aweme, ICategory iCategory, int i) {
        super(1);
        this.$t = i;
        this.l2 = tmpMaterialDetail;
        this.l3 = recordInspireBottomPresenterLogic;
        this.l0 = aweme;
        this.l1 = iCategory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(Creation creation, Ref.IntRef intRef, AvAlbumConfig avAlbumConfig, AvAlbumConfig avAlbumConfig2, int i) {
        super(1);
        this.$t = i;
        this.l3 = creation;
        this.l1 = intRef;
        this.l2 = avAlbumConfig;
        this.l0 = avAlbumConfig2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(ClipComposer clipComposer, InfiniWindowsPreviewApi infiniWindowsPreviewApi, ClipGenericTemplateDecoration clipGenericTemplateDecoration, PackEditorRuntime packEditorRuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = clipComposer;
        this.l2 = infiniWindowsPreviewApi;
        this.l1 = clipGenericTemplateDecoration;
        this.l3 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(ClipComposer clipComposer, InfiniSlideAigcUgcFusionComponent infiniSlideAigcUgcFusionComponent, ClipGenericTemplateDecoration clipGenericTemplateDecoration, PackEditorRuntime packEditorRuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = clipComposer;
        this.l3 = infiniSlideAigcUgcFusionComponent;
        this.l1 = clipGenericTemplateDecoration;
        this.l2 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(MvDetailActivity mvDetailActivity, View view, View view2, View view3, int i) {
        super(1);
        this.$t = i;
        this.l3 = mvDetailActivity;
        this.l0 = view;
        this.l2 = view2;
        this.l1 = view3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(RedPacketRestoreHandler redPacketRestoreHandler, RedPacketRestoreHandler redPacketRestoreHandler2, Context context, AwemeDraft awemeDraft, SingleEmitter<C429090GlM> singleEmitter) {
        super(1);
        this.$t = singleEmitter;
        this.l3 = redPacketRestoreHandler;
        this.l0 = redPacketRestoreHandler2;
        this.l1 = context;
        this.l2 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(InfiniSaveDraftComponent infiniSaveDraftComponent, InfiniSaveDraftComponent infiniSaveDraftComponent2, DraftSaveFrom draftSaveFrom, Function1<? super AwemeDraft, Unit> function1, Function2<? super AwemeDraft, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l3 = infiniSaveDraftComponent;
        this.l0 = infiniSaveDraftComponent2;
        this.l2 = draftSaveFrom;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(AIGCTask aIGCTask, GenericTemplate genericTemplate, CreationData creationData, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.l3 = aIGCTask;
        this.l1 = genericTemplate;
        this.l0 = creationData;
        this.l2 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(Ref.IntRef intRef, Context context, AvAlbumConfig avAlbumConfig, RecordServiceEnterAlbumAction recordServiceEnterAlbumAction, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = context;
        this.l2 = avAlbumConfig;
        this.l3 = recordServiceEnterAlbumAction;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        SimpleRpDraftHelper.LIZIZ((Context) aLambdaS89S0400000_9.l0, (RedPacketInfo) aLambdaS89S0400000_9.l3, (Function2) aLambdaS89S0400000_9.l2, (Function1) aLambdaS89S0400000_9.l1, throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        SimpleRpDraftHelper.LIZIZ((Context) aLambdaS89S0400000_9.l0, (RedPacketInfo) aLambdaS89S0400000_9.l3, (Function2) aLambdaS89S0400000_9.l2, (Function1) aLambdaS89S0400000_9.l1, throwable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        List tosPath = (List) obj;
        Intrinsics.checkNotNullParameter(tosPath, "tosPath");
        AigcTaskServiceImpl aigcTaskServiceImpl = (AigcTaskServiceImpl) aLambdaS89S0400000_9.l3;
        List list = (List) aLambdaS89S0400000_9.l1;
        AigcRequestOptions aigcRequestOptions = (AigcRequestOptions) aLambdaS89S0400000_9.l2;
        aigcTaskServiceImpl.getClass();
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "upload", null, new AigcTaskServiceImpl$monitorUploadEnd$1(aigcTaskServiceImpl, list, 0, 0, 0, aigcRequestOptions));
        Continuation continuation = (Continuation) aLambdaS89S0400000_9.l0;
        Result.m1866constructorimpl(tosPath);
        continuation.resumeWith(tosPath);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        final ArrayList list = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        final ArrayList arrayList = new ArrayList();
        final VideoPublishEditModel videoPublishEditModelLIZ = C428320Gk7.LIZ();
        if (videoPublishEditModelLIZ != null) {
            final ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS89S0400000_9.l2;
            final ArrayList arrayList2 = (ArrayList) aLambdaS89S0400000_9.l1;
            Task.callInBackground(new Callable() { // from class: X.0GYt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C0SDN c0sdnLJJLI = C2268221DjV.LIZ().LJJLI();
                    ArrayList<MediaModel> arrayList3 = list;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator<MediaModel> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(it.next().getFileLocalUriPath());
                    }
                    String str = shortVideoContext.F;
                    Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
                    c0sdnLJJLI.LIZIZ(arrayList4, str, arrayList, arrayList2, videoPublishEditModelLIZ);
                    C0SDN c0sdnLJJLI2 = C2268221DjV.LIZ().LJJLI();
                    VideoPublishEditModel videoPublishEditModel = videoPublishEditModelLIZ;
                    Intrinsics.checkNotNull(videoPublishEditModel);
                    c0sdnLJJLI2.LJII(videoPublishEditModel, arrayList);
                    return Unit.INSTANCE;
                }
            }).continueWith(new AContinuationS182S0300000_9(videoPublishEditModelLIZ, (ImagePublishChosenResultImpl) aLambdaS89S0400000_9.l3, (Intent) aLambdaS89S0400000_9.l0, 1), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IComposerService.DefaultImpls.startCamera$default(execute.composerService(), (Activity) aLambdaS89S0400000_9.l0, (CameraComposer) aLambdaS89S0400000_9.l2, null, null, (BizData) aLambdaS89S0400000_9.l1, (DataConfig) aLambdaS89S0400000_9.l3, null, null, null, null, 908, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        C429440Glv.LIZLLL("success from local cache with unzip");
        LivePhotoDraftModel livePhotoDraftModel = (LivePhotoDraftModel) aLambdaS89S0400000_9.l2;
        if (livePhotoDraftModel != null) {
            livePhotoDraftModel.setEffectId(((Effect) aLambdaS89S0400000_9.l0).getEffect_id());
        }
        LivePhotoDraftModel livePhotoDraftModel2 = (LivePhotoDraftModel) aLambdaS89S0400000_9.l2;
        if (livePhotoDraftModel2 != null) {
            livePhotoDraftModel2.setEffectPath(((Effect) aLambdaS89S0400000_9.l0).getUnzipPath());
        }
        ((Disposable) aLambdaS89S0400000_9.l3).dispose();
        ((SingleEmitter) aLambdaS89S0400000_9.l1).onSuccess(C429090GlM.LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0GUM c0gum = new C0GUM((View) aLambdaS89S0400000_9.l1, it, ((MvChoosePhotoScene) aLambdaS89S0400000_9.l2).getAvAlbumModel());
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        c0gum.afterInit$als_release(jUptimeMillis);
        return c0gum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS89S0400000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        InfiniAICreationNewComponent infiniAICreationNewComponent = new InfiniAICreationNewComponent(abstractC2274651Dts, it, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        infiniAICreationNewComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationNewComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS89S0400000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        InfiniAICreationComponent infiniAICreationComponent = new InfiniAICreationComponent(it, abstractC2274651Dts, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        infiniAICreationComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS89S0400000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = new UnifyAIGCEditMainComponent(abstractC2274651Dts, it, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(unifyAIGCEditMainComponent, jUptimeMillis);
        return unifyAIGCEditMainComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS89S0400000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        C0GLO c0glo = new C0GLO(it, abstractC2274651Dts, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(c0glo, jUptimeMillis);
        return c0glo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS89S0400000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        InfiniAICreationComponent2 infiniAICreationComponent2 = new InfiniAICreationComponent2(abstractC2274651Dts, it, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(infiniAICreationComponent2, jUptimeMillis);
        return infiniAICreationComponent2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        T t2 = ((Ref.ObjectRef) aLambdaS89S0400000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent = new UnifyAIGCEditEffectComponent(abstractC2274651Dts, it, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(unifyAIGCEditEffectComponent, jUptimeMillis);
        return unifyAIGCEditEffectComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMusicPanelComponent infiniMusicPanelComponent = new InfiniMusicPanelComponent((AbstractC2274651Dts) aLambdaS89S0400000_9.l1, it);
        infiniMusicPanelComponent.U.observe((InfiniPreviewBusinessRootComponent) aLambdaS89S0400000_9.l2, new AObjectS349S0200000_9(new Ref.ObjectRef(), infiniMusicPanelComponent, 1));
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        infiniMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniMusicPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        InfiniAICreationNewComponent infiniAICreationNewComponent = new InfiniAICreationNewComponent(abstractC2274651Dts, it, new C418320GLr(editPageSlideEffectMobModel));
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        infiniAICreationNewComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationNewComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = new UnifyAIGCEditLoadingUIComponent(it, abstractC2274651Dts, new C418320GLr(editPageSlideEffectMobModel));
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        unifyAIGCEditLoadingUIComponent.afterInit$als_release(jUptimeMillis);
        return unifyAIGCEditLoadingUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        InfiniAICreationComponent infiniAICreationComponent = new InfiniAICreationComponent(it, abstractC2274651Dts, new C418320GLr(editPageSlideEffectMobModel));
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        infiniAICreationComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        UnifyAIGCEditMainComponent unifyAIGCEditMainComponent = new UnifyAIGCEditMainComponent(abstractC2274651Dts, it, new C418320GLr(editPageSlideEffectMobModel));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(unifyAIGCEditMainComponent, jUptimeMillis);
        return unifyAIGCEditMainComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        C0GLO c0glo = new C0GLO(it, abstractC2274651Dts, new C418320GLr(editPageSlideEffectMobModel));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(c0glo, jUptimeMillis);
        return c0glo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        InfiniAICreationComponent2 infiniAICreationComponent2 = new InfiniAICreationComponent2(abstractC2274651Dts, it, new C418320GLr(editPageSlideEffectMobModel));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(infiniAICreationComponent2, jUptimeMillis);
        return infiniAICreationComponent2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS89S0400000_9.l2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent = new UnifyAIGCEditEffectComponent(abstractC2274651Dts, it, new C418320GLr(editPageSlideEffectMobModel));
        ((FeatureDSLComponentBuilder) aLambdaS89S0400000_9.l3).afterInit(unifyAIGCEditEffectComponent, jUptimeMillis);
        return unifyAIGCEditEffectComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ((Boolean) obj).booleanValue();
        BuildersKt__Builders_commonKt.launch$default(DraftScope.INSTANCE, null, null, new InfiniSaveDraftComponent$saveInvisibleDraftAsync$1$1((InfiniSaveDraftComponent) aLambdaS89S0400000_9.l3, (DraftSaveFrom) aLambdaS89S0400000_9.l0, (Function1) aLambdaS89S0400000_9.l2, (Function2) aLambdaS89S0400000_9.l1, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS89S0400000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS89S0400000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS89S0400000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS89S0400000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS89S0400000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS89S0400000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS89S0400000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS89S0400000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS89S0400000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS89S0400000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS89S0400000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS89S0400000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ToolsFrescoMonitorComponent toolsFrescoMonitorComponent = new ToolsFrescoMonitorComponent((ALSComponentFirstFrameMonitor$MonitorScene) aLambdaS89S0400000_9.l2, (Function0) aLambdaS89S0400000_9.l1);
        ((AlsComponentBuilder) aLambdaS89S0400000_9.l3).getClass();
        toolsFrescoMonitorComponent.afterInit$als_release(jUptimeMillis);
        return toolsFrescoMonitorComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS89S0400000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS89S0400000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS89S0400000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS89S0400000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS89S0400000_9.l0, ((InfiniWindowsPreviewApi) aLambdaS89S0400000_9.l2).r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS89S0400000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS89S0400000_9.l3).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS89S0400000_9.l0, ((InfiniSlideAigcUgcFusionComponent) aLambdaS89S0400000_9.l3).F0().r5(), InfiniWindowsPreviewApi.PackFrom.AIGC_TEMPLATE_UPDATE_CLIP, C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK), false);
        ClipGenericTemplateDecoration clipGenericTemplateDecoration = (ClipGenericTemplateDecoration) aLambdaS89S0400000_9.l1;
        if (clipGenericTemplateDecoration != null) {
            ((PackEditorRuntime) aLambdaS89S0400000_9.l2).LJIIJ().LJJLIIIIJ().LJJIIZ(clipGenericTemplateDecoration);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Intrinsics.checkNotNullParameter((C0GQE) obj, "<unused var>");
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        C0GNG c0gng = (C0GNG) aLambdaS89S0400000_9.l2;
        aIGCPerfMonitor.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "download", c0gng, null, new ALambdaS893S0100000_9(c0gng, 463));
        AsyncTemplateUtilKt.LIZIZ((Context) aLambdaS89S0400000_9.l0, (AwemeDraft) aLambdaS89S0400000_9.l1, ((AICreationTaskInfo) aLambdaS89S0400000_9.l3).getTaskId(), (C0GNG) aLambdaS89S0400000_9.l2, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        AigcTaskServiceImpl aigcTaskServiceImpl = (AigcTaskServiceImpl) aLambdaS89S0400000_9.l3;
        List list = (List) aLambdaS89S0400000_9.l1;
        AigcRequestOptions aigcRequestOptions = (AigcRequestOptions) aLambdaS89S0400000_9.l2;
        aigcTaskServiceImpl.getClass();
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "upload", null, new AigcTaskServiceImpl$monitorUploadEnd$1(aigcTaskServiceImpl, list, -100024, 1, 0, aigcRequestOptions));
        Continuation continuation = (Continuation) aLambdaS89S0400000_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload failed: ");
        sb.append(msg);
        Object objCreateFailure = ResultKt.createFailure(new UploadTaskException.UploadImageException(StringBuilderCache.release(sb)));
        Result.m1866constructorimpl(objCreateFailure);
        continuation.resumeWith(objCreateFailure);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS232S0300000_9((Ref.IntRef) aLambdaS89S0400000_9.l1, (Context) aLambdaS89S0400000_9.l0, (AvAlbumConfig) aLambdaS89S0400000_9.l2, 44)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((RecordServiceEnterAlbumAction) aLambdaS89S0400000_9.l3, 552)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS922S0100000_38((RecordServiceEnterAlbumAction) aLambdaS89S0400000_9.l3, 874)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS937S0100000_53((RecordServiceEnterAlbumAction) aLambdaS89S0400000_9.l3, 108)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS232S0300000_9((Creation) aLambdaS89S0400000_9.l3, (Ref.IntRef) aLambdaS89S0400000_9.l1, (AvAlbumConfig) aLambdaS89S0400000_9.l2, 51)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((Creation) aLambdaS89S0400000_9.l3, 586)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS922S0100000_38((AvAlbumConfig) aLambdaS89S0400000_9.l0, 885)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        NewMvItem newMvItem = (NewMvItem) obj;
        if (newMvItem.getType() == 14 && !C422910GbO.LIZ()) {
            ((MvDetailActivity) aLambdaS89S0400000_9.l3).getClass();
            C759160TjT.LIZ((View) aLambdaS89S0400000_9.l0);
        } else {
            C759160TjT.LJ((View) aLambdaS89S0400000_9.l0);
            MvDetailActivity mvDetailActivity = (MvDetailActivity) aLambdaS89S0400000_9.l3;
            View view = (View) aLambdaS89S0400000_9.l2;
            Intrinsics.checkNotNull(view);
            View view2 = (View) aLambdaS89S0400000_9.l1;
            Intrinsics.checkNotNull(view2);
            Intrinsics.checkNotNull(newMvItem);
            new CollectionDelegate(view, view2, newMvItem, ((MvDetailActivity) aLambdaS89S0400000_9.l3).w, AFLambdaS305S0000000_9.get$arr$(647), AFLambdaS305S0000000_9.get$arr$(648));
            mvDetailActivity.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tc21 draft getRedPacketPayStatus error, exception=");
        sb.append(throwable.getMessage());
        C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
        ((RedPacketRestoreHandler) aLambdaS89S0400000_9.l3).LJFF((Context) aLambdaS89S0400000_9.l0, (AwemeDraft) aLambdaS89S0400000_9.l1, (SingleEmitter) aLambdaS89S0400000_9.l2);
        RedPacketMonitorHelper.LIZ(0, 10001, throwable.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        C429440Glv.LIZLLL("success from local cache with unzip");
        List<InfiniPackLivePhotoData> list = (List) aLambdaS89S0400000_9.l2;
        Effect effect = (Effect) aLambdaS89S0400000_9.l0;
        for (InfiniPackLivePhotoData infiniPackLivePhotoData : list) {
            infiniPackLivePhotoData.setEffectId(effect.getEffect_id());
            infiniPackLivePhotoData.setEffectPath(effect.getUnzipPath());
        }
        ((Disposable) aLambdaS89S0400000_9.l3).dispose();
        ((SingleEmitter) aLambdaS89S0400000_9.l1).onSuccess(C429090GlM.LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        String effectId;
        String strLJIIJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS89S0400000_9.l1).LJJIII());
        Effect effect = ((EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l2).getEffect();
        String originalPropId = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("prop_list", effectId);
        Set<String> set = DraftBoxMob.LIZ;
        creativeMobEvent.appendParam("status", DraftBoxMob.LIZ(Integer.valueOf(((AICreationQueueInfo) aLambdaS89S0400000_9.l0).getStatus())));
        Effect effect2 = ((EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l2).getEffect();
        if (effect2 != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect2);
        } else {
            strLJIIJ = null;
        }
        creativeMobEvent.appendParam("aigc_type", strLJIIJ);
        AIGCUGCLORAData aIGCUGCLORAData = (AIGCUGCLORAData) aLambdaS89S0400000_9.l3;
        if (aIGCUGCLORAData != null) {
            originalPropId = aIGCUGCLORAData.getOriginalPropId();
        }
        creativeMobEvent.appendParam("original_prop_id", originalPropId);
        creativeMobEvent.appendParam("from_prop_id", ((EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l2).getFromPropId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        ((Boolean) obj).booleanValue();
        if (!C416000GCt.LIZ()) {
            C2268221DjV.LIZ().LJIJI().LIZ(C2274291DtI.LJ((InfiniSaveDraftComponent) aLambdaS89S0400000_9.l3), new C426320Ggt<>((DraftSaveFrom) aLambdaS89S0400000_9.l0, null, ((InfiniSaveDraftComponent) aLambdaS89S0400000_9.l3).b, DraftVisibility.VISIBLE), true, AFLambdaS362S0000000_9.get$arr$(495), new ALambdaS232S0300000_9((DraftSaveFrom) aLambdaS89S0400000_9.l0, (DraftSaveFrom) aLambdaS89S0400000_9.l3, (InfiniSaveDraftComponent) aLambdaS89S0400000_9.l2, (Function1<? super AwemeDraft, Unit>) 87), new ALambdaS946S0100000_9((Function2) aLambdaS89S0400000_9.l1, (Function2<? super String, ? super String, Unit>) 62));
        } else {
            BuildersKt__Builders_commonKt.launch$default(DraftScope.INSTANCE, null, null, new InfiniSaveDraftComponent$saveDraftAsync$1$1((InfiniSaveDraftComponent) aLambdaS89S0400000_9.l3, (DraftSaveFrom) aLambdaS89S0400000_9.l0, (Function1) aLambdaS89S0400000_9.l2, (Function2) aLambdaS89S0400000_9.l1, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Effect effect;
        final NewMvItem it = (NewMvItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isCutsame()) {
            ImuseTemplateEntranceService.LIZLLL((Activity) aLambdaS89S0400000_9.l0, it, (Bundle) aLambdaS89S0400000_9.l1, (Function0) aLambdaS89S0400000_9.l3, (Function2) aLambdaS89S0400000_9.l2);
        } else {
            Activity activity = (Activity) aLambdaS89S0400000_9.l0;
            Bundle bundle = (Bundle) aLambdaS89S0400000_9.l1;
            Function0 function0 = (Function0) aLambdaS89S0400000_9.l3;
            final Function2 function2 = (Function2) aLambdaS89S0400000_9.l2;
            final ALambdaS48S0500000_9 aLambdaS48S0500000_9 = new ALambdaS48S0500000_9(it, (NewMvItem) bundle, (Bundle) activity, (Activity) function0, (Function0<Unit>) function2, (Function2<? super Integer, ? super String, Unit>) 4);
            final Function2<Integer, String, Unit> function22 = new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService$startChooseMediaAlbumForMv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                    int iIntValue = num.intValue();
                    String message = str;
                    Intrinsics.checkNotNullParameter(message, "message");
                    Function2<Integer, String, Unit> function23 = function2;
                    if (function23 != null) {
                        function23.invoke(Integer.valueOf(iIntValue), message);
                    }
                    return Unit.INSTANCE;
                }
            };
            C0GU1 c0gu1CreateMvEffectPlatform = AVServiceImpl.LIZ().effectService().createMvEffectPlatform(activity.getApplication(), C1GAI.LJ(6));
            C432790GrK c432790GrK = new C432790GrK();
            final long jUptimeMillis = SystemClock.uptimeMillis();
            OldMvDataItem oldMvDataItem = it.getOldMvDataItem();
            if (oldMvDataItem != null) {
                effect = oldMvDataItem.getEffect();
            } else {
                effect = null;
            }
            c432790GrK.LIZIZ(c0gu1CreateMvEffectPlatform, effect, activity, new IEffectDownloadProgressListener() { // from class: X.0Gp2
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    if (effect2 != null) {
                        Function0<Unit> function02 = aLambdaS48S0500000_9;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        ToolsLogUtil.i(C433190Gry.LIZIZ, "ImuseTemplateEntranceService", "download effect success");
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        TemplateMonitor.LIZ.LJIIIIZZ(String.valueOf(it.getId()), jUptimeMillis2, true, 0, "");
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    String strLIZJ;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function2<Integer, String, Unit> function23 = function22;
                    if (function23 != null) {
                        Integer numValueOf = Integer.valueOf(e.getErrorCode());
                        switch (e.getErrorCode()) {
                            case 2002:
                            case 2004:
                                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f114df4);
                                break;
                            case 2003:
                                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f114df5);
                                break;
                            case 2005:
                            default:
                                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f114df3);
                                break;
                            case 2006:
                                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f114df2);
                                break;
                        }
                        function23.invoke(numValueOf, strLIZJ);
                    }
                    C433190Gry c433190Gry = C433190Gry.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download effect fail, ");
                    sb.append(e);
                    ToolsLogUtil.e(c433190Gry, "ImuseTemplateEntranceService", StringBuilderCache.release(sb));
                    TemplateMonitor.LIZ.LJIIIIZZ(String.valueOf(it.getId()), SystemClock.uptimeMillis() - jUptimeMillis, false, Integer.valueOf(e.getErrorCode()), e.getMsg());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRouter.buildRoute(((C430130Gn2) aLambdaS89S0400000_9.l3).LIZJ().getContext(), ((C414920G8p) aLambdaS89S0400000_9.l0).LIZIZ()).open();
        C430130Gn2 c430130Gn2 = (C430130Gn2) aLambdaS89S0400000_9.l3;
        User user = (User) aLambdaS89S0400000_9.l2;
        HashMap map = (HashMap) aLambdaS89S0400000_9.l1;
        c430130Gn2.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", user.getUid());
        C430130Gn2.LJIIJJI(map, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cooperate_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule", "mobClickEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/util/HashMap;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        String propId;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        AICreationQueueServiceImpl aICreationQueueServiceImpl = AICreationQueueServiceImpl.LIZ;
        Activity activity = (Activity) aLambdaS89S0400000_9.l0;
        AigcMedia aigcMedia = (AigcMedia) aLambdaS89S0400000_9.l3;
        aICreationQueueServiceImpl.getClass();
        ClipComposer clipComposerLIZIZ = AICreationQueueServiceImpl.LIZIZ(activity, aigcMedia);
        if (clipComposerLIZIZ != null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l2;
            CreationData creationData = (CreationData) aLambdaS89S0400000_9.l1;
            if (editPageSlideEffectMobModel == null || ((propId = editPageSlideEffectMobModel.getCustomizedPropId()) == null && (propId = editPageSlideEffectMobModel.getEffectListString()) == null)) {
                propId = creationData.getRecordPropModel().getPropId();
            }
            clipComposerLIZIZ.setAigcEffectId(propId);
            C416440GEl c416440GEl = C416440GEl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initializePostTaskAIGCDraftAndOpen aigcEffectId is ");
            sb.append(clipComposerLIZIZ.getAigcEffectId());
            C1G59.LJIILJJIL(c416440GEl, "anchors", StringBuilderCache.release(sb));
            pack.addClip(clipComposerLIZIZ);
        }
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        pack.aiCreationComposer(new ALambdaS893S0100000_9((EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l2, 453));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        setAIGCLivePhotoInfo.setLivePhotoResult(CollectionsKt__CollectionsJVMKt.listOf((AIGenerationLivePhotoInfo) aLambdaS89S0400000_9.l2));
        setAIGCLivePhotoInfo.setTaskProgress(100);
        Effect effect = ((EditPageSlideEffectMobModel) aLambdaS89S0400000_9.l1).getEffect();
        if (effect == null) {
            effect = ((AICreationTaskInfo) aLambdaS89S0400000_9.l3).LJIIL;
        }
        setAIGCLivePhotoInfo.setEffect(effect);
        setAIGCLivePhotoInfo.setLoraAigcInfoExtra(new LoraAigcLivePhotoInfoExtra(((C0GJ3) aLambdaS89S0400000_9.l0).LIZLLL(), ((C0GJ3) aLambdaS89S0400000_9.l0).LJII(), ((C0GJ3) aLambdaS89S0400000_9.l0).LJIIIZ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        String template_id;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String template_id2 = null;
        if (((AIGCTask) aLambdaS89S0400000_9.l3).d) {
            C731830SgU c731830SgU = C731830SgU.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("3-- apply template:  ");
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS89S0400000_9.l1).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id2 = genericTemplateModel.getTemplate_id();
            }
            sb.append(template_id2);
            sb.append(" aigc fail isCanceled return");
            c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        } else {
            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("3-- apply template:  ");
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS89S0400000_9.l1).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            } else {
                template_id = null;
            }
            sb2.append(template_id);
            sb2.append(" aigc fail! ");
            sb2.append(it);
            c731830SgU2.LJIIJ(StringBuilderCache.release(sb2));
            NoteMobUtils.LIZ((CreationData) aLambdaS89S0400000_9.l0, (GenericTemplate) aLambdaS89S0400000_9.l1);
            ((C0R93) aLambdaS89S0400000_9.l2).LIZIZ(new C429910Gmg(null, true, 11), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        Long lValueOf;
        String lokiId;
        String strJoinToString$default;
        String aid;
        List<String> featureList;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS89S0400000_9.l2).getTemplate();
        String name = null;
        if (template != null) {
            lValueOf = Long.valueOf(template.getId());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("mv_id", lValueOf);
        TemplateResponseItem template2 = ((TmpMaterialDetail) aLambdaS89S0400000_9.l2).getTemplate();
        if (template2 != null) {
            lokiId = template2.getLokiId();
        } else {
            lokiId = null;
        }
        creativeMobEvent.appendParam("mv_loki_id", lokiId);
        creativeMobEvent.appendParam("mv_source", "inspiration_tab");
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS89S0400000_9.l3;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS89S0400000_9.l2;
        recordInspireBottomPresenterLogic.getClass();
        creativeMobEvent.appendParam("mv_type", RecordInspireBottomPresenterLogic.LJIIJJI(tmpMaterialDetail));
        TemplateResponseItem template3 = ((TmpMaterialDetail) aLambdaS89S0400000_9.l2).getTemplate();
        if (template3 != null && (featureList = template3.getFeatureList()) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(featureList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        creativeMobEvent.appendParam("mv_ability", strJoinToString$default);
        Aweme aweme = (Aweme) aLambdaS89S0400000_9.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        creativeMobEvent.appendParam("item_id", aid);
        ICategory iCategory = (ICategory) aLambdaS89S0400000_9.l1;
        if (iCategory != null) {
            name = iCategory.getName();
        }
        creativeMobEvent.appendParam("tab_name", name);
        creativeMobEvent.appendParam("enter_from", "inspiration_tab");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS89S0400000_9 aLambdaS89S0400000_9, Object obj) {
        boolean z;
        List<String> listLIZJ;
        String challengeId;
        ArrayList<String> challengeIds;
        String challengeId2;
        ArrayList<String> challengeIds2;
        String challengeId3;
        ArrayList<String> challengeIds3;
        C086M response = (C086M) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        RecordServiceImpl recordServiceImpl = (RecordServiceImpl) aLambdaS89S0400000_9.l3;
        final Context context = (Context) aLambdaS89S0400000_9.l1;
        RecordConfig recordConfig = (RecordConfig) aLambdaS89S0400000_9.l0;
        StickerDownloadConfig stickerDownloadConfig = (StickerDownloadConfig) aLambdaS89S0400000_9.l2;
        recordServiceImpl.getClass();
        if (response.LIZLLL().isEmpty()) {
            Function1<Integer, Unit> onFail = stickerDownloadConfig.getOnFail();
            if (onFail != null) {
                onFail.invoke(-4);
            }
        } else {
            int i = 0;
            recordServiceImpl.LIZ.LJI(null, false);
            if (!Intrinsics.areEqual(recordConfig.getReuseForMvChallenge(), Boolean.TRUE)) {
                C701580RXd.LIZ = null;
            }
            Integer type = stickerDownloadConfig.getType();
            if (type != null && 14 == type.intValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Intent intentBasicIntent = recordServiceImpl.basicIntent(recordConfig);
                final com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem templateResponseItemLIZ = response.LIZLLL().get(0).LIZ();
                if (templateResponseItemLIZ != null) {
                    if (!TextUtils.isEmpty(templateResponseItemLIZ.getTemplateUrl()) && !TextUtils.isEmpty(templateResponseItemLIZ.getExtra())) {
                        if (recordConfig.getMvTemplateStyleType() != 1 && recordConfig.getMvTemplateStyleType() != -1) {
                            NewMvItem newMvItem$default = com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem.toNewMvItem$default(templateResponseItemLIZ, 0, null, 3, null);
                            ArrayList<String> challengeIds4 = newMvItem$default.getChallengeIds();
                            if ((challengeIds4 == null || challengeIds4.isEmpty()) && (challengeId3 = recordConfig.getChallengeId()) != null && !StringsKt__StringsKt.isBlank(challengeId3) && (challengeIds3 = newMvItem$default.getChallengeIds()) != null) {
                                String challengeId4 = recordConfig.getChallengeId();
                                Intrinsics.checkNotNull(challengeId4);
                                challengeIds3.add(challengeId4);
                            }
                            ArrayList<String> challengeIds5 = newMvItem$default.getChallengeIds();
                            if ((challengeIds5 == null || challengeIds5.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(recordConfig.getChallengeIds())) {
                                String challengeIds6 = recordConfig.getChallengeIds();
                                Intrinsics.checkNotNull(challengeIds6);
                                String[] strArr = (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(challengeIds6, 0).toArray(new String[0]);
                                int length = strArr.length;
                                while (i < length) {
                                    String str = strArr[i];
                                    ArrayList<String> challengeIds7 = newMvItem$default.getChallengeIds();
                                    if (challengeIds7 != null) {
                                        challengeIds7.add(str);
                                    }
                                    i++;
                                }
                            }
                            Bundle extras = intentBasicIntent.getExtras();
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            MvChooseMediaEntranceService.LIZLLL(context, newMvItem$default, extras);
                        } else {
                            final Bundle extras2 = intentBasicIntent.getExtras();
                            if (extras2 == null) {
                                extras2 = new Bundle();
                            }
                            ArrayList<String> challengeIds8 = templateResponseItemLIZ.getChallengeIds();
                            if ((challengeIds8 == null || challengeIds8.isEmpty()) && (challengeId2 = recordConfig.getChallengeId()) != null && !StringsKt__StringsKt.isBlank(challengeId2) && (challengeIds2 = templateResponseItemLIZ.getChallengeIds()) != null) {
                                String challengeId5 = recordConfig.getChallengeId();
                                Intrinsics.checkNotNull(challengeId5);
                                challengeIds2.add(challengeId5);
                            }
                            ArrayList<String> challengeIds9 = templateResponseItemLIZ.getChallengeIds();
                            if ((challengeIds9 == null || challengeIds9.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(recordConfig.getChallengeIds())) {
                                String challengeIds10 = recordConfig.getChallengeIds();
                                Intrinsics.checkNotNull(challengeIds10);
                                String[] strArr2 = (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(challengeIds10, 0).toArray(new String[0]);
                                int length2 = strArr2.length;
                                while (i < length2) {
                                    String str2 = strArr2[i];
                                    ArrayList<String> challengeIds11 = templateResponseItemLIZ.getChallengeIds();
                                    if (challengeIds11 != null) {
                                        challengeIds11.add(str2);
                                    }
                                    i++;
                                }
                            }
                            int enterFromType = stickerDownloadConfig.getEnterFromType();
                            final Integer templateSource = stickerDownloadConfig.getTemplateSource();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intent intent = new Intent();
                            intent.putExtras(extras2);
                            C0TRM.LJIIIIZZ(intent);
                            Parcelable parcelableCreateShortVideoContextFromIntent = C2268221DjV.LIZ().LJIILLIIL().createShortVideoContextFromIntent(intent);
                            Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
                            final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableCreateShortVideoContextFromIntent;
                            shortVideoContext.e6 = "feed_mv_detail";
                            MvChooseMediaEntranceService.LIZIZ(shortVideoContext, "");
                            if (enterFromType == 10004) {
                                ((MvApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", MvApi.class, 1204, null)).addLvCounter(templateResponseItemLIZ.getId()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C423120Gbj>() { // from class: X.0G2D
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(C423120Gbj t2) {
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                    }
                                });
                            }
                            C434060GtN.LIZ(context, new InterfaceC433860Gt3() { // from class: X.0GrI
                                @Override // X.InterfaceC433860Gt3
                                public final void LIZ() {
                                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, context.getApplicationContext());
                                }

                                @Override // X.InterfaceC433860Gt3
                                public final void LIZIZ() {
                                    int iIntValue;
                                    Object validTopActivity = context;
                                    if (!(validTopActivity instanceof Activity)) {
                                        try {
                                            validTopActivity = ActivityStack.getValidTopActivity();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.MvChooseMediaEntranceService$startChooseMediaActivity$2", "onAllow", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                    if (validTopActivity instanceof Activity) {
                                        com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem templateResponseItem = templateResponseItemLIZ;
                                        Integer num = templateSource;
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 1;
                                        }
                                        NewMvItem newMvItem$default2 = com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem.toNewMvItem$default(templateResponseItem, iIntValue, null, 2, null);
                                        Bundle bundleLIZ = MvChooseMediaEntranceService.LIZ(extras2);
                                        bundleLIZ.putStringArrayList("Key_challenge_id", templateResponseItemLIZ.getChallengeIds());
                                        newMvItem$default2.setLokiId(bundleLIZ.getString("Key_mv_loki_id"));
                                        C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
                                        if (NLETemplateKt.LIZ(newMvItem$default2.getCutsameDataItem(), newMvItem$default2.getId())) {
                                            CutSameThemeUtils.LJI(CutSameThemeUtils.LIZ, (Activity) validTopActivity, newMvItem$default2, shortVideoContext, bundleLIZ, new BinderC756990Tfy(newMvItem$default2, shortVideoContext));
                                        } else {
                                            CutSameThemeUtils.LJFF(CutSameThemeUtils.LIZ, (Activity) validTopActivity, newMvItem$default2, shortVideoContext, bundleLIZ, new BinderC756990Tfy(newMvItem$default2, shortVideoContext));
                                        }
                                    }
                                }
                            });
                        }
                    } else {
                        Function1<Integer, Unit> onFail2 = stickerDownloadConfig.getOnFail();
                        if (onFail2 != null) {
                            onFail2.invoke(-5);
                        }
                    }
                }
            } else {
                MvEffect mvEffectLIZIZ = response.LIZLLL().get(0).LIZIZ();
                if (mvEffectLIZIZ != null && (listLIZJ = response.LIZLLL().get(0).LIZJ()) != null) {
                    NewMvItem newMvItemLIZJ = C424720GeJ.LIZJ(mvEffectLIZIZ, listLIZJ);
                    ArrayList<String> challengeIds12 = newMvItemLIZJ.getChallengeIds();
                    if ((challengeIds12 == null || challengeIds12.isEmpty()) && (challengeId = recordConfig.getChallengeId()) != null && !StringsKt__StringsKt.isBlank(challengeId) && (challengeIds = newMvItemLIZJ.getChallengeIds()) != null) {
                        String challengeId6 = recordConfig.getChallengeId();
                        Intrinsics.checkNotNull(challengeId6);
                        challengeIds.add(challengeId6);
                    }
                    ArrayList<String> challengeIds13 = newMvItemLIZJ.getChallengeIds();
                    if ((challengeIds13 == null || challengeIds13.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(recordConfig.getChallengeIds())) {
                        String challengeIds14 = recordConfig.getChallengeIds();
                        Intrinsics.checkNotNull(challengeIds14);
                        String[] strArr3 = (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(challengeIds14, 0).toArray(new String[0]);
                        int length3 = strArr3.length;
                        while (i < length3) {
                            String str3 = strArr3[i];
                            ArrayList<String> challengeIds15 = newMvItemLIZJ.getChallengeIds();
                            if (challengeIds15 != null) {
                                challengeIds15.add(str3);
                            }
                            i++;
                        }
                    }
                    Bundle extras3 = recordServiceImpl.basicIntent(recordConfig).getExtras();
                    if (extras3 == null) {
                        extras3 = new Bundle();
                    }
                    MvChooseMediaEntranceService.LIZLLL(context, newMvItemLIZJ, extras3);
                }
            }
            Function0<Unit> onSuccess = stickerDownloadConfig.getOnSuccess();
            if (onSuccess != null) {
                onSuccess.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(LivePhotoDraftModel livePhotoDraftModel, LivePhotoDraftModel livePhotoDraftModel2, Effect effect, Disposable disposable, SingleEmitter<C429090GlM> singleEmitter) {
        super(1);
        this.$t = singleEmitter;
        this.l2 = livePhotoDraftModel;
        this.l0 = livePhotoDraftModel2;
        this.l3 = effect;
        this.l1 = disposable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(Context context, Context context2, RedPacketInfo redPacketInfo, Function2<? super String, ? super Boolean, Unit> function2, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = context;
        this.l3 = context2;
        this.l2 = redPacketInfo;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, ALSComponentFirstFrameMonitor$MonitorScene aLSComponentFirstFrameMonitor$MonitorScene, Function0 function0, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = aLSComponentFirstFrameMonitor$MonitorScene;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(Activity activity, AigcMedia aigcMedia, EditPageSlideEffectMobModel editPageSlideEffectMobModel, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l3 = aigcMedia;
        this.l2 = editPageSlideEffectMobModel;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, ArrayList<MediaModel> arrayList, ImagePublishChosenResultImpl imagePublishChosenResultImpl, Intent intent) {
        super(1);
        this.$t = intent;
        this.l2 = shortVideoContext;
        this.l1 = shortVideoContext2;
        this.l3 = arrayList;
        this.l0 = imagePublishChosenResultImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS89S0400000_9(AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo, EditPageSlideEffectMobModel editPageSlideEffectMobModel, AICreationTaskInfo aICreationTaskInfo, C0GJ3 c0gj3, int i) {
        super(1);
        this.$t = i;
        this.l2 = aIGenerationLivePhotoInfo;
        this.l1 = editPageSlideEffectMobModel;
        this.l3 = aICreationTaskInfo;
        this.l0 = c0gj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(Activity activity, Activity activity2, Bundle bundle, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = activity;
        this.l1 = activity2;
        this.l3 = bundle;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS89S0400000_9(List list, List<InfiniPackLivePhotoData> list2, Disposable disposable, SingleEmitter<C429090GlM> singleEmitter, Effect effect) {
        super(1);
        this.$t = effect;
        this.l2 = list;
        this.l3 = list2;
        this.l1 = disposable;
        this.l0 = singleEmitter;
    }
}
