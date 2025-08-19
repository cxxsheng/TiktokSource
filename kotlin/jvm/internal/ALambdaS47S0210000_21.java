package kotlin.jvm.internal;

import X.AbstractC893690Yuy;
import X.C897600Z3b;
import X.C898510Z6o;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1204960hLv;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public class ALambdaS47S0210000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0210000_21 aLambdaS47S0210000_21, Object obj) {
        String str;
        ?? it = (AiCardClientDataHolder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.a;
        Integer num = (Integer) aLambdaS47S0210000_21.l1;
        if (num != null && i == num.intValue()) {
            return Boolean.TRUE;
        }
        if (!aLambdaS47S0210000_21.z2 || ((str = it.c) != null && str.length() != 0)) {
            ((Ref.ObjectRef) aLambdaS47S0210000_21.l0).element = it;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0210000_21 aLambdaS47S0210000_21, Object obj) {
        Object data;
        InterfaceC1203340hJJ interfaceC1203340hJJ;
        AbstractC893690Yuy abstractC893690Yuy;
        InterfaceC1204960hLv interfaceC1204960hLv;
        int i;
        int iValueOf;
        int i2;
        boolean z;
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C897600Z3b c897600Z3b = (C897600Z3b) aLambdaS47S0210000_21.l1;
        RenderInfoItem renderInfoItem = it.getRenderInfoItem();
        if (renderInfoItem != null) {
            if (renderInfoItem.LIZLLL() == null) {
                renderInfoItem.LJII(new UiInfo());
            }
            UiInfo uiInfoLIZLLL = renderInfoItem.LIZLLL();
            boolean z2 = false;
            if (uiInfoLIZLLL != null) {
                if (c897600Z3b != null && c897600Z3b.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                uiInfoLIZLLL.LJIJJLI(!z);
            }
            UiInfo uiInfoLIZLLL2 = renderInfoItem.LIZLLL();
            if (uiInfoLIZLLL2 != null) {
                if (c897600Z3b != null && c897600Z3b.LIZIZ) {
                    z2 = true;
                }
                uiInfoLIZLLL2.LJIILL(!z2);
            }
            UiInfo uiInfoLIZLLL3 = renderInfoItem.LIZLLL();
            if (uiInfoLIZLLL3 != null) {
                if (c897600Z3b != null) {
                    i2 = c897600Z3b.LIZ;
                } else {
                    i2 = 12;
                }
                uiInfoLIZLLL3.LJIJI(Integer.valueOf(i2));
            }
            UiInfo uiInfoLIZLLL4 = renderInfoItem.LIZLLL();
            int i3 = 8;
            if (uiInfoLIZLLL4 != null) {
                if (c897600Z3b != null) {
                    iValueOf = Integer.valueOf(c897600Z3b.LJFF);
                } else {
                    iValueOf = 8;
                }
                uiInfoLIZLLL4.LJIJ(iValueOf);
            }
            UiInfo uiInfoLIZLLL5 = renderInfoItem.LIZLLL();
            if (uiInfoLIZLLL5 != null) {
                if (c897600Z3b != null) {
                    i3 = c897600Z3b.LJI;
                }
                uiInfoLIZLLL5.LJIIZILJ(Integer.valueOf(i3));
            }
            UiInfo uiInfoLIZLLL6 = renderInfoItem.LIZLLL();
            if (uiInfoLIZLLL6 != null) {
                if (c897600Z3b != null) {
                    i = c897600Z3b.LIZLLL;
                } else {
                    i = R.color.__res_0x7f060114;
                }
                uiInfoLIZLLL6.LJIILJJIL(Integer.valueOf(i));
            }
        }
        BusinessDataItem businessDataItem = it.getBusinessDataItem();
        ICachalotCard iCachalotCardLLZLLIL = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if ((data instanceof InterfaceC1204960hLv) && (interfaceC1204960hLv = (InterfaceC1204960hLv) data) != null) {
            interfaceC1204960hLv.setUseClientStyle(true);
        }
        if (aLambdaS47S0210000_21.z2 && (interfaceC1203340hJJ = (InterfaceC1203340hJJ) aLambdaS47S0210000_21.l0) != null) {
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
    public ALambdaS47S0210000_21(C897600Z3b c897600Z3b, boolean z, InterfaceC1203340hJJ interfaceC1203340hJJ, int i) {
        super(1);
        this.$t = i;
        this.l1 = c897600Z3b;
        this.z2 = z;
        this.l0 = interfaceC1203340hJJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S0210000_21(Integer num, Integer num2, boolean z, Ref.ObjectRef<AiCardClientDataHolder> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = num;
        this.z2 = num2;
        this.l0 = z;
    }
}
