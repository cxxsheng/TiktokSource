package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveLocalModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SaveLocalModel> CREATOR = new Parcelable.Creator<SaveLocalModel>() { // from class: X.0Ffv
        @Override // android.os.Parcelable.Creator
        public final SaveLocalModel[] newArray(int i) {
            return new SaveLocalModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SaveLocalModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Long lValueOf2;
            Long lValueOf3;
            Long lValueOf4;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            Integer numValueOf5;
            Integer numValueOf6;
            Integer numValueOf7;
            Integer numValueOf8;
            Integer numValueOf9;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Integer numValueOf10 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf4 = null;
            } else {
                lValueOf4 = Long.valueOf(parcel.readLong());
            }
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf5 = null;
            } else {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf6 = null;
            } else {
                numValueOf6 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf7 = null;
            } else {
                numValueOf7 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf8 = null;
            } else {
                numValueOf8 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf9 = null;
            } else {
                numValueOf9 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf10 = Integer.valueOf(parcel.readInt());
            }
            String string6 = parcel.readString();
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
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            return new SaveLocalModel(string, string2, string3, lValueOf, lValueOf2, lValueOf3, lValueOf4, string4, string5, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, string6, z, z2, z3, z4, z5, arrayListCreateStringArrayList, z6, z7, z8);
        }
    };

    @SerializedName("ai_creation_save_local_image")
    public boolean aiCreationSaveLocalImage;

    @SerializedName("ai_creation_save_origin_image")
    public boolean aiCreationSaveOriginImage;

    @SerializedName("ai_creation_save_local_list")
    public List<String> aiSelectedSaveList;

    @SerializedName("compile_duration")
    public String compileDuration;

    @SerializedName("copy_file_duration")
    public String copyFileDuration;

    @SerializedName("creation_duration")
    public String creationDuration;

    @SerializedName("edit_operations")
    public String editOperations;

    @SerializedName("start_check_permission_time")
    public Long endCheckPermissionTime;

    @SerializedName("has_audio_effect")
    public Integer hasAudioEffect;

    @SerializedName("has_auto_enhance_on")
    public Integer hasAutoEnhanceOn;

    @SerializedName("has_beauty")
    public Integer hasBeauty;

    @SerializedName("has_crop")
    public Integer hasCrop;

    @SerializedName("has_cut_video")
    public Integer hasCutVideo;

    @SerializedName("has_edit")
    public Integer hasEdit;

    @SerializedName("has_effect")
    public Integer hasEffect;

    @SerializedName("has_filter")
    public Integer hasFilter;

    @SerializedName("has_Music")
    public Integer hasMusic;

    @SerializedName("has_sticker")
    public Integer hasSticker;

    @SerializedName("need_mock_success")
    public boolean needMockSuccess;

    @SerializedName("need_save_draft")
    public boolean needSaveDraft;

    @SerializedName("save_draft_pre_check_fail")
    public boolean saveDraftPreCheckFail;

    @SerializedName("save_local_ai_livephoto_watermark")
    public boolean saveLocalAILivePhotoWatermark;

    @SerializedName("save_local_creation_type")
    public String saveLocalCreationType;

    @SerializedName("save_local_livephoto")
    public boolean saveLocalLivePhoto;

    @SerializedName("save_local_type")
    public String saveLocalType;

    @SerializedName("should_add_invisible_watermark")
    public boolean shouldAddInvisibleWatermark;

    @SerializedName("start_copy_file_time")
    public Long startCopyFileTime;

    @SerializedName("start_download_time")
    public Long startDownloadTime;

    @SerializedName("start_loading_time")
    public Long startLoadingTime;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.creationDuration);
        dest.writeString(this.saveLocalCreationType);
        dest.writeString(this.saveLocalType);
        Long l = this.endCheckPermissionTime;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.startLoadingTime;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Long l3 = this.startDownloadTime;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        Long l4 = this.startCopyFileTime;
        if (l4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l4.longValue());
        }
        dest.writeString(this.compileDuration);
        dest.writeString(this.copyFileDuration);
        Integer num = this.hasEdit;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.hasAudioEffect;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.hasEffect;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.hasFilter;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.hasAutoEnhanceOn;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        Integer num6 = this.hasMusic;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        Integer num7 = this.hasBeauty;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        Integer num8 = this.hasSticker;
        if (num8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num8.intValue());
        }
        Integer num9 = this.hasCutVideo;
        if (num9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num9.intValue());
        }
        Integer num10 = this.hasCrop;
        if (num10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num10.intValue());
        }
        dest.writeString(this.editOperations);
        dest.writeInt(this.needMockSuccess ? 1 : 0);
        dest.writeInt(this.needSaveDraft ? 1 : 0);
        dest.writeInt(this.saveDraftPreCheckFail ? 1 : 0);
        dest.writeInt(this.shouldAddInvisibleWatermark ? 1 : 0);
        dest.writeInt(this.aiCreationSaveLocalImage ? 1 : 0);
        dest.writeStringList(this.aiSelectedSaveList);
        dest.writeInt(this.saveLocalLivePhoto ? 1 : 0);
        dest.writeInt(this.aiCreationSaveOriginImage ? 1 : 0);
        dest.writeInt(this.saveLocalAILivePhotoWatermark ? 1 : 0);
    }

    public final boolean getAiCreationSaveLocalImage() {
        return this.aiCreationSaveLocalImage;
    }

    public final boolean getAiCreationSaveOriginImage() {
        return this.aiCreationSaveOriginImage;
    }

    public final List<String> getAiSelectedSaveList() {
        return this.aiSelectedSaveList;
    }

    public final String getCompileDuration() {
        return this.compileDuration;
    }

    public final String getCopyFileDuration() {
        return this.copyFileDuration;
    }

    public final String getCreationDuration() {
        return this.creationDuration;
    }

    public final String getEditOperations() {
        return this.editOperations;
    }

    public final Long getEndCheckPermissionTime() {
        return this.endCheckPermissionTime;
    }

    public final Integer getHasAudioEffect() {
        return this.hasAudioEffect;
    }

    public final Integer getHasAutoEnhanceOn() {
        return this.hasAutoEnhanceOn;
    }

    public final Integer getHasBeauty() {
        return this.hasBeauty;
    }

    public final Integer getHasCrop() {
        return this.hasCrop;
    }

    public final Integer getHasCutVideo() {
        return this.hasCutVideo;
    }

    public final Integer getHasEdit() {
        return this.hasEdit;
    }

    public final Integer getHasEffect() {
        return this.hasEffect;
    }

    public final Integer getHasFilter() {
        return this.hasFilter;
    }

    public final Integer getHasMusic() {
        return this.hasMusic;
    }

    public final Integer getHasSticker() {
        return this.hasSticker;
    }

    public final boolean getNeedMockSuccess() {
        return this.needMockSuccess;
    }

    public final boolean getNeedSaveDraft() {
        return this.needSaveDraft;
    }

    public final boolean getSaveDraftPreCheckFail() {
        return this.saveDraftPreCheckFail;
    }

    public final boolean getSaveLocalAILivePhotoWatermark() {
        return this.saveLocalAILivePhotoWatermark;
    }

    public final String getSaveLocalCreationType() {
        return this.saveLocalCreationType;
    }

    public final boolean getSaveLocalLivePhoto() {
        return this.saveLocalLivePhoto;
    }

    public final String getSaveLocalType() {
        return this.saveLocalType;
    }

    public final boolean getShouldAddInvisibleWatermark() {
        return this.shouldAddInvisibleWatermark;
    }

    public final Long getStartCopyFileTime() {
        return this.startCopyFileTime;
    }

    public final Long getStartDownloadTime() {
        return this.startDownloadTime;
    }

    public final Long getStartLoadingTime() {
        return this.startLoadingTime;
    }

    public SaveLocalModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, false, false, false, false, null, false, false, false);
    }

    public final void setAiCreationSaveLocalImage(boolean z) {
        this.aiCreationSaveLocalImage = z;
    }

    public final void setAiCreationSaveOriginImage(boolean z) {
        this.aiCreationSaveOriginImage = z;
    }

    public final void setAiSelectedSaveList(List<String> list) {
        this.aiSelectedSaveList = list;
    }

    public final void setCompileDuration(String str) {
        this.compileDuration = str;
    }

    public final void setCopyFileDuration(String str) {
        this.copyFileDuration = str;
    }

    public final void setCreationDuration(String str) {
        this.creationDuration = str;
    }

    public final void setEditOperations(String str) {
        this.editOperations = str;
    }

    public final void setEndCheckPermissionTime(Long l) {
        this.endCheckPermissionTime = l;
    }

    public final void setHasAudioEffect(Integer num) {
        this.hasAudioEffect = num;
    }

    public final void setHasAutoEnhanceOn(Integer num) {
        this.hasAutoEnhanceOn = num;
    }

    public final void setHasBeauty(Integer num) {
        this.hasBeauty = num;
    }

    public final void setHasCrop(Integer num) {
        this.hasCrop = num;
    }

    public final void setHasCutVideo(Integer num) {
        this.hasCutVideo = num;
    }

    public final void setHasEdit(Integer num) {
        this.hasEdit = num;
    }

    public final void setHasEffect(Integer num) {
        this.hasEffect = num;
    }

    public final void setHasFilter(Integer num) {
        this.hasFilter = num;
    }

    public final void setHasMusic(Integer num) {
        this.hasMusic = num;
    }

    public final void setHasSticker(Integer num) {
        this.hasSticker = num;
    }

    public final void setNeedMockSuccess(boolean z) {
        this.needMockSuccess = z;
    }

    public final void setNeedSaveDraft(boolean z) {
        this.needSaveDraft = z;
    }

    public final void setSaveDraftPreCheckFail(boolean z) {
        this.saveDraftPreCheckFail = z;
    }

    public final void setSaveLocalAILivePhotoWatermark(boolean z) {
        this.saveLocalAILivePhotoWatermark = z;
    }

    public final void setSaveLocalCreationType(String str) {
        this.saveLocalCreationType = str;
    }

    public final void setSaveLocalLivePhoto(boolean z) {
        this.saveLocalLivePhoto = z;
    }

    public final void setSaveLocalType(String str) {
        this.saveLocalType = str;
    }

    public final void setShouldAddInvisibleWatermark(boolean z) {
        this.shouldAddInvisibleWatermark = z;
    }

    public final void setStartCopyFileTime(Long l) {
        this.startCopyFileTime = l;
    }

    public final void setStartDownloadTime(Long l) {
        this.startDownloadTime = l;
    }

    public final void setStartLoadingTime(Long l) {
        this.startLoadingTime = l;
    }

    public SaveLocalModel(String str, String str2, String str3, Long l, Long l2, Long l3, Long l4, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, String str6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<String> list, boolean z6, boolean z7, boolean z8) {
        this.creationDuration = str;
        this.saveLocalCreationType = str2;
        this.saveLocalType = str3;
        this.endCheckPermissionTime = l;
        this.startLoadingTime = l2;
        this.startDownloadTime = l3;
        this.startCopyFileTime = l4;
        this.compileDuration = str4;
        this.copyFileDuration = str5;
        this.hasEdit = num;
        this.hasAudioEffect = num2;
        this.hasEffect = num3;
        this.hasFilter = num4;
        this.hasAutoEnhanceOn = num5;
        this.hasMusic = num6;
        this.hasBeauty = num7;
        this.hasSticker = num8;
        this.hasCutVideo = num9;
        this.hasCrop = num10;
        this.editOperations = str6;
        this.needMockSuccess = z;
        this.needSaveDraft = z2;
        this.saveDraftPreCheckFail = z3;
        this.shouldAddInvisibleWatermark = z4;
        this.aiCreationSaveLocalImage = z5;
        this.aiSelectedSaveList = list;
        this.saveLocalLivePhoto = z6;
        this.aiCreationSaveOriginImage = z7;
        this.saveLocalAILivePhotoWatermark = z8;
    }
}
