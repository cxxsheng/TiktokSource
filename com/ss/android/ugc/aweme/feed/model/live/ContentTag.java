package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class ContentTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<ContentTag> CREATOR = new C445510HSg(ContentTag.class);

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
    }

    public final String getText() {
        return this.text;
    }

    public ContentTag() {
        this.text = "";
    }

    public final void setText(String str) {
        this.text = str;
    }

    public ContentTag(Parcel parcel) {
        this.text = "";
        this.text = parcel.readString();
    }
}
