package com.ss.android.ugc.aweme.video.simkit;

import X.C13N6;
import com.ss.android.ugc.aweme.simkit.ISimKitConfig;
import com.ss.android.ugc.aweme.simkit.api.ICommonConfig;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateCurveConfig;
import com.ss.android.ugc.aweme.simkit.api.IDimensionBitrateFilterConfig;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculatorConfig;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.ISimPlayerConfig;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.aweme.video.simcommon.SimALog;
import com.ss.android.ugc.aweme.video.simcommon.SimAppConfig;
import com.ss.android.ugc.aweme.video.simcommon.SimMobEvent;
import com.ss.android.ugc.aweme.video.simcommon.SimMonitor;
import com.ss.android.ugc.aweme.video.simplayer.PlayerConfigImpl;
import com.ss.android.ugc.aweme.video.simplayer.PlayerExperimentImpl;
import com.ss.android.ugc.aweme.video.simplayer.PlayerSettingServiceImpl;
import com.ss.android.ugc.aweme.video.simplayer.SimReporterConfigImpl;
import com.ss.android.ugc.aweme.video.simpreloader.VideoPreloadConfigImpl;
import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import com.ss.android.ugc.playerkit.feedback.IFeedbackController;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimKitConfigImpl implements ISimKitConfig {
    public final Lazy mALog$delegate;
    public final Lazy mAppConfig$delegate;
    public final Lazy mCommonConfig$delegate;
    public final Lazy mDimensionBitrateCurveConfig$delegate;
    public final Lazy mDimensionBitrateFilterConfig$delegate;
    public final Lazy mEvent$delegate;
    public final Lazy mFeedbackController$delegate;
    public final Lazy mIDimensionPickConfig$delegate;
    public final Lazy mMonitor$delegate;
    public final Lazy mPlayerExperiment$delegate;
    public final Lazy mPlayerGlobalConfig$delegate;
    public final Lazy mPlayerSettingService$delegate;
    public final Lazy mPreloaderExperiment$delegate;
    public final Lazy mRadarTransmitter$delegate;
    public final Lazy mSimPlayerConfig$delegate;
    public final Lazy mSimReporterConfig$delegate;
    public final Lazy mSpeedCalculatorConfig$delegate;
    public final Lazy mVideoPreloaderConfig$delegate;

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public PlayerSettingService PlayerSettingService() {
        return getMPlayerSettingService();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IALog getALog() {
        return getMALog();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IAppConfig getAppConfig() {
        return getMAppConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public ICommonConfig getCommonConfig() {
        return getMCommonConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IDimensionBitrateCurveConfig getDimensionBitrateCurveConfig() {
        return getMDimensionBitrateCurveConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IDimensionBitrateFilterConfig getDimensionBitrateFilterConfig() {
        return getMDimensionBitrateFilterConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public C13N6 getDimensionPickConfig() {
        return getMIDimensionPickConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IEvent getEvent() {
        return getMEvent();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IFeedbackController getFeedbackController() {
        return getMFeedbackController();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IMonitor getMonitor() {
        return getMMonitor();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public PlayerGlobalConfig getPlayerGlobalConfig() {
        return getMPlayerGlobalConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IPreloaderExperiment getPreloaderExperiment() {
        return getMPreloaderExperiment();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IRadarTransmitter getRadarTransmitter() {
        return getMRadarTransmitter();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public ISimPlayerConfig getSimPlayerConfig() {
        return getMSimPlayerConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IPlayerExperiment getSimPlayerExperiment() {
        return getMPlayerExperiment();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public ISimReporterConfig getSimReporterConfig() {
        return getMSimReporterConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public ISpeedCalculatorConfig getSpeedCalculatorConfig() {
        return getMSpeedCalculatorConfig();
    }

    @Override // com.ss.android.ugc.aweme.simkit.ISimKitConfig
    public IVideoPreloadConfig getVideoPreloaderManagerConfig() {
        return getMVideoPreloaderConfig();
    }

    private final IALog getMALog() {
        return (IALog) this.mALog$delegate.getValue();
    }

    private final IAppConfig getMAppConfig() {
        return (IAppConfig) this.mAppConfig$delegate.getValue();
    }

    private final ICommonConfig getMCommonConfig() {
        return (ICommonConfig) this.mCommonConfig$delegate.getValue();
    }

    private final IDimensionBitrateCurveConfig getMDimensionBitrateCurveConfig() {
        return (IDimensionBitrateCurveConfig) this.mDimensionBitrateCurveConfig$delegate.getValue();
    }

    private final IDimensionBitrateFilterConfig getMDimensionBitrateFilterConfig() {
        return (IDimensionBitrateFilterConfig) this.mDimensionBitrateFilterConfig$delegate.getValue();
    }

    private final IEvent getMEvent() {
        return (IEvent) this.mEvent$delegate.getValue();
    }

    private final IFeedbackController getMFeedbackController() {
        return (IFeedbackController) this.mFeedbackController$delegate.getValue();
    }

    private final C13N6 getMIDimensionPickConfig() {
        return (C13N6) this.mIDimensionPickConfig$delegate.getValue();
    }

    private final IMonitor getMMonitor() {
        return (IMonitor) this.mMonitor$delegate.getValue();
    }

    private final IPlayerExperiment getMPlayerExperiment() {
        return (IPlayerExperiment) this.mPlayerExperiment$delegate.getValue();
    }

    private final PlayerGlobalConfig getMPlayerGlobalConfig() {
        return (PlayerGlobalConfig) this.mPlayerGlobalConfig$delegate.getValue();
    }

    private final PlayerSettingService getMPlayerSettingService() {
        return (PlayerSettingService) this.mPlayerSettingService$delegate.getValue();
    }

    private final IPreloaderExperiment getMPreloaderExperiment() {
        Object value = this.mPreloaderExperiment$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IPreloaderExperiment) value;
    }

    private final IRadarTransmitter getMRadarTransmitter() {
        return (IRadarTransmitter) this.mRadarTransmitter$delegate.getValue();
    }

    private final ISimPlayerConfig getMSimPlayerConfig() {
        return (ISimPlayerConfig) this.mSimPlayerConfig$delegate.getValue();
    }

    private final SimReporterConfigImpl getMSimReporterConfig() {
        return (SimReporterConfigImpl) this.mSimReporterConfig$delegate.getValue();
    }

    private final ISpeedCalculatorConfig getMSpeedCalculatorConfig() {
        return (ISpeedCalculatorConfig) this.mSpeedCalculatorConfig$delegate.getValue();
    }

    public final IVideoPreloadConfig getMVideoPreloaderConfig() {
        return (IVideoPreloadConfig) this.mVideoPreloaderConfig$delegate.getValue();
    }

    public SimKitConfigImpl() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mCommonConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SimKitCommonConfig>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mCommonConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimKitCommonConfig invoke() {
                return new SimKitCommonConfig();
            }
        });
        this.mALog$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SimALog>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mALog$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimALog invoke() {
                return new SimALog();
            }
        });
        this.mAppConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SimAppConfig>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mAppConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimAppConfig invoke() {
                return new SimAppConfig();
            }
        });
        this.mEvent$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SimMobEvent>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mEvent$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimMobEvent invoke() {
                return new SimMobEvent();
            }
        });
        this.mMonitor$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SimMonitor>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mMonitor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimMonitor invoke() {
                return new SimMonitor();
            }
        });
        this.mSimPlayerConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<PlayerConfigImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mSimPlayerConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PlayerConfigImpl invoke() {
                return new PlayerConfigImpl();
            }
        });
        this.mPlayerExperiment$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<PlayerExperimentImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPlayerExperiment$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PlayerExperimentImpl invoke() {
                return new PlayerExperimentImpl();
            }
        });
        this.mVideoPreloaderConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<VideoPreloadConfigImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mVideoPreloaderConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ VideoPreloadConfigImpl invoke() {
                return new VideoPreloadConfigImpl();
            }
        });
        this.mPreloaderExperiment$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<IPreloaderExperiment>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPreloaderExperiment$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IPreloaderExperiment invoke() {
                return this.this$0.getMVideoPreloaderConfig().getExperiment();
            }
        });
        this.mPlayerGlobalConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<PlayerGlobalConfigImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPlayerGlobalConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PlayerGlobalConfigImpl invoke() {
                return new PlayerGlobalConfigImpl();
            }
        });
        this.mSpeedCalculatorConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SpeedConfigImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mSpeedCalculatorConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SpeedConfigImpl invoke() {
                return new SpeedConfigImpl();
            }
        });
        this.mDimensionBitrateCurveConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(872));
        this.mIDimensionPickConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(874));
        this.mDimensionBitrateFilterConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(873));
        this.mPlayerSettingService$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<PlayerSettingServiceImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mPlayerSettingService$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PlayerSettingServiceImpl invoke() {
                return new PlayerSettingServiceImpl();
            }
        });
        this.mRadarTransmitter$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS338S0000000_40.get$arr$(875));
        this.mFeedbackController$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(252));
        this.mSimReporterConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<SimReporterConfigImpl>() { // from class: com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl$mSimReporterConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimReporterConfigImpl invoke() {
                return new SimReporterConfigImpl();
            }
        });
    }
}
