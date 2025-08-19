package com.bytedance.ies.sdk.widgets;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.live.KitHolder;

/* loaded from: classes27.dex */
public abstract class Widget implements LifecycleOwner, ByteXGenericLifecycleObserver {
    public ViewGroup containerView;
    public View contentView;
    public Context context;
    public DataCenter dataCenter;
    public boolean hasUI;
    public boolean isDestroyed;
    public boolean isRecycle;
    public boolean isViewValid;
    public WidgetManager subWidgetManager;
    public WidgetCallback widgetCallback;
    public final String TAG = getClass().getSimpleName();
    public LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
    public boolean mergeMode = false;
    public boolean isAsync = false;

    public interface WidgetCallback {
        Fragment getFragment();

        <T extends ViewModel> T getViewModel(Class<T> cls);

        <T extends ViewModel> T getViewModel(Class<T> cls, ViewModelProvider.Factory factory);

        WidgetManager getWidgetManager();

        void startActivity(Intent intent);

        void startActivity(Intent intent, Bundle bundle);

        void startActivityForResult(Intent intent, int i);

        void startActivityForResult(Intent intent, int i, Bundle bundle);
    }

    public int getLayoutId() {
        return 0;
    }

    public View getLayoutView() {
        return null;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public void setWidgetCallback(WidgetCallback widgetCallback) {
        com_bytedance_ies_sdk_widgets_Widget_com_ss_android_ugc_aweme_lancet_live_WidgetLancet_setWidgetCallback(this, widgetCallback);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    public boolean getStatusAsync() {
        return this.isAsync;
    }

    public boolean getStatusHasUI() {
        return this.hasUI;
    }

    public boolean getStatusRecycle() {
        return this.isRecycle;
    }

    public boolean isMergeMode() {
        return this.mergeMode;
    }

    public boolean isViewValid() {
        return this.isViewValid;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.isViewValid = true;
        this.isDestroyed = false;
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public void enableSubWidgetManager() {
        if (this.subWidgetManager == null) {
            this.subWidgetManager = this.widgetCallback.getWidgetManager().createSubWidgetManager();
        }
    }

    public String getWidgetTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        if (this.subWidgetManager != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = this.widgetCallback.getWidgetManager().getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this.subWidgetManager);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.wid20", "odes", "java/lang/IllegalStateException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null || !message.contains("has not been attached yet")) {
                    throw e;
                }
            }
        }
        this.isDestroyed = true;
        this.isViewValid = false;
    }

    public void com_bytedance_ies_sdk_widgets_Widget__setWidgetCallback$___twin___(WidgetCallback widgetCallback) {
        this.widgetCallback = widgetCallback;
    }

    public void setMergeMode(boolean z) {
        this.mergeMode = z;
    }

    public void setStatusAsync(boolean z) {
        this.isAsync = z;
    }

    public void setStatusHasUI(boolean z) {
        this.hasUI = z;
    }

    public void setStatusRecycle(boolean z) {
        this.isRecycle = z;
    }

    public <T extends ViewModel> T getViewModel(Class<T> cls) {
        return (T) this.widgetCallback.getViewModel(cls);
    }

    public WidgetInfo getWidgetInfo(Class cls) {
        WidgetCallback widgetCallback = this.widgetCallback;
        if (widgetCallback != null) {
            return widgetCallback.getWidgetManager().getWidgetInfo(cls);
        }
        return null;
    }

    public void startActivity(Intent intent) {
        this.widgetCallback.startActivity(intent);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        this.widgetCallback.startActivity(intent, bundle);
    }

    public void startActivityForResult(Intent intent, int i) {
        this.widgetCallback.startActivityForResult(intent, i);
    }

    public static void com_bytedance_ies_sdk_widgets_Widget_com_ss_android_ugc_aweme_lancet_live_WidgetLancet_setWidgetCallback(Widget widget, WidgetCallback widgetCallback) {
        widget.com_bytedance_ies_sdk_widgets_Widget__setWidgetCallback$___twin___(widgetCallback);
        if (widgetCallback != null) {
            KitHolder.INSTANCE.add(widget);
        }
    }

    public <T extends ViewModel> T getViewModel(Class<T> cls, ViewModelProvider.Factory factory) {
        return (T) this.widgetCallback.getViewModel(cls, factory);
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        this.widgetCallback.startActivityForResult(intent, i, bundle);
    }
}
