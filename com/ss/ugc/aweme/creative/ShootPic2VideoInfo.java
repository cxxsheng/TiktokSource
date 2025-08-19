package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ShootPic2VideoInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ShootPic2VideoInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShootPic2VideoInfo> CREATOR = new Parcelable.Creator<ShootPic2VideoInfo>() { // from class: X.0FtZ
        @Override // android.os.Parcelable.Creator
        public final ShootPic2VideoInfo[] newArray(int i) {
            return new ShootPic2VideoInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShootPic2VideoInfo createFromParcel(Parcel parcel) {
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new ShootPic2VideoInfo(string, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, fValueOf);
        }
    };

    @SerializedName("ar_text")
    public List<String> arText;

    @SerializedName("prop_id")
    public String propId;

    @SerializedName("sticker_default_cover_frame_timestamp")
    public Float stickerDefaultCoverFrameTimestamp;

    @SerializedName("sticker_text")
    public List<String> stickerText;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.propId);
        dest.writeStringList(this.stickerText);
        dest.writeStringList(this.arText);
        Float f = this.stickerDefaultCoverFrameTimestamp;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
    }

    public final List<String> getArText() {
        return this.arText;
    }

    public final String getPropId() {
        return this.propId;
    }

    public final Float getStickerDefaultCoverFrameTimestamp() {
        return this.stickerDefaultCoverFrameTimestamp;
    }

    public final List<String> getStickerText() {
        return this.stickerText;
    }

    public ShootPic2VideoInfo() {
        this(null, new ArrayList(), new ArrayList(), null);
    }

    public final void setPropId(String str) {
        this.propId = str;
    }

    public final void setStickerDefaultCoverFrameTimestamp(Float f) {
        this.stickerDefaultCoverFrameTimestamp = f;
    }

    public final void setArText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.arText = list;
    }

    public final void setStickerText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stickerText = list;
    }

    public ShootPic2VideoInfo(String str, List<String> stickerText, List<String> arText, Float f) {
        Intrinsics.checkNotNullParameter(stickerText, "stickerText");
        Intrinsics.checkNotNullParameter(arText, "arText");
        this.propId = str;
        this.stickerText = stickerText;
        this.arText = arText;
        this.stickerDefaultCoverFrameTimestamp = f;
    }
}
