package kotlin.jvm.internal;

import com.bytedance.android.live.profit.redpacket.RedpacketClientIconModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.FlagEnum;

/* loaded from: classes39.dex */
public class ALambdaS56S0001000_43 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0001000_43(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S0001000_43 aLambdaS56S0001000_43, Object obj) {
        RedpacketClientIconModel iconModel = (RedpacketClientIconModel) obj;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        iconModel.LJIILL(aLambdaS56S0001000_43.i0, 0L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S0001000_43 aLambdaS56S0001000_43, Object obj) {
        boolean z;
        FlagEnum flagEnum = (FlagEnum) ((Enum) obj);
        if ((aLambdaS56S0001000_43.i0 & flagEnum.getMask()) == flagEnum.getValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S0001000_43 aLambdaS56S0001000_43, Object obj) {
        boolean z;
        FlagEnum flagEnum = (FlagEnum) ((Enum) obj);
        if ((aLambdaS56S0001000_43.i0 & flagEnum.getMask()) == flagEnum.getValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
