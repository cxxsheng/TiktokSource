package com.ss.android.ugc.aweme.detail.c2recommend.guide;

import X.C21623519d8;
import X.C21623919dC;
import X.C2353341GxV;
import X.C554920Lip;
import X.InterfaceC1659530tB6;
import X.InterfaceC21624819dL;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.widget.DetailScrollableViewPager;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedC2InternalGuideModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class C2DetailGuideComponent extends AbsFeedComponent {
    public C21623919dC j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C554920Lip f9308m;
    public final Lazy n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2DetailGuideComponent";
    }

    public final VerticalViewPager LJJZ() {
        return (VerticalViewPager) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        AnimatorSet animatorSet;
        VerticalViewPager verticalViewPagerLJJZ = LJJZ();
        if (verticalViewPagerLJJZ != null) {
            verticalViewPagerLJJZ.LJJIJIIJIL(this.f9308m);
        }
        C21623919dC c21623919dC = this.j;
        if (c21623919dC != null) {
            VerticalViewPager verticalViewPager = c21623919dC.LIZIZ;
            if (verticalViewPager != null) {
                TimonTransmit.android_view_View_removeCallbacks(verticalViewPager, c21623919dC.LJIIJJI);
            }
            DetailScrollableViewPager detailScrollableViewPager = c21623919dC.LJI;
            if (detailScrollableViewPager != null) {
                detailScrollableViewPager.y4.remove(c21623919dC.LJIIIZ);
            }
            VerticalViewPager verticalViewPager2 = c21623919dC.LIZIZ;
            if (verticalViewPager2 != null) {
                verticalViewPager2.setOnHierarchyChangeListener(null);
            }
            C2353341GxV c2353341GxV = c21623919dC.LJII;
            if (c2353341GxV != null && (animatorSet = c2353341GxV.LJIIIZ) != null) {
                animatorSet.cancel();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Lip] */
    public C2DetailGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 150));
        this.f9308m = new InterfaceC21624819dL() { // from class: X.0Lip
            @Override // X.InterfaceC21624819dL
            public final void LIZ(Float f, Float f2, Integer num) {
                VerticalViewPager verticalViewPagerLJJZ;
                if (this.LIZ.LJJLIL() == 0 && num != null) {
                    if (num.intValue() == 0) {
                        this.LIZ.k = true;
                    } else {
                        if ((num.intValue() != 1 && num.intValue() != 2) || (verticalViewPagerLJJZ = this.LIZ.LJJZ()) == null) {
                            return;
                        }
                        verticalViewPagerLJJZ.LJJIJIIJIL(this);
                    }
                }
            }
        };
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 158));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 157));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        DetailScrollableViewPager detailScrollableViewPager;
        C21623919dC c21623919dC = new C21623919dC(LJJLIIJ(), LJJZ(), new C2DetailGuideComponent$setUpDetailGuide$1(this), new C2DetailGuideComponent$setUpDetailGuide$2(this), new C2DetailGuideComponent$setUpDetailGuide$3(this));
        FeedC2InternalGuideModule.a.getClass();
        if (!C21623519d8.LIZ()) {
            FragmentActivity fragmentActivity = c21623919dC.LIZ;
            if (fragmentActivity != null && (detailScrollableViewPager = (DetailScrollableViewPager) fragmentActivity.findViewById(R.id.viewpager)) != null) {
                detailScrollableViewPager.y4.add(c21623919dC.LJIIIZ);
            } else {
                detailScrollableViewPager = null;
            }
            c21623919dC.LJI = detailScrollableViewPager;
            VerticalViewPager verticalViewPager = c21623919dC.LIZIZ;
            if (verticalViewPager != null) {
                verticalViewPager.LJIIIZ(c21623919dC.LJIIIIZZ);
            }
            VerticalViewPager verticalViewPager2 = c21623919dC.LIZIZ;
            if (verticalViewPager2 != null) {
                verticalViewPager2.setOnHierarchyChangeListener(c21623919dC.LJIIJ);
            }
        }
        this.j = c21623919dC;
        VerticalViewPager verticalViewPagerLJJZ = LJJZ();
        if (verticalViewPagerLJJZ != null) {
            verticalViewPagerLJJZ.LJIIIIZZ(this.f9308m);
        }
    }
}
