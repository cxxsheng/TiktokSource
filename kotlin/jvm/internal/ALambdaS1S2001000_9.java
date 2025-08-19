package kotlin.jvm.internal;

import X.C0GPA;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS1S2001000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public String s0;
    public String s1;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS1S2001000_9.s1);
        creativeMobEvent.appendParam("is_create_role", aLambdaS1S2001000_9.i2);
        creativeMobEvent.appendParam("create_role_status", aLambdaS1S2001000_9.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("aigc_create_role_type", aLambdaS1S2001000_9.s1);
        creativeMobEvent.appendParam("prop_id", aLambdaS1S2001000_9.s0);
        creativeMobEvent.appendParam("impr_position", aLambdaS1S2001000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        C0GPA setState = (C0GPA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GPA.LIZ(setState, null, aLambdaS1S2001000_9.i2, false, aLambdaS1S2001000_9.s0, aLambdaS1S2001000_9.s1, 20);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", aLambdaS1S2001000_9.s0);
        creativeMobEvent.appendParam("status", aLambdaS1S2001000_9.i2);
        if (aLambdaS1S2001000_9.i2 == 1) {
            String str = aLambdaS1S2001000_9.s1;
            if (str == null) {
                str = "no reason";
            }
            creativeMobEvent.appendParam("failed_reason", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S2001000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS1S2001000_9.s1);
        creativeMobEvent.appendParam("impr_position", aLambdaS1S2001000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S2001000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS1S2001000_9.s1);
        creativeMobEvent.appendParam("impr_position", aLambdaS1S2001000_9.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1S2001000_9 aLambdaS1S2001000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", aLambdaS1S2001000_9.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS1S2001000_9.s1);
        creativeMobEvent.appendParam("impr_position", aLambdaS1S2001000_9.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S2001000_9(int i, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.s1 = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S2001000_9(java.lang.String r3, int r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.s0 = r3
            r1.i2 = r4
            r1.s1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.s1 = r3
            r1.i2 = r4
            r1.s0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S2001000_9.<init>(java.lang.String, int, java.lang.String, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S2001000_9(java.lang.String r3, java.lang.String r4, int r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 2: goto L11;
                case 3: goto L11;
                case 4: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.i2 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r1.i2 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S2001000_9.<init>(java.lang.String, java.lang.String, int, int):void");
    }
}
