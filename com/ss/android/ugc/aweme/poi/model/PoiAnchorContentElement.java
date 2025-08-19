package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiAnchorContentElement implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorContentElement> CREATOR = new C445510HSg(PoiAnchorContentElement.class);

    @SerializedName("anchor_content_element_type")
    public final Integer elementType;

    @SerializedName("icon_height")
    public final Integer iconHeight;

    @SerializedName("icon_width")
    public final Integer iconWidth;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_size")
    public final Integer textSize;

    @SerializedName("truncate_min_len")
    public final int truncateMinLength;

    public final PoiAnchorContentElement copy(String str, int i, Integer num, String str2, Integer num2, Integer num3, Integer num4) {
        return new PoiAnchorContentElement(str, i, num, str2, num2, num3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorContentElement)) {
            return false;
        }
        PoiAnchorContentElement poiAnchorContentElement = (PoiAnchorContentElement) obj;
        return Intrinsics.areEqual(this.text, poiAnchorContentElement.text) && this.truncateMinLength == poiAnchorContentElement.truncateMinLength && Intrinsics.areEqual(this.textSize, poiAnchorContentElement.textSize) && Intrinsics.areEqual(this.textColor, poiAnchorContentElement.textColor) && Intrinsics.areEqual(this.iconWidth, poiAnchorContentElement.iconWidth) && Intrinsics.areEqual(this.iconHeight, poiAnchorContentElement.iconHeight) && Intrinsics.areEqual(this.elementType, poiAnchorContentElement.elementType);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.truncateMinLength) * 31;
        Integer num = this.textSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.iconWidth;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.iconHeight;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.elementType;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorContentElement(text=");
        sb.append(this.text);
        sb.append(", truncateMinLength=");
        sb.append(this.truncateMinLength);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", iconWidth=");
        sb.append(this.iconWidth);
        sb.append(", iconHeight=");
        sb.append(this.iconHeight);
        sb.append(", elementType=");
        sb.append(this.elementType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeInt(this.truncateMinLength);
        if (this.textSize == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.textSize.intValue());
        }
        parcel.writeString(this.textColor);
        if (this.iconWidth == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.iconWidth.intValue());
        }
        if (this.iconHeight == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.iconHeight.intValue());
        }
        if (this.elementType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.elementType.intValue());
        }
    }

    public final Integer getElementType() {
        return this.elementType;
    }

    public final Integer getIconHeight() {
        return this.iconHeight;
    }

    public final Integer getIconWidth() {
        return this.iconWidth;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public final int getTruncateMinLength() {
        return this.truncateMinLength;
    }

    public PoiAnchorContentElement() {
        this("", -1, null, "", null, null, 0);
    }

    public PoiAnchorContentElement(Parcel parcel) {
        this("", -1, null, "", null, null, 0);
        this.text = parcel.readString();
        this.truncateMinLength = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.textSize = null;
        } else {
            this.textSize = Integer.valueOf(parcel.readInt());
        }
        this.textColor = parcel.readString();
        if (parcel.readByte() == 0) {
            this.iconWidth = null;
        } else {
            this.iconWidth = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.iconHeight = null;
        } else {
            this.iconHeight = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.elementType = null;
        } else {
            this.elementType = Integer.valueOf(parcel.readInt());
        }
    }

    public PoiAnchorContentElement(String str, int i, Integer num, String str2, Integer num2, Integer num3, Integer num4) {
        this.text = str;
        this.truncateMinLength = i;
        this.textSize = num;
        this.textColor = str2;
        this.iconWidth = num2;
        this.iconHeight = num3;
        this.elementType = num4;
    }
}
