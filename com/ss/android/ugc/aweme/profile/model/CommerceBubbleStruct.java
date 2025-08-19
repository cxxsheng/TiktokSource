package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class CommerceBubbleStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceBubbleStruct> CREATOR = new C445510HSg(CommerceBubbleStruct.class);

    @SerializedName("delay_duration")
    public long delayDuration;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("id")
    public long id;

    @SerializedName("schema_url")
    public String redirectUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeString(this.title);
        parcel.writeString(this.redirectUrl);
        parcel.writeLong(this.delayDuration);
    }

    public final long getDelayDuration() {
        return this.delayDuration;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public CommerceBubbleStruct() {
        this.id = -1L;
        this.title = "";
        this.redirectUrl = "";
        this.delayDuration = -1L;
    }

    public final void setDelayDuration(long j) {
        this.delayDuration = j;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public CommerceBubbleStruct(Parcel parcel) {
        this.id = -1L;
        this.title = "";
        this.redirectUrl = "";
        this.delayDuration = -1L;
        this.id = parcel.readLong();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.redirectUrl = parcel.readString();
        this.delayDuration = parcel.readLong();
    }
}
