package com.bytedance.bdp.appbase.ipc;

import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class HostProcessHelper {
    public static final Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> LIZ = new ConcurrentHashMap();

    public static <T extends IpcInterface> T getProvider(Class<T> cls) {
        Map<Class<? extends IpcInterface>, WeakReference<? extends IpcInterface>> map = LIZ;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) ((ConcurrentHashMap) map).get(cls);
            if (weakReference != null && weakReference.get() != null) {
                return (T) weakReference.get();
            }
            T t2 = (T) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(cls);
            ((ConcurrentHashMap) map).put(cls, new WeakReference(t2));
            return t2;
        }
    }
}
