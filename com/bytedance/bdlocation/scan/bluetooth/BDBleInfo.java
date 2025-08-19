package com.bytedance.bdlocation.scan.bluetooth;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class BDBleInfo implements Comparable<BDBleInfo> {

    @SerializedName("beacon_uuid")
    public String beaconUuid;

    @SerializedName("ble_mac")
    public String bleMac;

    @SerializedName("ble_name")
    public String bleName = "";

    @SerializedName("is_beacon")
    public boolean isBeacon;

    @SerializedName("major")
    public int major;

    @SerializedName("minor")
    public int minor;

    @SerializedName("beacon_data")
    public String rawData;

    @SerializedName("rssi")
    public int rssi;

    @SerializedName("timestamp")
    public long timeStamp;

    public int hashCode() {
        return Arrays.hashCode(new String[]{this.bleMac});
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDBleInfo{bleName='");
        sb.append(this.bleName);
        sb.append('\'');
        sb.append(", bleMac='");
        sb.append(this.bleMac);
        sb.append('\'');
        sb.append(", major=");
        sb.append(this.major);
        sb.append(", minor=");
        sb.append(this.minor);
        sb.append(", beaconUuid='");
        sb.append(this.beaconUuid);
        sb.append('\'');
        sb.append(", rssi=");
        sb.append(this.rssi);
        sb.append(", isBeacon=");
        sb.append(this.isBeacon);
        sb.append(", rawData='");
        sb.append(this.rawData);
        sb.append('\'');
        sb.append(", timeStamp=");
        sb.append(this.timeStamp);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.bleMac;
        String str2 = ((BDBleInfo) obj).bleMac;
        if (str == str2 || (str != null && str.equals(str2))) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(BDBleInfo bDBleInfo) {
        if (Boolean.compare(bDBleInfo.isBeacon, this.isBeacon) == 0) {
            if (Boolean.compare(!TextUtils.isEmpty(bDBleInfo.rawData), !TextUtils.isEmpty(this.rawData)) == 0) {
                int i = bDBleInfo.rssi;
                int i2 = this.rssi;
                if (i == i2) {
                    return Boolean.compare(!TextUtils.isEmpty(bDBleInfo.bleName), !TextUtils.isEmpty(this.bleName));
                }
                return Long.compare(i, i2);
            }
            return Boolean.compare(!TextUtils.isEmpty(bDBleInfo.rawData), !TextUtils.isEmpty(this.rawData));
        }
        return Boolean.compare(bDBleInfo.isBeacon, this.isBeacon);
    }
}
