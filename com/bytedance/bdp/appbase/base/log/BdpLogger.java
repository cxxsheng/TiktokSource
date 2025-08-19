package com.bytedance.bdp.appbase.base.log;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes35.dex */
public class BdpLogger {
    public static BdpAppLogService LIZ;

    public static void flush() {
        LIZ().flush();
    }

    public static boolean isLocalTest() {
        return LIZ().isLocalTest();
    }

    public static BdpAppLogService LIZ() {
        if (LIZ == null) {
            BdpAppLogService bdpAppLogServiceImpl = (BdpAppLogService) BdpManager.getInst().getService(BdpAppLogService.class);
            if (bdpAppLogServiceImpl == null) {
                bdpAppLogServiceImpl = new BdpAppLogServiceImpl();
                BdpManager.getInst().registerService(BdpAppLogService.class, bdpAppLogServiceImpl);
            }
            LIZ = bdpAppLogServiceImpl;
        }
        return LIZ;
    }

    public static void printStacktrace(Throwable th) {
        LIZ().printStacktrace(th);
    }

    public static void updateBdpLogEnabled(boolean z) {
        LIZ().updateBdpLogEnabled(z);
    }

    public static List<String> getLogFiles(long j) {
        return LIZ().getBdpLoggerFiles(j);
    }

    public static void d(String str, Object... objArr) {
        LIZ().d(str, objArr);
    }

    public static void e(String str, Object... objArr) {
        LIZ().e(str, objArr);
    }

    public static void i(String str, Object... objArr) {
        LIZ().i(str, objArr);
    }

    public static void logOrThrow(String str, Object... objArr) {
        LIZ().logOrThrow(str, objArr);
    }

    public static void logOrToast(String str, Object... objArr) {
        LIZ().logOrToast(str, objArr);
    }

    public static void w(String str, Object... objArr) {
        LIZ().w(str, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    public static void splitE(String str, String str2) {
        ?? arrayList;
        if (str2 != null && str2.length() >= 3800) {
            int length = str2.length();
            if (length <= 3800) {
                arrayList = Collections.singletonList(str2);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<continue_");
                sb.append((System.nanoTime() / 100) % 100000);
                sb.append(">");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = new StringBuilder((strRelease.length() * 2) + 3800);
                arrayList = new ArrayList((length / 3800) + 1);
                int i = 0;
                do {
                    sb2.setLength(0);
                    if (i > 0) {
                        sb2.append(strRelease);
                    }
                    int i2 = i + 3800;
                    if (i2 >= length) {
                        sb2.append((CharSequence) str2, i, length);
                    } else {
                        sb2.append((CharSequence) str2, i, i2);
                        sb2.append(strRelease);
                    }
                    arrayList.add(sb2.toString());
                    i = i2;
                } while (i < length);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                e(str, it.next());
            }
            return;
        }
        e(str, str2);
    }
}
