package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C972830bJW;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.ui.view.OnMainTabStripScrollListener;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class HalfNotifyScrollManager {
    public static final C972830bJW<HalfNotifyScrollManager> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(55));
    public boolean LIZ;

    public HalfNotifyScrollManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onTopTabScroll(OnMainTabStripScrollListener.TouchScrollState scrollState) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        if (scrollState == OnMainTabStripScrollListener.TouchScrollState.TOUCH_SCROLL && !this.LIZ) {
            this.LIZ = true;
        }
    }
}
