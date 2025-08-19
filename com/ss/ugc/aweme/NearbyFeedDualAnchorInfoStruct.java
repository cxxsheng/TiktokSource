package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedDualAnchorInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<NearbyFeedDualAnchorInfoStruct> CREATOR = new C445510HSg(NearbyFeedDualAnchorInfoStruct.class);

    @SerializedName("anchor_icon")
    public final UrlStruct anchorIcon;

    @SerializedName("anchor_icon_text")
    public final String anchorIconText;

    @SerializedName("group_icon")
    public final UrlStruct groupIcon;

    @SerializedName("is_local_life_video")
    public final int isLocalLifeVideo;

    @SerializedName("name")
    public final String name;

    @SerializedName("poi_id")
    public final String poiId;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("type")
    public final int type;

    @SerializedName("ui_style")
    public final int uiStyle;

    public final NearbyFeedDualAnchorInfoStruct copy(int i, UrlStruct urlStruct, String str, String str2, UrlStruct urlStruct2, int i2, String str3, int i3, String str4) {
        return new NearbyFeedDualAnchorInfoStruct(i, urlStruct, str, str2, urlStruct2, i2, str3, i3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyFeedDualAnchorInfoStruct)) {
            return false;
        }
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = (NearbyFeedDualAnchorInfoStruct) obj;
        return this.type == nearbyFeedDualAnchorInfoStruct.type && Intrinsics.areEqual(this.anchorIcon, nearbyFeedDualAnchorInfoStruct.anchorIcon) && Intrinsics.areEqual(this.anchorIconText, nearbyFeedDualAnchorInfoStruct.anchorIconText) && Intrinsics.areEqual(this.name, nearbyFeedDualAnchorInfoStruct.name) && Intrinsics.areEqual(this.groupIcon, nearbyFeedDualAnchorInfoStruct.groupIcon) && this.isLocalLifeVideo == nearbyFeedDualAnchorInfoStruct.isLocalLifeVideo && Intrinsics.areEqual(this.schema, nearbyFeedDualAnchorInfoStruct.schema) && this.uiStyle == nearbyFeedDualAnchorInfoStruct.uiStyle && Intrinsics.areEqual(this.poiId, nearbyFeedDualAnchorInfoStruct.poiId);
    }

    public int hashCode() {
        int i = this.type * 31;
        UrlStruct urlStruct = this.anchorIcon;
        int iHashCode = (i + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str = this.anchorIconText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct2 = this.groupIcon;
        int iHashCode4 = (((iHashCode3 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31) + this.isLocalLifeVideo) * 31;
        String str3 = this.schema;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uiStyle) * 31;
        String str4 = this.poiId;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedDualAnchorInfoStruct(type=");
        sb.append(this.type);
        sb.append(", anchorIcon=");
        sb.append(this.anchorIcon);
        sb.append(", anchorIconText=");
        sb.append(this.anchorIconText);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", groupIcon=");
        sb.append(this.groupIcon);
        sb.append(", isLocalLifeVideo=");
        sb.append(this.isLocalLifeVideo);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", uiStyle=");
        sb.append(this.uiStyle);
        sb.append(", poiId=");
        sb.append(this.poiId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.anchorIcon, i);
        parcel.writeString(this.anchorIconText);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.groupIcon, i);
        parcel.writeInt(this.isLocalLifeVideo);
        parcel.writeString(this.schema);
        parcel.writeInt(this.uiStyle);
        parcel.writeString(this.poiId);
    }

    public final UrlStruct getAnchorIcon() {
        return this.anchorIcon;
    }

    public final String getAnchorIconText() {
        return this.anchorIconText;
    }

    public final UrlStruct getGroupIcon() {
        return this.groupIcon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    public final int isLocalLifeVideo() {
        return this.isLocalLifeVideo;
    }

    public NearbyFeedDualAnchorInfoStruct() {
        this(0, null, null, null, null, 0, null, 0, null);
    }

    public NearbyFeedDualAnchorInfoStruct(Parcel parcel) {
        this(0, null, null, null, null, 0, null, 0, null);
        this.type = parcel.readInt();
        this.anchorIcon = (UrlStruct) parcel.readParcelable(UrlStruct.class.getClassLoader());
        this.anchorIconText = parcel.readString();
        this.name = parcel.readString();
        this.groupIcon = (UrlStruct) parcel.readParcelable(UrlStruct.class.getClassLoader());
        this.isLocalLifeVideo = parcel.readInt();
        this.schema = parcel.readString();
        this.uiStyle = parcel.readInt();
        this.poiId = parcel.readString();
    }

    public NearbyFeedDualAnchorInfoStruct(int i, UrlStruct urlStruct, String str, String str2, UrlStruct urlStruct2, int i2, String str3, int i3, String str4) {
        this.type = i;
        this.anchorIcon = urlStruct;
        this.anchorIconText = str;
        this.name = str2;
        this.groupIcon = urlStruct2;
        this.isLocalLifeVideo = i2;
        this.schema = str3;
        this.uiStyle = i3;
        this.poiId = str4;
    }
}
