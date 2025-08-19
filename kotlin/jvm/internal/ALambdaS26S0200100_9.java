package kotlin.jvm.internal;

import X.C0GFS;
import X.C0GWI;
import X.C0GYJ;
import X.C0TMK;
import X.C0TV9;
import X.C1339120kqJ;
import X.C1879630yu6;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C389101Wk;
import X.C418750GNi;
import X.C418760GNj;
import X.C418770GNk;
import X.C425060Ger;
import X.C426470Gh8;
import X.C426560GhH;
import X.C426770Ghc;
import X.C426860Ghl;
import X.C428090Gjk;
import X.C711530Roq;
import X.InterfaceC426440Gh5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcRetryState;
import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcVideoTemplateBusinessKt;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.tc21.def.RedPacketCouponStatus;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS26S0200100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0200100_9(AICreationTaskInfo aICreationTaskInfo, long j, InfiniSaveDraftComponent infiniSaveDraftComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = aICreationTaskInfo;
        this.j2 = j;
        this.l1 = infiniSaveDraftComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0200100_9(Effect effect, long j, RecordStickerEntrancePresenter recordStickerEntrancePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.j2 = j;
        this.l1 = recordStickerEntrancePresenter;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        TemplateMob.LJIIJ(0, null);
        AigcVideoTemplateBusinessKt.LIZJ((Function0) aLambdaS26S0200100_9.l0, (C0GYJ) aLambdaS26S0200100_9.l1, aLambdaS26S0200100_9.j2, false, 16);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS26S0200100_9.j2);
        creativeMobEvent.appendParam("tarot_result_size", ((List) aLambdaS26S0200100_9.l0).size());
        creativeMobEvent.appendParam("video_info_size", ((List) aLambdaS26S0200100_9.l1).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        TemplateMob.LJIIJ(1, msg);
        AigcVideoTemplateBusinessKt.LIZ((C0GYJ) aLambdaS26S0200100_9.l1, aLambdaS26S0200100_9.j2, (Function1) aLambdaS26S0200100_9.l0, msg, "", AigcRetryState.CAN_RETRY_AIGC_REQUEST.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        TemplateMob.LJIIIIZZ(1, msg);
        C0GYJ c0gyj = (C0GYJ) aLambdaS26S0200100_9.l1;
        long j = aLambdaS26S0200100_9.j2;
        Function1 function1 = (Function1) aLambdaS26S0200100_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigcProcess error, msg:");
        sb.append(msg);
        AigcVideoTemplateBusinessKt.LIZ(c0gyj, j, function1, StringBuilderCache.release(sb), "", AigcRetryState.CAN_RETRY_AIGC_REQUEST.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        TemplateMob.LJIILIIL(1, msg);
        C0GYJ c0gyj = (C0GYJ) aLambdaS26S0200100_9.l1;
        long j = aLambdaS26S0200100_9.j2;
        Function1 function1 = (Function1) aLambdaS26S0200100_9.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigcPrepare tos error ");
        sb.append(msg);
        AigcVideoTemplateBusinessKt.LIZ(c0gyj, j, function1, StringBuilderCache.release(sb), "", AigcRetryState.CAN_RETRY_AIGC_REQUEST.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String taskId = ((AICreationTaskInfo) aLambdaS26S0200100_9.l0).getTaskId();
        int aITypeScene = IAICreationQueueServiceKt.getAITypeScene(Integer.valueOf(((AICreationTaskInfo) aLambdaS26S0200100_9.l0).getAigcType()));
        AICreationQueueStateHandlerKt.LIZLLL(aLambdaS26S0200100_9.j2, false, taskId, ((AICreationTaskInfo) aLambdaS26S0200100_9.l0).getEffectId(), aITypeScene, Integer.valueOf(((AICreationTaskInfo) aLambdaS26S0200100_9.l0).getMediaType().getValue()), "update to normal draft", 5, -100009, ((InfiniSaveDraftComponent) aLambdaS26S0200100_9.l1).b.getEditReportModel().getContentSource());
        C1G59.LJII(C0GFS.LIZIZ, "ai_creation_async", "aigc_unify: update Async Video Draft, failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadFirst ");
        sb.append(((AICategory) aLambdaS26S0200100_9.l0).getName());
        sb.append(" success");
        ToolsLogUtil.d(c1339120kqJ, "AITemplateFetcher", StringBuilderCache.release(sb));
        ((HashMap) ((C0GWI) aLambdaS26S0200100_9.l1).LJI).put(((AICategory) aLambdaS26S0200100_9.l0).getName(), it);
        ((HashMap) ((C0GWI) aLambdaS26S0200100_9.l1).LJII).put(((AICategory) aLambdaS26S0200100_9.l0).getName(), Long.valueOf(System.currentTimeMillis() - aLambdaS26S0200100_9.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadFirst ");
        sb.append(((AICategory) aLambdaS26S0200100_9.l0).getName());
        sb.append(" success");
        ToolsLogUtil.d(c1339120kqJ, "AITemplateFetcher", StringBuilderCache.release(sb));
        ((HashMap) ((C0GWI) aLambdaS26S0200100_9.l1).LJI).put(((AICategory) aLambdaS26S0200100_9.l0).getName(), it);
        ((HashMap) ((C0GWI) aLambdaS26S0200100_9.l1).LJII).put(((AICategory) aLambdaS26S0200100_9.l0).getName(), Long.valueOf(System.currentTimeMillis() - aLambdaS26S0200100_9.j2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("prop_id", ((Effect) aLambdaS26S0200100_9.l0).getEffectId());
        boolean z = true;
        creativeMobEvent.appendParam("status", 1);
        if (RecordStickerEntrancePresenter.LJIILIIL) {
            RecordStickerEntrancePresenter.LJIILIIL = false;
        } else {
            z = false;
        }
        creativeMobEvent.appendParam("cold_start", Boolean.valueOf(z));
        creativeMobEvent.appendParam("duration", aLambdaS26S0200100_9.j2);
        creativeMobEvent.appendParam("shoot_way", ((RecordStickerEntrancePresenter) aLambdaS26S0200100_9.l1).LIZIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((RecordStickerEntrancePresenter) aLambdaS26S0200100_9.l1).LIZIZ.F);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        C389101Wk response = (C389101Wk) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        int iLIZ = response.LIZ();
        if (iLIZ == RedPacketCouponStatus.C_AVAILABLE.getValue()) {
            ((RedPacketInfo) aLambdaS26S0200100_9.l1).setRedPacketId(null);
            ((Function1) aLambdaS26S0200100_9.l0).invoke("");
        } else if (iLIZ == RedPacketCouponStatus.C_UNAVAILABLE.getValue()) {
            ((RedPacketInfo) aLambdaS26S0200100_9.l1).setCouponId(null);
            ((RedPacketInfo) aLambdaS26S0200100_9.l1).setRedPacketId(null);
            ((Function1) aLambdaS26S0200100_9.l0).invoke(C426770Ghc.LIZ(R.string.__res_0x7f1138c4));
        } else {
            ((RedPacketInfo) aLambdaS26S0200100_9.l1).setCouponId(null);
            ((RedPacketInfo) aLambdaS26S0200100_9.l1).setRedPacketId(null);
            ((Function1) aLambdaS26S0200100_9.l0).invoke(C426770Ghc.LIZ(R.string.__res_0x7f1138c3));
        }
        RedPacketMonitorHelper.LIZLLL(System.currentTimeMillis() - aLambdaS26S0200100_9.j2, Integer.valueOf(response.LIZ()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        boolean z;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS26S0200100_9.l0));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS26S0200100_9.l0));
        creativeMobEvent.appendParam("shoot_way", C0TMK.LIZIZ((CreationData) aLambdaS26S0200100_9.l0));
        creativeMobEvent.appendParam("enter_from", VideoPublishEditModelExtKt.LJJIJ((CreationData) aLambdaS26S0200100_9.l0));
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(CreationReviewerExtKt.LLLIIII((CreationData) aLambdaS26S0200100_9.l0)));
        C711530Roq mediaCount = ((CreationData) aLambdaS26S0200100_9.l0).getEditorData().getMediaCount();
        int i = mediaCount.LIZ;
        creativeMobEvent.appendParam("pic_cnt", mediaCount.LIZIZ);
        creativeMobEvent.appendParam("video_cnt", i);
        if (((C428090Gjk) aLambdaS26S0200100_9.l1) != null) {
            z = true;
        } else {
            z = false;
        }
        creativeMobEvent.appendParam("has_error", Boolean.valueOf(z));
        C428090Gjk c428090Gjk = (C428090Gjk) aLambdaS26S0200100_9.l1;
        if (c428090Gjk != null) {
            creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c428090Gjk.LIZIZ);
            creativeMobEvent.appendParam("check_type", ((C428090Gjk) aLambdaS26S0200100_9.l1).LIZLLL);
        }
        creativeMobEvent.appendParam("duration", aLambdaS26S0200100_9.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        Throwable th = (Throwable) obj;
        C426560GhH c426560GhHLIZ = ((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[save]: ");
        Intrinsics.checkNotNull(th);
        sb.append(C0TV9.LIZ(th));
        c426560GhHLIZ.LIZIZ(StringBuilderCache.release(sb));
        C426860Ghl.LIZIZ(((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ, CurdTrackNode.SAVE, String.valueOf(((DraftSaveFrom) aLambdaS26S0200100_9.l0).getUniqueCode()), DraftTrackEvent.NodeStatus.ERROR, th.getMessage(), null);
        DraftMobService.LJIIIIZZ(-1L, ((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ, th.getMessage(), (DraftSaveFrom) aLambdaS26S0200100_9.l0, aLambdaS26S0200100_9.j2, null, th, 96);
        C426560GhH c426560GhHLIZ2 = ((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("creation id = ");
        sb2.append(((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ.LJJIII());
        sb2.append(" save failed, errorMsg = ");
        sb2.append(th.getMessage());
        c426560GhHLIZ2.LIZ(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        List list = (List) obj;
        C426860Ghl.LIZIZ(((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ, CurdTrackNode.SAVE, String.valueOf(((DraftSaveFrom) aLambdaS26S0200100_9.l0).getUniqueCode()), DraftTrackEvent.NodeStatus.SUCCESS, null, null);
        SaveDraftTask saveDraftTask = (SaveDraftTask) aLambdaS26S0200100_9.l1;
        DraftMobService.LJIIIIZZ(0L, saveDraftTask.LIZIZ, "success", (DraftSaveFrom) aLambdaS26S0200100_9.l0, aLambdaS26S0200100_9.j2, (VideoPublishEditModel) saveDraftTask.LIZ.LIZJ, null, BalanceExecutionNormalLow.ID);
        if (((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZJ) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            draftServiceOld.getDataWatcher().notifyDraftUpdate(((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ);
            C2317371Fga.LJJIII.LJJIIZ();
            draftServiceOld.getDataWatcher().notifyDraftSave(((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ);
        }
        InfiniDraftService infiniDraftService = InfiniDraftService.LIZ;
        AwemeDraft awemeDraft = ((SaveDraftTask) aLambdaS26S0200100_9.l1).LIZIZ;
        DraftSaveFrom draftSaveFrom = (DraftSaveFrom) aLambdaS26S0200100_9.l0;
        infiniDraftService.getClass();
        InfiniDraftService.LIZLLL(draftSaveFrom, awemeDraft);
        ThreadExtensionKt.LIZIZ(new ALambdaS283S0300000_9((SaveDraftTask) aLambdaS26S0200100_9.l1, (SaveDraftTask) aLambdaS26S0200100_9.l0, (DraftSaveFrom) list, (List<C426470Gh8<InterfaceC426440Gh5>>) 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS26S0200100_9 aLambdaS26S0200100_9, Object obj) {
        Integer numInvoke;
        String strInvoke;
        CharSequence charSequenceInvoke;
        long jLongValue;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingStateE0;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayInvoke;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneTypeInvoke;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryStateInvoke;
        int iIntValue;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        Boolean boolInvoke;
        String strInvoke2;
        boolean zBooleanValue4;
        C418750GNi c418750GNi;
        CharSequence charSequenceInvoke2;
        int iIntValue2;
        C418770GNk setState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Function0<Integer> function0 = ((C418760GNj) aLambdaS26S0200100_9.l0).LIZIZ;
        String strInvoke3 = null;
        if (function0 != null) {
            numInvoke = function0.invoke();
        } else {
            numInvoke = null;
        }
        Function0<String> function02 = ((C418760GNj) aLambdaS26S0200100_9.l0).LIZ;
        if (function02 != null) {
            strInvoke = function02.invoke();
        } else {
            strInvoke = null;
        }
        Function0<? extends CharSequence> function03 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIIL;
        if (function03 != null) {
            charSequenceInvoke = function03.invoke();
        } else {
            charSequenceInvoke = null;
        }
        Function0<? extends UnifyAIGCEditLoadingState> function04 = ((C418760GNj) aLambdaS26S0200100_9.l0).LIZLLL;
        if (function04 == null || (unifyAIGCEditLoadingStateE0 = function04.invoke()) == null) {
            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) aLambdaS26S0200100_9.l1;
            Function0<Long> function05 = ((C418760GNj) aLambdaS26S0200100_9.l0).LIZJ;
            if (function05 != null) {
                jLongValue = function05.invoke().longValue();
            } else {
                jLongValue = -1;
            }
            unifyAIGCEditLoadingStateE0 = unifyAIGCEditLoadingUIComponent.E0(jLongValue);
        }
        Function0<? extends UnifyAIGCLoadingSceneDisplay> function06 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJ;
        if (function06 == null || (unifyAIGCLoadingSceneDisplayInvoke = function06.invoke()) == null) {
            unifyAIGCLoadingSceneDisplayInvoke = UnifyAIGCLoadingSceneDisplay.PROP;
        }
        Function0<? extends UnifyAIGCLoadingSceneType> function07 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJFF;
        if (function07 != null) {
            unifyAIGCLoadingSceneTypeInvoke = function07.invoke();
        } else {
            unifyAIGCLoadingSceneTypeInvoke = null;
        }
        Function0<? extends UnifyAIGCEditLoadingRetryState> function08 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJI;
        if (function08 != null) {
            unifyAIGCEditLoadingRetryStateInvoke = function08.invoke();
        } else {
            unifyAIGCEditLoadingRetryStateInvoke = null;
        }
        Function0<Integer> function09 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJII;
        boolean z = false;
        if (function09 != null) {
            iIntValue = function09.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        Function0<Boolean> function010 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIIIIZZ;
        if (function010 != null) {
            zBooleanValue = function010.invoke().booleanValue();
        } else {
            zBooleanValue = true;
        }
        Function0<Boolean> function011 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIIIZ;
        if (function011 != null) {
            zBooleanValue2 = function011.invoke().booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        Function0<Boolean> function012 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIIJ;
        if (function012 != null) {
            zBooleanValue3 = function012.invoke().booleanValue();
        } else {
            zBooleanValue3 = true;
        }
        Function0<Boolean> function013 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIIJJI;
        if (function013 != null) {
            boolInvoke = function013.invoke();
        } else {
            boolInvoke = null;
        }
        Function0<String> function014 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIILIIL;
        if (function014 != null) {
            strInvoke2 = function014.invoke();
        } else {
            strInvoke2 = null;
        }
        Function0<Boolean> function015 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIILJJIL;
        if (function015 != null) {
            zBooleanValue4 = function015.invoke().booleanValue();
        } else {
            zBooleanValue4 = false;
        }
        Function0<C418750GNi> function016 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIILL;
        if (function016 == null || (c418750GNi = function016.invoke()) == null) {
            c418750GNi = new C418750GNi(false, (List) null, 7);
        }
        Function0<? extends CharSequence> function017 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIILLIIL;
        if (function017 == null || (charSequenceInvoke2 = function017.invoke()) == null) {
            charSequenceInvoke2 = "";
        }
        Function0<String> function018 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIIZILJ;
        if (function018 != null) {
            strInvoke3 = function018.invoke();
        }
        Function0<Integer> function019 = ((C418760GNj) aLambdaS26S0200100_9.l0).LJIJ;
        if (function019 != null) {
            iIntValue2 = function019.invoke().intValue();
        } else {
            iIntValue2 = -1;
        }
        UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent2 = (UnifyAIGCEditLoadingUIComponent) aLambdaS26S0200100_9.l1;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState = unifyAIGCEditLoadingUIComponent2.getState().LJ;
        if (unifyAIGCEditLoadingState != null && unifyAIGCEditLoadingState.isLoadingState()) {
            z = true;
        }
        return C418770GNk.LIZ(setState, strInvoke, numInvoke, aLambdaS26S0200100_9.j2, charSequenceInvoke, unifyAIGCEditLoadingStateE0, unifyAIGCLoadingSceneDisplayInvoke, unifyAIGCLoadingSceneTypeInvoke, unifyAIGCEditLoadingRetryStateInvoke, null, Integer.valueOf(iIntValue), zBooleanValue, zBooleanValue2, zBooleanValue3, boolInvoke, strInvoke2, zBooleanValue4, c418750GNi, charSequenceInvoke2, strInvoke3, iIntValue2, unifyAIGCEditLoadingUIComponent2.t0(z), false, 0, 6291712);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS26S0200100_9) (LINE:67239939) kotlin.jvm.internal.ALambdaS26S0200100_9.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS26S0200100_9) (LINE:67239941) kotlin.jvm.internal.ALambdaS26S0200100_9.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS26S0200100_9, kotlin.jvm.internal.Lambda] */
    public ALambdaS26S0200100_9(long j, long j2, List<? extends C1879630yu6> list, List<? extends MediaModel> list2) {
        long j3;
        Object obj;
        lambda.$t = list2;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = list;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0200100_9(AICategory aICategory, C0GWI c0gwi, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = aICategory;
        this.l1 = c0gwi;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS26S0200100_9) (LINE:67371008) kotlin.jvm.internal.ALambdaS26S0200100_9.$t int, block:B:2:0x0000 */
    public ALambdaS26S0200100_9(Function0 function0, Function0<Unit> function02, C0GYJ c0gyj, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.l1 = function02;
        this.j2 = c0gyj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0200100_9(C418760GNj c418760GNj, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c418760GNj;
        this.l1 = unifyAIGCEditLoadingUIComponent;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0200100_9(CreationData creationData, C428090Gjk c428090Gjk, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = c428090Gjk;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS26S0200100_9) (LINE:67567623) kotlin.jvm.internal.ALambdaS26S0200100_9.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS26S0200100_9(C0GYJ c0gyj, C0GYJ c0gyj2, long j, Function1<? super C425060Ger, Unit> function1) {
        Object obj;
        super(1);
        this.$t = function1;
        this.l1 = c0gyj;
        this.j2 = c0gyj2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS26S0200100_9) (LINE:67633152) kotlin.jvm.internal.ALambdaS26S0200100_9.$t int, block:B:2:0x0000 */
    public ALambdaS26S0200100_9(RedPacketInfo redPacketInfo, RedPacketInfo redPacketInfo2, Function1<? super String, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = redPacketInfo;
        this.l0 = redPacketInfo2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0200100_9(SaveDraftTask saveDraftTask, DraftSaveFrom draftSaveFrom, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = saveDraftTask;
        this.l0 = draftSaveFrom;
        this.j2 = j;
    }
}
