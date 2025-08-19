package com.bytedance.keva.ext.fast;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes21.dex */
public class ValueWrapper implements Parcelable {
    public static final Parcelable.Creator<ValueWrapper> CREATOR = new Parcelable.Creator<ValueWrapper>() { // from class: com.bytedance.keva.ext.fast.ValueWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ValueWrapper[] newArray(int i) {
            return new ValueWrapper[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ValueWrapper createFromParcel(Parcel parcel) {
            return new ValueWrapper(parcel);
        }
    };
    public byte[] bArrayValue;
    public String key;
    public double numValue;
    public String[] sArrayValue;
    public String sValue;
    public int valueType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ValueWrapper() {
    }

    public ValueWrapper(Parcel parcel) {
        this.key = parcel.readString();
        this.valueType = parcel.readInt();
        this.numValue = parcel.readDouble();
        this.sValue = parcel.readString();
        this.bArrayValue = parcel.createByteArray();
        this.sArrayValue = parcel.createStringArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeInt(this.valueType);
        parcel.writeDouble(this.numValue);
        parcel.writeString(this.sValue);
        parcel.writeByteArray(this.bArrayValue);
        parcel.writeStringArray(this.sArrayValue);
    }
}
