package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AigcLoraCoverImgModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcLoraCoverImgModel> CREATOR = new Parcelable.Creator<AigcLoraCoverImgModel>() { // from class: X.0GSA
        @Override // android.os.Parcelable.Creator
        public final AigcLoraCoverImgModel[] newArray(int i) {
            return new AigcLoraCoverImgModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcLoraCoverImgModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcLoraCoverImgModel(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("aigc_result_img")
    public String aigcResultImg;

    @SerializedName("notice_cover")
    public String noticeCover;

    @SerializedName("origin_cover")
    public String originCover;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.aigcResultImg);
        dest.writeString(this.noticeCover);
        dest.writeString(this.originCover);
    }

    public final String getAigcResultImg() {
        return this.aigcResultImg;
    }

    public final String getNoticeCover() {
        return this.noticeCover;
    }

    public final String getOriginCover() {
        return this.originCover;
    }

    public AigcLoraCoverImgModel() {
        this(null, null, null);
    }

    public final void setAigcResultImg(String str) {
        this.aigcResultImg = str;
    }

    public final void setNoticeCover(String str) {
        this.noticeCover = str;
    }

    public final void setOriginCover(String str) {
        this.originCover = str;
    }

    public AigcLoraCoverImgModel(String str, String str2, String str3) {
        this.aigcResultImg = str;
        this.noticeCover = str2;
        this.originCover = str3;
    }
}
