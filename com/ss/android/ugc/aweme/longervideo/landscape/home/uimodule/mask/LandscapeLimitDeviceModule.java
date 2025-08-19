package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask;

import X.C1692800u2l;
import X.C1695730u7U;
import X.C2305308ts;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeLimitDeviceModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeLimitDeviceModule";
    }

    public LandscapeLimitDeviceModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeFragmentBasePresenter(fragment) { // from class: X.08tr
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(view, "view");
                LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
                if (landscapeFeedItemLLFZ != null) {
                    aweme = landscapeFeedItemLLFZ.getAweme();
                } else {
                    aweme = null;
                }
                if (C1695730u7U.LJJIIZ(aweme) && C2305308ts.LIZ(aweme)) {
                    if (C1692800u2l.LIZJ(aweme)) {
                        getQuery().visible();
                        getQuery().find(R.id.osn).clickListener(new ACListenerS40S0100000_2(this, 3083));
                        C2307808uH.LIZ(getQuery().find(R.id.osn), C2297808sf.LJIIJ);
                        return;
                    }
                    getQuery().gone();
                    return;
                }
                getQuery().gone();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null || !C1695730u7U.LJJIIZ(landscapeFeedItem.getAweme()) || !C2305308ts.LIZ(landscapeFeedItem.getAweme()) || !C1692800u2l.LIZJ(landscapeFeedItem.getAweme())) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2345, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
