package kotlin.jvm.internal;

import X.InterfaceC1685910tre;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS10S0000001_33 extends Lambda implements Function1 {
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
    public ALambdaS10S0000001_33(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0000001_33 aLambdaS10S0000001_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLJILLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0000001_33 aLambdaS10S0000001_33, Object obj) {
        InterfaceC1685910tre it = (InterfaceC1685910tre) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LLJILLL();
        return Unit.INSTANCE;
    }
}
