package kotlin.jvm.internal;

import X.AbstractC745160T4t;
import X.C0T4Y;
import X.C0T5U;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.kit.PerformanceMonitor;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public class ALambdaS4S0402000_18 extends Lambda implements Function2 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0402000_18 aLambdaS4S0402000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        C0T4Y fields = (C0T4Y) obj2;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fields, "fields");
        resolver.LIZIZ(fields, aLambdaS4S0402000_18.l2, (AbstractC745160T4t) aLambdaS4S0402000_18.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0402000_18 aLambdaS4S0402000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        C0T4Y fields = (C0T4Y) obj2;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fields, "fields");
        resolver.LIZLLL(fields, aLambdaS4S0402000_18.l2, (WaveException) aLambdaS4S0402000_18.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S0402000_18 aLambdaS4S0402000_18, Object obj, Object obj2) {
        C0T5U resolver = (C0T5U) obj;
        C0T4Y fields = (C0T4Y) obj2;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(fields, "fields");
        resolver.LJI(fields, aLambdaS4S0402000_18.l2, aLambdaS4S0402000_18.l1, aLambdaS4S0402000_18.i5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0402000_18(PerformanceMonitor performanceMonitor, Object obj, Map map, AbstractC745160T4t abstractC745160T4t, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l3 = performanceMonitor;
        this.l2 = obj;
        this.l1 = map;
        this.l0 = abstractC745160T4t;
        this.i5 = i;
        this.i4 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0402000_18(PerformanceMonitor performanceMonitor, Object obj, Map map, WaveException waveException, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l3 = performanceMonitor;
        this.l2 = obj;
        this.l0 = map;
        this.l1 = waveException;
        this.i5 = i;
        this.i4 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0402000_18(PerformanceMonitor performanceMonitor, Object obj, Map map, Object obj2, int i, int i2, int i3) {
        super(2);
        this.$t = i3;
        this.l3 = performanceMonitor;
        this.l2 = obj;
        this.l0 = map;
        this.l1 = obj2;
        this.i5 = i;
        this.i4 = i2;
    }
}
