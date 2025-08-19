package com.ss.android.ugc.aweme.discover.model.commodity.select;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterBarConfig implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("bar_btn_text")
    public String barBtnText;

    @SerializedName("bar_left_icon")
    public IconStruct barLeftIcon;

    @SerializedName("bar_text")
    public String barText;

    @SerializedName("data_id")
    public String dataId;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public FilterBarConfig() {
    }

    public final String getBarBtnText() {
        return this.barBtnText;
    }

    public final IconStruct getBarLeftIcon() {
        return this.barLeftIcon;
    }

    public final String getBarText() {
        return this.barText;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public static final class CREATOR implements Parcelable.Creator<FilterBarConfig> {
        @Override // android.os.Parcelable.Creator
        public final FilterBarConfig[] newArray(int i) {
            return new FilterBarConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilterBarConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FilterBarConfig(parcel);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FilterBarConfig(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.barLeftIcon = (IconStruct) parcel.readParcelable(IconStruct.class.getClassLoader());
        this.barText = parcel.readString();
        this.barBtnText = parcel.readString();
        this.dataId = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.barLeftIcon, i);
        parcel.writeString(this.barText);
        parcel.writeString(this.barBtnText);
        parcel.writeString(this.dataId);
    }
}
