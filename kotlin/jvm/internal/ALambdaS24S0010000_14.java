package kotlin.jvm.internal;

import X.C583450Mnk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS24S0010000_14 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0010000_14(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0010000_14 aLambdaS24S0010000_14, Object obj) throws JSONException {
        JSONObject editNullableJSON = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(editNullableJSON, "$this$editNullableJSON");
        editNullableJSON.put("layout", !aLambdaS24S0010000_14.z0 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0010000_14 aLambdaS24S0010000_14, Object obj) {
        C583450Mnk origin = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(origin, "origin");
        return C583450Mnk.LIZ(origin, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(aLambdaS24S0010000_14.z0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1, -1, -3, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0010000_14 aLambdaS24S0010000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(aLambdaS24S0010000_14.z0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1025, -1, -1, 1073741823);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0010000_14 aLambdaS24S0010000_14, Object obj) {
        C583450Mnk it = (C583450Mnk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C583450Mnk.LIZ(it, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(aLambdaS24S0010000_14.z0), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, -1025, -1, -1, 1073741823);
    }
}
