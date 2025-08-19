package com.bytedance.ies.android.loki.ability.method.net;

import X.C1564120qhD;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import kotlin.jvm.JvmStatic;

/* loaded from: classes26.dex */
public enum RequestMethodType {
    GET(FetchV3Method.METHOD_GET),
    POST("POST"),
    PUT("put"),
    DELETE("delete"),
    UNSUPPORTED("unsupported");

    public static final C1564120qhD Companion = new C1564120qhD();
    public final String method;

    @JvmStatic
    public static final RequestMethodType getRequestTypeByName(String str) {
        Companion.getClass();
        return C1564120qhD.LIZ(str);
    }

    public final String getMethod() {
        return this.method;
    }

    RequestMethodType(String str) {
        this.method = str;
    }
}
