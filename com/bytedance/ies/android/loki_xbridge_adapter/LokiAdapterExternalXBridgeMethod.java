package com.bytedance.ies.android.loki_xbridge_adapter;

import X.C1520970pZc;
import X.C1520980pZd;
import X.InterfaceC1519340pWz;
import X.InterfaceC1520890pZU;
import X.InterfaceC1520900pZV;
import X.InterfaceC1565110qio;
import X.InterfaceC21510018zv;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.lynx.react.bridge.WritableMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiAdapterExternalXBridgeMethod implements InterfaceC1519340pWz {
    public Object LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public final Context LIZLLL;
    public final InterfaceC1520890pZU LJ;

    @Override // X.InterfaceC1519340pWz
    public final void destroy() {
    }

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZ(Object obj) {
        this.LJ.LIZ(obj);
        this.LIZ = obj;
    }

    public LokiAdapterExternalXBridgeMethod(String name, Context context, InterfaceC1520890pZU methodFinder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(methodFinder, "methodFinder");
        this.LIZJ = name;
        this.LIZLLL = context;
        this.LJ = methodFinder;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(126));
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, final InterfaceC1565110qio iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Object obj = this.LIZ;
        if (!(obj instanceof InterfaceC1520900pZV)) {
            obj = null;
        }
        InterfaceC1520900pZV interfaceC1520900pZV = (InterfaceC1520900pZV) obj;
        if (interfaceC1520900pZV != null) {
            interfaceC1520900pZV.LIZ(component);
        }
        IDLXBridgeMethod iDLXBridgeMethodLIZIZ = this.LJ.LIZIZ(this.LIZJ);
        if (iDLXBridgeMethodLIZIZ != null) {
            LynxConvertUtils.INSTANCE.getClass();
            WritableMap writableMapLJIIJJI = LynxConvertUtils.LJIIJJI(params);
            C1520980pZd c1520980pZd = new C1520980pZd(this, component, writableMapLJIIJJI);
            final C1520970pZc c1520970pZc = c1520980pZd.LIZ;
            if (c1520970pZc != null) {
                ((BaseBridgeHandler) this.LIZIZ.getValue()).LIZLLL(c1520980pZd.LIZ, writableMapLJIIJJI, iDLXBridgeMethodLIZIZ, c1520980pZd, new BridgeResultCallback<Object>(c1520970pZc) { // from class: X.0pF2
                    public Object LIZJ;

                    @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
                    public final void dispatchPlatformInvoke(Object data) {
                        Object obj2;
                        int iIntValue;
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZJ = data;
                        Object obj3 = null;
                        if (!(data instanceof Map)) {
                            obj2 = null;
                        } else {
                            obj2 = data;
                        }
                        Map map = (Map) obj2;
                        if (map != null) {
                            try {
                                Object obj4 = map.get("code");
                                if (!(obj4 instanceof Integer)) {
                                    obj4 = null;
                                }
                                Integer num = (Integer) obj4;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 1;
                                }
                                Object obj5 = map.get("msg");
                                if (obj5 instanceof String) {
                                    obj3 = obj5;
                                }
                                String str = (String) obj3;
                                if (str == null) {
                                    str = "";
                                }
                                if (1 == iIntValue) {
                                    iReturn.onRawSuccess(new JSONObject((Map) data));
                                } else {
                                    iReturn.onFailed(iIntValue, str);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_xbridge_adapter.LokiAdapterExternalXBridgeMethod$handle$callback$1", "dispatchPlatformInvoke", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                });
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<kotlin.Any>");
        }
    }
}
