package com.ss.android.ugc.aweme.external.ui;

import O.O;
import X.C0GU1;
import X.C0K3V;
import X.C0L8U;
import X.C0LLI;
import X.C0MDO;
import X.C0RQG;
import X.C0RQI;
import X.C0RQU;
import X.C0RZI;
import X.C0SH1;
import X.C1339120kqJ;
import X.C1346200l1j;
import X.C1346280l1r;
import X.C1403505Uo;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2318591FiY;
import X.C417920GKd;
import X.C418520GMl;
import X.C418540GMn;
import X.C420420GTt;
import X.C423330Gc4;
import X.C427410Gie;
import X.C427420Gif;
import X.C429380Glp;
import X.C430240GnD;
import X.C432510Gqs;
import X.C544300LGf;
import X.C701580RXd;
import X.C701690RXo;
import X.C702250RZs;
import X.C702680RaZ;
import X.C708030RjC;
import X.C708680RkF;
import X.C765500Tth;
import X.InterfaceC434190Gta;
import X.InterfaceC497690JWy;
import X.InterfaceC753170TZo;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AIGCInitialNavigationPage;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.album.check.LocalVideoLegalChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.external.ConfigServiceImpl;
import com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$splitVideoAudioSuspend$2$splitParams$1$mobSplit$1;
import com.ss.android.ugc.aweme.feed.bottombar.provider.ULikeSyncPhotoEnableEditMusicExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mvtheme.cutsame.CutSameParams;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ISDKService;
import com.ss.android.ugc.aweme.services.SDKServiceImpl;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.SplitParams;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.external.ui.AICreationConfig;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.ChangeBanMusicConfig;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.DuetConfig;
import com.ss.android.ugc.aweme.services.external.ui.EffectConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.InspireConfig;
import com.ss.android.ugc.aweme.services.external.ui.LiveParams;
import com.ss.android.ugc.aweme.services.external.ui.MiniAppConfig;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.video.VideoRecordEntranceServiceImpl;
import com.ss.android.ugc.aweme.setting.DeleteEffectMetaInfoAndEffectImage;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughDataForMob;
import com.ss.android.ugc.aweme.shortvideo.infini.music.ReplaceMusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.GameDuetResource;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.specialplus.SpecialPlusServiceImpl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.OriginalAudioStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dmt.av.video.superentrance.SuperEntranceServiceImpl;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.ALambdaS33S0301000_9;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.android.HandlerDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public abstract class RecordServiceBaseImpl implements IRecordService {
    public final C701690RXo LIZ;
    public final SDKServiceImpl LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public void cancelCutSame() {
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public void startCutSame(Activity activity, CutSameParams cutSameParams, InterfaceC434190Gta interfaceC434190Gta) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e1, code lost:
    
        if (r6 != null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef A[PHI: r5
      0x00ef: PHI (r5v1 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
      (r5v0 com.ss.android.ugc.effectmanager.effect.model.Effect)
      (r5v2 com.ss.android.ugc.effectmanager.effect.model.Effect)
      (r5v3 com.ss.android.ugc.effectmanager.effect.model.Effect)
     binds: [B:45:0x00d3, B:54:0x00ed, B:49:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019c  */
    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRecord(final android.app.Activity r15, final com.ss.android.ugc.aweme.services.composer.common.Creation r16, final com.ss.android.ugc.aweme.shortvideo.model.MusicModel r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl.startRecord(android.app.Activity, com.ss.android.ugc.aweme.services.composer.common.Creation, com.ss.android.ugc.aweme.shortvideo.model.MusicModel, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v178, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final Intent basicIntent(RecordConfig config) {
        String trackingParams;
        String enterFrom;
        int iIntValue;
        EffectConfig effectConfig;
        Set<Map.Entry<String, String>> setEntrySet;
        Set<Map.Entry<String, String>> setEntrySet2;
        FlashMobExtraData flashMobExtraData;
        Intrinsics.checkNotNullParameter(config, "config");
        Intent intent = new Intent();
        String shootPreviousPage = config.getShootPreviousPage();
        if (shootPreviousPage != null) {
            intent.putExtra("shoot_previous_page", shootPreviousPage);
        }
        intent.putExtra("is_duet_sing_in_client", config.isDuetSingInClient());
        Boolean clearDialogShowNeeded = config.getClearDialogShowNeeded();
        if (clearDialogShowNeeded != null) {
            intent.putExtra("extra_clear_dialog_show_needed", clearDialogShowNeeded.booleanValue());
        }
        Boolean startInspireWhenEnter = config.getStartInspireWhenEnter();
        if (startInspireWhenEnter != null) {
            intent.putExtra("extra_start_inspire_right_now", startInspireWhenEnter.booleanValue());
        }
        Integer presentAlbum = config.getPresentAlbum();
        if (presentAlbum != null) {
            intent.putExtra("present_album", presentAlbum.intValue());
        }
        String preferedPickBtnTitle = config.getPreferedPickBtnTitle();
        if (preferedPickBtnTitle != null) {
            intent.putExtra("prefered_pick_btn_title", preferedPickBtnTitle);
        }
        String shootway = config.getShootway();
        if (shootway != null) {
            intent.putExtra("shoot_way", shootway);
        }
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setShootWay(config.getShootway());
        editReportModel.setContentSource(config.getContentSource());
        editReportModel.setContentType(config.getContentType());
        String enterFrom2 = config.getEnterFrom();
        if (enterFrom2 == null) {
            enterFrom2 = "";
        }
        editReportModel.setEnterFrom(enterFrom2);
        String enterMethod = config.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        editReportModel.setEnterMethod(enterMethod);
        editReportModel.setShootEnterFrom(config.getShootEnterFrom());
        editReportModel.setShootEnterMethod(config.getShootEnterMethod());
        editReportModel.setPassthoughMobParams(config.getPassThroughMobParams());
        editReportModel.setSelectedMethod(config.getNewSelectedMethod());
        editReportModel.setSearchClueId(config.getClueId());
        MagicReportData magicReportData = config.getMagicReportData();
        editReportModel.setMagic3(magicReportData != null ? DataTransferHelperKt.LIZLLL(magicReportData) : null);
        editReportModel.setActivityMobJson(C708680RkF.LIZ(config));
        String activityMobJsonContent = config.getActivityMobJsonContent();
        if ((activityMobJsonContent == null || activityMobJsonContent.length() == 0) && (trackingParams = config.getTrackingParams()) != null && trackingParams.length() != 0) {
            editReportModel.setActivityMobJson(C708680RkF.LIZIZ(config));
        }
        editReportModel.setActivityMobJson(C544300LGf.LIZ(editReportModel.getActivityMobJson(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_shoot_page_auto_play", 0))));
        String shootEnterFrom = editReportModel.getShootEnterFrom();
        if ((shootEnterFrom == null || StringsKt__StringsKt.isBlank(shootEnterFrom)) && (enterFrom = config.getEnterFrom()) != null && !StringsKt__StringsKt.isBlank(enterFrom)) {
            editReportModel.setShootEnterFrom(config.getEnterFrom());
        }
        editReportModel.setActivityExtraJson(config.getActivityExtraJsonContent());
        editReportModel.setActivityFeedJson(config.getActivityFeedJsonContent());
        String diaryActivity = config.getDiaryActivity();
        editReportModel.setLiteVideoDiaryModel(diaryActivity != null ? C708030RjC.LIZ(diaryActivity) : null);
        String bottomTabOnlyShow = config.getBottomTabOnlyShow();
        if (bottomTabOnlyShow == null) {
            bottomTabOnlyShow = "";
        }
        editReportModel.setBottomTabOnlyShow(bottomTabOnlyShow);
        editReportModel.setTrackParams(config.getTrackingParams());
        String musicPublishFrom = config.getMusicPublishFrom();
        if (musicPublishFrom == null) {
            musicPublishFrom = "";
        }
        editReportModel.setMusicPublishFrom(musicPublishFrom);
        String templateType = config.getTemplateType();
        if (templateType == null) {
            templateType = "";
        }
        editReportModel.setTemplateType(templateType);
        String shootEntrance = config.getShootEntrance();
        if (shootEntrance == null) {
            shootEntrance = "";
        }
        editReportModel.setShootEntrance(shootEntrance);
        String propReqId = config.getPropReqId();
        if (propReqId == null) {
            propReqId = "";
        }
        editReportModel.setPropReqId(propReqId);
        String propListId = config.getPropListId();
        if (propListId == null) {
            propListId = "";
        }
        editReportModel.setPropListId(propListId);
        int iIsDefaultProp = config.isDefaultProp();
        if (iIsDefaultProp == null) {
            iIsDefaultProp = 0;
        }
        editReportModel.setDefaultProp(iIsDefaultProp);
        editReportModel.setNonCommerceAnchor(config.getNonCommerceAnchor());
        String reactId = config.getReactId();
        if (reactId == null) {
            reactId = "";
        }
        editReportModel.setReactId(reactId);
        SearchParams searchParams = config.getSearchParams();
        if (searchParams != null) {
            editReportModel.setSearchParams(searchParams);
        }
        String publishReason = config.getPublishReason();
        if (publishReason == null) {
            publishReason = "";
        }
        editReportModel.setPublishReason(publishReason);
        editReportModel.setFromSchema(config.isFromSchema());
        editReportModel.setFromJSB(config.isFromJSB());
        editReportModel.setPublishNoLandingStack(config.getLandingStack());
        editReportModel.setShootPlaylistAnchorConfig(config.getShootPlaylistAnchorConfig());
        editReportModel.setHotMusicChartParams(LIZJ(config.getMusicChartParams()));
        editReportModel.setHtsStickerInspireModel(config.getHtsStickerInspireModel());
        String mvDetailType = config.getMvDetailType();
        if (mvDetailType == null) {
            mvDetailType = "";
        }
        editReportModel.setMvDetailType(mvDetailType);
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        String enterDetailMethod = config.getEnterDetailMethod();
        editReportModel.setEnterDetailMethod(enterDetailMethod != null ? enterDetailMethod : "");
        C702680RaZ.LJIIIIZZ(intent, editReportModel);
        intent.putExtra("extra_continue_edit_scene", config.getContinueEditScene());
        Integer propCardPosition = config.getPropCardPosition();
        if (propCardPosition != null) {
            intent.putExtra("extra_prop_card_position", propCardPosition.intValue());
        }
        String shootEnterFrom2 = config.getShootEnterFrom();
        if (shootEnterFrom2 != null) {
            intent.putExtra("shoot_enter_from", shootEnterFrom2);
        }
        String shootEnterMethod = config.getShootEnterMethod();
        if (shootEnterMethod != null) {
            intent.putExtra("shoot_enter_method", shootEnterMethod);
        }
        Map<String, String> passThroughMobParams = config.getPassThroughMobParams();
        Intrinsics.checkNotNull(passThroughMobParams, "null cannot be cast to non-null type java.io.Serializable");
        intent.putExtra("pass_through_mob_params", (Serializable) passThroughMobParams);
        String enterFrom3 = config.getEnterFrom();
        if (enterFrom3 != null) {
            intent.putExtra("enter_from", enterFrom3);
        }
        String musicOrigin = config.getMusicOrigin();
        if (musicOrigin != null) {
            intent.putExtra("music_origin", musicOrigin);
        }
        String creationId = config.getCreationId();
        if (creationId != null) {
            intent.putExtra("creation_id", creationId);
        }
        intent.putExtra("restore", config.getRestoreType());
        intent.putExtra("edit_page_button_style", config.getEditPageButtonStyle());
        intent.putExtra("creation_params_config", config.getMCreationParamsConfig());
        intent.putExtra("is_today_in_past", config.isTodayInPast());
        intent.putExtra("publish_reason", config.getPublishReason());
        intent.putExtra("need_refresh_filter_data", config.getPrepareFilter());
        Pair<String, String> mentionUser = config.getMentionUser();
        if (mentionUser != null) {
            intent.putExtra("extra_mention_uid", mentionUser.getFirst());
            intent.putExtra("extra_mention_user_name", mentionUser.getSecond());
        }
        String previousPage = config.getPreviousPage();
        if (previousPage != null) {
            intent.putExtra("extra_previous_page", previousPage);
        }
        CommerceModel commerceModel = config.getCommerceModel();
        if (commerceModel != null) {
            C702680RaZ.LJII(intent, commerceModel);
        }
        String hintToast = config.getHintToast();
        if (hintToast != null) {
            intent.putExtra("hint_toast", hintToast);
        }
        String sticker = config.getSticker();
        if (sticker != null) {
            intent.putExtra("sticker_id", sticker);
        }
        String strIsFilterBusniessSticker = config.isFilterBusniessSticker();
        if (strIsFilterBusniessSticker != null) {
            intent.putExtra("filter_business_sticker", strIsFilterBusniessSticker);
        }
        Long videoDownloadDuration = config.getVideoDownloadDuration();
        if (videoDownloadDuration != null) {
            intent.putExtra("video_download_duration", videoDownloadDuration.longValue());
        }
        Long effectDownloadDuration = config.getEffectDownloadDuration();
        if (effectDownloadDuration != null) {
            intent.putExtra("effect_download_duration", effectDownloadDuration.longValue());
        }
        Long musicDownloadDuration = config.getMusicDownloadDuration();
        if (musicDownloadDuration != null) {
            intent.putExtra("music_download_duration", musicDownloadDuration.longValue());
        }
        Long startRecordTime = config.getStartRecordTime();
        if (startRecordTime != null) {
            intent.putExtra("extra_start_record_time", startRecordTime.longValue());
        }
        String imageTemplateId = config.getImageTemplateId();
        if (imageTemplateId != null) {
            intent.putExtra("image_template_id", imageTemplateId);
        }
        Long decompressTime = config.getDecompressTime();
        if (decompressTime != null) {
            intent.putExtra("extra_decompress_time", decompressTime.longValue());
        }
        Boolean presetSticker = config.getPresetSticker();
        if (presetSticker != null) {
            intent.putExtra("use_preset_sticker_at_first", presetSticker.booleanValue());
        }
        Boolean autoOpenUploadPage = config.getAutoOpenUploadPage();
        if (autoOpenUploadPage != null) {
            intent.putExtra("auto_open_upload_page", autoOpenUploadPage.booleanValue());
        }
        String liveDuetPath = config.getLiveDuetPath();
        if (liveDuetPath != null) {
            intent.putExtra("live_duet_path", liveDuetPath);
        }
        Integer translationType = config.getTranslationType();
        if (translationType != null) {
            intent.putExtra("translation_type", translationType.intValue());
        }
        String activityId = config.getActivityId();
        if (activityId != null) {
            intent.putExtra("activity_id", activityId);
        }
        String topic = config.getTopic();
        if (topic != null) {
            intent.putExtra(MiPushMessage.KEY_TOPIC, topic);
        }
        String taskToken = config.getTaskToken();
        if (taskToken != null) {
            intent.putExtra("task_token", taskToken);
        }
        Boolean permissionActivityRequired = config.getPermissionActivityRequired();
        if (permissionActivityRequired != null) {
            intent.putExtra("extra_need_permission_activity", permissionActivityRequired.booleanValue());
        }
        Boolean fromMain = config.getFromMain();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(fromMain, bool)) {
            intent.putExtra("from", "main");
        }
        Boolean fromSystem = config.getFromSystem();
        if (fromSystem != null) {
            intent.putExtra("enter_record_directly_from_system", fromSystem.booleanValue());
        }
        Boolean fromOtherPlatform = config.getFromOtherPlatform();
        if (fromOtherPlatform != null) {
            intent.putExtra("enter_record_from_other_platform", fromOtherPlatform.booleanValue());
        }
        Boolean autoStartRecording = config.getAutoStartRecording();
        if (autoStartRecording != null) {
            intent.putExtra("auto_start_recording", autoStartRecording.booleanValue());
        }
        Integer cameraFacing = config.getCameraFacing();
        if (cameraFacing != null) {
            intent.putExtra("extra_camera_facing", cameraFacing.intValue());
        }
        ArrayList<String> stickers = config.getStickers();
        if (stickers != null) {
            intent.putStringArrayListExtra("reuse_sticker_ids", stickers);
        }
        String musicPath = config.getMusicPath();
        if (musicPath != null) {
            intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, musicPath);
        }
        String musicSticker = config.getMusicSticker();
        if (musicSticker != null) {
            intent.putExtra("music_reuse_sticker_id", musicSticker);
        }
        String stickerWithMusicFilePath = config.getStickerWithMusicFilePath();
        if (stickerWithMusicFilePath != null) {
            intent.putExtra("sticker_with_music_file_path", stickerWithMusicFilePath);
        }
        Effect musicWithStickerEffect = config.getMusicWithStickerEffect();
        if (musicWithStickerEffect != null) {
            Intrinsics.checkNotNull(musicWithStickerEffect, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("music_with_sticker_effect", (Parcelable) musicWithStickerEffect);
        }
        Music stickerMusic = config.getStickerMusic();
        if (stickerMusic != null) {
            intent.putExtra("sticker_music", (Serializable) stickerMusic);
        }
        String musicId = config.getMusicId();
        if (musicId != null) {
            intent.putExtra("music_id", musicId);
        }
        String fromMusicIdVideo = config.getFromMusicIdVideo();
        if (fromMusicIdVideo != null) {
            intent.putExtra("from_music_id_video", fromMusicIdVideo);
        }
        String fromPropIdVideo = config.getFromPropIdVideo();
        if (fromPropIdVideo != null) {
            intent.putExtra("from_prop_id_video", fromPropIdVideo);
        }
        String challengeId = config.getChallengeId();
        if (challengeId != null) {
            intent.putExtra("challenge_id", challengeId);
        }
        String challengeIds = config.getChallengeIds();
        if (challengeIds != null) {
            intent.putExtra("av_challenge_list", challengeIds);
        }
        Challenge challenge = config.getChallenge();
        if (challenge != null) {
            AVChallenge aVChallengeTranformMusicModelToChallenge = C2317371Fga.LJII.tranformMusicModelToChallenge(challenge);
            Intrinsics.checkNotNull(aVChallengeTranformMusicModelToChallenge, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("extra_open_record_challenge", (Serializable) aVChallengeTranformMusicModelToChallenge);
        }
        ChallengeCenter challengesCenter = config.getChallengesCenter();
        if (challengesCenter != null) {
            Intrinsics.checkNotNull(challengesCenter, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("challenge_center", (Serializable) challengesCenter);
        }
        String extraPublishTagNames = config.getExtraPublishTagNames();
        if (extraPublishTagNames != null) {
            intent.putExtra("extra_publish_tag_names", extraPublishTagNames);
        }
        String autoUseMusic = config.getAutoUseMusic();
        if (autoUseMusic != null) {
            intent.putExtra("direct_use_sticker_music", autoUseMusic);
        }
        String autoUseSticker = config.getAutoUseSticker();
        if (autoUseSticker != null) {
            intent.putExtra("first_face_sticker", autoUseSticker);
        }
        Boolean showPreloading = config.getShowPreloading();
        if (showPreloading != null) {
            intent.putExtra("show_pre_loading", showPreloading.booleanValue());
        }
        Boolean enableAutoApplyEffect = config.getEnableAutoApplyEffect();
        if (enableAutoApplyEffect != null) {
            intent.putExtra("auto_apply_effect", enableAutoApplyEffect.booleanValue());
        }
        AutoPlayType autoPlayMusicType = config.getAutoPlayMusicType();
        if (autoPlayMusicType != null) {
            intent.putExtra("record_page_auto_play_music_type", autoPlayMusicType);
        }
        Effect mvSticker = config.getMvSticker();
        if (mvSticker != null) {
            intent.putExtra("reuse_mvtheme_enter", true);
            intent.putExtra("extra_bind_mv_id", mvSticker.getEffectId());
            Intrinsics.checkNotNull(mvSticker, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("first_sticker", (Parcelable) mvSticker);
        }
        String mvStickerId = config.getMvStickerId();
        if (mvStickerId != null) {
            intent.putExtra("extra_bind_mv_id", mvStickerId);
        }
        String mvLokiId = config.getMvLokiId();
        if (mvLokiId != null) {
            intent.putExtra("extra_mv_loki_id", mvLokiId);
        }
        MiniAppConfig miniAppConfig = config.getMiniAppConfig();
        if (miniAppConfig != null) {
            intent.putExtra("sticker_id", miniAppConfig.getStickerId());
            intent.putExtra("micro_app_info", miniAppConfig.getAppInfo());
            intent.putExtra("micro_app_class", miniAppConfig.getAppClass());
            intent.putExtra("use_preset_sticker_at_first", true);
        }
        ShareContext openPlatformShareContext = config.getOpenPlatformShareContext();
        if (openPlatformShareContext != null) {
            intent.putExtra("extra_share_context", openPlatformShareContext);
        }
        CommentVideoConfig commentVideoConfig = config.getCommentVideoConfig();
        if (commentVideoConfig != null) {
            intent.putExtra("comment_video_model", commentVideoConfig.getCommentVideoModel());
        }
        QuestionInfoModel questionInfoModel = config.getQuestionInfoModel();
        if (questionInfoModel != null) {
            intent.putExtra("extra_video_question_answer", questionInfoModel);
        }
        StickerVideoConfig stickerVideoConfig = config.getStickerVideoConfig();
        if (stickerVideoConfig != null) {
            if (C0L8U.LIZ()) {
                if (stickerVideoConfig.getFlashMobStickerStruct() != null) {
                    intent.putExtra("flash_mob_model", (Serializable) stickerVideoConfig.getFlashMobStickerStruct());
                }
                if (stickerVideoConfig.getFlashMobExtraData() != null) {
                    FlashMobExtraData flashMobExtraData2 = stickerVideoConfig.getFlashMobExtraData();
                    if ((flashMobExtraData2 == null || !Intrinsics.areEqual(flashMobExtraData2.isFollowShoot(), Boolean.FALSE)) && (flashMobExtraData = stickerVideoConfig.getFlashMobExtraData()) != null) {
                        flashMobExtraData.setFollowShoot(bool);
                    }
                    FlashMobExtraData flashMobExtraData3 = stickerVideoConfig.getFlashMobExtraData();
                    if (!(flashMobExtraData3 instanceof Serializable)) {
                        flashMobExtraData3 = null;
                    }
                    intent.putExtra("flash_mob_extra_data", (Serializable) flashMobExtraData3);
                }
            }
            Long liveStickerTime = stickerVideoConfig.getLiveStickerTime();
            if (liveStickerTime != null) {
                intent.putExtra("live_sticker_announce_time", liveStickerTime.longValue());
            }
        }
        String fromGroupId = config.getFromGroupId();
        if (fromGroupId != null) {
            intent.putExtra("from_group_id", fromGroupId);
        }
        intent.putExtra("prop_creator", config.getPropCreator());
        SocialData socialData = config.getSocialData();
        if (socialData != null) {
            Intrinsics.checkNotNull(socialData, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_social_data", (Parcelable) socialData);
        }
        String rpCouponId = config.getRpCouponId();
        if (rpCouponId != null) {
            intent.putExtra("extra_rp_coupon_id", rpCouponId);
        }
        NearbyModel nearbyModel = config.getNearbyModel();
        if (nearbyModel != null) {
            Intrinsics.checkNotNull(nearbyModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("EXTRA_PUBLISH_NEARBY_MODEL", (Parcelable) nearbyModel);
        }
        String propSearchParams = config.getPropSearchParams();
        if (propSearchParams != null) {
            intent.putExtra("prop_search_params", propSearchParams);
        }
        PublishExternalModel publishExternalModel = new PublishExternalModel(null, null, null, null, null, null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, false, false, null);
        PublishExternalModel publishExternalModelCopy = publishExternalModel.copy(publishExternalModel.nearbyPublishInputGuide, publishExternalModel.isOpenNearbyRecommendSwitch, publishExternalModel.nearbyPublishDefaultChoseCircleId, publishExternalModel.nearbyPublishChoseCircleId, publishExternalModel.nearbyPublishChoseCircleName, publishExternalModel.nearbyPublishMocParams, publishExternalModel.nearbyPublishDesc, publishExternalModel.nearbyPublishType, publishExternalModel.isAllowNearbyPublish, publishExternalModel.nearbyPublishMode, publishExternalModel.isTC21VideoLandingNearby, publishExternalModel.searchPublishTheme, publishExternalModel.magicReportData, publishExternalModel.activityMobContent, publishExternalModel.compilerSuccessCount, publishExternalModel.enterPublishPageCount, publishExternalModel.trackingParams, publishExternalModel.challengeTaskKey, publishExternalModel.activityExtraJsonContent, publishExternalModel.poiFootprintVideo, publishExternalModel.poiLandingNearBy, publishExternalModel.noticeId);
        publishExternalModelCopy.setChallengeTaskKey(config.getChallengeTaskKey());
        Intrinsics.checkNotNull(publishExternalModelCopy, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModelCopy);
        intent.putExtra("is_show_red_pack_sticker", config.isShowRedPackSticker());
        Effect firstSticker = config.getFirstSticker();
        if (firstSticker != null) {
            Intrinsics.checkNotNull(firstSticker, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("first_sticker", (Parcelable) firstSticker);
        }
        Map<String, String> extraParams = config.getExtraParams();
        if (extraParams != null) {
            intent.putExtra("extra_sticker_from", extraParams.get(Scene.SCENE_SERVICE));
            intent.putExtra("grade_key", extraParams.get("grade_key"));
        }
        if (TextUtils.equals(config.getEnterFrom(), "general_search")) {
            intent.putExtra("extra_sticker_from", "general_search");
        }
        if (!TextUtils.isEmpty(config.getStickerFrom())) {
            intent.putExtra("extra_sticker_from", config.getStickerFrom());
        }
        PoiConfig poiSticker = config.getPoiSticker();
        if (poiSticker != null) {
            POIModel poiModel = poiSticker.getPoiModel();
            if (!(poiModel instanceof Parcelable)) {
                poiModel = null;
            }
            intent.putExtra("poi_struct_in_tools_line", (Parcelable) poiModel);
            if (!TextUtils.isEmpty(poiSticker.getEffect())) {
                intent.putExtra("first_face_sticker", poiSticker.getEffect());
            }
            if (!TextUtils.isEmpty(poiSticker.getChallengeId())) {
                intent.putExtra("challenge_id", poiSticker.getChallengeId());
            }
        }
        String donationId = config.getDonationId();
        if (donationId != null) {
            intent.putExtra("donation_id", donationId);
        }
        Integer defaultTab = config.getDefaultTab();
        if (defaultTab != null && defaultTab.intValue() == 1) {
            Intrinsics.checkNotNullExpressionValue(intent.putExtra("extra_to_status", true), "putExtra(...)");
        } else if (defaultTab != null && defaultTab.intValue() == 2) {
            intent.putExtra("to_live", true);
            Intrinsics.checkNotNull(intent.putExtra("record_default_tab", config.getDefaultTab()));
        } else {
            Integer defaultTab2 = config.getDefaultTab();
            if (defaultTab2 != null && (iIntValue = defaultTab2.intValue()) >= 0 && iIntValue != 0) {
                intent.putExtra("record_default_tab", config.getDefaultTab());
            }
        }
        String albumDefaultTab = config.getAlbumDefaultTab();
        if (albumDefaultTab != null) {
            intent.putExtra("key_init_tab_name", albumDefaultTab);
        }
        intent.putExtra("enter_from_sing_song_and_is_image_beat", config.isImageBeat());
        if (config.getAvAlbumConfig().getTabName().length() > 0) {
            intent.putExtra("album_default_choose_tab_name", config.getAvAlbumConfig().getTabName());
        }
        if (Intrinsics.areEqual(config.getOnlyOpenAlbum(), bool)) {
            intent.putExtra("only_open_album", true);
        }
        Boolean recreateRecordPage = config.getRecreateRecordPage();
        if (recreateRecordPage != null) {
            intent.putExtra("extra_recreate_record_activity", recreateRecordPage.booleanValue());
        }
        LiveParams liveParams = config.getLiveParams();
        if (liveParams != null) {
            String sourceParams = liveParams.getSourceParams();
            if (sourceParams != null) {
                intent.putExtra("extra_live_source_params", sourceParams);
            }
            Boolean onlyShowLiveTab = liveParams.getOnlyShowLiveTab();
            if (onlyShowLiveTab != null) {
                intent.putExtra("extra_only_show_live_tab", onlyShowLiveTab.booleanValue());
            }
            Boolean disablePreFetch = liveParams.getDisablePreFetch();
            if (disablePreFetch != null) {
                intent.putExtra("extra_live_disable_pre_fetch", disablePreFetch.booleanValue());
            }
            String fromType = liveParams.getFromType();
            if (fromType != null) {
                intent.putExtra("extra_live_from_type", fromType);
            }
        }
        Boolean enableInitCameraEarly = config.getEnableInitCameraEarly();
        if (enableInitCameraEarly != null) {
            intent.putExtra("extra_init_camera_early", enableInitCameraEarly.booleanValue());
        }
        if (config.getShowStickerPanel()) {
            intent.putExtra("sticker_pannel_show", true);
        }
        HashMap<String, String> starAtlasConfig = config.getStarAtlasConfig();
        if (starAtlasConfig != null && (setEntrySet2 = starAtlasConfig.entrySet()) != null) {
            for (Map.Entry<String, String> entry : setEntrySet2) {
                Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
                Map.Entry<String, String> entry2 = entry;
                intent.putExtra(entry2.getKey(), entry2.getValue());
            }
        }
        HashMap<String, String> taskPlatformConfig = config.getTaskPlatformConfig();
        if (taskPlatformConfig != null && (setEntrySet = taskPlatformConfig.entrySet()) != null) {
            for (Map.Entry<String, String> entry3 : setEntrySet) {
                Intrinsics.checkNotNullExpressionValue(entry3, "next(...)");
                Map.Entry<String, String> entry4 = entry3;
                intent.putExtra(entry4.getKey(), entry4.getValue());
            }
        }
        if (!DeleteEffectMetaInfoAndEffectImage.delete() && (effectConfig = config.getEffectConfig()) != null) {
            intent.putExtra("effect_meta_info", effectConfig.getEffectMetaInfo());
            intent.putExtra("effect_image", effectConfig.getEffectImage());
        }
        Boolean fromSpecialPlus = config.getFromSpecialPlus();
        if (fromSpecialPlus != null) {
            intent.putExtra("from_special_plus", fromSpecialPlus.booleanValue());
        }
        Boolean fromSpecialPlusV2 = config.getFromSpecialPlusV2();
        if (fromSpecialPlusV2 != null) {
            intent.putExtra("from_special_plus_v2", fromSpecialPlusV2.booleanValue());
        }
        String contributionHotSpot = config.getContributionHotSpot();
        if (contributionHotSpot != null) {
            intent.putExtra("contribution_hot_spot", contributionHotSpot);
        }
        Integer activityVideoType = config.getActivityVideoType();
        if (activityVideoType != null) {
            intent.putExtra("activity_video_type", activityVideoType.intValue());
        }
        String activityExtraJsonContent = config.getActivityExtraJsonContent();
        if (activityExtraJsonContent != null) {
            intent.putExtra("activity_extra_json", activityExtraJsonContent);
        }
        String activityMobJsonContent2 = config.getActivityMobJsonContent();
        if (activityMobJsonContent2 != null) {
            intent.putExtra("activity_mob_json", activityMobJsonContent2);
        }
        String activityTaskToken = config.getActivityTaskToken();
        if (activityTaskToken != null) {
            intent.putExtra("activity_task_token", activityTaskToken);
        }
        Boolean boolIsSimpleMode = config.isSimpleMode();
        if (boolIsSimpleMode != null) {
            intent.putExtra("extra_is_simple_shoot_mode", boolIsSimpleMode.booleanValue());
        }
        String plusIconType = config.getPlusIconType();
        if (plusIconType != null) {
            intent.putExtra("extra_plus_icon_type", plusIconType);
        }
        intent.putExtra("friend_label", config.getHasFriendLabel());
        UrlModel chatUserHead = config.getChatUserHead();
        if (chatUserHead != null) {
            intent.putExtra("send_to_user_head", (Serializable) chatUserHead);
        }
        String conversationId = config.getConversationId();
        if (conversationId != null) {
            intent.putExtra("conversation_id", conversationId);
        }
        intent.putExtra("extra_show_ai_text", config.isShowAiTextByForce());
        String imStoryToUserId = config.getImStoryToUserId();
        if (imStoryToUserId != null) {
            intent.putExtra("to_user_id", imStoryToUserId);
        }
        String conversationName = config.getConversationName();
        if (conversationName != null) {
            intent.putExtra("conversation_show_name", conversationName);
        }
        String redPacketMsgID = config.getRedPacketMsgID();
        if (redPacketMsgID != null) {
            intent.putExtra("red_packet_open_msg_id", redPacketMsgID);
        }
        Boolean noShowDaily = config.getNoShowDaily();
        if (noShowDaily != null) {
            intent.putExtra("no_show_daily", noShowDaily.booleanValue());
        }
        String tagId = config.getTagId();
        if (tagId != null) {
            intent.putExtra("tag_id", tagId);
        }
        Effect recommendSticker = config.getRecommendSticker();
        if (recommendSticker != null) {
            Intrinsics.checkNotNull(recommendSticker, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("recommend_sticker_according_to_music", (Parcelable) recommendSticker);
        }
        config.getLocalHashtagConfig();
        RecordPresetResource recordPresetResource = config.getRecordPresetResource();
        if (recordPresetResource != null) {
            Intrinsics.checkNotNull(recordPresetResource, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("record_preset_resource", (Parcelable) recordPresetResource);
        }
        String followMaterialInfo = config.getFollowMaterialInfo();
        if (followMaterialInfo != null) {
            intent.putExtra("follow_material_info", followMaterialInfo);
        }
        String extraInfo = config.getExtraInfo();
        if (extraInfo != null) {
            intent.putExtra("key_extra_string_info", extraInfo);
        }
        String imEntrance = config.getImEntrance();
        if (imEntrance != null) {
            intent.putExtra("im_entrance", imEntrance);
        }
        intent.putExtra("origin_video_length", config.getOriginVideoLength());
        Integer musicCutStart = config.getMusicCutStart();
        if (musicCutStart != null) {
            intent.putExtra("music_start", musicCutStart.intValue());
        }
        Music singleSongMergedMusic = config.getSingleSongMergedMusic();
        if (singleSongMergedMusic != null) {
            intent.putExtra("single_song_merged_music", (Serializable) singleSongMergedMusic);
        }
        Music singleSongMusic = config.getSingleSongMusic();
        if (singleSongMusic != null) {
            intent.putExtra("single_song_music", (Serializable) singleSongMusic);
        }
        String similarMusicId = config.getSimilarMusicId();
        if (similarMusicId != null) {
            intent.putExtra("candidate_similar_music_id", similarMusicId);
        }
        Integer musicPlayInPoint = config.getMusicPlayInPoint();
        if (musicPlayInPoint != null && musicPlayInPoint.intValue() >= 0) {
            int iIntValue2 = musicPlayInPoint.intValue();
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("musicPlayInPoint=");
            sb.append(iIntValue2);
            ToolsLogUtil.d(c432510Gqs, "MusicAutoPlay", StringBuilderCache.release(sb));
            intent.putExtra("music_play_in_point", iIntValue2);
        }
        Boolean enableMicOnStart = config.getEnableMicOnStart();
        if (enableMicOnStart != null) {
            intent.putExtra("enable_mic_onstart", enableMicOnStart.booleanValue());
        }
        intent.putExtra("groot_sticker_model", config.getGrootStickerModel());
        Boolean publishNoLanding = config.getPublishNoLanding();
        if (publishNoLanding != null) {
            intent.putExtra("extra_publish_no_landing", publishNoLanding.booleanValue());
            String publishNoLandingSchema = config.getPublishNoLandingSchema();
            if (publishNoLandingSchema != null && !StringsKt__StringsKt.isBlank(publishNoLandingSchema)) {
                intent.putExtra("extra_publish_no_landing_schema", config.getPublishNoLandingSchema());
            }
        }
        Boolean useFragment = config.getUseFragment();
        if (useFragment != null) {
            intent.putExtra("use_fragment", useFragment.booleanValue());
        }
        String lastGroupId = config.getLastGroupId();
        if (lastGroupId != null) {
            intent.putExtra("last_group_id", lastGroupId);
        }
        String lastGidId = config.getLastGidId();
        if (lastGidId != null) {
            intent.putExtra("last_gid_id", lastGidId);
        }
        String originalGroupId = config.getOriginalGroupId();
        if (originalGroupId != null) {
            intent.putExtra("original_group_id", originalGroupId);
        }
        Integer numValueOf = Integer.valueOf(config.getOriginalGidDistance());
        if (numValueOf.intValue() != -1) {
            intent.putExtra("original_gid_distance", numValueOf.intValue());
        }
        String answerQuestionAwemeId = config.getAnswerQuestionAwemeId();
        if (answerQuestionAwemeId != null) {
            intent.putExtra("answer_question_aweme_id", answerQuestionAwemeId);
        }
        String lynxDebugUrl = config.getLynxDebugUrl();
        if (lynxDebugUrl != null) {
            intent.putExtra("lynx_debug_url", lynxDebugUrl);
        }
        String templateType2 = config.getTemplateType();
        if (templateType2 != null) {
            intent.putExtra("template_type", templateType2);
        }
        intent.putExtra("use_sticker_in_collect", config.getUseStickerInCollect());
        String mvSource = config.getMvSource();
        if (mvSource != null) {
            intent.putExtra("mv_source", mvSource);
        }
        ShootScanConfig shootScanConfig = config.getShootScanConfig();
        if (shootScanConfig != null) {
            intent.putExtra("shoot_scan_config", shootScanConfig);
            intent.putExtra("disable_scan_auto_jump", shootScanConfig.getDisableAutoJump());
            intent.putExtra("perception_scan_id", shootScanConfig.getPerceptionScanId());
        }
        String mvEnterAlbumMethod = config.getMvEnterAlbumMethod();
        if (mvEnterAlbumMethod != null) {
            intent.putExtra("mv_enter_method", mvEnterAlbumMethod);
        }
        Long lValueOf = Long.valueOf(config.getMvClickStartTime());
        if (lValueOf.longValue() > 0) {
            intent.putExtra("mv_click_start_time", lValueOf.longValue());
        }
        intent.putExtra("key_show_collect_layout", config.getMvShowCollectBtn());
        Boolean openFilterPanel = config.getOpenFilterPanel();
        if (openFilterPanel != null) {
            intent.putExtra("open_filter_panel", openFilterPanel.booleanValue());
        }
        String applyFilterId = config.getApplyFilterId();
        if (applyFilterId != null) {
            intent.putExtra("apply_filter_id", applyFilterId);
        }
        Boolean openMusicBeats = config.getOpenMusicBeats();
        if (openMusicBeats != null) {
            intent.putExtra("open_music_beats", openMusicBeats.booleanValue());
        }
        Integer relationTag = config.getRelationTag();
        if (relationTag != null) {
            intent.putExtra("relation_tag", relationTag.intValue());
        }
        Boolean boolIsFamiliar = config.isFamiliar();
        if (boolIsFamiliar != null) {
            intent.putExtra("is_familiar", boolIsFamiliar.booleanValue());
        }
        String highlightCfUid = config.getHighlightCfUid();
        if (highlightCfUid != null) {
            intent.putExtra("highlight_cf_uid", highlightCfUid);
        }
        String quickFlashStickerId = config.getQuickFlashStickerId();
        if (quickFlashStickerId != null) {
            intent.putExtra("quick_flash_sticker_id", quickFlashStickerId);
            String quickFlashTextInfo = config.getQuickFlashTextInfo();
            if (quickFlashTextInfo != null) {
                intent.putExtra("quick_flash_text_info", quickFlashTextInfo);
            }
            Integer flashStyleType = config.getFlashStyleType();
            if (flashStyleType != null) {
                intent.putExtra("flash_style_type", flashStyleType.intValue());
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        ArrayList<String> ttsVoiceIDs = config.getTtsVoiceIDs();
        if (ttsVoiceIDs != null) {
            intent.putStringArrayListExtra("tts_voice_ids", ttsVoiceIDs);
        }
        ArrayList<String> ttsVoiceRefIDs = config.getTtsVoiceRefIDs();
        if (ttsVoiceRefIDs != null) {
            intent.putStringArrayListExtra("tts_voice_ref_ids", ttsVoiceRefIDs);
        }
        ArrayList<String> vcVoiceIDs = config.getVcVoiceIDs();
        if (vcVoiceIDs != null) {
            intent.putStringArrayListExtra("vc_voice_ids", vcVoiceIDs);
        }
        ArrayList<String> vcVoiceRefIDs = config.getVcVoiceRefIDs();
        if (vcVoiceRefIDs != null) {
            intent.putStringArrayListExtra("vc_voice_ref_ids", vcVoiceRefIDs);
        }
        Boolean showEffectPanel = config.getShowEffectPanel();
        if (showEffectPanel != null) {
            intent.putExtra("show_effect_panel", showEffectPanel.booleanValue());
        }
        AICreationConfig aiCreationConfig = config.getAiCreationConfig();
        if (aiCreationConfig != null) {
            intent.putExtra("ai_creation_config", aiCreationConfig);
        }
        InspireConfig inspireConfig = config.getInspireConfig();
        if (inspireConfig != null) {
            intent.putExtra("extra_inspire_config", inspireConfig);
        }
        ReuseMobParamModel reuseMobParamModel = config.getReuseMobParamModel();
        if (reuseMobParamModel != null) {
            Intrinsics.checkNotNull(reuseMobParamModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("reuse_mob_param_model", (Parcelable) reuseMobParamModel);
        }
        return intent;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final int photoSelectMaxCount() {
        C429380Glp.LIZ.getClass();
        return 35;
    }

    public RecordServiceBaseImpl() {
        C701690RXo c701690RXoLJ = C701690RXo.LJ();
        Intrinsics.checkNotNullExpressionValue(c701690RXoLJ, "inst(...)");
        this.LIZ = c701690RXoLJ;
        ConfigServiceImpl.LIZIZ.getValue().avsettingsConfig();
        this.LIZIZ = new SDKServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void clearFontResources() {
        try {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            C1G59.LJI(c418520GMl, "TextFontStyleManager#clearFontResources");
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "font");
            if (file.exists()) {
                C1G59.LJI(c418520GMl, "TextFontStyleManager#clearFontResources  folder.exists");
                FileUtils.LJIIZILJ(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fon.tex11", "clefonres8", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C418520GMl.LIZIZ, O.C("TextFontStyleManager#clearFontResources error: ", e.getMessage()));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final boolean hasFontResources() {
        try {
            boolean zExists = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "font").exists();
            C1G59.LJI(C418520GMl.LIZIZ, "TextFontStyleManager#hasFontResources: " + zExists);
            return zExists;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fon.tex11", "hafonres8", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C418520GMl.LIZIZ, "TextFontStyleManager#hasFontResources error: " + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final boolean aigcEffectRouteToMainRecord(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return Intrinsics.areEqual(C0RQU.LIZ(effect), C0RQI.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final Intent getRecordBasicIntent(RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        return basicIntent(recordConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService, com.ss.android.ugc.aweme.services.external.ui.IScanService
    public void mobShootEvent(RecordConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AVRouterIntentParse.LJ(config);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startChangeBanMusic$1", f = "RecordServiceBaseImpl.kt", i = {}, l = {713, 722, 731}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startChangeBanMusic$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ IRecordService.UICallback $clientCallback;
        public final /* synthetic */ ChangeBanMusicConfig $config;
        public final /* synthetic */ Context $context;
        public int label;
        public final /* synthetic */ RecordServiceBaseImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChangeBanMusicConfig changeBanMusicConfig, IRecordService.UICallback uICallback, RecordServiceBaseImpl recordServiceBaseImpl, Context context, Aweme aweme, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$config = changeBanMusicConfig;
            this.$clientCallback = uICallback;
            this.this$0 = recordServiceBaseImpl;
            this.$context = context;
            this.$aweme = aweme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$config, this.$clientCallback, this.this$0, this.$context, this.$aweme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startChangeBanMusic$1$2", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startChangeBanMusic$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IRecordService.UICallback $clientCallback;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(IRecordService.UICallback uICallback, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$clientCallback = uICallback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$clientCallback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IRecordService.UICallback uICallback = this.$clientCallback;
                    if (uICallback == null) {
                        return null;
                    }
                    IRecordService.UICallback.DefaultImpls.postFail$default(uICallback, null, 1, null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objLJII = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.RecordServiceBaseImpl$startChangeBanMusic$1", "invokeSuspend", "java/lang/RuntimeException", ProfileManager.VERSION);
                HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$clientCallback, null);
                this.label = 3;
                if (BuildersKt.withContext(handlerDispatcher, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        ResultKt.throwOnFailure(objLJII);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLJII);
            } else {
                ResultKt.throwOnFailure(objLJII);
                if (this.$config.getOriginVideo() != null && this.$config.getWavPath() != null && this.$config.getMp4Path() != null) {
                    RecordServiceBaseImpl recordServiceBaseImpl = this.this$0;
                    Context context = this.$context;
                    String outputDir = this.$config.getOutputDir();
                    String originVideo = this.$config.getOriginVideo();
                    Intrinsics.checkNotNull(originVideo);
                    String wavPath = this.$config.getWavPath();
                    Intrinsics.checkNotNull(wavPath);
                    String mp4Path = this.$config.getMp4Path();
                    Intrinsics.checkNotNull(mp4Path);
                    C0LLI c0lli = new C0LLI(outputDir, originVideo, 0, wavPath, true, mp4Path, "changeBanMusic");
                    this.label = 1;
                    objLJII = recordServiceBaseImpl.LJII(context, c0lli, false, null, this);
                    if (objLJII == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    IRecordService.UICallback uICallback = this.$clientCallback;
                    if (uICallback != null) {
                        IRecordService.UICallback.DefaultImpls.postFail$default(uICallback, null, 1, null);
                    }
                    return Unit.INSTANCE;
                }
            }
            HandlerDispatcher handlerDispatcher2 = C0MDO.LIZ;
            C02421 c02421 = new C02421(this.$clientCallback, this.$aweme, this.this$0, this.$context, this.$config, null);
            this.label = 2;
            if (BuildersKt.withContext(handlerDispatcher2, c02421, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startChangeBanMusic$1$1", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startChangeBanMusic$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Aweme $aweme;
            public final /* synthetic */ IRecordService.UICallback $clientCallback;
            public final /* synthetic */ ChangeBanMusicConfig $config;
            public final /* synthetic */ Context $context;
            public int label;
            public final /* synthetic */ RecordServiceBaseImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02421(IRecordService.UICallback uICallback, Aweme aweme, RecordServiceBaseImpl recordServiceBaseImpl, Context context, ChangeBanMusicConfig changeBanMusicConfig, Continuation<? super C02421> continuation) {
                super(2, continuation);
                this.$clientCallback = uICallback;
                this.$aweme = aweme;
                this.this$0 = recordServiceBaseImpl;
                this.$context = context;
                this.$config = changeBanMusicConfig;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02421(this.$clientCallback, this.$aweme, this.this$0, this.$context, this.$config, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                VEUtils.VEVideoFileInfo videoFileInfo;
                String originUri;
                String str;
                String str2;
                String mid;
                OriginalAudioStruct originalAudioStruct;
                UrlModel cover;
                List<String> urlList;
                VideoUrlModel playAddr;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    IRecordService.UICallback uICallback = this.$clientCallback;
                    if (uICallback != null) {
                        uICallback.postSuccess();
                    }
                    if (!TextUtils.isEmpty(this.$aweme.getAid())) {
                        RecordServiceBaseImpl recordServiceBaseImpl = this.this$0;
                        Aweme aweme = this.$aweme;
                        Context context = this.$context;
                        ChangeBanMusicConfig changeBanMusicConfig = this.$config;
                        recordServiceBaseImpl.getClass();
                        String mp4Path = changeBanMusicConfig.getMp4Path();
                        if (mp4Path != null && (videoFileInfo = VEUtils.getVideoFileInfo(mp4Path)) != null) {
                            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            Activity activity = (Activity) context;
                            InfiniComposer infiniComposerInfini = CreationDslKt.infini(new ALambdaS42S1300000_9(aweme, mp4Path, changeBanMusicConfig, videoFileInfo, 0));
                            CreationData creationData = new CreationData();
                            creationData.getEditContextModel().setCreationId(changeBanMusicConfig.getCreationId());
                            creationData.getEditReportModel().setEnterFrom("music_replace_page");
                            ULikeSyncPhotoEnableEditMusicExp.LIZ.getClass();
                            if (ULikeSyncPhotoEnableEditMusicExp.LIZLLL) {
                                EditReportModel editReportModel = creationData.getEditReportModel();
                                String enterMethod = changeBanMusicConfig.getEnterMethod();
                                if (enterMethod == null) {
                                    enterMethod = "";
                                }
                                editReportModel.setEnterMethod(enterMethod);
                            }
                            creationData.getEditReportModel().setShootWay("replace_music");
                            creationData.getEditReportModel().setContentType("replace_music");
                            creationData.getEditReportModel().setContentSource("replace_music");
                            String aid = aweme.getAid();
                            Video video = aweme.getVideo();
                            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                                originUri = playAddr.getOriginUri();
                            } else {
                                originUri = null;
                            }
                            Video video2 = aweme.getVideo();
                            if (video2 != null && (cover = video2.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                                str = urlList.get(0);
                            } else {
                                str = null;
                            }
                            if (changeBanMusicConfig.getVoicePath() != null && (originalAudioStruct = aweme.originalAudio) != null) {
                                str2 = originalAudioStruct.vid;
                            } else {
                                str2 = null;
                            }
                            Integer numValueOf = Integer.valueOf(aweme.getAwemeType());
                            Music music = aweme.getMusic();
                            if (music != null) {
                                mid = music.getMid();
                            } else {
                                mid = null;
                            }
                            creationData.setPassThroughData(new InfiniPassThroughData(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", new ReplaceMusicModel(aid, originUri, str, str2, numValueOf, mid, changeBanMusicConfig.getGoToMainAfterChange(), null, changeBanMusicConfig.getEnterMethod()), null, false, -1, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null));
                            interfaceC753170TZoLJJIIJ.LJJIIJZLJL(activity, infiniComposerInfini, creationData);
                        }
                    } else {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("awemetype=");
                        sb.append(this.$aweme.getAwemeType());
                        C1G59.LJIILJJIL(c1339120kqJ, "changebanmusic", StringBuilderCache.release(sb));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static boolean LJ(MainShootBizData mainShootBizData) {
        Integer awemeType;
        StickerVideoConfig stickerVideoConfig;
        InteractStickerStruct flashMobStickerStruct;
        FlashMobInfoStruct flashMobInfoStruct;
        if (mainShootBizData != null && (awemeType = mainShootBizData.getAwemeType()) != null && awemeType.intValue() == 68 && (stickerVideoConfig = mainShootBizData.getStickerVideoConfig()) != null && (flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct()) != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(RecordConfig recordConfig) {
        StickerVideoConfig stickerVideoConfig;
        InteractStickerStruct flashMobStickerStruct;
        FlashMobInfoStruct flashMobInfoStruct;
        Integer awemeType = recordConfig.getAwemeType();
        if (awemeType != null && awemeType.intValue() == 68 && (stickerVideoConfig = recordConfig.getStickerVideoConfig()) != null && (flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct()) != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1", f = "RecordServiceBaseImpl.kt", i = {0}, l = {1093, 1094}, m = "invokeSuspend", n = {"intent"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2430921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IRecordService.UICallback $clientCallback;
        public final /* synthetic */ RecordConfig $config;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ DuetConfig $duetConfig;
        public final /* synthetic */ String $shootWay;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430921(RecordConfig recordConfig, DuetConfig duetConfig, Context context, IRecordService.UICallback uICallback, String str, Continuation<? super C2430921> continuation) {
            super(2, continuation);
            this.$config = recordConfig;
            this.$duetConfig = duetConfig;
            this.$context = context;
            this.$clientCallback = uICallback;
            this.$shootWay = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2430921 c2430921 = RecordServiceBaseImpl.this.new C2430921(this.$config, this.$duetConfig, this.$context, this.$clientCallback, this.$shootWay, continuation);
            c2430921.L$0 = obj;
            return c2430921;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1$3", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$startDuet$1$3, reason: invalid class name */
        /* loaded from: classes2.dex */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IRecordService.UICallback $clientCallback;
            public final /* synthetic */ Context $context;
            public final /* synthetic */ Intent $intent;
            public final /* synthetic */ String $shootWay;
            public final /* synthetic */ boolean $splitJobResult;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(boolean z, IRecordService.UICallback uICallback, String str, Context context, Intent intent, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$splitJobResult = z;
                this.$clientCallback = uICallback;
                this.$shootWay = str;
                this.$context = context;
                this.$intent = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$splitJobResult, this.$clientCallback, this.$shootWay, this.$context, this.$intent, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$splitJobResult) {
                        IRecordService.UICallback uICallback = this.$clientCallback;
                        if (uICallback != null) {
                            uICallback.preSuccess();
                        }
                        if (!TextUtils.equals(this.$shootWay, "challenge")) {
                            C701580RXd.LIZ = null;
                        }
                        IRecordService.UICallback uICallback2 = this.$clientCallback;
                        if (uICallback2 != null && uICallback2.checkCanceled()) {
                            return Unit.INSTANCE;
                        }
                        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivity(this.$context, this.$intent);
                        IRecordService.UICallback uICallback3 = this.$clientCallback;
                        if (uICallback3 != null) {
                            uICallback3.postSuccess();
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        if (!this.$splitJobResult) {
                            arrayList.add("splitJob failed");
                        }
                        IRecordService.UICallback uICallback4 = this.$clientCallback;
                        if (uICallback4 != null) {
                            uICallback4.postFail(arrayList);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Intent intentBasicIntent;
            int iIntValue;
            Object objAwait = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objAwait);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                intentBasicIntent = (Intent) this.L$0;
                ResultKt.throwOnFailure(objAwait);
            } else {
                ResultKt.throwOnFailure(objAwait);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                intentBasicIntent = RecordServiceBaseImpl.this.basicIntent(this.$config);
                RecordServiceBaseImpl recordServiceBaseImpl = RecordServiceBaseImpl.this;
                DuetConfig duetConfig = this.$duetConfig;
                recordServiceBaseImpl.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("duet_hash_tag", duetConfig.getDuetChallenge());
                bundle.putString("duet_video_path", duetConfig.getMp4Path());
                bundle.putInt("extra_duet_material_media_type", duetConfig.getMaterialMediaType());
                bundle.putString("origin_duet_resource_uri", duetConfig.getOriginDuetResourceUri());
                if (duetConfig.getMaterialMediaType() != 1 && duetConfig.getMaterialMediaType() != 2) {
                    bundle.putString("duet_audio_path", duetConfig.getMp4Path());
                } else {
                    bundle.putString("duet_audio_path", duetConfig.getWavPath());
                }
                bundle.putInt("duet_video_width", duetConfig.getDuetVideoWidth());
                bundle.putInt("duet_video_height", duetConfig.getDuetVideoHeight());
                bundle.putSerializable("duet_author", duetConfig.getAuthor());
                bundle.putString("duet_from", duetConfig.getDuetFrom());
                bundle.putString("duet_origin", duetConfig.getDuetOrigin());
                bundle.putString("duet_group_id", duetConfig.getDuetGroupId());
                bundle.putString("duet_original_group_id", duetConfig.getDuetOriginalGroupId());
                Integer duetVideoDuration = duetConfig.getDuetVideoDuration();
                if (duetVideoDuration != null) {
                    iIntValue = duetVideoDuration.intValue();
                } else {
                    iIntValue = 0;
                }
                bundle.putInt("duet_video_duration", iIntValue);
                Boolean boolIsDuetSing = duetConfig.isDuetSing();
                if (boolIsDuetSing != null) {
                    bundle.putBoolean("is_duet_sing", boolIsDuetSing.booleanValue());
                }
                String chorusMethod = duetConfig.getChorusMethod();
                if (chorusMethod != null) {
                    bundle.putString("chorus_method", chorusMethod);
                }
                MusicWaveBean musicWaveBeanLJJIJIIJIL = C2317371Fga.LJJIII.LJLJLLL().LJJIJIIJIL(C0SH1.LIZIZ(duetConfig.getWavPath()));
                if (musicWaveBeanLJJIJIIJIL != null) {
                    bundle.putSerializable("music_wave_data", musicWaveBeanLJJIJIIJIL);
                }
                intentBasicIntent.putExtras(bundle);
                if (Intrinsics.areEqual(this.$duetConfig.isDuetSing(), Boxing.boxBoolean(true))) {
                    C2268221DjV.LIZ().LJFF().LIZLLL();
                    if (Intrinsics.areEqual(this.$config.getEnterFrom(), "chorus_tab")) {
                        intentBasicIntent.putExtra("extra_recreate_record_activity", true);
                    }
                }
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new RecordServiceBaseImpl$startDuet$1$splitJob$1(RecordServiceBaseImpl.this, this.$context, this.$duetConfig, this.$config, this.$clientCallback, null), 3, null);
                if (this.$duetConfig.getMStickerDownloadConfig() != null) {
                    DuetConfig duetConfig2 = this.$duetConfig;
                    RecordServiceBaseImpl recordServiceBaseImpl2 = RecordServiceBaseImpl.this;
                    Integer duetGameScore = duetConfig2.getDuetGameScore();
                    if (duetGameScore != null) {
                        int iIntValue2 = duetGameScore.intValue();
                        recordServiceBaseImpl2.getClass();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelable("duet_sticker_game", new GameDuetResource(iIntValue2, null));
                        bundle2.putLong("first_face_sticker", 0L);
                        intentBasicIntent.putExtras(bundle2);
                    }
                }
                C1G59.LJIILJJIL(C423330Gc4.LIZIZ, "duetMusic", "not load music in the loading");
                MusicModel musicModel = this.$config.getMusicModel();
                if (musicModel != null) {
                    RecordServiceBaseImpl recordServiceBaseImpl3 = RecordServiceBaseImpl.this;
                    AVMusic aVMusicLJJIIJZLJL = C2317371Fga.LJII.LJJIIJZLJL(musicModel);
                    if (aVMusicLJJIIJZLJL != null) {
                        recordServiceBaseImpl3.LIZ.LJI(aVMusicLJJIIJZLJL, false);
                    }
                }
                this.L$0 = intentBasicIntent;
                this.label = 1;
                objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            boolean zBooleanValue = ((Boolean) objAwait).booleanValue();
            HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(zBooleanValue, this.$clientCallback, this.$shootWay, this.$context, intentBasicIntent, null);
            this.L$0 = null;
            this.label = 2;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public static Map LIZJ(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            return linkedHashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, jSONObject.get(next).toString());
            }
            Result.m1866constructorimpl(jSONObject);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.ui.rec59", "con1jstrtma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecord(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivity(context, intent);
    }

    public final void LJI(Context context, RecordConfig recordConfig) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(context, "", "record", 8)), new ALambdaS302S0300000_28(this, context, recordConfig, 1));
            c420420GTt.LIZ();
            return;
        }
        startChooseMedia(context, recordConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startSuperEntrace(Activity context, RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        recordConfig.setPrepareFilter(false);
        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startSuperEntranceRecordActivity(context, basicIntent(recordConfig));
        SuperEntranceServiceImpl.LIZIZ.getValue().setSuperEntranceRecordClicked(context, true);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startSpecialPlusEntrance(Activity context, RecordConfig recordConfig) {
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Lazy<SpecialPlusServiceImpl> lazy = SpecialPlusServiceImpl.LIZLLL;
        String specialPlusOpenUrl = lazy.getValue().getSpecialPlusOpenUrl();
        if (specialPlusOpenUrl != null && (!TextUtils.isEmpty(specialPlusOpenUrl)) && specialPlusOpenUrl != null) {
            Uri uri = Uri.parse(specialPlusOpenUrl);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            sb.append(C765500Tth.LIZ());
            sb.append("://");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(specialPlusOpenUrl, "aweme://", StringBuilderCache.release(sb), false, 4, (Object) null);
            Intent intent = new Intent();
            Uri.Builder builderBuildUpon = Uri.parse(strReplace$default).buildUpon();
            builderBuildUpon.appendQueryParameter("from_special_plus", ProfileManager.VERSION);
            if (TextUtils.isEmpty(uri.getQueryParameter("enter_from"))) {
                builderBuildUpon.appendQueryParameter("enter_from", "super_entrance");
                uriBuild = builderBuildUpon.build();
            } else {
                uriBuild = builderBuildUpon.build();
            }
            intent.setData(uriBuild);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            lazy.getValue().setSpecialPlusClicked();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecord(Context context, Creation creation) {
        MainShootBizData mainShootBizData;
        String shootWay;
        Boolean keepChallenges;
        BizDataCompat bizDataCompat;
        MainShootBizData mainShootBizData2;
        boolean zLIZ;
        Boolean reshootClear;
        Boolean backMain;
        BizDataCompat bizDataCompat2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creation, "creation");
        BizData bizData = creation.getBizData();
        if ((bizData instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData) != null) {
            mainShootBizData = bizDataCompat2.getMainShootBizData();
        } else {
            mainShootBizData = null;
        }
        if (LJ(mainShootBizData)) {
            if (C0RZI.LIZ() && !C0RZI.LIZ) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1132d6, context.getApplicationContext());
                IPM.LIZ.getClass();
                IPM.LIZIZ("tool_perf_shoot", "click_plus_and_join_chanllege");
                return;
            } else if (mainShootBizData != null) {
                mainShootBizData.setDefaultTab(3);
            }
        }
        Intent intent = new Intent();
        boolean z = context instanceof Activity;
        if (z) {
            if (((Activity) context).getIntent().getBooleanExtra("extra_recreate_record_activity_for_lightning", false)) {
                intent.putExtra("extra_recreate_record_activity_for_lightning", true);
            }
            if (((Activity) context).getIntent().getBooleanExtra("recordscene_from_checkpoint", false)) {
                intent.putExtra("recordscene_from_checkpoint", true);
            }
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            shootWay = bizData2.getShootWay();
        } else {
            shootWay = null;
        }
        C702250RZs.LIZ(intent, shootWay);
        C1346200l1j c1346200l1j = new C1346200l1j();
        BizData bizData3 = creation.getBizData();
        if ((bizData3 instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData3) != null && (mainShootBizData2 = bizDataCompat.getMainShootBizData()) != null) {
            ReshootConfig reshootConfig = mainShootBizData2.getReshootConfig();
            if (reshootConfig != null && reshootConfig.getEnableReshoot()) {
                Boolean keepChallenges2 = mainShootBizData2.getKeepChallenges();
                ReshootConfig reshootConfig2 = mainShootBizData2.getReshootConfig();
                c1346200l1j.LIZ.LJI(null, false);
                if (!Intrinsics.areEqual(keepChallenges2, Boolean.TRUE)) {
                    C701580RXd.LIZ = null;
                }
                if (reshootConfig2 != null && (backMain = reshootConfig2.getBackMain()) != null) {
                    zLIZ = backMain.booleanValue();
                } else {
                    zLIZ = C0RZI.LIZ();
                }
                if (reshootConfig2 != null && (reshootClear = reshootConfig2.getReshootClear()) != null) {
                    boolean zBooleanValue = reshootClear.booleanValue();
                    if (z) {
                        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivityWithComposer((Activity) context, intent, creation, reshootConfig2.getEnableReshoot(), zBooleanValue, zLIZ);
                        return;
                    } else {
                        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().notifyToolPermissionActivityWithComposer(context, intent, creation, reshootConfig2.getEnableReshoot(), zBooleanValue, zLIZ);
                        return;
                    }
                }
                return;
            }
            keepChallenges = mainShootBizData2.getKeepChallenges();
        } else {
            keepChallenges = null;
        }
        c1346200l1j.LIZ.LJI(null, false);
        if (!Intrinsics.areEqual(keepChallenges, Boolean.TRUE)) {
            C701580RXd.LIZ = null;
        }
        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivityWithComposer(context, intent, creation);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecord(final Context context, final RecordConfig recordConfig) {
        Object obj;
        String initialNavigationPage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        if (LJFF(recordConfig)) {
            if (C0RZI.LIZ() && !C0RZI.LIZ) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1132d6, context.getApplicationContext());
                IPM.LIZ.getClass();
                IPM.LIZIZ("tool_perf_shoot", "click_plus_and_join_chanllege");
                return;
            }
            recordConfig.setDefaultTab(3);
        }
        AICreationStickerInfo aiCreationStickerInfo = recordConfig.getAiCreationStickerInfo();
        if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable() && aiCreationStickerInfo != null && aiCreationStickerInfo.isAIGCSticker() && ((!Intrinsics.areEqual(C418540GMn.LJJL(Integer.valueOf(aiCreationStickerInfo.getAigcType())), AIType.AIDance.getValue()) || !Intrinsics.areEqual(aiCreationStickerInfo.isAI(), Boolean.FALSE)) && ((initialNavigationPage = aiCreationStickerInfo.getInitialNavigationPage()) == null || initialNavigationPage.length() == 0 || !Intrinsics.areEqual(aiCreationStickerInfo.getInitialNavigationPage(), AIGCInitialNavigationPage.Record.getValue())))) {
            C417920GKd.LJ("route to aigc page");
            obj = C0RQG.LIZ;
        } else {
            C417920GKd.LJ("route to main record");
            obj = C0RQI.LIZ;
        }
        if (Intrinsics.areEqual(obj, C0RQG.LIZ)) {
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            String shootway = recordConfig.getShootway();
            Intrinsics.checkNotNull(shootway);
            orDefault$default.asyncServiceWithActivity(context, shootway, new SimpleServiceLoadCallback() { // from class: X.0Gbd
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    InteractStickerStruct flashMobStickerStruct;
                    String aiCreationStickerId;
                    String originalStickerId;
                    String strLJJL;
                    LinkedHashMap linkedHashMap;
                    String string;
                    String string2;
                    Object value;
                    LoraUgcPrompt loraUgcPrompt;
                    boolean zBooleanValue;
                    Map<String, Object> extra;
                    Map<String, Object> extra2;
                    Map<String, Object> extra3;
                    HashMap<String, String> extraMap;
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (context instanceof Activity) {
                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                        Activity activity = (Activity) context;
                        Intrinsics.checkNotNull(activity);
                        IRecordService iRecordServiceRecordService2 = service.uiService().recordService();
                        String enterFrom = recordConfig.getEnterFrom();
                        Intrinsics.checkNotNull(enterFrom);
                        String shootway2 = recordConfig.getShootway();
                        Intrinsics.checkNotNull(shootway2);
                        String shootEnterFrom = recordConfig.getShootEnterFrom();
                        Intrinsics.checkNotNull(shootEnterFrom);
                        String shootPreviousPage = recordConfig.getShootPreviousPage();
                        String plusIconType = recordConfig.getPlusIconType();
                        Integer activityVideoType = recordConfig.getActivityVideoType();
                        String activityExtraJsonContent = recordConfig.getActivityExtraJsonContent();
                        String activityMobJsonContent = recordConfig.getActivityMobJsonContent();
                        String contributionHotSpot = recordConfig.getContributionHotSpot();
                        StickerVideoConfig stickerVideoConfig = recordConfig.getStickerVideoConfig();
                        if (stickerVideoConfig != null) {
                            flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
                        } else {
                            flashMobStickerStruct = null;
                        }
                        Creation creationBuildCreationForAIGC$default = IRecordService.DefaultImpls.buildCreationForAIGC$default(iRecordServiceRecordService2, enterFrom, shootway2, shootEnterFrom, shootPreviousPage, plusIconType, activityVideoType, activityExtraJsonContent, activityMobJsonContent, null, contributionHotSpot, null, flashMobStickerStruct, recordConfig.getAiCreationStickerInfo(), OpenOptimizeTakePhotoMaxH.OPTION_H, null);
                        AICreationStickerInfo aiCreationStickerInfo2 = recordConfig.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo2 != null) {
                            aiCreationStickerId = aiCreationStickerInfo2.getAiCreationStickerId();
                        } else {
                            aiCreationStickerId = null;
                        }
                        Intrinsics.checkNotNull(aiCreationStickerId);
                        ArrayList arrayList = new ArrayList();
                        AICreationStickerInfo aiCreationStickerInfo3 = recordConfig.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo3 != null) {
                            originalStickerId = aiCreationStickerInfo3.getOriginalStickerId();
                        } else {
                            originalStickerId = null;
                        }
                        AIGCMobData aIGCMobData = new AIGCMobData(recordConfig.getPlusIconType(), AIGCMobUtils.LJIIJJI(recordConfig.getPlusIconType(), recordConfig.getShootEnterFrom()), null, "inspiration", null);
                        AICreationStickerInfo aiCreationStickerInfo4 = recordConfig.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo4 != null) {
                            strLJJL = C418540GMn.LJJL(Integer.valueOf(aiCreationStickerInfo4.getAigcType()));
                        } else {
                            strLJJL = null;
                        }
                        RecordPresetResource recordPresetResource = recordConfig.getRecordPresetResource();
                        if (recordPresetResource != null && (extraMap = recordPresetResource.getExtraMap()) != null) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry<String, String> entry : extraMap.entrySet()) {
                                if (entry.getValue() != null) {
                                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                                }
                            }
                            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                Object key = entry2.getKey();
                                Object value2 = entry2.getValue();
                                Intrinsics.checkNotNull(value2);
                                linkedHashMap.put(key, value2);
                            }
                        } else {
                            linkedHashMap = null;
                        }
                        AICreationStickerInfo aiCreationStickerInfo5 = recordConfig.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo5 != null && (extra3 = aiCreationStickerInfo5.getExtra()) != null) {
                            string = FormatExtensionKtKt.getString(extra3, "aigc_reference_image");
                        } else {
                            string = null;
                        }
                        AICreationStickerInfo aiCreationStickerInfo6 = recordConfig.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo6 != null && (extra2 = aiCreationStickerInfo6.getExtra()) != null) {
                            string2 = FormatExtensionKtKt.getString(extra2, "aigc_resource_type");
                        } else {
                            string2 = null;
                        }
                        AICreationStickerInfo aiCreationStickerInfo7 = recordConfig.getAiCreationStickerInfo();
                        if (aiCreationStickerInfo7 != null && (extra = aiCreationStickerInfo7.getExtra()) != null) {
                            value = MapsKt__MapsKt.getValue(extra, "aigc_ugc_tags");
                        } else {
                            value = null;
                        }
                        if (value instanceof LoraUgcPrompt) {
                            loraUgcPrompt = (LoraUgcPrompt) value;
                        } else {
                            loraUgcPrompt = null;
                        }
                        AICreationModel aICreationModel = new AICreationModel(true, null, aiCreationStickerId, arrayList, null, null, originalStickerId, null, null, null, aIGCMobData, strLJJL, null, null, linkedHashMap, null, null, null, null, null, null, null, null, null, null, null, null, string, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), string2, null, null, null, null, new AIGCUgcFusionToolsData(false, null, null, null, loraUgcPrompt, null, null, null, null, null, null, null, null, null, null, false, null, null, null));
                        String enterFrom2 = recordConfig.getEnterFrom();
                        if (enterFrom2 == null) {
                            enterFrom2 = "";
                        }
                        Boolean publishNoLanding = recordConfig.getPublishNoLanding();
                        if (publishNoLanding != null) {
                            zBooleanValue = publishNoLanding.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        HashMap map = new HashMap();
                        RecordConfig recordConfig2 = recordConfig;
                        map.put("extra_fetch_vid_features", Boolean.valueOf(recordConfig2.getFetchVidFeatures()));
                        String awemeId = recordConfig2.getAwemeId();
                        if (awemeId != null && !StringsKt__StringsKt.isBlank(awemeId)) {
                            map.put("extra_item_id", awemeId);
                        }
                        IRecordService.DefaultImpls.startAICreationPage$default(iRecordServiceRecordService, activity, creationBuildCreationForAIGC$default, aICreationModel, enterFrom2, null, zBooleanValue, false, null, null, null, null, map, 1872, null);
                    }
                }
            });
            return;
        }
        if (Intrinsics.areEqual(recordConfig.getOnlyOpenAlbum(), Boolean.TRUE)) {
            LJI(context, recordConfig);
            return;
        }
        Intent intentBasicIntent = basicIntent(recordConfig);
        if (context instanceof Activity) {
            if (((Activity) context).getIntent().getBooleanExtra("extra_recreate_record_activity_for_lightning", false)) {
                intentBasicIntent.putExtra("extra_recreate_record_activity_for_lightning", true);
            }
            if (((Activity) context).getIntent().getBooleanExtra("recordscene_from_checkpoint", false)) {
                intentBasicIntent.putExtra("recordscene_from_checkpoint", true);
            }
        }
        C702250RZs.LIZ(intentBasicIntent, recordConfig.getShootway());
        if (recordConfig.getReshootConfig().getEnableReshoot()) {
            LIZIZ(context, intentBasicIntent, recordConfig.getKeepChallenges(), recordConfig.getReshootConfig());
        } else {
            LIZ(context, intentBasicIntent, recordConfig.getKeepChallenges());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final Single<List<MediaModel>> loadMedia(final int i, final int i2, final int i3) {
        Single<List<MediaModel>> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0QhY
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<List<MediaModel>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C2268221DjV.LIZ().LIZJ().LIZIZ(i, i2, i3, new InterfaceC678110Qc2() { // from class: X.0QhX
                    @Override // X.InterfaceC678110Qc2
                    public final void LJJZZIII(boolean z, int i4, List<MediaModel> list, AbstractC678180Qc9 mediaRefreshType) {
                        Intrinsics.checkNotNullParameter(mediaRefreshType, "mediaRefreshType");
                        if (z) {
                            SingleEmitter<List<MediaModel>> singleEmitter = it;
                            if (list == null) {
                                list = new ArrayList<>();
                            }
                            singleEmitter.onSuccess(list);
                        }
                    }
                }, 11);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public final void LIZ(Context context, Intent intent, Boolean bool) {
        this.LIZ.LJI(null, false);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C701580RXd.LIZ = null;
        }
        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivity(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final Single<List<MediaModel>> loadRangeMedias(final int i, final long j, final long j2) {
        Single<List<MediaModel>> singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0LLu
            /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:6:0x0045  */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.SingleEmitter<java.util.List<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel>> r29) {
                /*
                    r28 = this;
                    java.lang.String r0 = "it"
                    r5 = r29
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    android.app.Application r8 = X.C2268221DjV.LIZIZ()
                    r0 = r28
                    int r6 = r1
                    java.lang.String r17 = "Camera"
                    long r3 = r2
                    long r1 = r4
                    boolean r25 = X.C019O.LIZ()
                    r12 = 11
                    r15 = 0
                    java.lang.String r22 = "ASC"
                    r13 = 0
                    if (r8 == 0) goto L45
                    X.0RYG r16 = new X.0RYG
                    r27 = 624(0x270, float:8.74E-43)
                    r20 = r1
                    r23 = r13
                    r24 = r13
                    r26 = r15
                    r18 = r3
                    r16.<init>(r17, r18, r20, r22, r23, r24, r25, r26, r27)
                    X.0Qbe r1 = com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager.LIZIZ
                    r1.getClass()
                    com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager r7 = X.C677870Qbe.LIZ()
                    r9 = r6
                    r10 = r15
                    r11 = r16
                    java.util.List r1 = r7.LIZ(r8, r9, r10, r11, r12)
                    if (r1 != 0) goto L49
                L45:
                    java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
                L49:
                    android.app.Application r18 = X.C2268221DjV.LIZIZ()
                    int r2 = r1
                    java.lang.String r7 = "Camera"
                    long r8 = r2
                    long r10 = r4
                    r22 = 11
                    java.lang.String r12 = "ASC"
                    if (r18 == 0) goto L7a
                    X.0RYG r6 = new X.0RYG
                    r17 = 1008(0x3f0, float:1.413E-42)
                    r14 = r13
                    r16 = r15
                    r6.<init>(r7, r8, r10, r12, r13, r14, r15, r16, r17)
                    X.0Qbe r0 = com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager.LIZIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager r17 = X.C677870Qbe.LIZ()
                    r20 = r15
                    r21 = r6
                    r19 = r2
                    java.util.List r2 = r17.LIZIZ(r18, r19, r20, r21, r22)
                    if (r2 != 0) goto L7e
                L7a:
                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                L7e:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r0.addAll(r1)
                    r0.addAll(r2)
                    kotlin.collections.CollectionsKt.sort(r0)
                    r5.onSuccess(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C545750LLu.subscribe(io.reactivex.SingleEmitter):void");
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static void LIZLLL(Context context, final StickerDownloadConfig stickerDownloadConfig, final IFetchEffectListener listener) {
        Integer type;
        Integer type2;
        C0GU1 c0gu1CreateEffectPlatform;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerDownloadConfig, "stickerDownloadConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Integer type3 = stickerDownloadConfig.getType();
        if ((type3 != null && type3.intValue() == 12) || (((type = stickerDownloadConfig.getType()) != null && type.intValue() == 13) || ((type2 = stickerDownloadConfig.getType()) != null && type2.intValue() == 14))) {
            c0gu1CreateEffectPlatform = EffectService.getInstance().createMvEffectPlatform(context, stickerDownloadConfig.getRegion());
        } else {
            c0gu1CreateEffectPlatform = EffectService.getInstance().createEffectPlatform(context, stickerDownloadConfig.getRegion());
        }
        c0gu1CreateEffectPlatform.LJIIJJI(stickerDownloadConfig.getStickerId(), null, new IFetchEffectListener() { // from class: X.0GrE
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                stickerDownloadConfig.getOnSuccess();
                listener.onSuccess(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<Integer, Unit> onFail = stickerDownloadConfig.getOnFail();
                if (onFail != null) {
                    onFail.invoke(Integer.valueOf(e.getErrorCode()));
                }
                listener.onFail(effect, e);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecord(Context context, RecordConfig recordConfig, Uri extraUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intrinsics.checkNotNullParameter(extraUri, "extraUri");
        if (Intrinsics.areEqual(recordConfig.getOnlyOpenAlbum(), Boolean.TRUE)) {
            LJI(context, recordConfig);
            return;
        }
        Intent intentBasicIntent = basicIntent(recordConfig);
        if (extraUri.isHierarchical()) {
            for (String str : extraUri.getQueryParameterNames()) {
                intentBasicIntent.putExtra(str, extraUri.getQueryParameter(str));
            }
        }
        C702250RZs.LIZ(intentBasicIntent, recordConfig.getShootway());
        if (recordConfig.getReshootConfig().getEnableReshoot()) {
            LIZIZ(context, intentBasicIntent, recordConfig.getKeepChallenges(), recordConfig.getReshootConfig());
        } else {
            LIZ(context, intentBasicIntent, recordConfig.getKeepChallenges());
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startRecord(Context context, RecordConfig recordConfig, Challenge challenge) {
        boolean zBooleanValue;
        CommerceChallengeTask commerceChallengeTask;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (!TextUtils.isEmpty(challenge.activityCreationSchema)) {
            SmartRouter.buildRoute(context, challenge.activityCreationSchema).open();
            return;
        }
        boolean zBooleanValue2 = false;
        recordConfig.setPrepareFilter(false);
        AVChallenge aVChallengeTranformMusicModelToChallenge = C2317371Fga.LJII.tranformMusicModelToChallenge(challenge);
        C701580RXd.LIZ = aVChallengeTranformMusicModelToChallenge;
        this.LIZ.LJI(null, false);
        if (TextUtils.isEmpty(recordConfig.getEnterFrom())) {
            recordConfig.setEnterFrom("challenge");
        }
        Intent intentBasicIntent = basicIntent(recordConfig);
        if (aVChallengeTranformMusicModelToChallenge != null) {
            intentBasicIntent.putExtra("extra_open_record_challenge", (Serializable) aVChallengeTranformMusicModelToChallenge);
        }
        if (challenge.getCommerceChallengeTask() != null) {
            CommerceChallengeTask commerceChallengeTask2 = challenge.getCommerceChallengeTask();
            Intrinsics.checkNotNull(commerceChallengeTask2);
            if (!TextUtils.isEmpty(commerceChallengeTask2.getId()) && (commerceChallengeTask = challenge.getCommerceChallengeTask()) != null && commerceChallengeTask.getLiveRecord() != null) {
                intentBasicIntent.putExtra("enter_choose_type", ProfileManager.VERSION);
            }
        }
        if (recordConfig.isDynamicRecord()) {
            intentBasicIntent.putExtra("extra_is_dynamic_record", true);
        }
        if (!TextUtils.isEmpty(challenge.getDynamicCameraLynxChannel())) {
            intentBasicIntent.putExtra("dynamic_recorder_lynx_channel", challenge.getDynamicCameraLynxChannel());
        }
        if (LJFF(recordConfig)) {
            recordConfig.setDefaultTab(3);
        }
        C702250RZs.LIZ(intentBasicIntent, recordConfig.getShootway());
        if (Intrinsics.areEqual(recordConfig.getOnlyOpenAlbum(), Boolean.TRUE)) {
            LJI(context, recordConfig);
            return;
        }
        if (recordConfig.getReshootConfig().getEnableReshoot() && (context instanceof Activity)) {
            ReshootConfig reshootConfig = recordConfig.getReshootConfig();
            VideoRecordEntranceServiceImpl instance = VideoRecordEntranceServiceImpl.Companion.getINSTANCE();
            Activity activity = (Activity) context;
            boolean enableReshoot = reshootConfig.getEnableReshoot();
            Boolean reshootClear = reshootConfig.getReshootClear();
            if (reshootClear != null) {
                zBooleanValue = reshootClear.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean backMain = reshootConfig.getBackMain();
            if (backMain != null) {
                zBooleanValue2 = backMain.booleanValue();
            }
            instance.startToolPermissionActivity(activity, intentBasicIntent, enableReshoot, zBooleanValue, zBooleanValue2);
            return;
        }
        VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivity(context, intentBasicIntent);
    }

    public final void LIZIZ(Context context, Intent intent, Boolean bool, ReshootConfig reshootConfig) {
        boolean zLIZ;
        this.LIZ.LJI(null, false);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C701580RXd.LIZ = null;
        }
        Boolean backMain = reshootConfig.getBackMain();
        if (backMain != null) {
            zLIZ = backMain.booleanValue();
        } else {
            zLIZ = C0RZI.LIZ();
        }
        Boolean reshootClear = reshootConfig.getReshootClear();
        if (reshootClear != null) {
            boolean zBooleanValue = reshootClear.booleanValue();
            if (context instanceof Activity) {
                VideoRecordEntranceServiceImpl.Companion.getINSTANCE().startToolPermissionActivity((Activity) context, intent, reshootConfig.getEnableReshoot(), zBooleanValue, zLIZ);
            } else {
                VideoRecordEntranceServiceImpl.Companion.getINSTANCE().notifyToolPermissionActivity(context, intent, reshootConfig.getEnableReshoot(), zBooleanValue, zLIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startChangeBanMusic(Aweme aweme, Context context, ChangeBanMusicConfig config, IRecordService.UICallback uICallback) {
        int size;
        String originUri;
        String str;
        UrlModel cover;
        List<String> urlList;
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!C427420Gif.LIZ() || !C1346280l1r.LIZ(aweme)) {
            if (aweme.getAwemeType() == 68) {
                String mid = null;
                if (C427410Gie.LIZ()) {
                    List<String> imagePaths = config.getImagePaths();
                    if (imagePaths != null && !imagePaths.isEmpty()) {
                        List<String> imagePaths2 = config.getImagePaths();
                        if (imagePaths2 != null) {
                            size = imagePaths2.size();
                        } else {
                            size = 0;
                        }
                        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        Activity activity = (Activity) context;
                        InfiniComposer infiniComposerInfini = CreationDslKt.infini(new ALambdaS33S0301000_9(config, aweme, context, size, 0));
                        CreationData creationData = new CreationData();
                        creationData.getEditContextModel().setCreationId(config.getCreationId());
                        creationData.getEditReportModel().setEnterFrom("music_replace_page");
                        EditReportModel editReportModel = creationData.getEditReportModel();
                        String enterMethod = config.getEnterMethod();
                        if (enterMethod == null) {
                            enterMethod = "";
                        }
                        editReportModel.setEnterMethod(enterMethod);
                        creationData.getEditReportModel().setShootWay("replace_music");
                        creationData.getEditReportModel().setContentType("replace_music");
                        creationData.getEditReportModel().setContentSource("replace_music");
                        String aid = aweme.getAid();
                        Video video = aweme.getVideo();
                        if (video != null && (playAddr = video.getPlayAddr()) != null) {
                            originUri = playAddr.getOriginUri();
                        } else {
                            originUri = null;
                        }
                        Video video2 = aweme.getVideo();
                        if (video2 != null && (cover = video2.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                            str = urlList.get(0);
                        } else {
                            str = null;
                        }
                        Integer numValueOf = Integer.valueOf(aweme.getAwemeType());
                        Music music = aweme.getMusic();
                        if (music != null) {
                            mid = music.getMid();
                        }
                        creationData.setPassThroughData(new InfiniPassThroughData(null, null, null, null, null, null, "", 0, null, null, null, 0, 0, "", new ReplaceMusicModel(aid, originUri, str, null, numValueOf, mid, config.getGoToMainAfterChange(), Boolean.valueOf(aweme.isImageBeat), config.getEnterMethod()), null, false, -1, new InfiniPassThroughDataForMob("", ""), "", "", Boolean.FALSE, 0, null, null, false, false, 0L, "", null, null));
                        interfaceC753170TZoLJJIIJ.LJJIIJZLJL(activity, infiniComposerInfini, creationData);
                        if (uICallback != null) {
                            uICallback.postSuccess();
                            return;
                        }
                        return;
                    }
                    if (uICallback != null) {
                        IRecordService.UICallback.DefaultImpls.postFail$default(uICallback, null, 1, null);
                        return;
                    }
                    return;
                }
                if (uICallback == null) {
                    return;
                }
                IRecordService.UICallback.DefaultImpls.postFail$default(uICallback, null, 1, null);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(config, uICallback, this, context, aweme, null), 3, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new RecordServiceBaseImpl$changeBanMusicForSlides$1(config, context, uICallback, aweme, this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0144  */
    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRecord(final android.app.Activity r12, final com.ss.android.ugc.aweme.services.external.ui.RecordConfig r13, final com.ss.android.ugc.aweme.shortvideo.model.MusicModel r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl.startRecord(android.app.Activity, com.ss.android.ugc.aweme.services.external.ui.RecordConfig, com.ss.android.ugc.aweme.shortvideo.model.MusicModel, boolean):void");
    }

    public final Object LJII(Context context, final C0LLI c0lli, boolean z, final RecordConfig recordConfig, Continuation<? super Pair<Integer, Integer>> continuation) throws JSONException {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        SplitParams splitParams = new SplitParams(context, c0lli.LIZ, c0lli.LIZIZ, c0lli.LIZJ, c0lli.LIZLLL, c0lli.LJ, c0lli.LJFF, new ISDKService.SplitCallback() { // from class: X.0Gc5
            @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
            public final void onFail(String errorCode, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("split job fail:");
                sb.append(errorMsg);
                sb.append("  config=");
                sb.append(c0lli);
                CreativeMonitorExperiment.LJII("tools_optimize_extra_video_info", new RecordServiceBaseImpl$splitVideoAudioSuspend$2$splitParams$1$mobSplit$1(recordConfig, jCurrentTimeMillis, 0, booleanRef, errorCode, StringBuilderCache.release(sb), c0lli));
                C1G59.LJI(C423330Gc4.LIZIZ, errorMsg);
                Throwable th = new Throwable();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("split job fail:");
                sb2.append(errorMsg);
                sb2.append("  config=");
                sb2.append(c0lli);
                EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb2));
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<Pair<Integer, Integer>> cancellableContinuation = cancellableContinuationImpl;
                    Object objCreateFailure = ResultKt.createFailure(new RuntimeException("split failed"));
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
            public final void onSuccess(int i, int i2) {
                CreativeMonitorExperiment.LJII("tools_optimize_extra_video_info", new RecordServiceBaseImpl$splitVideoAudioSuspend$2$splitParams$1$mobSplit$1(recordConfig, jCurrentTimeMillis, 1, booleanRef, "0", null, c0lli));
                C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video&audio split is success. config=");
                sb.append(c0lli);
                C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb));
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<Pair<Integer, Integer>> cancellableContinuation = cancellableContinuationImpl;
                    Pair pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
                    Result.m1866constructorimpl(pair);
                    cancellableContinuation.resumeWith(pair);
                }
            }
        });
        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useSplitVideo=");
        sb.append(splitParams.getUseSplitVideo());
        C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb));
        if (z) {
            booleanRef.element = true;
            this.LIZIZ.splitForDuet(splitParams, true);
        } else {
            this.LIZIZ.split(splitParams, true);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void startDuet(Context context, RecordConfig config, DuetConfig duetConfig, IRecordService.UICallback uICallback, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(duetConfig, "duetConfig");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2430921(config, duetConfig, context, uICallback, str2, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IRecordService
    public final void isLocalVideoCanImport(final Context context, String ef, MediaModel mediaModel, final long j, final long j2, Function2<? super String, ? super Long, Unit> onSuccess, final Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ef, "ef");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        new LocalVideoLegalChecker(context).LIZIZ(mediaModel, j, j2, true, null, new ALambdaS896S0100000_12((Function2) onSuccess, (Function2<? super String, ? super String, Unit>) 300), new Function1<C0K3V, Unit>() { // from class: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl.isLocalVideoCanImport.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0K3V c0k3v) {
                C0K3V it = c0k3v;
                Intrinsics.checkNotNullParameter(it, "it");
                C1403505Uo.LIZIZ(context, it.LJ, (int) j, (int) j2, -1);
                onError.invoke(it.LIZIZ, Long.valueOf(it.LIZJ), Integer.valueOf(it.LJ), it.LJFF);
                return Unit.INSTANCE;
            }
        });
    }
}
