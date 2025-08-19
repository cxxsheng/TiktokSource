package com.tt.miniapp.lynx;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public interface IBulletLifecycleListener {

    public static class Base implements IBulletLifecycleListener {
        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
        public void onClose(String containerId) {
            Intrinsics.checkNotNullParameter(containerId, "containerId");
        }

        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
        public void onLoadFailed(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
        public void onLoadFailed(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }

        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
        public void onLoadSuccess(String containerId) {
            Intrinsics.checkNotNullParameter(containerId, "containerId");
        }

        @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
        public void onOpen() {
        }
    }

    void onClose(String str);

    void onLoadFailed(String str);

    void onLoadFailed(Throwable th);

    void onLoadSuccess(String str);

    void onOpen();
}
