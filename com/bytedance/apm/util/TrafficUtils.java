package com.bytedance.apm.util;

import X.C0HPT;
import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.entity.TrafficEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class TrafficUtils {
    public static volatile String sSubscriberId = null;
    public static volatile int sUId = -1;

    public static boolean canCheck() {
        if (Build.VERSION.SDK_INT < 28 && ContextCompat.checkSelfPermission(ApmContext.getContext(), "android.permission.READ_PHONE_STATE") == 0) {
            return true;
        }
        return false;
    }

    public static TrafficEntity getTrafficBytes() {
        if (Build.VERSION.SDK_INT >= 28) {
            return null;
        }
        int iMyUid = Process.myUid();
        List<String> file2List = readFile2List(new File("/proc/net/xt_qtaguid/stats"), "utf-8");
        if (ListUtils.isEmpty(file2List)) {
            return null;
        }
        return getFormatTrafficEntity(iMyUid, file2List);
    }

    public static int getAppUid(Context context) {
        if (sUId == -1) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), context.getApplicationContext().getPackageName(), 128);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    sUId = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.uid;
                }
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.TrafficUtils", "getAppUid", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return sUId;
    }

    public static List<String> readFile2List(File file, String str) {
        BufferedReader bufferedReader;
        if (file == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int i = 1;
            if (str != null && str.trim().length() != 0) {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), str));
            } else {
                bufferedReader = new BufferedReader(new FileReader(file));
            }
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (i >= 0) {
                            arrayList.add(line);
                        }
                        i++;
                    } else {
                        return arrayList;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.apm.uti.TrafficUtils", "reafil4li", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return null;
                    } finally {
                        C0HPT.LIZ(bufferedReader);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static TrafficEntity getFormatTrafficEntity(int i, List<String> list) throws NumberFormatException {
        char c;
        TrafficEntity trafficEntity = new TrafficEntity();
        Iterator<String> it = list.iterator();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split(" ");
            try {
            } catch (Exception e) {
                e = e;
            }
            if (strArrSplit.length > 3) {
                try {
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.TrafficUtils", "getFormatTrafficEntity", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!TextUtils.equals(strArrSplit[3], "uid_tag_int")) {
                    c = 3;
                }
            } else {
                c = 3;
            }
            if (i == Integer.parseInt(strArrSplit[c]) && strArrSplit.length > 7) {
                try {
                    long j11 = Long.parseLong(strArrSplit[5]);
                    long j12 = Long.parseLong(strArrSplit[7]);
                    if (Long.valueOf(strArrSplit[4]).longValue() == 0) {
                        j10 += j11 + j12;
                        try {
                            if (strArrSplit[1].startsWith("rmnet_data")) {
                                j2 += j12;
                                j += j11;
                            } else if (strArrSplit[1].startsWith("wlan")) {
                                j4 += j12;
                                j3 += j11;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            CatcherTrace.reportThrowable(e, "c.b.apm.uti.TrafficUtils", "getFormatTrafficEntity", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        j9 += j11 + j12;
                        try {
                            if (strArrSplit[1].startsWith("rmnet_data")) {
                                j6 += j12;
                                j5 += j11;
                            } else {
                                try {
                                    if (strArrSplit[1].startsWith("wlan")) {
                                        j8 += j12;
                                        j7 += j11;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.TrafficUtils", "getFormatTrafficEntity", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            }
        }
        trafficEntity.setBackMobileRecBytes(j);
        trafficEntity.setBackMobileSendBytes(j2);
        trafficEntity.setBackWifiRecBytes(j3);
        trafficEntity.setBackWifiSendBytes(j4);
        trafficEntity.setFrontMobileRecBytes(j5);
        trafficEntity.setFrontMobileSendBytes(j6);
        trafficEntity.setFrontWifiRecBytes(j7);
        trafficEntity.setFrontWifiSendBytes(j8);
        trafficEntity.setFrontTotalBytes(j9);
        trafficEntity.setBackTotalBytes(j10);
        return trafficEntity;
    }

    public static long getNetStats(Context context, long j, long j2) {
        return getNetStats(context, j, j2, 1) + getNetStats(context, j, j2, 0);
    }

    public static long getNetStats(Context context, long j, long j2, int i) throws RemoteException, SecurityException {
        NetworkStatsManager networkStatsManager;
        NetworkStats networkStatsQuerySummary;
        long rxBytes = 0;
        if (!canCheck() || (networkStatsManager = (NetworkStatsManager) context.getApplicationContext().getSystemService("netstats")) == null) {
            return 0L;
        }
        NetworkStats.Bucket bucket = new NetworkStats.Bucket();
        try {
            networkStatsQuerySummary = networkStatsManager.querySummary(i, null, j, j2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.TrafficUtils", "getNetStats", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            networkStatsQuerySummary = null;
        }
        long txBytes = 0;
        if (networkStatsQuerySummary != null) {
            while (networkStatsQuerySummary.hasNextBucket()) {
                networkStatsQuerySummary.getNextBucket(bucket);
                if (getAppUid(context) == bucket.getUid()) {
                    rxBytes += bucket.getRxBytes();
                    txBytes += bucket.getTxBytes();
                }
            }
            networkStatsQuerySummary.close();
        }
        return rxBytes + txBytes;
    }
}
