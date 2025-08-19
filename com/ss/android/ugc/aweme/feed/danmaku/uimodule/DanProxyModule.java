package com.ss.android.ugc.aweme.feed.danmaku.uimodule;

import X.C0YX2;
import X.C1692850u2q;
import X.C1693080u3D;
import X.C1693090u3E;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimizeII;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanProxyPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.IDanDataProvider;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class DanProxyModule extends QUIModule {
    public final int a;
    public final DanProxyPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public int visibility(QModel qModel) {
        if (qModel instanceof IDanDataProvider) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            IDanDataProvider iDanDataProvider = (IDanDataProvider) qModel;
            iDanDataProvider.LIZIZ();
            if (!iDanmakuServiceLIZ.v0(iDanDataProvider.LJII())) {
                Aweme awemeLJII = iDanDataProvider.LJII();
                C1692850u2q c1692850u2qLIZ = PaymentVideoRefreshOptimizeII.LIZ();
                if (c1692850u2qLIZ == null || !c1692850u2qLIZ.LIZJ() || awemeLJII == null || !awemeLJII.isSeriesAweme() || !C1693090u3E.LJII(awemeLJII) || C1693080u3D.LJIIIZ(awemeLJII)) {
                    return 8;
                }
            }
            return 0;
        }
        if (!(qModel instanceof C0YX2)) {
            return 8;
        }
        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
        C0YX2 c0yx2 = (C0YX2) qModel;
        c0yx2.getEventType();
        if (!iDanmakuServiceLIZ2.v0(c0yx2.getLandscapeAweme())) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanProxyModule(int i, DanProxyPresenter proxyPresenter) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(proxyPresenter, "proxyPresenter");
        this.a = i;
        this.b = proxyPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = Integer.valueOf(this.a);
        if (numValueOf.intValue() > 0 && 1 != 0) {
            numValueOf.intValue();
            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a)) != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        }
        return new FrameLayout(context);
    }
}
