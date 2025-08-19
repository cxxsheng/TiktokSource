package kotlin.jvm.internal;

import X.AbstractC893690Yuy;
import X.C0Z8B;
import X.C898510Z6o;
import X.C898760Z7n;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1204960hLv;
import X.InterfaceC891850Ys0;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public class ALambdaS91S0110000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S0110000_21 aLambdaS91S0110000_21, Object obj) {
        C0Z8B it = (C0Z8B) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ(aLambdaS91S0110000_21.z1, (C898760Z7n) aLambdaS91S0110000_21.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S0110000_21 aLambdaS91S0110000_21, Object obj) {
        Object data;
        InterfaceC1203340hJJ interfaceC1203340hJJ;
        AbstractC893690Yuy abstractC893690Yuy;
        InterfaceC1204960hLv interfaceC1204960hLv;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        ICachalotCard iCachalotCardLLZLLIL = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof InterfaceC1204960hLv) && (interfaceC1204960hLv = (InterfaceC1204960hLv) data) != null) {
            interfaceC1204960hLv.setUseClientStyle(false);
        }
        if (aLambdaS91S0110000_21.z1 && (interfaceC1203340hJJ = (InterfaceC1203340hJJ) aLambdaS91S0110000_21.l0) != null) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL = interfaceC1203340hJJ.LJIILIIL();
            if (interfaceC891850Ys0LJIILIIL != null) {
                iCachalotCardLLZLLIL = interfaceC891850Ys0LJIILIIL.LLZLLIL(it);
            }
            if ((iCachalotCardLLZLLIL instanceof AbstractC893690Yuy) && (abstractC893690Yuy = (AbstractC893690Yuy) iCachalotCardLLZLLIL) != null) {
                abstractC893690Yuy.LJJLIIIJ();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0110000_21(boolean z, InterfaceC1203340hJJ interfaceC1203340hJJ, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = interfaceC1203340hJJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0110000_21(boolean z, C898760Z7n c898760Z7n, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c898760Z7n;
    }
}
