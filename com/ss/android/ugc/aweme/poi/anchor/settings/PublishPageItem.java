package com.ss.android.ugc.aweme.poi.anchor.settings;

import X.C1918900zvR;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PublishPageItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<PublishPageItem> CREATOR = new C445510HSg(PublishPageItem.class);
    public static final C1918900zvR Companion = new Object() { // from class: X.0zvR
    };

    @SerializedName("schema")
    public final String schema;

    @SerializedName("tag")
    public final String tag;

    @SerializedName("type")
    public final String type;

    public final PublishPageItem copy(String str, String str2, String str3) {
        return new PublishPageItem(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishPageItem)) {
            return false;
        }
        PublishPageItem publishPageItem = (PublishPageItem) obj;
        return Intrinsics.areEqual(this.tag, publishPageItem.tag) && Intrinsics.areEqual(this.type, publishPageItem.type) && Intrinsics.areEqual(this.schema, publishPageItem.schema);
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishPageItem(tag=");
        sb.append(this.tag);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tag);
        parcel.writeString(this.type);
        parcel.writeString(this.schema);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getType() {
        return this.type;
    }

    public PublishPageItem() {
        this("", "", "");
    }

    public PublishPageItem(Parcel parcel) {
        this("", "", "");
        this.tag = parcel.readString();
        this.type = parcel.readString();
        this.schema = parcel.readString();
    }

    public PublishPageItem(String str, String str2, String str3) {
        this.tag = str;
        this.type = str2;
        this.schema = str3;
    }
}
