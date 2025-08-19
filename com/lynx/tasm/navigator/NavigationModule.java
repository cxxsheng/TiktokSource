package com.lynx.tasm.navigator;

import android.content.Context;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class NavigationModule extends LynxModule {
    public static String NAME = "NavigationModule";

    @LynxMethod
    public String getString() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/tasm/navigator/NavigationModule", "getString", "()Ljava/lang/String;"}, new Object[0])) {
            return "";
        }
        String str = NAME;
        lynxBridgeHook.hookReturn(str);
        return str;
    }

    @LynxMethod
    public void goBack() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/tasm/navigator/NavigationModule", "goBack", "()V"}, new Object[0])) {
            return;
        }
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.navigator.NavigationModule.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxNavigator.inst().goBack();
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    public NavigationModule(Context context) {
        super(context);
    }

    @LynxMethod
    public void registerRoute(final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/tasm/navigator/NavigationModule", "registerRoute", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, readableMap)) {
            return;
        }
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.navigator.NavigationModule.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxNavigator.inst().registerRoute(readableMap);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    public NavigationModule(Context context, Object obj) {
        super(context, obj);
    }

    @LynxMethod
    public void navigateTo(final String str, final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/tasm/navigator/NavigationModule", "navigateTo", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)V"}, str, readableMap)) {
            return;
        }
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.navigator.NavigationModule.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HashMap<String, Object> map = new HashMap<>();
                ReadableMap readableMap2 = readableMap;
                if (readableMap2 != null) {
                    map = readableMap2.asHashMap();
                }
                LynxNavigator.inst().navigate(str, map);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void replace(final String str, final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/tasm/navigator/NavigationModule", "replace", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)V"}, str, readableMap)) {
            return;
        }
        UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.navigator.NavigationModule.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                HashMap<String, Object> map = new HashMap<>();
                ReadableMap readableMap2 = readableMap;
                if (readableMap2 != null) {
                    map = readableMap2.asHashMap();
                }
                LynxNavigator.inst().replace(str, map);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
