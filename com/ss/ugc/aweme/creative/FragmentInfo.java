package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.ui.EmbaddedWindowInfo;
import com.ss.ugc.aweme.creative.BackgroundVideoData;
import com.ss.ugc.aweme.creative.ClipReportModel;
import com.ss.ugc.aweme.creative.FragmentChallengeData;
import com.ss.ugc.aweme.creative.FragmentInfo;
import com.ss.ugc.aweme.creative.FragmentPropInfo;
import com.ss.ugc.aweme.creative.RecordSecurityData;
import com.ss.ugc.aweme.creative.SavePhotoPropData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class FragmentInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<FragmentInfo> CREATOR = new Parcelable.Creator<FragmentInfo>() { // from class: X.0TR4
        @Override // android.os.Parcelable.Creator
        public final FragmentInfo[] newArray(int i) {
            return new FragmentInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentInfo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Boolean boolValueOf;
            boolean z6;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(FragmentInfo.class.getClassLoader()));
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            double d = parcel.readDouble();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            int i4 = parcel.readInt();
            String string4 = parcel.readString();
            int i5 = parcel.readInt();
            BackgroundVideoData backgroundVideoData = (BackgroundVideoData) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i6 = parcel.readInt();
            SavePhotoPropData savePhotoPropData = (SavePhotoPropData) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string5 = parcel.readString();
            RecordSecurityData recordSecurityData = (RecordSecurityData) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            FragmentChallengeData fragmentChallengeData = (FragmentChallengeData) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String string6 = parcel.readString();
            int i7 = parcel.readInt();
            FragmentPropInfo fragmentPropInfo = (FragmentPropInfo) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            int i8 = parcel.readInt();
            String string7 = parcel.readString();
            EmbaddedWindowInfo embaddedWindowInfo = (EmbaddedWindowInfo) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            Float fValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf = Boolean.valueOf(z5);
            }
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf2 = Boolean.valueOf(z6);
            }
            ClipReportModel clipReportModel = (ClipReportModel) parcel.readParcelable(FragmentInfo.class.getClassLoader());
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
            String string14 = parcel.readString();
            if (parcel.readInt() != 0) {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new FragmentInfo(i, arrayList, string, string2, string3, d, z, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, i4, string4, i5, backgroundVideoData, z2, i6, savePhotoPropData, z3, string5, recordSecurityData, arrayListCreateStringArrayList3, fragmentChallengeData, z4, string6, i7, fragmentPropInfo, i8, string7, embaddedWindowInfo, boolValueOf, string8, boolValueOf2, clipReportModel, string9, string10, string11, string12, string13, arrayListCreateStringArrayList4, arrayListCreateStringArrayList5, string14, fValueOf);
        }
    };

    @SerializedName("anti_shake")
    public boolean antiShake;

    @SerializedName("ar_text")
    public List<String> arText;

    @SerializedName("beauty_meta_data")
    public List<BeautyMetaData> beautyMetaData;

    @SerializedName("camera_length_info")
    public String cameraLengthInfo;

    @SerializedName("camera_position")
    public int cameraPosition;

    @SerializedName("challenge")
    public FragmentChallengeData challenge;

    @SerializedName("clip_report")
    public ClipReportModel clipReport;

    @SerializedName("customized_business_extra")
    public String customizedBusinessExtra;

    @SerializedName("customized_prop_icon_path")
    public String customizedPropIconPath;

    @SerializedName("customized_prop_id")
    public String customizedPropId;

    @SerializedName("customized_prop_path")
    public String customizedPropPath;

    @SerializedName("delay_record_mode")
    public int delayRecordMode;

    @SerializedName("diy_type")
    public String diyType;

    @SerializedName("duet_green_screen_appearance_duration")
    public int duetGreenScreenAppearanceDuration;

    @SerializedName("edit_page_button_style")
    public int editPageButtonStyle;

    @SerializedName("filter_id")
    public String filterId;

    @SerializedName("filter_name")
    public String filterName;

    @SerializedName("is_commerce")
    public boolean isCommerce;

    @SerializedName("is_support_extract_frame")
    public Boolean isSupportExtractFrame;

    @SerializedName("is_use_text_sticker")
    public Boolean isUseTextSticker;

    @SerializedName("is_use_upload_sticker")
    public boolean isUseUploadSticker;

    @SerializedName("pic2video_source")
    public String pic2videoSource;

    @SerializedName("prop_bind_music_ids")
    public List<String> propBindMusicIds;

    @SerializedName("prop_info")
    public FragmentPropInfo propInfo;

    @SerializedName("prop_save_photo")
    public SavePhotoPropData propSavePhoto;

    @SerializedName("prop_text")
    public List<String> propText;

    @SerializedName("prop_video")
    public BackgroundVideoData propVideo;

    @SerializedName("record_duration")
    public int recordDuration;

    @SerializedName("security")
    public RecordSecurityData security;

    @SerializedName("speed")
    public double speed;

    @SerializedName("sticker_default_cover_frame_timestamp")
    public Float stickerDefaultCoverFrameTimestamp;

    @SerializedName("sticker_id")
    public String stickerId;

    @SerializedName("sticker_name")
    public String stickerName;

    @SerializedName("sticker_poi_id")
    public String stickerPoiId;

    @SerializedName("sticker_sensor_text")
    public List<String> stickerSensorText;

    @SerializedName("sticker_transparent_extra")
    public List<String> stickerTransparentExtra;

    @SerializedName("support_retake")
    public boolean supportRetake;

    @SerializedName("template_prop_id")
    public String templatePropId;

    @SerializedName("upload_type_sticker_select_media_size")
    public int uploadTypeStickerSelectMediaSize;

    @SerializedName("window_info")
    public EmbaddedWindowInfo windowInfo;

    @SerializedName("words")
    public String words;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.cameraPosition);
        List<BeautyMetaData> list = this.beautyMetaData;
        dest.writeInt(list.size());
        Iterator<BeautyMetaData> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.filterId);
        dest.writeString(this.filterName);
        dest.writeString(this.stickerId);
        dest.writeDouble(this.speed);
        dest.writeInt(this.antiShake ? 1 : 0);
        dest.writeStringList(this.arText);
        dest.writeStringList(this.propText);
        dest.writeInt(this.delayRecordMode);
        dest.writeString(this.pic2videoSource);
        dest.writeInt(this.recordDuration);
        dest.writeParcelable(this.propVideo, i);
        dest.writeInt(this.isUseUploadSticker ? 1 : 0);
        dest.writeInt(this.uploadTypeStickerSelectMediaSize);
        dest.writeParcelable(this.propSavePhoto, i);
        dest.writeInt(this.isCommerce ? 1 : 0);
        dest.writeString(this.stickerPoiId);
        dest.writeParcelable(this.security, i);
        dest.writeStringList(this.propBindMusicIds);
        dest.writeParcelable(this.challenge, i);
        dest.writeInt(this.supportRetake ? 1 : 0);
        dest.writeString(this.cameraLengthInfo);
        dest.writeInt(this.duetGreenScreenAppearanceDuration);
        dest.writeParcelable(this.propInfo, i);
        dest.writeInt(this.editPageButtonStyle);
        dest.writeString(this.words);
        dest.writeParcelable(this.windowInfo, i);
        Boolean bool = this.isUseTextSticker;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.stickerName);
        Boolean bool2 = this.isSupportExtractFrame;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeParcelable(this.clipReport, i);
        dest.writeString(this.templatePropId);
        dest.writeString(this.customizedPropId);
        dest.writeString(this.customizedPropIconPath);
        dest.writeString(this.customizedPropPath);
        dest.writeString(this.diyType);
        dest.writeStringList(this.stickerTransparentExtra);
        dest.writeStringList(this.stickerSensorText);
        dest.writeString(this.customizedBusinessExtra);
        Float f = this.stickerDefaultCoverFrameTimestamp;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final boolean getAntiShake() {
        return this.antiShake;
    }

    public final List<String> getArText() {
        return this.arText;
    }

    public final List<BeautyMetaData> getBeautyMetaData() {
        return this.beautyMetaData;
    }

    public final String getCameraLengthInfo() {
        return this.cameraLengthInfo;
    }

    public final int getCameraPosition() {
        return this.cameraPosition;
    }

    public final FragmentChallengeData getChallenge() {
        return this.challenge;
    }

    public final ClipReportModel getClipReport() {
        return this.clipReport;
    }

    public final String getCustomizedBusinessExtra() {
        return this.customizedBusinessExtra;
    }

    public final String getCustomizedPropIconPath() {
        return this.customizedPropIconPath;
    }

    public final String getCustomizedPropId() {
        return this.customizedPropId;
    }

    public final String getCustomizedPropPath() {
        return this.customizedPropPath;
    }

    public final int getDelayRecordMode() {
        return this.delayRecordMode;
    }

    public final String getDiyType() {
        return this.diyType;
    }

    public final int getDuetGreenScreenAppearanceDuration() {
        return this.duetGreenScreenAppearanceDuration;
    }

    public final int getEditPageButtonStyle() {
        return this.editPageButtonStyle;
    }

    public final String getFilterId() {
        return this.filterId;
    }

    public final String getFilterName() {
        return this.filterName;
    }

    public final String getPic2videoSource() {
        return this.pic2videoSource;
    }

    public final List<String> getPropBindMusicIds() {
        return this.propBindMusicIds;
    }

    public final FragmentPropInfo getPropInfo() {
        return this.propInfo;
    }

    public final SavePhotoPropData getPropSavePhoto() {
        return this.propSavePhoto;
    }

    public final List<String> getPropText() {
        return this.propText;
    }

    public final BackgroundVideoData getPropVideo() {
        return this.propVideo;
    }

    public final int getRecordDuration() {
        return this.recordDuration;
    }

    public final RecordSecurityData getSecurity() {
        return this.security;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final Float getStickerDefaultCoverFrameTimestamp() {
        return this.stickerDefaultCoverFrameTimestamp;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getStickerName() {
        return this.stickerName;
    }

    public final String getStickerPoiId() {
        return this.stickerPoiId;
    }

    public final List<String> getStickerSensorText() {
        return this.stickerSensorText;
    }

    public final List<String> getStickerTransparentExtra() {
        return this.stickerTransparentExtra;
    }

    public final boolean getSupportRetake() {
        return this.supportRetake;
    }

    public final String getTemplatePropId() {
        return this.templatePropId;
    }

    public final int getUploadTypeStickerSelectMediaSize() {
        return this.uploadTypeStickerSelectMediaSize;
    }

    public final EmbaddedWindowInfo getWindowInfo() {
        return this.windowInfo;
    }

    public final String getWords() {
        return this.words;
    }

    public final boolean isCommerce() {
        return this.isCommerce;
    }

    public final Boolean isSupportExtractFrame() {
        return this.isSupportExtractFrame;
    }

    public final Boolean isUseTextSticker() {
        return this.isUseTextSticker;
    }

    public final boolean isUseUploadSticker() {
        return this.isUseUploadSticker;
    }

    public FragmentInfo() {
        this(0, new ArrayList(), null, null, null, 0.0d, false, new ArrayList(), new ArrayList(), 0, null, 0, null, false, 0, null, false, null, null, new ArrayList(), null, false, null, 0, null, 0, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, null);
    }

    public final void setAntiShake(boolean z) {
        this.antiShake = z;
    }

    public final void setCameraLengthInfo(String str) {
        this.cameraLengthInfo = str;
    }

    public final void setCameraPosition(int i) {
        this.cameraPosition = i;
    }

    public final void setChallenge(FragmentChallengeData fragmentChallengeData) {
        this.challenge = fragmentChallengeData;
    }

    public final void setClipReport(ClipReportModel clipReportModel) {
        this.clipReport = clipReportModel;
    }

    public final void setCommerce(boolean z) {
        this.isCommerce = z;
    }

    public final void setCustomizedBusinessExtra(String str) {
        this.customizedBusinessExtra = str;
    }

    public final void setCustomizedPropIconPath(String str) {
        this.customizedPropIconPath = str;
    }

    public final void setCustomizedPropId(String str) {
        this.customizedPropId = str;
    }

    public final void setCustomizedPropPath(String str) {
        this.customizedPropPath = str;
    }

    public final void setDelayRecordMode(int i) {
        this.delayRecordMode = i;
    }

    public final void setDiyType(String str) {
        this.diyType = str;
    }

    public final void setDuetGreenScreenAppearanceDuration(int i) {
        this.duetGreenScreenAppearanceDuration = i;
    }

    public final void setEditPageButtonStyle(int i) {
        this.editPageButtonStyle = i;
    }

    public final void setFilterId(String str) {
        this.filterId = str;
    }

    public final void setFilterName(String str) {
        this.filterName = str;
    }

    public final void setPic2videoSource(String str) {
        this.pic2videoSource = str;
    }

    public final void setPropInfo(FragmentPropInfo fragmentPropInfo) {
        this.propInfo = fragmentPropInfo;
    }

    public final void setPropSavePhoto(SavePhotoPropData savePhotoPropData) {
        this.propSavePhoto = savePhotoPropData;
    }

    public final void setPropVideo(BackgroundVideoData backgroundVideoData) {
        this.propVideo = backgroundVideoData;
    }

    public final void setRecordDuration(int i) {
        this.recordDuration = i;
    }

    public final void setSecurity(RecordSecurityData recordSecurityData) {
        this.security = recordSecurityData;
    }

    public final void setSpeed(double d) {
        this.speed = d;
    }

    public final void setStickerDefaultCoverFrameTimestamp(Float f) {
        this.stickerDefaultCoverFrameTimestamp = f;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setStickerName(String str) {
        this.stickerName = str;
    }

    public final void setStickerPoiId(String str) {
        this.stickerPoiId = str;
    }

    public final void setSupportExtractFrame(Boolean bool) {
        this.isSupportExtractFrame = bool;
    }

    public final void setSupportRetake(boolean z) {
        this.supportRetake = z;
    }

    public final void setTemplatePropId(String str) {
        this.templatePropId = str;
    }

    public final void setUploadTypeStickerSelectMediaSize(int i) {
        this.uploadTypeStickerSelectMediaSize = i;
    }

    public final void setUseTextSticker(Boolean bool) {
        this.isUseTextSticker = bool;
    }

    public final void setUseUploadSticker(boolean z) {
        this.isUseUploadSticker = z;
    }

    public final void setWindowInfo(EmbaddedWindowInfo embaddedWindowInfo) {
        this.windowInfo = embaddedWindowInfo;
    }

    public final void setWords(String str) {
        this.words = str;
    }

    public final void setArText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.arText = list;
    }

    public final void setBeautyMetaData(List<BeautyMetaData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.beautyMetaData = list;
    }

    public final void setPropBindMusicIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.propBindMusicIds = list;
    }

    public final void setPropText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.propText = list;
    }

    public final void setStickerSensorText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stickerSensorText = list;
    }

    public final void setStickerTransparentExtra(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stickerTransparentExtra = list;
    }

    public FragmentInfo(int i, List<BeautyMetaData> beautyMetaData, String str, String str2, String str3, double d, boolean z, List<String> arText, List<String> propText, int i2, String str4, int i3, BackgroundVideoData backgroundVideoData, boolean z2, int i4, SavePhotoPropData savePhotoPropData, boolean z3, String str5, RecordSecurityData recordSecurityData, List<String> propBindMusicIds, FragmentChallengeData fragmentChallengeData, boolean z4, String str6, int i5, FragmentPropInfo fragmentPropInfo, int i6, String str7, EmbaddedWindowInfo embaddedWindowInfo, Boolean bool, String str8, Boolean bool2, ClipReportModel clipReportModel, String str9, String str10, String str11, String str12, String str13, List<String> stickerTransparentExtra, List<String> stickerSensorText, String str14, Float f) {
        Intrinsics.checkNotNullParameter(beautyMetaData, "beautyMetaData");
        Intrinsics.checkNotNullParameter(arText, "arText");
        Intrinsics.checkNotNullParameter(propText, "propText");
        Intrinsics.checkNotNullParameter(propBindMusicIds, "propBindMusicIds");
        Intrinsics.checkNotNullParameter(stickerTransparentExtra, "stickerTransparentExtra");
        Intrinsics.checkNotNullParameter(stickerSensorText, "stickerSensorText");
        this.cameraPosition = i;
        this.beautyMetaData = beautyMetaData;
        this.filterId = str;
        this.filterName = str2;
        this.stickerId = str3;
        this.speed = d;
        this.antiShake = z;
        this.arText = arText;
        this.propText = propText;
        this.delayRecordMode = i2;
        this.pic2videoSource = str4;
        this.recordDuration = i3;
        this.propVideo = backgroundVideoData;
        this.isUseUploadSticker = z2;
        this.uploadTypeStickerSelectMediaSize = i4;
        this.propSavePhoto = savePhotoPropData;
        this.isCommerce = z3;
        this.stickerPoiId = str5;
        this.security = recordSecurityData;
        this.propBindMusicIds = propBindMusicIds;
        this.challenge = fragmentChallengeData;
        this.supportRetake = z4;
        this.cameraLengthInfo = str6;
        this.duetGreenScreenAppearanceDuration = i5;
        this.propInfo = fragmentPropInfo;
        this.editPageButtonStyle = i6;
        this.words = str7;
        this.windowInfo = embaddedWindowInfo;
        this.isUseTextSticker = bool;
        this.stickerName = str8;
        this.isSupportExtractFrame = bool2;
        this.clipReport = clipReportModel;
        this.templatePropId = str9;
        this.customizedPropId = str10;
        this.customizedPropIconPath = str11;
        this.customizedPropPath = str12;
        this.diyType = str13;
        this.stickerTransparentExtra = stickerTransparentExtra;
        this.stickerSensorText = stickerSensorText;
        this.customizedBusinessExtra = str14;
        this.stickerDefaultCoverFrameTimestamp = f;
    }
}
