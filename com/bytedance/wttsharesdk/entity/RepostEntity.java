package com.bytedance.wttsharesdk.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.wttsharesdk.entity.RepostEntity;

/* loaded from: classes38.dex */
public class RepostEntity extends BaseEntity {
    public static final Parcelable.Creator<RepostEntity> CREATOR = new Parcelable.Creator<RepostEntity>() { // from class: X.15zL
        @Override // android.os.Parcelable.Creator
        public final RepostEntity[] newArray(int i) {
            return new RepostEntity[0];
        }

        @Override // android.os.Parcelable.Creator
        public final RepostEntity createFromParcel(Parcel parcel) {
            return new RepostEntity(parcel);
        }
    };
    public String cover_url;
    public boolean is_video;
    public String schema;
    public String title;
    public String url;

    public RepostEntity() {
    }

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    public RepostEntity(Parcel parcel) {
        boolean z;
        super(parcel);
        this.title = parcel.readString();
        this.cover_url = parcel.readString();
        this.schema = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.is_video = z;
        this.url = parcel.readString();
    }

    @Override // com.bytedance.wttsharesdk.entity.BaseEntity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.cover_url);
        parcel.writeString(this.schema);
        parcel.writeByte(this.is_video ? (byte) 1 : (byte) 0);
        parcel.writeString(this.url);
    }
}
