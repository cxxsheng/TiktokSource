package kotlin.jvm.internal;

import X.AnonymousClass1477;
import X.C0GCS;
import X.C0GF1;
import X.C0GFX;
import X.C0GK2;
import X.C0GM1;
import X.C0GNG;
import X.C0GUX;
import X.C0GXR;
import X.C0GXV;
import X.C405450FoK;
import X.C406080FpL;
import X.C414190G5u;
import X.C414200G5v;
import X.C414210G5w;
import X.C421740GYv;
import X.C423120Gbj;
import X.C425670Gfq;
import X.C433100Grp;
import X.C500380Jd3;
import X.C723090SHw;
import X.InterfaceC383470Ety;
import X.InterfaceC410620Fwf;
import X.InterfaceC705870Rfi;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.album.preview.PreviewRootScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.VisionSearchAwemeModel;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsSearchLiveMix;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsSearchVideoMix;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager$requestAlbumData$1$1$1;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.playlet.model.InValidList;
import com.ss.android.ugc.aweme.playlet.model.RelatedItemTagInfo;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog$initView$1$1;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$1$2$1;
import com.ss.android.ugc.aweme.shortvideo.edit.draft.DraftBizKtKt$saveDraft$1$1$3$1;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$1$1;
import com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$2$1;
import com.ss.android.ugc.aweme.shortvideo.ui.DraftFuncKt$saveDraft$1$1$3$1;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.internals.categorical.HotEffectLocalCache;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.CollectionDelegate;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCCommonEditorNode;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniAudioPlayComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.action.CutSameEnterAlbumActionForNLE;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public class ALambdaS80S0110000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(C0GNG c0gng, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gng;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(C0GUX c0gux, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gux;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(Context context, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(PreviewRootScene previewRootScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = previewRootScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(VisionSearchAwemeModel visionSearchAwemeModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = visionSearchAwemeModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordInspireBottomPresenterLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(SeriesPocketDialog seriesPocketDialog, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = seriesPocketDialog;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = unifyAIGCEditLoadingUIComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(CutSameEnterAlbumActionForNLE cutSameEnterAlbumActionForNLE, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = cutSameEnterAlbumActionForNLE;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(Continuation continuation, Continuation<? super Boolean> continuation2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = continuation;
        this.z1 = continuation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(boolean z, boolean z2, LiveDataWrapper<CategoryEffectModel> liveDataWrapper) {
        super(1);
        this.$t = liveDataWrapper;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(boolean z, AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = aIGCUgcFusionToolsUIScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(boolean z, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = unifyAIGCEditLoadingUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(boolean z, AIGCCommonEditorNode aIGCCommonEditorNode, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = aIGCCommonEditorNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(boolean z, boolean z2, List<AigcRefImageResource> list) {
        super(1);
        this.$t = list;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(boolean z, boolean z2, Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> map) {
        super(1);
        this.$t = map;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(boolean z, boolean z2, Function1<? super AwemeDraft, Unit> function1) {
        super(1);
        this.$t = function1;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(boolean z, boolean z2, Function3<? super C0GFX, ? super List<C0GFX>, ? super Boolean, Unit> function3) {
        super(1);
        this.$t = function3;
        this.z1 = z;
        this.l0 = z2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecordInspireBottomPresenterLogic) aLambdaS80S0110000_9.l0).LJIILJJIL(aLambdaS80S0110000_9.z1);
        ((RecordInspireBottomPresenterLogic) aLambdaS80S0110000_9.l0).LJIIL(aLambdaS80S0110000_9.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ICloudAlbumService iCloudAlbumServiceCloudAlbumService = execute.cloudAlbumService();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CloudAlbumManager$requestAlbumData$1$1$1(iCloudAlbumServiceCloudAlbumService, aLambdaS80S0110000_9.z1, (Function3) aLambdaS80S0110000_9.l0, null), 3, null);
        return iCloudAlbumServiceCloudAlbumService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(aLambdaS80S0110000_9.z1);
        visibleSave.setOnPreSave(new DraftBizKtKt$saveDraft$1$1$1$1((Function1) aLambdaS80S0110000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(aLambdaS80S0110000_9.z1);
        invisibleSave.setOnPreSave(new DraftBizKtKt$saveDraft$1$1$2$1((Function1) aLambdaS80S0110000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(aLambdaS80S0110000_9.z1);
        save.setOnPreSave(new DraftBizKtKt$saveDraft$1$1$3$1((Function1) aLambdaS80S0110000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        VisibleSaveRequest visibleSave = (VisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(visibleSave, "$this$visibleSave");
        visibleSave.setNotify(aLambdaS80S0110000_9.z1);
        visibleSave.setOnPreSave(new DraftFuncKt$saveDraft$1$1$1$1((Function1) aLambdaS80S0110000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        InvisibleSaveRequest invisibleSave = (InvisibleSaveRequest) obj;
        Intrinsics.checkNotNullParameter(invisibleSave, "$this$invisibleSave");
        invisibleSave.setNotify(aLambdaS80S0110000_9.z1);
        invisibleSave.setOnPreSave(new DraftFuncKt$saveDraft$1$1$2$1((Function1) aLambdaS80S0110000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(aLambdaS80S0110000_9.z1);
        save.setOnPreSave(new DraftFuncKt$saveDraft$1$1$3$1((Function1) aLambdaS80S0110000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CollectionDelegate collectionDelegate = (CollectionDelegate) aLambdaS80S0110000_9.l0;
        collectionDelegate.LJIIIIZZ = true;
        if (!zBooleanValue) {
            collectionDelegate.LIZ(!aLambdaS80S0110000_9.z1);
        } else {
            collectionDelegate.LJIIIZ = aLambdaS80S0110000_9.z1;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        ((RecordInspireBottomPresenterLogic) aLambdaS80S0110000_9.l0).LJIILJJIL(aLambdaS80S0110000_9.z1);
        ((RecordInspireBottomPresenterLogic) aLambdaS80S0110000_9.l0).LJIIL(aLambdaS80S0110000_9.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepConcurrentEndAndReport);
        AIGCPerfMonitorParamProvidersKt.LIZIZ(stepConcurrentEndAndReport, (C0GNG) aLambdaS80S0110000_9.l0);
        if (aLambdaS80S0110000_9.z1) {
            stepConcurrentEndAndReport.param("status", 0);
        } else {
            stepConcurrentEndAndReport.param("status", 1);
            stepConcurrentEndAndReport.param("error_code", -100017);
            stepConcurrentEndAndReport.param("error_msg", "download error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepConcurrentEndAndReport);
        AIGCPerfMonitorParamProvidersKt.LIZIZ(stepConcurrentEndAndReport, (C0GNG) aLambdaS80S0110000_9.l0);
        if (aLambdaS80S0110000_9.z1) {
            stepConcurrentEndAndReport.param("status", 0);
        } else {
            stepConcurrentEndAndReport.param("status", 1);
            stepConcurrentEndAndReport.param("error_code", -100017);
            stepConcurrentEndAndReport.param("error_msg", "download error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        C0GK2 stepConcurrentEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepConcurrentEndAndReport, "$this$stepConcurrentEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepConcurrentEndAndReport);
        AIGCPerfMonitorParamProvidersKt.LIZIZ(stepConcurrentEndAndReport, (C0GNG) aLambdaS80S0110000_9.l0);
        if (aLambdaS80S0110000_9.z1) {
            stepConcurrentEndAndReport.param("status", 0);
        } else {
            stepConcurrentEndAndReport.param("status", 1);
            stepConcurrentEndAndReport.param("error_code", -100017);
            stepConcurrentEndAndReport.param("error_msg", "download error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryInstallTeenPlugin onTimeout isInstallAfter = ");
        sb.append(zBooleanValue);
        C405450FoK.LIZ(6, "TeenPluginUtils", StringBuilderCache.release(sb));
        Function3 function3 = (Function3) aLambdaS80S0110000_9.l0;
        if (function3 != null) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            if (zBooleanValue) {
                i = 0;
            } else {
                i = -19992221;
            }
            function3.invoke(boolValueOf, Integer.valueOf(i), Boolean.valueOf(!aLambdaS80S0110000_9.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        C423120Gbj it = (C423120Gbj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CollectionDelegate collectionDelegate = (CollectionDelegate) aLambdaS80S0110000_9.l0;
        collectionDelegate.LJIIIZ = aLambdaS80S0110000_9.z1;
        collectionDelegate.LJIIIIZZ = true;
        C433100Grp.LIZ(collectionDelegate.LJIIJ.getId(), aLambdaS80S0110000_9.z1);
        EventBus.getDefault().post(new TemplateCollectEvent(aLambdaS80S0110000_9.z1, ((CollectionDelegate) aLambdaS80S0110000_9.l0).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CollectionDelegate) aLambdaS80S0110000_9.l0).LIZ(!aLambdaS80S0110000_9.z1);
        C433100Grp.LIZ(((CollectionDelegate) aLambdaS80S0110000_9.l0).LJIIJ.getId(), !aLambdaS80S0110000_9.z1);
        ((CollectionDelegate) aLambdaS80S0110000_9.l0).LJIIIIZZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((DraftBoxFragment) aLambdaS80S0110000_9.l0).getEnterFrom());
        if (aLambdaS80S0110000_9.z1) {
            str = "select";
        } else {
            str = "unselect";
        }
        creativeMobEvent.appendParam("to_status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        C723090SHw musicInfo;
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniAudioPlayComponent infiniAudioPlayComponent = (InfiniAudioPlayComponent) it;
        if (aLambdaS80S0110000_9.z1) {
            infiniAudioPlayComponent.resumeMusic();
            InterfaceC756950Tfu interfaceC756950TfuVd0 = ((UnifyAIGCEditLoadingUIComponent) aLambdaS80S0110000_9.l0).vd0();
            if (interfaceC756950TfuVd0 != null && (musicInfo = interfaceC756950TfuVd0.getMusicInfo()) != null) {
                infiniAudioPlayComponent.Rq0(musicInfo, true);
            }
        } else {
            infiniAudioPlayComponent.pauseMusic();
            infiniAudioPlayComponent.Rq0(null, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        EffectCategoryModel categoryModel = (EffectCategoryModel) obj;
        Intrinsics.checkNotNullParameter(categoryModel, "$this$categoryModel");
        categoryModel.setId(ProfileManager.VERSION);
        categoryModel.setKey("sticker_category:favorite");
        String string = ((Context) aLambdaS80S0110000_9.l0).getString(R.string.__res_0x7f11861a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        categoryModel.setName(string);
        if (aLambdaS80S0110000_9.z1) {
            C406080FpL.LIZIZ(categoryModel, AFLambdaS362S0000000_9.get$arr$(621));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS80S0110000_9 r2, java.lang.Object r3) {
        /*
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r3 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r3
            java.lang.Object r1 = r2.l0
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel r1 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel) r1
            r0 = 0
            r1.d = r0
            boolean r0 = r2.z1
            if (r0 == 0) goto L35
            T r0 = r1.mData
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedsResponse) r0
            if (r0 == 0) goto L1c
            java.util.List r0 = r0.getList()
            if (r0 == 0) goto L1c
            r0.clear()
        L1c:
            r1 = 0
            if (r3 == 0) goto L2b
            java.util.List r0 = r3.getList()
            if (r0 == 0) goto L2b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L35
        L2b:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel) r0
            r0.LJIILIIL(r1)
        L32:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            java.lang.Object r0 = r2.l0
            com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel r0 = (com.ss.android.ugc.aweme.familiar.inspire.InspireFeedModel) r0
            r0.handleData(r3)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS80S0110000_9.invoke$6(kotlin.jvm.internal.ALambdaS80S0110000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        int errorCode;
        int size;
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepEndAndReport);
        int size2 = 0;
        if (aLambdaS80S0110000_9.z1) {
            errorCode = new UploadTaskException.DownloadException(null).getErrorCode();
        } else {
            errorCode = 0;
        }
        stepEndAndReport.param("error_code", errorCode);
        stepEndAndReport.param("status", aLambdaS80S0110000_9.z1 ? 1 : 0);
        List list = (List) ((Map) aLambdaS80S0110000_9.l0).get(AIGCResourceMapKey.IMAGES);
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        stepEndAndReport.param("pic_cnt", size);
        List list2 = (List) ((Map) aLambdaS80S0110000_9.l0).get(AIGCResourceMapKey.VIDEOS);
        if (list2 != null) {
            size2 = list2.size();
        }
        stepEndAndReport.param("video_cnt", size2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        int errorCode;
        int size;
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepEndAndReport);
        int size2 = 0;
        if (aLambdaS80S0110000_9.z1) {
            errorCode = new UploadTaskException.DownloadException(null).getErrorCode();
        } else {
            errorCode = 0;
        }
        stepEndAndReport.param("error_code", errorCode);
        stepEndAndReport.param("status", aLambdaS80S0110000_9.z1 ? 1 : 0);
        List list = (List) ((Map) aLambdaS80S0110000_9.l0).get(AIGCResourceMapKey.IMAGES);
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        stepEndAndReport.param("pic_cnt", size);
        List list2 = (List) ((Map) aLambdaS80S0110000_9.l0).get(AIGCResourceMapKey.VIDEOS);
        if (list2 != null) {
            size2 = list2.size();
        }
        stepEndAndReport.param("video_cnt", size2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        final List list = (List) obj;
        if (!(list instanceof InValidList)) {
            if (!((SeriesPocketDialog) aLambdaS80S0110000_9.l0).isAdded()) {
                final SeriesPocketDialog seriesPocketDialog = (SeriesPocketDialog) aLambdaS80S0110000_9.l0;
                final boolean z = aLambdaS80S0110000_9.z1;
                seriesPocketDialog.pendingAddRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog$initView$1$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(seriesPocketDialog), null, null, new AnonymousClass1(seriesPocketDialog, list, z, null), 3, null);
                    }

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog$initView$1$2$1", f = "SeriesPocketDialog.kt", i = {}, l = {304}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog$initView$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        public final /* synthetic */ List<RelatedItemTagInfo> $it;
                        public final /* synthetic */ boolean $needHideMoreSeries;
                        public int label;
                        public final /* synthetic */ SeriesPocketDialog this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(SeriesPocketDialog seriesPocketDialog, List<RelatedItemTagInfo> list, boolean z, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.this$0 = seriesPocketDialog;
                            this.$it = list;
                            this.$needHideMoreSeries = z;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.this$0, this.$it, this.$needHideMoreSeries, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i != 0) {
                                if (i == 1) {
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } else {
                                ResultKt.throwOnFailure(obj);
                                SeriesPocketDialog seriesPocketDialog = this.this$0;
                                List<RelatedItemTagInfo> list = this.$it;
                                boolean z = this.$needHideMoreSeries;
                                this.label = 1;
                                if (seriesPocketDialog.initPager(list, z, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.this$0.pagerLanding();
                            return Unit.INSTANCE;
                        }
                    }
                };
                seriesPocketDialog.getViewModel().G.observe(((SeriesPocketDialog) aLambdaS80S0110000_9.l0).getPocketActivity(), new C421740GYv(new ALambdaS893S0100000_9((SeriesPocketDialog) aLambdaS80S0110000_9.l0, 261)));
            } else {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((SeriesPocketDialog) aLambdaS80S0110000_9.l0), null, null, new SeriesPocketDialog$initView$1$1((SeriesPocketDialog) aLambdaS80S0110000_9.l0, list, aLambdaS80S0110000_9.z1, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = null;
        int i = 8;
        if (aLambdaS80S0110000_9.z1) {
            View view2 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).f12242m;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
            } else {
                view = view2;
            }
            if (((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).LLJJL()) {
                i = 0;
            }
            view.setVisibility(i);
        } else {
            View view3 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).f12242m;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                view3 = null;
            }
            view3.setVisibility(8);
            View view4 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).c;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsTitle");
                view4 = null;
            }
            view4.setVisibility(8);
            TextView textView = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
            } else {
                view = textView;
            }
            view.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        String str;
        String str2;
        EditReportModel editReportModel;
        String shootWay;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((PreviewRootScene) aLambdaS80S0110000_9.l0).D;
        String str3 = "";
        if (shortVideoContext == null || (str = shortVideoContext.F) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        ShortVideoContext shortVideoContext2 = ((PreviewRootScene) aLambdaS80S0110000_9.l0).D;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null && (shootWay = editReportModel.getShootWay()) != null) {
            str3 = shootWay;
        }
        creativeMobEvent.appendParam("shoot_way", str3);
        if (aLambdaS80S0110000_9.z1) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = UGCMonitor.TYPE_PHOTO;
        }
        creativeMobEvent.appendParam("material_type", str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        int size;
        List<Effect> effects;
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("use_local_cache", aLambdaS80S0110000_9.z1 ? 1 : 0);
        if (aLambdaS80S0110000_9.z1) {
            CategoryEffectModel categoryEffectModel = (CategoryEffectModel) ((LiveDataWrapper) aLambdaS80S0110000_9.l0).LIZ;
            if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null) {
                size = effects.size();
            } else {
                size = 0;
            }
            monitor.param("cache_size_all", size);
            HotEffectLocalCache hotEffectLocalCache = HotEffectLocalCache.LIZ;
            C0GCS c0gcs = HotEffectLocalCache.LJI;
            if (c0gcs != null) {
                monitor.param("cache_size_effect_and_cover", c0gcs.LIZ);
                monitor.param("cache_size_only_cover", c0gcs.LIZIZ);
                monitor.param("cache_size_only_effect", c0gcs.LIZJ);
                monitor.param("cache_size_no_data", c0gcs.LIZLLL);
            }
            HotEffectLocalCache.LJI = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        List<? extends Aweme> list = (List) obj;
        try {
            ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).a = aLambdaS80S0110000_9.z1;
            Intrinsics.checkNotNull(list);
            List<Aweme> listReversed = CollectionsKt___CollectionsKt.reversed(list);
            ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).LJJLL(list);
            for (Aweme aweme : listReversed) {
                if (!((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).c.contains(aweme)) {
                    ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).c.add(0, aweme);
                }
            }
            List<InterfaceC410620Fwf> list2 = ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mNotifyListeners;
            if (list2 != null) {
                Iterator<InterfaceC410620Fwf> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
            }
            ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mIsLoading = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.vis6.VisionSearchAwemeModel$loadLatestList$1$onSuccess$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        Integer numValueOf;
        String str;
        AIGCStickerModel aigcStickerModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS80S0110000_9.l0).LJJIII());
        creativeMobEvent.appendParam("prop_list", ((AwemeDraft) aLambdaS80S0110000_9.l0).LLFFF());
        Set<String> set = DraftBoxMob.LIZ;
        AwemeDraftModel awemeDraftModelLJJIJ = ((AwemeDraft) aLambdaS80S0110000_9.l0).LJJIJ();
        if (awemeDraftModelLJJIJ != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null) {
            numValueOf = Integer.valueOf(aigcStickerModel.getTaskStatus());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("status", DraftBoxMob.LIZ(numValueOf));
        if (aLambdaS80S0110000_9.z1) {
            str = "album_panel";
        } else {
            str = "";
        }
        creativeMobEvent.appendParam("enter_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        InterfaceC383470Ety it = (InterfaceC383470Ety) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (EnableEditKitAudio.LIZ()) {
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS80S0110000_9.l0;
            if (unifyAIGCEditLoadingUIComponent.c.LIZLLL(AudioPlayComponent.class)) {
                unifyAIGCEditLoadingUIComponent.whenReadyOrThrowInternal(unifyAIGCEditLoadingUIComponent.c, AudioPlayComponent.class, new ALambdaS87S0110000_17(aLambdaS80S0110000_9.z1, (UnifyAIGCEditLoadingUIComponent) aLambdaS80S0110000_9.l0, 16));
            }
        } else {
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent2 = (UnifyAIGCEditLoadingUIComponent) aLambdaS80S0110000_9.l0;
            if (unifyAIGCEditLoadingUIComponent2.c.LIZLLL(InfiniAudioPlayComponent.class)) {
                unifyAIGCEditLoadingUIComponent2.whenReadyOrThrowInternal(unifyAIGCEditLoadingUIComponent2.c, InfiniAudioPlayComponent.class, new ALambdaS80S0110000_9(aLambdaS80S0110000_9.z1, (UnifyAIGCEditLoadingUIComponent) aLambdaS80S0110000_9.l0, 33));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isEmpty()) {
            Continuation continuation = (Continuation) aLambdaS80S0110000_9.l0;
            Boolean bool = Boolean.FALSE;
            Result.m1866constructorimpl(bool);
            continuation.resumeWith(bool);
        } else {
            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, String.valueOf(it.get(0)));
            if (!((C0GF1) it.get(0)).LIZLLL) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS57S0010000_9(aLambdaS80S0110000_9.z1, 1));
                Continuation continuation2 = (Continuation) aLambdaS80S0110000_9.l0;
                Boolean bool2 = Boolean.FALSE;
                Result.m1866constructorimpl(bool2);
                continuation2.resumeWith(bool2);
            } else {
                Continuation continuation3 = (Continuation) aLambdaS80S0110000_9.l0;
                Boolean bool3 = Boolean.TRUE;
                Result.m1866constructorimpl(bool3);
                continuation3.resumeWith(bool3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS80S0110000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS80S0110000_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS80S0110000_9.l0));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS80S0110000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS80S0110000_9.l0).getEditReportModel().getEnterFrom());
        if (aLambdaS80S0110000_9.z1) {
            str = "auto";
        } else {
            str = "manual";
        }
        creativeMobEvent.appendParam("enter_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS80S0110000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS80S0110000_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS80S0110000_9.l0));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS80S0110000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS80S0110000_9.l0).getEditReportModel().getEnterFrom());
        if (aLambdaS80S0110000_9.z1) {
            str = "auto";
        } else {
            str = "manual";
        }
        creativeMobEvent.appendParam("enter_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((CreationData) aLambdaS80S0110000_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS80S0110000_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS80S0110000_9.l0));
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS80S0110000_9.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS80S0110000_9.l0).getEditReportModel().getEnterFrom());
        if (aLambdaS80S0110000_9.z1) {
            str = "auto";
        } else {
            str = "manual";
        }
        creativeMobEvent.appendParam("enter_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        List packList = (List) obj;
        Intrinsics.checkNotNullParameter(packList, "packList");
        if (aLambdaS80S0110000_9.z1) {
            int i = 0;
            for (Object obj2 : ((AIGCCommonEditorNode) aLambdaS80S0110000_9.l0).LIZLLL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AigcMedia aigcMedia = (AigcMedia) obj2;
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) packList.get(i);
                if (interfaceC741680SwN.getMode() == InfiniPackMode.SINGLE_VIDEO) {
                    interfaceC741680SwN.getData().setCoverUrl(aigcMedia.getCoverPath());
                }
                i = i2;
            }
            AIGCCommonEditorNode aIGCCommonEditorNode = (AIGCCommonEditorNode) aLambdaS80S0110000_9.l0;
            C0GM1 c0gm1 = (C0GM1) aIGCCommonEditorNode.LJIIJ.getValue(aIGCCommonEditorNode, AIGCCommonEditorNode.LJIIJJI[5]);
            if (c0gm1 != null) {
                c0gm1.Xj1();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        List<? extends Aweme> list = (List) obj;
        try {
            VisionSearchAwemeModel visionSearchAwemeModel = (VisionSearchAwemeModel) aLambdaS80S0110000_9.l0;
            visionSearchAwemeModel.a = aLambdaS80S0110000_9.z1;
            String searchId = visionSearchAwemeModel.b.getSearchId();
            Intrinsics.checkNotNullParameter(searchId, "<set-?>");
            visionSearchAwemeModel.d = searchId;
            VisionSearchAwemeModel visionSearchAwemeModel2 = (VisionSearchAwemeModel) aLambdaS80S0110000_9.l0;
            Intrinsics.checkNotNull(list);
            visionSearchAwemeModel2.LJJLL(list);
            for (Aweme aweme : list) {
                if (!((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).c.contains(aweme)) {
                    ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).c.add(aweme);
                }
            }
            List<InterfaceC410620Fwf> list2 = ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mNotifyListeners;
            if (list2 != null) {
                Iterator<InterfaceC410620Fwf> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
            }
            ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mIsLoading = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.vis6.VisionSearchAwemeModel$loadMoreList$1$onSuccess$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        Long lValueOf;
        String strMvTypeStr;
        String lokiId;
        String str;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NewMvItem newMvItem = ((CutSameEnterAlbumActionForNLE) aLambdaS80S0110000_9.l0).LIZIZ;
        String shootWay = null;
        if (newMvItem != null) {
            lValueOf = Long.valueOf(newMvItem.getId());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("mv_id", lValueOf);
        NewMvItem newMvItem2 = ((CutSameEnterAlbumActionForNLE) aLambdaS80S0110000_9.l0).LIZIZ;
        if (newMvItem2 != null) {
            strMvTypeStr = newMvItem2.mvTypeStr();
        } else {
            strMvTypeStr = null;
        }
        creativeMobEvent.appendParam("mv_type", strMvTypeStr);
        NewMvItem newMvItem3 = ((CutSameEnterAlbumActionForNLE) aLambdaS80S0110000_9.l0).LIZIZ;
        if (newMvItem3 != null) {
            lokiId = newMvItem3.getLokiId();
        } else {
            lokiId = null;
        }
        creativeMobEvent.appendParam("mv_loki_id", lokiId);
        ShortVideoContext shortVideoContext = ((CutSameEnterAlbumActionForNLE) aLambdaS80S0110000_9.l0).LIZJ;
        if (shortVideoContext != null) {
            str = shortVideoContext.F;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("creation_id", str);
        ShortVideoContext shortVideoContext2 = ((CutSameEnterAlbumActionForNLE) aLambdaS80S0110000_9.l0).LIZJ;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("template_valid", aLambdaS80S0110000_9.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        FlsSearchLiveMix flsSearchLiveMix = (FlsSearchLiveMix) obj;
        C414190G5u c414190G5u = (C414190G5u) aLambdaS80S0110000_9.l0;
        boolean z = aLambdaS80S0110000_9.z1;
        Intrinsics.checkNotNull(flsSearchLiveMix);
        c414190G5u.getClass();
        c414190G5u.f = flsSearchLiveMix.getCursor();
        c414190G5u.g = flsSearchLiveMix.LJJLIIIJLJLI();
        List<C414210G5w> items = flsSearchLiveMix.getItems();
        if (items != null) {
            if (z) {
                c414190G5u.h.clear();
            }
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme awemeLIZ = ((C414210G5w) it.next()).LIZ();
                if (awemeLIZ != null) {
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    if (AnonymousClass1477.LJIIJ(awemeLIZ) && (!awemeLIZ.isLive() || c414190G5u.LJIIZILJ(awemeLIZ))) {
                        c414190G5u.h.add(awemeLIZ);
                    }
                }
            }
        }
        c414190G5u.LJIIJJI(Boolean.FALSE, c414190G5u.h);
        List<InterfaceC410620Fwf> list = ((C414190G5u) aLambdaS80S0110000_9.l0).mNotifyListeners;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC410620Fwf) it2.next()).onSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        FlsSearchVideoMix flsSearchVideoMix = (FlsSearchVideoMix) obj;
        C414190G5u c414190G5u = (C414190G5u) aLambdaS80S0110000_9.l0;
        boolean z = aLambdaS80S0110000_9.z1;
        Intrinsics.checkNotNull(flsSearchVideoMix);
        c414190G5u.getClass();
        c414190G5u.f = flsSearchVideoMix.getCursor();
        c414190G5u.g = flsSearchVideoMix.LJJLIIIJLJLI();
        List<C414200G5v> items = flsSearchVideoMix.getItems();
        if (items != null) {
            if (z) {
                c414190G5u.h.clear();
            }
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                Aweme awemeLIZ = ((C414200G5v) it.next()).LIZ();
                if (awemeLIZ != null) {
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    if (AnonymousClass1477.LJIIJ(awemeLIZ) && (!awemeLIZ.isLive() || c414190G5u.LJIIZILJ(awemeLIZ))) {
                        c414190G5u.h.add(awemeLIZ);
                    }
                }
            }
        }
        c414190G5u.LJIIJJI(Boolean.FALSE, c414190G5u.h);
        List<InterfaceC410620Fwf> list = ((C414190G5u) aLambdaS80S0110000_9.l0).mNotifyListeners;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC410620Fwf) it2.next()).onSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        ViewOutlineProvider viewOutlineProvider;
        GradientDrawable gradientDrawable;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = (AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0;
        aIGCUgcFusionToolsUIScene.getClass();
        SceneExtensionsKt.LIZJ(aIGCUgcFusionToolsUIScene, new C0GXR(aIGCUgcFusionToolsUIScene));
        View view = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).g;
        C0GXV c0gxv = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
            view = null;
        }
        if (aLambdaS80S0110000_9.z1) {
            C0GXV c0gxv2 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).L;
            if (c0gxv2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                c0gxv2 = null;
            }
            viewOutlineProvider = c0gxv2.LIZJ.LIZJ.LIZIZ;
        } else {
            C0GXV c0gxv3 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).L;
            if (c0gxv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                c0gxv3 = null;
            }
            viewOutlineProvider = c0gxv3.LIZIZ.LIZJ.LIZIZ;
        }
        view.setOutlineProvider(viewOutlineProvider);
        View view2 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).g;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
            view2 = null;
        }
        if (aLambdaS80S0110000_9.z1) {
            C0GXV c0gxv4 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).L;
            if (c0gxv4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
            } else {
                c0gxv = c0gxv4;
            }
            gradientDrawable = c0gxv.LIZJ.LIZJ.LIZ;
        } else {
            C0GXV c0gxv5 = ((AIGCUgcFusionToolsUIScene) aLambdaS80S0110000_9.l0).L;
            if (c0gxv5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
            } else {
                c0gxv = c0gxv5;
            }
            gradientDrawable = c0gxv.LIZIZ.LIZJ.LIZ;
        }
        view2.setBackground(gradientDrawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        String strLJJJLL;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((C0GUX) aLambdaS80S0110000_9.l0).LIZIZ.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((C0GUX) aLambdaS80S0110000_9.l0).LIZIZ.getEditReportModel().getShootWay());
        BaseShortVideoContext shortVideoContext = ((C0GUX) aLambdaS80S0110000_9.l0).LIZIZ;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (shortVideoContext instanceof VideoPublishEditModel) {
            strLJJJLL = ((VideoPublishEditModel) shortVideoContext).getStickers();
        } else if (shortVideoContext instanceof CreationData) {
            strLJJJLL = CreationReviewerExtKt.LJJJLL((CreationData) shortVideoContext);
        } else {
            strLJJJLL = null;
        }
        creativeMobEvent.appendParam("prop_list", strLJJJLL);
        creativeMobEvent.appendParam("prop_selected_from", ((C0GUX) aLambdaS80S0110000_9.l0).LIZIZ.getPropSelectFrom());
        creativeMobEvent.appendParam("content_type", C425670Gfq.LIZIZ(((C0GUX) aLambdaS80S0110000_9.l0).LIZIZ));
        if (aLambdaS80S0110000_9.z1) {
            str = "succeed";
        } else {
            str = "failed";
        }
        creativeMobEvent.appendParam("status", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        AigcTypeMobEnum aigcTypeMobEnum;
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        int i = 0;
        if (aLambdaS80S0110000_9.z1) {
            AIGCCoreMobParams coreMobParams = setAIGCMobParams.getCoreMobParams();
            List list = (List) aLambdaS80S0110000_9.l0;
            if (coreMobParams.getAigcSource() == null) {
                coreMobParams.setAigcSource(AigcSourceMobEnum.DyUgc);
            }
            if (coreMobParams.getAigcType() == null) {
                if (list != null && !list.isEmpty()) {
                    aigcTypeMobEnum = AigcTypeMobEnum.AILoraUgcRef;
                } else {
                    aigcTypeMobEnum = AigcTypeMobEnum.AILoraUgc;
                }
                coreMobParams.setAigcType(aigcTypeMobEnum);
            }
            if (coreMobParams.getAigcScene() == null) {
                coreMobParams.setAigcScene(AigcSceneMobEnum.AIPortrait);
            }
        }
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        List list2 = (List) aLambdaS80S0110000_9.l0;
        if (list2 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
            Iterator it = list2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((AigcRefImageResource) it.next()).getType() == AigcRefImageResource.Type.Local && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        businessMobParams.setUploadMediaCnt(i);
        businessMobParams.setClientStartTime(System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS80S0110000_9 aLambdaS80S0110000_9, Object obj) {
        List<? extends Aweme> list = (List) obj;
        try {
            VisionSearchAwemeModel visionSearchAwemeModel = (VisionSearchAwemeModel) aLambdaS80S0110000_9.l0;
            visionSearchAwemeModel.a = aLambdaS80S0110000_9.z1;
            String searchId = visionSearchAwemeModel.b.getSearchId();
            Intrinsics.checkNotNullParameter(searchId, "<set-?>");
            visionSearchAwemeModel.d = searchId;
            VisionSearchAwemeModel visionSearchAwemeModel2 = (VisionSearchAwemeModel) aLambdaS80S0110000_9.l0;
            Intrinsics.checkNotNull(list);
            visionSearchAwemeModel2.LJJLL(list);
            if (!list.isEmpty()) {
                ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).c.clear();
                ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).c.addAll(list);
                List<InterfaceC410620Fwf> list2 = ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mNotifyListeners;
                if (list2 != null) {
                    Iterator<InterfaceC410620Fwf> it = list2.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
            } else {
                List<InterfaceC410620Fwf> list3 = ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mNotifyListeners;
                if (list3 != null) {
                    Iterator<InterfaceC410620Fwf> it2 = list3.iterator();
                    while (it2.hasNext()) {
                        it2.next().onFailed(new Exception());
                    }
                }
            }
            ((VisionSearchAwemeModel) aLambdaS80S0110000_9.l0).mIsLoading = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.vis6.VisionSearchAwemeModel$refreshList$1$onSuccess$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(CreationData creationData, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = aIGCUgcFusionToolsUIScene;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(C414190G5u c414190G5u, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c414190G5u;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(InspireFeedModel inspireFeedModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = inspireFeedModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(DraftBoxFragment draftBoxFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = draftBoxFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(CollectionDelegate collectionDelegate, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = collectionDelegate;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS80S0110000_9(Function3 function3, Function3<? super Boolean, ? super Integer, ? super Boolean, Unit> function32, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = function3;
        this.z1 = function32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0110000_9(AwemeDraft awemeDraft, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeDraft;
        this.z1 = z;
    }
}
