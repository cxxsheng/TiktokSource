package m.l.lynx.svs.impl;

import X.C1508310pFC;
import X.C1527510pkA;
import X.C1532600psN;
import X.C1532620psP;
import X.C1532640psR;
import X.C1532770pse;
import X.C19K6;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgePlatformDataProcessorHolder;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatformDataProcessor;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBridgeContext;
import com.bytedance.sdk.xbridge.cn.platform.lynx.XBridgeLynxModule;
import com.lynx.tasm.BehaviorClassWarmer;
import com.lynx.tasm.ClassWarmer;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.ui.image.UIImageClassWarmer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.svsimpl.initialize.LynxBehaviorProvider;

/* loaded from: classes26.dex */
public final class LynxServiceImpl implements ILynxService {
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static volatile LynxServiceImpl LIZJ;
    public boolean LIZ;

    public static LynxServiceImpl LJ() {
        if (LIZJ == null) {
            synchronized (LynxServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new LynxServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final boolean isPluginLoaded() {
        return true;
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void LIZJ() {
        LynxBehaviorProvider.LIZIZ();
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final List<Object> getLynxBehaviors() {
        return LynxBehaviorProvider.LIZ(null);
    }

    public static ILynxService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILynxService.class, false);
        if (serviceFromMap != null) {
            return (ILynxService) serviceFromMap;
        }
        return LJ();
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void warmClass() {
        ClassWarmer.warmClassWithWarmers(CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorClassWarmer[]{new UIImageClassWarmer(), new BehaviorClassWarmer() { // from class: X.0qF4
            @Override // com.lynx.tasm.BehaviorClassWarmer
            public final void warmClass() {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LynxSwiperView.class.getName());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2291921Egd.class.getName());
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.SwiperClassWarmer", "war1cla", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }}));
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final boolean LIZ() {
        boolean zHasInited = LynxEnv.inst().hasInited();
        ClassLoader classLoader = LynxEnv.class.getClassLoader();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx env inited: ");
        sb.append(zHasInited);
        sb.append(" by classloader ");
        sb.append(classLoader);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        return zHasInited;
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final void onLynxViewCreated(Object obj) {
        C19K6.LIZ(obj);
    }

    @Override // m.l.lynx.svs.api.ILynxService
    public final List<Object> getBehaviors(ContextProviderFactory contextProviderFactory) {
        return LynxBehaviorProvider.LIZ(contextProviderFactory);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    @Override // m.l.lynx.svs.api.ILynxService
    public final void LIZIZ(Application application, ILynxService.OnLynxInitialized onLynxInitialized) {
        Intrinsics.checkNotNullParameter(application, "application");
        try {
            if (!this.LIZ || ServiceCenter.Companion.instance().get("default_bid", ILynxKitService.class) == null) {
                new LynxPlatformDataProcessor().registerPlatformTypeConverter();
                XBridgePlatformDataProcessorHolder.registerPlatformDataProcessor(XBridgePlatformType.LYNX, new LynxPlatformDataProcessor());
                LynxConfig lynxConfigLIZ = C1532600psN.LIZ(application);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init lynx kit service with ");
                sb.append(lynxConfigLIZ);
                sb.append(" debug: ");
                sb.append(false);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1532600psN.LIZIZ(application);
                LynxKitService lynxKitService = new LynxKitService(lynxConfigLIZ, null);
                ServiceCenter.Companion companion = ServiceCenter.Companion;
                if (companion.instance().get("default_bid", ILynxKitService.class) == null) {
                    companion.instance().bind("default_bid", ILynxKitService.class, lynxKitService);
                }
                if (companion.instance().get("e_commerce", ILynxKitService.class) == null) {
                    companion.instance().bind("e_commerce", ILynxKitService.class, lynxKitService);
                }
                companion.instance().bind("webcast", ILynxKitService.class, new LynxKitService(lynxConfigLIZ, new C1527510pkA()));
                BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AnnieXApi.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AnnieXLynxModelBuilder.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AnnieXLynxModel.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LynxViewBuilderParams.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AnnieXLynxView.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LynxBDXBridge.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LynxBridgeContext.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1508310pFC.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(XBridgeLynxModule.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(HybridLogger.class.getName());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(MonitorManager.class.getName());
                        MonitorManager.LIZ.getClass();
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    BulletService.createIBulletServicebyMonsterPlugin(false).ensureVmSdkInitialized();
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            LynxBehaviorProvider.LIZIZ();
            C1532620psP.LIZ = new C1532640psR();
            LynxEnv.inst().addBehavior(new C1532770pse());
            if (onLynxInitialized != null) {
                onLynxInitialized.onSuccess();
            }
        } catch (RuntimeException e2) {
            e2.getMessage();
            if (onLynxInitialized != null) {
                onLynxInitialized.onFailed(e2);
            }
        }
        if (!this.LIZ) {
            this.LIZ = true;
        }
    }
}
