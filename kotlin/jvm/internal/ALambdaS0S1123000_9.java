package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S1123000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public int i6;
    public Object l1;
    public String s0;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1123000_9 aLambdaS0S1123000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S1123000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S1123000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S1123000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S1123000_9.l1));
        int i = 1;
        if (aLambdaS0S1123000_9.i6 + aLambdaS0S1123000_9.i5 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1123000_9.i5);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1123000_9.i6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S1123000_9.s0);
        if (aLambdaS0S1123000_9.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_text_template_used", str);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S1123000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("color", aLambdaS0S1123000_9.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1123000_9 aLambdaS0S1123000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S1123000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S1123000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S1123000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S1123000_9.l1));
        int i = 1;
        if (aLambdaS0S1123000_9.i6 + aLambdaS0S1123000_9.i5 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1123000_9.i5);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1123000_9.i6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S1123000_9.s0);
        if (aLambdaS0S1123000_9.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_text_template_used", str);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S1123000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("paragraph_style", aLambdaS0S1123000_9.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1123000_9 aLambdaS0S1123000_9, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS0S1123000_9.l1).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS0S1123000_9.l1).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS0S1123000_9.l1));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS0S1123000_9.l1));
        int i = 1;
        if (aLambdaS0S1123000_9.i6 + aLambdaS0S1123000_9.i5 <= 1) {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("pic_cnt", aLambdaS0S1123000_9.i5);
        creativeMobEvent.appendParam("video_cnt", aLambdaS0S1123000_9.i6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S1123000_9.s0);
        if (aLambdaS0S1123000_9.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("is_text_template_used", str);
        creativeMobEvent.appendParam("is_new_text_template", aLambdaS0S1123000_9.z2 ? 1 : 0);
        creativeMobEvent.appendParam("text_style", aLambdaS0S1123000_9.i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1123000_9(CreationData creationData, int i, int i2, String str, boolean z, boolean z2, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = creationData;
        this.i6 = i;
        this.i5 = i2;
        this.s0 = str;
        this.z3 = z;
        this.z2 = z2;
        this.i4 = i3;
    }
}
