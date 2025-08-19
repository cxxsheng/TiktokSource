package com.bytedance.unisus.uniservice.worker;

/* loaded from: classes49.dex */
public interface IWorkerInspectorBridge {

    /* loaded from: classes4.dex */
    public interface DispatchCallback {
        void dispatchMessage(long j, int i, String str);
    }

    void onWorkerInspectorDisposed();

    void sendResponse(String str);
}
