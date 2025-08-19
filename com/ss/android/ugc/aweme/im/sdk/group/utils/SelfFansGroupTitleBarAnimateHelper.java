package com.ss.android.ugc.aweme.im.sdk.group.utils;

import X.C872903Mm;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS83S0400000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class SelfFansGroupTitleBarAnimateHelper extends RecyclerView.OnScrollListener {
    public ImTextTitleBar a;
    public View b;
    public RecyclerView c;
    public View d;
    public View e;
    public final float f = DuxUnitExtensionKt.LJFF(40);

    public final void LLJJIJIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) ViewModelProviders.of(fragmentActivityRequireActivity).get(SelfFansGroupViewModel.class);
        this.c = (RecyclerView) fragmentActivityRequireActivity.findViewById(R.id.q_1);
        this.a = (ImTextTitleBar) fragmentActivityRequireActivity.findViewById(R.id.xqr);
        this.b = fragmentActivityRequireActivity.findViewById(R.id.j9n);
        this.d = fragmentActivityRequireActivity.findViewById(R.id._0m5_res_0x7f0aad75);
        this.e = fragmentActivityRequireActivity.findViewById(R.id.fd2);
        ImTextTitleBar imTextTitleBar = this.a;
        if (imTextTitleBar != null) {
            imTextTitleBar.setVisibility(0);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = StatusBarUtil.getStatusBarHeight() + ((int) fragmentActivityRequireActivity.getResources().getDimension(R.dimen.__res_0x7f0706e8));
        if (selfFansGroupViewModel.L) {
            intRef.element = (int) fragmentActivityRequireActivity.getResources().getDimension(R.dimen.__res_0x7f0706e8);
            View view = this.d;
            if (view != null) {
                view.setBackground(ContextCompat.getDrawable(fragmentActivityRequireActivity, R.drawable.im_activity_self_fans_group_half_panel_bg));
            }
        }
        IMViewExtKt.LIZIZ(this.d, intRef.element);
        LLJJJIL(intRef.element, fragment);
        selfFansGroupViewModel.r.observe(fragment, new C872903Mm(new ALambdaS225S0300000_2(this, fragment, intRef, 9)));
        selfFansGroupViewModel.s.observe(fragment, new C872903Mm(new ALambdaS83S0400000_2(this, fragment, intRef, selfFansGroupViewModel, 3)));
    }

    public final void LLJJJIL(int i, Fragment fragment) {
        DmtTextView titleTextView;
        Drawable background;
        SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) ViewModelProviders.of(fragment.requireActivity()).get(SelfFansGroupViewModel.class);
        View view = this.b;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        ImTextTitleBar imTextTitleBar = this.a;
        if (imTextTitleBar != null && (background = imTextTitleBar.getBackground()) != null) {
            background.setAlpha((int) 255.0f);
        }
        ImTextTitleBar imTextTitleBar2 = this.a;
        if (imTextTitleBar2 != null && (titleTextView = imTextTitleBar2.getTitleTextView()) != null) {
            titleTextView.setAlpha(1.0f);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        if (Intrinsics.areEqual(selfFansGroupViewModel.s.getValue(), Boolean.TRUE)) {
            View view3 = this.b;
            if (view3 != null) {
                ViewExtensionsKt.LJIIIIZZ(view3);
            }
            View view4 = this.b;
            if (view4 != null) {
                IMViewExtKt.setTopMargin(view4, i);
            }
        } else {
            RecyclerView recyclerView = this.c;
            if (recyclerView != null) {
                IMViewExtKt.setTopMargin(recyclerView, i);
            }
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        DmtTextView titleTextView;
        Drawable background;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        float f = 0.0f;
        if (linearLayoutManager != null) {
            if (linearLayoutManager.findFirstVisibleItemPosition() == 0) {
                int top = 0;
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
                if (viewFindViewByPosition != null) {
                    top = viewFindViewByPosition.getTop();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("operation view top is ");
                sb.append(top);
                IMLog.LIZ(StringBuilderCache.release(sb));
                f = 0.0f - top;
            } else {
                f = this.f;
            }
        }
        float fAbs = Math.abs(f / this.f);
        if (fAbs > 1.0f) {
            fAbs = 1.0f;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("title bar alpha is ");
        sb2.append(fAbs);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        ImTextTitleBar imTextTitleBar = this.a;
        if (imTextTitleBar != null && (background = imTextTitleBar.getBackground()) != null) {
            background.setAlpha((int) (255.0f * fAbs));
        }
        ImTextTitleBar imTextTitleBar2 = this.a;
        if (imTextTitleBar2 != null && (titleTextView = imTextTitleBar2.getTitleTextView()) != null) {
            titleTextView.setAlpha(fAbs);
        }
        View view = this.d;
        if (view != null) {
            view.setAlpha(fAbs);
        }
    }
}
