package kotlin.jvm.internal;

import X.C0G77;
import X.C0GB5;
import X.C0GB6;
import X.C0GDR;
import X.C0GNG;
import X.C0GQ9;
import X.C0GU1;
import X.C0R93;
import X.C0TV9;
import X.C1021060cZJ;
import X.C1385890m3k;
import X.C1776250wDM;
import X.C1878580ysP;
import X.C1G59;
import X.C1ITU;
import X.C2268221DjV;
import X.C413870G4o;
import X.C415530GAy;
import X.C417680GJf;
import X.C417950GKg;
import X.C421100GWj;
import X.C421110GWk;
import X.C426490GhA;
import X.C426560GhH;
import X.C429080GlL;
import X.C429090GlM;
import X.C750150TNy;
import X.InterfaceC679930Qey;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AigcUgcFusionAlbumCameraFlowResultCallBack;
import com.ss.android.ugc.aweme.aicreation.AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.draft.repository.DraftLoadFailException;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiRateDialog;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.result.AigcRecordPhotoCheckedResult;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelCreateEffectHolder;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitHomepageScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.serviceimpl.template.AsyncTemplateUtilKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.aweme.tools.draft.repository.task.RestoreDraftTask;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateDraftLogic;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEffectMsgHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AIGCQueryTask;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ALambdaS585S0200000_9 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(C0G77 c0g77, C0GDR c0gdr, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0g77;
        this.l1 = c0gdr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(C0GB6 c0gb6, C0GB5 c0gb5, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0gb6;
        this.l1 = c0gb5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(C0GNG c0gng, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = c0gng;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(C421100GWj c421100GWj, AICreationLoraCustomPanelScene aICreationLoraCustomPanelScene, int i) {
        super(2);
        this.$t = i;
        this.l0 = c421100GWj;
        this.l1 = aICreationLoraCustomPanelScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(C429080GlL c429080GlL, RestoreDraftTask restoreDraftTask, int i) {
        super(2);
        this.$t = i;
        this.l0 = c429080GlL;
        this.l1 = restoreDraftTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS585S0200000_9(C1ITU c1itu, C1ITU c1itu2, List<C1878580ysP> list) {
        super(2);
        this.$t = list;
        this.l0 = c1itu;
        this.l1 = c1itu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(AigcUgcFusionAlbumCameraFlowResultCallBack aigcUgcFusionAlbumCameraFlowResultCallBack, IFlowResult iFlowResult, int i) {
        super(2);
        this.$t = i;
        this.l1 = aigcUgcFusionAlbumCameraFlowResultCallBack;
        this.l0 = iFlowResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(PoiRateDialog poiRateDialog, RecordConfig.Builder builder, int i) {
        super(2);
        this.$t = i;
        this.l1 = poiRateDialog;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(IFlowResultCallback iFlowResultCallback, C0GQ9 c0gq9, int i) {
        super(2);
        this.$t = i;
        this.l0 = iFlowResultCallback;
        this.l1 = c0gq9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(AICreationCreatePanelCreateEffectHolder aICreationCreatePanelCreateEffectHolder, C421110GWk c421110GWk, int i) {
        super(2);
        this.$t = i;
        this.l1 = aICreationCreatePanelCreateEffectHolder;
        this.l0 = c421110GWk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(AIProfilePortraitHomepageScene aIProfilePortraitHomepageScene, InspireRVAdapter inspireRVAdapter, int i) {
        super(2);
        this.$t = i;
        this.l1 = aIProfilePortraitHomepageScene;
        this.l0 = inspireRVAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS585S0200000_9(UnifyAIGCEffectMsgHelper unifyAIGCEffectMsgHelper, UnifyAIGCEffectMsgHelper unifyAIGCEffectMsgHelper2, Function1<? super C417950GKg, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = unifyAIGCEffectMsgHelper;
        this.l0 = unifyAIGCEffectMsgHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS585S0200000_9(Function2 function2, Function2<? super C1021060cZJ, ? super DismissReason, Unit> function22, C1021060cZJ c1021060cZJ) {
        super(2);
        this.$t = c1021060cZJ;
        this.l1 = function2;
        this.l0 = function22;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(AICreationCreatePanelScene aICreationCreatePanelScene, C421110GWk c421110GWk, int i) {
        super(2);
        this.$t = i;
        this.l1 = aICreationCreatePanelScene;
        this.l0 = c421110GWk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS585S0200000_9(InterfaceC679930Qey interfaceC679930Qey, InterfaceC679930Qey interfaceC679930Qey2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = interfaceC679930Qey;
        this.l0 = interfaceC679930Qey2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        Lazy preProcessor = (Lazy) obj;
        Lazy postProcessor = (Lazy) obj2;
        Intrinsics.checkNotNullParameter(preProcessor, "preProcessor");
        Intrinsics.checkNotNullParameter(postProcessor, "postProcessor");
        return new C413870G4o(((C0G77) aLambdaS585S0200000_9.l0).LIZ, (C0GU1) ((C0GDR) aLambdaS585S0200000_9.l1), preProcessor, postProcessor);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        Throwable res = (Throwable) obj2;
        Intrinsics.checkNotNullParameter((C415530GAy) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(res, "res");
        ((C0GB6) aLambdaS585S0200000_9.l0).LIZ((C0GB5) aLambdaS585S0200000_9.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        DismissReason reason = (DismissReason) obj2;
        Intrinsics.checkNotNullParameter((C1021060cZJ) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2 function2 = (Function2) aLambdaS585S0200000_9.l1;
        if (function2 != null) {
            function2.invoke((C1021060cZJ) aLambdaS585S0200000_9.l0, reason);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aLambdaS585S0200000_9.l1;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        ((Function0) aLambdaS585S0200000_9.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        Lazy preProcessor = (Lazy) obj;
        Lazy postProcessor = (Lazy) obj2;
        Intrinsics.checkNotNullParameter(preProcessor, "preProcessor");
        Intrinsics.checkNotNullParameter(postProcessor, "postProcessor");
        return new C413870G4o(((C0G77) aLambdaS585S0200000_9.l0).LIZ, (C0GU1) ((C0GDR) aLambdaS585S0200000_9.l1), preProcessor, postProcessor);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(InspireSearchScene inspireSearchScene, InspireRVAdapter inspireRVAdapter, int i) {
        super(2);
        this.$t = i;
        this.l1 = inspireSearchScene;
        this.l0 = inspireRVAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        FragmentActivity fragmentActivity = (FragmentActivity) obj;
        String absolutePath = (String) obj2;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AigcUgcFusionAlbumCameraFlowResultCallBack$onResult$4$1(absolutePath, (AigcUgcFusionAlbumCameraFlowResultCallBack) aLambdaS585S0200000_9.l1, (IFlowResult) aLambdaS585S0200000_9.l0, fragmentActivity, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((IMStoryPublisher) aLambdaS585S0200000_9.l1).LIZ((Runnable) aLambdaS585S0200000_9.l0);
        C1G59.LJI(C1776250wDM.LIZIZ, "shareImageFromEditPage >>>  error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        List<? extends AVMusic> list = (List) obj;
        ((Boolean) obj2).booleanValue();
        C750150TNy c750150TNyLJJJJI = ((C426490GhA) aLambdaS585S0200000_9.l1).LIZ.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            c750150TNyLJJJJI.LLLLZI(list);
        }
        ((SingleEmitter) aLambdaS585S0200000_9.l0).onSuccess(C429090GlM.LJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        String str = (String) obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AigcTemplateAsyncComponent] saveDraftAsync onFail, msg:");
        sb.append(str);
        ToolsUtilKt.LJI(StringBuilderCache.release(sb));
        ((AigcAsyncTemplateDraftLogic) aLambdaS585S0200000_9.l1).LJI();
        AigcClickType aigcClickType = (AigcClickType) aLambdaS585S0200000_9.l0;
        AigcAsyncTemplateDraftLogic aigcAsyncTemplateDraftLogic = (AigcAsyncTemplateDraftLogic) aLambdaS585S0200000_9.l1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("draft save error ");
        sb2.append(str);
        AigcAsyncTemplateDraftLogic.LJFF(aigcClickType, aigcAsyncTemplateDraftLogic, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        AICreationTaskInfo info = (AICreationTaskInfo) obj;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        if (aigcProcessTaskInfoResponse != null) {
            AIGCQueryTask aIGCQueryTask = (AIGCQueryTask) aLambdaS585S0200000_9.l1;
            C0R93 c0r93 = (C0R93) aLambdaS585S0200000_9.l0;
            aIGCQueryTask.c.LIZ.invoke(0, aigcProcessTaskInfoResponse);
            c0r93.LIZIZ(null, false);
        } else {
            AIGCQueryTask aIGCQueryTask2 = (AIGCQueryTask) aLambdaS585S0200000_9.l1;
            C0R93 c0r932 = (C0R93) aLambdaS585S0200000_9.l0;
            UploadTaskException.QueryException queryException = new UploadTaskException.QueryException("[query task] query response is null", null);
            aIGCQueryTask2.getClass();
            c0r932.LIZJ(queryException.getErrorCode(), queryException);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        final PoiRateDialog poiRateDialog = (PoiRateDialog) aLambdaS585S0200000_9.l1;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS585S0200000_9.l0;
        loadServiceByUser.asyncService("PoiRate", new IExternalService.ServiceLoadCallback() { // from class: X.0GdE
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().startRecord(poiRateDialog.getMContext(), builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        if (zBooleanValue) {
            ((AICreationCreatePanelCreateEffectHolder) aLambdaS585S0200000_9.l1).LIZJ.LIZIZ.invoke((C421110GWk) aLambdaS585S0200000_9.l0);
            ((AICreationCreatePanelCreateEffectHolder) aLambdaS585S0200000_9.l1).LIZIZ();
        } else {
            ((AICreationCreatePanelCreateEffectHolder) aLambdaS585S0200000_9.l1).LIZJ.LIZJ.invoke((C421110GWk) aLambdaS585S0200000_9.l0);
            ((AICreationCreatePanelCreateEffectHolder) aLambdaS585S0200000_9.l1).LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) throws Throwable {
        Context context = (Context) obj;
        ViewGroup parent = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0229, parent, false);
        C1385890m3k c1385890m3k = (C1385890m3k) aLambdaS585S0200000_9.l1;
        c1385890m3k.g.put((AigcMediaEnum) aLambdaS585S0200000_9.l0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS585S0200000_9(C426490GhA c426490GhA, C426490GhA c426490GhA2, SingleEmitter<C429090GlM> singleEmitter) {
        super(2);
        this.$t = singleEmitter;
        this.l1 = c426490GhA;
        this.l0 = c426490GhA2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        C0R93 nodeCallback = (C0R93) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        C1ITU c1itu = (C1ITU) aLambdaS585S0200000_9.l0;
        c1itu.LJIIJ.LIZJ.put("upload_use_binary", Integer.valueOf(c1itu.LJI.LIZ.getAipUploadBinary() ? 1 : 0));
        if (!((C1ITU) aLambdaS585S0200000_9.l0).LJI.LIZ.getAipUploadBinary() && !((List) aLambdaS585S0200000_9.l1).isEmpty()) {
            return Boolean.FALSE;
        }
        nodeCallback.LIZIZ(null, false);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        int iIntValue;
        CombineMixListResponse combineMixListResponse = (CombineMixListResponse) obj2;
        Intrinsics.checkNotNullParameter((C415530GAy) obj, "<unused var>");
        if (combineMixListResponse != null) {
            ((C0GB5) aLambdaS585S0200000_9.l1).LIZIZ = combineMixListResponse;
            Lazy lazy = PrivateAwemeCountManager.LIZ;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            Integer awemeCombineCount = combineMixListResponse.getAwemeCombineCount();
            if (awemeCombineCount != null) {
                iIntValue = awemeCombineCount.intValue();
            } else {
                iIntValue = 0;
            }
            PrivateAwemeCountManager.LJI(iIntValue, curUserId);
        }
        ((C0GB6) aLambdaS585S0200000_9.l0).LIZ((C0GB5) aLambdaS585S0200000_9.l1);
        PrivateAwemeCountManager.LJII(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        if (zBooleanValue) {
            ((AICreationCreatePanelScene) aLambdaS585S0200000_9.l1).getUiActions().LIZIZ.invoke((C421110GWk) aLambdaS585S0200000_9.l0);
            ((AICreationCreatePanelScene) aLambdaS585S0200000_9.l1).LLJJIJIL();
        } else {
            ((AICreationCreatePanelScene) aLambdaS585S0200000_9.l1).getUiActions().LIZJ.invoke((C421110GWk) aLambdaS585S0200000_9.l0);
            ((AICreationCreatePanelScene) aLambdaS585S0200000_9.l1).LLJJIJIL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(IMStoryPublisher iMStoryPublisher, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l1 = iMStoryPublisher;
        this.l0 = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS585S0200000_9 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS585S0200000_9.invoke$10(kotlin.jvm.internal.ALambdaS585S0200000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$22(kotlin.jvm.internal.ALambdaS585S0200000_9 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.rv.LoadType r6 = (com.ss.android.ugc.aweme.rv.LoadType) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r4 = r7.intValue()
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            java.lang.Object r0 = r0.getUiActions()
            X.0Gdw r0 = (X.C424490Gdw) r0
            kotlin.jvm.functions.Function1<com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchPageStatus, kotlin.Unit> r1 = r0.LIZIZ
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchPageStatus r0 = com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchPageStatus.SEARCH_RESULT_PAGE
            r1.invoke(r0)
            com.ss.android.ugc.aweme.rv.LoadType r0 = com.ss.android.ugc.aweme.rv.LoadType.FIRST
            r2 = 1
            r3 = -2
            r1 = -3
            if (r6 != r0) goto L4f
            if (r4 == r1) goto L47
            if (r4 == r3) goto L47
            r0 = 3002558(0x2dd0be, float:4.20748E-39)
            if (r4 == r0) goto L3f
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            r0.LLJLIL(r2)
        L35:
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r1 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r1
            r0 = 0
            r1.K = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            r0.LLJZIJLIL(r2)
            goto L35
        L47:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            r0.LLJJL(r2)
            goto L35
        L4f:
            com.ss.android.ugc.aweme.rv.LoadType r0 = com.ss.android.ugc.aweme.rv.LoadType.MORE
            if (r6 != r0) goto L35
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter r0 = (com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter) r0
            boolean r0 = r0.LLLLZ()
            if (r0 == 0) goto L6f
            if (r4 == r3) goto L61
            if (r4 != r1) goto L6f
        L61:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher r1 = r0.c
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r0 = r0.d
            boolean r0 = r1.hasMore(r0)
            if (r0 == 0) goto L35
        L6f:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher r1 = r0.c
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r0 = r0.d
            boolean r0 = r1.hasMore(r0)
            if (r0 == 0) goto L35
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene r0 = (com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene) r0
            r0.K = r2
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher r2 = r0.c
            com.ss.android.ugc.aweme.inspire.model.InspireCategory r1 = r0.d
            com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter r0 = r0.LLJJJ()
            r2.loadMore(r1, r0)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS585S0200000_9.invoke$22(kotlin.jvm.internal.ALambdaS585S0200000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        BizDataCompat bizDataCompat;
        AICreationModel aiCreationModel;
        AIGCUgcFusionToolsData fusionToolsData;
        AIGCUgcFusionToolsData.Flow fusionFlow;
        List validResult = (List) obj;
        List invalidResult = (List) obj2;
        Intrinsics.checkNotNullParameter(validResult, "validResult");
        Intrinsics.checkNotNullParameter(invalidResult, "invalidResult");
        if (!invalidResult.isEmpty()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9((C0GQ9) aLambdaS585S0200000_9.l1, (C0GQ9) invalidResult, (List<AICreationCheckResult>) 22));
        } else {
            IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS585S0200000_9.l0;
            String shootWay = ((C0GQ9) aLambdaS585S0200000_9.l1).d.getEditReportModel().getShootWay();
            ((C0GQ9) aLambdaS585S0200000_9.l1).getClass();
            FlowPage flowPage = FlowPage.CAMERA;
            ((C0GQ9) aLambdaS585S0200000_9.l1).getClass();
            IFlowResultCallback.DefaultImpls.onResult$default(iFlowResultCallback, shootWay, flowPage, "AIGCUgcFusionPageCameraFlowControl", true, 0, new AigcRecordPhotoCheckedResult(validResult), null, 64, null);
            Creation creation = ((C0GQ9) aLambdaS585S0200000_9.l1).d.U6;
            BizData bizData = null;
            if (creation != null) {
                bizData = creation.getBizData();
            }
            if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (aiCreationModel = bizDataCompat.getAiCreationModel()) != null && (fusionToolsData = aiCreationModel.getFusionToolsData()) != null && (fusionFlow = fusionToolsData.getFusionFlow()) != null && (fusionFlow == AIGCUgcFusionToolsData.Flow.TO_ALBUM || fusionFlow == AIGCUgcFusionToolsData.Flow.TO_REF_ALBUM)) {
                C2268221DjV.LIZ().LJJLJLI().finishVideoRecordNewActivityCompat(((C0GQ9) aLambdaS585S0200000_9.l1).c);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(C1385890m3k c1385890m3k, AigcMediaEnum aigcMediaEnum, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1385890m3k;
        this.l0 = aigcMediaEnum;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        String string;
        C429090GlM draftRestoreResult = (C429090GlM) obj;
        Throwable th = (Throwable) obj2;
        if (th != null) {
            RestoreDraftTask restoreDraftTask = (RestoreDraftTask) aLambdaS585S0200000_9.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            restoreDraftTask.LIZJ().LIZIZ(C0TV9.LIZ(th));
        }
        if (th instanceof DraftLoadFailException) {
            draftRestoreResult = ((DraftLoadFailException) th).getDraftRestoreResult();
        }
        Context context = ((C429080GlL) aLambdaS585S0200000_9.l0).LIZJ.get();
        if (context != null) {
            String creationId = ((C429080GlL) aLambdaS585S0200000_9.l0).LIZ.getEditContextModel().getCreationId();
            String str = "";
            if (draftRestoreResult != null) {
                if (draftRestoreResult.LIZ == 0) {
                    RestoreDraftTask restoreDraftTask2 = (RestoreDraftTask) aLambdaS585S0200000_9.l1;
                    if (creationId != null) {
                        str = creationId;
                    }
                    restoreDraftTask2.getClass();
                    DraftMobService.LJII(0, str, "success");
                    C426560GhH c426560GhHLIZJ = ((RestoreDraftTask) aLambdaS585S0200000_9.l1).LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("draft restore success, creationId = ");
                    sb.append(creationId);
                    sb.append('.');
                    c426560GhHLIZJ.LIZJ(StringBuilderCache.release(sb));
                } else {
                    RestoreDraftTask restoreDraftTask3 = (RestoreDraftTask) aLambdaS585S0200000_9.l1;
                    if (creationId != null) {
                        str = creationId;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("code=");
                    sb2.append(draftRestoreResult.LIZ);
                    sb2.append(",msg=");
                    sb2.append(draftRestoreResult.LJFF);
                    String strRelease = StringBuilderCache.release(sb2);
                    restoreDraftTask3.getClass();
                    DraftMobService.LJII(-1, str, strRelease);
                    C426560GhH c426560GhHLIZJ2 = ((RestoreDraftTask) aLambdaS585S0200000_9.l1).LIZJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("draft restore resultCode = ");
                    sb3.append(draftRestoreResult.LIZ);
                    sb3.append(", creationId = ");
                    sb3.append(creationId);
                    sb3.append(", msg=");
                    sb3.append(draftRestoreResult.LJFF);
                    c426560GhHLIZJ2.LIZJ(StringBuilderCache.release(sb3));
                }
                C426560GhH c426560GhHLIZJ3 = ((RestoreDraftTask) aLambdaS585S0200000_9.l1).LIZJ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("draft restore resultCode = ");
                sb4.append(draftRestoreResult.LIZ);
                sb4.append(", creationId = ");
                sb4.append(creationId);
                sb4.append('.');
                c426560GhHLIZJ3.LIZJ(StringBuilderCache.release(sb4));
                string = draftRestoreResult.LIZIZ;
            } else if (th != null) {
                RestoreDraftTask restoreDraftTask4 = (RestoreDraftTask) aLambdaS585S0200000_9.l1;
                if (creationId != null) {
                    str = creationId;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("code=-1000,msg=");
                sb5.append(th.getMessage());
                String strRelease2 = StringBuilderCache.release(sb5);
                restoreDraftTask4.getClass();
                DraftMobService.LJII(-1, str, strRelease2);
                C426560GhH c426560GhHLIZJ4 = ((RestoreDraftTask) aLambdaS585S0200000_9.l1).LIZJ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("draft restore failed, creationId = ");
                sb6.append(creationId);
                sb6.append(", code=-1000, msg=");
                sb6.append(th.getMessage());
                sb6.append('.');
                c426560GhHLIZJ4.LIZIZ(StringBuilderCache.release(sb6));
                string = context.getString(R.string.__res_0x7f112cb7);
            } else {
                string = null;
            }
            ((RestoreDraftTask) aLambdaS585S0200000_9.l1).LIZJ().LIZ("restoreFilesOnEditPage end");
            if (string != null) {
                CreativeStyleToastFactory.LIZJ(context, string);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        Object objCreateFailure;
        int i;
        JSONObject body = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(body, "body");
        UnifyAIGCEffectMsgHelper unifyAIGCEffectMsgHelper = (UnifyAIGCEffectMsgHelper) aLambdaS585S0200000_9.l1;
        Function1 function1 = (Function1) aLambdaS585S0200000_9.l0;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectOptJSONObject = body.optJSONObject("effect_param");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject(FileUtils.LJIILLIIL(body.optString("effect_param_path"))).optJSONObject("effect_param");
            }
            JSONArray jSONArrayOptJSONArray = body.optJSONArray("resource");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONObject(FileUtils.LJIILLIIL(body.optString("resource_path"))).optJSONArray("resource");
            }
            ArrayList arrayList = new ArrayList();
            String strOptString = null;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    int iOptInt = jSONObject.optInt("status");
                    if (iOptInt == 0) {
                        String strOptString2 = jSONObject.optString("type");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        arrayList.add(new AigcMedia(strOptString2, strOptString3, null, null, jSONObject.optString(MiPushMessage.KEY_EXTRA), null, null));
                    } else {
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAIGCPreProcessResult: media error status=");
                        sb.append(iOptInt);
                        sb.append(" media=");
                        sb.append(jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH));
                        C1G59.LJII(c1776250wDM, "aigc_unify", StringBuilderCache.release(sb));
                        strOptString = jSONObject.optString("statusMsg");
                        i = iOptInt;
                    }
                }
            } else {
                i = 0;
            }
            C417950GKg c417950GKg = new C417950GKg(i, strOptString, jSONObjectOptJSONObject, arrayList, body.optBoolean("needOutput"), body.optBoolean("needMediaExtra"));
            unifyAIGCEffectMsgHelper.LJIIIZ = c417950GKg;
            if (jSONObjectOptJSONObject != null) {
                Intrinsics.checkNotNull(c417950GKg);
                function1.invoke(c417950GKg);
                C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAIGCPreProcessResult success effectParams=");
                sb2.append(jSONObjectOptJSONObject);
                sb2.append(" medias=");
                sb2.append(arrayList);
                sb2.append(" cost=");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C1G59.LJII(c1776250wDM2, "aigc_unify", StringBuilderCache.release(sb2));
            } else {
                Intrinsics.checkNotNull(c417950GKg);
                function1.invoke(c417950GKg);
                C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onAIGCPreProcessResult error effectParams=");
                sb3.append(jSONObjectOptJSONObject);
                sb3.append(" medias=");
                sb3.append(arrayList);
                C1G59.LJII(c1776250wDM3, "aigc_unify", StringBuilderCache.release(sb3));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.UnifyAIGCEffectMsgHelper$onAIGCPreProcessResult$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        UnifyAIGCEffectMsgHelper unifyAIGCEffectMsgHelper2 = (UnifyAIGCEffectMsgHelper) aLambdaS585S0200000_9.l1;
        Function1 function12 = (Function1) aLambdaS585S0200000_9.l0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C417950GKg c417950GKg2 = new C417950GKg(-1, "", null, CollectionsKt__CollectionsKt.emptyList(), false, false);
            unifyAIGCEffectMsgHelper2.LJIIIZ = c417950GKg2;
            Intrinsics.checkNotNull(c417950GKg2);
            function12.invoke(c417950GKg2);
            C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "onAIGCPreProcessResult exception " + thM1869exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS585S0200000_9 r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS585S0200000_9.invoke$9(kotlin.jvm.internal.ALambdaS585S0200000_9, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(AigcAsyncTemplateDraftLogic aigcAsyncTemplateDraftLogic, AigcClickType aigcClickType, int i) {
        super(2);
        this.$t = i;
        this.l1 = aigcAsyncTemplateDraftLogic;
        this.l0 = aigcClickType;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS585S0200000_9 aLambdaS585S0200000_9, Object obj, Object obj2) {
        String taskIdImpl;
        Map<String, List<AigcResource>> resourceMapImpl;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        C417680GJf c417680GJfLIZJ;
        String taskId;
        C417680GJf c417680GJfLIZJ2;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj2;
        Intrinsics.checkNotNullParameter((AICreationTaskInfo) obj, "<unused var>");
        if (aigcProcessTaskInfoResponse != null && (taskIdImpl = aigcProcessTaskInfoResponse.getTaskIdImpl()) != null && taskIdImpl.length() != 0 && (resourceMapImpl = aigcProcessTaskInfoResponse.getResourceMapImpl()) != null && !resourceMapImpl.isEmpty()) {
            AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
            aIGCPerfMonitor.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_task", (C0GNG) aLambdaS585S0200000_9.l1, null, AFLambdaS362S0000000_9.get$arr$(319));
            aIGCPerfMonitor.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "query_draft", (C0GNG) aLambdaS585S0200000_9.l1, null, null);
            AwemeDraft aICreationTaskDraft = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getAICreationTaskDraft(aigcProcessTaskInfoResponse.getTaskIdImpl());
            if (aICreationTaskDraft == null) {
                AsyncTemplateUtilKt.LJ((Context) aLambdaS585S0200000_9.l0);
                AsyncTemplateUtilKt.LIZJ("scheme fail 3 draft=null");
                MobExtensionKt.LIZJ(0, null, "3 draft=null");
                aIGCPerfMonitor.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_draft", (C0GNG) aLambdaS585S0200000_9.l1, null, AFLambdaS362S0000000_9.get$arr$(320));
                aIGCPerfMonitor.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", (C0GNG) aLambdaS585S0200000_9.l1, null, AFLambdaS362S0000000_9.get$arr$(321));
            } else {
                InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = aICreationTaskDraft.LJJLIIIIJ();
                if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
                    aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo();
                } else {
                    aigcAsyncTemplateInfo = null;
                }
                AICreationTaskInfo aICreationTaskInfo = AICreationQueueServiceImpl.LIZ.getAICreationTaskInfo(aigcProcessTaskInfoResponse.getTaskIdImpl());
                C0GNG c0gng = (C0GNG) aLambdaS585S0200000_9.l1;
                if (c0gng != null) {
                    c0gng.LJIIL(aICreationTaskInfo);
                }
                if ((aigcAsyncTemplateInfo == null || !aigcAsyncTemplateInfo.checkValid()) && aICreationTaskInfo != null && aICreationTaskInfo.getTaskStatus() == 1) {
                    AsyncTemplateUtilKt.LJ((Context) aLambdaS585S0200000_9.l0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scheme fail 4 draftAigcModel=");
                    sb.append(aigcAsyncTemplateInfo);
                    AsyncTemplateUtilKt.LIZJ(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("draftAigcModel=");
                    sb2.append(aigcAsyncTemplateInfo);
                    MobExtensionKt.LIZJ(0, null, StringBuilderCache.release(sb2));
                    aIGCPerfMonitor.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_draft", (C0GNG) aLambdaS585S0200000_9.l1, null, new ALambdaS893S0100000_9(aigcAsyncTemplateInfo, 466));
                    aIGCPerfMonitor.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", (C0GNG) aLambdaS585S0200000_9.l1, null, new ALambdaS893S0100000_9(aigcAsyncTemplateInfo, 467));
                } else {
                    aIGCPerfMonitor.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_draft", (C0GNG) aLambdaS585S0200000_9.l1, null, AFLambdaS362S0000000_9.get$arr$(322));
                    if ((aigcAsyncTemplateInfo != null && aigcAsyncTemplateInfo.getTaskStatus() == 3) || (aICreationTaskInfo != null && aICreationTaskInfo.getTaskStatus() == 3)) {
                        C0GNG c0gng2 = (C0GNG) aLambdaS585S0200000_9.l1;
                        if (c0gng2 != null && (c417680GJfLIZJ2 = c0gng2.LIZJ()) != null) {
                            c417680GJfLIZJ2.LIZLLL = true;
                        }
                        Context context = (Context) aLambdaS585S0200000_9.l0;
                        if (aigcAsyncTemplateInfo == null || (taskId = aigcAsyncTemplateInfo.getTaskId()) == null) {
                            if (aICreationTaskInfo != null) {
                                taskId = aICreationTaskInfo.getTaskId();
                            } else {
                                taskId = "";
                            }
                        }
                        AsyncTemplateUtilKt.LIZIZ(context, aICreationTaskDraft, taskId, (C0GNG) aLambdaS585S0200000_9.l1, false);
                    } else {
                        C0GNG c0gng3 = (C0GNG) aLambdaS585S0200000_9.l1;
                        if (c0gng3 != null && (c417680GJfLIZJ = c0gng3.LIZJ()) != null) {
                            c417680GJfLIZJ.LIZLLL = false;
                        }
                        if (aICreationTaskInfo == null) {
                            AsyncTemplateUtilKt.LJ((Context) aLambdaS585S0200000_9.l0);
                            AsyncTemplateUtilKt.LIZJ("scheme fail 5 taskInfo=null");
                            MobExtensionKt.LIZJ(0, null, "5 taskInfo=null");
                            aIGCPerfMonitor.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", (C0GNG) aLambdaS585S0200000_9.l1, null, AFLambdaS362S0000000_9.get$arr$(323));
                        } else {
                            aIGCPerfMonitor.stepConcurrentStartAndReport("tools_aigc_core_ai_post_process_all", "download", (C0GNG) aLambdaS585S0200000_9.l1, null, null);
                            AigcProcessResponse aigcProcessResponse = new AigcProcessResponse(0, (String) null, aigcProcessTaskInfoResponse.getTaskIdImpl(), (String) null, aigcProcessTaskInfoResponse.getResourceMapImpl(), (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null);
                            C0GNG c0gng4 = (C0GNG) aLambdaS585S0200000_9.l1;
                            AsyncTemplateUtilKt.LIZ(aICreationTaskInfo, aigcProcessResponse, aICreationTaskDraft, c0gng4, new ALambdaS89S0400000_9(c0gng4, (Context) aLambdaS585S0200000_9.l0, aICreationTaskDraft, aICreationTaskInfo, 9), new ALambdaS482S0200000_9((C0GNG) aLambdaS585S0200000_9.l1, (Context) aLambdaS585S0200000_9.l0, 87), "notification");
                        }
                    }
                }
            }
        } else {
            AsyncTemplateUtilKt.LJ((Context) aLambdaS585S0200000_9.l0);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("scheme fail 2 aiProcessResponse:");
            sb3.append(aigcProcessTaskInfoResponse);
            AsyncTemplateUtilKt.LIZJ(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("2 aiProcessResponse:");
            sb4.append(aigcProcessTaskInfoResponse);
            MobExtensionKt.LIZJ(0, null, StringBuilderCache.release(sb4));
            AIGCPerfMonitor aIGCPerfMonitor2 = AIGCPerfMonitor.LIZ;
            aIGCPerfMonitor2.stepConcurrentEndAndReport("tools_aigc_core_ai_post_process_all", "query_task", (C0GNG) aLambdaS585S0200000_9.l1, null, new ALambdaS893S0100000_9(aigcProcessTaskInfoResponse, 464));
            aIGCPerfMonitor2.endConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", (C0GNG) aLambdaS585S0200000_9.l1, null, new ALambdaS893S0100000_9(aigcProcessTaskInfoResponse, 465));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS585S0200000_9(AIGCQueryTask aIGCQueryTask, C0R93 c0r93, int i) {
        super(2);
        this.$t = i;
        this.l1 = aIGCQueryTask;
        this.l0 = c0r93;
    }
}
