package kotlin.jvm.internal;

import X.C0OOF;
import X.InterfaceC623520OQx;
import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public class ALambdaS4S3600000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S3600000_14 aLambdaS4S3600000_14, Object obj, Object obj2) {
        IPromotionJumpDispatcher jumpHelper = (IPromotionJumpDispatcher) obj;
        ECUIPromotion promotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(jumpHelper, "jumpHelper");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        PromotionParams promotionParamsYk1 = ((ExplainCardViewModel) aLambdaS4S3600000_14.l8).Yk1(promotion);
        InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS4S3600000_14.l3;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZ(promotionParamsYk1);
        }
        String str = aLambdaS4S3600000_14.s2;
        IPromotionJumpDispatcher.LIZ.getClass();
        jumpHelper.LIZJ(promotionParamsYk1, str, C0OOF.LIZ(promotion, str), aLambdaS4S3600000_14.s0, (BtmItemBuilder) aLambdaS4S3600000_14.l4, (View) aLambdaS4S3600000_14.l7, false);
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(aLambdaS4S3600000_14.s1), aLambdaS4S3600000_14.s0);
        InterfaceC623520OQx interfaceC623520OQx2 = (InterfaceC623520OQx) aLambdaS4S3600000_14.l3;
        if (interfaceC623520OQx2 != null) {
            interfaceC623520OQx2.LIZJ(btmModelLIZLLL);
        }
        jumpHelper.LJII((Context) aLambdaS4S3600000_14.l5, aLambdaS4S3600000_14.s2, promotionParamsYk1, btmModelLIZLLL, (InterfaceC623520OQx) aLambdaS4S3600000_14.l3, (View) aLambdaS4S3600000_14.l7, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S3600000_14 aLambdaS4S3600000_14, Object obj, Object obj2) {
        IPromotionJumpDispatcher jumpHelper = (IPromotionJumpDispatcher) obj;
        ECUIPromotion promotion = (ECUIPromotion) obj2;
        Intrinsics.checkNotNullParameter(jumpHelper, "jumpHelper");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        PromotionParams promotionParamsAl1 = ((ExplainCardViewModel) aLambdaS4S3600000_14.l8).al1(promotion);
        InterfaceC623520OQx interfaceC623520OQx = (InterfaceC623520OQx) aLambdaS4S3600000_14.l3;
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZ(promotionParamsAl1);
        }
        String str = aLambdaS4S3600000_14.s2;
        IPromotionJumpDispatcher.LIZ.getClass();
        jumpHelper.LIZJ(promotionParamsAl1, str, C0OOF.LIZ(promotion, str), aLambdaS4S3600000_14.s0, (BtmItemBuilder) aLambdaS4S3600000_14.l4, (View) aLambdaS4S3600000_14.l7, false);
        Context context = (Context) aLambdaS4S3600000_14.l5;
        String str2 = aLambdaS4S3600000_14.s2;
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(aLambdaS4S3600000_14.s1), aLambdaS4S3600000_14.s0);
        InterfaceC623520OQx interfaceC623520OQx2 = (InterfaceC623520OQx) aLambdaS4S3600000_14.l3;
        if (interfaceC623520OQx2 != null) {
            interfaceC623520OQx2.LIZJ(btmModelLIZLLL);
        }
        jumpHelper.LJII(context, str2, promotionParamsAl1, btmModelLIZLLL, (InterfaceC623520OQx) aLambdaS4S3600000_14.l3, (View) aLambdaS4S3600000_14.l7, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S3600000_14(ExplainCardViewModel explainCardViewModel, ExplainCardViewModel explainCardViewModel2, InterfaceC623520OQx interfaceC623520OQx, String str, String str2, BtmItemBuilder btmItemBuilder, View view, String str3, Context context, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l8 = explainCardViewModel;
        this.l3 = explainCardViewModel2;
        this.s2 = interfaceC623520OQx;
        this.s0 = str;
        this.l4 = str2;
        this.l7 = btmItemBuilder;
        this.s1 = view;
        this.l5 = str3;
        this.l6 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S3600000_14(ExplainCardViewModel explainCardViewModel, ExplainCardViewModel explainCardViewModel2, InterfaceC623520OQx interfaceC623520OQx, String str, String str2, BtmItemBuilder btmItemBuilder, View view, Context context, String str3, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l8 = explainCardViewModel;
        this.l3 = explainCardViewModel2;
        this.s2 = interfaceC623520OQx;
        this.s0 = str;
        this.l4 = str2;
        this.l7 = btmItemBuilder;
        this.l5 = view;
        this.s1 = context;
        this.l6 = str3;
    }
}
