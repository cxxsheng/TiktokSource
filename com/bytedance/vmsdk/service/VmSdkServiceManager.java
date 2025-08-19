package com.bytedance.vmsdk.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class VmSdkServiceManager {
    public final Map<String, Object> mServiceInstanceMap;

    public static class Holder {
        public static final VmSdkServiceManager sInstance = new VmSdkServiceManager();
    }

    public static VmSdkServiceManager getInstance() {
        return Holder.sInstance;
    }

    public VmSdkServiceManager() {
        this.mServiceInstanceMap = new ConcurrentHashMap();
    }

    public <T extends IService> T getService(Class<T> cls) {
        Object obj = this.mServiceInstanceMap.get(cls.getName());
        if (obj != null) {
            return (T) obj;
        }
        return null;
    }

    public <T extends IService> void registerService(Class<T> cls, T t2) {
        if (cls != null && t2 != null) {
            this.mServiceInstanceMap.put(cls.getName(), t2);
        }
    }
}
