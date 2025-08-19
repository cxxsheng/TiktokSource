package kotlin.jvm.internal;

import X.C0F24;
import X.C0F5S;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import X.InterfaceC387730F2a;
import X.InterfaceC388170F3s;
import com.bytedance.kmp.klay.ui.KlayModuleKt;
import com.bytedance.kmp.klay.ui.Visibility;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public class ALambdaS10S0501000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S0501000_8 aLambdaS10S0501000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        KlayModuleKt.LIZIZ((InterfaceC388170F3s) aLambdaS10S0501000_8.l2, (InterfaceC387190Ezy) aLambdaS10S0501000_8.l3, (C0F24) aLambdaS10S0501000_8.l1, (Visibility) aLambdaS10S0501000_8.l4, (Function3) aLambdaS10S0501000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS10S0501000_8.i5 | 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S0501000_8 aLambdaS10S0501000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        KlayModuleKt.LIZIZ((InterfaceC388170F3s) aLambdaS10S0501000_8.l2, (InterfaceC387190Ezy) aLambdaS10S0501000_8.l3, (C0F24) aLambdaS10S0501000_8.l1, (Visibility) aLambdaS10S0501000_8.l4, (Function3) aLambdaS10S0501000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS10S0501000_8.i5 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S0501000_8(InterfaceC388170F3s interfaceC388170F3s, InterfaceC388170F3s interfaceC388170F3s2, InterfaceC387190Ezy interfaceC387190Ezy, C0F24 c0f24, Visibility visibility, Function3<? super InterfaceC387730F2a, ? super C0F5S, ? super Integer, Unit> function3, int i) {
        super(2);
        this.$t = i;
        this.l2 = interfaceC388170F3s;
        this.l3 = interfaceC388170F3s2;
        this.l1 = interfaceC387190Ezy;
        this.l4 = c0f24;
        this.l0 = visibility;
        this.i5 = function3;
    }
}
