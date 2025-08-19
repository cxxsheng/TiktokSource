package com.huawei.hms.common;

import com.huawei.hms.support.api.client.Status;

/* loaded from: classes3.dex */
public class ApiException extends Exception {
    public final Status mStatus;

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }

    public ApiException(Status status) {
        String statusMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(status.getStatusCode());
        sb.append(": ");
        if (status.getStatusMessage() != null) {
            statusMessage = status.getStatusMessage();
        } else {
            statusMessage = "";
        }
        sb.append(statusMessage);
        super(sb.toString());
        this.mStatus = status;
    }
}
