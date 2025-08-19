package com.bytedance.bdp.appbase.ui.diyui;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS50S0500000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FloatingViewManager {
    public final ConcurrentHashMap<String, WeakReference<BdpFloatingView>> LIZ = new ConcurrentHashMap<>();

    public interface ShowFloatingViewCallback {
        void onFailed(String str);

        void onSucceed();
    }

    public final void showFloatingView(Activity activity, BdpFloatingView floatingView, ShowFloatingViewCallback showFloatingViewCallback) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(floatingView, "floatingView");
        synchronized (this.LIZ) {
            zContainsKey = this.LIZ.containsKey(floatingView.LIZ());
        }
        if (zContainsKey) {
            if (showFloatingViewCallback != null) {
                showFloatingViewCallback.onFailed("has same type floating view");
            }
        } else {
            BdpPool.runOnMain(new ALambdaS842S0100000_11(new ALambdaS50S0500000_11(new WeakReference(activity), (WeakReference<Activity>) floatingView, (BdpFloatingView) this, (FloatingViewManager) new AtomicBoolean(false), (AtomicBoolean) showFloatingViewCallback, (ShowFloatingViewCallback) 1), (Function0<Unit>) 272));
        }
    }
}
