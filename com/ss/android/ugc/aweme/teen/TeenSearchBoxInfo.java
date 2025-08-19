package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenSearchBoxInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenSearchBoxInfo> CREATOR = new C445510HSg(TeenSearchBoxInfo.class);

    @SerializedName("id")
    public final String id;

    @SerializedName("word")
    public final String word;

    public final TeenSearchBoxInfo copy(String str, String str2) {
        return new TeenSearchBoxInfo(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenSearchBoxInfo)) {
            return false;
        }
        TeenSearchBoxInfo teenSearchBoxInfo = (TeenSearchBoxInfo) obj;
        return Intrinsics.areEqual(this.id, teenSearchBoxInfo.id) && Intrinsics.areEqual(this.word, teenSearchBoxInfo.word);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.word;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSearchBoxInfo(id=");
        sb.append(this.id);
        sb.append(", word=");
        sb.append(this.word);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.word);
    }

    public final String getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public TeenSearchBoxInfo() {
        this("", "");
    }

    public TeenSearchBoxInfo(Parcel parcel) {
        this("", "");
        this.id = parcel.readString();
        this.word = parcel.readString();
    }

    public TeenSearchBoxInfo(String str, String str2) {
        this.id = str;
        this.word = str2;
    }
}
