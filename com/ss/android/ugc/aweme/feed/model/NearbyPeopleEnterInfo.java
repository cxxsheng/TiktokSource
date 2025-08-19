package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyPeopleEnterInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyPeopleEnterInfo> CREATOR = new C445510HSg(NearbyPeopleEnterInfo.class);

    @SerializedName("head_image")
    public final List<String> headImages;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("show_text")
    public final String text;

    public final NearbyPeopleEnterInfo copy(String str, String str2, List<String> list, String str3) {
        return new NearbyPeopleEnterInfo(str, str2, list, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPeopleEnterInfo)) {
            return false;
        }
        NearbyPeopleEnterInfo nearbyPeopleEnterInfo = (NearbyPeopleEnterInfo) obj;
        return Intrinsics.areEqual(this.text, nearbyPeopleEnterInfo.text) && Intrinsics.areEqual(this.icon, nearbyPeopleEnterInfo.icon) && Intrinsics.areEqual(this.headImages, nearbyPeopleEnterInfo.headImages) && Intrinsics.areEqual(this.schema, nearbyPeopleEnterInfo.schema);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.headImages;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPeopleEnterInfo(text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", headImages=");
        sb.append(this.headImages);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.icon);
        parcel.writeStringList(this.headImages);
        parcel.writeString(this.schema);
    }

    public final List<String> getHeadImages() {
        return this.headImages;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public NearbyPeopleEnterInfo() {
        this("", "", CollectionsKt__CollectionsKt.emptyList(), "");
    }

    public NearbyPeopleEnterInfo(Parcel parcel) {
        this("", "", CollectionsKt__CollectionsKt.emptyList(), "");
        this.text = parcel.readString();
        this.icon = parcel.readString();
        this.headImages = parcel.createStringArrayList();
        this.schema = parcel.readString();
    }

    public NearbyPeopleEnterInfo(String str, String str2, List<String> list, String str3) {
        this.text = str;
        this.icon = str2;
        this.headImages = list;
        this.schema = str3;
    }
}
