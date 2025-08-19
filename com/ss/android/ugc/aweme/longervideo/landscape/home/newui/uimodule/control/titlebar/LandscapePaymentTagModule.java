package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C1692750u2g;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapePaymentTagModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapePaymentTagModule";
    }

    public LandscapePaymentTagModule() {
        super(R.id.p7j, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C1692750u2g(fragment);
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
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem
            r3 = 0
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r7 = (com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem) r7
            if (r7 == 0) goto L17
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r7.getAweme()
        Ld:
            boolean r0 = X.C2305308ts.LIZ(r4)
            r5 = 8
            if (r0 == 0) goto L19
            return r5
        L16:
            r7 = r3
        L17:
            r4 = r3
            goto Ld
        L19:
            X.0uAl r1 = X.C1697760uAl.LIZIZ
            if (r7 == 0) goto L29
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
        L21:
            boolean r0 = r1.LJIIL(r0)
            r2 = 0
            if (r0 == 0) goto L2b
            return r2
        L29:
            r0 = r3
            goto L21
        L2b:
            X.0u0f r1 = X.C1691500u0f.LIZIZ
            if (r7 == 0) goto L3a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
        L33:
            boolean r0 = r1.LJIILIIL(r0)
            if (r0 == 0) goto L3c
            return r2
        L3a:
            r0 = r3
            goto L33
        L3c:
            X.0u5X r1 = X.C1694520u5X.LIZIZ
            if (r7 == 0) goto L4b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
        L44:
            boolean r0 = r1.LJIIJJI(r0)
            if (r0 == 0) goto L4d
            return r2
        L4b:
            r0 = r3
            goto L44
        L4d:
            if (r7 == 0) goto L5a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
        L53:
            boolean r0 = r1.LJIIL(r0)
            if (r0 == 0) goto L5c
            return r2
        L5a:
            r0 = r3
            goto L53
        L5c:
            boolean r0 = X.C1695730u7U.LJJIIZ(r4)
            if (r0 == 0) goto L71
            if (r4 == 0) goto L71
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r4.lvideoBrief
            if (r0 == 0) goto L71
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r0.episodeInfo
            if (r0 == 0) goto L71
            int r0 = r0.cornerMarkV2
            if (r0 <= 0) goto L71
            return r2
        L71:
            X.0u2G r0 = X.C1692490u2G.LIZIZ
            if (r7 == 0) goto L79
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r7.getAweme()
        L79:
            boolean r0 = r0.LJIIIZ(r3)
            if (r0 == 0) goto L80
            return r2
        L80:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar.LandscapePaymentTagModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2322, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
