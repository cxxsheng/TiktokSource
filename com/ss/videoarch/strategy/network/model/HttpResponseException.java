package com.ss.videoarch.strategy.network.model;

import java.io.IOException;

/* loaded from: classes3.dex */
public class HttpResponseException extends IOException {
    public final int statusCode;

    public HttpResponseException(int i) {
        this.statusCode = i;
    }
}
