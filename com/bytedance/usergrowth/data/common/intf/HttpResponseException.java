package com.bytedance.usergrowth.data.common.intf;

import java.io.IOException;

/* loaded from: classes.dex */
public class HttpResponseException extends IOException {
    public static final long serialVersionUID = -7186627969477257933L;
    public final int statusCode;

    public int getStatusCode() {
        return this.statusCode;
    }

    public HttpResponseException(int i, String str) {
        super(str);
        this.statusCode = i;
    }
}
