package com.bytedance.bdlocation.utils.cell;

import android.content.Context;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.model.RefreshBaseStationInfo;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class CellInfoUtil {
    /* renamed from: com_bytedance_bdlocation_utils_cell_CellInfoUtil_-1734382851_android_telephony_TelephonyManager_getCellLocation, reason: not valid java name */
    public static CellLocation m368x272a7fb2(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100900, telephonyManager)) {
            return telephonyManager.getCellLocation();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100900, telephonyManager, objArr)) {
            return telephonyManager.getCellLocation();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/telephony/CellLocation;");
        extraInfo.setHashTokenValue(-1734382851);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100900, "android/telephony/TelephonyManager", "getCellLocation", telephonyManager, objArr, "android.telephony.CellLocation", extraInfo);
        return resultPreInvoke.isIntercept() ? (CellLocation) resultPreInvoke.getReturnValue() : telephonyManager.getCellLocation();
    }

    /* renamed from: com_bytedance_bdlocation_utils_cell_CellInfoUtil_-675545418_android_telephony_TelephonyManager_getAllCellInfo, reason: not valid java name */
    public static List m369x5687512f(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(100909, telephonyManager)) {
            return telephonyManager.getAllCellInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100909, telephonyManager, objArr)) {
            return telephonyManager.getAllCellInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-675545418);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100909, "android/telephony/TelephonyManager", "getAllCellInfo", telephonyManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : telephonyManager.getAllCellInfo();
    }

    public static List<CellInfo> getAllCellInfoBeforeInit(Context context, TelephonyManager telephonyManager) {
        try {
            return m369x5687512f(telephonyManager);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.ce.CellInfoUtil", "getAllCellInfoBeforeInit", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("getAllCellInfoBeforeInit#getAllCellInfo occur throwable !");
            return null;
        }
    }

    public static CellLocation getCellLocation(Context context, TelephonyManager telephonyManager, Object obj, boolean z) {
        if (telephonyManager == null) {
            return null;
        }
        if (z) {
            return m368x272a7fb2(telephonyManager);
        }
        if (!PermissionManager.hasAnyPermission(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return null;
        }
        return BDLocationExtrasService.getBPEAManager().getCellLocation(telephonyManager, obj);
    }

    public static void requestCellInfoUpdate(TelephonyManager telephonyManager, final Object obj, boolean z, final RefreshBaseStationInfo refreshBaseStationInfo) {
        if (z && Build.VERSION.SDK_INT >= 29) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            BDLocationExtrasService.getBPEAManager().requestCellInfoUpdate(telephonyManager, AppExecutors.getInstance().networkIO(), new TelephonyManager.CellInfoCallback() { // from class: com.bytedance.bdlocation.utils.cell.CellInfoUtil.1
                public AsyncContext _async_context;

                @Override // android.telephony.TelephonyManager.CellInfoCallback
                public void onCellInfo(List<CellInfo> list) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_bytedance_bdlocation_utils_cell_CellInfoUtil$1_fork_by_transmit_onCellInfo(list);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0060 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:16:0x0060, B:17:0x006b, B:10:0x0030, B:12:0x0036, B:14:0x003c, B:15:0x0050), top: B:22:0x0030 }] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void com_bytedance_bdlocation_utils_cell_CellInfoUtil$1_fork_by_transmit_onCellInfo(java.util.List<android.telephony.CellInfo> r6) throws org.json.JSONException {
                    /*
                        r5 = this;
                        long r0 = java.lang.System.currentTimeMillis()
                        long r2 = r1
                        long r0 = r0 - r2
                        r2 = 1
                        r4 = 200(0xc8, float:2.8E-43)
                        r3 = 0
                        com.bytedance.bdlocation.monitor.LocationMonitor.requestCellInfoUpdateMonitor(r0, r2, r4, r3)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "CellInfoUtil requestCellInfoUpdate cellInfo:"
                        r1.append(r0)
                        if (r6 != 0) goto L2b
                        r0 = 0
                    L1a:
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.bytedance.bdlocation.log.Logger.i(r0)
                        com.bytedance.bdlocation.network.model.RefreshBaseStationInfo r0 = r3
                        if (r0 == 0) goto L84
                        if (r6 == 0) goto L60
                        goto L30
                    L2b:
                        int r0 = r6.size()
                        goto L1a
                    L30:
                        boolean r0 = r6.isEmpty()     // Catch: java.lang.Exception -> L73
                        if (r0 != 0) goto L60
                        int r0 = com.bytedance.bdlocation.client.BDLocationConfig.getBaseStationInfoType()     // Catch: java.lang.Exception -> L73
                        if (r0 != r2) goto L50
                        com.bytedance.bdlocation.utils.cell.BaseStationHelper r1 = new com.bytedance.bdlocation.utils.cell.BaseStationHelper     // Catch: java.lang.Exception -> L73
                        android.content.Context r0 = com.bytedance.bdlocation.client.BDLocationConfig.getContext()     // Catch: java.lang.Exception -> L73
                        r1.<init>(r0)     // Catch: java.lang.Exception -> L73
                        java.lang.Object r0 = r4     // Catch: java.lang.Exception -> L73
                        com.bytedance.bdlocation.network.model.BaseStation r3 = r1.buildBaseState(r0, r6)     // Catch: java.lang.Exception -> L73
                        java.lang.String r0 = "requestCellInfoUpdate base station only refresh"
                        com.bytedance.bdlocation.log.Logger.i(r0)     // Catch: java.lang.Exception -> L73
                    L50:
                        com.bytedance.bdlocation.network.model.RefreshBaseStationInfo r0 = r3     // Catch: java.lang.Exception -> L73
                        r0.setBaseStation(r3)     // Catch: java.lang.Exception -> L73
                        com.bytedance.bdlocation.network.model.RefreshBaseStationInfo r0 = r3     // Catch: java.lang.Exception -> L73
                        r0.setRequestCellInfoResult(r2)     // Catch: java.lang.Exception -> L73
                        java.lang.String r0 = "requestCellInfoUpdate cellInfo is not null"
                        com.bytedance.bdlocation.log.Logger.i(r0)     // Catch: java.lang.Exception -> L73
                        goto L6b
                    L60:
                        com.bytedance.bdlocation.network.model.RefreshBaseStationInfo r1 = r3     // Catch: java.lang.Exception -> L73
                        r0 = 2
                        r1.setRequestCellInfoResult(r0)     // Catch: java.lang.Exception -> L73
                        java.lang.String r0 = "requestCellInfoUpdate cellInfo is null"
                        com.bytedance.bdlocation.log.Logger.i(r0)     // Catch: java.lang.Exception -> L73
                    L6b:
                        com.bytedance.bdlocation.network.model.RefreshBaseStationInfo r0 = r3     // Catch: java.lang.Exception -> L73
                        java.util.concurrent.CountDownLatch r0 = r0.downLatch     // Catch: java.lang.Exception -> L73
                        r0.countDown()     // Catch: java.lang.Exception -> L73
                        return
                    L73:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.bdl.ut.ce.CellInfoUtil$1"
                        java.lang.String r0 = "com_bytedance_bdlocation_utils_cell_CellInfoUtil$1_fork_by_transmit_onCellInfo"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.String r0 = "requestCellInfoUpdate occur exception!"
                        com.bytedance.bdlocation.log.Logger.e(r0, r4)
                    L84:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdlocation.utils.cell.CellInfoUtil.AnonymousClass1.com_bytedance_bdlocation_utils_cell_CellInfoUtil$1_fork_by_transmit_onCellInfo(java.util.List):void");
                }

                @Override // android.telephony.TelephonyManager.CellInfoCallback
                public void onError(int i, Throwable th) throws JSONException {
                    super.onError(i, th);
                    LocationMonitor.requestCellInfoUpdateMonitor(System.currentTimeMillis() - jCurrentTimeMillis, false, i, th);
                    RefreshBaseStationInfo refreshBaseStationInfo2 = refreshBaseStationInfo;
                    if (refreshBaseStationInfo2 != null) {
                        try {
                            refreshBaseStationInfo2.setRequestCellInfoResult(2);
                            Logger.i("refreshCellInfo requestCellInfoUpdate onError");
                            refreshBaseStationInfo.downLatch.countDown();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.ce.CellInfoUtil$1", "oer", "java/lang/Exception", ProfileManager.VERSION);
                            Logger.e("requestCellInfoUpdate occur exception!", e);
                        }
                    }
                }
            }, obj);
        } else {
            if (refreshBaseStationInfo == null) {
                return;
            }
            try {
                refreshBaseStationInfo.setRequestCellInfoResult(3);
                refreshBaseStationInfo.downLatch.countDown();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.ut.ce.CellInfoUtil", "requestCellInfoUpdate", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("requestCellInfoUpdate occur exception!", e);
            }
        }
    }

    public static List<CellInfo> getAllCellInfoAfterInit(TelephonyManager telephonyManager, Object obj, boolean z, RefreshBaseStationInfo refreshBaseStationInfo) {
        List<CellInfo> allCellInfo = null;
        if (telephonyManager == null) {
            return null;
        }
        try {
            if (PermissionManager.hasAnyPermission("android.permission.ACCESS_FINE_LOCATION")) {
                requestCellInfoUpdate(telephonyManager, obj, z, refreshBaseStationInfo);
                if (refreshBaseStationInfo != null) {
                    return null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                allCellInfo = BDLocationExtrasService.getBPEAManager().getAllCellInfo(telephonyManager, obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAllCellInfo duration:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i(StringBuilderCache.release(sb));
                return allCellInfo;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.ut.ce.CellInfoUtil", "getAllCellInfoAfterInit", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("LocationInfoCollector#getAllCellInfo occur throwable !");
        }
        return allCellInfo;
    }

    public static List<CellInfo> getAllCellInfo(Context context, TelephonyManager telephonyManager, Object obj, boolean z, boolean z2, RefreshBaseStationInfo refreshBaseStationInfo) {
        if (z2) {
            return getAllCellInfoBeforeInit(context, telephonyManager);
        }
        return getAllCellInfoAfterInit(telephonyManager, obj, z, refreshBaseStationInfo);
    }
}
