package com.bytedance.bdp.bdpbase.ipc;

import X.BinderC2269921DmF;
import android.os.IBinder;

/* loaded from: classes3.dex */
public interface BdpIPCBinder extends IBinder {
    void registerObject(IpcInterface ipcInterface);

    void unRegisterObject(IpcInterface ipcInterface);

    /* loaded from: classes4.dex */
    public static final class Factory {
        public static BdpIPCBinder newBinder() {
            return new BinderC2269921DmF();
        }
    }
}
