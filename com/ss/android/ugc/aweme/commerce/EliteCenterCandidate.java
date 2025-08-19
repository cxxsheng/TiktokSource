package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EliteCenterCandidate implements Serializable, Parcelable {
    public static final Parcelable.Creator<EliteCenterCandidate> CREATOR = new C445510HSg(EliteCenterCandidate.class);

    @SerializedName("key")
    public final String key;

    @SerializedName("schema")
    public final String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final EliteCenterCandidate copy(String str, String str2, String str3) {
        return new EliteCenterCandidate(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EliteCenterCandidate)) {
            return false;
        }
        EliteCenterCandidate eliteCenterCandidate = (EliteCenterCandidate) obj;
        return Intrinsics.areEqual(this.key, eliteCenterCandidate.key) && Intrinsics.areEqual(this.title, eliteCenterCandidate.title) && Intrinsics.areEqual(this.schema, eliteCenterCandidate.schema);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EliteCenterCandidate(key=");
        sb.append(this.key);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.title);
        parcel.writeString(this.schema);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public EliteCenterCandidate() {
        this(null, null, null);
    }

    public EliteCenterCandidate(Parcel parcel) {
        this(null, null, null);
        this.key = parcel.readString();
        this.title = parcel.readString();
        this.schema = parcel.readString();
    }

    public EliteCenterCandidate(String str, String str2, String str3) {
        this.key = str;
        this.title = str2;
        this.schema = str3;
    }
}
