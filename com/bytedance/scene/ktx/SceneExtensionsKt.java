package com.bytedance.scene.ktx;

import android.app.Activity;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SceneExtensionsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(134));

    public static final FragmentActivity LIZ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        return (FragmentActivity) scene.getActivity();
    }

    @Deprecated(message = "It is better to use Scene.isViewDestroyed()")
    public static final boolean LIZIZ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        if (scene.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return true;
        }
        return false;
    }

    public static final FragmentActivity LJ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Activity activityRequireActivity = scene.requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) activityRequireActivity;
    }

    public static final void LIZJ(Scene scene, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (scene.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        ((Handler) LIZ.getValue()).post(runnable);
        scene.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0QRx
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                QmiHandler.removeCallbacks2((Handler) SceneExtensionsKt.LIZ.getValue(), runnable);
            }
        });
    }

    public static final void LIZLLL(Scene scene, final Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (scene.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        ((Handler) LIZ.getValue()).postDelayed(runnable, j);
        scene.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0QRy
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                QmiHandler.removeCallbacks2((Handler) SceneExtensionsKt.LIZ.getValue(), runnable);
            }
        });
    }
}
