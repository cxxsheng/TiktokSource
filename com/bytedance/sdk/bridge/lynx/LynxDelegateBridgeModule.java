package com.bytedance.sdk.bridge.lynx;

import X.C1516060pRh;
import com.lynx.jsbridge.LynxContextModule;
import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes26.dex */
public final class LynxDelegateBridgeModule extends LynxContextModule {
    public static final C1516060pRh Companion = new Object() { // from class: X.0pRh
    };
    public final LynxContext context;
    public final Object obj;

    public final LynxContext getContext() {
        return this.context;
    }

    public final Object getObj() {
        return this.obj;
    }

    public LynxDelegateBridgeModule(LynxContext lynxContext) {
        this(lynxContext, null);
    }

    public LynxDelegateBridgeModule(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.context = lynxContext;
        this.obj = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    @com.lynx.jsbridge.LynxMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void call(java.lang.String r11, com.lynx.react.bridge.ReadableMap r12, com.lynx.react.bridge.Callback r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.bridge.lynx.LynxDelegateBridgeModule.call(java.lang.String, com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
    }
}
