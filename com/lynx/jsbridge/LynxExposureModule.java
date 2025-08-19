package com.lynx.jsbridge;

import X.AbstractRunnableC1907000zcF;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.UIExposure;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public class LynxExposureModule extends LynxContextModule {
    @LynxMethod
    public void resumeExposure() {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxExposureModule", "resumeExposure", "()V"}, new Object[0])) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehs
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                UIExposure exposure = this.b.mLynxContext.getExposure();
                if (exposure != null) {
                    exposure.resumeExposure();
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    public LynxExposureModule(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxMethod
    public void setObserverFrameRate(final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxExposureModule", "setObserverFrameRate", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, readableMap)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehp
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                UIExposure exposure = this.c.mLynxContext.getExposure();
                if (exposure != null) {
                    exposure.setObserverFrameRate(readableMap);
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void stopExposure(final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxExposureModule", "stopExposure", "(Lcom/lynx/react/bridge/ReadableMap;)V"}, readableMap)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Eho
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                UIExposure exposure = this.c.mLynxContext.getExposure();
                if (exposure != null) {
                    exposure.stopExposure(readableMap.asHashMap());
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
