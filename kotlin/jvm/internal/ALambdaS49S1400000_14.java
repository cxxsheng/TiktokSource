package kotlin.jvm.internal;

import X.C0OP6;
import X.C621580OJl;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IReportEventIntercept;
import com.bytedance.android.livesdk.livecommerce.promotion.card.LivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class ALambdaS49S1400000_14 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S1400000_14 aLambdaS49S1400000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Map<String, String> reportParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        ALambdaS334S0300000_14 aLambdaS334S0300000_14 = new ALambdaS334S0300000_14((LivePromotionCard) aLambdaS49S1400000_14.l4, (C621580OJl) aLambdaS49S1400000_14.l2, (BstItemBuilder) aLambdaS49S1400000_14.l3, 1);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        IReportEventIntercept reportIntercept = ((LivePromotionCard) aLambdaS49S1400000_14.l4).a.getReportIntercept();
        boolean z = false;
        if (reportIntercept != null && reportIntercept.LIZ(eventName, reportParams, aLambdaS49S1400000_14.s0, (ECUIPromotion) aLambdaS49S1400000_14.l1, new ALambdaS633S0200000_12(booleanRef, (Ref.BooleanRef) aLambdaS334S0300000_14, (Function2<? super String, ? super Map<String, String>, Unit>) 1))) {
            z = true;
        }
        booleanRef.element = z;
        if (!z) {
            aLambdaS334S0300000_14.invoke(eventName, reportParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S1400000_14 aLambdaS49S1400000_14, Object obj, Object obj2) {
        String eventName = (String) obj;
        Map<String, String> reportParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        ALambdaS334S0300000_14 aLambdaS334S0300000_14 = new ALambdaS334S0300000_14((LivePromotionCardV2) aLambdaS49S1400000_14.l4, (PromotionParams) aLambdaS49S1400000_14.l2, (BstItemBuilder) aLambdaS49S1400000_14.l3, 2);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        IReportEventIntercept reportIntercept = ((LivePromotionCardV2) aLambdaS49S1400000_14.l4).a.getReportIntercept();
        boolean z = false;
        if (reportIntercept != null && reportIntercept.LIZ(eventName, reportParams, aLambdaS49S1400000_14.s0, (C0OP6) aLambdaS49S1400000_14.l1, new ALambdaS633S0200000_12(booleanRef, (Ref.BooleanRef) aLambdaS334S0300000_14, (Function2<? super String, ? super Map<String, String>, Unit>) 2))) {
            z = true;
        }
        booleanRef.element = z;
        if (!z) {
            aLambdaS334S0300000_14.invoke(eventName, reportParams);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S1400000_14(LivePromotionCard livePromotionCard, String str, ECUIPromotion eCUIPromotion, C621580OJl c621580OJl, BstItemBuilder bstItemBuilder, int i) {
        super(2);
        this.$t = i;
        this.l4 = livePromotionCard;
        this.s0 = str;
        this.l1 = eCUIPromotion;
        this.l2 = c621580OJl;
        this.l3 = bstItemBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S1400000_14(LivePromotionCardV2 livePromotionCardV2, String str, C0OP6 c0op6, PromotionParams promotionParams, BstItemBuilder bstItemBuilder, int i) {
        super(2);
        this.$t = i;
        this.l4 = livePromotionCardV2;
        this.s0 = str;
        this.l1 = c0op6;
        this.l2 = promotionParams;
        this.l3 = bstItemBuilder;
    }
}
