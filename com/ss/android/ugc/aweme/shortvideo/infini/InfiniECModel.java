package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniECModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniECModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniECModel> CREATOR = new Parcelable.Creator<InfiniECModel>() { // from class: X.0TMR
        @Override // android.os.Parcelable.Creator
        public final InfiniECModel[] newArray(int i) {
            return new InfiniECModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniECModel createFromParcel(Parcel parcel) {
            boolean z;
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i = parcel.readInt();
                map = new HashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new InfiniECModel(z, z2, map);
        }
    };

    @SerializedName("ec_video_args")
    public HashMap<String, String> ecVideoArgs;

    @SerializedName("is_commerce_show_off_video")
    public boolean isCommerceShowOffVideo;

    @SerializedName("need_poi_data")
    public boolean needPoiData;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.needPoiData ? 1 : 0);
        dest.writeInt(this.isCommerceShowOffVideo ? 1 : 0);
        HashMap<String, String> map = this.ecVideoArgs;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final HashMap<String, String> getEcVideoArgs() {
        return this.ecVideoArgs;
    }

    public final boolean getNeedPoiData() {
        return this.needPoiData;
    }

    public final boolean isCommerceShowOffVideo() {
        return this.isCommerceShowOffVideo;
    }

    public InfiniECModel() {
        this(true, false, null);
    }

    public final void setCommerceShowOffVideo(boolean z) {
        this.isCommerceShowOffVideo = z;
    }

    public final void setEcVideoArgs(HashMap<String, String> map) {
        this.ecVideoArgs = map;
    }

    public final void setNeedPoiData(boolean z) {
        this.needPoiData = z;
    }

    public InfiniECModel(boolean z, boolean z2, HashMap<String, String> map) {
        this.needPoiData = z;
        this.isCommerceShowOffVideo = z2;
        this.ecVideoArgs = map;
    }
}
