package com.ss.android.ugc.aweme.c2recommend.refreshopt.guide;

import X.C1758000vjv;
import X.C1BN0;
import X.C20205113uw;
import X.C704302iE;
import X.C854630XXu;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import Y.ACallableS410S0100000_23;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedRecommendRefreshGuideComponent;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.C2RefreshOptExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class FeedRecommendRefreshGuideComponent extends FeedAbsRefreshGuideComponent {

    /* renamed from: t, reason: collision with root package name */
    public static final C1758000vjv f8852t;
    public static final /* synthetic */ KProperty<Object>[] u;
    public static final C704302iE<Boolean> v;
    public final C704302iE o;
    public final C704302iE p;
    public final int q;
    public final long r;
    public boolean s;

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLJI() {
        return "click_hot_tab";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedRecommendRefreshGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public void onShowEvent() {
        this.s = true;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final int LJLJJLL() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final long LJLLI() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLIL() {
        return (String) C2RefreshOptExp.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final boolean LJJZ() {
        f8852t.getClass();
        if (!((Boolean) v.LIZ(C1758000vjv.LIZ[0])).booleanValue() && !C20205113uw.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final int LJLJL() {
        return ((Number) this.o.LIZ(u[0])).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final long LJLL() {
        return ((Number) this.p.LIZ(u[1])).longValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLLJ() {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZIZ() == 1) {
            return "homepage_hot_container";
        }
        return "homepage_hot";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public void onClickEvent() {
        super.onClickEvent();
        Task.call(new ACallableS410S0100000_23(this, 12), MobClickHelper.getExecutorService());
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedRecommendRefreshGuideComponent.class, "refreshGuideCount", "getRefreshGuideCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FeedRecommendRefreshGuideComponent.class, "refreshGuideLastTime", "getRefreshGuideLastTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        u = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        f8852t = new C1758000vjv();
        v = new C704302iE<>("click_recommend_refresh_guide_repo", "use_action", Boolean.TYPE, 0, 24);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final void LJLLLL(int i) {
        this.o.LIZIZ(this, u[0], Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final void LJZ(long j) {
        this.p.LIZIZ(this, u[1], Long.valueOf(j));
    }

    @Subscribe
    public final void onRefreshStartEvent(C854630XXu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 2) {
            C1758000vjv c1758000vjv = f8852t;
            c1758000vjv.getClass();
            v.LIZIZ(c1758000vjv, C1758000vjv.LIZ[0], Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRecommendRefreshGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = new C704302iE("click_recommend_refresh_guide_repo", "guide_show_count", Integer.TYPE, 0, 24);
        this.p = new C704302iE("click_recommend_refresh_guide_repo", "guide_show_last_time", Long.TYPE, 0, 24);
        this.q = 5;
        this.r = 259200000L;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1BN0 mPFTabChangeAbility;
        super.onViewCreated(view, bundle);
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZ() && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.13uE
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    if (C098S.LIZ(Boolean.valueOf(this.a.s)) && this.a.LJL()) {
                        long jLongValue = ((Number) this.a.l.LIZ(FeedAbsRefreshGuideComponent.n[0])).longValue();
                        FeedRecommendRefreshGuideComponent feedRecommendRefreshGuideComponent = this.a;
                        if ((jLongValue <= 0 || System.currentTimeMillis() - jLongValue >= feedRecommendRefreshGuideComponent.k) && Intrinsics.areEqual(tabId, "homepage_square") && Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_hot")) {
                            this.a.LJZI();
                        }
                    }
                }
            }, "homepage_hot_container");
        }
    }
}
