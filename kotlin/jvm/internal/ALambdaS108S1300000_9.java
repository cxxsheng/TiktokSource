package kotlin.jvm.internal;

import X.C0GIW;
import X.C416630GFe;
import X.C417920GKd;
import X.C432630Gr4;
import X.C432830GrO;
import X.C568020M9l;
import X.C676810QZw;
import X.InterfaceC568000M9j;
import X.InterfaceC757120TgB;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailActivity;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public class ALambdaS108S1300000_9 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS108S1300000_9 aLambdaS108S1300000_9, Object obj, Object obj2) {
        String string;
        List validResult = (List) obj;
        List invalidResult = (List) obj2;
        Intrinsics.checkNotNullParameter(validResult, "validResult");
        Intrinsics.checkNotNullParameter(invalidResult, "invalidResult");
        AICreationCheckResult aICreationCheckResult = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull(validResult);
        if (aICreationCheckResult != null) {
            InterfaceC568000M9j interfaceC568000M9j = (InterfaceC568000M9j) aLambdaS108S1300000_9.l2;
            String str = aLambdaS108S1300000_9.s0;
            AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) aLambdaS108S1300000_9.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start checkImages, before ");
            sb.append(interfaceC568000M9j.getPath());
            sb.append(" & ");
            IMediaItem iMediaItem = (IMediaItem) interfaceC568000M9j;
            sb.append(C568020M9l.LIZ(iMediaItem));
            sb.append(", after ");
            sb.append(str);
            sb.append(" & ");
            sb.append(aICreationCheckResult.getPath());
            C417920GKd.LJI("FusionToolsPage", StringBuilderCache.release(sb));
            aIGCUgcFusionToolsUIComponent.E0(aICreationCheckResult.copy(aICreationCheckResult.valid, aICreationCheckResult.message, aICreationCheckResult.faceCount, aICreationCheckResult.path, aICreationCheckResult.petCount, aICreationCheckResult.age, aICreationCheckResult.gender, interfaceC568000M9j.getPath(), Long.valueOf(iMediaItem.getId()), Integer.valueOf(interfaceC568000M9j.getRotation())));
            aIGCUgcFusionToolsUIComponent.W0("album_pic");
        } else {
            AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent2 = (AIGCUgcFusionToolsUIComponent) aLambdaS108S1300000_9.l3;
            AICreationCheckResult aICreationCheckResult2 = (AICreationCheckResult) CollectionsKt___CollectionsKt.firstOrNull(invalidResult);
            if (aICreationCheckResult2 == null || (string = aICreationCheckResult2.getMessage()) == null) {
                string = aIGCUgcFusionToolsUIComponent2.getActivity().getString(R.string.__res_0x7f1103ce);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            KProperty<Object>[] kPropertyArr = AIGCUgcFusionToolsUIComponent.w;
            aIGCUgcFusionToolsUIComponent2.X0(48, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS108S1300000_9 aLambdaS108S1300000_9, Object obj, Object obj2) {
        Job job;
        AICreationTaskInfo info = (AICreationTaskInfo) obj;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = (AigcProcessTaskInfoResponse) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aLambdaS108S1300000_9.l3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[queryTaskStatus] querySuccess, info: ");
        sb.append(info);
        sb.append(", response: ");
        sb.append(aigcProcessTaskInfoResponse);
        unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb));
        ((AICreationTaskInfo) aLambdaS108S1300000_9.l2).setTaskStatus(info.getTaskStatus());
        AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) aLambdaS108S1300000_9.l2;
        aICreationTaskInfo.LJIILJJIL = info.LJIILJJIL;
        aICreationTaskInfo.LJIILIIL = info.LJIILIIL;
        C0GIW c0giw = (C0GIW) ((LinkedHashMap) ((UnifyAIGCEditTaskLogicComponent) aLambdaS108S1300000_9.l3).g).get(aLambdaS108S1300000_9.s0);
        if (c0giw != null && (job = c0giw.LIZIZ) != null && job.isActive()) {
            Continuation continuation = (Continuation) aLambdaS108S1300000_9.l1;
            if (aigcProcessTaskInfoResponse != null) {
                aigcProcessTaskInfoResponse.getTaskStatusImpl();
                AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue();
            }
            C416630GFe c416630GFe = new C416630GFe(true, true, (AICreationTaskInfo) aLambdaS108S1300000_9.l2, null, aigcProcessTaskInfoResponse, UnifyAIGCLoadingSceneDisplay.PROP, 16);
            Result.m1866constructorimpl(c416630GFe);
            continuation.resumeWith(c416630GFe);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS108S1300000_9.l1;
            C416630GFe c416630GFe2 = new C416630GFe(false, true, (AICreationTaskInfo) aLambdaS108S1300000_9.l2, null, null, UnifyAIGCLoadingSceneDisplay.PROP, 36);
            Result.m1866constructorimpl(c416630GFe2);
            continuation2.resumeWith(c416630GFe2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS108S1300000_9 aLambdaS108S1300000_9, Object obj, Object obj2) {
        NewMvItem newMvItem$default;
        TemplateResponseItem templateResponseItem = (TemplateResponseItem) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (iIntValue == 0 && templateResponseItem != null) {
            new SingleLogicPresenter();
            if (C676810QZw.LIZ(SingleLogicPresenter.LIZ(templateResponseItem.getExtra()))) {
                InterfaceC757120TgB interfaceC757120TgB = (InterfaceC757120TgB) aLambdaS108S1300000_9.l2;
                if (interfaceC757120TgB != null) {
                    interfaceC757120TgB.onError(-1005, "");
                }
            } else {
                Intent intent = new Intent();
                ShortVideoContext shortVideoContextLIZ = ((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).LIZ(aLambdaS108S1300000_9.s0, ((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).LJ.getString("creation_id"));
                ((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).LIZJ(shortVideoContextLIZ);
                Serializable serializable = ((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).LJ.getSerializable("micro_app_info");
                if (serializable != null && (serializable instanceof MicroAppModel)) {
                    MicroAppModel microAppModel = (MicroAppModel) serializable;
                    shortVideoContextLIZ.k4 = microAppModel;
                    intent.addFlags(268435456);
                    ((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).getClass();
                    CutSameTemplateLogicPresenter.LJI(shortVideoContextLIZ, microAppModel);
                }
                C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContextLIZ));
                int i = ((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).LJ.getInt("template_source");
                ArrayList arrayList = new ArrayList();
                if (i != 4 && i != 5) {
                    newMvItem$default = TemplateResponseItem.toNewMvItem$default(templateResponseItem, 0, null, 3, null);
                } else {
                    newMvItem$default = TemplateResponseItem.toNewMvItem$default(templateResponseItem, i, null, 2, null);
                }
                arrayList.add(newMvItem$default);
                C432830GrO.LIZJ(arrayList);
                intent.putExtra("is_direct_enter_edit_mini_app", true);
                intent.putExtra("key_position", 0);
                intent.putExtra("enable_mv_detail_slide_guide", false);
                intent.putExtras(((CutSameTemplateLogicPresenter) aLambdaS108S1300000_9.l3).LJ);
                Activity activity = (Activity) aLambdaS108S1300000_9.l1;
                Intrinsics.checkNotNullParameter(activity, "activity");
                intent.setClass(activity, MvDetailActivity.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                InterfaceC757120TgB interfaceC757120TgB2 = (InterfaceC757120TgB) aLambdaS108S1300000_9.l2;
                if (interfaceC757120TgB2 != null) {
                    interfaceC757120TgB2.onSuccess("");
                }
            }
        } else {
            InterfaceC757120TgB interfaceC757120TgB3 = (InterfaceC757120TgB) aLambdaS108S1300000_9.l2;
            if (interfaceC757120TgB3 != null) {
                interfaceC757120TgB3.onError(iIntValue, "");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S1300000_9(CoroutineScope coroutineScope, InterfaceC568000M9j interfaceC568000M9j, String str, AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent, int i) {
        super(2);
        this.$t = i;
        this.l1 = coroutineScope;
        this.l2 = interfaceC568000M9j;
        this.s0 = str;
        this.l3 = aIGCUgcFusionToolsUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS108S1300000_9(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent2, AICreationTaskInfo aICreationTaskInfo, String str, Continuation<? super C416630GFe> continuation) {
        super(2);
        this.$t = continuation;
        this.l3 = unifyAIGCEditTaskLogicComponent;
        this.l2 = unifyAIGCEditTaskLogicComponent2;
        this.s0 = aICreationTaskInfo;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS108S1300000_9(InterfaceC757120TgB interfaceC757120TgB, CutSameTemplateLogicPresenter cutSameTemplateLogicPresenter, String str, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l2 = interfaceC757120TgB;
        this.l3 = cutSameTemplateLogicPresenter;
        this.s0 = str;
        this.l1 = activity;
    }
}
