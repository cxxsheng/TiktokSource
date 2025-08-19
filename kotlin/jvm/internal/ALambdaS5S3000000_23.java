package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class ALambdaS5S3000000_23 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S3000000_23 aLambdaS5S3000000_23, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("query", aLambdaS5S3000000_23.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS5S3000000_23.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS5S3000000_23.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S3000000_23 aLambdaS5S3000000_23, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("popup_type", aLambdaS5S3000000_23.s2);
        creativeMobEvent.appendParam("link_type", aLambdaS5S3000000_23.s1);
        String str = aLambdaS5S3000000_23.s0;
        if (str != null) {
            creativeMobEvent.appendParam("click_type", str);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS5S3000000_23(java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r1.s2 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.s2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S3000000_23.<init>(java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
