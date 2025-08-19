package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGenerationLivePhotoInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AIGenerationLivePhotoInfo> CREATOR = new Parcelable.Creator<AIGenerationLivePhotoInfo>() { // from class: X.0GGb
        @Override // android.os.Parcelable.Creator
        public final AIGenerationLivePhotoInfo[] newArray(int i) {
            return new AIGenerationLivePhotoInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AIGenerationLivePhotoInfo createFromParcel(Parcel parcel) {
            SaveLocalMedias saveLocalMediasCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                saveLocalMediasCreateFromParcel = null;
            } else {
                saveLocalMediasCreateFromParcel = SaveLocalMedias.CREATOR.createFromParcel(parcel);
            }
            return new AIGenerationLivePhotoInfo(string, string2, string3, string4, saveLocalMediasCreateFromParcel);
        }
    };

    @SerializedName("cover_path")
    public String coverPath;

    @SerializedName("image_path")
    public final String imagePath;

    @SerializedName("save_local_media")
    public SaveLocalMedias saveLocalMedias;

    @SerializedName("video_path")
    public final String videoPath;

    @SerializedName("watermark_path")
    public String watermarkPath;

    public final AIGenerationLivePhotoInfo copy(String str, String str2, String str3, String str4, SaveLocalMedias saveLocalMedias) {
        return new AIGenerationLivePhotoInfo(str, str2, str3, str4, saveLocalMedias);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGenerationLivePhotoInfo)) {
            return false;
        }
        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo = (AIGenerationLivePhotoInfo) obj;
        return Intrinsics.areEqual(this.imagePath, aIGenerationLivePhotoInfo.imagePath) && Intrinsics.areEqual(this.videoPath, aIGenerationLivePhotoInfo.videoPath) && Intrinsics.areEqual(this.watermarkPath, aIGenerationLivePhotoInfo.watermarkPath) && Intrinsics.areEqual(this.coverPath, aIGenerationLivePhotoInfo.coverPath) && Intrinsics.areEqual(this.saveLocalMedias, aIGenerationLivePhotoInfo.saveLocalMedias);
    }

    public int hashCode() {
        String str = this.imagePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.watermarkPath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.coverPath;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SaveLocalMedias saveLocalMedias = this.saveLocalMedias;
        return iHashCode4 + (saveLocalMedias != null ? saveLocalMedias.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGenerationLivePhotoInfo(imagePath=");
        sb.append(this.imagePath);
        sb.append(", videoPath=");
        sb.append(this.videoPath);
        sb.append(", watermarkPath=");
        sb.append(this.watermarkPath);
        sb.append(", coverPath=");
        sb.append(this.coverPath);
        sb.append(", saveLocalMedias=");
        sb.append(this.saveLocalMedias);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.imagePath);
        dest.writeString(this.videoPath);
        dest.writeString(this.watermarkPath);
        dest.writeString(this.coverPath);
        SaveLocalMedias saveLocalMedias = this.saveLocalMedias;
        if (saveLocalMedias == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            saveLocalMedias.writeToParcel(dest, i);
        }
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final SaveLocalMedias getSaveLocalMedias() {
        return this.saveLocalMedias;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final String getWatermarkPath() {
        return this.watermarkPath;
    }

    public AIGenerationLivePhotoInfo() {
        this("", "", null, null, null);
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setSaveLocalMedias(SaveLocalMedias saveLocalMedias) {
        this.saveLocalMedias = saveLocalMedias;
    }

    public final void setWatermarkPath(String str) {
        this.watermarkPath = str;
    }

    public AIGenerationLivePhotoInfo(String str, String str2, String str3, String str4, SaveLocalMedias saveLocalMedias) {
        this.imagePath = str;
        this.videoPath = str2;
        this.watermarkPath = str3;
        this.coverPath = str4;
        this.saveLocalMedias = saveLocalMedias;
    }
}
