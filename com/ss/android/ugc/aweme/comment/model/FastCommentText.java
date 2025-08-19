package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class FastCommentText implements Serializable, Parcelable {
    public static final Parcelable.Creator<FastCommentText> CREATOR = new C445510HSg(FastCommentText.class);

    @SerializedName("id")
    public long id;

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeInt(this.type);
        parcel.writeLong(this.id);
    }

    public FastCommentText() {
    }

    public long getId() {
        return this.id;
    }

    public String getText() {
        return this.text;
    }

    public int getType() {
        return this.type;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public FastCommentText(Parcel parcel) {
        this.text = parcel.readString();
        this.type = parcel.readInt();
        this.id = parcel.readLong();
    }

    public FastCommentText(String str, int i, long j) {
        this.text = str;
        this.type = i;
        this.id = j;
    }
}
