package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.tools.moment.helper.SmartVideoTemplateReporter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS3S4100000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S4100000_25 aLambdaS3S4100000_25, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", ((SmartVideoTemplateReporter) aLambdaS3S4100000_25.l4).d);
        creativeMobEvent.appendParam("duration", aLambdaS3S4100000_25.s0);
        creativeMobEvent.appendParam("error_code", aLambdaS3S4100000_25.s1);
        creativeMobEvent.appendParam("error_msg", aLambdaS3S4100000_25.s2);
        creativeMobEvent.appendParam("template_size", aLambdaS3S4100000_25.s3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S4100000_25 aLambdaS3S4100000_25, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", ((SmartVideoTemplateReporter) aLambdaS3S4100000_25.l4).d);
        creativeMobEvent.appendParam("duration", aLambdaS3S4100000_25.s0);
        creativeMobEvent.appendParam("error_code", aLambdaS3S4100000_25.s1);
        creativeMobEvent.appendParam("error_msg", aLambdaS3S4100000_25.s2);
        creativeMobEvent.appendParam("source_count", aLambdaS3S4100000_25.s3);
        creativeMobEvent.appendParam("template_type", ((SmartVideoTemplateReporter) aLambdaS3S4100000_25.l4).e ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S4100000_25(SmartVideoTemplateReporter smartVideoTemplateReporter, String str, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.l4 = smartVideoTemplateReporter;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
    }
}
