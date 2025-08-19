package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.order;

import X.C1027850ckG;
import X.C1027860ckH;
import X.C818370Vwm;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECOrderVideoPurchaseModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECOrderVideoPurchaseModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C818370Vwm();
    }

    public ECOrderVideoPurchaseModule(int i) {
        super(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AnchorInfo anchorInfo;
        Integer type;
        SimplePromotion promotion;
        if (qModel == null || !(qModel instanceof VideoItemParams) || (aweme = (videoItemParams = (VideoItemParams) qModel).getAweme()) == null || (anchorInfo = aweme.getAnchorInfo()) == null || (type = anchorInfo.getType()) == null || type.intValue() != 20002 || Intrinsics.areEqual(aweme.getAuthorUid(), AccountService.LIZLLL().userService().getCurUserId()) || ABManager.getInstance().getIntValue(true, "ec_order_video_show_anchor_style", 31744, 0) != 2 || (promotion = aweme.getPromotion()) == null) {
            return 8;
        }
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = videoItemParams.LJJ().getEventType();
        c1027860ckH.LJI = aweme.getAuthorUid();
        c1027860ckH.LJFF = aweme.getAid();
        c1027860ckH.LJIILLIIL = Integer.valueOf(aweme.getFollowStatus());
        c1027860ckH.LJJII = promotion.getProductId();
        c1027860ckH.LJIIJJI = promotion.getPromotionId();
        c1027860ckH.LJIIL = Long.valueOf(promotion.getPromotionSource());
        c1027860ckH.LJJIIJZLJL = videoItemParams.LJJ().getPreviousPage();
        c1027860ckH.LJJIIJ = "follow_buy_button";
        C1027850ckG.LIZ("product_entrance_show", c1027860ckH);
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d079a, new FrameLayout(context), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
