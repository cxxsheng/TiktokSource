package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapePaymentBlockPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePaymentBlockModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapePaymentBlockModule";
    }

    public LandscapePaymentBlockModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new LandscapePaymentBlockPresenter(fragment);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem
            r3 = 0
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r5 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r5
            if (r5 == 0) goto L17
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        Ld:
            boolean r0 = X.C2305308ts.LIZ(r0)
            r2 = 8
            if (r0 == 0) goto L19
            return r2
        L16:
            r5 = r3
        L17:
            r0 = r3
            goto Ld
        L19:
            X.0uAl r1 = X.C1697760uAl.LIZIZ
            if (r5 == 0) goto L43
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        L21:
            boolean r0 = r1.LJIIL(r0)
            if (r0 == 0) goto L45
            if (r5 == 0) goto L41
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        L2d:
            boolean r0 = r1.LJIILLIIL(r0)
            if (r0 != 0) goto L45
            if (r5 == 0) goto L39
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r5.getAweme()
        L39:
            boolean r0 = r1.LJIIIZ(r3)
            if (r0 != 0) goto L45
            r0 = 0
            return r0
        L41:
            r0 = r3
            goto L2d
        L43:
            r0 = r3
            goto L21
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapePaymentBlockModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2320, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
