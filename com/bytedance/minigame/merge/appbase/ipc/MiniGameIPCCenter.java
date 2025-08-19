package com.bytedance.minigame.merge.appbase.ipc;

import X.C2270161Dmd;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class MiniGameIPCCenter {
    public BdpIPCBinder mBinder;
    public Map<String, IpcInterface> mServiceImplHolder;

    public static class Holder {
        public static final MiniGameIPCCenter INSTANCE = new MiniGameIPCCenter();
    }

    public static MiniGameIPCCenter getInst() {
        return Holder.INSTANCE;
    }

    public void clearServiceImpls() {
        this.mServiceImplHolder.clear();
    }

    public MiniGameIPCCenter() {
        this.mServiceImplHolder = new ConcurrentHashMap();
        this.mBinder = null;
    }

    public synchronized void registerToBinder(BdpIPCBinder bdpIPCBinder) {
        this.mBinder = bdpIPCBinder;
        if (!this.mServiceImplHolder.isEmpty() && bdpIPCBinder != null) {
            Iterator<IpcInterface> it = this.mServiceImplHolder.values().iterator();
            while (it.hasNext()) {
                bdpIPCBinder.registerObject(it.next());
            }
            this.mBinder = null;
        }
    }

    public synchronized void registerToHolder(List<IpcInterface> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                for (IpcInterface ipcInterface : list) {
                    String simpleName = C2270161Dmd.LJIJJ(ipcInterface).getSimpleName();
                    if (!this.mServiceImplHolder.containsKey(simpleName)) {
                        this.mServiceImplHolder.put(simpleName, ipcInterface);
                        BdpIPCBinder bdpIPCBinder = this.mBinder;
                        if (bdpIPCBinder != null) {
                            registerToBinder(bdpIPCBinder);
                        }
                    }
                }
            }
        }
    }

    public synchronized void unRegisterToBinder(BdpIPCBinder bdpIPCBinder) {
        if (this.mServiceImplHolder.isEmpty()) {
            return;
        }
        if (bdpIPCBinder != null) {
            Iterator<IpcInterface> it = this.mServiceImplHolder.values().iterator();
            while (it.hasNext()) {
                bdpIPCBinder.unRegisterObject(it.next());
            }
        }
    }
}
