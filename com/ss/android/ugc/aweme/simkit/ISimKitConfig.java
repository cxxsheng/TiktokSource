package com.ss.android.ugc.aweme.simkit;

import X.C13N6;
import X.C13PZ;
import X.C20046713Pa;
import X.C20050313Qk;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateCurveConfig;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig;
import com.ss.android.ugc.aweme.simkit.config.common.DefaultALog;
import com.ss.android.ugc.aweme.simkit.config.common.DefaultAppConfig;
import com.ss.android.ugc.aweme.simkit.config.common.DefaultEvent;
import com.ss.android.ugc.aweme.simkit.config.common.DefaultMonitor;
import com.ss.android.ugc.aweme.simkit.config.player.DefaultSimPlayerConfig;
import com.ss.android.ugc.aweme.simkit.config.player.DefaultSimPlayerExperiment;
import com.ss.android.ugc.aweme.simkit.config.preload.DefaultPreloaderExperiment;
import com.ss.android.ugc.aweme.simkit.config.preload.DefaultVideoPreloadConfig;
import com.ss.android.ugc.aweme.simkit.config.simkit.DefaultCommonConfig;
import com.ss.android.ugc.aweme.simkit.config.speed.DefaultSpeedConfig;
import com.ss.android.ugc.aweme.simreporter.api.DefaultSimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.playerkit.config.DefaultGlobalConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import com.ss.android.ugc.playerkit.feedback.IFeedbackController;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface ISimKitConfig {
    PlayerSettingService PlayerSettingService();

    IALog getALog();

    IAppConfig getAppConfig();

    ICommonConfig getCommonConfig();

    IDimensionBitrateCurveConfig getDimensionBitrateCurveConfig();

    IDimensionBitrateFilterConfig getDimensionBitrateFilterConfig();

    C13N6 getDimensionPickConfig();

    IEvent getEvent();

    IFeedbackController getFeedbackController();

    IMonitor getMonitor();

    PlayerGlobalConfig getPlayerGlobalConfig();

    IPreloaderExperiment getPreloaderExperiment();

    IRadarTransmitter getRadarTransmitter();

    ISimPlayerConfig getSimPlayerConfig();

    IPlayerExperiment getSimPlayerExperiment();

    ISimReporterConfig getSimReporterConfig();

    ISpeedCalculatorConfig getSpeedCalculatorConfig();

    IVideoPreloadConfig getVideoPreloaderManagerConfig();

    /* renamed from: com.ss.android.ugc.aweme.simkit.ISimKitConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static IFeedbackController $default$getFeedbackController(ISimKitConfig iSimKitConfig) {
            return null;
        }

        public static PlayerSettingService $default$PlayerSettingService(ISimKitConfig iSimKitConfig) {
            return new PlayerSettingService();
        }

        public static IALog $default$getALog(ISimKitConfig iSimKitConfig) {
            return new DefaultALog();
        }

        public static IAppConfig $default$getAppConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultAppConfig();
        }

        public static ICommonConfig $default$getCommonConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultCommonConfig();
        }

        public static IDimensionBitrateCurveConfig $default$getDimensionBitrateCurveConfig(ISimKitConfig iSimKitConfig) {
            return new C13PZ();
        }

        public static IDimensionBitrateFilterConfig $default$getDimensionBitrateFilterConfig(ISimKitConfig iSimKitConfig) {
            return new C20046713Pa();
        }

        public static C13N6 $default$getDimensionPickConfig(ISimKitConfig iSimKitConfig) {
            return new C20050313Qk();
        }

        public static IEvent $default$getEvent(ISimKitConfig iSimKitConfig) {
            return new DefaultEvent();
        }

        public static IMonitor $default$getMonitor(ISimKitConfig iSimKitConfig) {
            return new DefaultMonitor();
        }

        public static PlayerGlobalConfig $default$getPlayerGlobalConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultGlobalConfig();
        }

        public static IPreloaderExperiment $default$getPreloaderExperiment(ISimKitConfig iSimKitConfig) {
            return new DefaultPreloaderExperiment();
        }

        public static IRadarTransmitter $default$getRadarTransmitter(final ISimKitConfig iSimKitConfig) {
            return new IRadarTransmitter() { // from class: com.ss.android.ugc.aweme.simkit.ISimKitConfig.1
                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ boolean aLogWriteFuncAddrEnabled() {
                    return IRadarTransmitter.CC.$default$aLogWriteFuncAddrEnabled(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ boolean analyzerEnabled() {
                    return IRadarTransmitter.CC.$default$analyzerEnabled(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ boolean enabled() {
                    return IRadarTransmitter.CC.$default$enabled(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ long getALogSimpleWriteFuncAddr() {
                    return IRadarTransmitter.CC.$default$getALogSimpleWriteFuncAddr(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ int kernelLogLever() {
                    return IRadarTransmitter.CC.$default$kernelLogLever(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ int kernelLogLeverPrecise() {
                    return IRadarTransmitter.CC.$default$kernelLogLeverPrecise(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ int logNotifyLevel() {
                    return IRadarTransmitter.CC.$default$logNotifyLevel(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ int networkHttpRttMs() {
                    return IRadarTransmitter.CC.$default$networkHttpRttMs(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ int networkQualityType() {
                    return IRadarTransmitter.CC.$default$networkQualityType(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ boolean remoteTransmitEnabled() {
                    return IRadarTransmitter.CC.$default$remoteTransmitEnabled(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ boolean sdkTransmitEnabled() {
                    return IRadarTransmitter.CC.$default$sdkTransmitEnabled(this);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void startVideo(String str) {
                    IRadarTransmitter.CC.$default$startVideo(this, str);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void tag(String str) {
                    IRadarTransmitter.CC.$default$tag(this, str);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void transmitE(String str, Exception exc) {
                    IRadarTransmitter.CC.$default$transmitE(this, str, exc);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void transmitE(String str, String str2, Exception exc) {
                    IRadarTransmitter.CC.$default$transmitE(this, str, str2, exc);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void transmitEvent(String str, JSONObject jSONObject) {
                    IRadarTransmitter.CC.$default$transmitEvent(this, str, jSONObject);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void transmitI(String str) {
                    IRadarTransmitter.CC.$default$transmitI(this, str);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void transmitI(String str, String str2) {
                    IRadarTransmitter.CC.$default$transmitI(this, str, str2);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ void transmitW(String str, String str2) {
                    IRadarTransmitter.CC.$default$transmitW(this, str, str2);
                }

                @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
                public final /* synthetic */ boolean ttSDKALogOptEnabled() {
                    return IRadarTransmitter.CC.$default$ttSDKALogOptEnabled(this);
                }
            };
        }

        public static ISimPlayerConfig $default$getSimPlayerConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultSimPlayerConfig();
        }

        public static IPlayerExperiment $default$getSimPlayerExperiment(ISimKitConfig iSimKitConfig) {
            return new DefaultSimPlayerExperiment();
        }

        public static ISimReporterConfig $default$getSimReporterConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultSimReporterConfig();
        }

        public static ISpeedCalculatorConfig $default$getSpeedCalculatorConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultSpeedConfig();
        }

        public static IVideoPreloadConfig $default$getVideoPreloaderManagerConfig(ISimKitConfig iSimKitConfig) {
            return new DefaultVideoPreloadConfig(iSimKitConfig.getPreloaderExperiment());
        }
    }
}
