package com.bytedance.geckox.utils;

import X.C1540780q5Z;
import X.C1557500qWX;
import X.C1557530qWa;
import X.C1560340qb7;
import X.C1560390qbC;
import X.C1560420qbF;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.statistic.model.CleanStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes26.dex */
public class ResLoadUtils {
    public static String tripChannel(String str) {
        if (str.indexOf("/") == 0) {
            str = str.substring(1);
        }
        if (str.lastIndexOf("/") == str.length() - 1) {
            return str.substring(0, str.lastIndexOf("/"));
        }
        return str;
    }

    public static List<Pair<String, Long>> getAllLocalChannels(File file, String str) {
        Long lLIZIZ;
        if (file != null && !TextUtils.isEmpty(str)) {
            File file2 = new File(file, str);
            String[] list = file2.list();
            ArrayList arrayList = new ArrayList();
            if (list != null && list.length > 0) {
                for (String str2 : list) {
                    File file3 = new File(file2, str2);
                    if (file3.isDirectory() && (lLIZIZ = C1540780q5Z.LIZIZ(file3)) != null) {
                        arrayList.add(new Pair(str2, lLIZIZ));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public static Long getLatestChannelVersion(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null) {
            return innerGetLatestChannelVersion(file, str, str2);
        }
        return null;
    }

    public static boolean checkExist(File file, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || file == null || !file.exists() || !file.isDirectory() || innerGetLatestChannelVersion(file, str, str2) == null) {
            return false;
        }
        return true;
    }

    public static Long innerGetLatestChannelVersion(File file, String str, String str2) {
        ChannelMeta channelMetaLIZJ;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (channelMetaLIZJ = C1560340qb7.LIZJ(str, str2)) != null) {
            String strRelease = "rootDir: ";
            if (file != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rootDir: ");
                sb.append(file.getAbsolutePath());
                strRelease = StringBuilderCache.release(sb);
            }
            return C1560340qb7.LIZ(str, str2, channelMetaLIZJ, strRelease);
        }
        return null;
    }

    public static boolean deleteChannel(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && file.exists() && file.isDirectory()) {
            String strTripChannel = tripChannel(str2);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(File.separator);
                sb.append(str);
                File file2 = new File(file, StringBuilderCache.release(sb));
                if (!file2.exists()) {
                    return false;
                }
                File file3 = new File(file2.getAbsolutePath(), strTripChannel);
                if (!file3.exists()) {
                    return false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deleteChannel: ");
                sb2.append(str);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(strTripChannel);
                GeckoLogger.LIZ(StringBuilderCache.release(sb2));
                C1560340qb7.LJFF(str, strTripChannel);
                new C1557530qWa(CleanStrategy.BUSINESS_CALL, -1, str, strTripChannel, 0L, CameraPositionSearchWaitTime.DEFAULT, 0, null).LIZIZ();
                return C1560420qbF.LIZJ(file3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gec5.ut.ResLoadUtils", "deleteChannel", "java/lang/Throwable", ProfileManager.VERSION);
                GeckoLogger.LJII("deleteChannel:error:", th);
            }
        }
        return false;
    }

    public static String getChannelPath(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && file.exists() && file.isDirectory()) {
            String strTripChannel = tripChannel(str2);
            try {
                StringBuilder sb = StringBuilderCache.get();
                String str3 = File.separator;
                sb.append(str3);
                sb.append(str);
                String absolutePath = new File(file, StringBuilderCache.release(sb)).getAbsolutePath();
                File file2 = new File(absolutePath, strTripChannel);
                Long lLIZIZ = C1540780q5Z.LIZIZ(file2);
                if (file2.exists() && lLIZIZ != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(absolutePath);
                    sb2.append(str3);
                    sb2.append(strTripChannel);
                    sb2.append(str3);
                    sb2.append(lLIZIZ);
                    sb2.append(str3);
                    sb2.append("res");
                    String strRelease = StringBuilderCache.release(sb2);
                    C1557500qWX.LIZ.getClass();
                    C1557500qWX.LIZIZ(lLIZIZ, str, strTripChannel, "3");
                    return strRelease;
                }
                C1557500qWX.LIZ.getClass();
                C1557500qWX.LIZIZ(lLIZIZ, str, strTripChannel, "3");
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gec5.ut.ResLoadUtils", "gcha2pat", "java/lang/Throwable", ProfileManager.VERSION);
                GeckoLogger.LJII("getChannelPath:error:", th);
            }
        }
        return null;
    }

    public static boolean checkChannelFileExist(File file, String str, String str2, String str3) {
        if (searchChannelFile(file, str, str2, str3) != null) {
            return true;
        }
        return false;
    }

    public static InputStream getPrefetchDataForPath(File file, String str, String str2, String str3) {
        boolean zContains;
        Long lLIZIZ;
        List list;
        Map map = (Map) ((ConcurrentHashMap) C1560390qbC.LIZ).get(str);
        if (map != null && (list = (List) map.get(str2)) != null) {
            zContains = list.contains(str3);
        } else {
            zContains = false;
        }
        if (!zContains) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(str2);
        File file2 = new File(file, StringBuilderCache.release(sb));
        if (!file2.exists() || (lLIZIZ = C1540780q5Z.LIZIZ(file2)) == null) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(lLIZIZ);
        sb2.append(str4);
        sb2.append("res");
        sb2.append(str4);
        sb2.append(str3);
        File file3 = new File(file2, StringBuilderCache.release(sb2));
        if (!file3.exists()) {
            return null;
        }
        return new FileInputStream(file3);
    }

    public static String searchChannelFile(File file, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || file == null || !file.exists() || !file.isDirectory() || TextUtils.isEmpty(str3)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        sb.append(str2);
        File file2 = new File(file, StringBuilderCache.release(sb));
        if (file2.exists() && file2.listFiles().length > 0) {
            File[] fileArrListFiles = file2.listFiles();
            for (File file3 : fileArrListFiles) {
                if (file3.getName().endsWith(str3)) {
                    return file3.getName();
                }
            }
        }
        return null;
    }

    public static String getChannelPath(File file, String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && file != null && j != 0 && file.exists() && file.isDirectory()) {
            String strTripChannel = tripChannel(str2);
            try {
                StringBuilder sb = StringBuilderCache.get();
                String str3 = File.separator;
                sb.append(str3);
                sb.append(str);
                File file2 = new File(file, StringBuilderCache.release(sb));
                if (!file2.exists()) {
                    return null;
                }
                String absolutePath = file2.getAbsolutePath();
                if (!new File(absolutePath, strTripChannel).exists()) {
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(absolutePath);
                sb2.append(str3);
                sb2.append(strTripChannel);
                sb2.append(str3);
                sb2.append(j);
                sb2.append(str3);
                sb2.append("res");
                return StringBuilderCache.release(sb2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.gec5.ut.ResLoadUtils", "gcha2pat", "java/lang/Throwable", ProfileManager.VERSION);
                GeckoLogger.LJII("getChannelPath:error:", th);
            }
        }
        return null;
    }
}
