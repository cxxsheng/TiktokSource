package kotlin.jvm.internal;

import X.C934460aJd;
import X.InterfaceC934490aJg;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public class ALambdaS8S0200200_22 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0200200_22 aLambdaS8S0200200_22, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (aLambdaS8S0200200_22.j3 > 0) {
            ThreadUtils.LIZ((Runnable) aLambdaS8S0200200_22.l1);
        }
        ((InterfaceC934490aJg) aLambdaS8S0200200_22.l0).LIZ(new C934460aJd(null, Long.valueOf(jLongValue), System.currentTimeMillis() - aLambdaS8S0200200_22.j2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0200200_22 aLambdaS8S0200200_22, Object obj) {
        String errorMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (aLambdaS8S0200200_22.j3 > 0) {
            ThreadUtils.LIZ((Runnable) aLambdaS8S0200200_22.l1);
        }
        ((InterfaceC934490aJg) aLambdaS8S0200200_22.l0).LIZ(new C934460aJd(errorMsg, null, System.currentTimeMillis() - aLambdaS8S0200200_22.j2, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0200200_22(long j, Runnable runnable, InterfaceC934490aJg interfaceC934490aJg, long j2, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l1 = runnable;
        this.l0 = interfaceC934490aJg;
        this.j2 = j2;
    }
}
