package com.bytedance.android.shopping.inflow.promo.viewmodel;

import X.C337620D5h;
import X.C342200DMx;
import X.C342290DNg;
import X.C343040DQd;
import X.C343110DQk;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.shopping.inflow.common.action.InFeedCardActionHelper;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.common.viewmodel.UselessJediViewModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.promo.data.repo.PromoFeedActivityRepository;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;

/* loaded from: classes53.dex */
public final class PromoCardViewModel extends UselessJediViewModel {
    public PromoFeedActivityRepository b;
    public InFeedCardViewModel c;
    public final MutableLiveData d = new MutableLiveData();

    public final C342200DMx al1() {
        InFeedCardViewModel inFeedCardViewModel = this.c;
        if (inFeedCardViewModel != null) {
            return inFeedCardViewModel.d;
        }
        return null;
    }

    public final InFeedParams bl1() {
        InFeedCardViewModel inFeedCardViewModel = this.c;
        if (inFeedCardViewModel != null) {
            return inFeedCardViewModel.b;
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        InFeedParams inFeedParamsBl1 = bl1();
        if (inFeedParamsBl1 != null) {
            C343040DQd.LIZ(inFeedParamsBl1);
        }
    }

    public final Integer Zk1(FeedCard feedCard) {
        Integer numValueOf;
        MutableLiveData mutableLiveData;
        List list;
        PromoFeedActivityRepository promoFeedActivityRepository = this.b;
        if (promoFeedActivityRepository != null && (mutableLiveData = promoFeedActivityRepository.f) != null && (list = (List) mutableLiveData.getValue()) != null) {
            numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends FeedCard>) list, feedCard));
        } else {
            numValueOf = null;
        }
        int iLJFF = C337620D5h.LJFF(-1, numValueOf);
        if (iLJFF < 0) {
            return null;
        }
        return Integer.valueOf(iLJFF);
    }

    public final void Yk1(FeedCard feedCard, BtmItemBuilder btmItemBuilder) {
        C343110DQk coupon;
        InFeedCardActionHelper inFeedCardActionHelper;
        Integer numZk1 = Zk1(feedCard);
        if (numZk1 != null) {
            numZk1.intValue();
            InFeedCardViewModel inFeedCardViewModel = this.c;
            if (inFeedCardViewModel != null && (inFeedCardActionHelper = inFeedCardViewModel.c) != null) {
                inFeedCardActionHelper.LIZIZ(feedCard, new ALambdaS532S0200000_7(this, feedCard, 112), btmItemBuilder);
            }
            C342200DMx c342200DMxAl1 = al1();
            if (c342200DMxAl1 != null && feedCard != null && (coupon = feedCard.getCoupon()) != null) {
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("coupon_id", coupon.LJI()), TuplesKt.to("inflow_order", -1));
                C342290DNg.LIZIZ(mapMutableMapOf, btmItemBuilder);
                c342200DMxAl1.LIZIZ("click_ecom_coupon", mapMutableMapOf);
            }
        }
    }
}
