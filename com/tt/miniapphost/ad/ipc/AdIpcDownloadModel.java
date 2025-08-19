package com.tt.miniapphost.ad.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.download.api.model.DownloadShortInfo;

/* loaded from: classes40.dex */
public class AdIpcDownloadModel implements Parcelable {
    public static final Parcelable.Creator<AdIpcDownloadModel> CREATOR = new Parcelable.Creator<AdIpcDownloadModel>() { // from class: com.tt.miniapphost.ad.ipc.AdIpcDownloadModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdIpcDownloadModel[] newArray(int i) {
            return new AdIpcDownloadModel[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdIpcDownloadModel createFromParcel(Parcel parcel) {
            return new AdIpcDownloadModel(parcel);
        }
    };
    public long currentBytes;
    public int failStatus;
    public String fileName;
    public long id;
    public boolean onlyWifi;
    public int percent;
    public int status;
    public long totalBytes;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AdIpcDownloadModel() {
        this.id = -1L;
        this.status = -1;
        this.totalBytes = -1L;
        this.currentBytes = -1L;
        this.percent = -1;
    }

    public static AdIpcDownloadModel convert(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return null;
        }
        AdIpcDownloadModel adIpcDownloadModel = new AdIpcDownloadModel();
        adIpcDownloadModel.id = downloadShortInfo.id;
        adIpcDownloadModel.status = downloadShortInfo.status;
        adIpcDownloadModel.totalBytes = downloadShortInfo.totalBytes;
        adIpcDownloadModel.currentBytes = downloadShortInfo.currentBytes;
        adIpcDownloadModel.fileName = downloadShortInfo.fileName;
        adIpcDownloadModel.failStatus = downloadShortInfo.failStatus;
        adIpcDownloadModel.onlyWifi = downloadShortInfo.onlyWifi;
        return adIpcDownloadModel;
    }

    public AdIpcDownloadModel(Parcel parcel) {
        boolean z;
        this.id = -1L;
        this.status = -1;
        this.totalBytes = -1L;
        this.currentBytes = -1L;
        this.percent = -1;
        this.id = parcel.readLong();
        this.status = parcel.readInt();
        this.totalBytes = parcel.readLong();
        this.currentBytes = parcel.readLong();
        this.fileName = parcel.readString();
        this.failStatus = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.onlyWifi = z;
        this.percent = parcel.readInt();
    }

    public static AdIpcDownloadModel convertAndSetPercent(DownloadShortInfo downloadShortInfo, int i) {
        AdIpcDownloadModel adIpcDownloadModelConvert = convert(downloadShortInfo);
        if (adIpcDownloadModelConvert != null) {
            adIpcDownloadModelConvert.percent = i;
        }
        return adIpcDownloadModelConvert;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeInt(this.status);
        parcel.writeLong(this.totalBytes);
        parcel.writeLong(this.currentBytes);
        parcel.writeString(this.fileName);
        parcel.writeInt(this.failStatus);
        parcel.writeByte(this.onlyWifi ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.percent);
    }
}
