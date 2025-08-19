package com.ss.android.ugc.aweme.commercialize.feed;

import X.C1328480kZ9;
import X.C1657030t74;
import X.C1684590tpW;
import X.C1684600tpX;
import X.C1684610tpY;
import X.C1684620tpZ;
import X.C21615119bm;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668730tPw;
import X.InterfaceC1669210tQi;
import X.InterfaceC1690480tz1;
import X.InterfaceC19891012lN;
import X.InterfaceC20106713f4;
import X.InterfaceC20107713fE;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommerceAdComponent extends AbsFeedComponent {
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9141m;
    public boolean n;
    public long o;
    public long p;
    public long q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9142t;
    public final Lazy u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CommerceAdComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZ(InterfaceC19891012lN.class);
        }
    }

    public final long LJLIL() {
        long jCurrentTimeMillis;
        long j;
        if (this.p == -1) {
            jCurrentTimeMillis = System.currentTimeMillis();
            j = this.o;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.o;
            j = this.p;
        }
        return jCurrentTimeMillis - j;
    }

    public final void LJJZ() {
        if (this.q != -1) {
            long j = this.p;
            if (j == -1) {
                this.p = System.currentTimeMillis() - this.q;
            } else {
                this.p = j + (System.currentTimeMillis() - this.q);
            }
            this.q = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1657030t74) this.f9142t.getValue());
        }
        this.a.feedPlayerContext().removeObserverForever((C1684590tpW) this.u.getValue());
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            C1328480kZ9.LIZ(fragment2).LIZLLL(InterfaceC1690480tz1.class, (C1684600tpX) this.s.getValue());
        }
    }

    public static C21615119bm LJL(IFeedViewHolder iFeedViewHolder) {
        C21615119bm c21615119bmLIZLLL;
        if (iFeedViewHolder != null) {
            InterfaceC1668730tPw commerceDelegate = iFeedViewHolder.getCommerceDelegate();
            if (commerceDelegate == null || (c21615119bmLIZLLL = commerceDelegate.LIZLLL()) == null) {
                VideoItemParams videoItemParams = iFeedViewHolder.getVideoItemParams();
                if (videoItemParams != null) {
                    return videoItemParams.LJ();
                }
                return null;
            }
            return c21615119bmLIZLLL;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LJ(InterfaceC19891012lN.class, (C1684610tpY) this.r.getValue());
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC20107713fE.class, (C1684620tpZ) this.v.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceAdComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.o = -1L;
        this.p = -1L;
        this.q = -1L;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 184));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 6));
        this.f9142t = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(101));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 5));
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(102));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, (C1657030t74) this.f9142t.getValue());
        }
        this.a.feedPlayerContext().observerForever((C1684590tpW) this.u.getValue());
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            C1328480kZ9.LIZ(fragment2).LIZIZ(InterfaceC1690480tz1.class, (C1684600tpX) this.s.getValue());
        }
    }
}
