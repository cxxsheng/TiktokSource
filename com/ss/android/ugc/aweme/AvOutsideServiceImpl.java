package com.ss.android.ugc.aweme;

import android.app.Activity;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ab.AICreationAddEnable;
import com.ss.android.ugc.aweme.ab.AICreationLoraUgcRefImage;
import com.ss.android.ugc.aweme.ab.AICreationSwitch;
import com.ss.android.ugc.aweme.ab.AIGCNoticeSupportPublishWithoutDraft;
import com.ss.android.ugc.aweme.ab.AIMultiPortraitIMEntrance;
import com.ss.android.ugc.aweme.ab.CameraAppWidgetEffectPathEnabled;
import com.ss.android.ugc.aweme.ab.CameraAppWidgetEffectPathExitSettings;
import com.ss.android.ugc.aweme.ab.CameraAppWidgetEffectPathWhereToShowGuide;
import com.ss.android.ugc.aweme.ab.EffectPreloadResourceBusinessKey;
import com.ss.android.ugc.aweme.ab.EffectPreloadResourceConfig;
import com.ss.android.ugc.aweme.ab.EnableAsyncAIGCSticker;
import com.ss.android.ugc.aweme.ab.ScanQuestionEnableExp;
import com.ss.android.ugc.aweme.ab.SearchVisionQuestionTabEnable;
import com.ss.android.ugc.aweme.ab.ToolRecordPreLoadConfig;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetGuideFrequencySettings;
import com.ss.android.ugc.aweme.services.bean.EffectPathCameraWidgetWhereToShowGuide;
import com.ss.android.ugc.aweme.services.bean.EffectPathExitCountLimitSettings;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideAppMonitorService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideIMService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideNpthService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsidePublishService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService;
import com.ss.android.ugc.aweme.settings.CameraAppWidgetEffectPathGuideFrequency;
import com.ss.android.ugc.aweme.settings.MusicAutoPlayInShootPageFadeOutTime;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AvOutsideServiceImpl implements IAvOutsideService {
    public static volatile AvOutsideServiceImpl LIZ;

    public static AvOutsideServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AvOutsideServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AvOutsideServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideService
    public final IAvOutsideAbService abTestService() {
        return new IAvOutsideAbService() { // from class: X.18Bz
            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final int abCutsameNameText() {
                return 1;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abIMBlockBusinessEffect() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abNewScanByAlgorithm() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abCameraAppWidgetEffectPathEnabled() {
                return CameraAppWidgetEffectPathEnabled.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abHitCameraScan() {
                return C3057010i.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abScanQuestionEnable() {
                return ScanQuestionEnableExp.isOpen();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abAICreationAddEnable() {
                Lazy lazy = AICreationAddEnable.LIZ;
                return ((Boolean) AICreationAddEnable.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abAICreationEnable() {
                Lazy lazy = AICreationSwitch.LIZ;
                return ((Boolean) AICreationSwitch.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abAICreationLoraUgcRefImageEnabled() {
                Lazy lazy = AICreationLoraUgcRefImage.LIZ;
                return ((Boolean) AICreationLoraUgcRefImage.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abAIGCSupportNoticePublishWithoutDraft() {
                return ((Boolean) AIGCNoticeSupportPublishWithoutDraft.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abAILoraMultiPortraitWithFriendsEntrance() {
                Lazy lazy = AIMultiPortraitIMEntrance.LIZ;
                return ((Boolean) AIMultiPortraitIMEntrance.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abAsyncAIGCSticker() {
                Lazy lazy = EnableAsyncAIGCSticker.LIZ;
                return ((Boolean) EnableAsyncAIGCSticker.LIZ.getValue()).booleanValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final EffectPathExitCountLimitSettings abCameraAppWidgetEffectPathExitSettings() {
                EffectPathExitCountLimitSettings effectPathExitCountLimitSettings = CameraAppWidgetEffectPathExitSettings.LIZ;
                return (EffectPathExitCountLimitSettings) CameraAppWidgetEffectPathExitSettings.LIZIZ.getValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final EffectPathCameraWidgetWhereToShowGuide abCameraAppWidgetEffectPathWhereToShowGuide() {
                EffectPathCameraWidgetWhereToShowGuide effectPathCameraWidgetWhereToShowGuide = CameraAppWidgetEffectPathWhereToShowGuide.LIZ;
                return (EffectPathCameraWidgetWhereToShowGuide) CameraAppWidgetEffectPathWhereToShowGuide.LIZIZ.getValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abMvThemeRecordMode() {
                return ABManager.getInstance().getBooleanValue(true, "mv_theme_mode_switch", 31744, false);
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final int abRecordPreLoadConfig() {
                return ((Number) ToolRecordPreLoadConfig.LIZ.getValue()).intValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean enablePreloadEffectBootFinish() {
                if (EffectPreloadResourceConfig.LIZ() == 1 || EffectPreloadResourceConfig.LIZ() == 3) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean needLoginBeforeRecord() {
                return !AccountProxyService.userService().isLogin();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final List<String> preloadEffectList() {
                return (List) EffectPreloadResourceBusinessKey.LIZIZ.getValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean abSearchVisionQuestionTabEnable() {
                if (ScanQuestionEnableExp.isOpen() && SearchVisionQuestionTabEnable.INSTANCE.getEnable()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAbService
            public final boolean enablePreloadEffectPreloadManager() {
                if (EffectPreloadResourceConfig.LIZ() != 2 && EffectPreloadResourceConfig.LIZ() != 3) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideService
    public final IAvOutsideAppMonitorService appMonitorService() {
        return new IAvOutsideAppMonitorService() { // from class: X.19XS
            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideAppMonitorService
            public final Activity getCurrentActivity() {
                return AppMonitor.INSTANCE.getCurrentActivity();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideService
    public final IAvOutsideIMService imService() {
        return new IAvOutsideIMService() { // from class: X.19XT
            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideIMService
            public final String innerPushEnterFrom() {
                IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
                if (imMainProxy != null) {
                    return imMainProxy.getInnerPushEnterFrom();
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideService
    public final IAvOutsideNpthService npthService() {
        return new IAvOutsideNpthService() { // from class: X.0PL5
            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideNpthService
            public final void registerCrashCallback(final Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0PL4
                    @Override // com.bytedance.crash.ICrashCallback
                    public final void onCrash(CrashType type, String str, Thread thread) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        callback.invoke();
                    }
                }, CrashType.ALL);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideService
    public final IAvOutsidePublishService publishService() {
        return new IAvOutsidePublishService() { // from class: X.0l6U
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsidePublishService
            public final boolean appSupportPublish() {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    IaCCreativeTools.get().getIntegration_control().getTools_plugin().getVisible();
                    callResult.value = Boolean.TRUE;
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideService
    public final IAvOutsideSettingService settingsService() {
        return new IAvOutsideSettingService() { // from class: X.18C0
            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
            public final long maxDuetVideoTime() {
                return 180500L;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
            public final EffectPathCameraWidgetGuideFrequencySettings cameraAppWidgetEffectPathGuideFrequency() {
                EffectPathCameraWidgetGuideFrequencySettings effectPathCameraWidgetGuideFrequencySettings = CameraAppWidgetEffectPathGuideFrequency.LIZ;
                return (EffectPathCameraWidgetGuideFrequencySettings) CameraAppWidgetEffectPathGuideFrequency.LIZIZ.getValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
            public final long musicAutoPlayFadeOutDuration() {
                Lazy lazy = MusicAutoPlayInShootPageFadeOutTime.LIZ;
                return ((Number) MusicAutoPlayInShootPageFadeOutTime.LIZ.getValue()).longValue();
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
            public final String getStickerArtistIconTitle() {
                String stringValue = SettingsManager.getInstance().getStringValue("sticker_artist_icon_title", "");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                return stringValue;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
            public final String getStickerArtistIconUrl() {
                String stringValue = SettingsManager.getInstance().getStringValue("sticker_artist_icon_url", "");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                return stringValue;
            }

            @Override // com.ss.android.ugc.aweme.services.outside.IAvOutsideSettingService
            public final String getStickerArtistSmallIconUrl() {
                String stringValue = SettingsManager.getInstance().getStringValue("sticker_artist_small_icon_url", "");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                return stringValue;
            }
        };
    }

    public static IAvOutsideService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAvOutsideService.class, false);
        if (serviceFromMap != null) {
            return (IAvOutsideService) serviceFromMap;
        }
        return LIZIZ();
    }
}
