package com.ss.android.ugc.aweme.homepage.ui.interaction;

import X.AbstractC21647719h2;
import X.C0M4G;
import X.C19WV;
import X.C21538219Ar;
import X.C565630M0g;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ScrollFullChecker extends C21538219Ar {
    public final FragmentActivity LIZIZ;
    public final ScrollBasicChecker LIZJ;
    public final Lazy LIZLLL;

    public final boolean LIZLLL() {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivity = this.LIZIZ;
        c565630M0g.getClass();
        if (!C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed")) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home") || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || !iMFPageAbility.Nx0()) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivity = this.LIZIZ;
        c565630M0g.getClass();
        if (C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed") && Intrinsics.areEqual(C565630M0g.LIZ(this.LIZIZ).j, "USER")) {
            return true;
        }
        return false;
    }

    public ScrollFullChecker(FragmentActivity activity, ScrollBasicChecker scrollBasicChecker) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scrollBasicChecker, "scrollBasicChecker");
        this.LIZIZ = activity;
        this.LIZJ = scrollBasicChecker;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(638));
    }

    @Override // X.C21538219Ar, X.InterfaceC21538819Ax
    public final boolean LIZ(int i, boolean z) {
        C19WV c19wv;
        C19WV c19wv2;
        C19WV c19wv3;
        if (!this.LIZJ.LIZ(i, z) && !LJ()) {
            if (z && (c19wv3 = (C19WV) this.LIZLLL.getValue()) != null) {
                c19wv3.Fb0("ScrollFullChecker#canScroll:false, intercept by BasicCheckerNotScroll and notInMyProfileTab");
            }
            return false;
        }
        if (i == -1) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivity = this.LIZIZ;
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
            Aweme aweme = C0M4G.LIZ(this.LIZIZ).i;
            alienCardTemplateManager.getClass();
            boolean zLIZ = AlienCardTemplateManager.LIZ(aweme);
            String currentPagerName = abstractC21647719h2LIZ.getCurrentPagerName();
            if (abstractC21647719h2LIZ.isCurrentPager("page_discover") || abstractC21647719h2LIZ.isCurrentPager(HomeSideBarServiceProxy.INSTANCE.getSideBarPageName()) || LJ() || LIZLLL() || zLIZ || (Intrinsics.areEqual(C565630M0g.LIZ(this.LIZIZ).j, "HUBBLE") && NewHubbleHomePageSearchPlan.LIZ())) {
                return true;
            }
            if (!z || (c19wv2 = (C19WV) this.LIZLLL.getValue()) == null) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScrollFullChecker#canScroll:false, intercept by DIRECT_LEFT, isHomePageMallPageCurrent:");
            sb.append(LIZLLL());
            sb.append("  alienCardCanSlideLeft:");
            sb.append(zLIZ);
            sb.append(" currentPager:");
            sb.append(currentPagerName);
            c19wv2.Fb0(StringBuilderCache.release(sb));
            return false;
        }
        if (i != 1 || !LJ()) {
            return true;
        }
        if (z && (c19wv = (C19WV) this.LIZLLL.getValue()) != null) {
            c19wv.Fb0("ScrollFullChecker#canScroll:false, intercept by DIRECT_RIGHT and inMyProfileTab");
        }
        return false;
    }
}
