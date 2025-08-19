package com.lynx.jsbridge.network;

import com.lynx.react.bridge.JavaOnlyMap;

/* loaded from: classes46.dex */
public class HttpRequest {
    public byte[] LIZJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public JavaOnlyMap LIZLLL = new JavaOnlyMap();
    public JavaOnlyMap LJ = new JavaOnlyMap();

    public static HttpRequest CreateHttpRequest(String str, String str2, String str3, byte[] bArr, JavaOnlyMap javaOnlyMap, JavaOnlyMap javaOnlyMap2) {
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.LIZ = str;
        httpRequest.LIZIZ = str2;
        httpRequest.LIZJ = bArr;
        httpRequest.LIZLLL = javaOnlyMap;
        httpRequest.LJ = javaOnlyMap2;
        return httpRequest;
    }
}
