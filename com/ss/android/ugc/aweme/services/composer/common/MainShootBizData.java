package com.ss.android.ugc.aweme.services.composer.common;

import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.external.ui.EffectConfig;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MainShootBizData implements Serializable {
    public String activityId;
    public String activityTaskToken;
    public String answerQuestionAwemeId;
    public String applyFilterId;
    public AutoPlayType autoPlayMusicType;
    public Boolean autoStartRecording;
    public String autoUseMusic;
    public String autoUseSticker;
    public AvAlbumConfig avAlbumConfig;
    public Integer awemeType;
    public transient BizData bizData;
    public String bottomTabOnlyShow;
    public transient CameraComposer cameraComposer;
    public String challengeTaskKey;
    public Boolean clearDialogShowNeeded;
    public String clueId;
    public CommerceModel commerceModel;
    public String contributionHotSpot;
    public String customizedPropId;
    public Long decompressTime;
    public Integer defaultTab;
    public String diaryActivity;
    public String donationId;
    public String dyliteOpenAlbum;
    public transient VideoComposer editComposer;
    public int editPageButtonStyle;
    public transient EffectConfig effectConfig;
    public Long effectDownloadDuration;
    public String effectSocialData;
    public Boolean enableAutoApplyEffect;
    public Boolean enableMicOnStart;
    public String extraInfo;
    public Map<String, String> extraParams;
    public String extraPublishTagNames;
    public Effect firstSticker;
    public Integer flashStyleType;
    public String followMaterialInfo;
    public Boolean fromMain;
    public String fromMusicIdVideo;
    public Boolean fromOtherPlatform;
    public String fromPropIdVideo;
    public Boolean fromSpecialPlusV2;
    public Boolean fromSystem;
    public String goldAmount;
    public transient GrootStickerModel grootStickerModel;
    public String groupId;
    public int hasFriendLabel;
    public String hintToast;
    public Boolean isFamiliar;
    public String isFilterBusniessSticker;
    public boolean isImageBeat;
    public Boolean isPreOpenCameraSkipShootWay;
    public String isShowRedPackSticker;
    public Boolean isSuperEntrance;
    public Boolean keepChallenges;
    public String lastGidId;
    public String lastGroupId;
    public String liveDuetPath;
    public String lynxDebugUrl;
    public MagicReportData magicReportData;
    public Pair<String, String> mentionUser;
    public String musicChartParams;
    public Integer musicCutStart;
    public String musicOrigin;
    public String musicPublishFrom;
    public Integer musicType;
    public boolean mvShowCollectBtn;
    public String mvStickerId;
    public int mvTemplateStyleType;
    public String newSelectedMethod;
    public Boolean onlyOpenAlbum;
    public Boolean openFilterPanel;
    public Boolean openMusicBeats;
    public int originVideoLength;
    public int originalGidDistance;
    public String originalGroupId;
    public Boolean permissionActivityRequired;
    public String plusIconType;
    public PoiConfig poiSticker;
    public String preferedPickBtnTitle;
    public boolean prepareFilter;
    public Integer presentAlbum;
    public Boolean presetSticker;
    public int propCreator;
    public String propReqId;
    public String propSearchParams;
    public transient PublishComposer publishComposer;
    public String quickFlashStickerId;
    public String quickFlashTextInfo;
    public RecordPresetResource recordPresetResource;
    public Boolean recreateRecordPage;
    public Integer relationTag;
    public ReshootConfig reshootConfig;
    public HashMap<String, String> resourceExtraMap;
    public ReuseMobParamModel reuseMobParamModel;
    public String rpCouponId;
    public SearchParams searchParams;
    public Boolean showEffectPanel;
    public Boolean showPreloading;
    public boolean showStickerPanel;
    public String similarMusicId;
    public Boolean startInspireWhenEnter;
    public Long startRecordTime;
    public String sticker;
    public String stickerFrom;
    public Music stickerMusic;
    public StickerVideoConfig stickerVideoConfig;
    public String stickerWithMusicFilePath;
    public ArrayList<String> stickers;
    public String taskId;
    public String taskName;
    public String taskToken;
    public String templateType;
    public String topic;
    public String trackingParams;
    public Integer translationType;
    public ArrayList<String> ttsVoiceIDs;
    public ArrayList<String> ttsVoiceRefIDs;
    public Boolean useFragment;
    public ArrayList<String> vcVoiceIDs;
    public ArrayList<String> vcVoiceRefIDs;

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getActivityTaskToken() {
        return this.activityTaskToken;
    }

    public final String getAnswerQuestionAwemeId() {
        return this.answerQuestionAwemeId;
    }

    public final String getApplyFilterId() {
        return this.applyFilterId;
    }

    public final AutoPlayType getAutoPlayMusicType() {
        return this.autoPlayMusicType;
    }

    public final Boolean getAutoStartRecording() {
        return this.autoStartRecording;
    }

    public final String getAutoUseMusic() {
        return this.autoUseMusic;
    }

    public final String getAutoUseSticker() {
        return this.autoUseSticker;
    }

    public final AvAlbumConfig getAvAlbumConfig() {
        return this.avAlbumConfig;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final BizData getBizData() {
        return this.bizData;
    }

    public final String getBottomTabOnlyShow() {
        return this.bottomTabOnlyShow;
    }

    public final CameraComposer getCameraComposer() {
        return this.cameraComposer;
    }

    public final String getChallengeTaskKey() {
        return this.challengeTaskKey;
    }

    public final Boolean getClearDialogShowNeeded() {
        return this.clearDialogShowNeeded;
    }

    public final String getClueId() {
        return this.clueId;
    }

    public final CommerceModel getCommerceModel() {
        return this.commerceModel;
    }

    public final String getContributionHotSpot() {
        return this.contributionHotSpot;
    }

    public final String getCustomizedPropId() {
        return this.customizedPropId;
    }

    public final Long getDecompressTime() {
        return this.decompressTime;
    }

    public final Integer getDefaultTab() {
        return this.defaultTab;
    }

    public final String getDiaryActivity() {
        return this.diaryActivity;
    }

    public final String getDonationId() {
        return this.donationId;
    }

    public final String getDyliteOpenAlbum() {
        return this.dyliteOpenAlbum;
    }

    public final VideoComposer getEditComposer() {
        return this.editComposer;
    }

    public final int getEditPageButtonStyle() {
        return this.editPageButtonStyle;
    }

    public final EffectConfig getEffectConfig() {
        return this.effectConfig;
    }

    public final Long getEffectDownloadDuration() {
        return this.effectDownloadDuration;
    }

    public final String getEffectSocialData() {
        return this.effectSocialData;
    }

    public final Boolean getEnableAutoApplyEffect() {
        return this.enableAutoApplyEffect;
    }

    public final Boolean getEnableMicOnStart() {
        return this.enableMicOnStart;
    }

    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final String getExtraPublishTagNames() {
        return this.extraPublishTagNames;
    }

    public final Effect getFirstSticker() {
        return this.firstSticker;
    }

    public final Integer getFlashStyleType() {
        return this.flashStyleType;
    }

    public final String getFollowMaterialInfo() {
        return this.followMaterialInfo;
    }

    public final Boolean getFromMain() {
        return this.fromMain;
    }

    public final String getFromMusicIdVideo() {
        return this.fromMusicIdVideo;
    }

    public final Boolean getFromOtherPlatform() {
        return this.fromOtherPlatform;
    }

    public final String getFromPropIdVideo() {
        return this.fromPropIdVideo;
    }

    public final Boolean getFromSpecialPlusV2() {
        return this.fromSpecialPlusV2;
    }

    public final Boolean getFromSystem() {
        return this.fromSystem;
    }

    public final String getGoldAmount() {
        return this.goldAmount;
    }

    public final GrootStickerModel getGrootStickerModel() {
        return this.grootStickerModel;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final int getHasFriendLabel() {
        return this.hasFriendLabel;
    }

    public final String getHintToast() {
        return this.hintToast;
    }

    public final Boolean getKeepChallenges() {
        return this.keepChallenges;
    }

    public final String getLastGidId() {
        return this.lastGidId;
    }

    public final String getLastGroupId() {
        return this.lastGroupId;
    }

    public final String getLiveDuetPath() {
        return this.liveDuetPath;
    }

    public final String getLynxDebugUrl() {
        return this.lynxDebugUrl;
    }

    public final MagicReportData getMagicReportData() {
        return this.magicReportData;
    }

    public final Pair<String, String> getMentionUser() {
        return this.mentionUser;
    }

    public final String getMusicChartParams() {
        return this.musicChartParams;
    }

    public final Integer getMusicCutStart() {
        return this.musicCutStart;
    }

    public final String getMusicOrigin() {
        return this.musicOrigin;
    }

    public final String getMusicPublishFrom() {
        return this.musicPublishFrom;
    }

    public final Integer getMusicType() {
        return this.musicType;
    }

    public final boolean getMvShowCollectBtn() {
        return this.mvShowCollectBtn;
    }

    public final String getMvStickerId() {
        return this.mvStickerId;
    }

    public final int getMvTemplateStyleType() {
        return this.mvTemplateStyleType;
    }

    public final String getNewSelectedMethod() {
        return this.newSelectedMethod;
    }

    public final Boolean getOnlyOpenAlbum() {
        return this.onlyOpenAlbum;
    }

    public final Boolean getOpenFilterPanel() {
        return this.openFilterPanel;
    }

    public final Boolean getOpenMusicBeats() {
        return this.openMusicBeats;
    }

    public final int getOriginVideoLength() {
        return this.originVideoLength;
    }

    public final int getOriginalGidDistance() {
        return this.originalGidDistance;
    }

    public final String getOriginalGroupId() {
        return this.originalGroupId;
    }

    public final Boolean getPermissionActivityRequired() {
        return this.permissionActivityRequired;
    }

    public final String getPlusIconType() {
        return this.plusIconType;
    }

    public final PoiConfig getPoiSticker() {
        return this.poiSticker;
    }

    public final String getPreferedPickBtnTitle() {
        return this.preferedPickBtnTitle;
    }

    public final boolean getPrepareFilter() {
        return this.prepareFilter;
    }

    public final Integer getPresentAlbum() {
        return this.presentAlbum;
    }

    public final Boolean getPresetSticker() {
        return this.presetSticker;
    }

    public final int getPropCreator() {
        return this.propCreator;
    }

    public final String getPropReqId() {
        return this.propReqId;
    }

    public final String getPropSearchParams() {
        return this.propSearchParams;
    }

    public final PublishComposer getPublishComposer() {
        return this.publishComposer;
    }

    public final String getQuickFlashStickerId() {
        return this.quickFlashStickerId;
    }

    public final String getQuickFlashTextInfo() {
        return this.quickFlashTextInfo;
    }

    public final RecordPresetResource getRecordPresetResource() {
        return this.recordPresetResource;
    }

    public final Boolean getRecreateRecordPage() {
        return this.recreateRecordPage;
    }

    public final Integer getRelationTag() {
        return this.relationTag;
    }

    public final ReshootConfig getReshootConfig() {
        return this.reshootConfig;
    }

    public final HashMap<String, String> getResourceExtraMap() {
        return this.resourceExtraMap;
    }

    public final ReuseMobParamModel getReuseMobParamModel() {
        return this.reuseMobParamModel;
    }

    public final String getRpCouponId() {
        return this.rpCouponId;
    }

    public final SearchParams getSearchParams() {
        return this.searchParams;
    }

    public final Boolean getShowEffectPanel() {
        return this.showEffectPanel;
    }

    public final Boolean getShowPreloading() {
        return this.showPreloading;
    }

    public final boolean getShowStickerPanel() {
        return this.showStickerPanel;
    }

    public final String getSimilarMusicId() {
        return this.similarMusicId;
    }

    public final Boolean getStartInspireWhenEnter() {
        return this.startInspireWhenEnter;
    }

    public final Long getStartRecordTime() {
        return this.startRecordTime;
    }

    public final String getSticker() {
        return this.sticker;
    }

    public final String getStickerFrom() {
        return this.stickerFrom;
    }

    public final Music getStickerMusic() {
        return this.stickerMusic;
    }

    public final StickerVideoConfig getStickerVideoConfig() {
        return this.stickerVideoConfig;
    }

    public final String getStickerWithMusicFilePath() {
        return this.stickerWithMusicFilePath;
    }

    public final ArrayList<String> getStickers() {
        return this.stickers;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final String getTaskToken() {
        return this.taskToken;
    }

    public final String getTemplateType() {
        return this.templateType;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final String getTrackingParams() {
        return this.trackingParams;
    }

    public final Integer getTranslationType() {
        return this.translationType;
    }

    public final ArrayList<String> getTtsVoiceIDs() {
        return this.ttsVoiceIDs;
    }

    public final ArrayList<String> getTtsVoiceRefIDs() {
        return this.ttsVoiceRefIDs;
    }

    public final Boolean getUseFragment() {
        return this.useFragment;
    }

    public final ArrayList<String> getVcVoiceIDs() {
        return this.vcVoiceIDs;
    }

    public final ArrayList<String> getVcVoiceRefIDs() {
        return this.vcVoiceRefIDs;
    }

    public final Boolean isFamiliar() {
        return this.isFamiliar;
    }

    public final String isFilterBusniessSticker() {
        return this.isFilterBusniessSticker;
    }

    public final boolean isImageBeat() {
        return this.isImageBeat;
    }

    public final Boolean isPreOpenCameraSkipShootWay() {
        return this.isPreOpenCameraSkipShootWay;
    }

    public final String isShowRedPackSticker() {
        return this.isShowRedPackSticker;
    }

    public final Boolean isSuperEntrance() {
        return this.isSuperEntrance;
    }

    public MainShootBizData() {
        Boolean bool = Boolean.FALSE;
        this.keepChallenges = bool;
        this.reshootConfig = new ReshootConfig(false, null);
        this.prepareFilter = true;
        this.startInspireWhenEnter = bool;
        this.musicType = 0;
        this.translationType = 0;
        this.defaultTab = 0;
        this.onlyOpenAlbum = bool;
        this.musicCutStart = 0;
        this.avAlbumConfig = new AvAlbumConfig();
        this.mvTemplateStyleType = -1;
        this.mvShowCollectBtn = true;
        this.presentAlbum = 0;
        this.originalGidDistance = -1;
        this.permissionActivityRequired = bool;
        this.grootStickerModel = new GrootStickerModel();
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setActivityTaskToken(String str) {
        this.activityTaskToken = str;
    }

    public final void setAnswerQuestionAwemeId(String str) {
        this.answerQuestionAwemeId = str;
    }

    public final void setApplyFilterId(String str) {
        this.applyFilterId = str;
    }

    public final void setAutoPlayMusicType(AutoPlayType autoPlayType) {
        this.autoPlayMusicType = autoPlayType;
    }

    public final void setAutoStartRecording(Boolean bool) {
        this.autoStartRecording = bool;
    }

    public final void setAutoUseMusic(String str) {
        this.autoUseMusic = str;
    }

    public final void setAutoUseSticker(String str) {
        this.autoUseSticker = str;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setBizData(BizData bizData) {
        this.bizData = bizData;
    }

    public final void setBottomTabOnlyShow(String str) {
        this.bottomTabOnlyShow = str;
    }

    public final void setCameraComposer(CameraComposer cameraComposer) {
        this.cameraComposer = cameraComposer;
    }

    public final void setChallengeTaskKey(String str) {
        this.challengeTaskKey = str;
    }

    public final void setClearDialogShowNeeded(Boolean bool) {
        this.clearDialogShowNeeded = bool;
    }

    public final void setClueId(String str) {
        this.clueId = str;
    }

    public final void setCommerceModel(CommerceModel commerceModel) {
        this.commerceModel = commerceModel;
    }

    public final void setContributionHotSpot(String str) {
        this.contributionHotSpot = str;
    }

    public final void setCustomizedPropId(String str) {
        this.customizedPropId = str;
    }

    public final void setDecompressTime(Long l) {
        this.decompressTime = l;
    }

    public final void setDefaultTab(Integer num) {
        this.defaultTab = num;
    }

    public final void setDiaryActivity(String str) {
        this.diaryActivity = str;
    }

    public final void setDonationId(String str) {
        this.donationId = str;
    }

    public final void setDyliteOpenAlbum(String str) {
        this.dyliteOpenAlbum = str;
    }

    public final void setEditComposer(VideoComposer videoComposer) {
        this.editComposer = videoComposer;
    }

    public final void setEditPageButtonStyle(int i) {
        this.editPageButtonStyle = i;
    }

    public final void setEffectConfig(EffectConfig effectConfig) {
        this.effectConfig = effectConfig;
    }

    public final void setEffectDownloadDuration(Long l) {
        this.effectDownloadDuration = l;
    }

    public final void setEffectSocialData(String str) {
        this.effectSocialData = str;
    }

    public final void setEnableAutoApplyEffect(Boolean bool) {
        this.enableAutoApplyEffect = bool;
    }

    public final void setEnableMicOnStart(Boolean bool) {
        this.enableMicOnStart = bool;
    }

    public final void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public final void setExtraParams(Map<String, String> map) {
        this.extraParams = map;
    }

    public final void setExtraPublishTagNames(String str) {
        this.extraPublishTagNames = str;
    }

    public final void setFamiliar(Boolean bool) {
        this.isFamiliar = bool;
    }

    public final void setFilterBusniessSticker(String str) {
        this.isFilterBusniessSticker = str;
    }

    public final void setFirstSticker(Effect effect) {
        this.firstSticker = effect;
    }

    public final void setFlashStyleType(Integer num) {
        this.flashStyleType = num;
    }

    public final void setFollowMaterialInfo(String str) {
        this.followMaterialInfo = str;
    }

    public final void setFromMain(Boolean bool) {
        this.fromMain = bool;
    }

    public final void setFromMusicIdVideo(String str) {
        this.fromMusicIdVideo = str;
    }

    public final void setFromOtherPlatform(Boolean bool) {
        this.fromOtherPlatform = bool;
    }

    public final void setFromPropIdVideo(String str) {
        this.fromPropIdVideo = str;
    }

    public final void setFromSpecialPlusV2(Boolean bool) {
        this.fromSpecialPlusV2 = bool;
    }

    public final void setFromSystem(Boolean bool) {
        this.fromSystem = bool;
    }

    public final void setGoldAmount(String str) {
        this.goldAmount = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setHasFriendLabel(int i) {
        this.hasFriendLabel = i;
    }

    public final void setHintToast(String str) {
        this.hintToast = str;
    }

    public final void setImageBeat(boolean z) {
        this.isImageBeat = z;
    }

    public final void setKeepChallenges(Boolean bool) {
        this.keepChallenges = bool;
    }

    public final void setLastGidId(String str) {
        this.lastGidId = str;
    }

    public final void setLastGroupId(String str) {
        this.lastGroupId = str;
    }

    public final void setLiveDuetPath(String str) {
        this.liveDuetPath = str;
    }

    public final void setLynxDebugUrl(String str) {
        this.lynxDebugUrl = str;
    }

    public final void setMagicReportData(MagicReportData magicReportData) {
        this.magicReportData = magicReportData;
    }

    public final void setMentionUser(Pair<String, String> pair) {
        this.mentionUser = pair;
    }

    public final void setMusicChartParams(String str) {
        this.musicChartParams = str;
    }

    public final void setMusicCutStart(Integer num) {
        this.musicCutStart = num;
    }

    public final void setMusicOrigin(String str) {
        this.musicOrigin = str;
    }

    public final void setMusicPublishFrom(String str) {
        this.musicPublishFrom = str;
    }

    public final void setMusicType(Integer num) {
        this.musicType = num;
    }

    public final void setMvShowCollectBtn(boolean z) {
        this.mvShowCollectBtn = z;
    }

    public final void setMvStickerId(String str) {
        this.mvStickerId = str;
    }

    public final void setMvTemplateStyleType(int i) {
        this.mvTemplateStyleType = i;
    }

    public final void setNewSelectedMethod(String str) {
        this.newSelectedMethod = str;
    }

    public final void setOnlyOpenAlbum(Boolean bool) {
        this.onlyOpenAlbum = bool;
    }

    public final void setOpenFilterPanel(Boolean bool) {
        this.openFilterPanel = bool;
    }

    public final void setOpenMusicBeats(Boolean bool) {
        this.openMusicBeats = bool;
    }

    public final void setOriginVideoLength(int i) {
        this.originVideoLength = i;
    }

    public final void setOriginalGidDistance(int i) {
        this.originalGidDistance = i;
    }

    public final void setOriginalGroupId(String str) {
        this.originalGroupId = str;
    }

    public final void setPermissionActivityRequired(Boolean bool) {
        this.permissionActivityRequired = bool;
    }

    public final void setPlusIconType(String str) {
        this.plusIconType = str;
    }

    public final void setPoiSticker(PoiConfig poiConfig) {
        this.poiSticker = poiConfig;
    }

    public final void setPreOpenCameraSkipShootWay(Boolean bool) {
        this.isPreOpenCameraSkipShootWay = bool;
    }

    public final void setPreferedPickBtnTitle(String str) {
        this.preferedPickBtnTitle = str;
    }

    public final void setPrepareFilter(boolean z) {
        this.prepareFilter = z;
    }

    public final void setPresentAlbum(Integer num) {
        this.presentAlbum = num;
    }

    public final void setPresetSticker(Boolean bool) {
        this.presetSticker = bool;
    }

    public final void setPropCreator(int i) {
        this.propCreator = i;
    }

    public final void setPropReqId(String str) {
        this.propReqId = str;
    }

    public final void setPropSearchParams(String str) {
        this.propSearchParams = str;
    }

    public final void setPublishComposer(PublishComposer publishComposer) {
        this.publishComposer = publishComposer;
    }

    public final void setQuickFlashStickerId(String str) {
        this.quickFlashStickerId = str;
    }

    public final void setQuickFlashTextInfo(String str) {
        this.quickFlashTextInfo = str;
    }

    public final void setRecordPresetResource(RecordPresetResource recordPresetResource) {
        this.recordPresetResource = recordPresetResource;
    }

    public final void setRecreateRecordPage(Boolean bool) {
        this.recreateRecordPage = bool;
    }

    public final void setRelationTag(Integer num) {
        this.relationTag = num;
    }

    public final void setResourceExtraMap(HashMap<String, String> map) {
        this.resourceExtraMap = map;
    }

    public final void setReuseMobParamModel(ReuseMobParamModel reuseMobParamModel) {
        this.reuseMobParamModel = reuseMobParamModel;
    }

    public final void setRpCouponId(String str) {
        this.rpCouponId = str;
    }

    public final void setSearchParams(SearchParams searchParams) {
        this.searchParams = searchParams;
    }

    public final void setShowEffectPanel(Boolean bool) {
        this.showEffectPanel = bool;
    }

    public final void setShowPreloading(Boolean bool) {
        this.showPreloading = bool;
    }

    public final void setShowRedPackSticker(String str) {
        this.isShowRedPackSticker = str;
    }

    public final void setShowStickerPanel(boolean z) {
        this.showStickerPanel = z;
    }

    public final void setSimilarMusicId(String str) {
        this.similarMusicId = str;
    }

    public final void setStartInspireWhenEnter(Boolean bool) {
        this.startInspireWhenEnter = bool;
    }

    public final void setStartRecordTime(Long l) {
        this.startRecordTime = l;
    }

    public final void setSticker(String str) {
        this.sticker = str;
    }

    public final void setStickerFrom(String str) {
        this.stickerFrom = str;
    }

    public final void setStickerMusic(Music music) {
        this.stickerMusic = music;
    }

    public final void setStickerVideoConfig(StickerVideoConfig stickerVideoConfig) {
        this.stickerVideoConfig = stickerVideoConfig;
    }

    public final void setStickerWithMusicFilePath(String str) {
        this.stickerWithMusicFilePath = str;
    }

    public final void setStickers(ArrayList<String> arrayList) {
        this.stickers = arrayList;
    }

    public final void setSuperEntrance(Boolean bool) {
        this.isSuperEntrance = bool;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }

    public final void setTemplateType(String str) {
        this.templateType = str;
    }

    public final void setTopic(String str) {
        this.topic = str;
    }

    public final void setTrackingParams(String str) {
        this.trackingParams = str;
    }

    public final void setTranslationType(Integer num) {
        this.translationType = num;
    }

    public final void setTtsVoiceIDs(ArrayList<String> arrayList) {
        this.ttsVoiceIDs = arrayList;
    }

    public final void setTtsVoiceRefIDs(ArrayList<String> arrayList) {
        this.ttsVoiceRefIDs = arrayList;
    }

    public final void setUseFragment(Boolean bool) {
        this.useFragment = bool;
    }

    public final void setVcVoiceIDs(ArrayList<String> arrayList) {
        this.vcVoiceIDs = arrayList;
    }

    public final void setVcVoiceRefIDs(ArrayList<String> arrayList) {
        this.vcVoiceRefIDs = arrayList;
    }

    public final void setAvAlbumConfig(AvAlbumConfig avAlbumConfig) {
        Intrinsics.checkNotNullParameter(avAlbumConfig, "<set-?>");
        this.avAlbumConfig = avAlbumConfig;
    }

    public final void setGrootStickerModel(GrootStickerModel grootStickerModel) {
        Intrinsics.checkNotNullParameter(grootStickerModel, "<set-?>");
        this.grootStickerModel = grootStickerModel;
    }

    public final void setReshootConfig(ReshootConfig reshootConfig) {
        Intrinsics.checkNotNullParameter(reshootConfig, "<set-?>");
        this.reshootConfig = reshootConfig;
    }

    public final void flashMobStickerJoinMode(InteractStickerStruct flashMobSticker) {
        Intrinsics.checkNotNullParameter(flashMobSticker, "flashMobSticker");
        if (flashMobSticker.getType() == 24) {
            StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
            FlashMobInfoStruct flashMobInfoStruct = flashMobSticker.flashMobInfo;
            if (flashMobInfoStruct != null) {
                Intrinsics.checkNotNull(flashMobInfoStruct);
                flashMobInfoStruct.isJoinMode = true;
                String speakId = null;
                FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
                flashMobExtraData.setMode(1);
                FlashMobInfoStruct flashMobInfoStruct2 = flashMobSticker.flashMobInfo;
                Intrinsics.checkNotNull(flashMobInfoStruct2);
                flashMobExtraData.setFlashMobId(flashMobInfoStruct2.id);
                FlashMobInfoStruct flashMobInfoStruct3 = flashMobSticker.flashMobInfo;
                Boolean isUseMusic = null;
                if (flashMobInfoStruct3 != null) {
                    speakId = flashMobInfoStruct3.getSpeakId();
                }
                flashMobExtraData.setFlashMobSpeakId(speakId);
                FlashMobInfoStruct flashMobInfoStruct4 = flashMobSticker.flashMobInfo;
                if (flashMobInfoStruct4 != null) {
                    isUseMusic = flashMobInfoStruct4.getIsUseMusic();
                }
                flashMobExtraData.setUseMusic(isUseMusic);
                stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
            }
            stickerVideoConfig.setFlashMobStickerStruct(flashMobSticker);
            this.stickerVideoConfig = stickerVideoConfig;
        }
    }

    public final void addToResourceExtraMap(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.resourceExtraMap == null) {
            this.resourceExtraMap = new HashMap<>();
        }
        HashMap<String, String> map = this.resourceExtraMap;
        if (map != null) {
            map.put(key, str);
        }
    }
}
