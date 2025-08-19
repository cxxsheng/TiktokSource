package kotlin.jvm.internal;

import X.C0A26;
import X.C0G4Z;
import X.C0GDR;
import X.C0GID;
import X.C0GK0;
import X.C0MHG;
import X.C0R93;
import X.C0SH7;
import X.C0U8H;
import X.C1301720jrz;
import X.C1394830mIA;
import X.C1776250wDM;
import X.C1FEY;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416630GFe;
import X.C416920GGh;
import X.C417440GIh;
import X.C417920GKd;
import X.C418110GKw;
import X.C418330GLs;
import X.C418540GMn;
import X.C418690GNc;
import X.C418760GNj;
import X.C418830GNq;
import X.C426490GhA;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680160QfL;
import X.C694510R5y;
import X.C699860RQn;
import X.C817760Vvn;
import X.InterfaceC417940GKf;
import X.InterfaceC418710GNe;
import X.InterfaceC419010GOi;
import X.InterfaceC716520Rwt;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.property.AiCreationFixLoadMusicConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.datapreview.PreviewDraftDataActivity;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.HistoryUnifyAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAILoraPostProcessComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AIGCRawImageListDownloadTask;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$cancelAITask$2$2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.ShootModel;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS138S1200000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(C426490GhA c426490GhA, Integer num, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c426490GhA;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity, AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity2, List<AICreationLoraImageCheckResult> list, String str) {
        super(0);
        this.$t = str;
        this.l2 = aICreationLoraUploadResultActivity;
        this.l1 = aICreationLoraUploadResultActivity2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(InfiniAICreationComponent2 infiniAICreationComponent2, AICreationTaskInfo aICreationTaskInfo, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniAICreationComponent2;
        this.l1 = aICreationTaskInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, C416630GFe c416630GFe, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = unifyAIGCEditLoadingUIComponent;
        this.l1 = c416630GFe;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Effect effect, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = unifyAIGCEditTaskLogicComponent;
        this.l1 = effect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, C416920GGh c416920GGh, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIGCEffectLoadingBusinessImpl;
        this.l1 = c416920GGh;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(String str, C0GDR c0gdr, ObjectContainer objectContainer, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c0gdr;
        this.l1 = objectContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(String str, String str2, PreviewDraftDataActivity previewDraftDataActivity, Function1<? super AwemeDraft, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = previewDraftDataActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(String str, ExceptionResult exceptionResult, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = exceptionResult;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(String str, String str2, ExceptionResult exceptionResult, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(String str, String str2, Function1<? super Effect, Unit> function1, Effect effect) {
        super(0);
        this.$t = effect;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(String str, String str2, Ref.ObjectRef<AwemeDraft> objectRef, Function1<? super AwemeDraft, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(Function3 function3, Function3<? super Boolean, ? super String, ? super Boolean, Unit> function32, String str, Boolean bool) {
        super(0);
        this.$t = bool;
        this.l1 = function3;
        this.s0 = function32;
        this.l2 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        ((AICreationLoraUploadResultActivity) aLambdaS138S1200000_9.l2).X3(aLambdaS138S1200000_9.s0, (List) aLambdaS138S1200000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        ((Function3) aLambdaS138S1200000_9.l1).invoke(Boolean.FALSE, aLambdaS138S1200000_9.s0, (Boolean) aLambdaS138S1200000_9.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        ((UnifyAIGCEditTaskLogicComponent) aLambdaS138S1200000_9.l2).E0("notice show");
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aLambdaS138S1200000_9.l2;
        Effect effect = (Effect) aLambdaS138S1200000_9.l1;
        String str = aLambdaS138S1200000_9.s0;
        unifyAIGCEditTaskLogicComponent.getClass();
        UnifyAIGCEditTaskLogicComponent.I0(effect, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        ((AIGCEffectLoadingBusinessImpl) aLambdaS138S1200000_9.l2).LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, aLambdaS138S1200000_9.s0, (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) aLambdaS138S1200000_9.l1, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2009));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        return new C0G4Z(aLambdaS138S1200000_9.s0, (C0GDR) aLambdaS138S1200000_9.l2, new ALambdaS840S0100000_9((ObjectContainer) aLambdaS138S1200000_9.l1, 217));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        ((VideoService) ((BdpAppContext) aLambdaS138S1200000_9.l1).getService(VideoService.class)).createPreloadVideoTask(1024 * ((JSONObject) aLambdaS138S1200000_9.l2).optLong("video_preload_kb_size", 500L), aLambdaS138S1200000_9.s0, null, null, null, null, null, null, AFLambdaS362S0000000_9.get$arr$(46), AFLambdaS422S0000000_9.get$arr$(3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect success ");
        sb.append(aLambdaS138S1200000_9.s0);
        C417920GKd.LIZ(StringBuilderCache.release(sb));
        ((Function1) aLambdaS138S1200000_9.l2).invoke((Effect) aLambdaS138S1200000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        String msg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect failed ");
        sb.append(aLambdaS138S1200000_9.s0);
        sb.append(" error: ");
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS138S1200000_9.l1;
        if (exceptionResult != null) {
            msg = exceptionResult.getMsg();
        } else {
            msg = null;
        }
        sb.append(msg);
        C417920GKd.LIZ(StringBuilderCache.release(sb));
        ((Function0) aLambdaS138S1200000_9.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        String msg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect failed ");
        sb.append(aLambdaS138S1200000_9.s0);
        sb.append(" error: ");
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS138S1200000_9.l1;
        if (exceptionResult != null) {
            msg = exceptionResult.getMsg();
        } else {
            msg = null;
        }
        sb.append(msg);
        C417920GKd.LIZ(StringBuilderCache.release(sb));
        ((Function0) aLambdaS138S1200000_9.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        String str;
        C0GID c0gid;
        AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl = (AIGCEffectLoadingBusinessImpl) aLambdaS138S1200000_9.l2;
        AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_ERROR;
        C416920GGh c416920GGh = (C416920GGh) aLambdaS138S1200000_9.l1;
        if (c416920GGh == null || (c0gid = c416920GGh.LIZJ) == null || (str = c0gid.LIZ) == null) {
            str = aLambdaS138S1200000_9.s0;
        }
        aIGCEffectLoadingBusinessImpl.LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, aIGCLoadingEnum, str, (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, c416920GGh, 1529));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        AIGCRawImageListDownloadTask aIGCRawImageListDownloadTask = (AIGCRawImageListDownloadTask) aLambdaS138S1200000_9.l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS138S1200000_9.s0);
        sb.append("aigc_raw_image.png");
        String strRelease = StringBuilderCache.release(sb);
        C0R93 c0r93 = (C0R93) aLambdaS138S1200000_9.l1;
        aIGCRawImageListDownloadTask.c.LIZ.invoke(0, strRelease, null);
        c0r93.LIZIZ(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        C0GK0 c0gk0D0 = ((InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l2).D0();
        if (c0gk0D0 != null) {
            c0gk0D0.ai1(new ALambdaS482S0200000_9((InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l2, (InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l1, (Function0<Unit>) 248), aLambdaS138S1200000_9.s0, new ALambdaS840S0100000_9((Function0) aLambdaS138S1200000_9.l1, (Function0<? extends ArrayList<C0A26>>) 480));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        Context context = ((C426490GhA) aLambdaS138S1200000_9.l1).LIZJ.get();
        if (context != null) {
            String str = aLambdaS138S1200000_9.s0;
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = str;
            CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
        }
        Integer num = (Integer) aLambdaS138S1200000_9.l2;
        if (num != null && num.intValue() == -1) {
            DraftServiceOld.LIZ.LIZJ(((C426490GhA) aLambdaS138S1200000_9.l1).LIZ, "delete_aigc_auto", true, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        String str = aLambdaS138S1200000_9.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkImages: failed to download effect, e = ");
        sb.append((ExceptionResult) aLambdaS138S1200000_9.l2);
        C1G59.LJII(c418110GKw, str, StringBuilderCache.release(sb));
        Activity activity = (Activity) aLambdaS138S1200000_9.l1;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((Activity) aLambdaS138S1200000_9.l1).getString(R.string.__res_0x7f110425);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        CreationReviewerExtKt.e0(((InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l2).getCreationData(), AFLambdaS362S0000000_9.get$arr$(544));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniAILivePhotoComponent$cancelAITask$2$2((InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l2, null), 3, null);
        C0GK0 c0gk0D0 = ((InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l2).D0();
        if (c0gk0D0 != null) {
            String str = aLambdaS138S1200000_9.s0;
            C417440GIh c417440GIh = AigcClickType.Companion;
            c0gk0D0.Y60(str, null);
        }
        Function0 function0 = (Function0) aLambdaS138S1200000_9.l1;
        if (function0 != null) {
            function0.invoke();
        }
        ((InfiniAILivePhotoComponent) aLambdaS138S1200000_9.l2).t0(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        if (!TextUtils.isEmpty(aLambdaS138S1200000_9.s0)) {
            IAVDraftService iAVDraftServiceDraftService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).draftService();
            ((Ref.ObjectRef) aLambdaS138S1200000_9.l1).element = iAVDraftServiceDraftService.queryDraft(1, aLambdaS138S1200000_9.s0);
            AwemeDraft awemeDraft = (AwemeDraft) ((Ref.ObjectRef) aLambdaS138S1200000_9.l1).element;
            if (awemeDraft != null) {
                awemeDraft.LLLLLLZ(41);
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.LJ(DraftSaveFrom.PUBLISH.getUniqueCode(), DraftVisibility.INVISIBLE, awemeDraft);
            }
        }
        C1301720jrz.LIZIZ(new ALambdaS534S0200000_9((Ref.ObjectRef) aLambdaS138S1200000_9.l1, (Ref.ObjectRef<AwemeDraft>) aLambdaS138S1200000_9.l2, (Function1<? super AwemeDraft, Unit>) 27));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!TextUtils.isEmpty(aLambdaS138S1200000_9.s0)) {
            objectRef.element = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).draftService().queryDraft(1, aLambdaS138S1200000_9.s0);
        }
        PreviewDraftDataActivity previewDraftDataActivity = (PreviewDraftDataActivity) aLambdaS138S1200000_9.l2;
        StringBuilder sb = StringBuilderCache.get();
        String str = C1FEY.LJFF;
        sb.append(str);
        sb.append(aLambdaS138S1200000_9.s0);
        sb.append("/trans2ios_content.json");
        previewDraftDataActivity.d = FileHelper.LJIIZILJ(StringBuilderCache.release(sb));
        PreviewDraftDataActivity previewDraftDataActivity2 = (PreviewDraftDataActivity) aLambdaS138S1200000_9.l2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(aLambdaS138S1200000_9.s0);
        sb2.append("/receive_content.json");
        previewDraftDataActivity2.e = FileHelper.LJIIZILJ(StringBuilderCache.release(sb2));
        C1301720jrz.LIZIZ(new ALambdaS529S0200000_4((Function1) aLambdaS138S1200000_9.l1, (Function1<? super AwemeDraft, Unit>) objectRef, (Ref.ObjectRef<AwemeDraft>) 102));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        C418330GLs c418330GLs;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C418330GLs c418330GLsLIZLLL;
        AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl = (AIGCTemplateLoadingBusinessImpl) aLambdaS138S1200000_9.l2;
        InterfaceC417940GKf interfaceC417940GKf = aIGCTemplateLoadingBusinessImpl.c;
        if (interfaceC417940GKf != null && (c694510R5yLLLLJI = interfaceC417940GKf.LLLLJI()) != null && (c418330GLsLIZLLL = c694510R5yLLLLJI.LIZLLL()) != null) {
            c418330GLs = C418330GLs.LIZ(c418330GLsLIZLLL, null, AIGCLoadingEnum.AIGC_ERROR, aLambdaS138S1200000_9.s0, (UnifyAIGCEditLoadingRetryState) aLambdaS138S1200000_9.l1, null, null, null, null, 2009);
        } else {
            c418330GLs = new C418330GLs(UnifyAIGCLoadingSceneDisplay.TEMPLATE, AIGCLoadingEnum.AIGC_ERROR, aLambdaS138S1200000_9.s0, (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) aLambdaS138S1200000_9.l1, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2008);
        }
        aIGCTemplateLoadingBusinessImpl.LJIILLIIL(c418330GLs);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        AICreationEditModel aiCreationEditModel2;
        AIGCUGCLORAData ugcLoraData2;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX0 = ((InfiniAILoraPostProcessComponent) aLambdaS138S1200000_9.l2).x0();
        if (infiniWindowsPreviewApiX0 != null) {
            infiniWindowsPreviewApiX0.rV("ai_lora_post", true);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX02 = ((InfiniAILoraPostProcessComponent) aLambdaS138S1200000_9.l2).x0();
        if (infiniWindowsPreviewApiX02 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiX02.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{aLambdaS138S1200000_9.s0});
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU0 = ((InfiniAILoraPostProcessComponent) aLambdaS138S1200000_9.l2).u0();
        if (editPageSlideEffectMobModelU0 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelU0.getAiCreationEditModel()) != null && (ugcLoraData2 = aiCreationEditModel2.getUgcLoraData()) != null) {
            ugcLoraData2.setPostProcessEffectUuid(null);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU02 = ((InfiniAILoraPostProcessComponent) aLambdaS138S1200000_9.l2).u0();
        if (editPageSlideEffectMobModelU02 != null) {
            editPageSlideEffectMobModelU02.setEffectUUidInNle(null);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelU03 = ((InfiniAILoraPostProcessComponent) aLambdaS138S1200000_9.l2).u0();
        if (editPageSlideEffectMobModelU03 != null && (aiCreationEditModel = editPageSlideEffectMobModelU03.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
            ugcLoraData.setHasAppliedPostProcessEffect(Boolean.FALSE);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiX03 = ((InfiniAILoraPostProcessComponent) aLambdaS138S1200000_9.l2).x0();
        if (infiniWindowsPreviewApiX03 != null) {
            infiniWindowsPreviewApiX03.rV("ai_lora_post", false);
        }
        Function0 function0 = (Function0) aLambdaS138S1200000_9.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        ((C418830GNq) aLambdaS138S1200000_9.l2).show();
        if (((C418830GNq) aLambdaS138S1200000_9.l2).gg()) {
            C418830GNq c418830GNq = (C418830GNq) aLambdaS138S1200000_9.l2;
            UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = (UnifyAIGCEditLoadingRetryState) aLambdaS138S1200000_9.l1;
            String str = aLambdaS138S1200000_9.s0;
            c418830GNq.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[setRetryBtnState] state: ");
            sb.append(unifyAIGCEditLoadingRetryState);
            sb.append(", msg: ");
            sb.append(str);
            c418830GNq.u0(StringBuilderCache.release(sb));
            UnifyAIGCEditLoadingState unifyAIGCEditLoadingState = UnifyAIGCEditLoadingState.ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[setLoadingState] state: ");
            sb2.append(unifyAIGCEditLoadingState);
            c418830GNq.u0(StringBuilderCache.release(sb2));
            c418830GNq.postState(new ALambdaS893S0100000_9(unifyAIGCEditLoadingState, BuildConfig.VERSION_CODE));
            UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState2 = UnifyAIGCEditLoadingRetryState.NULL;
            if (unifyAIGCEditLoadingRetryState == unifyAIGCEditLoadingRetryState2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[setLoadingRetryState] state: ");
                sb3.append(unifyAIGCEditLoadingRetryState2);
                c418830GNq.u0(StringBuilderCache.release(sb3));
                c418830GNq.postState(new ALambdaS893S0100000_9(unifyAIGCEditLoadingRetryState2, 1114));
            } else {
                if (unifyAIGCEditLoadingRetryState == null) {
                    unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.RETRY;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[setLoadingRetryState] state: ");
                sb4.append(unifyAIGCEditLoadingRetryState);
                c418830GNq.u0(StringBuilderCache.release(sb4));
                c418830GNq.postState(new ALambdaS893S0100000_9(unifyAIGCEditLoadingRetryState, 1114));
            }
            if (str == null || str.length() == 0) {
                str = "生成失败，请稍后再试";
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[setDescription] description: ");
            sb5.append((Object) str);
            c418830GNq.u0(StringBuilderCache.release(sb5));
            c418830GNq.postState(new ALambdaS893S0100000_9((CharSequence) str, 1113));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        String modelIdImpl;
        String str;
        List<String> urlListImpl;
        List list = (List) aLambdaS138S1200000_9.l2;
        if (list != null && list.contains(((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getModelIdImpl())) {
            modelIdImpl = ((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getModelIdImpl();
        } else {
            modelIdImpl = aLambdaS138S1200000_9.s0;
        }
        if (modelIdImpl != null && modelIdImpl.length() != 0) {
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNull(validTopActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) validTopActivity;
            IExternalSTService aIGroupPhotoService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getAIGroupPhotoService();
            IExternalSTService.ShareSource shareSource = IExternalSTService.ShareSource.CAMERA;
            String stickerIdImpl = ((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getStickerIdImpl();
            String str2 = "";
            if (stickerIdImpl == null) {
                stickerIdImpl = "";
            }
            String stickerNamempl = ((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getStickerNamempl();
            if (stickerNamempl == null) {
                stickerNamempl = "";
            }
            int slotNumberImpl = ((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getSlotNumberImpl();
            UrlStruct effectCoverImpl = ((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getEffectCoverImpl();
            if (effectCoverImpl == null || (urlListImpl = effectCoverImpl.getUrlListImpl()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlListImpl)) == null) {
                str = "";
            }
            String styleIdImpl = ((AigcGenerationStruct) aLambdaS138S1200000_9.l1).getStyleIdImpl();
            if (styleIdImpl != null) {
                str2 = styleIdImpl;
            }
            ((C0MHG) aIGroupPhotoService).LIZ(fragmentActivity, new IExternalSTService.AIGroupPhotoStartParams("lora_ai_main_page", "history_pic", shareSource, null, new IExternalSTService.AIPhotoEffectModel(stickerIdImpl, stickerNamempl, slotNumberImpl, str, 1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lora_style_id", str2))), modelIdImpl, null));
        } else {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11039a);
            Activity validTopActivity2 = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity2, "getValidTopActivity(...)");
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = strLJFF;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(validTopActivity2, c677850Qbc).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        C416630GFe c416630GFe;
        AICreationTaskInfo aICreationTaskInfo;
        String waitTimeTipImpl;
        long j;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneTypeInvoke;
        C418690GNc c418690GNcLJIIIIZZ;
        C418760GNj c418760GNj;
        Function0<? extends UnifyAIGCLoadingSceneType> function0;
        int iIntValue;
        Integer waitMinutesImpl;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = ((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2).d;
        if (unifyAIGCEditLoadingScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            unifyAIGCEditLoadingScene = null;
        }
        if (unifyAIGCEditLoadingScene.getUiStates().LIZ.LJ == UnifyAIGCEditLoadingState.LOADING_LONG && (aICreationTaskInfo = (c416630GFe = (C416630GFe) aLambdaS138S1200000_9.l1).LIZJ) != null) {
            if (c416630GFe.LIZIZ) {
                AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = c416630GFe.LJ;
                if (aigcProcessTaskInfoResponse != null) {
                    waitTimeTipImpl = aigcProcessTaskInfoResponse.getWaitTimeTipImpl();
                } else {
                    waitTimeTipImpl = null;
                }
            } else {
                waitTimeTipImpl = aICreationTaskInfo.LJIILJJIL;
            }
            C416630GFe c416630GFe2 = (C416630GFe) aLambdaS138S1200000_9.l1;
            if (c416630GFe2.LIZIZ) {
                AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2 = c416630GFe2.LJ;
                if (aigcProcessTaskInfoResponse2 != null && (waitMinutesImpl = aigcProcessTaskInfoResponse2.getWaitMinutesImpl()) != null) {
                    iIntValue = waitMinutesImpl.intValue() * 60;
                } else {
                    iIntValue = 0;
                }
                j = iIntValue * 1000;
            } else {
                j = aICreationTaskInfo.LJIILIIL;
            }
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateWaitTime from:");
            sb.append(aLambdaS138S1200000_9.s0);
            sb.append(" time:");
            sb.append(j);
            sb.append(" tip:");
            sb.append(waitTimeTipImpl);
            unifyAIGCEditLoadingUIComponent.N0(StringBuilderCache.release(sb));
            if (!StringExtKt.isNotNullOrEmpty(waitTimeTipImpl) && j <= 0) {
                if (!((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2).I0()) {
                    UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent2 = (UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2;
                    unifyAIGCEditLoadingUIComponent2.g1(Long.valueOf(unifyAIGCEditLoadingUIComponent2.getState().LIZJ), null);
                } else if (((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2).jd1() == UnifyAIGCLoadingSceneDisplay.TEMPLATE) {
                    InterfaceC418710GNe interfaceC418710GNe = ((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2).v;
                    if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418760GNj = c418690GNcLJIIIIZZ.LIZ) != null && (function0 = c418760GNj.LJFF) != null) {
                        unifyAIGCLoadingSceneTypeInvoke = function0.invoke();
                    } else {
                        unifyAIGCLoadingSceneTypeInvoke = null;
                    }
                    if (unifyAIGCLoadingSceneTypeInvoke == UnifyAIGCLoadingSceneType.AIGC_IMMERSIVE) {
                        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent3 = (UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2;
                        unifyAIGCEditLoadingUIComponent3.g1(Long.valueOf(unifyAIGCEditLoadingUIComponent3.getState().LIZJ), "预计等待时间较长，可收至草稿箱持续生成");
                    } else {
                        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent4 = (UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2;
                        unifyAIGCEditLoadingUIComponent4.g1(Long.valueOf(unifyAIGCEditLoadingUIComponent4.getState().LIZJ), null);
                    }
                }
            } else {
                ((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2).g1(Long.valueOf(j), waitTimeTipImpl);
                InfiniEditEffectData infiniEditEffectDataA0 = ((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2).A0();
                if (infiniEditEffectDataA0 != null) {
                    C418540GMn.LJJJJZI(infiniEditEffectDataA0, new ALambdaS38S0100100_9((UnifyAIGCEditLoadingUIComponent) aLambdaS138S1200000_9.l2, j, 11));
                }
                AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
                AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "time_estimate", null, AFLambdaS362S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [T, java.util.List] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS138S1200000_9 aLambdaS138S1200000_9) {
        Integer numValueOf;
        Integer numValueOf2;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        VEVideoEditor vEVideoEditorSA;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String extra;
        String json;
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper = new HistoryUnifyAIGCEditUpdateHelper(C2274291DtI.LJ((InfiniAICreationComponent2) aLambdaS138S1200000_9.l2), ((InfiniAICreationComponent2) aLambdaS138S1200000_9.l2).a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AICreationTaskInfo) aLambdaS138S1200000_9.l1).getSavePath());
        sb.append("video_0.mp4");
        String resultPath = StringBuilderCache.release(sb);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(aLambdaS138S1200000_9.s0);
        List<String> list = ((AICreationTaskInfo) aLambdaS138S1200000_9.l1).LJIIJ;
        Intrinsics.checkNotNullParameter(resultPath, "resultPath");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updatePacksForSingleVideo resultPath: ");
        sb2.append(resultPath);
        sb2.append(" exist: ");
        sb2.append(FileUtils.LIZ(resultPath));
        sb2.append(" coverPaths: ");
        if (listListOf != null) {
            numValueOf = Integer.valueOf(listListOf.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        C1G59.LJIILJJIL(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb2));
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(resultPath);
        if (videoFileInfo == null) {
            C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", "updatePacksForSingleVideo get videoInfo error return");
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("watermarkPaths ");
            if (list != null) {
                numValueOf2 = Integer.valueOf(list.size());
            } else {
                numValueOf2 = null;
            }
            sb3.append(numValueOf2);
            C1G59.LJIILJJIL(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb3));
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) historyUnifyAIGCEditUpdateHelper.LIZ().getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setAICreationProp(false);
                AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel != null) {
                    aiCreationEditModel.setRawMediaList(list);
                }
                editPageSlideEffectMobModel.setAICreationForSave(false);
                RecordPropModel recordPropModel = historyUnifyAIGCEditUpdateHelper.LIZ().getRecordPropModel();
                String customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
                if (customizedPropId == null) {
                    customizedPropId = editPageSlideEffectMobModel.getEffectListString();
                }
                recordPropModel.setPropId(customizedPropId);
                RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
                String customizedPropId2 = editPageSlideEffectMobModel.getCustomizedPropId();
                if (customizedPropId2 == null) {
                    customizedPropId2 = editPageSlideEffectMobModel.getEffectListString();
                }
                Effect effect = editPageSlideEffectMobModel.getEffect();
                if (effect != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                Effect effect2 = editPageSlideEffectMobModel.getEffect();
                if (effect2 != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect2);
                } else {
                    strLJIIJ = null;
                }
                Effect effect3 = editPageSlideEffectMobModel.getEffect();
                if (effect3 != null) {
                    strLJJ = C418540GMn.LJJ(effect3);
                } else {
                    strLJJ = null;
                }
                Effect effect4 = editPageSlideEffectMobModel.getEffect();
                if (effect4 != null) {
                    extra = effect4.getExtra();
                } else {
                    extra = null;
                }
                Float fValueOf = Float.valueOf(C699860RQn.LIZ(-1.0f, extra));
                Effect effect5 = editPageSlideEffectMobModel.getEffect();
                if (effect5 != null) {
                    json = GsonProtectorUtils.toJson((Gson) historyUnifyAIGCEditUpdateHelper.LJIIIZ.getValue(), FormatExtensionKtKt.toJSONString(new AigcInfoExtra(EditReportModelKt.LJI(effect5), null)));
                } else {
                    json = null;
                }
                recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(customizedPropId2, effectId, strLJIIJ, strLJJ, fValueOf, json, null);
                recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
                if (listListOf != null) {
                    historyUnifyAIGCEditUpdateHelper.LIZ().getPublishModel().setCoverImagePath((String) CollectionsKt___CollectionsKt.firstOrNull(listListOf));
                    InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) historyUnifyAIGCEditUpdateHelper.LIZ().getEditorData().getPackData());
                    if (infiniPackData2 != null) {
                        infiniPackData2.setCoverUrl((String) CollectionsKt___CollectionsKt.firstOrNull(listListOf));
                    }
                    PublishModel publishModel = historyUnifyAIGCEditUpdateHelper.LIZ().getPublishModel();
                    if (publishModel != null && (coverImgModel = publishModel.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                        aigcLoraCoverImgModel.setAigcResultImg((String) CollectionsKt___CollectionsKt.firstOrNull(listListOf));
                    }
                }
                historyUnifyAIGCEditUpdateHelper.LIZ().setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
                historyUnifyAIGCEditUpdateHelper.LIZ().getEditReportModel().setEnterMethod("aigc_edit_sync");
                historyUnifyAIGCEditUpdateHelper.LIZ().getEditReportModel().setContentSource("upload");
                historyUnifyAIGCEditUpdateHelper.LIZ().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
            }
            ClipComposer clipComposer = new ClipComposer();
            clipComposer.setType(InfiniResourceMode.VIDEO);
            clipComposer.setFileUri(resultPath);
            clipComposer.setFileUrl(resultPath);
            clipComposer.setOriginWidth(videoFileInfo.width);
            clipComposer.setOriginHeight(videoFileInfo.height);
            clipComposer.setOriginRotation(videoFileInfo.rotation);
            clipComposer.setDuration(videoFileInfo.duration);
            clipComposer.setEndTime(videoFileInfo.duration);
            clipComposer.setOriginFps(videoFileInfo.fps);
            clipComposer.setOriginBitrate(videoFileInfo.bitrate);
            clipComposer.setNeedTranscode(true);
            clipComposer.setFastImport(true);
            clipComposer.setAigcEffectId(historyUnifyAIGCEditUpdateHelper.LIZ().getRecordPropModel().getPropId());
            InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) historyUnifyAIGCEditUpdateHelper.LJ.getValue(historyUnifyAIGCEditUpdateHelper, HistoryUnifyAIGCEditUpdateHelper.LJIIJ[2]);
            if (interfaceC756950Tfu != null && interfaceC756950Tfu.LJJIJLIJ().size() > 1) {
                C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", "updateByPacks");
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(interfaceC756950Tfu.LJJIJLIJ().get(0));
                InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ = historyUnifyAIGCEditUpdateHelper.LIZIZ();
                if (infiniWindowsPreviewApiLIZIZ != null) {
                    infiniWindowsPreviewApiLIZIZ.K81(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, true, true, new ALambdaS232S0300000_9(historyUnifyAIGCEditUpdateHelper, (HistoryUnifyAIGCEditUpdateHelper) listMutableListOf, (List<InterfaceC741680SwN>) interfaceC756950Tfu, (InterfaceC756950Tfu) 88));
                }
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) historyUnifyAIGCEditUpdateHelper.LIZIZ().Ae().LJJIJLIJ());
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LLJ = interfaceC741680SwN.getEditor().LJIIJ().LLJ();
            objectRef.element = LLJ;
            if (LLJ.size() > 1) {
                C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", "tryRemoveOtherClips");
                int size = ((List) objectRef.element).size();
                if (1 <= size) {
                    int i = 1;
                    while (true) {
                        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ2 = historyUnifyAIGCEditUpdateHelper.LIZIZ();
                        if (infiniWindowsPreviewApiLIZIZ2 != null) {
                            infiniWindowsPreviewApiLIZIZ2.rV("aigcClientRender", false);
                        }
                        historyUnifyAIGCEditUpdateHelper.LIZIZ().RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS63S0201000_9(objectRef, (Ref.ObjectRef<List<InterfaceC732090Sgu>>) i, (int) interfaceC741680SwN, (InterfaceC741680SwN) 11));
                        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ3 = historyUnifyAIGCEditUpdateHelper.LIZIZ();
                        if (infiniWindowsPreviewApiLIZIZ3 != null) {
                            infiniWindowsPreviewApiLIZIZ3.rV("aigcClientRender", true);
                        }
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ4 = historyUnifyAIGCEditUpdateHelper.LIZIZ();
            if (infiniWindowsPreviewApiLIZIZ4 != null) {
                PackEditorRuntime editor2 = infiniWindowsPreviewApiLIZIZ4.r5().getEditor();
                editor2.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
                infiniWindowsPreviewApiLIZIZ4.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS24S0500000_9(historyUnifyAIGCEditUpdateHelper, clipComposer, infiniWindowsPreviewApiLIZIZ4, editor2.LJIIJ().LJJLIIIIJ().LJIILIIL(), editor2, 8));
            }
            historyUnifyAIGCEditUpdateHelper.LIZIZ().Mc0(historyUnifyAIGCEditUpdateHelper.LIZIZ().YT(), "aigc_sync");
            C680160QfL c680160QfL = historyUnifyAIGCEditUpdateHelper.LJFF;
            KProperty<?>[] kPropertyArr = HistoryUnifyAIGCEditUpdateHelper.LJIIJ;
            InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) c680160QfL.getValue(historyUnifyAIGCEditUpdateHelper, kPropertyArr[3]);
            if (interfaceC716520Rwt != null && (vEVideoEditorSA = interfaceC716520Rwt.sA()) != null) {
                vEVideoEditorSA.LJJ().LJIIL(true);
            }
            InfiniGesturesApi infiniGesturesApi = (InfiniGesturesApi) historyUnifyAIGCEditUpdateHelper.LJI.getValue(historyUnifyAIGCEditUpdateHelper, kPropertyArr[4]);
            if (infiniGesturesApi != null) {
                infiniGesturesApi.Kv(InfiniGesturesApi.GesturesMode.NORMAL);
            }
            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ5 = historyUnifyAIGCEditUpdateHelper.LIZIZ();
            if (infiniWindowsPreviewApiLIZIZ5 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLIZIZ5.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
                iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL("aigc_sync");
            }
            Object objLJII = historyUnifyAIGCEditUpdateHelper.LIZIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII).IE0(C1394830mIA.class, new ALambdaS893S0100000_9(historyUnifyAIGCEditUpdateHelper, 795));
            Object objLJII2 = historyUnifyAIGCEditUpdateHelper.LIZIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII2).IE0(EditSlideSlipBottomStickerApi.class, new ALambdaS361S0000000_9(0));
            Object objLJII3 = historyUnifyAIGCEditUpdateHelper.LIZIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            ((InterfaceC419010GOi) objLJII3).IE0(C0U8H.class, new ALambdaS361S0000000_9(1));
            if (AiCreationFixLoadMusicConfig.LIZ()) {
                CreationReviewerExtKt.Y(historyUnifyAIGCEditUpdateHelper.LIZ());
                ((C0SH7) historyUnifyAIGCEditUpdateHelper.LJIIIIZZ.getValue(historyUnifyAIGCEditUpdateHelper, kPropertyArr[6])).X3();
            }
        }
        ((InfiniAICreationComponent2) aLambdaS138S1200000_9.l2).P0("");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(InfiniAILivePhotoComponent infiniAILivePhotoComponent, InfiniAILivePhotoComponent infiniAILivePhotoComponent2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = infiniAILivePhotoComponent;
        this.s0 = infiniAILivePhotoComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent, InfiniAILoraPostProcessComponent infiniAILoraPostProcessComponent2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = infiniAILoraPostProcessComponent;
        this.s0 = infiniAILoraPostProcessComponent2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl, String str, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIGCTemplateLoadingBusinessImpl;
        this.s0 = str;
        this.l1 = unifyAIGCEditLoadingRetryState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, String str, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIGCEffectLoadingBusinessImpl;
        this.s0 = str;
        this.l1 = unifyAIGCEditLoadingRetryState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(AIGCRawImageListDownloadTask aIGCRawImageListDownloadTask, String str, C0R93 c0r93, int i) {
        super(0);
        this.$t = i;
        this.l2 = aIGCRawImageListDownloadTask;
        this.s0 = str;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS138S1200000_9(List list, List<String> list2, AigcGenerationStruct aigcGenerationStruct, String str) {
        super(0);
        this.$t = str;
        this.l2 = list;
        this.l1 = list2;
        this.s0 = aigcGenerationStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(C418830GNq c418830GNq, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = c418830GNq;
        this.l1 = unifyAIGCEditLoadingRetryState;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S1200000_9(JSONObject jSONObject, BdpAppContext bdpAppContext, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = jSONObject;
        this.l1 = bdpAppContext;
        this.s0 = str;
    }
}
