package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class AnchorShopLinkStruct implements Serializable, Parcelable {

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("url")
    public String url;
    public static final Parcelable.Creator<AnchorShopLinkStruct> CREATOR = new C445510HSg(AnchorShopLinkStruct.class);
    public static final ProtoAdapter<AnchorShopLinkStruct> ADAPTER = new ProtobufAnchorShopLinkStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.keyword);
        parcel.writeString(this.url);
    }

    public AnchorShopLinkStruct() {
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getUrl() {
        return this.url;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public AnchorShopLinkStruct(Parcel parcel) {
        this.keyword = parcel.readString();
        this.url = parcel.readString();
    }
}
