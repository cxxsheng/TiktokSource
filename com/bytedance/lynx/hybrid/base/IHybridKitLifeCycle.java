package com.bytedance.lynx.hybrid.base;

import kotlin.Deprecated;

/* loaded from: classes26.dex */
public abstract class IHybridKitLifeCycle {
    public void LIZ(IKitView iKitView) {
    }

    public void onClearContext() {
    }

    public void onDestroy() {
    }

    public void onLoadFailed(IKitView iKitView, String str) {
    }

    public void onLoadFinish(IKitView iKitView) {
    }

    public void onLoadStart(IKitView iKitView, String str) {
    }

    @Deprecated(message = "use onPostKitCreated(view: IKitView)")
    public void onPostKitCreated() {
    }

    public void onPreKitCreate() {
    }

    public void onRuntimeReady(HybridKitType hybridKitType) {
    }

    public void onLoadFailed(IKitView iKitView, String str, String str2) {
        onLoadFailed(iKitView, str);
    }

    public void onLoadFailed(IKitView iKitView, String str, HybridKitError hybridKitError) {
        onLoadFailed(iKitView, str, hybridKitError.getErrorReason());
    }
}
