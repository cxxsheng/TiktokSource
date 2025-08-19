package com.ss.android.ugc.aweme.external;

import X.AnonymousClass0155;
import X.C017M;
import X.C019J;
import X.C019L;
import X.C019M;
import X.C019P;
import X.C019R;
import X.C019V;
import X.C01BJ;
import X.C01BK;
import X.C0L8U;
import X.C0RD4;
import X.C0RDX;
import X.C0RE1;
import X.C0RGT;
import X.C0ROV;
import X.C0RR0;
import X.C0RR1;
import X.C0RR7;
import X.C1340020krl;
import X.C1FNH;
import X.C2061907vi;
import X.C221300mW;
import X.C221400mX;
import X.C301700zU;
import X.C302200zZ;
import X.C3125012y;
import X.C3159014g;
import X.C3166014n;
import X.C3176014x;
import X.C418301dC;
import X.C592302Co;
import X.C677040QaJ;
import X.C682890Qjk;
import X.C684830Qms;
import X.C686320QpH;
import X.C686960QqJ;
import X.C690440Qvv;
import X.C690550Qw6;
import X.C692310Qyw;
import X.C692510QzG;
import X.C693170R0u;
import X.C694470R5u;
import X.C694840R7f;
import X.C696390RDe;
import X.C696500RDp;
import X.C696540RDt;
import X.C696560RDv;
import X.C696570RDw;
import X.C696580RDx;
import X.C696590RDy;
import X.C696600RDz;
import X.C699470RPa;
import X.C699480RPb;
import X.C699960RQx;
import X.C699970RQy;
import X.C704610Rdg;
import X.C705050ReO;
import X.C742300SxN;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.album.settings.AlbumOtherPerfOptimize;
import com.ss.android.ugc.aweme.component.BeautyComponentLayerConfig;
import com.ss.android.ugc.aweme.detail.api.CheckDuetReactPermissionApi;
import com.ss.android.ugc.aweme.editframe.InfiniRecordManualRecycleFakeFrame;
import com.ss.android.ugc.aweme.effect.DowngradeForEffectSlideSlip;
import com.ss.android.ugc.aweme.effect.EnableRecordSlideComponentRefactor;
import com.ss.android.ugc.aweme.experiment.EffectSupportAsyncBlackListExperiment;
import com.ss.android.ugc.aweme.experiment.EnableFontScaleModeInCamera;
import com.ss.android.ugc.aweme.experiment.EnableQuickShootOptimizationNeed24;
import com.ss.android.ugc.aweme.experiment.HomepageMallRouteAnimExperiment;
import com.ss.android.ugc.aweme.experiment.RecordRequestOptiPrefetchFilterNExp;
import com.ss.android.ugc.aweme.experiment.SplitShootDefaultTab;
import com.ss.android.ugc.aweme.familiar.aggregation.story.experiment.FamiliarStoryConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.frescomonitor.AmeCameraEnableAccWebImageSwitch;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneBottomTabShow;
import com.ss.android.ugc.aweme.image.ImageAlbumUseTemplateAnchor;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspirePreloadCategory;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionActivityPageChange;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionMainTabClick;
import com.ss.android.ugc.aweme.main.manager.FamiliarLandingLogSwitch;
import com.ss.android.ugc.aweme.musicStream.EffectMusicUseStreamDownload;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.orientation.RecordIconsRotateAnimComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.property.AICreationEnableSuite;
import com.ss.android.ugc.aweme.property.AICreationMultipleStyles;
import com.ss.android.ugc.aweme.property.AICreationPreloadSwitch;
import com.ss.android.ugc.aweme.property.AICreationShowAITab;
import com.ss.android.ugc.aweme.property.AICreationSuperPreload;
import com.ss.android.ugc.aweme.property.EffectPreloadConfig;
import com.ss.android.ugc.aweme.property.EnableAlbumIconShowAll;
import com.ss.android.ugc.aweme.property.EnableDelayOldRecordPrefTask;
import com.ss.android.ugc.aweme.property.EnableEffectAsyncAPI;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarly;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarlyBackground;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport;
import com.ss.android.ugc.aweme.property.EnableRecordChangeRatioRemember;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.EnableRemoveUselessStickerStoragePermissionCheck;
import com.ss.android.ugc.aweme.property.EnableTopbarItemsAlignment;
import com.ss.android.ugc.aweme.property.EnableVECacheGLContext;
import com.ss.android.ugc.aweme.property.EnableVEHook;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBenchV3;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.LoraPortraitSupportManage;
import com.ss.android.ugc.aweme.property.MoveRecordActivityCheckEarly;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.property.RecordAlbumIconLoadOpti;
import com.ss.android.ugc.aweme.property.RecordBeautySwitchBugfix;
import com.ss.android.ugc.aweme.property.RecordDelayConfig;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.property.RecordOutputCategory;
import com.ss.android.ugc.aweme.property.RecordPageComponentDelayTimingFix;
import com.ss.android.ugc.aweme.property.RecordTopTabPaddingOpt;
import com.ss.android.ugc.aweme.property.RecordVideoSizeByBytebench;
import com.ss.android.ugc.aweme.property.SingleCreationLazyMaskView;
import com.ss.android.ugc.aweme.property.SlideSlipBottomPreloadSizeLeft;
import com.ss.android.ugc.aweme.property.SlideSlipBottomPreloadSizeRight;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordSideBar;
import com.ss.android.ugc.aweme.property.SupportToolMusicEffectPack;
import com.ss.android.ugc.aweme.property.ToolDeleteRecordFile;
import com.ss.android.ugc.aweme.property.ToolDisableBeautyLog;
import com.ss.android.ugc.aweme.property.ToolDisableBytenBenchEvent;
import com.ss.android.ugc.aweme.property.ToolDisablePreloadMediaNotCreate;
import com.ss.android.ugc.aweme.property.ToolDisableSupportRestore;
import com.ss.android.ugc.aweme.property.ToolEffectHorizonSlideAutoOpen;
import com.ss.android.ugc.aweme.property.ToolLowEndLazyUiComponent;
import com.ss.android.ugc.aweme.property.ToolLowEndOptimizeStateDispatch;
import com.ss.android.ugc.aweme.property.ToolNitaPreLoadPublishView;
import com.ss.android.ugc.aweme.property.ToolOptiRecordAnim;
import com.ss.android.ugc.aweme.property.ToolOptiRecordLiveTask;
import com.ss.android.ugc.aweme.property.ToolPerformanceRecordPowerStatistic;
import com.ss.android.ugc.aweme.property.ToolPreLoadEditPublishConfig;
import com.ss.android.ugc.aweme.property.ToolRecordCameraBackLazyBeautyComponent;
import com.ss.android.ugc.aweme.property.ToolRecordFakeFrameDriveBeauty;
import com.ss.android.ugc.aweme.property.ToolRecordFirstFrameEndNumber;
import com.ss.android.ugc.aweme.property.ToolRecordFirstFrameOptIntent;
import com.ss.android.ugc.aweme.property.ToolRecordGlReadyCheckCameraOpenState;
import com.ss.android.ugc.aweme.property.ToolRecordOptBeautyReportLiteMob;
import com.ss.android.ugc.aweme.property.ToolRecordOptFirstFrame;
import com.ss.android.ugc.aweme.property.ToolRecordPreInitDelAudioPermissionChecker;
import com.ss.android.ugc.aweme.property.ToolRecordPreInitVeRecorder;
import com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile;
import com.ss.android.ugc.aweme.property.ToolSingleCreationDebugForceCheck;
import com.ss.android.ugc.aweme.property.ToolSurfaceSizeCalculate;
import com.ss.android.ugc.aweme.property.ToolsBtmSDKAbRevert;
import com.ss.android.ugc.aweme.property.ToolsOptRedundantStopPreview;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorage;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorageAmountMB;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorageIgnoreOldStrategy;
import com.ss.android.ugc.aweme.property.ToolsVqMobReportHDShot;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.services.AVSettingsServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IShortVideoConfig;
import com.ss.android.ugc.aweme.services.config.ShortVideoConfigImpl;
import com.ss.android.ugc.aweme.services.external.ICacheService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.external.IPrivacyConfig;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.setting.CameraKitEnableVEBusinessApi;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.setting.DeleteEffectMetaInfoAndEffectImage;
import com.ss.android.ugc.aweme.setting.EffectSDKOptimizeMainSwitch;
import com.ss.android.ugc.aweme.setting.EnableARCore;
import com.ss.android.ugc.aweme.setting.EnableImport10BitByteVC1Video;
import com.ss.android.ugc.aweme.setting.EnableRecordToolbarHideText;
import com.ss.android.ugc.aweme.setting.EnableSATCamera;
import com.ss.android.ugc.aweme.setting.EnableShoot3MinOptimize;
import com.ss.android.ugc.aweme.setting.EpByteBenchExtraParamsAB;
import com.ss.android.ugc.aweme.setting.SmartVideoEntrance;
import com.ss.android.ugc.aweme.setting.ToolRecordDownFps;
import com.ss.android.ugc.aweme.setting.performance.RecordPageSurfaceOpt;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.shortvideo.audio.MicWithMusicDelayAdjustment;
import com.ss.android.ugc.aweme.shortvideo.config.RecordLegoExecutionStrategy;
import com.ss.android.ugc.aweme.shortvideo.config.RecordPageComponentDelayTimingShootWay;
import com.ss.android.ugc.aweme.shortvideo.config.RecordPageComponentDelayTimingTimeout;
import com.ss.android.ugc.aweme.shortvideo.config.RecordPageComponentDelayTimingTimeoutTime;
import com.ss.android.ugc.aweme.shortvideo.config.RecordTabMainShootTextModePreConditionExp;
import com.ss.android.ugc.aweme.shortvideo.config.UserInitCameraFacing;
import com.ss.android.ugc.aweme.shortvideo.duet.CheckDuetReactPermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.gesture.RecordGestureOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.performance.EnableOptimizeRecordAlbumPreload;
import com.ss.android.ugc.aweme.shortvideo.performance.OptimizeOpenCameraLogic;
import com.ss.android.ugc.aweme.shortvideo.performance.OptimizeStickerEntranceLogic;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitorSwitch;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.preload.AddFeedRecommendScoreToShoot;
import com.ss.android.ugc.aweme.shortvideo.shootmode.RecordTabShootModeSwitchStateObserverForever;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.PropShootStickerComponentDirectLoad;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.StickerRecordComponentOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportRecordComponentsLoadOnDemand;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportStickerComponentDelayLoad;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.ToolsRecordPageComponentsLazyLoadFix;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsRecordTabConfig;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EnableRecordVBoost;
import com.ss.android.ugc.aweme.shortvideo.util.performance.RecordFirstFrameBoostAB;
import com.ss.android.ugc.aweme.shortvideo.widget.QuickShootClickRecordTimeLimit1S;
import com.ss.android.ugc.aweme.sticker.beauty.StickerBeautyFilterIntensityExperiment;
import com.ss.android.ugc.aweme.sticker.experiment.StickerIconOptimizeConfig;
import com.ss.android.ugc.aweme.sticker.perf.EnableEffectMemoryPreload;
import com.ss.android.ugc.aweme.sticker.preset.presetOpti.StickerPresetOptimizeExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipMasterConfig;
import com.ss.android.ugc.aweme.story.experiment.QuickShootTabNameSettingV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimShowMoreWithShadow;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimToolbarFadingEdgeLength;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeRecordMaxItemCount;
import com.ss.android.ugc.aweme.toolbar.ToolbarShowAutoMobEnable;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.aweme.utils.StartRecordProcessCache;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAICreationProfileModelDowngradeExp;
import defpackage.PerformanceTestWriteLogExperiment;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ConfigServiceImpl implements IConfigService {
    public static final Lazy<ConfigServiceImpl> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(211));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 296));

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final void userAction(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final IPrivacyConfig privacyConfig() {
        return new IPrivacyConfig() { // from class: X.0TIM
            @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig
            public final IPrivacyConfig.IPermissionSettingItem createPermissionSettingItem(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                final PermissionSettingItem permissionSettingItem = new PermissionSettingItem(context, null);
                return new IPrivacyConfig.IPermissionSettingItem() { // from class: X.0TIL
                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final View asView() {
                        return permissionSettingItem;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final AppCompatTextView getPrivateHint() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(permissionSettingItem, R.id.upc);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        return (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final ImageView getPrivateIcon() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(permissionSettingItem, R.id.upg);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        return (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final void setAllowRecommend(int i) {
                        permissionSettingItem.setAllowRecommend(i);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final void setFromChangePrivacy(boolean z) {
                        permissionSettingItem.setFromChangePrivacy(z);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final void setPermission(int i, List<? extends User> list, int i2) {
                        permissionSettingItem.LJIIIZ(i, list, i2);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionSettingItem
                    public final void setPermission(int i, boolean z, String preventSelfSeeReason) {
                        Intrinsics.checkNotNullParameter(preventSelfSeeReason, "preventSelfSeeReason");
                        PermissionSettingItem permissionSettingItem2 = permissionSettingItem;
                        permissionSettingItem2.p = preventSelfSeeReason;
                        permissionSettingItem2.o = 0;
                        permissionSettingItem2.LJIIIZ(i, null, 0);
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig
            public final CheckDuetReactPermissionResponse checkDuetReactPermission(String awemeId, int i) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                CheckDuetReactPermissionResponse checkDuetReactPermissionResponseBody = ((CheckDuetReactPermissionApi.CheckDuetReactPermissionRequest) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", CheckDuetReactPermissionApi.CheckDuetReactPermissionRequest.class, 1001, null)).checkDuetReactPermission(awemeId, i).execute().body();
                Intrinsics.checkNotNullExpressionValue(checkDuetReactPermissionResponseBody, "body(...)");
                return checkDuetReactPermissionResponseBody;
            }

            @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig
            public final IPrivacyConfig.IPermissionModule createPermissionModule(Activity parent, IPrivacyConfig.IPermissionSettingItem widget, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(widget, "widget");
                View viewAsView = widget.asView();
                Intrinsics.checkNotNull(viewAsView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem");
                final C0THC c0thc = new C0THC(parent, (PermissionSettingItem) viewAsView);
                return new IPrivacyConfig.IPermissionModule() { // from class: X.0TIF
                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final boolean isEnablePublishExclusionExperiment() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final void onSaveInstanceState(Bundle outState) {
                        Intrinsics.checkNotNullParameter(outState, "outState");
                        c0thc.LIZJ(outState);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final void setOnPermissionSetListener(C0TID onPermissionSetListener) {
                        Intrinsics.checkNotNullParameter(onPermissionSetListener, "onPermissionSetListener");
                        c0thc.LJ = onPermissionSetListener;
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final void receivePermissionResult(Intent data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        C0THC c0thc2 = c0thc;
                        c0thc2.getClass();
                        c0thc2.LIZJ.LJIIIZ(data.getIntExtra("extra.PERMISSION", 0), null, 0);
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final void setupByActivity(C0TAY descriptions) {
                        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
                        C0THC c0thc2 = c0thc;
                        c0thc2.LIZJ.LIZ(new C0TIE(c0thc2, descriptions, null, false, null));
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final void restoreSavedInstanceState(Bundle savedInstanceState) {
                        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
                        C0THC c0thc2 = c0thc;
                        c0thc2.getClass();
                        c0thc2.LIZJ.LJIIIZ(savedInstanceState.getInt("permission"), (List) savedInstanceState.getSerializable("excludeUserList"), savedInstanceState.getInt("allowRecommend"));
                    }

                    @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig.IPermissionModule
                    public final void setupByActivity(C0TAY descriptions, String str, boolean z, Aweme aweme) {
                        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
                        C0THC c0thc2 = c0thc;
                        c0thc2.LIZJ.LIZ(new C0TIE(c0thc2, descriptions, str, z, aweme));
                    }
                };
            }

            @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig
            public final void showPermissionDialog(Context context, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(context, "context");
                PublishPermissionUtilsKt.LJII(i, null, null, false, 56);
            }

            @Override // com.ss.android.ugc.aweme.services.external.IPrivacyConfig
            public final boolean showPermissionDialogWithStatus(Context context, int i, int i2, int i3, boolean z) {
                Intrinsics.checkNotNullParameter(context, "context");
                return PublishPermissionUtilsKt.LJII(i, null, null, z, 24);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final IShortVideoConfig shortVideoConfig() {
        return ShortVideoConfigImpl.Companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final IAVSettingsService avsettingsConfig() {
        AVSettingsServiceImpl aVSettingsServiceImpl = AVSettingsServiceImpl.getInstance();
        Intrinsics.checkNotNullExpressionValue(aVSettingsServiceImpl, "getInstance(...)");
        return aVSettingsServiceImpl;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final ICacheService cacheConfig() {
        return (C1FNH) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final void preLoadConfig() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        System.currentTimeMillis();
        Keva.getRepo("launch_to_shoot");
        Keva.getRepo("upload_photomv_tip_keva");
        Keva.getRepo("repo_album_cover_cache");
        Keva.getRepo("red_packet_flash_mob");
        Keva.getRepo("tools_record_tab");
        Keva.getRepo("ck_beauty_keva_store");
        Keva.getRepo("cx_beauty_keva_repo");
        Keva.getRepo("compliance_dialog_confirmed");
        Keva.getRepo("filter_intensity_resId");
        Keva.getRepo("CameraFilterStrategy_Repo");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("filter_intensity", 1);
        Keva.getRepo("Filter_Data_Migration");
        Keva.getRepo("recommend_sticker_according_to_music_keva");
        Keva.getRepo("text_sticker_keva");
        Keva.getRepo("record_ear_back");
        Keva.getRepo("camera_record_tc_effect");
        Keva.getRepo("live_history_repo");
        Keva.getRepo("ulike_repo");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("style_beauty_bubble_repo", 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        Keva.getRepo("repo_quick_shoot");
        Keva.getRepo("privacy_settings_keva");
        System.currentTimeMillis();
        System.currentTimeMillis();
        ExecutionMainTabClick.INSTANCE.value();
        ABImGlobalPlaneBottomTabShow.INSTANCE.isOpen();
        RecordLegoExecutionStrategy.LIZ();
        AddFeedRecommendScoreToShoot.getValue();
        AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable();
        EnableDelayOldRecordPrefTask.LIZ();
        EnableRecordVBoost.LIZ();
        RecordAlbumIconLoadOpti recordAlbumIconLoadOpti = RecordAlbumIconLoadOpti.LIZ;
        Lazy lazy = EnableRecordEffectIconOpti.LIZ;
        EnableInitCameraEarly.LIZ();
        ((Boolean) EnableVEHook.LIZ.getValue()).booleanValue();
        ((Number) ToolbarOptimizeRecordMaxItemCount.LIZ.getValue()).intValue();
        ((Boolean) EnableEffectAsyncAPI.LIZ.getValue()).booleanValue();
        ((Number) EnableVECacheGLContext.LIZ.getValue()).intValue();
        EnableImport10BitByteVC1Video.isEnabled();
        EnableOpenImageQualityReport.LIZ();
        ((Number) RecordPageEnableAndInflater.LIZ.getValue()).intValue();
        MoveRecordActivityCheckEarly.LIZ();
        RecordComponentsPerfExperiment.LIZ();
        EnableInitCameraEarlyBackground.LIZ();
        EnableLargeTransaction.LIZ();
        UserInitCameraFacing.LIZ();
        ((Number) RecordOutputCategory.LIZ.getValue()).intValue();
        RecordVideoSizeByBytebench.LIZ();
        ((Boolean) EnableFontScaleModeInCamera.LIZ.getValue()).booleanValue();
        HomepageMallRouteAnimExperiment.isOpen();
        ((Number) ToolsShootCleanStorageAmountMB.LIZ.getValue()).intValue();
        ToolsShootCleanStorage.LIZ();
        ((Boolean) ToolsShootCleanStorageIgnoreOldStrategy.LIZ.getValue()).booleanValue();
        ExecutionActivityPageChange.INSTANCE.value();
        ((Boolean) AVPerformanceMonitorSwitch.LIZ.getValue()).booleanValue();
        EnableShoot3MinOptimize.enableOptimize();
        C686960QqJ.LIZ(null);
        C0L8U.LIZ();
        ABManager.getInstance().getBooleanValue(true, "tool_enable_edge_ai", 31744, false);
        C692510QzG.LIZ(null);
        SupportRecordComponentsLoadOnDemand.LIZ();
        EnableSATCamera.getValue();
        C019P.LIZ();
        ((Boolean) InfiniRecordManualRecycleFakeFrame.LIZ.getValue()).booleanValue();
        RatioSupport1TO1.LIZ();
        C019V.LIZ();
        ABManager.getInstance().getBooleanValue(true, "start_preview_before_pipeline_ready", 31744, false);
        ToolRecordDownFps.getValue();
        ABManager.getInstance().getBooleanValue(true, "use_enhance_volume", 31744, false);
        ((Boolean) EnableVideoQualityMigrateByteBenchV3.LIZ.getValue()).booleanValue();
        C704610Rdg.LIZ();
        ABManager.getInstance().getIntValue(true, "video_quality_category_index", 31744, 0);
        ((Number) ToolRecordOptFirstFrame.LIZIZ.getValue()).intValue();
        C0RE1.LIZ.LIZ();
        CameraKitEnableVEBusinessApi.INSTANCE.enable();
        ((Boolean) OptimizeStickerEntranceLogic.LIZ.getValue()).booleanValue();
        ((Boolean) EnableOptimizeRecordAlbumPreload.LIZ.getValue()).booleanValue();
        AlbumOtherPerfOptimize.LIZ();
        int i = C699960RQx.LIZ;
        BeautyComponentLayerConfig.LIZ();
        ((Boolean) PropShootStickerComponentDirectLoad.LIZ.getValue()).booleanValue();
        ((Boolean) SupportStickerComponentDelayLoad.LIZ.getValue()).booleanValue();
        ToolsRecordPageComponentsLazyLoadFix.LIZ();
        LoraPortraitSupportManage.LIZ();
        ImageAlbumUseTemplateAnchor.getEnable();
        ((Boolean) AICreationShowAITab.LIZ.getValue()).booleanValue();
        C693170R0u.LIZ();
        ABManager.getInstance().getBooleanValue(true, "enable_tab_camera_leak_check", 31744, false);
        C686320QpH.LIZ.LIZ();
        C682890Qjk.LIZ.LIZ();
        ((Boolean) SlideSlipMasterConfig.LIZ.getValue()).booleanValue();
        C696570RDw.LIZ.LIZ();
        C690440Qvv.LIZ.LIZ();
        ((Boolean) MicWithMusicDelayAdjustment.LIZ.getValue()).booleanValue();
        EnableLivePhoto.LIZIZ();
        C0RDX.LIZ();
        C01BJ.LIZ();
        C01BK.LIZ();
        C692310Qyw.LIZ(null);
        AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan();
        AvOutsideServiceImpl.LIZ().abTestService().abScanQuestionEnable();
        C3176014x.LIZ();
        C696600RDz.LIZ.LIZ();
        C696580RDx.LIZ.LIZ();
        C696560RDv.LIZ.LIZ();
        C696540RDt.LIZ.LIZ();
        C696590RDy.LIZ.LIZ();
        ToolbarOptimShowMoreWithShadow.LIZ();
        ((Number) ToolbarOptimToolbarFadingEdgeLength.LIZ.getValue()).intValue();
        EnableAlbumIconShowAll.LIZ();
        C019L.LIZ();
        int i2 = C684830Qms.LIZ;
        ((Number) QuickShootClickRecordTimeLimit1S.LIZ.getValue()).intValue();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).externalFamiliarService().disableLivePodcastApi();
        SplitShootDefaultTab.LIZ();
        ((Boolean) ToolRecordOptBeautyReportLiteMob.LIZ.getValue()).booleanValue();
        SearchVisionScanNewPageEnable.INSTANCE.getEnable();
        boolean z = C699470RPa.LIZ;
        int i3 = C221300mW.LIZ;
        boolean z2 = C699480RPb.LIZ;
        int i4 = C221400mX.LIZ;
        EffectPreloadConfig.LIZ();
        RecordDelayConfig.LIZ();
        EffectSDKOptimizeMainSwitch.open();
        EpByteBenchExtraParamsAB.isEnabled();
        boolean z3 = C0RGT.LIZ;
        ((Boolean) DowngradeForEffectSlideSlip.LIZ.getValue()).booleanValue();
        C3166014n.LIZ();
        C1340020krl.LIZ();
        EnableEffectMemoryPreload.LIZ();
        ((Boolean) EnableRecordChangeRatioRemember.LIZ.getValue()).booleanValue();
        ((Boolean) OptimizeOpenCameraLogic.LIZ.getValue()).booleanValue();
        QuickShootTabNameSettingV2.LIZ();
        C592302Co.LIZ();
        C677040QaJ.LIZ();
        ABManager.getInstance().getBooleanValue(true, "studio_optim_sidebar_render_time_disable_animation", 31744, false);
        SmartVideoEntrance.withSmartVideo();
        FixCameraPerformanceStatistic.LIZ();
        ABManager.getInstance().getBooleanValue(true, "opt_moment_boolean_lock", 31744, false);
        ToolPerformanceRecordPowerStatistic.LIZ();
        AICreationPreloadSwitch.LIZ();
        PerformanceTestWriteLogExperiment.enabled();
        MusicSupportStreamDownload.LIZ();
        EffectMusicUseStreamDownload.LIZ();
        C699970RQy.LIZ();
        RecordRequestOptiPrefetchFilterNExp.LIZ();
        boolean z4 = C0RR0.LIZ;
        int i5 = C3125012y.LIZ;
        ((Number) SlideSlipBottomPreloadSizeLeft.LIZ.getValue()).intValue();
        ((Number) SlideSlipBottomPreloadSizeRight.LIZ.getValue()).intValue();
        boolean z5 = C0RR7.LIZ;
        AvOutsideServiceImpl.LIZ().abTestService().abIMBlockBusinessEffect();
        AvOutsideServiceImpl.LIZ().abTestService().abAsyncAIGCSticker();
        ABManager.getInstance().getIntValue(true, "resize_storage_usage", 31744, 0);
        boolean z6 = C0RR1.LIZ;
        ((Boolean) SupportToolMusicEffectPack.LIZ.getValue()).booleanValue();
        ((Boolean) EnableRemoveUselessStickerStoragePermissionCheck.LIZ.getValue()).booleanValue();
        AICreationAddEnable.LIZ();
        C019R.LIZ();
        AICreationSuperPreload.LIZ();
        AICreationEnableSuite.LIZ();
        AICreationMultipleStyles.LIZ();
        ABManager.getInstance().getBooleanValue(true, "force_pre_download_font", 31744, false);
        RecordPageComponentDelayTimingTimeoutTime.LIZ();
        RecordPageComponentDelayTimingTimeout.LIZ();
        ToolRecordPreInitVeRecorder.LIZ();
        ((Number) ToolRecordFirstFrameEndNumber.LIZ.getValue()).intValue();
        ((Boolean) ToolRecordPreInitDelAudioPermissionChecker.LIZ.getValue()).booleanValue();
        ToolRecordUnifyDeleteEffectFile.LIZ(1);
        ((Boolean) ToolRecordFakeFrameDriveBeauty.LIZLLL.getValue()).booleanValue();
        ((Boolean) RecordPageComponentDelayTimingFix.LIZ.getValue()).booleanValue();
        Lazy lazy2 = SCreationConfig.LIZ;
        SCreationConfig.LIZLLL();
        ((Boolean) SCreationConfig.LJIIZILJ.getValue()).booleanValue();
        ((Boolean) SCreationConfig.LJJI.getValue()).booleanValue();
        SCreationConfig.LJ();
        ((Boolean) SCreationConfig.LJJII.getValue()).booleanValue();
        ((Boolean) SCreationConfig.LJIJI.getValue()).booleanValue();
        SCreationConfig.LIZIZ();
        SCreationConfig.LJIIIIZZ();
        ((Boolean) SCreationConfig.LJJIJIIJIL.getValue()).booleanValue();
        ((Boolean) ToolDisableBytenBenchEvent.LIZ.getValue()).booleanValue();
        ToolSurfaceSizeCalculate.LIZ();
        ((Boolean) ToolDeleteRecordFile.LIZ.getValue()).booleanValue();
        ((Boolean) ToolDisableBeautyLog.LIZ.getValue()).booleanValue();
        SingleCreationLazyMaskView.LIZ();
        ((Boolean) ToolDisablePreloadMediaNotCreate.LIZ.getValue()).booleanValue();
        ToolDisableSupportRestore.LIZ();
        ToolNitaPreLoadPublishView.LIZ();
        ((Number) ToolPreLoadEditPublishConfig.LIZ.getValue()).intValue();
        ((Boolean) ToolsOptRedundantStopPreview.LIZ.getValue()).booleanValue();
        ((Boolean) EnableQuickShootOptimizationNeed24.LIZ.getValue()).booleanValue();
        RecordFirstFrameBoostAB.LIZIZ.getValue();
        ToolLowEndLazyUiComponent.LIZIZ.getValue();
        ToolLowEndOptimizeStateDispatch.LIZ();
        if (((Boolean) SCreationConfig.LJJIII.getValue()).booleanValue()) {
            EditorPerfOptSwitch.LIZ();
            EnableLargeTransactionNotReplaceIntent.LIZ();
            ((Boolean) ToolRecordCameraBackLazyBeautyComponent.LIZ.getValue()).booleanValue();
            ((Boolean) ToolsBtmSDKAbRevert.LIZ.getValue()).booleanValue();
            ((Boolean) SCreationConfig.LJIJJLI.getValue()).booleanValue();
            RecordMicrophoneOpt.LIZ();
            DeleteEffectMetaInfoAndEffectImage.delete();
            ((Boolean) ToolRecordGlReadyCheckCameraOpenState.LIZ.getValue()).booleanValue();
            ((Boolean) ToolsVqMobReportHDShot.LIZ.getValue()).booleanValue();
            AmeCameraEnableAccWebImageSwitch.LIZ();
            if (!((Boolean) RecordTabMainShootTextModePreConditionExp.LIZ.getValue()).booleanValue()) {
                FriendsDailyUtils.INSTANCE.getClass();
                FriendsDailyUtils.LIZ();
            }
            ((Boolean) RecordIconsRotateAnimComponent.RecordSupportLandscapeEnable.LIZ.getValue()).booleanValue();
            EnableRecordSlideComponentRefactor.LIZ();
            RecordLivePhotoOptimize.LIZ();
            C696500RDp.LIZ.LIZ();
            ((Boolean) StudioCreateCameraSpecificationsRecordSideBar.LIZ.getValue()).booleanValue();
            ((Boolean) ToolbarShowAutoMobEnable.LIZ.getValue()).booleanValue();
            RecordLivePhotoShootButtonStyleB.LIZ();
            ((Boolean) RecordTabShootModeSwitchStateObserverForever.LIZ.getValue()).booleanValue();
            RecordTopTabPaddingOpt.LIZ();
            ((Boolean) RecordBeautySwitchBugfix.LIZ.getValue()).booleanValue();
            ((Boolean) AVScreenAdaptPresenter.FixPadScreenOrientation.LIZ.getValue()).booleanValue();
            EnableTopbarItemsAlignment.LIZ();
            ((Boolean) RecordInspirePreloadCategory.LIZ.getValue()).booleanValue();
            ((Boolean) ToolsAICreationProfileModelDowngradeExp.LIZ.getValue()).booleanValue();
            ((Boolean) RecordPageSurfaceOpt.LIZ.getValue()).booleanValue();
        }
        ToolRecordFirstFrameOptIntent.LIZIZ();
        ((Boolean) ToolSingleCreationDebugForceCheck.LIZ.getValue()).booleanValue();
        ToolOptiRecordLiveTask.LIZ();
        ((Number) ToolOptiRecordAnim.LIZ.getValue()).intValue();
        ((ToolEffectHorizonSlideAutoOpen.Config) ToolEffectHorizonSlideAutoOpen.LIZIZ.getValue()).getEnable();
        System.currentTimeMillis();
        System.currentTimeMillis();
        FamiliarLandingLogSwitch.INSTANCE.isEnable();
        SettingsManager.getInstance().getBooleanValue("feedback_record_enable", true);
        C301700zU.LIZ();
        C019J.LIZ();
        SettingsManager.getInstance().getBooleanValue("enable_moji_update_resources", true);
        ToolsRecordTabConfig.LIZ();
        SettingsManager.getInstance().getIntValue("open_camera_retry_count", 50);
        SettingsManager.getInstance().getIntValue("start_preview_retry_count", 10);
        SettingsManager.getInstance().getBooleanValue("enable_release_capture_result", true);
        Intrinsics.checkNotNullExpressionValue(SettingsManager.getInstance().getStringValue("tools_red_packet_coupon_test", ""), "getStringValue(...)");
        C3159014g.LIZ();
        C694470R5u.LIZ();
        C0RD4.LIZ();
        SettingsManager.getInstance().getBooleanValue("sticker_update_app", false);
        SettingsManager.getInstance().getBooleanValue("enable_large_matting_detect_model", false);
        SettingsManager.getInstance().getBooleanValue("", true);
        C019M.LIZ();
        SettingsManager.getInstance().getBooleanValue("enable_hq_vframe", false);
        SettingsManager.getInstance().getIntValue("avtools_camera_focus_time_limit", CameraPositionSearchWaitTime.DEFAULT);
        EnableARCore.getValue();
        C705050ReO.LIZ();
        C418301dC.LIZ();
        SettingsManager.getInstance().getIntValue("video_quality", 18);
        C017M.LIZ();
        SettingsManager.getInstance().getIntValue("record_open_high_profile", 1);
        C302200zZ.LIZ();
        SettingsManager.getInstance().getBooleanValue("enable_use_effect", true);
        StickerRecordComponentOptimizeConfig.LIZIZ.getValue();
        FamiliarStoryConfigSetting.getFamiliarStoryConfig();
        RecordGestureOptimizeExperiment.LIZIZ.getValue();
        AnonymousClass0155.LIZ().LIZIZ();
        SlideSlipBottomStickerExperiment.LIZ();
        C696390RDe.LIZ();
        SettingsManager.getInstance().getBooleanValue("enable_query_media_read_count_opt", true);
        String[] strArr = RecordPageComponentDelayTimingShootWay.LIZ;
        C694840R7f.LIZIZ();
        CategoryEffectFetchByPageExperiment.fetchNextPageRow();
        StickerPresetOptimizeExperiment.LIZIZ.getValue();
        ((C0ROV) StickerBeautyFilterIntensityExperiment.LIZIZ.getValue()).LIZ();
        SettingsManager.getInstance().getIntValue("record_bitrate_mode", 1);
        Intrinsics.checkNotNullExpressionValue(SettingsManager.getInstance().getStringValue("text_record_tab_name", "文字"), "getStringValue(...)");
        StickerIconOptimizeConfig.LIZ();
        C690550Qw6.LIZ();
        C742300SxN.LIZ();
        EnableRecordToolbarHideText.INSTANCE.supportHide();
        C2061907vi.LIZ();
        EffectSupportAsyncBlackListExperiment.LIZIZ.getValue();
        System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final void updateServerSettings(IESSettingsProxy iESSettingsProxy) {
        AVSettingsServiceImpl.getInstance().updateServerSettings(iESSettingsProxy);
    }

    public static void LIZIZ(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                LIZIZ(file2.getPath());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IConfigService
    public final void preCheckCameraPermission(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = StartRecordProcessCache.LIZIZ;
        StartRecordProcessCache.LIZJ = "scene_record_first_frame";
        StartRecordProcessCache.LIZ().clear();
        StartRecordProcessCache.LIZ = System.currentTimeMillis();
        CreativePermissionManager.LIZJ(58, context);
        CreativePermissionManager.LJIIIIZZ(58, context);
        CreativePermissionManager.LJIIIZ(58, context);
        if (Build.VERSION.SDK_INT >= 31) {
            str = "android.permission.BLUETOOTH_CONNECT";
        } else {
            str = "android.permission.BLUETOOTH";
        }
        CreativePermissionManager.LJIILJJIL(context, str);
    }

    public static void LIZ(File file, ArrayList arrayList) {
        if (file.exists() && file.isDirectory()) {
            if (arrayList.isEmpty()) {
                LIZIZ(file.getAbsolutePath());
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2.isDirectory()) {
                    if (!arrayList.contains(file2.getName())) {
                        LIZIZ(file2.getAbsolutePath());
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            ThreadPoolHelper.getIOExecutor();
        }
    }
}
