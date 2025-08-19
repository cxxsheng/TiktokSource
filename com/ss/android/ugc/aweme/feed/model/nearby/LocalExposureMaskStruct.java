package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LocalExposureMaskStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LocalExposureMaskStruct> CREATOR = new C445510HSg(LocalExposureMaskStruct.class);

    @SerializedName("count")
    public Integer count;

    @SerializedName("new_style_text")
    public String newStyleText;

    @SerializedName("new_style_text_icon")
    public UrlModel newStyleTextIcon;

    @SerializedName("normal_style_text")
    public String normalStyleText;

    @SerializedName("normal_style_text_icon")
    public UrlModel normalStyleTextIcon;

    @SerializedName("type")
    public Integer type;

    public final LocalExposureMaskStruct copy(String str, UrlModel urlModel, String str2, UrlModel urlModel2, Integer num, Integer num2) {
        return new LocalExposureMaskStruct(str, urlModel, str2, urlModel2, num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalExposureMaskStruct)) {
            return false;
        }
        LocalExposureMaskStruct localExposureMaskStruct = (LocalExposureMaskStruct) obj;
        return Intrinsics.areEqual(this.normalStyleText, localExposureMaskStruct.normalStyleText) && Intrinsics.areEqual(this.normalStyleTextIcon, localExposureMaskStruct.normalStyleTextIcon) && Intrinsics.areEqual(this.newStyleText, localExposureMaskStruct.newStyleText) && Intrinsics.areEqual(this.newStyleTextIcon, localExposureMaskStruct.newStyleTextIcon) && Intrinsics.areEqual(this.type, localExposureMaskStruct.type) && Intrinsics.areEqual(this.count, localExposureMaskStruct.count);
    }

    public int hashCode() {
        String str = this.normalStyleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.normalStyleTextIcon;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.newStyleText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel2 = this.newStyleTextIcon;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.count;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalExposureMaskStruct(normalStyleText=");
        sb.append(this.normalStyleText);
        sb.append(", normalStyleTextIcon=");
        sb.append(this.normalStyleTextIcon);
        sb.append(", newStyleText=");
        sb.append(this.newStyleText);
        sb.append(", newStyleTextIcon=");
        sb.append(this.newStyleTextIcon);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.normalStyleText);
        parcel.writeParcelable(this.normalStyleTextIcon, i);
        parcel.writeString(this.newStyleText);
        parcel.writeParcelable(this.newStyleTextIcon, i);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        if (this.count == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.count.intValue());
        }
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getNewStyleText() {
        return this.newStyleText;
    }

    public final UrlModel getNewStyleTextIcon() {
        return this.newStyleTextIcon;
    }

    public final String getNormalStyleText() {
        return this.normalStyleText;
    }

    public final UrlModel getNormalStyleTextIcon() {
        return this.normalStyleTextIcon;
    }

    public final Integer getType() {
        return this.type;
    }

    public LocalExposureMaskStruct() {
        this(null, null, null, null, null, null);
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setNewStyleText(String str) {
        this.newStyleText = str;
    }

    public final void setNewStyleTextIcon(UrlModel urlModel) {
        this.newStyleTextIcon = urlModel;
    }

    public final void setNormalStyleText(String str) {
        this.normalStyleText = str;
    }

    public final void setNormalStyleTextIcon(UrlModel urlModel) {
        this.normalStyleTextIcon = urlModel;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public LocalExposureMaskStruct(Parcel parcel) {
        this(null, null, null, null, null, null);
        this.normalStyleText = parcel.readString();
        this.normalStyleTextIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.newStyleText = parcel.readString();
        this.newStyleTextIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.count = null;
        } else {
            this.count = Integer.valueOf(parcel.readInt());
        }
    }

    public LocalExposureMaskStruct(String str, UrlModel urlModel, String str2, UrlModel urlModel2, Integer num, Integer num2) {
        this.normalStyleText = str;
        this.normalStyleTextIcon = urlModel;
        this.newStyleText = str2;
        this.newStyleTextIcon = urlModel2;
        this.type = num;
        this.count = num2;
    }
}
