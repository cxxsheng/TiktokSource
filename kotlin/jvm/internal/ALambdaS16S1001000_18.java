package kotlin.jvm.internal;

import X.C0U3P;
import X.C759900Tkf;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS16S1001000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S1001000_18 aLambdaS16S1001000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS16S1001000_18.s0);
        creativeMobEvent.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        creativeMobEvent.appendParam("retry_publish", 1);
        creativeMobEvent.appendParam("video_type", 0);
        creativeMobEvent.appendParam("video_upload_type", aLambdaS16S1001000_18.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S1001000_18 aLambdaS16S1001000_18, Object obj) {
        C0U3P setState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U3P.LIZ(setState, false, null, null, new UIEvent(new C759900Tkf(aLambdaS16S1001000_18.i1, aLambdaS16S1001000_18.s0)), null, 3071);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1001000_18(String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S1001000_18(int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.s0 = str;
    }
}
