package com.bytedance.ies.xbridge.platform.lynx;

import X.C1516050pRg;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatform;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.Arguments;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxBridgeModule extends LynxModule {
    public static final C1516050pRg Companion = new Object() { // from class: X.0pRg
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBridgeModule(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxMethod
    public final void call(final String func, final ReadableMap params, final Callback callback, final XBridgeRegister xBridgeRegister) {
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(xBridgeRegister, "xBridgeRegister");
        if (TextUtils.isEmpty(func)) {
            LynxBridgeHook.INSTANCE.hookReturn(null);
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LynxBridgeModule_call");
        transmitHandler.post(new Runnable() { // from class: X.0pEa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    LynxPlatform lynxPlatform = (LynxPlatform) XBridge.INSTANCE.getPlatform(LynxPlatform.class);
                    if (lynxPlatform != null) {
                        String name = func;
                        C1516250pS0 c1516250pS0 = new C1516250pS0(params);
                        final Callback callback2 = callback;
                        XBridgeMethod.Callback callback3 = new XBridgeMethod.Callback() { // from class: X.0pEb
                            @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                            public final void invoke(Map<String, Object> data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                callback2.invoke(Arguments.makeNativeMap(data));
                            }
                        };
                        XBridgeRegister xBridgeRegister2 = xBridgeRegister;
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(xBridgeRegister2, "xBridgeRegister");
                        lynxPlatform.handle(name, c1516250pS0, callback3, xBridgeRegister2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xb.pla.ly.LynxBridgeModule$call$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        LynxBridgeHook.INSTANCE.hookReturn(null);
    }
}
