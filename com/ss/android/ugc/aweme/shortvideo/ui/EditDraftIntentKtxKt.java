package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C01ZR;
import X.C11HA;
import X.C1FEY;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2325508x8;
import X.C701730RXs;
import X.C702490RaG;
import X.C702560RaN;
import X.C702680RaZ;
import X.C729620Scv;
import X.C749730TMi;
import X.C749760TMl;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS129S0110000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditDraftIntentKtxKt {
    /* JADX WARN: Type inference failed for: r0v216, types: [T, kotlin.Unit] */
    public static final Intent LIZ(Context context, VideoPublishEditModel model, int i, Intent intent, String str) {
        boolean zBooleanValue;
        String str2;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        CanvasVideoData canvasVideoData;
        ArrayList<String> arrayList2;
        Intent intent2 = intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        if (intent2 == null) {
            intent2 = new Intent();
        }
        intent2.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        intent2.putExtra("NLE", model.getNleData());
        intent2.putExtra("draft_to_edit_from", i);
        intent2.putExtra("workspace", C749730TMi.LIZ(model));
        intent2.putExtra("dir", C1FEY.LIZ);
        intent2.putExtra("camera", model.mCameraPosition);
        intent2.putExtra("filter_lables", model.mCurFilterLabels);
        String str3 = model.recordFilterEnterMethod;
        if (str3 == null) {
            str3 = "";
        }
        intent2.putExtra("record_filter_enter_method", str3);
        intent2.putExtra("filter_ids", model.mCurFilterIds);
        intent2.putExtra("smooth_skin_labels", model.mSmoothSkinLabels);
        intent2.putExtra("smooth_reshape_labels", model.mReshapeLabels);
        intent2.putExtra("extra_prop_card_position", model.getPropCardPosition());
        intent2.putExtra("smooth_eyes_labels", model.mEyesLabels);
        intent2.putExtra("smooth_tanning_labels", model.mTanningLabels);
        intent2.putExtra("extra_aweme_speed", model.videoSpeed);
        intent2.putExtra("extra_av_camera_ids", model.cameraIds);
        Boolean appliedPropAutoSticker = model.getEditContextModel().getAppliedPropAutoSticker();
        if (appliedPropAutoSticker != null) {
            zBooleanValue = appliedPropAutoSticker.booleanValue();
        } else {
            zBooleanValue = true;
        }
        intent2.putExtra("extra_sticker_mention_auto_add", zBooleanValue);
        intent2.putExtra("extra_video_record_metadata", C01ZR.LIZJ(model.metadataMap));
        intent2.putExtra("music_start", model.mMusicStart);
        intent2.putExtra("extra_music_end", model.mMusicEnd);
        intent2.putExtra("wav_form", (Serializable) model.audioTrack);
        intent2.putExtra("video_segment", model.mVideoSegmentsDesc);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        intent2.putExtra("content_type", VideoPublishEditModelExtKt.LJIL(model));
        if (!VideoPublishEditModelExt.LJJJJZ(model) && !model.isMvThemeVideoType() && !model.isCutSameVideoType() && !model.isImageEditMode()) {
            str2 = "shoot";
        } else {
            str2 = "upload";
        }
        intent2.putExtra("content_source", str2);
        intent2.putExtra("hard_encode", model.mHardEncode);
        intent2.putExtra("sticker_path", model.mStickerPath);
        intent2.putExtra("sticker_id", model.getStickers());
        intent2.putExtra("customized_prop_info", model.mCustomizedPropInfo);
        intent2.putExtra("provider", model.propProvider);
        intent2.putExtra("zip_size", model.propZipSize);
        intent2.putExtra("isFromDraft", true);
        intent2.putExtra("videoCoverStartTm", model.getVideoCoverStartTimeInSeconds());
        intent2.putExtra("cover_publish_model", (Parcelable) model.getCoverPublishModel());
        intent2.putExtra("extra_draft_to_edit_from_record_dialog", model.isFromDraftRemindDialog);
        intent2.putExtra("effectList", model.mEffectList);
        intent2.putExtra("extra_video_canvas_width", model.mVideoCanvasWidth);
        intent2.putExtra("extra_video_canvas_height", model.mVideoCanvasHeight);
        ArrayList<ImportVideoInfo> arrayList3 = model.importInfoList;
        if (arrayList3 != null) {
            intent2.putParcelableArrayListExtra("extra_import_video_info_list", arrayList3);
        }
        intent2.putExtra("default_select_sticker_poi", model.defaultSelectStickerPoi);
        POIModel pOIModel = model.getPOIModel();
        if (!(pOIModel instanceof Parcelable)) {
            pOIModel = null;
        }
        intent2.putExtra("poi_struct_in_tools_line", (Parcelable) pOIModel);
        PublishExternalModel publishExternalModel = model.publishExternalModel;
        if (publishExternalModel != null) {
            intent2.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModel);
        }
        C702680RaZ.LJIIIZ(intent2, model.nearbyModel);
        intent2.putExtra("duration_mode", model.mDurationMode);
        intent2.putExtra("task_id", model.nationalTaskId);
        intent2.putExtra("tag_id", model.tagId);
        intent2.putExtra("extra_auto_enhance_state", model.autoEnhanceOn);
        intent2.putExtra("extra_auto_enhance_type", model.autoEnhanceType);
        intent2.putExtra("time_effect", (Parcelable) model.mTimeEffect);
        intent2.putExtra("reaction_params", (Parcelable) model.reactionParams);
        intent2.putExtra("is_muted", model.isMuted);
        intent2.putExtra("music_volume", model.musicVolume);
        intent2.putExtra("voice_volume", model.voiceVolume);
        ClientCherEffectParam clientCherEffectParam = model.veCherEffectParam;
        if (clientCherEffectParam != null) {
            intent2.putExtra("extra_ve_cher_effect_param", (Parcelable) clientCherEffectParam);
        }
        AudioEffectParam audioEffectParam = model.veAudioEffectParam;
        if (audioEffectParam != null) {
            intent2.putExtra("extra_ve_audio_effect_param", (Parcelable) audioEffectParam);
        }
        CommentVideoModel commentVideoModel = model.commentVideoModel;
        if (commentVideoModel != null) {
            intent2.putExtra("comment_video_model", commentVideoModel);
        }
        QuestionInfoModel questionInfoModel = model.questionInfoModel;
        if (questionInfoModel != null) {
            intent2.putExtra("extra_video_question_answer", questionInfoModel);
        }
        C702490RaG.LIZ(intent2, C701730RXs.LIZJ(model), Scene.PUBLISH, Scene.EDIT);
        intent2.putExtra("extract_model", model.extractFramesModel);
        intent2.putExtra("infosticker_model", (Parcelable) model.infoStickerModel);
        intent2.putExtra("extra_auto_enhance_type", model.autoEnhanceType);
        intent2.putExtra("extra_auto_enhance_state", model.autoEnhanceOn);
        intent2.putExtra("av_upload_struct", model.uploadMiscInfoStruct);
        if (model.isMvThemeVideoType() || model.isImageEditMode() || model.isSmartMovieType()) {
            intent2.putExtra("key_mv_theme_data", model.mvCreateVideoData);
            intent2.putExtra("extra_nledraft_path", model.nleDraftPath);
            intent2.putExtra("smart_movie_selected_media", model.smartMovieSelectedMedia);
        }
        if (model.mvMobData != null) {
            intent2.putExtra("extra_mv_entrance", model.mvEntrance);
            MvMobData mvMobData = model.mvMobData;
            Intrinsics.checkNotNull(mvMobData, "null cannot be cast to non-null type java.io.Serializable");
            intent2.putExtra("mv_mob_data", (Serializable) mvMobData);
        }
        if (!model.isVideoImageMixFastImport()) {
            model.getEditImportModel().setVideoImageMixFastImportData(null);
        }
        intent2.putExtra("extra_multi_edit_video_data", (Parcelable) model.multiEditVideoRecordData);
        intent2.putExtra("cutsame_data", (Parcelable) model.getCutSameEditData());
        intent2.putExtra("cutsame_resolution_flag", model.getCutSameResolutionFlag());
        if (TextUtils.isEmpty(model.getEditDuetModel().getDuetItemId()) && model.getReactionParams() == null) {
            z = true;
        } else {
            z = false;
        }
        if (model.getImageAlbumData() != null && model.getImageAlbumData().getImageAlbumItems().size() >= 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ALambdaS129S0110000_16 aLambdaS129S0110000_16 = new ALambdaS129S0110000_16(model, z, 3);
        if (!z2 && model.getEditContextModel().isPhotoMvMode()) {
            if (model.isSmartMovieType()) {
                ArrayList<MediaModel> smartMovieSelectedMedia = model.smartMovieSelectedMedia;
                Intrinsics.checkNotNullExpressionValue(smartMovieSelectedMedia, "smartMovieSelectedMedia");
                arrayList2 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(smartMovieSelectedMedia, 10));
                Iterator<MediaModel> it = smartMovieSelectedMedia.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().getFileLocalUriPath());
                }
            } else {
                arrayList2 = model.mvCreateVideoData.srcSelectMediaList;
            }
            if (arrayList2.isEmpty()) {
                aLambdaS129S0110000_16.invoke();
            } else {
                C2317371Fga.LJII.LJJJJJL().LJFF(model.getEditContextModel().getCreationId(), new C11HA("", true, false, 0L, 0L, true, 60), null);
            }
        } else {
            aLambdaS129S0110000_16.invoke();
        }
        intent2.putExtra("is_disk_manage_mode", model.isDiskManageMode());
        C2317371Fga.LJII.LJJJJZ();
        if (z2) {
            intent2.setClass(context, C2268221DjV.LIZ().LJJLI().getImageEditActivityClass());
            intent2.putExtra("extra_image_edit_data", model.getImageAlbumData());
            intent2.putExtra("is_multi_photo_mode", true);
            Lazy lazy = EnterOldEditPageMarker.LIZ;
            EnterOldEditPageMarker.LIZJ(str, new IllegalStateException(str));
        } else if (!model.isOriginTextMode()) {
            intent2.setClass(context, C2268221DjV.LIZ().LJIIZILJ().getVideoEditActivityClass());
            Lazy lazy2 = EnterOldEditPageMarker.LIZ;
            EnterOldEditPageMarker.LIZJ(str, new IllegalStateException(str));
        }
        intent2.putExtra("extra_is_movie_studio_mode", model.isSmartMovieType());
        if (model.getPreviewInfo() != null) {
            intent2.putExtra("extra_edit_preview_info", (Parcelable) model.getPreviewInfo());
        }
        if (model.getDraftEditTransferModel() != null) {
            intent2.putExtra("extra_draft_transform_model", (Parcelable) model.getDraftEditTransferModel());
        }
        if (!CollectionUtils.isEmpty(model.messageBubbleTexts)) {
            intent2.putStringArrayListExtra("extra_sticker_text", model.messageBubbleTexts);
        }
        BackgroundVideo backgroundVideo = model.backgroundVideo;
        if (backgroundVideo != null) {
            Intrinsics.checkNotNull(backgroundVideo, "null cannot be cast to non-null type android.os.Parcelable");
            intent2.putExtra("extra_background_video", (Parcelable) backgroundVideo);
        }
        intent2.putExtra("picture_source", model.pic2VideoSource);
        C729620Scv.LIZIZ = false;
        intent2.putExtra("sticker_info", model.getStickerInfo());
        if (model.publishFromLive()) {
            intent2.putExtra("live_publish_model", (Serializable) model.livePublishModel);
        }
        intent2.putStringArrayListExtra("extra_camera_lens_info", model.cameraLensInfo);
        intent2.putExtra("extra_text_mode", model.isTextMode);
        C2268221DjV.LIZ().LJIIZILJ().ce().LJIIJ(intent2, model);
        intent2.putExtra("nle_content_path", model.nleContentPath);
        intent2.putExtra("extra_photo_mv_mode_1080p", model.isPhotoMvMode1080p);
        intent2.putExtra("is_photo_mv_music", model.isPhotoMvMusic);
        intent2.putExtra("from_prop_effect_id", model.fromPropEffectId);
        intent2.putExtra("from_customized_id", model.fromCustomizedPropId);
        intent2.putExtra("from_prop_effect_parent_id", model.fromPropEffectParentId);
        intent2.putExtra("is_default_prop", model.isDefaultProp);
        intent2.putExtra("is_default_content", model.isDefaultContent);
        intent2.putExtra("is_from_diy_prop", model.isFromDiyProp);
        intent2.putExtra("extra_plus_icon_type", model.plusIconType);
        if (model.isCanvas() && (canvasVideoData = model.canvasVideoData) != null) {
            intent2.putExtra("extra_photo_canvas_data", canvasVideoData);
        }
        CreationParamsConfig creationParamsConfig = model.getCreationParamsConfig();
        if (creationParamsConfig != null) {
            intent2.putExtra("creation_params_config", creationParamsConfig);
        }
        intent2.putExtra("unmodifiable_publish_params", (Parcelable) model.unmodifierPublishParams);
        intent2.putExtra("extra_category_da", model.categoryDa);
        intent2.putExtra("extra_classics_mv_mode_resolution", model.classicsMvModeResolution);
        intent2.putExtra("extra_aspect_ratio_data", (Parcelable) model.aspectRatioContext);
        intent2.putExtra("red_packet_video_info", (Parcelable) model.redPacketInfo);
        List<AVMusic> list = model.musicSyncMusicList;
        if (list instanceof ArrayList) {
            arrayList = (ArrayList) list;
        } else {
            arrayList = null;
        }
        intent2.putExtra("extra_stickpoint_music_list", arrayList);
        intent2.putExtra("extra_audio_aec_delay_time", model.audioAecDelayTime);
        KtvRecordParam ktvRecordParam = model.ktvRecordParam;
        if (ktvRecordParam != null) {
            intent2.putExtra("ktv_record_param", ktvRecordParam);
        }
        intent2.putExtra("smart_scan_camera_recognition", model.isSmartScan);
        MultiSegmentPropExtra multiSegmentPropExtra = model.multiSegmentPropClipsInfo;
        if (!(multiSegmentPropExtra instanceof Parcelable)) {
            multiSegmentPropExtra = null;
        }
        intent2.putExtra("extra_multi_segment_prop_clips_info", (Parcelable) multiSegmentPropExtra);
        intent2.putExtra("extra_publish_stage", model.publishStage);
        intent2.putExtra("extra_xigua_partner_info", model.appletXiguaPublishSaveInfo);
        C702680RaZ.LJIIIIZZ(intent2, model.getEditReportModel());
        C702560RaN.LJIL(intent2, model.getEditContextModel());
        CaptionModel captionModel = model.getCaptionModel();
        if (captionModel != null) {
            intent2.putExtra("EXTRA_EDIT_CAPTION_MODEL", (Serializable) captionModel);
        }
        if (model.getSmartVideoModel().getSmartVideoType() != -1) {
            SmartVideoModelSession smartVideoModelSessionDataSnapshot = model.getSmartVideoModel().dataSnapshot();
            Intrinsics.checkNotNullExpressionValue(smartVideoModelSessionDataSnapshot, "dataSnapshot(...)");
            C702560RaN.LJJIIZ(intent2, C749760TMl.LIZ(smartVideoModelSessionDataSnapshot));
        }
        DemonstrationContent demonstrationContent = model.getDemonstrationContent();
        if (demonstrationContent != null) {
            intent2.putExtra("extra_demonstration_content", (Serializable) demonstrationContent);
        }
        C702560RaN.LJIJJLI(intent2, model.getEditDuetModel());
        EditPermissionModel editPermissionModel = model.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C702560RaN.LJJIII(intent2, editPermissionModel);
        C702560RaN.LJIJI(intent2, model.getBeautyModel());
        C702560RaN.LJJII(intent2, model.getBeautifySegmentInfo());
        C702560RaN.LJJI(intent2, model.getEditImportModel());
        C702560RaN.LJJIFFI(intent2, model.getEditMusicModel());
        C702560RaN.LJIJJ(intent2, model.getEditChallengeModel());
        AdvanceEditorModel advanceEditorModel = model.getAdvanceEditorModel();
        if (advanceEditorModel != null) {
            intent2.putExtra("extra_advance_editor_model", (Parcelable) advanceEditorModel);
        }
        C702680RaZ.LJIIJ(intent2, model.getSocialData());
        QuickStoryModel quickStoryModel = model.getQuickStoryModel();
        if (quickStoryModel != null) {
            intent2.putExtra("extra_quick_story_model", (Parcelable) quickStoryModel);
        }
        C702680RaZ.LJII(intent2, model.getCommerceModel());
        C702560RaN.LJJ(intent2, model.getEditGameModel());
        EditShareModel shareModel = model.getShareModel();
        if (shareModel != null) {
            intent2.putExtra("extra_edit_share_model", shareModel);
        }
        EditOriginTextModel originTextModel = model.getOriginTextModel();
        if (originTextModel != null) {
            intent2.putExtra("extra_origin_text_model", originTextModel);
        }
        AIGCStickerModel aIGCStickerModel = model.aigcStickerModel;
        if (aIGCStickerModel != null) {
            intent2.putExtra("extra_aigc_model", (Serializable) aIGCStickerModel);
        }
        PublishModel publishModel = model.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        PublishModel publishModel2 = (PublishModel) C2325508x8.LIZ(C2325508x8.LIZJ(publishModel), PublishModel.class);
        if (!VideoPublishEditModelExtKt.LJLJLLL(model) && model.getSmartVideoType() == -1) {
            publishModel2.setCoverImagePath(null);
        }
        C702560RaN.LJJIIJ(intent2, publishModel2);
        AudioAlgorithmModel audioAlgoModel = model.getAudioAlgoModel();
        if (audioAlgoModel != null) {
            intent2.putExtra("extra_audio_algorithm_data", (Parcelable) audioAlgoModel);
        }
        IntentExtKt.putComposerCreationData(intent2, model.getCreation());
        if (model.getEditScanModel() != null) {
            intent2.putExtra("extra_scan_object_data", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), model.getEditScanModel()));
        }
        String dynamicRecordActivityInfo = model.getDynamicRecordActivityInfo();
        if (dynamicRecordActivityInfo != null) {
            intent2.putExtra("dynamic_record_activity_info", dynamicRecordActivityInfo);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = model.getEditPageSlideEffectMobModel();
        if (editPageSlideEffectMobModel != null) {
            intent2.putExtra("extra_edit_page_slide_effect", (Parcelable) editPageSlideEffectMobModel);
        }
        SlideImageTemplateModel slideImageTemplateModel = model.getSlideImageTemplateModel();
        if (slideImageTemplateModel != null) {
            intent2.putExtra("extra_edit_page_slide_image_template", (Parcelable) slideImageTemplateModel);
        }
        LivePhotoDraftModel livePhotoDraftModel = model.getLivePhotoDraftModel();
        if (livePhotoDraftModel != null) {
            intent2.putExtra("extra_live_photo_draft_model", (Parcelable) livePhotoDraftModel);
        }
        intent2.putExtra("extra_ai_effect_text_sticker_model", model.aiEffectCaptionModelList);
        SlideGenericTemplateModel slideGenericTemplateModel = model.getSlideGenericTemplateModel();
        if (slideGenericTemplateModel != null) {
            intent2.putExtra("extra_edit_page_slide_generic_template", (Parcelable) slideGenericTemplateModel);
        }
        EditInsertPropParam editInsertPropParam = model.getEditInsertPropParam();
        if (editInsertPropParam != null) {
            intent2.putExtra("edit_page_insert_prop", (Parcelable) editInsertPropParam);
        }
        return intent2;
    }
}
