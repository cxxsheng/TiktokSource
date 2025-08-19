package kotlin.jvm.internal;

import X.C948760agh;
import X.C948920agx;
import X.C948970ah2;
import X.C949210ahQ;
import X.InterfaceC500170Jci;
import X.InterfaceC949790aiM;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxElementImpl;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS114S0201000_22 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS114S0201000_22 aLambdaS114S0201000_22) {
        return (ArrayList) RelaxFrameworkKt.LJJIJIIJI(new ALambdaS114S0201000_22(aLambdaS114S0201000_22.i2, (int) aLambdaS114S0201000_22.l0, (Ref.ObjectRef<ArrayList<InterfaceC949790aiM>>) aLambdaS114S0201000_22.l1, (C949210ahQ) 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS114S0201000_22 aLambdaS114S0201000_22) {
        Object objInvoke = ((Function2) aLambdaS114S0201000_22.l1).invoke(((ArrayList) aLambdaS114S0201000_22.l0).get(aLambdaS114S0201000_22.i2), Integer.valueOf(aLambdaS114S0201000_22.i2));
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElementImpl");
        return (RxElementImpl) objInvoke;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS114S0201000_22 aLambdaS114S0201000_22) {
        double d;
        double dDoubleValue = ((((Number) ((Function0) aLambdaS114S0201000_22.l0).invoke()).doubleValue() - aLambdaS114S0201000_22.i2) - 29.0d) - 12.0d;
        if (C948920agx.LJ((ArrayList) ((Function0) aLambdaS114S0201000_22.l1).invoke()) > 0) {
            d = 188.0d;
        } else {
            d = 0.0d;
        }
        return Double.valueOf((dDoubleValue - d) - 4.0d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS114S0201000_22 aLambdaS114S0201000_22) {
        int i = aLambdaS114S0201000_22.i2;
        if (i >= 0) {
            Object obj = ((ArrayList) ((Ref.ObjectRef) aLambdaS114S0201000_22.l0).element).get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.relax.relaxframework.RxMatchImpl");
            Function0<? extends ArrayList<InterfaceC500170Jci>> function0 = ((C948970ah2) obj).LIZ;
            if (function0 != null) {
                Intrinsics.checkNotNull(function0);
                return function0.invoke();
            }
            return C948920agx.LJIIJJI(new InterfaceC500170Jci[0]);
        }
        Function0<? extends InterfaceC500170Jci> function02 = ((C949210ahQ) aLambdaS114S0201000_22.l1).LIZ;
        if (function02 != null) {
            Intrinsics.checkNotNull(function02);
            return C948920agx.LJIIJJI(function02.invoke());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0201000_22(Function2 function2, Function2<Object, ? super Integer, ? extends InterfaceC500170Jci> function22, ArrayList<Object> arrayList, int i) {
        super(0);
        this.$t = i;
        this.l1 = function2;
        this.l0 = function22;
        this.i2 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0201000_22(Function0 function0, Function0<Double> function02, int i, Function0<? extends ArrayList<C948760agh>> function03) {
        super(0);
        this.$t = function03;
        this.l0 = function0;
        this.i2 = function02;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0201000_22(int i, int i2, Ref.ObjectRef<ArrayList<InterfaceC949790aiM>> objectRef, C949210ahQ c949210ahQ) {
        super(0);
        this.$t = c949210ahQ;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = objectRef;
    }
}
