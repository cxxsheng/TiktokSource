package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class bk {
    public static String a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.VERSION.RELEASE);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(Build.VERSION.INCREMENTAL);
        return StringBuilderCache.release(sb);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1258a(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), "com.xiaomi.xmsf", 0).versionCode >= 108;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static byte[] a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(ax.m1235a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    public static String a(Context context) {
        String strA = bl.a(context).a("sp_client_report_status", "sp_client_report_key", "");
        if (TextUtils.isEmpty(strA)) {
            String strA2 = ba.a(20);
            bl.a(context).m1262a("sp_client_report_status", "sp_client_report_key", strA2);
            return strA2;
        }
        return strA;
    }

    public static void a(Context context, List<String> list) {
        if (list != null && list.size() > 0 && m1258a(context)) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    a(context, str);
                }
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1259a(Context context, String str) {
        File file = new File(str);
        long maxFileLength = com.xiaomi.clientreport.manager.a.a(context).m1128a().getMaxFileLength();
        if (file.exists()) {
            try {
                if (file.length() > maxFileLength) {
                    return false;
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return false;
            }
        } else {
            v.m1844a(file);
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static File[] m1260a(Context context, String str) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), str).listFiles(new FilenameFilter() { // from class: com.xiaomi.push.bk.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                if (!TextUtils.isEmpty(str2) && !str2.toLowerCase().endsWith(".lock")) {
                    return true;
                }
                return false;
            }
        });
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.xmsf.push.XMSF_UPLOAD_ACTIVE");
        intent.putExtra("pkgname", context.getPackageName());
        intent.putExtra("category", "category_client_report_data");
        intent.putExtra("name", "quality_support");
        intent.putExtra("data", str);
        context.sendBroadcast(intent, "com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r10, java.lang.String r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.bk.a(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
