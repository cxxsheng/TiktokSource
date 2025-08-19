package kotlin.jvm.internal;

import X.C0T3F;
import X.C0T5L;
import X.C0T71;
import X.C0TCG;
import X.C0TEN;
import X.C0TF3;
import X.C0TKB;
import X.C0TWM;
import X.C0TWO;
import X.C0TWP;
import X.C0U9G;
import X.C0UBK;
import X.C0UBL;
import X.C0UBM;
import X.C0UC3;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C500380Jd3;
import X.C503050JhM;
import X.C694510R5y;
import X.C722060SDx;
import X.C756900Tfp;
import X.C760830TmA;
import X.InterfaceC428140Gjp;
import X.InterfaceC747030TBy;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.NewTemplateViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishTaskError;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.utils.InfiniProductPackCoverTask;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPerfComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS46S0100100_18 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(long j, C0TWM c0twm, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c0twm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(long j, NewTemplateViewModel newTemplateViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = newTemplateViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS46S0100100_18) kotlin.jvm.internal.ALambdaS46S0100100_18.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS46S0100100_18) kotlin.jvm.internal.ALambdaS46S0100100_18.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS46S0100100_18, kotlin.jvm.internal.Lambda] */
    public ALambdaS46S0100100_18(long j, long j2, Ref.ObjectRef<C0U9G> objectRef) {
        long j3;
        Object obj;
        lambda.$t = objectRef;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS46S0100100_18.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS46S0100100_18.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS46S0100100_18.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        ((InfiniProductPackCoverTask) aLambdaS46S0100100_18.l0).LIZIZ(1, aLambdaS46S0100100_18.j1, ((C503050JhM) obj).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        ((C760830TmA) aLambdaS46S0100100_18.l0).LIZIZ(1, aLambdaS46S0100100_18.j1, ((C503050JhM) obj).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        C760830TmA c760830TmA = (C760830TmA) aLambdaS46S0100100_18.l0;
        c760830TmA.LIZIZ(2, aLambdaS46S0100100_18.j1, c760830TmA.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS46S0100100_18.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS46S0100100_18.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("enter_from", ((ImageTemplateScene) aLambdaS46S0100100_18.l0).getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("tarot_pre_copy_task", "SaveDraft");
        String str = ((C0TWM) aLambdaS46S0100100_18.l0).LIZIZ.LIZJ;
        Intrinsics.checkNotNull(str);
        creativeMobEvent.appendParam("file_size", new File(str).length());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
        C0U9G c0u9g = (C0U9G) ((Ref.ObjectRef) aLambdaS46S0100100_18.l0).element;
        int i = 1;
        if (c0u9g != null && (effect = c0u9g.LIZLLL) != null && GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(effect)) {
            i = 5;
        }
        creativeMobEvent.appendParam("template_type", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        InfiniProductPackCoverTask infiniProductPackCoverTask = (InfiniProductPackCoverTask) aLambdaS46S0100100_18.l0;
        infiniProductPackCoverTask.getClass();
        C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
        String creationId = infiniProductPackCoverTask.LJ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        infiniProductPackCoverTask.LIZIZ(2, aLambdaS46S0100100_18.j1, c0tkbLJIIJJI.LJJII(infiniProductPackCoverTask.LIZJ.getData(), creationId));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        String strLIZJ;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((XBizEvent) aLambdaS46S0100100_18.l0).LIZ);
        creativeMobEvent.appendParam("duration", aLambdaS46S0100100_18.j1);
        XBizEvent xBizEvent = (XBizEvent) aLambdaS46S0100100_18.l0;
        if (xBizEvent instanceof C0T71) {
            strLIZJ = ((C0T71) xBizEvent).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "error";
            }
        } else {
            strLIZJ = "old_event";
        }
        creativeMobEvent.appendParam("event_type", strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        C0UBL c0ubl = (C0UBL) obj;
        if (c0ubl instanceof C0UBK) {
            ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[loadTemplateResource:callback.onComplete] onComplete total cost: ");
            sb.append(System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
            String strRelease = StringBuilderCache.release(sb);
            imageTemplateUtils.getClass();
            ImageTemplateUtils.LJI(strRelease);
            ((C0UC3) aLambdaS46S0100100_18.l0).onComplete(c0ubl);
        } else if (c0ubl instanceof C0UBM) {
            ((C0UC3) aLambdaS46S0100100_18.l0).onComplete(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("tarot_pre_copy_task", "SaveDraft");
        creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((C0TWM) aLambdaS46S0100100_18.l0).LIZIZ.LIZ);
        C0TWP c0twp = ((C0TWM) aLambdaS46S0100100_18.l0).LIZ;
        Intrinsics.checkNotNull(c0twp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.arrow.model.ArrowStatus.Failed");
        creativeMobEvent.appendParam("error_desc", String.valueOf(((C0TWO) c0twp).LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniNextComponent) aLambdaS46S0100100_18.l0).e.setValue(InfiniNextApi.LeaveEditEvent.TO_NORMAL_PUBLISH);
        InfiniNextComponent infiniNextComponent = (InfiniNextComponent) aLambdaS46S0100100_18.l0;
        infiniNextComponent.s = infiniNextComponent.z0().r5();
        ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().getEditorData().getTimeStamp().recordGoNextTime(aLambdaS46S0100100_18.j1, System.currentTimeMillis());
        ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().getPublishMobData().setUploadSpeedInfo(UploadSpeedProbe.LIZIZ());
        CreationData creationData = ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData();
        Activity activity = C2274291DtI.LJ((InfiniNextComponent) aLambdaS46S0100100_18.l0);
        StartPublishPageFrom from = StartPublishPageFrom.EDIT;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        C756900Tfp.LIZ().LJJII(activity, new PublishPageParams(C722060SDx.LIZIZ(creationData, null, null, 3), OldIntentData.LIZ(C0T5L.LIZ(), "infini_edit"), from, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        CreationData it = (CreationData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniNextComponent) aLambdaS46S0100100_18.l0).e.setValue(InfiniNextApi.LeaveEditEvent.TO_SAVE_EDIT);
        InfiniNextComponent infiniNextComponent = (InfiniNextComponent) aLambdaS46S0100100_18.l0;
        infiniNextComponent.s = infiniNextComponent.z0().r5();
        ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().getEditorData().getTimeStamp().recordGoNextTime(aLambdaS46S0100100_18.j1, System.currentTimeMillis());
        ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().getPublishMobData().setUploadSpeedInfo(UploadSpeedProbe.LIZIZ());
        CreationData creationData = ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData();
        Activity activity = C2274291DtI.LJ((InfiniNextComponent) aLambdaS46S0100100_18.l0);
        StartPublishPageFrom from = StartPublishPageFrom.SAVE_EDIT;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        C756900Tfp.LIZ().LJIJI(activity, new PublishPageParams(C722060SDx.LIZIZ(creationData, null, null, 3), OldIntentData.LIZ(C0T5L.LIZ(), "infini_edit"), from, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData().fromDraft()));
        creativeMobEvent.appendParam("tab_name", CreationReviewerExtKt.LJLJJL(((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniNextComponent) aLambdaS46S0100100_18.l0).getCreationData()));
        creativeMobEvent.appendParam("since_first_frame", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("first_time", Boolean.valueOf(((InfiniNextComponent) aLambdaS46S0100100_18.l0).D));
        creativeMobEvent.appendParam("font_load_count", C0T3F.LIZIZ.size());
        creativeMobEvent.appendParam("is_infini", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        long nLEFirstToNFrameRenderCost;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (((InfiniPerfComponent) aLambdaS46S0100100_18.l0).e.getTimeStamp().getNLEFirstToNFrameRenderCost() < 0) {
            ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).e.getTimeStamp().recordNLETopNFrame(System.currentTimeMillis());
            nLEFirstToNFrameRenderCost = ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).e.getTimeStamp().getNLEFirstToNFrameRenderCost();
        } else {
            nLEFirstToNFrameRenderCost = ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).e.getTimeStamp().getNLEFirstToNFrameRenderCost();
        }
        long userFirstFrameDuration = ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).e.getTimeStamp().getUserFirstFrameDuration();
        creativeMobEvent.appendParam("creation_id", ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c.getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("prop_list", CreationReviewerExtKt.LJJIJIIJI(((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c));
        creativeMobEvent.appendParam("enter_from", ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("first_frame_duration", aLambdaS46S0100100_18.j1);
        creativeMobEvent.appendParam("first_to_sensorial_play_frame_duration", nLEFirstToNFrameRenderCost);
        creativeMobEvent.appendParam("sensorial_play_frame_total_duration", userFirstFrameDuration);
        creativeMobEvent.appendParam("pre_page", ((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c.getEditorData().getEditorPrePage());
        creativeMobEvent.appendParam("tab_name", CreationReviewerExtKt.LJLJJL(((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPerfComponent) aLambdaS46S0100100_18.l0).c));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        String message;
        String str;
        Throwable th = (Throwable) obj;
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        PrePublishHelper.LJI(false, message, ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).f12606t, false, ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).z0().getBusinessType(), C0TEN.LJIILJJIL(((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).z0()), System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
        C694510R5y<DraftAndPublishApi.EventType> c694510R5y = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).u;
        DraftAndPublishApi.EventType eventType = DraftAndPublishApi.EventType.ON_PRE_PUBLISH_FAIL;
        c694510R5y.LJI(eventType);
        InterfaceC747030TBy interfaceC747030TByA0 = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).A0();
        if (interfaceC747030TByA0 != null) {
            interfaceC747030TByA0.BG0(eventType);
        }
        if (th instanceof PrePublishTaskError) {
            DraftAndPublishComponent draftAndPublishComponent = (DraftAndPublishComponent) aLambdaS46S0100100_18.l0;
            draftAndPublishComponent.getClass();
            if (Intrinsics.areEqual(th, PrePublishTaskError.OtherPrePublishTaskCheckError.INSTANCE)) {
                InterfaceC428140Gjp interfaceC428140GjpS0 = draftAndPublishComponent.s0();
                if (interfaceC428140GjpS0 != null) {
                    String[] strArr = new String[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("编辑页预发布：");
                    PublishTask prestartPublishTask = PublishScheduler.getPrestartPublishTask();
                    Intrinsics.checkNotNull(prestartPublishTask);
                    if (prestartPublishTask.a.getPrePublishType() == 2) {
                        str = "预上传";
                    } else {
                        str = "预合成";
                    }
                    sb.append(str);
                    strArr[0] = StringBuilderCache.release(sb);
                    interfaceC428140GjpS0.z30(true, strArr);
                }
            } else {
                draftAndPublishComponent.q.LIZIZ(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS46S0100100_18 aLambdaS46S0100100_18, Object obj) {
        String str;
        PublishModel publishModel = (PublishModel) obj;
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        int prePublishType = publishModel.getPrePublishType();
        PrePublishHelper.LIZ.LIZJ("checkPrePublishTypeSafely");
        boolean z = false;
        if (prePublishType != 1 && prePublishType != 2) {
            C694510R5y<DraftAndPublishApi.EventType> c694510R5y = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).u;
            DraftAndPublishApi.EventType eventType = DraftAndPublishApi.EventType.ON_PRE_PUBLISH_FAIL;
            c694510R5y.LJI(eventType);
            InterfaceC747030TBy interfaceC747030TByA0 = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).A0();
            if (interfaceC747030TByA0 != null) {
                interfaceC747030TByA0.BG0(eventType);
            }
            PrePublishHelper.LJI(false, "last_type_check", ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).f12606t, false, ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).z0().getBusinessType(), C0TEN.LJIILJJIL(((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).z0()), System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
        } else {
            PreStartPublishServiceFrom preStartPublishServiceFrom = PreStartPublishServiceFrom.PUBLISH_PAGE;
            Intrinsics.checkNotNull(publishModel);
            PublishScheduler.prestartOnePublsihTask(preStartPublishServiceFrom, publishModel, "infini_publishPage");
            C694510R5y<DraftAndPublishApi.EventType> c694510R5y2 = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).u;
            DraftAndPublishApi.EventType eventType2 = DraftAndPublishApi.EventType.ON_PRE_PUBLISH_START;
            c694510R5y2.LJI(eventType2);
            InterfaceC747030TBy interfaceC747030TByA02 = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).A0();
            if (interfaceC747030TByA02 != null) {
                interfaceC747030TByA02.BG0(eventType2);
            }
            ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).q.LIZJ("start pre publish");
            C1G59.LJ(ToolsLogBusiness.EditPrePublish.INSTANCE);
            InterfaceC428140Gjp interfaceC428140GjpS0 = ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).s0();
            if (interfaceC428140GjpS0 != null) {
                String[] strArr = new String[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("发布页预发布：");
                DraftAndPublishComponent draftAndPublishComponent = (DraftAndPublishComponent) aLambdaS46S0100100_18.l0;
                int prePublishType2 = publishModel.getPrePublishType();
                draftAndPublishComponent.getClass();
                if (prePublishType2 == 2) {
                    str = "预上传";
                } else {
                    str = "预合成";
                }
                sb.append(str);
                strArr[0] = StringBuilderCache.release(sb);
                interfaceC428140GjpS0.z30(true, strArr);
            }
            DraftAndPublishComponent draftAndPublishComponent2 = (DraftAndPublishComponent) aLambdaS46S0100100_18.l0;
            C0TCG c0tcg = (C0TCG) draftAndPublishComponent2.i.getValue(draftAndPublishComponent2, DraftAndPublishComponent.v[8]);
            if (c0tcg != null) {
                if (publishModel.getPrePublishType() == 2) {
                    z = true;
                }
                c0tcg.showScene(z);
            }
            PrePublishHelper.LJI(true, null, ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).f12606t, false, ((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).z0().getBusinessType(), C0TEN.LJIILJJIL(((DraftAndPublishComponent) aLambdaS46S0100100_18.l0).z0()), System.currentTimeMillis() - aLambdaS46S0100100_18.j1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS46S0100100_18 r19, java.lang.Object r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS46S0100100_18.invoke$2(kotlin.jvm.internal.ALambdaS46S0100100_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(InfiniProductPackCoverTask infiniProductPackCoverTask, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniProductPackCoverTask;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(InfiniNextComponent infiniNextComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniNextComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(DraftAndPublishComponent draftAndPublishComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = draftAndPublishComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(C760830TmA c760830TmA, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c760830TmA;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(XBizEvent xBizEvent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = xBizEvent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(InfiniPerfComponent infiniPerfComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniPerfComponent;
        this.j1 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS46S0100100_18) (LINE:50855939) kotlin.jvm.internal.ALambdaS46S0100100_18.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS46S0100100_18) (LINE:50855941) kotlin.jvm.internal.ALambdaS46S0100100_18.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS46S0100100_18, kotlin.jvm.internal.Lambda] */
    public ALambdaS46S0100100_18(long j, long j2, C0UC3<C0UBK> c0uc3) {
        long j3;
        Object obj;
        lambda.$t = c0uc3;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0100100_18(long j, ImageTemplateScene imageTemplateScene, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = imageTemplateScene;
    }
}
