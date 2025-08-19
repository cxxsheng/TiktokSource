package com.bytedance.bdlocation.utils.cell;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityTdscdma;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.model.BaseStation;
import com.bytedance.bdlocation.network.model.BssInfo;
import com.bytedance.bdlocation.network.model.RefreshBaseStationInfo;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;

/* loaded from: classes41.dex */
public class BaseStationHelper {
    public Context mContext;
    public final TelephonyManager mTelephonyManager;

    public interface CellInfoFecher {
        List<CellInfo> fetchCellInfo();
    }

    public static int doCheckAndReturnBackup(int i, int i2) {
        return i == Integer.MAX_VALUE ? i2 : i;
    }

    public BaseStationHelper(Context context) {
        this.mContext = context;
        this.mTelephonyManager = (TelephonyManager) context.getSystemService("phone");
    }

    public static int[] getMccMncPair(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 3) {
            try {
                return new int[]{Integer.parseInt(str.substring(0, 3)), Integer.parseInt(str.substring(3))};
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.ce.BaseStationHelper", "getMccMncPair", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public BaseStation buildBaseState(Object obj, final List<CellInfo> list) {
        return buildBaseStation(obj, new CellInfoFecher() { // from class: com.bytedance.bdlocation.utils.cell.BaseStationHelper.2
            @Override // com.bytedance.bdlocation.utils.cell.BaseStationHelper.CellInfoFecher
            public List<CellInfo> fetchCellInfo() {
                return list;
            }
        });
    }

    public static int doCheckAndReturnBackup(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.ce.BaseStationHelper", "doCheckAndReturnBackup", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public BaseStation getCurrentStation(Object obj, boolean z) {
        int i;
        List<CellInfo> allCellInfo;
        BaseStation baseStation = new BaseStation();
        TelephonyManager telephonyManager = this.mTelephonyManager;
        if (telephonyManager != null) {
            int i2 = UserPublishActiveness.INVALID_VALUE;
            try {
                int[] mccMncPair = getMccMncPair(telephonyManager.getNetworkOperator());
                if (mccMncPair != null) {
                    i2 = mccMncPair[0];
                    try {
                        i = mccMncPair[1];
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.bdl.ut.ce.BaseStationHelper", "gcusta15", "java/lang/Exception", ProfileManager.VERSION);
                        i = UserPublishActiveness.INVALID_VALUE;
                        allCellInfo = CellInfoUtil.getAllCellInfo(this.mContext, this.mTelephonyManager, obj, false, z, null);
                        return allCellInfo == null ? null : null;
                    }
                } else {
                    i = UserPublishActiveness.INVALID_VALUE;
                }
            } catch (Exception e2) {
                e = e2;
                i2 = UserPublishActiveness.INVALID_VALUE;
            }
            allCellInfo = CellInfoUtil.getAllCellInfo(this.mContext, this.mTelephonyManager, obj, false, z, null);
            if (allCellInfo == null && !allCellInfo.isEmpty()) {
                for (CellInfo cellInfo : allCellInfo) {
                    if (cellInfo != null && cellInfo.isRegistered()) {
                        BssInfo bssInfo = new BssInfo();
                        baseStation.current = bssInfo;
                        addCellInfo(bssInfo, cellInfo, i2, i, obj);
                        return baseStation;
                    }
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[LOOP:0: B:20:0x0062->B:22:0x0068, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.bdlocation.network.model.BaseStation buildBaseStation(java.lang.Object r14, com.bytedance.bdlocation.utils.cell.BaseStationHelper.CellInfoFecher r15) {
        /*
            r13 = this;
            com.bytedance.bdlocation.network.model.BaseStation r4 = new com.bytedance.bdlocation.network.model.BaseStation
            r4.<init>()
            r7 = r13
            android.telephony.TelephonyManager r0 = r7.mTelephonyManager
            if (r0 == 0) goto La1
            r5 = 0
            r10 = 2147483647(0x7fffffff, float:NaN)
            java.lang.String r0 = r0.getNetworkOperator()     // Catch: java.lang.Exception -> L20
            int[] r1 = getMccMncPair(r0)     // Catch: java.lang.Exception -> L20
            if (r1 == 0) goto L33
            r10 = r1[r5]     // Catch: java.lang.Exception -> L20
            r0 = 1
            r11 = r1[r0]     // Catch: java.lang.Exception -> L1e
            goto L36
        L1e:
            r6 = move-exception
            goto L24
        L20:
            r6 = move-exception
            r10 = 2147483647(0x7fffffff, float:NaN)
        L24:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.bdl.ut.ce.BaseStationHelper"
            java.lang.String r0 = "buildBaseStation"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r3, r2)
            r11 = 2147483647(0x7fffffff, float:NaN)
            goto L36
        L33:
            r11 = 2147483647(0x7fffffff, float:NaN)
        L36:
            com.bytedance.bdlocation.network.model.BssInfo r0 = new com.bytedance.bdlocation.network.model.BssInfo
            r0.<init>()
            r4.current = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.neighboring = r0
            java.util.List r3 = r15.fetchCellInfo()
            r0 = -1
            if (r3 == 0) goto L82
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L82
            com.bytedance.bdlocation.network.model.BssInfo r8 = r4.current
            java.lang.Object r9 = r3.get(r5)
            android.telephony.CellInfo r9 = (android.telephony.CellInfo) r9
            r12 = r14
            r7.addCellInfo(r8, r9, r10, r11, r12)
            java.util.Iterator r5 = r3.iterator()
        L62:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L82
            java.lang.Object r9 = r5.next()
            android.telephony.CellInfo r9 = (android.telephony.CellInfo) r9
            com.bytedance.bdlocation.network.model.BssInfo r8 = new com.bytedance.bdlocation.network.model.BssInfo
            r8.<init>()
            r7.addCellInfo(r8, r9, r10, r11, r12)
            java.util.List<com.bytedance.bdlocation.network.model.BssInfo> r2 = r4.neighboring
            r2.add(r8)
            long r2 = r8.timestamp
            long r0 = java.lang.Math.max(r0, r2)
            goto L62
        L82:
            long r5 = java.lang.System.currentTimeMillis()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r2
            long r5 = r5 - r0
            r4.baseStationGap = r5
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "buildBaseStation baseStationGap: "
            r2.append(r0)
            long r0 = r4.baseStationGap
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.bdlocation.log.Logger.i(r0)
        La1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.utils.cell.BaseStationHelper.buildBaseStation(java.lang.Object, com.bytedance.bdlocation.utils.cell.BaseStationHelper$CellInfoFecher):com.bytedance.bdlocation.network.model.BaseStation");
    }

    public BaseStation getBaseStation(final Object obj, final boolean z, final RefreshBaseStationInfo refreshBaseStationInfo) {
        return buildBaseStation(obj, new CellInfoFecher() { // from class: com.bytedance.bdlocation.utils.cell.BaseStationHelper.1
            @Override // com.bytedance.bdlocation.utils.cell.BaseStationHelper.CellInfoFecher
            public List<CellInfo> fetchCellInfo() {
                BaseStationHelper baseStationHelper = BaseStationHelper.this;
                return CellInfoUtil.getAllCellInfo(baseStationHelper.mContext, baseStationHelper.mTelephonyManager, obj, z, false, refreshBaseStationInfo);
            }
        });
    }

    private void addCurrentCellInfo(BaseStation baseStation, CellLocation cellLocation, Object obj) {
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            BssInfo bssInfo = baseStation.current;
            bssInfo.radioType = "gsm";
            bssInfo.cid = BDLocationExtrasService.getBPEAManager().getCid(gsmCellLocation, obj);
            baseStation.current.lac = BDLocationExtrasService.getBPEAManager().getLac(gsmCellLocation, obj);
            baseStation.current.psc = BDLocationExtrasService.getBPEAManager().getPsc(gsmCellLocation, obj);
            return;
        }
        if (!(cellLocation instanceof CdmaCellLocation)) {
            return;
        }
        CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
        BssInfo bssInfo2 = baseStation.current;
        bssInfo2.radioType = "cdma";
        bssInfo2.bid = BDLocationExtrasService.getBPEAManager().getBaseStationId(cdmaCellLocation, obj);
        baseStation.current.lat = BDLocationExtrasService.getBPEAManager().getBaseStationLatitude(cdmaCellLocation, obj);
        baseStation.current.longi = BDLocationExtrasService.getBPEAManager().getBaseStationLongitude(cdmaCellLocation, obj);
        baseStation.current.nid = BDLocationExtrasService.getBPEAManager().getNetworkId(cdmaCellLocation, obj);
        baseStation.current.sid = BDLocationExtrasService.getBPEAManager().getSystemId(cdmaCellLocation, obj);
    }

    private void addCellInfo(BssInfo bssInfo, CellInfo cellInfo, int i, int i2, Object obj) {
        if (bssInfo != null && cellInfo != null) {
            bssInfo.timestamp = ((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + (cellInfo.getTimeStamp() / 1000000)) / 1000;
            bssInfo.isRegistered = cellInfo.isRegistered();
        }
        if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
            bssInfo.radioType = "gsm";
            bssInfo.lac = cellIdentity.getLac();
            bssInfo.cid = cellIdentity.getCid();
            bssInfo.psc = cellIdentity.getPsc();
            bssInfo.bsss = cellSignalStrength.getDbm();
            bssInfo.mcc = doCheckAndReturnBackup(cellIdentity.getMcc(), i);
            bssInfo.mnc = doCheckAndReturnBackup(cellIdentity.getMnc(), i2);
            return;
        }
        if (cellInfo instanceof CellInfoCdma) {
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
            CellSignalStrengthCdma cellSignalStrength2 = cellInfoCdma.getCellSignalStrength();
            bssInfo.radioType = "cdma";
            bssInfo.bid = cellIdentity2.getBasestationId();
            bssInfo.lat = cellIdentity2.getLatitude();
            bssInfo.longi = cellIdentity2.getLongitude();
            bssInfo.nid = cellIdentity2.getNetworkId();
            bssInfo.sid = cellIdentity2.getSystemId();
            bssInfo.bsss = cellSignalStrength2.getDbm();
            bssInfo.mcc = i;
            bssInfo.mnc = i2;
            return;
        }
        if (cellInfo instanceof CellInfoLte) {
            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
            CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
            CellSignalStrengthLte cellSignalStrength3 = cellInfoLte.getCellSignalStrength();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                bssInfo.bw = cellIdentity3.getBandwidth();
            }
            bssInfo.ci = cellIdentity3.getCi();
            if (i3 >= 24) {
                bssInfo.earfcn = cellIdentity3.getEarfcn();
            }
            bssInfo.radioType = "lte";
            bssInfo.pci = cellIdentity3.getPci();
            bssInfo.tac = BDLocationExtrasService.getBPEAManager().getTac(cellIdentity3, obj);
            bssInfo.bsss = cellSignalStrength3.getDbm();
            bssInfo.mcc = doCheckAndReturnBackup(cellIdentity3.getMcc(), i);
            bssInfo.mnc = doCheckAndReturnBackup(cellIdentity3.getMnc(), i2);
            return;
        }
        int i4 = Build.VERSION.SDK_INT;
        if (cellInfo instanceof CellInfoWcdma) {
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
            CellSignalStrengthWcdma cellSignalStrength4 = cellInfoWcdma.getCellSignalStrength();
            bssInfo.radioType = "wcdma";
            bssInfo.cid = cellIdentity4.getCid();
            bssInfo.lac = cellIdentity4.getLac();
            bssInfo.psc = cellIdentity4.getPsc();
            bssInfo.bsss = cellSignalStrength4.getDbm();
            bssInfo.mcc = doCheckAndReturnBackup(cellIdentity4.getMcc(), i);
            bssInfo.mnc = doCheckAndReturnBackup(cellIdentity4.getMnc(), i2);
            return;
        }
        if (i4 < 29) {
            return;
        }
        if (cellInfo instanceof CellInfoNr) {
            try {
                CellInfoNr cellInfoNr = (CellInfoNr) cellInfo;
                if (((CellSignalStrengthNr) cellInfoNr.getCellSignalStrength()) != null) {
                    bssInfo.bsss = r0.getSsRsrp();
                }
                CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
                if (cellIdentityNr == null) {
                    return;
                }
                bssInfo.radioType = "nr";
                bssInfo.tac = cellIdentityNr.getTac();
                bssInfo.pci = cellIdentityNr.getPci();
                bssInfo.nci = cellIdentityNr.getNci();
                bssInfo.mcc = doCheckAndReturnBackup(cellIdentityNr.getMccString(), i);
                bssInfo.mnc = doCheckAndReturnBackup(cellIdentityNr.getMncString(), i2);
                bssInfo.earfcn = cellIdentityNr.getNrarfcn();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.ce.BaseStationHelper", "addCellInfo", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CellInfoNr error:");
                sb.append(e.toString());
                Logger.i(StringBuilderCache.release(sb));
                return;
            }
        }
        if (!(cellInfo instanceof CellInfoTdscdma)) {
            return;
        }
        CellInfoTdscdma cellInfoTdscdma = (CellInfoTdscdma) cellInfo;
        if (cellInfoTdscdma.getCellSignalStrength() != null) {
            bssInfo.bsss = r0.getDbm();
        }
        CellIdentityTdscdma cellIdentity5 = cellInfoTdscdma.getCellIdentity();
        bssInfo.radioType = "wcdma";
        bssInfo.lac = cellIdentity5.getLac();
        bssInfo.cid = cellIdentity5.getCid();
        bssInfo.cpid = cellIdentity5.getCpid();
        bssInfo.mcc = doCheckAndReturnBackup(cellIdentity5.getMccString(), i);
        bssInfo.mnc = doCheckAndReturnBackup(cellIdentity5.getMncString(), i2);
    }
}
