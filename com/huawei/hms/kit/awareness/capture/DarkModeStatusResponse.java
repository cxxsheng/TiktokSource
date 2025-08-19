package com.huawei.hms.kit.awareness.capture;

import com.huawei.hms.kit.awareness.b.HHI;
import com.huawei.hms.kit.awareness.status.DarkModeStatus;

/* loaded from: classes49.dex */
public class DarkModeStatusResponse extends HHI<DarkModeStatus> {
    public DarkModeStatusResponse(DarkModeStatus darkModeStatus) {
        super(darkModeStatus);
    }

    public DarkModeStatus getDarkModeStatus() {
        return getStatus();
    }

    @Override // com.huawei.hms.kit.awareness.b.HHI
    public String getErrorMsg() {
        return "getWifiStatus failed: ";
    }
}
