package com.tt.miniapp.offlinezip;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes30.dex */
public class OfflineZipEntity implements Parcelable {
    public static final Parcelable.Creator<OfflineZipEntity> CREATOR = new Parcelable.Creator<OfflineZipEntity>() { // from class: com.tt.miniapp.offlinezip.OfflineZipEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OfflineZipEntity[] newArray(int i) {
            return new OfflineZipEntity[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OfflineZipEntity createFromParcel(Parcel parcel) {
            return new OfflineZipEntity(parcel);
        }
    };
    public boolean forceUpdate;
    public String md5;
    public String moduleName;
    public String url;
    public String version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OfflineZipEntity(Parcel parcel) {
        boolean z;
        this.moduleName = parcel.readString();
        this.md5 = parcel.readString();
        this.url = parcel.readString();
        this.version = parcel.readString();
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.forceUpdate = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.moduleName);
        parcel.writeString(this.md5);
        parcel.writeString(this.url);
        parcel.writeString(this.version);
        parcel.writeInt(this.forceUpdate ? 1 : 0);
    }

    public OfflineZipEntity(String str, String str2, String str3, String str4, boolean z) {
        this.moduleName = str;
        this.md5 = str2;
        this.url = str3;
        this.version = str4;
        this.forceUpdate = z;
    }
}
