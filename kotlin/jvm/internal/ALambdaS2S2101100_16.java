package kotlin.jvm.internal;

import X.C0RUZ;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS2S2101100_16 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2101100_16 aLambdaS2S2101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("success", aLambdaS2S2101100_16.i3);
        creativeMobEvent.appendParam("msg", aLambdaS2S2101100_16.s1);
        creativeMobEvent.appendParam("duration", aLambdaS2S2101100_16.j4);
        creativeMobEvent.appendParam("custom_id", aLambdaS2S2101100_16.s0);
        creativeMobEvent.appendParam("shoot_way", ((DiyPropUploadPicHandler) aLambdaS2S2101100_16.l2).w.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("enter_from", ((DiyPropUploadPicHandler) aLambdaS2S2101100_16.l2).w.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((DiyPropUploadPicHandler) aLambdaS2S2101100_16.l2).w.F);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2101100_16 aLambdaS2S2101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((C0RUZ) aLambdaS2S2101100_16.l2).a.F);
        creativeMobEvent.appendParam("enter_from", ((C0RUZ) aLambdaS2S2101100_16.l2).a.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("enter_method", ((C0RUZ) aLambdaS2S2101100_16.l2).a.getEditReportModel().getEnterMethod());
        creativeMobEvent.appendParam("shoot_way", ((C0RUZ) aLambdaS2S2101100_16.l2).a.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("duet_original_group_id", ((C0RUZ) aLambdaS2S2101100_16.l2).a.b.s.r);
        creativeMobEvent.appendParam("duet_group_id", ((C0RUZ) aLambdaS2S2101100_16.l2).a.b.s.b);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS2S2101100_16.j4);
        creativeMobEvent.appendParam("status", aLambdaS2S2101100_16.i3);
        creativeMobEvent.appendParam("position", "rear");
        creativeMobEvent.appendParam("error_code", aLambdaS2S2101100_16.s0);
        creativeMobEvent.appendParam("error_msg", aLambdaS2S2101100_16.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2101100_16(C0RUZ c0ruz, long j, int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c0ruz;
        this.j4 = j;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2101100_16(int i, String str, long j, String str2, DiyPropUploadPicHandler diyPropUploadPicHandler, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.s1 = str;
        this.j4 = j;
        this.s0 = str2;
        this.l2 = diyPropUploadPicHandler;
    }
}
