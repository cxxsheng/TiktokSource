package kotlin.jvm.internal;

import X.C0OS8;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCheckResponse;
import com.bytedance.android.ec.model.response.UltimateBuy;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class ALambdaS3S0800000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S0800000_14 aLambdaS3S0800000_14, Object obj) throws JSONException {
        ECPromotionCheckResponse checkResp = (ECPromotionCheckResponse) obj;
        Intrinsics.checkNotNullParameter(checkResp, "checkResp");
        ((PromotionJumpDispatcher) aLambdaS3S0800000_14.l7).LJIIIZ(checkResp, (ECUIPromotion) aLambdaS3S0800000_14.l4);
        if (!((PromotionJumpDispatcher) aLambdaS3S0800000_14.l7).LJIJJLI((Context) aLambdaS3S0800000_14.l3, checkResp, (ECUIPromotion) aLambdaS3S0800000_14.l4, (PromotionParams) aLambdaS3S0800000_14.l5, (BtmModel) aLambdaS3S0800000_14.l1, null, (View) aLambdaS3S0800000_14.l6, (Pair) aLambdaS3S0800000_14.l2)) {
            ((C0OS8) aLambdaS3S0800000_14.l0).LIZ(checkResp.getAddCartParams(), checkResp);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S0800000_14 aLambdaS3S0800000_14, Object obj) throws JSONException {
        int type;
        ECPromotionCheckResponse it = (ECPromotionCheckResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PromotionJumpDispatcher) aLambdaS3S0800000_14.l7).LJIIIZ(it, (ECUIPromotion) aLambdaS3S0800000_14.l4);
        IDispatcherListener iDispatcherListener = ((PromotionJumpDispatcher) aLambdaS3S0800000_14.l7).LIZJ;
        if (iDispatcherListener != null) {
            iDispatcherListener.LJFF();
        }
        ECUIPromotion eCUIPromotion = (ECUIPromotion) aLambdaS3S0800000_14.l4;
        UltimateBuy ultimateBuy = it.getUltimateBuy();
        if (ultimateBuy != null) {
            type = ultimateBuy.getType();
        } else {
            type = 0;
        }
        eCUIPromotion.setUltimateBuyType(type);
        ((PromotionJumpDispatcher) aLambdaS3S0800000_14.l7).LJIJJLI((Context) aLambdaS3S0800000_14.l3, it, (ECUIPromotion) aLambdaS3S0800000_14.l4, (PromotionParams) aLambdaS3S0800000_14.l5, (BtmModel) aLambdaS3S0800000_14.l1, (InterfaceC623520OQx) aLambdaS3S0800000_14.l0, (View) aLambdaS3S0800000_14.l6, (Pair) aLambdaS3S0800000_14.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0800000_14(PromotionJumpDispatcher promotionJumpDispatcher, PromotionJumpDispatcher promotionJumpDispatcher2, ECUIPromotion eCUIPromotion, Context context, PromotionParams promotionParams, BtmModel btmModel, View view, Pair<Integer, Integer> pair, C0OS8 c0os8) {
        super(1);
        this.$t = c0os8;
        this.l7 = promotionJumpDispatcher;
        this.l4 = promotionJumpDispatcher2;
        this.l3 = eCUIPromotion;
        this.l5 = context;
        this.l1 = promotionParams;
        this.l6 = btmModel;
        this.l2 = view;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S0800000_14(PromotionJumpDispatcher promotionJumpDispatcher, PromotionJumpDispatcher promotionJumpDispatcher2, ECUIPromotion eCUIPromotion, Context context, PromotionParams promotionParams, BtmModel btmModel, InterfaceC623520OQx interfaceC623520OQx, View view, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l7 = promotionJumpDispatcher;
        this.l4 = promotionJumpDispatcher2;
        this.l3 = eCUIPromotion;
        this.l5 = context;
        this.l1 = promotionParams;
        this.l0 = btmModel;
        this.l6 = interfaceC623520OQx;
        this.l2 = view;
    }
}
