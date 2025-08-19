package com.ss.cast.discovery.mdns;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public final class BuriPointInfo {
    public boolean browseStarted;
    public boolean resultFound;
    public String serviceType;

    public final String getServiceType() {
        return this.serviceType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuriPointInfo(serviceType='");
        sb.append(this.serviceType);
        sb.append("', browseStarted=");
        sb.append(this.browseStarted);
        sb.append(", resultFound=");
        sb.append(this.resultFound);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setServiceType(String str) {
        this.serviceType = str;
    }

    public BuriPointInfo(String str) {
        this.serviceType = str;
    }

    public BuriPointInfo(String str, boolean z, boolean z2) {
        this(str);
        this.browseStarted = z;
        this.resultFound = z2;
    }
}
