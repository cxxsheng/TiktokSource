package kotlin.jvm.internal;

import X.C427770GjE;
import X.InterfaceC737870SqE;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS3S1102000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S1102000_9 aLambdaS3S1102000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("aigc_type", aLambdaS3S1102000_9.s0);
        creativeMobEvent.appendParam("role_id_list", (List) aLambdaS3S1102000_9.l1);
        int i = 1;
        if (aLambdaS3S1102000_9.i3 != 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("lora_duet_task_status", i);
        creativeMobEvent.appendParam("used_role_cnt", aLambdaS3S1102000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1102000_9 aLambdaS3S1102000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("selected_from", aLambdaS3S1102000_9.s0);
        creativeMobEvent.appendParam("at_cnt", aLambdaS3S1102000_9.i2);
        creativeMobEvent.appendParam("tag_cnt", aLambdaS3S1102000_9.i3);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC737870SqE) aLambdaS3S1102000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC737870SqE) aLambdaS3S1102000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_source", C427770GjE.LIZIZ((InterfaceC737870SqE) aLambdaS3S1102000_9.l1, "content_source"));
        creativeMobEvent.appendParam("shoot_entrance", C427770GjE.LIZIZ((InterfaceC737870SqE) aLambdaS3S1102000_9.l1, "shoot_entrance"));
        creativeMobEvent.appendParam("content_type", C427770GjE.LIZIZ((InterfaceC737870SqE) aLambdaS3S1102000_9.l1, "content_type"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1102000_9 aLambdaS3S1102000_9, Object obj) {
        String shootEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("frame_type", aLambdaS3S1102000_9.i3);
        creativeMobEvent.appendParam("extra_msg", aLambdaS3S1102000_9.s0);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS3S1102000_9.l1));
        creativeMobEvent.appendParam("aweme_type", CreationReviewerExtKt.LJJIJIL((CreationData) aLambdaS3S1102000_9.l1));
        EditReportModel editReportModel = ((CreationData) aLambdaS3S1102000_9.l1).getEditReportModel();
        String enterFrom = null;
        if (editReportModel != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        EditReportModel editReportModel2 = ((CreationData) aLambdaS3S1102000_9.l1).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", String.valueOf(aLambdaS3S1102000_9.i2));
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (CreationData) aLambdaS3S1102000_9.l1, "av_extra_video_frame");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S1102000_9 aLambdaS3S1102000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS3S1102000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS3S1102000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS3S1102000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS3S1102000_9.l1));
        int i = 1;
        if (aLambdaS3S1102000_9.i3 + aLambdaS3S1102000_9.i2 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS3S1102000_9.i2);
        creativeMobEvent.appendParam("video_cnt", aLambdaS3S1102000_9.i3);
        creativeMobEvent.appendParam("enter_from", aLambdaS3S1102000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1102000_9 aLambdaS3S1102000_9, Object obj) {
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("frame_type", aLambdaS3S1102000_9.i3);
        creativeMobEvent.appendParam("extra_msg", aLambdaS3S1102000_9.s0);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS3S1102000_9.l1;
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
        } else {
            strLJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS3S1102000_9.l1;
        if (videoPublishEditModel2 != null) {
            numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel2));
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("aweme_type", numValueOf);
        VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS3S1102000_9.l1;
        if (videoPublishEditModel3 != null && (editReportModel2 = videoPublishEditModel3.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) aLambdaS3S1102000_9.l1;
        if (videoPublishEditModel4 != null && (editReportModel = videoPublishEditModel4.getEditReportModel()) != null) {
            enterFrom = editReportModel.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS3S1102000_9.i2);
        sb.append("");
        creativeMobEvent.appendParam("status_code", StringBuilderCache.release(sb));
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (VideoPublishEditModel) aLambdaS3S1102000_9.l1, "av_extra_video_frame");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1102000_9(int i, String str, VideoPublishEditModel videoPublishEditModel, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i3 = i;
        this.s0 = str;
        this.l1 = videoPublishEditModel;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1102000_9(int i, String str, CreationData creationData, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i3 = i;
        this.s0 = str;
        this.l1 = creationData;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1102000_9(CreationData creationData, int i, int i2, String str, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = creationData;
        this.i3 = i;
        this.i2 = i2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1102000_9(String str, int i, int i2, InterfaceC737870SqE interfaceC737870SqE, int i3) {
        super(1);
        this.$t = i3;
        this.s0 = str;
        this.i2 = i;
        this.i3 = i2;
        this.l1 = interfaceC737870SqE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S1102000_9(String str, String str2, List<String> list, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.l1 = str2;
        this.i3 = list;
        this.i2 = i;
    }
}
