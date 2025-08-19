package kotlin.jvm.internal;

import X.C18NE;
import X.C21288018Cl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS41S0000100_44 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
    public ALambdaS41S0000100_44(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S0000100_44 aLambdaS41S0000100_44, Object obj) {
        ((Boolean) obj).booleanValue();
        C18NE.LIZ(new C21288018Cl("bid", Long.valueOf(System.currentTimeMillis() - aLambdaS41S0000100_44.j0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S0000100_44 aLambdaS41S0000100_44, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C18NE.LIZ(new C21288018Cl("bpd", Long.valueOf(System.currentTimeMillis() - aLambdaS41S0000100_44.j0)));
        C18NE.LIZ(new C21288018Cl("bpet", 1));
        return Unit.INSTANCE;
    }
}
