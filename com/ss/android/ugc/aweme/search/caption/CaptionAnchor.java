package com.ss.android.ugc.aweme.search.caption;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class CaptionAnchor implements Serializable, Parcelable {

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("link")
    public String link;
    public static final Parcelable.Creator<CaptionAnchor> CREATOR = new C445510HSg(CaptionAnchor.class);
    public static final ProtoAdapter<CaptionAnchor> ADAPTER = new ProtobufCaptionAnchorStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.keyword);
        parcel.writeString(this.link);
        parcel.writeParcelable(this.icon, i);
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getLink() {
        return this.link;
    }

    public CaptionAnchor() {
        this.keyword = "";
        this.link = "";
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public CaptionAnchor(Parcel parcel) {
        this.keyword = "";
        this.link = "";
        this.keyword = parcel.readString();
        this.link = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
