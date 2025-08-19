package kotlin.jvm.internal;

import X.AbstractC389020F6z;
import X.C0F5S;
import X.C0F5X;
import X.C0F5Y;
import X.C0F71;
import X.C0F7H;
import X.C0FTM;
import X.C388180F3t;
import X.C388900F6n;
import X.C388940F6r;
import X.C388960F6t;
import X.InterfaceC387190Ezy;
import X.InterfaceC389250F7w;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* loaded from: classes54.dex */
public class ALambdaS34S0600000_8 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0600000_8 aLambdaS34S0600000_8, Object obj, Object obj2) {
        C0F5S c0f5s = (C0F5S) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && c0f5s.LJIIZILJ()) {
            c0f5s.LJIJ();
        } else {
            Function1 function1 = (Function1) aLambdaS34S0600000_8.l5;
            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl = (AnimatedContentTransitionScopeImpl) aLambdaS34S0600000_8.l2;
            c0f5s.LJIILJJIL(-492369756);
            Object objLJII = c0f5s.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = (C388960F6t) function1.invoke(animatedContentTransitionScopeImpl);
                c0f5s.LJIILIIL(objLJII);
            }
            c0f5s.LJJIJIIJI();
            C388960F6t c388960F6t = (C388960F6t) objLJII;
            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(((Transition) aLambdaS34S0600000_8.l4).LIZJ().LIZJ(), aLambdaS34S0600000_8.l3));
            Transition transition = (Transition) aLambdaS34S0600000_8.l4;
            Object obj3 = aLambdaS34S0600000_8.l3;
            Function1 function12 = (Function1) aLambdaS34S0600000_8.l5;
            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2 = (AnimatedContentTransitionScopeImpl) aLambdaS34S0600000_8.l2;
            c0f5s.LJIILJJIL(1157296644);
            boolean zLJIIJJI = c0f5s.LJIIJJI(boolValueOf);
            Object objLJII2 = c0f5s.LJII();
            if (zLJIIJJI || objLJII2 == c0f5y) {
                if (Intrinsics.areEqual(transition.LIZJ().LIZJ(), obj3)) {
                    objLJII2 = AbstractC389020F6z.LIZ;
                } else {
                    objLJII2 = ((C388960F6t) function12.invoke(animatedContentTransitionScopeImpl2)).LIZIZ;
                }
                c0f5s.LJIILIIL(objLJII2);
            }
            c0f5s.LJJIJIIJI();
            AbstractC389020F6z abstractC389020F6z = (AbstractC389020F6z) objLJII2;
            Object obj4 = aLambdaS34S0600000_8.l3;
            Transition transition2 = (Transition) aLambdaS34S0600000_8.l4;
            c0f5s.LJIILJJIL(-492369756);
            Object objLJII3 = c0f5s.LJII();
            if (objLJII3 == c0f5y) {
                objLJII3 = new C388940F6r(Intrinsics.areEqual(obj4, transition2.LIZLLL()));
                c0f5s.LJIILIIL(objLJII3);
            }
            c0f5s.LJJIJIIJI();
            C388940F6r c388940F6r = (C388940F6r) objLJII3;
            C0F71 c0f71 = c388960F6t.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C388180F3t.LIZ(InterfaceC387190Ezy.LIZ, new ALambdaS996S0100000_8(c388960F6t, 0));
            c388940F6r.LIZIZ = Intrinsics.areEqual(aLambdaS34S0600000_8.l3, ((Transition) aLambdaS34S0600000_8.l4).LIZLLL());
            InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = interfaceC387190EzyLIZ.LJIIIZ(c388940F6r);
            Transition transition3 = (Transition) aLambdaS34S0600000_8.l4;
            ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(aLambdaS34S0600000_8.l3, 0);
            c0f5s.LJIILJJIL(841088387);
            boolean zLJIIJJI2 = c0f5s.LJIIJJI(abstractC389020F6z);
            Object objLJII4 = c0f5s.LJII();
            if (zLJIIJJI2 || objLJII4 == c0f5y) {
                objLJII4 = new ALambdaS945S0100000_8(abstractC389020F6z, 0);
                c0f5s.LJIILIIL(objLJII4);
            }
            c0f5s.LJJIJIIJI();
            C388900F6n.LIZ(transition3, aLambdaS892S0100000_8, interfaceC387190EzyLJIIIZ, c0f71, abstractC389020F6z, (Function2) objLJII4, C0FTM.LIZIZ(c0f5s, -616195562, new ALambdaS186S0400000_8((AnimatedContentTransitionScopeImpl) aLambdaS34S0600000_8.l2, (AnimatedContentTransitionScopeImpl<SnapshotStateList>) aLambdaS34S0600000_8.l3, (SnapshotStateList) aLambdaS34S0600000_8.l1, (SnapshotStateList<SnapshotStateList>) aLambdaS34S0600000_8.l0, (Function4<? super InterfaceC389250F7w, ? super SnapshotStateList, ? super C0F5S, ? super Integer, Unit>) 0)), c0f5s, 12582912, 64);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS34S0600000_8 r18, java.lang.Object r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS34S0600000_8.invoke$1(kotlin.jvm.internal.ALambdaS34S0600000_8, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0600000_8(CreateGroupAndShareSelectV1Fragment createGroupAndShareSelectV1Fragment, CreateGroupAndShareSelectV1Fragment createGroupAndShareSelectV1Fragment2, Function1<? super Conversation, Unit> function1, CreateGroupParams createGroupParams, List<? extends IMContact> list, HashMap<String, String> map, Boolean bool) {
        super(2);
        this.$t = bool;
        this.l5 = createGroupAndShareSelectV1Fragment;
        this.l0 = createGroupAndShareSelectV1Fragment2;
        this.l4 = function1;
        this.l3 = createGroupParams;
        this.l1 = list;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S0600000_8(Transition transition, Transition<S> transition2, S s, Function1<? super C0F7H<S>, C388960F6t> function1, AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl, SnapshotStateList<S> snapshotStateList, Function4<? super InterfaceC389250F7w, ? super S, ? super C0F5S, ? super Integer, Unit> function4) {
        super(2);
        this.$t = function4;
        this.l4 = transition;
        this.l3 = transition2;
        this.l5 = s;
        this.l2 = function1;
        this.l1 = animatedContentTransitionScopeImpl;
        this.l0 = snapshotStateList;
    }
}
