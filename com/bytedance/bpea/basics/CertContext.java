package com.bytedance.bpea.basics;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CertContext {
    public int apiId;
    public Cert cert;
    public String domain;
    public Integer entryCategory;
    public String[] entryDataTypes;
    public String entryToken;
    public final Map<String, Object> extraInfo;

    public final int getApiId() {
        return this.apiId;
    }

    public final Cert getCert() {
        return this.cert;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final Integer getEntryCategory() {
        return this.entryCategory;
    }

    public final String[] getEntryDataTypes() {
        return this.entryDataTypes;
    }

    public final String getEntryToken() {
        return this.entryToken;
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder("CertContext(cert=");
        sb.append(this.cert);
        sb.append(", entryToken=");
        sb.append(this.entryToken);
        sb.append(", api_id=");
        sb.append(this.apiId);
        sb.append(", entryDataTypes=");
        String[] strArr = this.entryDataTypes;
        if (strArr != null) {
            string = Arrays.toString(strArr);
            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", entryCategory=");
        sb.append(this.entryCategory);
        sb.append(", entryExtraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return sb.toString();
    }

    public final void setApiId(int i) {
        this.apiId = i;
    }

    public final void setCert(Cert cert) {
        this.cert = cert;
    }

    public final void setDomain(String str) {
        this.domain = str;
    }

    public final void setEntryCategory(Integer num) {
        this.entryCategory = num;
    }

    public final void setEntryDataTypes(String[] strArr) {
        this.entryDataTypes = strArr;
    }

    public final void setEntryToken(String str) {
        this.entryToken = str;
    }

    public final Object getExtraInfo(String str) {
        return this.extraInfo.get(str);
    }

    public final void addExtraInfo(String str, Object obj) {
        this.extraInfo.put(str, obj);
    }

    public CertContext(Cert cert, String str, String[] strArr, Integer num, String str2) {
        this.apiId = -1;
        this.extraInfo = new LinkedHashMap();
        this.cert = cert;
        this.entryToken = str;
        this.entryDataTypes = strArr;
        this.entryCategory = num;
        this.domain = str2;
    }

    public CertContext(Cert cert, String str, String[] strArr, Integer num, String str2, int i) {
        this.apiId = -1;
        this.extraInfo = new LinkedHashMap();
        this.cert = cert;
        this.entryToken = str;
        this.apiId = i;
        this.entryDataTypes = strArr;
        this.entryCategory = num;
        this.domain = str2;
    }

    public CertContext(Cert cert, String str, int i, String[] strArr, Integer num, String str2) {
        this.apiId = -1;
        this.extraInfo = new LinkedHashMap();
        this.cert = cert;
        this.entryToken = str;
        this.apiId = i;
        this.entryDataTypes = strArr;
        this.entryCategory = num;
        this.domain = str2;
    }
}
