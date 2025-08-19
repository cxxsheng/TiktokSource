package kotlin.jvm.internal;

import X.C0SGL;
import X.C0SGM;
import X.C0T3S;
import X.C1EHE;
import X.C693630R2o;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS7S0000001_17 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0000001_17(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS7S0000001_17.f0 > 1.0f) {
            str = "zoom_in";
        } else {
            str = "zoom_out";
        }
        it.appendParam("adjust_method", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0T3S.LIZ(setState, null, null, null, null, null, null, null, null, null, null, null, null, new C693630R2o(Float.valueOf(aLambdaS7S0000001_17.f0)), null, null, null, null, null, null, null, null, 67076095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, aLambdaS7S0000001_17.f0, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -67108865, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0SGL.LIZ(setState, 0, null, 0.0f, new C0SGM(aLambdaS7S0000001_17.f0, false, 6), null, 0, null, false, 0.0f, null, false, null, null, null, false, null, false, 0, false, null, false, null, false, false, false, false, false, null, -17, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        boolean z;
        C0SGL setState = (C0SGL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS7S0000001_17.f0 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        return C0SGL.LIZ(setState, 0, null, 0.0f, null, null, 0, null, false, 0.0f, null, false, null, null, null, z, null, false, 0, false, null, false, null, false, false, false, false, false, null, -131073, 63);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, false, 0, false, null, aLambdaS7S0000001_17.f0, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -67108865, 131071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S0000001_17 aLambdaS7S0000001_17, Object obj) {
        C1EHE setState = (C1EHE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EHE.LIZ(setState, null, false, 0.0f, false, false, null, 0, false, 0.0f, 0, 0, 0, 0, (int) aLambdaS7S0000001_17.f0, 0, null, 0, 0, 0, null, false, 0, false, null, 0.0f, null, 0, null, 0, 0, false, false, false, 0, 0, null, null, null, null, null, null, null, null, null, null, -16385, 131071);
    }
}
