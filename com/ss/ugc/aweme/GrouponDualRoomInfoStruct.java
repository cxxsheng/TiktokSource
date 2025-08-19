package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GrouponDualRoomInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<GrouponDualRoomInfoStruct> CREATOR = new C445510HSg(GrouponDualRoomInfoStruct.class);

    @SerializedName("anchor_info")
    public final NearbyFeedDualAnchorInfoStruct anchorInfo;

    @SerializedName("disable_fever")
    public final Boolean disableFever;

    @SerializedName("live_title_style")
    public final int liveTitleStyle;

    @SerializedName("product_info")
    public final GrouponProductInfo productInfo;

    @SerializedName("subtitle_info")
    public final SubTitleInfoStruct subTitleInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_limit_line")
    public final int titleLimitLine;

    public final GrouponDualRoomInfoStruct copy(NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct, Boolean bool, SubTitleInfoStruct subTitleInfoStruct, String str, GrouponProductInfo grouponProductInfo, int i, int i2) {
        return new GrouponDualRoomInfoStruct(nearbyFeedDualAnchorInfoStruct, bool, subTitleInfoStruct, str, grouponProductInfo, i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponDualRoomInfoStruct)) {
            return false;
        }
        GrouponDualRoomInfoStruct grouponDualRoomInfoStruct = (GrouponDualRoomInfoStruct) obj;
        return Intrinsics.areEqual(this.anchorInfo, grouponDualRoomInfoStruct.anchorInfo) && Intrinsics.areEqual(this.disableFever, grouponDualRoomInfoStruct.disableFever) && Intrinsics.areEqual(this.subTitleInfo, grouponDualRoomInfoStruct.subTitleInfo) && Intrinsics.areEqual(this.title, grouponDualRoomInfoStruct.title) && Intrinsics.areEqual(this.productInfo, grouponDualRoomInfoStruct.productInfo) && this.titleLimitLine == grouponDualRoomInfoStruct.titleLimitLine && this.liveTitleStyle == grouponDualRoomInfoStruct.liveTitleStyle;
    }

    public int hashCode() {
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = this.anchorInfo;
        int iHashCode = (nearbyFeedDualAnchorInfoStruct == null ? 0 : nearbyFeedDualAnchorInfoStruct.hashCode()) * 31;
        Boolean bool = this.disableFever;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        SubTitleInfoStruct subTitleInfoStruct = this.subTitleInfo;
        int iHashCode3 = (iHashCode2 + (subTitleInfoStruct == null ? 0 : subTitleInfoStruct.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        GrouponProductInfo grouponProductInfo = this.productInfo;
        return ((((iHashCode4 + (grouponProductInfo != null ? grouponProductInfo.hashCode() : 0)) * 31) + this.titleLimitLine) * 31) + this.liveTitleStyle;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponDualRoomInfoStruct(anchorInfo=");
        sb.append(this.anchorInfo);
        sb.append(", disableFever=");
        sb.append(this.disableFever);
        sb.append(", subTitleInfo=");
        sb.append(this.subTitleInfo);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", productInfo=");
        sb.append(this.productInfo);
        sb.append(", titleLimitLine=");
        sb.append(this.titleLimitLine);
        sb.append(", liveTitleStyle=");
        sb.append(this.liveTitleStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeParcelable(this.anchorInfo, i);
        if (this.disableFever == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.disableFever.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeParcelable(this.subTitleInfo, i);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.productInfo, i);
        parcel.writeInt(this.titleLimitLine);
        parcel.writeInt(this.liveTitleStyle);
    }

    public final NearbyFeedDualAnchorInfoStruct getAnchorInfo() {
        return this.anchorInfo;
    }

    public final Boolean getDisableFever() {
        return this.disableFever;
    }

    public final int getLiveTitleStyle() {
        return this.liveTitleStyle;
    }

    public final GrouponProductInfo getProductInfo() {
        return this.productInfo;
    }

    public final SubTitleInfoStruct getSubTitleInfo() {
        return this.subTitleInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTitleLimitLine() {
        return this.titleLimitLine;
    }

    public GrouponDualRoomInfoStruct() {
        this(null, null, null, null, null, 1, 0);
    }

    public GrouponDualRoomInfoStruct(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this(null, null, null, null, null, 1, 0);
        this.anchorInfo = (NearbyFeedDualAnchorInfoStruct) parcel.readParcelable(NearbyFeedDualAnchorInfoStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.disableFever = boolValueOf;
        this.subTitleInfo = (SubTitleInfoStruct) parcel.readParcelable(SubTitleInfoStruct.class.getClassLoader());
        this.title = parcel.readString();
        this.productInfo = (GrouponProductInfo) parcel.readParcelable(GrouponProductInfo.class.getClassLoader());
        this.titleLimitLine = parcel.readInt();
        this.liveTitleStyle = parcel.readInt();
    }

    public GrouponDualRoomInfoStruct(NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct, Boolean bool, SubTitleInfoStruct subTitleInfoStruct, String str, GrouponProductInfo grouponProductInfo, int i, int i2) {
        this.anchorInfo = nearbyFeedDualAnchorInfoStruct;
        this.disableFever = bool;
        this.subTitleInfo = subTitleInfoStruct;
        this.title = str;
        this.productInfo = grouponProductInfo;
        this.titleLimitLine = i;
        this.liveTitleStyle = i2;
    }
}
