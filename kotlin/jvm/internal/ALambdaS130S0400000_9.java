package kotlin.jvm.internal;

import X.C0GH8;
import X.C0GOW;
import X.C0R93;
import X.C0RQX;
import X.C1098190eZi;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C416630GFe;
import X.C416880GGd;
import X.C425010Gem;
import X.C426490GhA;
import X.C429090GlM;
import X.C429910Gmg;
import X.C545170LJo;
import X.C731830SgU;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPPreprocessAIGCCallback;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPAIGCSlotInfo;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NELMappingAIType;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AIGCUgcFusionChecker;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.port.in.common.model.AigcQueryResponseJson;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader$requestUsersInfoByUids$requestObservable$1;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MaterialGetPreciseUserInfoRequest;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MultiPreciseUserInfoResponse;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.GenericTemplateRestoreHandler;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcAsyncTemplateEnterType;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.control.AIGCTask;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS130S0400000_9 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(NPAIGCRequestInfo nPAIGCRequestInfo, NPAIGCRequestInfo nPAIGCRequestInfo2, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback, ArrayList<NPAIGCSlotInfo> arrayList, List<AigcSlotParams> list) {
        super(0);
        this.$t = list;
        this.l1 = nPAIGCRequestInfo;
        this.l0 = nPAIGCRequestInfo2;
        this.l2 = iNPPreprocessAIGCCallback;
        this.l3 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0400000_9(GenericTemplate genericTemplate, NPPreset nPPreset, DefaultGenericTemplateResourceDownloader defaultGenericTemplateResourceDownloader, IFetchEffectListener iFetchEffectListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.l2 = nPPreset;
        this.l3 = defaultGenericTemplateResourceDownloader;
        this.l1 = iFetchEffectListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse, AICreationTaskInfo aICreationTaskInfo, Function1<? super C416630GFe, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = unifyAIGCEditTaskLogicComponent;
        this.l0 = unifyAIGCEditTaskLogicComponent2;
        this.l1 = aigcProcessTaskInfoResponse;
        this.l2 = aICreationTaskInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(AIGCTask aIGCTask, AIGCTask aIGCTask2, GenericTemplate genericTemplate, List<AigcSlotParams> list, C0R93 c0r93) {
        super(0);
        this.$t = c0r93;
        this.l3 = aIGCTask;
        this.l1 = aIGCTask2;
        this.l0 = genericTemplate;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(List list, List<Effect> list2, CategoryEffectModel categoryEffectModel, List<Effect> list3, List<Effect> list4) {
        super(0);
        this.$t = list4;
        this.l2 = list;
        this.l3 = list2;
        this.l1 = categoryEffectModel;
        this.l0 = list3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS130S0400000_9.l2;
        infiniWindowsPreviewApi.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS89S0400000_9((ClipComposer) aLambdaS130S0400000_9.l0, infiniWindowsPreviewApi, (ClipGenericTemplateDecoration) aLambdaS130S0400000_9.l1, (PackEditorRuntime) aLambdaS130S0400000_9.l3, 38));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS130S0400000_9.l2;
        infiniWindowsPreviewApi.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS89S0400000_9((ClipComposer) aLambdaS130S0400000_9.l0, infiniWindowsPreviewApi, (ClipGenericTemplateDecoration) aLambdaS130S0400000_9.l1, (PackEditorRuntime) aLambdaS130S0400000_9.l3, 39));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS130S0400000_9.l2;
        infiniWindowsPreviewApi.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS89S0400000_9((ClipComposer) aLambdaS130S0400000_9.l0, infiniWindowsPreviewApi, (ClipGenericTemplateDecoration) aLambdaS130S0400000_9.l1, (PackEditorRuntime) aLambdaS130S0400000_9.l3, 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) aLambdaS130S0400000_9.l2;
        infiniWindowsPreviewApi.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS89S0400000_9((ClipComposer) aLambdaS130S0400000_9.l0, infiniWindowsPreviewApi, (ClipGenericTemplateDecoration) aLambdaS130S0400000_9.l1, (PackEditorRuntime) aLambdaS130S0400000_9.l3, 41));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        final Function1 function1 = (Function1) aLambdaS130S0400000_9.l2;
        IFetchEffectListener iFetchEffectListener = new IFetchEffectListener() { // from class: X.0G0l
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                function1.invoke(-1);
            }
        };
        final Function2 function2 = (Function2) aLambdaS130S0400000_9.l3;
        AIGCUgcFusionChecker.LIZ((Context) aLambdaS130S0400000_9.l0, (List) aLambdaS130S0400000_9.l1, iFetchEffectListener, new C0GOW<List<? extends AICreationCheckResult>>() { // from class: X.0GMa
            @Override // X.C0GOW
            public final void onProgress(int i, int i2) {
            }

            @Override // X.C0GOW
            public final void onStart() {
            }

            @Override // X.C0GOW
            public final void onError(Exception exc, Integer num) {
                function1.invoke(-2);
            }

            @Override // X.C0GOW
            public final void LIZ(List validIndices, List invalidIndices, List<? extends AICreationCheckResult> validResult, List<? extends AICreationCheckResult> invalidResult, String str) {
                Intrinsics.checkNotNullParameter(validIndices, "validIndices");
                Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
                Intrinsics.checkNotNullParameter(validResult, "validResult");
                Intrinsics.checkNotNullParameter(invalidResult, "invalidResult");
                function2.invoke(validResult, invalidResult);
            }
        }, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        long roomId;
        Ref.LongRef longRef = (Ref.LongRef) aLambdaS130S0400000_9.l3;
        IRoom liveRoom = ((Aweme) ((Ref.ObjectRef) aLambdaS130S0400000_9.l1).element).getLiveRoom();
        if (liveRoom != null) {
            roomId = liveRoom.getRoomId();
        } else {
            roomId = -1;
        }
        longRef.element = roomId;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS130S0400000_9.l2;
        String requestId = ((Aweme) ((Ref.ObjectRef) aLambdaS130S0400000_9.l1).element).getRequestId();
        T t2 = requestId;
        if (requestId == null) {
            t2 = "";
        }
        objectRef.element = t2;
        ((Ref.IntRef) aLambdaS130S0400000_9.l0).element = 1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        ((Function1) aLambdaS130S0400000_9.l2).invoke(new C416630GFe(true, false, (AICreationTaskInfo) aLambdaS130S0400000_9.l1, (AigcProcessResponse) aLambdaS130S0400000_9.l0, null, ((UnifyAIGCEditTaskLogicComponent) aLambdaS130S0400000_9.l3).jd1(), 36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        String templateID;
        TemplateMob.LJII(0, null);
        NPAIGCRequestInfo nPAIGCRequestInfo = (NPAIGCRequestInfo) aLambdaS130S0400000_9.l0;
        if (nPAIGCRequestInfo == null || (templateID = nPAIGCRequestInfo.getTemplateID()) == null) {
            templateID = "";
        }
        ((AigcTemplateAsyncComponent) aLambdaS130S0400000_9.l3).u0(true, templateID, (List) aLambdaS130S0400000_9.l1, ((AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1) aLambdaS130S0400000_9.l2).LIZJ(), null, AigcAsyncTemplateEnterType.AI_PROCESS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        String template_id = null;
        if (((AIGCTask) aLambdaS130S0400000_9.l3).d) {
            C731830SgU c731830SgU = C731830SgU.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("3-- apply template:  ");
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS130S0400000_9.l1).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            }
            sb.append(template_id);
            sb.append(" aigc success isCanceled return");
            c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        } else {
            C731830SgU c731830SgU2 = C731830SgU.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("3-- apply template:  ");
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS130S0400000_9.l1).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            sb2.append(template_id);
            sb2.append(" aigc success ");
            sb2.append((List) aLambdaS130S0400000_9.l0);
            c731830SgU2.LJIIJ(StringBuilderCache.release(sb2));
            ((C0R93) aLambdaS130S0400000_9.l2).LIZIZ(new C429910Gmg((List) aLambdaS130S0400000_9.l0, false, 12), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGenericTemplate onSuccess: ");
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS130S0400000_9.l0;
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(", currentPreset: ");
        sb.append((NPPreset) aLambdaS130S0400000_9.l2);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        ((DefaultGenericTemplateResourceDownloader) aLambdaS130S0400000_9.l3).LIZ.LJJIFFI((GenericTemplate) aLambdaS130S0400000_9.l0, System.currentTimeMillis());
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJIILJJIL((GenericTemplate) aLambdaS130S0400000_9.l0, (NPPreset) aLambdaS130S0400000_9.l2);
        IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) aLambdaS130S0400000_9.l1;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onSuccess((GenericTemplate) aLambdaS130S0400000_9.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((EffectUGCDownloader) aLambdaS130S0400000_9.l3).LIZLLL.add(((EffectUGCDownloader.EffectUGCApi) CreativeNetworkFactory.LIZ(strLIZIZ, EffectUGCDownloader.EffectUGCApi.class, 1802, new C0GH8(0))).requestPreciseUserInfo((MaterialGetPreciseUserInfoRequest) aLambdaS130S0400000_9.l1).flatMap(new AFunctionS443S0100000_9(AFLambdaS356S0000000_4.get$arr$(583), 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) aLambdaS130S0400000_9.l2, 66), new AConsumerS97S0100000_9((Function2) aLambdaS130S0400000_9.l0, 67)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        String string;
        ToolsLogUtil.e(C1098190eZi.LIZIZ, "GenericTemplateRestoreHandler GenericTemplate downloadResource timeout");
        CreativeMonitorExperiment.LJII("generic_template_handler_downloadResource_time_out", new ALambdaS893S0100000_9((List) aLambdaS130S0400000_9.l0, 724));
        Context context = ((C426490GhA) aLambdaS130S0400000_9.l2).LIZJ.get();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f1135e9);
        } else {
            string = null;
        }
        ((SingleObserver) aLambdaS130S0400000_9.l1).onSuccess(new C429090GlM(-10001, string, null, false, 5, null, 48));
        ((GenericTemplateRestoreHandler) aLambdaS130S0400000_9.l3).LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        C416630GFe c416630GFe;
        String effectExtra;
        if (((UnifyAIGCEditTaskLogicComponent) aLambdaS130S0400000_9.l3).jd1() == UnifyAIGCLoadingSceneDisplay.TEMPLATE) {
            AigcQueryResponseJson aigcQueryResponseJsonLJ = C416880GGd.LJ((AigcProcessTaskInfoResponse) aLambdaS130S0400000_9.l0);
            String effectIdImpl = ((AigcProcessTaskInfoResponse) aLambdaS130S0400000_9.l0).getEffectIdImpl();
            int taskStatusImpl = ((AigcProcessTaskInfoResponse) aLambdaS130S0400000_9.l0).getTaskStatusImpl();
            String taskIdImpl = ((AigcProcessTaskInfoResponse) aLambdaS130S0400000_9.l0).getTaskIdImpl();
            Map<String, List<AigcResource>> resourceMapImpl = ((AigcProcessTaskInfoResponse) aLambdaS130S0400000_9.l0).getResourceMapImpl();
            String str = "";
            if (effectIdImpl == null) {
                effectIdImpl = "";
            }
            if (aigcQueryResponseJsonLJ != null && (effectExtra = aigcQueryResponseJsonLJ.getEffectExtra()) != null) {
                str = effectExtra;
            }
            c416630GFe = new C416630GFe(true, true, (AICreationTaskInfo) aLambdaS130S0400000_9.l1, new AigcProcessResponse(taskStatusImpl, "", taskIdImpl, FormatExtensionKtKt.toJSONString(new AigcProcessResponseJson(null, effectIdImpl, str, null)), resourceMapImpl, (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null), null, ((UnifyAIGCEditTaskLogicComponent) aLambdaS130S0400000_9.l3).jd1(), 36);
        } else {
            c416630GFe = new C416630GFe(true, true, (AICreationTaskInfo) aLambdaS130S0400000_9.l1, null, (AigcProcessTaskInfoResponse) aLambdaS130S0400000_9.l0, ((UnifyAIGCEditTaskLogicComponent) aLambdaS130S0400000_9.l3).jd1(), 20);
        }
        ((Function1) aLambdaS130S0400000_9.l2).invoke(c416630GFe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        ((List) aLambdaS130S0400000_9.l2).add(C425010Gem.LIZ("diy_template_title"));
        List<Effect> effects = ((CategoryEffectModel) aLambdaS130S0400000_9.l3).getEffects();
        ArrayList arrayList = new ArrayList();
        for (Object obj : effects) {
            if (C0RQX.LJIJJLI((Effect) obj)) {
                arrayList.add(obj);
            }
        }
        ((List) aLambdaS130S0400000_9.l2).addAll(arrayList);
        List<Effect> effects2 = ((CategoryEffectModel) aLambdaS130S0400000_9.l3).getEffects();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : effects2) {
            if (C0RQX.LJIJI((Effect) obj2)) {
                arrayList2.add(obj2);
            }
        }
        List list = (List) aLambdaS130S0400000_9.l2;
        if (!arrayList2.isEmpty()) {
            list.add(C425010Gem.LIZ("diy_custom_title"));
            list.addAll(arrayList2);
        }
        ((List) aLambdaS130S0400000_9.l1).addAll(((CategoryEffectModel) aLambdaS130S0400000_9.l3).getCollectEffects());
        return Boolean.valueOf(((List) aLambdaS130S0400000_9.l0).addAll(((CategoryEffectModel) aLambdaS130S0400000_9.l3).getBindEffects()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        EffectUGCDownloader effectUGCDownloader = (EffectUGCDownloader) aLambdaS130S0400000_9.l3;
        List uidList = (List) aLambdaS130S0400000_9.l2;
        Function1 successCallback = (Function1) aLambdaS130S0400000_9.l1;
        Function2 failCallback = (Function2) aLambdaS130S0400000_9.l0;
        effectUGCDownloader.getClass();
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(failCallback, "failCallback");
        HashMap<String, Object> map = new HashMap<>();
        map.put(Constants.APP_ID, Integer.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ()));
        map.put("user_ids", uidList);
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        effectUGCDownloader.LIZLLL.add(((EffectUGCDownloader.EffectUGCApi) CreativeNetworkFactory.LIZ(strLIZIZ, EffectUGCDownloader.EffectUGCApi.class, 1803, new C0GH8(0))).requestPreciseMultiUserInfo(map).flatMap(new AFunctionS443S0100000_9((EffectUGCDownloader$requestUsersInfoByUids$requestObservable$1) new Function1<MultiPreciseUserInfoResponse, ObservableSource<? extends Map<Long, ? extends MediaUserInfo>>>() { // from class: com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader$requestUsersInfoByUids$requestObservable$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends Map<Long, ? extends MediaUserInfo>> invoke(MultiPreciseUserInfoResponse multiPreciseUserInfoResponse) {
                Map<Long, MediaUserInfo> data;
                MultiPreciseUserInfoResponse it = multiPreciseUserInfoResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getStatusCode() == 0 && (data = it.getData()) != null && !data.isEmpty()) {
                    try {
                        return Observable.just(it.getData());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.preset.eff21.EffectUGCDownloader$requestUsersInfoByUids$requestObservable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("get users info failed!-");
                        sb.append(it.getMessage());
                        return Observable.error(new ApiException(-7777, new Throwable(StringBuilderCache.release(sb))));
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(it.getStatusCode());
                sb2.append('-');
                sb2.append(it.getMessage());
                return Observable.error(new ApiException(-7777, new Throwable(StringBuilderCache.release(sb2))));
            }
        }, 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(successCallback, 68), new AConsumerS97S0100000_9(failCallback, 69)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS130S0400000_9 aLambdaS130S0400000_9) {
        String requestID;
        String templateID;
        String requestID2;
        List<AigcItem> aigcItems;
        AigcItem aigcItem;
        String preAigcResult;
        List<AigcItem> aigcItems2;
        AigcItem aigcItem2;
        String preAigcTextResult;
        String templateID2 = null;
        TemplateMob.LJII(0, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【AIGC】  requesetAIGCResults callback success ");
        NPAIGCRequestInfo nPAIGCRequestInfo = (NPAIGCRequestInfo) aLambdaS130S0400000_9.l1;
        if (nPAIGCRequestInfo != null) {
            requestID = nPAIGCRequestInfo.getRequestID();
        } else {
            requestID = null;
        }
        sb.append(requestID);
        sb.append("  ");
        NPAIGCRequestInfo nPAIGCRequestInfo2 = (NPAIGCRequestInfo) aLambdaS130S0400000_9.l1;
        if (nPAIGCRequestInfo2 != null) {
            templateID = nPAIGCRequestInfo2.getTemplateID();
        } else {
            templateID = null;
        }
        sb.append(templateID);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        INPPreprocessAIGCCallback iNPPreprocessAIGCCallback = (INPPreprocessAIGCCallback) aLambdaS130S0400000_9.l0;
        if (iNPPreprocessAIGCCallback != null) {
            NPAIGCRequestInfo nPAIGCRequestInfo3 = (NPAIGCRequestInfo) aLambdaS130S0400000_9.l1;
            if (nPAIGCRequestInfo3 != null) {
                requestID2 = nPAIGCRequestInfo3.getRequestID();
            } else {
                requestID2 = null;
            }
            NPAIGCRequestInfo nPAIGCRequestInfo4 = (NPAIGCRequestInfo) aLambdaS130S0400000_9.l1;
            if (nPAIGCRequestInfo4 != null) {
                templateID2 = nPAIGCRequestInfo4.getTemplateID();
            }
            ArrayList<NLEPreprocessResource> arrayList = new ArrayList<>();
            ArrayList arrayList2 = (ArrayList) aLambdaS130S0400000_9.l2;
            List list = (List) aLambdaS130S0400000_9.l3;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NPAIGCSlotInfo nPAIGCSlotInfo = (NPAIGCSlotInfo) next;
                NLEPreprocessResource nLEPreprocessResource = new NLEPreprocessResource();
                String keyID = nPAIGCSlotInfo.getKeyID();
                String str = "";
                if (keyID == null && (keyID = nPAIGCSlotInfo.getPreAIGCID()) == null && (keyID = nPAIGCSlotInfo.getPreAIGCPath()) == null) {
                    keyID = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("【AIGC】  requesetAIGCResults callback success  1111 npaigcSlotInfo.keyID:");
                sb2.append(nPAIGCSlotInfo.getKeyID());
                sb2.append(" npaigcSlotInfo.preAIGCID:");
                sb2.append(nPAIGCSlotInfo.getPreAIGCID());
                sb2.append("  npaigcSlotInfo.preAIGCPath:");
                sb2.append(nPAIGCSlotInfo.getPreAIGCPath());
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("【AIGC】  requesetAIGCResults callback success  1111 keyID:");
                sb3.append(keyID);
                C545170LJo.LIZ(StringBuilderCache.release(sb3));
                nLEPreprocessResource.LIZLLL(keyID);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("【AIGC】  requesetAIGCResults callback success  22222 npaigcSlotInfo.keyID:");
                sb4.append(nPAIGCSlotInfo.getKeyID());
                sb4.append(" npaigcSlotInfo.preAIGCID:");
                sb4.append(nPAIGCSlotInfo.getPreAIGCID());
                sb4.append("  npaigcSlotInfo.preAIGCPath:");
                sb4.append(nPAIGCSlotInfo.getPreAIGCPath());
                C545170LJo.LIZ(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("【AIGC】  requesetAIGCResults callback success  2222 keyID:");
                sb5.append(nLEPreprocessResource.LIZIZ());
                C545170LJo.LIZ(StringBuilderCache.release(sb5));
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                if (nPAIGCSlotInfo.getAIType() == NELMappingAIType.Image2text) {
                    AigcSlotParams aigcSlotParams = (AigcSlotParams) CollectionsKt___CollectionsKt.getOrNull(list, i);
                    if (aigcSlotParams != null && (aigcItems2 = aigcSlotParams.getAigcItems()) != null && (aigcItem2 = (AigcItem) CollectionsKt___CollectionsKt.getOrNull(aigcItems2, 0)) != null && (preAigcTextResult = aigcItem2.getPreAigcTextResult()) != null) {
                        str = preAigcTextResult;
                    }
                    nLEPreprocessResource.LJFF(str);
                } else {
                    AigcSlotParams aigcSlotParams2 = (AigcSlotParams) CollectionsKt___CollectionsKt.getOrNull(list, i);
                    if (aigcSlotParams2 != null && (aigcItems = aigcSlotParams2.getAigcItems()) != null && (aigcItem = (AigcItem) CollectionsKt___CollectionsKt.getOrNull(aigcItems, 0)) != null && (preAigcResult = aigcItem.getPreAigcResult()) != null) {
                        str = preAigcResult;
                    }
                    nLEResourceNode.LJIILJJIL(str);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("【AIGC】  requesetAIGCResults callback success keyID:");
                sb6.append(nLEPreprocessResource.LIZIZ());
                sb6.append(" resourceFile:");
                sb6.append(nLEResourceNode.LJ());
                sb6.append("  stringValue:");
                sb6.append(nLEPreprocessResource.LIZJ());
                sb6.append(" resourceType:");
                sb6.append(nPAIGCSlotInfo.getAIType());
                C545170LJo.LIZ(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("【AIGC】  requesetAIGCResults callback success  npaigcSlotInfo.keyID:");
                sb7.append(nPAIGCSlotInfo.getKeyID());
                sb7.append(" npaigcSlotInfo.preAIGCID:");
                sb7.append(nPAIGCSlotInfo.getPreAIGCID());
                sb7.append("  npaigcSlotInfo.preAIGCPath:");
                sb7.append(nPAIGCSlotInfo.getPreAIGCPath());
                C545170LJo.LIZ(StringBuilderCache.release(sb7));
                nLEPreprocessResource.LJ(nLEResourceNode);
                arrayList3.add(nLEPreprocessResource);
                i = i2;
            }
            arrayList.addAll(arrayList3);
            iNPPreprocessAIGCCallback.onSuccess(requestID2, templateID2, arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(MaterialGetPreciseUserInfoRequest materialGetPreciseUserInfoRequest, MaterialGetPreciseUserInfoRequest materialGetPreciseUserInfoRequest2, EffectUGCDownloader effectUGCDownloader, Function1<? super MediaUserInfo, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = materialGetPreciseUserInfoRequest;
        this.l3 = materialGetPreciseUserInfoRequest2;
        this.l2 = effectUGCDownloader;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(EffectUGCDownloader effectUGCDownloader, EffectUGCDownloader effectUGCDownloader2, List<Long> list, Function1<? super Map<Long, MediaUserInfo>, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l3 = effectUGCDownloader;
        this.l2 = effectUGCDownloader2;
        this.l1 = list;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(NPAIGCRequestInfo nPAIGCRequestInfo, NPAIGCRequestInfo nPAIGCRequestInfo2, AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1 aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1, AigcTemplateAsyncComponent aigcTemplateAsyncComponent, List<AigcSlotParams> list) {
        super(0);
        this.$t = list;
        this.l0 = nPAIGCRequestInfo;
        this.l2 = nPAIGCRequestInfo2;
        this.l3 = aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1;
        this.l1 = aigcTemplateAsyncComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS130S0400000_9(InfiniWindowsPreviewApi infiniWindowsPreviewApi, ClipComposer clipComposer, ClipGenericTemplateDecoration clipGenericTemplateDecoration, PackEditorRuntime packEditorRuntime, int i) {
        super(0);
        this.$t = i;
        this.l2 = infiniWindowsPreviewApi;
        this.l0 = clipComposer;
        this.l1 = clipGenericTemplateDecoration;
        this.l3 = packEditorRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(Context context, Context context2, List<String> list, Function1<? super Integer, Unit> function1, Function2<? super List<AICreationCheckResult>, ? super List<AICreationCheckResult>, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = context;
        this.l1 = context2;
        this.l2 = list;
        this.l3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(C426490GhA c426490GhA, C426490GhA c426490GhA2, SingleObserver<? super C429090GlM> singleObserver, GenericTemplateRestoreHandler genericTemplateRestoreHandler, List<SlideGenericTemplateModel> list) {
        super(0);
        this.$t = list;
        this.l2 = c426490GhA;
        this.l1 = c426490GhA2;
        this.l3 = singleObserver;
        this.l0 = genericTemplateRestoreHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(Ref.LongRef longRef, Ref.LongRef longRef2, Ref.ObjectRef<Aweme> objectRef, Ref.ObjectRef<String> objectRef2, Ref.IntRef intRef) {
        super(0);
        this.$t = intRef;
        this.l3 = longRef;
        this.l1 = longRef2;
        this.l2 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS130S0400000_9(AICreationTaskInfo aICreationTaskInfo, AICreationTaskInfo aICreationTaskInfo2, AigcProcessResponse aigcProcessResponse, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Function1<? super C416630GFe, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = aICreationTaskInfo;
        this.l0 = aICreationTaskInfo2;
        this.l3 = aigcProcessResponse;
        this.l2 = unifyAIGCEditTaskLogicComponent;
    }
}
