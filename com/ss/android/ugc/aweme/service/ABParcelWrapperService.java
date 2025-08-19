package com.ss.android.ugc.aweme.service;

import X.C112O;
import X.C1147950fry;
import X.C1294060jfd;
import X.C1294080jff;
import X.C16IF;
import X.C1921120zz1;
import X.C199902133h;
import X.C2244811Cmq;
import X.C2248331CsW;
import X.C887703Se;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientPreInitializationConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config;
import com.ss.android.ugc.aweme.aweme_luckydog_api.settings.UgTaskPageData;
import com.ss.android.ugc.aweme.classpreload.experiment.PreloadClassConfig;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.degrade.experiment.BizDegradeConfig;
import com.ss.android.ugc.aweme.experiment.ABGsonParcelOptAB;
import com.ss.android.ugc.aweme.experiment.CommentPreloadConfig;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.experiment.LaunchConfig;
import com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB;
import com.ss.android.ugc.aweme.familiar.setting.PrivacyMapConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeatureSequenceReportList;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.PredictInfoData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.PredictInfoProviderKeyMap;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceMobProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SequenceMobProviderConfigData;
import com.ss.android.ugc.aweme.ipc.NetInfoOptAB;
import com.ss.android.ugc.aweme.ipc.NetInfoOptConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartFeedLoadMoreExperiment;
import com.ss.android.ugc.aweme.ml.ab.SmartFeedLoadMoreStrategyConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartPreloadExperiment;
import com.ss.android.ugc.aweme.ml.ab.SmartVolumeAdjustmentConfig;
import com.ss.android.ugc.aweme.player.ab.abs.DynamicOptionConfig;
import com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.utils.ABParcelWrapperManager;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ABParcelWrapperService implements IABParcelWrapperService {
    public static volatile ABParcelWrapperService LIZIZ;

    public static ABParcelWrapperService LIZLLL() {
        if (LIZIZ == null) {
            synchronized (ABParcelWrapperService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ABParcelWrapperService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IABParcelWrapperService
    public final void update() {
        Pair pair;
        Pair pair2;
        Pair pair3;
        Pair pair4;
        Pair pair5;
        Pair pair6;
        Pair pair7;
        Pair pair8;
        Pair pair9;
        Pair pair10;
        Pair pair11;
        Pair pair12;
        Pair pair13;
        Pair pair14;
        Pair pair15;
        byte[] bArr = ABParcelWrapperManager.LIZ;
        if (ABGsonParcelOptAB.LIZ()) {
            C887703Se c887703Se = IABParcelWrapperService.LIZ;
            Boolean bool = Boolean.FALSE;
            ABManager aBManager = ABManager.getInstance();
            PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp = PlayerAbDynamicOptionKeysExp.LIZ;
            Pair pair16 = new Pair(bool, aBManager.getValueSafely(true, "player_dynamic_option_config", 31744, DynamicOptionConfig.class, null));
            c887703Se.getClass();
            C887703Se.LIZ().LIZJ(PlayerAbDynamicOptionKeysExp.class, DynamicOptionConfig.class, pair16.getSecond(), ((Boolean) pair16.getFirst()).booleanValue());
            ABManager aBManager2 = ABManager.getInstance();
            CommentPreloadConfig commentPreloadConfig = CommentPreloadOptAB.LIZIZ;
            Object valueSafely = aBManager2.getValueSafely(true, "comment_preload_opt_ab_v2", 31744, CommentPreloadConfig.class, commentPreloadConfig);
            CommentPreloadOptAB.LIZ.getClass();
            if (valueSafely != null && commentPreloadConfig == valueSafely) {
                pair = new Pair(Boolean.TRUE, valueSafely);
            } else {
                pair = new Pair(bool, valueSafely);
            }
            C887703Se.LIZ().LIZJ(CommentPreloadOptAB.class, CommentPreloadConfig.class, pair.getSecond(), ((Boolean) pair.getFirst()).booleanValue());
            ABManager aBManager3 = ABManager.getInstance();
            LaunchConfig launchConfig = VideoDetailLaunchOptAB.LIZIZ;
            Object valueSafely2 = aBManager3.getValueSafely(true, "video_detail_launch_opt_v5_ab", 31744, LaunchConfig.class, launchConfig);
            VideoDetailLaunchOptAB.LIZ.getClass();
            if (valueSafely2 != null && launchConfig == valueSafely2) {
                pair2 = new Pair(Boolean.TRUE, valueSafely2);
            } else {
                pair2 = new Pair(bool, valueSafely2);
            }
            C887703Se.LIZ().LIZJ(VideoDetailLaunchOptAB.class, LaunchConfig.class, pair2.getSecond(), ((Boolean) pair2.getFirst()).booleanValue());
            ABManager aBManager4 = ABManager.getInstance();
            Object obj = C2248331CsW.LIZ;
            Object valueSafely3 = aBManager4.getValueSafely(true, "preload_class_config", 31744, PreloadClassConfig[].class, obj);
            if (valueSafely3 != null && obj == valueSafely3) {
                pair3 = new Pair(Boolean.TRUE, valueSafely3);
            } else {
                pair3 = new Pair(bool, valueSafely3);
            }
            C887703Se.LIZ().LIZJ(C2248331CsW.class, PreloadClassConfig[].class, pair3.getSecond(), ((Boolean) pair3.getFirst()).booleanValue());
            Object valueSafely4 = ABManager.getInstance().getValueSafely(true, "ipc_net_opt", 31744, NetInfoOptConfig.class, NetInfoOptAB.f47default);
            NetInfoOptConfig netInfoOptConfig = NetInfoOptAB.INSTANCE.getDefault();
            if (valueSafely4 != null && netInfoOptConfig == valueSafely4) {
                pair4 = new Pair(Boolean.TRUE, valueSafely4);
            } else {
                pair4 = new Pair(bool, valueSafely4);
            }
            C887703Se.LIZ().LIZJ(NetInfoOptAB.class, NetInfoOptConfig.class, pair4.getSecond(), ((Boolean) pair4.getFirst()).booleanValue());
            ABManager aBManager5 = ABManager.getInstance();
            ViewPagerOnPageChange2Config viewPagerOnPageChange2Config = C2244811Cmq.LIZIZ;
            Object valueSafely5 = aBManager5.getValueSafely(true, "view_pager_on_change2_opt", 31744, ViewPagerOnPageChange2Config.class, viewPagerOnPageChange2Config);
            C2244811Cmq.LIZ.getClass();
            if (valueSafely5 != null && viewPagerOnPageChange2Config == valueSafely5) {
                pair5 = new Pair(Boolean.TRUE, valueSafely5);
            } else {
                pair5 = new Pair(bool, valueSafely5);
            }
            C887703Se.LIZ().LIZJ(C2244811Cmq.class, ViewPagerOnPageChange2Config.class, pair5.getSecond(), ((Boolean) pair5.getFirst()).booleanValue());
            ABManager aBManager6 = ABManager.getInstance();
            BizDegradeConfig bizDegradeConfig = C1294060jfd.LIZIZ;
            Object valueSafely6 = aBManager6.getValueSafely(true, "biz_degrade_exp", 31744, BizDegradeConfig.class, bizDegradeConfig);
            C1294060jfd.LIZ.getClass();
            if (valueSafely6 != null && bizDegradeConfig == valueSafely6) {
                pair6 = new Pair(Boolean.TRUE, valueSafely6);
            } else {
                pair6 = new Pair(bool, valueSafely6);
            }
            C887703Se.LIZ().LIZJ(C1294060jfd.class, BizDegradeConfig.class, pair6.getSecond(), ((Boolean) pair6.getFirst()).booleanValue());
            Pair pair17 = new Pair(bool, ABManager.getInstance().getValueSafely(true, "playtime_ml", 31744, SmartPreloadExperiment.SmartPreloadModel.class, null));
            C887703Se.LIZ().LIZJ(SmartPreloadExperiment.class, SmartPreloadExperiment.SmartPreloadModel.class, pair17.getSecond(), ((Boolean) pair17.getFirst()).booleanValue());
            Pair pair18 = new Pair(bool, ABManager.getInstance().getValueSafely(true, "feed_load_more_ml", 31744, SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel.class, null));
            C887703Se.LIZ().LIZJ(SmartFeedLoadMoreExperiment.class, SmartFeedLoadMoreExperiment.SmartFeedLoadMoreMLModel.class, pair18.getSecond(), ((Boolean) pair18.getFirst()).booleanValue());
            Pair pair19 = new Pair(bool, ABManager.getInstance().getValueSafely(true, "feed_load_more_strategy", 31744, SmartFeedLoadMoreStrategyConfig.class, null));
            C887703Se.LIZ().LIZJ(C1294080jff.class, SmartFeedLoadMoreStrategyConfig.class, pair19.getSecond(), ((Boolean) pair19.getFirst()).booleanValue());
            Pair pair20 = new Pair(bool, ABManager.getInstance().getValueSafely(true, "smart_volume_adjustment", 31744, SmartVolumeAdjustmentConfig.class, null));
            C887703Se.LIZ().LIZJ(C199902133h.class, SmartVolumeAdjustmentConfig.class, pair20.getSecond(), ((Boolean) pair20.getFirst()).booleanValue());
            ABManager aBManager7 = ABManager.getInstance();
            SmartClientPreInitializationConfig.TimeAndPriority timeAndPriority = SmartClientPreInitializationConfig.LIZIZ;
            Object valueSafely7 = aBManager7.getValueSafely(true, "smart_client_pre_initialization_config", 31744, SmartClientPreInitializationConfig.TimeAndPriority.class, timeAndPriority);
            SmartClientPreInitializationConfig.LIZ.getClass();
            if (valueSafely7 != null && timeAndPriority == valueSafely7) {
                pair7 = new Pair(Boolean.TRUE, valueSafely7);
            } else {
                pair7 = new Pair(bool, valueSafely7);
            }
            C887703Se.LIZ().LIZJ(SmartClientPreInitializationConfig.class, SmartClientPreInitializationConfig.TimeAndPriority.class, pair7.getSecond(), ((Boolean) pair7.getFirst()).booleanValue());
            SettingsManager settingsManager = SettingsManager.getInstance();
            Object obj2 = PredictInfoProviderKeyMap.LIZIZ;
            Object valueSafely8 = settingsManager.getValueSafely("predict_info__map_config", PredictInfoData[].class, obj2);
            PredictInfoProviderKeyMap.LIZ.getClass();
            if (valueSafely8 != null && obj2 == valueSafely8) {
                pair8 = new Pair(Boolean.TRUE, valueSafely8);
            } else {
                pair8 = new Pair(bool, valueSafely8);
            }
            C887703Se.LIZ().LIZJ(PredictInfoProviderKeyMap.class, PredictInfoData[].class, pair8.getSecond(), ((Boolean) pair8.getFirst()).booleanValue());
            SettingsManager settingsManager2 = SettingsManager.getInstance();
            Object obj3 = SequenceMobProviderConfig.LIZIZ;
            Object valueSafely9 = settingsManager2.getValueSafely("sequence_mob_provider_config", SequenceMobProviderConfigData[].class, obj3);
            SequenceMobProviderConfig.LIZ.getClass();
            if (valueSafely9 != null && obj3 == valueSafely9) {
                pair9 = new Pair(Boolean.TRUE, valueSafely9);
            } else {
                pair9 = new Pair(bool, valueSafely9);
            }
            C887703Se.LIZ().LIZJ(SequenceMobProviderConfig.class, SequenceMobProviderConfigData[].class, pair9.getSecond(), ((Boolean) pair9.getFirst()).booleanValue());
            SettingsManager settingsManager3 = SettingsManager.getInstance();
            Object obj4 = FeatureSequenceReportList.LIZIZ;
            Object valueSafely10 = settingsManager3.getValueSafely("feature_sequence_list", String[].class, obj4);
            FeatureSequenceReportList.LIZ.getClass();
            if (valueSafely10 != null && obj4 == valueSafely10) {
                pair10 = new Pair(Boolean.TRUE, valueSafely10);
            } else {
                pair10 = new Pair(bool, valueSafely10);
            }
            C887703Se.LIZ().LIZJ(FeatureSequenceReportList.class, String[].class, pair10.getSecond(), ((Boolean) pair10.getFirst()).booleanValue());
            SettingsManager settingsManager4 = SettingsManager.getInstance();
            PrivacyMapConfig privacyMapConfig = C112O.LIZIZ;
            Object valueSafely11 = settingsManager4.getValueSafely("privacy_map_config", PrivacyMapConfig.class, privacyMapConfig);
            C112O.LIZ.getClass();
            if (valueSafely11 != null && privacyMapConfig == valueSafely11) {
                pair11 = new Pair(Boolean.TRUE, valueSafely11);
            } else {
                pair11 = new Pair(bool, valueSafely11);
            }
            C887703Se.LIZ().LIZJ(C112O.class, PrivacyMapConfig.class, pair11.getSecond(), ((Boolean) pair11.getFirst()).booleanValue());
            Object valueSafely12 = SettingsManager.getInstance().getValueSafely("im_db_reconstruct_setting", IMDBReconstructSettingConfig.class, IMDBReconstructSetting.DEFAULT);
            IMDBReconstructSettingConfig iMDBReconstructSettingConfig = IMDBReconstructSetting.INSTANCE.getDEFAULT();
            if (valueSafely12 != null && iMDBReconstructSettingConfig == valueSafely12) {
                pair12 = new Pair(Boolean.TRUE, valueSafely12);
            } else {
                pair12 = new Pair(bool, valueSafely12);
            }
            C887703Se.LIZ().LIZJ(IMDBReconstructSetting.class, IMDBReconstructSettingConfig.class, pair12.getSecond(), ((Boolean) pair12.getFirst()).booleanValue());
            SettingsManager settingsManager5 = SettingsManager.getInstance();
            C1921120zz1 c1921120zz1 = C1921120zz1.LIZ;
            Pair pair21 = new Pair(bool, settingsManager5.getValueSafely("ecom_mall_icon_config", MallTabIconConfig.class, null));
            C887703Se.LIZ().LIZJ(C1921120zz1.class, MallTabIconConfig.class, pair21.getSecond(), ((Boolean) pair21.getFirst()).booleanValue());
            SettingsManager settingsManager6 = SettingsManager.getInstance();
            UgTaskPageData ugTaskPageData = C1147950fry.LIZIZ;
            Object valueSafely13 = settingsManager6.getValueSafely("aweme_lite_task_tab_ug", UgTaskPageData.class, ugTaskPageData);
            C1147950fry.LIZ.getClass();
            if (valueSafely13 != null && ugTaskPageData == valueSafely13) {
                pair13 = new Pair(Boolean.TRUE, valueSafely13);
            } else {
                pair13 = new Pair(bool, valueSafely13);
            }
            C887703Se.LIZ().LIZJ(C1147950fry.class, UgTaskPageData.class, pair13.getSecond(), ((Boolean) pair13.getFirst()).booleanValue());
            SettingsManager settingsManager7 = SettingsManager.getInstance();
            PoiSetting poiSetting = C16IF.LIZ;
            Object valueSafely14 = settingsManager7.getValueSafely("poi_setting", PoiSetting.class, poiSetting);
            if (valueSafely14 != null && poiSetting == valueSafely14) {
                pair14 = new Pair(Boolean.TRUE, valueSafely14);
            } else {
                pair14 = new Pair(bool, valueSafely14);
            }
            C887703Se.LIZ().LIZJ(C16IF.class, PoiSetting.class, pair14.getSecond(), ((Boolean) pair14.getFirst()).booleanValue());
            ABManager aBManager8 = ABManager.getInstance();
            AdPitayaReRankClientAbModel adPitayaReRankClientAbModel = AdPitayaReRankClientAb.LIZIZ;
            Object valueSafely15 = aBManager8.getValueSafely(true, "feed_ad_pitaya_re_rank_client", 31744, AdPitayaReRankClientAbModel.class, adPitayaReRankClientAbModel);
            AdPitayaReRankClientAb.LIZ.getClass();
            if (valueSafely15 != null && adPitayaReRankClientAbModel == valueSafely15) {
                pair15 = new Pair(Boolean.TRUE, valueSafely15);
            } else {
                pair15 = new Pair(bool, valueSafely15);
            }
            C887703Se.LIZ().LIZJ(AdPitayaReRankClientAb.class, AdPitayaReRankClientAbModel.class, pair15.getSecond(), ((Boolean) pair15.getFirst()).booleanValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IABParcelWrapperService
    public final Object LIZ(Class abClazz, Class valueClazz, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(abClazz, "abClazz");
        Intrinsics.checkNotNullParameter(valueClazz, "valueClazz");
        return ABParcelWrapperManager.LIZ(abClazz, valueClazz, obj, true);
    }

    @Override // com.ss.android.ugc.aweme.service.IABParcelWrapperService
    public final Object LIZIZ(boolean z, Class abClazz, Class valueClazz, Object obj) {
        Intrinsics.checkNotNullParameter(abClazz, "abClazz");
        Intrinsics.checkNotNullParameter(valueClazz, "valueClazz");
        return ABParcelWrapperManager.LIZ(abClazz, valueClazz, obj, false);
    }

    @Override // com.ss.android.ugc.aweme.service.IABParcelWrapperService
    public final void LIZJ(Class abClazz, Class valueClazz, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(abClazz, "abClazz");
        Intrinsics.checkNotNullParameter(valueClazz, "valueClazz");
        byte[] bArr = ABParcelWrapperManager.LIZ;
        if (ABGsonParcelOptAB.LIZ()) {
            try {
                String name = valueClazz.getName();
                ConcurrentHashMap<String, Object> concurrentHashMap = ABParcelWrapperManager.LIZIZ;
                if (concurrentHashMap.containsKey(name)) {
                    concurrentHashMap.put(name, obj);
                }
                if (z) {
                    ABParcelWrapperManager.LIZIZ().erase(name);
                    ABParcelWrapperManager.LIZIZ().storeBoolean(ABParcelWrapperManager.LIZJ(name), true);
                    return;
                }
                ABParcelWrapperManager.LIZIZ().erase(ABParcelWrapperManager.LIZJ(name));
                if (obj == null) {
                    ABParcelWrapperManager.LIZIZ().erase(name);
                    return;
                }
                byte[] bArrParcel = AutoParcelManager.getInstance().parcel(obj);
                if (bArrParcel != null && bArrParcel.length != 0) {
                    ABParcelWrapperManager.LIZIZ().storeBytes(name, bArrParcel);
                    if ((((Number) ABGsonParcelOptAB.LIZ.getValue()).intValue() & 2) > 0) {
                        Lazy lazy = ABParcelWrapperManager.LIZJ;
                        if (!Intrinsics.areEqual(((Gson) lazy.getValue()).fromJson(((Gson) lazy.getValue()).toJson(AutoParcelManager.getInstance().unparcel(bArrParcel, valueClazz)), JsonElement.class), ((Gson) lazy.getValue()).fromJson(((Gson) lazy.getValue()).toJson(obj), JsonElement.class))) {
                            throw new RuntimeException(abClazz.getName().concat(": value not right"));
                        }
                        return;
                    }
                    return;
                }
                ABParcelWrapperManager.LIZIZ().erase(name);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.abp1", "u", "java/lang/Throwable", ProfileManager.VERSION);
                if ((((Number) ABGsonParcelOptAB.LIZ.getValue()).intValue() & 2) > 0) {
                    if (th.getCause() != null) {
                        EnsureManager.ensureNotReachHere(th.getCause());
                    } else {
                        EnsureManager.ensureNotReachHere(th);
                    }
                }
            }
        }
    }
}
