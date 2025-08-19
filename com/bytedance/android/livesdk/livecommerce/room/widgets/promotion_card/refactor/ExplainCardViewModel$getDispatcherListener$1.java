package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor;

import X.C0OP6;
import X.C0OUP;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.IOpenSchemaProxy;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy.ECLiveCardPanelType;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS53S2200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainCardViewModel$getDispatcherListener$1 implements IDispatcherListener {
    public final /* synthetic */ ExplainCardViewModel LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void beforeOpenLandscapeLotteryPanel() {
        IDispatcherListener.DefaultImpls.beforeOpenLandscapeLotteryPanel(this);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZLLL() {
        C0OUP c0oupDl1 = this.LIZ.dl1();
        if (c0oupDl1 != null) {
            c0oupDl1.LJIIJ(ECLiveCardPanelType.ORDER);
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJIIJ() {
        C0OUP c0oupDl1 = this.LIZ.dl1();
        if (c0oupDl1 != null) {
            c0oupDl1.LJIIJ(ECLiveCardPanelType.SKU);
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void afterOpenPromotionDetail() {
        C0OUP c0oupDl1 = this.LIZ.dl1();
        if (c0oupDl1 != null) {
            c0oupDl1.LJIIJ(ECLiveCardPanelType.GOODS_DETAIL);
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJFF() {
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            iLiveCommerceService.showInteractionAndEnterRoom(this.LIZ.g.LJJJJJL());
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void checkSkuError(ECUIPromotion eCUIPromotion) {
        IDispatcherListener.DefaultImpls.checkSkuError(this, eCUIPromotion);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final boolean LJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        IOpenSchemaProxy iOpenSchemaProxy = this.LIZ.h;
        if (iOpenSchemaProxy != null && iOpenSchemaProxy.open(schema)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZ(PromotionParams promotionParams, String str) {
        IDispatcherListener.DefaultImpls.LIZ(str, promotionParams);
    }

    public ExplainCardViewModel$getDispatcherListener$1(ExplainCardViewModel explainCardViewModel, String str) {
        this.LIZ = explainCardViewModel;
        this.LIZIZ = str;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZJ(Context context, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.kl1(context, btmModel);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJIIIIZZ(Context context, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.kl1(context, btmModel);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final boolean LJIIIZ(String clickArea, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        return this.LIZ.F.invoke(clickArea, btmModel).booleanValue();
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZIZ(PromotionParams promotionParams, String clickArea) {
        IECBuyNowService buyNowService;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            buyNowService.prefetchBuyNowOnLiveRoom(promotionParams.a, new PrefetchExtraParams(null), BuyNowPrefetchType.CLICK);
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final Map<String, String> appendClickProductEventParams(String eventName, Map<String, String> eventParams) {
        Map<String, ? extends Map<String, String>> mapInvoke;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        HashMap map = new HashMap();
        Function0<? extends Map<String, ? extends Map<String, String>>> function0 = this.LIZ.i;
        if (function0 != null && (mapInvoke = function0.invoke()) != null) {
            Map<String, String> map2 = mapInvoke.get("all");
            if (map2 != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            Map<String, String> map3 = mapInvoke.get(eventName);
            if (map3 != null) {
                for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                    map.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        return map;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final boolean LJII(Context context, BtmModel btmModel, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!z) {
            this.LIZ.kl1(context, btmModel);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJI(String clickArea, C0OP6 promotion, BtmItemBuilder btmItemBuilder) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        ECUIPromotion value = this.LIZ.j.getValue();
        ExplainCardViewModel explainCardViewModel = this.LIZ;
        UtilityKotlinExtentionsKt.LIZLLL(value, explainCardViewModel.d, new ALambdaS53S2200000_14(clickArea, explainCardViewModel, btmItemBuilder, this.LIZIZ, 1));
    }
}
