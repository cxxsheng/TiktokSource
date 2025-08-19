package com.bytedance.bdp.bdpbase.ipc.extention;

import X.C0HHN;
import X.C2270161Dmd;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.BdpIPCBinder;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class BdpIPCCenter {
    public final Map<String, IpcInterface> LIZ = new ConcurrentHashMap();
    public final BdpIPCBinder LIZIZ = BdpIPCBinder.Factory.newBinder();

    public static BdpIPCCenter getInst() {
        return C0HHN.LIZ;
    }

    public BdpIPCBinder getMainIpcBinder() {
        return this.LIZIZ;
    }

    public void clearServiceImpls() {
        ((ConcurrentHashMap) this.LIZ).clear();
    }

    public BdpIPCCenter() {
        BdpLogger.i("IPC_BdpIPCCenter", "<init>");
    }

    public final synchronized void LIZ() {
        if (((ConcurrentHashMap) this.LIZ).isEmpty()) {
            BdpLogger.w("IPC_BdpIPCCenter", "#registerToMainProcessBinder (return: mServiceImplHolder empty)");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#registerToMainProcessBinder, mServiceImplHolder size = ");
            sb.append(((ConcurrentHashMap) this.LIZ).size());
            BdpLogger.d("IPC_BdpIPCCenter", StringBuilderCache.release(sb));
        }
        Iterator it = ((ConcurrentHashMap) this.LIZ).values().iterator();
        while (it.hasNext()) {
            this.LIZIZ.registerObject((IpcInterface) it.next());
        }
    }

    public IpcInterface getImplementObj(String str) {
        return (IpcInterface) ((ConcurrentHashMap) this.LIZ).get(str);
    }

    public synchronized void unRegisterToBinder(BdpIPCBinder bdpIPCBinder) {
        if (((ConcurrentHashMap) this.LIZ).isEmpty()) {
            return;
        }
        if (bdpIPCBinder != null) {
            Iterator it = ((ConcurrentHashMap) this.LIZ).values().iterator();
            while (it.hasNext()) {
                bdpIPCBinder.unRegisterObject((IpcInterface) it.next());
            }
        }
    }

    public synchronized void registerToHolder(List<IpcInterface> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#registerToHolder targetList.size=");
                sb.append(list.size());
                BdpLogger.i("IPC_BdpIPCCenter", StringBuilderCache.release(sb));
                for (IpcInterface ipcInterface : list) {
                    String simpleName = C2270161Dmd.LJIJJ(ipcInterface).getSimpleName();
                    if (!((ConcurrentHashMap) this.LIZ).containsKey(simpleName)) {
                        ((ConcurrentHashMap) this.LIZ).put(simpleName, ipcInterface);
                    }
                }
                LIZ();
                return;
            }
        }
        BdpLogger.e("IPC_BdpIPCCenter", "#registerToHolder (return: empty targetList)");
    }

    public synchronized void registerToHolder(String str, IpcInterface ipcInterface) {
        if (!((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            ((ConcurrentHashMap) this.LIZ).put(str, ipcInterface);
        }
    }
}
