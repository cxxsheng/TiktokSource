package kotlin.jvm.internal;

import X.C1868830ycg;
import X.C1869230ydK;
import android.util.Pair;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS5S2301000_37 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S2301000_37 aLambdaS5S2301000_37) {
        ((LogMonitor) aLambdaS5S2301000_37.l4).mergeParams(aLambdaS5S2301000_37.s1, aLambdaS5S2301000_37.i5, "error", (Pair[]) aLambdaS5S2301000_37.l3, new ALambdaS921S0100000_37(aLambdaS5S2301000_37, 235));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S2301000_37 aLambdaS5S2301000_37) {
        ((LogMonitor) aLambdaS5S2301000_37.l4).mergeParams(aLambdaS5S2301000_37.s1, aLambdaS5S2301000_37.i5, "info", (Pair[]) aLambdaS5S2301000_37.l3, new ALambdaS921S0100000_37(aLambdaS5S2301000_37, 236));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S2301000_37 aLambdaS5S2301000_37) {
        ((LogMonitor) aLambdaS5S2301000_37.l4).mergeParams(aLambdaS5S2301000_37.s1, aLambdaS5S2301000_37.i5, "warn", (Pair[]) aLambdaS5S2301000_37.l3, new ALambdaS921S0100000_37(aLambdaS5S2301000_37, 237));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S2301000_37 aLambdaS5S2301000_37) {
        com.bytedance.locallife.tempo2.log.LogMonitor logMonitor = (com.bytedance.locallife.tempo2.log.LogMonitor) aLambdaS5S2301000_37.l4;
        String str = aLambdaS5S2301000_37.s1;
        logMonitor.mergeParams(str, aLambdaS5S2301000_37.i5, "error", (Pair[]) aLambdaS5S2301000_37.l2, new ALambdaS28S2200000_37(logMonitor, str, aLambdaS5S2301000_37.s0, (C1869230ydK) aLambdaS5S2301000_37.l3, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS5S2301000_37 aLambdaS5S2301000_37) {
        com.bytedance.locallife.tempo2.log.LogMonitor logMonitor = (com.bytedance.locallife.tempo2.log.LogMonitor) aLambdaS5S2301000_37.l4;
        String str = aLambdaS5S2301000_37.s1;
        logMonitor.mergeParams(str, aLambdaS5S2301000_37.i5, "info", (Pair[]) aLambdaS5S2301000_37.l2, new ALambdaS28S2200000_37(logMonitor, str, aLambdaS5S2301000_37.s0, (C1869230ydK) aLambdaS5S2301000_37.l3, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS5S2301000_37 aLambdaS5S2301000_37) {
        com.bytedance.locallife.tempo2.log.LogMonitor logMonitor = (com.bytedance.locallife.tempo2.log.LogMonitor) aLambdaS5S2301000_37.l4;
        String str = aLambdaS5S2301000_37.s1;
        logMonitor.mergeParams(str, aLambdaS5S2301000_37.i5, "warn", (Pair[]) aLambdaS5S2301000_37.l2, new ALambdaS28S2200000_37(logMonitor, str, aLambdaS5S2301000_37.s0, (C1869230ydK) aLambdaS5S2301000_37.l3, 4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S2301000_37(com.bytedance.locallife.tempo2.log.LogMonitor logMonitor, com.bytedance.locallife.tempo2.log.LogMonitor logMonitor2, String str, int i, Pair<String, String>[] pairArr, String str2, C1869230ydK c1869230ydK) {
        super(0);
        this.$t = c1869230ydK;
        this.l4 = logMonitor;
        this.s1 = logMonitor2;
        this.i5 = str;
        this.l2 = i;
        this.s0 = pairArr;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S2301000_37(LogMonitor logMonitor, String str, int i, Pair[] pairArr, String str2, C1868830ycg c1868830ycg, int i2) {
        super(0);
        this.$t = i2;
        this.l4 = logMonitor;
        this.s1 = str;
        this.i5 = i;
        this.l3 = pairArr;
        this.s0 = str2;
        this.l2 = c1868830ycg;
    }
}
