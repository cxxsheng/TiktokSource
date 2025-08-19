package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PopUpStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PopUpStruct> CREATOR = new C445510HSg(PopUpStruct.class);

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public final String text;

    public final PopUpStruct copy(String str, String str2) {
        return new PopUpStruct(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopUpStruct)) {
            return false;
        }
        PopUpStruct popUpStruct = (PopUpStruct) obj;
        return Intrinsics.areEqual(this.text, popUpStruct.text) && Intrinsics.areEqual(this.schema, popUpStruct.schema);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopUpStruct(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public PopUpStruct() {
        this(null, null);
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public PopUpStruct(Parcel parcel) {
        this(null, null);
        this.text = parcel.readString();
        this.schema = parcel.readString();
    }

    public PopUpStruct(String str, String str2) {
        this.text = str;
        this.schema = str2;
    }
}
