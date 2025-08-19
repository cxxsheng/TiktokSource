package com.ss.android.ugc.aweme.search.swipeback;

import X.C1170950gT4;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class SearchSwipeBaseFragment extends AmeBaseFragment {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 954));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/swipeback/SearchSwipeBaseFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchSwipeBaseFragment";
    }

    public final C1170950gT4 uV() {
        return (C1170950gT4) this.c.getValue();
    }

    public final SwipeBackLayout vV() {
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null) {
            return c1170950gT4UV.LIZJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        SwipeBackLayout swipeBackLayout;
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null && (swipeBackLayout = c1170950gT4UV.LIZJ) != null) {
            swipeBackLayout.q = true;
        }
        super.onDestroyView();
    }

    public final View attachToSwipeBack(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null) {
            SwipeBackLayout swipeBackLayout = c1170950gT4UV.LIZJ;
            if (swipeBackLayout != null) {
                Fragment fragment = c1170950gT4UV.LIZIZ;
                swipeBackLayout.addView(view);
                swipeBackLayout.h = fragment;
                swipeBackLayout.g = view;
            }
            SwipeBackLayout swipeBackLayout2 = c1170950gT4UV.LIZJ;
            if (swipeBackLayout2 != null) {
                return swipeBackLayout2;
            }
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Fragment fragment;
        View view;
        super.onActivityCreated(bundle);
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null && (fragment = c1170950gT4UV.LIZIZ) != null && (view = fragment.getView()) != null) {
            view.setClickable(true);
            c1170950gT4UV.LIZ(view);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null) {
            if (activity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activity;
            } else {
                fragmentActivity = null;
            }
            c1170950gT4UV.LIZ = fragmentActivity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        SwipeBackLayout swipeBackLayout;
        Fragment fragment;
        View view;
        super.onHiddenChanged(z);
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null && z && (swipeBackLayout = c1170950gT4UV.LIZJ) != null && (fragment = swipeBackLayout.i) != null && (view = fragment.getView()) != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Fragment fragment;
        Context context;
        super.onCreate(bundle);
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null && (fragment = c1170950gT4UV.LIZIZ) != null && (context = fragment.getContext()) != null) {
            SwipeBackLayout swipeBackLayout = new SwipeBackLayout(context);
            c1170950gT4UV.LIZJ = swipeBackLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(swipeBackLayout, new ViewGroup.LayoutParams(-1, -1));
            SwipeBackLayout swipeBackLayout2 = c1170950gT4UV.LIZJ;
            if (swipeBackLayout2 != null) {
                swipeBackLayout2.setBackgroundColor(0);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1170950gT4 c1170950gT4UV = uV();
        if (c1170950gT4UV != null) {
            if (view instanceof SwipeBackLayout) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    c1170950gT4UV.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    return;
                }
                return;
            }
            c1170950gT4UV.LIZ(view);
        }
    }
}
