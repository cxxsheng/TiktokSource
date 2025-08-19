package kotlin.jvm.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ALambdaS360S0300000_4 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke$0(String str, int i, int i2) {
        ((Ref.ObjectRef) this.l2).element = str;
        ((Ref.IntRef) this.l1).element = i;
        ((Ref.IntRef) this.l0).element = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke$1(String str, int i, int i2) {
        ((Ref.ObjectRef) this.l2).element = str;
        ((Ref.IntRef) this.l1).element = i;
        ((Ref.IntRef) this.l0).element = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS360S0300000_4(Ref.ObjectRef objectRef, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(3);
        this.$t = i;
        this.l2 = objectRef;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS360S0300000_4 aLambdaS360S0300000_4, Object obj, Object obj2, Object obj3) {
        aLambdaS360S0300000_4.invoke$0((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS360S0300000_4 aLambdaS360S0300000_4, Object obj, Object obj2, Object obj3) {
        aLambdaS360S0300000_4.invoke$1((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }
}
