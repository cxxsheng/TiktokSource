package com.lynx.jsbridge;

import X.AbstractRunnableC1907000zcF;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.jsbridge.LynxUIMethodModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes32.dex */
public class LynxUIMethodModule extends LynxContextModule {
    public LynxUIMethodModule(LynxContext lynxContext) {
        super(lynxContext);
    }

    public static Callback wrapCallback(final Callback callback) {
        return new Callback() { // from class: X.0Uaz
            @Override // com.lynx.react.bridge.Callback
            public final void invoke(Object... objArr) {
                if (callback == null) {
                    return;
                }
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                javaOnlyMap.putInt("code", ((Integer) objArr[0]).intValue());
                if (objArr.length > 1) {
                    javaOnlyMap.put("data", objArr[1]);
                }
                callback.invoke(javaOnlyMap);
            }
        };
    }

    @LynxMethod
    public void invokeUIMethod(final String str, final ReadableArray readableArray, final String str2, final ReadableMap readableMap, final Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxUIMethodModule", "invokeUIMethod", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableArray;Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, str, readableArray, str2, readableMap, callback)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.0zcE
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                String str3;
                if (!str.isEmpty()) {
                    str3 = str;
                } else {
                    str3 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                this.g.mLynxContext.invokeUIMethod(str3, readableArray, str2, readableMap, LynxUIMethodModule.wrapCallback(callback));
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
