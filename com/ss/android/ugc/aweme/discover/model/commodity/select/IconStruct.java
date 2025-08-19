package com.ss.android.ugc.aweme.discover.model.commodity.select;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class IconStruct implements Serializable, Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("height")
    public Float height;

    @SerializedName("icon")
    public String icon;

    @SerializedName("width")
    public Float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IconStruct() {
    }

    public final Float getHeight() {
        return this.height;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Float getWidth() {
        return this.width;
    }

    public static final class CREATOR implements Parcelable.Creator<IconStruct> {
        @Override // android.os.Parcelable.Creator
        public final IconStruct[] newArray(int i) {
            return new IconStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IconStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IconStruct(parcel);
        }
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IconStruct(Parcel parcel) {
        Float f;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.icon = parcel.readString();
        Class cls = Float.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        if (value instanceof Float) {
            f = (Float) value;
        } else {
            f = null;
        }
        this.width = f;
        Object value2 = parcel.readValue(cls.getClassLoader());
        this.height = value2 instanceof Float ? (Float) value2 : null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.icon);
        parcel.writeValue(this.width);
        parcel.writeValue(this.height);
    }
}
