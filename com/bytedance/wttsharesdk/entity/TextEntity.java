package com.bytedance.wttsharesdk.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.wttsharesdk.entity.TextEntity;

/* loaded from: classes38.dex */
public class TextEntity extends BaseEntity {
    public static final Parcelable.Creator<TextEntity> CREATOR = new Parcelable.Creator<TextEntity>() { // from class: X.15zM
        @Override // android.os.Parcelable.Creator
        public final TextEntity[] newArray(int i) {
            return new TextEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextEntity createFromParcel(Parcel parcel) {
            return new TextEntity(parcel);
        }
    };
    public String a;

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public TextEntity() {
    }

    public TextEntity(Parcel parcel) {
        super(parcel);
        this.a = parcel.readString();
    }

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
