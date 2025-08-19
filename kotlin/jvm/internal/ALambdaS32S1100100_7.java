package kotlin.jvm.internal;

import X.C0E5M;
import X.C350460Dhp;
import X.InterfaceC338530D8u;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS32S1100100_7 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S1100100_7 aLambdaS32S1100100_7) {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((C350460Dhp) aLambdaS32S1100100_7.l1).LIZLLL());
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZJ(aLambdaS32S1100100_7.j2, aLambdaS32S1100100_7.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S1100100_7 aLambdaS32S1100100_7) {
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(((C350460Dhp) aLambdaS32S1100100_7.l1).LIZLLL());
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZIZ(Long.valueOf(aLambdaS32S1100100_7.j2), aLambdaS32S1100100_7.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S1100100_7(C350460Dhp c350460Dhp, String str, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = c350460Dhp;
        this.s0 = str;
        this.j2 = j;
    }
}
