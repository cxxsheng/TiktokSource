package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.BindAwemeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class BindAwemeModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<BindAwemeModel> CREATOR = new Parcelable.Creator<BindAwemeModel>() { // from class: X.0TiN
        @Override // android.os.Parcelable.Creator
        public final BindAwemeModel[] newArray(int i) {
            return new BindAwemeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BindAwemeModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BindAwemeModel(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("video_url")
    public String videoUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.awemeId);
        dest.writeString(this.videoUrl);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public BindAwemeModel() {
        this(null, null);
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public BindAwemeModel(String str, String str2) {
        this.awemeId = str;
        this.videoUrl = str2;
    }
}
