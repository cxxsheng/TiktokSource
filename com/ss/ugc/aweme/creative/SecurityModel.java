package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.ugc.aweme.creative.SecurityModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SecurityModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SecurityModel> CREATOR = new Parcelable.Creator<SecurityModel>() { // from class: X.0TOd
        @Override // android.os.Parcelable.Creator
        public final SecurityModel[] newArray(int i) {
            return new SecurityModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SecurityModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ExtractFramesModel extractFramesModel = (ExtractFramesModel) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new SecurityModel(string, extractFramesModel, boolValueOf, parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }
    };

    @SerializedName("draft_data_check_sum")
    public String draftDataCheckSum;

    @SerializedName("draft_data_checksum_salt")
    public String draftDataChecksumSalt;

    @SerializedName("draft_data_key")
    public String draftDataKey;

    @SerializedName("extract_frames_model")
    public ExtractFramesModel extractFramesModel;

    @SerializedName("image_file_size")
    public List<String> imageFileSize;

    @SerializedName("images_extra_upload_frames")
    public List<String> imagesExtraUploadFrames;

    @SerializedName("images_extra_upload_text")
    public String imagesExtraUploadText;

    @SerializedName("need_upload_audio_frames")
    public Boolean needUploadAudioFrames;

    @SerializedName("second_shoot_photo_frame_path")
    public String secondShootPhotoFramePath;

    @SerializedName("shoot_photo_frame_path")
    public String shootPhotoFramePath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.shootPhotoFramePath);
        dest.writeSerializable(this.extractFramesModel);
        Boolean bool = this.needUploadAudioFrames;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.secondShootPhotoFramePath);
        dest.writeString(this.imagesExtraUploadText);
        dest.writeStringList(this.imagesExtraUploadFrames);
        dest.writeString(this.draftDataChecksumSalt);
        dest.writeString(this.draftDataCheckSum);
        dest.writeString(this.draftDataKey);
        dest.writeStringList(this.imageFileSize);
    }

    public final String getDraftDataCheckSum() {
        return this.draftDataCheckSum;
    }

    public final String getDraftDataChecksumSalt() {
        return this.draftDataChecksumSalt;
    }

    public final String getDraftDataKey() {
        return this.draftDataKey;
    }

    public final ExtractFramesModel getExtractFramesModel() {
        return this.extractFramesModel;
    }

    public final List<String> getImageFileSize() {
        return this.imageFileSize;
    }

    public final List<String> getImagesExtraUploadFrames() {
        return this.imagesExtraUploadFrames;
    }

    public final String getImagesExtraUploadText() {
        return this.imagesExtraUploadText;
    }

    public final Boolean getNeedUploadAudioFrames() {
        return this.needUploadAudioFrames;
    }

    public final String getSecondShootPhotoFramePath() {
        return this.secondShootPhotoFramePath;
    }

    public final String getShootPhotoFramePath() {
        return this.shootPhotoFramePath;
    }

    public SecurityModel() {
        this(null, null, null, null, null, new ArrayList(), null, null, null, new ArrayList());
    }

    public final void setDraftDataCheckSum(String str) {
        this.draftDataCheckSum = str;
    }

    public final void setDraftDataChecksumSalt(String str) {
        this.draftDataChecksumSalt = str;
    }

    public final void setDraftDataKey(String str) {
        this.draftDataKey = str;
    }

    public final void setExtractFramesModel(ExtractFramesModel extractFramesModel) {
        this.extractFramesModel = extractFramesModel;
    }

    public final void setImagesExtraUploadText(String str) {
        this.imagesExtraUploadText = str;
    }

    public final void setNeedUploadAudioFrames(Boolean bool) {
        this.needUploadAudioFrames = bool;
    }

    public final void setSecondShootPhotoFramePath(String str) {
        this.secondShootPhotoFramePath = str;
    }

    public final void setShootPhotoFramePath(String str) {
        this.shootPhotoFramePath = str;
    }

    public final void setImageFileSize(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imageFileSize = list;
    }

    public final void setImagesExtraUploadFrames(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imagesExtraUploadFrames = list;
    }

    public SecurityModel(String str, ExtractFramesModel extractFramesModel, Boolean bool, String str2, String str3, List<String> imagesExtraUploadFrames, String str4, String str5, String str6, List<String> imageFileSize) {
        Intrinsics.checkNotNullParameter(imagesExtraUploadFrames, "imagesExtraUploadFrames");
        Intrinsics.checkNotNullParameter(imageFileSize, "imageFileSize");
        this.shootPhotoFramePath = str;
        this.extractFramesModel = extractFramesModel;
        this.needUploadAudioFrames = bool;
        this.secondShootPhotoFramePath = str2;
        this.imagesExtraUploadText = str3;
        this.imagesExtraUploadFrames = imagesExtraUploadFrames;
        this.draftDataChecksumSalt = str4;
        this.draftDataCheckSum = str5;
        this.draftDataKey = str6;
        this.imageFileSize = imageFileSize;
    }
}
