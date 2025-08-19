package com.ss.android.ugc.aweme.servicimpl;

import X.C014U;
import X.C01BB;
import X.C0L8U;
import X.C0TT3;
import X.C1664860tJh;
import X.C2248501Csn;
import X.C2248641Ct1;
import X.C2268221DjV;
import X.C3158014f;
import X.C3166014n;
import X.C422910GbO;
import X.C432070GqA;
import X.C703410Rbk;
import X.C746640TAl;
import X.C756070TeU;
import X.C764860Tsf;
import X.C779430Ub4;
import X.C779440Ub5;
import X.InterfaceC744940T3x;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.AigcCreationFollowDirectToFusionPage;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowDefault;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowRecordType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcKeyWordsNewFormatExp;
import com.ss.android.ugc.aweme.album.importpipeline.TrimVideoVerify;
import com.ss.android.ugc.aweme.album.livephoto.LivePhotoUtilProxy;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupSupportAlbumRecommend;
import com.ss.android.ugc.aweme.experiment.ClipLocalVideoKeyOpt;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.infini.FixLivePhotoSaveSwitch;
import com.ss.android.ugc.aweme.infini.LivePhotoSaveLocalSwitch;
import com.ss.android.ugc.aweme.memories.settings.PastMemorySwitch;
import com.ss.android.ugc.aweme.property.AICreationLoraSupportLivePhoto;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcSwitch;
import com.ss.android.ugc.aweme.property.AIPortraitDisplayAdjust;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.AnchorListSupportRealTimeUpdateSwitch;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteBtnText;
import com.ss.android.ugc.aweme.property.EffectFollowupInheritMusic;
import com.ss.android.ugc.aweme.property.EnablePropReusePreloadHintIcon;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.property.FixEffectContextLeak;
import com.ss.android.ugc.aweme.property.LoraMultiPortraitConfig;
import com.ss.android.ugc.aweme.property.MusicChangeRecordDurationOpt;
import com.ss.android.ugc.aweme.property.PortraitManagerEntranceOpt;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.property.RecordTemplateVideoPreviewEnable;
import com.ss.android.ugc.aweme.property.TemplateFollowupInheritMusic;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.property.VolumeAndSwitchLinkage;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.setting.CameraAnchorsSupportCancelSwitch;
import com.ss.android.ugc.aweme.setting.EditServiceEnterInfiniBlockConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.config.OptiCameraFacing;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsPermissionCheckExperiment;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsStandardizationUIOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.experiment.StickerIconOptimizeConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.aweme.story.experiment.QuickShootTabNameSettingV2;
import com.ss.android.ugc.aweme.tools.cutsamemv.experiment.MusicDetailMatchOptConfig;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceSwitch;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.FixResourcePathIsNullOptimized;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpSilentAddAnchorMobFixSwitch;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAICreationProfileModelDowngradeExp;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAILoraHistoryRecordListDowngradeExp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ABTestServiceImpl implements IABTestService {
    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean abEnableSjbShareToStory(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean abImuseTemplateAB() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableConvertImgListToVideo() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableStickerRefactor() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isEnableNLE() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isFixVideoDuetEntrance() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isRecordNotLoginEnabled(String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isSupportAIGCUnify() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isSupportMultiLoraPortraitManager() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isTarotSupportFileProvider() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String takePhotoButtonColor() {
        return "0xffffff";
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String getMomentFilterPanel() {
        return "cf-story-effect";
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean shouldAutoHidePoiList() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean shouldOptPublishTags() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int AigcUgcFusionFollowRecordType() {
        return AigcUgcFusionFollowRecordType.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean AigcUgcFusionMainConfig() {
        return AigcUgcFusionMainConfig.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean abEnableAigcRefactorMultiMode() {
        return AigcRefactorMultiModeEnable.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean clipLocalVideoKeyOpt() {
        return ClipLocalVideoKeyOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableComposerMigration() {
        return C432070GqA.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableEffectFollowupInheritMusic() {
        return EffectFollowupInheritMusic.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableMaterialFollowupSupportAlbumRecommend() {
        return MaterialFollowupSupportAlbumRecommend.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableMusicChangeRecordDurationOpt() {
        return MusicChangeRecordDurationOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableTemplateFollowupInheritMusic() {
        return TemplateFollowupInheritMusic.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableVideoRecordFragment() {
        return ToolVideoRecordFragment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean fixCameraPerformanceStatistic() {
        return FixCameraPerformanceStatistic.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean flashMobExperiment() {
        return C0L8U.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean forbidSaveLocalWaterMark() {
        return C746640TAl.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int getImageBeatMinPhotoCount() {
        return PhotosService.LIZIZ.getImageBeatMinPhotoCount();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final long getLivePhotoAnimDuration() {
        int i = C1664860tJh.LIZIZ;
        return C1664860tJh.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int getLivePhotoImageShowDuration() {
        return C014U.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String getQuickShootTabName() {
        return QuickShootTabNameSettingV2.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean getSaveLocalOptV2Ui() {
        return C756070TeU.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int getSingleImageMaxBeatDuration() {
        return PhotosService.LIZIZ.getSingleImageMaxBeatDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int getSingleImageMinBeatDuration() {
        return PhotosService.LIZIZ.getSingleImageMinBeatDuration();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int getUserPublishActiveness() {
        return UserPublishActiveness.INSTANCE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final double imageAlbumStoryAutoPlayInterval() {
        return C703410Rbk.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean imagesMvpSupportPublish() {
        return C3158014f.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAIGCSupportLivePhoto() {
        return AICreationLoraSupportLivePhoto.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAnchorsPermissionCheckOpen() {
        return AnchorsPermissionCheckExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isRecordLiveOptEnable() {
        return RecordLivePhotoOptimize.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isRecordMicrophoneOptEnable() {
        return RecordMicrophoneOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isRecordTemplateVideoPreviewEnable() {
        return RecordTemplateVideoPreviewEnable.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isSlideSlipEnabled() {
        return SlideSlipBottomStickerExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isSupportLoraManagerEntranceOpt() {
        return PortraitManagerEntranceOpt.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean optCollectService() {
        return C422910GbO.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean shareStoryNewArchV2SupportNonCompile() {
        return C01BB.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean supportMemories() {
        return PastMemorySwitch.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean useTopEndCollectUI() {
        return C2248501Csn.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int xrEnableSearchEffect() {
        return C3166014n.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean AigcCreationFollowDirectToFusionPage() {
        return ((Boolean) AigcCreationFollowDirectToFusionPage.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean AigcUgcKeyWordsNewFormatExp() {
        return ((Boolean) AigcUgcKeyWordsNewFormatExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean aiPortraitDisplayAdjust() {
        return ((Boolean) AIPortraitDisplayAdjust.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean aigcUgcFusionFollowDefault() {
        return ((Boolean) AigcUgcFusionFollowDefault.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int canvasToImageAlbumDownloadMaxDuration() {
        return ABManager.getInstance().getIntValue(true, "studio_canvas_to_image_album_download_max_duration", 31744, 30000);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableFontScaleModeInCamera() {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableFontScaleModeOutCamera() {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeOutCamera();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableImageToVideoImageCountLimit() {
        return ABManager.getInstance().getBooleanValue(true, "save_image_to_video_limit", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableSaveImageToVideoLocalWaterMask() {
        return ABManager.getInstance().getBooleanValue(true, "save_image_to_video_local_water_mask_enable", 31744, true);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableStickerDetailIconDynamic() {
        return StickerIconOptimizeConfig.LIZ().getDynamicImg();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableVEAddLiveVideoWaterMark() {
        if ((FixLivePhotoSaveSwitch.LIZ() & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean fixEffectContextLeak() {
        return ((Boolean) FixEffectContextLeak.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean fixResourcePathIsNullOptimized() {
        return ((Boolean) FixResourcePathIsNullOptimized.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final float fontScale() {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean getAiEnhanceUseC1500() {
        return AIEnhanceSwitch.LIZ().getUseC1500Alg();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean getCanSaveLivePhotoAsVideo() {
        if ((LivePhotoSaveLocalSwitch.LIZ() & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final List<String> getLoraMultiPortraitEffectBlockList() {
        return LoraMultiPortraitConfig.LIZ().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String getTextTabName() {
        FamiliarRecordPageUtil.LIZJ.getClass();
        return FamiliarRecordPageUtil.LJII();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int getTrimVideoMinDurationUs() {
        return TrimVideoVerify.LIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAICreationLoraUgcEnable() {
        return ((Boolean) AICreationLoraUgcSwitch.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAICreationProfileModelDowngrade() {
        return ((Boolean) ToolsAICreationProfileModelDowngradeExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAILoraHistoryRecordListDowngrade() {
        return ((Boolean) ToolsAILoraHistoryRecordListDowngradeExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAnchorListSupportRealTimeUpdate() {
        return ((Boolean) AnchorListSupportRealTimeUpdateSwitch.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isEnableOptiFacing() {
        Lazy lazy = OptiCameraFacing.LIZ;
        return ((Boolean) OptiCameraFacing.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isFixAnchorMobParams() {
        return ((Boolean) TmpSilentAddAnchorMobFixSwitch.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isFixShareVideoUrl() {
        return PublishFailOpt.LIZ().getShareVideoOpt();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isFontScaleMode() {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isOptimizePropFrameParallelOneEnabled() {
        return ((Boolean) EnablePropReusePreloadHintIcon.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isVolumeAndSwitchLinkage() {
        return ((Boolean) VolumeAndSwitchLinkage.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isZoomView() {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().isZoomView();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean landingProfileAfterCollecting() {
        return ABManager.getInstance().getBooleanValue(true, "tools_landing_profile_after_collecting", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean profileEffectTemplateTab() {
        return ABManager.getInstance().getBooleanValue(true, "collect_use_merge_tab", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int saveImageToVideoMaxImageCount() {
        return ABManager.getInstance().getIntValue(true, "save_image_to_video_max_image_count", 31744, 15);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int saveImageToVideoMaxMemory() {
        return ABManager.getInstance().getIntValue(true, "save_image_to_video_max_memory", 31744, 4096);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean shareStoryNewArchV2SupportPostscript() {
        return ABManager.getInstance().getBooleanValue(true, "creation_share_story_in_new_arch_v2_support_postscript", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean trimVideoNeedVerify() {
        return TrimVideoVerify.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final float viewZoomRatio() {
        return C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean abUnifiedSmartVideoAnchor() {
        C779430Ub4 c779430Ub4 = (C779430Ub4) ABManager.getInstance().getValueSafely(true, "anchor", 31744, C779430Ub4.class, C779440Ub5.LIZ);
        if (c779430Ub4 != null && c779430Ub4.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean abUnifiedVideoCutAnchor() {
        C779430Ub4 c779430Ub4 = (C779430Ub4) ABManager.getInstance().getValueSafely(true, "anchor", 31744, C779430Ub4.class, C779440Ub5.LIZ);
        if (c779430Ub4 != null && c779430Ub4.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String bubbleTipAfterCollecting() {
        String stringValue = ABManager.getInstance().getStringValue(true, "tools_bubble_tip_after_collecting", 31744, "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableXBizLocalCheck() {
        return ((Boolean) C2248641Ct1.LIZ(AFLambdaS325S0000000_27.get$arr$(1366), AFLambdaS346S0000000_48.get$arr$(578))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean getCanSaveLivePhotoToLocal() {
        if (!LivePhotoUtilProxy.LIZ() || (LivePhotoSaveLocalSwitch.LIZ() & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String getImageTemplateGuideUrl() {
        String stringValue = "https://lf3-static.bytednsdoc.com/obj/eden-cn/ohlfeh7lbfvhn/tupianmobanyindao.webp";
        try {
            stringValue = SettingsManager.getInstance().getStringValue("aweme_image_template_guide_url", "https://lf3-static.bytednsdoc.com/obj/eden-cn/ohlfeh7lbfvhn/tupianmobanyindao.webp");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.ima81", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(stringValue);
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isNotesUseImageStyle() {
        if (((Number) CreateImageAlbumNoteBtnText.LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final int musicDetailMatchType() {
        ABManager aBManager = ABManager.getInstance();
        MusicDetailMatchOptConfig musicDetailMatchOptConfig = C2248501Csn.LIZ;
        MusicDetailMatchOptConfig musicDetailMatchOptConfig2 = (MusicDetailMatchOptConfig) aBManager.getValueSafely(true, "music_detail_match_optimize", 31744, MusicDetailMatchOptConfig.class, musicDetailMatchOptConfig);
        if (musicDetailMatchOptConfig2 != null) {
            musicDetailMatchOptConfig = musicDetailMatchOptConfig2;
        }
        return musicDetailMatchOptConfig.getMatchType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isHtsStrengthenShootSameEntrance() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final String shareToDailyText() {
        return BrandService.INSTANCE.getString(ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), ABManager.getInstance().getStringValue(true, "dairy_share_option_text", 31744, "转发"), (Map) null, 2, (Object) null));
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean enableVideoComposerMigrateInfini(String str) {
        return EditServiceEnterInfiniBlockConfig.INSTANCE.canEnterInfini(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isPublishAnchorsPolymerizeV1Open(AVPublishContentType aVPublishContentType) {
        return C764860Tsf.LIZ(aVPublishContentType);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAnchorPanelForceShowExtraAnchor(AVPublishContentType aVPublishContentType) {
        if (CameraAnchorsSupportCancelSwitch.INSTANCE.isOpen() && C764860Tsf.LIZ(aVPublishContentType)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean isAnchorsStandardizationUIOptOpen(AVPublishContentType aVPublishContentType) {
        if (((Boolean) AnchorsStandardizationUIOptExperiment.LIZ.getValue()).booleanValue() && C764860Tsf.LIZ(aVPublishContentType)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final boolean popViewTakenOverByReShootGuide(Object obj) {
        InterfaceC744940T3x interfaceC744940T3xD0;
        C0TT3.LIZ.getClass();
        if (obj != null && (interfaceC744940T3xD0 = CreationReviewerExtKt.D0(obj)) != null) {
            return C0TT3.LIZ(interfaceC744940T3xD0, 2);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final void zoomView(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(view, z);
    }

    @Override // com.ss.android.ugc.aweme.services.external.IABTestService
    public final void zoomViewGroup(ViewGroup view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup(view, z, z2);
    }
}
