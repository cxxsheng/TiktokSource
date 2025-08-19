package com.ss.android.ugc.aweme.utils.gecko;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public final class GeckoExperimentsType implements Parcelable {
    public static final Parcelable.Creator<GeckoExperimentsType> CREATOR = new C445510HSg(GeckoExperimentsType.class);

    @SerializedName("access_allow_list")
    public final Map<String, Map<String, Long>> accessAllowList;

    @SerializedName("check_file_broken_new")
    public final boolean checkFileBrokenNew;

    @SerializedName("enable_cdn_statistic")
    public final boolean enableCDNStatistic;

    @SerializedName("enable_encrypt")
    public final boolean enableEncrypt;

    @SerializedName("enable_probe")
    public final boolean enableProbe;

    @SerializedName("forbid_request_white_list")
    public final Map<String, List<String>> forbidRequestWhiteList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.checkFileBrokenNew ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableEncrypt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableCDNStatistic ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableProbe ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.accessAllowList);
        parcel.writeMap(this.forbidRequestWhiteList);
    }

    public final Map<String, Map<String, Long>> getAccessAllowList() {
        return this.accessAllowList;
    }

    public final boolean getCheckFileBrokenNew() {
        return this.checkFileBrokenNew;
    }

    public final boolean getEnableCDNStatistic() {
        return this.enableCDNStatistic;
    }

    public final boolean getEnableEncrypt() {
        return this.enableEncrypt;
    }

    public final boolean getEnableProbe() {
        return this.enableProbe;
    }

    public final Map<String, List<String>> getForbidRequestWhiteList() {
        return this.forbidRequestWhiteList;
    }

    public GeckoExperimentsType() {
        this.checkFileBrokenNew = true;
        this.enableEncrypt = true;
        this.enableCDNStatistic = true;
    }

    public GeckoExperimentsType(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.checkFileBrokenNew = true;
        this.enableEncrypt = true;
        this.enableCDNStatistic = true;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.checkFileBrokenNew = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableEncrypt = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.enableCDNStatistic = z3;
        this.enableProbe = parcel.readByte() != 0;
        this.accessAllowList = parcel.readHashMap(GeckoExperimentsType.class.getClassLoader());
        this.forbidRequestWhiteList = parcel.readHashMap(GeckoExperimentsType.class.getClassLoader());
    }
}
