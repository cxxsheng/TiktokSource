package com.bytedance.locallife.live.lynx.impl;

import X.InterfaceC1511230pJu;
import android.content.Context;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveLifeNativeModule extends LynxModule {
    public final Context context;

    public final Context getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLifeNativeModule(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @LynxMethod
    public final WritableMap callSync(String str, ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/live/lynx/impl/LiveLifeNativeModule", "callSync", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)Lcom/lynx/react/bridge/WritableMap;"}, str, readableMap)) {
            return new JavaOnlyMap();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
        if (readableMap != null) {
            hashMap = readableMap.toHashMap();
        } else {
            hashMap = null;
        }
        javaOnlyMap.putAll(interfaceC1511230pJu.LIZ(str, hashMap));
        lynxBridgeHook.hookReturn(javaOnlyMap);
        return javaOnlyMap;
    }

    @LynxMethod
    public final void call(String str, ReadableMap readableMap, Callback callback) {
        HashMap<String, Object> hashMap;
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/locallife/live/lynx/impl/LiveLifeNativeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, str, readableMap, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        InterfaceC1511230pJu interfaceC1511230pJu = (InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class);
        if (readableMap != null) {
            hashMap = readableMap.toHashMap();
        } else {
            hashMap = null;
        }
        interfaceC1511230pJu.LIZIZ(hashMap, str, new ALambdaS888S0100000_4(callback, 103));
        lynxBridgeHook.hookReturn(null);
    }
}
