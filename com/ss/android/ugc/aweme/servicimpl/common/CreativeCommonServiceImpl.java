package com.ss.android.ugc.aweme.servicimpl.common;

import X.AnonymousClass0153;
import X.AnonymousClass0191;
import X.AnonymousClass1165;
import X.C010D;
import X.C011X;
import X.C014Z;
import X.C017S;
import X.C019F;
import X.C019G;
import X.C019H;
import X.C019K;
import X.C019Q;
import X.C019U;
import X.C019W;
import X.C0GHI;
import X.C0QMF;
import X.C0QN4;
import X.C0RE2;
import X.C0RSX;
import X.C0SHI;
import X.C0T04;
import X.C0T4P;
import X.C0TKR;
import X.C0TKW;
import X.C0TRK;
import X.C0TRM;
import X.C0TXV;
import X.C1344890kzc;
import X.C181000g1;
import X.C207100kE;
import X.C207200kF;
import X.C207900kM;
import X.C231200o7;
import X.C238500pI;
import X.C239700pU;
import X.C302700ze;
import X.C302800zf;
import X.C3069010u;
import X.C3070010v;
import X.C3124012x;
import X.C3154014b;
import X.C3161014i;
import X.C3163014k;
import X.C3165014m;
import X.C3168014p;
import X.C3170014r;
import X.C3173014u;
import X.C3210016f;
import X.C331801Aj;
import X.C343401Ev;
import X.C416000GCt;
import X.C535330KsK;
import X.C648760PPz;
import X.C679530QeK;
import X.C703410Rbk;
import X.C703480Rbr;
import X.C703630Rc6;
import X.C705060ReP;
import X.C705070ReQ;
import X.C705090ReS;
import X.C705100ReT;
import X.C715360Rv1;
import X.C720690S8q;
import X.C746640TAl;
import X.C746650TAm;
import X.C746720TAt;
import X.C750690TQa;
import X.C753060TZd;
import X.C758250Ti0;
import X.C764670TsM;
import X.C764680TsN;
import X.C764690TsO;
import X.C764700TsP;
import X.C764710TsQ;
import X.C764720TsR;
import X.C764730TsS;
import X.C764740TsT;
import X.C764750TsU;
import X.C764760TsV;
import X.C764770TsW;
import X.C764780TsX;
import X.C764790TsY;
import X.C764800TsZ;
import X.C764810Tsa;
import X.C764820Tsb;
import X.C764830Tsc;
import X.C764840Tsd;
import X.C764850Tse;
import X.C764860Tsf;
import X.C790330Use;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseRecomConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.dsp.settings.PublishLunaAnchorAutoBindSettings;
import com.ss.android.ugc.aweme.dsp.settings.PublishModifyAnchorSettings;
import com.ss.android.ugc.aweme.editframe.InfiniEditDisableAutoEnhanceOptimize;
import com.ss.android.ugc.aweme.editframe.InfiniEditFrameEventOptimize;
import com.ss.android.ugc.aweme.editframe.InfiniPerformanceMonitorAB;
import com.ss.android.ugc.aweme.editframe.InfiniRecordVideoDisableFakeFrame;
import com.ss.android.ugc.aweme.editframe.InfiniRecordVideoPauseOptimize;
import com.ss.android.ugc.aweme.editframe.ShootPhotoGLCacheFakeFrameSwitch;
import com.ss.android.ugc.aweme.editframe.ShootPhotoGLCacheSaveSwitch;
import com.ss.android.ugc.aweme.effect.EnableEditSlideComponentRefactor;
import com.ss.android.ugc.aweme.effect.EnableGenericTemplatePathCompletion;
import com.ss.android.ugc.aweme.experiment.CommentPermissionExperiment;
import com.ss.android.ugc.aweme.experiment.CommentPermissionFunctionExperiment;
import com.ss.android.ugc.aweme.experiment.CreationModelExperiment;
import com.ss.android.ugc.aweme.experiment.EnableFontScaleModeInCamera;
import com.ss.android.ugc.aweme.experiment.RecommendCoverDelayTimeExperiment;
import com.ss.android.ugc.aweme.experiment.RecommendCoverLocalMemoryOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.SupportAIImageExpandOptMetaInfo;
import com.ss.android.ugc.aweme.feed.ui.HotSpotLabelAb;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.SaveRecentMusic;
import com.ss.android.ugc.aweme.photo.PhotoMvEnable1080p;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.privacy.exp.PrivacyUserSelectListOptDowngrade;
import com.ss.android.ugc.aweme.property.ABToolsCompileParamStrategyImpr;
import com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile;
import com.ss.android.ugc.aweme.property.ABToolsParallelUploadReduceProduce;
import com.ss.android.ugc.aweme.property.ABToolsPrePublishMobileNet;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCameraFixShoot;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCameraReplaceUploadedImage;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForImage;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForNote;
import com.ss.android.ugc.aweme.property.CoverEditUpgradeForSingleImage;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.property.CreateEnableLimitImagePublishTextCount;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteEditUseTemplate;
import com.ss.android.ugc.aweme.property.CreateLimitPublishDescCount;
import com.ss.android.ugc.aweme.property.EditDraftAutoSaveInterval;
import com.ss.android.ugc.aweme.property.EditMemoryTrimConfig;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.property.EditPageGenericTemplateConfig;
import com.ss.android.ugc.aweme.property.EditPageSmartBeautyToolbarText;
import com.ss.android.ugc.aweme.property.EditPageSupportSlipGenericTemplateForMultiImage;
import com.ss.android.ugc.aweme.property.EditSlideSlipReuseTarotFeature;
import com.ss.android.ugc.aweme.property.EditToolBarDisableQuickSaveInNonImScene;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.property.EnableAllNewStickerBorder;
import com.ss.android.ugc.aweme.property.EnableMultiPhotoC300ForceFeature;
import com.ss.android.ugc.aweme.property.EnableMultiPhotoClip128ForceFeature;
import com.ss.android.ugc.aweme.property.EnableNLEEffectSegment;
import com.ss.android.ugc.aweme.property.EnableSimplePublisher;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicC300ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicClip128ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoC300ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoClip128ForceFeature;
import com.ss.android.ugc.aweme.property.EnableSpUploadSDKPPEEnv;
import com.ss.android.ugc.aweme.property.EnableUploadMetadata;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;
import com.ss.android.ugc.aweme.property.FixInfiniPlayerOnStartGetPreviewFrameFail;
import com.ss.android.ugc.aweme.property.ForceUseImageStickerPanel;
import com.ss.android.ugc.aweme.property.ImagePublishOptimizeUIExperiment;
import com.ss.android.ugc.aweme.property.InfiniEnterFromBlackList;
import com.ss.android.ugc.aweme.property.InfiniShootWayBlackList;
import com.ss.android.ugc.aweme.property.InfiniVeSingleInstanceAsyncRender;
import com.ss.android.ugc.aweme.property.InfiniVeSingleInstanceAsyncRenderForFirstFrame;
import com.ss.android.ugc.aweme.property.InfiniVeSingleInstanceForAll;
import com.ss.android.ugc.aweme.property.MicWithMusicLoudnessBalance;
import com.ss.android.ugc.aweme.property.MultiPhotoOneClickFilmingReuseTarotFeature;
import com.ss.android.ugc.aweme.property.NleEffectSegmentSwitch;
import com.ss.android.ugc.aweme.property.OptSingleInstanceQuickSwitchNleTaskManagement;
import com.ss.android.ugc.aweme.property.PinchCanvasRememberLast;
import com.ss.android.ugc.aweme.property.PinchCanvasSwitch;
import com.ss.android.ugc.aweme.property.PublishInteractStickerNotRecodeInfini;
import com.ss.android.ugc.aweme.property.PublishLayoutImprove;
import com.ss.android.ugc.aweme.property.PublishNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.property.SinglePackFakeFrameFetchTypeOpt;
import com.ss.android.ugc.aweme.property.TarotFeatureBeanCacheSize;
import com.ss.android.ugc.aweme.property.ToolsEditSlideNleListenerOptimize;
import com.ss.android.ugc.aweme.property.ToolsVideoTemplateMainRatio;
import com.ss.android.ugc.aweme.property.VegaAnchorConfig;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishCloudCompileExperiment;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCacheSpanSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsDontSupportHighQualityCompileSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$SingleVideoAutoClearCacheSpanSwitch;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptTestManager;
import com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments;
import com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishExperiment;
import com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishStartDelayExperiment;
import com.ss.android.ugc.aweme.publish.InfiniVideoPublishExperiment;
import com.ss.android.ugc.aweme.publish.MixedMaterialsMultiFilesParallelUploadExperiments;
import com.ss.android.ugc.aweme.publish.MixedMaterialsMultiFilesParallelUploadTimeoutExperiments;
import com.ss.android.ugc.aweme.publish.PerfFixTextStickerEditorShowSwitch;
import com.ss.android.ugc.aweme.publish.PublishDataCoverPrefetchParamsSwitch;
import com.ss.android.ugc.aweme.publish.PublishDataPrefetchSwitch;
import com.ss.android.ugc.aweme.setting.CameraAnchorsSupportCancelSwitch;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.setting.EnableChangeEditPageContainer;
import com.ss.android.ugc.aweme.setting.EnablePreReleaseGPUResource;
import com.ss.android.ugc.aweme.setting.EnableVideo2PhotosAB;
import com.ss.android.ugc.aweme.setting.MusicWithMicLETargetLufs;
import com.ss.android.ugc.aweme.setting.OriginCoverUploadExperiment;
import com.ss.android.ugc.aweme.setting.PublishSlidesNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.setting.RecommendCoverLocalExperiment;
import com.ss.android.ugc.aweme.setting.TakePhotoAnimationConfigExperiment;
import com.ss.android.ugc.aweme.setting.edit.EditDropFrameParamsExp;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishText;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.settings.TitleEditorExposeSettings;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisable;
import com.ss.android.ugc.aweme.shortvideo.EditButtonClickDisableTime;
import com.ss.android.ugc.aweme.shortvideo.EnableFixPermissionConfigEditPageSaveDraft;
import com.ss.android.ugc.aweme.shortvideo.EnableStoryPermissionCheck;
import com.ss.android.ugc.aweme.shortvideo.FriendsReportModifyStack;
import com.ss.android.ugc.aweme.shortvideo.UploadPermissionChangeFallback;
import com.ss.android.ugc.aweme.shortvideo.bugfixswitch.InfiniSingleVideoSupportContinueUploadSwitch;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishAdvancedSettingsSwitch;
import com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishConflictAnchorSetting;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsStandardizationUIOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.BlackFrameCheckConfigExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.ImagesCaptionMaxLength;
import com.ss.android.ugc.aweme.shortvideo.experiment.InfiniPublishPagePrePublishForceCloseSwitch;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishCoverProduceLimitTimeSwitch;
import com.ss.android.ugc.aweme.shortvideo.experiment.RecommendCoverAfterPrePublishExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitorRecordingFps;
import com.ss.android.ugc.aweme.shortvideo.publish.EnableClearAuthkeyCacheAfterUpgrade;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.debugboard.TestPublishDebugBoardSwitch;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.DebugAlsPrivateComponentNamesSetting;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishNitaView;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.TestForcePrePublishTypeSwitch;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.PlaceholderImageOptimize;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.NewTextStickerOpt;
import com.ss.android.ugc.aweme.sticker.abtest.ToolsAigcCreativeSupportMultiMusicConfig;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeEditMaxItemCount;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.EditBeautyUseVeFrame;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.ReleaseMemoryAfterInfiniGetPreviewImages;
import com.ss.android.ugc.aweme.tools.infini.core.nle.EffectHandleOldFallback;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditOneClickInsertTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditPageGenericTemplatePanelRecommendCount;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.EditPageGenericTemplatePanelRecommendName;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableEditPlayControlNewStyle;
import com.ss.android.ugc.aweme.tools.infini.settings.ForceLazyCheckSettings;
import com.ss.android.ugc.aweme.tools.infini.sticker.utils.StickerDragPerfSetting;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishAnchorReplaceConsiderSilentAddSwitch;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixCameraClientApiNullCheckSwitch;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixSaveLocalAfterPublishSwitch;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchDefaultEffectSinglePhoto;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditFetchGenericTemplateDataSinglePhoto;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelCategoryId;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnableSearch;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEntranceIndex;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelFirstScreenPrefetchCounts;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelHotCategoryId;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelHotsFetchCounts;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelName;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelPreFetchCount;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateUseSinglePhotoConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageEffectUseAIRecommendConfig;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportEditEffectMusicExcludeBGM;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideEffectForceFilterList;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideGenericTemplateEnablePrefetch;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlideGenericTemplateRightDefaultName;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForMultiMaterials;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSupportSlipGenericTemplateForSingleVideo;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipAutoOpenPanel;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipAutoUseLastScrollEffect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipEnableFetchDefaultEffect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipEnableFetchGenericTemplateData;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipInsertTemplate;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipPreloadCountLeft;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditSlideSlipPreloadCountRight;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateShootReuseSafeFrames;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateVEAsyncExtractFeature;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameCount;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameCountForSingleImage;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameStrategy;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.ToolsGenericTemplateExtractFrameStrategyForSingleImage;
import com.ss.android.ugc.tools.performance.ALSFirstFrameMonitorSwitch;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreativeCommonServiceImpl implements C0RSX {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(400));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(401));
    public boolean LIZJ = true;
    public boolean LIZLLL = true;

    @Override // X.C0RSX
    public final C535330KsK LIZJ() {
        return (C535330KsK) this.LIZIZ.getValue();
    }

    @Override // X.C0RSX
    public final float fontScale() {
        return LargeFontModeService.LIZ().getFontMode().getFontScale();
    }

    @Override // X.C0RSX
    public final Gson getGson() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    @Override // X.C0RSX
    public final boolean isFontScaleMode() {
        if (fontScale() > 1.0f) {
            return true;
        }
        return false;
    }

    @Override // X.C0RSX
    public final boolean isZoomView() {
        if (viewZoomRatio() > 1.0f) {
            return true;
        }
        return false;
    }

    @Override // X.C0RSX
    public final boolean enableFontScaleModeInCamera() {
        if (((Boolean) EnableFontScaleModeInCamera.LIZ.getValue()).booleanValue() && isFontScaleMode()) {
            return true;
        }
        return false;
    }

    @Override // X.C0RSX
    public final boolean enableFontScaleModeOutCamera() {
        if (ABManager.getInstance().getBooleanValue(true, "big_font_outcamera", 31744, false) && isFontScaleMode()) {
            return true;
        }
        return false;
    }

    @Override // X.C0RSX
    public final float viewZoomRatio() {
        float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
        if (fontScale == 1.3f) {
            return 1.2f;
        }
        if (fontScale == 1.0f) {
            return 1.0f;
        }
        return 1.1f;
    }

    @Override // X.C0RSX
    public final void LJI() {
        if (!this.LIZLLL) {
            return;
        }
        this.LIZLLL = false;
        System.currentTimeMillis();
        EnableChangeEditPageContainer.getEnable();
        EditButtonClickDisable.getEnable();
        EditButtonClickDisableTime.getTime();
        VegaAnchorConfig.LIZ();
        PublishInteractStickerNotRecodeInfini.LIZ();
        PublishSlidesNewPreviewStyleExperiment.getValue();
        ((Boolean) TmpPublishBugfixCameraClientApiNullCheckSwitch.LIZ.getValue()).booleanValue();
        ((Boolean) PublishNewPreviewStyleExperiment.LIZ.getValue()).booleanValue();
        ((Boolean) TestPublishDebugBoardSwitch.LIZ.getValue()).booleanValue();
        ((Number) CreateLimitPublishDescCount.LIZ.getValue()).intValue();
        ABManager.getInstance().getIntValue(true, "publish_long_text_type", 31744, 0);
        PublishVideoTitleExperiment.INSTANCE.getValue();
        DebugAlsPrivateComponentNamesSetting.LIZ.getValue();
        HotSpotLabelAb.LIZ();
        CreateEnableLimitImagePublishTextCount.LIZ();
        HashTagCountLimitLevelExperiment.LIZJ();
        ((Boolean) TitleEditorExposeSettings.LIZIZ.getValue()).booleanValue();
        PublishCoverProduceLimitTimeSwitch.LIZ();
        PublishSelectedCoverOptExperiment.LIZ();
        ((Number) ImagesCaptionMaxLength.LIZ.getValue()).intValue();
        C0TKW.LIZIZ();
        ImagePublishOptimizeUIExperiment.LIZ();
        C0T04.LIZ();
        C019U.LIZ();
        C019W.LIZ();
        C746650TAm.LIZ();
        C746640TAl.LIZ();
        CommentPermissionExperiment.LIZ();
        ((Boolean) CommentPermissionFunctionExperiment.LIZ.getValue()).booleanValue();
        ((Boolean) DouPlusPublishAdvancedSettingsSwitch.LIZ.getValue()).booleanValue();
        Lazy lazy = PublishLayoutImprove.LIZ;
        SettingsManager.getInstance().getBooleanValue("private_available", true);
        C238500pI.LIZ();
        ((Boolean) InfiniPublishPagePrePublishForceCloseSwitch.LIZ.getValue()).booleanValue();
        if (ABManager.getInstance().getBooleanValue(true, "publish_title_error_correction_experiment", 31744, false)) {
            C0TRM.LJI();
        }
        AnonymousClass1165.LIZ("");
        PrivacyUserSelectListOptDowngrade.isDowngrade();
        if (((Boolean) AnchorsStandardizationUIOptExperiment.LIZ.getValue()).booleanValue()) {
            C764860Tsf.LIZ(null);
        }
        C764860Tsf.LIZ(null);
        PublishModifyAnchorSettings.INSTANCE.enable();
        DouPlusPublishConflictAnchorSetting.LIZIZ.getValue();
        ((Boolean) PlaceholderImageOptimize.LIZ.getValue()).booleanValue();
        PublishCoverOptExperiment.LIZ();
        C207200kF.LIZ();
        C207100kE.LIZ();
        C3154014b.LIZ();
        SettingsManager.getInstance().getIntValue("edit_page_pre_publish_start_delay", 1500);
        ABManager.getInstance().getBooleanValue(true, "enable_pre_publish_dynamic_memory", 31744, false);
        ABToolsPrePublishMobileNet.LIZ();
        TestForcePrePublishTypeSwitch.LIZ();
        InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ();
        PinchCanvasRememberLast.LIZ();
        RecommendCoverAfterPrePublishExperiment.LIZIZ();
        MixedMaterialsMultiFilesParallelUploadExperiments.LIZ.getValue();
        ((Number) MixedMaterialsMultiFilesParallelUploadTimeoutExperiments.LIZ.getValue()).intValue();
        ((Number) InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCachePlanSwitch.LIZ.getValue()).intValue();
        ((Number) InfiniPublishExpOptExperiments$MixedMaterialsAutoClearCacheSpanSwitch.LIZ.getValue()).intValue();
        C753060TZd.LIZ();
        RecommendCoverExperiment2.INSTANCE.isOpen();
        CoverEditUpgradeForNote.LIZ();
        CoverEditUpgradeForImage.LIZ();
        ((Boolean) CoverEditUpgradeForSingleImage.LIZ.getValue()).booleanValue();
        EnableVideo2PhotosAB.getEnable();
        ((Number) RecommendCoverDelayTimeExperiment.LIZ.getValue()).longValue();
        CoverToolsExperienceOpt.INSTANCE.enable();
        RecommendCoverLocalMemoryOptimizeExperiment.LIZ();
        ((Boolean) ReleaseMemoryAfterInfiniGetPreviewImages.LIZ.getValue()).booleanValue();
        ((C758250Ti0) BlackFrameCheckConfigExperiment.LIZIZ.getValue()).LIZ();
        System.currentTimeMillis();
        System.currentTimeMillis();
        Keva.getRepo("publish_video_sync_v2");
        Keva.getRepo("publish_page_keva_simple_cache");
        Keva.getRepo("publish_exclude");
        Keva.getRepo("red_packet_publish_keva");
        Keva.getRepo("anchor_data_keva");
        Keva.getRepo("friends_daily_repo");
        Keva.getRepo("PAYMENT_SETTINGS_ENTRANCE");
        Keva.getRepo("repo_publish_page_thumb_guide");
        System.currentTimeMillis();
    }

    @Override // X.C0RSX
    public final void LIZ() {
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        System.currentTimeMillis();
        Lazy lazy = SCreationConfig.LIZ;
        SCreationConfig.LIZLLL();
        ((Boolean) SCreationConfig.LJIJ.getValue()).booleanValue();
        ((Boolean) SCreationConfig.LJIJJ.getValue()).booleanValue();
        ((Boolean) SCreationConfig.LJIL.getValue()).booleanValue();
        ((Boolean) SCreationConfig.LJJ.getValue()).booleanValue();
        ((Boolean) SCreationConfig.LJIJJLI.getValue()).booleanValue();
        ((Boolean) AICreationSupportMainCameraFixShoot.LIZ.getValue()).booleanValue();
        ((Boolean) ShootPhotoGLCacheSaveSwitch.LIZ.getValue()).booleanValue();
        Lazy lazy2 = PhotoMvEnable1080p.LIZ;
        TakePhotoAnimationConfigExperiment.INSTANCE.getConfig();
        ((Boolean) ShootPhotoGLCacheFakeFrameSwitch.LIZ.getValue()).booleanValue();
        AICreationSupportMainCameraReplaceUploadedImage.LIZ();
        CreationModelExperiment.LIZ();
        ((Boolean) InfiniPerformanceMonitorAB.LIZ.getValue()).booleanValue();
        EditorAnrCrashFixSwitch.LIZ();
        CreateEnableImageDynamic.LIZ();
        ALSFirstFrameMonitorSwitch.LIZ();
        EnableStoryPermissionCheck.getEnable();
        ((Boolean) InfiniVeSingleInstanceForAll.LIZ.getValue()).booleanValue();
        ((Boolean) OptSingleInstanceQuickSwitchNleTaskManagement.LIZ.getValue()).booleanValue();
        ((Boolean) InfiniVeSingleInstanceAsyncRender.LIZ.getValue()).booleanValue();
        CreateImageAlbumNoteEditUseTemplate.LIZ();
        EnableSimplePublisher.LIZLLL();
        CameraAnchorsSupportCancelSwitch.INSTANCE.isOpen();
        C014Z.LIZ();
        ABManager.getInstance().getBooleanValue(true, "edit_nle_enable_get_state_lock", 31744, true);
        ABManager.getInstance().getBooleanValue(true, "NLE_init_lock_enable", 31744, false);
        EnableNLEEffectSegment.LIZ();
        ((Boolean) NleEffectSegmentSwitch.LIZ.getValue()).booleanValue();
        ForceLazyCheckSettings.LIZ();
        EnableEditPlayControlNewStyle.LIZ();
        ((Boolean) PublishDataPrefetchSwitch.LIZ.getValue()).booleanValue();
        C181000g1.LIZ();
        PinchCanvasSwitch.LIZ();
        C679530QeK.LIZ();
        EditPageSlideSlipEffectShootWayBlockList.LIZ("");
        EnableEditSlideComponentRefactor.LIZ();
        EditGenericEffectPanelEnable.LIZ();
        ((Boolean) EditPageSupportEditEffectMusicExcludeBGM.LIZ.getValue()).booleanValue();
        EditPageAddBeauty.LIZ();
        GenericTemplateShootReuseSafeFrames.LIZ();
        C239700pU.LIZ();
        ((Boolean) MixMaterialEditOneClickFilm.LIZ.getValue()).booleanValue();
        ((Boolean) EditPageSupportSlipGenericTemplateForMultiImage.LIZ.getValue()).booleanValue();
        EditPageGenericTemplateConfig.LIZIZ.getValue();
        EditEraseSwitch.LIZLLL();
        AIEnhanceSwitch.LIZLLL();
        ((Number) EditDraftAutoSaveInterval.LIZ.getValue()).longValue();
        ABManager.getInstance().getBooleanValue(true, "enable_image_edit_page_extract", 31744, true);
        C3173014u.LIZ();
        CreateEnableImageDynamic.LIZ();
        boolean z = C3124012x.LIZ;
        ((Boolean) EnableAllNewStickerBorder.LIZ.getValue()).booleanValue();
        NewTextStickerOpt.LIZ(null);
        ABManager.getInstance().getLongValue(true, "infini_first_frame_backup_duration", 31744, 2000L);
        ABManager.getInstance().getBooleanValue(true, "images_upload_log", 31744, false);
        C703480Rbr.LIZ();
        ((Boolean) ToolsAigcCreativeSupportMultiMusicConfig.LIZ.getValue()).booleanValue();
        C3161014i.LIZ();
        C019F.LIZ();
        C019H.LIZ();
        EditAutoLoadMusicUseRecomConfig.getValue();
        ABManager.getInstance().getBooleanValue(true, "music_request_with_recommend_extra", 31744, true);
        C010D.LIZ();
        RedPacketSettings.LIZ();
        CreationEditQuickPublishText.INSTANCE.value();
        EditToolbarSupportShareMsg.LIZ();
        C750690TQa.LIZ();
        StickerDragPerfSetting.LIZ();
        InfiniVeSingleInstanceAsyncRenderForFirstFrame.LIZ();
        ((Boolean) InfiniEditFrameEventOptimize.LIZ.getValue()).booleanValue();
        ToolbarOptimizeEditMaxItemCount.LIZ();
        InfiniEditDisableAutoEnhanceOptimize.LIZ();
        C764700TsP.LIZ.LIZ();
        C764740TsT.LIZ.LIZ();
        C764780TsX.LIZ.LIZ();
        C764770TsW.LIZ.LIZ();
        C764690TsO.LIZ.LIZ();
        C764820Tsb.LIZ.LIZ();
        C720690S8q.LIZ();
        C764810Tsa.LIZ.LIZ();
        C3070010v.LIZ();
        EditToolBarDisableQuickSaveInNonImScene.LIZ();
        C764730TsS.LIZ.LIZ();
        C764720TsR.LIZ.LIZ();
        C764830Tsc.LIZ.LIZ();
        C764790TsY.LIZ.LIZ();
        C1344890kzc.LIZ();
        C764750TsU.LIZ.LIZ();
        C764680TsN.LIZ.LIZ();
        ((Boolean) EnableGenericTemplatePathCompletion.LIZ.getValue()).booleanValue();
        ToolsEditSlideNleListenerOptimize.LIZ();
        C331801Aj.LIZ();
        EditSlideSlipInsertTemplate.LIZ();
        FixInfiniPlayerOnStartGetPreviewFrameFail.LIZ();
        EditBeautyUseVeFrame.LIZ();
        ((Boolean) SinglePackFakeFrameFetchTypeOpt.LIZ.getValue()).booleanValue();
        CreateEnableImageDynamic.LIZ();
        ABManager.getInstance().getIntValue(true, "upload_speed_probe_min_gap", 31744, 300000);
        SettingsManager.getInstance().getIntValue("creative_upload_speed_probe_mode", 0);
        ABManager.getInstance().getIntValue(true, "use_open_gl_three", 31744, 1);
        SettingsManager.getInstance().getIntValue("enable_smart_upload_probe_speed", 0);
        Intrinsics.checkNotNullExpressionValue(SettingsManager.getInstance().getStringValue("smart_upload_probe_speed_model_url", "https://lf6-cdn-tos.douyinstatic.com/obj/ies-model/smart_upload_probe_speed_model_v1.zip"), "getStringValue(...)");
        PublishDataCoverPrefetchParamsSwitch.LIZ();
        C019K.LIZ();
        ABManager.getInstance().getBooleanValue(true, "enable_recommend_frame_upload", 31744, true);
        Lazy lazy3 = ToolsGenericTemplateExtractFrameStrategyForSingleImage.LIZ;
        if (C0TRM.LJIJI()) {
            ((Number) ToolsGenericTemplateExtractFrameStrategyForSingleImage.LIZ.getValue()).intValue();
        }
        ABManager.getInstance().getBooleanValue(true, "use_new_frame_extract_experiment", 31744, true);
        C0SHI.LIZ();
        C416000GCt.LIZ();
        VegaAnchorConfig.LIZ();
        ((Boolean) EditFetchDefaultEffectSinglePhoto.LIZ.getValue()).booleanValue();
        ((Number) EditSlideSlipPreloadCountLeft.LIZ.getValue()).intValue();
        ((Number) EditSlideSlipPreloadCountRight.LIZ.getValue()).intValue();
        EditGenericTemplateUseSinglePhotoConfig.LIZIZ.getValue();
        ((Boolean) EditFetchGenericTemplateDataSinglePhoto.LIZ.getValue()).booleanValue();
        Lazy lazy4 = EditGenericEffectPanelEntranceIndex.LIZ;
        EditPageSupportSlideGenericTemplateRightDefaultName.LIZ();
        ((Number) EditGenericEffectPanelHotsFetchCounts.LIZ.getValue()).intValue();
        EditSlideSlipReuseTarotFeature.LIZ();
        ((Number) ToolsGenericTemplateExtractFrameCountForSingleImage.LIZ.getValue()).intValue();
        ((Boolean) GenericTemplateVEAsyncExtractFeature.LIZ.getValue()).booleanValue();
        ((Boolean) EnableSlideBarSinglePicC300ForceFeature.LIZ.getValue()).booleanValue();
        ((Boolean) EnableSlideBarSinglePicClip128ForceFeature.LIZ.getValue()).booleanValue();
        EditGenericEffectPanelName.LIZ.getValue();
        ((Number) EditGenericEffectPanelPreFetchCount.LIZ.getValue()).intValue();
        EditGenericEffectPanelHotCategoryId.LIZ();
        EditGenericEffectPanelCategoryId.LIZ();
        C231200o7.LIZ();
        ABManager.getInstance().getLongValue(true, "local_feature_analysis_timeout", 31744, 5000L);
        ABManager.getInstance().getBooleanValue(true, "local_feature_analysis_experiment", 31744, false);
        ((Number) TarotFeatureBeanCacheSize.LIZ.getValue()).intValue();
        ABManager.getInstance().getBooleanValue(true, "local_feature_analysis_c300", 31744, false);
        C3170014r.LIZ();
        C3168014p.LIZ();
        C3069010u.LIZ();
        ABManager.getInstance().getBooleanValue(true, "tools_record_activity_save_instance_fix", 31744, true);
        PublishLunaAnchorAutoBindSettings.INSTANCE.enable();
        ((Boolean) TmpPublishAnchorReplaceConsiderSilentAddSwitch.LIZ.getValue()).booleanValue();
        C648760PPz.LIZ(null);
        AnonymousClass0153.LIZ();
        ((Boolean) SaveRecentMusic.LIZ.getValue()).booleanValue();
        ForceUseImageStickerPanel.LIZ();
        ToolsVideoTemplateMainRatio.LIZ();
        EditGenericEffectPanelEnableSearch.LIZ();
        C703630Rc6.LIZ();
        ABManager.getInstance().getBooleanValue(true, "enable_publish_assistant", 31744, false);
        C302800zf.LIZ();
        EditPageSupportSlideGenericTemplateEnablePrefetch.LIZ();
        AnonymousClass0191.LIZ();
        EditSlideSlipAutoUseLastScrollEffect.LIZ();
        ((Boolean) PerfFixTextStickerEditorShowSwitch.LIZ.getValue()).booleanValue();
        ABManager.getInstance().getBooleanValue(true, "edit_page_support_slide_close_local_filter", 31744, false);
        ((Number) EditGenericEffectPanelFirstScreenPrefetchCounts.LIZ.getValue()).intValue();
        ((Boolean) EditSlideSlipAutoOpenPanel.LIZ.getValue()).booleanValue();
        MicWithMusicLoudnessBalance.LIZ();
        MusicWithMicLETargetLufs.INSTANCE.getEditTargetLufs();
        C019G.LIZ();
        EnableUploadMetadata.LIZ();
        ((Boolean) AVPerformanceMonitorRecordingFps.LIZ.getValue()).booleanValue();
        ((Boolean) InfiniRecordVideoPauseOptimize.LIZ.getValue()).booleanValue();
        EnablePreReleaseGPUResource.enable();
        ((Boolean) InfiniRecordVideoDisableFakeFrame.LIZ.getValue()).booleanValue();
        EditDropFrameParamsExp.LIZIZ.getValue();
        ((Boolean) InfiniSingleVideoEditPagePrePublishExperiment.LIZ.getValue()).booleanValue();
        C0QMF.LIZ();
        C764850Tse.LIZ.LIZ();
        C764710TsQ.LIZ.LIZ();
        C764840Tsd.LIZ.LIZ();
        C207900kM.LIZ();
        EditPageSmartBeautyToolbarText.LIZ.getValue();
        ((Boolean) EditPageSupportSlipGenericTemplateForSingleVideo.LIZ.getValue()).booleanValue();
        InfiniSingleVideoEditPagePrePublishStartDelayExperiment.LIZ();
        Lazy lazy5 = ToolsGenericTemplateExtractFrameStrategy.LIZ;
        if (C0TRM.LJIJI()) {
            ((Number) ToolsGenericTemplateExtractFrameStrategy.LIZ.getValue()).intValue();
        }
        ((Number) ToolsGenericTemplateExtractFrameCount.LIZ.getValue()).intValue();
        ((Boolean) EditPageSupportSlipGenericTemplateForMultiMaterials.LIZ.getValue()).booleanValue();
        ((Boolean) EditSlideSlipEnableFetchDefaultEffect.LIZ.getValue()).booleanValue();
        EditPageEffectUseAIRecommendConfig.LIZ();
        ((Boolean) EditSlideSlipEnableFetchGenericTemplateData.LIZ.getValue()).booleanValue();
        ((Boolean) EnableSlideBarSingleVideoC300ForceFeature.LIZ.getValue()).booleanValue();
        ((Boolean) EnableSlideBarSingleVideoClip128ForceFeature.LIZ.getValue()).booleanValue();
        C764760TsV.LIZ.LIZ();
        PublishSlidesNewPreviewStyleExperiment.getValue();
        InfiniSingleVideoEditPagePrePublishBlackListExperiments.LIZIZ.getValue();
        SettingsManager.getInstance().getIntValue("edit_page_pre_publish_min_file_dur", 16000);
        C715360Rv1.LIZ();
        C746720TAt.LIZ();
        C0RE2.LIZ();
        PublishInteractStickerNotRecodeInfini.LIZ();
        SettingsManager.getInstance().getIntValue("synthetic_video_gop", 35);
        ABToolsCompileParamStrategyImpr.LIZ();
        C3163014k.LIZ();
        C705060ReP.LIZ();
        ((Boolean) InfiniPublishExpOptExperiments$MixedMaterialsDontSupportHighQualityCompileSwitch.LIZ.getValue()).booleanValue();
        C3210016f.LIZ();
        C705100ReT.LIZ();
        C0T4P.LIZ();
        SettingsManager.getInstance().getLongValue("synthetic_video_maxrate", 15000000L);
        SettingsManager.getInstance().getIntValue("synthetic_video_preset", 0);
        C0TRK.LIZ();
        C011X.LIZ();
        C705090ReS.LIZ();
        C705070ReQ.LIZ();
        SmartCompileModelSetting.LIZ.getValue();
        ABManager.getInstance().getIntValue(true, "ultra_high_video_remux_video_res", 31744, -1);
        C764670TsM.LIZ();
        EditPageSupportSlideEffectForceFilterList.LIZIZ.getValue();
        C207200kF.LIZ();
        C207100kE.LIZ();
        C3154014b.LIZ();
        SettingsManager.getInstance().getIntValue("edit_page_pre_publish_start_delay", 1500);
        TestForcePrePublishTypeSwitch.LIZ();
        InfiniVideoPublishExperiment.LIZ();
        ABManager.getInstance().getBooleanValue(true, "enable_pre_publish_dynamic_memory", 31744, false);
        ABToolsPrePublishMobileNet.LIZ();
        ((Boolean) TmpPublishBugfixSaveLocalAfterPublishSwitch.LIZ.getValue()).booleanValue();
        SettingsManager.getInstance().getBooleanValue("forbid_local_watermark", false);
        EnableFixPermissionConfigEditPageSaveDraft.getEnable();
        InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ();
        PinchCanvasRememberLast.LIZ();
        RecommendCoverAfterPrePublishExperiment.LIZIZ();
        OriginCoverUploadExperiment.INSTANCE.enable();
        ((Boolean) InfiniPublishCloudCompileExperiment.LIZ.getValue()).booleanValue();
        ABToolsCompileSingleVideoFile.LIZ();
        SettingsManager.getInstance().getIntValue("concurrent_upload_min_dynamic_slice_size_kb", 0);
        SettingsManager.getInstance().getBooleanValue("backup_enable_publish_detail_alog", false);
        ((Boolean) ABToolsParallelUploadReduceProduce.LIZ.getValue()).booleanValue();
        C753060TZd.LIZ();
        ((Boolean) InfiniSingleVideoSupportContinueUploadSwitch.LIZ.getValue()).booleanValue();
        ABManager.getInstance().getBooleanValue(true, "enable_upload_continue_from_breakpoint_infini", 31744, false);
        C0TKR.LIZ();
        SettingsManager.getInstance().getIntValue("synthesis_file_clean_time_threshold_config", 30);
        ABManager.getInstance().getIntValue(true, "tt_uploader_response_time_out", 31744, 0);
        EnableSpUploadSDKPPEEnv.LIZ.getValue();
        C343401Ev.LIZ(0);
        SettingsManager.getInstance().getIntValue("upload_status_report_gap_s_setting", 15);
        SettingsManager.getInstance().getIntValue("enable_1080p_fast_import", 0);
        C746640TAl.LIZ();
        SupportAIImageExpandOptMetaInfo.LIZ();
        C0TXV.LIZ();
        ((Boolean) InfiniPublishExpOptExperiments$SingleVideoAutoClearCacheSpanSwitch.LIZ.getValue()).booleanValue();
        ((Boolean) InfiniPublishExpOptTestManager.TestAutoClearCacheSpanSwitch.LIZ.getValue()).booleanValue();
        ((Boolean) InfiniPublishExpOptTestManager.TestMixedMaterialsHardEncodeFailAutoRetrySwitch.LIZ.getValue()).booleanValue();
        ((Boolean) EffectHandleOldFallback.LIZ.getValue()).booleanValue();
        ABManager.getInstance().getBooleanValue(true, "test_publish_failed_211", 31744, false);
        C019Q.LIZ();
        InfiniEnterFromBlackList.LIZIZ.getValue();
        InfiniShootWayBlackList.LIZIZ.getValue();
        C703410Rbk.LIZ();
        FriendsReportModifyStack.INSTANCE.isOpen();
        UploadPermissionChangeFallback.isEnable();
        C0QN4.LIZ();
        C3165014m.LIZ();
        C764800TsZ.LIZ.LIZ();
        ((Boolean) EditOneClickInsertTemplate.LIZ.getValue()).booleanValue();
        EditPageGenericTemplatePanelRecommendName.LIZ();
        EditPageGenericTemplatePanelRecommendCount.LIZ();
        EnableMultiPhotoClip128ForceFeature.LIZ();
        EnableMultiPhotoC300ForceFeature.LIZ();
        C302700ze.LIZ();
        if (((Boolean) MultiPhotoOneClickFilmingReuseTarotFeature.LIZ.getValue()).booleanValue()) {
            ExtractFeatureOptV2.LIZ();
        }
        ((Boolean) EnableClearAuthkeyCacheAfterUpgrade.LIZ.getValue()).booleanValue();
        EditMemoryTrimConfig.LIZ();
        C017S.LIZ(null);
        C017S.LIZ(null);
        RecommendCoverLocalExperiment.getValue();
        System.currentTimeMillis();
        System.currentTimeMillis();
        Keva.getRepo("story_publish_checker");
        Keva.getRepo("INFINI_EDIT_SLIDE_EFFECT_KEVA");
        Keva.getRepo("TOOLS_PUBLISH_REPO_NAME");
        Keva.getRepo("familiar_global_state");
        Keva.getRepo("poi_repo");
        Keva.getRepo("im_share_msg_toolbar_guide_keva");
        Keva.getRepo("ai_erase_keva");
        Keva.getRepo("User_Music_Beat_State");
        Keva.getRepo("tools_publish_images");
        Keva.getRepo("ck_beauty_panel_data_strategy");
        Keva.getRepo("image_group_album_story_keva");
        Keva.getRepo("repo_recent_music");
        Keva.getRepo("text_sticker_keva");
        Keva.getRepo("smart_beauty_toolbar_guide_keva");
        Keva.getRepo("flash_mob_cache_view");
        Keva.getRepo("story_expired_toast");
        Keva.getRepo("ai_image_expand");
        Keva.getRepo("music_entrance_prompt_frequency_keva");
        System.currentTimeMillis();
    }

    @Override // X.C0RSX
    public final String LIZLLL(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath("creator_flash_back_guide");
        if (anywhereChannelPath == null) {
            return null;
        }
        File file = new File(anywhereChannelPath, fileName);
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }

    @Override // X.C0RSX
    public final void LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (creationData instanceof CreationData) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Nita nita = Nita.INSTANCE;
            int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_action_bar");
            nita.getClass();
            if (!Nita.LJIIJJI(iLIZ, null, "PublishNitaViewTag")) {
                Nita.LJ(null, "PublishNitaViewTag");
                Nita.LJIIZILJ("PublishNitaViewTag");
                nita.addNitaView(new PublishNitaView(creationData));
                nita.preCreateView("PublishNitaViewTag", 1, null);
                ToolsLogUtil.i(C0GHI.LIZIZ, "PublishNitaViewInflater", "preCreateNitaView");
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preCreateNitaView duration=");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ToolsLogUtil.i(c0ghi, "PublishNitaViewInflater", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0RSX
    public final C790330Use LJ(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return new C790330Use(fragmentActivity, lifecycleOwner);
    }

    @Override // X.C0RSX
    public final void zoomView(View view, boolean z) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
        if (z) {
            fFloatValue = ((Number) ViewZoomUtils.LIZIZ.getValue()).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        if (view instanceof ViewGroup) {
            viewZoomUtils.LIZ((ViewGroup) view, fFloatValue, true);
        } else {
            ViewZoomUtils.LIZJ(((Number) ViewZoomUtils.LIZJ.getValue()).floatValue(), fFloatValue, view, true, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // X.C0RSX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.view.ViewGroup r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "strategy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r3 != 0) goto L8
            return
        L8:
            int r0 = r4.hashCode()
            switch(r0) {
                case -2101077384: goto L1d;
                case 690730963: goto L28;
                case 1007683631: goto L33;
                case 1057615722: goto L3e;
                default: goto Lf;
            }
        Lf:
            com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy r1 = com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy.NO_VIEW_ZOOM
        L11:
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            X.0are r0 = r0.getViewZoomImpl()
            r0.LIZJ(r3, r1)
            return
        L1d:
            java.lang.String r0 = "NO_FONT_SCALE"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lf
            com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy r1 = com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy.NO_FONT_SCALE
            goto L11
        L28:
            java.lang.String r0 = "NO_ZOOM_ALL"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lf
            com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy r1 = com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy.NO_ZOOM_ALL
            goto L11
        L33:
            java.lang.String r0 = "NO_VIEW_ZOOM"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lf
            com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy r1 = com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy.NO_VIEW_ZOOM
            goto L11
        L3e:
            java.lang.String r0 = "NO_VIEW_ZOOM_IGNORE_TEXT"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lf
            com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy r1 = com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy.NO_VIEW_ZOOM_IGNORE_TEXT
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.common.CreativeCommonServiceImpl.LJFF(android.view.ViewGroup, java.lang.String):void");
    }

    @Override // X.C0RSX
    public final void zoomViewGroup(ViewGroup view, boolean z, boolean z2) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
        if (z) {
            fFloatValue = ((Number) ViewZoomUtils.LIZIZ.getValue()).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        viewZoomUtils.LIZ(view, fFloatValue, z2);
    }
}
