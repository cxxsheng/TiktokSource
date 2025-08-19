package kotlin.jvm.internal;

import X.C0GPB;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S2102000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2102000_9 aLambdaS1S2102000_9, Object obj) {
        C0GPB setState = (C0GPB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPB.LIZ(setState, (AiPortraitModelListResponse) aLambdaS1S2102000_9.l2, aLambdaS1S2102000_9.i4, aLambdaS1S2102000_9.i3, false, aLambdaS1S2102000_9.s0, aLambdaS1S2102000_9.s1, 424);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2102000_9 aLambdaS1S2102000_9, Object obj) {
        String shootEnterFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("frame_type", aLambdaS1S2102000_9.i4);
        creativeMobEvent.appendParam("extractor_type", aLambdaS1S2102000_9.s1);
        creativeMobEvent.appendParam("extra_msg", aLambdaS1S2102000_9.s0);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS1S2102000_9.l2));
        creativeMobEvent.appendParam("aweme_type", CreationReviewerExtKt.LJJIJIL((CreationData) aLambdaS1S2102000_9.l2));
        EditReportModel editReportModel = ((CreationData) aLambdaS1S2102000_9.l2).getEditReportModel();
        String enterFrom = null;
        if (editReportModel != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootEnterFrom);
        EditReportModel editReportModel2 = ((CreationData) aLambdaS1S2102000_9.l2).getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("status_code", String.valueOf(aLambdaS1S2102000_9.i3));
        UploadFrameMonitorHelper.LIZ(creativeMobEvent, (CreationData) aLambdaS1S2102000_9.l2, "av_extra_video_frame");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2102000_9(int i, String str, String str2, CreationData creationData, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.i4 = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = creationData;
        this.i3 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2102000_9(AiPortraitModelListResponse aiPortraitModelListResponse, int i, int i2, String str, String str2, int i3) {
        super(1);
        this.$t = i3;
        this.l2 = aiPortraitModelListResponse;
        this.i4 = i;
        this.i3 = i2;
        this.s0 = str;
        this.s1 = str2;
    }
}
