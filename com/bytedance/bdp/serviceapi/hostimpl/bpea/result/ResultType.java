package com.bytedance.bdp.serviceapi.hostimpl.bpea.result;

/* loaded from: classes30.dex */
public enum ResultType {
    OK("operate success"),
    ERROR_BPEA_CERT_INVALID("bpea cert is invalid");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    ResultType(String str) {
        this.desc = str;
    }
}
