package com.ss.android.ugc.aweme.dsp.download;

import X.C12OC;
import X.C12OV;
import X.C12P1;
import X.C12P8;
import X.C12PE;
import X.C12PN;
import X.C12PS;
import X.C19790512Om;
import X.C19790612On;
import X.C232400oJ;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LunaDownloadUtils {
    public static final LunaDownloadUtils LIZ = new LunaDownloadUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(456));
    public static boolean LIZJ = LJIILIIL();
    public static boolean LIZLLL = LJIIL();
    public static long LJ;
    public static boolean LJFF;
    public static volatile LunaDownloadDelegate LJI;
    public static volatile LunaApkInfo LJII;
    public static volatile C12PS LJIIIIZZ;
    public static volatile LunaApkInfo LJIIIZ;
    public static C12PS LJIIJ;

    public static void LJIILLIIL() {
        LunaDownloadDelegate lunaDownloadDelegate = LJI;
        if (lunaDownloadDelegate != null) {
            lunaDownloadDelegate.LJ();
        }
    }

    public static String LIZLLL() {
        return (String) LIZIZ.getValue();
    }

    public final boolean LJIJJ() {
        boolean zLJIIL = LJIIL();
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJII(Boolean.valueOf(zLJIIL), "is_luna_download_cache");
        return zLJIIL;
    }

    public static LunaApkInfo LJI() {
        if (!LJIILIIL()) {
            return null;
        }
        LunaApkInfo lunaApkInfo = LJII;
        if (lunaApkInfo == null) {
            Lazy lazy = MusicKVUtils.LIZ;
            return (LunaApkInfo) MusicKVUtils.LIZJ(LunaApkInfo.class, "luna_apk_info");
        }
        return lunaApkInfo;
    }

    public static C12OV LJII() {
        String monitorScene = LIZLLL();
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        return LJIIIIZZ(monitorScene, false).LJFF;
    }

    public static void LIZ() {
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue();
        if (iIntValue == 0) {
            return;
        }
        C12PN.LIZIZ.LIZJ("cancel last download when it expired or not use cache", null);
        Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).cancel(iIntValue);
        MusicKVUtils.LJI(0, "luna_download_info_id");
        MusicKVUtils.LJI(-1L, "last_luna_download_info_Expired_time");
        MusicKVUtils.LJI(0, "luna_resume_install_notification_count");
    }

    public static DownloadInfo LJFF() {
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue();
        if (iIntValue == 0) {
            return null;
        }
        return Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue);
    }

    public static void LJIILL() {
        String monitorScene = LIZLLL();
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        LunaDownloadDelegate lunaDownloadDelegateLJIIIIZZ = LJIIIIZZ(monitorScene, false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("monitor_download", C12P1.LIZ().LIZLLL());
        lunaDownloadDelegateLJIIIIZZ.LIZJ().LIZIZ(linkedHashMap);
    }

    public static Pair LIZJ() {
        Object obj;
        String str = "63606786";
        Object obj2 = null;
        try {
            DownloadInfo downloadInfoLJFF = LJFF();
            if (downloadInfoLJFF != null) {
                JSONObject jSONObject = new JSONObject(downloadInfoLJFF.getExtra());
                String strOptString = jSONObject.optString("position_cert_id");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    obj2 = strOptString;
                }
                String strOptString2 = jSONObject.optString("cert_id");
                if (StringExtKt.isNotNullOrEmpty(strOptString2)) {
                    Intrinsics.checkNotNull(strOptString2);
                    str = strOptString2;
                }
                obj = obj2;
                obj2 = Unit.INSTANCE;
            } else {
                obj = null;
            }
            try {
                Result.m1866constructorimpl(obj2);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.do.lun3", "getCertIdByDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return new Pair(obj, str);
            }
        } catch (Throwable th2) {
            th = th2;
            obj = obj2;
        }
        return new Pair(obj, str);
    }

    public static boolean LJIIJJI() {
        DownloadInfo downloadInfoLIZIZ;
        Object objCreateFailure;
        LunaDownloadDelegate lunaDownloadDelegate = LJI;
        if (lunaDownloadDelegate != null && (downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ()) != null) {
            try {
                objCreateFailure = Boolean.valueOf(new File(downloadInfoLIZIZ.getSavePath(), downloadInfoLIZIZ.getName()).exists());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.do.lun3", "isapkexi1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIL() {
        DownloadInfo downloadInfo;
        Object objCreateFailure;
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue();
        if (iIntValue == 0 || (downloadInfo = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue)) == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(new File(downloadInfo.getSavePath(), downloadInfo.getName()).exists());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.do.lun3", "isapkfiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    static {
        DownloadInfo downloadInfo;
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue();
        long jLJ = 0;
        if (iIntValue != 0 && (downloadInfo = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue)) != null) {
            try {
                File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                if (file.exists()) {
                    jLJ = LJ(file);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.do.lun3", "gapkorcafisi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                File file2 = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
                if (file2.exists()) {
                    jLJ = LJ(file2);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.do.lun3", "gapkorcafisi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        LJ = jLJ;
    }

    public static boolean LJIILIIL() {
        DownloadInfo downloadInfo;
        Object objCreateFailure;
        boolean zBooleanValue;
        Object objCreateFailure2;
        boolean zBooleanValue2;
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue();
        if (iIntValue == 0 || (downloadInfo = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue)) == null) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(new File(downloadInfo.getSavePath(), downloadInfo.getName()).exists());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.do.lun3", "isapkorcafiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        try {
            objCreateFailure2 = Boolean.valueOf(new File(downloadInfo.getTempPath(), downloadInfo.getTempName()).exists());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ds.do.lun3", "isapkorcafiexi1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Boolean bool2 = (Boolean) obj;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (!zBooleanValue && !zBooleanValue2) {
            return false;
        }
        return true;
    }

    public static void LJIIZILJ(C12PS c12ps) {
        LJIIJ = c12ps;
        if (c12ps != null) {
            LJIIIIZZ = c12ps;
            MusicKVUtils.LJFF(c12ps, "last_on_background_listener");
        }
    }

    public static void LJIJI(boolean z) {
        LunaDownloadDelegate lunaDownloadDelegate = LJI;
        if (lunaDownloadDelegate != null && lunaDownloadDelegate.LIZ != z) {
            lunaDownloadDelegate.LJFF.LIZ();
            lunaDownloadDelegate.LIZ = z;
        }
    }

    public static void LJIIIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (C232400oJ.LIZ()) {
            Pair pairLIZJ = LIZJ();
            String str = (String) pairLIZJ.getFirst();
            if (str != null) {
                RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce(str, null, null);
            }
            RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent((String) pairLIZJ.getSecond(), intent);
        }
    }

    public static void LJIJ(LunaApkInfo lunaApkInfo) {
        String strLJIILIIL;
        LunaComplianceInfo lunaComplianceInfo;
        LJIIIZ = lunaApkInfo;
        if (lunaApkInfo != null) {
            if (LJII == null) {
                LunaComplianceInfo lunaComplianceInfo2 = lunaApkInfo.a;
                String strLJIILIIL2 = null;
                if (lunaComplianceInfo2 != null) {
                    strLJIILIIL = lunaComplianceInfo2.LJIILIIL();
                } else {
                    strLJIILIIL = null;
                }
                Lazy lazy = MusicKVUtils.LIZ;
                LunaApkInfo lunaApkInfo2 = (LunaApkInfo) MusicKVUtils.LIZJ(LunaApkInfo.class, "luna_apk_info");
                if (lunaApkInfo2 != null && (lunaComplianceInfo = lunaApkInfo2.a) != null) {
                    strLJIILIIL2 = lunaComplianceInfo.LJIILIIL();
                }
                if (Intrinsics.areEqual(strLJIILIIL, strLJIILIIL2)) {
                    LJFF = true;
                }
            }
            LJII = lunaApkInfo;
            MusicKVUtils.LJFF(lunaApkInfo, "luna_apk_info");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C12X8 r4) {
        /*
            r3 = this;
            boolean r0 = X.C232400oJ.LIZ()
            if (r0 == 0) goto L27
            if (r4 == 0) goto L12
            java.lang.String r2 = r4.LIZLLL
            if (r2 == 0) goto L12
            com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper r1 = com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper.INSTANCE
            r0 = 0
            r1.notifyRouteOutCertIdOnce(r2, r0, r0)
        L12:
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r0)
            if (r0 == 0) goto L28
            if (r4 == 0) goto L2d
            java.lang.String r2 = r4.LIZJ
        L1d:
            com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper r1 = com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper.INSTANCE
            if (r2 != 0) goto L23
            java.lang.String r2 = "63606786"
        L23:
            r0 = 0
            r1.notifyRouteOutCertIdOnce(r2, r0, r0)
        L27:
            return
        L28:
            if (r4 == 0) goto L2d
            java.lang.String r2 = r4.LJ
            goto L1d
        L2d:
            r2 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJIILJJIL(X.12X8):void");
    }

    public static long LJ(File file) {
        long length = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(file);
            while (linkedList.size() > 0) {
                File file2 = (File) linkedList.pollLast();
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        File[] fileArrListFiles = file2.listFiles();
                        if (fileArrListFiles != null) {
                            Collections.addAll(linkedList, Arrays.copyOf(fileArrListFiles, fileArrListFiles.length));
                        }
                    } else {
                        length += file2.length();
                    }
                }
            }
            return length;
        }
        return file.length();
    }

    public static void LIZIZ(boolean z) {
        LunaNotificationErrorType lunaNotificationErrorTypeLIZ;
        BaseTaskBuilder baseTaskBuilder;
        LunaDownloadDelegate lunaDownloadDelegate = LJI;
        if (lunaDownloadDelegate != null && (baseTaskBuilder = lunaDownloadDelegate.LIZJ) != null && Integer.valueOf(baseTaskBuilder.LIZ()) != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - C12PE.LIZ().LIZJ();
        Lazy lazy = MusicKVUtils.LIZ;
        long jLongValue = ((Number) MusicKVUtils.LIZLLL("last_luna_download_info_Expired_time", -1L)).longValue();
        if ((0 <= jLongValue && jLongValue <= jCurrentTimeMillis) || z) {
            LIZ();
            LIZLLL = false;
            LIZJ = false;
            LJ = 0L;
            return;
        }
        String monitorScene = LIZLLL();
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue();
        if (iIntValue == 0) {
            return;
        }
        if (GuideUseLunaUtils.LJIL(false)) {
            C12OC.LJIILIIL(null, LunaNotificationErrorType.INSTALLED);
            return;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getDownloadInfo(iIntValue);
        if (downloadInfo == null) {
            return;
        }
        LunaNotificationErrorType lunaNotificationErrorType = LunaNotificationErrorType.NONE;
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, -2, -5}).contains(Integer.valueOf(downloadInfo.getStatus()))) {
            lunaNotificationErrorTypeLIZ = C12P8.LIZ();
            if (lunaNotificationErrorTypeLIZ == lunaNotificationErrorType) {
                LJIIIIZZ(monitorScene, true).LJII(downloadInfo, false, LunaNotificationType.COLD_START_FILE_CACHE);
                return;
            }
        } else {
            lunaNotificationErrorTypeLIZ = lunaNotificationErrorType;
        }
        if (downloadInfo.getStatus() == -3) {
            if (((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue() == 0) {
                lunaNotificationErrorTypeLIZ = LunaNotificationErrorType.LAST_DOWNLOAD_ID_NULL;
            } else {
                long jLongValue2 = ((Number) MusicKVUtils.LIZLLL("last_luna_download_info_Expired_time", -1L)).longValue();
                int iIntValue2 = ((Number) MusicKVUtils.LIZLLL("luna_resume_install_notification_count", 0)).intValue();
                C19790612On c19790612OnLIZ = C19790512Om.LIZ();
                if (iIntValue2 >= c19790612OnLIZ.LJ()) {
                    lunaNotificationErrorTypeLIZ = LunaNotificationErrorType.DOWNLOADED_RESUME_COUNT_FREQ;
                } else {
                    float f = 60;
                    if (System.currentTimeMillis() - jLongValue2 > c19790612OnLIZ.LJFF() * f * f * 1000) {
                        lunaNotificationErrorTypeLIZ = LunaNotificationErrorType.DOWNLOADED_RESUME_TIME_FREQ;
                    } else {
                        lunaNotificationErrorTypeLIZ = lunaNotificationErrorType;
                    }
                }
            }
            if (lunaNotificationErrorTypeLIZ == lunaNotificationErrorType) {
                LJIIIIZZ(monitorScene, true).LJII(downloadInfo, true, LunaNotificationType.COLD_START_APK_CACHE);
                return;
            }
        }
        if (lunaNotificationErrorTypeLIZ == lunaNotificationErrorType) {
            lunaNotificationErrorTypeLIZ = LunaNotificationErrorType.LAST_DOWNLOAD_STATUS_ERROR;
        }
        C12OC.LJIILIIL(downloadInfo, lunaNotificationErrorTypeLIZ);
    }

    public static LunaDownloadDelegate LJIIIIZZ(String monitorScene, boolean z) {
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        LunaDownloadDelegate lunaDownloadDelegate = LJI;
        if (lunaDownloadDelegate == null) {
            LunaDownloadDelegate lunaDownloadDelegate2 = new LunaDownloadDelegate(monitorScene);
            LJI = lunaDownloadDelegate2;
            return lunaDownloadDelegate2;
        }
        if (Intrinsics.areEqual(lunaDownloadDelegate.LIZIZ, monitorScene) || !z) {
            return lunaDownloadDelegate;
        }
        lunaDownloadDelegate.LJ();
        lunaDownloadDelegate.LIZIZ = monitorScene;
        return lunaDownloadDelegate;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.content.Intent r4, X.C12X8 r5) {
        /*
            r3 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = X.C232400oJ.LIZ()
            if (r0 == 0) goto L2b
            if (r5 == 0) goto L17
            java.lang.String r2 = r5.LIZLLL
            if (r2 == 0) goto L17
            com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper r1 = com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper.INSTANCE
            r0 = 0
            r1.notifyRouteOutCertIdOnce(r2, r0, r0)
        L17:
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r0)
            if (r0 == 0) goto L2c
            if (r5 == 0) goto L31
            java.lang.String r1 = r5.LIZJ
        L22:
            com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper r0 = com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper.INSTANCE
            if (r1 != 0) goto L28
            java.lang.String r1 = "63606786"
        L28:
            r0.injectRouteOutCertIdToIntent(r1, r4)
        L2b:
            return
        L2c:
            if (r5 == 0) goto L31
            java.lang.String r1 = r5.LJ
            goto L22
        L31:
            r1 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJIIJ(android.content.Intent, X.12X8):void");
    }
}
