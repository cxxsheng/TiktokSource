package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S6000000_9 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;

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

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S6000000_9 aLambdaS0S6000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("click_content", aLambdaS0S6000000_9.s1);
        creativeMobEvent.appendParam("from_role_id", aLambdaS0S6000000_9.s3);
        creativeMobEvent.appendParam("to_role_id", aLambdaS0S6000000_9.s5);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S6000000_9.s2);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S6000000_9.s4);
        creativeMobEvent.appendParam("ai_entrance", aLambdaS0S6000000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S6000000_9 aLambdaS0S6000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        String str = aLambdaS0S6000000_9.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("template_url", str);
        String str3 = aLambdaS0S6000000_9.s1;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("cost_time", str3);
        String str4 = aLambdaS0S6000000_9.s2;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("error_code", str4);
        String str5 = aLambdaS0S6000000_9.s3;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[3] = TuplesKt.to("error_msg", str5);
        String str6 = aLambdaS0S6000000_9.s4;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[4] = TuplesKt.to("template_type", str6);
        String str7 = aLambdaS0S6000000_9.s5;
        if (str7 != null) {
            str2 = str7;
        }
        pairArr[5] = TuplesKt.to("template_size", str2);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S6000000_9 aLambdaS0S6000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        String str = aLambdaS0S6000000_9.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("template_url", str);
        String str3 = aLambdaS0S6000000_9.s1;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("cost_time", str3);
        String str4 = aLambdaS0S6000000_9.s2;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("error_code", str4);
        String str5 = aLambdaS0S6000000_9.s3;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[3] = TuplesKt.to("error_msg", str5);
        String str6 = aLambdaS0S6000000_9.s4;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[4] = TuplesKt.to("template_type", str6);
        String str7 = aLambdaS0S6000000_9.s5;
        if (str7 != null) {
            str2 = str7;
        }
        pairArr[5] = TuplesKt.to("template_size", str2);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S6000000_9 aLambdaS0S6000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        String str = aLambdaS0S6000000_9.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("template_url", str);
        String str3 = aLambdaS0S6000000_9.s1;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("cost_time", str3);
        String str4 = aLambdaS0S6000000_9.s2;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("error_code", str4);
        String str5 = aLambdaS0S6000000_9.s3;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[3] = TuplesKt.to("error_msg", str5);
        String str6 = aLambdaS0S6000000_9.s4;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[4] = TuplesKt.to("template_type", str6);
        String str7 = aLambdaS0S6000000_9.s5;
        if (str7 != null) {
            str2 = str7;
        }
        pairArr[5] = TuplesKt.to("template_size", str2);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S6000000_9 aLambdaS0S6000000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        String str = aLambdaS0S6000000_9.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("template_url", str);
        String str3 = aLambdaS0S6000000_9.s1;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("cost_time", str3);
        String str4 = aLambdaS0S6000000_9.s2;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("error_code", str4);
        String str5 = aLambdaS0S6000000_9.s3;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[3] = TuplesKt.to("error_msg", str5);
        String str6 = aLambdaS0S6000000_9.s4;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[4] = TuplesKt.to("template_type", str6);
        String str7 = aLambdaS0S6000000_9.s5;
        if (str7 != null) {
            str2 = str7;
        }
        pairArr[5] = TuplesKt.to("template_size", str2);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S6000000_9(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9) {
        /*
            r2 = this;
            r2.$t = r9
            switch(r9) {
                case 0: goto L17;
                case 1: goto L17;
                case 2: goto L17;
                case 3: goto L17;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s3 = r4
            r1.s5 = r5
            r1.s2 = r6
            r1.s4 = r7
            r1.s0 = r8
            r0 = 1
        L13:
            r1.<init>(r0)
            return
        L17:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.s2 = r5
            r1.s3 = r6
            r1.s4 = r7
            r1.s5 = r8
            r0 = 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S6000000_9.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
