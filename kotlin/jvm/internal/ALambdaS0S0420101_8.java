package kotlin.jvm.internal;

import X.C0FK7;
import X.C392280FJn;
import X.C392380FJx;
import X.InterfaceC392260FJl;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS0S0420101_8 extends Lambda implements Function0 {
    public final int $t;
    public float f7;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0420101_8 aLambdaS0S0420101_8) {
        ((NodeCoordinator) aLambdaS0S0420101_8.l3).LJLLLL(C392380FJx.LIZ((C0FK7) aLambdaS0S0420101_8.l2, ((InterfaceC392260FJl) aLambdaS0S0420101_8.l1).LIZ()), (InterfaceC392260FJl) aLambdaS0S0420101_8.l1, aLambdaS0S0420101_8.j6, (C392280FJn) aLambdaS0S0420101_8.l0, aLambdaS0S0420101_8.z5, aLambdaS0S0420101_8.z4, aLambdaS0S0420101_8.f7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0420101_8 aLambdaS0S0420101_8) {
        ((NodeCoordinator) aLambdaS0S0420101_8.l3).LLFZ(C392380FJx.LIZ((C0FK7) aLambdaS0S0420101_8.l2, ((InterfaceC392260FJl) aLambdaS0S0420101_8.l1).LIZ()), (InterfaceC392260FJl) aLambdaS0S0420101_8.l1, aLambdaS0S0420101_8.j6, (C392280FJn) aLambdaS0S0420101_8.l0, aLambdaS0S0420101_8.z5, aLambdaS0S0420101_8.z4, aLambdaS0S0420101_8.f7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0420101_8(NodeCoordinator nodeCoordinator, C0FK7 c0fk7, InterfaceC392260FJl interfaceC392260FJl, long j, C392280FJn c392280FJn, boolean z, boolean z2, float f, int i) {
        super(0);
        this.$t = i;
        this.l3 = nodeCoordinator;
        this.l2 = c0fk7;
        this.l1 = interfaceC392260FJl;
        this.j6 = j;
        this.l0 = c392280FJn;
        this.z5 = z;
        this.z4 = z2;
        this.f7 = f;
    }
}
