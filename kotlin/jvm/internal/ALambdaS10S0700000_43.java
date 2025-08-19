package kotlin.jvm.internal;

import X.C21114217dB;
import X.C21116117dU;
import X.C21117217df;
import X.C21118817dv;
import com.bytedance.android.anya.BaseMVIDataStore;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class ALambdaS10S0700000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0700000_43 aLambdaS10S0700000_43) {
        ((C21114217dB) aLambdaS10S0700000_43.l1).LIZIZ.invoke(new C21116117dU(aLambdaS10S0700000_43.l4), (Map) aLambdaS10S0700000_43.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0700000_43 aLambdaS10S0700000_43) {
        ((C21114217dB) aLambdaS10S0700000_43.l1).LIZIZ.invoke(new C21116117dU(aLambdaS10S0700000_43.l4), (Map) aLambdaS10S0700000_43.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S0700000_43(C21114217dB c21114217dB, C21118817dv c21118817dv, Map map, BaseMVIDataStore baseMVIDataStore, Object obj, Function1 function1, C21117217df c21117217df, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21114217dB;
        this.l5 = c21118817dv;
        this.l2 = map;
        this.l6 = baseMVIDataStore;
        this.l4 = obj;
        this.l0 = function1;
        this.l3 = c21117217df;
    }
}
