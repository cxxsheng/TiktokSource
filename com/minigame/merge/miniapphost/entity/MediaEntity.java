package com.minigame.merge.miniapphost.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.minigame.merge.miniapphost.entity.MediaEntity;

/* loaded from: classes30.dex */
public class MediaEntity implements Parcelable {
    public static final Parcelable.Creator<MediaEntity> CREATOR = new Parcelable.Creator<MediaEntity>() { // from class: X.0wMh
        @Override // android.os.Parcelable.Creator
        public final MediaEntity[] newArray(int i) {
            return new MediaEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaEntity createFromParcel(Parcel parcel) {
            return new MediaEntity(parcel);
        }
    };
    public final String a;
    public final String b;
    public final long c;
    public final int d;
    public final long e;
    public final int f;
    public final String g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public MediaEntity(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readLong();
        this.d = parcel.readInt();
        this.e = parcel.readLong();
        this.f = parcel.readInt();
        this.g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
    }

    public MediaEntity(String str, String str2, long j, int i, long j2, int i2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = i2;
        this.g = str3;
    }
}
