package com.google.protobuf;

/* loaded from: classes2.dex */
public class ServiceException extends Exception {
    public static final long serialVersionUID = -1219262335729891920L;

    public ServiceException(Throwable th) {
        super(th);
    }

    public ServiceException(String str) {
        super(str);
    }

    public ServiceException(String str, Throwable th) {
        super(str, th);
    }
}
