package com.bytedance.bdlocation.scan.wifi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class BDWifiInfo {

    @SerializedName("BSSID")
    public String bssid;

    @SerializedName("channel")
    public int channel;

    @SerializedName("isCurrent")
    public boolean isCurrent;

    @SerializedName("RSSI")
    public int rssi;

    @SerializedName("SSID")
    public String ssid;

    @SerializedName("Timestamp")
    public long timeStamp;

    public String getBssid() {
        return this.bssid;
    }

    public int getChannel() {
        return this.channel;
    }

    public int getRssi() {
        return this.rssi;
    }

    public String getSsid() {
        return this.ssid;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean isCurrent() {
        return this.isCurrent;
    }

    public int hashCode() {
        String str = this.bssid;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WifiInfo{bssid='");
        sb.append(this.bssid);
        sb.append('\'');
        sb.append(", channel='");
        sb.append(this.channel);
        sb.append('\'');
        sb.append(", isCurrent=");
        sb.append(this.isCurrent);
        sb.append(", rssi=");
        sb.append(this.rssi);
        sb.append(", ssid='");
        sb.append(this.ssid);
        sb.append('\'');
        sb.append(", timeStamp='");
        sb.append(this.timeStamp);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BDWifiInfo setBssid(String str) {
        this.bssid = str;
        return this;
    }

    public BDWifiInfo setChannel(int i) {
        this.channel = i;
        return this;
    }

    public BDWifiInfo setCurrent(boolean z) {
        this.isCurrent = z;
        return this;
    }

    public BDWifiInfo setRssi(int i) {
        this.rssi = i;
        return this;
    }

    public BDWifiInfo setSsid(String str) {
        this.ssid = str;
        return this;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.bssid;
        String str2 = ((BDWifiInfo) obj).bssid;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }
}
