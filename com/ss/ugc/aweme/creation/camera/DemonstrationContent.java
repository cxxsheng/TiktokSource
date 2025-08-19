package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.DemonstrationContent;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DemonstrationContent implements Parcelable, Serializable {
    public static final Parcelable.Creator<DemonstrationContent> CREATOR = new Parcelable.Creator<DemonstrationContent>() { // from class: X.0LKY
        @Override // android.os.Parcelable.Creator
        public final DemonstrationContent[] newArray(int i) {
            return new DemonstrationContent[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DemonstrationContent createFromParcel(Parcel parcel) {
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Float fValueOf2 = null;
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            return new DemonstrationContent(string, string2, fValueOf, fValueOf2);
        }
    };

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("height")
    public Float height;

    @SerializedName("video_url")
    public String videoUrl;

    @SerializedName("width")
    public Float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverUrl);
        dest.writeString(this.videoUrl);
        Float f = this.width;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.height;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Float getWidth() {
        return this.width;
    }

    public DemonstrationContent() {
        this(null, null, null, null);
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public DemonstrationContent(String str, String str2, Float f, Float f2) {
        this.coverUrl = str;
        this.videoUrl = str2;
        this.width = f;
        this.height = f2;
    }
}
