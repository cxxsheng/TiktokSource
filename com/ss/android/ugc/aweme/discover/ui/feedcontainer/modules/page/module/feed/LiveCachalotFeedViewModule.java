package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import X.C0Z65;
import X.C0Z6I;
import X.C0ZHL;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC862090Xl6;
import X.InterfaceC887430Yks;
import X.InterfaceC890040Yp5;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLiveLynxAsyncRender;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalUIOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LiveCachalotFeedViewModule extends C0Z6I {
    public InterfaceC862090Xl6 v;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final int vL() {
        return SearchLoadMoreRemainsAB.LIZ("live");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        String str;
        PageConfig pageConfig;
        if (SearchLiveLynxAsyncRender.LIZ()) {
            AFLambdaS482S0000000_21 aFLambdaS482S0000000_21 = AFLambdaS482S0000000_21.get$arr$(6);
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
                str = "live";
            }
            return new CachalotAsyncConfig<>(new C2295561EmV(aFLambdaS482S0000000_21, null, new C2295541EmT(str), false, false, 54), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final void WG(DmtStatusView dmtStatusView) {
        dmtStatusView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(dmtStatusView.getContext(), 40.5f));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final int eu(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return (int) UIUtils.dip2Px(view.getContext(), 120.0f);
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final Integer o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06013d));
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC862090Xl6)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC862090Xl6) {
            obj = next;
        }
        this.v = (InterfaceC862090Xl6) obj;
        f(InterfaceC890040Yp5.class, new ALambdaS852S0100000_21(this, 665));
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void R0(C898510Z6o c898510Z6o) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        super.R0(c898510Z6o);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887430Yks) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC887430Yks) {
                obj = next;
            }
            InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) obj;
            if (interfaceC887430Yks != null) {
                interfaceC887430Yks.refresh();
            }
        }
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        C0Z65 c0z65;
        AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        if (SearchLiveLynxAsyncRender.LIZ() && (c0z65 = this.f) != null && (asyncVhManagerLLZZZIL = c0z65.LLZZZIL()) != null) {
            asyncVhManagerLLZZZIL.LJFF();
        }
        if (SearchLiveVerticalUIOpt.LIZ()) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Y0(context, view);
        }
    }
}
