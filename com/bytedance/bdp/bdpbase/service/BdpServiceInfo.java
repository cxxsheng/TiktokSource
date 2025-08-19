package com.bytedance.bdp.bdpbase.service;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpServiceInfo {
    public String desc;
    public Class<? extends IBdpService> service;

    public String getDesc() {
        return this.desc;
    }

    public Class<? extends IBdpService> getService() {
        return this.service;
    }

    public String getServiceName() {
        return this.service.getName();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpServiceInfo{name=");
        sb.append(this.service.getName());
        sb.append(", desc='");
        sb.append(this.desc);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BdpServiceInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public BdpServiceInfo(Class<? extends IBdpService> cls) {
        this.service = cls;
    }
}
