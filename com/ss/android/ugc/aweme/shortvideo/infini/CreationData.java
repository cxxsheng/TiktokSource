package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C0R9P;
import X.C0TIK;
import X.C1339120kqJ;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2325508x8;
import X.C500380Jd3;
import X.C535410KsS;
import X.C714050Rsu;
import X.C745360T5n;
import X.C745380T5p;
import X.C748930TJg;
import X.C748950TJi;
import X.C758310Ti6;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.port.in.IPublishVideoToolsService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.PublishVideoToolsServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.UploadPermissionChangeFallback;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAutoEnhanceInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniHDRLensNightInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.model.POIExtraModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.HotSpotModel;
import com.ss.android.ugc.aweme.shortvideo.model.MiddleVideoModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.EditBeautyModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.NoteEditModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RecordBeautyModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.SkipEditModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CreationData extends BaseShortVideoContext implements Serializable {
    public static final C714050Rsu CREATOR = new Parcelable.Creator<CreationData>() { // from class: X.0Rsu
        @Override // android.os.Parcelable.Creator
        public final CreationData[] newArray(int i) {
            return new CreationData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreationData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreationData(parcel);
        }
    };
    public transient MainBusinessContext a;
    public AdvanceEditorModel advanceEditorModel;
    public InfiniAlbumAutoFilmData albumAutoFilmData;
    public String albumLiveStatus;
    public AnchorNoteModel anchorNoteModel;
    public AudioAlgorithmModel audioAlgorithmModel;
    public BeautyModel beautyModel;
    public CommentVideoModel commentVideoModel;
    public Creation creation;
    public DemonstrationContent demonstrationContent;
    public DyLiteParams dyLiteParams;
    public InfiniECModel ecModel;
    public EditBeautyModel editBeautyModel;
    public EditChallengeModel editChallengeModel;
    public EditDuetModel editDuetModel;
    public EditGameModel editGameModel;
    public InfiniProjectData editorData;
    public FeatureConfig featureConfig;
    public FlowConfig flowConfig;
    public GeneralPostThemeData generalPostThemeData;
    public HotSpotModel hotSpotModel;
    public InfiniIMShareModel imShareModel;
    public InfiniPerformanceMonitorModel infiniPerformanceMonitorModel;
    public boolean isAigcTemplate;
    public boolean isCoverEditPage;
    public LiveModel liveModel;
    public LivePhotoDraftModel livePhotoModel;
    public MiddleVideoModel middleVideoModel;
    public InfiniMiniAppModel miniAppModel;
    public NewMomentEnterEditParam momentModel;
    public MvThemeCreationData mvThemeCreationData;
    public NoteEditModel noteEditModel;
    public EditOriginTextModel originTextModel;
    public InfiniPassThroughData passThroughData;
    public PixelPlasticModel pixelPlasticModel;
    public POIExtraModel poiExtraModel;
    public InfiniPublishMobData publishMobData;
    public QuickStoryModel quickStoryModel;
    public RecordBeautyModel recordBeautyModel;
    public RecordInspireModel recordInspireModel;
    public RecordPropModel recordPropModel;
    public RedPacketModel redPacketModel;
    public int restoreType;
    public InfiniSecurityData safeData;
    public SaveLocalModel saveLocalModel;
    public InfiniScanModel scanModel;
    public ShareToStoryModel shareToStoryModel;
    public InfiniShootModel shootModel;
    public SingleCreationModel singleCreationModel;
    public SkipEditModel skipEditModel;
    public InfiniThirdPartyShareData thirdPartyShare;
    public InfiniTodoData todoData;
    public TTSAndVCRefIDsModel ttsAndVCRefIDsModel;
    public InfiniUiConfigData uiConfigData;

    @Deprecated(message = "use recordBeautyModel instead, 这个模型无法覆盖拍摄美颜所有信息，打算废弃了，为了线上老版本兼容，先不删")
    public static /* synthetic */ void getBeautyModel$annotations() {
    }

    public final int getOriginType() {
        return 0;
    }

    public final AdvanceEditorModel getAdvanceEditorModel() {
        return this.advanceEditorModel;
    }

    public final InfiniAlbumAutoFilmData getAlbumAutoFilmData() {
        return this.albumAutoFilmData;
    }

    public final String getAlbumLiveStatus() {
        return this.albumLiveStatus;
    }

    public final AnchorNoteModel getAnchorNoteModel() {
        return this.anchorNoteModel;
    }

    public final AudioAlgorithmModel getAudioAlgorithmModel() {
        return this.audioAlgorithmModel;
    }

    public final BeautyModel getBeautyModel() {
        return this.beautyModel;
    }

    public final CommentVideoModel getCommentVideoModel() {
        return this.commentVideoModel;
    }

    public final Creation getCreation() {
        return this.creation;
    }

    public final DemonstrationContent getDemonstrationContent() {
        return this.demonstrationContent;
    }

    public final DyLiteParams getDyLiteParams() {
        return this.dyLiteParams;
    }

    public final InfiniECModel getEcModel() {
        return this.ecModel;
    }

    public final EditBeautyModel getEditBeautyModel() {
        return this.editBeautyModel;
    }

    public final EditChallengeModel getEditChallengeModel() {
        return this.editChallengeModel;
    }

    public final EditDuetModel getEditDuetModel() {
        return this.editDuetModel;
    }

    public final EditGameModel getEditGameModel() {
        return this.editGameModel;
    }

    public final InfiniProjectData getEditorData() {
        return this.editorData;
    }

    public final FeatureConfig getFeatureConfig() {
        return this.featureConfig;
    }

    public final FlowConfig getFlowConfig() {
        return this.flowConfig;
    }

    public final GeneralPostThemeData getGeneralPostThemeData() {
        return this.generalPostThemeData;
    }

    public final HotSpotModel getHotSpotModel() {
        return this.hotSpotModel;
    }

    public final InfiniIMShareModel getImShareModel() {
        return this.imShareModel;
    }

    public final InfiniPerformanceMonitorModel getInfiniPerformanceMonitorModel() {
        return this.infiniPerformanceMonitorModel;
    }

    public final LiveModel getLiveModel() {
        return this.liveModel;
    }

    public final LivePhotoDraftModel getLivePhotoModel() {
        return this.livePhotoModel;
    }

    public final MiddleVideoModel getMiddleVideoModel() {
        return this.middleVideoModel;
    }

    public final InfiniMiniAppModel getMiniAppModel() {
        return this.miniAppModel;
    }

    public final NewMomentEnterEditParam getMomentModel() {
        return this.momentModel;
    }

    public final MvThemeCreationData getMvThemeCreationData() {
        return this.mvThemeCreationData;
    }

    public final NoteEditModel getNoteEditModel() {
        return this.noteEditModel;
    }

    public final EditOriginTextModel getOriginTextModel() {
        return this.originTextModel;
    }

    public final InfiniPassThroughData getPassThroughData() {
        return this.passThroughData;
    }

    public final PixelPlasticModel getPixelPlasticModel() {
        return this.pixelPlasticModel;
    }

    public final POIExtraModel getPoiExtraModel() {
        return this.poiExtraModel;
    }

    public final InfiniPublishMobData getPublishMobData() {
        return this.publishMobData;
    }

    public final RecordBeautyModel getRecordBeautyModel() {
        return this.recordBeautyModel;
    }

    public final RecordInspireModel getRecordInspireModel() {
        return this.recordInspireModel;
    }

    public final RecordPropModel getRecordPropModel() {
        return this.recordPropModel;
    }

    public final RedPacketModel getRedPacketModel() {
        return this.redPacketModel;
    }

    public final int getRestoreType() {
        return this.restoreType;
    }

    public final InfiniSecurityData getSafeData() {
        return this.safeData;
    }

    public final InfiniScanModel getScanModel() {
        return this.scanModel;
    }

    public final ShareToStoryModel getShareToStoryModel() {
        return this.shareToStoryModel;
    }

    public final InfiniShootModel getShootModel() {
        return this.shootModel;
    }

    public final SingleCreationModel getSingleCreationModel() {
        return this.singleCreationModel;
    }

    public final SkipEditModel getSkipEditModel() {
        return this.skipEditModel;
    }

    public final InfiniThirdPartyShareData getThirdPartyShare() {
        return this.thirdPartyShare;
    }

    public final InfiniTodoData getTodoData() {
        return this.todoData;
    }

    public final TTSAndVCRefIDsModel getTtsAndVCRefIDsModel() {
        return this.ttsAndVCRefIDsModel;
    }

    public final InfiniUiConfigData getUiConfigData() {
        return this.uiConfigData;
    }

    public final boolean isAigcTemplate() {
        return this.isAigcTemplate;
    }

    public final boolean isCoverEditPage() {
        return this.isCoverEditPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0500  */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.ss.ugc.aweme.poi.POIModel] */
    /* JADX WARN: Type inference failed for: r11v10, types: [com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra, com.ss.ugc.aweme.creative.EditInsertPropParam, com.ss.ugc.aweme.creative.RecordStickerModel, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v14, types: [com.ss.android.ugc.aweme.music.model.Music, java.lang.Boolean, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v15, types: [com.ss.android.ugc.aweme.draft.model.CutSameEditData, com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData, java.lang.String, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v16, types: [com.ss.android.ugc.aweme.shootmode.CameraShootMode, com.ss.ugc.aweme.creative.ShootPic2VideoInfo, java.lang.Boolean, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17, types: [com.ss.android.ugc.aweme.base.model.UrlModel, com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra, com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio, com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData, com.ss.ugc.aweme.creative.AspectRatioData, dmt.av.video.SingleImageCoverBitmapData, java.lang.Integer, java.lang.String, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.ss.android.ugc.aweme.shortvideo.AVMusic, com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel, com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7, types: [com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig, com.ss.android.ugc.aweme.sticker.model.BackgroundVideo, java.util.List, java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.ss.android.ugc.aweme.common.ShareContext, com.ss.android.ugc.aweme.shortvideo.infini.ThirdMetaData, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo, com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo, com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo, com.ss.ugc.aweme.creative.BeautyModel, com.ss.ugc.aweme.creative.RapidRedPacketModel, java.lang.Boolean, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r26v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r27v12, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r28v10, types: [com.ss.android.ugc.aweme.pitaya.PublishPitayaResult] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel] */
    /* JADX WARN: Type inference failed for: r5v100 */
    /* JADX WARN: Type inference failed for: r5v101, types: [com.ss.ugc.aweme.creative.AudioAlgorithmModel] */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v104, types: [com.ss.ugc.aweme.creative.LivePhotoDraftModel] */
    /* JADX WARN: Type inference failed for: r5v106 */
    /* JADX WARN: Type inference failed for: r5v107, types: [com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel] */
    /* JADX WARN: Type inference failed for: r5v109 */
    /* JADX WARN: Type inference failed for: r5v110, types: [com.ss.android.ugc.aweme.shortvideo.infini.InfiniECModel] */
    /* JADX WARN: Type inference failed for: r5v112 */
    /* JADX WARN: Type inference failed for: r5v113, types: [com.ss.ugc.aweme.creative.SkipEditModel] */
    /* JADX WARN: Type inference failed for: r5v115 */
    /* JADX WARN: Type inference failed for: r5v116, types: [com.ss.ugc.aweme.creative.NoteEditModel] */
    /* JADX WARN: Type inference failed for: r5v117, types: [com.ss.ugc.aweme.creative.NoteEditModel] */
    /* JADX WARN: Type inference failed for: r5v119, types: [com.ss.ugc.aweme.creative.SkipEditModel] */
    /* JADX WARN: Type inference failed for: r5v120, types: [com.ss.android.ugc.aweme.shortvideo.infini.InfiniECModel] */
    /* JADX WARN: Type inference failed for: r5v121, types: [com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel] */
    /* JADX WARN: Type inference failed for: r5v122, types: [com.ss.ugc.aweme.creative.LivePhotoDraftModel] */
    /* JADX WARN: Type inference failed for: r5v123, types: [com.ss.ugc.aweme.creative.AudioAlgorithmModel] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.ss.android.ugc.aweme.smartvideo.MvMobData] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CreationData(android.os.Parcel r52) {
        /*
            Method dump skipped, instructions count: 2107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationData.<init>(android.os.Parcel):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean getRestoreThroughDraft() {
        if (this.restoreType == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public int commentSettings() {
        return getEditPermissionModel().getCommentSetting();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public CutSameEditData getCutSameEditData() {
        MvThemeCreationData mvThemeCreationData = this.mvThemeCreationData;
        if (mvThemeCreationData != null) {
            return mvThemeCreationData.getMvCutSameData();
        }
        return null;
    }

    public final boolean isFromCrash() {
        if (this.publishMobData.getPublishStage() == 50) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public QuickStoryModel getQuickStoryModel() {
        QuickStoryModel quickStoryModel = this.quickStoryModel;
        if (quickStoryModel == null) {
            return new QuickStoryModel(0, false, null, null, new ArrayList(), null, null, null, null, null, null, null, null);
        }
        return quickStoryModel;
    }

    public final String getWorkDir() {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(getEditContextModel().getCreationId(), DraftResourceType.ROOT);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean isPublishDyStar() {
        String id;
        Mission mission = getCommerceModel().getMission();
        if (mission != null) {
            id = mission.getId();
        } else {
            id = null;
        }
        return !C745380T5p.LIZ(id);
    }

    public final CoverPublishModel getCoverPublishModel() {
        if (getPublishModel().getCoverPublishModel() == null) {
            getPublishModel().setCoverPublishModel(new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false));
        }
        CoverPublishModel coverPublishModel = getPublishModel().getCoverPublishModel();
        Intrinsics.checkNotNull(coverPublishModel);
        return coverPublishModel;
    }

    public final MainBusinessContext getMainBusinessContext() {
        MainBusinessContext mainBusinessContext = this.a;
        if (mainBusinessContext != null) {
            return mainBusinessContext;
        }
        try {
            this.a = (MainBusinessContext) C2325508x8.LIZIZ().fromJson(super.getMainBusinessData(), MainBusinessContext.class);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre10", "gmaibuscon5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public String getMainBusinessData() {
        String mainBusinessData = super.getMainBusinessData();
        if (mainBusinessData != null) {
            return mainBusinessData;
        }
        if (this.a != null) {
            try {
                mainBusinessData = C2325508x8.LIZIZ().toJson(this.a);
                super.setMainBusinessData(mainBusinessData);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return mainBusinessData;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre10", "gmaibusd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return mainBusinessData;
    }

    public final NleCoverEditDraftModel getNleCoverEditDraftModel() {
        NleCoverEditDraftModel nleCoverEditDraftModel = getPublishModel().getNleCoverEditDraftModel();
        if (nleCoverEditDraftModel == null) {
            NleCoverEditDraftModel nleCoverEditDraftModel2 = new NleCoverEditDraftModel(null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), false, null, null);
            getPublishModel().setNleCoverEditDraftModel(nleCoverEditDraftModel2);
            return nleCoverEditDraftModel2;
        }
        return nleCoverEditDraftModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public int getPrivateType() {
        EditPermissionModel editPermissionModel = getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.CREATION_DATA_GETTER;
        String creationId = getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        return C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, creationId), editPermissionModel);
    }

    public final SaveLocalModel getSaveLocalModel() {
        if (this.saveLocalModel == null) {
            this.saveLocalModel = new SaveLocalModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, false, false, false, false, null, false, false, false);
        }
        return this.saveLocalModel;
    }

    public final String generateVideoCoverPath() {
        NleCoverEditDraftModel nleCoverEditDraftModel;
        String coverImagePath = getPublishModel().getCoverImagePath();
        if (coverImagePath == null || coverImagePath.length() == 0 || !new File(coverImagePath).exists() || (((nleCoverEditDraftModel = getPublishModel().getNleCoverEditDraftModel()) != null && C758310Ti6.LIZ(nleCoverEditDraftModel)) || fromDraft())) {
            PublishModel publishModel = getPublishModel();
            getEditContextModel().getCreationId();
            publishModel.setCoverImagePath(C0R9P.LIZ());
        }
        String coverImagePath2 = getPublishModel().getCoverImagePath();
        Intrinsics.checkNotNull(coverImagePath2);
        return coverImagePath2;
    }

    public final String getMusicOrigin() {
        EditMusicModel musicModel = this.editorData.getAudioData().getMusicModel();
        String musicId = this.editorData.getAudioData().getMusicId();
        if (TextUtils.isEmpty(musicModel.getSelectedFrom())) {
            if (CreationReviewerExtKt.k(this) && CreationReviewerExtKt.LJLJI(this) == 2) {
                if (CreationReviewerExtKt.LJLILLLLZI(this).getSmartVideoMusicHasChanged()) {
                    return "original";
                }
                return "ai_upload_rec";
            }
            if (CreationReviewerExtKt.LLLF(this)) {
                return "jianying_mv_default";
            }
            if (CreationReviewerExtKt.LLIILII(this)) {
                return CreationReviewerExtKt.LJJI(this);
            }
            if (!TextUtils.isEmpty(musicId)) {
                return "other";
            }
            return "original";
        }
        if (Intrinsics.areEqual("original", musicModel.getSelectedFrom())) {
            if (CreationReviewerExtKt.LLIILII(this)) {
                return CreationReviewerExtKt.LJJI(this);
            }
            if (!TextUtils.isEmpty(musicId)) {
                return "other";
            }
        }
        return musicModel.getSelectedFrom();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public boolean isXGUpdatedUserPublishVideo() {
        IPublishVideoToolsService iPublishVideoToolsServiceLIZ;
        C0TIK currentUser;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishVideoToolsService.class, false);
        if (serviceFromMap != null) {
            iPublishVideoToolsServiceLIZ = (IPublishVideoToolsService) serviceFromMap;
        } else {
            iPublishVideoToolsServiceLIZ = PublishVideoToolsServiceImpl.LIZ();
        }
        if (iPublishVideoToolsServiceLIZ.isPublishVideoExperOpen() || (currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser()) == null || !currentUser.LJII() || !CreationReviewerExtKt.g(this) || CreationReviewerExtKt.j(this) || ChargeContentModelExtKt.isPaidToWatchEnabled(getPublishModel().getChargeInfo()) || (CreationReviewerExtKt.LLZZLLIL(this) && ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.editorData.getPackData())).getSyntheticData().getPreviewDrawWidth() < ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.editorData.getPackData())).getSyntheticData().getPreviewDrawHeight())) {
            return false;
        }
        return true;
    }

    public CreationData() {
        this.editorData = new InfiniProjectData(new PackDataList(), new InfiniTimeStampData(), new InfiniAudioModel(), new InfiniAutoEnhanceInfo(false, 0, true, "", new InfiniHDRLensNightInfo("", false, "", false, false, 0, 0)), null, new InfiniProjectStickerData(null, false, "", null, null, CollectionsKt__CollectionsKt.emptyList(), "", null, null, null, null, null, null, null, null, null, null, new LinkedHashSet(), new LinkedHashSet()), "", null, false, new InfiniProjectDataBackup(null, null), null, new InfiniAdjustmentData(false, false), false, false, null);
        this.publishMobData = new InfiniPublishMobData(0, false, false, false, false, 0, false, false, new UploadSpeedInfo(-6L, "", -6L, -6L, -1), null, false, 0, false, null, null, null);
        this.todoData = new InfiniTodoData(null, null, false, false, false, false, new ArrayList(), false);
        this.passThroughData = new InfiniPassThroughData(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", null, null, false, -1, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null);
        this.uiConfigData = new InfiniUiConfigData(null);
        this.beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        this.miniAppModel = new InfiniMiniAppModel(null, null, 0, null);
        this.editChallengeModel = new EditChallengeModel();
        this.poiExtraModel = new POIExtraModel(null, null, null, null, null);
        this.safeData = new InfiniSecurityData(null, null, null, null, false, null, null, null, null, null, false);
        this.thirdPartyShare = new InfiniThirdPartyShareData(false, null, null, null);
        this.editDuetModel = new EditDuetModel();
        this.quickStoryModel = new QuickStoryModel(0, false, null, null, new ArrayList(), null, null, null, null, null, null, null, null);
        this.editGameModel = new EditGameModel();
        this.shootModel = new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null);
        this.anchorNoteModel = new AnchorNoteModel("", "", "", new ArrayList());
        this.middleVideoModel = new MiddleVideoModel();
        this.hotSpotModel = new HotSpotModel();
        this.redPacketModel = new RedPacketModel(null, null);
        this.advanceEditorModel = new AdvanceEditorModel(false, null, false, new ArrayList(), false, new ArrayList(), new ArrayList(), false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.ttsAndVCRefIDsModel = new TTSAndVCRefIDsModel(null, null, null, null);
        this.recordBeautyModel = new RecordBeautyModel(0, null, null);
        this.editBeautyModel = new EditBeautyModel(null);
        this.recordPropModel = new RecordPropModel(null, null, null, null, "0", null, null, null, null, null, null, null, null, null, 1, null, null, null);
        this.scanModel = new InfiniScanModel(new SmartScanModel(false), null, new EditScanModel());
    }

    public final void setAigcTemplate(boolean z) {
        this.isAigcTemplate = z;
    }

    public final void setAlbumAutoFilmData(InfiniAlbumAutoFilmData infiniAlbumAutoFilmData) {
        this.albumAutoFilmData = infiniAlbumAutoFilmData;
    }

    public final void setAlbumLiveStatus(String str) {
        this.albumLiveStatus = str;
    }

    public final void setAudioAlgorithmModel(AudioAlgorithmModel audioAlgorithmModel) {
        this.audioAlgorithmModel = audioAlgorithmModel;
    }

    public final void setCommentVideoModel(CommentVideoModel commentVideoModel) {
        this.commentVideoModel = commentVideoModel;
    }

    public final void setCoverEditPage(boolean z) {
        this.isCoverEditPage = z;
    }

    public final void setCreation(Creation creation) {
        this.creation = creation;
    }

    public final void setDemonstrationContent(DemonstrationContent demonstrationContent) {
        this.demonstrationContent = demonstrationContent;
    }

    public final void setDyLiteParams(DyLiteParams dyLiteParams) {
        this.dyLiteParams = dyLiteParams;
    }

    public final void setEcModel(InfiniECModel infiniECModel) {
        this.ecModel = infiniECModel;
    }

    public final void setFeatureConfig(FeatureConfig featureConfig) {
        this.featureConfig = featureConfig;
    }

    public final void setFlowConfig(FlowConfig flowConfig) {
        this.flowConfig = flowConfig;
    }

    public final void setGeneralPostThemeData(GeneralPostThemeData generalPostThemeData) {
        this.generalPostThemeData = generalPostThemeData;
    }

    public final void setImShareModel(InfiniIMShareModel infiniIMShareModel) {
        this.imShareModel = infiniIMShareModel;
    }

    public final void setInfiniPerformanceMonitorModel(InfiniPerformanceMonitorModel infiniPerformanceMonitorModel) {
        this.infiniPerformanceMonitorModel = infiniPerformanceMonitorModel;
    }

    public final void setLiveModel(LiveModel liveModel) {
        this.liveModel = liveModel;
    }

    public final void setLivePhotoModel(LivePhotoDraftModel livePhotoDraftModel) {
        this.livePhotoModel = livePhotoDraftModel;
    }

    public final void setMomentModel(NewMomentEnterEditParam newMomentEnterEditParam) {
        this.momentModel = newMomentEnterEditParam;
    }

    public final void setMvThemeCreationData(MvThemeCreationData mvThemeCreationData) {
        this.mvThemeCreationData = mvThemeCreationData;
    }

    public final void setNoteEditModel(NoteEditModel noteEditModel) {
        this.noteEditModel = noteEditModel;
    }

    public final void setOriginTextModel(EditOriginTextModel editOriginTextModel) {
        this.originTextModel = editOriginTextModel;
    }

    public final void setPixelPlasticModel(PixelPlasticModel pixelPlasticModel) {
        this.pixelPlasticModel = pixelPlasticModel;
    }

    public final void setRecordInspireModel(RecordInspireModel recordInspireModel) {
        this.recordInspireModel = recordInspireModel;
    }

    public final void setRestoreType(int i) {
        this.restoreType = i;
    }

    public final void setSaveLocalModel(SaveLocalModel saveLocalModel) {
        this.saveLocalModel = saveLocalModel;
    }

    public final void setShareToStoryModel(ShareToStoryModel shareToStoryModel) {
        this.shareToStoryModel = shareToStoryModel;
    }

    public final void setSingleCreationModel(SingleCreationModel singleCreationModel) {
        this.singleCreationModel = singleCreationModel;
    }

    public final void setSkipEditModel(SkipEditModel skipEditModel) {
        this.skipEditModel = skipEditModel;
    }

    public final void setAdvanceEditorModel(AdvanceEditorModel advanceEditorModel) {
        Intrinsics.checkNotNullParameter(advanceEditorModel, "<set-?>");
        this.advanceEditorModel = advanceEditorModel;
    }

    public final void setAnchorNoteModel(AnchorNoteModel anchorNoteModel) {
        Intrinsics.checkNotNullParameter(anchorNoteModel, "<set-?>");
        this.anchorNoteModel = anchorNoteModel;
    }

    public final void setBeautyModel(BeautyModel beautyModel) {
        Intrinsics.checkNotNullParameter(beautyModel, "<set-?>");
        this.beautyModel = beautyModel;
    }

    public final void setEditBeautyModel(EditBeautyModel editBeautyModel) {
        Intrinsics.checkNotNullParameter(editBeautyModel, "<set-?>");
        this.editBeautyModel = editBeautyModel;
    }

    public final void setEditChallengeModel(EditChallengeModel editChallengeModel) {
        Intrinsics.checkNotNullParameter(editChallengeModel, "<set-?>");
        this.editChallengeModel = editChallengeModel;
    }

    public final void setEditDuetModel(EditDuetModel editDuetModel) {
        Intrinsics.checkNotNullParameter(editDuetModel, "<set-?>");
        this.editDuetModel = editDuetModel;
    }

    public final void setEditGameModel(EditGameModel editGameModel) {
        Intrinsics.checkNotNullParameter(editGameModel, "<set-?>");
        this.editGameModel = editGameModel;
    }

    public final void setEditorData(InfiniProjectData infiniProjectData) {
        Intrinsics.checkNotNullParameter(infiniProjectData, "<set-?>");
        this.editorData = infiniProjectData;
    }

    public final void setHotSpotModel(HotSpotModel hotSpotModel) {
        Intrinsics.checkNotNullParameter(hotSpotModel, "<set-?>");
        this.hotSpotModel = hotSpotModel;
    }

    public final void setMiddleVideoModel(MiddleVideoModel middleVideoModel) {
        Intrinsics.checkNotNullParameter(middleVideoModel, "<set-?>");
        this.middleVideoModel = middleVideoModel;
    }

    public final void setMiniAppModel(InfiniMiniAppModel infiniMiniAppModel) {
        Intrinsics.checkNotNullParameter(infiniMiniAppModel, "<set-?>");
        this.miniAppModel = infiniMiniAppModel;
    }

    public final void setPassThroughData(InfiniPassThroughData infiniPassThroughData) {
        Intrinsics.checkNotNullParameter(infiniPassThroughData, "<set-?>");
        this.passThroughData = infiniPassThroughData;
    }

    public final void setPoiExtraModel(POIExtraModel pOIExtraModel) {
        Intrinsics.checkNotNullParameter(pOIExtraModel, "<set-?>");
        this.poiExtraModel = pOIExtraModel;
    }

    public final void setPublishMobData(InfiniPublishMobData infiniPublishMobData) {
        Intrinsics.checkNotNullParameter(infiniPublishMobData, "<set-?>");
        this.publishMobData = infiniPublishMobData;
    }

    public final void setRecordBeautyModel(RecordBeautyModel recordBeautyModel) {
        Intrinsics.checkNotNullParameter(recordBeautyModel, "<set-?>");
        this.recordBeautyModel = recordBeautyModel;
    }

    public final void setRecordPropModel(RecordPropModel recordPropModel) {
        Intrinsics.checkNotNullParameter(recordPropModel, "<set-?>");
        this.recordPropModel = recordPropModel;
    }

    public final void setRedPacketModel(RedPacketModel redPacketModel) {
        Intrinsics.checkNotNullParameter(redPacketModel, "<set-?>");
        this.redPacketModel = redPacketModel;
    }

    public final void setSafeData(InfiniSecurityData infiniSecurityData) {
        Intrinsics.checkNotNullParameter(infiniSecurityData, "<set-?>");
        this.safeData = infiniSecurityData;
    }

    public final void setScanModel(InfiniScanModel infiniScanModel) {
        Intrinsics.checkNotNullParameter(infiniScanModel, "<set-?>");
        this.scanModel = infiniScanModel;
    }

    public final void setShootModel(InfiniShootModel infiniShootModel) {
        Intrinsics.checkNotNullParameter(infiniShootModel, "<set-?>");
        this.shootModel = infiniShootModel;
    }

    public final void setThirdPartyShare(InfiniThirdPartyShareData infiniThirdPartyShareData) {
        Intrinsics.checkNotNullParameter(infiniThirdPartyShareData, "<set-?>");
        this.thirdPartyShare = infiniThirdPartyShareData;
    }

    public final void setTodoData(InfiniTodoData infiniTodoData) {
        Intrinsics.checkNotNullParameter(infiniTodoData, "<set-?>");
        this.todoData = infiniTodoData;
    }

    public final void setTtsAndVCRefIDsModel(TTSAndVCRefIDsModel tTSAndVCRefIDsModel) {
        Intrinsics.checkNotNullParameter(tTSAndVCRefIDsModel, "<set-?>");
        this.ttsAndVCRefIDsModel = tTSAndVCRefIDsModel;
    }

    public final void setUiConfigData(InfiniUiConfigData infiniUiConfigData) {
        Intrinsics.checkNotNullParameter(infiniUiConfigData, "<set-?>");
        this.uiConfigData = infiniUiConfigData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setCutSameEditData(CutSameEditData cutSameEditData) {
        super.setCutSameEditData(cutSameEditData);
        MvThemeCreationData mvThemeCreationData = this.mvThemeCreationData;
        if (mvThemeCreationData != null) {
            mvThemeCreationData.setMvCutSameData(cutSameEditData);
        }
    }

    public final void setMainBusinessContext(MainBusinessContext mainBusinessContext) {
        if (!Intrinsics.areEqual(this.a, mainBusinessContext)) {
            this.a = mainBusinessContext;
            super.setMainBusinessData(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setMainBusinessData(String str) {
        if (!TextUtils.equals(super.getMainBusinessData(), str)) {
            super.setMainBusinessData(str);
            try {
                this.a = null;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre10", "semaibusd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setPrivateType(int i, C1FTD trackInfo) {
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        EditPermissionModel editPermissionModel = getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C748930TJg.LJIIJ(i, trackInfo, editPermissionModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setQuickStoryModel(QuickStoryModel quickStoryModel, AwemePermissionModifierTag tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C748950TJi c748950TJi = C748950TJi.LIZIZ;
        QuickStoryModel quickStoryModel2 = this.quickStoryModel;
        String creationId = getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        if (c748950TJi.LJIJJLI(quickStoryModel2, quickStoryModel, new C1FTD(tag, creationId, C535410KsS.LIZ(tag.toString())))) {
            this.quickStoryModel = quickStoryModel;
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext
    public void setEditPermissionModel(EditPermissionModel editPermissionModel, AwemePermissionModifierTag tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (UploadPermissionChangeFallback.isEnable()) {
            String stackTraceString = Log.getStackTraceString(new Exception());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEditPermissionModel");
            sb.append(editPermissionModel);
            sb.append(", ");
            sb.append(stackTraceString);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            Lazy lazy = StoryPublishPermissionChecker.LIZ;
            if (StoryPublishPermissionChecker.LIZIZ()) {
                StoryPublishPermissionChecker.LIZJ.add(stackTraceString);
            }
        }
        C748950TJi c748950TJi = C748950TJi.LIZIZ;
        EditPermissionModel editPermissionModel2 = getEditPermissionModel();
        String creationId = getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        if (c748950TJi.LJIIJJI(editPermissionModel2, editPermissionModel, new C1FTD(tag, creationId, null))) {
            super.setEditPermissionModel(editPermissionModel, tag);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i);
        dest.writeParcelable(this.editorData, i);
        dest.writeSerializable(this.beautyModel);
        dest.writeParcelable(this.miniAppModel, i);
        dest.writeInt(this.restoreType);
        dest.writeSerializable(this.todoData);
        dest.writeSerializable(this.editChallengeModel);
        dest.writeSerializable(this.commentVideoModel);
        dest.writeSerializable(this.passThroughData);
        dest.writeSerializable(this.liveModel);
        dest.writeSerializable(this.editDuetModel);
        dest.writeSerializable(this.quickStoryModel);
        dest.writeSerializable(this.editGameModel);
        dest.writeParcelable(this.publishMobData, i);
        dest.writeSerializable(this.poiExtraModel);
        dest.writeSerializable(this.safeData);
        dest.writeSerializable(this.thirdPartyShare);
        dest.writeParcelable(this.shootModel, i);
        dest.writeSerializable(this.anchorNoteModel);
        dest.writeSerializable(this.middleVideoModel);
        dest.writeSerializable(this.hotSpotModel);
        dest.writeSerializable(this.redPacketModel);
        dest.writeSerializable(this.uiConfigData);
        dest.writeSerializable(this.imShareModel);
        dest.writeSerializable(this.shareToStoryModel);
        dest.writeSerializable(this.creation);
        dest.writeSerializable(this.ttsAndVCRefIDsModel);
        dest.writeSerializable(this.featureConfig);
        dest.writeSerializable(this.flowConfig);
        dest.writeSerializable(this.recordBeautyModel);
        dest.writeSerializable(this.editBeautyModel);
        dest.writeSerializable(this.recordPropModel);
        dest.writeSerializable(this.scanModel);
        dest.writeSerializable(this.audioAlgorithmModel);
        dest.writeSerializable(this.livePhotoModel);
        dest.writeSerializable(this.infiniPerformanceMonitorModel);
        dest.writeParcelable(getRecordModel(), i);
        dest.writeSerializable(this.ecModel);
        dest.writeSerializable(this.skipEditModel);
        dest.writeParcelable(this.mvThemeCreationData, i);
        dest.writeSerializable(this.noteEditModel);
        dest.writeParcelable(this.momentModel, i);
        dest.writeParcelable(this.pixelPlasticModel, i);
        dest.writeParcelable(this.advanceEditorModel, i);
        dest.writeSerializable(this.originTextModel);
        dest.writeParcelable(this.albumAutoFilmData, i);
        dest.writeParcelable(this.generalPostThemeData, i);
        dest.writeParcelable(this.singleCreationModel, i);
        dest.writeParcelable(this.recordInspireModel, i);
        dest.writeParcelable(this.demonstrationContent, i);
        dest.writeSerializable(this.albumLiveStatus);
    }
}
