package com.ss.android.ugc.aweme.payment.qmodule.lVideoAds;

import X.C1693090u3E;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsBlurCoverPresenter;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedLVideoBlurCoverModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLVideoBlurCoverModule";
    }

    public FeedLVideoBlurCoverModule() {
        super(R.id.ih6);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedLVideoAdsBlurCoverPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null && !PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme()) && C1693090u3E.LJIILL(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -1, 17));
        return smartImageView;
    }
}
