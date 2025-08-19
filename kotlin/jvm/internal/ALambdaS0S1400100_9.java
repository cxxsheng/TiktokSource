package kotlin.jvm.internal;

import X.C0GJT;
import X.C0GOG;
import X.C1289670jYY;
import X.C425370GfM;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniTimeStampData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.DraftRestorerFrom;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.CreativeInfiniServiceImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S1400100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1400100_9 aLambdaS0S1400100_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C0GOG.LIZ(creativeMobEvent, (ShortVideoContext) aLambdaS0S1400100_9.l4, (Effect) aLambdaS0S1400100_9.l1);
        creativeMobEvent.appendParam("click_type", aLambdaS0S1400100_9.s0);
        creativeMobEvent.appendParam("duration", aLambdaS0S1400100_9.j5);
        creativeMobEvent.appendParam("error_code", (Integer) aLambdaS0S1400100_9.l2);
        creativeMobEvent.appendParam("group_id", ((ShortVideoContext) aLambdaS0S1400100_9.l4).getEditReportModel().getLastItemId());
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        C425370GfM.LIZ(creativeMobEvent, CreativeBizCoreMobEventName.EXIT_AI_CREATE_QUEUE, ((ShortVideoContext) aLambdaS0S1400100_9.l4).getEditReportModel().getCreativeRecommendmobModel());
        Map map = (Map) aLambdaS0S1400100_9.l3;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1400100_9 aLambdaS0S1400100_9, Object obj) {
        EditReportModel editReportModel;
        InfiniProjectData editorData;
        CreationData creationData = (CreationData) obj;
        if (creationData != null) {
            creationData.setRestoreType(1);
            creationData.setFromDraft(true);
            EditReportModel editReportModel2 = creationData.getEditReportModel();
            if (editReportModel2 != null) {
                editReportModel2.setEnterMethod(aLambdaS0S1400100_9.s0);
            }
            ((CreativeInfiniServiceImpl) aLambdaS0S1400100_9.l4).getClass();
            CreativeInfiniServiceImpl.LJJJJ(creationData);
            if (((DraftLoadFrom) aLambdaS0S1400100_9.l2).getEditDraftFrom() == 5 && EditorPerfOptSwitch.LIZ().getEditPublishReeditClearTimesOpt() && (editorData = creationData.getEditorData()) != null) {
                editorData.setTimeStamp(new InfiniTimeStampData());
            }
            if (((DraftLoadFrom) aLambdaS0S1400100_9.l2).getEditDraftFrom() == 18 && (editReportModel = creationData.getEditReportModel()) != null) {
                String str = "lora_ai_record_page";
                if (!Intrinsics.areEqual(aLambdaS0S1400100_9.s0, "lora_ai_record_page")) {
                    str = "click_draft_entrance";
                }
                editReportModel.setEnterFrom(str);
            }
            ((C0GJT) aLambdaS0S1400100_9.l3).LIZJ(creationData, DraftRestorerFrom.LAUNCH_FROM_DRAFT);
            ((C0GJT) aLambdaS0S1400100_9.l3).LIZIZ(creationData);
            CreativeInfiniServiceImpl.LJJJJI((AwemeDraft) aLambdaS0S1400100_9.l1, 0, aLambdaS0S1400100_9.j5);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1400100_9(String str, CreativeInfiniServiceImpl creativeInfiniServiceImpl, DraftLoadFrom draftLoadFrom, C0GJT c0gjt, AwemeDraft awemeDraft, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l4 = creativeInfiniServiceImpl;
        this.l2 = draftLoadFrom;
        this.l3 = c0gjt;
        this.l1 = awemeDraft;
        this.j5 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1400100_9) (LINE:117702667) kotlin.jvm.internal.ALambdaS0S1400100_9.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S1400100_9(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Effect effect, String str, long j, Integer num, Map<String, ? extends Object> map) {
        Object obj;
        super(1);
        this.$t = map;
        this.l4 = shortVideoContext;
        this.l1 = shortVideoContext2;
        this.s0 = effect;
        this.j5 = str;
        this.l2 = obj;
        this.l3 = num;
    }
}
