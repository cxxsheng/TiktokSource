package com.bytedance.bdp.serviceapi.hostimpl.ui.modal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpWindowSizeConfig {
    public static final Companion Companion = new Companion();
    public LifecycleOwner lifecycleOwner;
    public int orientation;
    public View view;

    public static final class Companion {
        public final boolean isObserveWindowHeight(int i) {
            return (i & 2) == 2;
        }

        public final boolean isObserveWindowWidth(int i) {
            return (i & 1) == 1;
        }
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final View getView() {
        return this.view;
    }

    public BdpWindowSizeConfig() {
        this((View) null);
    }

    public final LifecycleOwner getLifecycleOwner() {
        Context context;
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner == null) {
            View view = this.view;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            if (!(context instanceof FragmentActivity)) {
                return null;
            }
            return (ComponentActivity) context;
        }
        return lifecycleOwner;
    }

    public final BdpWindowSizeConfig setOrientation(int i) {
        this.orientation = i;
        return this;
    }

    public final void setView(View view) {
        this.view = view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BdpWindowSizeConfig(Fragment fragment) {
        this(fragment.getView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.lifecycleOwner = fragment;
    }

    public BdpWindowSizeConfig(View view) {
        this.view = view;
        this.orientation = 3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BdpWindowSizeConfig(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        this(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        this.lifecycleOwner = activity instanceof FragmentActivity ? (ComponentActivity) activity : null;
    }
}
