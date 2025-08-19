package com.ss.android.ugc.aweme.flowfeed.utils;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class c implements ViewTreeObserver.OnPreDrawListener {
    public final WeakReference<IHittingArea> a;
    public final WeakReference<a0> b;
    public final WeakReference<View> c;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        IHittingArea iHittingArea;
        a0 a0Var;
        View view = this.c.get();
        if (view != null && (iHittingArea = this.a.get()) != null && (a0Var = this.b.get()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this);
            iHittingArea.LIZLLL();
            a0Var.LJIIL();
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public c(a0 manager, IHittingArea hittingArea, View view) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(hittingArea, "hittingArea");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = new WeakReference<>(hittingArea);
        this.b = new WeakReference<>(manager);
        this.c = new WeakReference<>(view);
    }
}
