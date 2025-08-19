package com.lynx.tasm.service;

import com.lynx.jsbridge.network.HttpRequest;

/* loaded from: classes46.dex */
public interface ILynxHttpService extends IServiceProvider {
    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void request(HttpRequest httpRequest, LynxHttpRequestCallback lynxHttpRequestCallback);

    /* renamed from: com.lynx.tasm.service.ILynxHttpService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxHttpService iLynxHttpService) {
            return ILynxHttpService.class;
        }
    }
}
