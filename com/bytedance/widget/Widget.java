package com.bytedance.widget;

import X.C2272481DqN;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class Widget implements LifecycleOwner, ByteXGenericLifecycleObserver {
    public ViewGroup container;
    public View contentView;
    public boolean isDestroyed;
    public C2272481DqN widgetHost;
    public WidgetManager widgetManager;
    public boolean isFirstLoadedInternal = true;
    public final Lazy lifecycleRegistry$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 103));
    public final Lazy childWidgetManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 102));

    public int getLayoutId() {
        return 0;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onCreate() {
        this.isDestroyed = false;
    }

    public void onDestroy() {
        this.isDestroyed = true;
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            create$widget_release();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            start$widget_release();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            resume$widget_release();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            pause$widget_release();
        } else if (event == Lifecycle.Event.ON_STOP) {
            stop$widget_release();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            destroy$widget_release();
        }
    }

    public void onStop() {
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final C2272481DqN getWidgetHost$widget_release() {
        return this.widgetHost;
    }

    public final WidgetManager getWidgetManager$widget_release() {
        return this.widgetManager;
    }

    public final boolean isDestroyed$widget_release() {
        return this.isDestroyed;
    }

    public final boolean isFirstLoaded() {
        return this.isFirstLoadedInternal;
    }

    public final boolean isFirstLoadedInternal$widget_release() {
        return this.isFirstLoadedInternal;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.lifecycleRegistry$delegate.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void create$widget_release() {
        onCreate();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy$widget_release() {
        onDestroy();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public final WidgetManager getChildWidgetManager$widget_release() {
        return (WidgetManager) this.childWidgetManager$delegate.getValue();
    }

    public final ViewGroup getContainer() {
        ViewGroup viewGroup = this.container;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pause$widget_release() {
        onPause();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    public final C2272481DqN requireWidgetHost$widget_release() {
        C2272481DqN c2272481DqN = this.widgetHost;
        if (c2272481DqN != null) {
            return c2272481DqN;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume$widget_release() {
        onResume();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void start$widget_release() {
        onStart();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void stop$widget_release() {
        onStop();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final Object getHost() {
        C2272481DqN c2272481DqNRequireWidgetHost$widget_release = requireWidgetHost$widget_release();
        Fragment parentFragment = c2272481DqNRequireWidgetHost$widget_release.getParentFragment();
        if (parentFragment == null) {
            Object objRequireHost = c2272481DqNRequireWidgetHost$widget_release.requireHost();
            Intrinsics.checkNotNullExpressionValue(objRequireHost, "requireHost()");
            return objRequireHost;
        }
        return parentFragment;
    }

    public final void setContentView(View view) {
        this.contentView = view;
    }

    public final void setDestroyed$widget_release(boolean z) {
        this.isDestroyed = z;
    }

    public final void setFirstLoadedInternal$widget_release(boolean z) {
        this.isFirstLoadedInternal = z;
    }

    public final void setWidgetHost$widget_release(C2272481DqN c2272481DqN) {
        this.widgetHost = c2272481DqN;
    }

    public final void setWidgetManager$widget_release(WidgetManager widgetManager) {
        this.widgetManager = widgetManager;
    }

    public final void setContainer(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.container = viewGroup;
    }

    public final void setContentView$widget_release(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
    }

    public final void setContainerView$widget_release(ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        setContainer(containerView);
    }

    public final void startActivity(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        requireWidgetHost$widget_release().startActivity(intent);
    }

    public final void startActivityForResult(Intent intent, int i) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        requireWidgetHost$widget_release().wV(intent, i, this);
    }

    public final void startActivity(Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        requireWidgetHost$widget_release().startActivity(intent, bundle);
    }

    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        requireWidgetHost$widget_release().vV(intent, i, bundle, this);
    }
}
