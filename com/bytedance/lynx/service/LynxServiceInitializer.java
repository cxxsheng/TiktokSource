package com.bytedance.lynx.service;

import X.C1534430pvK;
import X.C1886010z4O;
import X.InterfaceC1534310pv8;
import X.InterfaceC1561600qd9;
import X.InterfaceC1566790qlW;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.extension.LynxExtensionService;
import com.bytedance.lynx.service.log.LynxLogService;
import com.bytedance.lynx.service.memory.monitor.LynxMemoryMonitorService;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.lynx.service.monitor.LynxMonitorService;
import com.bytedance.lynx.service.network.LynxHttpService;
import com.bytedance.lynx.service.reporter.LynxEventReporterService;
import com.bytedance.lynx.service.resource.LynxResourceService;
import com.bytedance.lynx.service.security.LynxSecurityService;
import com.bytedance.lynx.service.settings.LynxSettingsDownloader;
import com.bytedance.lynx.service.trail.LynxTrailService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.service.devtool.LynxInternalDevToolService;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.service.ILynxDevToolService;
import com.lynx.tasm.service.ILynxEventReporterService;
import com.lynx.tasm.service.ILynxExtensionService;
import com.lynx.tasm.service.ILynxHttpService;
import com.lynx.tasm.service.ILynxI18nService;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.ILynxLogService;
import com.lynx.tasm.service.ILynxMemoryMonitorService;
import com.lynx.tasm.service.ILynxMonitorService;
import com.lynx.tasm.service.ILynxResourceService;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import com.lynx.tasm.service.security.ILynxSecurityService;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxServiceInitializer {
    public static final LynxServiceInitializer INSTANCE = new LynxServiceInitializer();
    public static LynxServiceConfig lynxServiceConfig;
    public static InterfaceC1534310pv8 resourceAdapter;
    public static InterfaceC1566790qlW settingsAdapter;

    private final boolean isInitial() {
        if (lynxServiceConfig != null && resourceAdapter != null && settingsAdapter != null) {
            return true;
        }
        return false;
    }

    public final LynxServiceConfig getLynxServiceConfig() {
        if (!isInitial()) {
            LLog.e("LynxServiceInitializer", "Please initialize before call getLynxServiceConfig.");
            return null;
        }
        LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
        if (lynxServiceConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            return null;
        }
        return lynxServiceConfig2;
    }

    public final void ensureInitialize() {
        if (!isInitial()) {
            LLog.e("LynxServiceInitializer", "Please initialize before use.");
            return;
        }
        LLog.i("LynxServiceInitializer", "Ensure initialize.");
        InterfaceC1534310pv8 interfaceC1534310pv8 = resourceAdapter;
        if (interfaceC1534310pv8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resourceAdapter");
            interfaceC1534310pv8 = null;
        }
        interfaceC1534310pv8.initForest();
    }

    private final void createServiceAdapters() {
        try {
            LynxServiceConfig lynxServiceConfig2 = lynxServiceConfig;
            if (lynxServiceConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                lynxServiceConfig2 = null;
            }
            int i = C1534430pvK.LIZ[lynxServiceConfig2.LJIIL.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.adapter.global.resource.LynxResourceServiceAdapter").getDeclaredField("INSTANCE").get(null);
                    if (obj != null) {
                        resourceAdapter = (InterfaceC1534310pv8) obj;
                        Object obj2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.adapter.global.settings.LynxSettingsDownloaderAdapter").getDeclaredField("INSTANCE").get(null);
                        if (obj2 != null) {
                            settingsAdapter = (InterfaceC1566790qlW) obj2;
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.lynx.service.settings.ILynxSettingsDownloaderAdapter");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.lynx.service.resource.ILynxResourceServiceAdapter");
                }
                return;
            }
            Object obj3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.adapter.common.resource.LynxResourceServiceAdapter").getDeclaredField("INSTANCE").get(null);
            if (obj3 != null) {
                resourceAdapter = (InterfaceC1534310pv8) obj3;
                Object obj4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.adapter.common.settings.LynxSettingsDownloaderAdapter").getDeclaredField("INSTANCE").get(null);
                if (obj4 != null) {
                    settingsAdapter = (InterfaceC1566790qlW) obj4;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.lynx.service.settings.ILynxSettingsDownloaderAdapter");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.lynx.service.resource.ILynxResourceServiceAdapter");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.se.LynxServiceInitializer", "createServiceAdapters", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.e("LynxServiceInitializer", "failed in createServiceAdapters: " + th);
        }
    }

    private final void initServiceCenter() throws IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        LynxServiceCenter.inst().registerService(ILynxImageService.class, C1886010z4O.LIZ());
        LynxServiceCenter lynxServiceCenterInst = LynxServiceCenter.inst();
        LynxLogService.Companion.getClass();
        lynxServiceCenterInst.registerService(ILynxLogService.class, LynxLogService.INSTANCE$delegate.getValue());
        LynxServiceCenter.inst().registerService(ILynxHttpService.class, LynxHttpService.getInstance());
        LynxServiceCenter.inst().registerService(ILynxResourceService.class, LynxResourceService.INSTANCE);
        LynxServiceCenter.inst().registerService(ILynxMonitorService.class, LynxMonitorService.INSTANCE);
        LynxServiceCenter.inst().registerService(ILynxEventReporterService.class, LynxEventReporterService.INSTANCE);
        LynxServiceCenter.inst().registerService(ILynxMemoryMonitorService.class, LynxMemoryMonitorService.INSTANCE);
        LynxServiceCenter lynxServiceCenterInst2 = LynxServiceCenter.inst();
        LynxTrailService lynxTrailService = LynxTrailService.INSTANCE;
        lynxServiceCenterInst2.registerService(ILynxTrailService.class, lynxTrailService);
        LynxServiceCenter.inst().registerService(ILynxSecurityService.class, LynxSecurityService.LIZ);
        LynxServiceCenter.inst().registerService(ILynxExtensionService.class, LynxExtensionService.INSTANCE);
        LynxServiceCenter lynxServiceCenterInst3 = LynxServiceCenter.inst();
        LynxInternalDevToolService.Companion.getClass();
        lynxServiceCenterInst3.registerService(ILynxDevToolService.class, LynxInternalDevToolService.INSTANCE$delegate.getValue());
        LynxServiceConfig lynxServiceConfig2 = null;
        try {
            LynxServiceConfig lynxServiceConfig3 = lynxServiceConfig;
            if (lynxServiceConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
                lynxServiceConfig3 = null;
            }
            int i = C1534430pvK.LIZ[lynxServiceConfig3.LJIIL.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.i18n.LynxI18nService").getDeclaredField("INSTANCE");
                    LynxServiceCenter lynxServiceCenterInst4 = LynxServiceCenter.inst();
                    Object obj = declaredField.get(null);
                    if (obj != null) {
                        lynxServiceCenterInst4.registerService(ILynxI18nService.class, (ILynxI18nService) obj);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.lynx.tasm.service.ILynxI18nService");
                }
                return;
            }
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.adapter.common.trail.LynxABExperimentAdapter").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance != null) {
                lynxTrailService.setABExperimentAdapter((InterfaceC1561600qd9) objNewInstance);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.lynx.service.trail.ILynxABExperimentAdapter");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.LynxServiceInitializer", "initServiceCenter", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed initServiceCenter with exception: ");
            sb.append(e);
            sb.append(" adapterType: ");
            LynxServiceConfig lynxServiceConfig4 = lynxServiceConfig;
            if (lynxServiceConfig4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxServiceConfig");
            } else {
                lynxServiceConfig2 = lynxServiceConfig4;
            }
            sb.append(lynxServiceConfig2.LJIIL);
            LLog.e("LynxServiceInitializer", StringBuilderCache.release(sb));
        }
    }

    public final void initialize(final LynxServiceConfig lynxServiceConfig2) throws IllegalAccessException, NoSuchFieldException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(lynxServiceConfig2, "lynxServiceConfig");
        TraceEvent.beginSection("LynxServiceInitializer.initialize");
        LLog.i("LynxServiceInitializer", "LynxServiceInitializer initialize.");
        lynxServiceConfig = lynxServiceConfig2;
        initServiceCenter();
        createServiceAdapters();
        if (settingsAdapter != null) {
            LynxSettingsDownloader lynxSettingsDownloader = LynxSettingsDownloader.LIZ;
            final InterfaceC1566790qlW adapter = settingsAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsAdapter");
                adapter = null;
            }
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            if (!LynxSettingsDownloader.LIZIZ.compareAndSet(false, true)) {
                LLog.e("LynxSettingsDownloader", "Already initialized");
            } else {
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0qlV
                    public final /* synthetic */ LynxSettingsDownloader c = LynxSettingsDownloader.LIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x0147  */
                    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
                    /* JADX WARN: Type inference failed for: r8v4, types: [long] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws java.lang.NumberFormatException {
                        /*
                            Method dump skipped, instructions count: 331
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1566780qlV.run():void");
                    }
                }));
            }
        }
        if (resourceAdapter != null) {
            LynxResourceService lynxResourceService = LynxResourceService.INSTANCE;
            InterfaceC1534310pv8 interfaceC1534310pv8 = resourceAdapter;
            if (interfaceC1534310pv8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resourceAdapter");
                interfaceC1534310pv8 = null;
            }
            lynxResourceService.initialize(lynxServiceConfig2, interfaceC1534310pv8);
        }
        LynxMonitorService.INSTANCE.initialize(lynxServiceConfig2);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.xelement.markdown.Markdown").getDeclaredMethod("init", new Class[0]), null, new Object[0]);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.markdownService.LynxMarkDownService", "ini", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            LLog.e("LynxMarkDownService", "LynxMarkDownService ClassNotFoundException");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.se.markdownService.LynxMarkDownService", "ini", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            LLog.e("LynxMarkDownService", "LynxMarkDownService IllegalAccessException");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.se.markdownService.LynxMarkDownService", "ini", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            LLog.e("LynxMarkDownService", "LynxMarkDownService NoSuchMethodException");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ly.se.markdownService.LynxMarkDownService", "ini", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            LLog.e("LynxMarkDownService", "LynxMarkDownService InvocationTargetException");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        LynxSecurityService.LIZ.initialize();
        TraceEvent.endSection("LynxServiceInitializer.initialize");
    }
}
