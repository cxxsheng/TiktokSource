package kotlin.jvm.internal;

import X.C0F0E;
import X.C0F45;
import X.C0FHG;
import X.C0FK8;
import X.C0FKT;
import X.C1F8P;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS54S0200100_8 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S0200100_8 aLambdaS54S0200100_8) {
        long jLIZIZ = C1F8P.LIZ().LIZIZ();
        if (jLIZIZ - ((C0F0E) aLambdaS54S0200100_8.l0).LIZJ() > aLambdaS54S0200100_8.j2) {
            ((C0F0E) aLambdaS54S0200100_8.l0).LJIIIZ(jLIZIZ);
            ((Function0) aLambdaS54S0200100_8.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0200100_8 aLambdaS54S0200100_8) {
        C0FHG c0fhgLJLJJL;
        C0F45 placementScope;
        if (C0FKT.LIZ(((LayoutNodeLayoutDelegate) aLambdaS54S0200100_8.l1).LIZ)) {
            NodeCoordinator nodeCoordinator = ((LayoutNodeLayoutDelegate) aLambdaS54S0200100_8.l1).LIZ().k;
            if (nodeCoordinator != null) {
                placementScope = nodeCoordinator.h;
                if (placementScope == null) {
                }
            }
            placementScope = ((C0FK8) aLambdaS54S0200100_8.l0).getPlacementScope();
        } else {
            NodeCoordinator nodeCoordinator2 = ((LayoutNodeLayoutDelegate) aLambdaS54S0200100_8.l1).LIZ().k;
            if (nodeCoordinator2 != null && (c0fhgLJLJJL = nodeCoordinator2.LJLJJL()) != null) {
                placementScope = c0fhgLJLJJL.h;
                if (placementScope == null) {
                }
            }
            placementScope = ((C0FK8) aLambdaS54S0200100_8.l0).getPlacementScope();
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = (LayoutNodeLayoutDelegate) aLambdaS54S0200100_8.l1;
        long j = aLambdaS54S0200100_8.j2;
        C0FHG c0fhgLJLJJL2 = layoutNodeLayoutDelegate.LIZ().LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL2);
        placementScope.getClass();
        C0F45.LJ(c0fhgLJLJJL2, j, 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0200100_8(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, C0FK8 c0fk8, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = layoutNodeLayoutDelegate;
        this.l0 = c0fk8;
        this.j2 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS54S0200100_8) (LINE:67305475) kotlin.jvm.internal.ALambdaS54S0200100_8.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS54S0200100_8) (LINE:67305477) kotlin.jvm.internal.ALambdaS54S0200100_8.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS54S0200100_8, kotlin.jvm.internal.Lambda] */
    public ALambdaS54S0200100_8(long j, long j2, Function0<Unit> function0, C0F0E c0f0e) {
        long j3;
        Object obj;
        lambda.$t = c0f0e;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = function0;
        ?? lambda = new Lambda(0);
    }
}
