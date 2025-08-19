package kotlin.jvm.internal;

import X.C347120DcR;
import X.InterfaceC330490Cqi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class ALambdaS5S0000001_7 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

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
    public ALambdaS5S0000001_7(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S0000001_7 aLambdaS5S0000001_7, Object obj) {
        InterfaceC330490Cqi it = (InterfaceC330490Cqi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJFF(aLambdaS5S0000001_7.f0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0000001_7 aLambdaS5S0000001_7, Object obj) {
        C347120DcR it = (C347120DcR) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJJIFFI = (int) aLambdaS5S0000001_7.f0;
        it.LJJI = true;
        return Unit.INSTANCE;
    }
}
