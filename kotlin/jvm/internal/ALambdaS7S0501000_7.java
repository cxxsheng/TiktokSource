package kotlin.jvm.internal;

import X.C342200DMx;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.inflow.theme.viewmodel.ThemeFeedViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public class ALambdaS7S0501000_7 extends Lambda implements Function0 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0501000_7 aLambdaS7S0501000_7) {
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aLambdaS7S0501000_7.l3).getPrivilegeInfo();
        if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            depositPresaleActivity.setAppointStatus(2);
        }
        Function0 function0 = (Function0) aLambdaS7S0501000_7.l2;
        if (function0 != null) {
            function0.invoke();
        }
        C342200DMx c342200DMx = ((ProductFeedViewModel) aLambdaS7S0501000_7.l4).c;
        if (c342200DMx != null) {
            c342200DMx.LJIJJLI((FeedCard) aLambdaS7S0501000_7.l0, (InFeedParams) aLambdaS7S0501000_7.l1, aLambdaS7S0501000_7.i5, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0501000_7 aLambdaS7S0501000_7) {
        PromotionProductActivitiesStruct activities;
        PromotionDepositPresaleActivity depositPresaleActivity;
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aLambdaS7S0501000_7.l3).getPrivilegeInfo();
        if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (depositPresaleActivity = activities.getDepositPresaleActivity()) != null) {
            depositPresaleActivity.setAppointStatus(2);
        }
        Function0 function0 = (Function0) aLambdaS7S0501000_7.l2;
        if (function0 != null) {
            function0.invoke();
        }
        C342200DMx c342200DMx = ((ThemeFeedViewModel) aLambdaS7S0501000_7.l4).c;
        if (c342200DMx != null) {
            c342200DMx.LJIJJLI((FeedCard) aLambdaS7S0501000_7.l0, (InFeedParams) aLambdaS7S0501000_7.l1, aLambdaS7S0501000_7.i5, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0501000_7(PromotionProductStruct promotionProductStruct, PromotionProductStruct promotionProductStruct2, Function0<Unit> function0, ThemeFeedViewModel themeFeedViewModel, FeedCard feedCard, InFeedParams inFeedParams, int i) {
        super(0);
        this.$t = i;
        this.l3 = promotionProductStruct;
        this.l2 = promotionProductStruct2;
        this.l4 = function0;
        this.l0 = themeFeedViewModel;
        this.l1 = feedCard;
        this.i5 = inFeedParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S0501000_7(PromotionProductStruct promotionProductStruct, PromotionProductStruct promotionProductStruct2, Function0<Unit> function0, ProductFeedViewModel productFeedViewModel, FeedCard feedCard, InFeedParams inFeedParams, int i) {
        super(0);
        this.$t = i;
        this.l3 = promotionProductStruct;
        this.l2 = promotionProductStruct2;
        this.l4 = function0;
        this.l0 = productFeedViewModel;
        this.l1 = feedCard;
        this.i5 = inFeedParams;
    }
}
