package com.minigame.merge.miniapphost.ad.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcDownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;

/* loaded from: classes40.dex */
public class AdIpcDownloadModel implements Parcelable {
    public static final Parcelable.Creator<AdIpcDownloadModel> CREATOR = new Parcelable.Creator<AdIpcDownloadModel>() { // from class: X.19I1
        @Override // android.os.Parcelable.Creator
        public final AdIpcDownloadModel[] newArray(int i) {
            return new AdIpcDownloadModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AdIpcDownloadModel createFromParcel(Parcel parcel) {
            return new AdIpcDownloadModel(parcel);
        }
    };
    public long a;
    public int b;
    public long c;
    public long d;
    public String e;
    public int f;
    public boolean g;
    public int h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public AdIpcDownloadModel() {
        this.a = -1L;
        this.b = -1;
        this.c = -1L;
        this.d = -1L;
        this.h = -1;
    }

    public static AdIpcDownloadModel LIZ(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return null;
        }
        AdIpcDownloadModel adIpcDownloadModel = new AdIpcDownloadModel();
        adIpcDownloadModel.a = downloadShortInfo.id;
        adIpcDownloadModel.b = downloadShortInfo.status;
        adIpcDownloadModel.c = downloadShortInfo.totalBytes;
        adIpcDownloadModel.d = downloadShortInfo.currentBytes;
        adIpcDownloadModel.e = downloadShortInfo.fileName;
        adIpcDownloadModel.f = downloadShortInfo.failStatus;
        adIpcDownloadModel.g = downloadShortInfo.onlyWifi;
        return adIpcDownloadModel;
    }

    public AdIpcDownloadModel(Parcel parcel) {
        boolean z;
        this.a = -1L;
        this.b = -1;
        this.c = -1L;
        this.d = -1L;
        this.h = -1;
        this.a = parcel.readLong();
        this.b = parcel.readInt();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readString();
        this.f = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        this.h = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeInt(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.h);
    }
}
