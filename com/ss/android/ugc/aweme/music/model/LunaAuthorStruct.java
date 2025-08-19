package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class LunaAuthorStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LunaAuthorStruct> CREATOR = new C445510HSg(LunaAuthorStruct.class);

    @SerializedName("author")
    public String author;

    @SerializedName("secret_id")
    public String authorSecUid;

    @SerializedName("uid")
    public String authorUid;

    @SerializedName("sign")
    public String sign;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.author);
        parcel.writeString(this.authorUid);
        parcel.writeString(this.authorSecUid);
        parcel.writeString(this.sign);
    }

    public LunaAuthorStruct() {
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorSecUid() {
        return this.authorSecUid;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final String getSign() {
        return this.sign;
    }

    public final void setAuthor(String str) {
        this.author = str;
    }

    public final void setAuthorSecUid(String str) {
        this.authorSecUid = str;
    }

    public final void setAuthorUid(String str) {
        this.authorUid = str;
    }

    public final void setSign(String str) {
        this.sign = str;
    }

    public LunaAuthorStruct(Parcel parcel) {
        this.author = parcel.readString();
        this.authorUid = parcel.readString();
        this.authorSecUid = parcel.readString();
        this.sign = parcel.readString();
    }
}
