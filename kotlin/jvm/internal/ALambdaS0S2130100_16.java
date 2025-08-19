package kotlin.jvm.internal;

import X.C708640RkB;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS0S2130100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j6;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;
    public boolean z4;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2130100_16 aLambdaS0S2130100_16, Object obj) {
        String str;
        String str2;
        String str3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("music_id", aLambdaS0S2130100_16.s0);
        creativeMobEvent.appendParam("url", aLambdaS0S2130100_16.s1);
        creativeMobEvent.appendParam("is_stream", aLambdaS0S2130100_16.z4 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S2130100_16.j6);
        creativeMobEvent.appendParam("status", !aLambdaS0S2130100_16.z5 ? 1 : 0);
        creativeMobEvent.appendParam("hit_cache", aLambdaS0S2130100_16.z3 ? 1 : 0);
        C708640RkB c708640RkB = (C708640RkB) aLambdaS0S2130100_16.l2;
        String str4 = null;
        if (c708640RkB != null) {
            str = c708640RkB.LIZ;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("content_type", str);
        C708640RkB c708640RkB2 = (C708640RkB) aLambdaS0S2130100_16.l2;
        if (c708640RkB2 != null) {
            str2 = c708640RkB2.LIZIZ;
        } else {
            str2 = null;
        }
        creativeMobEvent.appendParam("content_source", str2);
        C708640RkB c708640RkB3 = (C708640RkB) aLambdaS0S2130100_16.l2;
        if (c708640RkB3 != null) {
            str3 = c708640RkB3.LIZJ;
        } else {
            str3 = null;
        }
        creativeMobEvent.appendParam("shoot_way", str3);
        C708640RkB c708640RkB4 = (C708640RkB) aLambdaS0S2130100_16.l2;
        if (c708640RkB4 != null) {
            str4 = c708640RkB4.LIZLLL;
        }
        creativeMobEvent.appendParam("enter_from", str4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2130100_16 aLambdaS0S2130100_16, Object obj) {
        String str;
        String str2;
        String str3;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("music_id", aLambdaS0S2130100_16.s0);
        creativeMobEvent.appendParam("url", aLambdaS0S2130100_16.s1);
        creativeMobEvent.appendParam("is_stream", aLambdaS0S2130100_16.z4 ? 1 : 0);
        creativeMobEvent.appendParam("duration", aLambdaS0S2130100_16.j6);
        creativeMobEvent.appendParam("status", !aLambdaS0S2130100_16.z5 ? 1 : 0);
        creativeMobEvent.appendParam("hit_cache", aLambdaS0S2130100_16.z3 ? 1 : 0);
        C708640RkB c708640RkB = (C708640RkB) aLambdaS0S2130100_16.l2;
        String str4 = null;
        if (c708640RkB != null) {
            str = c708640RkB.LIZ;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("content_type", str);
        C708640RkB c708640RkB2 = (C708640RkB) aLambdaS0S2130100_16.l2;
        if (c708640RkB2 != null) {
            str2 = c708640RkB2.LIZIZ;
        } else {
            str2 = null;
        }
        creativeMobEvent.appendParam("content_source", str2);
        C708640RkB c708640RkB3 = (C708640RkB) aLambdaS0S2130100_16.l2;
        if (c708640RkB3 != null) {
            str3 = c708640RkB3.LIZJ;
        } else {
            str3 = null;
        }
        creativeMobEvent.appendParam("shoot_way", str3);
        C708640RkB c708640RkB4 = (C708640RkB) aLambdaS0S2130100_16.l2;
        if (c708640RkB4 != null) {
            str4 = c708640RkB4.LIZLLL;
        }
        creativeMobEvent.appendParam("enter_from", str4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2130100_16(String str, String str2, boolean z, long j, boolean z2, boolean z3, C708640RkB c708640RkB, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.z4 = z;
        this.j6 = j;
        this.z5 = z2;
        this.z3 = z3;
        this.l2 = c708640RkB;
    }
}
