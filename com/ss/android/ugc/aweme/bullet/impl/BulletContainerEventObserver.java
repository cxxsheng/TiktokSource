package com.ss.android.ugc.aweme.bullet.impl;

import X.C1122690fDE;
import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* loaded from: classes19.dex */
public final class BulletContainerEventObserver implements ByteXGenericLifecycleObserver {
    public final Activity activity;
    public final ContextProviderFactory contextProviderFactory;
    public final Uri uri;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        C1122690fDE.LIZIZ.LIZJ(this.activity, this.uri, "bullet_activity");
    }

    public BulletContainerEventObserver(ContextProviderFactory contextProviderFactory, Activity activity, Uri uri) {
        this.contextProviderFactory = contextProviderFactory;
        this.activity = activity;
        this.uri = uri;
    }
}
