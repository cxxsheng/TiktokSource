package kotlin.jvm.internal;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS25S1210000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S1210000_51 aLambdaS25S1210000_51) {
        if (aLambdaS25S1210000_51.z3) {
            CouponGrowProvider.Companion.LJIIJ((Context) aLambdaS25S1210000_51.l1, aLambdaS25S1210000_51.s0, (PromotionListController) aLambdaS25S1210000_51.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S1210000_51 aLambdaS25S1210000_51) {
        if (aLambdaS25S1210000_51.z3) {
            CouponGrowProvider.Companion.LJIIJ((Context) aLambdaS25S1210000_51.l1, aLambdaS25S1210000_51.s0, (PromotionListController) aLambdaS25S1210000_51.l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1210000_51(boolean z, Context context, String str, PromotionListController promotionListController, int i) {
        super(0);
        this.$t = i;
        this.z3 = z;
        this.l1 = context;
        this.s0 = str;
        this.l2 = promotionListController;
    }
}
