package com.lynx.jsbridge;

import X.AbstractRunnableC1907000zcF;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxIntersectionObserver;
import com.lynx.tasm.behavior.LynxIntersectionObserverManager;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public class LynxIntersectionObserverModule extends LynxContextModule {
    public LynxIntersectionObserverModule(LynxContext lynxContext) {
        super(lynxContext);
    }

    @LynxMethod
    public void disconnect(final int i) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxIntersectionObserverModule", "disconnect", "(I)V"}, Integer.valueOf(i))) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehn
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                LynxIntersectionObserver observerById = this.c.mLynxContext.getIntersectionObserverManager().getObserverById(i);
                if (observerById != null) {
                    observerById.disconnect();
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void relativeToScreen(final int i, final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxIntersectionObserverModule", "relativeToScreen", "(ILcom/lynx/react/bridge/ReadableMap;)V"}, Integer.valueOf(i), readableMap)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehl
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                LynxIntersectionObserver observerById = this.d.mLynxContext.getIntersectionObserverManager().getObserverById(i);
                if (observerById != null) {
                    observerById.relativeToScreen(readableMap);
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void relativeToViewport(final int i, final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxIntersectionObserverModule", "relativeToViewport", "(ILcom/lynx/react/bridge/ReadableMap;)V"}, Integer.valueOf(i), readableMap)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehk
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                LynxIntersectionObserver observerById = this.d.mLynxContext.getIntersectionObserverManager().getObserverById(i);
                if (observerById != null) {
                    observerById.relativeToViewport(readableMap);
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void createIntersectionObserver(final int i, final String str, final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxIntersectionObserverModule", "createIntersectionObserver", "(ILjava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)V"}, Integer.valueOf(i), str, readableMap)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehi
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                String str2;
                LynxIntersectionObserverManager intersectionObserverManager = this.e.mLynxContext.getIntersectionObserverManager();
                if (intersectionObserverManager.getObserverById(i) == null) {
                    if (!str.isEmpty()) {
                        str2 = str;
                    } else {
                        str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    intersectionObserverManager.addIntersectionObserver(new LynxIntersectionObserver(intersectionObserverManager, i, str2, readableMap));
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void observe(final int i, final String str, final int i2) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxIntersectionObserverModule", "observe", "(ILjava/lang/String;I)V"}, Integer.valueOf(i), str, Integer.valueOf(i2))) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehm
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() throws NumberFormatException {
                LynxIntersectionObserver observerById = this.e.mLynxContext.getIntersectionObserverManager().getObserverById(i);
                if (observerById != null) {
                    observerById.observe(str, i2);
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }

    @LynxMethod
    public void relativeTo(final int i, final String str, final ReadableMap readableMap) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxIntersectionObserverModule", "relativeTo", "(ILjava/lang/String;Lcom/lynx/react/bridge/ReadableMap;)V"}, Integer.valueOf(i), str, readableMap)) {
            return;
        }
        final LynxContext lynxContext = this.mLynxContext;
        UIThreadUtils.runOnUiThread(new AbstractRunnableC1907000zcF(lynxContext) { // from class: X.1Ehj
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1907000zcF
            public final void LIZ() {
                LynxIntersectionObserver observerById = this.e.mLynxContext.getIntersectionObserverManager().getObserverById(i);
                if (observerById != null) {
                    observerById.relativeTo(str, readableMap);
                }
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
