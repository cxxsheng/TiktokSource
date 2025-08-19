package kotlin.jvm.internal;

import X.C21453918qs;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2345581Gkz;
import X.C2351041Gtn;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryViewHolder;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS22S0202000_51 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public int i3;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0202000_51 aLambdaS22S0202000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS22S0202000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onVideoSizeChanged((TTVideoEngine) aLambdaS22S0202000_51.l0, aLambdaS22S0202000_51.i3, aLambdaS22S0202000_51.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0202000_51 aLambdaS22S0202000_51) {
        String typeString;
        C2345581Gkz c2345581Gkz = (C2345581Gkz) aLambdaS22S0202000_51.l1;
        int i = c2345581Gkz.h;
        if (i != aLambdaS22S0202000_51.i3) {
            c2345581Gkz.f.get(i).setSelected(false);
            ((C2345581Gkz) aLambdaS22S0202000_51.l1).f.get(aLambdaS22S0202000_51.i3).setSelected(true);
            CategoryViewHolder categoryViewHolder = ((C2345581Gkz) aLambdaS22S0202000_51.l1).i;
            if (categoryViewHolder != null) {
                categoryViewHolder.a.LIZ(false);
            }
            C2345581Gkz c2345581Gkz2 = (C2345581Gkz) aLambdaS22S0202000_51.l1;
            CategoryViewHolder categoryViewHolder2 = (CategoryViewHolder) aLambdaS22S0202000_51.l0;
            c2345581Gkz2.i = categoryViewHolder2;
            c2345581Gkz2.h = aLambdaS22S0202000_51.i3;
            categoryViewHolder2.a.LIZ(true);
            C2345581Gkz c2345581Gkz3 = (C2345581Gkz) aLambdaS22S0202000_51.l1;
            Function2<? super PromotionCategory, ? super Integer, Unit> function2 = c2345581Gkz3.g;
            if (function2 != null) {
                function2.invoke(c2345581Gkz3.f.get(aLambdaS22S0202000_51.i3), Integer.valueOf(aLambdaS22S0202000_51.i2));
            }
            C2345581Gkz c2345581Gkz4 = (C2345581Gkz) aLambdaS22S0202000_51.l1;
            c2345581Gkz4.LLLLIL(false, c2345581Gkz4.f, aLambdaS22S0202000_51.i2, Boolean.FALSE);
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            PromotionCategory promotionCategory = (PromotionCategory) CollectionsKt___CollectionsKt.getOrNull(((C2345581Gkz) aLambdaS22S0202000_51.l1).f, aLambdaS22S0202000_51.i2);
            if (promotionCategory != null) {
                typeString = promotionCategory.getTypeString();
            } else {
                typeString = null;
            }
            c2214471Bf0LIZ.LIZLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", typeString)), "good_list", "categories");
        } else {
            c2345581Gkz.LLLLIL(false, c2345581Gkz.f, aLambdaS22S0202000_51.i2, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0202000_51(C21453918qs c21453918qs, TTVideoEngine tTVideoEngine, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = c21453918qs;
        this.l0 = tTVideoEngine;
        this.i3 = i;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0202000_51(C2345581Gkz c2345581Gkz, int i, CategoryViewHolder categoryViewHolder, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = c2345581Gkz;
        this.i3 = i;
        this.l0 = categoryViewHolder;
        this.i2 = i2;
    }
}
