package com.bytedance.bdp.bdpbase.service;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpServiceImplInfo {
    public final IBdpService bdpServiceImpl;
    public final Class<? extends IBdpService> bdpServiceImplClass;
    public final int priority;

    public int getPriority() {
        return this.priority;
    }

    public Class<?> getService() {
        return this.bdpServiceImplClass;
    }

    public IBdpService getServiceImpl() {
        return this.bdpServiceImpl;
    }

    public String getServiceName() {
        return this.bdpServiceImplClass.getName();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpServiceImplInfo{bdpServiceImpl=");
        sb.append(this.bdpServiceImplClass);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BdpServiceImplInfo(Class<? extends IBdpService> cls, int i) {
        this(cls, i, null);
    }

    public BdpServiceImplInfo(Class<? extends IBdpService> cls, int i, IBdpService iBdpService) {
        this.bdpServiceImplClass = cls;
        this.priority = i;
        this.bdpServiceImpl = iBdpService;
    }
}
