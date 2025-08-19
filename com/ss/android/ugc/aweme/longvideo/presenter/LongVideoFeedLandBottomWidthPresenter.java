package com.ss.android.ugc.aweme.longvideo.presenter;

import X.C2297908sg;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoFeedLandBottomWidthPresenter extends AbsLVFeedPresenter {
    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        View view = getQuery().find(R.id.p_m).view();
        if (videoItemParams.isFeedLongVideoCardInLandscape) {
            C2297908sg.LIZLLL(view, new ALambdaS888S0100000_4(this, 534));
            if (IPadCommonServiceDelegate.INSTANCE.isInPadLandscapeMode()) {
                View view2 = getQuery().find(R.id.p_k).view();
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(QPresenterKt.getContext(this), 12.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                return;
            }
            return;
        }
        C2297908sg.LIZLLL(view, AFLambdaS356S0000000_4.get$arr$(425));
    }
}
