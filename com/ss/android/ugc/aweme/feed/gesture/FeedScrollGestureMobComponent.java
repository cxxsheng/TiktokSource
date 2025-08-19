package com.ss.android.ugc.aweme.feed.gesture;

import X.C1681420tkP;
import X.C1681690tkq;
import X.C2046707tG;
import X.InterfaceC1659530tB6;
import X.InterfaceC21624819dL;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedScrollGestureMobComponent extends AbsFeedComponent {
    public boolean j;
    public boolean k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public final ScrollDetector f9881m;
    public final C1681690tkq n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedScrollGestureMobComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJJIJIIJIL(this.n);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tkq] */
    public FeedScrollGestureMobComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = true;
        this.f9881m = new ScrollDetector("FeedScrollGestureMobComponent", null, false, 30);
        this.n = new InterfaceC21624819dL() { // from class: X.0tkq
            @Override // X.InterfaceC21624819dL
            public final void LIZ(Float f, Float f2, Integer num) {
                ScrollDetector scrollDetector = this.LIZ.f9881m;
                Intrinsics.checkNotNull(f);
                float fFloatValue = f.floatValue();
                Intrinsics.checkNotNull(f2);
                scrollDetector.onTouchEvent(num, fFloatValue, f2.floatValue());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        String str;
        Pair pair;
        if (i != 1) {
            if (i == 2) {
                Aweme aweme = this.l;
                boolean z = this.k;
                if (this.j) {
                    this.j = false;
                    if (z) {
                        str = "slide_up";
                    } else {
                        str = "slide_down";
                    }
                    if (C1681420tkP.LJIIJ) {
                        if (C1681420tkP.LJIIIIZZ >= 0.0f && C1681420tkP.LJIIIZ >= 0.0f) {
                            pair = TuplesKt.to(Float.valueOf(C1681420tkP.LJIIIIZZ), Float.valueOf(C1681420tkP.LJIIIZ));
                        } else {
                            pair = null;
                        }
                        C2046707tG.LIZIZ(getEventType(), aweme, str, this.f9881m.LJIIIIZZ, "bottom_tab", pair);
                        return;
                    }
                    C2046707tG.LIZIZ(getEventType(), aweme, str, this.f9881m.LJIIIIZZ, UGCMonitor.TYPE_VIDEO, null);
                    return;
                }
                return;
            }
            return;
        }
        this.j = true;
        this.l = getCurrentAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIIZZ(this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        boolean z;
        if (this.j) {
            if (i >= LJJLIL()) {
                z = true;
            } else {
                z = false;
            }
            this.k = z;
        }
    }
}
