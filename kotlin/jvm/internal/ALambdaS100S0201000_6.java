package kotlin.jvm.internal;

import X.C644420P9h;
import X.InterfaceC299510Bhq;
import X.InterfaceC299760BiF;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes52.dex */
public class ALambdaS100S0201000_6 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S0201000_6 aLambdaS100S0201000_6) {
        ((Function2) aLambdaS100S0201000_6.l1).invoke((EffectCategoryModel) aLambdaS100S0201000_6.l0, Integer.valueOf(aLambdaS100S0201000_6.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S0201000_6 aLambdaS100S0201000_6) {
        String[] strArr;
        boolean[] zArr;
        String str;
        int i = aLambdaS100S0201000_6.i2;
        if (i != 4) {
            int[] iArr = null;
            Boolean bool = null;
            if (i != 9) {
                if (i == 15) {
                    Object[] objArr = (Object[]) aLambdaS100S0201000_6.l0;
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    Object obj2 = objArr[1];
                    if (obj2 instanceof Boolean) {
                        bool = (Boolean) obj2;
                    }
                    C644420P9h c644420P9h = (C644420P9h) aLambdaS100S0201000_6.l1;
                    if (str != null && bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        InterfaceC299760BiF interfaceC299760BiF = c644420P9h.LJIIIZ;
                        if (interfaceC299760BiF != null) {
                            interfaceC299760BiF.LJIIIIZZ(str, Boolean.valueOf(zBooleanValue));
                        }
                    }
                }
            } else {
                InterfaceC299760BiF interfaceC299760BiF2 = ((C644420P9h) aLambdaS100S0201000_6.l1).LJIIIZ;
                if (interfaceC299760BiF2 != null) {
                    Object[] objArr2 = (Object[]) aLambdaS100S0201000_6.l0;
                    Object obj3 = objArr2[0];
                    if (obj3 instanceof String[]) {
                        strArr = (String[]) obj3;
                    } else {
                        strArr = null;
                    }
                    Object obj4 = objArr2[1];
                    if (obj4 instanceof boolean[]) {
                        zArr = (boolean[]) obj4;
                    } else {
                        zArr = null;
                    }
                    Object obj5 = objArr2[2];
                    if (obj5 instanceof int[]) {
                        iArr = (int[]) obj5;
                    }
                    interfaceC299760BiF2.LJIIJJI(strArr, zArr, iArr);
                }
            }
        } else {
            InterfaceC299510Bhq interfaceC299510Bhq = ((C644420P9h) aLambdaS100S0201000_6.l1).LJIIIIZZ;
            if (interfaceC299510Bhq != null) {
                interfaceC299510Bhq.onInitSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S0201000_6(int i, C644420P9h c644420P9h, Object[] objArr, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = c644420P9h;
        this.l0 = objArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S0201000_6(Function2 function2, Function2<? super EffectCategoryModel, ? super Integer, Unit> function22, EffectCategoryModel effectCategoryModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = function2;
        this.l0 = function22;
        this.i2 = effectCategoryModel;
    }
}
