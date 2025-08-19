package com.bytedance.creativex.camerakit.camera.recorder.lifecycle;

/* loaded from: classes9.dex */
public interface IPlatformLifecycleObserver {
    void onCreate();

    void onDestroy();

    void onPause();

    void onResume();

    void onStart();

    void onStop();
}
