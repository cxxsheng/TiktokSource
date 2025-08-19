package com.hihonor.push.sdk.bean;

import O.O;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class RemoteServiceBean {
    public String packageAction;
    public String packageName;
    public String packageServiceName;
    public String packageSignature;

    public String getPackageAction() {
        return this.packageAction;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getPackageServiceName() {
        return this.packageServiceName;
    }

    public String getPackageSignature() {
        return this.packageSignature;
    }

    public boolean checkServiceInfo() {
        if ((!TextUtils.isEmpty(this.packageServiceName) || !TextUtils.isEmpty(this.packageAction)) && !TextUtils.isEmpty(this.packageName)) {
            return true;
        }
        return false;
    }

    public String toString() {
        new StringBuilder();
        return O.C(this.packageName, "|", this.packageAction, "|", this.packageServiceName);
    }

    public void setPackageAction(String str) {
        this.packageAction = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setPackageServiceName(String str) {
        this.packageServiceName = str;
    }

    public void setPackageSignature(String str) {
        this.packageSignature = str;
    }
}
