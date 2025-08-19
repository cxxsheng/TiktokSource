package com.huawei.hms.kit.awareness.capture;

import com.huawei.hms.kit.awareness.b.HHI;
import com.huawei.hms.kit.awareness.status.ApplicationStatus;

/* loaded from: classes49.dex */
public class ApplicationStatusResponse extends HHI<ApplicationStatus> {
    public ApplicationStatusResponse(ApplicationStatus applicationStatus) {
        super(applicationStatus);
    }

    public ApplicationStatus getApplicationStatus() {
        return getStatus();
    }

    @Override // com.huawei.hms.kit.awareness.b.HHI
    public String getErrorMsg() {
        return "getApplicationStatus failed";
    }
}
