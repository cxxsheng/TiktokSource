package com.bytedance.helios.statichook.api;

import java.util.Map;

/* loaded from: classes8.dex */
public class ExtraInfo {
    public Map<String, Object> extra;
    public int hashTokenValue;
    public boolean isReflection;
    public Object obj;
    public String parameterSignature;
    public String proxyCallerToken;
    public int psm;

    public Map<String, Object> getExtra() {
        return this.extra;
    }

    public String getParameterSignature() {
        return this.parameterSignature;
    }

    public boolean isReflection() {
        return this.isReflection;
    }

    public void setHashTokenValue(int i) {
        this.hashTokenValue = i;
    }

    public ExtraInfo(boolean z) {
        this.isReflection = z;
    }

    public ExtraInfo(boolean z, String str) {
        this.isReflection = z;
        this.parameterSignature = str;
    }

    public ExtraInfo(boolean z, String str, Map<String, Object> map) {
        this.isReflection = z;
        this.parameterSignature = str;
        this.extra = map;
    }

    public ExtraInfo(boolean z, String str, int i) {
        this.isReflection = z;
        this.parameterSignature = str;
        this.hashTokenValue = i;
    }

    public ExtraInfo(boolean z, String str, String str2) {
        this.isReflection = z;
        this.parameterSignature = str;
        this.proxyCallerToken = str2;
    }

    public ExtraInfo(boolean z, String str, String str2, int i) {
        this.isReflection = z;
        this.parameterSignature = str;
        this.proxyCallerToken = str2;
        this.hashTokenValue = i;
    }
}
