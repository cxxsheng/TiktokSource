package com.bytedance.sdk.xbridge.cn.registry.core;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IBDXContainerContext {
    String getContainerID();

    View getEngineView();

    JSEventDelegate getJsEventDelegate();

    String getNamespace();

    Activity getOwnerActivity();

    PlatformType getPlatformType();

    <T> T getService(Class<T> cls);

    void sendEvent(String str, Map<String, ? extends Object> map);
}
