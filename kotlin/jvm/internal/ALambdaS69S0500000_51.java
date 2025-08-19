package kotlin.jvm.internal;

import X.C1548960qIl;
import X.C1549030qIs;
import X.C1GXT;
import X.C1GYH;
import X.C2338211GXw;
import X.C2338231GXy;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS69S0500000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S0500000_51 aLambdaS69S0500000_51) {
        LynxMonitor lynxMonitor = (LynxMonitor) aLambdaS69S0500000_51.l4;
        C2338211GXw c2338211GXw = (C2338211GXw) aLambdaS69S0500000_51.l0;
        C1549030qIs c1549030qIs = (C1549030qIs) aLambdaS69S0500000_51.l2;
        C1GXT c1gxt = (C1GXT) aLambdaS69S0500000_51.l3;
        LynxMonitorConfig lynxMonitorConfig = (LynxMonitorConfig) aLambdaS69S0500000_51.l1;
        lynxMonitor.getClass();
        LynxMonitor.LJFF(c2338211GXw, c1549030qIs, c1gxt, lynxMonitorConfig, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S0500000_51 aLambdaS69S0500000_51) {
        LynxMonitor lynxMonitor = (LynxMonitor) aLambdaS69S0500000_51.l4;
        C2338211GXw c2338211GXw = (C2338211GXw) aLambdaS69S0500000_51.l0;
        C1549030qIs c1549030qIs = (C1549030qIs) aLambdaS69S0500000_51.l2;
        C2338231GXy c2338231GXy = (C2338231GXy) aLambdaS69S0500000_51.l3;
        LynxMonitorConfig lynxMonitorConfig = (LynxMonitorConfig) aLambdaS69S0500000_51.l1;
        lynxMonitor.getClass();
        LynxMonitor.LJFF(c2338211GXw, c1549030qIs, c2338231GXy, lynxMonitorConfig, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S0500000_51 aLambdaS69S0500000_51) {
        LynxMonitor lynxMonitor = (LynxMonitor) aLambdaS69S0500000_51.l4;
        C2338211GXw c2338211GXw = (C2338211GXw) aLambdaS69S0500000_51.l0;
        C1549030qIs c1549030qIs = (C1549030qIs) aLambdaS69S0500000_51.l2;
        C1548960qIl c1548960qIl = (C1548960qIl) aLambdaS69S0500000_51.l3;
        LynxMonitorConfig lynxMonitorConfig = (LynxMonitorConfig) aLambdaS69S0500000_51.l1;
        lynxMonitor.getClass();
        LynxMonitor.LJFF(c2338211GXw, c1549030qIs, c1548960qIl, lynxMonitorConfig, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S0500000_51 aLambdaS69S0500000_51) {
        LynxMonitor lynxMonitor = (LynxMonitor) aLambdaS69S0500000_51.l4;
        C2338211GXw c2338211GXw = (C2338211GXw) aLambdaS69S0500000_51.l0;
        C1549030qIs c1549030qIs = (C1549030qIs) aLambdaS69S0500000_51.l2;
        C1GYH c1gyh = (C1GYH) aLambdaS69S0500000_51.l3;
        LynxMonitorConfig lynxMonitorConfig = (LynxMonitorConfig) aLambdaS69S0500000_51.l1;
        lynxMonitor.getClass();
        LynxMonitor.LJFF(c2338211GXw, c1549030qIs, c1gyh, lynxMonitorConfig, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0500000_51(LynxMonitor lynxMonitor, C2338211GXw c2338211GXw, C1549030qIs c1549030qIs, C1GYH c1gyh, LynxMonitorConfig lynxMonitorConfig, int i) {
        super(0);
        this.$t = i;
        this.l4 = lynxMonitor;
        this.l0 = c2338211GXw;
        this.l2 = c1549030qIs;
        this.l3 = c1gyh;
        this.l1 = lynxMonitorConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0500000_51(LynxMonitor lynxMonitor, C2338211GXw c2338211GXw, C1549030qIs c1549030qIs, C1548960qIl c1548960qIl, LynxMonitorConfig lynxMonitorConfig, int i) {
        super(0);
        this.$t = i;
        this.l4 = lynxMonitor;
        this.l0 = c2338211GXw;
        this.l2 = c1549030qIs;
        this.l3 = c1548960qIl;
        this.l1 = lynxMonitorConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0500000_51(LynxMonitor lynxMonitor, C2338211GXw c2338211GXw, C1549030qIs c1549030qIs, C2338231GXy c2338231GXy, LynxMonitorConfig lynxMonitorConfig, int i) {
        super(0);
        this.$t = i;
        this.l4 = lynxMonitor;
        this.l0 = c2338211GXw;
        this.l2 = c1549030qIs;
        this.l3 = c2338231GXy;
        this.l1 = lynxMonitorConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S0500000_51(LynxMonitor lynxMonitor, C2338211GXw c2338211GXw, C1549030qIs c1549030qIs, C1GXT c1gxt, LynxMonitorConfig lynxMonitorConfig, int i) {
        super(0);
        this.$t = i;
        this.l4 = lynxMonitor;
        this.l0 = c2338211GXw;
        this.l2 = c1549030qIs;
        this.l3 = c1gxt;
        this.l1 = lynxMonitorConfig;
    }
}
