package kotlin.jvm.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS0S0000010_30 extends Lambda implements Function1 {
    public final int $t;
    public double d0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0000010_30(double d, int i) {
        super(1);
        this.$t = i;
        this.d0 = d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0000010_30 aLambdaS0S0000010_30, Object obj) throws JSONException {
        JSONObject metric = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metric, "$this$metric");
        metric.put("push_stream_fps", aLambdaS0S0000010_30.d0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0000010_30 aLambdaS0S0000010_30, Object obj) throws JSONException {
        JSONObject metric = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metric, "$this$metric");
        metric.put("game_running_fps", aLambdaS0S0000010_30.d0);
        return Unit.INSTANCE;
    }
}
