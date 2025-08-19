package com.bytedance.vmsdk.inspector_new.server.http;

import com.bytedance.vmsdk.inspector_new.server.SocketLike;

/* loaded from: classes40.dex */
public interface HttpHandler {
    boolean handleRequest(SocketLike socketLike, LightHttpRequest lightHttpRequest, LightHttpResponse lightHttpResponse);
}
