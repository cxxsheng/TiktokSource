package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.indicator;

import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes31.dex */
public class FullPageMultiIndicatorUI extends MultiTabIndicatorUI {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1c02;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI
    public void initAlignIndicator() {
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(1, getViewTabPagerApi().getPageList().size() - 1);
        IMTopViewIndicator2 mPagerIndicator = getMPagerIndicator();
        if (mPagerIndicator != null) {
            mPagerIndicator.LIZ(0.0f, 0, iCoerceAtMost);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullPageMultiIndicatorUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
        Context context = myView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = ZoomUtils.LJI(context, 50);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, layoutParams);
    }
}
