package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class VideoNotes implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoNotes> CREATOR = new C445510HSg(VideoNotes.class);

    @SerializedName("desc")
    public String desc;

    @SerializedName("icon")
    public String icon;

    @SerializedName("notes")
    public String notes;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.notes);
        parcel.writeString(this.desc);
        parcel.writeString(this.title);
        parcel.writeString(this.icon);
    }

    public VideoNotes() {
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setNotes(String str) {
        this.notes = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public VideoNotes(Parcel parcel) {
        this.notes = parcel.readString();
        this.desc = parcel.readString();
        this.title = parcel.readString();
        this.icon = parcel.readString();
    }
}
