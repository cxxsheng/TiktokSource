package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ImToPigeonInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ImToPigeonInfoStruct> CREATOR = new C445510HSg(ImToPigeonInfoStruct.class);

    @SerializedName("im_pigeon_schema")
    public final String imPigeonSchema;

    @SerializedName("im_pigeon_text")
    public final String imPigeonText;

    @SerializedName("im_pigeon_user_type")
    public final String imPigeonUserType;

    public final ImToPigeonInfoStruct copy(String str, String str2, String str3) {
        return new ImToPigeonInfoStruct(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImToPigeonInfoStruct)) {
            return false;
        }
        ImToPigeonInfoStruct imToPigeonInfoStruct = (ImToPigeonInfoStruct) obj;
        return Intrinsics.areEqual(this.imPigeonText, imToPigeonInfoStruct.imPigeonText) && Intrinsics.areEqual(this.imPigeonSchema, imToPigeonInfoStruct.imPigeonSchema) && Intrinsics.areEqual(this.imPigeonUserType, imToPigeonInfoStruct.imPigeonUserType);
    }

    public int hashCode() {
        String str = this.imPigeonText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imPigeonSchema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imPigeonUserType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImToPigeonInfoStruct(imPigeonText=");
        sb.append(this.imPigeonText);
        sb.append(", imPigeonSchema=");
        sb.append(this.imPigeonSchema);
        sb.append(", imPigeonUserType=");
        sb.append(this.imPigeonUserType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.imPigeonText);
        parcel.writeString(this.imPigeonSchema);
        parcel.writeString(this.imPigeonUserType);
    }

    public final String getImPigeonSchema() {
        return this.imPigeonSchema;
    }

    public final String getImPigeonText() {
        return this.imPigeonText;
    }

    public final String getImPigeonUserType() {
        return this.imPigeonUserType;
    }

    public ImToPigeonInfoStruct() {
        this(null, null, null);
    }

    public ImToPigeonInfoStruct(Parcel parcel) {
        this(null, null, null);
        this.imPigeonText = parcel.readString();
        this.imPigeonSchema = parcel.readString();
        this.imPigeonUserType = parcel.readString();
    }

    public ImToPigeonInfoStruct(String str, String str2, String str3) {
        this.imPigeonText = str;
        this.imPigeonSchema = str2;
        this.imPigeonUserType = str3;
    }
}
