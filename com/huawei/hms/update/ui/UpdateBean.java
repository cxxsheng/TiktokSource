package com.huawei.hms.update.ui;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class UpdateBean implements Serializable {
    public boolean a;
    public String b;
    public ArrayList c;
    public boolean d = true;

    public static <T> T a(T t2) {
        return t2;
    }

    public void setClientAppId(String str) {
    }

    public void setClientPackageName(String str) {
    }

    public void setClientVersionCode(int i) {
    }

    public void setHmsOrApkUpgrade(boolean z) {
    }

    public boolean getResolutionInstallHMS() {
        return this.a;
    }

    public String getClientAppName() {
        String str = this.b;
        a(str);
        return str;
    }

    public ArrayList getTypeList() {
        ArrayList arrayList = this.c;
        a(arrayList);
        return arrayList;
    }

    public boolean isNeedConfirm() {
        Boolean boolValueOf = Boolean.valueOf(this.d);
        a(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public void setClientAppName(String str) {
        this.b = str;
    }

    public void setNeedConfirm(boolean z) {
        this.d = z;
    }

    public void setResolutionInstallHMS(boolean z) {
        this.a = z;
    }

    public void setTypeList(ArrayList arrayList) {
        this.c = arrayList;
    }
}
