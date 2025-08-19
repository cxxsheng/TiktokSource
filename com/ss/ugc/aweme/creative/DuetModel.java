package com.ss.ugc.aweme.creative;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class DuetModel implements Serializable {

    @SerializedName("checksum_salt")
    public String checksumSalt;

    @SerializedName("chorus_method")
    public String chorusMethod;

    @SerializedName("duet_audio_checksum")
    public String duetAudioChecksum;

    @SerializedName("duet_audio_path")
    public String duetAudioPath;

    @SerializedName("duet_create_duration")
    public Integer duetCreateDuration;

    @SerializedName("duet_create_media_type")
    public Integer duetCreateMediaType;

    @SerializedName("duet_default_prop")
    public Boolean duetDefaultProp;

    @SerializedName("duet_group_duration")
    public Integer duetGroupDuration;

    @SerializedName("duet_group_id")
    public String duetGroupId;

    @SerializedName("duet_item_id")
    public String duetItemId;

    @SerializedName("duet_layout")
    public String duetLayout;

    @SerializedName("duet_layout_direction")
    public Integer duetLayoutDirection;

    @SerializedName("duet_layout_mode")
    public String duetLayoutMode;

    @SerializedName("duet_origin")
    public String duetOrigin;

    @SerializedName("duet_original_group_id")
    public String duetOriginalGroupId;

    @SerializedName("duet_record_audio_checksum")
    public String duetRecordAudioChecksum;

    @SerializedName("duet_record_video_checksum")
    public String duetRecordVideoChecksum;

    @SerializedName("duet_upload_type")
    public int duetUploadType;

    @SerializedName("duet_video_checksum")
    public String duetVideoChecksum;

    @SerializedName("duet_video_height")
    public int duetVideoHeight;

    @SerializedName("duet_video_path")
    public String duetVideoPath;

    @SerializedName("duet_video_width")
    public int duetVideoWidth;

    @SerializedName("fixed_part_of_title")
    public String fixedPartOfTitle;

    @SerializedName("is_duet_sing")
    public boolean isDuetSing;

    @SerializedName("is_duet_upload")
    public boolean isDuetUpload;

    @SerializedName("material_media_type")
    public Integer materialMediaType;

    @SerializedName("origin_duet_resource_uri")
    public String originDuetResourceUri;

    public final String getChecksumSalt() {
        return this.checksumSalt;
    }

    public final String getChorusMethod() {
        return this.chorusMethod;
    }

    public final String getDuetAudioChecksum() {
        return this.duetAudioChecksum;
    }

    public final String getDuetAudioPath() {
        return this.duetAudioPath;
    }

    public final Integer getDuetCreateDuration() {
        return this.duetCreateDuration;
    }

    public final Integer getDuetCreateMediaType() {
        return this.duetCreateMediaType;
    }

    public final Boolean getDuetDefaultProp() {
        return this.duetDefaultProp;
    }

    public final Integer getDuetGroupDuration() {
        return this.duetGroupDuration;
    }

    public final String getDuetGroupId() {
        return this.duetGroupId;
    }

    public final String getDuetItemId() {
        return this.duetItemId;
    }

    public final String getDuetLayout() {
        return this.duetLayout;
    }

    public final Integer getDuetLayoutDirection() {
        return this.duetLayoutDirection;
    }

    public final String getDuetLayoutMode() {
        return this.duetLayoutMode;
    }

    public final String getDuetOrigin() {
        return this.duetOrigin;
    }

    public final String getDuetOriginalGroupId() {
        return this.duetOriginalGroupId;
    }

    public final String getDuetRecordAudioChecksum() {
        return this.duetRecordAudioChecksum;
    }

    public final String getDuetRecordVideoChecksum() {
        return this.duetRecordVideoChecksum;
    }

    public final int getDuetUploadType() {
        return this.duetUploadType;
    }

    public final String getDuetVideoChecksum() {
        return this.duetVideoChecksum;
    }

    public final int getDuetVideoHeight() {
        return this.duetVideoHeight;
    }

    public final String getDuetVideoPath() {
        return this.duetVideoPath;
    }

    public final int getDuetVideoWidth() {
        return this.duetVideoWidth;
    }

    public final String getFixedPartOfTitle() {
        return this.fixedPartOfTitle;
    }

    public final Integer getMaterialMediaType() {
        return this.materialMediaType;
    }

    public final String getOriginDuetResourceUri() {
        return this.originDuetResourceUri;
    }

    public final boolean isDuetSing() {
        return this.isDuetSing;
    }

    public final boolean isDuetUpload() {
        return this.isDuetUpload;
    }

    public DuetModel() {
        this(null, "", null, null, "", "", null, 0, 0, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setChecksumSalt(String str) {
        this.checksumSalt = str;
    }

    public final void setChorusMethod(String str) {
        this.chorusMethod = str;
    }

    public final void setDuetAudioChecksum(String str) {
        this.duetAudioChecksum = str;
    }

    public final void setDuetCreateDuration(Integer num) {
        this.duetCreateDuration = num;
    }

    public final void setDuetCreateMediaType(Integer num) {
        this.duetCreateMediaType = num;
    }

    public final void setDuetDefaultProp(Boolean bool) {
        this.duetDefaultProp = bool;
    }

    public final void setDuetGroupDuration(Integer num) {
        this.duetGroupDuration = num;
    }

    public final void setDuetGroupId(String str) {
        this.duetGroupId = str;
    }

    public final void setDuetItemId(String str) {
        this.duetItemId = str;
    }

    public final void setDuetLayout(String str) {
        this.duetLayout = str;
    }

    public final void setDuetLayoutDirection(Integer num) {
        this.duetLayoutDirection = num;
    }

    public final void setDuetLayoutMode(String str) {
        this.duetLayoutMode = str;
    }

    public final void setDuetOriginalGroupId(String str) {
        this.duetOriginalGroupId = str;
    }

    public final void setDuetRecordAudioChecksum(String str) {
        this.duetRecordAudioChecksum = str;
    }

    public final void setDuetRecordVideoChecksum(String str) {
        this.duetRecordVideoChecksum = str;
    }

    public final void setDuetSing(boolean z) {
        this.isDuetSing = z;
    }

    public final void setDuetUpload(boolean z) {
        this.isDuetUpload = z;
    }

    public final void setDuetUploadType(int i) {
        this.duetUploadType = i;
    }

    public final void setDuetVideoChecksum(String str) {
        this.duetVideoChecksum = str;
    }

    public final void setDuetVideoHeight(int i) {
        this.duetVideoHeight = i;
    }

    public final void setDuetVideoWidth(int i) {
        this.duetVideoWidth = i;
    }

    public final void setFixedPartOfTitle(String str) {
        this.fixedPartOfTitle = str;
    }

    public final void setMaterialMediaType(Integer num) {
        this.materialMediaType = num;
    }

    public final void setOriginDuetResourceUri(String str) {
        this.originDuetResourceUri = str;
    }

    public final void setDuetAudioPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.duetAudioPath = str;
    }

    public final void setDuetOrigin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.duetOrigin = str;
    }

    public final void setDuetVideoPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.duetVideoPath = str;
    }

    public DuetModel(String str, String duetOrigin, String str2, String str3, String duetVideoPath, String duetAudioPath, String str4, int i, int i2, Integer num, boolean z, boolean z2, int i3, String str5, String str6, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, Integer num3, String str13, Integer num4, Integer num5, Boolean bool) {
        Intrinsics.checkNotNullParameter(duetOrigin, "duetOrigin");
        Intrinsics.checkNotNullParameter(duetVideoPath, "duetVideoPath");
        Intrinsics.checkNotNullParameter(duetAudioPath, "duetAudioPath");
        this.duetItemId = str;
        this.duetOrigin = duetOrigin;
        this.duetLayout = str2;
        this.duetLayoutMode = str3;
        this.duetVideoPath = duetVideoPath;
        this.duetAudioPath = duetAudioPath;
        this.fixedPartOfTitle = str4;
        this.duetVideoWidth = i;
        this.duetVideoHeight = i2;
        this.duetLayoutDirection = num;
        this.isDuetSing = z;
        this.isDuetUpload = z2;
        this.duetUploadType = i3;
        this.chorusMethod = str5;
        this.duetGroupId = str6;
        this.duetGroupDuration = num2;
        this.checksumSalt = str7;
        this.duetAudioChecksum = str8;
        this.duetVideoChecksum = str9;
        this.duetRecordAudioChecksum = str10;
        this.duetRecordVideoChecksum = str11;
        this.duetOriginalGroupId = str12;
        this.materialMediaType = num3;
        this.originDuetResourceUri = str13;
        this.duetCreateMediaType = num4;
        this.duetCreateDuration = num5;
        this.duetDefaultProp = bool;
    }
}
