package kotlin.jvm.internal;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.dynamic.utils.PerformanceHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS4S3000000_16 extends Lambda implements Function1 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S3000000_16 aLambdaS4S3000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("net_status", aLambdaS4S3000000_16.s0);
        creativeMobEvent.appendParam("type", aLambdaS4S3000000_16.s2);
        creativeMobEvent.appendParam("toast_status", aLambdaS4S3000000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S3000000_16 aLambdaS4S3000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "normal_type");
        creativeMobEvent.appendParam("shoot_way", aLambdaS4S3000000_16.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS4S3000000_16.s0);
        creativeMobEvent.appendParam("tab_list", aLambdaS4S3000000_16.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S3000000_16 aLambdaS4S3000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", "normal_type");
        creativeMobEvent.appendParam("shoot_way", aLambdaS4S3000000_16.s2);
        creativeMobEvent.appendParam("creation_id", aLambdaS4S3000000_16.s0);
        creativeMobEvent.appendParam("no_tab_reason", aLambdaS4S3000000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS4S3000000_16 aLambdaS4S3000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS4S3000000_16.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS4S3000000_16.s2);
        creativeMobEvent.appendParam("content_type", "native_text");
        creativeMobEvent.appendParam("enter_from", aLambdaS4S3000000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS4S3000000_16 aLambdaS4S3000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration_time", SystemClock.elapsedRealtime() - PerformanceHelper.LIZ);
        creativeMobEvent.appendParam("activity_id", aLambdaS4S3000000_16.s0);
        creativeMobEvent.appendParam("enter_from", aLambdaS4S3000000_16.s1);
        creativeMobEvent.appendParam("shoot_way", aLambdaS4S3000000_16.s2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS4S3000000_16(java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L23;
                case 1: goto L1a;
                case 2: goto L11;
                case 3: goto L23;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s2 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.s2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
            goto Ld
        L1a:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r0 = 1
            goto Ld
        L23:
            r1 = r2
            r1.s0 = r3
            r1.s2 = r4
            r1.s1 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS4S3000000_16.<init>(java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
