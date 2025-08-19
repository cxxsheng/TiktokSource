package com.ss.android.ugc.aweme.feed.model.productcard;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class Tag implements Serializable, Parcelable {
    public static final Parcelable.Creator<Tag> CREATOR = new C445510HSg(Tag.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.content);
        parcel.writeInt(this.type);
    }

    public Tag() {
    }

    public final String getContent() {
        return this.content;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final int getType() {
        return this.type;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public Tag(Parcel parcel) {
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.content = parcel.readString();
        this.type = parcel.readInt();
    }
}
