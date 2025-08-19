package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes52.dex */
public class PublishLinkContent implements Serializable, Parcelable {
    public static final Parcelable.Creator<PublishLinkContent> CREATOR = new C445510HSg(PublishLinkContent.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("link_index")
    public int linkIndex;

    @SerializedName("link_length")
    public int linkLength;

    @SerializedName("link_url")
    public String linkUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.content);
        parcel.writeInt(this.linkIndex);
        parcel.writeInt(this.linkLength);
        parcel.writeString(this.linkUrl);
    }

    public PublishLinkContent() {
    }

    public PublishLinkContent(Parcel parcel) {
        this.content = parcel.readString();
        this.linkIndex = parcel.readInt();
        this.linkLength = parcel.readInt();
        this.linkUrl = parcel.readString();
    }
}
