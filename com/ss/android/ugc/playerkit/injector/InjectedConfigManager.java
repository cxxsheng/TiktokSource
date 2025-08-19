package com.ss.android.ugc.playerkit.injector;

import O.O;
import X.InterfaceC459920Htz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Constructor;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes3.dex */
public class InjectedConfigManager {
    public static final Map<String, String> sConfigInterfaceImplementationMap;
    public static final Map<String, Object> sConfigMap;
    public static final Set<String> sReportedImplementationErrors;

    public static String getDumpInfo() {
        StringBuffer stringBuffer = new StringBuffer("\n");
        Map<String, String> map = sConfigInterfaceImplementationMap;
        map.entrySet();
        for (String str : map.keySet()) {
            stringBuffer.append(str);
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(sConfigInterfaceImplementationMap.get(str));
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        sConfigInterfaceImplementationMap = concurrentHashMap;
        sConfigMap = new ConcurrentHashMap();
        sReportedImplementationErrors = new CopyOnWriteArraySet();
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig", "com.ss.android.ugc.aweme.video.simpreloader.VideoPreloadConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.simapicommon.reporter.IALog", "com.ss.android.ugc.aweme.video.simcommon.SimALog");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor", "com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment", "com.ss.android.ugc.aweme.video.simpreloader.PreloaderExperiment");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.api.IEngineThreadPoolExecutor", "com.ss.android.ugc.aweme.video.simcommon.EngineThreadPoolExecutor");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IPlayerPluginSupplier", "com.ss.android.ugc.aweme.video.util.PlayerPluginSupplier");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal", "com.ss.android.ugc.aweme.video.simplayer.ProfileSignalImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter", "com.ss.android.ugc.aweme.video.WindowFocusTransmitter");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.preload.api.IPreloaderInit", "com.ss.android.ugc.aweme.video.simcommon.PreloaderInitImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.simkit.api.AVThreadPoolSupplier", "com.ss.android.ugc.aweme.video.simcommon.SimAVThreadPoolSupplier");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.exp.PlayerSettingService", "com.ss.android.ugc.aweme.video.simplayer.PlayerSettingServiceImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface", "com.ss.android.ugc.aweme.video.simplayer.JatoInterfaceImpl");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.simapicommon.IAppConfig", "com.ss.android.ugc.aweme.video.simcommon.SimAppConfig");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.feedback.IFeedbackController", "com.ss.android.ugc.aweme.video.feedback.FeedbackController");
        concurrentHashMap.put("com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig", "com.ss.android.ugc.aweme.video.simplayer.SimReporterConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.config.ISimPlayerConfig", "com.ss.android.ugc.aweme.video.simplayer.PlayerConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.ISmartVolumeAdjustService", "com.ss.android.ugc.aweme.video.simkit.SmartVolumeAdjustService");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IBitrateFilter", "com.ss.android.ugc.aweme.simkit.impl.bitrateselector.BitrateFilterWrapper");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.radar.IRadarTransmitter", "com.ss.android.ugc.aweme.video.simcommon.SimRadarTransmitter");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService", "com.ss.android.ugc.aweme.video.simkit.VideoItemSlideService");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.cache.IVideoCacheConfig", "com.ss.android.ugc.aweme.video.simkit.VideoCacheConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IVideoMute", "com.ss.android.ugc.aweme.feed.utils.VideoMuteImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature", "com.ss.android.ugc.aweme.video.simplayer.SmartFeatureImpl");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.model.PlayerGlobalConfig", "com.ss.android.ugc.aweme.video.simkit.PlayerGlobalConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.api.DynamicScoreObservable", "com.ss.android.ugc.aweme.feed.utils.DynamicScoreObservableImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.simkit.api.ICommonConfig", "com.ss.android.ugc.aweme.video.simkit.SimKitCommonConfig");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.videoview.urlselector.IVideoSelectHook", "com.ss.android.ugc.aweme.video.urlselector.AwemeBitrateRemoveHook");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent", "com.ss.android.ugc.aweme.video.simcommon.SimMobEvent");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IStrategyCenterEvent", "com.ss.android.ugc.aweme.player.dasp.DaspStrategySignal");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider", "com.ss.android.ugc.aweme.video.SimSmartServiceProvider");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.smart.ISmartVolumeService", "com.ss.android.ugc.aweme.video.volume.SmartVolumeService");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IPreloadPlayerLibHook", "com.ss.android.ugc.aweme.soab.PreloadPlayerLibHook");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.config.IPlayerExperiment", "com.ss.android.ugc.aweme.video.simplayer.PlayerExperimentImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IReflect", "com.ss.android.ugc.aweme.video.simplayer.ReflectImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.ItemSettleFilter", "com.ss.android.ugc.aweme.video.util.ItemSettleFilterImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IKVStorageProvider", "com.ss.android.ugc.aweme.video.simplayer.KVStorageProvider");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.PlayerLog$PlayerLogCallback", "com.ss.android.ugc.aweme.video.simcommon.PlayerLogCallbackImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier", "com.ss.android.ugc.aweme.video.util.EventBusinessParamsSupplier");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IPublishByCurrentUser", "com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.MyAwemeParser");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness", "com.ss.android.ugc.aweme.video.simkit.picker.AudioLiveLoudnessHelperDefaultImpl");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor", "com.ss.android.ugc.aweme.video.simcommon.SimMonitor");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.log.IVideoLog", "com.ss.android.ugc.aweme.log.AppVideoLog");
        concurrentHashMap.put("com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig", "com.ss.android.ugc.aweme.video.simkit.SpeedConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.playerkit.exp.debug.IDynamicOptions", "com.ss.android.ugc.aweme.player.ab.abs.InjectDynamicOptions");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor", "com.ss.android.ugc.aweme.video.simpreloader.ADPlayTimePredictor");
        concurrentHashMap.put("com.ss.android.ugc.aweme.simkit.ISimKitConfig", "com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility", "com.ss.android.ugc.aweme.video.VideoThumbAbility");
        concurrentHashMap.put("com.ss.android.ugc.aweme.video.simplayer.IVideoFeatureSupplier", "com.ss.android.ugc.aweme.video.util.VideoFeatureSupplier");
        concurrentHashMap.put("com.ss.android.ugc.aweme.player.sdk.api.IPortraitService", "com.ss.android.ugc.aweme.video.simplayer.SmartPortraitService");
    }

    public static void onPluginInstall(Collection<String> collection) {
        try {
            for (String str : collection) {
                new StringBuilder();
                Map<String, String> mapLIZ = ((InterfaceC459920Htz) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(O.C(str, ".InjectedConfigInAAB")).newInstance()).LIZ();
                if (mapLIZ != null && mapLIZ.size() != 0) {
                    sConfigInterfaceImplementationMap.putAll(mapLIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.inj3.inj4", "opluins2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static <T> T getConfig(Class<Object> cls) {
        Map<String, Object> map = sConfigMap;
        T t2 = (T) map.get(cls.getName());
        if (t2 == null) {
            synchronized (InjectedConfigManager.class) {
                T t3 = (T) map.get(cls.getName());
                if (t3 != null) {
                    return t3;
                }
                String str = sConfigInterfaceImplementationMap.get(cls.getName());
                if (str != null) {
                    try {
                        Constructor<T> declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredConstructor(new Class[0]);
                        declaredConstructor.setAccessible(true);
                        T tNewInstance = declaredConstructor.newInstance(new Object[0]);
                        map.put(cls.getName(), tNewInstance);
                        return tNewInstance;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.inj3.inj4", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                        PlayerLog.LIZJ(O.C("SimProcessor,Get service error!!!!,", e.toString()));
                        return null;
                    }
                }
                Set<String> set = sReportedImplementationErrors;
                if (!set.contains(cls.getName())) {
                    set.add(cls.getName());
                    new StringBuilder();
                    PlayerLog.LIZJ(O.C("SimProcessor,", new IllegalArgumentException(O.C(cls.getName(), " dosen't have implementation.", getDumpInfo())).toString()));
                }
                return null;
            }
        }
        return t2;
    }

    public static <T> T getConfig(Class<Object> cls, T t2) {
        T t3 = (T) getConfig(cls);
        if (t3 == null) {
            return t2;
        }
        return t3;
    }
}
