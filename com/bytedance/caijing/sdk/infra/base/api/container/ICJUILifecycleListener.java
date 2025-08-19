package com.bytedance.caijing.sdk.infra.base.api.container;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ICJUILifecycleListener {

    public static class Base implements ICJUILifecycleListener {
        @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJUILifecycleListener
        public void onClose() {
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJUILifecycleListener
        public void onLoadFailed(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJUILifecycleListener
        public void onLoadSuccess() {
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.ICJUILifecycleListener
        public void onOpen() {
        }
    }

    void onClose();

    void onLoadFailed(Throwable th);

    void onLoadSuccess();

    void onOpen();
}
