package com.bytedance.android.livesdk.player.stratege;

import X.AnonymousClass0837;
import X.C0ZP4;
import X.C274780Aj3;
import X.C905990ZZi;
import X.C906070ZZq;
import X.C906830Zb4;
import X.C906840Zb5;
import X.C906850Zb6;
import X.InterfaceC912590ZkM;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.security.SecureRandom;
import java.util.Calendar;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerStrategyService implements ILivePlayerStrategyService {
    public static final C906850Zb6 Companion = new Object() { // from class: X.0Zb6
    };
    public final Map<String, String> noStrategyMark;
    public final int noVolumeGainMark;
    public final Lazy unifyBoxConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(573));
    public final Lazy clientCreatedCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 445));

    private final C906830Zb4 getClientCreatedCallback() {
        return (C906830Zb4) this.clientCreatedCallback$delegate.getValue();
    }

    public final LiveUnifyBoxConfig getUnifyBoxConfig() {
        return (LiveUnifyBoxConfig) this.unifyBoxConfig$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.player.stratege.ILivePlayerStrategyService
    public void start() {
        ALogger.i("LivePlayerStrategyService", "started listen player create");
        LivePlayer.playerService().registerPlayerEventObserver(getClientCreatedCallback());
    }

    public LivePlayerStrategyService() {
        ServiceManager.registerService(ILivePlayerStrategyService.class, this);
        this.noStrategyMark = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("no_strategy", ProfileManager.VERSION));
        this.noVolumeGainMark = -99;
    }

    public final void setAudioChannelExpandParams(ILivePlayerClient iLivePlayerClient) {
        String str;
        LiveData factor$default;
        Map map;
        C906840Zb5 c906840Zb5;
        if (Intrinsics.areEqual(iLivePlayerClient.context().LIZIZ, C0ZP4.LIZIZ)) {
            str = "audio_channel_expand";
        } else {
            str = "preview_audio_channel_expand";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new client created callback, faName:");
        sb.append(str);
        ALogger.i("LivePlayerStrategyService", StringBuilderCache.release(sb));
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, this.noStrategyMark, false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null && (!map.isEmpty()) && !Intrinsics.areEqual(map, this.noStrategyMark) && (c906840Zb5 = (C906840Zb5) GsonProtectorUtils.fromJson(GsonHelper.get(), map.toString(), C906840Zb5.class)) != null) {
            C905990ZZi c905990ZZi = new C905990ZZi();
            Boolean boolLIZIZ = c906840Zb5.LIZIZ();
            if (boolLIZIZ != null) {
                c905990ZZi.LIZ = boolLIZIZ.booleanValue();
            }
            Integer numLIZ = c906840Zb5.LIZ();
            if (numLIZ != null) {
                c905990ZZi.LIZIZ = numLIZ.intValue();
            }
            Float fLIZJ = c906840Zb5.LIZJ();
            if (fLIZJ != null) {
                c905990ZZi.LIZLLL = fLIZJ.floatValue();
            }
            Integer numLIZLLL = c906840Zb5.LIZLLL();
            if (numLIZLLL != null) {
                c905990ZZi.LIZJ = numLIZLLL.intValue();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set Audio Channel Expand Params ");
            sb2.append(c906840Zb5.LIZIZ());
            sb2.append(" params.audioPosition ");
            sb2.append(c906840Zb5.LIZ());
            sb2.append(" params.mixRatio ");
            sb2.append(c906840Zb5.LIZJ());
            sb2.append(" params.isLeftRmsBigger ");
            sb2.append(c906840Zb5.LIZLLL());
            ALogger.i("LivePlayerStrategyService", StringBuilderCache.release(sb2));
            iLivePlayerClient.setAudioChannelExpand(c905990ZZi);
        }
    }

    public final void setVolumeSoftGain(ILivePlayerClient iLivePlayerClient) {
        String str;
        int iIntValue;
        LiveData factor$default;
        Integer num;
        String strLIZ = iLivePlayerClient.context().LIZIZ.LIZ();
        if (Intrinsics.areEqual(strLIZ, "inner_draw")) {
            str = "inner_player_audio_gain_config";
        } else if (Intrinsics.areEqual(strLIZ, "feed_preview")) {
            str = "preview_player_audio_gain_config";
        } else {
            str = "";
        }
        boolean z = true;
        if (str.length() == 0) {
            return;
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, Integer.valueOf(this.noVolumeGainMark), false, false, 12, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.noVolumeGainMark;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VolumeGain, faName:");
        sb.append(str);
        sb.append(" faValue:");
        sb.append(iIntValue);
        ALogger.i("LivePlayerStrategyService", StringBuilderCache.release(sb));
        if (iIntValue != this.noVolumeGainMark) {
            C906070ZZq c906070ZZq = new C906070ZZq();
            if (iIntValue < 0) {
                z = false;
            }
            c906070ZZq.LIZ = z;
            c906070ZZq.LIZIZ = iIntValue;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set Volume gain params enable:");
            sb2.append(c906070ZZq.LIZ);
            sb2.append(" gain:");
            sb2.append(c906070ZZq.LIZIZ);
            ALogger.i("LivePlayerStrategyService", StringBuilderCache.release(sb2));
            iLivePlayerClient.setVolumeGain(c906070ZZq);
        }
    }

    public final void setVolumeBalanceParams(ILivePlayerClient iLivePlayerClient) {
        String str;
        LiveData factor$default;
        Map map;
        VolumeBalanceParams volumeBalanceParams;
        boolean z;
        Double dValueOf;
        InterfaceC912590ZkM featureManager;
        LiveData factor$default2;
        Object value;
        if (Intrinsics.areEqual(iLivePlayerClient.context().LIZIZ, C0ZP4.LIZIZ)) {
            str = "volume_effect_whole_param";
        } else {
            str = "preview_volume_effect_whole_param";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new client created callback, faName:");
        sb.append(str);
        ALogger.i("LivePlayerStrategyService", StringBuilderCache.release(sb));
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, this.noStrategyMark, false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null && (!map.isEmpty()) && !Intrinsics.areEqual(map, this.noStrategyMark) && (volumeBalanceParams = (VolumeBalanceParams) GsonProtectorUtils.fromJson(GsonHelper.get(), map.toString(), VolumeBalanceParams.class)) != null) {
            Object timeBalanceParams = new TimeBalanceParams();
            IStrategyService iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (iStrategyService2 != null && (factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "volume_time_balance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enableTimeBalance", "false")), false, false, 12, null)) != null && (value = factor$default2.getValue()) != null) {
                timeBalanceParams = GsonProtectorUtils.fromJson(GsonHelper.get(), value.toString(), (Class<Object>) TimeBalanceParams.class);
                Intrinsics.checkNotNullExpressionValue(timeBalanceParams, "fromJson(...)");
            }
            com.bytedance.android.livesdkapi.model.VolumeBalanceParams volumeBalanceParams2 = new com.bytedance.android.livesdkapi.model.VolumeBalanceParams();
            TimeBalanceParams timeBalanceParams2 = (TimeBalanceParams) timeBalanceParams;
            float minTimeBalancePercent = 0.0f;
            if (timeBalanceParams2.getEnableTimeBalance()) {
                Calendar calendar = Calendar.getInstance();
                double d = (calendar.get(11) * 3600) + (calendar.get(12) * 60) + calendar.get(13);
                if (0.0d <= d && d <= 86400.0d) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    dValueOf = Double.valueOf((((((((((((Math.pow(d, 0.0d) * 0.33984020701629486d) + (Math.pow(d, 1.0d) * 1.0765915056337358E-5d)) - (Math.pow(d, 2.0d) * 6.271871194985728E-9d)) + (Math.pow(d, 3.0d) * 1.1528745672884009E-12d)) - (Math.pow(d, 4.0d) * 1.0472323135028948E-16d)) + (Math.pow(d, 5.0d) * 5.444205888171785E-21d)) - (Math.pow(d, 6.0d) * 1.730703927364935E-25d)) + (Math.pow(d, 7.0d) * 3.474092279086343E-30d)) - (Math.pow(d, 8.0d) * 4.4190434443603763E-35d)) + (Math.pow(d, 9.0d) * 3.4531998364382794E-40d)) - (Math.pow(d, 10.0d) * 1.512318391404965E-45d)) + (Math.pow(d, 11.0d) * 2.841611855860551E-51d));
                } else {
                    dValueOf = null;
                }
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    float fFloatValue = ((Number) featureManager.getFeature("current_media_volume_percent", Float.valueOf(-1.0f))).floatValue();
                    if (fFloatValue != -1.0f && fFloatValue != 0.0f && dValueOf != null) {
                        dValueOf.doubleValue();
                        if (dValueOf.doubleValue() <= 1.0d && dValueOf.doubleValue() >= 0.0d) {
                            double d2 = fFloatValue;
                            Double dValueOf2 = Double.valueOf((dValueOf.doubleValue() - d2) / d2);
                            if (dValueOf2 != null) {
                                double dDoubleValue = dValueOf2.doubleValue();
                                minTimeBalancePercent = (float) dDoubleValue;
                                if (minTimeBalancePercent > timeBalanceParams2.getMaxTimeBalancePercent()) {
                                    minTimeBalancePercent = timeBalanceParams2.getMaxTimeBalancePercent();
                                }
                                if (minTimeBalancePercent < timeBalanceParams2.getMinTimeBalancePercent()) {
                                    minTimeBalancePercent = timeBalanceParams2.getMinTimeBalancePercent();
                                }
                                if (new SecureRandom().nextInt(100) <= AnonymousClass0837.LIZ.getValue().intValue()) {
                                    MiddlewareLiveLogger.inst().sendLog("livesdk_live_timebalance_log", MapsKt__MapsKt.mapOf(TuplesKt.to("timebalance", String.valueOf(minTimeBalancePercent)), TuplesKt.to("source_time", String.valueOf(dDoubleValue))), IRoom.class, C274780Aj3.class);
                                }
                            }
                        }
                    }
                }
            }
            Boolean enbaleVolumeBalance = volumeBalanceParams.getEnbaleVolumeBalance();
            if (enbaleVolumeBalance != null) {
                volumeBalanceParams2.setEnableVolumeBalance(enbaleVolumeBalance.booleanValue());
            }
            Float targetLufs = volumeBalanceParams.getTargetLufs();
            if (targetLufs != null) {
                float fFloatValue2 = targetLufs.floatValue();
                if (timeBalanceParams2.getTimeBalanceToLuft()) {
                    volumeBalanceParams2.setVolumeTargetLuft(fFloatValue2 * (1 - minTimeBalancePercent));
                } else {
                    volumeBalanceParams2.setVolumeTargetLuft(fFloatValue2);
                }
            }
            Float predelay = volumeBalanceParams.getPredelay();
            if (predelay != null) {
                volumeBalanceParams2.setPredelay(predelay.floatValue());
                volumeBalanceParams2.setPredelayEnable(true);
            }
            Float pregain = volumeBalanceParams.getPregain();
            if (pregain != null) {
                float fFloatValue3 = pregain.floatValue();
                if (timeBalanceParams2.getTimeBalanceToPregain()) {
                    volumeBalanceParams2.setPregain(fFloatValue3 * (1 + minTimeBalancePercent));
                } else {
                    volumeBalanceParams2.setPregain(fFloatValue3);
                }
                volumeBalanceParams2.setPregainEnable(true);
            }
            Float ratio = volumeBalanceParams.getRatio();
            if (ratio != null) {
                float fFloatValue4 = ratio.floatValue();
                if (timeBalanceParams2.getTimeBalanceToRatio()) {
                    volumeBalanceParams2.setRatio(fFloatValue4 * (1 - minTimeBalancePercent));
                } else {
                    volumeBalanceParams2.setRatio(fFloatValue4);
                }
                volumeBalanceParams2.setRatioEnable(true);
            }
            Float threshold = volumeBalanceParams.getThreshold();
            if (threshold != null) {
                float fFloatValue5 = threshold.floatValue();
                if (timeBalanceParams2.getTimeBalanceToThreshold()) {
                    volumeBalanceParams2.setThresold(fFloatValue5 * (1 - minTimeBalancePercent));
                } else {
                    volumeBalanceParams2.setThresold(fFloatValue5);
                }
                volumeBalanceParams2.setThresoldEnable(true);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set Volume balance params ");
            sb2.append(volumeBalanceParams.getTargetLufs());
            sb2.append(" params.pregain ");
            sb2.append(volumeBalanceParams.getPregain());
            sb2.append(" params.ratio ");
            sb2.append(volumeBalanceParams.getRatio());
            sb2.append(" params.threshold ");
            sb2.append(volumeBalanceParams.getThreshold());
            ALogger.i("LivePlayerStrategyService", StringBuilderCache.release(sb2));
            iLivePlayerClient.setVolumeBalanceParams(volumeBalanceParams2);
        }
    }
}
