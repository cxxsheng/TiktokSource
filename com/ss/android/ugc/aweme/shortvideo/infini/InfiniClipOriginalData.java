package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C2268221DjV;
import X.C2383251IBc;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.property.CreationXBizExpr;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS68S2100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniClipOriginalData implements Serializable {

    @CCG(draftName = "adjustments", owner = "fanxiafei")
    public List<AdjustmentData> adjustments;

    @CCG(draftName = "aigc_effect_id", owner = "zhujinghui.hedgehog")
    public String aigcEffectId;

    @CCG(draftName = "album_data", owner = "duandi")
    public AlbumData albumData;

    @CCG(draftName = "album_id", owner = "chenqian.io")
    public long albumId;

    @CCG(draftName = "asset_id", owner = "zhangjianfeng")
    public String assetId;

    @CCG(draftName = "clip_crop_left_top_point", owner = "hechenyi")
    public Pair<Float, Float> clipCropLeftTopPoint;

    @CCG(draftName = "clip_crop_right_bottom_point", owner = "hechenyi")
    public Pair<Float, Float> clipCropRightBottomPoint;

    @SerializedName("clip_uuid")
    public String clipUUID;

    @SerializedName("crop_decoration")
    public ClipCropDecoration cropDecoration;

    @CCG(draftName = "fileUrl", owner = "panlijian")
    public String draftDirFilePath;

    @CCG(draftName = "file_length", owner = "fanxiafei")
    public long draftFileLength;

    @CCG(draftName = "draft_sound_path", owner = "fanxiafei")
    public String draftSoundPath;

    @CCG(draftName = "duration", owner = "panlijian")
    public final int duration;

    @SuppressSaveToDraft
    public final int fastImportErrorCode;

    @CCG(draftName = "from", owner = "fanxiafei")
    public InfiniResourceFrom from;

    @CCG(draftName = "is_fast_import", owner = "pengzipei")
    public final boolean isFastImport;

    @CCG(draftName = "isHDR", owner = "panlijian")
    public final boolean isHDR;

    @CCG(draftName = "is_record_mp4", owner = "xumingqiang")
    public final boolean isRecordMp4;

    @SerializedName("source_ll")
    public String latlng;
    public transient Pair<Double, Double> latlngPlain;

    @CCG(draftName = "live_photo", owner = "duandi")
    public boolean livePhoto;

    @CCG(draftName = "needTranscode", owner = "panlijian")
    public final boolean needTranscode;

    @CCG(draftName = "originAbsolutePath", owner = "heluxiaohan.xh")
    public String originAbsolutePath;

    @CCG(draftName = "originBitrate", owner = "panlijian")
    public final int originBitrate;

    @CCG(draftName = "originCodeId", owner = "panlijian")
    public final int originCodeId;

    @CCG(draftName = "originColorSpace", owner = "zhangjianfeng")
    public final String originColorSpace;

    @CCG(draftName = "originFileSize", owner = "zhangjianfeng")
    public final long originFileSize;

    @CCG(draftName = "originFps", owner = "panlijian")
    public final int originFps;

    @CCG(draftName = "originHeight", owner = "panlijian")
    public final int originHeight;

    @CCG(draftName = "originMimeType", owner = "zhangjianfeng")
    public final String originMimeType;

    @CCG(draftName = "originOrientation", owner = "panlijian")
    public final int originOrientation;

    @CCG(draftName = "fileUri", owner = "panlijian")
    public String originResourcePath;

    @CCG(draftName = "originRotation", owner = "panlijian")
    public final int originRotation;

    @CCG(draftName = "origin_sound_path", owner = "pengzipei")
    public String originSoundPath;

    @CCG(draftName = "originWidth", owner = "panlijian")
    public final int originWidth;

    @CCG(draftName = "recommend_material_id", owner = "fanxiafei")
    public String recommendMaterialId;

    @CCG(draftName = "rgba_buffer_path", owner = "hongchen.swl")
    public final String rgbaBufferPath;

    @CCG(draftName = "rgba_height", owner = "hongchen.swl")
    public final int rgbaHeight;

    @CCG(draftName = "rgba_width", owner = "hongchen.swl")
    public final int rgbaWidth;

    @CCG(draftName = "scale", owner = "panlijian")
    public final float scale;

    @SerializedName("transform_decoration")
    public ClipTransformDecoration transformDecoration;

    @SerializedName("trim_decoration")
    public ClipTrimDecoration trimDecoration;

    @CCG(draftName = "type", owner = "panlijian")
    public final InfiniResourceMode type;

    @SerializedName("unify_ratio")
    public Pair<Integer, Integer> unifyRatio;

    @CCG(draftName = "use_take_photo_hd", owner = "zachary.gao")
    public boolean useTakePhotoHD;

    public final List<AdjustmentData> getAdjustments() {
        return this.adjustments;
    }

    public final String getAigcEffectId() {
        return this.aigcEffectId;
    }

    public final AlbumData getAlbumData() {
        return this.albumData;
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final Pair<Float, Float> getClipCropLeftTopPoint() {
        return this.clipCropLeftTopPoint;
    }

    public final Pair<Float, Float> getClipCropRightBottomPoint() {
        return this.clipCropRightBottomPoint;
    }

    public final String getClipUUID() {
        return this.clipUUID;
    }

    public final ClipCropDecoration getCropDecoration() {
        return this.cropDecoration;
    }

    public final String getDraftDirFilePath() {
        return this.draftDirFilePath;
    }

    public final long getDraftFileLength() {
        return this.draftFileLength;
    }

    public final String getDraftSoundPath() {
        return this.draftSoundPath;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getFastImportErrorCode() {
        return this.fastImportErrorCode;
    }

    public final InfiniResourceFrom getFrom() {
        return this.from;
    }

    public final String getLatlng() {
        return this.latlng;
    }

    public final Pair<Double, Double> getLatlngPlain() {
        return this.latlngPlain;
    }

    public final boolean getLivePhoto() {
        return this.livePhoto;
    }

    public final boolean getNeedTranscode() {
        return this.needTranscode;
    }

    public final String getOriginAbsolutePath() {
        return this.originAbsolutePath;
    }

    public final int getOriginBitrate() {
        return this.originBitrate;
    }

    public final int getOriginCodeId() {
        return this.originCodeId;
    }

    public final String getOriginColorSpace() {
        return this.originColorSpace;
    }

    public final long getOriginFileSize() {
        return this.originFileSize;
    }

    public final int getOriginFps() {
        return this.originFps;
    }

    public final int getOriginHeight() {
        return this.originHeight;
    }

    public final String getOriginMimeType() {
        return this.originMimeType;
    }

    public final int getOriginOrientation() {
        return this.originOrientation;
    }

    public final String getOriginResourcePath() {
        return this.originResourcePath;
    }

    public final int getOriginRotation() {
        return this.originRotation;
    }

    public final String getOriginSoundPath() {
        return this.originSoundPath;
    }

    public final int getOriginWidth() {
        return this.originWidth;
    }

    public final String getRecommendMaterialId() {
        return this.recommendMaterialId;
    }

    public final String getRgbaBufferPath() {
        return this.rgbaBufferPath;
    }

    public final int getRgbaHeight() {
        return this.rgbaHeight;
    }

    public final int getRgbaWidth() {
        return this.rgbaWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    public final InfiniResourceMode getType() {
        return this.type;
    }

    public final Pair<Integer, Integer> getUnifyRatio() {
        return this.unifyRatio;
    }

    public final boolean getUseTakePhotoHD() {
        return this.useTakePhotoHD;
    }

    public final boolean isFastImport() {
        return this.isFastImport;
    }

    public final boolean isHDR() {
        return this.isHDR;
    }

    public final boolean isRecordMp4() {
        return this.isRecordMp4;
    }

    public final boolean hasTrimDecoration() {
        if (this.trimDecoration != null) {
            return true;
        }
        return false;
    }

    public final long getPlayDuration() {
        ClipTrimDecoration clipTrimDecoration = this.trimDecoration;
        if (clipTrimDecoration != null) {
            return clipTrimDecoration.getTrimDuration();
        }
        return this.duration;
    }

    public final long getPlayStartTime() {
        ClipTrimDecoration clipTrimDecoration = this.trimDecoration;
        if (clipTrimDecoration != null) {
            return clipTrimDecoration.getStartTimeInTrack();
        }
        return 0L;
    }

    public final long getResourceStartTime() {
        ClipTrimDecoration clipTrimDecoration = this.trimDecoration;
        if (clipTrimDecoration != null) {
            return clipTrimDecoration.getResourceStartTime();
        }
        return 0L;
    }

    public final int getRotatedHeight() {
        if (needSwapWH()) {
            return this.originWidth;
        }
        return this.originHeight;
    }

    public final int getRotatedWidth() {
        if (needSwapWH()) {
            return this.originHeight;
        }
        return this.originWidth;
    }

    private final boolean needSwapWH() {
        int i = this.originRotation;
        if (i <= 0 || ((i / 90.0f) + 1) % 2 != 0.0f) {
            return false;
        }
        return true;
    }

    public final boolean is9to16() {
        if (getRotatedWidth() / getRotatedHeight() == 0.5625f) {
            return true;
        }
        return false;
    }

    public InfiniClipOriginalData() {
        this(InfiniResourceMode.NONE, InfiniResourceFrom.NONE, 1.0f, 10000, -1, -1, 0L, null, null, 0, -1, -1, -1, -1, "", false, false, false, -1, "", "", false, null, -1, -1, null, null, -1L, null, null, false, 0L, null, null, null, new ArrayList(), null, false);
    }

    public final void setAigcEffectId(String str) {
        this.aigcEffectId = str;
    }

    public final void setAlbumData(AlbumData albumData) {
        this.albumData = albumData;
    }

    public final void setAlbumId(long j) {
        this.albumId = j;
    }

    public final void setAssetId(String str) {
        this.assetId = str;
    }

    public final void setClipCropLeftTopPoint(Pair<Float, Float> pair) {
        this.clipCropLeftTopPoint = pair;
    }

    public final void setClipCropRightBottomPoint(Pair<Float, Float> pair) {
        this.clipCropRightBottomPoint = pair;
    }

    public final void setCropDecoration(ClipCropDecoration clipCropDecoration) {
        this.cropDecoration = clipCropDecoration;
    }

    public final void setDraftFileLength(long j) {
        this.draftFileLength = j;
    }

    public final void setDraftSoundPath(String str) {
        this.draftSoundPath = str;
    }

    public final void setLatlng(String str) {
        this.latlng = str;
    }

    public final void setLatlngPlain(Pair<Double, Double> pair) {
        this.latlngPlain = pair;
    }

    public final void setLivePhoto(boolean z) {
        this.livePhoto = z;
    }

    public final void setOriginSoundPath(String str) {
        this.originSoundPath = str;
    }

    public final void setRecommendMaterialId(String str) {
        this.recommendMaterialId = str;
    }

    public final void setUseTakePhotoHD(boolean z) {
        this.useTakePhotoHD = z;
    }

    public final void setAdjustments(List<AdjustmentData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.adjustments = list;
    }

    public final void setDraftDirFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.draftDirFilePath = str;
    }

    public final void setFrom(InfiniResourceFrom infiniResourceFrom) {
        Intrinsics.checkNotNullParameter(infiniResourceFrom, "<set-?>");
        this.from = infiniResourceFrom;
    }

    public final void setOriginAbsolutePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originAbsolutePath = str;
    }

    public final void setOriginResourcePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originResourcePath = str;
    }

    public final void setUnifyRatio(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.unifyRatio = pair;
    }

    public final void updateOriginSoundPath(String originSoundPath) {
        Intrinsics.checkNotNullParameter(originSoundPath, "originSoundPath");
        this.originSoundPath = originSoundPath;
    }

    public final void updateSoundFilePath(String sandBoxFilePath) {
        Intrinsics.checkNotNullParameter(sandBoxFilePath, "sandBoxFilePath");
        this.draftSoundPath = sandBoxFilePath;
    }

    public final void updateUUID(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.clipUUID = string;
    }

    public final void store(Map<String, ? extends INLEDecoration> decorationMap) {
        Intrinsics.checkNotNullParameter(decorationMap, "decorationMap");
        for (Map.Entry<String, ? extends INLEDecoration> entry : decorationMap.entrySet()) {
            INLEDecoration value = entry.getValue();
            if (value instanceof ClipTrimDecoration) {
                INLEDecoration value2 = entry.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration");
                this.trimDecoration = (ClipTrimDecoration) value2;
            } else if (value instanceof ClipCropDecoration) {
                INLEDecoration value3 = entry.getValue();
                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration");
                this.cropDecoration = (ClipCropDecoration) value3;
            } else if (value instanceof ClipTransformDecoration) {
                INLEDecoration value4 = entry.getValue();
                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration");
                this.transformDecoration = (ClipTransformDecoration) value4;
            }
        }
    }

    public final void updateFilePath(String creationId, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.draftDirFilePath = str2;
        if (CreationXBizExpr.LIZ()) {
            if (this.from == InfiniResourceFrom.SHOOT && str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(str, this.originResourcePath)) {
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl.LIZ.LIZIZ(new C2383251IBc(creationId, this.originResourcePath, str));
            }
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS68S2100000_18(creationId, str, this, 0));
        }
    }

    public InfiniClipOriginalData(InfiniResourceMode type, InfiniResourceFrom from, float f, int i, int i2, int i3, long j, String str, String str2, int i4, int i5, int i6, int i7, int i8, String draftDirFilePath, boolean z, boolean z2, boolean z3, int i9, String originResourcePath, String originAbsolutePath, boolean z4, String str3, int i10, int i11, String str4, String str5, long j2, Pair<Float, Float> pair, Pair<Float, Float> pair2, boolean z5, long j3, String str6, String str7, AlbumData albumData, List<AdjustmentData> adjustments, String str8, boolean z6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(draftDirFilePath, "draftDirFilePath");
        Intrinsics.checkNotNullParameter(originResourcePath, "originResourcePath");
        Intrinsics.checkNotNullParameter(originAbsolutePath, "originAbsolutePath");
        Intrinsics.checkNotNullParameter(adjustments, "adjustments");
        this.type = type;
        this.from = from;
        this.scale = f;
        this.duration = i;
        this.originWidth = i2;
        this.originHeight = i3;
        this.originFileSize = j;
        this.originMimeType = str;
        this.originColorSpace = str2;
        this.originOrientation = i4;
        this.originCodeId = i5;
        this.originFps = i6;
        this.originBitrate = i7;
        this.originRotation = i8;
        this.draftDirFilePath = draftDirFilePath;
        this.needTranscode = z;
        this.isFastImport = z2;
        this.isRecordMp4 = z3;
        this.fastImportErrorCode = i9;
        this.originResourcePath = originResourcePath;
        this.originAbsolutePath = originAbsolutePath;
        this.isHDR = z4;
        this.rgbaBufferPath = str3;
        this.rgbaWidth = i10;
        this.rgbaHeight = i11;
        this.originSoundPath = str4;
        this.draftSoundPath = str5;
        this.draftFileLength = j2;
        this.clipCropLeftTopPoint = pair;
        this.clipCropRightBottomPoint = pair2;
        this.livePhoto = z5;
        this.albumId = j3;
        this.assetId = str6;
        this.recommendMaterialId = str7;
        this.albumData = albumData;
        this.adjustments = adjustments;
        this.aigcEffectId = str8;
        this.useTakePhotoHD = z6;
        this.clipUUID = "";
        this.unifyRatio = TuplesKt.to(-2, -2);
    }
}
