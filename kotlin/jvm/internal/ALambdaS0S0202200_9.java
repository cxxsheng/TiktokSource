package kotlin.jvm.internal;

import X.C500380Jd3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S0202200_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public long j5;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0202200_9 aLambdaS0S0202200_9, Object obj) {
        String shootWay;
        String enterFrom;
        String creationId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS0S0202200_9.l1));
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) aLambdaS0S0202200_9.l1));
        creativeMobEvent.appendParam("is_stream_edit", Boolean.valueOf(VideoPublishEditModelExtKt.LJLJJI((VideoPublishEditModel) aLambdaS0S0202200_9.l1)));
        EditReportModel editReportModel = ((VideoPublishEditModel) aLambdaS0S0202200_9.l1).getEditReportModel();
        String enterMethod = null;
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditReportModel editReportModel2 = ((VideoPublishEditModel) aLambdaS0S0202200_9.l1).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        EditContextModel editContextModel = ((VideoPublishEditModel) aLambdaS0S0202200_9.l1).getEditContextModel();
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("step", aLambdaS0S0202200_9.i3);
        creativeMobEvent.appendParam("cost_time", aLambdaS0S0202200_9.j4 - aLambdaS0S0202200_9.j5);
        creativeMobEvent.appendParam("status", aLambdaS0S0202200_9.i2);
        EditReportModel editReportModel3 = ((VideoPublishEditModel) aLambdaS0S0202200_9.l1).getEditReportModel();
        if (editReportModel3 != null) {
            enterMethod = editReportModel3.getEnterMethod();
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((VideoPublishEditModel) aLambdaS0S0202200_9.l1).fromDraft()));
        creativeMobEvent.appendParam("is_infini", "0");
        creativeMobEvent.appendParam("social_express_type", (Integer) aLambdaS0S0202200_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0202200_9 aLambdaS0S0202200_9, Object obj) {
        String shootWay;
        String enterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S0202200_9.l0));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S0202200_9.l0));
        String creationId = ((CreationData) aLambdaS0S0202200_9.l0).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("is_stream_edit", Boolean.valueOf(CreationReviewerExtKt.n((CreationData) aLambdaS0S0202200_9.l0)));
        creativeMobEvent.appendParam("step", aLambdaS0S0202200_9.i2);
        creativeMobEvent.appendParam("cost_time", aLambdaS0S0202200_9.j4 - aLambdaS0S0202200_9.j5);
        creativeMobEvent.appendParam("status", aLambdaS0S0202200_9.i3);
        EditReportModel editReportModel = ((CreationData) aLambdaS0S0202200_9.l0).getEditReportModel();
        String enterMethod = null;
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        EditReportModel editReportModel2 = ((CreationData) aLambdaS0S0202200_9.l0).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        EditReportModel editReportModel3 = ((CreationData) aLambdaS0S0202200_9.l0).getEditReportModel();
        if (editReportModel3 != null) {
            enterMethod = editReportModel3.getEnterMethod();
        }
        creativeMobEvent.appendParam("enter_method", enterMethod);
        creativeMobEvent.appendParam("is_draft", Boolean.valueOf(((CreationData) aLambdaS0S0202200_9.l0).fromDraft()));
        creativeMobEvent.appendParam("is_infini", ProfileManager.VERSION);
        creativeMobEvent.appendParam("social_express_type", (Integer) aLambdaS0S0202200_9.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0202200_9(CreationData creationData, int i, long j, long j2, int i2, Integer num, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = creationData;
        this.i2 = i;
        this.j4 = j;
        this.j5 = j2;
        this.i3 = i2;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0202200_9(VideoPublishEditModel videoPublishEditModel, int i, long j, long j2, int i2, Integer num, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = videoPublishEditModel;
        this.i3 = i;
        this.j4 = j;
        this.j5 = j2;
        this.i2 = i2;
        this.l0 = num;
    }
}
