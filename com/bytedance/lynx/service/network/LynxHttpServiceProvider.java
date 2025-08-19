package com.bytedance.lynx.service.network;

import com.lynx.jsbridge.network.HttpRequest;
import com.lynx.tasm.service.ILynxHttpService;
import com.lynx.tasm.service.IServiceProvider;
import com.lynx.tasm.service.LynxHttpRequestCallback;

/* loaded from: classes46.dex */
public class LynxHttpServiceProvider implements ILynxHttpService {
    @Override // com.lynx.tasm.service.ILynxHttpService, com.lynx.tasm.service.IServiceProvider
    public Class<? extends IServiceProvider> getServiceClass() {
        return ILynxHttpService.class;
    }

    @Override // com.lynx.tasm.service.ILynxHttpService
    public void request(HttpRequest httpRequest, LynxHttpRequestCallback lynxHttpRequestCallback) {
        LynxHttpService.getInstance().request(httpRequest, lynxHttpRequestCallback);
    }
}
