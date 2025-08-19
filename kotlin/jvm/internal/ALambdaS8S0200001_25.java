package kotlin.jvm.internal;

import X.InterfaceC1098910eas;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class ALambdaS8S0200001_25 extends Lambda implements Function1 {
    public final int $t;
    public float f2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0200001_25 aLambdaS8S0200001_25, Object obj) {
        ((InterfaceC1098910eas) aLambdaS8S0200001_25.l0).onProgress((int) (((Ref.FloatRef) aLambdaS8S0200001_25.l1).element + (((Number) obj).floatValue() * aLambdaS8S0200001_25.f2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0200001_25 aLambdaS8S0200001_25, Object obj) {
        ((InterfaceC1098910eas) aLambdaS8S0200001_25.l0).onProgress((int) (((Ref.FloatRef) aLambdaS8S0200001_25.l1).element + (((Number) obj).floatValue() * aLambdaS8S0200001_25.f2)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0200001_25(Ref.FloatRef floatRef, float f, InterfaceC1098910eas interfaceC1098910eas, int i) {
        super(1);
        this.$t = i;
        this.l1 = floatRef;
        this.f2 = f;
        this.l0 = interfaceC1098910eas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0200001_25(InterfaceC1098910eas interfaceC1098910eas, Ref.FloatRef floatRef, float f, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1098910eas;
        this.l1 = floatRef;
        this.f2 = f;
    }
}
