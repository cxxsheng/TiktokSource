package com.ss.android.ugc.aweme.services.external;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import java.util.List;

/* loaded from: classes5.dex */
public interface IABTestService {
    boolean AigcCreationFollowDirectToFusionPage();

    int AigcUgcFusionFollowRecordType();

    boolean AigcUgcFusionMainConfig();

    boolean AigcUgcKeyWordsNewFormatExp();

    boolean abEnableAigcRefactorMultiMode();

    boolean abEnableSjbShareToStory(String str);

    boolean abImuseTemplateAB();

    boolean abUnifiedSmartVideoAnchor();

    boolean abUnifiedVideoCutAnchor();

    boolean aiPortraitDisplayAdjust();

    boolean aigcUgcFusionFollowDefault();

    String bubbleTipAfterCollecting();

    int canvasToImageAlbumDownloadMaxDuration();

    boolean clipLocalVideoKeyOpt();

    boolean enableComposerMigration();

    boolean enableConvertImgListToVideo();

    boolean enableEffectFollowupInheritMusic();

    boolean enableFontScaleModeInCamera();

    boolean enableFontScaleModeOutCamera();

    boolean enableImageToVideoImageCountLimit();

    boolean enableMaterialFollowupSupportAlbumRecommend();

    boolean enableMusicChangeRecordDurationOpt();

    boolean enableSaveImageToVideoLocalWaterMask();

    boolean enableStickerDetailIconDynamic();

    boolean enableStickerRefactor();

    boolean enableTemplateFollowupInheritMusic();

    boolean enableVEAddLiveVideoWaterMark();

    boolean enableVideoComposerMigrateInfini(String str);

    boolean enableVideoRecordFragment();

    boolean enableXBizLocalCheck();

    boolean fixCameraPerformanceStatistic();

    boolean fixEffectContextLeak();

    boolean fixResourcePathIsNullOptimized();

    boolean flashMobExperiment();

    float fontScale();

    boolean forbidSaveLocalWaterMark();

    boolean getAiEnhanceUseC1500();

    boolean getCanSaveLivePhotoAsVideo();

    boolean getCanSaveLivePhotoToLocal();

    int getImageBeatMinPhotoCount();

    String getImageTemplateGuideUrl();

    long getLivePhotoAnimDuration();

    int getLivePhotoImageShowDuration();

    List<String> getLoraMultiPortraitEffectBlockList();

    String getMomentFilterPanel();

    String getQuickShootTabName();

    boolean getSaveLocalOptV2Ui();

    int getSingleImageMaxBeatDuration();

    int getSingleImageMinBeatDuration();

    String getTextTabName();

    int getTrimVideoMinDurationUs();

    int getUserPublishActiveness();

    double imageAlbumStoryAutoPlayInterval();

    boolean imagesMvpSupportPublish();

    boolean isAICreationLoraUgcEnable();

    boolean isAICreationProfileModelDowngrade();

    boolean isAIGCSupportLivePhoto();

    boolean isAILoraHistoryRecordListDowngrade();

    boolean isAnchorListSupportRealTimeUpdate();

    boolean isAnchorPanelForceShowExtraAnchor(AVPublishContentType aVPublishContentType);

    boolean isAnchorsPermissionCheckOpen();

    boolean isAnchorsStandardizationUIOptOpen(AVPublishContentType aVPublishContentType);

    boolean isEnableNLE();

    boolean isEnableOptiFacing();

    boolean isFixAnchorMobParams();

    boolean isFixShareVideoUrl();

    boolean isFixVideoDuetEntrance();

    boolean isFontScaleMode();

    boolean isHtsStrengthenShootSameEntrance();

    boolean isNotesUseImageStyle();

    boolean isOptimizePropFrameParallelOneEnabled();

    boolean isPublishAnchorsPolymerizeV1Open(AVPublishContentType aVPublishContentType);

    boolean isRecordLiveOptEnable();

    boolean isRecordMicrophoneOptEnable();

    boolean isRecordNotLoginEnabled(String str);

    boolean isRecordTemplateVideoPreviewEnable();

    boolean isSlideSlipEnabled();

    boolean isSupportAIGCUnify();

    boolean isSupportLoraManagerEntranceOpt();

    boolean isSupportMultiLoraPortraitManager();

    boolean isTarotSupportFileProvider();

    boolean isVolumeAndSwitchLinkage();

    boolean isZoomView();

    boolean landingProfileAfterCollecting();

    int musicDetailMatchType();

    boolean optCollectService();

    boolean popViewTakenOverByReShootGuide(Object obj);

    boolean profileEffectTemplateTab();

    int saveImageToVideoMaxImageCount();

    int saveImageToVideoMaxMemory();

    boolean shareStoryNewArchV2SupportNonCompile();

    boolean shareStoryNewArchV2SupportPostscript();

    String shareToDailyText();

    boolean shouldAutoHidePoiList();

    boolean shouldOptPublishTags();

    boolean supportMemories();

    String takePhotoButtonColor();

    boolean trimVideoNeedVerify();

    boolean useTopEndCollectUI();

    float viewZoomRatio();

    int xrEnableSearchEffect();

    void zoomView(View view, boolean z);

    void zoomViewGroup(ViewGroup viewGroup, boolean z, boolean z2);
}
