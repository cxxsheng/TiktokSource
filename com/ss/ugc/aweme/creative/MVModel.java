package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.mvtheme.BeatMvInfo;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.ugc.aweme.creative.MVModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class MVModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MVModel> CREATOR = new Parcelable.Creator<MVModel>() { // from class: X.0TQ8
        @Override // android.os.Parcelable.Creator
        public final MVModel[] newArray(int i) {
            return new MVModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MVModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Boolean boolValueOf;
            Integer numValueOf;
            boolean z4;
            Boolean boolValueOf2;
            boolean z5;
            boolean z6;
            Integer numValueOf2;
            boolean z7;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(MVModel.class.getClassLoader()));
            }
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            AVUploadMiscInfoStruct aVUploadMiscInfoStruct = (AVUploadMiscInfoStruct) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf = Boolean.valueOf(z3);
            }
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                arrayList2.add(parcel.readSerializable());
            }
            ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf2 = Boolean.valueOf(z4);
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            BeatMvInfo beatMvInfo = (BeatMvInfo) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            BirthdayBlessMvParam birthdayBlessMvParam = (BirthdayBlessMvParam) parcel.readSerializable();
            int i8 = parcel.readInt();
            MvCreateVideoData mvCreateVideoData = (MvCreateVideoData) parcel.readSerializable();
            ArrayList<String> arrayListCreateStringArrayList6 = parcel.createStringArrayList();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string9 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList7 = parcel.createStringArrayList();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolValueOf3 = Boolean.valueOf(z7);
            }
            return new MVModel(string, i, string2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, arrayList, i4, z, z2, aVUploadMiscInfoStruct, boolValueOf, i5, arrayList2, arrayListCreateStringArrayList3, arrayListCreateStringArrayList4, arrayListCreateStringArrayList5, string3, numValueOf, string4, string5, string6, boolValueOf2, z5, beatMvInfo, z6, birthdayBlessMvParam, i8, mvCreateVideoData, arrayListCreateStringArrayList6, string7, string8, numValueOf2, string9, arrayListCreateStringArrayList7, string10, string11, boolValueOf3, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("beat_mv_bit_info")
    public BeatMvInfo beatMvBitInfo;

    @SerializedName("birthday_bless_mv_param")
    public BirthdayBlessMvParam birthdayBlessMvParam;

    @SerializedName("classics_mv_mode_resolution")
    public int classicsMvModeResolution;

    @SerializedName("image_template_id")
    public String imageTemplateId;

    @SerializedName("image_template_source")
    public String imageTemplateSource;

    @SerializedName("is_beat_mv")
    public boolean isBeatMv;

    @SerializedName("is_media_template")
    public Boolean isMediaTemplate;

    @SerializedName("is_photo_mv_mode_1080p")
    public boolean isPhotoMvMode1080p;

    @SerializedName("is_photo_mv_music")
    public boolean isPhotoMvMusic;

    @SerializedName("is_red_packet_mv")
    public boolean isRedPacketMv;

    @SerializedName("is_upload_sticker")
    public Boolean isUploadSticker;

    @SerializedName("is_use_rgba_mode")
    public Boolean isUseRgbaMode;

    @SerializedName("local_algorithm_materials")
    public List<String> localAlgorithmMaterials;

    @SerializedName("materials")
    public List<String> materials;

    @SerializedName("misc_info")
    public AVUploadMiscInfoStruct miscInfo;

    @SerializedName("music_ids")
    public List<String> musicIds;

    @SerializedName("mv_auto_save_toast")
    public String mvAutoSaveToast;

    @SerializedName("mv_contact_video_path")
    public String mvContactVideoPath;

    @SerializedName("mv_create_video_data")
    public MvCreateVideoData mvCreateVideoData;

    @SerializedName("mv_entrance")
    public String mvEntrance;

    @SerializedName("mv_extra_info")
    public List<String> mvExtraInfo;

    @SerializedName("mv_id")
    public String mvId;

    @SerializedName("mv_location")
    public Integer mvLocation;

    @SerializedName("mv_request_id")
    public String mvRequestId;

    @SerializedName("mv_source")
    public String mvSource;

    @SerializedName("mv_tab")
    public String mvTab;

    @SerializedName("mv_video_cover")
    public String mvVideoCover;

    @SerializedName("mv_video_cover_start_time")
    public Integer mvVideoCoverStartTime;

    @SerializedName("mv_video_res_unzip_path")
    public String mvVideoResUnzipPath;

    @SerializedName("origin_mv_id")
    public String originMvId;

    @SerializedName("photo_to_save")
    public List<String> photoToSave;

    @SerializedName("res_ratio")
    public int resRatio;

    @SerializedName("rgba_mode_res_ratio")
    public int rgbaModeResRatio;

    @SerializedName("select_media_list")
    public List<String> selectMediaList;

    @SerializedName("select_src_media_list")
    public List<String> selectSrcMediaList;

    @SerializedName("server_material_data")
    public List<NetFileBean> serverMaterialData;

    @SerializedName("slideshow_mv_id")
    public String slideshowMvId;

    @SerializedName("source_item_list")
    public List<MvSourceItemInfo> sourceItemList;

    @SerializedName("template_type")
    public int templateType;

    @SerializedName("videocut_group_id")
    public String videocutGroupId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.slideshowMvId);
        dest.writeInt(this.templateType);
        dest.writeString(this.mvId);
        dest.writeStringList(this.musicIds);
        dest.writeStringList(this.materials);
        List<NetFileBean> list = this.serverMaterialData;
        dest.writeInt(list.size());
        Iterator<NetFileBean> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.resRatio);
        dest.writeInt(this.isPhotoMvMusic ? 1 : 0);
        dest.writeInt(this.isPhotoMvMode1080p ? 1 : 0);
        dest.writeSerializable(this.miscInfo);
        Boolean bool = this.isUseRgbaMode;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.rgbaModeResRatio);
        List<MvSourceItemInfo> list2 = this.sourceItemList;
        dest.writeInt(list2.size());
        Iterator<MvSourceItemInfo> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeSerializable(it2.next());
        }
        dest.writeStringList(this.selectMediaList);
        dest.writeStringList(this.selectSrcMediaList);
        dest.writeStringList(this.photoToSave);
        dest.writeString(this.mvVideoCover);
        Integer num = this.mvVideoCoverStartTime;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.mvContactVideoPath);
        dest.writeString(this.mvVideoResUnzipPath);
        dest.writeString(this.mvAutoSaveToast);
        Boolean bool2 = this.isUploadSticker;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isBeatMv ? 1 : 0);
        dest.writeSerializable(this.beatMvBitInfo);
        dest.writeInt(this.isRedPacketMv ? 1 : 0);
        dest.writeSerializable(this.birthdayBlessMvParam);
        dest.writeInt(this.classicsMvModeResolution);
        dest.writeSerializable(this.mvCreateVideoData);
        dest.writeStringList(this.localAlgorithmMaterials);
        dest.writeString(this.mvEntrance);
        dest.writeString(this.mvSource);
        Integer num2 = this.mvLocation;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.mvTab);
        dest.writeStringList(this.mvExtraInfo);
        dest.writeString(this.mvRequestId);
        dest.writeString(this.originMvId);
        Boolean bool3 = this.isMediaTemplate;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.videocutGroupId);
        dest.writeString(this.imageTemplateId);
        dest.writeString(this.imageTemplateSource);
    }

    public final BeatMvInfo getBeatMvBitInfo() {
        return this.beatMvBitInfo;
    }

    public final BirthdayBlessMvParam getBirthdayBlessMvParam() {
        return this.birthdayBlessMvParam;
    }

    public final int getClassicsMvModeResolution() {
        return this.classicsMvModeResolution;
    }

    public final String getImageTemplateId() {
        return this.imageTemplateId;
    }

    public final String getImageTemplateSource() {
        return this.imageTemplateSource;
    }

    public final List<String> getLocalAlgorithmMaterials() {
        return this.localAlgorithmMaterials;
    }

    public final List<String> getMaterials() {
        return this.materials;
    }

    public final AVUploadMiscInfoStruct getMiscInfo() {
        return this.miscInfo;
    }

    public final List<String> getMusicIds() {
        return this.musicIds;
    }

    public final String getMvAutoSaveToast() {
        return this.mvAutoSaveToast;
    }

    public final String getMvContactVideoPath() {
        return this.mvContactVideoPath;
    }

    public final MvCreateVideoData getMvCreateVideoData() {
        return this.mvCreateVideoData;
    }

    public final String getMvEntrance() {
        return this.mvEntrance;
    }

    public final List<String> getMvExtraInfo() {
        return this.mvExtraInfo;
    }

    public final String getMvId() {
        return this.mvId;
    }

    public final Integer getMvLocation() {
        return this.mvLocation;
    }

    public final String getMvRequestId() {
        return this.mvRequestId;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final String getMvTab() {
        return this.mvTab;
    }

    public final String getMvVideoCover() {
        return this.mvVideoCover;
    }

    public final Integer getMvVideoCoverStartTime() {
        return this.mvVideoCoverStartTime;
    }

    public final String getMvVideoResUnzipPath() {
        return this.mvVideoResUnzipPath;
    }

    public final String getOriginMvId() {
        return this.originMvId;
    }

    public final List<String> getPhotoToSave() {
        return this.photoToSave;
    }

    public final int getResRatio() {
        return this.resRatio;
    }

    public final int getRgbaModeResRatio() {
        return this.rgbaModeResRatio;
    }

    public final List<String> getSelectMediaList() {
        return this.selectMediaList;
    }

    public final List<String> getSelectSrcMediaList() {
        return this.selectSrcMediaList;
    }

    public final List<NetFileBean> getServerMaterialData() {
        return this.serverMaterialData;
    }

    public final String getSlideshowMvId() {
        return this.slideshowMvId;
    }

    public final List<MvSourceItemInfo> getSourceItemList() {
        return this.sourceItemList;
    }

    public final int getTemplateType() {
        return this.templateType;
    }

    public final String getVideocutGroupId() {
        return this.videocutGroupId;
    }

    public final boolean isBeatMv() {
        return this.isBeatMv;
    }

    public final Boolean isMediaTemplate() {
        return this.isMediaTemplate;
    }

    public final boolean isPhotoMvMode1080p() {
        return this.isPhotoMvMode1080p;
    }

    public final boolean isPhotoMvMusic() {
        return this.isPhotoMvMusic;
    }

    public final boolean isRedPacketMv() {
        return this.isRedPacketMv;
    }

    public final Boolean isUploadSticker() {
        return this.isUploadSticker;
    }

    public final Boolean isUseRgbaMode() {
        return this.isUseRgbaMode;
    }

    public MVModel() {
        this(null, 0, null, new ArrayList(), new ArrayList(), new ArrayList(), 0, false, false, null, null, 0, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), null, null, null, null, null, null, false, null, false, null, 0, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null);
    }

    public final void setBeatMv(boolean z) {
        this.isBeatMv = z;
    }

    public final void setBeatMvBitInfo(BeatMvInfo beatMvInfo) {
        this.beatMvBitInfo = beatMvInfo;
    }

    public final void setBirthdayBlessMvParam(BirthdayBlessMvParam birthdayBlessMvParam) {
        this.birthdayBlessMvParam = birthdayBlessMvParam;
    }

    public final void setClassicsMvModeResolution(int i) {
        this.classicsMvModeResolution = i;
    }

    public final void setImageTemplateId(String str) {
        this.imageTemplateId = str;
    }

    public final void setImageTemplateSource(String str) {
        this.imageTemplateSource = str;
    }

    public final void setMediaTemplate(Boolean bool) {
        this.isMediaTemplate = bool;
    }

    public final void setMiscInfo(AVUploadMiscInfoStruct aVUploadMiscInfoStruct) {
        this.miscInfo = aVUploadMiscInfoStruct;
    }

    public final void setMvAutoSaveToast(String str) {
        this.mvAutoSaveToast = str;
    }

    public final void setMvContactVideoPath(String str) {
        this.mvContactVideoPath = str;
    }

    public final void setMvCreateVideoData(MvCreateVideoData mvCreateVideoData) {
        this.mvCreateVideoData = mvCreateVideoData;
    }

    public final void setMvEntrance(String str) {
        this.mvEntrance = str;
    }

    public final void setMvId(String str) {
        this.mvId = str;
    }

    public final void setMvLocation(Integer num) {
        this.mvLocation = num;
    }

    public final void setMvRequestId(String str) {
        this.mvRequestId = str;
    }

    public final void setMvSource(String str) {
        this.mvSource = str;
    }

    public final void setMvTab(String str) {
        this.mvTab = str;
    }

    public final void setMvVideoCover(String str) {
        this.mvVideoCover = str;
    }

    public final void setMvVideoCoverStartTime(Integer num) {
        this.mvVideoCoverStartTime = num;
    }

    public final void setMvVideoResUnzipPath(String str) {
        this.mvVideoResUnzipPath = str;
    }

    public final void setOriginMvId(String str) {
        this.originMvId = str;
    }

    public final void setPhotoMvMode1080p(boolean z) {
        this.isPhotoMvMode1080p = z;
    }

    public final void setPhotoMvMusic(boolean z) {
        this.isPhotoMvMusic = z;
    }

    public final void setRedPacketMv(boolean z) {
        this.isRedPacketMv = z;
    }

    public final void setResRatio(int i) {
        this.resRatio = i;
    }

    public final void setRgbaModeResRatio(int i) {
        this.rgbaModeResRatio = i;
    }

    public final void setSlideshowMvId(String str) {
        this.slideshowMvId = str;
    }

    public final void setTemplateType(int i) {
        this.templateType = i;
    }

    public final void setUploadSticker(Boolean bool) {
        this.isUploadSticker = bool;
    }

    public final void setUseRgbaMode(Boolean bool) {
        this.isUseRgbaMode = bool;
    }

    public final void setVideocutGroupId(String str) {
        this.videocutGroupId = str;
    }

    public final void setLocalAlgorithmMaterials(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.localAlgorithmMaterials = list;
    }

    public final void setMaterials(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.materials = list;
    }

    public final void setMusicIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicIds = list;
    }

    public final void setMvExtraInfo(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mvExtraInfo = list;
    }

    public final void setPhotoToSave(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.photoToSave = list;
    }

    public final void setSelectMediaList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectMediaList = list;
    }

    public final void setSelectSrcMediaList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectSrcMediaList = list;
    }

    public final void setServerMaterialData(List<NetFileBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.serverMaterialData = list;
    }

    public final void setSourceItemList(List<MvSourceItemInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sourceItemList = list;
    }

    public MVModel(String str, int i, String str2, List<String> musicIds, List<String> materials, List<NetFileBean> serverMaterialData, int i2, boolean z, boolean z2, AVUploadMiscInfoStruct aVUploadMiscInfoStruct, Boolean bool, int i3, List<MvSourceItemInfo> sourceItemList, List<String> selectMediaList, List<String> selectSrcMediaList, List<String> photoToSave, String str3, Integer num, String str4, String str5, String str6, Boolean bool2, boolean z3, BeatMvInfo beatMvInfo, boolean z4, BirthdayBlessMvParam birthdayBlessMvParam, int i4, MvCreateVideoData mvCreateVideoData, List<String> localAlgorithmMaterials, String str7, String str8, Integer num2, String str9, List<String> mvExtraInfo, String str10, String str11, Boolean bool3, String str12, String str13, String str14) {
        Intrinsics.checkNotNullParameter(musicIds, "musicIds");
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(serverMaterialData, "serverMaterialData");
        Intrinsics.checkNotNullParameter(sourceItemList, "sourceItemList");
        Intrinsics.checkNotNullParameter(selectMediaList, "selectMediaList");
        Intrinsics.checkNotNullParameter(selectSrcMediaList, "selectSrcMediaList");
        Intrinsics.checkNotNullParameter(photoToSave, "photoToSave");
        Intrinsics.checkNotNullParameter(localAlgorithmMaterials, "localAlgorithmMaterials");
        Intrinsics.checkNotNullParameter(mvExtraInfo, "mvExtraInfo");
        this.slideshowMvId = str;
        this.templateType = i;
        this.mvId = str2;
        this.musicIds = musicIds;
        this.materials = materials;
        this.serverMaterialData = serverMaterialData;
        this.resRatio = i2;
        this.isPhotoMvMusic = z;
        this.isPhotoMvMode1080p = z2;
        this.miscInfo = aVUploadMiscInfoStruct;
        this.isUseRgbaMode = bool;
        this.rgbaModeResRatio = i3;
        this.sourceItemList = sourceItemList;
        this.selectMediaList = selectMediaList;
        this.selectSrcMediaList = selectSrcMediaList;
        this.photoToSave = photoToSave;
        this.mvVideoCover = str3;
        this.mvVideoCoverStartTime = num;
        this.mvContactVideoPath = str4;
        this.mvVideoResUnzipPath = str5;
        this.mvAutoSaveToast = str6;
        this.isUploadSticker = bool2;
        this.isBeatMv = z3;
        this.beatMvBitInfo = beatMvInfo;
        this.isRedPacketMv = z4;
        this.birthdayBlessMvParam = birthdayBlessMvParam;
        this.classicsMvModeResolution = i4;
        this.mvCreateVideoData = mvCreateVideoData;
        this.localAlgorithmMaterials = localAlgorithmMaterials;
        this.mvEntrance = str7;
        this.mvSource = str8;
        this.mvLocation = num2;
        this.mvTab = str9;
        this.mvExtraInfo = mvExtraInfo;
        this.mvRequestId = str10;
        this.originMvId = str11;
        this.isMediaTemplate = bool3;
        this.videocutGroupId = str12;
        this.imageTemplateId = str13;
        this.imageTemplateSource = str14;
    }
}
