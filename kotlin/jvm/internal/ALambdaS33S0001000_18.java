package kotlin.jvm.internal;

import X.C0U9R;
import X.C1373530ljo;
import X.C1EKF;
import X.C693630R2o;
import X.C759080TjL;
import X.C768970TzI;
import X.C771820U9h;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS33S0001000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0001000_18(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C0U9R setState = (C0U9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0U9R.LIZ(setState, null, null, null, Integer.valueOf(aLambdaS33S0001000_18.i0), null, null, null, 247);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = PublishCheck.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = PublishCheck.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        creativeMobEvent.appendParam("zip_url", str2);
        creativeMobEvent.appendParam("type", aLambdaS33S0001000_18.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, aLambdaS33S0001000_18.i0, null, false, false, false, false, false, null, null, null, null, null, 0, false, false, false, -9, 255);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, aLambdaS33S0001000_18.i0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262139);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, aLambdaS33S0001000_18.i0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262139);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, 0, null, false, false, false, null, null, null, Integer.valueOf(aLambdaS33S0001000_18.i0), null, null, false, null, 0, 0, 260095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C768970TzI setState = (C768970TzI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C768970TzI.LIZ(setState, null, null, aLambdaS33S0001000_18.i0, 0, null, false, false, null, null, null, null, null, null, false, false, 32763);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C759080TjL setState = (C759080TjL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C759080TjL.LIZ(setState, 0, null, false, false, false, false, false, null, null, null, null, null, aLambdaS33S0001000_18.i0, false, false, false, -1, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, 0, aLambdaS33S0001000_18.i0, null, false, 0, 0, 2064383);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1373530ljo setState = (C1373530ljo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1373530ljo.LIZ(setState, false, null, false, false, null, false, null, null, null, null, null, false, false, aLambdaS33S0001000_18.i0, 0, null, false, 0, 0, 2080767);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, new C693630R2o(TuplesKt.to(-1, Integer.valueOf(aLambdaS33S0001000_18.i0))), null, null, null, null, null, null, null, null, null, 32751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, new C693630R2o(TuplesKt.to(-1, Integer.valueOf(aLambdaS33S0001000_18.i0))), null, null, null, null, null, null, null, null, null, 32751);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, aLambdaS33S0001000_18.i0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262139);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS33S0001000_18 aLambdaS33S0001000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, aLambdaS33S0001000_18.i0, 0, null, false, false, false, null, null, null, null, null, null, false, null, 0, 0, 262141);
    }
}
