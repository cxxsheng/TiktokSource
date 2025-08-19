package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentLabel implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentLabel> CREATOR = new C445510HSg(CommentLabel.class);
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 5974802910310825054L;

    @SerializedName("color")
    public String color;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public int type;

    @SerializedName("url")
    public String url;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.text);
        parcel.writeString(this.color);
        parcel.writeString(this.url);
    }

    public CommentLabel() {
    }

    public final String getColor() {
        return this.color;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public CommentLabel(Parcel parcel) {
        this.type = parcel.readInt();
        this.text = parcel.readString();
        this.color = parcel.readString();
        this.url = parcel.readString();
    }
}
