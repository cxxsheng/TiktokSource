package kotlin.jvm.internal;

import X.C0E66;
import X.C0E67;
import X.C354910Dp0;
import X.C355070DpG;
import X.C355810DqS;
import X.InterfaceC354840Dot;
import X.InterfaceC355520Dpz;
import X.InterfaceC355780DqP;
import android.view.View;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowUIAbility;
import com.bytedance.android.shopping.yata.business.function.SelfScrollComponentToPositionFunction;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public class ALambdaS15S1500000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1500000_7 aLambdaS15S1500000_7) {
        Object obj;
        Map<String, ?> map;
        String str;
        InterfaceC355520Dpz interfaceC355520DpzUiAbility = ((C355070DpG) aLambdaS15S1500000_7.l5).LIZ.LIZLLL.uiAbility();
        Map map2 = (Map) aLambdaS15S1500000_7.l2;
        Object obj2 = null;
        if (map2 != null) {
            obj = map2.get("match_vo");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        View viewFindSliceView = interfaceC355520DpzUiAbility.findSliceView(map);
        Map map3 = (Map) aLambdaS15S1500000_7.l2;
        if (map3 != null) {
            obj2 = map3.get("slice_key");
        }
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            str = "";
        }
        if (str.length() != 0 && viewFindSliceView != null) {
            ((C355070DpG) aLambdaS15S1500000_7.l5).LIZ.LIZLLL.uiAbility().scrollToComponent((View) ((Ref.ObjectRef) aLambdaS15S1500000_7.l4).element, ((C355070DpG) aLambdaS15S1500000_7.l5).LIZ.LIZLLL.LIZIZ().findViewBySliceKey(viewFindSliceView, str), null, (Map) aLambdaS15S1500000_7.l3, aLambdaS15S1500000_7.s0, new ALambdaS838S0100000_7((InterfaceC355780DqP) aLambdaS15S1500000_7.l1, 153));
        } else {
            ((InterfaceC355780DqP) aLambdaS15S1500000_7.l1).LIZIZ(new C354910Dp0(30, null, null, true, false));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1500000_7 aLambdaS15S1500000_7) {
        Object obj;
        Map<String, ?> map;
        Object obj2;
        String str;
        BuyNowUIAbility buyNowUIAbilityUiAbility = ((SelfScrollComponentToPositionFunction) aLambdaS15S1500000_7.l5).LIZ.uiAbility();
        Map map2 = (Map) aLambdaS15S1500000_7.l2;
        if (map2 != null) {
            obj = map2.get("match_vo");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        View viewFindSliceView = buyNowUIAbilityUiAbility.findSliceView(map);
        Map map3 = (Map) aLambdaS15S1500000_7.l2;
        if (map3 != null) {
            obj2 = map3.get("slice_key");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        if (((SelfScrollComponentToPositionFunction) aLambdaS15S1500000_7.l5).LIZ.LJFF().isTruthyValue(str) && ((SelfScrollComponentToPositionFunction) aLambdaS15S1500000_7.l5).LIZ.LJFF().isTruthyValue(viewFindSliceView)) {
            ((SelfScrollComponentToPositionFunction) aLambdaS15S1500000_7.l5).LIZ.uiAbility().scrollToComponent((View) ((Ref.ObjectRef) aLambdaS15S1500000_7.l4).element, ((SelfScrollComponentToPositionFunction) aLambdaS15S1500000_7.l5).LIZ.LIZIZ().findViewBySliceKey(viewFindSliceView, str), null, (Map) aLambdaS15S1500000_7.l3, aLambdaS15S1500000_7.s0, new ALambdaS838S0100000_7((Function1) aLambdaS15S1500000_7.l1, 1042));
        } else {
            ((Function1) aLambdaS15S1500000_7.l1).invoke(C0E67.LIZJ(false, null, null, 7));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1500000_7(SelfScrollComponentToPositionFunction selfScrollComponentToPositionFunction, SelfScrollComponentToPositionFunction selfScrollComponentToPositionFunction2, Map<String, ?> map, Ref.ObjectRef<View> objectRef, Map<String, ?> map2, String str, Function1<? super C0E66, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l5 = selfScrollComponentToPositionFunction;
        this.l2 = selfScrollComponentToPositionFunction2;
        this.l4 = map;
        this.l3 = objectRef;
        this.s0 = map2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S1500000_7(C355070DpG c355070DpG, C355070DpG<InterfaceC354840Dot, C355810DqS> c355070DpG2, Map<String, ?> map, Ref.ObjectRef<View> objectRef, Map<String, ?> map2, String str, InterfaceC355780DqP interfaceC355780DqP) {
        super(0);
        this.$t = interfaceC355780DqP;
        this.l5 = c355070DpG;
        this.l2 = c355070DpG2;
        this.l4 = map;
        this.l3 = objectRef;
        this.s0 = map2;
        this.l1 = str;
    }
}
