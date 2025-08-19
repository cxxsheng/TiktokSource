package com.bytedance.ies.xbridge;

import X.C1479670oV0;
import X.InterfaceC1426230n6o;
import X.InterfaceC1505270pAI;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class XBridgePlatform {
    public abstract XReadableMap createXReadableMap(Map<String, ? extends Object> map);

    public abstract XBridgePlatformType getType();

    public final void handle(String name, XReadableMap params, XBridgeMethod.Callback callback, XBridgeRegister xBridgeRegister) {
        XBridgeMethod xBridgeMethodProvideMethod;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(xBridgeRegister, "xBridgeRegister");
        xBridgeRegister.getClass();
        C1479670oV0 c1479670oV0LIZIZ = xBridgeRegister.LIZIZ();
        c1479670oV0LIZIZ.getClass();
        InterfaceC1426230n6o interfaceC1426230n6o = (InterfaceC1426230n6o) ((LinkedHashMap) c1479670oV0LIZIZ.LIZ).get(name);
        if (interfaceC1426230n6o != null && (xBridgeMethodProvideMethod = interfaceC1426230n6o.provideMethod()) != null) {
            xBridgeMethodProvideMethod.handle(params, callback, getType());
        }
    }

    public final void idlHandle(String name, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback, XBridgeRegister xBridgeRegister) {
        IDLXBridgeMethod iDLXBridgeMethodProvideMethod;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(xBridgeRegister, "xBridgeRegister");
        xBridgeRegister.getClass();
        C1479670oV0 c1479670oV0LIZIZ = xBridgeRegister.LIZIZ();
        c1479670oV0LIZIZ.getClass();
        InterfaceC1505270pAI interfaceC1505270pAI = (InterfaceC1505270pAI) ((LinkedHashMap) c1479670oV0LIZIZ.LIZIZ).get(name);
        if (interfaceC1505270pAI != null && (iDLXBridgeMethodProvideMethod = interfaceC1505270pAI.provideMethod()) != null) {
            iDLXBridgeMethodProvideMethod.realHandle(params, callback, getType());
        }
    }
}
