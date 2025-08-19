package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C14HE;
import X.C14L0;
import X.C21629519e6;
import X.C2248551Css;
import X.C920003bv;
import X.InterfaceC930603dd;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedBottomProgressModule extends QUIModule implements InterfaceC930603dd {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomProgressModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomProgressPresenter();
    }

    public FeedBottomProgressModule() {
        super(-1);
    }

    public FeedBottomProgressModule(int i) {
        super(i);
    }

    public FeedBottomProgressModule(Object obj) {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!(qModel instanceof VideoItemParams)) {
            return 0;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (!Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_mediumvideo")) {
            if (!C2248551Css.LIZIZ.LJIILL()) {
                return 0;
            }
            if (!C21629519e6.LJJJJI(videoItemParams.getAweme()) && !C21629519e6.LJJJLL(videoItemParams.getAweme()) && videoItemParams.getAweme().getAwemeType() != 71 && videoItemParams.getAweme().getAwemeType() != 72 && videoItemParams.getAweme().getAwemeType() != 73 && videoItemParams.getAweme().getAwemeType() != 74) {
                return 0;
            }
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d09e7);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(1.0d));
        layoutParams.gravity = 80;
        int i = C14HE.LJIIL;
        if (C920003bv.LIZ.LJIIJJI) {
            int iDp2px = UnitUtils.dp2px(8.0d);
            layoutParams.leftMargin = iDp2px;
            layoutParams.rightMargin = iDp2px;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        return viewLIZ;
    }
}
