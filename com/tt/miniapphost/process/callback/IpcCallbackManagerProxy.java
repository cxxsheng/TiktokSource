package com.tt.miniapphost.process.callback;

import android.os.Bundle;
import com.tt.miniapp.process.callback.IpcCallbackManagerImpl;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.util.ProcessUtils;
import java.util.List;

/* loaded from: classes4.dex */
public class IpcCallbackManagerProxy implements IIpcCallbackManager {
    public IIpcCallbackManager mIpcCallbackManager;

    public static class Holder {
        public static IpcCallbackManagerProxy sInstance = new IpcCallbackManagerProxy();
    }

    public static IpcCallbackManagerProxy getInstance() {
        return Holder.sInstance;
    }

    public IpcCallbackManagerProxy() {
        if (ProcessUtils.isMainProcess()) {
            ProcessManager.addStatusListener(new ProcessStatusListener() { // from class: com.tt.miniapphost.process.callback.IpcCallbackManagerProxy.1
                @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                public void onAlive(ProcessMonitor processMonitor) {
                }

                @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
                public void onDied(List<String> list, ProcessMonitor processMonitor) {
                    IpcCallbackManagerProxy.this.onCallProcessDead(processMonitor.processIdentity);
                }
            });
        }
    }

    private boolean checkValid() {
        if (this.mIpcCallbackManager == null) {
            synchronized (IpcCallbackManagerProxy.class) {
                if (this.mIpcCallbackManager == null) {
                    this.mIpcCallbackManager = new IpcCallbackManagerImpl();
                }
            }
            return true;
        }
        return true;
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public void onCallProcessDead(String str) {
        if (!checkValid()) {
            return;
        }
        this.mIpcCallbackManager.onCallProcessDead(str);
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public void registerIpcCallback(IpcCallback ipcCallback) {
        if (!checkValid()) {
            return;
        }
        this.mIpcCallbackManager.registerIpcCallback(ipcCallback);
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public void unregisterIpcCallback(IpcCallback ipcCallback) {
        if (!checkValid()) {
            return;
        }
        this.mIpcCallbackManager.unregisterIpcCallback(ipcCallback);
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public void unregisterIpcCallback(int i) {
        if (!checkValid()) {
            return;
        }
        this.mIpcCallbackManager.unregisterIpcCallback(i);
    }

    @Override // com.tt.miniapphost.process.callback.IIpcCallbackManager
    public void handleIpcCallBack(int i, Bundle bundle) {
        if (!checkValid()) {
            return;
        }
        this.mIpcCallbackManager.handleIpcCallBack(i, bundle);
    }
}
