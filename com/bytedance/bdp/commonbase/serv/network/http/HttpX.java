package com.bytedance.bdp.commonbase.serv.network.http;

/* loaded from: classes35.dex */
public final class HttpX {
    public static final HttpX INSTANCE = new HttpX();
    public static final String METHOD_GET = "GET";
    public static final String METHOD_POST = "POST";
    public static final String METHOD_PUT = "PUT";
    public static final String METHOD_DELETE = "DELETE";
    public static final String METHOD_OPTIONS = "OPTIONS";

    public final String getMETHOD_DELETE() {
        return METHOD_DELETE;
    }

    public final String getMETHOD_GET() {
        return METHOD_GET;
    }

    public final String getMETHOD_OPTIONS() {
        return METHOD_OPTIONS;
    }

    public final String getMETHOD_POST() {
        return METHOD_POST;
    }

    public final String getMETHOD_PUT() {
        return METHOD_PUT;
    }
}
