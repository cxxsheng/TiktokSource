package org.nanohttpd.protocols.http.request;

/* loaded from: classes41.dex */
public enum Method {
    GET,
    PUT,
    POST,
    DELETE,
    HEAD,
    OPTIONS,
    TRACE,
    CONNECT,
    PATCH,
    PROPFIND,
    PROPPATCH,
    MKCOL,
    MOVE,
    COPY,
    LOCK,
    UNLOCK,
    NOTIFY,
    SUBSCRIBE;

    public static Method lookup(String str) {
        Method methodValueOf = null;
        if (str == null) {
            return null;
        }
        try {
            methodValueOf = valueOf(str);
            return methodValueOf;
        } catch (IllegalArgumentException unused) {
            return methodValueOf;
        }
    }
}
