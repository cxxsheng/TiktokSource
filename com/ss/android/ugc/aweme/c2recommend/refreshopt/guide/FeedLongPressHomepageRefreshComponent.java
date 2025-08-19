package com.ss.android.ugc.aweme.c2recommend.refreshopt.guide;

import X.C1757980vjt;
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
public final class FeedLongPressHomepageRefreshComponent extends FeedAbsRefreshGuideComponent {
    public static final C1757980vjt s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f8851t;
    public static final C704302iE<Boolean> u;
    public final C704302iE o;
    public final C704302iE p;
    public final int q;
    public final long r;

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLJI() {
        return "press_button_icon";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLLJ() {
        return "homepage_home";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedLongPressHomepageRefreshComponent";
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public void onShowEvent() {
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final int LJLJJLL() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final long LJLLI() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final String LJLIL() {
        return (String) C2RefreshOptExp.LJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final boolean LJJZ() {
        s.getClass();
        return ((Boolean) u.LIZ(C1757980vjt.LIZ[0])).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final int LJLJL() {
        return ((Number) this.o.LIZ(f8851t[0])).intValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final long LJLL() {
        return ((Number) this.p.LIZ(f8851t[1])).longValue();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public void onClickEvent() {
        super.onClickEvent();
        Task.call(new ACallableS410S0100000_23(this, 11), MobClickHelper.getExecutorService());
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedLongPressHomepageRefreshComponent.class, "refreshGuideCount", "getRefreshGuideCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FeedLongPressHomepageRefreshComponent.class, "refreshGuideLastTime", "getRefreshGuideLastTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        f8851t = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        s = new C1757980vjt();
        u = new C704302iE<>("long_press_homepage_refresh_guide_repo", "use_action", Boolean.TYPE, 0, 24);
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final void LJLLLL(int i) {
        this.o.LIZIZ(this, f8851t[0], Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedAbsRefreshGuideComponent
    public final void LJZ(long j) {
        this.p.LIZIZ(this, f8851t[1], Long.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLongPressHomepageRefreshComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = new C704302iE("long_press_homepage_refresh_guide_repo", "guide_show_count", Integer.TYPE, 0, 24);
        this.p = new C704302iE("long_press_homepage_refresh_guide_repo", "guide_show_last_time", Long.TYPE, 0, 24);
        this.q = 4;
        this.r = 259200000L;
    }
}
