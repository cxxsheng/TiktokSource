package kotlin.jvm.internal;

import X.C0F5S;
import X.C385010EwS;
import X.InterfaceC371540Eaj;
import X.InterfaceC384950EwM;
import X.InterfaceC387050Ezk;
import X.InterfaceC387190Ezy;
import X.InterfaceC387320F0l;
import X.InterfaceC387330F0m;
import X.InterfaceC387450F0y;
import X.InterfaceC387460F0z;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class ALambdaS0S0722000_8 extends Lambda implements Function2 {
    public final int $t;
    public int i10;
    public int i9;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public boolean z7;
    public boolean z8;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0722000_8 aLambdaS0S0722000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazyDslKt.LIZ((InterfaceC387190Ezy) aLambdaS0S0722000_8.l4, (LazyListState) aLambdaS0S0722000_8.l5, (InterfaceC387050Ezk) aLambdaS0S0722000_8.l1, aLambdaS0S0722000_8.z7, (InterfaceC387460F0z) aLambdaS0S0722000_8.l6, (InterfaceC387320F0l) aLambdaS0S0722000_8.l3, (InterfaceC371540Eaj) aLambdaS0S0722000_8.l2, aLambdaS0S0722000_8.z8, (Function1) aLambdaS0S0722000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS0S0722000_8.i9 | 1), aLambdaS0S0722000_8.i10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0722000_8 aLambdaS0S0722000_8, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        LazyDslKt.LIZIZ((InterfaceC387190Ezy) aLambdaS0S0722000_8.l4, (LazyListState) aLambdaS0S0722000_8.l5, (InterfaceC387050Ezk) aLambdaS0S0722000_8.l1, aLambdaS0S0722000_8.z7, (InterfaceC387450F0y) aLambdaS0S0722000_8.l3, (InterfaceC387330F0m) aLambdaS0S0722000_8.l6, (InterfaceC371540Eaj) aLambdaS0S0722000_8.l2, aLambdaS0S0722000_8.z8, (Function1) aLambdaS0S0722000_8.l0, (C0F5S) obj, C385010EwS.LIZ(aLambdaS0S0722000_8.i9 | 1), aLambdaS0S0722000_8.i10);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0722000_8(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC387190Ezy interfaceC387190Ezy2, LazyListState lazyListState, InterfaceC387050Ezk interfaceC387050Ezk, boolean z, InterfaceC387460F0z interfaceC387460F0z, InterfaceC387320F0l interfaceC387320F0l, InterfaceC371540Eaj interfaceC371540Eaj, boolean z2, Function1<? super InterfaceC384950EwM, Unit> function1, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l4 = interfaceC387190Ezy;
        this.l5 = interfaceC387190Ezy2;
        this.l1 = lazyListState;
        this.z7 = interfaceC387050Ezk;
        this.l6 = z;
        this.l3 = interfaceC387460F0z;
        this.l2 = interfaceC387320F0l;
        this.z8 = interfaceC371540Eaj;
        this.l0 = z2;
        this.i9 = function1;
        this.i10 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0722000_8(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC387190Ezy interfaceC387190Ezy2, LazyListState lazyListState, InterfaceC387050Ezk interfaceC387050Ezk, boolean z, InterfaceC387450F0y interfaceC387450F0y, InterfaceC387330F0m interfaceC387330F0m, InterfaceC371540Eaj interfaceC371540Eaj, boolean z2, Function1<? super InterfaceC384950EwM, Unit> function1, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l4 = interfaceC387190Ezy;
        this.l5 = interfaceC387190Ezy2;
        this.l1 = lazyListState;
        this.z7 = interfaceC387050Ezk;
        this.l3 = z;
        this.l6 = interfaceC387450F0y;
        this.l2 = interfaceC387330F0m;
        this.z8 = interfaceC371540Eaj;
        this.l0 = z2;
        this.i9 = function1;
        this.i10 = i;
    }
}
