package com.tt.miniapp.cast;

import com.byted.cast.common.source.ServiceInfo;

/* loaded from: classes13.dex */
public final class ServiceInfoWrapper {
    public boolean isSelected;
    public ServiceInfo serviceInfo;

    public final ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public ServiceInfoWrapper() {
        this(false, null);
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setServiceInfo(ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }

    public ServiceInfoWrapper(boolean z, ServiceInfo serviceInfo) {
        this.isSelected = z;
        this.serviceInfo = serviceInfo;
    }
}
