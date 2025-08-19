package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public class RelatedShareVideoContent implements Parcelable {
    public static final Parcelable.Creator<RelatedShareVideoContent> CREATOR = new Parcelable.Creator<RelatedShareVideoContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.RelatedShareVideoContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RelatedShareVideoContent[] newArray(int i) {
            return new RelatedShareVideoContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RelatedShareVideoContent createFromParcel(Parcel parcel) {
            return new RelatedShareVideoContent(parcel);
        }
    };

    @SerializedName("itemId")
    public String itemId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RelatedShareVideoContent() {
    }

    public String getItemId() {
        return this.itemId;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public RelatedShareVideoContent(String str) {
        this.itemId = str;
    }

    public RelatedShareVideoContent(Parcel parcel) {
        this.itemId = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.itemId);
    }
}
