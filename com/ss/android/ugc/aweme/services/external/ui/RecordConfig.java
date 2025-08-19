package com.ss.android.ugc.aweme.services.external.ui;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.HtsStickerInspireModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.social.SocialData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class RecordConfig implements Serializable {
    public static final Companion Companion = new Companion();
    public String activityExtraJsonContent;
    public String activityFeedJsonContent;
    public String activityId;
    public String activityMobJsonContent;
    public String activityTaskToken;
    public Integer activityVideoType;
    public AICreationConfig aiCreationConfig;
    public AICreationStickerInfo aiCreationStickerInfo;
    public String aigcGenerateResourceType;
    public String albumDefaultTab;
    public String answerQuestionAwemeId;
    public String applyFilterId;
    public String arEffectId;
    public Boolean autoOpenUploadPage;
    public AutoPlayType autoPlayMusicType;
    public Boolean autoStartRecording;
    public String autoUseMusic;
    public String autoUseSticker;
    public AvAlbumConfig avAlbumConfig;
    public Long awemeDuration;
    public String awemeId;
    public Integer awemeType;
    public BizData bizData;
    public String bottomTabOnlyShow;
    public CameraComposer cameraComposer;
    public Integer cameraFacing;
    public Challenge challenge;
    public String challengeId;
    public String challengeIds;
    public String challengeTaskKey;
    public List<? extends Challenge> challenges;
    public ChallengeCenter challengesCenter;
    public UrlModel chatUserHead;
    public Boolean clearDialogShowNeeded;
    public String clueId;
    public CommentVideoConfig commentVideoConfig;
    public CommerceModel commerceModel;
    public String contentSource;
    public String contentType;
    public int continueEditScene;
    public String contributionHotSpot;
    public String conversationId;
    public String conversationName;
    public String creationId;
    public String customizedPropId;
    public Long decompressTime;
    public Integer defaultTab;
    public String diaryActivity;
    public String donationId;
    public String duetOriginId;
    public String dyliteOpenAlbum;
    public VideoComposer editComposer;
    public int editPageButtonStyle;
    public EffectConfig effectConfig;
    public Long effectDownloadDuration;
    public String effectSocialData;
    public Boolean enableAutoApplyEffect;
    public Boolean enableMicOnStart;
    public String enterDetailMethod;
    public String enterFrom;
    public String enterMethod;
    public String enterMusicDetailMethod;
    public String enterMvDetailMethod;
    public String enterPropDetailMethod;
    public String extraInfo;
    public Map<String, String> extraParams;
    public String extraPublishTagNames;
    public boolean fetchVidFeatures;
    public Effect firstSticker;
    public Integer flashStyleType;
    public String followMaterialInfo;
    public String fromGroupId;
    public Boolean fromMain;
    public String fromMusicIdVideo;
    public Boolean fromOtherPlatform;
    public String fromPropIdVideo;
    public Boolean fromSpecialPlus;
    public Boolean fromSpecialPlusV2;
    public Boolean fromSystem;
    public String goldAmount;
    public GrootStickerModel grootStickerModel;
    public String groupId;
    public int hasFriendLabel;
    public String highlightCfUid;
    public String hintToast;
    public String hotSpotId;
    public HtsStickerInspireModel htsStickerInspireModel;
    public String imEntrance;
    public String imStoryToUserId;
    public String imageTemplateId;
    public InspireConfig inspireConfig;
    public Integer isDefaultProp;
    public boolean isDuetSingInClient;
    public boolean isDynamicRecord;
    public Boolean isFamiliar;
    public String isFilterBusniessSticker;
    public boolean isFromJSB;
    public boolean isFromSchema;
    public boolean isImageBeat;
    public boolean isShowAiTextByForce;
    public String isShowRedPackSticker;
    public Boolean isSimpleMode;
    public Boolean isSingleSongUseMerged;
    public int isTodayInPast;
    public Boolean keepChallenges;
    public PublishNoLandingStack landingStack;
    public String lastGidId;
    public String lastGroupId;
    public String liveDuetPath;
    public LiveParams liveParams;
    public LocalHashtagConfig localHashtagConfig;
    public String lynxDebugUrl;
    public CreationParamsConfig mCreationParamsConfig;
    public MagicReportData magicReportData;
    public Pair<String, String> mentionUser;
    public MiniAppConfig miniAppConfig;
    public String musicChartParams;
    public Integer musicCutStart;
    public Long musicDownloadDuration;
    public String musicId;
    public MusicModel musicModel;
    public String musicOrigin;
    public String musicPath;
    public Integer musicPlayInPoint;
    public String musicPublishFrom;
    public String musicSticker;
    public Integer musicType;
    public Effect musicWithStickerEffect;
    public long mvClickStartTime;
    public String mvDetailType;
    public String mvEnterAlbumMethod;
    public String mvLokiId;
    public boolean mvShowCollectBtn;
    public String mvSource;
    public Effect mvSticker;
    public String mvStickerId;
    public int mvTemplateStyleType;
    public String mvpTabName;
    public NearbyModel nearbyModel;
    public String newSelectedMethod;
    public Boolean noShowDaily;
    public Anchor nonCommerceAnchor;
    public Boolean onlyOpenAlbum;
    public Boolean openFilterPanel;
    public Boolean openMusicBeats;
    public ShareContext openPlatformShareContext;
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
    public String presetTrackParamsForEvents;
    public String previousPage;
    public Integer propCardPosition;
    public int propCreator;
    public String propListId;
    public String propReqId;
    public String propSearchParams;
    public PublishComposer publishComposer;
    public Boolean publishNoLanding;
    public String publishNoLandingSchema;
    public String publishReason;
    public QuestionInfoModel questionInfoModel;
    public String quickFlashStickerId;
    public String quickFlashTextInfo;
    public String reactId;
    public Effect recommendSticker;
    public RecordPresetResource recordPresetResource;
    public Boolean recreateRecordPage;
    public String redPacketMsgID;
    public Integer relationTag;
    public ReshootConfig reshootConfig;
    public HashMap<String, String> resourceExtraMap;
    public int restoreType;
    public Boolean reuseForMvChallenge;
    public ReuseMobParamModel reuseMobParamModel;
    public String rpCouponId;
    public SearchParams searchParams;
    public String shootEnterFrom;
    public String shootEnterMethod;
    public String shootEntrance;
    public ShootPlaylistAnchorConfig shootPlaylistAnchorConfig;
    public String shootPreviousPage;
    public ShootScanConfig shootScanConfig;
    public String shootway;
    public Boolean showEffectPanel;
    public String showPostPrivacyToast;
    public Boolean showPreloading;
    public boolean showStickerPanel;
    public String similarMusicId;
    public Music singleSongMergedMusic;
    public Music singleSongMusic;
    public SocialData socialData;
    public HashMap<String, String> starAtlasConfig;
    public Boolean startInspireWhenEnter;
    public Long startRecordTime;
    public String staus;
    public String sticker;
    public String stickerFrom;
    public Music stickerMusic;
    public StickerVideoConfig stickerVideoConfig;
    public String stickerWithMusicFilePath;
    public ArrayList<String> stickers;
    public String tagId;
    public String taskId;
    public String taskName;
    public HashMap<String, String> taskPlatformConfig;
    public String taskToken;
    public String templateType;
    public String topic;
    public String trackingParams;
    public Integer translationType;
    public ArrayList<String> ttsVoiceIDs;
    public ArrayList<String> ttsVoiceRefIDs;
    public String type;
    public Boolean useFragment;
    public boolean useStickerInCollect;
    public ArrayList<String> vcVoiceIDs;
    public ArrayList<String> vcVoiceRefIDs;
    public Integer videoCoding;
    public Long videoDownloadDuration;
    public Map<String, String> passThroughMobParams = new LinkedHashMap();
    public Boolean enableInitCameraEarly = Boolean.TRUE;

    @JvmStatic
    public static final Builder flashMobStickerJoinMode(Builder builder, InteractStickerStruct interactStickerStruct) {
        Companion.flashMobStickerJoinMode(builder, interactStickerStruct);
        return builder;
    }

    public static /* synthetic */ void getRestoreType$annotations() {
    }

    @JvmStatic
    public static final boolean isOpenCameraTab(int i) {
        return Companion.isOpenCameraTab(i);
    }

    public static class Builder {
        public RecordConfig config;

        public final Builder dailySticker(Effect dailySticker) {
            Intrinsics.checkNotNullParameter(dailySticker, "dailySticker");
            return this;
        }

        public final Builder isDailySticker(boolean z) {
            return this;
        }

        public final Builder showRecordDailySticker(boolean z) {
            return this;
        }

        public final RecordConfig config() {
            return this.config;
        }

        public final RecordConfig build() {
            postProcessing();
            return this.config;
        }

        public Builder() {
            this.config = new RecordConfig();
        }

        private final void postProcessing() {
            String effectSocialData;
            Effect customizedProp;
            String customizedPropId;
            Effect effect;
            MusicModel musicModel;
            String effectId;
            RecordPresetResource recordPresetResource = this.config.getRecordPresetResource();
            if (recordPresetResource == null) {
                recordPresetResource = new RecordPresetResource(null, null, null, null, null, null, null, null, null, null, null, null);
            }
            HashMap<String, String> extraMap = null;
            if (this.config.getAutoUseMusic() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, this.config.getAutoUseMusic(), recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                this.config.setAutoUseMusic(null);
            }
            if (this.config.getMusicId() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, this.config.getMusicId(), recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                this.config.setMusicId(null);
            }
            if (this.config.getAutoUseSticker() != null) {
                recordPresetResource = recordPresetResource.copy(this.config.getAutoUseSticker(), recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                this.config.setAutoUseSticker(null);
            }
            if (this.config.getSticker() != null) {
                recordPresetResource = recordPresetResource.copy(this.config.getSticker(), recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                this.config.setSticker(null);
            }
            if (this.config.getCustomizedPropId() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, this.config.getCustomizedPropId(), recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                this.config.setCustomizedPropId(null);
            }
            if (this.config.getEffectSocialData() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, this.config.getEffectSocialData(), recordPresetResource.extraMap);
                this.config.setEffectSocialData(null);
            }
            if (this.config.getResourceExtraMap() != null) {
                recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, this.config.getResourceExtraMap());
                this.config.setResourceExtraMap(null);
            }
            if (this.config.getRecordPresetResource() != null) {
                if (recordPresetResource.getEffectId() == null) {
                    RecordPresetResource recordPresetResource2 = this.config.getRecordPresetResource();
                    if (recordPresetResource2 != null) {
                        effectId = recordPresetResource2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    recordPresetResource = recordPresetResource.copy(effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getMusicModel() == null) {
                    RecordPresetResource recordPresetResource3 = this.config.getRecordPresetResource();
                    if (recordPresetResource3 != null) {
                        musicModel = recordPresetResource3.getMusicModel();
                    } else {
                        musicModel = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getEffect() == null) {
                    RecordPresetResource recordPresetResource4 = this.config.getRecordPresetResource();
                    if (recordPresetResource4 != null) {
                        effect = recordPresetResource4.getEffect();
                    } else {
                        effect = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getCustomizedPropId() == null) {
                    RecordPresetResource recordPresetResource5 = this.config.getRecordPresetResource();
                    if (recordPresetResource5 != null) {
                        customizedPropId = recordPresetResource5.getCustomizedPropId();
                    } else {
                        customizedPropId = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getCustomizedProp() == null) {
                    RecordPresetResource recordPresetResource6 = this.config.getRecordPresetResource();
                    if (recordPresetResource6 != null) {
                        customizedProp = recordPresetResource6.getCustomizedProp();
                    } else {
                        customizedProp = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                String imageTemplateId = this.config.getImageTemplateId();
                if (imageTemplateId != null && imageTemplateId.length() > 0) {
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, this.config.getImageTemplateId(), recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getEffectSocialData() == null) {
                    RecordPresetResource recordPresetResource7 = this.config.getRecordPresetResource();
                    if (recordPresetResource7 != null) {
                        effectSocialData = recordPresetResource7.getEffectSocialData();
                    } else {
                        effectSocialData = null;
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, effectSocialData, recordPresetResource.extraMap);
                }
                if (recordPresetResource.getExtraMap() == null) {
                    RecordPresetResource recordPresetResource8 = this.config.getRecordPresetResource();
                    if (recordPresetResource8 != null) {
                        extraMap = recordPresetResource8.getExtraMap();
                    }
                    recordPresetResource = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, extraMap);
                }
            }
            if (!recordPresetResource.isEmpty()) {
                this.config.setRecordPresetResource(recordPresetResource);
            }
        }

        public final Builder activityExtraJsonContent(String str) {
            this.config.setActivityExtraJsonContent(str);
            return this;
        }

        public final Builder activityFeedJsonContent(String str) {
            this.config.setActivityFeedJsonContent(str);
            return this;
        }

        public final Builder activityId(String str) {
            this.config.setActivityId(str);
            return this;
        }

        public final Builder activityMobContent(String str) {
            this.config.setActivityMobJsonContent(str);
            return this;
        }

        public final Builder answerQuestionAwemeId(String str) {
            this.config.setAnswerQuestionAwemeId(str);
            return this;
        }

        public final Builder applyFilterId(String str) {
            this.config.setApplyFilterId(str);
            return this;
        }

        public final Builder arEffectId(String str) {
            this.config.setArEffectId(str);
            return this;
        }

        public final Builder autoOpenUploadPage(Boolean bool) {
            this.config.setAutoOpenUploadPage(bool);
            return this;
        }

        public final Builder autoUseSticker(String str) {
            this.config.setAutoUseSticker(str);
            return this;
        }

        public final Builder awemeDuration(Long l) {
            this.config.setAwemeDuration(l);
            return this;
        }

        public final Builder awemeId(String str) {
            this.config.setAwemeId(str);
            return this;
        }

        public final Builder awemeType(Integer num) {
            this.config.setAwemeType(num);
            return this;
        }

        public final Builder bottomTabOnlyShow(String str) {
            this.config.setBottomTabOnlyShow(str);
            return this;
        }

        public final Builder cameraComposer(CameraComposer cameraComposer) {
            this.config.setCameraComposer(cameraComposer);
            return this;
        }

        public final Builder challenge(Challenge challenge) {
            this.config.setChallenge(challenge);
            return this;
        }

        public final Builder challengeId(String str) {
            this.config.setChallengeId(str);
            return this;
        }

        public final Builder challengeIds(String str) {
            this.config.setChallengeIds(str);
            return this;
        }

        public final Builder challengeTaskKey(String str) {
            this.config.setChallengeTaskKey(str);
            return this;
        }

        public final Builder chatUserHead(UrlModel urlModel) {
            this.config.setChatUserHead(urlModel);
            return this;
        }

        public final Builder clearDialogShowNeeded(Boolean bool) {
            this.config.setClearDialogShowNeeded(bool);
            return this;
        }

        public final Builder clueId(String str) {
            this.config.setClueId(str);
            return this;
        }

        public final Builder commerceModel(CommerceModel commerceModel) {
            this.config.setCommerceModel(commerceModel);
            return this;
        }

        public final Builder contentSource(String str) {
            this.config.setContentSource(str);
            return this;
        }

        public final Builder contentType(String str) {
            this.config.setContentType(str);
            return this;
        }

        public final Builder contributionHotSpot(String str) {
            this.config.setContributionHotSpot(str);
            return this;
        }

        public final Builder conversationId(String str) {
            this.config.setConversationId(str);
            return this;
        }

        public final Builder conversationName(String str) {
            this.config.setConversationName(str);
            return this;
        }

        public final Builder createType(String str) {
            this.config.setType(str);
            return this;
        }

        public final Builder creationId(String str) {
            this.config.setCreationId(str);
            return this;
        }

        public final Builder customPropId(String str) {
            this.config.setCustomizedPropId(str);
            return this;
        }

        public final Builder diaryActivity(String str) {
            this.config.setDiaryActivity(str);
            return this;
        }

        public final Builder donationId(String str) {
            this.config.setDonationId(str);
            return this;
        }

        public final Builder duetOriginId(String str) {
            this.config.setDuetOriginId(str);
            return this;
        }

        public final Builder dyliteOpenAlbum(String str) {
            this.config.setDyliteOpenAlbum(str);
            return this;
        }

        public final Builder editComposer(VideoComposer videoComposer) {
            this.config.setEditComposer(videoComposer);
            return this;
        }

        public final Builder editPageButtonStyle(int i) {
            this.config.setEditPageButtonStyle(i);
            return this;
        }

        public final Builder effectSocialData(String str) {
            this.config.setEffectSocialData(str);
            return this;
        }

        public final Builder enableInitCameraEarly(Boolean bool) {
            this.config.setEnableInitCameraEarly(bool);
            return this;
        }

        public final Builder enableMicOnStart(Boolean bool) {
            this.config.setEnableMicOnStart(bool);
            return this;
        }

        public final Builder enterDetailMethod(String str) {
            this.config.setEnterDetailMethod(str);
            return this;
        }

        public final Builder enterFrom(String str) {
            this.config.setEnterFrom(str);
            return this;
        }

        public final Builder enterMethod(String str) {
            this.config.setEnterMethod(str);
            return this;
        }

        public final Builder enterMusicDetailMethod(String str) {
            this.config.setEnterMusicDetailMethod(str);
            return this;
        }

        public final Builder enterMvDetailMethod(String str) {
            this.config.setEnterMvDetailMethod(str);
            return this;
        }

        public final Builder enterPropDetailMethod(String str) {
            this.config.setEnterPropDetailMethod(str);
            return this;
        }

        public final Builder entrance(String str) {
            this.config.setImEntrance(str);
            return this;
        }

        public final Builder extraInfo(String str) {
            this.config.setExtraInfo(str);
            return this;
        }

        public final Builder fetchVidFeatures(boolean z) {
            this.config.setFetchVidFeatures(z);
            return this;
        }

        public final Builder filterBuinessSticker(String str) {
            this.config.setFilterBusniessSticker(str);
            return this;
        }

        public final Builder fromGroupId(String str) {
            this.config.setFromGroupId(str);
            return this;
        }

        public final Builder fromMusicIdVideo(String str) {
            this.config.setFromMusicIdVideo(str);
            return this;
        }

        public final Builder fromPropIdVideo(String str) {
            this.config.setFromPropIdVideo(str);
            return this;
        }

        public final Builder fromSystem(Boolean bool) {
            this.config.setFromSystem(bool);
            return this;
        }

        public final Builder goldAmount(String str) {
            this.config.setGoldAmount(str);
            return this;
        }

        public final Builder groupId(String str) {
            this.config.setGroupId(str);
            return this;
        }

        public final Builder hasFriendLabel(int i) {
            this.config.setHasFriendLabel(i);
            return this;
        }

        public final Builder hintToast(String str) {
            this.config.setHintToast(str);
            return this;
        }

        public final Builder hotSpotId(String str) {
            this.config.setHotSpotId(str);
            return this;
        }

        public final Builder htsStickerInspireModel(HtsStickerInspireModel htsStickerInspireModel) {
            this.config.setHtsStickerInspireModel(htsStickerInspireModel);
            return this;
        }

        public final Builder imStoryToUserId(String str) {
            this.config.setImStoryToUserId(str);
            return this;
        }

        public final Builder imageTemplateId(String str) {
            this.config.setImageTemplateId(str);
            return this;
        }

        public final Builder isCheckPointContinueEdit(int i) {
            this.config.setContinueEditScene(i);
            return this;
        }

        public final Builder isDefaultProp(Integer num) {
            this.config.setDefaultProp(num);
            return this;
        }

        public final Builder isDuetSingInClient(boolean z) {
            this.config.setDuetSingInClient(z);
            return this;
        }

        public final Builder isDynamicRecord(boolean z) {
            this.config.setDynamicRecord(z);
            return this;
        }

        public final Builder isFromJSB(boolean z) {
            this.config.setFromJSB(z);
            return this;
        }

        public final Builder isFromSchema(boolean z) {
            this.config.setFromSchema(z);
            return this;
        }

        public final Builder isImageBeat(boolean z) {
            this.config.setImageBeat(z);
            return this;
        }

        public final Builder isShowAiTextByForce(boolean z) {
            this.config.setShowAiTextByForce(z);
            return this;
        }

        public final Builder isShowRedPackSticker(String str) {
            this.config.setShowRedPackSticker(str);
            return this;
        }

        public final Builder isTodayInPast(int i) {
            this.config.setTodayInPast(i);
            return this;
        }

        public final Builder landingStack(PublishNoLandingStack publishNoLandingStack) {
            this.config.setLandingStack(publishNoLandingStack);
            return this;
        }

        public final Builder lastGidId(String str) {
            this.config.setLastGidId(str);
            return this;
        }

        public final Builder lastGroupId(String str) {
            this.config.setLastGroupId(str);
            return this;
        }

        public final Builder liveDuetPath(String str) {
            this.config.setLiveDuetPath(str);
            return this;
        }

        public final Builder liveParams(LiveParams liveParams) {
            this.config.setLiveParams(liveParams);
            return this;
        }

        public final Builder localHashtagConfig(LocalHashtagConfig localHashtagConfig) {
            this.config.setLocalHashtagConfig(localHashtagConfig);
            return this;
        }

        public final Builder lynxDebugUrl(String str) {
            this.config.setLynxDebugUrl(str);
            return this;
        }

        public final Builder magicReportData(MagicReportData magicReportData) {
            this.config.setMagicReportData(magicReportData);
            return this;
        }

        public final Builder musicId(String str) {
            this.config.setMusicId(str);
            return this;
        }

        public final Builder musicModel(MusicModel musicModel) {
            this.config.setMusicModel(musicModel);
            return this;
        }

        public final Builder musicPublishFrom(String str) {
            this.config.setMusicPublishFrom(str);
            return this;
        }

        public final Builder musicPublishParams(String str) {
            this.config.setMusicChartParams(str);
            return this;
        }

        public final Builder musicWithSticker(Effect effect) {
            this.config.setMusicWithStickerEffect(effect);
            return this;
        }

        public final Builder mvClickStartTime(long j) {
            this.config.setMvClickStartTime(j);
            return this;
        }

        public final Builder mvDetailType(String str) {
            this.config.setMvDetailType(str);
            return this;
        }

        public final Builder mvEnterAlbumMethod(String str) {
            this.config.setMvEnterAlbumMethod(str);
            return this;
        }

        public final Builder mvLokiId(String str) {
            this.config.setMvLokiId(str);
            return this;
        }

        public final Builder mvPageStyle(int i) {
            this.config.setMvTemplateStyleType(i);
            return this;
        }

        public final Builder mvPresentAlbum(Integer num) {
            this.config.setPresentAlbum(num);
            return this;
        }

        public final Builder mvShowCollectBtn(boolean z) {
            this.config.setMvShowCollectBtn(z);
            return this;
        }

        public final Builder mvSource(String str) {
            this.config.setMvSource(str);
            return this;
        }

        public final Builder mvStickerId(String str) {
            this.config.setMvStickerId(str);
            return this;
        }

        public final Builder mvpTabName(String str) {
            this.config.setMvpTabName(str);
            return this;
        }

        public final Builder newSelectedMethod(String str) {
            this.config.setNewSelectedMethod(str);
            return this;
        }

        public final Builder noShowDaily(Boolean bool) {
            this.config.setNoShowDaily(bool);
            return this;
        }

        public final Builder nonCommerceAnchor(Anchor anchor) {
            this.config.setNonCommerceAnchor(anchor);
            return this;
        }

        public final Builder onlyOpenAlbum(Boolean bool) {
            this.config.setOnlyOpenAlbum(bool);
            return this;
        }

        public final Builder openFilterPanel(Boolean bool) {
            this.config.setOpenFilterPanel(bool);
            return this;
        }

        public final Builder openMusicBeats(Boolean bool) {
            this.config.setOpenMusicBeats(bool);
            return this;
        }

        public final Builder openPlatformShareContext(ShareContext shareContext) {
            this.config.setOpenPlatformShareContext(shareContext);
            return this;
        }

        public final Builder originVideoLength(int i) {
            this.config.setOriginVideoLength(i);
            return this;
        }

        public final Builder originalGroupId(String str) {
            this.config.setOriginalGroupId(str);
            return this;
        }

        public final Builder plusIconType(String str) {
            this.config.setPlusIconType(str);
            return this;
        }

        public final Builder preferedPickBtnTitle(String str) {
            this.config.setPreferedPickBtnTitle(str);
            return this;
        }

        public final Builder prepareFilter(boolean z) {
            this.config.setPrepareFilter(z);
            return this;
        }

        public final Builder presetTrackParamsForEvents(String str) {
            this.config.setPresetTrackParamsForEvents(str);
            return this;
        }

        public final Builder previousPage(String str) {
            this.config.setPreviousPage(str);
            return this;
        }

        public final Builder propCreator(int i) {
            this.config.setPropCreator(i);
            return this;
        }

        public final Builder propList(String str) {
            this.config.setPropListId(str);
            return this;
        }

        public final Builder propReqId(String str) {
            this.config.setPropReqId(str);
            return this;
        }

        public final Builder propSearchParams(String str) {
            this.config.setPropSearchParams(str);
            return this;
        }

        public final Builder publishComposer(PublishComposer publishComposer) {
            this.config.setPublishComposer(publishComposer);
            return this;
        }

        public final Builder publishNoLanding(Boolean bool) {
            this.config.setPublishNoLanding(bool);
            return this;
        }

        public final Builder publishNoLandingSchema(String str) {
            this.config.setPublishNoLandingSchema(str);
            return this;
        }

        public final Builder reactId(String str) {
            this.config.setReactId(str);
            return this;
        }

        public final Builder recommendSticker(Effect effect) {
            this.config.setRecommendSticker(effect);
            return this;
        }

        public final Builder redPacketMsgID(String str) {
            this.config.setRedPacketMsgID(str);
            return this;
        }

        public final Builder restoreType(int i) {
            this.config.setRestoreType(i);
            return this;
        }

        public final Builder reuseMobParamModel(ReuseMobParamModel reuseMobParamModel) {
            this.config.setReuseMobParamModel(reuseMobParamModel);
            return this;
        }

        public final Builder rpCouponId(String str) {
            this.config.setRpCouponId(str);
            return this;
        }

        public final Builder shootEnterFrom(String str) {
            this.config.setShootEnterFrom(str);
            return this;
        }

        public final Builder shootEnterMethod(String str) {
            this.config.setShootEnterMethod(str);
            return this;
        }

        public final Builder shootEntrance(String str) {
            this.config.setShootEntrance(str);
            return this;
        }

        public final Builder shootPreviousPage(String str) {
            this.config.setShootPreviousPage(str);
            return this;
        }

        public final Builder shootWay(String str) {
            this.config.setShootway(str);
            return this;
        }

        public final Builder showStickerPanel(boolean z) {
            this.config.setShowStickerPanel(z);
            return this;
        }

        public final Builder similarMusicId(String str) {
            this.config.setSimilarMusicId(str);
            return this;
        }

        public final Builder starAtlasConfig(HashMap<String, String> map) {
            this.config.setStarAtlasConfig(map);
            return this;
        }

        public final Builder sticker(String str) {
            this.config.setSticker(str);
            return this;
        }

        public final Builder stickerFrom(String str) {
            this.config.setStickerFrom(str);
            return this;
        }

        public final Builder stickerMusic(Music music) {
            this.config.setStickerMusic(music);
            return this;
        }

        public final Builder stickerParams(Map<String, String> map) {
            this.config.setExtraParams(map);
            return this;
        }

        public final Builder stickerWithMusicFilePath(String str) {
            this.config.setStickerWithMusicFilePath(str);
            return this;
        }

        public final Builder tagId(String str) {
            this.config.setTagId(str);
            return this;
        }

        public final Builder taskId(String str) {
            this.config.setTaskId(str);
            return this;
        }

        public final Builder taskName(String str) {
            this.config.setTaskName(str);
            return this;
        }

        public final Builder taskPlatformConfig(HashMap<String, String> map) {
            this.config.setTaskPlatformConfig(map);
            return this;
        }

        public final Builder taskToken(String str) {
            this.config.setTaskToken(str);
            return this;
        }

        public final Builder templateType(String str) {
            this.config.setTemplateType(str);
            return this;
        }

        public final Builder topic(String str) {
            this.config.setTopic(str);
            return this;
        }

        public final Builder trackingParams(String str) {
            this.config.setTrackingParams(str);
            return this;
        }

        public final Builder usePresetSticker(Boolean bool) {
            this.config.setPresetSticker(bool);
            return this;
        }

        public final Builder videoCoding(Integer num) {
            this.config.setVideoCoding(num);
            return this;
        }

        public final Builder activityTaskToken(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.config.setActivityTaskToken(token);
            return this;
        }

        public final Builder activityVideoType(int i) {
            this.config.setActivityVideoType(Integer.valueOf(i));
            return this;
        }

        public final Builder aiCreationConfig(AICreationConfig aiCreationConfig) {
            Intrinsics.checkNotNullParameter(aiCreationConfig, "aiCreationConfig");
            this.config.setAiCreationConfig(aiCreationConfig);
            return this;
        }

        public final Builder aiCreationStickerInfo(AICreationStickerInfo aiCreationStickerInfo) {
            Intrinsics.checkNotNullParameter(aiCreationStickerInfo, "aiCreationStickerInfo");
            this.config.setAiCreationStickerInfo(aiCreationStickerInfo);
            return this;
        }

        public final Builder aigcGenerateResourceType(String generateResourceType) {
            Intrinsics.checkNotNullParameter(generateResourceType, "generateResourceType");
            this.config.setAigcGenerateResourceType(generateResourceType);
            return this;
        }

        public final Builder autoPlayMusicType(AutoPlayType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.config.setAutoPlayMusicType(type);
            return this;
        }

        public final Builder autoStartRecording(boolean z) {
            this.config.setAutoStartRecording(Boolean.valueOf(z));
            return this;
        }

        public final Builder autoUseMusic(String music) {
            Intrinsics.checkNotNullParameter(music, "music");
            this.config.setAutoUseMusic(music);
            return this;
        }

        public final Builder avAlbumParams(AvAlbumConfig params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.config.setAvAlbumConfig(params);
            return this;
        }

        public final Builder bizData(BizData bizData) {
            Intrinsics.checkNotNullParameter(bizData, "bizData");
            this.config.setBizData(bizData);
            return this;
        }

        public final Builder cameraFacing(int i) {
            this.config.setCameraFacing(Integer.valueOf(i));
            return this;
        }

        public final Builder challengeCenter(ChallengeCenter challengeCenter) {
            Intrinsics.checkNotNullParameter(challengeCenter, "challengeCenter");
            this.config.setChallengesCenter(challengeCenter);
            return this;
        }

        public final Builder challenges(List<? extends Challenge> challenges) {
            Intrinsics.checkNotNullParameter(challenges, "challenges");
            this.config.setChallenges(challenges);
            return this;
        }

        public final Builder chooseAlbumDefaultTab(String tabTag) {
            Intrinsics.checkNotNullParameter(tabTag, "tabTag");
            this.config.setAlbumDefaultTab(tabTag);
            return this;
        }

        public final Builder commentVideoConfig(CommentVideoConfig commentVideoConfig) {
            Intrinsics.checkNotNullParameter(commentVideoConfig, "commentVideoConfig");
            this.config.setCommentVideoConfig(commentVideoConfig);
            return this;
        }

        public final Builder creationParamsConfig(CreationParamsConfig creationParamsConfig) {
            Intrinsics.checkNotNullParameter(creationParamsConfig, "creationParamsConfig");
            this.config.setMCreationParamsConfig(creationParamsConfig);
            return this;
        }

        public final Builder decompressTime(long j) {
            this.config.setDecompressTime(Long.valueOf(j));
            return this;
        }

        public final Builder defaultTab(int i) {
            this.config.setDefaultTab(Integer.valueOf(i));
            return this;
        }

        public final Builder effectConfig(EffectConfig effectConfig) {
            Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
            this.config.setEffectConfig(effectConfig);
            return this;
        }

        public final Builder effectDownloadDuration(long j) {
            this.config.setEffectDownloadDuration(Long.valueOf(j));
            return this;
        }

        public final Builder enableAutoApplyEffect(boolean z) {
            this.config.setEnableAutoApplyEffect(Boolean.valueOf(z));
            return this;
        }

        public final Builder extraPublishTagNames(String extraPublishTagNames) {
            Intrinsics.checkNotNullParameter(extraPublishTagNames, "extraPublishTagNames");
            this.config.setExtraPublishTagNames(extraPublishTagNames);
            return this;
        }

        public final Builder firstSticker(Effect firstSticker) {
            Intrinsics.checkNotNullParameter(firstSticker, "firstSticker");
            this.config.setFirstSticker(firstSticker);
            return this;
        }

        public final Builder followMaterialInfo(String info) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.config.setFollowMaterialInfo(info);
            return this;
        }

        public final Builder fromMain(boolean z) {
            this.config.setFromMain(Boolean.valueOf(z));
            return this;
        }

        public final Builder fromOtherPlatform(boolean z) {
            this.config.setFromOtherPlatform(Boolean.valueOf(z));
            return this;
        }

        public final Builder fromSpecialPlus(boolean z) {
            this.config.setFromSpecialPlus(Boolean.valueOf(z));
            return this;
        }

        public final Builder fromSpecialPlusV2(boolean z) {
            this.config.setFromSpecialPlusV2(Boolean.valueOf(z));
            return this;
        }

        public final Builder highlightCfUid(String highlightCfUid) {
            Intrinsics.checkNotNullParameter(highlightCfUid, "highlightCfUid");
            this.config.setHighlightCfUid(highlightCfUid);
            return this;
        }

        public final Builder inspireConfig(InspireConfig inspireConfig) {
            Intrinsics.checkNotNullParameter(inspireConfig, "inspireConfig");
            this.config.setInspireConfig(inspireConfig);
            return this;
        }

        public final Builder isFamiliar(boolean z) {
            this.config.setFamiliar(Boolean.valueOf(z));
            return this;
        }

        public final Builder isSimpleMode(boolean z) {
            this.config.setSimpleMode(Boolean.valueOf(z));
            return this;
        }

        public final Builder keepChallenge(boolean z) {
            this.config.setKeepChallenges(Boolean.valueOf(z));
            return this;
        }

        public final Builder miniAppConfig(MiniAppConfig miniAppConfig) {
            Intrinsics.checkNotNullParameter(miniAppConfig, "miniAppConfig");
            this.config.setMiniAppConfig(miniAppConfig);
            return this;
        }

        public final Builder musicCutStart(int i) {
            this.config.setMusicCutStart(Integer.valueOf(i));
            return this;
        }

        public final Builder musicDownloadDuration(long j) {
            this.config.setMusicDownloadDuration(Long.valueOf(j));
            return this;
        }

        public final Builder musicOrigin(String musicOrigin) {
            Intrinsics.checkNotNullParameter(musicOrigin, "musicOrigin");
            this.config.setMusicOrigin(musicOrigin);
            return this;
        }

        public final Builder musicPath(String musicPath) {
            Intrinsics.checkNotNullParameter(musicPath, "musicPath");
            this.config.setMusicPath(musicPath);
            return this;
        }

        public final Builder musicPlayInPoint(int i) {
            this.config.setMusicPlayInPoint(Integer.valueOf(i));
            return this;
        }

        public final Builder musicSticker(String stickerId) {
            Intrinsics.checkNotNullParameter(stickerId, "stickerId");
            this.config.setMusicSticker(stickerId);
            return this;
        }

        public final Builder musicType(int i) {
            this.config.setMusicType(Integer.valueOf(i));
            return this;
        }

        public final Builder mvSticker(Effect mvSticker) {
            Intrinsics.checkNotNullParameter(mvSticker, "mvSticker");
            this.config.setMvSticker(mvSticker);
            return this;
        }

        public final Builder nearbyModel(NearbyModel nearbyModel) {
            if (nearbyModel == null) {
                return this;
            }
            this.config.setNearbyModel(nearbyModel);
            return this;
        }

        public final Builder originalGidDistance(Integer num) {
            if (num != null) {
                this.config.setOriginalGidDistance(num.intValue());
            }
            return this;
        }

        public final Builder passThroughMobParams(Map<String, String> mobParams) {
            Intrinsics.checkNotNullParameter(mobParams, "mobParams");
            this.config.getPassThroughMobParams().putAll(mobParams);
            return this;
        }

        public final Builder permissionActivityRequired(boolean z) {
            this.config.setPermissionActivityRequired(Boolean.valueOf(z));
            return this;
        }

        public final Builder poiSticker(PoiConfig poiSticker) {
            Intrinsics.checkNotNullParameter(poiSticker, "poiSticker");
            this.config.setPoiSticker(poiSticker);
            return this;
        }

        public final Builder propCardPosition(int i) {
            this.config.setPropCardPosition(Integer.valueOf(i));
            return this;
        }

        public final Builder publishReason(String publishReason) {
            Intrinsics.checkNotNullParameter(publishReason, "publishReason");
            this.config.setPublishReason(publishReason);
            return this;
        }

        public final Builder questionInfo(QuestionInfoModel qaModel) {
            Intrinsics.checkNotNullParameter(qaModel, "qaModel");
            this.config.setQuestionInfoModel(qaModel);
            return this;
        }

        public final Builder recordPresetResource(RecordPresetResource recordPresetResource) {
            Intrinsics.checkNotNullParameter(recordPresetResource, "recordPresetResource");
            this.config.setRecordPresetResource(recordPresetResource);
            return this;
        }

        public final Builder recreateRecordPage(boolean z) {
            this.config.setRecreateRecordPage(Boolean.valueOf(z));
            return this;
        }

        public final Builder relationTag(int i) {
            this.config.setRelationTag(Integer.valueOf(i));
            return this;
        }

        public final Builder reshootConfig(ReshootConfig reshootConfig) {
            Intrinsics.checkNotNullParameter(reshootConfig, "reshootConfig");
            this.config.setReshootConfig(reshootConfig);
            return this;
        }

        public final Builder shootPlaylistAnchorConfig(ShootPlaylistAnchorConfig shootPlaylistAnchorConfig) {
            Intrinsics.checkNotNullParameter(shootPlaylistAnchorConfig, "shootPlaylistAnchorConfig");
            this.config.setShootPlaylistAnchorConfig(shootPlaylistAnchorConfig);
            return this;
        }

        public final Builder shootScanConfig(ShootScanConfig scanConfig) {
            Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
            this.config.setShootScanConfig(scanConfig);
            return this;
        }

        public final Builder showEffectPanel(boolean z) {
            this.config.setShowEffectPanel(Boolean.valueOf(z));
            return this;
        }

        public final Builder showPreloading(boolean z) {
            this.config.setShowPreloading(Boolean.valueOf(z));
            return this;
        }

        public final Builder singleSongMergedMusic(Music music) {
            Intrinsics.checkNotNullParameter(music, "music");
            this.config.setSingleSongMergedMusic(music);
            return this;
        }

        public final Builder singleSongMusic(Music music) {
            Intrinsics.checkNotNullParameter(music, "music");
            this.config.setSingleSongMusic(music);
            return this;
        }

        public final Builder socialData(SocialData socialData) {
            Intrinsics.checkNotNullParameter(socialData, "socialData");
            this.config.setSocialData(socialData);
            return this;
        }

        public final Builder startInspireWhenEnter(boolean z) {
            this.config.setStartInspireWhenEnter(Boolean.valueOf(z));
            return this;
        }

        public final Builder startRecordTime(long j) {
            this.config.setStartRecordTime(Long.valueOf(j));
            return this;
        }

        public final Builder stickerVideoConfig(StickerVideoConfig stickerVideoConfig) {
            Intrinsics.checkNotNullParameter(stickerVideoConfig, "stickerVideoConfig");
            this.config.setStickerVideoConfig(stickerVideoConfig);
            return this;
        }

        public final Builder stickers(ArrayList<String> stickers) {
            Intrinsics.checkNotNullParameter(stickers, "stickers");
            this.config.setStickers(stickers);
            return this;
        }

        public final Builder translationType(int i) {
            this.config.setTranslationType(Integer.valueOf(i));
            return this;
        }

        public final Builder ttsVoiceIDs(List<String> list) {
            ArrayList<String> arrayList;
            RecordConfig recordConfig = this.config;
            if (list != null) {
                arrayList = new ArrayList<>(list);
            } else {
                arrayList = null;
            }
            recordConfig.setTtsVoiceIDs(arrayList);
            return this;
        }

        public final Builder ttsVoiceRefIDs(List<String> list) {
            ArrayList<String> arrayList;
            RecordConfig recordConfig = this.config;
            if (list != null) {
                arrayList = new ArrayList<>(list);
            } else {
                arrayList = null;
            }
            recordConfig.setTtsVoiceRefIDs(arrayList);
            return this;
        }

        public final Builder useFragment(boolean z) {
            this.config.setUseFragment(Boolean.valueOf(z));
            return this;
        }

        public final Builder vcVoiceIDs(List<String> list) {
            ArrayList<String> arrayList;
            RecordConfig recordConfig = this.config;
            if (list != null) {
                arrayList = new ArrayList<>(list);
            } else {
                arrayList = null;
            }
            recordConfig.setVcVoiceIDs(arrayList);
            return this;
        }

        public final Builder vcVoiceRefIDs(List<String> list) {
            ArrayList<String> arrayList;
            RecordConfig recordConfig = this.config;
            if (list != null) {
                arrayList = new ArrayList<>(list);
            } else {
                arrayList = null;
            }
            recordConfig.setVcVoiceRefIDs(arrayList);
            return this;
        }

        public final Builder videoDownloadDuration(long j) {
            this.config.setVideoDownloadDuration(Long.valueOf(j));
            return this;
        }

        public Builder(RecordConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.config = config;
        }

        public final Builder searchParams(String str) {
            SearchParams searchParams;
            RecordConfig recordConfig = this.config;
            try {
                searchParams = (SearchParams) GsonUtil.fromJson(str, SearchParams.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.ext.ui.rec86", "seap", "java/lang/Exception", ProfileManager.VERSION);
                searchParams = null;
            }
            recordConfig.setSearchParams(searchParams);
            return this;
        }

        public final Builder mentionUser(String userId, String userName) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(userName, "userName");
            this.config.setMentionUser(new Pair<>(userId, userName));
            return this;
        }

        public final void addToResourceExtraMap(String key, String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (this.config.getResourceExtraMap() == null) {
                this.config.setResourceExtraMap(new HashMap<>());
            }
            HashMap<String, String> resourceExtraMap = this.config.getResourceExtraMap();
            if (resourceExtraMap != null) {
                resourceExtraMap.put(key, str);
            }
        }
    }

    public final String getActivityExtraJsonContent() {
        return this.activityExtraJsonContent;
    }

    public final String getActivityFeedJsonContent() {
        return this.activityFeedJsonContent;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getActivityMobJsonContent() {
        return this.activityMobJsonContent;
    }

    public final String getActivityTaskToken() {
        return this.activityTaskToken;
    }

    public final Integer getActivityVideoType() {
        return this.activityVideoType;
    }

    public final AICreationConfig getAiCreationConfig() {
        return this.aiCreationConfig;
    }

    public final AICreationStickerInfo getAiCreationStickerInfo() {
        return this.aiCreationStickerInfo;
    }

    public final String getAigcGenerateResourceType() {
        return this.aigcGenerateResourceType;
    }

    public final String getAlbumDefaultTab() {
        return this.albumDefaultTab;
    }

    public final String getAnswerQuestionAwemeId() {
        return this.answerQuestionAwemeId;
    }

    public final String getApplyFilterId() {
        return this.applyFilterId;
    }

    public final String getArEffectId() {
        return this.arEffectId;
    }

    public final Boolean getAutoOpenUploadPage() {
        return this.autoOpenUploadPage;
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

    public final Long getAwemeDuration() {
        return this.awemeDuration;
    }

    public final String getAwemeId() {
        return this.awemeId;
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

    public final Integer getCameraFacing() {
        return this.cameraFacing;
    }

    public final Challenge getChallenge() {
        return this.challenge;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final String getChallengeIds() {
        return this.challengeIds;
    }

    public final String getChallengeTaskKey() {
        return this.challengeTaskKey;
    }

    public final List<Challenge> getChallenges() {
        return this.challenges;
    }

    public final ChallengeCenter getChallengesCenter() {
        return this.challengesCenter;
    }

    public final UrlModel getChatUserHead() {
        return this.chatUserHead;
    }

    public final Boolean getClearDialogShowNeeded() {
        return this.clearDialogShowNeeded;
    }

    public final String getClueId() {
        return this.clueId;
    }

    public final CommentVideoConfig getCommentVideoConfig() {
        return this.commentVideoConfig;
    }

    public final CommerceModel getCommerceModel() {
        return this.commerceModel;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final int getContinueEditScene() {
        return this.continueEditScene;
    }

    public final String getContributionHotSpot() {
        return this.contributionHotSpot;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationName() {
        return this.conversationName;
    }

    public final String getCreationId() {
        return this.creationId;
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

    public final String getDuetOriginId() {
        return this.duetOriginId;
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

    public final Boolean getEnableInitCameraEarly() {
        return this.enableInitCameraEarly;
    }

    public final Boolean getEnableMicOnStart() {
        return this.enableMicOnStart;
    }

    public final String getEnterDetailMethod() {
        return this.enterDetailMethod;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterMusicDetailMethod() {
        return this.enterMusicDetailMethod;
    }

    public final String getEnterMvDetailMethod() {
        return this.enterMvDetailMethod;
    }

    public final String getEnterPropDetailMethod() {
        return this.enterPropDetailMethod;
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

    public final boolean getFetchVidFeatures() {
        return this.fetchVidFeatures;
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

    public final String getFromGroupId() {
        return this.fromGroupId;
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

    public final Boolean getFromSpecialPlus() {
        return this.fromSpecialPlus;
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

    public final String getHighlightCfUid() {
        return this.highlightCfUid;
    }

    public final String getHintToast() {
        return this.hintToast;
    }

    public final String getHotSpotId() {
        return this.hotSpotId;
    }

    public final HtsStickerInspireModel getHtsStickerInspireModel() {
        return this.htsStickerInspireModel;
    }

    public final String getImEntrance() {
        return this.imEntrance;
    }

    public final String getImStoryToUserId() {
        return this.imStoryToUserId;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final InspireConfig getInspireConfig() {
        return this.inspireConfig;
    }

    public final Boolean getKeepChallenges() {
        return this.keepChallenges;
    }

    public final PublishNoLandingStack getLandingStack() {
        return this.landingStack;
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

    public final LiveParams getLiveParams() {
        return this.liveParams;
    }

    public final LocalHashtagConfig getLocalHashtagConfig() {
        return this.localHashtagConfig;
    }

    public final String getLynxDebugUrl() {
        return this.lynxDebugUrl;
    }

    public final CreationParamsConfig getMCreationParamsConfig() {
        return this.mCreationParamsConfig;
    }

    public final MagicReportData getMagicReportData() {
        return this.magicReportData;
    }

    public final Pair<String, String> getMentionUser() {
        return this.mentionUser;
    }

    public final MiniAppConfig getMiniAppConfig() {
        return this.miniAppConfig;
    }

    public final String getMusicChartParams() {
        return this.musicChartParams;
    }

    public final Integer getMusicCutStart() {
        return this.musicCutStart;
    }

    public final Long getMusicDownloadDuration() {
        return this.musicDownloadDuration;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final MusicModel getMusicModel() {
        return this.musicModel;
    }

    public final String getMusicOrigin() {
        return this.musicOrigin;
    }

    public final String getMusicPath() {
        return this.musicPath;
    }

    public final Integer getMusicPlayInPoint() {
        return this.musicPlayInPoint;
    }

    public final String getMusicPublishFrom() {
        return this.musicPublishFrom;
    }

    public final String getMusicSticker() {
        return this.musicSticker;
    }

    public final Integer getMusicType() {
        return this.musicType;
    }

    public final Effect getMusicWithStickerEffect() {
        return this.musicWithStickerEffect;
    }

    public final long getMvClickStartTime() {
        return this.mvClickStartTime;
    }

    public final String getMvDetailType() {
        return this.mvDetailType;
    }

    public final String getMvEnterAlbumMethod() {
        return this.mvEnterAlbumMethod;
    }

    public final String getMvLokiId() {
        return this.mvLokiId;
    }

    public final boolean getMvShowCollectBtn() {
        return this.mvShowCollectBtn;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final Effect getMvSticker() {
        return this.mvSticker;
    }

    public final String getMvStickerId() {
        return this.mvStickerId;
    }

    public final int getMvTemplateStyleType() {
        return this.mvTemplateStyleType;
    }

    public final String getMvpTabName() {
        return this.mvpTabName;
    }

    public final NearbyModel getNearbyModel() {
        return this.nearbyModel;
    }

    public final String getNewSelectedMethod() {
        return this.newSelectedMethod;
    }

    public final Boolean getNoShowDaily() {
        return this.noShowDaily;
    }

    public final Anchor getNonCommerceAnchor() {
        return this.nonCommerceAnchor;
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

    public final ShareContext getOpenPlatformShareContext() {
        return this.openPlatformShareContext;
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

    public final Map<String, String> getPassThroughMobParams() {
        return this.passThroughMobParams;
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

    public final String getPresetTrackParamsForEvents() {
        return this.presetTrackParamsForEvents;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Integer getPropCardPosition() {
        return this.propCardPosition;
    }

    public final int getPropCreator() {
        return this.propCreator;
    }

    public final String getPropListId() {
        return this.propListId;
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

    public final Boolean getPublishNoLanding() {
        return this.publishNoLanding;
    }

    public final String getPublishNoLandingSchema() {
        return this.publishNoLandingSchema;
    }

    public final String getPublishReason() {
        return this.publishReason;
    }

    public final QuestionInfoModel getQuestionInfoModel() {
        return this.questionInfoModel;
    }

    public final String getQuickFlashStickerId() {
        return this.quickFlashStickerId;
    }

    public final String getQuickFlashTextInfo() {
        return this.quickFlashTextInfo;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public final Effect getRecommendSticker() {
        return this.recommendSticker;
    }

    public final RecordPresetResource getRecordPresetResource() {
        return this.recordPresetResource;
    }

    public final Boolean getRecreateRecordPage() {
        return this.recreateRecordPage;
    }

    public final String getRedPacketMsgID() {
        return this.redPacketMsgID;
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

    public final int getRestoreType() {
        return this.restoreType;
    }

    public final Boolean getReuseForMvChallenge() {
        return this.reuseForMvChallenge;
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

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootEnterMethod() {
        return this.shootEnterMethod;
    }

    public final String getShootEntrance() {
        return this.shootEntrance;
    }

    public final ShootPlaylistAnchorConfig getShootPlaylistAnchorConfig() {
        return this.shootPlaylistAnchorConfig;
    }

    public final String getShootPreviousPage() {
        return this.shootPreviousPage;
    }

    public final ShootScanConfig getShootScanConfig() {
        return this.shootScanConfig;
    }

    public final String getShootway() {
        return this.shootway;
    }

    public final Boolean getShowEffectPanel() {
        return this.showEffectPanel;
    }

    public final String getShowPostPrivacyToast() {
        return this.showPostPrivacyToast;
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

    public final Music getSingleSongMergedMusic() {
        return this.singleSongMergedMusic;
    }

    public final Music getSingleSongMusic() {
        return this.singleSongMusic;
    }

    public final SocialData getSocialData() {
        return this.socialData;
    }

    public final HashMap<String, String> getStarAtlasConfig() {
        return this.starAtlasConfig;
    }

    public final Boolean getStartInspireWhenEnter() {
        return this.startInspireWhenEnter;
    }

    public final Long getStartRecordTime() {
        return this.startRecordTime;
    }

    public final String getStaus() {
        return this.staus;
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

    public final String getTagId() {
        return this.tagId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final HashMap<String, String> getTaskPlatformConfig() {
        return this.taskPlatformConfig;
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

    public final String getType() {
        return this.type;
    }

    public final Boolean getUseFragment() {
        return this.useFragment;
    }

    public final boolean getUseStickerInCollect() {
        return this.useStickerInCollect;
    }

    public final ArrayList<String> getVcVoiceIDs() {
        return this.vcVoiceIDs;
    }

    public final ArrayList<String> getVcVoiceRefIDs() {
        return this.vcVoiceRefIDs;
    }

    public final Integer getVideoCoding() {
        return this.videoCoding;
    }

    public final Long getVideoDownloadDuration() {
        return this.videoDownloadDuration;
    }

    public final Integer isDefaultProp() {
        return this.isDefaultProp;
    }

    public final boolean isDuetSingInClient() {
        return this.isDuetSingInClient;
    }

    public final boolean isDynamicRecord() {
        return this.isDynamicRecord;
    }

    public final Boolean isFamiliar() {
        return this.isFamiliar;
    }

    public final String isFilterBusniessSticker() {
        return this.isFilterBusniessSticker;
    }

    public final boolean isFromJSB() {
        return this.isFromJSB;
    }

    public final boolean isFromSchema() {
        return this.isFromSchema;
    }

    public final boolean isImageBeat() {
        return this.isImageBeat;
    }

    public final boolean isShowAiTextByForce() {
        return this.isShowAiTextByForce;
    }

    public final String isShowRedPackSticker() {
        return this.isShowRedPackSticker;
    }

    public final Boolean isSimpleMode() {
        return this.isSimpleMode;
    }

    public final Boolean isSingleSongUseMerged() {
        return this.isSingleSongUseMerged;
    }

    public final int isTodayInPast() {
        return this.isTodayInPast;
    }

    public RecordConfig() {
        Boolean bool = Boolean.FALSE;
        this.keepChallenges = bool;
        this.translationType = 0;
        this.presentAlbum = 0;
        this.permissionActivityRequired = bool;
        this.prepareFilter = true;
        this.defaultTab = 0;
        this.musicType = 0;
        this.musicCutStart = 0;
        this.musicPlayInPoint = 0;
        this.reshootConfig = new ReshootConfig(false, null);
        this.startInspireWhenEnter = bool;
        this.onlyOpenAlbum = bool;
        this.avAlbumConfig = new AvAlbumConfig();
        this.reuseForMvChallenge = bool;
        this.publishNoLanding = bool;
        this.mvTemplateStyleType = -1;
        this.mvShowCollectBtn = true;
        this.grootStickerModel = new GrootStickerModel();
        this.originalGidDistance = -1;
    }

    public final void setActivityExtraJsonContent(String str) {
        this.activityExtraJsonContent = str;
    }

    public final void setActivityFeedJsonContent(String str) {
        this.activityFeedJsonContent = str;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setActivityMobJsonContent(String str) {
        this.activityMobJsonContent = str;
    }

    public final void setActivityTaskToken(String str) {
        this.activityTaskToken = str;
    }

    public final void setActivityVideoType(Integer num) {
        this.activityVideoType = num;
    }

    public final void setAiCreationConfig(AICreationConfig aICreationConfig) {
        this.aiCreationConfig = aICreationConfig;
    }

    public final void setAiCreationStickerInfo(AICreationStickerInfo aICreationStickerInfo) {
        this.aiCreationStickerInfo = aICreationStickerInfo;
    }

    public final void setAigcGenerateResourceType(String str) {
        this.aigcGenerateResourceType = str;
    }

    public final void setAlbumDefaultTab(String str) {
        this.albumDefaultTab = str;
    }

    public final void setAnswerQuestionAwemeId(String str) {
        this.answerQuestionAwemeId = str;
    }

    public final void setApplyFilterId(String str) {
        this.applyFilterId = str;
    }

    public final void setArEffectId(String str) {
        this.arEffectId = str;
    }

    public final void setAutoOpenUploadPage(Boolean bool) {
        this.autoOpenUploadPage = bool;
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

    public final void setAwemeDuration(Long l) {
        this.awemeDuration = l;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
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

    public final void setCameraFacing(Integer num) {
        this.cameraFacing = num;
    }

    public final void setChallenge(Challenge challenge) {
        this.challenge = challenge;
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setChallengeIds(String str) {
        this.challengeIds = str;
    }

    public final void setChallengeTaskKey(String str) {
        this.challengeTaskKey = str;
    }

    public final void setChallenges(List<? extends Challenge> list) {
        this.challenges = list;
    }

    public final void setChallengesCenter(ChallengeCenter challengeCenter) {
        this.challengesCenter = challengeCenter;
    }

    public final void setChatUserHead(UrlModel urlModel) {
        this.chatUserHead = urlModel;
    }

    public final void setClearDialogShowNeeded(Boolean bool) {
        this.clearDialogShowNeeded = bool;
    }

    public final void setClueId(String str) {
        this.clueId = str;
    }

    public final void setCommentVideoConfig(CommentVideoConfig commentVideoConfig) {
        this.commentVideoConfig = commentVideoConfig;
    }

    public final void setCommerceModel(CommerceModel commerceModel) {
        this.commerceModel = commerceModel;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setContinueEditScene(int i) {
        this.continueEditScene = i;
    }

    public final void setContributionHotSpot(String str) {
        this.contributionHotSpot = str;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationName(String str) {
        this.conversationName = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setCustomizedPropId(String str) {
        this.customizedPropId = str;
    }

    public final void setDecompressTime(Long l) {
        this.decompressTime = l;
    }

    public final void setDefaultProp(Integer num) {
        this.isDefaultProp = num;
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

    public final void setDuetOriginId(String str) {
        this.duetOriginId = str;
    }

    public final void setDuetSingInClient(boolean z) {
        this.isDuetSingInClient = z;
    }

    public final void setDyliteOpenAlbum(String str) {
        this.dyliteOpenAlbum = str;
    }

    public final void setDynamicRecord(boolean z) {
        this.isDynamicRecord = z;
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

    public final void setEnableInitCameraEarly(Boolean bool) {
        this.enableInitCameraEarly = bool;
    }

    public final void setEnableMicOnStart(Boolean bool) {
        this.enableMicOnStart = bool;
    }

    public final void setEnterDetailMethod(String str) {
        this.enterDetailMethod = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterMusicDetailMethod(String str) {
        this.enterMusicDetailMethod = str;
    }

    public final void setEnterMvDetailMethod(String str) {
        this.enterMvDetailMethod = str;
    }

    public final void setEnterPropDetailMethod(String str) {
        this.enterPropDetailMethod = str;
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

    public final void setFetchVidFeatures(boolean z) {
        this.fetchVidFeatures = z;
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

    public final void setFromGroupId(String str) {
        this.fromGroupId = str;
    }

    public final void setFromJSB(boolean z) {
        this.isFromJSB = z;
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

    public final void setFromSchema(boolean z) {
        this.isFromSchema = z;
    }

    public final void setFromSpecialPlus(Boolean bool) {
        this.fromSpecialPlus = bool;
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

    public final void setHighlightCfUid(String str) {
        this.highlightCfUid = str;
    }

    public final void setHintToast(String str) {
        this.hintToast = str;
    }

    public final void setHotSpotId(String str) {
        this.hotSpotId = str;
    }

    public final void setHtsStickerInspireModel(HtsStickerInspireModel htsStickerInspireModel) {
        this.htsStickerInspireModel = htsStickerInspireModel;
    }

    public final void setImEntrance(String str) {
        this.imEntrance = str;
    }

    public final void setImStoryToUserId(String str) {
        this.imStoryToUserId = str;
    }

    public final void setImageBeat(boolean z) {
        this.isImageBeat = z;
    }

    public final void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public final void setInspireConfig(InspireConfig inspireConfig) {
        this.inspireConfig = inspireConfig;
    }

    public final void setKeepChallenges(Boolean bool) {
        this.keepChallenges = bool;
    }

    public final void setLandingStack(PublishNoLandingStack publishNoLandingStack) {
        this.landingStack = publishNoLandingStack;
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

    public final void setLiveParams(LiveParams liveParams) {
        this.liveParams = liveParams;
    }

    public final void setLocalHashtagConfig(LocalHashtagConfig localHashtagConfig) {
        this.localHashtagConfig = localHashtagConfig;
    }

    public final void setLynxDebugUrl(String str) {
        this.lynxDebugUrl = str;
    }

    public final void setMCreationParamsConfig(CreationParamsConfig creationParamsConfig) {
        this.mCreationParamsConfig = creationParamsConfig;
    }

    public final void setMagicReportData(MagicReportData magicReportData) {
        this.magicReportData = magicReportData;
    }

    public final void setMentionUser(Pair<String, String> pair) {
        this.mentionUser = pair;
    }

    public final void setMiniAppConfig(MiniAppConfig miniAppConfig) {
        this.miniAppConfig = miniAppConfig;
    }

    public final void setMusicChartParams(String str) {
        this.musicChartParams = str;
    }

    public final void setMusicCutStart(Integer num) {
        this.musicCutStart = num;
    }

    public final void setMusicDownloadDuration(Long l) {
        this.musicDownloadDuration = l;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicModel(MusicModel musicModel) {
        this.musicModel = musicModel;
    }

    public final void setMusicOrigin(String str) {
        this.musicOrigin = str;
    }

    public final void setMusicPath(String str) {
        this.musicPath = str;
    }

    public final void setMusicPlayInPoint(Integer num) {
        this.musicPlayInPoint = num;
    }

    public final void setMusicPublishFrom(String str) {
        this.musicPublishFrom = str;
    }

    public final void setMusicSticker(String str) {
        this.musicSticker = str;
    }

    public final void setMusicType(Integer num) {
        this.musicType = num;
    }

    public final void setMusicWithStickerEffect(Effect effect) {
        this.musicWithStickerEffect = effect;
    }

    public final void setMvClickStartTime(long j) {
        this.mvClickStartTime = j;
    }

    public final void setMvDetailType(String str) {
        this.mvDetailType = str;
    }

    public final void setMvEnterAlbumMethod(String str) {
        this.mvEnterAlbumMethod = str;
    }

    public final void setMvLokiId(String str) {
        this.mvLokiId = str;
    }

    public final void setMvShowCollectBtn(boolean z) {
        this.mvShowCollectBtn = z;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setMvSticker(Effect effect) {
        this.mvSticker = effect;
    }

    public final void setMvStickerId(String str) {
        this.mvStickerId = str;
    }

    public final void setMvTemplateStyleType(int i) {
        this.mvTemplateStyleType = i;
    }

    public final void setMvpTabName(String str) {
        this.mvpTabName = str;
    }

    public final void setNearbyModel(NearbyModel nearbyModel) {
        this.nearbyModel = nearbyModel;
    }

    public final void setNewSelectedMethod(String str) {
        this.newSelectedMethod = str;
    }

    public final void setNoShowDaily(Boolean bool) {
        this.noShowDaily = bool;
    }

    public final void setNonCommerceAnchor(Anchor anchor) {
        this.nonCommerceAnchor = anchor;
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

    public final void setOpenPlatformShareContext(ShareContext shareContext) {
        this.openPlatformShareContext = shareContext;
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

    public final void setPresetTrackParamsForEvents(String str) {
        this.presetTrackParamsForEvents = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setPropCardPosition(Integer num) {
        this.propCardPosition = num;
    }

    public final void setPropCreator(int i) {
        this.propCreator = i;
    }

    public final void setPropListId(String str) {
        this.propListId = str;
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

    public final void setPublishNoLanding(Boolean bool) {
        this.publishNoLanding = bool;
    }

    public final void setPublishNoLandingSchema(String str) {
        this.publishNoLandingSchema = str;
    }

    public final void setPublishReason(String str) {
        this.publishReason = str;
    }

    public final void setQuestionInfoModel(QuestionInfoModel questionInfoModel) {
        this.questionInfoModel = questionInfoModel;
    }

    public final void setQuickFlashStickerId(String str) {
        this.quickFlashStickerId = str;
    }

    public final void setQuickFlashTextInfo(String str) {
        this.quickFlashTextInfo = str;
    }

    public final void setReactId(String str) {
        this.reactId = str;
    }

    public final void setRecommendSticker(Effect effect) {
        this.recommendSticker = effect;
    }

    public final void setRecordPresetResource(RecordPresetResource recordPresetResource) {
        this.recordPresetResource = recordPresetResource;
    }

    public final void setRecreateRecordPage(Boolean bool) {
        this.recreateRecordPage = bool;
    }

    public final void setRedPacketMsgID(String str) {
        this.redPacketMsgID = str;
    }

    public final void setRelationTag(Integer num) {
        this.relationTag = num;
    }

    public final void setResourceExtraMap(HashMap<String, String> map) {
        this.resourceExtraMap = map;
    }

    public final void setRestoreType(int i) {
        this.restoreType = i;
    }

    public final void setReuseForMvChallenge(Boolean bool) {
        this.reuseForMvChallenge = bool;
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

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootEnterMethod(String str) {
        this.shootEnterMethod = str;
    }

    public final void setShootEntrance(String str) {
        this.shootEntrance = str;
    }

    public final void setShootPlaylistAnchorConfig(ShootPlaylistAnchorConfig shootPlaylistAnchorConfig) {
        this.shootPlaylistAnchorConfig = shootPlaylistAnchorConfig;
    }

    public final void setShootPreviousPage(String str) {
        this.shootPreviousPage = str;
    }

    public final void setShootScanConfig(ShootScanConfig shootScanConfig) {
        this.shootScanConfig = shootScanConfig;
    }

    public final void setShootway(String str) {
        this.shootway = str;
    }

    public final void setShowAiTextByForce(boolean z) {
        this.isShowAiTextByForce = z;
    }

    public final void setShowEffectPanel(Boolean bool) {
        this.showEffectPanel = bool;
    }

    public final void setShowPostPrivacyToast(String str) {
        this.showPostPrivacyToast = str;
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

    public final void setSimpleMode(Boolean bool) {
        this.isSimpleMode = bool;
    }

    public final void setSingleSongMergedMusic(Music music) {
        this.singleSongMergedMusic = music;
    }

    public final void setSingleSongMusic(Music music) {
        this.singleSongMusic = music;
    }

    public final void setSingleSongUseMerged(Boolean bool) {
        this.isSingleSongUseMerged = bool;
    }

    public final void setSocialData(SocialData socialData) {
        this.socialData = socialData;
    }

    public final void setStarAtlasConfig(HashMap<String, String> map) {
        this.starAtlasConfig = map;
    }

    public final void setStartInspireWhenEnter(Boolean bool) {
        this.startInspireWhenEnter = bool;
    }

    public final void setStartRecordTime(Long l) {
        this.startRecordTime = l;
    }

    public final void setStaus(String str) {
        this.staus = str;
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

    public final void setTagId(String str) {
        this.tagId = str;
    }

    public final void setTaskId(String str) {
        this.taskId = str;
    }

    public final void setTaskName(String str) {
        this.taskName = str;
    }

    public final void setTaskPlatformConfig(HashMap<String, String> map) {
        this.taskPlatformConfig = map;
    }

    public final void setTaskToken(String str) {
        this.taskToken = str;
    }

    public final void setTemplateType(String str) {
        this.templateType = str;
    }

    public final void setTodayInPast(int i) {
        this.isTodayInPast = i;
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

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUseFragment(Boolean bool) {
        this.useFragment = bool;
    }

    public final void setUseStickerInCollect(boolean z) {
        this.useStickerInCollect = z;
    }

    public final void setVcVoiceIDs(ArrayList<String> arrayList) {
        this.vcVoiceIDs = arrayList;
    }

    public final void setVcVoiceRefIDs(ArrayList<String> arrayList) {
        this.vcVoiceRefIDs = arrayList;
    }

    public final void setVideoCoding(Integer num) {
        this.videoCoding = num;
    }

    public final void setVideoDownloadDuration(Long l) {
        this.videoDownloadDuration = l;
    }

    public final void setAvAlbumConfig(AvAlbumConfig avAlbumConfig) {
        Intrinsics.checkNotNullParameter(avAlbumConfig, "<set-?>");
        this.avAlbumConfig = avAlbumConfig;
    }

    public final void setGrootStickerModel(GrootStickerModel grootStickerModel) {
        Intrinsics.checkNotNullParameter(grootStickerModel, "<set-?>");
        this.grootStickerModel = grootStickerModel;
    }

    public final void setPassThroughMobParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.passThroughMobParams = map;
    }

    public final void setReshootConfig(ReshootConfig reshootConfig) {
        Intrinsics.checkNotNullParameter(reshootConfig, "<set-?>");
        this.reshootConfig = reshootConfig;
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isOpenCameraTab(int i) {
            return SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 3, 6, 7, 16, 8, 12, 2, 13, 17}).contains(Integer.valueOf(i));
        }

        @JvmStatic
        public final Builder flashMobStickerJoinMode(Builder builder, InteractStickerStruct flashMobSticker) {
            Intrinsics.checkNotNullParameter(builder, "<this>");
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
                builder.stickerVideoConfig(stickerVideoConfig);
            }
            return builder;
        }
    }
}
