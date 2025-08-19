package com.vivo.push.util;

import O.O;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public final class ag {
    public static String[] b;
    public static String[] a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};
    public static String[] c = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
    public static String[] d = {"com.vivo.push.sdk.RegistrationReceiver"};
    public static String[] e = new String[0];
    public static Map<String, Bundle> f = new ConcurrentHashMap();

    /* renamed from: com_vivo_push_util_ag_-1382238720_android_content_ContentResolver_acquireUnstableContentProviderClient, reason: not valid java name */
    public static ContentProviderClient m1114xaf744d05(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1382238720);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    /* renamed from: com_vivo_push_util_ag_-601051985_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1115x49447d7a(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-601051985);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    /* renamed from: com_vivo_push_util_ag_-861280909_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m1116x4c4edf9(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-861280909);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static ContentProviderClient com_vivo_push_util_ag_1140669781_android_content_ContentResolver_acquireUnstableContentProviderClient(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(1140669781);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static int com_vivo_push_util_ag_1140669781_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1140669781);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static ContentProviderClient com_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(754788654);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static int com_vivo_push_util_ag_754788654_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(754788654);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static ContentProviderClient com_vivo_push_util_ag_799081670_android_content_ContentResolver_acquireUnstableContentProviderClient(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(799081670);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static int com_vivo_push_util_ag_799081670_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(799081670);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static void a(String str, ComponentInfo[] componentInfoArr, String str2) throws VivoPushException {
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (str.equals(componentInfo.name)) {
                if (componentInfo.enabled) {
                    a(componentInfo, str2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(componentInfo.name);
                sb.append(" module Push-SDK need is illegitmacy !");
                throw new VivoPushException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" module Push-SDK need is not exist");
        throw new VivoPushException(StringBuilderCache.release(sb2));
    }

    public static void a(ComponentInfo componentInfo, String str) throws VivoPushException {
        if (m1116x4c4edf9(componentInfo.applicationInfo).equals(str)) {
            return;
        }
        for (String str2 : a) {
            if (str2.equals(componentInfo.name) && !componentInfo.processName.contains(":pushservice")) {
                throw new VivoPushException(O.C("module : ", componentInfo.name, " process :", componentInfo.processName, "  check process fail"));
            }
        }
    }

    public static boolean a(Collection<?> collection) {
        if (collection != null && collection.size() > 0) {
            return false;
        }
        return true;
    }

    public static long a(Context context) {
        String strA = z.a(context);
        if (TextUtils.isEmpty(strA)) {
            t.a("Utility", "systemPushPkgName is null");
            return -1L;
        }
        return a(context, strA);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae A[Catch: Exception -> 0x00ba, TRY_ENTER, TryCatch #3 {Exception -> 0x00ba, blocks: (B:33:0x0085, B:35:0x008a, B:59:0x00b7, B:55:0x00ae, B:57:0x00b3), top: B:69:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.security.PublicKey c(android.content.Context r14) throws java.lang.Throwable {
        /*
            r3 = 24
            r8 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L9b
            java.lang.String r5 = "Utility"
            if (r1 < r3) goto L29
            android.content.ContentResolver r0 = r14.getContentResolver()     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L9b
            android.net.Uri r7 = com.vivo.push.x.a     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L9b
            android.content.ContentProviderClient r6 = com_vivo_push_util_ag_799081670_android_content_ContentResolver_acquireUnstableContentProviderClient(r0, r7)     // Catch: java.lang.Exception -> L91 java.lang.Throwable -> L9b
            if (r6 == 0) goto L27
            java.lang.String r0 = "client is null"
            com.vivo.push.util.t.a(r5, r0)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L24
            r9 = r8
            r10 = r8
            r11 = r8
            android.database.Cursor r4 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L24
            goto L2b
        L22:
            r1 = move-exception
            goto L9d
        L24:
            r0 = move-exception
            r4 = r8
            goto L94
        L27:
            r4 = r8
            goto L2b
        L29:
            r6 = r8
            r4 = r8
        L2b:
            if (r4 != 0) goto L3b
            android.content.ContentResolver r9 = r14.getContentResolver()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            android.net.Uri r10 = com.vivo.push.x.a     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            r11 = r8
            r12 = r8
            r13 = r8
            r14 = r8
            android.database.Cursor r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
        L3b:
            if (r4 != 0) goto L45
            if (r6 == 0) goto L44
            if (r1 < r3) goto L44
            r6.close()     // Catch: java.lang.Exception -> L44
        L44:
            return r8
        L45:
            boolean r0 = r4.moveToNext()     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            if (r0 == 0) goto L85
            java.lang.String r1 = "pushkey"
            java.lang.String r0 = "name"
            int r0 = com_vivo_push_util_ag_799081670_android_database_Cursor_getColumnIndex(r4, r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            if (r0 == 0) goto L45
            java.lang.String r0 = "value"
            int r0 = com_vivo_push_util_ag_799081670_android_database_Cursor_getColumnIndex(r4, r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            java.lang.String r2 = r4.getString(r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            java.lang.String r1 = "result key : "
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            com.vivo.push.util.t.d(r5, r0)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            java.security.PublicKey r1 = com.vivo.push.util.aa.a(r2)     // Catch: java.lang.Exception -> L8f java.lang.Throwable -> L98
            r4.close()     // Catch: java.lang.Exception -> L84
            if (r6 == 0) goto L84
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L84
            if (r0 < r3) goto L84
            r6.close()     // Catch: java.lang.Exception -> L84
        L84:
            return r1
        L85:
            r4.close()     // Catch: java.lang.Exception -> Lba
            if (r6 == 0) goto Lba
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lba
            if (r0 < r3) goto Lba
            goto Lb7
        L8f:
            r0 = move-exception
            goto L94
        L91:
            r0 = move-exception
            r6 = r8
            r4 = r8
        L94:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L98
            goto Lac
        L98:
            r1 = move-exception
            r8 = r4
            goto L9d
        L9b:
            r1 = move-exception
            r6 = r8
        L9d:
            if (r8 == 0) goto La2
            r8.close()     // Catch: java.lang.Exception -> Lab
        La2:
            if (r6 == 0) goto Lab
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lab
            if (r0 < r3) goto Lab
            r6.close()     // Catch: java.lang.Exception -> Lab
        Lab:
            throw r1
        Lac:
            if (r4 == 0) goto Lb1
            r4.close()     // Catch: java.lang.Exception -> Lba
        Lb1:
            if (r6 == 0) goto Lba
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lba
            if (r0 < r3) goto Lba
        Lb7:
            r6.close()     // Catch: java.lang.Exception -> Lba
        Lba:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ag.c(android.content.Context):java.security.PublicKey");
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00d7: IF  (r13 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:78:? (LINE:17170647), block:B:60:0x00d7 */
    public static boolean d(Context context) {
        ContentProviderClient contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient;
        ContentProviderClient contentProviderClient;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        Cursor cursor = null;
        try {
            try {
                try {
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            cursor.close();
                        } catch (Exception e2) {
                            t.a("Utility", "close", e2);
                            throw th;
                        }
                    }
                    if (contentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClient.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (Exception e3) {
                t.a("Utility", "close", e3);
            }
        } catch (Exception e4) {
            e = e4;
            contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient = null;
        } catch (Throwable th2) {
            throw th2;
        }
        if (context == null) {
            t.a("Utility", "context is null");
            return false;
        }
        String packageName = context.getPackageName();
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 0).versionCode;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = com.vivo.push.x.b;
            contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient = com_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient(contentResolver, uri);
            if (contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient != null) {
                try {
                    t.a("Utility", "client is null");
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient.query(uri, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"354", packageName, String.valueOf(i)}, null);
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                    }
                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst() && (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(com_vivo_push_util_ag_754788654_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "permission")) & 1) != 0) {
                        try {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            if (contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient != null && i2 >= 24) {
                                contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient.close();
                                return true;
                            }
                        } catch (Exception e5) {
                            t.a("Utility", "close", e5);
                        }
                        return true;
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    if (contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient != null && i2 >= 24) {
                        contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient.close();
                        return false;
                    }
                } catch (Exception e6) {
                    e = e6;
                    t.a("Utility", "isSupport", e);
                    if (0 != 0) {
                        cursor.close();
                    }
                    if (contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient.close();
                        return false;
                    }
                    return false;
                }
            }
            return false;
        }
        contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient = null;
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), com.vivo.push.x.b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"354", packageName, String.valueOf(i)}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            t.a("Utility", "cursor is null");
            if (contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient != null && i2 >= 24) {
                try {
                    contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient.close();
                    return false;
                } catch (Exception e7) {
                    t.a("Utility", "close", e7);
                }
            }
            return false;
        }
        if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
        }
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
        if (contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient != null) {
            contentProviderClientCom_vivo_push_util_ag_754788654_android_content_ContentResolver_acquireUnstableContentProviderClient.close();
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
    
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r12) throws com.vivo.push.util.VivoPushException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ag.b(android.content.Context):void");
    }

    public static Object a(String str, String str2) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField(str2).get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
    }

    public static String b(Context context, String str) {
        Object objA = a(context, str, "verification_status");
        if (objA != null) {
            return objA.toString();
        }
        return "";
    }

    public static int c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            int iA = (int) a(context, str);
            if (iA <= 0) {
                return g(context, str);
            }
            return iA;
        }
        t.a("Utility", "getClientSdkVersionCode() error, context is null or pkgName is empty");
        return 0;
    }

    public static String b(String str, String str2) {
        String str3;
        try {
            str3 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            str3 = str2;
        }
        if (str3 != null && str3.length() != 0) {
            return str3;
        }
        return str2;
    }

    public static void d(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() != null) {
                ServiceInfo[] serviceInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4).services;
                if (serviceInfoArr != null) {
                    for (String str2 : c) {
                        a(str2, serviceInfoArr, str);
                    }
                    return;
                }
                throw new VivoPushException("serviceInfos is null");
            }
            throw new VivoPushException("localPackageManager is null");
        } catch (Exception e2) {
            throw new VivoPushException(O.C("error ", e2.getMessage()));
        }
    }

    public static void e(Context context, String str) throws VivoPushException {
        if (e.length <= 0) {
            return;
        }
        try {
            if (context.getPackageManager() != null) {
                ActivityInfo[] activityInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 1).activities;
                if (activityInfoArr != null) {
                    for (String str2 : e) {
                        a(str2, activityInfoArr, str);
                    }
                    return;
                }
                throw new VivoPushException("activityInfos is null");
            }
            throw new VivoPushException("localPackageManager is null");
        } catch (Exception e2) {
            throw new VivoPushException(O.C("error ", e2.getMessage()));
        }
    }

    public static void f(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() != null) {
                ActivityInfo[] activityInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 2).receivers;
                if (activityInfoArr != null) {
                    for (String str2 : d) {
                        a(str2, activityInfoArr, str);
                    }
                    return;
                }
                throw new VivoPushException("receivers is null");
            }
            throw new VivoPushException("localPackageManager is null");
        } catch (Exception e2) {
            throw new VivoPushException(e2.getMessage());
        }
    }

    public static int g(Context context, String str) throws NumberFormatException {
        String string;
        int i = 0;
        if (context != null && !TextUtils.isEmpty(str)) {
            Object objA = a(context, str, "sdk_version_vivo");
            if (objA instanceof String) {
                string = (String) objA;
            } else if (objA instanceof Integer) {
                int iIntValue = ((Integer) objA).intValue();
                string = "";
                if (iIntValue > 0) {
                    return iIntValue;
                }
            } else {
                if (objA != null) {
                    string = objA.toString();
                }
                return i;
            }
            try {
                i = Integer.parseInt(string);
                return i;
            } catch (Exception e2) {
                t.a("Utility", "getClientSdkVersion: ".concat(String.valueOf(e2)));
            }
        } else {
            t.a("Utility", "getClientSdkVersion() error, context is null or pkgName is empty");
            return 0;
        }
    }

    public static long a(Context context, String str) {
        Object objA = a(context, str, "com.vivo.push.sdk_version");
        if (objA == null) {
            objA = a(context, str, "sdk_version");
        }
        if (objA != null) {
            try {
                return Long.parseLong(objA.toString());
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                t.a("Utility", "getSdkVersionCode error ", e2);
                return -1L;
            }
        }
        t.a("Utility", "getSdkVersionCode sdk version is null");
        return -1L;
    }

    public static boolean a(Context context, String str, boolean z) {
        String str2;
        Cursor cursor = null;
        try {
            try {
                try {
                    Uri uri = com.vivo.push.x.e;
                    String[] strArr = new String[2];
                    strArr[0] = str;
                    if (z) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    strArr[1] = str2;
                    Cursor cursorA = a(uri, "appPkgName = ? and agreePrivacyStatement = ? ", strArr, context);
                    if (cursorA == null) {
                        t.a("Utility", "cursor is null");
                        return false;
                    }
                    if (cursorA.moveToFirst()) {
                        boolean z2 = Boolean.parseBoolean(cursorA.getString(m1115x49447d7a(cursorA, "agreePrivacyStatement")));
                        try {
                            cursorA.close();
                            return z2;
                        } catch (Exception e2) {
                            t.a("Utility", "close", e2);
                            return z2;
                        }
                    }
                    cursorA.close();
                    return false;
                } catch (Exception e3) {
                    t.a("Utility", "syncAgreePrivacyStatement", e3);
                    if (0 != 0) {
                        cursor.close();
                        return false;
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        cursor.close();
                        throw th;
                    } catch (Exception e4) {
                        t.a("Utility", "close", e4);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            t.a("Utility", "close", e5);
        }
    }

    public static Object a(Context context, String str, String str2) {
        Object obj;
        Bundle bundle;
        Bundle bundle2 = null;
        if (context == null || str2 == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Map<String, Bundle> map = f;
            if (map != null && map.size() > 0 && (bundle = f.get(str)) != null) {
                obj = bundle.get(str2);
            } else {
                obj = null;
            }
            if (obj != null) {
                return obj;
            }
            try {
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128);
                if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                    bundle2 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData;
                }
                if (bundle2 != null) {
                    obj = bundle2.get(str2);
                }
                try {
                    if (f.size() <= 300) {
                        f.put(str, bundle2);
                        return obj;
                    }
                    return obj;
                } catch (Exception e2) {
                    e = e2;
                    bundle2 = obj;
                    t.a("Utility", "getMetaValue::".concat(String.valueOf(e)));
                    return bundle2;
                }
            } catch (Exception e3) {
                e = e3;
                bundle2 = obj;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00c3: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:76:? (LINE:67502275), block:B:58:0x00c3 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: Exception -> 0x00a0, all -> 0x00bd, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a0, blocks: (B:12:0x0026, B:24:0x0071, B:26:0x0077, B:14:0x0040, B:16:0x005f), top: B:70:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095 A[Catch: Exception -> 0x00b8, TRY_ENTER, TryCatch #5 {Exception -> 0x00b8, blocks: (B:35:0x0095, B:38:0x009c, B:46:0x00ab, B:48:0x00b0, B:50:0x00b4), top: B:75:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r15, java.lang.String r16, java.lang.String r17, long r18) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ag.a(android.content.Context, java.lang.String, java.lang.String, long):boolean");
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x007b: MOVE (r8 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:67567739), block:B:47:0x007b */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.database.Cursor a(android.net.Uri r13, java.lang.String r14, java.lang.String[] r15, android.content.Context r16) throws java.lang.Throwable {
        /*
            java.lang.String r3 = "close"
            r4 = 24
            java.lang.String r2 = "Utility"
            r8 = 0
            if (r16 != 0) goto Lf
            java.lang.String r0 = "context is null"
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            return r8
        Lf:
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            r10 = r15
            r9 = r14
            r7 = r13
            if (r5 < r4) goto L2d
            android.content.ContentResolver r0 = r16.getContentResolver()     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            android.content.ContentProviderClient r6 = m1114xaf744d05(r0, r7)     // Catch: java.lang.Throwable -> L62 java.lang.Exception -> L64
            if (r6 == 0) goto L2b
            java.lang.String r0 = "client is null"
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L7a
            r11 = r8
            android.database.Cursor r1 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L7a
            goto L2f
        L2b:
            r1 = r8
            goto L2f
        L2d:
            r6 = r8
            r1 = r8
        L2f:
            if (r1 != 0) goto L3f
            android.content.ContentResolver r11 = r16.getContentResolver()     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L7a
            r12 = r7
            r13 = r8
            r14 = r9
            r15 = r10
            r16 = r8
            android.database.Cursor r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L7a
        L3f:
            if (r1 != 0) goto L55
            java.lang.String r0 = "cursor is null"
            com.vivo.push.util.t.a(r2, r0)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L7a
            if (r6 == 0) goto L52
            if (r5 < r4) goto L52
            r6.close()     // Catch: java.lang.Exception -> L4e
            return r8
        L4e:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L52:
            return r8
        L53:
            r1 = move-exception
            goto L66
        L55:
            if (r6 == 0) goto L61
            if (r5 < r4) goto L61
            r6.close()     // Catch: java.lang.Exception -> L5d
            return r1
        L5d:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L61:
            return r1
        L62:
            r1 = move-exception
            goto L7c
        L64:
            r1 = move-exception
            r6 = r8
        L66:
            java.lang.String r0 = "queryContentResolver"
            com.vivo.push.util.t.a(r2, r0, r1)     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L79
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L75
            if (r0 < r4) goto L79
            r6.close()     // Catch: java.lang.Exception -> L75
            return r8
        L75:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L79:
            return r8
        L7a:
            r1 = move-exception
            r8 = r6
        L7c:
            if (r8 == 0) goto L8a
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L86
            if (r0 < r4) goto L8a
            r8.close()     // Catch: java.lang.Exception -> L86
            throw r1
        L86:
            r0 = move-exception
            com.vivo.push.util.t.a(r2, r3, r0)
        L8a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.ag.a(android.net.Uri, java.lang.String, java.lang.String[], android.content.Context):android.database.Cursor");
    }
}
