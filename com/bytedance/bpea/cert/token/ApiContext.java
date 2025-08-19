package com.bytedance.bpea.cert.token;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class ApiContext {
    public final String apiName;
    public final String apiType;
    public final String module;
    public final String namespace;
    public final String session;
    public long startTime = -1;
    public long endTime = Long.MAX_VALUE;

    private Object[] getObjects() {
        return new Object[]{this.apiName, this.namespace, this.module, this.session, this.apiType};
    }

    public final ApiContext copy(String str, String str2, String str3, String str4, String str5) {
        return new ApiContext(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ApiContext) {
            return CheckNpe.checkEqual(((ApiContext) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ApiContext:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getApiName() {
        return this.apiName;
    }

    public final String getApiType() {
        return this.apiType;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getModule() {
        return this.module;
    }

    public final String getNamespace() {
        return this.namespace;
    }

    public final String getSession() {
        return this.session;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void onApiEnd() {
        this.endTime = System.currentTimeMillis();
    }

    public final void onApiStart() {
        this.startTime = System.currentTimeMillis();
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final boolean nameMatch(ApiContext apiContext) {
        if (!TextUtils.isEmpty(this.apiName) && TextUtils.equals(this.apiName, apiContext.apiName)) {
            String str = this.namespace;
            if (TextUtils.equals(str, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean sessionMatch(ApiContext apiContext) {
        if (!TextUtils.isEmpty(this.session) && TextUtils.equals(this.session, apiContext.session)) {
            return true;
        }
        return false;
    }

    public final boolean fullMatch(ApiContext apiContext) {
        if (TextUtils.equals(this.apiName, apiContext.apiName) && TextUtils.equals(this.namespace, apiContext.namespace) && TextUtils.equals(this.module, apiContext.module) && TextUtils.equals(this.session, apiContext.session) && TextUtils.equals(this.apiType, apiContext.apiType)) {
            return true;
        }
        return false;
    }

    public ApiContext(String str, String str2, String str3, String str4, String str5) {
        this.apiName = str;
        this.namespace = str2;
        this.module = str3;
        this.session = str4;
        this.apiType = str5;
    }
}
