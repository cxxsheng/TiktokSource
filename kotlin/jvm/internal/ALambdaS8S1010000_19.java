package kotlin.jvm.internal;

import X.C782790UgU;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS8S1010000_19 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1010000_19 aLambdaS8S1010000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put(aLambdaS8S1010000_19.s0, aLambdaS8S1010000_19.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1010000_19 aLambdaS8S1010000_19, Object obj) {
        int i;
        C782790UgU titleStatus = (C782790UgU) obj;
        Intrinsics.checkNotNullParameter(titleStatus, "titleStatus");
        if (aLambdaS8S1010000_19.z1) {
            i = 2;
        } else {
            i = 1;
        }
        titleStatus.LIZ = i;
        titleStatus.LIZJ = aLambdaS8S1010000_19.s0;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1010000_19(boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1010000_19(String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
    }
}
