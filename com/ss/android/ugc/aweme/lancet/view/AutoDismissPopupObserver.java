package com.ss.android.ugc.aweme.lancet.view;

import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AutoDismissPopupObserver implements ByteXGenericLifecycleObserver {
    public final Lifecycle lifecycle;
    public final WeakReference<PopupWindow> popupWindowWeakRef;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Unit unit;
        this.lifecycle.removeObserver(this);
        try {
            PopupWindow popupWindow = this.popupWindowWeakRef.get();
            if (popupWindow != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.v.AutoDismissPopupObserver", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public AutoDismissPopupObserver(Lifecycle lifecycle, PopupWindow popupWindow) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.lifecycle = lifecycle;
        this.popupWindowWeakRef = new WeakReference<>(popupWindow);
    }
}
