package com.bytedance.bdp.appbase.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;

/* loaded from: classes4.dex */
public class BdpMediaEntity implements Parcelable {
    public static final Parcelable.Creator<BdpMediaEntity> CREATOR = new Parcelable.Creator<BdpMediaEntity>() { // from class: X.0JVB
        @Override // android.os.Parcelable.Creator
        public final BdpMediaEntity[] newArray(int i) {
            return new BdpMediaEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BdpMediaEntity createFromParcel(Parcel parcel) {
            return new BdpMediaEntity(parcel);
        }
    };
    public long a;
    public final int b;
    public int id;
    public boolean isOriginal;
    public int mediaType;
    public String name;
    public String parentDir;
    public String path;
    public long size;
    public long time;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BdpMediaEntity(Parcel parcel) {
        this.path = parcel.readString();
        this.name = parcel.readString();
        this.time = parcel.readLong();
        this.mediaType = parcel.readInt();
        this.size = parcel.readLong();
        this.id = parcel.readInt();
        this.a = parcel.readLong();
        this.parentDir = parcel.readString();
        this.b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.path);
        parcel.writeString(this.name);
        parcel.writeLong(this.time);
        parcel.writeInt(this.mediaType);
        parcel.writeLong(this.size);
        parcel.writeInt(this.id);
        parcel.writeLong(this.a);
        parcel.writeString(this.parentDir);
        parcel.writeInt(this.b);
    }

    public BdpMediaEntity(String str, String str2, long j, int i) {
        this.path = str;
        this.name = str2;
        this.time = 0L;
        this.mediaType = 0;
        this.size = j;
        this.id = 0;
        this.parentDir = "";
        this.b = i;
    }

    public BdpMediaEntity(String str, String str2, long j, int i, long j2, int i2, String str3) {
        this.path = str;
        this.name = str2;
        this.time = j;
        this.mediaType = i;
        this.size = j2;
        this.id = i2;
        this.parentDir = str3;
    }
}
