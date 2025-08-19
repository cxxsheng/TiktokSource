package com.ss.android.ugc.aweme.following.unread;

import X.C0M0K;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FollowingListUnreadIndicatorModule extends DetailFeedQUIModule<FeedParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FollowingListUnreadIndicatorModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0M0K(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowingListUnreadIndicatorModule(int i, IDetailFeedContext<FeedParam> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = new DetailFeedUnReadVideoNumIndicatorView(context, null, 0);
        if (viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388627;
            layoutParams.setMarginStart(DimensUtilKt.getDp(12));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(detailFeedUnReadVideoNumIndicatorView, layoutParams);
        }
        return detailFeedUnReadVideoNumIndicatorView;
    }
}
