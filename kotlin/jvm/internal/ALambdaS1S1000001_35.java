package kotlin.jvm.internal;

import X.C1760450vns;
import X.C1760460vnt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes30.dex */
public class ALambdaS1S1000001_35 extends Lambda implements Function1 {
    public final int $t;
    public float f1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1000001_35 aLambdaS1S1000001_35, Object obj) {
        C1760460vnt it = (C1760460vnt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aLambdaS1S1000001_35.f1;
        C1760450vns c1760450vns = it.LIZ;
        c1760450vns.LIZIZ = f;
        c1760450vns.LIZJ = aLambdaS1S1000001_35.s0;
        c1760450vns.LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1000001_35 aLambdaS1S1000001_35, Object obj) {
        C1760460vnt it = (C1760460vnt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = aLambdaS1S1000001_35.f1;
        C1760450vns c1760450vns = it.LIZ;
        c1760450vns.LIZIZ = f;
        c1760450vns.LIZJ = aLambdaS1S1000001_35.s0;
        c1760450vns.LIZLLL = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1000001_35(float f, String str, int i) {
        super(1);
        this.$t = i;
        this.f1 = f;
        this.s0 = str;
    }
}
