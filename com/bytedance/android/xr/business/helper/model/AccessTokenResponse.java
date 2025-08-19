package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AccessTokenResponse {
    public final int code;
    public final String expire;
    public final String msg;
    public final String tenant_access_token;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.code), this.msg, this.tenant_access_token, this.expire};
    }

    public final AccessTokenResponse copy(int i, String msg, String tenant_access_token, String expire) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tenant_access_token, "tenant_access_token");
        Intrinsics.checkNotNullParameter(expire, "expire");
        return new AccessTokenResponse(i, msg, tenant_access_token, expire);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AccessTokenResponse) {
            return CheckNpe.checkEqual(((AccessTokenResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AccessTokenResponse:%s,%s,%s,%s", getObjects());
    }

    public final int getCode() {
        return this.code;
    }

    public final String getExpire() {
        return this.expire;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getTenant_access_token() {
        return this.tenant_access_token;
    }

    public AccessTokenResponse(int i, String msg, String tenant_access_token, String expire) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tenant_access_token, "tenant_access_token");
        Intrinsics.checkNotNullParameter(expire, "expire");
        this.code = i;
        this.msg = msg;
        this.tenant_access_token = tenant_access_token;
        this.expire = expire;
    }
}
