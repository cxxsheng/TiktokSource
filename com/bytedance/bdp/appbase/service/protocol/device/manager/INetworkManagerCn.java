package com.bytedance.bdp.appbase.service.protocol.device.manager;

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
        public final String LIZ;
        public final String LIZIZ;
        public final boolean LIZJ;
        public final int LIZLLL;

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
            return Intrinsics.areEqual(this.LIZ, wifiInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, wifiInfo.LIZIZ) && this.LIZJ == wifiInfo.LIZJ && this.LIZLLL == wifiInfo.LIZLLL;
        }

        public int hashCode() {
            String str = this.LIZ;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.LIZIZ;
            return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WifiInfo(SSID=");
            sb.append(this.LIZ);
            sb.append(", BSSID=");
            sb.append(this.LIZIZ);
            sb.append(", secure=");
            sb.append(this.LIZJ);
            sb.append(", signalStrength=");
            sb.append(this.LIZLLL);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBSSID() {
            return this.LIZIZ;
        }

        public final String getSSID() {
            return this.LIZ;
        }

        public final boolean getSecure() {
            return this.LIZJ;
        }

        public final int getSignalStrength() {
            return this.LIZLLL;
        }

        public final boolean isValid() {
            String str = this.LIZ;
            if (str == null || this.LIZIZ == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "unknown ssid", false, 2, (Object) null)) {
                return false;
            }
            return true;
        }

        public WifiInfo(String str, String str2, boolean z, int i) {
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = z;
            this.LIZLLL = i;
        }
    }
}
