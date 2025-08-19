package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UserProfileCooperationStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserProfileCooperationStruct> CREATOR = new C445510HSg(UserProfileCooperationStruct.class);

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    @SerializedName("track_type")
    public final String trackType;

    public final UserProfileCooperationStruct copy(String str, String str2, String str3) {
        return new UserProfileCooperationStruct(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserProfileCooperationStruct)) {
            return false;
        }
        UserProfileCooperationStruct userProfileCooperationStruct = (UserProfileCooperationStruct) obj;
        return Intrinsics.areEqual(this.text, userProfileCooperationStruct.text) && Intrinsics.areEqual(this.schema, userProfileCooperationStruct.schema) && Intrinsics.areEqual(this.trackType, userProfileCooperationStruct.trackType);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trackType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserProfileCooperationStruct(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", trackType=");
        sb.append(this.trackType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.trackType);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTrackType() {
        return this.trackType;
    }

    public UserProfileCooperationStruct() {
        this(null, null, null);
    }

    public UserProfileCooperationStruct(Parcel parcel) {
        this(null, null, null);
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.trackType = parcel.readString();
    }

    public UserProfileCooperationStruct(String str, String str2, String str3) {
        this.text = str;
        this.schema = str2;
        this.trackType = str3;
    }
}
