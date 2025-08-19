package com.bytedance.bdp.app.miniapp.appdownloader.listener;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.bdpbase.util.ParcelUtils;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BdpDownloadResponse implements Parcelable {
    public static final Parcelable.Creator<BdpDownloadResponse> CREATOR = new Parcelable.Creator<BdpDownloadResponse>() { // from class: X.11dT
        @Override // android.os.Parcelable.Creator
        public final BdpDownloadResponse[] newArray(int i) {
            return new BdpDownloadResponse[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BdpDownloadResponse createFromParcel(Parcel parcel) {
            return new BdpDownloadResponse(parcel);
        }
    };
    public BdpDownloadTask a;
    public long b;
    public long c;
    public int d;
    public JSONObject e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BdpDownloadResponse() {
    }

    public BdpDownloadResponse(Parcel parcel) {
        this.a = (BdpDownloadTask) parcel.readParcelable(BdpDownloadTask.class.getClassLoader());
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readInt();
        this.e = ParcelUtils.readJSONObject(parcel);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
        ParcelUtils.writeJSONObject(parcel, this.e);
    }
}
