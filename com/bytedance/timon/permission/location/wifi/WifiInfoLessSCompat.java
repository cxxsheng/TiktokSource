package com.bytedance.timon.permission.location.wifi;

import X.C0WGJ;
import X.C1249200iVH;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.os.Build;
import com.bytedance.timonbase.TMEnv;

/* loaded from: classes41.dex */
public final class WifiInfoLessSCompat extends WifiInfo {
    public static WifiInfo LIZ() {
        String str = C0WGJ.LIZ;
        return C0WGJ.LIZ(TMEnv.LJ);
    }

    @Override // android.net.wifi.WifiInfo
    public final boolean getHiddenSSID() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getHiddenSSID();
        }
        return false;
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
    public final int getNetworkId() {
        WifiInfo wifiInfoLIZ = LIZ();
        if (wifiInfoLIZ != null) {
            return wifiInfoLIZ.getNetworkId();
        }
        return -1;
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
    public final int getMaxSupportedRxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 30 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getMaxSupportedRxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getMaxSupportedTxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 30 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getMaxSupportedTxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final String getPasspointFqdn() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 29 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getPasspointFqdn();
        }
        return null;
    }

    @Override // android.net.wifi.WifiInfo
    public final String getPasspointProviderFriendlyName() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 29 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getPasspointProviderFriendlyName();
        }
        return null;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getRxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 29 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getRxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getSubscriptionId() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 31 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getSubscriptionId();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getTxLinkSpeedMbps() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 29 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getTxLinkSpeedMbps();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getWifiStandard() {
        WifiInfo wifiInfoLIZ;
        if (Build.VERSION.SDK_INT >= 30 && (wifiInfoLIZ = LIZ()) != null) {
            return wifiInfoLIZ.getWifiStandard();
        }
        return 0;
    }

    @Override // android.net.wifi.WifiInfo
    public final int getFrequency() {
        Integer numValueOf = C1249200iVH.LJFF;
        if (numValueOf == null) {
            WifiInfo wifiInfoLIZ = LIZ();
            if (wifiInfoLIZ != null) {
                numValueOf = Integer.valueOf(wifiInfoLIZ.getFrequency());
            } else {
                numValueOf = null;
            }
            if (C1249200iVH.LIZ) {
                C1249200iVH.LJFF = numValueOf;
            }
            if (numValueOf == null) {
                return -1;
            }
        }
        return numValueOf.intValue();
    }

    @Override // android.net.wifi.WifiInfo
    public final int getRssi() {
        Integer numValueOf = C1249200iVH.LIZIZ;
        if (numValueOf == null) {
            WifiInfo wifiInfoLIZ = LIZ();
            if (wifiInfoLIZ != null) {
                numValueOf = Integer.valueOf(wifiInfoLIZ.getRssi());
            } else {
                numValueOf = null;
            }
            if (C1249200iVH.LIZ) {
                C1249200iVH.LIZIZ = numValueOf;
            }
            if (numValueOf == null) {
                return -127;
            }
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getMacAddress() {
        /*
            r11 = this;
            java.lang.String r8 = X.C1249200iVH.LJ
            if (r8 != 0) goto L5f
            android.net.wifi.WifiInfo r6 = LIZ()
            if (r6 == 0) goto L72
            r2 = 101700(0x18d44, float:1.42512E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6d
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6d
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = -220149239(0xfffffffff2e0ca09, float:-8.9048176E30)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 101700(0x18d44, float:1.42512E-40)
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getMacAddress"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L60
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getMacAddress"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L55:
            boolean r0 = X.C1249200iVH.LIZ
            if (r0 == 0) goto L5b
            X.C1249200iVH.LJ = r8
        L5b:
            if (r8 != 0) goto L5f
            java.lang.String r8 = "02:00:00:00:00:00"
        L5f:
            return r8
        L60:
            java.lang.String r8 = r6.getMacAddress()
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getMacAddress"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L55
        L6d:
            java.lang.String r8 = r6.getMacAddress()
            goto L55
        L72:
            r8 = 0
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoLessSCompat.getMacAddress():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getBSSID() {
        /*
            r13 = this;
            android.app.Application r1 = com.bytedance.timonbase.TMEnv.LJ
            if (r1 != 0) goto L7
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L7:
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r1, r0)
            java.lang.String r3 = "02:00:00:00:00:00"
            if (r0 == 0) goto L12
            return r3
        L12:
            java.lang.String r10 = X.C1249200iVH.LIZLLL
            if (r10 != 0) goto L6f
            android.net.wifi.WifiInfo r8 = LIZ()
            if (r8 == 0) goto L82
            r2 = 101100(0x18aec, float:1.41671E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            if (r0 != 0) goto L7d
            r1 = 0
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto L7d
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r11.<init>(r1, r0)
            r0 = -55448683(0xfffffffffcb1eb95, float:-7.390518E36)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101100(0x18aec, float:1.41671E-40)
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getBSSID"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L70
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getBSSID"
            java.lang.Object r10 = r1.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r1.getReturnValue()
            java.lang.String r10 = (java.lang.String) r10
        L67:
            boolean r0 = X.C1249200iVH.LIZ
            if (r0 == 0) goto L6d
            X.C1249200iVH.LIZLLL = r10
        L6d:
            if (r10 == 0) goto L84
        L6f:
            return r10
        L70:
            java.lang.String r10 = r8.getBSSID()
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getBSSID"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L67
        L7d:
            java.lang.String r10 = r8.getBSSID()
            goto L67
        L82:
            r10 = 0
            goto L67
        L84:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoLessSCompat.getBSSID():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getIpAddress() {
        /*
            r20 = this;
            java.lang.Integer r1 = X.C1249200iVH.LJI
            r10 = 0
            if (r1 != 0) goto L64
            android.net.wifi.WifiInfo r6 = LIZ()
            if (r6 == 0) goto L87
            r1 = 102304(0x18fa0, float:1.43358E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6)
            if (r0 != 0) goto L82
            java.lang.Object[] r7 = new java.lang.Object[r10]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6, r7)
            if (r0 != 0) goto L82
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()I"
            r9.<init>(r10, r0)
            r0 = 1972150818(0x758ca222, float:3.5654785E32)
            r9.setHashTokenValue(r0)
            r9.psm = r10
            r3 = 102304(0x18fa0, float:1.43358E-40)
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getIpAddress"
            java.lang.String r8 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L69
            java.lang.String r4 = "android/net/wifi/WifiInfo"
            java.lang.String r5 = "getIpAddress"
            java.lang.Object r8 = r1.getReturnValue()
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L58:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L5c:
            boolean r0 = X.C1249200iVH.LIZ
            if (r0 == 0) goto L62
            X.C1249200iVH.LJI = r1
        L62:
            if (r1 == 0) goto L68
        L64:
            int r10 = r1.intValue()
        L68:
            return r10
        L69:
            int r0 = r6.getIpAddress()
            java.lang.String r13 = "android/net/wifi/WifiInfo"
            java.lang.String r14 = "getIpAddress"
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
            r19 = 1
            r11 = r2
            r12 = r3
            r15 = r6
            r16 = r7
            r18 = r9
            r11.postInvoke(r12, r13, r14, r15, r16, r17, r18, r19)
            goto L58
        L82:
            int r0 = r6.getIpAddress()
            goto L58
        L87:
            r1 = 0
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoLessSCompat.getIpAddress():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    @Override // android.net.wifi.WifiInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getSSID() {
        /*
            r13 = this;
            android.app.Application r1 = com.bytedance.timonbase.TMEnv.LJ
            if (r1 != 0) goto L7
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L7:
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            int r0 = androidx.core.content.ContextCompat.checkSelfPermission(r1, r0)
            java.lang.String r3 = "<unknown ssid>"
            if (r0 == 0) goto L14
            boolean r0 = X.C1249200iVH.LIZ
            return r3
        L14:
            java.lang.String r10 = X.C1249200iVH.LIZJ
            if (r10 != 0) goto L71
            android.net.wifi.WifiInfo r8 = LIZ()
            if (r8 == 0) goto L84
            r2 = 101000(0x18a88, float:1.41531E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8)
            if (r0 != 0) goto L7f
            r1 = 0
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r8, r9)
            if (r0 != 0) goto L7f
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r11.<init>(r1, r0)
            r0 = -2079507905(0xffffffff840d3a3f, float:-1.6601216E-36)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101000(0x18a88, float:1.41531E-40)
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getSSID"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L72
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getSSID"
            java.lang.Object r10 = r1.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r1.getReturnValue()
            java.lang.String r10 = (java.lang.String) r10
        L69:
            boolean r0 = X.C1249200iVH.LIZ
            if (r0 == 0) goto L6f
            X.C1249200iVH.LIZJ = r10
        L6f:
            if (r10 == 0) goto L86
        L71:
            return r10
        L72:
            java.lang.String r10 = r8.getSSID()
            java.lang.String r6 = "android/net/wifi/WifiInfo"
            java.lang.String r7 = "getSSID"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L69
        L7f:
            java.lang.String r10 = r8.getSSID()
            goto L69
        L84:
            r10 = 0
            goto L69
        L86:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission.location.wifi.WifiInfoLessSCompat.getSSID():java.lang.String");
    }
}
