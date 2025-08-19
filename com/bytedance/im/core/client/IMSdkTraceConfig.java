package com.bytedance.im.core.client;

import X.C02TQ;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public class IMSdkTraceConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<IMSdkTraceConfig> CREATOR = new C445510HSg(IMSdkTraceConfig.class);
    public static final IMSdkTraceConfig DEFAULT = new IMSdkTraceConfig();

    @SerializedName("enable_crash_in_debug")
    public boolean enableCrash;

    @SerializedName("enable_network_trace")
    public boolean enableNetworkTrace;

    @SerializedName("log_cmd")
    public boolean logCmdUsage;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Class getGsonSetClass() {
        return IMSdkTraceConfig.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1452801395) {
            if (str.equals("enable_crash_in_debug")) {
                this.enableCrash = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 342036927) {
            if (str.equals("log_cmd")) {
                this.logCmdUsage = C02TQ.LIZ(obj);
            }
        } else if (iHashCode == 1758358072 && str.equals("enable_network_trace")) {
            this.enableNetworkTrace = C02TQ.LIZ(obj);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enableNetworkTrace ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.logCmdUsage ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableCrash ? (byte) 1 : (byte) 0);
    }

    public IMSdkTraceConfig() {
    }

    public IMSdkTraceConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableNetworkTrace = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.logCmdUsage = z2;
        this.enableCrash = parcel.readByte() != 0;
    }
}
