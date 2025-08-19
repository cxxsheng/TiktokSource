package com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge;

import com.bytedance.vmsdk.jsbridge.utils.JavaScriptObject;
import com.bytedance.vmsdk.registry.JavaScriptModule;

@JavaScriptObject(name = "CreativeNative2JSModule")
/* loaded from: classes39.dex */
public interface CreativeNative2JSModule extends JavaScriptModule {
    String invokeAlgorithm(String str);

    void main();
}
