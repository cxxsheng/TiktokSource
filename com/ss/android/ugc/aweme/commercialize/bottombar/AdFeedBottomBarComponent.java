package com.ss.android.ugc.aweme.commercialize.bottombar;

import X.C146D;
import X.C501040Je7;
import X.C951690alQ;
import X.C951700alR;
import X.InterfaceC944310aZW;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.mannor_data.model.AdActivityBottomBar;
import com.ss.android.mannor_data.model.AdActivityInfo;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AdFeedBottomBarComponent extends BaseAdFeedComponent {
    public AdActivityInfo A;
    public C951700alR B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.ACTIVITY_BOTTOM_BAR;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C951700alR c951700alR = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c951700alR = (C951700alR) viewModelProviderLIZ.get(C951700alR.class);
            }
            this.B = c951700alR;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        AdActivityInfo adActivityInfo = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            AdActivityInfo adActivityInfo2 = awemeRawAdLIZIZ.adActivityInfo;
            if (adActivityInfo2 == null) {
                AwemeAdData awemeAdData = awemeRawAdLIZIZ.adData;
                if (awemeAdData != null) {
                    adActivityInfo = awemeAdData.getAdActivityInfo();
                }
            } else {
                adActivityInfo = adActivityInfo2;
            }
        }
        this.A = adActivityInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedBottomBarComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        int iIntValue;
        AdActivityBottomBar bottomBar;
        Integer showSecond;
        super.LJJJJI(str);
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null) {
            AdActivityInfo adActivityInfo = this.A;
            if (adActivityInfo != null && (bottomBar = adActivityInfo.getBottomBar()) != null && (showSecond = bottomBar.getShowSecond()) != null) {
                iIntValue = showSecond.intValue();
            } else {
                iIntValue = 10;
            }
            adFeedPlayerVM.Yk1(new C501040Je7(str, 1000 * iIntValue, 0, new ALambdaS959S0100000_22(this, 30), null, 20), true);
        }
    }
}
