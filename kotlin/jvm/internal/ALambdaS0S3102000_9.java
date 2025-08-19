package kotlin.jvm.internal;

import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S3102000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3102000_9 aLambdaS0S3102000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", aLambdaS0S3102000_9.i5);
        creativeMobEvent.appendParam("errorCode", aLambdaS0S3102000_9.i4);
        creativeMobEvent.appendParam("message", aLambdaS0S3102000_9.s1);
        creativeMobEvent.appendParam("template_id", aLambdaS0S3102000_9.s2);
        creativeMobEvent.appendParam("custom_id", aLambdaS0S3102000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS0S3102000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((InterfaceC744940T3x) aLambdaS0S3102000_9.l3).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS0S3102000_9.l3).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3102000_9 aLambdaS0S3102000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", aLambdaS0S3102000_9.i5);
        creativeMobEvent.appendParam("errorCode", aLambdaS0S3102000_9.i4);
        creativeMobEvent.appendParam("message", aLambdaS0S3102000_9.s1);
        creativeMobEvent.appendParam("template_id", aLambdaS0S3102000_9.s2);
        creativeMobEvent.appendParam("custom_id", aLambdaS0S3102000_9.s0);
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS0S3102000_9.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((VideoPublishEditModel) aLambdaS0S3102000_9.l3).getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS0S3102000_9.l3).getEditContextModel().getCreationId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3102000_9(int i, int i2, String str, String str2, String str3, VideoPublishEditModel videoPublishEditModel, int i3) {
        super(1);
        this.$t = i3;
        this.i5 = i;
        this.i4 = i2;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.l3 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3102000_9(int i, int i2, String str, String str2, String str3, InterfaceC744940T3x interfaceC744940T3x, int i3) {
        super(1);
        this.$t = i3;
        this.i5 = i;
        this.i4 = i2;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.l3 = interfaceC744940T3x;
    }
}
