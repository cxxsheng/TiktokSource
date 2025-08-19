package com.loc;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public final class fd {
    public TelephonyManager b;
    public SignalStrength d;
    public Context h;
    public boolean i;
    public boolean j;

    /* renamed from: m, reason: collision with root package name */
    public fb f8249m;
    public TelephonyManager.CellInfoCallback q;
    public eu x;
    public ArrayList<fc> a = new ArrayList<>();
    public String k = null;
    public ArrayList<fc> l = new ArrayList<>();
    public long n = 0;
    public PhoneStateListener c = null;
    public boolean o = false;
    public Object p = new Object();
    public boolean r = false;
    public boolean e = false;
    public StringBuilder f = null;
    public String s = null;

    /* renamed from: t, reason: collision with root package name */
    public String f8250t = null;
    public String g = null;
    public volatile boolean u = true;
    public volatile boolean v = true;
    public volatile boolean w = false;

    public class a extends TelephonyManager.CellInfoCallback {
        public AsyncContext _async_context;

        public a() {
        }

        public final void com_loc_fd$a_fork_by_transmit_onCellInfo(List<CellInfo> list) {
            try {
                fx.a();
                StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
                sb.append(fd.this.v);
                sb.append(" isStartLocation:");
                sb.append(fd.this.u);
                fx.a();
                if ((fd.this.v || fd.this.u) && gd.b() - fd.this.n >= 500) {
                    fd.d(fd.this);
                    fd.this.a(fd.this.v());
                    fd.this.a(list);
                    fd.this.n = gd.b();
                }
            } catch (SecurityException e) {
                fd.this.g = e.getMessage();
            } catch (Throwable th) {
                fv.a(th, "Cgi", "cellInfo");
            }
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public final void onCellInfo(List<CellInfo> list) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_loc_fd$a_fork_by_transmit_onCellInfo(list);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    }

    public class b extends PhoneStateListener {
        public b() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List<CellInfo> list) {
            Object[] objArr = {list};
            if (!(HeliosOptimize.shouldSkip(100912, this, objArr) | HeliosOptimize.shouldSkip(100912, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;)V");
                extraInfo.setHashTokenValue(346087972);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100912, "com/loc/fd$b", "onCellInfoChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            try {
                fx.a();
                StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
                sb.append(fd.this.v);
                sb.append(" isStartLocation:");
                sb.append(fd.this.u);
                fx.a();
                if (fd.this.v || fd.this.u) {
                    if (fd.this.x != null) {
                        fd.this.x.c();
                    }
                    if (gd.b() - fd.this.n < 500) {
                        return;
                    }
                    fd.this.a(fd.this.v());
                    fd.this.a(list);
                    fd.this.n = gd.b();
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation) {
            Object[] objArr = {cellLocation};
            if (!(HeliosOptimize.shouldSkip(100911, this, objArr) | HeliosOptimize.shouldSkip(100911, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/CellLocation;)V");
                extraInfo.setHashTokenValue(2024437549);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100911, "com/loc/fd$b", "onCellLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            fx.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(fd.this.v);
            sb.append(" isStartLocation:");
            sb.append(fd.this.u);
            fx.a();
            if ((fd.this.v || fd.this.u) && gd.b() - fd.this.n >= 500) {
                try {
                    fd.this.a(cellLocation);
                    fd.this.a(fd.this.w());
                    fd.this.n = gd.b();
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i) {
            super.onDataConnectionStateChanged(i);
            fx.a();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            Object[] objArr = {serviceState};
            if (!(HeliosOptimize.shouldSkip(100923, this, objArr) | HeliosOptimize.shouldSkip(100923, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/ServiceState;)V");
                extraInfo.setHashTokenValue(82267683);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100923, "com/loc/fd$b", "onServiceStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            try {
                fx.a();
                StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
                sb.append(fd.this.v);
                sb.append(" isStartLocation:");
                sb.append(fd.this.u);
                fx.a();
                if (fd.this.v || fd.this.u) {
                    int state = serviceState.getState();
                    if (state == 0) {
                        fd.this.a(false, false);
                    } else if (state == 1) {
                        fd.this.j();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int i) {
            super.onSignalStrengthChanged(i);
            fx.a();
        }

        @Override // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            fx.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(fd.this.v);
            sb.append(" isStartLocation:");
            sb.append(fd.this.u);
            fx.a();
            if (signalStrength == null) {
                return;
            }
            fd fdVar = fd.this;
            fdVar.d = signalStrength;
            if (fdVar.v || fd.this.u) {
                try {
                    if (fd.this.x != null) {
                        fd.this.x.c();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public fd(Context context, Handler handler) {
        this.b = null;
        this.f8249m = null;
        fx.a();
        this.h = context;
        if (this.b == null) {
            this.b = (TelephonyManager) gd.a(context, "phone");
        }
        o();
        fb fbVar = new fb(context, "cellAge", handler);
        this.f8249m = fbVar;
        fbVar.a();
    }

    public static fc a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        fc fcVar = new fc(i, z);
        fcVar.a = i2;
        fcVar.b = i3;
        fcVar.c = i4;
        fcVar.d = i5;
        fcVar.k = i6;
        return fcVar;
    }

    private fc a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] strArrA = gd.a(this.b);
                int i2 = 0;
                try {
                    i = Integer.parseInt(strArrA[0]);
                    try {
                        i2 = Integer.parseInt(strArrA[1]);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i = 0;
                }
                fc fcVarA = a(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                fcVarA.h = cellIdentity2.getSystemId();
                fcVarA.i = cellIdentity2.getNetworkId();
                fcVarA.j = cellIdentity2.getBasestationId();
                fcVarA.f = cellIdentity2.getLatitude();
                fcVarA.g = cellIdentity2.getLongitude();
                fcVarA.s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return fcVarA;
            }
        }
        return null;
    }

    public static fc a(CellInfoGsm cellInfoGsm, boolean z) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        fc fcVarA = a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        fcVarA.o = cellInfoGsm.getCellIdentity().getBsic();
        fcVarA.p = cellInfoGsm.getCellIdentity().getArfcn();
        fcVarA.q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        fcVarA.s = cellInfoGsm.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    public static fc a(CellInfoLte cellInfoLte, boolean z) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        fc fcVarA = a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), m732com_loc_fd_115354455_android_telephony_CellIdentityLte_getTac(cellIdentity), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        fcVarA.o = cellIdentity.getPci();
        if (Build.VERSION.SDK_INT >= 24) {
            fcVarA.p = cellIdentity.getEarfcn();
        }
        fcVarA.q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        fcVarA.s = cellInfoLte.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.loc.fc a(android.telephony.CellInfoNr r12, boolean r13) {
        /*
            if (r12 == 0) goto L8d
            android.telephony.CellIdentity r0 = r12.getCellIdentity()
            if (r0 == 0) goto L8d
            android.telephony.CellIdentity r3 = r12.getCellIdentity()
            android.telephony.CellIdentityNr r3 = (android.telephony.CellIdentityNr) r3
            int r4 = r3.getTac()
            r0 = 2147483647(0x7fffffff, float:NaN)
            r8 = 0
            if (r4 != r0) goto L2f
            java.lang.String r1 = "HUAWEI"
            java.lang.String r0 = android.os.Build.MANUFACTURER
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r1 = "getHwTac"
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L2b
            int r4 = com.loc.fz.b(r3, r1, r0)     // Catch: java.lang.Throwable -> L2b
            goto L2f
        L2b:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L2f:
            long r0 = r3.getNci()
            java.lang.String r2 = r3.getMccString()     // Catch: java.lang.Throwable -> L46
            int r7 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = r3.getMncString()     // Catch: java.lang.Throwable -> L44
            int r8 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L44
            goto L4b
        L44:
            r2 = move-exception
            goto L48
        L46:
            r2 = move-exception
            r7 = 0
        L48:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L4b:
            android.telephony.CellSignalStrength r2 = r12.getCellSignalStrength()
            android.telephony.CellSignalStrengthNr r2 = (android.telephony.CellSignalStrengthNr) r2
            int r11 = r2.getSsRsrp()
            r5 = 5
            int r9 = r3.getTac()
            r10 = 0
            r6 = r13
            com.loc.fc r2 = a(r5, r6, r7, r8, r9, r10, r11)
            r2.e = r0
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r4 <= r1) goto L83
            r2.c = r0
        L6c:
            int r0 = r3.getPci()
            r2.o = r0
            int r0 = r3.getNrarfcn()
            r2.p = r0
            android.telephony.CellSignalStrength r0 = r12.getCellSignalStrength()
            int r0 = r0.getDbm()
            r2.s = r0
            return r2
        L83:
            if (r4 <= r0) goto L8a
            r2.c = r0
            r2.q = r4
            goto L6c
        L8a:
            r2.c = r4
            goto L6c
        L8d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.fd.a(android.telephony.CellInfoNr, boolean):com.loc.fc");
    }

    public static fc a(CellInfoWcdma cellInfoWcdma, boolean z) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        fc fcVarA = a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        fcVarA.o = cellIdentity.getPsc();
        fcVarA.p = cellInfoWcdma.getCellIdentity().getUarfcn();
        fcVarA.s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return fcVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(CellLocation cellLocation) {
        String[] strArrA = gd.a(this.b);
        this.a.clear();
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            fc fcVar = new fc(1, true);
            fcVar.a = gd.e(strArrA[0]);
            fcVar.b = gd.e(strArrA[1]);
            fcVar.c = com_loc_fd_1045203570_android_telephony_gsm_GsmCellLocation_getLac(gsmCellLocation);
            fcVar.d = com_loc_fd_1045203570_android_telephony_gsm_GsmCellLocation_getCid(gsmCellLocation);
            SignalStrength signalStrength = this.d;
            if (signalStrength != null) {
                int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                fcVar.s = gsmSignalStrength == 99 ? UserPublishActiveness.INVALID_VALUE : b(gsmSignalStrength);
            }
            fcVar.r = false;
            this.f8249m.a((fb) fcVar);
            this.a.add(fcVar);
            return;
        }
        if (cellLocation instanceof CdmaCellLocation) {
            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
            fc fcVar2 = new fc(2, true);
            fcVar2.a = Integer.parseInt(strArrA[0]);
            fcVar2.b = Integer.parseInt(strArrA[1]);
            fcVar2.f = com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getBaseStationLatitude(cdmaCellLocation);
            fcVar2.g = com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getBaseStationLongitude(cdmaCellLocation);
            fcVar2.h = com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getSystemId(cdmaCellLocation);
            fcVar2.i = com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getNetworkId(cdmaCellLocation);
            fcVar2.j = com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getBaseStationId(cdmaCellLocation);
            SignalStrength signalStrength2 = this.d;
            if (signalStrength2 != null) {
                fcVar2.s = signalStrength2.getCdmaDbm();
            }
            fcVar2.r = false;
            this.f8249m.a((fb) fcVar2);
            this.a.add(fcVar2);
        }
    }

    public static boolean a(int i) {
        return i > 0 && i <= 15;
    }

    public static int b(int i) {
        return (i * 2) - 113;
    }

    private void b(boolean z, boolean z2) {
        if (!this.e && this.b != null && Build.VERSION.SDK_INT >= 29 && this.h.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.q == null) {
                this.q = new a();
            }
            try {
                DeviceInfoProxy.requestCellInfoUpdate(this.b, ct.a().b(), this.q, TokenCert.with("bpea-auto_create_com_loc_fd_b_android_telephony_TelephonyManager_requestCellInfoUpdate"));
            } catch (Throwable th) {
                fv.a(th, "Cgi", "refreshCgi");
            }
            if (z2 || z) {
                for (int i = 0; !this.r && i < 20; i++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.j = false;
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.k = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.j = true;
            }
        }
        this.n = gd.b();
    }

    /* renamed from: com_loc_fd_-115354455_android_telephony_CellIdentityLte_getTac, reason: not valid java name */
    public static int m732com_loc_fd_115354455_android_telephony_CellIdentityLte_getTac(CellIdentityLte cellIdentityLte) {
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte)) {
            return cellIdentityLte.getTac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte, objArr)) {
            return cellIdentityLte.getTac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-115354455);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int tac = cellIdentityLte.getTac();
        heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, Integer.valueOf(tac), extraInfo, true);
        return tac;
    }

    public static int com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getBaseStationId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100901, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100901, "android/telephony/cdma/CdmaCellLocation", "getBaseStationId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getBaseStationId();
    }

    public static int com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getBaseStationLatitude(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100902, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationLatitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100902, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationLatitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int baseStationLatitude = cdmaCellLocation.getBaseStationLatitude();
        heliosApiHook.postInvoke(100902, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLatitude", cdmaCellLocation, objArr, Integer.valueOf(baseStationLatitude), extraInfo, true);
        return baseStationLatitude;
    }

    public static int com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getBaseStationLongitude(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100903, cdmaCellLocation)) {
            return cdmaCellLocation.getBaseStationLongitude();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100903, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getBaseStationLongitude();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int baseStationLongitude = cdmaCellLocation.getBaseStationLongitude();
        heliosApiHook.postInvoke(100903, "android/telephony/cdma/CdmaCellLocation", "getBaseStationLongitude", cdmaCellLocation, objArr, Integer.valueOf(baseStationLongitude), extraInfo, true);
        return baseStationLongitude;
    }

    public static int com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getNetworkId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation)) {
            return cdmaCellLocation.getNetworkId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100905, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getNetworkId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100905, "android/telephony/cdma/CdmaCellLocation", "getNetworkId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getNetworkId();
    }

    public static int com_loc_fd_1045203570_android_telephony_cdma_CdmaCellLocation_getSystemId(CdmaCellLocation cdmaCellLocation) {
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation)) {
            return cdmaCellLocation.getSystemId();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100904, cdmaCellLocation, objArr)) {
            return cdmaCellLocation.getSystemId();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100904, "android/telephony/cdma/CdmaCellLocation", "getSystemId", cdmaCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : cdmaCellLocation.getSystemId();
    }

    public static int com_loc_fd_1045203570_android_telephony_gsm_GsmCellLocation_getCid(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation)) {
            return gsmCellLocation.getCid();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation, objArr)) {
            return gsmCellLocation.getCid();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100906, "android/telephony/gsm/GsmCellLocation", "getCid", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getCid();
    }

    public static int com_loc_fd_1045203570_android_telephony_gsm_GsmCellLocation_getLac(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation)) {
            return gsmCellLocation.getLac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation, objArr)) {
            return gsmCellLocation.getLac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1045203570);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100907, "android/telephony/gsm/GsmCellLocation", "getLac", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getLac();
    }

    public static int com_loc_fd_1909312018_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1909312018));
        extraInfo.setHashTokenValue(1909312018);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static int com_loc_fd_1909312032_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1909312032));
        extraInfo.setHashTokenValue(1909312032);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static int com_loc_fd_458452174_android_telephony_CellIdentityLte_getTac(CellIdentityLte cellIdentityLte) {
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte)) {
            return cellIdentityLte.getTac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte, objArr)) {
            return cellIdentityLte.getTac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(458452174);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int tac = cellIdentityLte.getTac();
        heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, Integer.valueOf(tac), extraInfo, true);
        return tac;
    }

    public static /* synthetic */ boolean d(fd fdVar) {
        fdVar.r = true;
        return true;
    }

    private void o() {
        if (this.b == null) {
            return;
        }
        p();
    }

    private void p() {
        try {
            if (this.c == null) {
                this.c = new b();
            }
            int i = Build.VERSION.SDK_INT;
            int i2 = 336;
            if (i < 31) {
                fx.b();
            } else if (com_loc_fd_1909312032_android_content_Context_checkSelfPermission(this.h, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                this.f8250t = "hasFineLocPerm";
                fx.b();
            } else {
                this.f8250t = "hasNoFineLocPerm";
                fx.b();
                i2 = 320;
            }
            if (i >= 31) {
                boolean z = com_loc_fd_1909312032_android_content_Context_checkSelfPermission(this.h, "android.permission.READ_PHONE_STATE") == 0;
                boolean z2 = com_loc_fd_1909312032_android_content_Context_checkSelfPermission(this.h, "android.permission.ACCESS_FINE_LOCATION") == 0;
                if (z && z2) {
                    i2 |= 1024;
                }
                fx.b();
                this.s = z ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                this.f8250t = z2 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                fx.b();
            } else {
                fx.b();
                i2 |= 1024;
            }
            PhoneStateListener phoneStateListener = this.c;
            if (phoneStateListener != null) {
                DeviceInfoProxy.listen(this.b, phoneStateListener, i2, TokenCert.with("bpea-auto_create_com_loc_fd_p_android_telephony_TelephonyManager_listen"));
                this.w = true;
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private int q() {
        fc fcVarE = e();
        if (fcVarE != null) {
            return fcVarE.l;
        }
        return 0;
    }

    private CellLocation r() {
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = DeviceInfoProxy.getCellLocation(telephonyManager, TokenCert.with("bpea-auto_create_com_loc_fd_r_android_telephony_TelephonyManager_getCellLocation"));
                fx.a();
                this.g = null;
                return cellLocation;
            } catch (SecurityException e) {
                this.g = e.getMessage();
                return null;
            } catch (Throwable th) {
                this.g = null;
                fv.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private List<CellInfo> s() {
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager == null) {
            return null;
        }
        List<CellInfo> allCellInfo = DeviceInfoProxy.getAllCellInfo(telephonyManager, TokenCert.with("bpea-auto_create_com_loc_fd_s_android_telephony_TelephonyManager_getAllCellInfo"));
        fx.a();
        return allCellInfo;
    }

    private boolean t() {
        return !this.e && gd.b() - this.n >= 45000;
    }

    private void u() {
        PhoneStateListener phoneStateListener;
        TelephonyManager telephonyManager = this.b;
        if (telephonyManager != null && (phoneStateListener = this.c) != null) {
            try {
                DeviceInfoProxy.listen(telephonyManager, phoneStateListener, 0, TokenCert.with("bpea-auto_create_com_loc_fd_u_android_telephony_TelephonyManager_listen"));
                this.w = false;
            } catch (Throwable th) {
                fv.a(th, "CgiManager", "destroy");
            }
        }
        this.c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CellLocation v() {
        if (this.b == null) {
            return null;
        }
        return r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CellInfo> w() {
        List<CellInfo> listS;
        try {
            if (gd.c() < 18 || this.b == null) {
                return null;
            }
            try {
                listS = s();
                try {
                    this.g = null;
                    return listS;
                } catch (SecurityException e) {
                    e = e;
                    this.g = e.getMessage();
                    return listS;
                }
            } catch (SecurityException e2) {
                e = e2;
                listS = null;
            }
        } catch (Throwable th) {
            fv.a(th, "Cgi", "getNewCells");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<eb> a() {
        ec ecVar;
        ArrayList arrayList = new ArrayList();
        List<CellInfo> listS = s();
        if (listS != null) {
            for (CellInfo cellInfo : listS) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    ec ecVar2 = new ec(cellInfo.isRegistered(), true);
                    ecVar2.f8234m = cellIdentity.getLatitude();
                    ecVar2.n = cellIdentity.getLongitude();
                    ecVar2.j = cellIdentity.getSystemId();
                    ecVar2.k = cellIdentity.getNetworkId();
                    ecVar2.l = cellIdentity.getBasestationId();
                    ecVar2.d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    ecVar2.c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    ecVar = ecVar2;
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    ed edVar = new ed(cellInfo.isRegistered(), true);
                    edVar.a = String.valueOf(cellIdentity2.getMcc());
                    edVar.b = String.valueOf(cellIdentity2.getMnc());
                    edVar.j = cellIdentity2.getLac();
                    edVar.k = cellIdentity2.getCid();
                    edVar.c = cellInfoGsm.getCellSignalStrength().getDbm();
                    edVar.d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    if (Build.VERSION.SDK_INT >= 24) {
                        edVar.f8235m = cellIdentity2.getArfcn();
                        edVar.n = cellIdentity2.getBsic();
                    }
                    arrayList.add(edVar);
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    ee eeVar = new ee(cellInfo.isRegistered());
                    eeVar.a = String.valueOf(cellIdentity3.getMcc());
                    eeVar.b = String.valueOf(cellIdentity3.getMnc());
                    eeVar.l = cellIdentity3.getPci();
                    eeVar.d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    eeVar.k = cellIdentity3.getCi();
                    eeVar.j = com_loc_fd_458452174_android_telephony_CellIdentityLte_getTac(cellIdentity3);
                    eeVar.n = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                    eeVar.c = cellInfoLte.getCellSignalStrength().getDbm();
                    ecVar = eeVar;
                    if (Build.VERSION.SDK_INT >= 24) {
                        eeVar.f8236m = cellIdentity3.getEarfcn();
                        ecVar = eeVar;
                    }
                } else {
                    int i = Build.VERSION.SDK_INT;
                    if (cellInfo instanceof CellInfoWcdma) {
                        CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                        CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                        ef efVar = new ef(cellInfo.isRegistered(), true);
                        efVar.a = String.valueOf(cellIdentity4.getMcc());
                        efVar.b = String.valueOf(cellIdentity4.getMnc());
                        efVar.j = cellIdentity4.getLac();
                        efVar.k = cellIdentity4.getCid();
                        efVar.l = cellIdentity4.getPsc();
                        efVar.d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                        efVar.c = cellInfoWcdma.getCellSignalStrength().getDbm();
                        if (i >= 24) {
                            efVar.f8237m = cellIdentity4.getUarfcn();
                        }
                        arrayList.add(efVar);
                    }
                }
                arrayList.add(ecVar);
            }
        }
        return arrayList;
    }

    public final void a(eu euVar) {
        this.x = euVar;
    }

    public final synchronized void a(List<CellInfo> list) {
        fc fcVarA;
        ArrayList<fc> arrayList = this.l;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            CellInfo cellInfo = list.get(i);
            if (cellInfo != null) {
                boolean zIsRegistered = cellInfo.isRegistered();
                if (cellInfo instanceof CellInfoCdma) {
                    fcVarA = a((CellInfoCdma) cellInfo, zIsRegistered);
                } else if (cellInfo instanceof CellInfoGsm) {
                    fcVarA = a((CellInfoGsm) cellInfo, zIsRegistered);
                } else if (cellInfo instanceof CellInfoWcdma) {
                    fcVarA = a((CellInfoWcdma) cellInfo, zIsRegistered);
                } else if (cellInfo instanceof CellInfoLte) {
                    fcVarA = a((CellInfoLte) cellInfo, zIsRegistered);
                } else if (Build.VERSION.SDK_INT >= 29 && (cellInfo instanceof CellInfoNr)) {
                    fcVarA = a((CellInfoNr) cellInfo, zIsRegistered);
                }
                if (fcVarA != null) {
                    this.f8249m.a((fb) fcVarA);
                    fcVarA.f8247m = (short) Math.min(EnvExperiment.INTERVAL_MASK, this.f8249m.e((fb) fcVarA));
                    fcVarA.r = true;
                    this.l.add(fcVarA);
                }
            }
        }
        this.i = false;
        ArrayList<fc> arrayList2 = this.l;
        if (arrayList2 != null && arrayList2.size() > 0) {
            this.i = true;
        }
    }

    public final void a(boolean z) {
        this.f8249m.a(z);
        this.n = 0L;
        synchronized (this.p) {
            this.o = true;
        }
        u();
        this.d = null;
        this.b = null;
    }

    public final void a(boolean z, boolean z2) {
        try {
            this.e = gd.a(this.h);
            if (t()) {
                b(z, z2);
                a(v());
                a(w());
            }
            if (this.e) {
                j();
            }
        } catch (SecurityException e) {
            this.g = e.getMessage();
        } catch (Throwable th) {
            fv.a(th, "CgiManager", "refresh");
        }
    }

    public final void b() {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                String str = com_loc_fd_1909312018_android_content_Context_checkSelfPermission(this.h, "android.permission.ACCESS_FINE_LOCATION") == 0 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                String str2 = com_loc_fd_1909312018_android_content_Context_checkSelfPermission(this.h, "android.permission.READ_PHONE_STATE") == 0 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                boolean z = (TextUtils.isEmpty(this.f8250t) || this.f8250t.equals(str)) ? false : true;
                if ((TextUtils.isEmpty(this.s) || this.s.equals(str2)) && !z) {
                    return;
                }
                fx.b();
                p();
            }
        } catch (Throwable unused) {
            fx.b();
        }
    }

    public final void b(boolean z) {
        this.u = z;
        if (this.v) {
            return;
        }
        if (z) {
            if (this.w) {
                return;
            }
            p();
        } else if (this.w) {
            u();
        }
    }

    public final synchronized ArrayList<fc> c() {
        ArrayList<fc> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<fc> arrayList2 = this.a;
        if (arrayList2 != null) {
            Iterator<fc> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    public final void c(boolean z) {
        this.v = z;
    }

    public final synchronized ArrayList<fc> d() {
        ArrayList<fc> arrayList;
        arrayList = new ArrayList<>();
        ArrayList<fc> arrayList2 = this.l;
        if (arrayList2 != null) {
            Iterator<fc> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        return arrayList;
    }

    public final synchronized fc e() {
        if (this.e) {
            return null;
        }
        ArrayList<fc> arrayList = this.a;
        if (arrayList.size() <= 0) {
            return null;
        }
        return arrayList.get(0).clone();
    }

    public final synchronized fc f() {
        if (this.e) {
            return null;
        }
        ArrayList<fc> arrayList = this.l;
        if (arrayList.size() <= 0) {
            return null;
        }
        Iterator<fc> it = arrayList.iterator();
        while (it.hasNext()) {
            fc next = it.next();
            if (next.n) {
                return next.clone();
            }
        }
        return arrayList.get(0).clone();
    }

    public final int g() {
        return q() | (this.i ? 4 : 0) | (this.j ? 8 : 0);
    }

    public final int h() {
        return q() & 3;
    }

    public final TelephonyManager i() {
        return this.b;
    }

    public final synchronized void j() {
        this.g = null;
        this.a.clear();
        this.l.clear();
        this.i = false;
        this.j = false;
    }

    public final String k() {
        return this.g;
    }

    public final String l() {
        return this.k;
    }

    public final synchronized String m() {
        if (this.e) {
            j();
        }
        StringBuilder sb = this.f;
        if (sb == null) {
            this.f = new StringBuilder();
        } else {
            sb.delete(0, sb.length());
        }
        if (h() == 1) {
            for (int i = 1; i < this.a.size(); i++) {
                StringBuilder sb2 = this.f;
                sb2.append("#");
                sb2.append(this.a.get(i).b);
                StringBuilder sb3 = this.f;
                sb3.append("|");
                sb3.append(this.a.get(i).c);
                StringBuilder sb4 = this.f;
                sb4.append("|");
                sb4.append(this.a.get(i).d);
            }
        }
        for (int i2 = 1; i2 < this.l.size(); i2++) {
            fc fcVar = this.l.get(i2);
            int i3 = fcVar.l;
            if (i3 == 1 || i3 == 3 || i3 == 4 || i3 == 5) {
                StringBuilder sb5 = this.f;
                sb5.append("#");
                sb5.append(fcVar.l);
                StringBuilder sb6 = this.f;
                sb6.append("|");
                sb6.append(fcVar.a);
                StringBuilder sb7 = this.f;
                sb7.append("|");
                sb7.append(fcVar.b);
                StringBuilder sb8 = this.f;
                sb8.append("|");
                sb8.append(fcVar.c);
                StringBuilder sb9 = this.f;
                sb9.append("|");
                sb9.append(fcVar.a());
            } else if (i3 == 2) {
                StringBuilder sb10 = this.f;
                sb10.append("#");
                sb10.append(fcVar.l);
                StringBuilder sb11 = this.f;
                sb11.append("|");
                sb11.append(fcVar.a);
                StringBuilder sb12 = this.f;
                sb12.append("|");
                sb12.append(fcVar.h);
                StringBuilder sb13 = this.f;
                sb13.append("|");
                sb13.append(fcVar.i);
                StringBuilder sb14 = this.f;
                sb14.append("|");
                sb14.append(fcVar.j);
            }
        }
        if (this.f.length() > 0) {
            this.f.deleteCharAt(0);
        }
        return this.f.toString();
    }

    public final boolean n() {
        try {
            TelephonyManager telephonyManager = this.b;
            if (telephonyManager != null) {
                if (!TextUtils.isEmpty(DeviceInfoProxy.getSimOperator(telephonyManager, TokenCert.with("bpea-auto_create_com_loc_fd_n_android_telephony_TelephonyManager_getSimOperator")))) {
                    return true;
                }
                if (!TextUtils.isEmpty(DeviceInfoProxy.getSimCountryIso(this.b, TokenCert.with("bpea-auto_create_com_loc_fd_n_android_telephony_TelephonyManager_getSimCountryIso")))) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            int iA = gd.a(gd.c(this.h));
            return iA == 0 || iA == 4 || iA == 2 || iA == 5 || iA == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }
}
