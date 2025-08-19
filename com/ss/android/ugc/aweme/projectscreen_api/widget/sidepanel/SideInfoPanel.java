package com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel;

import X.C1388905Oy;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SideInfoPanel extends SideSheetPanelFragment {
    public C1388905Oy config;
    public ViewGroup containerFl;

    public final C1388905Oy getConfig() {
        C1388905Oy c1388905Oy = this.config;
        if (c1388905Oy != null) {
            return c1388905Oy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        Dialog dialog2;
        super.onStart();
        if (this.config == null && (dialog = getDialog()) != null && dialog.isShowing() && (dialog2 = getDialog()) != null) {
            dialog2.cancel();
        }
    }

    public final void setConfig(C1388905Oy c1388905Oy) {
        Intrinsics.checkNotNullParameter(c1388905Oy, "<set-?>");
        this.config = c1388905Oy;
    }

    public final void setPanelConfig(C1388905Oy builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        setConfig(builder);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.config == null) {
            return null;
        }
        if (getConfig().LIZIZ != null) {
            View view = getConfig().LIZIZ;
            Intrinsics.checkNotNull(view);
            if (view.getParent() != null) {
                View view2 = getConfig().LIZIZ;
                Intrinsics.checkNotNull(view2);
                ViewParent parent = view2.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, getConfig().LIZIZ);
            }
        }
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            this.containerFl = frameLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            View view3 = getConfig().LIZIZ;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new ViewGroup.LayoutParams(-1, -1));
                ViewGroup viewGroup2 = this.containerFl;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                ViewGroup viewGroup3 = this.containerFl;
                if (viewGroup3 != null) {
                    viewGroup3.addView(view3);
                }
            }
        }
        return this.containerFl;
    }
}
