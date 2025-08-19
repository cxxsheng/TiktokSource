package com.ss.android.ugc.aweme.im.service.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class ArtStyleSingle implements Parcelable {
    public static final Parcelable.Creator<ArtStyleSingle> CREATOR = new C445510HSg(ArtStyleSingle.class);

    @SerializedName("art_id")
    public String a;

    @SerializedName("display_name")
    public String b;

    @SerializedName("url")
    public String c;

    @SerializedName("stroke_color")
    public String d;

    @SerializedName("fill_color")
    public String e;
    public transient boolean f;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    public ArtStyleSingle() {
    }

    public final String getArtId() {
        return this.a;
    }

    public final String getDisplayName() {
        return this.b;
    }

    public final String getFillColor() {
        return this.e;
    }

    public final String getStrokeColor() {
        return this.d;
    }

    public final String getUrl() {
        return this.c;
    }

    public final boolean isSelect() {
        return this.f;
    }

    public final boolean isValid() {
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.c)) {
            return true;
        }
        return false;
    }

    public final void setArtId(String str) {
        this.a = str;
    }

    public final void setDisplayName(String str) {
        this.b = str;
    }

    public final void setFillColor(String str) {
        this.e = str;
    }

    public final void setSelect(boolean z) {
        this.f = z;
    }

    public final void setStrokeColor(String str) {
        this.d = str;
    }

    public final void setUrl(String str) {
        this.c = str;
    }

    public ArtStyleSingle(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
    }
}
