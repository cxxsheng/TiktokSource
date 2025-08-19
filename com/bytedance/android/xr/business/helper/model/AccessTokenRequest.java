package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AccessTokenRequest {
    public final String app_id;
    public final String app_secret;

    private Object[] getObjects() {
        return new Object[]{this.app_id, this.app_secret};
    }

    public final AccessTokenRequest copy(String app_id, String app_secret) {
        Intrinsics.checkNotNullParameter(app_id, "app_id");
        Intrinsics.checkNotNullParameter(app_secret, "app_secret");
        return new AccessTokenRequest(app_id, app_secret);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AccessTokenRequest) {
            return CheckNpe.checkEqual(((AccessTokenRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AccessTokenRequest:%s,%s", getObjects());
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final String getApp_secret() {
        return this.app_secret;
    }

    public AccessTokenRequest(String app_id, String app_secret) {
        Intrinsics.checkNotNullParameter(app_id, "app_id");
        Intrinsics.checkNotNullParameter(app_secret, "app_secret");
        this.app_id = app_id;
        this.app_secret = app_secret;
    }
}
