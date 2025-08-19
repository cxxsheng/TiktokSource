package com.bytedance.minigame.merge.appbase.service.protocol.device.manager;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public interface INetworkManagerCn {

    public interface WifiListScanListener {
        void onReceiveWifiList(List<WifiInfo> list);
    }

    WifiInfo getConnectWifiInfo();

    boolean isWifiEnable();

    void registerCpApiWifiListScanListener(WifiListScanListener wifiListScanListener);

    void registerWifiListScanListener(WifiListScanListener wifiListScanListener);

    boolean triggerWifiScan();

    void unregisterCpApiWifiListScanListener();

    void unregisterWifiListScanListener(WifiListScanListener wifiListScanListener);

    public static final class WifiInfo {
        public final String BSSID;
        public final String SSID;
        public final boolean secure;
        public final int signalStrength;

        public final WifiInfo copy(String str, String str2, boolean z, int i) {
            return new WifiInfo(str, str2, z, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WifiInfo)) {
                return false;
            }
            WifiInfo wifiInfo = (WifiInfo) obj;
            return Intrinsics.areEqual(this.SSID, wifiInfo.SSID) && Intrinsics.areEqual(this.BSSID, wifiInfo.BSSID) && this.secure == wifiInfo.secure && this.signalStrength == wifiInfo.signalStrength;
        }

        public int hashCode() {
            String str = this.SSID;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.BSSID;
            return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.secure ? 1231 : 1237)) * 31) + this.signalStrength;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WifiInfo(SSID=");
            sb.append(this.SSID);
            sb.append(", BSSID=");
            sb.append(this.BSSID);
            sb.append(", secure=");
            sb.append(this.secure);
            sb.append(", signalStrength=");
            sb.append(this.signalStrength);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBSSID() {
            return this.BSSID;
        }

        public final String getSSID() {
            return this.SSID;
        }

        public final boolean getSecure() {
            return this.secure;
        }

        public final int getSignalStrength() {
            return this.signalStrength;
        }

        public final boolean isValid() {
            String str = this.SSID;
            if (str == null || this.BSSID == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "unknown ssid", false, 2, (Object) null)) {
                return false;
            }
            return true;
        }

        public WifiInfo(String str, String str2, boolean z, int i) {
            this.SSID = str;
            this.BSSID = str2;
            this.secure = z;
            this.signalStrength = i;
        }
    }
}
