package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class r extends PagerAdapter {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.H0.size();
    }

    public r(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return this.a.L0.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.a.H0.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        View view2 = view;
        view2.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view2, "com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2$initRevisitView$3.instantiateItem()");
        return view2;
    }
}
