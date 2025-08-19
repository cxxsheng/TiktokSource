package com.bytedance.ies.ugc.aweme.poi.toolkit.fps;

import X.C1917160zsd;
import X.C3243017m;
import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class FpsKit {
    public static final FpsKit INSTANCE = new FpsKit();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0zsj, android.view.ViewTreeObserver$OnWindowFocusChangeListener] */
    public static void LIZIZ(Dialog dialog) {
        Window window;
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (C3243017m.LIZ("poi_choose_page") && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            final C1917160zsd c1917160zsd = new C1917160zsd(window, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "poi_choose_page");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final ?? r2 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0zsj
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    booleanRef.element = z;
                    FpsKit fpsKit = FpsKit.INSTANCE;
                    C1917160zsd c1917160zsd2 = c1917160zsd;
                    fpsKit.getClass();
                    if (z) {
                        c1917160zsd2.LIZLLL.LIZIZ();
                    } else {
                        c1917160zsd2.LIZLLL.LIZJ();
                    }
                }
            };
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver().addOnWindowFocusChangeListener(r2);
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver().addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: X.0zsn
                @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                public final void onWindowAttached() {
                }

                @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                public final void onWindowDetached() {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver().removeOnWindowFocusChangeListener(r2);
                }
            });
        }
    }

    public final RecyclerViewFpsMonitor bindScrollFpsMonitor(RecyclerView recyclerView, String scene) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C3243017m.LIZ(scene)) {
            return null;
        }
        return new RecyclerViewFpsMonitor(recyclerView, scene);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0zsl, android.view.ViewTreeObserver$OnWindowFocusChangeListener] */
    public static C1917160zsd LIZ(Fragment fragment, Window window, String page) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!C3243017m.LIZ(page) || fragment.getView() == null) {
            return null;
        }
        View view = fragment.getView();
        Intrinsics.checkNotNull(view);
        final C1917160zsd c1917160zsd = new C1917160zsd(window, view, page);
        Lifecycle lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        final View view2 = fragment.getView();
        Intrinsics.checkNotNull(view2);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final ?? r7 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0zsl
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                booleanRef.element = z;
                FpsKit fpsKit = FpsKit.INSTANCE;
                C1917160zsd c1917160zsd2 = c1917160zsd;
                boolean z2 = booleanRef2.element;
                fpsKit.getClass();
                if (z && z2) {
                    c1917160zsd2.LIZLLL.LIZIZ();
                } else {
                    c1917160zsd2.LIZLLL.LIZJ();
                }
            }
        };
        view2.getViewTreeObserver().addOnWindowFocusChangeListener(r7);
        lifecycle.addObserver(new LifecycleEventObserver() { // from class: X.0zsk
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                boolean z;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                Ref.BooleanRef booleanRef3 = booleanRef2;
                if (event == Lifecycle.Event.ON_RESUME) {
                    z = true;
                } else {
                    z = false;
                }
                booleanRef3.element = z;
                FpsKit fpsKit = FpsKit.INSTANCE;
                C1917160zsd c1917160zsd2 = c1917160zsd;
                boolean z2 = booleanRef.element;
                fpsKit.getClass();
                if (z2 && z) {
                    c1917160zsd2.LIZLLL.LIZIZ();
                } else {
                    c1917160zsd2.LIZLLL.LIZJ();
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    view2.getViewTreeObserver().removeOnWindowFocusChangeListener(r7);
                }
            }
        });
        return c1917160zsd;
    }
}
