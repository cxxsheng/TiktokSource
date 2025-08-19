package com.tt.miniapp.process.callback;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapphost.process.callback.IIpcCallbackManager;
import com.tt.miniapphost.process.callback.IpcCallback;

/* loaded from: classes4.dex */
public class IpcCallbackManagerImpl implements IIpcCallbackManager {
    public SparseArray<IpcCallback> mIpcCallbacks = new SparseArray<>();

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public synchronized void registerIpcCallback(IpcCallback ipcCallback) {
        this.mIpcCallbacks.put(ipcCallback.getCallbackId(), ipcCallback);
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public synchronized void unregisterIpcCallback(IpcCallback ipcCallback) {
        unregisterIpcCallback(ipcCallback.getCallbackId());
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public synchronized void unregisterIpcCallback(int i) {
        if (i == 0) {
            DebugUtil.outputError("IpcCallbackManagerImpl", "unregisterIpcCallback invalid callbackId");
        } else {
            this.mIpcCallbacks.delete(i);
        }
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public synchronized void onCallProcessDead(String str) {
        for (int size = this.mIpcCallbacks.size() - 1; size >= 0; size--) {
            IpcCallback ipcCallbackValueAt = this.mIpcCallbacks.valueAt(size);
            if (ipcCallbackValueAt != null && TextUtils.equals(ipcCallbackValueAt.getCallProcessIdentify(), str)) {
                this.mIpcCallbacks.removeAt(size);
                ipcCallbackValueAt.onIpcConnectError();
            }
        }
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public void handleIpcCallBack(int i, Bundle bundle) {
        IpcCallback ipcCallback;
        if (i == 0) {
            DebugUtil.outputError("IpcCallbackManagerImpl", "handleIpcCallBack invalid callbackId");
            return;
        }
        synchronized (this) {
            ipcCallback = this.mIpcCallbacks.get(i);
        }
        if (ipcCallback != null) {
            ipcCallback.onIpcCallback(bundle);
        }
    }
}
