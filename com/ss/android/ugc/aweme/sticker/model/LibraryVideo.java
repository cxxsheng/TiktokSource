package com.ss.android.ugc.aweme.sticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.LibraryVideo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LibraryVideo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LibraryVideo> CREATOR = new Parcelable.Creator<LibraryVideo>() { // from class: X.0Ffw
        @Override // android.os.Parcelable.Creator
        public final LibraryVideo[] newArray(int i) {
            return new LibraryVideo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LibraryVideo createFromParcel(Parcel parcel) {
            Long lValueOf;
            Long lValueOf2;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Integer numValueOf2 = null;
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
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new LibraryVideo(string, string2, string3, lValueOf, lValueOf2, string4, string5, numValueOf, numValueOf2);
        }
    };

    @SerializedName(alternate = {"e"}, value = "audio_duration")
    public final Long audioDuration;

    @SerializedName(alternate = {"c"}, value = "audioPath")
    public final String audioPath;

    @SerializedName(alternate = {"a"}, value = "id")
    public final String id;

    @SerializedName(alternate = {"h"}, value = "material_provider")
    public final Integer materialProvider;

    @SerializedName(alternate = {"j"}, value = "material_type")
    public final Integer materialType;

    @SerializedName(alternate = {"f"}, value = "original_image_copy_path")
    public final String originalImageCopyPath;

    @SerializedName(alternate = {"g"}, value = "raw_file_path")
    public final String rawFilePath;

    @SerializedName(alternate = {"d"}, value = "video_duration")
    public final Long videoDuration;

    @SerializedName(alternate = {"b"}, value = "videoPath")
    public final String videoPath;

    public final LibraryVideo copy(String str, String str2, String str3, Long l, Long l2, String str4, String str5, Integer num, Integer num2) {
        return new LibraryVideo(str, str2, str3, l, l2, str4, str5, num, num2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LibraryVideo(id=");
        sb.append(this.id);
        sb.append(", videoPath=");
        sb.append(this.videoPath);
        sb.append(", audioPath=");
        sb.append(this.audioPath);
        sb.append(", videoDuration=");
        sb.append(this.videoDuration);
        sb.append(", audioDuration=");
        sb.append(this.audioDuration);
        sb.append(", originalImageCopyPath=");
        sb.append(this.originalImageCopyPath);
        sb.append(", rawFilePath=");
        sb.append(this.rawFilePath);
        sb.append(", materialProvider=");
        sb.append(this.materialProvider);
        sb.append(", materialType=");
        sb.append(this.materialType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.videoPath);
        dest.writeString(this.audioPath);
        Long l = this.videoDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.audioDuration;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.originalImageCopyPath);
        dest.writeString(this.rawFilePath);
        Integer num = this.materialProvider;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.materialType;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Long getAudioDuration() {
        return this.audioDuration;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getMaterialProvider() {
        return this.materialProvider;
    }

    public final Integer getMaterialType() {
        return this.materialType;
    }

    public final String getOriginalImageCopyPath() {
        return this.originalImageCopyPath;
    }

    public final String getRawFilePath() {
        return this.rawFilePath;
    }

    public final Long getVideoDuration() {
        return this.videoDuration;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public LibraryVideo() {
        this("", null, null, null, null, null, null, null, null);
    }

    public int hashCode() {
        String str = this.videoPath;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LibraryVideo)) {
            return false;
        }
        LibraryVideo libraryVideo = (LibraryVideo) obj;
        if (!Intrinsics.areEqual(this.videoPath, libraryVideo.videoPath) || !Intrinsics.areEqual(this.audioPath, libraryVideo.audioPath)) {
            return false;
        }
        return true;
    }

    public LibraryVideo(String str, String str2, String str3, Long l, Long l2, String str4, String str5, Integer num, Integer num2) {
        this.id = str;
        this.videoPath = str2;
        this.audioPath = str3;
        this.videoDuration = l;
        this.audioDuration = l2;
        this.originalImageCopyPath = str4;
        this.rawFilePath = str5;
        this.materialProvider = num;
        this.materialType = num2;
    }
}
