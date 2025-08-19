package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import android.view.View;
import com.GlobalProxyLancet;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public /* synthetic */ class TopOneBarPresenter$onOffsetChangedListener$1 extends FunctionReferenceImpl implements Function2<AppBarLayout, Integer, Unit> {
    public TopOneBarPresenter$onOffsetChangedListener$1(Object obj) {
        super(2, obj, TopOneBarPresenter.class, "onScroll", "onScroll(Lcom/google/android/material/appbar/AppBarLayout;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(AppBarLayout appBarLayout, Integer num) {
        invoke(appBarLayout, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AppBarLayout p0, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        TopOneBarPresenter topOneBarPresenter = (TopOneBarPresenter) this.receiver;
        View view = topOneBarPresenter.f7766m;
        if (view != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int height = iArr[1] + view.getHeight();
            int[] iArr2 = new int[2];
            TabLayout tabLayout = topOneBarPresenter.v;
            View view2 = null;
            if (tabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerTabLayout");
                tabLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabLayout, iArr2);
            int i2 = iArr2[1];
            TabLayout tabLayout2 = topOneBarPresenter.v;
            if (tabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPagerTabLayout");
                tabLayout2 = null;
            }
            int height2 = tabLayout2.getHeight() + i2;
            if (height > 0) {
                if (i2 <= height && height <= height2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    float f = height - i2;
                    TabLayout tabLayout3 = topOneBarPresenter.v;
                    if (tabLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewPagerTabLayout");
                        tabLayout3 = null;
                    }
                    float height3 = f / tabLayout3.getHeight();
                    View view3 = topOneBarPresenter.w;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topTabLayout");
                    } else {
                        view2 = view3;
                    }
                    view2.setAlpha(height3);
                    View view4 = topOneBarPresenter.n;
                    if (view4 != null) {
                        view4.setAlpha(1 - height3);
                    }
                    if (height3 > 0.9f) {
                        topOneBarPresenter.LJJIZ(true, false);
                        return;
                    } else {
                        topOneBarPresenter.LJJIZ(false, true);
                        return;
                    }
                }
                View view5 = topOneBarPresenter.w;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topTabLayout");
                } else {
                    view2 = view5;
                }
                view2.setAlpha(0.0f);
                View view6 = topOneBarPresenter.n;
                if (view6 != null) {
                    view6.setAlpha(1.0f);
                }
                topOneBarPresenter.LJJIZ(false, true);
            }
        }
    }
}
