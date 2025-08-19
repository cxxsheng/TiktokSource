package com.bytedance.minigame.merge.appbase.media;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class BdpMediaEntity implements Parcelable {
    public static final Parcelable.Creator<BdpMediaEntity> CREATOR = new Parcelable.Creator<BdpMediaEntity>() { // from class: com.bytedance.minigame.merge.appbase.media.BdpMediaEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpMediaEntity[] newArray(int i) {
            return new BdpMediaEntity[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpMediaEntity createFromParcel(Parcel parcel) {
            return new BdpMediaEntity(parcel);
        }
    };
    public long duration;
    public int id;
    public int mediaFrom;
    public int mediaType;
    public String name;
    public String parentDir;
    public String path;
    public long size;
    public long time;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BdpMediaEntity(Parcel parcel) {
        this.path = parcel.readString();
        this.name = parcel.readString();
        this.time = parcel.readLong();
        this.mediaType = parcel.readInt();
        this.size = parcel.readLong();
        this.id = parcel.readInt();
        this.duration = parcel.readLong();
        this.parentDir = parcel.readString();
        this.mediaFrom = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.path);
        parcel.writeString(this.name);
        parcel.writeLong(this.time);
        parcel.writeInt(this.mediaType);
        parcel.writeLong(this.size);
        parcel.writeInt(this.id);
        parcel.writeLong(this.duration);
        parcel.writeString(this.parentDir);
        parcel.writeInt(this.mediaFrom);
    }

    public BdpMediaEntity(String str, String str2, long j, int i, long j2, int i2, String str3) {
        this(str, str2, j, i, j2, i2, str3, 0);
    }

    public BdpMediaEntity(String str, String str2, long j, int i, long j2, int i2, String str3, int i3) {
        this.path = str;
        this.name = str2;
        this.time = j;
        this.mediaType = i;
        this.size = j2;
        this.id = i2;
        this.parentDir = str3;
        this.mediaFrom = i3;
    }
}
