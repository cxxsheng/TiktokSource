package kotlin.jvm.internal;

import X.C0EV9;
import X.C0F0S;
import X.C0F2J;
import X.C0F2Y;
import X.C0F43;
import X.C0F47;
import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C0F7W;
import X.C0F8C;
import X.C385290Ewu;
import X.C388080F3j;
import X.C388990F6w;
import X.InterfaceC384950EwM;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC388110F3m;
import X.InterfaceC389250F7w;
import X.InterfaceC391430FGg;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher_androidKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ALambdaS186S0400000_8 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS186S0400000_8 aLambdaS186S0400000_8, Object obj, Object obj2, Object obj3) {
        int i;
        C0F8C c0f8c = (C0F8C) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            if (c0f5s.LJIIJJI(c0f8c)) {
                i = 4;
            } else {
                i = 2;
            }
            iIntValue |= i;
        }
        if ((iIntValue & 91) == 18 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            C385290Ewu.LIZIZ(c0f8c, new ALambdaS231S0300000_8((SnapshotStateList) aLambdaS186S0400000_8.l1, (SnapshotStateList<AnimatedContentTransitionScopeImpl>) aLambdaS186S0400000_8.l3, (AnimatedContentTransitionScopeImpl) aLambdaS186S0400000_8.l2, (AnimatedContentTransitionScopeImpl<AnimatedContentTransitionScopeImpl>) 0), c0f5s);
            Map<S, C0EV9<C0F47>> map = ((AnimatedContentTransitionScopeImpl) aLambdaS186S0400000_8.l2).LIZLLL;
            Object obj4 = aLambdaS186S0400000_8.l3;
            Intrinsics.checkNotNull(c0f8c, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            map.put(obj4, ((C388990F6w) c0f8c).LIZ);
            c0f5s.LJIILJJIL(-492369756);
            Object objLJII = c0f5s.LJII();
            C0F5S.LIZ.getClass();
            if (objLJII == C0F5X.LIZIZ) {
                objLJII = new C0F7W(c0f8c);
                c0f5s.LJIILIIL(objLJII);
            }
            c0f5s.LJJIJIIJI();
            ((Function4) aLambdaS186S0400000_8.l0).invoke(objLJII, aLambdaS186S0400000_8.l3, c0f5s, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS186S0400000_8 aLambdaS186S0400000_8, Object obj, Object obj2, Object obj3) {
        InterfaceC388110F3m interfaceC388110F3m = (InterfaceC388110F3m) obj;
        C0F5S c0f5s = (C0F5S) obj2;
        ((Number) obj3).intValue();
        C0EV9 c0ev9 = (C0EV9) aLambdaS186S0400000_8.l0;
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        C0F5Y c0f5y = C0F5X.LIZIZ;
        if (objLJII == c0f5y) {
            objLJII = new C388080F3j(interfaceC388110F3m, new ALambdaS839S0100000_8(c0ev9, (C0EV9<? extends Function1<? super InterfaceC384950EwM, Unit>>) 22));
            c0f5s.LJIILIIL(objLJII);
        }
        c0f5s.LJJIJIIJI();
        final C388080F3j c388080F3j = (C388080F3j) objLJII;
        c0f5s.LJIILJJIL(-492369756);
        Object objLJII2 = c0f5s.LJII();
        if (objLJII2 == c0f5y) {
            objLJII2 = new SubcomposeLayoutState(new InterfaceC391430FGg(c388080F3j) { // from class: X.0F3i
                public final C388080F3j LIZ;
                public final Map<Object, Integer> LIZIZ = new LinkedHashMap();

                {
                    this.LIZ = c388080F3j;
                }

                @Override // X.InterfaceC391430FGg
                public final void LIZIZ(C391410FGe c391410FGe) {
                    int iIntValue;
                    ((LinkedHashMap) this.LIZIZ).clear();
                    Iterator<Object> it = c391410FGe.iterator();
                    while (it.hasNext()) {
                        Object objLIZIZ = this.LIZ.LIZIZ(it.next());
                        Integer num = (Integer) ((LinkedHashMap) this.LIZIZ).get(objLIZIZ);
                        if (num != null) {
                            iIntValue = num.intValue();
                            if (iIntValue == 7) {
                                it.remove();
                            }
                        } else {
                            iIntValue = 0;
                        }
                        this.LIZIZ.put(objLIZIZ, Integer.valueOf(iIntValue + 1));
                    }
                }

                @Override // X.InterfaceC391430FGg
                public final boolean LIZ(Object obj4, Object obj5) {
                    return Intrinsics.areEqual(this.LIZ.LIZIZ(obj4), this.LIZ.LIZIZ(obj5));
                }
            });
            c0f5s.LJIILIIL(objLJII2);
        }
        c0f5s.LJJIJIIJI();
        SubcomposeLayoutState subcomposeLayoutState = (SubcomposeLayoutState) objLJII2;
        C0F0S c0f0s = (C0F0S) aLambdaS186S0400000_8.l3;
        c0f5s.LJIILJJIL(-1523807258);
        if (c0f0s != null) {
            LazyLayoutPrefetcher_androidKt.LIZ((C0F0S) aLambdaS186S0400000_8.l3, c388080F3j, subcomposeLayoutState, c0f5s, 576);
        }
        c0f5s.LJJIJIIJI();
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aLambdaS186S0400000_8.l2;
        Function2 function2 = (Function2) aLambdaS186S0400000_8.l1;
        c0f5s.LJIILJJIL(511388516);
        boolean zLJIIJJI = c0f5s.LJIIJJI(c388080F3j) | c0f5s.LJIIJJI(function2);
        Object objLJII3 = c0f5s.LJII();
        if (zLJIIJJI || objLJII3 == c0f5y) {
            objLJII3 = new ALambdaS584S0200000_8(c388080F3j, (C388080F3j) function2, (Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j>) 3);
            c0f5s.LJIILIIL(objLJII3);
        }
        c0f5s.LJJIJIIJI();
        SubcomposeLayoutKt.LIZ(subcomposeLayoutState, interfaceC387190Ezy, (Function2) objLJII3, c0f5s, 8, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS186S0400000_8(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl2, S s, SnapshotStateList<S> snapshotStateList, Function4<? super InterfaceC389250F7w, ? super S, ? super C0F5S, ? super Integer, Unit> function4) {
        super(3);
        this.$t = function4;
        this.l2 = animatedContentTransitionScopeImpl;
        this.l3 = animatedContentTransitionScopeImpl2;
        this.l1 = s;
        this.l0 = snapshotStateList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS186S0400000_8(C0F0S c0f0s, C0F0S c0f0s2, InterfaceC387190Ezy interfaceC387190Ezy, Function2<? super C0F2Y, ? super C0F43, ? extends InterfaceC387300F0j> function2, C0EV9<? extends Function0<? extends C0F2J>> c0ev9) {
        super(3);
        this.$t = c0ev9;
        this.l3 = c0f0s;
        this.l2 = c0f0s2;
        this.l1 = interfaceC387190Ezy;
        this.l0 = function2;
    }
}
