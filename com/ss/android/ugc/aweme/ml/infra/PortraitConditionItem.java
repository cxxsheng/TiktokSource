package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes30.dex */
public final class PortraitConditionItem implements Parcelable {
    public static final Parcelable.Creator<PortraitConditionItem> CREATOR = new C445510HSg(PortraitConditionItem.class);

    @SerializedName("in")
    public List<String> inCondition;

    @SerializedName("name")
    public String name;

    @SerializedName("range")
    public List<Float> rangeCondition;

    @SerializedName("reverse")
    public boolean reverse;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeByte(this.reverse ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.inCondition);
        parcel.writeList(this.rangeCondition);
    }

    public PortraitConditionItem() {
    }

    public final List<String> getInCondition() {
        return this.inCondition;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Float> getRangeCondition() {
        return this.rangeCondition;
    }

    public final boolean getReverse() {
        return this.reverse;
    }

    public String toString() {
        return super.toString();
    }

    public final void setInCondition(List<String> list) {
        this.inCondition = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRangeCondition(List<Float> list) {
        this.rangeCondition = list;
    }

    public final void setReverse(boolean z) {
        this.reverse = z;
    }

    public PortraitConditionItem(Parcel parcel) {
        boolean z;
        this.name = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.reverse = z;
        this.inCondition = parcel.createStringArrayList();
        this.rangeCondition = parcel.readArrayList(PortraitConditionItem.class.getClassLoader());
    }
}
