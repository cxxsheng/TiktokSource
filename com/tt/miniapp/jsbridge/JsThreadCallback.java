package com.tt.miniapp.jsbridge;

import com.he.jsbinding.JsEngine;

/* loaded from: classes4.dex */
public interface JsThreadCallback {
    void cleanup();

    void createJsEngineFailed(Throwable th);

    void setup(JsEngine jsEngine);
}
