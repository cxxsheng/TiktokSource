package com.ss.android.ugc.aweme.c2recommend.refreshopt.guide;

import X.C1757960vjr;
import X.C704302iE;
import X.InterfaceC1659530tB6;
import Y.ACallableS410S0100000_23;
import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.experiment.C2RefreshOptExp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes36.dex */
public final class FeedDoubleHomepageRefreshGuideComponent extends FeedAbsRefreshGuideComponent {
    public static final C1757960vjr r;
    public static final /* synthetic */ KProperty<Object>[] s;

    /* renamed from: t, reason: collision with root package name */
    public static final C704302iE<Boolean> f8850t;
    public final C704302iE o;
    public final C704302iE p;
    public final int q;

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLJI() {
        return "double_click_icon";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLLJ() {
        return "homepage_home";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedDoubleHomepageRefreshGuideComponent";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public void onShowEvent() {
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final int LJLJJLL() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLIL() {
        return (String) C2RefreshOptExp.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final boolean LJJZ() {
        r.getClass();
        return ((Boolean) f8850t.LIZ(C1757960vjr.LIZ[0])).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final int LJLJL() {
        return ((Number) this.o.LIZ(s[0])).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final long LJLL() {
        return ((Number) this.p.LIZ(s[1])).longValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public void onClickEvent() {
        super.onClickEvent();
        Task.call(new ACallableS410S0100000_23(this, 10), MobClickHelper.getExecutorService());
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedDoubleHomepageRefreshGuideComponent.class, "refreshGuideCount", "getRefreshGuideCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FeedDoubleHomepageRefreshGuideComponent.class, "refreshGuideLastTime", "getRefreshGuideLastTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        s = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        r = new C1757960vjr();
        f8850t = new C704302iE<>("double_homepage_refresh_guide_repo", "use_action", Boolean.TYPE, 0, 24);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final void LJLLLL(int i) {
        this.o.LIZIZ(this, s[0], Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final void LJZ(long j) {
        this.p.LIZIZ(this, s[1], Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDoubleHomepageRefreshGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = new C704302iE("double_homepage_refresh_guide_repo", "guide_show_count", Integer.TYPE, 0, 24);
        this.p = new C704302iE("double_homepage_refresh_guide_repo", "guide_show_last_time", Long.TYPE, 0, 24);
        this.q = 3;
    }
}
