package com.bytedance.lynx.service.extension;

import X.AbstractC1804630wx8;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.WebAssemblyBridge;
import com.lynx.tasm.ClassWarmer;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.service.ILynxExtensionService;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes30.dex */
public final class LynxExtensionService implements ILynxExtensionService {
    public static final LynxExtensionService INSTANCE = new LynxExtensionService();

    @Override // com.lynx.tasm.service.ILynxExtensionService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxExtensionService.CC.$default$getServiceClass(this);
    }

    @Override // com.lynx.tasm.service.ILynxExtensionService
    public void onLynxEnvSetup() {
        ClassWarmer.warmClassForBehaviors(LynxEnv.inst().getBehaviors());
        WebAssemblyBridge.LIZ();
    }

    @Override // com.lynx.tasm.service.ILynxExtensionService
    public void onLynxViewDestroy(LynxContext lynxContext) {
        destroyLynxKrypton(lynxContext);
    }

    private final void destroyLynxKrypton(LynxContext lynxContext) {
        if (lynxContext == null) {
            LLog.e("LynxExtensionService", "LynxContext is null");
            return;
        }
        AbstractC1804630wx8 extensionModuleByKey = lynxContext.getExtensionModuleByKey("LynxKryptonModule");
        if (extensionModuleByKey == null) {
            return;
        }
        extensionModuleByKey.destroy();
    }

    @Override // com.lynx.tasm.service.ILynxExtensionService
    public void onLynxViewSetup(LynxContext lynxContext, LynxGroup lynxGroup, BehaviorRegistry behaviorRegistry) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        setUpLynxKrypton(lynxContext, lynxGroup, behaviorRegistry);
    }

    private final void setUpLynxKrypton(LynxContext lynxContext, LynxGroup lynxGroup, BehaviorRegistry behaviorRegistry) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (lynxContext != null && !lynxContext.isEmbeddedModeOn()) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.lynx.tasm.behavior.ui.krypton.LynxKryptonModule").getConstructor(LynxContext.class, LynxGroup.class, BehaviorRegistry.class).newInstance(lynxContext, lynxGroup, behaviorRegistry);
                if (objNewInstance != null) {
                    lynxContext.setExtensionModuleForKey((AbstractC1804630wx8) objNewInstance, "LynxKryptonModule");
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.lynx.jsbridge.LynxExtensionModule");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.se.ext1.LynxExtensionService", "setUpLynxKrypton", "java/lang/Exception", ProfileManager.VERSION);
                LLog.e("LynxExtensionService", "Failed init LynxKryptonModule with exception: " + e);
                return;
            }
        }
        LLog.e("LynxExtensionService", "LynxContext is null or embedded mode is ON");
    }
}
