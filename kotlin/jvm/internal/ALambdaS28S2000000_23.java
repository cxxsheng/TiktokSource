package kotlin.jvm.internal;

import X.C969690bES;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachForbidRequestUidLimitAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachGrouponConfig;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ALambdaS28S2000000_23 extends Lambda implements Function1 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S2000000_23 aLambdaS28S2000000_23, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("activity_class_name", aLambdaS28S2000000_23.s0);
        jSONObject.put("type", aLambdaS28S2000000_23.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S2000000_23 aLambdaS28S2000000_23, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("activity_class_name", aLambdaS28S2000000_23.s0);
        jSONObject.put("type", aLambdaS28S2000000_23.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S2000000_23 aLambdaS28S2000000_23, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("button_name", aLambdaS28S2000000_23.s1);
        creativeMobEvent.appendParam("btm_id", aLambdaS28S2000000_23.s0);
        creativeMobEvent.appendParam("is_gift", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S2000000_23 aLambdaS28S2000000_23, Object obj) {
        C969690bES it = (C969690bES) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MsgReachFetcher msgReachFetcher = MsgReachFetcher.b;
        String strLJI = it.LJI();
        String str = aLambdaS28S2000000_23.s0;
        String str2 = aLambdaS28S2000000_23.s1;
        Intrinsics.checkNotNull(str2);
        msgReachFetcher.getClass();
        boolean zAreEqual = true;
        if (MsgReachGrouponConfig.LIZIZ()) {
            String[] strArr = MsgReachForbidRequestUidLimitAB.LIZ;
            if (strLJI == null || !ArraysKt___ArraysKt.contains((String[]) MsgReachForbidRequestUidLimitAB.LIZIZ.getValue(), strLJI)) {
                zAreEqual = Intrinsics.areEqual(str, str2);
            }
        }
        return Boolean.valueOf(zAreEqual);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS28S2000000_23(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS28S2000000_23.<init>(java.lang.String, java.lang.String, int):void");
    }
}
