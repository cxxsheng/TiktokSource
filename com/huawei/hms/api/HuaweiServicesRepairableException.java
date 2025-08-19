package com.huawei.hms.api;

import android.content.Intent;

/* loaded from: classes43.dex */
public class HuaweiServicesRepairableException extends UserRecoverableException {
    public final int b;

    public int getConnectionStatusCode() {
        return this.b;
    }

    public HuaweiServicesRepairableException(int i, String str, Intent intent) {
        super(str, intent);
        this.b = i;
    }
}
