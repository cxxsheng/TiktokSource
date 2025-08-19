package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class VisionSearch implements Serializable, Parcelable {

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<VisionSearch> CREATOR = new C445510HSg(VisionSearch.class);
    public static final ProtoAdapter<VisionSearch> ADAPTER = new ProtobufVisualSearchEntryStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.textColor);
        parcel.writeParcelable(this.iconUrl, i);
    }

    public VisionSearch() {
    }

    public UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public String getTitle() {
        return this.title;
    }

    public void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public VisionSearch(Parcel parcel) {
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.textColor = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
