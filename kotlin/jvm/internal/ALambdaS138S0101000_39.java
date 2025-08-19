package kotlin.jvm.internal;

import X.C12HM;
import X.C12HN;
import X.InterfaceC1244704nC;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.gamecp.cloudgame_impl.helper.CommercializeHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ALambdaS138S0101000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S0101000_39 aLambdaS138S0101000_39, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            UtilityKotlinExtentionsKt.LJI(2000L, false, false, new ALambdaS183S0101000_39((CommercializeHelper) aLambdaS138S0101000_39.l0, aLambdaS138S0101000_39.i1, 9));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S0101000_39 aLambdaS138S0101000_39, Object obj) {
        C12HN c12hn = ((C12HM) obj).LIZ;
        c12hn.LJIIIIZZ = aLambdaS138S0101000_39.i1;
        c12hn.LJIIIZ = (InterfaceC1244704nC) aLambdaS138S0101000_39.l0;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0101000_39(int i, InterfaceC1244704nC interfaceC1244704nC, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = interfaceC1244704nC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0101000_39(CommercializeHelper commercializeHelper, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = commercializeHelper;
        this.i1 = i;
    }
}
