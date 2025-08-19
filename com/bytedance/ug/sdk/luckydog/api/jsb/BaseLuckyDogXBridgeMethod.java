package com.bytedance.ug.sdk.luckydog.api.jsb;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;

/* loaded from: classes19.dex */
public abstract class BaseLuckyDogXBridgeMethod extends XCoreBridgeMethod implements StatefulMethod {
    public abstract void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType);

    public final Activity getCurActivity() {
        Context context = (Context) provideContext(Context.class);
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return LifecycleSDK.getTopActivity();
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        if (LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle ");
            sb.append(getName());
            LuckyDogLogger.d("LuckycatXBridge", StringBuilderCache.release(sb));
        }
        handle(xReadableMap, new LuckyDogXBridgeCallbackProxy(callback), xBridgePlatformType);
    }
}
