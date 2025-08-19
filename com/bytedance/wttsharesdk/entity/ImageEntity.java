package com.bytedance.wttsharesdk.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.wttsharesdk.entity.ImageEntity;

/* loaded from: classes38.dex */
public class ImageEntity extends BaseEntity {
    public static final Parcelable.Creator<ImageEntity> CREATOR = new Parcelable.Creator<ImageEntity>() { // from class: X.161A
        @Override // android.os.Parcelable.Creator
        public final ImageEntity[] newArray(int i) {
            return new ImageEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageEntity createFromParcel(Parcel parcel) {
            return new ImageEntity(parcel);
        }
    };
    public final byte[] a;
    public final String b;

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ImageEntity() {
    }

    public ImageEntity(Parcel parcel) {
        super(parcel);
        this.a = parcel.createByteArray();
        this.b = parcel.readString();
    }

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.a);
        parcel.writeString(this.b);
    }
}
