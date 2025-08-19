package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS61S2100000_52 extends Lambda implements Function1 {
    public final int $t;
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
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS61S2100000_52 aLambdaS61S2100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS61S2100000_52.l2);
        creativeMobEvent.appendParam("tab_name", aLambdaS61S2100000_52.s1);
        creativeMobEvent.appendParam("album_tab_name", aLambdaS61S2100000_52.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS61S2100000_52 aLambdaS61S2100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS61S2100000_52.l2);
        creativeMobEvent.appendParam("tab_name", aLambdaS61S2100000_52.s0);
        creativeMobEvent.appendParam("to_status", aLambdaS61S2100000_52.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS61S2100000_52 aLambdaS61S2100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS61S2100000_52.l2);
        creativeMobEvent.appendParam("tab_name", aLambdaS61S2100000_52.s0);
        creativeMobEvent.appendParam("to_status", aLambdaS61S2100000_52.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS61S2100000_52 aLambdaS61S2100000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ECommerceMobHelper.LIZ(creativeMobEvent, (ECommerceTrackData) aLambdaS61S2100000_52.l2);
        creativeMobEvent.appendParam("album_tab_name", aLambdaS61S2100000_52.s0);
        creativeMobEvent.appendParam("tab_name", aLambdaS61S2100000_52.s1);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS61S2100000_52(com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS61S2100000_52.<init>(com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData, java.lang.String, java.lang.String, int):void");
    }
}
