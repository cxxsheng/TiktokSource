package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C01ZR;
import X.C02ZG;
import X.C0GHI;
import X.C0L90;
import X.C0R9P;
import X.C0RD4;
import X.C0RQX;
import X.C0SCY;
import X.C0SCZ;
import X.C0T4B;
import X.C0TDB;
import X.C0TIK;
import X.C0TMS;
import X.C0TQV;
import X.C1776250wDM;
import X.C1FEY;
import X.C1FTD;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2316521FfD;
import X.C501980Jfd;
import X.C517501tC;
import X.C535410KsS;
import X.C542420L8z;
import X.C542530L9k;
import X.C676810QZw;
import X.C701490RWu;
import X.C706770RhA;
import X.C709150Rl0;
import X.C717310RyA;
import X.C721060SAb;
import X.C739410Ssi;
import X.C745360T5n;
import X.C745380T5p;
import X.C748290TGu;
import X.C748930TJg;
import X.C748950TJi;
import X.C749430TLe;
import X.C749760TMl;
import X.C749770TMm;
import X.C749780TMn;
import X.C749790TMo;
import X.C749840TMt;
import X.C758310Ti6;
import X.InterfaceC701430RWo;
import X.InterfaceC718640S0t;
import X.InterfaceC749870TMw;
import Y.AObjectS122S0000000_29;
import Y.AObjectS27S0000000_18;
import Y.AObjectS497S0100000_17;
import Y.AObjectS498S0100000_18;
import Y.AObjectS741S0100000_18;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cn.everphoto.model.EpTemplate;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.collect.ImmutableMultiset;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.infosticker.InfoStickerCategoryParams;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaResult;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.video.VideoExposureData;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference;
import com.ss.android.ugc.aweme.session.pojo.NLEDataSessionReference;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.StoryBoomModel;
import com.ss.android.ugc.aweme.shortvideo.TCEffectKt;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.subtitile.SubtitleMusicChangeChecker;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.StoryFestivalModel;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.recordsticker.RecordGrootModel;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.shortvideo.util.ListUtilForJavaKt;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoServiceImpl;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.ScanInteractionStruct;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.SingleImageCoverBitmapData;
import dmt.av.video.editorfactory.NLECreativeExperiment;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class VideoPublishEditModel extends BaseShortVideoContext implements InterfaceC749870TMw, InterfaceC701430RWo, InterfaceC718640S0t, Serializable, Cloneable {
    public static final Parcelable.Creator<VideoPublishEditModel> CREATOR = new Parcelable.Creator<VideoPublishEditModel>() { // from class: X.0TMr
        @Override // android.os.Parcelable.Creator
        public final VideoPublishEditModel[] newArray(int i) {
            return new VideoPublishEditModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoPublishEditModel createFromParcel(Parcel parcel) {
            return new VideoPublishEditModel(parcel);
        }
    };
    public static final long serialVersionUID = 1;
    public transient SmartVideoModelSessionReference a;
    public String activityHashTagId;
    public AdvanceEditorModel advanceEditorModel;
    public ArrayList<AIEffectCaptionModel> aiEffectCaptionModelList;
    public String aiTextResult;
    public String aiUploadEntrance;
    public String aigcSyncEffectPhotoPath;
    public AnchorNoteModel anchorNoteModel;
    public AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo;
    public AspectRatioData aspectRatioContext;
    public int aspectRatioNum;
    public long audioAecDelayTime;
    public AudioAlgorithmModel audioAlgoModel;
    public UrlModel audioTrack;
    public String autoAddText;
    public boolean autoEnhanceOn;
    public int autoEnhanceType;
    public String awemeId;
    public transient FilterModelSessionReference b;
    public BackgroundVideo backgroundVideo;
    public BeautifySegmentInfo beautifySegmentInfo;
    public BeautyModel beautyModel;
    public final transient Gson c;
    public String cameraIds;
    public ArrayList<String> cameraLensInfo;
    public String cameraType;
    public Boolean canvasNewStyle;
    public String canvasNewStyleNick;
    public CanvasVideoData canvasVideoData;
    public int categoryDa;
    public String ccVid;
    public int classicsMvModeResolution;
    public long clickGoNextBtnTime;
    public boolean clipSupportRotate;
    public boolean cloudPublishTaskForceCloseSaveLocal;
    public CommentVideoModel commentVideoModel;
    public CompileProbeResult compileProbeResult;
    public Creation composerCreationData;
    public boolean containsHDRVideo;
    public String contributionHotSpot;
    public String conversationId;
    public String conversationName;
    public ArrayList<Integer> countDownModes;
    public Creation creation;
    public ArrayList<String> customStickerPaths;
    public transient MainBusinessContext d;
    public DefaultSelectStickerPoi defaultSelectStickerPoi;
    public String deliveredMusicId;
    public DemonstrationContent demonstrationContent;
    public boolean disableCovertCoordinate;
    public Long duration;
    public DyLiteParams dyliteParamsImpl;
    public String dynamicRecordActivityId;
    public String dynamicRecordActivityInfo;
    public String dynamicRecordSchemaModeId;
    public HashMap<String, String> ecVideoArgs;
    public EditBeautifySegmentInfo editBeautifySegmentInfo;
    public EditChallengeModel editChallengeModel;
    public EditDuetModel editDuetModel;
    public EditGameModel editGameModel;
    public EditImportModel editImportModel;
    public EditMusicModel editMusicModel;
    public EditPageSlideEffectMobModel editPageSlideEffectMobModel;
    public EditScanModel editScanModel;
    public transient EditUiConfigSessionReference editUiConfig;
    public long editVideoDuration;
    public String effectFieldEventParams;
    public ArrayList<Effect> effectPoiStyleList;
    public String enterEditPrePage;
    public List<InteractStickerStruct> extraInteractArea;
    public ExtractFramesModel extractFramesModel;
    public String firstQuickShareToStoryCreationId;
    public boolean fromAlbumSingleChoiceMode;
    public String fromCustomizedPropId;
    public String fromPropEffectId;
    public String fromPropEffectParentId;
    public GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;
    public GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStructFromSmartScan;
    public GrootStickerModel grootStickerModel;
    public boolean hasChallengeHashTagAutoAdded;
    public boolean hasCoverChanged;
    public boolean hasModelEdited;
    public boolean hasOriginModelEditWhenSaveLocal;
    public boolean hasRecordGrootData;
    public boolean hasSingleImageRotatedOrScaled;
    public boolean hasSmartVideoHotMusic;
    public Boolean hasUserSelectCover;
    public String hotSpotSentence;
    public String hotSpotTag;
    public String imEntrance;
    public boolean imFinishActivity;
    public String imStoryToUserId;
    public String imStoryToUserNickname;
    public ImageAlbumData imageAlbumData;
    public String imageTemplateId;
    public ImageTemplateModel imageTemplateModel;
    public ArrayList<ImportVideoInfo> importInfoList;
    public InfoStickerCategoryParams infoStickerCategoryParams;
    public InfoStickerModel infoStickerModel;
    public String isAIGCSyncEffectMode;
    public boolean isAiTextStickerOpen;
    public boolean isBackgroundPublish;
    public boolean isCommerceEncode;
    public boolean isCommerceShowOffVideo;
    public boolean isCommonVideo;
    public transient boolean isCropVideo;
    public boolean isCurrentPublishCompileFinish;
    public boolean isCutSamePage;
    public String isDefaultContent;
    public String isDefaultProp;
    public boolean isDiskManageMode;
    public boolean isEditPageIMShare;
    public boolean isExchange;
    public boolean isForegroundSuccess;
    public Boolean isFromAppletPublish;
    public boolean isFromCreatorWeekly;
    public String isFromDiyProp;
    public boolean isFromDraftRemindDialog;
    public boolean isFromShareLink;
    public boolean isFromTeenPublish;
    public boolean isIMForceConvertToImage;
    public boolean isInCoverEditPage;
    public boolean isMusicAutoApplied;
    public boolean isMusicEnable;
    public boolean isMuted;
    public boolean isNLECanvas;
    public boolean isNewComerVideo;
    public boolean isOnlySeeOne;
    public boolean isOpenForegroundPublish;
    public boolean isOpenSyncToTTByVideoCut;
    public boolean isOriginUsedMusic;
    public boolean isOwnVideo;
    public boolean isPhotoMvMode1080p;
    public boolean isPhotoMvMusic;
    public boolean isQuickShareOriginVideo;
    public boolean isQuickShareToEditPage;
    public boolean isQuickShareToStoryPublish;
    public boolean isRemoteVideoHasEdit;
    public boolean isRetryPublish;
    public boolean isSendToMultiUser;
    public boolean isShowRedPackSticker;
    public boolean isSimpleShootMode;
    public boolean isSmartScan;
    public boolean isSupportHDR;
    public boolean isSyncToDaily;
    public transient boolean isSyntheticHardEncode;
    public boolean isTextMode;
    public int isUseFilter;
    public boolean isVertical;
    public boolean isVideoRecordToEditFrameOptimized;
    public KtvRecordParam ktvRecordParam;
    public InteractStickerStruct liveNoticeStruct;
    public LiveModel livePublishModel;
    public InteractStickerStruct liveTagStruct;
    public LowQualityModel lowQualityModel;
    public int mAudioRecordIndex;
    public String mBachUploadPath;
    public String mBindMvId;
    public int mCameraPosition;
    public CreationParamsConfig mCreationParamsConfig;
    public String mCurFilterIds;
    public String mCurFilterLabels;
    public int mCurMusicLength;
    public ArrayList<CustomizedPropInfo> mCustomizedPropInfo;
    public String mDir;
    public boolean mDurationMode;
    public EditInsertPropParam mEditInsertPropParam;
    public ArrayList<EffectPointModel> mEffectList;
    public int mEncodeBitrate;
    public String mEncodedAudioOutputFile;
    public String mEyesLabels;
    public int mHardEncode;
    public String mId3Album;
    public String mId3Author;
    public String mId3Title;
    public boolean mIsEditAwemeMode;
    public boolean mIsImageEditMode;
    public boolean mIsImageEditModeForceLandingMv;
    public LivePhotoDraftModel mLivePhotoDraftModel;
    public int mMusicEnd;
    public String mMusicPath;
    public int mMusicStart;
    public int mMusicType;
    public int mNewVersion;
    public String mOutputFile;
    public String mParallelUploadOutputFile;
    public String mPropSearchParams;
    public String mRecommendStickerID;
    public int mRecordVideoSelectedFilterIndex;
    public float mRecordVideoSelectedFilterIntensity;
    public String mReshapeLabels;
    public int mRestoreType;
    public String mShootPreviousPage;
    public String mSmoothSkinLabels;
    public String mStickerID;
    public ArrayList<String> mStickerMentions;
    public String mStickerPath;
    public String mStickerTabTypes;
    public SubtitleMusicChangeChecker mSubtitleMusicChangeChecker;
    public String mTanningLabels;
    public EffectPointModel mTimeEffect;
    public int mVideoCanvasHeight;
    public int mVideoCanvasWidth;
    public float mVideoCoverStartTm;
    public String mVideoSegmentsDesc;
    public int mWatermarkVideoHeight;
    public int mWatermarkVideoWidth;
    public boolean mWillGoOnShortVideo;
    public transient Workspace mWorkspace;
    public String md5;
    public int mediaHeight;
    public int mediaWidth;
    public int mentionEditTextLength;
    public ExtraMentionUserModel mentionUserModel;
    public Map<String, Object> metadataMap;
    public OpenPlatformMicroAppExtraInfo microAppExtraInfo;
    public String microAppId;
    public MicroAppModel microAppModel;
    public AVMusic miniAppShareBgm;
    public int miniAppShareBgmStatusCode;
    public MultiEditVideoStatusRecordData multiEditVideoRecordData;
    public MultiSegmentPropExtra multiSegmentPropClipsInfo;
    public AVMusic music;
    public String musicEditedFrom;
    public String musicId;
    public List<AVMusic> musicSyncMusicList;
    public float musicVolume;
    public Map<String, Object> mutiData;
    public MvCreateVideoData mvCreateVideoData;
    public int mvCreateVideoPicGenMode;
    public String mvEntrance;
    public MvMobData mvMobData;
    public boolean needCleanMusicWhenBackToRecord;
    public boolean needPoiData;
    public boolean needUploadAudioFrame;
    public String nleContentPath;
    public transient NLEDataSessionReference nleDataSessionReference;
    public String nleDraftPath;
    public EditOriginTextModel originTextModel;
    public String originVideoResourceId;
    public VideoFileInfo originalVideoInfo;
    public String performancePrePage;
    public String pic2VideoSource;
    public String plusIconType;
    public String poiAwemeTag;
    public String poiIdsFromZipUri;
    public PoiIndirect poiIndirect;
    public long preUpdateStickerPointAlgorithmId;
    public EditPreviewInfo previewInfo;
    public float previewStartTime;
    public int propCardPosition;
    public String propProvider;
    public String propZipSize;
    public PublishPitayaResult publishPitayaResult;
    public boolean publishPreview;
    public int publishStage;
    public Map<String, String> publishTrackJson;
    public int quickSaveType;
    public String quickShareOriginAwemeId;
    public String quickShareToStoryBGEndColor;
    public String quickShareToStoryBGStartColor;
    public QuickStoryModel quickStoryModel;
    public ReactionParams reactionParams;
    public Long realVideoSize;
    public String recommendCoverTaskId;
    public String recordFilterEnterMethod;
    public RecordGrootModel recordGrootData;
    public RapidRedPacketModel redPackGameModel;
    public RedPacketInfo redPacketInfo;
    public String redPacketMsgId;
    public boolean remoteVideoCanSkipUpload;
    public String remoteVideoResourceId;
    public String remoteVideoScene;
    public String replyAid;
    public String replyCid;
    public String replyUid;
    public SaveLocalModel saveLocalModel;
    public String savedLocation;
    public int screenBrightness;
    public Effect selectedEffectPoiStyle;
    public UrlModel sendToUserHead;
    public String sentenceId;
    public String shareLinkAppName;
    public String shareToStoryMusicId;
    public String shopDraftId;
    public boolean shouldSendShareComplete;
    public ArrayList<String> showedEffectIdsInRecordPage;
    public SingleImageCoverBitmapData singleImageCoverBitmapData;
    public SlideGenericTemplateModel slideGenericTemplateModel;
    public SlideImageTemplateModel slideImageTemplateModel;
    public String smartCompileResult;
    public ArrayList<MediaModel> smartMovieSelectedMedia;
    public HashMap<String, String> smartScanMobParams;
    public StoryBoomModel storyBoomModel;
    public StoryFestivalModel storyFestivalModel;
    public boolean supportRetake;
    public int syncToutiaoStatus;
    public String synthesisFileHash;
    public String tabName;
    public String taskId;
    public String taskName;
    public String textEffectIds;
    public String textStickerContent;
    public String textTypes;
    public List<String> texts;
    public TranscodingModel transcodingModel;
    public ArrayList<String> ttsVoiceIDs;
    public ArrayList<String> ttsVoiceRefIDs;
    public UnModifyPublishParams unmodifierPublishParams;
    public int uploadContinueResult;
    public AVUploadMiscInfoStruct uploadMiscInfoStruct;
    public UploadSpeedInfo uploadSpeedInfo;
    public boolean usePaint;
    public boolean useSmartCompile;
    public ArrayList<String> vcVoiceIDs;
    public ArrayList<String> vcVoiceRefIDs;
    public AudioEffectParam veAudioEffectParam;
    public ClientCherEffectParam veCherEffectParam;
    public int veColorSpace;
    public int videoEditorType;
    public String videoRemoteVid;
    public List<VideoSegment> videoSegments;
    public String videoSpeed;
    public VideoSyncStruct videoSyncStruct;
    public float voiceVolume;

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean enableNLE() {
        return true;
    }

    public String getFxName() {
        return null;
    }

    public void setQuickSaveDraft() {
        this.quickSaveType = 2;
    }

    public void setQuickSaveLocal() {
        this.quickSaveType = 1;
    }

    public void setQuickSavePrivate() {
        this.quickSaveType = 3;
    }

    public void setSaveDraftFromBegForStay() {
        this.quickSaveType = 4;
    }

    public void setSaveTypeNormal() {
        this.quickSaveType = 0;
    }

    public static String getImageEditRootDir() {
        return C1FEY.LIZLLL;
    }

    public String getBindMvId() {
        return this.mBindMvId;
    }

    public int getCamera() {
        return this.mCameraPosition;
    }

    public String getCameraIds() {
        return this.cameraIds;
    }

    public Boolean getCanvasNewStyle() {
        return this.canvasNewStyle;
    }

    public String getCanvasNewStyleNick() {
        return this.canvasNewStyleNick;
    }

    public String getCity() {
        return this.city;
    }

    public Creation getComposerCreationData() {
        return this.composerCreationData;
    }

    public String getConversationName() {
        return this.conversationName;
    }

    public Creation getCreation() {
        return this.creation;
    }

    public CreationParamsConfig getCreationParamsConfig() {
        return this.mCreationParamsConfig;
    }

    public DemonstrationContent getDemonstrationContent() {
        return this.demonstrationContent;
    }

    public String getDynamicRecordActivityId() {
        return this.dynamicRecordActivityId;
    }

    public String getDynamicRecordActivityInfo() {
        return this.dynamicRecordActivityInfo;
    }

    public String getDynamicRecordSchemaModeId() {
        return this.dynamicRecordSchemaModeId;
    }

    public HashMap<String, String> getEcVideoArgs() {
        return this.ecVideoArgs;
    }

    public EditInsertPropParam getEditInsertPropParam() {
        return this.mEditInsertPropParam;
    }

    public String getFilterIds() {
        return this.mCurFilterIds;
    }

    public FilterModelSessionReference getFilterModelReference() {
        return this.b;
    }

    public String getFilterName() {
        return this.mCurFilterLabels;
    }

    public String getFirstQuickShareToStoryCreationId() {
        return this.firstQuickShareToStoryCreationId;
    }

    public boolean getHasCoverChanged() {
        return this.hasCoverChanged;
    }

    public boolean getHasOriginModelEditWhenSaveLocal() {
        return this.hasOriginModelEditWhenSaveLocal;
    }

    public boolean getHasRecordGrootData() {
        return this.hasRecordGrootData;
    }

    public Boolean getHasUserSelectCover() {
        return this.hasUserSelectCover;
    }

    public String getImEntrance() {
        return this.imEntrance;
    }

    public ImageAlbumData getImageAlbumData() {
        return this.imageAlbumData;
    }

    public String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public ImageTemplateModel getImageTemplateModel() {
        return this.imageTemplateModel;
    }

    public boolean getIsCommonVideo() {
        return this.isCommonVideo;
    }

    public KtvRecordParam getKtvRecordParam() {
        return this.ktvRecordParam;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public LivePhotoDraftModel getLivePhotoDraftModel() {
        return this.mLivePhotoDraftModel;
    }

    public InteractStickerStruct getLiveTagStruct() {
        return this.liveTagStruct;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public String getMicroAppId() {
        return this.microAppId;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getMusicPath() {
        return this.mMusicPath;
    }

    public String getNationalTaskId() {
        return this.nationalTaskId;
    }

    public int getNewVersion() {
        return this.mNewVersion;
    }

    public EditOriginTextModel getOriginTextModel() {
        return this.originTextModel;
    }

    public String getOriginVideoResourceId() {
        return this.originVideoResourceId;
    }

    public VideoFileInfo getOriginalVideoInfo() {
        return this.originalVideoInfo;
    }

    public String getOutputFile() {
        return this.mOutputFile;
    }

    public EditPreviewInfo getPreviewInfo() {
        return this.previewInfo;
    }

    public int getPropCardPosition() {
        return this.propCardPosition;
    }

    public String getPropProvider() {
        return this.propProvider;
    }

    public String getPropZipSize() {
        return this.propZipSize;
    }

    public PublishPitayaResult getPublishPitayaResult() {
        return this.publishPitayaResult;
    }

    public Map<String, String> getPublishTrackJson() {
        return this.publishTrackJson;
    }

    public int getQuickSaveType() {
        return this.quickSaveType;
    }

    @Override // X.InterfaceC701430RWo
    public boolean getRapidIsShowRedPackSticker() {
        return this.isShowRedPackSticker;
    }

    @Override // X.InterfaceC701430RWo
    public PublishExternalModel getRapidPublishExternalModel() {
        return this.publishExternalModel;
    }

    public ReactionParams getReactionParams() {
        return this.reactionParams;
    }

    public String getRecommendCoverTaskId() {
        return this.recommendCoverTaskId;
    }

    public String getRecommendStickerID() {
        return this.mRecommendStickerID;
    }

    public String getRedPacketMsgId() {
        return this.redPacketMsgId;
    }

    public String getRemoteVideoResourceId() {
        return this.remoteVideoResourceId;
    }

    public String getRemoteVideoScene() {
        return this.remoteVideoScene;
    }

    public UrlModel getSendToUserHead() {
        return this.sendToUserHead;
    }

    public ArrayList<String> getShowedEffectIdsInRecordPage() {
        return this.showedEffectIdsInRecordPage;
    }

    public SmartVideoModelSessionReference getSmartVideoModelReference() {
        return this.a;
    }

    public String getSpeed() {
        return this.videoSpeed;
    }

    public String getTagId() {
        return this.tagId;
    }

    public ArrayList<String> getTtsVoiceIDs() {
        return this.ttsVoiceIDs;
    }

    public ArrayList<String> getTtsVoiceRefIDs() {
        return this.ttsVoiceRefIDs;
    }

    public ArrayList<String> getVcVoiceIDs() {
        return this.vcVoiceIDs;
    }

    public ArrayList<String> getVcVoiceRefIDs() {
        return this.vcVoiceRefIDs;
    }

    public int getVideoEditorType() {
        return this.videoEditorType;
    }

    public String getVideoRemoteVid() {
        return this.videoRemoteVid;
    }

    public boolean hasChallengeHashTagAutoAdded() {
        return this.hasChallengeHashTagAutoAdded;
    }

    public boolean isCommerceShowOffVideo() {
        return this.isCommerceShowOffVideo;
    }

    public boolean isCutSamePage() {
        return this.isCutSamePage;
    }

    public boolean isDisableCovertCoordinate() {
        return this.disableCovertCoordinate;
    }

    public boolean isDiskManageMode() {
        return this.isDiskManageMode;
    }

    public boolean isEditAwemeMode() {
        return this.mIsEditAwemeMode;
    }

    public boolean isEditPageIMShare() {
        return this.isEditPageIMShare;
    }

    public boolean isHasModelEdited() {
        return this.hasModelEdited;
    }

    public boolean isHasSingleImageRotatedOrScaled() {
        return this.hasSingleImageRotatedOrScaled;
    }

    public boolean isImageEditMode() {
        return this.mIsImageEditMode;
    }

    public boolean isImageEditModeForceLandingMv() {
        return this.mIsImageEditModeForceLandingMv;
    }

    public boolean isInCoverEditPage() {
        return this.isInCoverEditPage;
    }

    public boolean isMusicAutoApplied() {
        return this.isMusicAutoApplied;
    }

    public boolean isNLECanvas() {
        return this.isNLECanvas;
    }

    public boolean isNeedUploadAudioFrame() {
        return this.needUploadAudioFrame;
    }

    public boolean isQuickShareOriginVideo() {
        return this.isQuickShareOriginVideo;
    }

    public boolean isQuickShareToEditPage() {
        return this.isQuickShareToEditPage;
    }

    public boolean isQuickShareToStoryPublish() {
        return this.isQuickShareToStoryPublish;
    }

    public boolean isRemoteVideoHasEdit() {
        return this.isRemoteVideoHasEdit;
    }

    public boolean remoteVideoCanSkipUpload() {
        return this.remoteVideoCanSkipUpload;
    }

    public VideoPublishEditModel(Parcel parcel) {
        super(parcel);
        this.remoteVideoScene = "";
        this.mAudioRecordIndex = -1;
        this.mentionEditTextLength = -1;
        this.fromPropEffectId = "";
        this.fromCustomizedPropId = "";
        this.fromPropEffectParentId = "";
        this.isDefaultProp = "0";
        this.isDefaultContent = "0";
        this.isFromDiyProp = "0";
        this.isAIGCSyncEffectMode = "0";
        this.smartMovieSelectedMedia = new ArrayList<>();
        this.mRecordVideoSelectedFilterIntensity = -1.0f;
        this.performancePrePage = "unknown";
        this.enterEditPrePage = "unknown";
        this.mEffectList = new ArrayList<>();
        this.showedEffectIdsInRecordPage = new ArrayList<>();
        this.importInfoList = new ArrayList<>();
        this.isCutSamePage = false;
        this.mIsImageEditMode = false;
        this.mIsImageEditModeForceLandingMv = false;
        this.mIsEditAwemeMode = false;
        Boolean bool = Boolean.FALSE;
        this.canvasNewStyle = bool;
        this.canvasNewStyleNick = "";
        this.hasSingleImageRotatedOrScaled = false;
        this.isCropVideo = false;
        this.quickSaveType = 0;
        this.containsHDRVideo = false;
        this.activityHashTagId = "";
        this.isMusicEnable = true;
        this.isSupportHDR = false;
        this.isMuted = false;
        this.grootStickerModel = new GrootStickerModel();
        this.grootModelResultStructFromSmartScan = null;
        this.infoStickerCategoryParams = new InfoStickerCategoryParams();
        this.clipSupportRotate = C0RD4.LIZ();
        this.isEditPageIMShare = false;
        this.isVideoRecordToEditFrameOptimized = false;
        this.customStickerPaths = new ArrayList<>();
        this.effectPoiStyleList = new ArrayList<>();
        this.isRetryPublish = false;
        this.isCurrentPublishCompileFinish = false;
        this.synthesisFileHash = "";
        this.uploadContinueResult = 0;
        this.aspectRatioNum = 0;
        this.mSubtitleMusicChangeChecker = new SubtitleMusicChangeChecker();
        this.c = new Gson();
        this.smartScanMobParams = new HashMap<>();
        this.recordGrootData = null;
        this.hasRecordGrootData = false;
        this.isCommerceShowOffVideo = false;
        this.ecVideoArgs = null;
        this.needPoiData = true;
        this.mNewVersion = 3;
        this.imFinishActivity = true;
        this.shouldSendShareComplete = false;
        this.isSyncToDaily = false;
        this.mPropSearchParams = null;
        this.isFromAppletPublish = bool;
        this.isFromTeenPublish = false;
        this.realVideoSize = 0L;
        this.appletXiguaPublishSaveInfo = null;
        this.videoSyncStruct = null;
        this.isIMForceConvertToImage = false;
        this.isSendToMultiUser = false;
        this.isOnlySeeOne = false;
        this.isExchange = false;
        this.isAiTextStickerOpen = false;
        this.aiTextResult = "";
        this.aiEffectCaptionModelList = new ArrayList<>();
        this.uploadSpeedInfo = new UploadSpeedInfo();
        this.textTypes = "";
        this.textEffectIds = "";
        this.pic2VideoSource = "";
        this.musicEditedFrom = "none";
        this.plusIconType = "";
        this.cameraType = "";
        this.taskId = "";
        this.taskName = "";
        this.clickGoNextBtnTime = -1L;
        this.isFromCreatorWeekly = false;
        this.isFromShareLink = false;
        this.publishStage = 0;
        this.hasChallengeHashTagAutoAdded = false;
        this.veColorSpace = -1;
        this.isQuickShareToStoryPublish = false;
        this.isQuickShareToEditPage = false;
        this.firstQuickShareToStoryCreationId = "";
        this.isQuickShareOriginVideo = true;
        this.quickShareOriginAwemeId = "";
        this.quickShareToStoryBGStartColor = "";
        this.quickShareToStoryBGEndColor = "";
        this.recommendCoverTaskId = "";
        this.hasUserSelectCover = bool;
        this.isInCoverEditPage = false;
        this.propCardPosition = 1;
        this.hasCoverChanged = false;
        this.hasOriginModelEditWhenSaveLocal = true;
        this.isCommonVideo = false;
        this.editVideoDuration = 0L;
        this.poiAwemeTag = parcel.readString();
        this.poiIndirect = (PoiIndirect) parcel.readSerializable();
        setPreviewInfo((EditPreviewInfo) parcel.readParcelable(EditPreviewInfo.class.getClassLoader()));
        this.advanceEditorModel = (AdvanceEditorModel) parcel.readParcelable(AdvanceEditorModel.class.getClassLoader());
        this.mDir = parcel.readString();
        this.mCurFilterLabels = parcel.readString();
        this.mCurFilterIds = parcel.readString();
        this.mSmoothSkinLabels = parcel.readString();
        this.commentVideoModel = (CommentVideoModel) parcel.readSerializable();
        this.transcodingModel = (TranscodingModel) parcel.readSerializable();
        this.editGameModel = (EditGameModel) parcel.readSerializable();
        this.mSubtitleMusicChangeChecker = (SubtitleMusicChangeChecker) parcel.readSerializable();
        this.mReshapeLabels = parcel.readString();
        this.videoSpeed = parcel.readString();
        this.cameraIds = parcel.readString();
        this.mMusicPath = parcel.readString();
        this.mVideoSegmentsDesc = parcel.readString();
        this.mStickerPath = parcel.readString();
        this.mStickerID = parcel.readString();
        setEditPageSlideEffectMobModel((EditPageSlideEffectMobModel) parcel.readParcelable(EditPageSlideEffectMobModel.class.getClassLoader()));
        this.mPropSearchParams = parcel.readString();
        this.mCustomizedPropInfo = parcel.createTypedArrayList(CustomizedPropInfo.CREATOR);
        this.propProvider = parcel.readString();
        this.propZipSize = parcel.readString();
        this.backgroundVideo = (BackgroundVideo) parcel.readSerializable();
        this.fromPropEffectId = parcel.readString();
        this.fromCustomizedPropId = parcel.readString();
        this.fromPropEffectParentId = parcel.readString();
        this.isDefaultProp = parcel.readString();
        this.isDefaultContent = parcel.readString();
        this.isFromDiyProp = parcel.readString();
        this.mWillGoOnShortVideo = parcel.readByte() != 0;
        this.isOwnVideo = parcel.readByte() != 0;
        this.isFromDraftRemindDialog = parcel.readByte() != 0;
        this.isOriginUsedMusic = parcel.readByte() != 0;
        this.mHardEncode = parcel.readInt();
        this.mRestoreType = parcel.readInt();
        this.mRecordVideoSelectedFilterIndex = parcel.readInt();
        this.mRecordVideoSelectedFilterIntensity = parcel.readFloat();
        this.liveTagStruct = (InteractStickerStruct) parcel.readSerializable();
        this.mCameraPosition = parcel.readInt();
        this.autoEnhanceOn = parcel.readByte() != 0;
        this.autoEnhanceType = parcel.readInt();
        this.isSupportHDR = parcel.readByte() != 0;
        this.mMusicStart = parcel.readInt();
        this.mMusicEnd = parcel.readInt();
        this.isUseFilter = parcel.readInt();
        this.mVideoCoverStartTm = parcel.readFloat();
        this.mTimeEffect = (EffectPointModel) parcel.readParcelable(EffectPointModel.class.getClassLoader());
        this.mEffectList = parcel.createTypedArrayList(EffectPointModel.CREATOR);
        this.importInfoList = parcel.createTypedArrayList(ImportVideoInfo.CREATOR);
        this.audioTrack = (UrlModel) parcel.readSerializable();
        this.musicId = parcel.readString();
        this.previewStartTime = parcel.readFloat();
        this.mOutputFile = parcel.readString();
        this.mId3Title = parcel.readString();
        this.mId3Author = parcel.readString();
        this.mId3Album = parcel.readString();
        this.mMusicType = parcel.readInt();
        this.ccVid = parcel.readString();
        this.hotSpotTag = parcel.readString();
        this.hotSpotSentence = parcel.readString();
        this.sentenceId = parcel.readString();
        this.contributionHotSpot = parcel.readString();
        this.mDurationMode = parcel.readByte() != 0;
        this.isMuted = parcel.readByte() != 0;
        this.mEncodedAudioOutputFile = parcel.readString();
        this.mParallelUploadOutputFile = parcel.readString();
        this.voiceVolume = parcel.readFloat();
        this.musicVolume = parcel.readFloat();
        this.shopDraftId = parcel.readString();
        this.mNewVersion = parcel.readInt();
        this.reactionParams = (ReactionParams) parcel.readParcelable(ReactionParams.class.getClassLoader());
        this.mEyesLabels = parcel.readString();
        this.mCreationParamsConfig = (CreationParamsConfig) parcel.readSerializable();
        this.mTanningLabels = parcel.readString();
        this.microAppId = parcel.readString();
        this.extractFramesModel = (ExtractFramesModel) parcel.readSerializable();
        this.infoStickerModel = (InfoStickerModel) parcel.readParcelable(InfoStickerModel.class.getClassLoader());
        this.microAppModel = (MicroAppModel) parcel.readSerializable();
        this.microAppExtraInfo = (OpenPlatformMicroAppExtraInfo) parcel.readSerializable();
        this.grootStickerModel = (GrootStickerModel) parcel.readSerializable();
        this.grootModelResultStructFromSmartScan = (GrootModelResultStruct) parcel.readSerializable();
        this.texts = parcel.createStringArrayList();
        this.usePaint = parcel.readByte() != 0;
        this.storyBoomModel = (StoryBoomModel) parcel.readParcelable(StoryBoomModel.class.getClassLoader());
        this.md5 = parcel.readString();
        this.storyFestivalModel = (StoryFestivalModel) parcel.readParcelable(StoryFestivalModel.class.getClassLoader());
        this.multiEditVideoRecordData = (MultiEditVideoStatusRecordData) parcel.readParcelable(MultiEditVideoRecordData.class.getClassLoader());
        this.supportRetake = parcel.readByte() != 0;
        this.mentionUserModel = (ExtraMentionUserModel) parcel.readSerializable();
        this.defaultSelectStickerPoi = (DefaultSelectStickerPoi) parcel.readSerializable();
        this.uploadMiscInfoStruct = (AVUploadMiscInfoStruct) parcel.readSerializable();
        this.mvCreateVideoData = (MvCreateVideoData) parcel.readSerializable();
        this.nleDraftPath = parcel.readString();
        this.smartMovieSelectedMedia = parcel.createTypedArrayList(MediaModel.CREATOR);
        this.compileProbeResult = (CompileProbeResult) parcel.readSerializable();
        this.veCherEffectParam = (ClientCherEffectParam) parcel.readParcelable(ClientCherEffectParam.class.getClassLoader());
        this.mVideoCanvasWidth = parcel.readInt();
        this.mVideoCanvasHeight = parcel.readInt();
        this.veAudioEffectParam = (AudioEffectParam) parcel.readParcelable(AudioEffectParam.class.getClassLoader());
        this.poiIdsFromZipUri = parcel.readString();
        this.savedLocation = parcel.readString();
        this.uploadSpeedInfo = (UploadSpeedInfo) parcel.readParcelable(UploadSpeedInfo.class.getClassLoader());
        this.mBindMvId = parcel.readString();
        this.metadataMap = C01ZR.LIZ(parcel.readString());
        this.mBachUploadPath = parcel.readString();
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.countDownModes = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        this.textTypes = parcel.readString();
        this.textEffectIds = parcel.readString();
        this.mentionEditTextLength = parcel.readInt();
        this.pic2VideoSource = parcel.readString();
        this.infoStickerCategoryParams = (InfoStickerCategoryParams) parcel.readParcelable(InfoStickerCategoryParams.class.getClassLoader());
        this.livePublishModel = (LiveModel) parcel.readSerializable();
        this.cameraLensInfo = parcel.createStringArrayList();
        this.isPhotoMvMode1080p = parcel.readByte() != 0;
        this.classicsMvModeResolution = parcel.readInt();
        this.customStickerPaths = parcel.createStringArrayList();
        this.effectPoiStyleList = parcel.createTypedArrayList(Effect.CREATOR);
        this.selectedEffectPoiStyle = (Effect) parcel.readParcelable(Effect.class.getClassLoader());
        this.nleContentPath = parcel.readString();
        this.isSimpleShootMode = parcel.readByte() != 0;
        this.isOpenSyncToTTByVideoCut = parcel.readByte() != 0;
        this.isPhotoMvMusic = parcel.readByte() != 0;
        this.redPackGameModel = (RapidRedPacketModel) parcel.readSerializable();
        this.taskId = parcel.readString();
        this.taskName = parcel.readString();
        this.isShowRedPackSticker = parcel.readByte() != 0;
        this.dyliteParamsImpl = (DyLiteParams) parcel.readParcelable(DyLiteParams.class.getClassLoader());
        this.activityHashTagId = parcel.readString();
        this.isVertical = parcel.readByte() != 0;
        this.syncToutiaoStatus = parcel.readInt();
        this.autoAddText = parcel.readString();
        this.mediaWidth = parcel.readInt();
        this.mediaHeight = parcel.readInt();
        this.aspectRatioContext = (AspectRatioData) parcel.readParcelable(AspectRatioData.class.getClassLoader());
        this.isTextMode = parcel.readByte() != 0;
        this.redPacketInfo = (RedPacketInfo) parcel.readParcelable(RedPacketInfo.class.getClassLoader());
        this.isNewComerVideo = parcel.readByte() != 0;
        this.audioAecDelayTime = parcel.readLong();
        this.screenBrightness = parcel.readInt();
        this.miniAppShareBgm = (AVMusic) parcel.readSerializable();
        this.miniAppShareBgmStatusCode = parcel.readInt();
        this.mShootPreviousPage = parcel.readString();
        this.isFromCreatorWeekly = parcel.readByte() != 0;
        this.isFromShareLink = parcel.readByte() != 0;
        this.shareLinkAppName = parcel.readString();
        setSmartVideoModel((SmartVideoModel) parcel.readParcelable(SmartVideoModelSession.class.getClassLoader()));
        this.canvasVideoData = (CanvasVideoData) parcel.readSerializable();
        this.isSendToMultiUser = parcel.readByte() != 0;
        this.mIsImageEditMode = parcel.readByte() != 0;
        this.mIsImageEditModeForceLandingMv = parcel.readByte() != 0;
        this.imageAlbumData = (ImageAlbumData) parcel.readSerializable();
        this.music = (AVMusic) parcel.readSerializable();
        this.shareToStoryMusicId = parcel.readString();
        this.plusIconType = parcel.readString();
        this.cameraType = parcel.readString();
        this.categoryDa = parcel.readInt();
        this.multiSegmentPropClipsInfo = (MultiSegmentPropExtra) parcel.readParcelable(MultiSegmentPropExtra.class.getClassLoader());
        this.isRetryPublish = parcel.readByte() != 0;
        this.ktvRecordParam = (KtvRecordParam) parcel.readSerializable();
        this.isEditPageIMShare = parcel.readByte() != 0;
        this.isDiskManageMode = parcel.readByte() != 0;
        this.imEntrance = parcel.readString();
        this.imFinishActivity = parcel.readByte() == 0;
        this.isSyncToDaily = parcel.readByte() != 0;
        this.unmodifierPublishParams = (UnModifyPublishParams) parcel.readSerializable();
        this.isFromAppletPublish = Boolean.valueOf(parcel.readByte() != 0);
        this.isFromTeenPublish = parcel.readByte() != 0;
        this.appletXiguaPublishSaveInfo = (AppletXiguaPublishSaveInfo) parcel.readSerializable();
        this.videoSyncStruct = (VideoSyncStruct) parcel.readSerializable();
        this.realVideoSize = Long.valueOf(parcel.readLong());
        this.mWatermarkVideoWidth = parcel.readInt();
        this.mWatermarkVideoHeight = parcel.readInt();
        this.quickSaveType = parcel.readInt();
        this.publishStage = parcel.readInt();
        this.propCardPosition = parcel.readInt();
        this.canvasNewStyleNick = parcel.readString();
        this.canvasNewStyle = Boolean.valueOf(parcel.readByte() != 0);
        this.hasSingleImageRotatedOrScaled = parcel.readByte() != 0;
        this.disableCovertCoordinate = parcel.readByte() != 0;
        this.singleImageCoverBitmapData = (SingleImageCoverBitmapData) parcel.readParcelable(SingleImageCoverBitmapData.class.getClassLoader());
        this.hasChallengeHashTagAutoAdded = parcel.readByte() != 0;
        parcel.readMap(this.smartScanMobParams, HashMap.class.getClassLoader());
        this.recordGrootData = (RecordGrootModel) parcel.readSerializable();
        this.isSmartScan = parcel.readByte() != 0;
        this.clickGoNextBtnTime = parcel.readLong();
        this.tabName = parcel.readString();
        this.aiUploadEntrance = parcel.readString();
        setNleData(parcel.readString());
        this.editDuetModel = (EditDuetModel) parcel.readSerializable();
        this.beautyModel = (BeautyModel) parcel.readSerializable();
        this.editImportModel = (EditImportModel) parcel.readSerializable();
        this.editMusicModel = (EditMusicModel) parcel.readSerializable();
        this.originTextModel = (EditOriginTextModel) parcel.readSerializable();
        this.editChallengeModel = (EditChallengeModel) parcel.readSerializable();
        this.containsHDRVideo = parcel.readByte() != 0;
        this.mIsEditAwemeMode = parcel.readByte() != 0;
        this.awemeId = parcel.readString();
        this.lowQualityModel = (LowQualityModel) parcel.readParcelable(LowQualityModel.class.getClassLoader());
        this.isRemoteVideoHasEdit = parcel.readByte() != 0;
        this.remoteVideoScene = parcel.readString();
        this.hasModelEdited = parcel.readByte() != 0;
        this.remoteVideoResourceId = parcel.readString();
        this.originVideoResourceId = parcel.readString();
        this.cloudPublishTaskForceCloseSaveLocal = parcel.readByte() != 0;
        this.videoRemoteVid = parcel.readString();
        this.remoteVideoCanSkipUpload = parcel.readByte() != 0;
        this.mvEntrance = parcel.readString();
        this.mvMobData = (MvMobData) parcel.readSerializable();
        this.mStickerMentions = parcel.createStringArrayList();
        this.isQuickShareToStoryPublish = parcel.readByte() != 0;
        this.isQuickShareToEditPage = parcel.readByte() != 0;
        this.firstQuickShareToStoryCreationId = parcel.readString();
        this.isNLECanvas = parcel.readByte() != 0;
        this.isCutSamePage = parcel.readByte() != 0;
        this.anchorNoteModel = (AnchorNoteModel) parcel.readParcelable(AnchorNoteModel.class.getClassLoader());
        parcel.readList(this.aiEffectCaptionModelList, AIEffectCaptionModel.class.getClassLoader());
        setVideoEditorType(parcel.readInt());
        this.dynamicRecordActivityInfo = parcel.readString();
        this.dynamicRecordActivityId = parcel.readString();
        this.dynamicRecordSchemaModeId = parcel.readString();
        this.imageTemplateModel = (ImageTemplateModel) parcel.readParcelable(ImageTemplateModel.class.getClassLoader());
        setImageTemplateId(parcel.readString());
        this.quickStoryModel = (QuickStoryModel) parcel.readSerializable();
        this.audioAlgoModel = (AudioAlgorithmModel) parcel.readSerializable();
        this.recommendCoverTaskId = parcel.readString();
        setHasUserSelectCover(Boolean.valueOf(parcel.readByte() != 0));
        this.isCurrentPublishCompileFinish = parcel.readByte() != 0;
        this.synthesisFileHash = parcel.readString();
        this.uploadContinueResult = parcel.readInt();
        this.creation = (Creation) parcel.readSerializable();
        this.mStickerTabTypes = parcel.readString();
        this.isInCoverEditPage = parcel.readByte() != 0;
        this.hasCoverChanged = parcel.readByte() != 0;
        this.editScanModel = (EditScanModel) parcel.readSerializable();
        this.hasSmartVideoHotMusic = parcel.readByte() != 0;
        this.publishTrackJson = (Map) GsonUtil.fromJson(parcel.readString(), Map.class);
        setNeedUploadAudioFrame(parcel.readByte() != 0);
        this.saveLocalModel = (SaveLocalModel) parcel.readParcelable(SaveLocalModel.class.getClassLoader());
        this.isCommonVideo = parcel.readByte() != 0;
        this.hasOriginModelEditWhenSaveLocal = parcel.readByte() != 0;
        this.beautifySegmentInfo = (BeautifySegmentInfo) parcel.readParcelable(BeautifySegmentInfo.class.getClassLoader());
        this.editBeautifySegmentInfo = (EditBeautifySegmentInfo) parcel.readParcelable(EditBeautifySegmentInfo.class.getClassLoader());
        this.ttsVoiceIDs = parcel.createStringArrayList();
        this.ttsVoiceRefIDs = parcel.createStringArrayList();
        this.vcVoiceIDs = parcel.createStringArrayList();
        this.vcVoiceRefIDs = parcel.createStringArrayList();
        this.recordFilterEnterMethod = parcel.readString();
        this.mLivePhotoDraftModel = (LivePhotoDraftModel) parcel.readParcelable(LivePhotoDraftModel.class.getClassLoader());
        this.publishPitayaResult = (PublishPitayaResult) parcel.readParcelable(PublishPitayaResult.class.getClassLoader());
        setSlideImageTemplateModel((SlideImageTemplateModel) parcel.readParcelable(SlideImageTemplateModel.class.getClassLoader()));
        setRecordModel((RecordModel) parcel.readParcelable(RecordModel.class.getClassLoader()));
        this.editVideoDuration = parcel.readLong();
        setSlideGenericTemplateModel((SlideGenericTemplateModel) parcel.readParcelable(SlideGenericTemplateModel.class.getClassLoader()));
        this.veColorSpace = parcel.readInt();
        setEditInsertPropParam((EditInsertPropParam) parcel.readParcelable(EditInsertPropParam.class.getClassLoader()));
        setQuickShareOriginVideo(parcel.readByte() != 0);
        setQuickShareToStoryBGStartColor(parcel.readString());
        setQuickShareToStoryBGEndColor(parcel.readString());
        setQuickShareOriginAwemeId(parcel.readString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoPublishModelValidity] fromParcel: ");
        sb.append(isPreviewInfoValid());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublishEditModel{isFromTeenPublish=");
        sb.append(this.isFromTeenPublish);
        sb.append("creationId=");
        sb.append(getEditContextModel().getCreationId());
        sb.append("previewInfo=");
        sb.append(this.previewInfo);
        sb.append(", challengeCenter=");
        sb.append(getChallengeCenter());
        sb.append(", mAudioRecordIndex=");
        sb.append(this.mAudioRecordIndex);
        sb.append(", mOutVideoWidth=");
        sb.append(getTranscodingModel().getOutputWidth());
        sb.append(", mOutVideoHeight=");
        sb.append(getTranscodingModel().getOutputHeight());
        sb.append(", isCommerceMusic=");
        sb.append(getEditMusicModel().isCommerceMusic());
        sb.append(", isOriginalSound=");
        sb.append(getEditMusicModel().isOriginalSound());
        sb.append(", mVideoCanvasWidth=");
        sb.append(this.mVideoCanvasWidth);
        sb.append(", mVideoCanvasHeight=");
        sb.append(this.mVideoCanvasHeight);
        sb.append(", mWatermarkVideoWidth=");
        sb.append(this.mWatermarkVideoWidth);
        sb.append(", mWatermarkVideoHeight=");
        sb.append(this.mWatermarkVideoHeight);
        sb.append(", aiMusicLogPbImprId='");
        sb.append(getEditMusicModel().getAiMusicLogPbImprId());
        sb.append('\'');
        sb.append(", comFrom=");
        sb.append(getEditMusicModel().getComFrom());
        sb.append(", poiIdsFromZipUri='");
        sb.append(this.poiIdsFromZipUri);
        sb.append('\'');
        sb.append(", poiAwemeTag='");
        sb.append(this.poiAwemeTag);
        sb.append('\'');
        sb.append(", poiIndirect=");
        sb.append(this.poiIndirect);
        sb.append(", savedLocation='");
        sb.append(this.savedLocation);
        sb.append('\'');
        sb.append(", mDir='");
        sb.append(this.mDir);
        sb.append('\'');
        sb.append(", mCurFilterLabels='");
        sb.append(this.mCurFilterLabels);
        sb.append('\'');
        sb.append(", mCurFilterIds='");
        sb.append(this.mCurFilterIds);
        sb.append('\'');
        sb.append(", mSmoothSkinLabels='");
        sb.append(this.mSmoothSkinLabels);
        sb.append('\'');
        sb.append(", mReshapeLabels='");
        sb.append(this.mReshapeLabels);
        sb.append('\'');
        sb.append(", commentVideoModel=");
        sb.append(this.commentVideoModel);
        sb.append(", questionInfoModel=");
        sb.append(this.questionInfoModel);
        sb.append(", mentionEditTextLength=");
        sb.append(this.mentionEditTextLength);
        sb.append(", mEyesLabels='");
        sb.append(this.mEyesLabels);
        sb.append('\'');
        sb.append(", mCreationParamsConfig=");
        sb.append(this.mCreationParamsConfig);
        sb.append(", mTanningLabels='");
        sb.append(this.mTanningLabels);
        sb.append('\'');
        sb.append(", videoSpeed='");
        sb.append(this.videoSpeed);
        sb.append('\'');
        sb.append(", cameraIds='");
        sb.append(this.cameraIds);
        sb.append('\'');
        sb.append(", mMusicPath='");
        sb.append(this.mMusicPath);
        sb.append('\'');
        sb.append(", mUseMusicBeforeEdit=");
        sb.append(getEditMusicModel().getUseMusicBeforeEdit());
        sb.append(", mVideoSegmentsDesc='");
        sb.append(this.mVideoSegmentsDesc);
        sb.append('\'');
        sb.append(", mStickerPath='");
        sb.append(this.mStickerPath);
        sb.append('\'');
        sb.append(", mStickerID='");
        sb.append(this.mStickerID);
        sb.append('\'');
        sb.append(", mRecommendStickerID='");
        sb.append(this.mRecommendStickerID);
        sb.append('\'');
        sb.append(", fromPropEffectId='");
        sb.append(this.fromPropEffectId);
        sb.append('\'');
        sb.append(", fromCustomizedPropId='");
        sb.append(this.fromCustomizedPropId);
        sb.append('\'');
        sb.append(", fromPropEffectParentId='");
        sb.append(this.fromPropEffectParentId);
        sb.append('\'');
        sb.append(", isDefaultProp='");
        sb.append(this.isDefaultProp);
        sb.append('\'');
        sb.append(", isDefaultContent='");
        sb.append(this.isDefaultContent);
        sb.append('\'');
        sb.append(", isFromDiyProp='");
        sb.append(this.isFromDiyProp);
        sb.append('\'');
        sb.append(", mBindMvId='");
        sb.append(this.mBindMvId);
        sb.append('\'');
        sb.append(", mBachUploadPath='");
        sb.append(this.mBachUploadPath);
        sb.append('\'');
        sb.append(", defaultSelectStickerPoi=");
        sb.append(this.defaultSelectStickerPoi);
        sb.append(", mFirstStickerMusicIdsJson='");
        sb.append(getEditMusicModel().getFirstStickerMusicIds());
        sb.append('\'');
        sb.append(", uploadMiscInfoStruct=");
        sb.append(this.uploadMiscInfoStruct);
        sb.append(", videoEditorType=");
        sb.append(getVideoEditorType());
        sb.append(", mvCreateVideoData=");
        sb.append(this.mvCreateVideoData);
        sb.append(", nleModelLocalPath=");
        sb.append(this.nleDraftPath);
        sb.append(", smartMovieSelectedMedia");
        sb.append(this.smartMovieSelectedMedia);
        sb.append(", categoryDa=");
        sb.append(this.categoryDa);
        sb.append(", mvCreateVideoPicGenMode=");
        sb.append(this.mvCreateVideoPicGenMode);
        sb.append(", mFromCut=");
        sb.append(getEditImportModel().getFromCut());
        sb.append(", mFromMultiCut=");
        sb.append(getEditImportModel().getFromMultiCut());
        sb.append(", mWillGoOnShortVideo=");
        sb.append(this.mWillGoOnShortVideo);
        sb.append(", isOwnVideo=");
        sb.append(this.isOwnVideo);
        sb.append(", isFromDraftRemindDialog=");
        sb.append(this.isFromDraftRemindDialog);
        sb.append(", isOriginUsedMusic=");
        sb.append(this.isOriginUsedMusic);
        sb.append(", mHardEncode=");
        sb.append(this.mHardEncode);
        sb.append(", mRestoreType=");
        sb.append(this.mRestoreType);
        sb.append(", mRecordVideoSelectedFilterIndex=");
        sb.append(this.mRecordVideoSelectedFilterIndex);
        sb.append(", mRecordVideoSelectedFilterIntensity=");
        sb.append(this.mRecordVideoSelectedFilterIntensity);
        sb.append(", mCameraPosition=");
        sb.append(this.mCameraPosition);
        sb.append(", mMusicStart=");
        sb.append(this.mMusicStart);
        sb.append(", mMusicEnd=");
        sb.append(this.mMusicEnd);
        sb.append(", mMusicOrigin='");
        sb.append(getEditMusicModel().getSelectedFrom());
        sb.append('\'');
        sb.append(", mCurMusicLength=");
        sb.append(this.mCurMusicLength);
        sb.append(", mUseFilter=");
        sb.append(this.isUseFilter);
        sb.append(", mMusicShowRank=");
        sb.append(getEditMusicModel().getMMusicShowRank());
        sb.append(", mMusicRecType=");
        sb.append(getEditMusicModel().getMMusicRecType());
        sb.append(", mVideoCoverStartTm=");
        sb.append(this.mVideoCoverStartTm);
        sb.append(", videoCoverPath='");
        sb.append(getPublishModel().getCoverImagePath());
        sb.append('\'');
        sb.append(", mTimeEffect=");
        sb.append(this.mTimeEffect);
        sb.append(", mEffectList=");
        sb.append(this.mEffectList);
        sb.append(", importInfoList=");
        sb.append(this.importInfoList);
        sb.append(", videoCount=");
        sb.append(getEditImportModel().getVideoCount());
        sb.append(", photoCount=");
        sb.append(getEditImportModel().getPhotoCount());
        sb.append(", mVideoImageMixFastImportData=");
        sb.append(getVideoImageMixFastImportData());
        sb.append(", audioTrack=");
        sb.append(this.audioTrack);
        sb.append(", musicId='");
        sb.append(this.musicId);
        sb.append('\'');
        sb.append(", presetMusicSource=");
        sb.append(getEditMusicModel().getPresetMusicSource());
        sb.append(", previewStartTime=");
        sb.append(this.previewStartTime);
        sb.append(", mOutputFile='");
        sb.append(this.mOutputFile);
        sb.append('\'');
        sb.append(", mId3Title='");
        sb.append(this.mId3Title);
        sb.append('\'');
        sb.append(", mId3Author='");
        sb.append(this.mId3Author);
        sb.append('\'');
        sb.append(", mId3Album='");
        sb.append(this.mId3Album);
        sb.append('\'');
        sb.append(", mMusicType=");
        sb.append(this.mMusicType);
        sb.append(", audioAecDelayTime=");
        sb.append(this.audioAecDelayTime);
        sb.append(", screenBrightness=");
        sb.append(this.screenBrightness);
        sb.append(", canvasVideoData=");
        sb.append(this.canvasVideoData);
        sb.append(", effectFieldEventParams='");
        sb.append(this.effectFieldEventParams);
        sb.append('\'');
        sb.append(", activityHashTagId='");
        sb.append(this.activityHashTagId);
        sb.append('\'');
        sb.append(", mWorkspace=");
        sb.append(this.mWorkspace);
        sb.append(", mShootMode=");
        sb.append(getEditContextModel().getShootMode());
        sb.append(", creationId='");
        sb.append(getEditContextModel().getCreationId());
        sb.append('\'');
        sb.append(", draftId=");
        sb.append(getEditReportModel().getDraftId());
        sb.append(", isSyntheticHardEncode=");
        sb.append(this.isSyntheticHardEncode);
        sb.append(", mEncodedAudioOutputFile='");
        sb.append(this.mEncodedAudioOutputFile);
        sb.append('\'');
        sb.append(", mParallelUploadOutputFile='");
        sb.append(this.mParallelUploadOutputFile);
        sb.append('\'');
        sb.append(", ccVid='");
        sb.append(this.ccVid);
        sb.append('\'');
        sb.append(", hotSpotTag='");
        sb.append(this.hotSpotTag);
        sb.append('\'');
        sb.append(", hotSpotSentence='");
        sb.append(this.hotSpotSentence);
        sb.append('\'');
        sb.append(", sentenceId='");
        sb.append(this.sentenceId);
        sb.append('\'');
        sb.append(", contributionHotSpot='");
        sb.append(this.contributionHotSpot);
        sb.append('\'');
        sb.append(", voiceVolume=");
        sb.append(this.voiceVolume);
        sb.append(", voiceVolumeDisable=");
        sb.append(getEditMusicModel().getVoiceVolumeDisable());
        sb.append(", musicVolume=");
        sb.append(this.musicVolume);
        sb.append(", mIsMultiVideo=");
        sb.append(getEditImportModel().isMultiVideoUpload());
        sb.append(", mDurationMode=");
        sb.append(this.mDurationMode);
        sb.append(", shopDraftId='");
        sb.append(this.shopDraftId);
        sb.append('\'');
        sb.append(", autoEnhanceOn=");
        sb.append(this.autoEnhanceOn);
        sb.append(", autoEnhanceType=");
        sb.append(this.autoEnhanceType);
        sb.append(", isSupportHDR=");
        sb.append(this.isSupportHDR);
        sb.append(", gameScore=");
        sb.append(getEditGameModel().getScore());
        sb.append(", redPacketInfo=");
        sb.append(this.redPacketInfo);
        sb.append(", reactionParams=");
        sb.append(this.reactionParams);
        sb.append(", isMuted=");
        sb.append(this.isMuted);
        sb.append(", extractFramesModel=");
        sb.append(this.extractFramesModel);
        sb.append(", infoStickerModel=");
        sb.append(this.infoStickerModel);
        sb.append(", stickerChallenge=");
        sb.append(getStickerChallenge());
        sb.append(", grootStickerModel=");
        sb.append(this.grootStickerModel);
        sb.append(", microAppModel=");
        sb.append(this.microAppModel);
        sb.append(", microAppExtraInfo=");
        sb.append(this.microAppExtraInfo);
        sb.append(", mentionUserModel=");
        sb.append(this.mentionUserModel);
        sb.append(", isFastImport=");
        sb.append(isFastImport());
        sb.append(", isCutSamePage=");
        sb.append(isCutSamePage());
        sb.append(", fastImportErrorCode=");
        sb.append(getEditImportModel().getFastImportErrorCode());
        sb.append(", fastImportResolution='");
        sb.append(getEditImportModel().getFastImportResolution());
        sb.append('\'');
        sb.append(", veCherEffectParam=");
        sb.append(this.veCherEffectParam);
        sb.append(", veAudioEffectParam=");
        sb.append(this.veAudioEffectParam);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", infoStickerCategoryParams=");
        sb.append(this.infoStickerCategoryParams);
        sb.append(", texts=");
        sb.append(this.texts);
        sb.append(", usePaint=");
        sb.append(this.usePaint);
        sb.append(", md5='");
        sb.append(this.md5);
        sb.append('\'');
        sb.append(", storyBoomModel=");
        sb.append(this.storyBoomModel);
        sb.append(", storyFestivalModel=");
        sb.append(this.storyFestivalModel);
        sb.append(", conversationId='");
        sb.append(this.conversationId);
        sb.append('\'');
        sb.append(", imStoryToUserId='");
        sb.append(this.imStoryToUserId);
        sb.append('\'');
        sb.append(", multiEditVideoRecordData=");
        sb.append(this.multiEditVideoRecordData);
        sb.append(", videoSegments=");
        sb.append(this.videoSegments);
        sb.append(", clipSupportCut=");
        sb.append(clipSupportCut());
        sb.append(", clipSupportRotate=");
        sb.append(this.clipSupportRotate);
        sb.append(", supportRetake=");
        sb.append(this.supportRetake);
        sb.append(", isBackgroundPublish=");
        sb.append(this.isBackgroundPublish);
        sb.append(", isOpenForegroundPublish=");
        sb.append(this.isOpenForegroundPublish);
        sb.append(", livePublishModel=");
        sb.append(this.livePublishModel);
        sb.append(", musicUsageConfirmation=");
        sb.append(getEditMusicModel().getMusicUsageConfirmation());
        sb.append(", customStickerPaths=");
        sb.append(this.customStickerPaths);
        sb.append(", effectPoiStyleList=");
        sb.append(this.effectPoiStyleList);
        sb.append(", selectedEffectPoiStyle=");
        sb.append(this.selectedEffectPoiStyle);
        sb.append(", isSimpleShootMode=");
        sb.append(this.isSimpleShootMode);
        sb.append(", isVertical=");
        sb.append(this.isVertical);
        sb.append(", syncToutiaoStatus=");
        sb.append(this.syncToutiaoStatus);
        sb.append(", miniAppShareBgm=");
        sb.append(this.miniAppShareBgm);
        sb.append(", miniAppShareBgmStatusCode=");
        sb.append(this.miniAppShareBgmStatusCode);
        sb.append(", aspectRatioNum=");
        sb.append(this.aspectRatioNum);
        sb.append(", isOpenSyncToTTByVideoCut=");
        sb.append(this.isOpenSyncToTTByVideoCut);
        sb.append(", aspectRatioContext=");
        sb.append(this.aspectRatioContext);
        sb.append(", musicSyncMusicList=");
        sb.append(this.musicSyncMusicList);
        sb.append(", enableMusicSyncMode=");
        sb.append(enableMusicSyncMode());
        sb.append(", mSubtitleMusicChangeChecker=");
        sb.append(this.mSubtitleMusicChangeChecker);
        sb.append(", businessGson=");
        sb.append(this.c);
        sb.append(", mainBusinessContext=");
        sb.append(this.d);
        sb.append(", mNewVersion=");
        sb.append(this.mNewVersion);
        sb.append(", mSaveModel=");
        sb.append(getPublishModel().getSaveModel());
        sb.append(", microAppId='");
        sb.append(this.microAppId);
        sb.append('\'');
        sb.append(", enterFrom='");
        sb.append(getEditReportModel().getEnterFrom());
        sb.append('\'');
        sb.append(", tabName='");
        sb.append(this.tabName);
        sb.append('\'');
        sb.append(", shootEnterFrom='");
        sb.append(getEditReportModel().getShootEnterFrom());
        sb.append('\'');
        sb.append(", sendToUserHead=");
        sb.append(this.sendToUserHead);
        sb.append(", uploadSpeedInfo=");
        sb.append(this.uploadSpeedInfo);
        sb.append(", compileProbeResult=");
        sb.append(this.compileProbeResult);
        sb.append(", aigcStickerModel=");
        sb.append(this.aigcStickerModel);
        sb.append(", metadataMap=");
        sb.append(this.metadataMap);
        sb.append(", isStickPointMode=");
        sb.append(isStickPointMode());
        sb.append(", musicSyncMode=");
        sb.append(musicSyncMode());
        sb.append(", enableDraftMusicSync=");
        sb.append(getEditImportModel().getEnableDraftReSync());
        sb.append(", isMiniGame=");
        sb.append(getEditGameModel().isGame());
        sb.append(", miniGameLaunchFrom=");
        sb.append(getEditGameModel().getMiniGameLaunchFrom());
        sb.append(", backToMiniGameAfterPublish=");
        sb.append(getEditGameModel().getBackToMiniGameAfterPublish());
        sb.append(", isNewComerVideo=");
        sb.append(this.isNewComerVideo);
        sb.append(", isTextMode=");
        sb.append(this.isTextMode);
        sb.append(", isPhotoMvMode1080p=");
        sb.append(this.isPhotoMvMode1080p);
        sb.append(", isPhotoMvMusic=");
        sb.append(this.isPhotoMvMusic);
        sb.append(", needCleanMusicWhenBackToRecord=");
        sb.append(this.needCleanMusicWhenBackToRecord);
        sb.append(", autoAddText='");
        sb.append(this.autoAddText);
        sb.append('\'');
        sb.append(", mediaWidth=");
        sb.append(this.mediaWidth);
        sb.append(", mediaHeight=");
        sb.append(this.mediaHeight);
        sb.append(", classicsMvModeResolution=");
        sb.append(this.classicsMvModeResolution);
        sb.append(", stickPointType=");
        sb.append(getEditImportModel().getClipSupportCut());
        sb.append(", countDownModes=");
        sb.append(this.countDownModes);
        sb.append(", cameraLensInfo=");
        sb.append(this.cameraLensInfo);
        sb.append(", isSoundLoop=");
        sb.append(getEditMusicModel().getEnableMusicLoop());
        sb.append(", textTypes='");
        sb.append(this.textTypes);
        sb.append('\'');
        sb.append(", textEffectIds='");
        sb.append(this.textEffectIds);
        sb.append('\'');
        sb.append(", pic2VideoSource='");
        sb.append(this.pic2VideoSource);
        sb.append('\'');
        sb.append(", isRecommendClip=");
        sb.append(getEditMusicModel().isRecommendClip());
        sb.append(", musicEditedFrom='");
        sb.append(getEditMusicModel().getEditMusicFrom());
        sb.append('\'');
        sb.append(", isFromShareLink=");
        sb.append(this.isFromShareLink);
        sb.append(", shareLinkAppName='");
        sb.append(this.shareLinkAppName);
        sb.append('\'');
        sb.append(", isFromCreatorWeekly='");
        sb.append(this.isFromCreatorWeekly);
        sb.append(", shootPreviousPage='");
        sb.append(this.mShootPreviousPage);
        sb.append('\'');
        sb.append(", imEntrance='");
        sb.append(this.imEntrance);
        sb.append('\'');
        sb.append(", isSyncToDaily'");
        sb.append(this.isSyncToDaily);
        sb.append('\'');
        sb.append(", aiUploadEntrance=");
        sb.append(this.aiUploadEntrance);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC718640S0t
    public boolean enableSinglePhotoWYSWYG() {
        return VideoPublishEditModelExtKt.LJIIJ(this);
    }

    public String formatCameraLensInfo() {
        return C517501tC.LIZ(this.cameraLensInfo);
    }

    public long getCanvasCutSuggestTime() {
        return C542420L8z.LIZ() * 1000;
    }

    public String getNLEModelString() {
        return getNleData();
    }

    @Override // X.InterfaceC718640S0t
    public FilterModel getPresenterFilterModel() {
        return this.b.dataSnapshot();
    }

    @Override // X.InterfaceC718640S0t
    public MainBusinessContext getPresenterMainBusinessContext() {
        return getMainBusinessContext();
    }

    @Override // X.InterfaceC718640S0t
    public int getPresenterVideoEditorType() {
        return getVideoEditorType();
    }

    public Float getPreviewStartTime() {
        return Float.valueOf(this.previewStartTime);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public int getPrivateType() {
        return isPrivate();
    }

    public String getQuickShareOriginAwemeId() {
        String str = this.quickShareOriginAwemeId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getQuickShareToStoryBGEndColor() {
        String str = this.quickShareToStoryBGEndColor;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getQuickShareToStoryBGStartColor() {
        String str = this.quickShareToStoryBGStartColor;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC701430RWo
    public EditReportModel getRapidEditReportModel() {
        return getEditReportModel();
    }

    public int getRecordOutputSizeDowngradeType() {
        return RecordVideoSizeManager.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean getRestoreThroughDraft() {
        if (this.mRestoreType == 1) {
            return true;
        }
        return false;
    }

    public ArrayList<C739410Ssi> getStickerMention() {
        return LJFF(this.mStickerMentions);
    }

    public C0SCY getStickerUIConfigFactory() {
        return new C0SCZ();
    }

    public String getStickers() {
        return VideoPublishEditModelExt.LJIILLIIL(this.mStickerID);
    }

    public float getVideoCoverStartTimeInSeconds() {
        return getVideoCoverStartTimeInMilliseconds() / 1000.0f;
    }

    public boolean hasAudioEffect() {
        if (this.veAudioEffectParam != null) {
            return true;
        }
        return false;
    }

    public boolean isCanvas() {
        if (this.canvasVideoData != null) {
            return true;
        }
        return false;
    }

    public boolean isCanvasVideo() {
        return isSocialExpressPublishVideo();
    }

    public boolean isCommentReplyOrVideoReply() {
        return CommentUtils.LIZIZ(this.commentVideoModel);
    }

    public boolean isMultiSegmentProp() {
        if (this.multiSegmentPropClipsInfo != null) {
            return true;
        }
        return false;
    }

    public boolean isMultiVideoEdit() {
        return supportCutVideo();
    }

    public int isMusic() {
        if (this.mMusicPath == null) {
            return 0;
        }
        return 1;
    }

    public boolean isOriginTextMode() {
        if (this.originTextModel != null) {
            return true;
        }
        return false;
    }

    public boolean isSocialExpressUploadFrame() {
        return isSocialExpressPublishVideo();
    }

    public String legacyWorkDir() {
        return uniqueVideoSessionDir(C1FEY.LIZJ);
    }

    public boolean publishFromLive() {
        if (this.livePublishModel != null) {
            return true;
        }
        return false;
    }

    public boolean canvasSupportSubtitle() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null) {
            return true;
        }
        return false;
    }

    public void clearChapter() {
        getDraftChapter().getChapterDetails().clear();
    }

    public void clearNleCoverDraftModel() {
        getPublishModel().setNleCoverEditDraftModel(null);
    }

    public boolean clipSupportCut() {
        return getEditImportModel().getClipSupportCut();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public int commentSettings() {
        return getEditPermissionModel().getCommentSetting();
    }

    public String downloadType() {
        return getEditPermissionModel().getDownloadType();
    }

    public boolean duetFilesExist() {
        return getEditDuetModel().duetFilesExist();
    }

    public boolean enableMusicSyncMode() {
        return getEditImportModel().getEnableMusicSyncMode();
    }

    public CreationParamsConfig generateOrGetCreationParamsConfig() {
        if (this.mCreationParamsConfig == null) {
            this.mCreationParamsConfig = new CreationParamsConfig();
        }
        return this.mCreationParamsConfig;
    }

    public AdvanceEditorModel getAdvanceEditorModel() {
        if (this.advanceEditorModel == null) {
            this.advanceEditorModel = new AdvanceEditorModel();
        }
        return this.advanceEditorModel;
    }

    public ArrayList<TimeSpeedModelExtension> getAllSegment() {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null) {
            ArrayList<TimeSpeedModelExtension> arrayList = multiEditVideoStatusRecordData.editSegments;
            if (arrayList != null || (arrayList = multiEditVideoStatusRecordData.originalSegments) != null) {
                return arrayList;
            }
            return null;
        }
        return null;
    }

    public AnchorNoteModel getAnchorNoteModel() {
        if (this.anchorNoteModel == null) {
            this.anchorNoteModel = new AnchorNoteModel();
        }
        return this.anchorNoteModel;
    }

    public AudioAlgorithmModel getAudioAlgoModel() {
        if (this.audioAlgoModel == null) {
            this.audioAlgoModel = new AudioAlgorithmModel();
        }
        return this.audioAlgoModel;
    }

    public BeautyModel getBeautyModel() {
        if (this.beautyModel == null) {
            this.beautyModel = new BeautyModel();
        }
        return this.beautyModel;
    }

    public BirthdayBlessMvParam getBirthdayBlessMvParam() {
        MvCreateVideoData mvCreateVideoData;
        if (isMvThemeVideoType() && (mvCreateVideoData = this.mvCreateVideoData) != null) {
            return mvCreateVideoData.birthdayBlessMvParam;
        }
        return null;
    }

    public String getChallengeTaskKey() {
        PublishExternalModel publishExternalModel = this.publishExternalModel;
        if (publishExternalModel != null) {
            return publishExternalModel.getChallengeTaskKey();
        }
        return "";
    }

    public List<AVChallenge> getChallenges() {
        return getEditChallengeModel().getChallengeList();
    }

    public MultiEditVideoRecordData getCurMultiEditVideoRecordData() {
        if (!isMultiVideoEdit()) {
            return null;
        }
        return this.multiEditVideoRecordData.curMultiEditVideoRecordData;
    }

    public int getDraftChapterSize() {
        return getDraftChapter().getChapterDetails().size();
    }

    public int getDraftSaveFrom() {
        return getEditReportModel().getDraftSaveFrom();
    }

    public EditBeautifySegmentInfo getEditBeautifySegmentInfo() {
        if (this.editBeautifySegmentInfo == null) {
            this.editBeautifySegmentInfo = new EditBeautifySegmentInfo();
        }
        return this.editBeautifySegmentInfo;
    }

    public EditChallengeModel getEditChallengeModel() {
        if (this.editChallengeModel == null) {
            this.editChallengeModel = new EditChallengeModel();
        }
        return this.editChallengeModel;
    }

    public EditDuetModel getEditDuetModel() {
        if (this.editDuetModel == null) {
            this.editDuetModel = new EditDuetModel();
        }
        return this.editDuetModel;
    }

    public EditGameModel getEditGameModel() {
        if (this.editGameModel == null) {
            this.editGameModel = new EditGameModel();
        }
        return this.editGameModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public EditImportModel getEditImportModel() {
        if (this.editImportModel == null) {
            this.editImportModel = new EditImportModel();
        }
        return this.editImportModel;
    }

    public EditMusicModel getEditMusicModel() {
        if (this.editMusicModel == null) {
            this.editMusicModel = new EditMusicModel();
        }
        return this.editMusicModel;
    }

    public EditPageSlideEffectMobModel getEditPageSlideEffectMobModel() {
        if (this.editPageSlideEffectMobModel == null) {
            this.editPageSlideEffectMobModel = new EditPageSlideEffectMobModel();
        }
        return this.editPageSlideEffectMobModel;
    }

    public EditScanModel getEditScanModel() {
        if (this.editScanModel == null) {
            this.editScanModel = new EditScanModel();
        }
        return this.editScanModel;
    }

    public String getEditStickerIds() {
        InfoStickerModel infoStickerModel = this.infoStickerModel;
        if (infoStickerModel == null) {
            return "";
        }
        return infoStickerModel.getInfoStickerIds();
    }

    public int getEffect() {
        EffectPointModel effectPointModel = this.mTimeEffect;
        if (effectPointModel == null) {
            return 0;
        }
        return Integer.parseInt(effectPointModel.getKey());
    }

    public int getFilterIndex() {
        return getFilterModel().getFilter();
    }

    public String getFirstImagePath() {
        return getPublishModel().getFirstImagePath();
    }

    public InteractStickerStruct getFlashMobStruct() {
        return getEditReportModel().getFlashMobStruct();
    }

    public InteractStickerStruct getHashtagStruct() {
        return getEditReportModel().getHashtagStruct();
    }

    public int getImportVideoCount() {
        ArrayList<ImportVideoInfo> arrayList = this.importInfoList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public long getMultiEditVideoStartTime() {
        if (!isMultiVideoEdit()) {
            return 0L;
        }
        return getCurMultiEditVideoRecordData().startTime;
    }

    public int getOriginal() {
        return getEditContextModel().getOriginal();
    }

    public AVMusic getOriginalRecordMusic() {
        if (!isMultiVideoEdit()) {
            return null;
        }
        return this.multiEditVideoRecordData.recordMusic;
    }

    public int getRecordBgmDelay() {
        return getAudioAlgoModel().getRecordBgmDelay();
    }

    public AVChallenge getRecordChallenge() {
        return getEditChallengeModel().getChallengeFromChallengePage();
    }

    public SaveLocalModel getSaveLocalModel() {
        if (this.saveLocalModel == null) {
            this.saveLocalModel = new SaveLocalModel();
        }
        return this.saveLocalModel;
    }

    public SlideGenericTemplateModel getSlideGenericTemplateModel() {
        if (this.slideGenericTemplateModel == null) {
            this.slideGenericTemplateModel = new SlideGenericTemplateModel();
        }
        return this.slideGenericTemplateModel;
    }

    public SlideImageTemplateModel getSlideImageTemplateModel() {
        if (this.slideImageTemplateModel == null) {
            this.slideImageTemplateModel = new SlideImageTemplateModel();
        }
        return this.slideImageTemplateModel;
    }

    public Map<String, String> getSmartVideoExtra() {
        return getSmartVideoModel().getSvExtra();
    }

    public int getSmartVideoType() {
        return getSmartVideoModel().getSmartVideoType();
    }

    public int getSpecialPoints() {
        EffectPointModel effectPointModel = this.mTimeEffect;
        if (effectPointModel == null) {
            return 0;
        }
        return effectPointModel.getEndPoint();
    }

    public StaticImageVideoContext getStaticImageVideoContext() {
        return getEditImportModel().getStaticImageVideoContext();
    }

    public StickerChallenge getStickerChallenge() {
        return getEditChallengeModel().getStickerChallenge();
    }

    public List<TextExtraStruct> getStructList() {
        return getPublishModel().getTextExtra();
    }

    public int getTimeEffectStartPoint() {
        EffectPointModel effectPointModel = this.mTimeEffect;
        if (effectPointModel == null) {
            return 0;
        }
        return effectPointModel.getStartPoint();
    }

    public TranscodingModel getTranscodingModel() {
        if (this.transcodingModel == null) {
            this.transcodingModel = new TranscodingModel();
        }
        return this.transcodingModel;
    }

    public String getVideoCoverPath() {
        return getPublishModel().getCoverImagePath();
    }

    public boolean hasEditOldEffect() {
        if (this.mTimeEffect == null && Lists.isEmpty(this.mEffectList)) {
            return false;
        }
        return true;
    }

    public boolean hasInfoStickers() {
        InfoStickerModel infoStickerModel = this.infoStickerModel;
        if (infoStickerModel != null && Lists.notEmpty(infoStickerModel.stickers)) {
            return true;
        }
        return false;
    }

    public boolean hasLegalChapter() {
        return !getDraftChapter().getChapterDetails().isEmpty();
    }

    public boolean hasOriginalSound() {
        if (getWavFile() != null) {
            return true;
        }
        return false;
    }

    public boolean hasRetake() {
        if (!isMultiVideoEdit()) {
            return false;
        }
        return this.multiEditVideoRecordData.curMultiEditVideoRecordData.hasRetake;
    }

    public boolean hasSubtitle() {
        InfoStickerModel infoStickerModel = this.infoStickerModel;
        if (infoStickerModel != null) {
            return infoStickerModel.hasSubtitle();
        }
        return false;
    }

    public boolean isAIGCCreation() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.editPageSlideEffectMobModel;
        if (editPageSlideEffectMobModel != null && editPageSlideEffectMobModel.isAICreationProp()) {
            return true;
        }
        return false;
    }

    public boolean isBirthdayBlessMv() {
        if (getBirthdayBlessMvParam() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC718640S0t
    public boolean isCanvasMode() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null) {
            return true;
        }
        return false;
    }

    public boolean isCutSameVideoType() {
        if (getCutSameEditData() != null) {
            return true;
        }
        return false;
    }

    public boolean isDuet() {
        EditDuetModel editDuetModel = this.editDuetModel;
        if (editDuetModel != null && editDuetModel.isDuet()) {
            return true;
        }
        return false;
    }

    public boolean isDuetSing() {
        EditDuetModel editDuetModel = this.editDuetModel;
        if (editDuetModel != null && editDuetModel.isDuetSing()) {
            return true;
        }
        return false;
    }

    public boolean isDyliteDiaryVideo() {
        return "diary_lite".equals(getEditReportModel().getShootWay());
    }

    @Override // X.InterfaceC718640S0t
    public boolean isEnableOptimizedRatioMask() {
        if (getEditContextModel().getEnableOptimizedRatioMask() == 1) {
            return true;
        }
        return false;
    }

    public boolean isFastImport() {
        return getEditImportModel().isFastImport();
    }

    public boolean isFromCloudAlbum() {
        return "cloud_album".equals(getEditReportModel().getShootWay());
    }

    public boolean isFromCrash() {
        if (this.publishStage == 50) {
            return true;
        }
        return false;
    }

    public boolean isGreenScreen() {
        if (getEditContextModel().getShootMode() == 13) {
            return true;
        }
        return false;
    }

    public boolean isImageDuet() {
        EditDuetModel editDuetModel = this.editDuetModel;
        if (editDuetModel != null && editDuetModel.isImageDuet()) {
            return true;
        }
        return false;
    }

    public boolean isImportHasSound() {
        if (VEUtils.checkAudioFile(videoPath()) == 0) {
            return true;
        }
        return false;
    }

    public boolean isLongLiveVideo() {
        if (this.duration.longValue() >= 61) {
            return true;
        }
        return false;
    }

    public boolean isMediaFromGallery() {
        return TextUtils.equals(getEditReportModel().getContentSource(), "upload");
    }

    public boolean isMetaDataUpload() {
        return isMetaDataUpload(getDescriptionByUpload());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean isMomentVideo() {
        return "close_friends_moment".equals(getEditReportModel().getShootWay());
    }

    public boolean isNormalMvThemeVideoType() {
        if (this.mvCreateVideoData != null && getVideoEditorType() == 2) {
            return true;
        }
        return false;
    }

    public boolean isQuickSaveDraft() {
        if (this.quickSaveType == 2) {
            return true;
        }
        return false;
    }

    public boolean isQuickSaveDraftFromBegForStay() {
        if (this.quickSaveType == 4) {
            return true;
        }
        return false;
    }

    public boolean isQuickSaveLocal() {
        int i = this.quickSaveType;
        if (i == 1 || i == 8 || i == 6) {
            return true;
        }
        return false;
    }

    public boolean isQuickSavePrivate() {
        if (this.quickSaveType == 3) {
            return true;
        }
        return false;
    }

    public boolean isRapidRedPacketVideo() {
        RapidRedPacketModel rapidRedPacketModel = this.redPackGameModel;
        if (rapidRedPacketModel != null && rapidRedPacketModel.isRedPack()) {
            return true;
        }
        return false;
    }

    public boolean isRealDraft() {
        if (fromDraft() && !isFromCrash()) {
            return true;
        }
        return false;
    }

    public boolean isSelfLive() {
        LiveModel liveModel = this.livePublishModel;
        if (liveModel != null && liveModel.getSelfVideo()) {
            return true;
        }
        return false;
    }

    public boolean isShootPhoto() {
        if (getEditContextModel().getOriginal() == 1) {
            return true;
        }
        return false;
    }

    public boolean isSignatureStory() {
        if (getSocialData().getExtraSocialExpressType() == 3) {
            return true;
        }
        return false;
    }

    public boolean isSimpleRedPacketVideo() {
        RedPacketInfo redPacketInfo = this.redPacketInfo;
        if (redPacketInfo != null && redPacketInfo.isSimpleRp()) {
            return true;
        }
        return false;
    }

    public boolean isSmartMovieType() {
        if (this.videoEditorType == 15) {
            return true;
        }
        return false;
    }

    public boolean isSmartVideoType() {
        return !TextUtils.isEmpty(getSmartVideoModel().getSvSelectedTemplate());
    }

    public boolean isStaticImageVideo() {
        if (getStaticImageVideoContext() != null) {
            return true;
        }
        return false;
    }

    public boolean isStickPointMode() {
        return getEditImportModel().isStickPointMode();
    }

    public boolean isTravelStory() {
        if (getSocialData().getExtraSocialExpressType() == 8) {
            return true;
        }
        return false;
    }

    public boolean isUploadVideo() {
        if (getEditContextModel().getOriginal() == 0) {
            return true;
        }
        return false;
    }

    public boolean isUseMultiEdit() {
        if (!isMultiVideoEdit()) {
            return false;
        }
        return this.multiEditVideoRecordData.isUseMultiEdit;
    }

    public boolean isVideoImageMixFastImport() {
        return getEditImportModel().isVideoImageMixFastImport();
    }

    public boolean isVideoReply() {
        CommentVideoModel commentVideoModel = this.commentVideoModel;
        if (commentVideoModel != null && commentVideoModel.isVideoReply()) {
            return true;
        }
        return false;
    }

    public boolean publishFromLiveHighLight() {
        LiveModel liveModel = this.livePublishModel;
        if (liveModel != null && C748290TGu.LIZJ(liveModel)) {
            return true;
        }
        return false;
    }

    public boolean publishFromLiveScreenCapture() {
        LiveModel liveModel = this.livePublishModel;
        if (liveModel != null && C748290TGu.LJ(liveModel)) {
            return true;
        }
        return false;
    }

    public boolean publishLiveDuet() {
        LiveModel liveModel = this.livePublishModel;
        if (liveModel != null && C748290TGu.LIZLLL(liveModel)) {
            return true;
        }
        return false;
    }

    public void setUseMultiEdit() {
        if (!isMultiVideoEdit()) {
            return;
        }
        this.multiEditVideoRecordData.isUseMultiEdit = true;
    }

    public String audioPath() {
        if (getPreviewInfo() == null) {
            return null;
        }
        return getPreviewInfo().getVideoList().get(0).getAudioPath();
    }

    public boolean canReStickDraft() {
        if (getEditImportModel().getEnableDraftReSync() && supportReStickDraft()) {
            return true;
        }
        return false;
    }

    public boolean canvasCanExceedMaxCutTime() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getCanExceedMaxCutTime()) {
            return true;
        }
        return false;
    }

    public boolean canvasSupportCut() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getSupportCut()) {
            boolean z = C0L90.LIZ;
            if (C0L90.LIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public VideoPublishEditModel m969clone() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeValue(this);
        parcelObtain.setDataPosition(0);
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) parcelObtain.readValue(VideoPublishEditModel.class.getClassLoader());
        parcelObtain.recycle();
        videoPublishEditModel.LIZ();
        return videoPublishEditModel;
    }

    public ExtractFramesModel cloneExtractFramesModel() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeValue(this.extractFramesModel);
        parcelObtain.setDataPosition(0);
        ExtractFramesModel extractFramesModel = (ExtractFramesModel) parcelObtain.readValue(ExtractFramesModel.class.getClassLoader());
        parcelObtain.recycle();
        return extractFramesModel;
    }

    public boolean enableMusic() {
        if (!isFastImport() && !clipSupportCut() && !hasOriginalSound() && !isCutSameVideoType()) {
            return true;
        }
        return false;
    }

    public String getAutoEnhanceTypeMob() {
        if (this.autoEnhanceOn) {
            int i = this.autoEnhanceType;
            switch (i) {
                case 20001:
                case 20002:
                case 20003:
                case 20004:
                    return String.valueOf(i);
                default:
                    return "20000";
            }
        }
        return "0";
    }

    public String getContactAudioPathAsKey() {
        if (isMultiVideoEdit()) {
            String str = this.multiEditVideoRecordData.curMultiEditVideoRecordData.concatAudio;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return audioPath();
    }

    public String getContactVideoPathAsKey() {
        MultiEditVideoRecordData multiEditVideoRecordData;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null && (multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData) != null) {
            String str = multiEditVideoRecordData.concatVideo;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return videoPath();
    }

    public CoverPublishModel getCoverPublishModel() {
        if (getPublishModel().getCoverPublishModel() == null) {
            getPublishModel().setCoverPublishModel(new CoverPublishModel());
        }
        return getPublishModel().getCoverPublishModel();
    }

    public Chapter getDraftChapter() {
        if (getPublishModel().getChapter() == null) {
            getPublishModel().setChapter(new Chapter());
        }
        return getPublishModel().getChapter();
    }

    public int getDraftType() {
        if (getEditContextModel().getDraftType() == -1) {
            getEditContextModel().setDraftType(LIZ());
        }
        return getEditContextModel().getDraftType();
    }

    public String getEffectFieldInEditType() {
        ArrayList<TimeSpeedModelExtension> finalVideoList = getFinalVideoList();
        if (CollectionUtils.isEmpty(finalVideoList)) {
            return "";
        }
        return TCEffectKt.LIZIZ(finalVideoList);
    }

    public String getEffectFieldInPublishType() {
        ArrayList<TimeSpeedModelExtension> finalVideoList = getFinalVideoList();
        if (CollectionUtils.isEmpty(finalVideoList)) {
            return "";
        }
        return TCEffectKt.LIZJ(finalVideoList);
    }

    public ArrayList<TimeSpeedModelExtension> getFinalVideoList() {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null && Lists.notEmpty(multiEditVideoStatusRecordData.editCutSegments)) {
            return this.multiEditVideoRecordData.editCutSegments;
        }
        return ShortVideoContext.LJLLL(this.mVideoSegmentsDesc);
    }

    public int getIsUseFilter() {
        if (getFilterModel() != null && getFilterModel().getFilter() != 0) {
            this.isUseFilter = 1;
        } else {
            this.isUseFilter = 0;
        }
        return this.isUseFilter;
    }

    public String getLocalFinalPath() {
        if (getPublishModel().getSaveModel() == null) {
            return null;
        }
        return getPublishModel().getSaveModel().getLocalFinalPath();
    }

    public String getLocalTempPath() {
        if (getPublishModel().getSaveModel() == null) {
            return null;
        }
        return getPublishModel().getSaveModel().getLocalTempPath();
    }

    public String getLvFunctionByUpload() {
        if (Lists.notEmpty(this.importInfoList)) {
            return this.importInfoList.get(0).getLvFunction();
        }
        return "";
    }

    public String getLvPreviousByUpload() {
        if (Lists.notEmpty(this.importInfoList)) {
            return this.importInfoList.get(0).getLvPrevious();
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public String getMainBusinessData() {
        MainBusinessContext mainBusinessContext;
        if (C709150Rl0.LIZ) {
            String mainBusinessData = super.getMainBusinessData();
            if (mainBusinessData == null && (mainBusinessContext = this.d) != null) {
                String json = GsonProtectorUtils.toJson(this.c, mainBusinessContext);
                super.setMainBusinessData(json);
                return json;
            }
            return mainBusinessData;
        }
        return super.getMainBusinessData();
    }

    public String getMusicIdByUpload() {
        if (Lists.notEmpty(this.importInfoList)) {
            return this.importInfoList.get(0).getMusicId();
        }
        return "";
    }

    public NleCoverEditDraftModel getNleCoverEditDraftModel() {
        if (getPublishModel().getNleCoverEditDraftModel() == null) {
            getPublishModel().setNleCoverEditDraftModel(new NleCoverEditDraftModel());
        }
        return getPublishModel().getNleCoverEditDraftModel();
    }

    public String getNleData() {
        if (this.nleDataSessionReference == null) {
            C749790TMo.LIZ(this);
        }
        if (TextUtils.isEmpty(this.nleDataSessionReference.getNleData())) {
            return "";
        }
        return this.nleDataSessionReference.getNleData();
    }

    @Override // X.InterfaceC718640S0t
    public Pair<Integer, Integer> getOriginSize() {
        return new Pair<>(Integer.valueOf(videoWidth()), Integer.valueOf(videoHeight()));
    }

    @Override // X.InterfaceC718640S0t
    public Pair<Integer, Integer> getOutputSize() {
        return new Pair<>(Integer.valueOf(getTranscodingModel().getOutputWidth()), Integer.valueOf(getTranscodingModel().getOutputHeight()));
    }

    public ArrayList<C739410Ssi> getPublishTitleMention() {
        ArrayList<C739410Ssi> arrayListLJFF = LJFF(this.mStickerMentions);
        ArrayList<C739410Ssi> propMentionForPublishTitle = getPropMentionForPublishTitle();
        if (propMentionForPublishTitle != null && arrayListLJFF != null) {
            arrayListLJFF.addAll(propMentionForPublishTitle);
        }
        return arrayListLJFF;
    }

    @Override // X.InterfaceC718640S0t
    public Pair<Integer, Integer> getSingleImageSize() {
        C501980Jfd c501980JfdLIZIZ = C542530L9k.LIZIZ(C2268221DjV.LIZIZ(), this);
        return TuplesKt.to(Integer.valueOf(c501980JfdLIZIZ.LIZ), Integer.valueOf(c501980JfdLIZIZ.LIZIZ));
    }

    public String getUploadProductName() {
        JSONObject jSONObjectLIZIZ;
        String descriptionByUpload = getDescriptionByUpload();
        if (TextUtils.isEmpty(descriptionByUpload) || (jSONObjectLIZIZ = LIZIZ(descriptionByUpload)) == null) {
            return "";
        }
        return jSONObjectLIZIZ.optString("product");
    }

    public String getValidVideoCoverPath() {
        if (FileUtils.LIZJ(getVideoCoverPath())) {
            return getVideoCoverPath();
        }
        return null;
    }

    public float getVideoCoverStartTimeInternal() {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getVideoCoverStartTimeInternal ");
        sb.append(this.mVideoCoverStartTm);
        C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb));
        return this.mVideoCoverStartTm;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public int getVideoLength() {
        if (getPreviewInfo() == null) {
            return 0;
        }
        return getPreviewInfo().getPreviewVideoLength();
    }

    public String getVideoResolution() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(videoWidth());
        sb.append("*");
        sb.append(videoHeight());
        return StringBuilderCache.release(sb);
    }

    public String getWavFile() {
        if (audioPath() == null || !new File(audioPath()).exists()) {
            return null;
        }
        return audioPath();
    }

    public boolean hasAddEditPageEffect() {
        if (!StringUtils.isEmpty(getEditPageSlideEffectMobModel().getEffectListString()) || getSlideGenericTemplateModel().getUseGenericTemplate()) {
            return true;
        }
        return false;
    }

    public boolean hasCanvasSupportSubtitleEntrance() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && isSocialExpressPublishVideo()) {
            return true;
        }
        return false;
    }

    public boolean hasFlashMobReadAudio() {
        if (getFlashMobStruct() != null && getFlashMobStruct().flashMobInfo != null && !TextUtils.isEmpty(getFlashMobStruct().flashMobInfo.speakId)) {
            return true;
        }
        return false;
    }

    public boolean isAIGCCustomizedProp() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.editPageSlideEffectMobModel;
        if (editPageSlideEffectMobModel != null && editPageSlideEffectMobModel.isAICreationProp() && !TextUtils.isEmpty(this.editPageSlideEffectMobModel.getCustomizedPropPath())) {
            return true;
        }
        return false;
    }

    public boolean isAIGCExportProp() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.editPageSlideEffectMobModel;
        if (editPageSlideEffectMobModel != null && editPageSlideEffectMobModel.isAICreationProp() && !CollectionUtils.isEmpty(this.editPageSlideEffectMobModel.getCustomizedKeywords())) {
            return true;
        }
        return false;
    }

    public boolean isAllowClearMusic() {
        if (!getEditContextModel().isPhotoMvMode() && isMvThemeVideoType()) {
            return false;
        }
        return true;
    }

    public boolean isAvatarStory() {
        if ((getStaticImageVideoContext() != null && getStaticImageVideoContext().isFromAvatarChanging()) || getSocialData().getExtraSocialExpressType() == 1) {
            return true;
        }
        return false;
    }

    public boolean isBackgroundStory() {
        if (getStaticImageVideoContext() == null || !getStaticImageVideoContext().isFromBackgroundChanging()) {
            if (this.categoryDa == 6 && this.canvasVideoData != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean isCanvasShareAvatar() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getSocialExpressType() == 1) {
            return true;
        }
        return false;
    }

    public boolean isCircleTextVideo() {
        NearbyModel nearbyModel = this.nearbyModel;
        if (nearbyModel != null && nearbyModel.getDouyinCirclePublishType() != null && this.nearbyModel.getDouyinCirclePublishType().intValue() == 1) {
            return true;
        }
        return false;
    }

    public boolean isCommentReply() {
        if (CommentUtils.LIZIZ(this.commentVideoModel) && this.commentVideoModel.isCommentType()) {
            return true;
        }
        return false;
    }

    public boolean isDuetUploadPicture() {
        EditDuetModel editDuetModel = this.editDuetModel;
        if (editDuetModel != null && editDuetModel.isDuetUpload() && this.editDuetModel.getDuetUploadType() == 1) {
            return true;
        }
        return false;
    }

    public boolean isDuetUploadVideo() {
        EditDuetModel editDuetModel = this.editDuetModel;
        if (editDuetModel != null && editDuetModel.isDuetUpload() && this.editDuetModel.getDuetUploadType() == 2) {
            return true;
        }
        return false;
    }

    public boolean isDyliteTaskVideo() {
        if (!isRapidRedPacketVideo()) {
            PublishExternalModel publishExternalModel = this.publishExternalModel;
            if (publishExternalModel != null && "publish_challenge_page".equals(publishExternalModel.getChallengeTaskKey())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean isFastShoot() {
        if (getEditContextModel().getShootMode() != 15 && !this.isSimpleShootMode) {
            return false;
        }
        return true;
    }

    public boolean isKtvMode() {
        if (getEditContextModel().getDraftType() == 1032 && this.ktvRecordParam != null) {
            return true;
        }
        return false;
    }

    public boolean isKtvMvMode() {
        if (isKtvMode() && this.ktvRecordParam.getRecordMode() == 1) {
            return true;
        }
        return false;
    }

    public boolean isLongVideo() {
        VideoFileInfo videoFileInfoLIZ;
        if (!FileUtils.LIZJ(this.mOutputFile) || (videoFileInfoLIZ = C0T4B.LIZ(this.mOutputFile)) == null || videoFileInfoLIZ.getDuration() < 61000) {
            return false;
        }
        return true;
    }

    public boolean isMultiVideoEditNoPhoto() {
        if (isMultiVideoEdit() && !getEditImportModel().containsPhoto()) {
            return true;
        }
        return false;
    }

    public boolean isMultiVideoEditWithPhoto() {
        if (isMultiVideoEdit() && getEditImportModel().containsPhoto()) {
            return true;
        }
        return false;
    }

    public boolean isMusicShareToDaily() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getSocialExpressType() == 5) {
            return true;
        }
        return false;
    }

    public boolean isMvThemeVideoType() {
        if (this.mvCreateVideoData != null) {
            if (getVideoEditorType() == 2 || getVideoEditorType() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isNleCoverEditDraft() {
        if (getNleCoverEditDraftModel() != null && C758310Ti6.LIZ(getNleCoverEditDraftModel())) {
            return true;
        }
        return false;
    }

    public int isPrivate() {
        return C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.OLD_ORIGIN_MODEL_GETTER, C0TDB.LJIILIIL(this).LIZ), getEditPermissionModel());
    }

    public boolean isReaction() {
        if (getReactionParams() != null && !TextUtils.isEmpty(getReactionParams().reactionFromId)) {
            return true;
        }
        return false;
    }

    public boolean isRetakeVideo() {
        if (!isMultiVideoEdit()) {
            return false;
        }
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData.restoreMultiEditVideoRecordData == null || !multiEditVideoStatusRecordData.isMultiEditRetake()) {
            return false;
        }
        return true;
    }

    public boolean isReverse() {
        EffectPointModel effectPointModel = this.mTimeEffect;
        if (effectPointModel != null && ProfileManager.VERSION.equals(effectPointModel.getKey())) {
            return true;
        }
        return false;
    }

    public boolean isSaveLocal() {
        if (getPublishModel().getSaveModel() != null && getPublishModel().getSaveModel().isSaveLocal()) {
            return true;
        }
        return false;
    }

    public boolean isSaveLocalWithWaterMark() {
        if (getPublishModel().getSaveModel() != null && C749430TLe.LIZ(getPublishModel().getSaveModel())) {
            return true;
        }
        return false;
    }

    public boolean isSaveLocalWithoutWaterMark() {
        if (getPublishModel().getSaveModel() != null && !getPublishModel().getSaveModel().isWaterMark()) {
            return true;
        }
        return false;
    }

    public boolean isSaveToAlbum() {
        if (getPublishModel().getSaveModel() != null && getPublishModel().getSaveModel().getSaveToAlbum()) {
            return true;
        }
        return false;
    }

    public boolean isSaveToLocalPathInsteadOfAlbum() {
        if (getPublishModel().getSaveModel() != null && getPublishModel().getSaveModel().getSavePrivatePath()) {
            return true;
        }
        return false;
    }

    public boolean isShootModeCombine() {
        int shootMode = getEditContextModel().getShootMode();
        if (shootMode != 10 && shootMode != 11 && shootMode != 14) {
            return false;
        }
        return true;
    }

    public boolean isSocialExpressStory() {
        if (getSocialData().getExtraSocialExpressType() <= 0 && !isAvatarStory() && !isBackgroundStory() && !isCanvasVideo()) {
            return false;
        }
        return true;
    }

    public boolean isStickPointFromCanvas() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getSocialExpressType() == 10) {
            return true;
        }
        return false;
    }

    public boolean isStoryBoomMode() {
        if (getEditContextModel().getShootMode() == 6 && this.storyBoomModel != null) {
            return true;
        }
        return false;
    }

    public boolean isThemeRecordMode() {
        DyLiteParams dyLiteParams = this.dyliteParamsImpl;
        if (dyLiteParams != null && dyLiteParams.isThemeRecord() != null) {
            return this.dyliteParamsImpl.isThemeRecord().booleanValue();
        }
        return false;
    }

    public boolean isUploadSmartVideo() {
        if (isSmartVideoType() && getSmartVideoType() == 2) {
            return true;
        }
        return false;
    }

    public boolean isUseTimeReverseEffect() {
        EffectPointModel effectPointModel = this.mTimeEffect;
        if (effectPointModel != null && effectPointModel.getKey().equals(ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public boolean isVideoSelfStory() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getSocialExpressType() == 6) {
            return true;
        }
        return false;
    }

    public boolean musicSyncMode() {
        Boolean boolValueOf = Boolean.valueOf(getEditImportModel().getMusicSyncMode());
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean notUseCanvasSize() {
        if (videoWidth() > videoHeight() && !getCoverPublishModel().getNeedExpandCompiledSize()) {
            return true;
        }
        return false;
    }

    public boolean publishFromLiveCommerceHighLight() {
        LiveModel liveModel = this.livePublishModel;
        if (liveModel != null && C748290TGu.LIZJ(liveModel) && !TextUtils.isEmpty(this.livePublishModel.getPromotionId())) {
            return true;
        }
        return false;
    }

    public boolean publishInCommentPanel() {
        CommentVideoModel commentVideoModel = this.commentVideoModel;
        if (commentVideoModel != null && commentVideoModel.getPublishInCommentPanel() && !fromDraft()) {
            return true;
        }
        return false;
    }

    public String reverseVideoPath() {
        if (getPreviewInfo() == null) {
            return null;
        }
        return getPreviewInfo().reverseVideo();
    }

    public int segmentCounts() {
        if (getPreviewInfo() == null) {
            return 0;
        }
        return getPreviewInfo().getVideoList().size();
    }

    public boolean shareToDailySupportGesture() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getCanvasGesture().getEnableGesture()) {
            return true;
        }
        return false;
    }

    public boolean shareToDailySupportStreamEdit() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getStreamEdit()) {
            return true;
        }
        return false;
    }

    public boolean supportCutVideo() {
        boolean z = !isMvThemeVideoType();
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null) {
            multiEditVideoStatusRecordData.isSupportMultiEdit = z;
        }
        if (z && multiEditVideoStatusRecordData != null && multiEditVideoStatusRecordData.curMultiEditVideoRecordData != null) {
            return true;
        }
        return false;
    }

    public String videoPath() {
        if (getPreviewInfo() == null) {
            return "";
        }
        return getPreviewInfo().getVideoList().get(0).getVideoPath();
    }

    public String workDir() {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(getEditContextModel().getCreationId(), DraftResourceType.ROOT);
    }

    public boolean disableCanvasGesture() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if ((canvasVideoData == null || canvasVideoData.getExtra() == null || this.canvasVideoData.getExtra().getCanvasGesture() == null || this.canvasVideoData.getExtra().getCanvasGesture().getEnableGesture()) && !isBackgroundStory()) {
            return false;
        }
        return true;
    }

    public boolean editDefaultPropId() {
        if (isMediaFromGallery() && !isUploadSmartVideo() && getEditInsertPropParam() != null && getStickers().contains(getEditInsertPropParam().getPropId())) {
            return true;
        }
        return false;
    }

    public int editInfoStickerCount() {
        int i = 0;
        if (isImageEditMode()) {
            return 0;
        }
        for (StickerItemModel stickerItemModel : VideoPublishEditModelExtKt.LJZI(this)) {
            if (!stickerItemModel.isTextSticker() && !stickerItemModel.isTextTemplateSticker() && stickerItemModel.hasEditTime) {
                i++;
            }
        }
        return i;
    }

    public int editTextStickerCount() {
        int i = 0;
        if (isImageEditMode()) {
            return 0;
        }
        for (StickerItemModel stickerItemModel : VideoPublishEditModelExtKt.LJZI(this)) {
            if (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker()) {
                if (stickerItemModel.hasEditTime) {
                    i++;
                }
            }
        }
        return i;
    }

    public boolean enableLyricSticker() {
        if (!isStickPointMode() && !isReaction() && !isDuet() && !isKtvMode() && !TextUtils.equals(getEditReportModel().getShootWay(), "im_story") && !VideoPublishEditModelExt.LJJIIZI(this) && !isCanvasVideo()) {
            return true;
        }
        return false;
    }

    public BeautifySegmentInfo getBeautifySegmentInfo() {
        BeautifySegmentInfo beautifySegmentInfo = null;
        try {
            BeautifySegmentInfo beautifySegmentInfo2 = this.beautifySegmentInfo;
            if (beautifySegmentInfo2 != null) {
                return beautifySegmentInfo2;
            }
            if (getAllSegment() == null || getAllSegment().size() <= 0) {
                return null;
            }
            beautifySegmentInfo = getAllSegment().get(getAllSegment().size() - 1).getBeautifySegmentInfo();
            return beautifySegmentInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "gbea2segi", "java/lang/Exception", ProfileManager.VERSION);
            return beautifySegmentInfo;
        }
    }

    public ChallengeCenter getChallengeCenter() {
        if (getEditChallengeModel() == null) {
            return new ChallengeCenter();
        }
        if (getEditChallengeModel().getChallengeCenter() == null) {
            getEditChallengeModel().setChallengeCenter(new ChallengeCenter());
        }
        return getEditChallengeModel().getChallengeCenter();
    }

    public String getDescriptionByUpload() {
        if (Lists.notEmpty(this.importInfoList) && !TextUtils.isEmpty(this.importInfoList.get(0).getDescription())) {
            return this.importInfoList.get(0).getDescription();
        }
        return getShareModel().getSourceInfo();
    }

    public String getDiyTypes() {
        if (C676810QZw.LIZ(this.mCustomizedPropInfo)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.mCustomizedPropInfo.size(); i++) {
            CustomizedPropInfo customizedPropInfo = this.mCustomizedPropInfo.get(i);
            if (customizedPropInfo != null) {
                if (i != 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(customizedPropInfo.getDiyType());
            }
        }
        return sb.toString();
    }

    public String getEffectUGCID() {
        ArrayList<TimeSpeedModelExtension> allSegment = getAllSegment();
        if (allSegment != null) {
            Iterator<TimeSpeedModelExtension> it = allSegment.iterator();
            while (it.hasNext()) {
                StickerInfo stickerInfo = it.next().getStickerInfo();
                if (stickerInfo != null) {
                    String effectUGCId = stickerInfo.getEffectUGCId();
                    if (!TextUtils.isEmpty(effectUGCId)) {
                        return effectUGCId;
                    }
                }
            }
        }
        return "";
    }

    public String getPropSearchParams() {
        String propSearchParams;
        ArrayList<TimeSpeedModelExtension> allSegment = getAllSegment();
        if (allSegment != null) {
            Iterator<TimeSpeedModelExtension> it = allSegment.iterator();
            while (it.hasNext()) {
                StickerInfo stickerInfo = it.next().getStickerInfo();
                if (stickerInfo != null && (propSearchParams = stickerInfo.getPropSearchParams()) != null) {
                    return propSearchParams;
                }
            }
            return null;
        }
        return this.mPropSearchParams;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public QuickStoryModel getQuickStoryModel() {
        if (this.quickStoryModel == null) {
            C2268221DjV.LIZ().LJ().LIZ();
            getEditContextModel().getCreationId();
            this.quickStoryModel = new QuickStoryModel(1440, true, null, null, new ArrayList(), null, null, null, null, null, null, null, null);
        }
        return this.quickStoryModel;
    }

    public Integer getShowAnchor() {
        String descriptionByUpload = getDescriptionByUpload();
        if (TextUtils.isEmpty(descriptionByUpload)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(descriptionByUpload);
            if (!jSONObject.has("show_anchor")) {
                return null;
            }
            return Integer.valueOf(jSONObject.optInt("show_anchor"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "gsanc", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public SmartVideoModelSessionReference getSmartVideoModel() {
        if (this.a == null) {
            if (TextUtils.isEmpty(getEditContextModel().getCreationId())) {
                getEditContextModel().setCreationId(UUID.randomUUID().toString());
            }
            getEditContextModel().getCreationId();
            if (getSmartVideoModelReference() == null) {
                setSmartVideoModelReference(new C749770TMm());
            }
        }
        return this.a;
    }

    public TuningData getTuningData() {
        if (isKtvMode()) {
            if (this.ktvRecordParam.getTuningData().getOriginTrack() == null) {
                C2268221DjV.LIZ().LJFF().LIZ(this.ktvRecordParam);
            }
            return this.ktvRecordParam.getTuningData();
        }
        if (isDuetSing()) {
            return this.editDuetModel.getTuningData();
        }
        return null;
    }

    public VideoImageMixFastImportData getVideoImageMixFastImportData() {
        if (getEditImportModel().getVideoImageMixFastImportData() == null) {
            getEditImportModel().setVideoImageMixFastImportData(new VideoImageMixFastImportData(null, 0));
        }
        return getEditImportModel().getVideoImageMixFastImportData();
    }

    public String getVideoSegmentDesc() {
        ArrayList<TimeSpeedModelExtension> arrayList = new ArrayList<>();
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null) {
            if (multiEditVideoStatusRecordData.isMultiEditRetake()) {
                arrayList = this.multiEditVideoRecordData.editSegments;
            } else {
                arrayList = this.multiEditVideoRecordData.originalSegments;
            }
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            return "";
        }
        return C701490RWu.LIZIZ(arrayList);
    }

    public boolean hasEditStickerTime() {
        if (isImageEditMode()) {
            return false;
        }
        Iterator<StickerItemModel> it = VideoPublishEditModelExtKt.LJZI(this).iterator();
        while (it.hasNext()) {
            if (it.next().hasEditTime) {
                return true;
            }
        }
        return false;
    }

    public boolean hasGrootSticker() {
        if (getMainBusinessContext() != null) {
            List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (!CollectionUtils.isEmpty(listLJIIIZ)) {
                Iterator<InteractStickerStruct> it = listLJIIIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().getType() == 14) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean hasImageContainsStickers() {
        ImageAlbumData imageAlbumData = this.imageAlbumData;
        if (imageAlbumData == null) {
            return false;
        }
        Iterator<ImageEditBean> it = imageAlbumData.getImageAlbumItems().iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().hasStickers()) {
                    break;
                }
            } else {
                if (!C676810QZw.LIZ(C0TMS.LJIIJJI(getMainBusinessContext(), 19, InteractTrackPage.TRACK_PAGE_EDIT))) {
                    break;
                }
                return false;
            }
        }
        return true;
    }

    public boolean hasImageStickers() {
        if (!hasInfoStickers()) {
            return false;
        }
        Iterator<StickerItemModel> it = this.infoStickerModel.stickers.iterator();
        while (it.hasNext()) {
            if (it.next().type == 11) {
                return true;
            }
        }
        return false;
    }

    public boolean hasProp() {
        IUploadInfoService iUploadInfoServiceLIZJ;
        String stickers = getStickers();
        if (TextUtils.isEmpty(stickers) || TextUtils.equals(stickers, "0")) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUploadInfoService.class, false);
            if (serviceFromMap != null) {
                iUploadInfoServiceLIZJ = (IUploadInfoService) serviceFromMap;
            } else {
                iUploadInfoServiceLIZJ = UploadInfoServiceImpl.LIZJ();
            }
            if (TextUtils.isEmpty(iUploadInfoServiceLIZJ.LIZIZ(this))) {
                return false;
            }
        }
        return true;
    }

    public boolean hasRecordExchangeRedPacket() {
        if (!"shoot".equals(getEditReportModel().getContentSource())) {
            return false;
        }
        String activityMobJson = getEditReportModel().getActivityMobJson();
        if (TextUtils.isEmpty(activityMobJson)) {
            return false;
        }
        return activityMobJson.contains("exchange_red_packet");
    }

    public boolean hasScanSticker() {
        if (getMainBusinessContext() != null) {
            List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (!CollectionUtils.isEmpty(listLJIIIZ)) {
                Iterator<InteractStickerStruct> it = listLJIIIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().getType() == 21) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean hasText() {
        InfoStickerModel infoStickerModel = this.infoStickerModel;
        if (infoStickerModel != null && !CollectionUtils.isEmpty(infoStickerModel.stickers)) {
            Iterator<StickerItemModel> it = this.infoStickerModel.stickers.iterator();
            while (it.hasNext()) {
                if (it.next().type == 2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasTextSticker() {
        if (hasInfoStickers()) {
            for (StickerItemModel stickerItemModel : this.infoStickerModel.stickers) {
                if (stickerItemModel != null && stickerItemModel.isNormalTextSticker()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public Boolean hasThirdPartyTemplate() {
        boolean z;
        String descriptionByUpload = getDescriptionByUpload();
        if (TextUtils.isEmpty(descriptionByUpload)) {
            return Boolean.FALSE;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(descriptionByUpload);
        if (jSONObjectLIZIZ == null) {
            return Boolean.FALSE;
        }
        String strOptString = jSONObjectLIZIZ.optString("stickerId");
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(strOptString, "0")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isAutoUseProp() {
        ArrayList<TimeSpeedModelExtension> allSegment = getAllSegment();
        if (allSegment != null) {
            Iterator<TimeSpeedModelExtension> it = allSegment.iterator();
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (next.getStickerInfo() != null && next.getStickerInfo().isAutoUseProp().booleanValue()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean isCanvasPhoto() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null) {
            if ((canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getCanvasType() == 0) || this.canvasVideoData.getExtra() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isFromPastMemory() {
        if (!"flashback".equals(getEditReportModel().getEnterFrom()) && !"self_share".equals(getEditReportModel().getShootWay()) && !"flashback_album".equals(getEditReportModel().getShootEnterFrom())) {
            return false;
        }
        return true;
    }

    public boolean isFromShare() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null && this.canvasVideoData.getExtra().getInteractContextV2() != null && this.canvasVideoData.getExtra().getInteractContextV2().getVideoShareInfo() != null) {
            return true;
        }
        return false;
    }

    public boolean isMultiVideoEditFeature() {
        if (isMultiVideoEdit() && !isDuet() && !isReaction() && !getEditContextModel().getContainbackgroundvideo() && this.supportRetake && !isGreenScreen() && !isCutSameVideoType() && !isKtvMode() && !this.isTextMode) {
            return true;
        }
        return false;
    }

    public boolean isMultiVideoEditWithPhotoByCheck() {
        boolean z;
        MultiEditVideoRecordData curMultiEditVideoRecordData = getCurMultiEditVideoRecordData();
        if (curMultiEditVideoRecordData == null) {
            return false;
        }
        Iterator<MultiEditVideoSegmentRecordData> it = curMultiEditVideoRecordData.segmentDataList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().isImgType()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!isMultiVideoEdit() || !z) {
            return false;
        }
        return true;
    }

    public boolean isPreviewInfoValid() {
        boolean z = true;
        if (getPreviewInfo() != null && !getPreviewInfo().getVideoList().isEmpty()) {
            return true;
        }
        if (getPreviewInfo() != null) {
            z = false;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewInfo in VideoPublishEditModel is null, ");
        sb.append(z);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean isPublishDyStar() {
        if (getCommerceModel() != null && getCommerceModel().getMission() != null) {
            return !C745380T5p.LIZ(getCommerceModel().getMission().getId());
        }
        return false;
    }

    public boolean isScanObject() {
        if (TextUtils.isEmpty(getEditScanModel().getScanId())) {
            if (getEditScanModel().getScanCrops() != null && !getEditScanModel().getScanCrops().isEmpty()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean isShootOnFastShootTab() {
        if (!isFromCrash()) {
            if ((getEditContextModel().getShootMode() == 15 && !isUploadVideo()) || getEditContextModel().getShootMode() == 2 || getEditContextModel().getShootMode() == 26) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isSimpleRedPacketHasPaid() {
        if (this.redPacketInfo != null && isSimpleRedPacketVideo()) {
            if (!TextUtils.isEmpty(this.redPacketInfo.getCouponId()) || !TextUtils.isEmpty(this.redPacketInfo.getRedPacketId())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isSingleVideo() {
        if (getPreviewInfo() != null && getPreviewInfo().getVideoList() != null) {
            if (isDuet() || isMvThemeVideoType() || VideoPublishEditModelExtKt.LJJZZI(this) || getPreviewInfo().getVideoList().size() != 1) {
                return false;
            }
            return true;
        }
        C1G59.LJI(C1776250wDM.LIZIZ, "EditPreviewInfo or videoList in VideoPublishEditModel is null");
        return false;
    }

    public boolean isSocialExpressPublishVideo() {
        if (getSocialData().getExtraSocialExpressType() != 6 && getSocialData().getExtraSocialExpressType() != 7 && getSocialData().getExtraSocialExpressType() != 9 && getSocialData().getExtraSocialExpressType() != 10 && getSocialData().getExtraSocialExpressType() != 11) {
            return false;
        }
        return true;
    }

    public boolean isThirdPartProduct() {
        if (!"lv".equals(getUploadProductName()) && !"beautyme".equals(getUploadProductName()) && !"retouch".equals(getUploadProductName())) {
            return false;
        }
        return true;
    }

    public boolean isTimeEffectApply() {
        EffectPointModel effectPointModel = this.mTimeEffect;
        if (effectPointModel == null) {
            return false;
        }
        String key = effectPointModel.getKey();
        if (!TextUtils.equals(ProfileManager.VERSION, key) && !TextUtils.equals("2", key) && !TextUtils.equals("3", key)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean isXGUpdatedUserPublishVideo() {
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser != null && currentUser.LJII() && !isImageEditMode() && !ChargeContentModelExtKt.isPaidToWatchEnabled(getPublishModel().getChargeInfo()) && !getPublishModel().isFromShortCutPublish() && !this.isVertical) {
            return true;
        }
        return false;
    }

    public boolean supportReStickDraft() {
        if (isCutVideoFeature() && getEditImportModel().getFromCut() && getCurMultiEditVideoRecordData().segmentDataList != null && getCurMultiEditVideoRecordData().segmentDataList.size() > 1) {
            return true;
        }
        return false;
    }

    public void copyMultiEditMusicInfo() {
        if (!isMultiVideoEdit()) {
            return;
        }
        getCurMultiEditVideoRecordData().musicPath = this.mMusicPath;
        getCurMultiEditVideoRecordData().musicVolume = this.musicVolume;
        getCurMultiEditVideoRecordData().originVolume = this.voiceVolume;
        getCurMultiEditVideoRecordData().musicTrimIn = this.mMusicStart;
        getCurMultiEditVideoRecordData().isSoundLoop = getEditMusicModel().getEnableMusicLoop();
        getCurMultiEditVideoRecordData().musicDuration = C721060SAb.LIZ(this.multiEditVideoRecordData.recordMusic, this.mMusicPath);
    }

    public List<ScanInteractionStruct> getAnimalOrPlantScanStickers() {
        ScanInteractionStruct scanInteractionStruct;
        ArrayList arrayList = new ArrayList();
        if (getMainBusinessContext() != null) {
            List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (!CollectionUtils.isEmpty(listLJIIIZ)) {
                for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
                    if (interactStickerStruct.getType() == 21 && (scanInteractionStruct = interactStickerStruct.scanInteraction) != null && (TextUtils.equals("animal", scanInteractionStruct.species) || TextUtils.equals("plant", interactStickerStruct.scanInteraction.species))) {
                        arrayList.add(interactStickerStruct.scanInteraction);
                    }
                }
            }
        }
        return arrayList;
    }

    public String getCustomizedPropIds() {
        if (C676810QZw.LIZ(this.mCustomizedPropInfo)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.mCustomizedPropInfo.size(); i++) {
            CustomizedPropInfo customizedPropInfo = this.mCustomizedPropInfo.get(i);
            if (customizedPropInfo != null) {
                if (i != 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                if (customizedPropInfo.getCustomizedPropId() != null) {
                    sb.append(customizedPropInfo.getCustomizedPropId());
                } else if (customizedPropInfo.getTemplatePropId() != null) {
                    sb.append(customizedPropInfo.getTemplatePropId());
                }
            }
        }
        return sb.toString();
    }

    public String getEditEffectList() {
        if (Lists.isEmpty(this.mEffectList)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(this.mEffectList.get(0).getKey());
        for (int i = 1; i < this.mEffectList.size(); i++) {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.mEffectList.get(i).getKey());
        }
        return sb.toString();
    }

    public FilterModelSessionReference getFilterModel() {
        if (this.b == null) {
            if (TextUtils.isEmpty(getEditContextModel().getCreationId())) {
                getEditContextModel().setCreationId(UUID.randomUUID().toString());
            }
            String creationId = getEditContextModel().getCreationId();
            if (getFilterModelReference() == null) {
                Intrinsics.checkNotNull(creationId);
                setFilterModelReference((FilterModelSessionReference) C02ZG.LIZ(creationId, FilterModelSessionReference.class));
            }
            if (getFilterModelReference().getFilterIntensity() == null) {
                getFilterModelReference().setFilterIntensity(Float.valueOf(-1.0f));
            }
        }
        return this.b;
    }

    public MainBusinessContext getMainBusinessContext() {
        if (C709150Rl0.LIZ) {
            MainBusinessContext mainBusinessContext = this.d;
            if (mainBusinessContext != null) {
                return mainBusinessContext;
            }
            String mainBusinessData = super.getMainBusinessData();
            if (mainBusinessData != null) {
                try {
                    this.d = (MainBusinessContext) this.c.fromJson(mainBusinessData, MainBusinessContext.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "gmaibuscon5", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return this.d;
        }
        String mainBusinessData2 = super.getMainBusinessData();
        if (mainBusinessData2 != null) {
            try {
                return (MainBusinessContext) this.c.fromJson(mainBusinessData2, MainBusinessContext.class);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.vid15", "gmaibuscon5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getMetadataSpeed() {
        /*
            r7 = this;
            java.lang.String r0 = r7.videoSpeed
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r0 = r7.videoSpeed
            java.lang.String r5 = ","
            java.lang.String[] r3 = r0.split(r5)
            int r2 = r3.length
            r1 = 0
        L15:
            if (r1 >= r2) goto L62
            r6 = r3[r1]
            r6.getClass()
            int r0 = r6.hashCode()
            switch(r0) {
                case 49: goto L57;
                case 50: goto L4c;
                case 51: goto L41;
                case 52: goto L36;
                case 53: goto L2b;
                default: goto L23;
            }
        L23:
            java.lang.String r0 = r7.videoSpeed
        L25:
            r4.add(r0)
            int r1 = r1 + 1
            goto L15
        L2b:
            java.lang.String r0 = "5"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = "3.0"
            goto L25
        L36:
            java.lang.String r0 = "4"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = "2.0"
            goto L25
        L41:
            java.lang.String r0 = "3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = "1.0"
            goto L25
        L4c:
            java.lang.String r0 = "2"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = "0.5"
            goto L25
        L57:
            java.lang.String r0 = "1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = "0.33"
            goto L25
        L62:
            com.google.common.base.Joiner r0 = com.google.common.base.Joiner.on(r5)
            java.lang.String r0 = r0.join(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel.getMetadataSpeed():java.lang.String");
    }

    public String getMusicOrigin() {
        if (isKtvMode()) {
            return this.ktvRecordParam.getMusicSelectedFrom();
        }
        if (TextUtils.isEmpty(getEditMusicModel().getSelectedFrom())) {
            if (isSmartVideoType() && getSmartVideoType() == 2) {
                if (getSmartVideoModel().getSmartVideoMusicHasChanged()) {
                    return "original";
                }
                return "ai_upload_rec";
            }
            if (isCutSameVideoType()) {
                return "jianying_mv_default";
            }
            if (!TextUtils.isEmpty(this.musicId)) {
                return "other";
            }
            return "original";
        }
        if ("original".equals(getEditMusicModel().getSelectedFrom()) && !TextUtils.isEmpty(this.musicId)) {
            return "other";
        }
        return getEditMusicModel().getSelectedFrom();
    }

    public ArrayList<C739410Ssi> getPropMention() {
        StickerInfo stickerInfo;
        ArrayList<TimeSpeedModelExtension> allSegment = getAllSegment();
        if (allSegment == null || allSegment.isEmpty()) {
            return null;
        }
        ArrayList<C739410Ssi> arrayList = new ArrayList<>();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < allSegment.size(); i3++) {
            TimeSpeedModelExtension timeSpeedModelExtension = allSegment.get(i3);
            if (timeSpeedModelExtension != null && (stickerInfo = timeSpeedModelExtension.getStickerInfo()) != null) {
                int iCalculateRealTime = TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed());
                i += iCalculateRealTime;
                ArrayList arrayListLJFF = LJFF(stickerInfo.getMentionUserInfoList());
                if (arrayListLJFF != null) {
                    for (int i4 = 0; i4 < arrayListLJFF.size(); i4++) {
                        C739410Ssi c739410Ssi = (C739410Ssi) arrayListLJFF.get(i4);
                        if (c739410Ssi != null) {
                            c739410Ssi.LIZLLL += i2;
                            int i5 = c739410Ssi.LJ;
                            if (i5 == 0) {
                                c739410Ssi.LJ = i;
                            } else {
                                c739410Ssi.LJ = i5 + i2;
                            }
                        }
                    }
                    if (!arrayListLJFF.isEmpty()) {
                        arrayList.addAll(arrayListLJFF);
                    }
                }
                i2 += iCalculateRealTime;
            }
        }
        return arrayList;
    }

    public ArrayList<C739410Ssi> getPropMentionForPublishTitle() {
        StickerInfo stickerInfo;
        ArrayList<TimeSpeedModelExtension> allSegment = getAllSegment();
        if (allSegment != null && !allSegment.isEmpty()) {
            ArrayList<C739410Ssi> arrayList = new ArrayList<>();
            for (int i = 0; i < allSegment.size(); i++) {
                TimeSpeedModelExtension timeSpeedModelExtension = allSegment.get(i);
                if (timeSpeedModelExtension != null && (stickerInfo = timeSpeedModelExtension.getStickerInfo()) != null && stickerInfo.getMentionUserInfoList() != null) {
                    Iterator<String> it = stickerInfo.getMentionUserInfoList().iterator();
                    while (it.hasNext()) {
                        C739410Ssi c739410SsiAssembleUser = assembleUser(it.next());
                        if (c739410SsiAssembleUser != null && !arrayList.contains(c739410SsiAssembleUser) && c739410SsiAssembleUser.LJI == 1) {
                            arrayList.add(c739410SsiAssembleUser);
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public String getPropSelectFrom() {
        String propSelectedFrom;
        AIGCStickerModel aIGCStickerModel = this.aigcStickerModel;
        if (aIGCStickerModel != null && (propSelectedFrom = aIGCStickerModel.getPropSelectedFrom()) != null && !TextUtils.isEmpty(propSelectedFrom)) {
            return propSelectedFrom;
        }
        if (editDefaultPropId()) {
            String shootWay = getEditReportModel().getShootWay();
            if (TextUtils.equals(shootWay, "direct_shoot") && !TextUtils.equals(this.plusIconType, "")) {
                return "prop_plus_icon";
            }
            return shootWay;
        }
        if (getEditReportModel() != null && "shoot_button".equals(getEditReportModel().getShootWay())) {
            return "shoot_button";
        }
        return super.getPropSelectFrom();
    }

    public List<String> getTextStickerList() {
        if (!hasInfoStickers()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StickerItemModel stickerItemModel : this.infoStickerModel.stickers) {
            if (stickerItemModel != null && stickerItemModel.isTextSticker()) {
                SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, SimpleTextStickerData.class);
                if (simpleTextStickerData.getTextStrAry() != null) {
                    for (String str : simpleTextStickerData.getTextStrAry()) {
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public List<Integer> getVideoRotateArray() {
        if (getPreviewInfo() == null) {
            return Collections.singletonList(0);
        }
        ArrayList arrayList = new ArrayList();
        for (EditVideoSegment editVideoSegment : getPreviewInfo().getVideoList()) {
            if (editVideoSegment.getVideoCutInfo() != null) {
                arrayList.add(Integer.valueOf(editVideoSegment.getVideoCutInfo().getRotate()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(0);
        }
        return arrayList;
    }

    public boolean hasReadTextAudio() {
        SimpleTextStickerData simpleTextStickerData;
        if (hasInfoStickers()) {
            for (StickerItemModel stickerItemModel : this.infoStickerModel.stickers) {
                if (stickerItemModel != null && stickerItemModel.isTextSticker() && (simpleTextStickerData = (SimpleTextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, SimpleTextStickerData.class)) != null && simpleTextStickerData.getHasReadTextAudio()) {
                    return true;
                }
            }
        }
        if (hasFlashMobReadAudio()) {
            return true;
        }
        return false;
    }

    public boolean hasStaticStickerSetTime() {
        EditPreviewInfo editPreviewInfo = this.previewInfo;
        if (editPreviewInfo != null && !CollectionUtils.isEmpty(editPreviewInfo.getVideoList()) && hasInfoStickers()) {
            Iterator<EditVideoSegment> it = this.previewInfo.getVideoList().iterator();
            int duration = 0;
            while (it.hasNext()) {
                duration = (int) (duration + it.next().getVideoFileInfo().getDuration());
            }
            for (StickerItemModel stickerItemModel : this.infoStickerModel.stickers) {
                if (stickerItemModel != null) {
                    Lazy lazy = StickerItemModelExtensionKt.LIZ;
                    int i = stickerItemModel.type;
                    if (i == 2 || i == 0 || i == 11 || i == 10) {
                        if (stickerItemModel.startTime == 0) {
                            int i2 = stickerItemModel.endTime;
                            if (i2 == -2 || i2 >= duration) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean hasStickers() {
        List<InteractStickerStruct> listLJIIJJI;
        List<InteractStickerStruct> listLJIIJJI2;
        List<InteractStickerStruct> listLJIIJJI3;
        List<InteractStickerStruct> listLJIIJJI4;
        List<InteractStickerStruct> listLJIIJJI5;
        List<InteractStickerStruct> listLJIIJJI6;
        MainBusinessContext mainBusinessContext = getMainBusinessContext();
        if (mainBusinessContext != null) {
            InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
            listLJIIJJI = C0TMS.LJIIJJI(mainBusinessContext, 1, interactTrackPage);
            listLJIIJJI3 = C0TMS.LJIIJJI(mainBusinessContext, 11, interactTrackPage);
            listLJIIJJI4 = C0TMS.LJIIJJI(mainBusinessContext, 5, interactTrackPage);
            listLJIIJJI5 = C0TMS.LJIIJJI(mainBusinessContext, 2, interactTrackPage);
            listLJIIJJI6 = C0TMS.LJIIJJI(mainBusinessContext, 6, interactTrackPage);
            listLJIIJJI2 = C0TMS.LJIIJJI(mainBusinessContext, 24, interactTrackPage);
        } else {
            listLJIIJJI = null;
            listLJIIJJI2 = null;
            listLJIIJJI3 = null;
            listLJIIJJI4 = null;
            listLJIIJJI5 = null;
            listLJIIJJI6 = null;
        }
        if (hasInfoStickers() || LIZJ(listLJIIJJI) || LIZJ(listLJIIJJI3) || LIZJ(listLJIIJJI4) || LIZJ(listLJIIJJI6) || LIZJ(listLJIIJJI5) || LIZJ(listLJIIJJI2)) {
            return true;
        }
        return false;
    }

    public boolean isChangeMultiEditData() {
        if (!isMultiVideoEdit() || this.multiEditVideoRecordData.originMultiEditRecordData == null) {
            return false;
        }
        android.util.Pair<Integer, Integer> playInOutTime = getCurMultiEditVideoRecordData().getPlayInOutTime();
        android.util.Pair<Integer, Integer> playInOutTime2 = this.multiEditVideoRecordData.originMultiEditRecordData.getPlayInOutTime();
        List<MultiEditVideoSegmentRecordData> list = getCurMultiEditVideoRecordData().segmentDataList;
        if (!((Integer) playInOutTime.first).equals(playInOutTime2.first) || !((Integer) playInOutTime.second).equals(playInOutTime2.second)) {
            return true;
        }
        if (!Lists.isEmpty(list) && list.get(0).rotate != 0) {
            return true;
        }
        return !getCurMultiEditVideoRecordData().isEqual(this.multiEditVideoRecordData.originMultiEditRecordData, Boolean.valueOf(fromDraft()));
    }

    public boolean isChangeMultiTimeEditData() {
        if (!isMultiVideoEdit() || this.multiEditVideoRecordData.originMultiEditRecordData == null) {
            return false;
        }
        android.util.Pair<Integer, Integer> playInOutTime = getCurMultiEditVideoRecordData().getPlayInOutTime();
        android.util.Pair<Integer, Integer> playInOutTime2 = this.multiEditVideoRecordData.originMultiEditRecordData.getPlayInOutTime();
        if (!((Integer) playInOutTime.first).equals(playInOutTime2.first) || !((Integer) playInOutTime.second).equals(playInOutTime2.second)) {
            return true;
        }
        return !getCurMultiEditVideoRecordData().isEqualExceptRotate(this.multiEditVideoRecordData.originMultiEditRecordData, Boolean.valueOf(fromDraft()));
    }

    public boolean isCutVideoFeature() {
        if (this.canvasVideoData != null) {
            if (supportCutVideo() && canvasSupportCut()) {
                return true;
            }
            return false;
        }
        if (supportCutVideo() && !isDuet() && !isReaction() && !getEditContextModel().getContainbackgroundvideo()) {
            if ((this.supportRetake || getAdvanceEditorModel().getReshootIsFromAdvancedEdit()) && !isGreenScreen() && !isCutSameVideoType() && !isKtvMode() && !this.isTextMode && !getEditContextModel().isPhotoMvMode()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isVideoForwardStory() {
        CanvasVideoData canvasVideoData = this.canvasVideoData;
        if (canvasVideoData != null && canvasVideoData.getExtra() != null) {
            if (this.canvasVideoData.getExtra().getSocialExpressType() == 7 || this.canvasVideoData.getExtra().getSocialExpressType() == 9 || this.canvasVideoData.getExtra().getSocialExpressType() == 10 || this.canvasVideoData.getExtra().getSocialExpressType() == 11) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String readTextToneList() {
        SimpleTextStickerData simpleTextStickerData;
        StringBuilder sb = new StringBuilder();
        if (hasInfoStickers()) {
            for (StickerItemModel stickerItemModel : this.infoStickerModel.stickers) {
                if (stickerItemModel != null && stickerItemModel.isTextSticker() && (simpleTextStickerData = (SimpleTextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, SimpleTextStickerData.class)) != null && simpleTextStickerData.getHasReadTextAudio()) {
                    sb.append(simpleTextStickerData.getSpeakerID());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (hasFlashMobReadAudio()) {
            sb.append(getFlashMobStruct().flashMobInfo.speakId);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() >= 1) {
            return sb.toString().substring(0, sb.length() - 1);
        }
        return "";
    }

    public void setMultiEditBeautyMetadatas() {
        BeautyModel beautyModel;
        if (!isMultiVideoEdit() || C676810QZw.LIZ(this.multiEditVideoRecordData.editSegments)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = this.multiEditVideoRecordData.editSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next != null && next.getBeautyMetadata() != null) {
                arrayList.add(next.getBeautyMetadata());
            }
        }
        if (!C676810QZw.LIZ(arrayList) && (beautyModel = this.beautyModel) != null && beautyModel.getBeautyMetaData() != null) {
            this.beautyModel.getBeautyMetaData().clear();
            this.beautyModel.getBeautyMetaData().addAll(arrayList);
        }
    }

    public void setMultiEditCameraLensInfo() {
        ArrayList<String> arrayList;
        if (!isMultiVideoEdit() || C676810QZw.LIZ(this.multiEditVideoRecordData.editSegments)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<TimeSpeedModelExtension> it = this.multiEditVideoRecordData.editSegments.iterator();
        while (it.hasNext()) {
            TimeSpeedModelExtension next = it.next();
            if (next != null && next.getCameraLensInfo() != null) {
                arrayList2.add(next.getCameraLensInfo());
            }
        }
        if (!C676810QZw.LIZ(arrayList2) && (arrayList = this.cameraLensInfo) != null) {
            arrayList.clear();
            this.cameraLensInfo.addAll(arrayList2);
        }
    }

    public void setMultiEditStickIds() {
        ArrayList<TimeSpeedModelExtension> arrayList;
        if (isMultiVideoEdit() && (arrayList = this.multiEditVideoRecordData.editSegments) != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<TimeSpeedModelExtension> it = this.multiEditVideoRecordData.editSegments.iterator();
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (next != null && !TextUtils.isEmpty(next.getStickerId())) {
                    arrayList2.add(next.getStickerId());
                }
            }
            if (!TextUtils.isEmpty(getEditPageSlideEffectMobModel().getEffectListString())) {
                arrayList2.add(getEditPageSlideEffectMobModel().getEffectListString());
            }
            this.mStickerID = ListUtilForJavaKt.LIZ(arrayList2);
        }
    }

    public void setMultiEditStickerMention() {
        ArrayList<TimeSpeedModelExtension> arrayList;
        if (isMultiVideoEdit() && (arrayList = this.multiEditVideoRecordData.editSegments) != null && !arrayList.isEmpty()) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            Iterator<TimeSpeedModelExtension> it = this.multiEditVideoRecordData.editSegments.iterator();
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (next != null && next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getMentionUserInfo())) {
                    arrayList2.add(next.getStickerInfo().getMentionUserInfo());
                }
            }
            this.mStickerMentions = arrayList2;
        }
    }

    public boolean shouldImageUploadExtractFrames() {
        ImageAlbumData imageAlbumData;
        SlideImageTemplateModel slideImageTemplateModel;
        if (!isImageEditMode() || this.imageAlbumData == null) {
            return false;
        }
        CreationParamsConfig creationParamsConfig = this.mCreationParamsConfig;
        if (creationParamsConfig == null || TextUtils.isEmpty(creationParamsConfig.getPhotoExtractOriginFramePath())) {
            ImageAlbumData imageAlbumData2 = this.imageAlbumData;
            if (imageAlbumData2 != null) {
                Iterator<ImageEditBean> it = imageAlbumData2.getImageAlbumItems().iterator();
                while (it.hasNext()) {
                    if (it.next().hasCropped()) {
                        break;
                    }
                }
                if (!hasImageContainsStickers() || this.hasSingleImageRotatedOrScaled || VideoPublishEditModelExtKt.LJJLJ(this) || (!((imageAlbumData = this.imageAlbumData) == null || imageAlbumData.getExtraUploadFrames() == null || this.imageAlbumData.getExtraUploadFrames().size() <= 0) || hasAddEditPageEffect() || (((slideImageTemplateModel = this.slideImageTemplateModel) != null && slideImageTemplateModel.getUseImageTemplate()) || hasRecordExchangeRedPacket()))) {
                    break;
                }
                return false;
            }
            if (hasImageContainsStickers()) {
            }
        }
        return true;
    }

    public int sourceVideoHeight() {
        if (getPreviewInfo() == null) {
            return 0;
        }
        EditPreviewInfo previewInfo = getPreviewInfo();
        boolean zIsFastImport = isFastImport();
        Intrinsics.checkNotNullParameter(previewInfo, "<this>");
        if (zIsFastImport) {
            if (previewInfo.getCalculateSourceHeight() <= 0) {
                VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(previewInfo.getTotalVideoWidth(), previewInfo.getTotalVideoHeight(), C717310RyA.LIZ(previewInfo), UserPublishActiveness.INVALID_VALUE);
                previewInfo.setCalculateSourceWidth(vESizeCalcTargetRes.width);
                previewInfo.setCalculateSourceHeight(vESizeCalcTargetRes.height);
            }
            return previewInfo.getCalculateSourceHeight();
        }
        return previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight();
    }

    public int sourceVideoWidth() {
        if (getPreviewInfo() == null) {
            return 0;
        }
        EditPreviewInfo previewInfo = getPreviewInfo();
        boolean zIsFastImport = isFastImport();
        Intrinsics.checkNotNullParameter(previewInfo, "<this>");
        if (zIsFastImport) {
            if (previewInfo.getCalculateSourceWidth() <= 0) {
                VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(previewInfo.getTotalVideoWidth(), previewInfo.getTotalVideoHeight(), C717310RyA.LIZ(previewInfo), UserPublishActiveness.INVALID_VALUE);
                previewInfo.setCalculateSourceWidth(vESizeCalcTargetRes.width);
                previewInfo.setCalculateSourceHeight(vESizeCalcTargetRes.height);
            }
            return previewInfo.getCalculateSourceWidth();
        }
        return previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth();
    }

    public final int LIZ() {
        LiveModel liveModel = this.livePublishModel;
        if (liveModel != null && liveModel.getLiveType() != null) {
            String liveType = this.livePublishModel.getLiveType();
            liveType.getClass();
            if (!liveType.equals(EnterInfiniBlockUtil.LIVE_BACK_RECORD)) {
                if (!liveType.equals(EnterInfiniBlockUtil.LIVE_HIGHLIGHT)) {
                    return 14;
                }
                return 13;
            }
            return 20;
        }
        if (isStaticImageVideo()) {
            return 21;
        }
        if (isCanvasPhoto()) {
            return 1027;
        }
        if (isCanvasVideo()) {
            return 1033;
        }
        if (isSmartMovieType()) {
            return 1035;
        }
        if (getEditContextModel().isPhotoMvMode()) {
            return 17;
        }
        if (!this.isTextMode && !isOriginTextMode()) {
            if (!getEditContextModel().isClassicMvMode() && this.mvCreateVideoData == null) {
                if (getCutSameEditData() != null) {
                    return 1024;
                }
                if (isDuet()) {
                    return 1022;
                }
                if (getOriginal() != 0 && !getEditImportModel().getFromCut()) {
                    if (getEditContextModel().getRecordMode() == 1) {
                        return 7;
                    }
                    int videoType = getEditContextModel().getVideoType();
                    if (videoType == 5) {
                        return 5;
                    }
                    if (videoType == 7) {
                        return 8;
                    }
                    if (videoType != 8) {
                        return 0;
                    }
                    return 9;
                }
                return 1026;
            }
            return 10;
        }
        return 1025;
    }

    public boolean canSkipVECompile() {
        if (!getPublishModel().getSaveModel().isWaterMark() && C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this, true) && !isCutSameVideoType() && !hasThirdPartyTemplate().booleanValue() && !isBirthdayBlessMv() && !isDuet() && !isFromShare() && !isMusicShareToDaily() && !isMvThemeVideoType()) {
            if ((getCommerceModel().getMission() == null || StringUtils.isEmpty(getCommerceModel().getMission().getId())) && getIsCommonVideo() && isUploadVideo() && !fromDraft() && !getHasOriginModelEditWhenSaveLocal()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String getInfoStickerList() {
        androidx.core.util.Pair<String, String> pair;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        InfoStickerModel infoStickerModel = this.infoStickerModel;
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            sb.append(this.infoStickerModel.getNotEmptyInfoStickerIds());
        }
        androidx.core.util.Pair<String, String> pairLJIILL = C0TMS.LJIILL(getMainBusinessContext());
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(getMainBusinessContext(), 11, InteractTrackPage.TRACK_PAGE_EDIT);
        String str3 = "";
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty() && !StringUtils.isEmpty(listLJIIJJI.get(0).getAttr())) {
            pair = C0TMS.LJI(listLJIIJJI.get(0));
        } else {
            pair = new androidx.core.util.Pair<>("", "");
        }
        String str4 = pair.first;
        String str5 = pairLJIILL.first;
        if (!TextUtils.isEmpty(str5)) {
            if (TextUtils.isEmpty(sb.toString())) {
                str2 = "";
            } else {
                str2 = Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
            sb.append(str2);
            sb.append(str5);
        }
        if (!TextUtils.isEmpty(str4)) {
            if (TextUtils.isEmpty(sb.toString())) {
                str = "";
            } else {
                str = Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
            sb.append(str);
            sb.append(str4);
        }
        if (VideoPublishEditModelExtKt.LJJJZ(24, this)) {
            if (!TextUtils.isEmpty(sb.toString())) {
                str3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
            sb.append(str3);
            sb.append("flash_mob");
        }
        return sb.toString();
    }

    public List<MediaModel> getMediaModelList() {
        if (isMultiVideoEdit() && getCurMultiEditVideoRecordData() != null) {
            return getCurMultiEditVideoRecordData().convertMediaModelList();
        }
        ArrayList arrayList = new ArrayList();
        if (getPreviewInfo() != null) {
            for (EditVideoSegment editVideoSegment : getPreviewInfo().getVideoList()) {
                boolean zIsFastImport = getEditImportModel().isFastImport();
                Intrinsics.checkNotNullParameter(editVideoSegment, "<this>");
                MediaModel mediaModel = new MediaModel(-1L);
                mediaModel.setFileLocalUriPath(editVideoSegment.getVideoPath());
                mediaModel.setWidth(editVideoSegment.getVideoFileInfo().getWidth());
                mediaModel.setHeight(editVideoSegment.getVideoFileInfo().getHeight());
                mediaModel.setDuration(editVideoSegment.getVideoFileInfo().getDuration());
                if (zIsFastImport && editVideoSegment.getVideoCutInfo() != null) {
                    VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                    Intrinsics.checkNotNull(videoCutInfo);
                    mediaModel.setSpeed(videoCutInfo.getSpeed());
                }
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }

    public float getVideoCoverStartTimeInMilliseconds() {
        String strValueOf;
        if (isMvThemeVideoType()) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVideoCoverStartTimeInMilliseconds isMvThemeVideoType ");
            sb.append(this.mvCreateVideoData.videoCoverStartTime);
            C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb));
            return this.mvCreateVideoData.videoCoverStartTime;
        }
        if (isMultiVideoEditWithPhoto()) {
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getVideoCoverStartTimeInMilliseconds isMultiVideoEditWithPhoto ");
            sb2.append(this.mVideoCoverStartTm * 1000.0f);
            C1G59.LIZLLL(c1776250wDM2, "CoverTimeStamp", StringBuilderCache.release(sb2));
            return this.mVideoCoverStartTm * 1000.0f;
        }
        if (isVideoImageMixFastImport()) {
            if (getVideoImageMixFastImportData() != null) {
                strValueOf = String.valueOf(getVideoImageMixFastImportData().getCoverStartPosition());
            } else {
                strValueOf = "null";
            }
            C1776250wDM c1776250wDM3 = C1776250wDM.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getVideoCoverStartTimeInMilliseconds isVideoImageMixFastImport ");
            sb3.append(strValueOf);
            C1G59.LIZLLL(c1776250wDM3, "CoverTimeStamp", StringBuilderCache.release(sb3));
            return getVideoImageMixFastImportData().getCoverStartPosition();
        }
        C1776250wDM c1776250wDM4 = C1776250wDM.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getVideoCoverStartTimeInMilliseconds default ");
        sb4.append(this.mVideoCoverStartTm * 1000.0f);
        C1G59.LIZLLL(c1776250wDM4, "CoverTimeStamp", StringBuilderCache.release(sb4));
        return this.mVideoCoverStartTm * 1000.0f;
    }

    public void setMultiEditStickersInfo() {
        ArrayList<TimeSpeedModelExtension> arrayList;
        ArrayList<TimeSpeedModelExtension> arrayList2;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null && (arrayList = multiEditVideoStatusRecordData.editSegments) != null && !arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData2 = this.multiEditVideoRecordData;
            if (multiEditVideoStatusRecordData2 != null && (arrayList2 = multiEditVideoStatusRecordData2.editSegments) != null && !arrayList2.isEmpty()) {
                Iterator<TimeSpeedModelExtension> it = this.multiEditVideoRecordData.editSegments.iterator();
                while (it.hasNext()) {
                    TimeSpeedModelExtension next = it.next();
                    if (next != null) {
                        if (next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getPropProvider())) {
                            arrayList3.add(next.getStickerInfo().getPropProvider());
                        }
                        if (next.getStickerInfo() != null && !TextUtils.isEmpty(next.getStickerInfo().getPropZipSize())) {
                            arrayList4.add(next.getStickerInfo().getPropZipSize());
                        }
                    }
                }
            }
            if (getEditPageSlideEffectMobModel().getEffect() != null) {
                arrayList3.add(String.valueOf(getEditPageSlideEffectMobModel().getEffect().getProvider()));
                arrayList4.add(String.valueOf(getEditPageSlideEffectMobModel().getEffect().getZipSize()));
            }
            this.propProvider = ListUtilForJavaKt.LIZ(arrayList3);
            this.propZipSize = ListUtilForJavaKt.LIZ(arrayList4);
        }
    }

    public boolean shouldHideInMyWorksFromComment() {
        CommentVideoModel commentVideoModel;
        boolean z;
        boolean z2;
        if (this.commentVideoModel != null) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentUtils.isDataValid(commentVideoModel) = ");
            sb.append(CommentUtils.LIZIZ(this.commentVideoModel));
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("commentVideoModel != null : ");
            if (this.commentVideoModel != null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CommentUtils.COMMENT_TYPE_VIDEO_DUET == commentVideoModel.getReplyAwemeVersion(): ");
            if (2 == this.commentVideoModel.getReplyAwemeVersion()) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb3.append(z2);
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("commentVideoModel.isVideoReply() = ");
            sb4.append(this.commentVideoModel.isVideoReply());
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb4));
        }
        if (!CommentUtils.LIZIZ(this.commentVideoModel) && ((commentVideoModel = this.commentVideoModel) == null || 2 != commentVideoModel.getReplyAwemeVersion() || !this.commentVideoModel.isVideoReply())) {
            return false;
        }
        return true;
    }

    public boolean shouldUploadExtractFrames() {
        if (isDynamicRecorder() && isDynamicRecorderNeedUploadVideo()) {
            return true;
        }
        ArrayList<TimeSpeedModelExtension> allSegment = getAllSegment();
        if (allSegment != null) {
            Iterator<TimeSpeedModelExtension> it = allSegment.iterator();
            while (it.hasNext()) {
                if (it.next().isSupportExtractFrame()) {
                    C1G59.LIZLLL(C1776250wDM.LIZIZ, "CQCQCQ", "support extract frames");
                    return true;
                }
            }
        }
        if (C676810QZw.LIZIZ(getAdvanceEditorModel().getTransitionEffectList()) || C0RQX.LJJ(getEditDuetModel().getDuetLayout())) {
            return true;
        }
        boolean zShouldImageUploadExtractFrames = shouldImageUploadExtractFrames();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFramesUploadService shouldImageUploadExtractFrames:");
        sb.append(zShouldImageUploadExtractFrames);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        if (zShouldImageUploadExtractFrames) {
            return true;
        }
        String stickers = getStickers();
        if ((!TextUtils.isEmpty(stickers) && !TextUtils.equals(stickers, "0")) || hasInfoStickers()) {
            return true;
        }
        ArrayList<EffectPointModel> arrayList = this.mEffectList;
        if ((arrayList != null && !arrayList.isEmpty()) || VideoPublishEditModelExtKt.LJZ(this) || hasAddEditPageEffect() || getSlideGenericTemplateModel().getUseGenericTemplate() || hasRecordExchangeRedPacket()) {
            return true;
        }
        return false;
    }

    public VideoPublishEditModel() {
        this.remoteVideoScene = "";
        this.mAudioRecordIndex = -1;
        this.mentionEditTextLength = -1;
        this.fromPropEffectId = "";
        this.fromCustomizedPropId = "";
        this.fromPropEffectParentId = "";
        this.isDefaultProp = "0";
        this.isDefaultContent = "0";
        this.isFromDiyProp = "0";
        this.isAIGCSyncEffectMode = "0";
        this.smartMovieSelectedMedia = new ArrayList<>();
        this.mRecordVideoSelectedFilterIntensity = -1.0f;
        this.performancePrePage = "unknown";
        this.enterEditPrePage = "unknown";
        this.mEffectList = new ArrayList<>();
        this.showedEffectIdsInRecordPage = new ArrayList<>();
        this.importInfoList = new ArrayList<>();
        this.isCutSamePage = false;
        this.mIsImageEditMode = false;
        this.mIsImageEditModeForceLandingMv = false;
        this.mIsEditAwemeMode = false;
        Boolean bool = Boolean.FALSE;
        this.canvasNewStyle = bool;
        this.canvasNewStyleNick = "";
        this.hasSingleImageRotatedOrScaled = false;
        this.isCropVideo = false;
        this.quickSaveType = 0;
        this.containsHDRVideo = false;
        this.activityHashTagId = "";
        this.isMusicEnable = true;
        this.isSupportHDR = false;
        this.isMuted = false;
        this.grootStickerModel = new GrootStickerModel();
        this.grootModelResultStructFromSmartScan = null;
        this.infoStickerCategoryParams = new InfoStickerCategoryParams();
        this.clipSupportRotate = C0RD4.LIZ();
        this.isEditPageIMShare = false;
        this.isVideoRecordToEditFrameOptimized = false;
        this.customStickerPaths = new ArrayList<>();
        this.effectPoiStyleList = new ArrayList<>();
        this.isRetryPublish = false;
        this.isCurrentPublishCompileFinish = false;
        this.synthesisFileHash = "";
        this.uploadContinueResult = 0;
        this.aspectRatioNum = 0;
        this.mSubtitleMusicChangeChecker = new SubtitleMusicChangeChecker();
        this.c = new Gson();
        this.smartScanMobParams = new HashMap<>();
        this.recordGrootData = null;
        this.hasRecordGrootData = false;
        this.isCommerceShowOffVideo = false;
        this.ecVideoArgs = null;
        this.needPoiData = true;
        this.mNewVersion = 3;
        this.imFinishActivity = true;
        this.shouldSendShareComplete = false;
        this.isSyncToDaily = false;
        this.mPropSearchParams = null;
        this.isFromAppletPublish = bool;
        this.isFromTeenPublish = false;
        this.realVideoSize = 0L;
        this.appletXiguaPublishSaveInfo = null;
        this.videoSyncStruct = null;
        this.isIMForceConvertToImage = false;
        this.isSendToMultiUser = false;
        this.isOnlySeeOne = false;
        this.isExchange = false;
        this.isAiTextStickerOpen = false;
        this.aiTextResult = "";
        this.aiEffectCaptionModelList = new ArrayList<>();
        this.uploadSpeedInfo = new UploadSpeedInfo();
        this.textTypes = "";
        this.textEffectIds = "";
        this.pic2VideoSource = "";
        this.musicEditedFrom = "none";
        this.plusIconType = "";
        this.cameraType = "";
        this.taskId = "";
        this.taskName = "";
        this.clickGoNextBtnTime = -1L;
        this.isFromCreatorWeekly = false;
        this.isFromShareLink = false;
        this.publishStage = 0;
        this.hasChallengeHashTagAutoAdded = false;
        this.veColorSpace = -1;
        this.isQuickShareToStoryPublish = false;
        this.isQuickShareToEditPage = false;
        this.firstQuickShareToStoryCreationId = "";
        this.isQuickShareOriginVideo = true;
        this.quickShareOriginAwemeId = "";
        this.quickShareToStoryBGStartColor = "";
        this.quickShareToStoryBGEndColor = "";
        this.recommendCoverTaskId = "";
        this.hasUserSelectCover = bool;
        this.isInCoverEditPage = false;
        this.propCardPosition = 1;
        this.hasCoverChanged = false;
        this.hasOriginModelEditWhenSaveLocal = true;
        this.isCommonVideo = false;
        this.editVideoDuration = 0L;
    }

    public String getInfoStickerFrom() {
        androidx.core.util.Pair<String, String> pairLJIILL = C0TMS.LJIILL(getMainBusinessContext());
        String str = pairLJIILL.first;
        String str2 = pairLJIILL.second;
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            for (String str3 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                } else if (this.infoStickerCategoryParams.getInfoStickerCategoryMap().containsKey(str3)) {
                    sb.append(this.infoStickerCategoryParams.getInfoStickerCategoryMap().get(str3));
                }
            }
        }
        CommentVideoModel commentVideoModel = this.commentVideoModel;
        if (commentVideoModel != null && !TextUtils.isEmpty(commentVideoModel.getAwemeId())) {
            if (!TextUtils.isEmpty(sb.toString())) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("comment_reply");
        }
        InfoStickerModel infoStickerModel = this.infoStickerModel;
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            String string = sb.toString();
            Iterator it = ImmutableMultiset.copyOf(this.infoStickerModel.stickers).iterator();
            StringBuilder sb2 = new StringBuilder();
            boolean z = true;
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                if (!TextUtils.isEmpty(stickerItemModel.stickerId) && stickerItemModel.type != 2) {
                    if (z) {
                        z = false;
                    } else {
                        sb2.append(',');
                    }
                    if (!TextUtils.isEmpty(stickerItemModel.tabId)) {
                        sb2.append(stickerItemModel.tabId);
                    } else if (this.infoStickerCategoryParams.getInfoStickerCategoryMap().containsKey(stickerItemModel.stickerId)) {
                        sb2.append(this.infoStickerCategoryParams.getInfoStickerCategoryMap().get(stickerItemModel.stickerId));
                    } else if (stickerItemModel.type == 10 || stickerItemModel.isFromSearch()) {
                        sb2.append("search");
                    }
                }
            }
            String string2 = sb2.toString();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string2);
            sb3.append(string);
            return StringBuilderCache.release(sb3);
        }
        return sb.toString();
    }

    public String getPublishMusicId() {
        EpTemplate epTemplate;
        if (this.ktvRecordParam != null) {
            return null;
        }
        if (!TextUtils.isEmpty(this.musicId)) {
            return this.musicId;
        }
        if (!TextUtils.isEmpty(getSocialData().getDeliveredMusicId())) {
            return getSocialData().getDeliveredMusicId();
        }
        if (!TextUtils.isEmpty(getEditMusicModel().getImportMusicId())) {
            return getEditMusicModel().getImportMusicId();
        }
        if (isFromShare() && !TextUtils.isEmpty(this.shareToStoryMusicId)) {
            return this.shareToStoryMusicId;
        }
        if (!TextUtils.isEmpty(getDescriptionByUpload()) && isThirdPartProduct()) {
            String musicIdByUpload = getMusicIdByUpload();
            if (!TextUtils.isEmpty(musicIdByUpload)) {
                return musicIdByUpload;
            }
        }
        if (isCutSameVideoType() && getSmartVideoType() == 0 && !TextUtils.isEmpty(getCutSameEditData().getMusicId())) {
            return getCutSameEditData().getMusicId();
        }
        if (isSmartVideoType() && getSmartVideoType() == 2) {
            try {
                epTemplate = (EpTemplate) GsonUtil.getGson().fromJson(getSmartVideoModel().getSvSelectedTemplate(), EpTemplate.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "gpubmuid", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                epTemplate = null;
            }
            if (epTemplate != null && epTemplate.getMergedTemplateItem().getCutSameInfo() != null && epTemplate.getMergedTemplateItem().getCutSameInfo().getMusic() != null && !TextUtils.isEmpty(epTemplate.getMergedTemplateItem().getCutSameInfo().getMusic().getMid())) {
                return epTemplate.getMergedTemplateItem().getCutSameInfo().getMusic().getMid();
            }
        }
        return null;
    }

    public boolean shouldUploadOriginalSound() {
        CanvasVideoData canvasVideoData;
        ImageAlbumData imageAlbumData;
        ImageAlbumData imageAlbumData2;
        if (this.needUploadAudioFrame) {
            return true;
        }
        if ((isDynamicRecorder() && isDynamicRecorderNeedUploadAudio()) || this.ktvRecordParam != null || hasReadTextAudio()) {
            return true;
        }
        if (isMvThemeVideoType() || VideoPublishEditModelExtKt.LJJZZI(this) || isCanvasShareAvatar() || "aweme_avatar".equals(getEditReportModel().getShootWay())) {
            return false;
        }
        if (this.veAudioEffectParam != null) {
            return true;
        }
        if (this.voiceVolume <= 0.0f) {
            return false;
        }
        if (getEditContextModel().isVideoComposerCreation() && isImageEditMode() && (imageAlbumData2 = this.imageAlbumData) != null && imageAlbumData2.getImageAlbumItems() != null && this.imageAlbumData.getImageAlbumItems().size() > 1) {
            return false;
        }
        if (isDuetUploadVideo() && this.voiceVolume > 0.0f) {
            return true;
        }
        if (isDuetSing() && this.voiceVolume > 0.0f) {
            return true;
        }
        Boolean boolValueOf = Boolean.valueOf(getAdvanceEditorModel().getNeedExtractAudioFrames());
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            return true;
        }
        if (isMusic() <= 0) {
            return false;
        }
        if (isImageEditMode() && (imageAlbumData = this.imageAlbumData) != null && imageAlbumData.getImageAlbumItems() != null && this.imageAlbumData.getImageAlbumItems().size() == 1) {
            return false;
        }
        if (hasOriginalSound() || isFastImport()) {
            return true;
        }
        if ((getEditContextModel().getOriginal() != 0 || (canvasVideoData = this.canvasVideoData) == null || canvasVideoData.getSourceInfo() == null || this.canvasVideoData.getSourceInfo().size() != 1) && getEditContextModel().getOriginal() == 0) {
            return true;
        }
        return false;
    }

    public int videoHeight() {
        boolean z;
        int rotate;
        int width;
        int height;
        int rotate2;
        int rotate3 = 0;
        if (getPreviewInfo() == null) {
            return 0;
        }
        EditPreviewInfo previewInfo = getPreviewInfo();
        boolean zIsFastImport = isFastImport();
        if (!clipSupportCut() && !this.clipSupportRotate) {
            z = false;
        } else {
            z = true;
        }
        Intrinsics.checkNotNullParameter(previewInfo, "<this>");
        if (!isNLECanvas() && !getAdvanceEditorModel().isAdvancedEditDraft()) {
            if (getEditImportModel().getFromCut() && this.multiEditVideoRecordData != null && !canvasSupportCut()) {
                previewInfo.setCalculateHeight(VEUtils.calcTargetRes(previewInfo.getTotalVideoWidth(), previewInfo.getTotalVideoHeight(), C717310RyA.LIZ(previewInfo), previewInfo.getPreviewWidth()).height);
                return previewInfo.getCalculateHeight();
            }
            if (zIsFastImport) {
                if (previewInfo.getCalculateHeight() <= 0 || z) {
                    VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(previewInfo.getTotalVideoWidth(), previewInfo.getTotalVideoHeight(), C717310RyA.LIZ(previewInfo), previewInfo.getPreviewWidth());
                    previewInfo.setCalculateWidth(vESizeCalcTargetRes.width);
                    previewInfo.setCalculateHeight(vESizeCalcTargetRes.height);
                }
                return previewInfo.getCalculateHeight();
            }
            if (VideoPublishEditModelExtKt.LJJLIIIJJIZ(this)) {
                return previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight();
            }
            if (!z && this.aspectRatioContext == null) {
                if (fromDraft() && this.aspectRatioContext != null && !C0RD4.LIZ()) {
                    VideoCutInfo videoCutInfo = previewInfo.getVideoList().get(previewInfo.getVideoList().size() - 1).getVideoCutInfo();
                    if (videoCutInfo != null) {
                        rotate3 = videoCutInfo.getRotate();
                    }
                    Number number = (Number) C749840TMt.LIZ(previewInfo.getVideoList().get(previewInfo.getVideoList().size() - 1).getVideoFileInfo().getWidth(), previewInfo.getVideoList().get(previewInfo.getVideoList().size() - 1).getVideoFileInfo().getHeight(), rotate3).getSecond();
                    number.intValue();
                    return number.intValue();
                }
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.multiEditVideoRecordData;
                if (multiEditVideoStatusRecordData != null && multiEditVideoStatusRecordData.curMultiEditVideoRecordData != null && !isCanvas()) {
                    VideoCutInfo videoCutInfo2 = previewInfo.getVideoList().get(0).getVideoCutInfo();
                    if (videoCutInfo2 != null) {
                        rotate2 = videoCutInfo2.getRotate();
                    } else {
                        rotate2 = 0;
                    }
                    return ((Number) C749840TMt.LIZ(previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth(), previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight(), rotate2).getSecond()).intValue();
                }
                if (isCanvasVideo()) {
                    return previewInfo.getPreviewHeight();
                }
                return previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight();
            }
            VideoCutInfo videoCutInfo3 = previewInfo.getVideoList().get(0).getVideoCutInfo();
            if (videoCutInfo3 != null) {
                rotate = videoCutInfo3.getRotate();
            } else {
                rotate = 0;
            }
            Pair pairLIZ = EditPageModelExtension.LIZ(this, previewInfo.getVideoList());
            if (pairLIZ != null) {
                return ((Number) C749840TMt.LIZ(((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), 0).getSecond()).intValue();
            }
            VideoFileInfo videoFileInfoLJIIL = EditPageModelExtension.LJIIL(previewInfo.getVideoList().get(0).getVideoPath());
            if (videoFileInfoLJIIL.getWidth() != 0) {
                width = videoFileInfoLJIIL.getWidth();
            } else {
                width = previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth();
            }
            if (videoFileInfoLJIIL.getHeight() != 0) {
                height = videoFileInfoLJIIL.getHeight();
            } else {
                height = previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight();
            }
            return ((Number) C749840TMt.LIZ(width, height, rotate).getSecond()).intValue();
        }
        return previewInfo.getPreviewHeight();
    }

    public int videoWidth() {
        boolean z;
        int rotate;
        int width;
        int height;
        int rotate2;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        int rotate3 = 0;
        if (getPreviewInfo() == null) {
            return 0;
        }
        EditPreviewInfo previewInfo = getPreviewInfo();
        boolean zIsFastImport = isFastImport();
        if (!clipSupportCut() && !this.clipSupportRotate) {
            z = false;
        } else {
            z = true;
        }
        Intrinsics.checkNotNullParameter(previewInfo, "<this>");
        if (!isNLECanvas() && !getAdvanceEditorModel().isAdvancedEditDraft()) {
            if (getEditImportModel().getFromCut() && (multiEditVideoStatusRecordData = this.multiEditVideoRecordData) != null && multiEditVideoStatusRecordData.curMultiEditVideoRecordData != null) {
                previewInfo.setCalculateWidth(VEUtils.calcTargetRes(previewInfo.getTotalVideoWidth(), previewInfo.getTotalVideoHeight(), C717310RyA.LIZ(previewInfo), previewInfo.getPreviewWidth()).width);
                return previewInfo.getCalculateWidth();
            }
            if (zIsFastImport) {
                if (previewInfo.getCalculateWidth() <= 0 || z) {
                    VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(previewInfo.getTotalVideoWidth(), previewInfo.getTotalVideoHeight(), C717310RyA.LIZ(previewInfo), previewInfo.getPreviewWidth());
                    previewInfo.setCalculateWidth(vESizeCalcTargetRes.width);
                    previewInfo.setCalculateHeight(vESizeCalcTargetRes.height);
                }
                return previewInfo.getCalculateWidth();
            }
            if (VideoPublishEditModelExtKt.LJJLIIIJJIZ(this)) {
                return previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth();
            }
            if (!z && this.aspectRatioContext == null) {
                if (fromDraft() && this.aspectRatioContext != null && !C0RD4.LIZ()) {
                    VideoCutInfo videoCutInfo = previewInfo.getVideoList().get(previewInfo.getVideoList().size() - 1).getVideoCutInfo();
                    if (videoCutInfo != null) {
                        rotate3 = videoCutInfo.getRotate();
                    }
                    Number number = (Number) C749840TMt.LIZ(previewInfo.getVideoList().get(previewInfo.getVideoList().size() - 1).getVideoFileInfo().getWidth(), previewInfo.getVideoList().get(previewInfo.getVideoList().size() - 1).getVideoFileInfo().getHeight(), rotate3).getFirst();
                    number.intValue();
                    return number.intValue();
                }
                MultiEditVideoStatusRecordData multiEditVideoStatusRecordData2 = this.multiEditVideoRecordData;
                if (multiEditVideoStatusRecordData2 != null && multiEditVideoStatusRecordData2.curMultiEditVideoRecordData != null && !isCanvas()) {
                    VideoCutInfo videoCutInfo2 = previewInfo.getVideoList().get(0).getVideoCutInfo();
                    if (videoCutInfo2 != null) {
                        rotate2 = videoCutInfo2.getRotate();
                    } else {
                        rotate2 = 0;
                    }
                    return ((Number) C749840TMt.LIZ(previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth(), previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight(), rotate2).getFirst()).intValue();
                }
                if (isCanvasVideo()) {
                    return previewInfo.getPreviewWidth();
                }
                return previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth();
            }
            VideoCutInfo videoCutInfo3 = previewInfo.getVideoList().get(0).getVideoCutInfo();
            if (videoCutInfo3 != null) {
                rotate = videoCutInfo3.getRotate();
            } else {
                rotate = 0;
            }
            Pair pairLIZ = EditPageModelExtension.LIZ(this, previewInfo.getVideoList());
            if (pairLIZ != null) {
                return ((Number) C749840TMt.LIZ(((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), 0).getFirst()).intValue();
            }
            VideoFileInfo videoFileInfoLJIIL = EditPageModelExtension.LJIIL(previewInfo.getVideoList().get(0).getVideoPath());
            if (videoFileInfoLJIIL.getWidth() != 0) {
                width = videoFileInfoLJIIL.getWidth();
            } else {
                width = previewInfo.getVideoList().get(0).getVideoFileInfo().getWidth();
            }
            if (videoFileInfoLJIIL.getHeight() != 0) {
                height = videoFileInfoLJIIL.getHeight();
            } else {
                height = previewInfo.getVideoList().get(0).getVideoFileInfo().getHeight();
            }
            return ((Number) C749840TMt.LIZ(width, height, rotate).getFirst()).intValue();
        }
        return previewInfo.getPreviewWidth();
    }

    public void setAdvanceEditorModel(AdvanceEditorModel advanceEditorModel) {
        this.advanceEditorModel = advanceEditorModel;
    }

    public void setAnchorNoteModel(AnchorNoteModel anchorNoteModel) {
        this.anchorNoteModel = anchorNoteModel;
    }

    public void setAudioAlgoModel(AudioAlgorithmModel audioAlgorithmModel) {
        this.audioAlgoModel = audioAlgorithmModel;
    }

    public void setBeautifySegmentInfo(BeautifySegmentInfo beautifySegmentInfo) {
        this.beautifySegmentInfo = beautifySegmentInfo;
    }

    public void setBeautyModel(BeautyModel beautyModel) {
        this.beautyModel = beautyModel;
    }

    public void setCanvasNewStyle(Boolean bool) {
        this.canvasNewStyle = bool;
    }

    public void setCanvasNewStyleNick(String str) {
        this.canvasNewStyleNick = str;
    }

    public void setCommerceShowOffVideo(boolean z) {
        this.isCommerceShowOffVideo = z;
    }

    public void setComposerCreationData(Creation creation) {
        this.composerCreationData = creation;
    }

    public void setCreation(Creation creation) {
        this.creation = creation;
    }

    public void setCreationParamsConfig(CreationParamsConfig creationParamsConfig) {
        this.mCreationParamsConfig = creationParamsConfig;
    }

    public void setDemonstrationContent(DemonstrationContent demonstrationContent) {
        this.demonstrationContent = demonstrationContent;
    }

    public void setDisableCovertCoordinate(boolean z) {
        this.disableCovertCoordinate = z;
    }

    public void setDiskManageMode(boolean z) {
        this.isDiskManageMode = z;
    }

    public void setDynamicRecordActivityId(String str) {
        this.dynamicRecordActivityId = str;
    }

    public void setDynamicRecordActivityInfo(String str) {
        this.dynamicRecordActivityInfo = str;
    }

    public void setDynamicRecordSchemaModeId(String str) {
        this.dynamicRecordSchemaModeId = str;
    }

    public void setEcVideoArgs(HashMap<String, String> map) {
        this.ecVideoArgs = map;
    }

    public void setEditBeautifySegmentInfo(EditBeautifySegmentInfo editBeautifySegmentInfo) {
        this.editBeautifySegmentInfo = editBeautifySegmentInfo;
    }

    public void setEditChallengeModel(EditChallengeModel editChallengeModel) {
        this.editChallengeModel = editChallengeModel;
    }

    public void setEditGameModel(EditGameModel editGameModel) {
        this.editGameModel = editGameModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setEditImportModel(EditImportModel editImportModel) {
        this.editImportModel = editImportModel;
    }

    public void setEditInsertPropParam(EditInsertPropParam editInsertPropParam) {
        this.mEditInsertPropParam = editInsertPropParam;
    }

    public void setEditMusicModel(EditMusicModel editMusicModel) {
        this.editMusicModel = editMusicModel;
    }

    public void setEditPageIMShare(boolean z) {
        this.isEditPageIMShare = z;
    }

    public void setEditPageSlideEffectMobModel(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        this.editPageSlideEffectMobModel = editPageSlideEffectMobModel;
    }

    public void setEditScanModel(EditScanModel editScanModel) {
        this.editScanModel = editScanModel;
    }

    public void setFilterModelReference(FilterModelSessionReference filterModelSessionReference) {
        this.b = filterModelSessionReference;
    }

    public void setFirstQuickShareToStoryCreationId(String str) {
        this.firstQuickShareToStoryCreationId = str;
    }

    public void setHasChallengeHashTagAutoAdded(boolean z) {
        this.hasChallengeHashTagAutoAdded = z;
    }

    public void setHasModelEdited(boolean z) {
        this.hasModelEdited = z;
    }

    public void setHasOriginModelEditWhenSaveLocal(boolean z) {
        this.hasOriginModelEditWhenSaveLocal = z;
    }

    public void setHasRecordGrootData(boolean z) {
        this.hasRecordGrootData = z;
    }

    public void setHasSingleImageRotatedOrScaled(boolean z) {
        this.hasSingleImageRotatedOrScaled = z;
    }

    public void setHasUserSelectCover(Boolean bool) {
        this.hasUserSelectCover = bool;
    }

    public void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public void setImageTemplateModel(ImageTemplateModel imageTemplateModel) {
        this.imageTemplateModel = imageTemplateModel;
    }

    public void setInCoverEditPage(boolean z) {
        this.isInCoverEditPage = z;
    }

    public void setIsCommonVideo(boolean z) {
        this.isCommonVideo = z;
    }

    public void setIsCutSamePage(boolean z) {
        this.isCutSamePage = z;
    }

    public void setIsEditAwemeMode(boolean z) {
        this.mIsEditAwemeMode = z;
    }

    public void setIsImageEditMode(boolean z) {
        this.mIsImageEditMode = z;
    }

    public void setIsImageEditModeForceLandingMv(boolean z) {
        this.mIsImageEditModeForceLandingMv = z;
    }

    public void setIsRemoteVideoHasEdit(boolean z) {
        this.isRemoteVideoHasEdit = z;
    }

    public void setIsUseFilter(int i) {
        this.isUseFilter = i;
    }

    public void setLivePhotoDraftModel(LivePhotoDraftModel livePhotoDraftModel) {
        this.mLivePhotoDraftModel = livePhotoDraftModel;
    }

    public void setLiveTagStruct(InteractStickerStruct interactStickerStruct) {
        this.liveTagStruct = interactStickerStruct;
    }

    public void setMicroAppId(String str) {
        this.microAppId = str;
    }

    public void setMusicAutoApplied(boolean z) {
        this.isMusicAutoApplied = z;
    }

    public void setMusicPath(String str) {
        this.mMusicPath = str;
    }

    public void setNLECanvas(boolean z) {
        this.isNLECanvas = z;
    }

    public void setNeedUploadAudioFrame(boolean z) {
        this.needUploadAudioFrame = z;
    }

    public void setNewVersion(int i) {
        this.mNewVersion = i;
    }

    public void setOriginTextModel(EditOriginTextModel editOriginTextModel) {
        this.originTextModel = editOriginTextModel;
    }

    public void setOriginVideoResourceId(String str) {
        this.originVideoResourceId = str;
    }

    public void setOriginalVideoInfo(VideoFileInfo videoFileInfo) {
        this.originalVideoInfo = videoFileInfo;
    }

    public void setPreviewInfo(EditPreviewInfo editPreviewInfo) {
        this.previewInfo = editPreviewInfo;
    }

    public void setPreviewStartTime(float f) {
        this.previewStartTime = f;
    }

    public void setPropCardPosition(int i) {
        this.propCardPosition = i;
    }

    public void setPublishPitayaResult(PublishPitayaResult publishPitayaResult) {
        this.publishPitayaResult = publishPitayaResult;
    }

    public void setPublishTrackJson(Map<String, String> map) {
        this.publishTrackJson = map;
    }

    public void setQuickSaveType(int i) {
        this.quickSaveType = i;
    }

    public void setQuickShareOriginAwemeId(String str) {
        this.quickShareOriginAwemeId = str;
    }

    public void setQuickShareOriginVideo(boolean z) {
        this.isQuickShareOriginVideo = z;
    }

    public void setQuickShareToEditPage(boolean z) {
        this.isQuickShareToEditPage = z;
    }

    public void setQuickShareToStoryBGEndColor(String str) {
        this.quickShareToStoryBGEndColor = str;
    }

    public void setQuickShareToStoryBGStartColor(String str) {
        this.quickShareToStoryBGStartColor = str;
    }

    public void setQuickShareToStoryPublish(boolean z) {
        this.isQuickShareToStoryPublish = z;
    }

    public void setRecommendCoverTaskId(String str) {
        this.recommendCoverTaskId = str;
    }

    public void setRecommendStickerID(String str) {
        this.mRecommendStickerID = str;
    }

    public void setRemoteVideoCanSkipUpload(boolean z) {
        this.remoteVideoCanSkipUpload = z;
    }

    public void setRemoteVideoResourceId(String str) {
        this.remoteVideoResourceId = str;
    }

    public void setRemoteVideoScene(String str) {
        this.remoteVideoScene = str;
    }

    public void setSaveLocalModel(SaveLocalModel saveLocalModel) {
        this.saveLocalModel = saveLocalModel;
    }

    public void setShowedEffectIdsInRecordPage(ArrayList<String> arrayList) {
        this.showedEffectIdsInRecordPage = arrayList;
    }

    public void setSlideGenericTemplateModel(SlideGenericTemplateModel slideGenericTemplateModel) {
        this.slideGenericTemplateModel = slideGenericTemplateModel;
    }

    public void setSlideImageTemplateModel(SlideImageTemplateModel slideImageTemplateModel) {
        this.slideImageTemplateModel = slideImageTemplateModel;
    }

    public void setSmartVideoModelReference(SmartVideoModelSessionReference smartVideoModelSessionReference) {
        this.a = smartVideoModelSessionReference;
    }

    public void setTranscodingModel(TranscodingModel transcodingModel) {
        this.transcodingModel = transcodingModel;
    }

    public void setTtsVoiceIDs(ArrayList<String> arrayList) {
        this.ttsVoiceIDs = arrayList;
    }

    public void setTtsVoiceRefIDs(ArrayList<String> arrayList) {
        this.ttsVoiceRefIDs = arrayList;
    }

    public void setVcVoiceIDs(ArrayList<String> arrayList) {
        this.vcVoiceIDs = arrayList;
    }

    public void setVcVoiceRefIDs(ArrayList<String> arrayList) {
        this.vcVoiceRefIDs = arrayList;
    }

    public void setVideoRemoteVid(String str) {
        this.videoRemoteVid = str;
    }

    public static VideoPublishEditModel makeCopy(VideoPublishEditModel videoPublishEditModel) {
        return videoPublishEditModel.m969clone();
    }

    public boolean isMetaDataUpload(String str) {
        return C0TQV.LIZLLL(str);
    }

    public void setCoverPublishModel(CoverPublishModel coverPublishModel) {
        getPublishModel().setCoverPublishModel(coverPublishModel);
    }

    public void setDraftChapter(Chapter chapter) {
        getPublishModel().setChapter(chapter);
    }

    public void setDraftSaveFrom(int i) {
        getEditReportModel().setDraftSaveFrom(i);
    }

    public void setDraftType(int i) {
        getEditContextModel().setDraftType(i);
    }

    public void setFirstImagePath(String str) {
        getPublishModel().setFirstImagePath(str);
    }

    public void setFlashMobStruct(InteractStickerStruct interactStickerStruct) {
        getEditReportModel().setFlashMobStruct(interactStickerStruct);
    }

    public void setHasCoverChanged(boolean z) {
        if (!z) {
            return;
        }
        this.hasCoverChanged = z;
    }

    public void setHashtagStruct(InteractStickerStruct interactStickerStruct) {
        getEditReportModel().setHashtagStruct(interactStickerStruct);
    }

    public void setNleCoverEditDraftModel(NleCoverEditDraftModel nleCoverEditDraftModel) {
        getPublishModel().setNleCoverEditDraftModel(nleCoverEditDraftModel);
    }

    public void setRecordChallenge(AVChallenge aVChallenge) {
        getEditChallengeModel().setChallengeFromChallengePage(aVChallenge);
    }

    public void setStaticImageVideoContext(StaticImageVideoContext staticImageVideoContext) {
        getEditImportModel().setStaticImageVideoContext(staticImageVideoContext);
    }

    public void setVideoCoverPath(String str) {
        getPublishModel().setCoverImagePath(str);
    }

    public void setVideoCoverStartTimeInSeconds(int i) {
        setVideoCoverStartTimeInMilliseconds(i * 1000);
    }

    public void setVideoImageMixFastImportData(VideoImageMixFastImportData videoImageMixFastImportData) {
        getEditImportModel().setVideoImageMixFastImportData(videoImageMixFastImportData);
    }

    public static String translateNullFilter(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("null", GeckoXAdapter.INVALID_BUCKET_ID);
    }

    public void setChallengeCenter(ChallengeCenter challengeCenter) {
        if (getEditChallengeModel() != null) {
            getEditChallengeModel().setChallengeCenter(challengeCenter);
        }
    }

    public void setChallenges(List<AVChallenge> list) {
        if (list == null) {
            return;
        }
        getEditChallengeModel().setChallengeList(list);
    }

    public void setEditDuetModel(EditDuetModel editDuetModel) {
        NLECreativeExperiment nLECreativeExperiment = NLECreativeExperiment.LIZ;
        if (editDuetModel != null) {
            editDuetModel.isDuetUpload();
        }
        nLECreativeExperiment.getClass();
        this.editDuetModel = editDuetModel;
    }

    public void setKtvRecordParam(KtvRecordParam ktvRecordParam) {
        if (ktvRecordParam != null) {
            this.ktvRecordParam = ktvRecordParam;
            getEditContextModel().setDraftType(1032);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setVideoLength(int i) {
        if (getPreviewInfo() == null) {
            return;
        }
        getPreviewInfo().setPreviewVideoLength(i);
    }

    public static boolean LIZJ(List list) {
        if (list == null || list.isEmpty() || list.get(0) == null) {
            return false;
        }
        return true;
    }

    public void offerRecordChallengeIntoChallengeCenter(AVChallenge aVChallenge) {
        if (getEditChallengeModel().getChallengeCenter() != null) {
            getEditChallengeModel().getChallengeCenter().offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge);
        }
    }

    public void removeChallengeFromTitleAndStruct(Collection<AVChallenge> collection) {
        Iterator<AVChallenge> it = collection.iterator();
        while (it.hasNext()) {
            removeTitleAndChallenge(it.next());
        }
    }

    public void setImageAlbumData(ImageAlbumData imageAlbumData) {
        this.imageAlbumData = imageAlbumData;
        if (imageAlbumData != null && imageAlbumData.getImageAlbumItems().size() > 0) {
            setIsImageEditMode(true);
        } else {
            setIsImageEditMode(false);
        }
    }

    public void setMainBusinessContext(MainBusinessContext mainBusinessContext) {
        if (C709150Rl0.LIZ) {
            if (this.d != mainBusinessContext) {
                this.d = mainBusinessContext;
                if (super.getMainBusinessData() != null) {
                    super.setMainBusinessData(null);
                    return;
                }
                return;
            }
            return;
        }
        super.setMainBusinessData(GsonProtectorUtils.toJson(this.c, mainBusinessContext));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setMainBusinessData(String str) {
        if (C709150Rl0.LIZ) {
            if (!TextUtils.equals(super.getMainBusinessData(), str)) {
                super.setMainBusinessData(str);
                if (this.d != null) {
                    this.d = null;
                    return;
                }
                return;
            }
            return;
        }
        super.setMainBusinessData(str);
    }

    public void setNleData(String str) {
        if (this.nleDataSessionReference == null) {
            C749790TMo.LIZ(this);
        }
        if (TextUtils.isEmpty(str)) {
            this.nleDataSessionReference.setNleData("");
        } else {
            this.nleDataSessionReference.setNleData(str);
        }
    }

    public void setVideoCoverStartTimeInternal(float f) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoCoverStartTimeInternal ");
        sb.append(f);
        C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb));
        this.mVideoCoverStartTm = f;
    }

    public void setVideoEditorType(int i) {
        this.videoEditorType = i;
        NLECreativeExperiment nLECreativeExperiment = NLECreativeExperiment.LIZ;
        nLECreativeExperiment.getClass();
        boolean zIsAdvancedEditDraft = getAdvanceEditorModel().isAdvancedEditDraft();
        nLECreativeExperiment.getClass();
        NLECreativeExperiment.LJFF = zIsAdvancedEditDraft;
    }

    @Override // X.InterfaceC749870TMw
    public int videoFps(boolean z) {
        if (getPreviewInfo() == null) {
            return 0;
        }
        return EditPageModelExtension.LJIILIIL(getPreviewInfo(), z);
    }

    public static JSONObject LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optJSONObject("data");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "guppro5j", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static ArrayList LJFF(List list) {
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C739410Ssi c739410SsiAssembleUser = assembleUser((String) it.next());
                if (c739410SsiAssembleUser != null && !arrayList.contains(c739410SsiAssembleUser)) {
                    arrayList.add(c739410SsiAssembleUser);
                }
            }
            return arrayList;
        }
        return null;
    }

    public void generateVideoCoverPath(String str) {
        if (TextUtils.isEmpty(getVideoCoverPath()) || !new File(getVideoCoverPath()).exists() || C758310Ti6.LIZ(getNleCoverEditDraftModel()) || fromDraft()) {
            getPublishModel().setCoverImagePath(C0R9P.LIZ());
        }
    }

    public boolean hasHashTagSticker(String str) {
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(getMainBusinessContext(), 9, InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
            Iterator<InteractStickerStruct> it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getHashtagInfo().getHashtagName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static VideoExposureData convertToExposureData(Object obj) {
        String creationId;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
        String strVideoPath = videoPublishEditModel.videoPath();
        float videoCoverStartTimeInternal = videoPublishEditModel.getVideoCoverStartTimeInternal();
        String mainBusinessData = videoPublishEditModel.getMainBusinessData();
        String str = videoPublishEditModel.mOutputFile;
        String strVideoPath2 = videoPublishEditModel.videoPath();
        if (videoPublishEditModel.getEditContextModel().getCreationId() == null) {
            creationId = UUID.randomUUID().toString();
        } else {
            creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        }
        return new VideoExposureData(strVideoPath, videoCoverStartTimeInternal, mainBusinessData, str, strVideoPath2, creationId, videoPublishEditModel.isSaveLocal(), videoPublishEditModel.getLocalFinalPath(), videoPublishEditModel.getPublishModel().getSaveModel(), videoPublishEditModel.getEditContextModel().getOriginal(), videoPublishEditModel.getDraftPrimaryKey(), videoPublishEditModel.getEditReportModel().getShootWay());
    }

    public String uniqueVideoSessionDir(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String contactVideoPathAsKey = getContactVideoPathAsKey();
        if (isFastImport()) {
            if (TextUtils.isEmpty(getEditContextModel().getCreationId())) {
                getEditContextModel().setCreationId(UUID.randomUUID().toString());
            }
            contactVideoPathAsKey = getEditContextModel().getCreationId();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[getUniqueName]: creation id = ");
        sb2.append(getEditContextModel().getCreationId());
        sb2.append("   uniqueName = ");
        sb2.append(contactVideoPathAsKey);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        sb.append(DigestUtils.md5Hex(contactVideoPathAsKey));
        return StringBuilderCache.release(sb);
    }

    public static C739410Ssi assembleUser(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("nickName", "");
            String strOptString2 = jSONObject.optString("uid", "");
            String strOptString3 = jSONObject.optString("secUid", "");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                return null;
            }
            User user = new User();
            user.setUid(strOptString2);
            user.setNickname(strOptString);
            user.setSecUid(strOptString3);
            C739410Ssi c739410Ssi = new C739410Ssi(user);
            c739410Ssi.LIZIZ = (float) jSONObject.optDouble("centerX", 0.0d);
            c739410Ssi.LIZJ = (float) jSONObject.optDouble("centerY", 0.0d);
            c739410Ssi.LIZLLL = jSONObject.optInt("startTime", 0);
            c739410Ssi.LJ = jSONObject.optInt("endTime", 0);
            c739410Ssi.LJFF = jSONObject.optInt("showSticker", 1);
            c739410Ssi.LJI = jSONObject.optInt("showTitle", 0);
            return c739410Ssi;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "ass2us", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static EditInfoStickerConfigure createFromVideoPublishEditModel(VideoPublishEditModel videoPublishEditModel) {
        boolean z;
        CanvasExtra extra;
        EditInfoStickerConfigure editInfoStickerConfigure = new EditInfoStickerConfigure();
        editInfoStickerConfigure.LIZ = videoPublishEditModel.getEditContextModel().getCreationId();
        editInfoStickerConfigure.LIZIZ = Integer.valueOf(videoPublishEditModel.getEditReportModel().getDraftId());
        videoPublishEditModel.getEditContextModel().getShootMode();
        editInfoStickerConfigure.LIZJ = videoPublishEditModel.getEditReportModel().getShootWay();
        editInfoStickerConfigure.LIZLLL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
        editInfoStickerConfigure.LJFF = VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel);
        String absolutePath = C2316521FfD.e.getAbsolutePath();
        Intrinsics.checkNotNullParameter(absolutePath, "<set-?>");
        editInfoStickerConfigure.LJI = absolutePath;
        new AObjectS498S0100000_18(videoPublishEditModel, 0);
        videoPublishEditModel.getEditContextModel().getVideoType();
        editInfoStickerConfigure.LJIIIIZZ = new AObjectS498S0100000_18(videoPublishEditModel, 1);
        editInfoStickerConfigure.LJIIIZ = new AObjectS498S0100000_18(videoPublishEditModel, 2);
        editInfoStickerConfigure.LJIIJ = new AObjectS498S0100000_18(videoPublishEditModel, 3);
        editInfoStickerConfigure.LJIIJJI = new AObjectS498S0100000_18(videoPublishEditModel, 4);
        editInfoStickerConfigure.LJIIL = new AObjectS741S0100000_18(videoPublishEditModel, 0);
        editInfoStickerConfigure.LJIILIIL = new AObjectS122S0000000_29(4);
        editInfoStickerConfigure.LJIILJJIL = new Function2() { // from class: X.0T2x
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                final InterfaceC744660T2v interfaceC744660T2v = (InterfaceC744660T2v) obj2;
                AVServiceImpl.LIZIZ().fetchResourcesNeededByRequirements((String[]) obj, new IFoundationAVService.IFetchResourcesListener() { // from class: X.0T2w
                    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                    public final void onFailed(Exception exc) {
                        interfaceC744660T2v.onFailed(exc);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                    public final void onSuccess(String[] strArr) {
                        interfaceC744660T2v.onSuccess(strArr);
                    }
                });
                return null;
            }
        };
        new AObjectS498S0100000_18(videoPublishEditModel, 5);
        editInfoStickerConfigure.LJIIZILJ = new AObjectS497S0100000_17(videoPublishEditModel, 1);
        videoPublishEditModel.isKtvMode();
        editInfoStickerConfigure.LJIILL = new AObjectS27S0000000_18(0);
        videoPublishEditModel.isCanvasPhoto();
        editInfoStickerConfigure.LJIJ = videoPublishEditModel.isTextMode;
        if (videoPublishEditModel.isMusicShareToDaily() && videoPublishEditModel.canvasSupportCut()) {
            z = true;
        } else {
            z = false;
        }
        editInfoStickerConfigure.LJIJJ = z;
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
            editInfoStickerConfigure.LJIJI = extra.getSubtitleOffsetY();
        }
        return editInfoStickerConfigure;
    }

    public String getTtsLokiIds(boolean z) {
        String strRelease;
        SimpleTextStickerData simpleTextStickerData;
        ArrayList arrayList = new ArrayList();
        if (hasInfoStickers()) {
            for (StickerItemModel stickerItemModel : this.infoStickerModel.stickers) {
                if (stickerItemModel != null && stickerItemModel.isTextSticker() && (simpleTextStickerData = (SimpleTextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, SimpleTextStickerData.class)) != null && simpleTextStickerData.getHasReadTextAudio() && !TextUtils.isEmpty(simpleTextStickerData.getVoiceEffectId())) {
                    arrayList.add(simpleTextStickerData.getVoiceEffectId());
                }
            }
        }
        String strRelease2 = "";
        for (int i = 0; i < arrayList.size(); i++) {
            if (i == 0) {
                strRelease2 = (String) arrayList.get(i);
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\"");
                    sb.append(strRelease2);
                    sb.append("\"");
                    strRelease2 = StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (z) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("\"");
                    sb3.append((String) arrayList.get(i));
                    sb3.append("\"");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    strRelease = (String) arrayList.get(i);
                }
                sb2.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb2);
            }
        }
        return strRelease2;
    }

    public void removeTitleAndChallenge(AVChallenge aVChallenge) {
        if (aVChallenge == null) {
            return;
        }
        if (!TextUtils.isEmpty(getPublishModel().getText())) {
            PublishModel publishModel = getPublishModel();
            String text = getPublishModel().getText();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#");
            sb.append(aVChallenge.challengeName);
            sb.append(" ");
            publishModel.setText(text.replace(StringBuilderCache.release(sb), ""));
        }
        if (getStructList() != null && !getStructList().isEmpty() && getStructList() != null) {
            for (TextExtraStruct textExtraStruct : getStructList()) {
                if (aVChallenge.challengeName.equals(textExtraStruct.getHashTagName())) {
                    getStructList().remove(textExtraStruct);
                    if (getStructList() != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#");
                        sb2.append(aVChallenge.challengeName);
                        sb2.append(" ");
                        int length = StringBuilderCache.release(sb2).length();
                        for (TextExtraStruct textExtraStruct2 : getStructList()) {
                            if (textExtraStruct2.getStart() >= textExtraStruct.getEnd()) {
                                textExtraStruct2.setStart(textExtraStruct2.getStart() - length);
                                textExtraStruct2.setEnd(textExtraStruct2.getEnd() - length);
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void setFilterModel(FilterModel filterModel) {
        FilterModel filterModelCopy = filterModel;
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (TextUtils.isEmpty(getEditContextModel().getCreationId())) {
            getEditContextModel().setCreationId(UUID.randomUUID().toString());
        }
        String creationId = getEditContextModel().getCreationId();
        if (getFilterModelReference() == null) {
            Intrinsics.checkNotNull(creationId);
            setFilterModelReference((FilterModelSessionReference) C02ZG.LIZ(creationId, FilterModelSessionReference.class));
        }
        if (filterModelCopy == null) {
            filterModelCopy = new FilterModel(null, null, null, null, 0, null, null, null, null);
        }
        if (filterModelCopy.getFilterIntensity() == null) {
            if (CreationModelRefactor.LIZ()) {
                filterModelCopy = filterModelCopy.copy(filterModelCopy.editFilterId, filterModelCopy.editedWithLightingFilter, Float.valueOf(-1.0f), filterModelCopy.filterLocalPath, filterModelCopy.filter, filterModelCopy.selectedFilterResId, filterModelCopy.editFilterLabel, filterModelCopy.editFilterName, filterModelCopy.slotId);
            } else {
                filterModelCopy.setFilterIntensity(Float.valueOf(-1.0f));
            }
        }
        getFilterModelReference().setFilter(filterModelCopy.getFilter());
        getFilterModelReference().setFilterIntensity(filterModelCopy.getFilterIntensity());
        getFilterModelReference().setEditFilterId(filterModelCopy.getEditFilterId());
        getFilterModelReference().setEditFilterLabel(filterModelCopy.getEditFilterLabel());
        getFilterModelReference().setFilterLocalPath(filterModelCopy.getFilterLocalPath());
        getFilterModelReference().setSelectedFilterResId(filterModelCopy.getSelectedFilterResId());
        getFilterModelReference().setEditedWithLightingFilter(filterModelCopy.getEditedWithLightingFilter());
    }

    public void setMultiEditChallenges(AVChallenge aVChallenge) {
        ArrayList<TimeSpeedModelExtension> arrayList;
        if (isMultiVideoEdit() && (arrayList = this.multiEditVideoRecordData.editSegments) != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<TimeSpeedModelExtension> it = this.multiEditVideoRecordData.editSegments.iterator();
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                if (!C676810QZw.LIZ(next.getHashtag())) {
                    arrayList2.addAll(next.getHashtag());
                }
            }
            ChallengeCenter challengeCenter = getChallengeCenter();
            IChallengeCenter.Type type = IChallengeCenter.Type.EFFECT;
            challengeCenter.removeChallenge(type);
            if (arrayList2.isEmpty()) {
                return;
            }
            getChallengeCenter().offerChallenges(type, IChallengeCenter.Status.SHOOT, arrayList2);
            ArrayList arrayList3 = new ArrayList(getChallenges());
            if (C676810QZw.LIZ(arrayList3)) {
                return;
            }
            if (aVChallenge != null) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (!aVChallenge.equals(it2.next())) {
                        it2.remove();
                    }
                }
            } else {
                arrayList3.clear();
            }
            arrayList2.addAll(arrayList3);
            setChallenges(arrayList2);
        }
    }

    public void setSmartVideoModel(SmartVideoModel smartVideoModel) {
        SmartVideoModel smartVideoModel2 = smartVideoModel;
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (TextUtils.isEmpty(getEditContextModel().getCreationId())) {
            getEditContextModel().setCreationId(UUID.randomUUID().toString());
        }
        String sessionId = getEditContextModel().getCreationId();
        if (getSmartVideoModelReference() == null) {
            setSmartVideoModelReference(new C749770TMm());
        }
        if (smartVideoModel2 == null) {
            Keva keva = C749780TMn.LIZ;
            Intrinsics.checkNotNull(sessionId);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C749780TMn.LIZ.storeBoolean(sessionId, false);
            smartVideoModel2 = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
        }
        SmartVideoModelSessionReference smartVideoModelReference = getSmartVideoModelReference();
        if (smartVideoModelReference != null) {
            smartVideoModelReference.setSvSelectedMedia(smartVideoModel2.getSvSelectedMedia());
            smartVideoModelReference.setSvExtra(smartVideoModel2.getSvExtra());
            String svRecommendTemplateList = smartVideoModel2.getSvRecommendTemplateList();
            String str = "";
            if (svRecommendTemplateList == null) {
                svRecommendTemplateList = "";
            }
            smartVideoModelReference.setSvRecommendTemplateList(svRecommendTemplateList);
            String svSelectedTemplate = smartVideoModel2.getSvSelectedTemplate();
            if (svSelectedTemplate == null) {
                svSelectedTemplate = "";
            }
            smartVideoModelReference.setSvSelectedTemplate(svSelectedTemplate);
            smartVideoModelReference.setSvSelectedTemplateMediaItemList(smartVideoModel2.getSvSelectedTemplateMediaItemList());
            String svSelectedTemplateTextItemList = smartVideoModel2.getSvSelectedTemplateTextItemList();
            if (svSelectedTemplateTextItemList != null) {
                str = svSelectedTemplateTextItemList;
            }
            smartVideoModelReference.setSvSelectedTemplateTextItemList(str);
            smartVideoModelReference.setSmartVideoType(smartVideoModel2.getSmartVideoType());
            smartVideoModelReference.setSmartVideoMusicHasChanged(smartVideoModel2.getSmartVideoMusicHasChanged());
        }
    }

    public void setVideoCoverStartTimeInMilliseconds(int i) {
        MvCreateVideoData mvCreateVideoData;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoCoverStartTimeInMilliseconds ");
        sb.append(i);
        C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb));
        if (isMvThemeVideoType() && (mvCreateVideoData = this.mvCreateVideoData) != null) {
            mvCreateVideoData.videoCoverStartTime = i;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setVideoCoverStartTimeInMilliseconds isMvThemeVideoType() ");
            sb2.append(isMvThemeVideoType());
            C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb2));
            return;
        }
        if (isMultiVideoEditWithPhoto()) {
            this.mVideoCoverStartTm = i / 1000.0f;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setVideoCoverStartTimeInMilliseconds isMultiVideoEditWithPhoto() ");
            sb3.append(isMultiVideoEditWithPhoto());
            C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb3));
            return;
        }
        if (isVideoImageMixFastImport()) {
            getVideoImageMixFastImportData().setCoverStartPosition(i);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setVideoCoverStartTimeInMilliseconds isVideoImageMixFastImport() ");
            sb4.append(isVideoImageMixFastImport());
            C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", StringBuilderCache.release(sb4));
            return;
        }
        this.mVideoCoverStartTm = i / 1000.0f;
        C1G59.LIZLLL(c1776250wDM, "CoverTimeStamp", "setVideoCoverStartTimeInMilliseconds default");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setPrivateType(int i, C1FTD c1ftd) {
        C748930TJg.LJIIJ(i, c1ftd, getEditPermissionModel());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setEditPermissionModel(EditPermissionModel editPermissionModel, AwemePermissionModifierTag awemePermissionModifierTag) {
        String creationId = getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        if (C748950TJi.LIZIZ.LJIIJJI(getEditPermissionModel(), editPermissionModel, new C1FTD(awemePermissionModifierTag, creationId, null))) {
            super.setEditPermissionModel(editPermissionModel, awemePermissionModifierTag);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setQuickStoryModel(QuickStoryModel quickStoryModel, AwemePermissionModifierTag awemePermissionModifierTag) {
        String creationId = getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, creationId, C535410KsS.LIZ(awemePermissionModifierTag.name()));
        C748950TJi c748950TJi = C748950TJi.LIZIZ;
        QuickStoryModel quickStoryModel2 = this.quickStoryModel;
        if (c748950TJi.LJIJJLI(quickStoryModel2, quickStoryModel2, c1ftd)) {
            this.quickStoryModel = quickStoryModel;
        }
    }

    public void setShowAnchor(String str, int i) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("show_anchor", i);
            try {
                ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).getClass();
                jSONObject.put("jy_aweme_version", AppContextManager.INSTANCE.getVersionCode());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid15", "sesanc", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (Lists.notEmpty(this.importInfoList) && !TextUtils.isEmpty(this.importInfoList.get(0).getDescription())) {
                this.importInfoList.get(0).setDescription(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            getShareModel().setSourceInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            VideoPublishEditModelExt.LJJL(this);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.edi.vid15", "sesanc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public Rect getLiveWaterMarkRect(Context context, int[] iArr) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        if (!publishFromLiveScreenCapture()) {
            return null;
        }
        List<Float> watermarkLocation = this.livePublishModel.getWatermarkLocation();
        int iLJIIIZ = C706770RhA.LJIIIZ(context);
        int iLIZJ = C706770RhA.LIZJ(context);
        int iLIZ = AVScreenAdaptPresenter.LIZ.LIZ();
        float f5 = (iLIZ * iLJIIIZ) / iLIZJ;
        float f6 = iLIZ;
        float f7 = (f5 * 1.0f) / f6;
        int videoRotate = this.livePublishModel.getVideoRotate();
        if (watermarkLocation == null || watermarkLocation.size() != 4) {
            return null;
        }
        float fFloatValue = watermarkLocation.get(0).floatValue();
        float fFloatValue2 = watermarkLocation.get(2).floatValue();
        float fFloatValue3 = watermarkLocation.get(1).floatValue();
        float fFloatValue4 = watermarkLocation.get(3).floatValue();
        if (videoRotate != 0) {
            if (videoRotate != 90) {
                if (videoRotate != 180) {
                    if (videoRotate != 270) {
                        f4 = 0.0f;
                        f = 0.0f;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    } else {
                        float f8 = iLIZJ;
                        float f9 = iLJIIIZ;
                        f2 = (1.0f - fFloatValue2) * f9 * f7;
                        f3 = (1.0f - fFloatValue) * f9 * f7;
                        i = (int) (0 + ((f6 - (f9 * f7)) / 2.0f));
                        f = fFloatValue4 * f8 * f7;
                        f4 = fFloatValue3 * f8 * f7;
                    }
                } else {
                    f4 = (1.0f - fFloatValue2) * f5;
                    f = (1.0f - fFloatValue) * f5;
                    f2 = (1.0f - fFloatValue4) * f6;
                    f3 = f6 * (1.0f - fFloatValue3);
                }
            } else {
                float f10 = iLIZJ;
                f4 = (1.0f - fFloatValue4) * f10 * f7;
                f = (1.0f - fFloatValue3) * f10 * f7;
                float f11 = iLJIIIZ;
                f2 = fFloatValue * f11 * f7;
                f3 = fFloatValue2 * f11 * f7;
                i = (int) (0 + ((f6 - (f11 * f7)) / 2.0f));
            }
            int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
            return new Rect(((int) f4) - iDip2Px, (((int) f2) - iDip2Px) + i, ((int) f) + iDip2Px, ((int) f3) + iDip2Px + i);
        }
        float f12 = fFloatValue * f5;
        f = fFloatValue2 * f5;
        f2 = fFloatValue3 * f6;
        f3 = fFloatValue4 * f6;
        f4 = f12;
        i = 0;
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 8.0f);
        return new Rect(((int) f4) - iDip2Px2, (((int) f2) - iDip2Px2) + i, ((int) f) + iDip2Px2, ((int) f3) + iDip2Px2 + i);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.poiAwemeTag);
        parcel.writeSerializable(this.poiIndirect);
        parcel.writeParcelable(getPreviewInfo(), i);
        parcel.writeParcelable(this.advanceEditorModel, i);
        parcel.writeString(this.mDir);
        parcel.writeString(this.mCurFilterLabels);
        parcel.writeString(this.mCurFilterIds);
        parcel.writeString(this.mSmoothSkinLabels);
        parcel.writeSerializable(this.commentVideoModel);
        parcel.writeSerializable(this.transcodingModel);
        parcel.writeSerializable(this.editGameModel);
        parcel.writeSerializable(this.mSubtitleMusicChangeChecker);
        parcel.writeString(this.mReshapeLabels);
        parcel.writeString(this.videoSpeed);
        parcel.writeString(this.cameraIds);
        parcel.writeString(this.mMusicPath);
        parcel.writeString(this.mVideoSegmentsDesc);
        parcel.writeString(this.mStickerPath);
        parcel.writeString(this.mStickerID);
        parcel.writeParcelable(getEditPageSlideEffectMobModel(), i);
        parcel.writeString(this.mPropSearchParams);
        parcel.writeTypedList(this.mCustomizedPropInfo);
        parcel.writeString(this.propProvider);
        parcel.writeString(this.propZipSize);
        parcel.writeSerializable(this.backgroundVideo);
        parcel.writeString(this.fromPropEffectId);
        parcel.writeString(this.fromCustomizedPropId);
        parcel.writeString(this.fromPropEffectParentId);
        parcel.writeString(this.isDefaultProp);
        parcel.writeString(this.isDefaultContent);
        parcel.writeString(this.isFromDiyProp);
        parcel.writeByte(this.mWillGoOnShortVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOwnVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromDraftRemindDialog ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOriginUsedMusic ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mHardEncode);
        parcel.writeInt(this.mRestoreType);
        parcel.writeInt(this.mRecordVideoSelectedFilterIndex);
        parcel.writeFloat(this.mRecordVideoSelectedFilterIntensity);
        parcel.writeSerializable(this.liveTagStruct);
        parcel.writeInt(this.mCameraPosition);
        parcel.writeInt(this.autoEnhanceOn ? 1 : 0);
        parcel.writeInt(this.autoEnhanceType);
        parcel.writeInt(this.isSupportHDR ? 1 : 0);
        parcel.writeInt(this.mMusicStart);
        parcel.writeInt(this.mMusicEnd);
        parcel.writeInt(this.isUseFilter);
        parcel.writeFloat(this.mVideoCoverStartTm);
        parcel.writeParcelable(this.mTimeEffect, i);
        parcel.writeTypedList(this.mEffectList);
        parcel.writeTypedList(this.importInfoList);
        parcel.writeSerializable(this.audioTrack);
        parcel.writeString(this.musicId);
        parcel.writeFloat(this.previewStartTime);
        parcel.writeString(this.mOutputFile);
        parcel.writeString(this.mId3Title);
        parcel.writeString(this.mId3Author);
        parcel.writeString(this.mId3Album);
        parcel.writeInt(this.mMusicType);
        parcel.writeString(this.ccVid);
        parcel.writeString(this.hotSpotTag);
        parcel.writeString(this.hotSpotSentence);
        parcel.writeString(this.sentenceId);
        parcel.writeString(this.contributionHotSpot);
        parcel.writeByte(this.mDurationMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMuted ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mEncodedAudioOutputFile);
        parcel.writeString(this.mParallelUploadOutputFile);
        parcel.writeFloat(this.voiceVolume);
        parcel.writeFloat(this.musicVolume);
        parcel.writeString(this.shopDraftId);
        parcel.writeInt(this.mNewVersion);
        parcel.writeParcelable(this.reactionParams, i);
        parcel.writeString(this.mEyesLabels);
        parcel.writeSerializable(this.mCreationParamsConfig);
        parcel.writeString(this.mTanningLabels);
        parcel.writeString(this.microAppId);
        parcel.writeSerializable(this.extractFramesModel);
        parcel.writeParcelable(this.infoStickerModel, i);
        parcel.writeSerializable(this.microAppModel);
        parcel.writeSerializable(this.microAppExtraInfo);
        parcel.writeSerializable(this.grootStickerModel);
        parcel.writeSerializable(this.grootModelResultStructFromSmartScan);
        parcel.writeStringList(this.texts);
        parcel.writeByte(this.usePaint ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.storyBoomModel, i);
        parcel.writeString(this.md5);
        parcel.writeParcelable(this.storyFestivalModel, i);
        parcel.writeParcelable(this.multiEditVideoRecordData, i);
        parcel.writeByte(this.supportRetake ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.mentionUserModel);
        parcel.writeSerializable(this.defaultSelectStickerPoi);
        parcel.writeSerializable(this.uploadMiscInfoStruct);
        parcel.writeSerializable(this.mvCreateVideoData);
        parcel.writeString(this.nleDraftPath);
        parcel.writeTypedList(this.smartMovieSelectedMedia);
        parcel.writeSerializable(this.compileProbeResult);
        parcel.writeParcelable(this.veCherEffectParam, i);
        parcel.writeInt(this.mVideoCanvasWidth);
        parcel.writeInt(this.mVideoCanvasHeight);
        parcel.writeParcelable(this.veAudioEffectParam, i);
        parcel.writeString(this.poiIdsFromZipUri);
        parcel.writeString(this.savedLocation);
        parcel.writeParcelable(this.uploadSpeedInfo, i);
        parcel.writeString(this.mBindMvId);
        parcel.writeString(C01ZR.LIZJ(this.metadataMap));
        parcel.writeString(this.mBachUploadPath);
        parcel.writeList(this.countDownModes);
        parcel.writeString(this.textTypes);
        parcel.writeString(this.textEffectIds);
        parcel.writeInt(this.mentionEditTextLength);
        parcel.writeString(this.pic2VideoSource);
        parcel.writeParcelable(this.infoStickerCategoryParams, i);
        parcel.writeSerializable(this.livePublishModel);
        parcel.writeStringList(this.cameraLensInfo);
        parcel.writeByte(this.isPhotoMvMode1080p ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.classicsMvModeResolution);
        parcel.writeStringList(this.customStickerPaths);
        parcel.writeTypedList(this.effectPoiStyleList);
        parcel.writeParcelable(this.selectedEffectPoiStyle, i);
        parcel.writeString(this.nleContentPath);
        parcel.writeByte(this.isSimpleShootMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOpenSyncToTTByVideoCut ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPhotoMvMusic ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.redPackGameModel);
        parcel.writeString(this.taskId);
        parcel.writeString(this.taskName);
        parcel.writeByte(this.isShowRedPackSticker ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.dyliteParamsImpl, i);
        parcel.writeString(this.activityHashTagId);
        parcel.writeByte(this.isVertical ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.syncToutiaoStatus);
        parcel.writeString(this.autoAddText);
        parcel.writeInt(this.mediaWidth);
        parcel.writeInt(this.mediaHeight);
        parcel.writeParcelable(this.aspectRatioContext, i);
        parcel.writeByte(this.isTextMode ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.redPacketInfo, i);
        parcel.writeByte(this.isNewComerVideo ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.audioAecDelayTime);
        parcel.writeInt(this.screenBrightness);
        parcel.writeSerializable(this.miniAppShareBgm);
        parcel.writeInt(this.miniAppShareBgmStatusCode);
        parcel.writeString(this.mShootPreviousPage);
        parcel.writeByte(this.isFromCreatorWeekly ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromShareLink ? (byte) 1 : (byte) 0);
        parcel.writeString(this.shareLinkAppName);
        parcel.writeParcelable(C749760TMl.LIZ(getSmartVideoModel().dataSnapshot()), i);
        parcel.writeSerializable(this.canvasVideoData);
        parcel.writeByte(this.isSendToMultiUser ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsImageEditMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsImageEditModeForceLandingMv ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.imageAlbumData);
        parcel.writeSerializable(this.music);
        parcel.writeString(this.shareToStoryMusicId);
        parcel.writeString(this.plusIconType);
        parcel.writeString(this.cameraType);
        parcel.writeInt(this.categoryDa);
        parcel.writeParcelable(this.multiSegmentPropClipsInfo, i);
        parcel.writeByte(this.isRetryPublish ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.ktvRecordParam);
        parcel.writeByte(this.isEditPageIMShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDiskManageMode ? (byte) 1 : (byte) 0);
        parcel.writeString(this.imEntrance);
        parcel.writeByte(this.imFinishActivity ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSyncToDaily ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.unmodifierPublishParams);
        parcel.writeByte(this.isFromAppletPublish.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromTeenPublish ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.appletXiguaPublishSaveInfo);
        parcel.writeSerializable(this.videoSyncStruct);
        parcel.writeLong(this.realVideoSize.longValue());
        parcel.writeInt(this.mWatermarkVideoWidth);
        parcel.writeInt(this.mWatermarkVideoHeight);
        parcel.writeInt(this.quickSaveType);
        parcel.writeInt(this.publishStage);
        parcel.writeInt(this.propCardPosition);
        parcel.writeString(this.canvasNewStyleNick);
        parcel.writeByte(this.canvasNewStyle.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasSingleImageRotatedOrScaled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableCovertCoordinate ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.singleImageCoverBitmapData, i);
        parcel.writeByte(this.hasChallengeHashTagAutoAdded ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.smartScanMobParams);
        parcel.writeSerializable(this.recordGrootData);
        parcel.writeByte(this.isSmartScan ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.clickGoNextBtnTime);
        parcel.writeString(this.tabName);
        parcel.writeString(this.aiUploadEntrance);
        parcel.writeString(getNleData());
        parcel.writeSerializable(this.editDuetModel);
        parcel.writeSerializable(this.beautyModel);
        parcel.writeSerializable(this.editImportModel);
        parcel.writeSerializable(this.editMusicModel);
        parcel.writeSerializable(this.originTextModel);
        parcel.writeSerializable(this.editChallengeModel);
        parcel.writeByte(this.containsHDRVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mIsEditAwemeMode ? (byte) 1 : (byte) 0);
        parcel.writeString(this.awemeId);
        parcel.writeParcelable(this.lowQualityModel, i);
        parcel.writeByte(this.isRemoteVideoHasEdit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.remoteVideoScene);
        parcel.writeByte(this.hasModelEdited ? (byte) 1 : (byte) 0);
        parcel.writeString(this.remoteVideoResourceId);
        parcel.writeString(this.originVideoResourceId);
        parcel.writeByte(this.cloudPublishTaskForceCloseSaveLocal ? (byte) 1 : (byte) 0);
        parcel.writeString(this.videoRemoteVid);
        parcel.writeByte(this.remoteVideoCanSkipUpload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mvEntrance);
        parcel.writeSerializable(this.mvMobData);
        parcel.writeStringList(this.mStickerMentions);
        parcel.writeByte(this.isQuickShareToStoryPublish ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isQuickShareToEditPage ? (byte) 1 : (byte) 0);
        parcel.writeString(this.firstQuickShareToStoryCreationId);
        parcel.writeByte(this.isNLECanvas ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCutSamePage ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.anchorNoteModel, i);
        parcel.writeList(this.aiEffectCaptionModelList);
        parcel.writeInt(getVideoEditorType());
        parcel.writeString(this.dynamicRecordActivityInfo);
        parcel.writeString(this.dynamicRecordActivityId);
        parcel.writeString(this.dynamicRecordSchemaModeId);
        parcel.writeParcelable(this.imageTemplateModel, i);
        parcel.writeString(this.imageTemplateId);
        parcel.writeSerializable(this.quickStoryModel);
        parcel.writeSerializable(this.audioAlgoModel);
        parcel.writeString(this.recommendCoverTaskId);
        parcel.writeByte(getHasUserSelectCover().booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCurrentPublishCompileFinish ? (byte) 1 : (byte) 0);
        parcel.writeString(this.synthesisFileHash);
        parcel.writeInt(this.uploadContinueResult);
        parcel.writeSerializable(this.creation);
        parcel.writeString(this.mStickerTabTypes);
        parcel.writeByte(this.isInCoverEditPage ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasCoverChanged ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.editScanModel);
        parcel.writeByte(this.hasSmartVideoHotMusic ? (byte) 1 : (byte) 0);
        parcel.writeString(C01ZR.LIZJ(this.publishTrackJson));
        parcel.writeByte(isNeedUploadAudioFrame() ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.saveLocalModel, i);
        parcel.writeByte(getIsCommonVideo() ? (byte) 1 : (byte) 0);
        parcel.writeByte(getHasOriginModelEditWhenSaveLocal() ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.beautifySegmentInfo, i);
        parcel.writeParcelable(this.editBeautifySegmentInfo, i);
        parcel.writeStringList(this.ttsVoiceIDs);
        parcel.writeStringList(this.ttsVoiceRefIDs);
        parcel.writeStringList(this.vcVoiceIDs);
        parcel.writeStringList(this.vcVoiceRefIDs);
        parcel.writeString(this.recordFilterEnterMethod);
        parcel.writeParcelable(this.mLivePhotoDraftModel, i);
        parcel.writeParcelable(this.publishPitayaResult, i);
        parcel.writeParcelable(getSlideImageTemplateModel(), i);
        parcel.writeParcelable(getRecordModel(), i);
        parcel.writeLong(this.editVideoDuration);
        parcel.writeParcelable(getSlideGenericTemplateModel(), i);
        parcel.writeInt(this.veColorSpace);
        parcel.writeParcelable(getEditInsertPropParam(), i);
        parcel.writeByte(isQuickShareOriginVideo() ? (byte) 1 : (byte) 0);
        parcel.writeString(this.quickShareToStoryBGStartColor);
        parcel.writeString(this.quickShareToStoryBGEndColor);
        parcel.writeString(this.quickShareOriginAwemeId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoPublishModelValidity] writeToParcel: ");
        sb.append(isPreviewInfoValid());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
    }
}
