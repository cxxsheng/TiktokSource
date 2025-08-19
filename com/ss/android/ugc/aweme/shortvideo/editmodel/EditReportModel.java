package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.edit.ShootStageModel;
import com.ss.android.ugc.aweme.shortvideo.model.HtsStickerInspireModel;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishMobConfig;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.ss.ugc.aweme.creative.ReportModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes9.dex */
public final class EditReportModel extends ReportModel {
    public String aigcSyncPropId;
    public String aigcType;
    public String bottomTabOnlyShow;
    public String canvasBaseColorType;
    public Integer coldStartPlayCnt;
    public String commentEnterFrom;
    public String commentEnterMethod;
    public String coverDiagnosisInfo;
    public Integer curRecordTab;
    public String currentEffect;
    public Boolean draftNoLanding;
    public int draftSaveFrom;
    public int duetOriginGroupDuration;
    public EditFrameStageModel editFrameStageModel;
    public boolean editPageShareBtn;
    public String editPageShareBtnType;
    public Boolean effectLazyLoad;
    public Long effectLazyLoadTime;
    public String effectSubTabName;
    public long effectUseTime;
    public String enterEditMethod;
    public String enterFrom;
    public String enterMethod;
    public String enterMethodAlbum;
    public Boolean enterRecordWithSticker;
    public Boolean enterRecordWithoutLogin;
    public long firstFrameTime;
    public String flashMobTitleFrom;
    public Integer forceAwemeType;
    public boolean hasReportXGPermission;
    public Boolean hasUsedCameraSwitch;
    public Boolean hasUsedFlash;
    public Boolean hasUsedQuickSave;
    public HtsStickerInspireModel htsStickerInspireModel;

    @SerializedName("im_record_social_effect_model")
    public IMSocialEffectReportModel imRecordSocialEffectModel;
    public Integer isDefaultProp;
    public boolean isDownloadMediaPicType;
    public boolean isFromJSB;
    public boolean isFromSchema;
    public String isPainted;
    public boolean isPreviewEnableV2;
    public boolean isQuickContinueRecord;
    public boolean isQuickSaveLocal;
    public Map<String, ? extends Object> logParams;
    public String materialSource;
    public MemoriesMobModel memoriesMobModel;
    public String musicPublishFrom;
    public Map<String, String> musicRecommendStickerMobParams;
    public String mvDetailType;
    public Anchor nonCommerceAnchor;
    public String originalPropId;
    public String photoSource;

    @SerializedName("preset_track_params_for_events")
    public Map<String, Map<String, String>> presetTrackParamsForEvents;
    public String propId;
    public String propImprPosition;
    public String propListId;
    public String propReqId;
    public String propSelectedFrom;
    public String propTabType;
    public String provider;
    public PublishMobConfig publishMobConfig;
    public boolean publishNoLanding;
    public PublishNoLandingStack publishNoLandingStack;
    public Long publishPageStayTimeFromCreate;
    public Long publishPageStayTimeFromPrePublish;
    public String publishPreviewType;
    public ArrayList<Pair<String, String>> publishTitleTemplate;
    public int quickSaveType;
    public String reactId;
    public boolean realFromDraft;
    public String recordDowngradeResolution;
    public RecordFrameStageModel recordFrameStageModel;
    public Integer requestCode;
    public String shootEntrance;
    public long shootEntranceTime;
    public ShootPlaylistAnchorConfig shootPlaylistAnchorConfig;
    public String shootPreviousTab;
    public ShootStageModel shootStageModel;
    public ArrayList<StickerSliderModel> sliderList;
    public String storyShootEntrance;
    public String templateType;
    public Triple<Boolean, Boolean, Boolean> textStickerInput;
    public String themeStickerId;
    public long toPickFrameStartTime;
    public String uploadMethod;
    public int veRecordDynamicControl;
    public ConcurrentHashMap<String, String> vegaAnchorTrackInfo;

    public final String getAigcSyncPropId() {
        return this.aigcSyncPropId;
    }

    public final String getAigcType() {
        return this.aigcType;
    }

    public final String getBottomTabOnlyShow() {
        return this.bottomTabOnlyShow;
    }

    public final String getCanvasBaseColorType() {
        return this.canvasBaseColorType;
    }

    public final Integer getColdStartPlayCnt() {
        return this.coldStartPlayCnt;
    }

    public final String getCommentEnterFrom() {
        return this.commentEnterFrom;
    }

    public final String getCommentEnterMethod() {
        return this.commentEnterMethod;
    }

    public final String getCoverDiagnosisInfo() {
        return this.coverDiagnosisInfo;
    }

    public final Integer getCurRecordTab() {
        return this.curRecordTab;
    }

    public final String getCurrentEffect() {
        return this.currentEffect;
    }

    public final Boolean getDraftNoLanding() {
        return this.draftNoLanding;
    }

    public final int getDraftSaveFrom() {
        return this.draftSaveFrom;
    }

    public final int getDuetOriginGroupDuration() {
        return this.duetOriginGroupDuration;
    }

    public final EditFrameStageModel getEditFrameStageModel() {
        return this.editFrameStageModel;
    }

    public final boolean getEditPageShareBtn() {
        return this.editPageShareBtn;
    }

    public final String getEditPageShareBtnType() {
        return this.editPageShareBtnType;
    }

    public final Boolean getEffectLazyLoad() {
        return this.effectLazyLoad;
    }

    public final Long getEffectLazyLoadTime() {
        return this.effectLazyLoadTime;
    }

    public final String getEffectSubTabName() {
        return this.effectSubTabName;
    }

    public final long getEffectUseTime() {
        return this.effectUseTime;
    }

    public final String getEnterEditMethod() {
        return this.enterEditMethod;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEnterMethodAlbum() {
        return this.enterMethodAlbum;
    }

    public final Boolean getEnterRecordWithSticker() {
        return this.enterRecordWithSticker;
    }

    public final Boolean getEnterRecordWithoutLogin() {
        return this.enterRecordWithoutLogin;
    }

    public final long getFirstFrameTime() {
        return this.firstFrameTime;
    }

    public final String getFlashMobTitleFrom() {
        return this.flashMobTitleFrom;
    }

    public final Integer getForceAwemeType() {
        return this.forceAwemeType;
    }

    public final boolean getHasReportXGPermission() {
        return this.hasReportXGPermission;
    }

    public final Boolean getHasUsedCameraSwitch() {
        return this.hasUsedCameraSwitch;
    }

    public final Boolean getHasUsedFlash() {
        return this.hasUsedFlash;
    }

    public final Boolean getHasUsedQuickSave() {
        return this.hasUsedQuickSave;
    }

    public final HtsStickerInspireModel getHtsStickerInspireModel() {
        return this.htsStickerInspireModel;
    }

    public final IMSocialEffectReportModel getImRecordSocialEffectModel() {
        return this.imRecordSocialEffectModel;
    }

    public final Map<String, Object> getLogParams() {
        return this.logParams;
    }

    public final String getMaterialSource() {
        return this.materialSource;
    }

    public final MemoriesMobModel getMemoriesMobModel() {
        return this.memoriesMobModel;
    }

    public final String getMusicPublishFrom() {
        return this.musicPublishFrom;
    }

    public final Map<String, String> getMusicRecommendStickerMobParams() {
        return this.musicRecommendStickerMobParams;
    }

    public final String getMvDetailType() {
        return this.mvDetailType;
    }

    public final Anchor getNonCommerceAnchor() {
        return this.nonCommerceAnchor;
    }

    public final String getOriginalPropId() {
        return this.originalPropId;
    }

    public final String getPhotoSource() {
        return this.photoSource;
    }

    public final Map<String, Map<String, String>> getPresetTrackParamsForEvents() {
        return this.presetTrackParamsForEvents;
    }

    public final String getPropId() {
        return this.propId;
    }

    public final String getPropImprPosition() {
        return this.propImprPosition;
    }

    public final String getPropListId() {
        return this.propListId;
    }

    public final String getPropReqId() {
        return this.propReqId;
    }

    public final String getPropSelectedFrom() {
        return this.propSelectedFrom;
    }

    public final String getPropTabType() {
        return this.propTabType;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final PublishMobConfig getPublishMobConfig() {
        return this.publishMobConfig;
    }

    public final boolean getPublishNoLanding() {
        return this.publishNoLanding;
    }

    public final PublishNoLandingStack getPublishNoLandingStack() {
        return this.publishNoLandingStack;
    }

    public final Long getPublishPageStayTimeFromCreate() {
        return this.publishPageStayTimeFromCreate;
    }

    public final Long getPublishPageStayTimeFromPrePublish() {
        return this.publishPageStayTimeFromPrePublish;
    }

    public final String getPublishPreviewType() {
        return this.publishPreviewType;
    }

    public final ArrayList<Pair<String, String>> getPublishTitleTemplate() {
        return this.publishTitleTemplate;
    }

    public final int getQuickSaveType() {
        return this.quickSaveType;
    }

    public final String getReactId() {
        return this.reactId;
    }

    public final boolean getRealFromDraft() {
        return this.realFromDraft;
    }

    public final String getRecordDowngradeResolution() {
        return this.recordDowngradeResolution;
    }

    public final RecordFrameStageModel getRecordFrameStageModel() {
        return this.recordFrameStageModel;
    }

    public final Integer getRequestCode() {
        return this.requestCode;
    }

    public final String getShootEntrance() {
        return this.shootEntrance;
    }

    public final long getShootEntranceTime() {
        return this.shootEntranceTime;
    }

    public final ShootPlaylistAnchorConfig getShootPlaylistAnchorConfig() {
        return this.shootPlaylistAnchorConfig;
    }

    public final String getShootPreviousTab() {
        return this.shootPreviousTab;
    }

    public final ShootStageModel getShootStageModel() {
        return this.shootStageModel;
    }

    public final ArrayList<StickerSliderModel> getSliderList() {
        return this.sliderList;
    }

    public final String getStoryShootEntrance() {
        return this.storyShootEntrance;
    }

    public final String getTemplateType() {
        return this.templateType;
    }

    public final Triple<Boolean, Boolean, Boolean> getTextStickerInput() {
        return this.textStickerInput;
    }

    public final String getThemeStickerId() {
        return this.themeStickerId;
    }

    public final long getToPickFrameStartTime() {
        return this.toPickFrameStartTime;
    }

    public final String getUploadMethod() {
        return this.uploadMethod;
    }

    public final int getVeRecordDynamicControl() {
        return this.veRecordDynamicControl;
    }

    public final ConcurrentHashMap<String, String> getVegaAnchorTrackInfo() {
        return this.vegaAnchorTrackInfo;
    }

    public final Integer isDefaultProp() {
        return this.isDefaultProp;
    }

    public final boolean isDownloadMediaPicType() {
        return this.isDownloadMediaPicType;
    }

    public final boolean isFromJSB() {
        return this.isFromJSB;
    }

    public final boolean isFromSchema() {
        return this.isFromSchema;
    }

    public final String isPainted() {
        return this.isPainted;
    }

    public final boolean isPreviewEnableV2() {
        return this.isPreviewEnableV2;
    }

    public final boolean isQuickContinueRecord() {
        return this.isQuickContinueRecord;
    }

    public final boolean isQuickSaveLocal() {
        return this.isQuickSaveLocal;
    }

    public EditReportModel() {
        CreativeRecommendMobModel curRecommendMobModel;
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, null, null, null, null, null, null, null, null);
        try {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IFoundationAVService iFoundationAVService = (IFoundationAVService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IFoundationAVService.class));
            if (iFoundationAVService != null) {
                curRecommendMobModel = iFoundationAVService.getCurRecommendMobModel();
            } else {
                curRecommendMobModel = null;
            }
            try {
                setCreativeRecommendmobModel(curRecommendMobModel);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi4.edi39", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                this.storyShootEntrance = "";
                this.enterMethodAlbum = "";
                this.enterFrom = "";
                this.enterMethod = "";
                this.templateType = "";
                this.shootEntrance = "";
                this.musicPublishFrom = "";
                this.photoSource = "";
                this.materialSource = "";
                this.bottomTabOnlyShow = "";
                this.themeStickerId = "";
                this.enterEditMethod = "";
                this.aigcSyncPropId = "";
                Boolean bool = Boolean.FALSE;
                this.enterRecordWithoutLogin = bool;
                this.publishPreviewType = "";
                this.draftSaveFrom = -2;
                this.commentEnterFrom = "";
                this.commentEnterMethod = "";
                this.reactId = "";
                this.currentEffect = "";
                this.isPainted = "0";
                this.flashMobTitleFrom = "auto";
                this.textStickerInput = new Triple<>(bool, bool, bool);
                this.mvDetailType = "";
                this.vegaAnchorTrackInfo = new ConcurrentHashMap<>();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        this.storyShootEntrance = "";
        this.enterMethodAlbum = "";
        this.enterFrom = "";
        this.enterMethod = "";
        this.templateType = "";
        this.shootEntrance = "";
        this.musicPublishFrom = "";
        this.photoSource = "";
        this.materialSource = "";
        this.bottomTabOnlyShow = "";
        this.themeStickerId = "";
        this.enterEditMethod = "";
        this.aigcSyncPropId = "";
        Boolean bool2 = Boolean.FALSE;
        this.enterRecordWithoutLogin = bool2;
        this.publishPreviewType = "";
        this.draftSaveFrom = -2;
        this.commentEnterFrom = "";
        this.commentEnterMethod = "";
        this.reactId = "";
        this.currentEffect = "";
        this.isPainted = "0";
        this.flashMobTitleFrom = "auto";
        this.textStickerInput = new Triple<>(bool2, bool2, bool2);
        this.mvDetailType = "";
        this.vegaAnchorTrackInfo = new ConcurrentHashMap<>();
    }

    public final void setAigcSyncPropId(String str) {
        this.aigcSyncPropId = str;
    }

    public final void setAigcType(String str) {
        this.aigcType = str;
    }

    public final void setCanvasBaseColorType(String str) {
        this.canvasBaseColorType = str;
    }

    public final void setColdStartPlayCnt(Integer num) {
        this.coldStartPlayCnt = num;
    }

    public final void setCommentEnterFrom(String str) {
        this.commentEnterFrom = str;
    }

    public final void setCommentEnterMethod(String str) {
        this.commentEnterMethod = str;
    }

    public final void setCoverDiagnosisInfo(String str) {
        this.coverDiagnosisInfo = str;
    }

    public final void setCurRecordTab(Integer num) {
        this.curRecordTab = num;
    }

    public final void setDefaultProp(Integer num) {
        this.isDefaultProp = num;
    }

    public final void setDownloadMediaPicType(boolean z) {
        this.isDownloadMediaPicType = z;
    }

    public final void setDraftNoLanding(Boolean bool) {
        this.draftNoLanding = bool;
    }

    public final void setDraftSaveFrom(int i) {
        this.draftSaveFrom = i;
    }

    public final void setDuetOriginGroupDuration(int i) {
        this.duetOriginGroupDuration = i;
    }

    public final void setEditFrameStageModel(EditFrameStageModel editFrameStageModel) {
        this.editFrameStageModel = editFrameStageModel;
    }

    public final void setEditPageShareBtn(boolean z) {
        this.editPageShareBtn = z;
    }

    public final void setEditPageShareBtnType(String str) {
        this.editPageShareBtnType = str;
    }

    public final void setEffectLazyLoad(Boolean bool) {
        this.effectLazyLoad = bool;
    }

    public final void setEffectLazyLoadTime(Long l) {
        this.effectLazyLoadTime = l;
    }

    public final void setEffectSubTabName(String str) {
        this.effectSubTabName = str;
    }

    public final void setEffectUseTime(long j) {
        this.effectUseTime = j;
    }

    public final void setEnterRecordWithSticker(Boolean bool) {
        this.enterRecordWithSticker = bool;
    }

    public final void setFirstFrameTime(long j) {
        this.firstFrameTime = j;
    }

    public final void setForceAwemeType(Integer num) {
        this.forceAwemeType = num;
    }

    public final void setFromJSB(boolean z) {
        this.isFromJSB = z;
    }

    public final void setFromSchema(boolean z) {
        this.isFromSchema = z;
    }

    public final void setHasReportXGPermission(boolean z) {
        this.hasReportXGPermission = z;
    }

    public final void setHasUsedCameraSwitch(Boolean bool) {
        this.hasUsedCameraSwitch = bool;
    }

    public final void setHasUsedFlash(Boolean bool) {
        this.hasUsedFlash = bool;
    }

    public final void setHasUsedQuickSave(Boolean bool) {
        this.hasUsedQuickSave = bool;
    }

    public final void setHtsStickerInspireModel(HtsStickerInspireModel htsStickerInspireModel) {
        this.htsStickerInspireModel = htsStickerInspireModel;
    }

    public final void setImRecordSocialEffectModel(IMSocialEffectReportModel iMSocialEffectReportModel) {
        this.imRecordSocialEffectModel = iMSocialEffectReportModel;
    }

    public final void setLogParams(Map<String, ? extends Object> map) {
        this.logParams = map;
    }

    public final void setMemoriesMobModel(MemoriesMobModel memoriesMobModel) {
        this.memoriesMobModel = memoriesMobModel;
    }

    public final void setMusicRecommendStickerMobParams(Map<String, String> map) {
        this.musicRecommendStickerMobParams = map;
    }

    public final void setNonCommerceAnchor(Anchor anchor) {
        this.nonCommerceAnchor = anchor;
    }

    public final void setOriginalPropId(String str) {
        this.originalPropId = str;
    }

    public final void setPresetTrackParamsForEvents(Map<String, Map<String, String>> map) {
        this.presetTrackParamsForEvents = map;
    }

    public final void setPreviewEnableV2(boolean z) {
        this.isPreviewEnableV2 = z;
    }

    public final void setPropId(String str) {
        this.propId = str;
    }

    public final void setPropImprPosition(String str) {
        this.propImprPosition = str;
    }

    public final void setPropListId(String str) {
        this.propListId = str;
    }

    public final void setPropReqId(String str) {
        this.propReqId = str;
    }

    public final void setPropSelectedFrom(String str) {
        this.propSelectedFrom = str;
    }

    public final void setPropTabType(String str) {
        this.propTabType = str;
    }

    public final void setProvider(String str) {
        this.provider = str;
    }

    public final void setPublishMobConfig(PublishMobConfig publishMobConfig) {
        this.publishMobConfig = publishMobConfig;
    }

    public final void setPublishNoLanding(boolean z) {
        this.publishNoLanding = z;
    }

    public final void setPublishNoLandingStack(PublishNoLandingStack publishNoLandingStack) {
        this.publishNoLandingStack = publishNoLandingStack;
    }

    public final void setPublishPageStayTimeFromCreate(Long l) {
        this.publishPageStayTimeFromCreate = l;
    }

    public final void setPublishPageStayTimeFromPrePublish(Long l) {
        this.publishPageStayTimeFromPrePublish = l;
    }

    public final void setPublishPreviewType(String str) {
        this.publishPreviewType = str;
    }

    public final void setPublishTitleTemplate(ArrayList<Pair<String, String>> arrayList) {
        this.publishTitleTemplate = arrayList;
    }

    public final void setQuickContinueRecord(boolean z) {
        this.isQuickContinueRecord = z;
    }

    public final void setQuickSaveLocal(boolean z) {
        this.isQuickSaveLocal = z;
    }

    public final void setQuickSaveType(int i) {
        this.quickSaveType = i;
    }

    public final void setReactId(String str) {
        this.reactId = str;
    }

    public final void setRealFromDraft(boolean z) {
        this.realFromDraft = z;
    }

    public final void setRecordDowngradeResolution(String str) {
        this.recordDowngradeResolution = str;
    }

    public final void setRecordFrameStageModel(RecordFrameStageModel recordFrameStageModel) {
        this.recordFrameStageModel = recordFrameStageModel;
    }

    public final void setRequestCode(Integer num) {
        this.requestCode = num;
    }

    public final void setShootEntranceTime(long j) {
        this.shootEntranceTime = j;
    }

    public final void setShootPlaylistAnchorConfig(ShootPlaylistAnchorConfig shootPlaylistAnchorConfig) {
        this.shootPlaylistAnchorConfig = shootPlaylistAnchorConfig;
    }

    public final void setShootPreviousTab(String str) {
        this.shootPreviousTab = str;
    }

    public final void setShootStageModel(ShootStageModel shootStageModel) {
        this.shootStageModel = shootStageModel;
    }

    public final void setSliderList(ArrayList<StickerSliderModel> arrayList) {
        this.sliderList = arrayList;
    }

    public final void setToPickFrameStartTime(long j) {
        this.toPickFrameStartTime = j;
    }

    public final void setUploadMethod(String str) {
        this.uploadMethod = str;
    }

    public final void setVeRecordDynamicControl(int i) {
        this.veRecordDynamicControl = i;
    }

    public final void setBottomTabOnlyShow(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bottomTabOnlyShow = str;
    }

    public final void setCurrentEffect(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentEffect = str;
    }

    public final void setEnterEditMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterEditMethod = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setEnterMethodAlbum(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethodAlbum = str;
    }

    public final void setFlashMobTitleFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flashMobTitleFrom = str;
    }

    public final void setMaterialSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.materialSource = str;
    }

    public final void setMusicPublishFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicPublishFrom = str;
    }

    public final void setMvDetailType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mvDetailType = str;
    }

    public final void setPainted(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isPainted = str;
    }

    public final void setPhotoSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photoSource = str;
    }

    public final void setShootEntrance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootEntrance = str;
    }

    public final void setStoryShootEntrance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.storyShootEntrance = str;
    }

    public final void setTemplateType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.templateType = str;
    }

    public final void setTextStickerInput(Triple<Boolean, Boolean, Boolean> triple) {
        Intrinsics.checkNotNullParameter(triple, "<set-?>");
        this.textStickerInput = triple;
    }

    public final void setThemeStickerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.themeStickerId = str;
    }

    public final void setVegaAnchorTrackInfo(ConcurrentHashMap<String, String> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.vegaAnchorTrackInfo = concurrentHashMap;
    }

    public final void recordLoginStatus(boolean z) {
        Boolean bool = this.enterRecordWithoutLogin;
        boolean z2 = false;
        if ((bool != null && bool.booleanValue()) || !z) {
            z2 = true;
        }
        this.enterRecordWithoutLogin = Boolean.valueOf(z2);
    }
}
