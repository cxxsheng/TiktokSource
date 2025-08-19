package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class LivePhotoDraftModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LivePhotoDraftModel> CREATOR = new Parcelable.Creator<LivePhotoDraftModel>() { // from class: X.0TWb
        @Override // android.os.Parcelable.Creator
        public final LivePhotoDraftModel[] newArray(int i) {
            return new LivePhotoDraftModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LivePhotoDraftModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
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
            return new LivePhotoDraftModel(i, string, string2, string3, string4, boolValueOf, parcel.readString());
        }
    };

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_path")
    public String effectPath;

    @SerializedName("image_source")
    public String imageSource;

    @SerializedName("is_systemlivephoto_from_record")
    public Boolean isSystemlivephotoFromRecord;

    @SerializedName("mode")
    public int mode;

    @SerializedName("video_Frame_ImagePath")
    public String videoFrameImagepath;

    @SerializedName("video_source")
    public String videoSource;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.mode);
        dest.writeString(this.videoSource);
        dest.writeString(this.imageSource);
        dest.writeString(this.effectId);
        dest.writeString(this.effectPath);
        Boolean bool = this.isSystemlivephotoFromRecord;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.videoFrameImagepath);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectPath() {
        return this.effectPath;
    }

    public final String getImageSource() {
        return this.imageSource;
    }

    public final int getMode() {
        return this.mode;
    }

    public final String getVideoFrameImagepath() {
        return this.videoFrameImagepath;
    }

    public final String getVideoSource() {
        return this.videoSource;
    }

    public final Boolean isSystemlivephotoFromRecord() {
        return this.isSystemlivephotoFromRecord;
    }

    public LivePhotoDraftModel() {
        this(0, "", "", "", "", null, null);
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setSystemlivephotoFromRecord(Boolean bool) {
        this.isSystemlivephotoFromRecord = bool;
    }

    public final void setVideoFrameImagepath(String str) {
        this.videoFrameImagepath = str;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setEffectPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectPath = str;
    }

    public final void setImageSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageSource = str;
    }

    public final void setVideoSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoSource = str;
    }

    public LivePhotoDraftModel(int i, String videoSource, String imageSource, String effectId, String effectPath, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        this.mode = i;
        this.videoSource = videoSource;
        this.imageSource = imageSource;
        this.effectId = effectId;
        this.effectPath = effectPath;
        this.isSystemlivephotoFromRecord = bool;
        this.videoFrameImagepath = str;
    }
}
