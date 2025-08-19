package com.bytedance.android.shopping.inflow.product.viewmodel;

import X.C0DNQ;
import X.C0DQM;
import X.C337620D5h;
import X.C342200DMx;
import X.C342290DNg;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.viewmodel.UselessJediViewModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.model.FeedCardProduct;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MixedProductFeedViewModel extends UselessJediViewModel {
    public InFeedParams b;
    public InFeedCardActionHelper c;
    public C342200DMx d;
    public MixedProductFeedRepository e;
    public long i;
    public final MutableLiveData f = new MutableLiveData();
    public final AConsumerS95S0100000_7 g = new AConsumerS95S0100000_7(this, 78);
    public long h = SystemClock.uptimeMillis();
    public int j = -1;
    public final String k = "aweme://search?enter_from=search_order_center&search_style=commodity_center&previous_page=search_order_center&enter_from_second=inflow__homepage_top_tab_halfpage&needBack2Origin=1&display_hint=搜你想看的&is_search_button=1&search_entrance_style=input&ecom_scene_id=1031";

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        MutableLiveData mutableLiveData;
        List list;
        MixedFeedCard mixedFeedCard;
        FeedCardProduct promotion;
        PromotionProductStruct product;
        PromotionProductBaseStruct baseInfo;
        super.onCleared();
        InFeedParams inFeedParams = this.b;
        if (inFeedParams != null) {
            C0DQM.LIZ(inFeedParams);
        }
        C342200DMx c342200DMx = this.d;
        if (c342200DMx != null) {
            long j = this.i;
            MixedProductFeedRepository mixedProductFeedRepository = this.e;
            String productId = null;
            if (mixedProductFeedRepository != null && (mutableLiveData = mixedProductFeedRepository.f) != null && (list = (List) mutableLiveData.getValue()) != null && (mixedFeedCard = (MixedFeedCard) CollectionsKt___CollectionsKt.getOrNull(list, this.j)) != null && (promotion = mixedFeedCard.getPromotion()) != null && (product = promotion.getProduct()) != null && (baseInfo = product.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            }
            c342200DMx.LJIJI(j, productId);
        }
    }

    public final Integer cl1(MixedFeedCard mixedFeedCard) {
        MutableLiveData mutableLiveData;
        Integer numValueOf;
        MixedProductFeedRepository mixedProductFeedRepository = this.e;
        if (mixedProductFeedRepository == null || (mutableLiveData = mixedProductFeedRepository.f) == null) {
            return null;
        }
        List list = (List) mutableLiveData.getValue();
        if (list != null) {
            numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends MixedFeedCard>) list, mixedFeedCard));
        } else {
            numValueOf = null;
        }
        int iLJFF = C337620D5h.LJFF(-1, numValueOf);
        if (iLJFF < 0) {
            return null;
        }
        return Integer.valueOf(iLJFF);
    }

    public final void Zk1(MixedFeedCard mixedFeedCard, BtmItemBuilder btmItemBuilder) {
        FeedCard feedCardLIZ;
        Integer numCl1 = cl1(mixedFeedCard);
        if (numCl1 != null) {
            int iIntValue = numCl1.intValue();
            InFeedCardActionHelper inFeedCardActionHelper = this.c;
            if (inFeedCardActionHelper != null) {
                if (mixedFeedCard != null) {
                    feedCardLIZ = C0DNQ.LIZ(mixedFeedCard);
                } else {
                    feedCardLIZ = null;
                }
                inFeedCardActionHelper.LIZLLL(feedCardLIZ, this.b, new ALambdaS480S0200000_7(mixedFeedCard, this, 119));
            }
            C342200DMx c342200DMx = this.d;
            if (c342200DMx != null) {
                c342200DMx.LJIIL(iIntValue, btmItemBuilder, null);
            }
        }
    }

    public final void Yk1(MixedFeedCard mixedFeedCard, BtmItemBuilder btmItemBuilder) {
        FeedCard feedCardLIZ;
        ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(mixedFeedCard, this, 118);
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(412);
        ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(mixedFeedCard, this, 111);
        Integer numCl1 = cl1(mixedFeedCard);
        if (numCl1 != null) {
            int iIntValue = numCl1.intValue();
            if (mixedFeedCard != null) {
                C0DNQ.LIZ(mixedFeedCard);
            }
            BcmParams bcmParams = new BcmParams();
            InFeedCardActionHelper inFeedCardActionHelper = this.c;
            FeedCard feedCardLIZ2 = null;
            if (inFeedCardActionHelper != null) {
                if (mixedFeedCard != null) {
                    feedCardLIZ = C0DNQ.LIZ(mixedFeedCard);
                } else {
                    feedCardLIZ = null;
                }
                inFeedCardActionHelper.LIZJ(feedCardLIZ, this.b, iIntValue, aLambdaS480S0200000_7, aFLambdaS303S0000000_7, aLambdaS532S0200000_7, btmItemBuilder, bcmParams);
            }
            C342200DMx c342200DMx = this.d;
            if (c342200DMx != null) {
                if (mixedFeedCard != null) {
                    feedCardLIZ2 = C0DNQ.LIZ(mixedFeedCard);
                }
                c342200DMx.LJIL(feedCardLIZ2, iIntValue, true, "", btmItemBuilder);
            }
        }
    }

    public final void al1(View view, String area) {
        String str;
        Activity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(area, "area");
        if (Intrinsics.areEqual("box", area)) {
            str = "c9107.d17225";
        } else {
            str = "c9107.d0528";
        }
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.TRUE);
        btmItemBuilder.withView(view);
        Uri uri = Uri.parse(this.k);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriLJ = C342290DNg.LJ(uri, btmItemBuilder);
        ECRouterService eCRouterService = ECRouterService.INSTANCE;
        InFeedCardActionHelper inFeedCardActionHelper = this.c;
        if (inFeedCardActionHelper != null) {
            activity = inFeedCardActionHelper.b;
        } else {
            activity = null;
        }
        eCRouterService.openSchema(activity, uriLJ.toString());
        C342200DMx c342200DMx = this.d;
        if (c342200DMx != null) {
            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_area", area));
            C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
            c342200DMx.LIZIZ("click_search_button", mapMutableMapOf);
        }
    }

    public final void bl1(MixedFeedCard mixedFeedCard, String clickArea, BtmItemBuilder btmItemBuilder) {
        FeedCard feedCardLIZ;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Integer numCl1 = cl1(mixedFeedCard);
        if (numCl1 != null) {
            int iIntValue = numCl1.intValue();
            if (mixedFeedCard != null) {
                C0DNQ.LIZ(mixedFeedCard);
            }
            BcmParams bcmParams = new BcmParams();
            InFeedCardActionHelper inFeedCardActionHelper = this.c;
            FeedCard feedCardLIZ2 = null;
            if (inFeedCardActionHelper != null) {
                if (mixedFeedCard != null) {
                    feedCardLIZ = C0DNQ.LIZ(mixedFeedCard);
                } else {
                    feedCardLIZ = null;
                }
                inFeedCardActionHelper.LJFF(feedCardLIZ, iIntValue, this.b, btmItemBuilder, bcmParams);
            }
            C342200DMx c342200DMx = this.d;
            if (c342200DMx != null) {
                if (mixedFeedCard != null) {
                    feedCardLIZ2 = C0DNQ.LIZ(mixedFeedCard);
                }
                c342200DMx.LJIL(feedCardLIZ2, iIntValue, false, clickArea, btmItemBuilder);
            }
        }
    }
}
