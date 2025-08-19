package kotlin.jvm.internal;

import X.C925570a5I;
import X.C931050aE8;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS12S0101100_22 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0101100_22 aLambdaS12S0101100_22, Object obj) {
        C925570a5I.LIZIZ(aLambdaS12S0101100_22.i1, (int) ((VSProgramViewModel) aLambdaS12S0101100_22.l0).v, System.currentTimeMillis() - aLambdaS12S0101100_22.j2, ((Throwable) obj).getMessage(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0101100_22 aLambdaS12S0101100_22, Object obj) {
        C931050aE8 c931050aE8 = ((VSProgramViewModel) aLambdaS12S0101100_22.l0).h;
        if (c931050aE8 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS12S0101100_22.j2;
            if (c931050aE8.LJ <= 0) {
                c931050aE8.LJ = jCurrentTimeMillis;
            }
        }
        C925570a5I.LIZIZ(aLambdaS12S0101100_22.i1, (int) ((VSProgramViewModel) aLambdaS12S0101100_22.l0).v, System.currentTimeMillis() - aLambdaS12S0101100_22.j2, "", true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0101100_22(int i, long j, VSProgramViewModel vSProgramViewModel, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = vSProgramViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0101100_22(VSProgramViewModel vSProgramViewModel, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = vSProgramViewModel;
        this.j2 = j;
        this.i1 = i;
    }
}
