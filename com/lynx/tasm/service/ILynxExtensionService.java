package com.lynx.tasm.service;

import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes30.dex */
public interface ILynxExtensionService extends IServiceProvider {
    @Override // com.lynx.tasm.service.IServiceProvider
    Class<? extends IServiceProvider> getServiceClass();

    void onLynxEnvSetup();

    void onLynxViewDestroy(LynxContext lynxContext);

    void onLynxViewSetup(LynxContext lynxContext, LynxGroup lynxGroup, BehaviorRegistry behaviorRegistry);

    /* renamed from: com.lynx.tasm.service.ILynxExtensionService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Class $default$getServiceClass(ILynxExtensionService iLynxExtensionService) {
            return ILynxExtensionService.class;
        }
    }
}
