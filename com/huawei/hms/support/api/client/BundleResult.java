package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* loaded from: classes3.dex */
public class BundleResult {
    public int a;
    public Bundle b;

    public int getResultCode() {
        return this.a;
    }

    public Bundle getRspBody() {
        return this.b;
    }

    public void setResultCode(int i) {
        this.a = i;
    }

    public void setRspBody(Bundle bundle) {
        this.b = bundle;
    }

    public BundleResult(int i, Bundle bundle) {
        this.a = i;
        this.b = bundle;
    }
}
