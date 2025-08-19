package com.lynx.jsbridge;

import X.AbstractRunnableC1907000zcF;
import android.os.Build;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes46.dex */
public class LynxAccessibilityModule extends LynxContextModule {
    public LynxAccessibilityModule(LynxContext lynxContext) {
        super(lynxContext);
    }

    public void registerMutationStyleInner(ReadableMap readableMap, JavaOnlyMap javaOnlyMap) {
        if (this.mLynxContext.getLynxAccessibilityWrapper() == null) {
            javaOnlyMap.putString("msg", "Fail: init accessibility env error with a11y wrapper is null");
        } else {
            this.mLynxContext.getLynxAccessibilityWrapper().registerMutationStyleInner(readableMap, javaOnlyMap);
        }
    }

    @LynxMethod
    public void accessibilityAnnounce(final ReadableMap readableMap, final Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxAccessibilityModule", "accessibilityAnnounce", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehr
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                this.d.accessibilityAnnounceInner(readableMap, javaOnlyMap);
                callback.invoke(javaOnlyMap);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void registerMutationStyle(final ReadableMap readableMap, final Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxAccessibilityModule", "registerMutationStyle", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehq
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                this.d.registerMutationStyleInner(readableMap, javaOnlyMap);
                callback.invoke(javaOnlyMap);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    public void accessibilityAnnounceInner(ReadableMap readableMap, JavaOnlyMap javaOnlyMap) {
        String string;
        if (readableMap != null) {
            string = readableMap.getString(MiPushMessage.KEY_CONTENT);
        } else {
            string = null;
        }
        if (string != null) {
            LynxContext lynxContext = this.mLynxContext;
            if (lynxContext != null && lynxContext.getLynxView() != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.mLynxContext.getLynxView().setAccessibilityPaneTitle(string);
                } else {
                    this.mLynxContext.getLynxView().announceForAccessibility(string);
                }
                javaOnlyMap.putString("msg", "Success");
                return;
            }
            javaOnlyMap.putString("msg", "Error: LynxView missing");
            return;
        }
        javaOnlyMap.putString("msg", "Params error: no content found");
    }
}
