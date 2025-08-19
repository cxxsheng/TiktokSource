package com.ss.android.ugc.aweme.basic.cacheinvalidate;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.basic.cacheinvalidate.FeedVideoIdBean;

/* loaded from: classes17.dex */
public class FeedVideoIdBean implements Parcelable {
    public static final Parcelable.Creator<FeedVideoIdBean> CREATOR = new Parcelable.Creator<FeedVideoIdBean>() { // from class: X.0bZM
        @Override // android.os.Parcelable.Creator
        public final FeedVideoIdBean[] newArray(int i) {
            return new FeedVideoIdBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FeedVideoIdBean createFromParcel(Parcel parcel) {
            return new FeedVideoIdBean(parcel);
        }
    };

    @SerializedName("desc")
    public String desc;

    @SerializedName("id")
    public String id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FeedVideoIdBean(Parcel parcel) {
        this.id = parcel.readString();
        this.desc = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.desc);
    }
}
