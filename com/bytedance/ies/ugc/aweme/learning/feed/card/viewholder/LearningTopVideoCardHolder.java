package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder;

import X.C1AIX;
import X.C2181021AHh;
import X.C2181031AHi;
import X.C414000G5b;
import X.InterfaceC882380Ycj;
import Y.AObjectS182S0100000_46;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningTopVideoCardHolder extends LearningBaseCardHolder {
    public final Lazy n;
    public final DuxCarouselIndicator o;
    public final FrameLayout p;
    public final C2181031AHi q;
    public final C2181021AHh r;
    public final AObjectS182S0100000_46 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS182S0100000_46 f7728t;

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean l2() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean m2() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final boolean o2() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder
    public final void onCellShow() {
    }

    public final ViewPager2 q2() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void onUnbind() {
        super.onUnbind();
        j2().c.removeObserver(this.f7728t);
        j2().f.removeObserver(this.s);
        q2().unregisterOnPageChangeCallback(this.r);
    }

    public final void p2() {
        int iDp2px;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.omn);
        this.o.setViewPager2(q2(), ((ArrayList) j2().d).size());
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (((ArrayList) j2().d).size() == 1) {
            iDp2px = DuxUnitExtensionKt.dp2px(305);
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(329);
        }
        layoutParams.height = iDp2px;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseCardHolder, X.AbstractC2180911AGw
    public final void h2() {
        super.h2();
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = DuxUnitExtensionKt.dp2px(-8) - 1;
        marginLayoutParams.rightMargin = DuxUnitExtensionKt.dp2px(-8) - 1;
        marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(-4) - 1;
        C2181031AHi c2181031AHi = this.q;
        List<C414000G5b> awemes = j2().d;
        c2181031AHi.getClass();
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        c2181031AHi.d = awemes;
        q2().unregisterOnPageChangeCallback(this.r);
        q2().registerOnPageChangeCallback(this.r);
        q2().setAdapter(this.q);
        p2();
        C2181031AHi c2181031AHi2 = this.q;
        ((ArrayList) c2181031AHi2.c).clear();
        c2181031AHi2.notifyDataSetChanged();
        j2().f.observe(this.h.getFragment().getViewLifecycleOwner(), this.s);
        j2().c.observe(this.h.getFragment().getViewLifecycleOwner(), this.f7728t);
        if (j2().k) {
            q2().setCurrentItem(0);
        } else {
            q2().setCurrentItem(j2().i);
        }
        j2().k = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.1AHh] */
    public LearningTopVideoCardHolder(View view, C1AIX vhContext, InterfaceC882380Ycj scrollPlayPage) {
        super(view, vhContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(scrollPlayPage, "scrollPlayPage");
        view.setTag("LearningTopVideoCardHolder");
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS875S0100000_44(view, 36));
        DuxCarouselIndicator duxCarouselIndicator = new DuxCarouselIndicator(this.b, null, 14);
        duxCarouselIndicator.setDotsColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator.getContext(), R.color.__res_0x7f060097));
        duxCarouselIndicator.setSelectedDotColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator.getContext(), R.color.__res_0x7f060096));
        DuxCarouselIndicator duxCarouselIndicator2 = new DuxCarouselIndicator(this.b, null, 14);
        duxCarouselIndicator2.setDotsColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator2.getContext(), R.color.__res_0x7f060167));
        duxCarouselIndicator2.setSelectedDotColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator2.getContext(), R.color.__res_0x7f06016b));
        duxCarouselIndicator2.setDotsStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxCarouselIndicator2.getContext(), R.color.LineReverse2));
        this.o = duxCarouselIndicator2;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.olb);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxCarouselIndicator, new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(duxCarouselIndicator2);
        Intrinsics.checkNotNull(frameLayout);
        ViewExtensionsKt.LJIIIIZZ(frameLayout);
        this.p = frameLayout;
        FragmentManager childFragmentManager = vhContext.getFragment().getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = vhContext.getFragment().getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.q = new C2181031AHi(childFragmentManager, lifecycle, scrollPlayPage, vhContext);
        this.r = new ViewPager2.OnPageChangeCallback() { // from class: X.1AHh
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                String aid;
                super.onPageSelected(i);
                if (i != this.a.j2().i) {
                    C1AHQ c1ahqJ2 = this.a.j2();
                    c1ahqJ2.getClass();
                    c1ahqJ2.l = "horizontal_slide";
                }
                this.a.j2().i = i;
                Aweme awemeLIZIZ = ((C414000G5b) ((ArrayList) this.a.j2().d).get(i)).LIZIZ();
                String authorUid = null;
                if (awemeLIZIZ != null) {
                    aid = awemeLIZIZ.getAid();
                    authorUid = awemeLIZIZ.getAuthorUid();
                } else {
                    aid = null;
                }
                LearningMob.LJIIIZ(i, aid, authorUid, this.a.j2().l);
            }
        };
        this.s = new AObjectS182S0100000_46(this, 12);
        this.f7728t = new AObjectS182S0100000_46(this, 11);
    }
}
