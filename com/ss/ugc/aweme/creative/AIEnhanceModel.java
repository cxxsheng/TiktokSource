package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AIEnhanceModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AIEnhanceModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AIEnhanceModel> CREATOR = new Parcelable.Creator<AIEnhanceModel>() { // from class: X.0FvB
        @Override // android.os.Parcelable.Creator
        public final AIEnhanceModel[] newArray(int i) {
            return new AIEnhanceModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIEnhanceModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AIEnhanceModel(z, parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("ai_enhance_on")
    public boolean aiEnhanceOn;

    @SerializedName("intensity")
    public int intensity;

    @SerializedName("origin_commit_id")
    public String originCommitId;

    @SerializedName("origin_compressed_image_path")
    public String originCompressedImagePath;

    @SerializedName("origin_crop_identifier")
    public String originCropIdentifier;

    @SerializedName("origin_image_height")
    public float originImageHeight;

    @SerializedName("origin_image_path")
    public String originImagePath;

    @SerializedName("origin_image_scale")
    public float originImageScale;

    @SerializedName("origin_image_width")
    public float originImageWidth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.aiEnhanceOn ? 1 : 0);
        dest.writeInt(this.intensity);
        dest.writeFloat(this.originImageWidth);
        dest.writeFloat(this.originImageHeight);
        dest.writeFloat(this.originImageScale);
        dest.writeString(this.originImagePath);
        dest.writeString(this.originCompressedImagePath);
        dest.writeString(this.originCropIdentifier);
        dest.writeString(this.originCommitId);
    }

    public final boolean getAiEnhanceOn() {
        return this.aiEnhanceOn;
    }

    public final int getIntensity() {
        return this.intensity;
    }

    public final String getOriginCommitId() {
        return this.originCommitId;
    }

    public final String getOriginCompressedImagePath() {
        return this.originCompressedImagePath;
    }

    public final String getOriginCropIdentifier() {
        return this.originCropIdentifier;
    }

    public final float getOriginImageHeight() {
        return this.originImageHeight;
    }

    public final String getOriginImagePath() {
        return this.originImagePath;
    }

    public final float getOriginImageScale() {
        return this.originImageScale;
    }

    public final float getOriginImageWidth() {
        return this.originImageWidth;
    }

    public AIEnhanceModel() {
        this(false, -1, 0.0f, 0.0f, 0.0f, null, null, null, null);
    }

    public final void setAiEnhanceOn(boolean z) {
        this.aiEnhanceOn = z;
    }

    public final void setIntensity(int i) {
        this.intensity = i;
    }

    public final void setOriginCommitId(String str) {
        this.originCommitId = str;
    }

    public final void setOriginCompressedImagePath(String str) {
        this.originCompressedImagePath = str;
    }

    public final void setOriginCropIdentifier(String str) {
        this.originCropIdentifier = str;
    }

    public final void setOriginImageHeight(float f) {
        this.originImageHeight = f;
    }

    public final void setOriginImagePath(String str) {
        this.originImagePath = str;
    }

    public final void setOriginImageScale(float f) {
        this.originImageScale = f;
    }

    public final void setOriginImageWidth(float f) {
        this.originImageWidth = f;
    }

    public AIEnhanceModel(boolean z, int i, float f, float f2, float f3, String str, String str2, String str3, String str4) {
        this.aiEnhanceOn = z;
        this.intensity = i;
        this.originImageWidth = f;
        this.originImageHeight = f2;
        this.originImageScale = f3;
        this.originImagePath = str;
        this.originCompressedImagePath = str2;
        this.originCropIdentifier = str3;
        this.originCommitId = str4;
    }
}
