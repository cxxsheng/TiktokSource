package com.lynx.tasm.service;

/* loaded from: classes26.dex */
public interface ILynxResourceService extends IServiceProvider {
    void addResourceLoader(Object obj, String str);

    void cancelPreloadMedia(String str, String str2);

    ILynxResourceServiceRequestOperation fetchResourceAsync(String str, LynxResourceServiceRequestParams lynxResourceServiceRequestParams, LynxResourceServiceCallback lynxResourceServiceCallback);

    ILynxResourceServiceResponse fetchResourceSync(String str, LynxResourceServiceRequestParams lynxResourceServiceRequestParams);

    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    int isLocalResource(String str);

    boolean isReady();

    void preloadMedia(String str, String str2, String str3, long j);

    /* renamed from: com.lynx.tasm.service.ILynxResourceService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxResourceService iLynxResourceService) {
            return ILynxResourceService.class;
        }
    }
}
