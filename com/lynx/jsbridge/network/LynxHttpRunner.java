package com.lynx.jsbridge.network;

import com.lynx.jsbridge.network.HttpResponse;
import com.lynx.react.bridge.Callback;
import com.lynx.tasm.service.ILynxHttpService;
import com.lynx.tasm.service.LynxHttpRequestCallback;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes46.dex */
public class LynxHttpRunner {
    public static boolean isHttpServiceRegistered() {
        if (LynxServiceCenter.inst().getService(ILynxHttpService.class) != null) {
            return true;
        }
        return false;
    }

    public static void request(HttpRequest httpRequest, final Callback callback) {
        ILynxHttpService iLynxHttpService = (ILynxHttpService) LynxServiceCenter.inst().getService(ILynxHttpService.class);
        if (iLynxHttpService == null) {
            HttpResponse httpResponse = new HttpResponse();
            httpResponse.LIZ = 499;
            httpResponse.LIZIZ = "Lynx Http Service not registered";
            callback.invoke(httpResponse);
            return;
        }
        iLynxHttpService.request(httpRequest, new LynxHttpRequestCallback() { // from class: X.1Em4
            @Override // com.lynx.tasm.service.LynxHttpRequestCallback
            public final void invoke(HttpResponse httpResponse2) {
                callback.invoke(httpResponse2);
            }
        });
    }
}
