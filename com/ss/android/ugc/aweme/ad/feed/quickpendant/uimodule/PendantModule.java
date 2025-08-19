package com.ss.android.ugc.aweme.ad.feed.quickpendant.uimodule;

import X.C21417318ky;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.PendantBugfixAB;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad.NormalAdShowPresenter;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PendantModule extends BaseUIModule {
    public final List<BasePendantPresenter> b = CollectionsKt__CollectionsKt.listOf((Object[]) new BasePendantPresenter[]{new BasePendantPresenter() { // from class: X.18l1
        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final boolean V(QModel qModel) {
            return C21417818l3.LIZIZ(C21417818l3.LIZ(qModel), ProfileManager.VERSION);
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(Aweme aweme, String str, boolean z) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (z) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    AdComponentMonitorLogService.LJ().LIZLLL(0, awemeRawAdLIZIZ.getCreativeId(), "show_result", awemeRawAdLIZIZ.getLogExtra(), aweme.getAid());
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                C1033110csk c1033110csk = new C1033110csk();
                c1033110csk.LIZ = awemeRawAdLIZIZ2;
                c1033110csk.LIZIZ = "redpacket";
                C12YW.LJFF(awemeRawAdLIZIZ2, "othershow", c1033110csk.LIZ());
            }
        }
    }, new NormalAdShowPresenter()});

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PendantModule";
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule
    public final List<BasePendantPresenter> LJIIZILJ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<BaseUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseUIModule[]{new PendantImageModule(), new PendantLottieModule()});
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C21417318ky c21417318ky;
        if (!PendantBugfixAB.LIZ() || ((qModel instanceof C21417318ky) && (c21417318ky = (C21417318ky) qModel) != null && c21417318ky.a)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        frameLayout.setClipChildren(false);
        return frameLayout;
    }
}
