package com.bytedance.wttsharesdk.entity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.wttsharesdk.entity.MultiImageEntity;
import java.util.ArrayList;

/* loaded from: classes38.dex */
public class MultiImageEntity extends BaseEntity {
    public static final Parcelable.Creator<MultiImageEntity> CREATOR = new Parcelable.Creator<MultiImageEntity>() { // from class: X.15zK
        @Override // android.os.Parcelable.Creator
        public final MultiImageEntity[] newArray(int i) {
            return new MultiImageEntity[0];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiImageEntity createFromParcel(Parcel parcel) {
            return new MultiImageEntity(parcel);
        }
    };
    public ArrayList<Uri> imageList;

    public MultiImageEntity() {
    }

    public ArrayList<Uri> getImageList() {
        return this.imageList;
    }

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    public void setImageList(ArrayList<Uri> arrayList) {
        this.imageList = arrayList;
    }

    public MultiImageEntity(Parcel parcel) {
        super(parcel);
        this.imageList = parcel.createTypedArrayList(Uri.CREATOR);
    }

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.imageList);
    }
}
