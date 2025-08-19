package kotlin.jvm.internal;

import X.C1234160i71;
import X.C1256010igG;
import X.C1572910qvO;
import X.C1654060t2H;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALambdaS964S0100000_27 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS964S0100000_27(C1654060t2H c1654060t2H, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1654060t2H;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS964S0100000_27(C1234160i71 c1234160i71, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1234160i71;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS964S0100000_27(C1572910qvO c1572910qvO, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1572910qvO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS964S0100000_27(Ref.LongRef longRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = longRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS964S0100000_27 aLambdaS964S0100000_27, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        ((C1654060t2H) aLambdaS964S0100000_27.l0).a.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS964S0100000_27 aLambdaS964S0100000_27, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        ((C1572910qvO) aLambdaS964S0100000_27.l0).d.setValue(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS964S0100000_27 aLambdaS964S0100000_27, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).longValue();
        if (zBooleanValue) {
            C1256010igG.LIZ(((Ref.LongRef) aLambdaS964S0100000_27.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS964S0100000_27 aLambdaS964S0100000_27, Object obj, Object obj2) throws JSONException {
        final NetworkState networkState = (NetworkState) obj;
        final HashMap detailMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(detailMap, "detailMap");
        C1234160i71 c1234160i71 = (C1234160i71) aLambdaS964S0100000_27.l0;
        if (!c1234160i71.LJ) {
            c1234160i71.LJ = true;
            System.currentTimeMillis();
            C1234160i71 c1234160i712 = (C1234160i71) aLambdaS964S0100000_27.l0;
            new Object(networkState, detailMap) { // from class: X.0i6y
                {
                    Intrinsics.checkNotNullParameter(networkState, "networkState");
                    Intrinsics.checkNotNullParameter(detailMap, "detailMap");
                }
            };
            c1234160i712.getClass();
            C1234160i71 c1234160i713 = (C1234160i71) aLambdaS964S0100000_27.l0;
            c1234160i713.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("start_time", c1234160i713.LIZLLL);
            jSONObject.put("duration", System.currentTimeMillis() - c1234160i713.LIZLLL);
            jSONObject.put("detect_result", networkState.name());
            c1234160i713.LIZ.LIZ(c1234160i713, networkState, detailMap, jSONObject);
        }
        return Unit.INSTANCE;
    }
}
