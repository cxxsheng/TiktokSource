package kotlin.jvm.internal;

import X.C784920Ujv;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS8S1000100_19 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S1000100_19 aLambdaS8S1000100_19, Object obj) throws JSONException {
        ((JSONObject) obj).put(aLambdaS8S1000100_19.s0, aLambdaS8S1000100_19.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S1000100_19 aLambdaS8S1000100_19, Object obj) {
        C784920Ujv debug = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS8S1000100_19.s0);
        sb.append(" template Cost = ");
        sb.append(aLambdaS8S1000100_19.j1);
        debug.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S1000100_19(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
