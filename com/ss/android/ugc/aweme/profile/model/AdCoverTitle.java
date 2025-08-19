package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class AdCoverTitle implements Serializable, Cloneable, Parcelable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("web_url")
    public String webUrl;
    public static final Parcelable.Creator<AdCoverTitle> CREATOR = new C445510HSg(AdCoverTitle.class);
    public static final ProtoAdapter<AdCoverTitle> ADAPTER = new ProtobufAdCoverTitleV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.webUrl);
    }

    public AdCoverTitle() {
    }

    public String getTitle() {
        return this.title;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public AdCoverTitle(Parcel parcel) {
        this.title = parcel.readString();
        this.webUrl = parcel.readString();
    }
}
