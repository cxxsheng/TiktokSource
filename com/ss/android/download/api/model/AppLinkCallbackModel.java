package com.ss.android.download.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class AppLinkCallbackModel {
    public final int appLinkScene;
    public final String deeplinkScheme;
    public final String packageName;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.appLinkScene), this.deeplinkScheme, this.packageName};
    }

    public final AppLinkCallbackModel copy(int i, String str, String str2) {
        return new AppLinkCallbackModel(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppLinkCallbackModel) {
            return CheckNpe.checkEqual(((AppLinkCallbackModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AppLinkCallbackModel:%s,%s,%s", getObjects());
    }

    public final int getAppLinkScene() {
        return this.appLinkScene;
    }

    public final String getDeeplinkScheme() {
        return this.deeplinkScheme;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public AppLinkCallbackModel(int i, String str, String str2) {
        this.appLinkScene = i;
        this.deeplinkScheme = str;
        this.packageName = str2;
    }
}
