package com.bytedance.dux.window.bean;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BreakPointConfig {
    public static final List<BreakPointClass> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new BreakPointClass[]{BreakPointClass.LIZJ, BreakPointClass.LIZLLL, BreakPointClass.LJ, BreakPointClass.LJFF, BreakPointClass.LJI, BreakPointClass.LJII, BreakPointClass.LJIIIIZZ, BreakPointClass.LJIIIZ, BreakPointClass.LJIIJ, BreakPointClass.LJIIJJI});
    public final View LIZ;
    public final LifecycleOwner LIZIZ;
    public int LIZJ;

    public final BreakPointConfig setOrientation(int i) {
        this.LIZJ = i;
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BreakPointConfig(Fragment fragment) {
        this(fragment.getView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = fragment;
    }

    public BreakPointConfig(View view) {
        this.LIZ = view;
        this.LIZJ = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "兼容旧版断点框架")
    public BreakPointConfig(LifecycleOwner lifecycleOwner) {
        Window window;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (lifecycleOwner instanceof Fragment) {
            FragmentActivity activity = ((Fragment) lifecycleOwner).getActivity();
            if (activity != null && (window2 = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            }
        } else if ((lifecycleOwner instanceof FragmentActivity) && (window = ((Activity) lifecycleOwner).getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        this(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        this.LIZIZ = lifecycleOwner;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BreakPointConfig(Context context) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        this(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BreakPointConfig(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        this(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        this.LIZIZ = activity instanceof FragmentActivity ? (ComponentActivity) activity : null;
    }
}
