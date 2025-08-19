package com.bytedance.oscar.spear.exception;

/* loaded from: classes14.dex */
public class SpearException extends RuntimeException {
    public final String serviceName;

    public SpearException(String str, String str2) {
        super(str2);
        this.serviceName = str;
    }

    public SpearException(String str, String str2, Throwable th) {
        super(str2, th);
        this.serviceName = str;
    }
}
