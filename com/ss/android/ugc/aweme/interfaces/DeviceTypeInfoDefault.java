package com.ss.android.ugc.aweme.interfaces;

/* loaded from: classes.dex */
public final class DeviceTypeInfoDefault implements IDeviceTypeInfo {
    @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
    public boolean isPerformanceHigh() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
    public boolean isPerformanceMedium() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
    public boolean isPerformancePoor() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo
    public void updateDeviceTypeInfo() {
    }
}
