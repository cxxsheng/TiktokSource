package com.bytedance.ies.ugc.aweme.hangout.feed.c2.component;

import X.C1B8J;
import X.C20293114Lu;
import X.C506460Jmr;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM;
import com.bytedance.ies.ugc.aweme.hangout.feed.widget.CustomSwipeRefreshLayout;
import com.bytedance.ies.ugc.aweme.hangout.feed.widget.HangoutTopSearchBar;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class TopSearchBarComponent extends C1B8J {
    public static final int h = DuxUnitExtensionKt.dp2px(46);
    public final Lazy b = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 18));
    public final Lazy c = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 17));
    public final Lazy d = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 19));
    public AppBarLayout e;
    public HangoutTopSearchBar f;
    public boolean g;

    public final PageHeaderVM LJJIIJZLJL() {
        return (PageHeaderVM) this.c.getValue();
    }

    public final HangoutPageBridge LJJIIZI() {
        return (HangoutPageBridge) this.b.getValue();
    }

    public final void LJJIJ(boolean z) {
        if (!this.g) {
            this.g = true;
            HangoutTopSearchBar hangoutTopSearchBar = this.f;
            if (hangoutTopSearchBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                hangoutTopSearchBar = null;
            }
            ViewExtensionsKt.LJIIIIZZ(hangoutTopSearchBar);
            PageHeaderVM pageHeaderVMLJJIIJZLJL = LJJIIJZLJL();
            pageHeaderVMLJJIIJZLJL.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis - pageHeaderVMLJJIIJZLJL.f);
            eventMapBuilderNewBuilder.appendParam("is_occupied", z ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_search_bar_first_frame", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM", "com.bytedance.ies.ugc.aweme.hangout.feed.vm.PageHeaderVM", "onSearchBarReady", "(Z)V", "0");
            CommonUtilsKt.LJJI(LJJIIJZLJL().b, Boolean.TRUE);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a0y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (AppBarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final CustomSwipeRefreshLayout customSwipeRefreshLayout = (CustomSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czu);
        customSwipeRefreshLayout.h = true;
        ((AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a0y)).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1BGr
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                boolean z;
                CustomSwipeRefreshLayout customSwipeRefreshLayout2 = customSwipeRefreshLayout;
                if (i >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                customSwipeRefreshLayout2.g = z;
                CommonUtilsKt.LJJI(this.LJJIIJZLJL().a, Integer.valueOf(Math.abs(i)));
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w0i);
        HangoutTopSearchBar hangoutTopSearchBar = (HangoutTopSearchBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(hangoutTopSearchBar);
        ViewGroup.LayoutParams layoutParams = hangoutTopSearchBar.getLayoutParams();
        if (layoutParams != null) {
            AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
            layoutParams2.setScrollFlags(21);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hangoutTopSearchBar, layoutParams2);
            hangoutTopSearchBar.I1(TiktokSkinHelper.isNightMode());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
            this.f = hangoutTopSearchBar;
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz), "findViewById(...)");
            LJJIIJZLJL().Yk1(LJIILIIL().getFragment(), new AObjectS182S0100000_46(this, 1));
            LJJIIJZLJL().c.observe(LJIILIIL().getFragment(), new C506460Jmr(new ALambdaS930S0100000_46(this, 15)));
            LJJIIJZLJL().b.observe(LJIILIIL().getFragment(), new C506460Jmr(new ALambdaS930S0100000_46(this, 16)));
            C20293114Lu c20293114Lu = (C20293114Lu) this.d.getValue();
            Fragment owner = LJIILIIL().getFragment();
            AObjectS182S0100000_46 aObjectS182S0100000_46 = new AObjectS182S0100000_46(this, 2);
            c20293114Lu.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            c20293114Lu.d.observe(owner, aObjectS182S0100000_46, false);
            C20293114Lu c20293114Lu2 = (C20293114Lu) this.d.getValue();
            Fragment owner2 = LJIILIIL().getFragment();
            AObjectS182S0100000_46 aObjectS182S0100000_462 = new AObjectS182S0100000_46(this, 3);
            c20293114Lu2.getClass();
            Intrinsics.checkNotNullParameter(owner2, "owner");
            c20293114Lu2.g.observe(owner2, aObjectS182S0100000_462);
            LJIILIIL().y31().LJI(new ALambdaS877S0100000_46(this, 38));
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            LJIILIIL().y31().LJIIIZ(new ALambdaS518S0200000_46(this, booleanRef, 2));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
    }
}
