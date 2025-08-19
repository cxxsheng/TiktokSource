package com.ss.android.ugc.aweme.shortvideo.infini;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.ExternalTrackComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.aweme.creative.FilterModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackDataKt {
    public static final List<InfiniClipOriginalData> LIZIZ(PackComposer packComposer) {
        Intrinsics.checkNotNullParameter(packComposer, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packComposer.getClips().iterator();
        while (it.hasNext()) {
            arrayList.add(LJ((ClipComposer) it.next()));
        }
        return arrayList;
    }

    public static final List<InfiniExternalTrackData> LIZ(PackComposer packComposer) {
        Intrinsics.checkNotNullParameter(packComposer, "<this>");
        ArrayList arrayList = new ArrayList();
        for (ExternalTrackComposer externalTrackComposer : packComposer.getExternalTracks()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = externalTrackComposer.getTrackClips().iterator();
            while (it.hasNext()) {
                arrayList2.add(LJ((ClipComposer) it.next()));
            }
            arrayList.add(new InfiniExternalTrackData(externalTrackComposer.getTrackName(), arrayList2));
        }
        return arrayList;
    }

    public static final ClipComposer LIZLLL(InfiniClipOriginalData infiniClipOriginalData) {
        Intrinsics.checkNotNullParameter(infiniClipOriginalData, "<this>");
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setType(infiniClipOriginalData.getType());
        clipComposer.setFrom(infiniClipOriginalData.getFrom());
        clipComposer.setScale(infiniClipOriginalData.getScale());
        clipComposer.setDuration(infiniClipOriginalData.getDuration());
        clipComposer.setOriginWidth(infiniClipOriginalData.getOriginWidth());
        clipComposer.setOriginHeight(infiniClipOriginalData.getOriginHeight());
        clipComposer.setOriginFileSize(infiniClipOriginalData.getOriginFileSize());
        clipComposer.setOriginMimeType(infiniClipOriginalData.getOriginMimeType());
        clipComposer.setOriginColorSpace(infiniClipOriginalData.getOriginColorSpace());
        clipComposer.setOriginOrientation(infiniClipOriginalData.getOriginOrientation());
        clipComposer.setOriginCodeId(infiniClipOriginalData.getOriginCodeId());
        clipComposer.setOriginFps(infiniClipOriginalData.getOriginFps());
        clipComposer.setOriginBitrate(infiniClipOriginalData.getOriginBitrate());
        clipComposer.setOriginRotation(infiniClipOriginalData.getOriginRotation());
        clipComposer.setFileUrl(infiniClipOriginalData.getDraftDirFilePath());
        clipComposer.setNeedTranscode(infiniClipOriginalData.getNeedTranscode());
        clipComposer.setFastImport(infiniClipOriginalData.isFastImport());
        clipComposer.setRecordMp4(infiniClipOriginalData.isRecordMp4());
        clipComposer.setFastImportErrorCode(infiniClipOriginalData.getFastImportErrorCode());
        clipComposer.setFileUri(infiniClipOriginalData.getOriginResourcePath());
        clipComposer.setHDR(infiniClipOriginalData.isHDR());
        clipComposer.setRgbaBufferPath(infiniClipOriginalData.getRgbaBufferPath());
        clipComposer.setRgbaWidth(infiniClipOriginalData.getRgbaWidth());
        clipComposer.setRgbaHeight(infiniClipOriginalData.getRgbaHeight());
        clipComposer.setVoicePath(infiniClipOriginalData.getOriginSoundPath());
        clipComposer.setLivePhoto(infiniClipOriginalData.getLivePhoto());
        clipComposer.setFileAbsolutePath(infiniClipOriginalData.getOriginAbsolutePath());
        clipComposer.setAigcEffectId(infiniClipOriginalData.getAigcEffectId());
        clipComposer.setUseTakePhotoHD(infiniClipOriginalData.getUseTakePhotoHD());
        return clipComposer;
    }

    public static final InfiniClipOriginalData LJ(ClipComposer clipComposer) {
        AlbumData albumData;
        Intrinsics.checkNotNullParameter(clipComposer, "<this>");
        InfiniResourceMode type = clipComposer.getType();
        InfiniResourceFrom from = clipComposer.getFrom();
        float scale = clipComposer.getScale();
        int duration = clipComposer.getDuration();
        int originWidth = clipComposer.getOriginWidth();
        int originHeight = clipComposer.getOriginHeight();
        long originFileSize = clipComposer.getOriginFileSize();
        String originMimeType = clipComposer.getOriginMimeType();
        String originColorSpace = clipComposer.getOriginColorSpace();
        int originOrientation = clipComposer.getOriginOrientation();
        int originCodeId = clipComposer.getOriginCodeId();
        int originFps = clipComposer.getOriginFps();
        int originBitrate = clipComposer.getOriginBitrate();
        int originRotation = clipComposer.getOriginRotation();
        String fileUrl = clipComposer.getFileUrl();
        boolean needTranscode = clipComposer.getNeedTranscode();
        boolean zIsFastImport = clipComposer.isFastImport();
        boolean zIsRecordMp4 = clipComposer.isRecordMp4();
        int fastImportErrorCode = clipComposer.getFastImportErrorCode();
        String fileUri = clipComposer.getFileUri();
        boolean zIsHDR = clipComposer.isHDR();
        String rgbaBufferPath = clipComposer.getRgbaBufferPath();
        int rgbaWidth = clipComposer.getRgbaWidth();
        int rgbaHeight = clipComposer.getRgbaHeight();
        String voicePath = clipComposer.getVoicePath();
        Pair<Float, Float> clipCropLeftTopPoint = clipComposer.getClipCropLeftTopPoint();
        Pair<Float, Float> clipCropRightBottomPoint = clipComposer.getClipCropRightBottomPoint();
        boolean zIsLivePhoto = clipComposer.isLivePhoto();
        long albumId = clipComposer.getAlbumId();
        String assetId = clipComposer.getAssetId();
        Object albumData2 = clipComposer.getAlbumData();
        if (albumData2 instanceof AlbumData) {
            albumData = (AlbumData) albumData2;
        } else {
            albumData = null;
        }
        return new InfiniClipOriginalData(type, from, scale, duration, originWidth, originHeight, originFileSize, originMimeType, originColorSpace, originOrientation, originCodeId, originFps, originBitrate, originRotation, fileUrl, needTranscode, zIsFastImport, zIsRecordMp4, fastImportErrorCode, fileUri, clipComposer.getFileAbsolutePath(), zIsHDR, rgbaBufferPath, rgbaWidth, rgbaHeight, voicePath, null, -1L, clipCropLeftTopPoint, clipCropRightBottomPoint, zIsLivePhoto, albumId, assetId, null, albumData, new ArrayList(), clipComposer.getAigcEffectId(), clipComposer.getUseTakePhotoHD());
    }

    public static final void LIZJ(InfiniPackData infiniPackData, Throwable from) {
        String editFilterId;
        String editFilterId2;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        Intrinsics.checkNotNullParameter(from, "from");
        SubtitlesTemplateInfo templateInfo = null;
        IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_stack", Log.getStackTraceString(from)), TuplesKt.to("pic_cnt", String.valueOf(infiniPackData.getOriginDataList().size())), TuplesKt.to("pack_mode", String.valueOf(infiniPackData.getMode().ordinal())), TuplesKt.to("resource_mode", CollectionsKt___CollectionsKt.joinToString$default(infiniPackData.getOriginDataList(), null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(354), 31, null)), TuplesKt.to("pack_frame_mode", String.valueOf(infiniPackData.getFrameMode().ordinal())), TuplesKt.to("edited_data", GsonProtectorUtils.toJson(CukaieManifest.LJ(), infiniPackData.getEditedData())), TuplesKt.to("effect_data", GsonProtectorUtils.toJson(CukaieManifest.LJ(), infiniPackData.getEditPageEffectData())), TuplesKt.to("use_brush", String.valueOf(infiniPackData.getBrushData().getUseBrush())), TuplesKt.to("ai_image_expand", String.valueOf(infiniPackData.getAiImageExpandData().getStatus())), TuplesKt.to("is_erase_used", String.valueOf(infiniPackData.getEraseData().isEraseUsed())), TuplesKt.to("enable_ai_enhance", String.valueOf(infiniPackData.getAiEnhanceData().getStatus())));
        FilterModel filterModel = infiniPackData.getFilterModel();
        if (filterModel != null) {
            editFilterId = filterModel.getEditFilterId();
        } else {
            editFilterId = null;
        }
        if (TextUtils.isEmpty(editFilterId)) {
            FilterModel filterModel2 = infiniPackData.getFilterModel();
            if (filterModel2 == null || (editFilterId2 = filterModel2.getEditFilterId()) == null) {
                editFilterId2 = "";
            }
            mapMutableMapOf.put("filter_id", editFilterId2);
        }
        if (!infiniPackData.getAdvanceEditEffectData().getAdvanceEditEffectList().isEmpty()) {
            mapMutableMapOf.put("adv_effect_id", CollectionsKt___CollectionsKt.joinToString$default(infiniPackData.getAdvanceEditEffectData().getAdvanceEditEffectList(), null, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(44), 31, null));
        }
        if (true ^ infiniPackData.getSlotAdjustment().isEmpty()) {
            String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), infiniPackData.getSlotAdjustment());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            mapMutableMapOf.put("adjustment_list", json);
        }
        InfiniSubtitlesTemplateData subtitlesTemplate = infiniPackData.getSubtitlesTemplate();
        if (subtitlesTemplate != null && subtitlesTemplate.getTemplateInfo() != null) {
            Gson gsonLJ = CukaieManifest.LJ();
            InfiniSubtitlesTemplateData subtitlesTemplate2 = infiniPackData.getSubtitlesTemplate();
            if (subtitlesTemplate2 != null) {
                templateInfo = subtitlesTemplate2.getTemplateInfo();
            }
            String json2 = GsonProtectorUtils.toJson(gsonLJ, templateInfo);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            mapMutableMapOf.put("subtitle_template", json2);
        }
        if (infiniPackData.getInfiniBeautyData().getHasApplyBeauty()) {
            mapMutableMapOf.put("beauty_data", CollectionsKt___CollectionsKt.joinToString$default(infiniPackData.getInfiniBeautyData().getBeautyModelList(), null, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(58), 31, null));
        }
        iAVMobServiceProvideMobService.onEventV3("tools_nle_string_invalid", mapMutableMapOf);
    }
}
