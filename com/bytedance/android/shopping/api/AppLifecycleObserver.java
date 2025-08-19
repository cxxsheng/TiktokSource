package com.bytedance.android.shopping.api;

/* loaded from: classes7.dex */
public interface AppLifecycleObserver {
    boolean isAppInBackground();

    void onAppEnterBackGround(long j);

    void onAppEnterForeground(long j);

    void setAppInBackground(boolean z);
}
