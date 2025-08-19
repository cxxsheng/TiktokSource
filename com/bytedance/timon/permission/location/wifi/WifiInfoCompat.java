package com.bytedance.timon.permission.location.wifi;

import X.C0WGJ;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.timonbase.TMEnv;

/* loaded from: classes41.dex */
public final class WifiInfoCompat extends WifiInfo {
    public static WifiInfo LIZIZ() {
        String str = C0WGJ.LIZ;
        WifiInfo wifiInfoLIZ = C0WGJ.LIZ(TMEnv.LJ);
        if (wifiInfoLIZ == null) {
            return new DefaultWifiInfo();
        }
        return wifiInfoLIZ;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getFrequency() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getFrequency();
        }
        return -1;
    }

    @Override // android.net.wifi.WifiInfo
    public final boolean getHiddenSSID() {
        return LIZIZ().getHiddenSSID();
    }

    @Override // android.net.wifi.WifiInfo
    public final int getLinkSpeed() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getLinkSpeed();
        }
        return -1;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getMaxSupportedRxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getMaxSupportedRxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getMaxSupportedTxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getMaxSupportedTxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getNetworkId() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getNetworkId();
        }
        return -1;
    }

    @Override // android.net.wifi.WifiInfo
    public final String getPasspointFqdn() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getPasspointFqdn();
        }
        return null;
    }

    @Override // android.net.wifi.WifiInfo
    public final String getPasspointProviderFriendlyName() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getPasspointProviderFriendlyName();
        }
        return null;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getRssi() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getRssi();
        }
        return -127;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getRxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getRxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getSubscriptionId() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getSubscriptionId();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final SupplicantState getSupplicantState() {
        SupplicantState supplicantState;
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null && (supplicantState = wifiInfoLIZ.getSupplicantState()) != null) {
            return supplicantState;
        }
        return SupplicantState.UNINITIALIZED;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getTxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getTxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getWifiStandard() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getWifiStandard();
        }
        return 0;
    }

    public static WifiInfo LIZ() {
        Object systemService;
        TransportInfo transportInfo;
        NetworkCapabilities networkCapabilities;
        Context applicationContext;
        String str = C0WGJ.LIZ;
        Application application = TMEnv.LJ;
        TransportInfo transportInfo2 = null;
        if (application != null && (applicationContext = application.getApplicationContext()) != null) {
            systemService = applicationContext.getSystemService("connectivity");
        } else {
            systemService = null;
        }
        if (!(systemService instanceof ConnectivityManager)) {
            systemService = null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager))) != null) {
            transportInfo = networkCapabilities.getTransportInfo();
        } else {
            transportInfo = null;
        }
        if (transportInfo instanceof WifiInfo) {
            transportInfo2 = transportInfo;
        }
        return (WifiInfo) transportInfo2;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getIpAddress() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ == null) {
            return 0;
        }
        if (!HeliosOptimize.shouldSkip(102304, wifiInfoLIZ)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102304, wifiInfoLIZ, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()I");
                extraInfo.setHashTokenValue(552566266);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102304, "android/net/wifi/WifiInfo", "getIpAddress", wifiInfoLIZ, objArr, "int", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102304, "android/net/wifi/WifiInfo", "getIpAddress", wifiInfoLIZ, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                }
                int ipAddress = wifiInfoLIZ.getIpAddress();
                heliosApiHook.postInvoke(102304, "android/net/wifi/WifiInfo", "getIpAddress", wifiInfoLIZ, objArr, Integer.valueOf(ipAddress), extraInfo, true);
                return ipAddress;
            }
        }
        return wifiInfoLIZ.getIpAddress();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getMacAddress() {
        /*
            r11 = this;
            android.net.wifi.WifiInfo r6 = LIZ()
            if (r6 == 0) goto L66
            r2 = 101700(0x18d44, float:1.42512E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L61
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L61
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = -1639733791(0xffffffff9e43a5e1, float:-1.0357517E-20)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 101700(0x18d44, float:1.42512E-40)
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getMacAddress"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L54
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getMacAddress"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L51:
            if (r8 == 0) goto L66
            return r8
        L54:
            java.lang.String r8 = r6.getMacAddress()
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getMacAddress"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L51
        L61:
            java.lang.String r8 = r6.getMacAddress()
            goto L51
        L66:
            java.lang.String r8 = "02:00:00:00:00:00"
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoCompat.getMacAddress():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getBSSID() {
        /*
            r13 = this;
            android.app.Application r8 = com.bytedance.timonbase.TMEnv.LJ
            r1 = -1475033235(0xffffffffa814c76d, float:-8.258894E-15)
            r12 = 0
            if (r8 == 0) goto L6f
            r2 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            java.lang.String r3 = "android.permission.ACCESS_FINE_LOCATION"
            if (r0 != 0) goto L6a
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r12] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto L6a
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r11.<init>(r12, r0)
            java.lang.String r2 = "auto_cert_"
            java.lang.String r0 = java.lang.String.valueOf(r1)
            java.lang.String r0 = r2.concat(r0)
            r11.proxyCallerToken = r0
            r11.setHashTokenValue(r1)
            r11.psm = r12
            r5 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r6 = "android/app/Application"
            java.lang.String r7 = "checkSelfPermission"
            java.lang.String r10 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r2.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L58:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 != 0) goto L61
        L5e:
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L61:
            int r0 = r0.intValue()
            java.lang.String r3 = "02:00:00:00:00:00"
            if (r0 == 0) goto L71
            return r3
        L6a:
            int r0 = r8.checkSelfPermission(r3)
            goto L58
        L6f:
            r0 = 0
            goto L5e
        L71:
            java.lang.String r10 = X.C1249200iVH.LIZLLL
            if (r10 != 0) goto Lc7
            android.net.wifi.WifiInfo r8 = LIZIZ()
            r2 = 101100(0x18aec, float:1.41671E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            if (r0 != 0) goto Ld5
            java.lang.Object[] r9 = new java.lang.Object[r12]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto Ld5
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r11.<init>(r12, r0)
            r11.setHashTokenValue(r1)
            r11.psm = r12
            r5 = 101100(0x18aec, float:1.41671E-40)
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getBSSID"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto Lc8
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getBSSID"
            java.lang.Object r10 = r1.getReturnValue()
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r1.getReturnValue()
            java.lang.String r10 = (java.lang.String) r10
        Lbf:
            boolean r0 = X.C1249200iVH.LIZ
            if (r0 == 0) goto Lc5
            X.C1249200iVH.LIZLLL = r10
        Lc5:
            if (r10 == 0) goto Lda
        Lc7:
            return r10
        Lc8:
            java.lang.String r10 = r8.getBSSID()
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getBSSID"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto Lbf
        Ld5:
            java.lang.String r10 = r8.getBSSID()
            goto Lbf
        Lda:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoCompat.getBSSID():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getSSID() {
        /*
            r13 = this;
            android.app.Application r8 = com.bytedance.timonbase.TMEnv.LJ
            r1 = 795874839(0x2f701617, float:2.1835721E-10)
            r12 = 0
            if (r8 == 0) goto L6f
            r2 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            java.lang.String r3 = "android.permission.ACCESS_FINE_LOCATION"
            if (r0 != 0) goto L6a
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r12] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto L6a
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r11.<init>(r12, r0)
            java.lang.String r2 = "auto_cert_"
            java.lang.String r0 = java.lang.String.valueOf(r1)
            java.lang.String r0 = r2.concat(r0)
            r11.proxyCallerToken = r0
            r11.setHashTokenValue(r1)
            r11.psm = r12
            r5 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r6 = "android/app/Application"
            java.lang.String r7 = "checkSelfPermission"
            java.lang.String r10 = "int"
            com.bytedance.helios.statichook.api.Result r2 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r2.isIntercept()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r2.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L58:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 != 0) goto L61
        L5e:
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L61:
            int r0 = r0.intValue()
            java.lang.String r3 = "<unknown ssid>"
            if (r0 == 0) goto L71
            return r3
        L6a:
            int r0 = r8.checkSelfPermission(r3)
            goto L58
        L6f:
            r0 = 0
            goto L5e
        L71:
            java.lang.String r10 = X.C1249200iVH.LIZJ
            if (r10 != 0) goto Lc7
            android.net.wifi.WifiInfo r8 = LIZIZ()
            r2 = 101000(0x18a88, float:1.41531E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            if (r0 != 0) goto Ld5
            java.lang.Object[] r9 = new java.lang.Object[r12]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto Ld5
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r11.<init>(r12, r0)
            r11.setHashTokenValue(r1)
            r11.psm = r12
            r5 = 101000(0x18a88, float:1.41531E-40)
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getSSID"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto Lc8
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getSSID"
            java.lang.Object r10 = r1.getReturnValue()
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r1.getReturnValue()
            java.lang.String r10 = (java.lang.String) r10
        Lbf:
            boolean r0 = X.C1249200iVH.LIZ
            if (r0 == 0) goto Lc5
            X.C1249200iVH.LIZJ = r10
        Lc5:
            if (r10 == 0) goto Lda
        Lc7:
            return r10
        Lc8:
            java.lang.String r10 = r8.getSSID()
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getSSID"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto Lbf
        Ld5:
            java.lang.String r10 = r8.getSSID()
            goto Lbf
        Lda:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoCompat.getSSID():java.lang.String");
    }
}
