package com.bytedance.vmsdk.inspector_new.server.websocket;

import java.io.IOException;

/* loaded from: classes40.dex */
public interface WriteCallback {
    void onFailure(IOException iOException);

    void onSuccess();
}
