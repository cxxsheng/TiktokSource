package com.lynx.jsbridge;

import android.content.Context;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.lynx.jsbridge.network.HttpRequest;
import com.lynx.jsbridge.network.HttpResponse;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.service.ILynxHttpService;
import com.lynx.tasm.service.LynxHttpRequestCallback;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes46.dex */
public class LynxFetchModule extends LynxModule {
    public LynxFetchModule(Context context) {
        super(context);
    }

    @LynxMethod
    public void fetch(ReadableMap readableMap, final Callback callback, Callback callback2) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/lynx/jsbridge/LynxFetchModule", "fetch", "(Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;Lcom/lynx/react/bridge/Callback;)V"}, readableMap, callback, callback2)) {
            return;
        }
        final String string = readableMap.getString("url", "");
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.LIZ = readableMap.getString("method", "");
        httpRequest.LIZIZ = string;
        readableMap.getString("origin", "");
        httpRequest.LIZLLL = (JavaOnlyMap) readableMap.getMap("headers", new JavaOnlyMap());
        httpRequest.LIZJ = readableMap.getByteArray("body", new byte[0]);
        httpRequest.LJ = (JavaOnlyMap) readableMap.getMap("lynxExtension", new JavaOnlyMap());
        ILynxHttpService iLynxHttpService = (ILynxHttpService) LynxServiceCenter.inst().getService(ILynxHttpService.class);
        if (iLynxHttpService == null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("message", "Lynx Http Service not registered");
            callback2.invoke(javaOnlyMap);
            lynxBridgeHook.hookReturn(null);
            return;
        }
        iLynxHttpService.request(httpRequest, new LynxHttpRequestCallback() { // from class: X.1Em5
            @Override // com.lynx.tasm.service.LynxHttpRequestCallback
            public final void invoke(HttpResponse httpResponse) {
                byte[] httpBody;
                Object httpHeaders;
                JavaOnlyMap javaOnlyMap2;
                JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
                javaOnlyMap3.put("url", string);
                if (httpResponse.getHttpBody() != null) {
                    httpBody = httpResponse.getHttpBody();
                } else {
                    httpBody = new byte[0];
                }
                javaOnlyMap3.put("body", httpBody);
                String statusText = "";
                if (httpResponse.getHttpHeaders() == null) {
                    httpHeaders = "";
                } else {
                    httpHeaders = httpResponse.getHttpHeaders();
                }
                javaOnlyMap3.put("headers", httpHeaders);
                javaOnlyMap3.put("status", Integer.valueOf(httpResponse.getStatusCode()));
                if (httpResponse.getStatusText() != null) {
                    statusText = httpResponse.getStatusText();
                }
                javaOnlyMap3.put("statusText", statusText);
                if (httpResponse.getCustomInfo() != null) {
                    javaOnlyMap2 = httpResponse.getCustomInfo();
                } else {
                    javaOnlyMap2 = new JavaOnlyMap();
                }
                javaOnlyMap3.put("lynxExtension", javaOnlyMap2);
                callback.invoke(javaOnlyMap3);
            }
        });
        lynxBridgeHook.hookReturn(null);
    }
}
