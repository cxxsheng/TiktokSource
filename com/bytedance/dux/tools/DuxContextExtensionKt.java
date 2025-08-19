package com.bytedance.dux.tools;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DuxContextExtensionKt {
    public static final View tryGetTopDecorView(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).hasWindowFocus()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        }
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
        if (fragments == null || fragments.isEmpty()) {
            return null;
        }
        List<Fragment> fragments2 = fragmentActivity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments2, "getFragments(...)");
        for (Fragment fragment : fragments2) {
            View view = fragment.getView();
            if (view != null && view.hasWindowFocus()) {
                View view2 = fragment.getView();
                if (view2 == null) {
                    return null;
                }
                return view2.getRootView();
            }
        }
        return null;
    }
}
