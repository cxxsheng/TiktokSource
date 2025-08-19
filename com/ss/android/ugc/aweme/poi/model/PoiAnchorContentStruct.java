package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiAnchorContentStruct implements Serializable, Comparable<PoiAnchorContentStruct>, Parcelable {
    public static final Parcelable.Creator<PoiAnchorContentStruct> CREATOR = new C445510HSg(PoiAnchorContentStruct.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("elements")
    public final List<PoiAnchorContentElement> elements;

    @SerializedName("background_color")
    public final String greyBackgroundColor;

    @SerializedName("priority")
    public final int priority;

    @SerializedName("style")
    public final int style;

    @SerializedName("truncate_min_len")
    public final Integer truncateMinLength;

    @SerializedName("type")
    public final int type;

    public final PoiAnchorContentStruct copy(String str, int i, int i2, int i3, Integer num, String str2, List<PoiAnchorContentElement> list) {
        return new PoiAnchorContentStruct(str, i, i2, i3, num, str2, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorContentStruct)) {
            return false;
        }
        PoiAnchorContentStruct poiAnchorContentStruct = (PoiAnchorContentStruct) obj;
        return Intrinsics.areEqual(this.content, poiAnchorContentStruct.content) && this.type == poiAnchorContentStruct.type && this.style == poiAnchorContentStruct.style && this.priority == poiAnchorContentStruct.priority && Intrinsics.areEqual(this.truncateMinLength, poiAnchorContentStruct.truncateMinLength) && Intrinsics.areEqual(this.greyBackgroundColor, poiAnchorContentStruct.greyBackgroundColor) && Intrinsics.areEqual(this.elements, poiAnchorContentStruct.elements);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31) + this.style) * 31) + this.priority) * 31;
        Integer num = this.truncateMinLength;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.greyBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PoiAnchorContentElement> list = this.elements;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorContentStruct(content=");
        sb.append(this.content);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", truncateMinLength=");
        sb.append(this.truncateMinLength);
        sb.append(", greyBackgroundColor=");
        sb.append(this.greyBackgroundColor);
        sb.append(", elements=");
        sb.append(this.elements);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.content);
        parcel.writeInt(this.type);
        parcel.writeInt(this.style);
        parcel.writeInt(this.priority);
        if (this.truncateMinLength == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.truncateMinLength.intValue());
        }
        parcel.writeString(this.greyBackgroundColor);
        parcel.writeTypedList(this.elements);
    }

    public final String getContent() {
        return this.content;
    }

    public final List<PoiAnchorContentElement> getElements() {
        return this.elements;
    }

    public final String getGreyBackgroundColor() {
        return this.greyBackgroundColor;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getStyle() {
        return this.style;
    }

    public final Integer getTruncateMinLength() {
        return this.truncateMinLength;
    }

    public final int getType() {
        return this.type;
    }

    public PoiAnchorContentStruct() {
        this(null, 0, 0, 0, -1, null, null);
    }

    @Override // java.lang.Comparable
    public int compareTo(PoiAnchorContentStruct other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.priority > other.priority) {
            return -1;
        }
        return 1;
    }

    public PoiAnchorContentStruct(Parcel parcel) {
        Integer numValueOf;
        this(null, 0, 0, 0, -1, null, null);
        this.content = parcel.readString();
        this.type = parcel.readInt();
        this.style = parcel.readInt();
        this.priority = parcel.readInt();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.truncateMinLength = numValueOf;
        this.greyBackgroundColor = parcel.readString();
        this.elements = parcel.createTypedArrayList(PoiAnchorContentElement.CREATOR);
    }

    public PoiAnchorContentStruct(String str, int i, int i2, int i3, Integer num, String str2, List<PoiAnchorContentElement> list) {
        this.content = str;
        this.type = i;
        this.style = i2;
        this.priority = i3;
        this.truncateMinLength = num;
        this.greyBackgroundColor = str2;
        this.elements = list;
    }
}
