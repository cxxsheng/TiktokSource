package com.bytedance.caijing.sdk.infra.base.api.hybridkit;

import android.app.Activity;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;

/* loaded from: classes5.dex */
public interface HybridKitPluginService extends ICJService {
    void onCloseCallNative(Activity activity, Map<String, ? extends Object> map, IXPayCallback iXPayCallback);

    void onDeviceInfoCallNative(Activity activity, Map<String, ? extends Object> map, IXPayCallback iXPayCallback);

    void onOpenCallNative(Activity activity, Map<String, ? extends Object> map, IXPayCallback iXPayCallback);

    void onRequestCallNative(Activity activity, Map<String, ? extends Object> map, IXPayCallback iXPayCallback);
}
