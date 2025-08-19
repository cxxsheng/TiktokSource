package com.bytedance.ies.bullet.lynx;

import X.AbstractC1526910pjC;
import X.AbstractC1527520pkB;
import X.C1527530pkC;
import X.C1532710psY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.lynx.init.LynxKit;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitConfig;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.TraceEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class LynxKitService extends BaseBulletService implements ILynxKitService {
    public static final C1527530pkC Companion = new Object() { // from class: X.0pkC
    };
    public static volatile boolean sHasLynxEnvInitialized;
    public IKitConfig kitConfig;
    public final ILynxDelegateProvider provider;
    public String sessionId;

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public IKitConfig getKitConfig() {
        return this.kitConfig;
    }

    public final ILynxDelegateProvider getProvider() {
        return this.provider;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public boolean ready() {
        LynxKit.INSTANCE.getClass();
        return LynxKit.LIZIZ;
    }

    public LynxKitService() {
        this(new IKitConfig() { // from class: X.0pkD
        }, null);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitService
    public String getSdkVersion() {
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
        return lynxVersion;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitService
    public void initVmSdk() {
        LynxKit.INSTANCE.getClass();
        C1532710psY.LIZ.getClass();
        C1532710psY.LIZLLL(false);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitService
    public boolean isVmSdkReady() {
        LynxKit.INSTANCE.getClass();
        C1532710psY.LIZ.getClass();
        return C1532710psY.LIZIZ;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void setKitConfig(IKitConfig iKitConfig) {
        Intrinsics.checkNotNullParameter(iKitConfig, "<set-?>");
        this.kitConfig = iKitConfig;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void beginSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        TraceEvent.beginSection(sectionName);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void endSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        TraceEvent.endSection(sectionName);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public IKitViewService createKitView(IServiceToken context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.sessionId != null) {
            String str = this.sessionId;
            Intrinsics.checkNotNull(str);
            return new LynxKitView(context, this, str);
        }
        return new LynxKitView(context, this);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitService
    public void initKit(IServiceToken context) {
        Boolean forceInit;
        boolean yVar;
        LynxConfig lynxConfig;
        LynxConfig lynxConfig2;
        Intrinsics.checkNotNullParameter(context, "context");
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkNotNullExpressionValue(lynxEnvInst, "inst()");
        synchronized (lynxEnvInst) {
            IKitConfig kitConfig = getKitConfig();
            IKitConfig kitConfig2 = null;
            if ((kitConfig instanceof LynxConfig) && (lynxConfig2 = (LynxConfig) kitConfig) != null) {
                forceInit = lynxConfig2.getForceInit();
            } else {
                forceInit = null;
            }
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceInit :");
            sb.append(forceInit);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sHasLynxEnvInitialized :");
            sb2.append(sHasLynxEnvInitialized);
            bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XLynxKit");
            if (!sHasLynxEnvInitialized || Intrinsics.areEqual(forceInit, Boolean.TRUE)) {
                bulletLogger.printLog("start to init lynx lib", LogLevel.I, "XLynxKit");
                try {
                    IKitConfig kitConfig3 = getKitConfig();
                    if (!(kitConfig3 instanceof LynxConfig)) {
                        kitConfig3 = null;
                    }
                    Intrinsics.checkNotNull(kitConfig3, "null cannot be cast to non-null type com.bytedance.ies.bullet.lynx.init.LynxConfig");
                    LynxKit.INSTANCE.init((LynxConfig) kitConfig3, context, false);
                    ILynxKitService iLynxKitService = (ILynxKitService) getService(ILynxKitService.class);
                    if (iLynxKitService != null) {
                        yVar = iLynxKitService.ready();
                    } else {
                        yVar = false;
                    }
                    sHasLynxEnvInitialized = yVar;
                    if (Intrinsics.areEqual(forceInit, Boolean.TRUE)) {
                        ILynxKitService iLynxKitService2 = (ILynxKitService) getService(ILynxKitService.class);
                        if (iLynxKitService2 != null) {
                            kitConfig2 = iLynxKitService2.getKitConfig();
                        }
                        if ((kitConfig2 instanceof LynxConfig) && (lynxConfig = (LynxConfig) kitConfig2) != null) {
                            lynxConfig.setForceInit(false);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.lyn113", "inki", "java/lang/Exception", ProfileManager.VERSION);
                    BulletLogger.INSTANCE.printReject(e, "init lynx failed", "XLynxKit");
                    sHasLynxEnvInitialized = false;
                }
            }
        }
    }

    public LynxKitService(IKitConfig kitConfig, ILynxDelegateProvider iLynxDelegateProvider) {
        Intrinsics.checkNotNullParameter(kitConfig, "kitConfig");
        this.kitConfig = kitConfig;
        this.provider = iLynxDelegateProvider;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitService
    public IKitViewService createKitViewWithSessionId(String sessionId, IServiceToken context) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.sessionId = sessionId;
        return createKitView(context);
    }

    public final AbstractC1526910pjC provideDelegate(BaseBulletService service, IServiceToken context) {
        AbstractC1526910pjC abstractC1526910pjCLIZ;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        ILynxDelegateProvider iLynxDelegateProvider = this.provider;
        if (iLynxDelegateProvider == null || (abstractC1526910pjCLIZ = iLynxDelegateProvider.LIZ(service, context)) == null) {
            return new DefaultLynxDelegate(this, context);
        }
        return abstractC1526910pjCLIZ;
    }

    public final AbstractC1526910pjC provideDelegate(BaseBulletService service, IServiceToken context, String sessionId) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ILynxDelegateProvider iLynxDelegateProvider = this.provider;
        if (iLynxDelegateProvider != null) {
            if (iLynxDelegateProvider instanceof AbstractC1527520pkB) {
                return ((AbstractC1527520pkB) iLynxDelegateProvider).LIZIZ(service, context, sessionId);
            }
            return iLynxDelegateProvider.LIZ(service, context);
        }
        return new DefaultLynxDelegate(this, context, sessionId);
    }
}
