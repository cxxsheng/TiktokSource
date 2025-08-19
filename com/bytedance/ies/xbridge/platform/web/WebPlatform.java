package com.bytedance.ies.xbridge.platform.web;

import X.C1506250pBs;
import X.C1507420pDl;
import X.InterfaceC1426230n6o;
import X.InterfaceC1506200pBn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.ISupportJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatform;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.exception.IllegalInputParamException;
import com.bytedance.ies.xbridge.exception.IllegalOperationException;
import com.bytedance.ies.xbridge.exception.IllegalOutputParamException;
import com.bytedance.ies.xbridge.platform.web.WebPlatform;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class WebPlatform extends XBridgePlatform {
    public final XBridgePlatformType type = XBridgePlatformType.WEB;

    @Override // com.bytedance.ies.xbridge.XBridgePlatform
    public XBridgePlatformType getType() {
        return this.type;
    }

    @Override // com.bytedance.ies.xbridge.XBridgePlatform
    public XReadableMap createXReadableMap(Map<String, ? extends Object> map) {
        if (map == null) {
            return null;
        }
        Utils.INSTANCE.getClass();
        return new C1507420pDl(Utils.LIZLLL(map));
    }

    public final void adapt(final InterfaceC1506200pBn h5JsBridge, final XBridgeRegister xBridgeRegister) {
        Intrinsics.checkNotNullParameter(h5JsBridge, "h5JsBridge");
        Intrinsics.checkNotNullParameter(xBridgeRegister, "xBridgeRegister");
        Iterator<Map.Entry<String, InterfaceC1426230n6o>> it = xBridgeRegister.LIZ().entrySet().iterator();
        while (it.hasNext()) {
            ((C1506250pBs) h5JsBridge).LIZ.registerJavaMethod(it.next().getKey(), new ISupportJavaMethod() { // from class: X.0pBp
                public final Map<String, Object> a = new LinkedHashMap();

                @Override // com.bytedance.ies.web.jsbridge.ISupportJavaMethod
                public final Map<String, Object> getMetaInfo() {
                    return this.a;
                }

                @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                public final void call(final JsMsg msg, JSONObject data) throws JSONException {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.a.put("bridge_type", "WEB_BRIDGE");
                    JSONObject jSONObject = msg.params;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("func", msg.func);
                    msg.needCallback = false;
                    WebPlatform webPlatform = this.b;
                    String str = msg.func;
                    Intrinsics.checkNotNullExpressionValue(str, "msg.func");
                    C1507420pDl c1507420pDl = new C1507420pDl(jSONObject);
                    final InterfaceC1506200pBn interfaceC1506200pBn = h5JsBridge;
                    webPlatform.handle(str, c1507420pDl, new XBridgeMethod.Callback() { // from class: X.0pBr
                        @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                        public final void invoke(Map<String, Object> data2) throws JSONException {
                            Intrinsics.checkNotNullParameter(data2, "data");
                            InterfaceC1506200pBn interfaceC1506200pBn2 = interfaceC1506200pBn;
                            ((C1506250pBs) interfaceC1506200pBn2).LIZ.invokeJsCallback(msg.callback_id, new JSONObject(data2));
                        }
                    }, xBridgeRegister);
                }
            });
        }
        for (final Map.Entry entry : MapsKt__MapsKt.toMap(xBridgeRegister.LIZIZ().LIZIZ).entrySet()) {
            ((C1506250pBs) h5JsBridge).LIZ.registerJavaMethod((String) entry.getKey(), new ISupportJavaMethod() { // from class: X.0pBl
                public final Map<String, Object> a = new LinkedHashMap();
                public final String b = "IDL_XBRIDGE";

                @Override // com.bytedance.ies.web.jsbridge.ISupportJavaMethod
                public final Map<String, Object> getMetaInfo() {
                    Map<String, Object> map = this.a;
                    map.put("bridge_type", this.b);
                    return map;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                public final void call(final JsMsg msg, JSONObject data) throws JSONException {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.a.put("bridge_type", this.b);
                    JSONObject jSONObject = msg.params;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("func", msg.func);
                    msg.needCallback = false;
                    try {
                        Map<String, ? extends Object> mapTransformPlatformDataToMap = new WebPlatformDataProcessor().transformPlatformDataToMap(jSONObject, entry.getValue().provideMethod().getClass());
                        if (mapTransformPlatformDataToMap == null) {
                            this.callback(0, "Web Platform convert fail.", h5JsBridge, msg);
                            return;
                        }
                        WebPlatform webPlatform = this;
                        String str = msg.func;
                        Intrinsics.checkNotNullExpressionValue(str, "msg.func");
                        final InterfaceC1506200pBn interfaceC1506200pBn = h5JsBridge;
                        webPlatform.idlHandle(str, mapTransformPlatformDataToMap, new IDLXBridgeMethod.Callback() { // from class: X.0pBq
                            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.Callback
                            public final void invoke(Map<String, ? extends Object> data2) throws JSONException {
                                Intrinsics.checkNotNullParameter(data2, "data");
                                InterfaceC1506200pBn interfaceC1506200pBn2 = interfaceC1506200pBn;
                                ((C1506250pBs) interfaceC1506200pBn2).LIZ.invokeJsCallback(msg.callback_id, new JSONObject(data2));
                            }
                        }, xBridgeRegister);
                    } catch (IllegalInputParamException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.pla.web.WebPlatform$adapt$2$1", "cal", "com/bytedance/ies/xbridge/exception/IllegalInputParamException", ProfileManager.VERSION);
                        this.callback(-3, e.toString(), h5JsBridge, msg);
                    } catch (IllegalOperationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.xb.pla.web.WebPlatform$adapt$2$1", "cal", "com/bytedance/ies/xbridge/exception/IllegalOperationException", ProfileManager.VERSION);
                        this.callback(0, e2.toString(), h5JsBridge, msg);
                    } catch (IllegalOutputParamException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ie.xb.pla.web.WebPlatform$adapt$2$1", "cal", "com/bytedance/ies/xbridge/exception/IllegalOutputParamException", ProfileManager.VERSION);
                        this.callback(-5, e3.toString(), h5JsBridge, msg);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xb.pla.web.WebPlatform$adapt$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        this.callback(0, th.toString(), h5JsBridge, msg);
                    }
                }
            });
        }
    }

    public final void sendEvent(IESJsBridge jsBridge, String eventName, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        jsBridge.sendJsEvent(eventName, params);
    }

    public final void callback(int i, String str, InterfaceC1506200pBn interfaceC1506200pBn, JsMsg jsMsg) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("msg", str);
        ((C1506250pBs) interfaceC1506200pBn).LIZ.invokeJsCallback(jsMsg.callback_id, jSONObject);
    }
}
