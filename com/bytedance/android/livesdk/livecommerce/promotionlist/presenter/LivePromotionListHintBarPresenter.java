package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.AbstractC2345521Gkt;
import X.C0OV6;
import X.C1358710lLu;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C2344521GjH;
import X.C2344631GjS;
import X.C2344671GjW;
import X.C2345151GkI;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.ExplainingPromotionBar;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class LivePromotionListHintBarPresenter extends AbstractC2345521Gkt {
    public ECPromotionListHintBannerView e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.AbstractC2345521Gkt, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        if (this.d) {
            ECPromotionListHintBannerView eCPromotionListHintBannerView = this.e;
            if (eCPromotionListHintBannerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
                eCPromotionListHintBannerView = null;
            }
            eCPromotionListHintBannerView.f.LIZLLL();
            eCPromotionListHintBannerView.g.LIZLLL();
            eCPromotionListHintBannerView.c.setVisibility(8);
            ExplainingPromotionBar explainingPromotionBar = eCPromotionListHintBannerView.d;
            TimonTransmit.android_view_View_removeCallbacks(explainingPromotionBar, explainingPromotionBar.c);
            explainingPromotionBar.setVisibility(8);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC2345521Gkt
    public final void LLJL() {
        RealRoomController realRoomControllerLJJIIJ;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.iron.ui.ECPromotionListHintBannerView");
        ECPromotionListHintBannerView eCPromotionListHintBannerView = (ECPromotionListHintBannerView) view;
        this.e = eCPromotionListHintBannerView;
        PromotionListController promotionListControllerLJJIJL = null;
        if (eCPromotionListHintBannerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
            eCPromotionListHintBannerView = null;
        }
        eCPromotionListHintBannerView.setRoomId(LLJJL().gl1().getRoomId());
        ECPromotionListHintBannerView eCPromotionListHintBannerView2 = this.e;
        if (eCPromotionListHintBannerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintBannerView");
            eCPromotionListHintBannerView2 = null;
        }
        C0OV6 c0ov6 = LLJJL().o;
        if (c0ov6 != null && (realRoomControllerLJJIIJ = c0ov6.LJJIIJ()) != null) {
            promotionListControllerLJJIJL = realRoomControllerLJJIIJ.LJJIJL();
        }
        eCPromotionListHintBannerView2.setPromotionListController(promotionListControllerLJJIJL);
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344671GjW.class), new LivePromotionListHintBarPresenter$observeData$1(this));
        C2330211G3c.LIZJ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), Reflection.getOrCreateKotlinClass(C2344631GjS.class), new ALambdaS935S0100000_51(this, 74));
        C1358710lLu ecom_live_promotion_list_hint_har_opt_config = ECLiveABUtils.INSTANCE.getECOM_LIVE_PROMOTION_LIST_HINT_HAR_OPT_CONFIG();
        if (!ecom_live_promotion_list_hint_har_opt_config.LIZIZ() && ecom_live_promotion_list_hint_har_opt_config.LIZ() != 1) {
            C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListHintBarPresenter$observeData$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C2345151GkI) obj).LJFF;
                }
            }, new ALambdaS935S0100000_51(this, 75));
        }
        C2308241FGp.LIZ(LLJJL(), ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.promotionlist.presenter.LivePromotionListHintBarPresenter$observeData$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2345151GkI) obj).LJI;
            }
        }, new ALambdaS935S0100000_51(this, 76));
        C2330211G3c.LIZJ(LLJJL(), getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C2344521GjH.class), new ALambdaS523S0200000_51(ecom_live_promotion_list_hint_har_opt_config, this, 6));
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddToShopCartSuccess(AddShopCartSuccessEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LLJJL().withState(new ALambdaS935S0100000_51(this, 77));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromotionListHintBarPresenter(Fragment fragment, String str) {
        super(fragment, str);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 181));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 182));
    }
}
