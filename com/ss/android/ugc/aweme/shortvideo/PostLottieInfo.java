package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.PostLottieInfo;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PostLottieInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<PostLottieInfo> CREATOR = new Parcelable.Creator<PostLottieInfo>() { // from class: X.16EW
        @Override // android.os.Parcelable.Creator
        public final PostLottieInfo[] newArray(int i) {
            return new PostLottieInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PostLottieInfo createFromParcel(Parcel parcel) {
            return new PostLottieInfo(parcel);
        }
    };

    @SerializedName("code")
    public String code;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCode() {
        return this.code;
    }

    public int getType() {
        return this.type;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public PostLottieInfo(Parcel parcel) {
        this.type = parcel.readInt();
        this.code = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.code);
    }
}
