package com.bytedance.pangle.d;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.h;
import com.bytedance.pangle.util.i;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    public static String a;
    public static Map<String, Integer> b;

    public static boolean a(Map<String, List<ZipEntry>> map, String str) {
        if (TextUtils.equals(str, "armeabi") || TextUtils.equals(str, "armeabi-v7a")) {
            return map.containsKey("armeabi") || map.containsKey("armeabi-v7a");
        }
        return map.containsKey(str);
    }

    public static String a() throws JSONException {
        String str = a;
        if (str != null) {
            return str;
        }
        String strC = c();
        a = strC;
        return strC;
    }

    public static String c() throws JSONException {
        JSONObject jSONObjectD = d();
        String strA = a(jSONObjectD);
        if (strA == null) {
            return b(jSONObjectD);
        }
        return strA;
    }

    public static int b() throws JSONException {
        return b.get(a()).intValue();
    }

    public static JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("primaryCpuAbi", "0");
            jSONObject.put("processMode", "0");
            jSONObject.put("supportedABI0", "0");
            jSONObject.put("matchCpuAbi", "0");
            jSONObject.put("defaultABI0", "0");
            jSONObject.put("defaultABI", "0");
            jSONObject.put("autoError", "0");
            jSONObject.put("manualError", "0");
            return jSONObject;
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    static {
        HashMap map = new HashMap();
        b = map;
        map.put("arm64-v8a", 64);
        b.put("armeabi-v7a", 32);
        b.put("armeabi", 32);
        b.put("x86_64", 64);
        b.put("x86", 32);
        b.put("mips64", 64);
        b.put("mips", 32);
        a = c();
    }

    public static boolean b(File file) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (Throwable th) {
                th = th;
                if (zipFile2 != null) {
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/[^/]+/lib[^/]+.so$");
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory() && patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(zipEntryNextElement.getName()).matches()) {
                    try {
                        zipFile.close();
                        return true;
                    } catch (IOException unused) {
                        ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                        return true;
                    }
                }
            }
            try {
                zipFile.close();
                return false;
            } catch (IOException unused2) {
                ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                return false;
            }
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            CatcherTrace.reportThrowable(e, "c.b.pan24.d.b", "b", "java/io/IOException", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/so_pangle", "NativeLibHelper hasNativeLib, get sourceApk ZipFile failed!", e);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                    return false;
                } catch (IOException unused3) {
                    ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            try {
                zipFile2.close();
                throw th;
            } catch (IOException unused4) {
                ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005e A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:4:0x000b, B:13:0x0052, B:15:0x005e, B:17:0x006c, B:19:0x0076, B:12:0x0045), top: B:26:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:4:0x000b, B:13:0x0052, B:15:0x005e, B:17:0x006c, B:19:0x0076, B:12:0x0045), top: B:26:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(org.json.JSONObject r6) throws org.json.JSONException {
        /*
            java.lang.String r3 = "primaryCpuAbi"
            java.lang.String r5 = "Zeus/so_pangle"
            boolean r0 = com.bytedance.pangle.util.i.a()
            if (r0 == 0) goto L96
            android.app.Application r0 = com.bytedance.pangle.Zeus.getAppApplication()     // Catch: java.lang.Exception -> L80
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()     // Catch: java.lang.Exception -> L80
            java.lang.Object r2 = com.bytedance.pangle.util.FieldUtils.readField(r0, r3)     // Catch: java.lang.Exception -> L80
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = "NativeLibHelper inferHostAbiAuto, primaryCpuAbi="
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L80
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Exception -> L80
            com.bytedance.pangle.log.ZeusLogger.w(r5, r0)     // Catch: java.lang.Exception -> L80
            a(r6, r3, r2)     // Catch: java.lang.Exception -> L80
            if (r2 == 0) goto L96
            boolean r0 = android.os.Process.is64Bit()     // Catch: java.lang.Exception -> L44
            if (r0 == 0) goto L34
            r3 = 64
            goto L36
        L34:
            r3 = 32
        L36:
            java.lang.String r1 = "NativeLibHelper inferHostAbiAuto, processMode="
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Exception -> L45
            com.bytedance.pangle.log.ZeusLogger.w(r5, r0)     // Catch: java.lang.Exception -> L45
            goto L52
        L44:
            r3 = 0
        L45:
            java.lang.String r1 = "NativeLibHelper inferHostAbiAuto, processMode exception default="
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L80
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Exception -> L80
            com.bytedance.pangle.log.ZeusLogger.w(r5, r0)     // Catch: java.lang.Exception -> L80
        L52:
            java.lang.String r1 = "processMode"
            java.lang.String r0 = java.lang.String.valueOf(r3)     // Catch: java.lang.Exception -> L80
            a(r6, r1, r0)     // Catch: java.lang.Exception -> L80
            if (r3 == 0) goto L76
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.bytedance.pangle.d.b.b     // Catch: java.lang.Exception -> L80
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Exception -> L80
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L80
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L80
            if (r0 != r3) goto L96
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto2, sHostAbi="
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Exception -> L80
            com.bytedance.pangle.log.ZeusLogger.w(r5, r0)     // Catch: java.lang.Exception -> L80
            return r2
        L76:
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto1, sHostAbi="
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Exception -> L80
            com.bytedance.pangle.log.ZeusLogger.w(r5, r0)     // Catch: java.lang.Exception -> L80
            return r2
        L80:
            r4 = move-exception
            java.lang.String r3 = "a"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r0 = "c.b.pan24.d.b"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r3, r2, r1)
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto failed!"
            com.bytedance.pangle.log.ZeusLogger.errReport(r5, r0, r4)
            java.lang.String r0 = "autoError"
            a(r6, r0, r1)
        L96:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.d.b.a(org.json.JSONObject):java.lang.String");
    }

    public static String b(JSONObject jSONObject) throws JSONException {
        HashSet hashSet;
        String[] strArr;
        try {
            ZipFile zipFile = new ZipFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Zeus.getAppApplication().getPackageManager(), Zeus.getAppApplication().getPackageName(), 0).applicationInfo.sourceDir));
            hashSet = new HashSet(a(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            if (i.a()) {
                strArr = Build.SUPPORTED_ABIS;
            } else {
                strArr = new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.d.b", "b", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/so_pangle", "NativeLibHelper inferHostAbiManual failed!", th);
            a(jSONObject, "manualError", ProfileManager.VERSION);
        }
        if (hashSet.isEmpty()) {
            ZeusLogger.w("Zeus/so_pangle", O.C("NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=", strArr[0]));
            a(jSONObject, "supportedABI0", strArr[0]);
            return strArr[0];
        }
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper inferHostAbiManual, match cpuAbi=".concat(String.valueOf(str)));
                a(jSONObject, "matchCpuAbi", str);
                return str;
            }
        }
        if (i.a()) {
            String[] strArr2 = Build.SUPPORTED_ABIS;
            a(jSONObject, "defaultABI0", strArr2[0]);
            return strArr2[0];
        }
        String str2 = Build.CPU_ABI;
        a(jSONObject, "defaultABI", str2);
        return str2;
    }

    public static com.bytedance.pangle.util.e<Boolean, Map<String, List<ZipEntry>>> a(File file) throws Throwable {
        ZipFile zipFile;
        boolean zA;
        HashMap map = new HashMap();
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (zipFile2 != null) {
            }
            throw th;
        }
        try {
            map.putAll(a(zipFile));
            if (map.isEmpty()) {
                ZeusLogger.i("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi [true] soEntries empty, ".concat(String.valueOf(file)));
                zA = true;
            } else {
                zA = a(map, a);
                if (zA) {
                    ZeusLogger.i("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi [" + zA + "], " + file);
                } else {
                    ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi [" + zA + "], " + file);
                }
            }
            com.bytedance.pangle.util.e<Boolean, Map<String, List<ZipEntry>>> eVar = new com.bytedance.pangle.util.e<>(Boolean.valueOf(zA), map);
            try {
                zipFile.close();
                return eVar;
            } catch (IOException unused) {
                ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                return eVar;
            }
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            CatcherTrace.reportThrowable(e, "c.b.pan24.d.b", "a", "java/io/IOException", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi, get sourceApk ZipFile failed!", e);
            com.bytedance.pangle.util.e<Boolean, Map<String, List<ZipEntry>>> eVar2 = new com.bytedance.pangle.util.e<>(Boolean.FALSE, map);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                    return eVar2;
                } catch (IOException unused2) {
                    ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                    return eVar2;
                }
            }
            return eVar2;
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            try {
                zipFile2.close();
                throw th;
            } catch (IOException unused3) {
                ZeusLogger.w("Zeus/so_pangle", "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                throw th;
            }
        }
    }

    public static Map<String, List<ZipEntry>> a(ZipFile zipFile) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory() && !zipEntryNextElement.getName().contains("../") && zipEntryNextElement.getName().startsWith("lib/") && patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(zipEntryNextElement.getName()).matches() && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                String str = strArrSplit[strArrSplit.length - 2];
                if (b.containsKey(str)) {
                    if (map.get(str) == null) {
                        map.put(str, new LinkedList());
                    }
                    ((List) map.get(str)).add(zipEntryNextElement);
                }
            }
        }
        ZeusLogger.i("Zeus/so_pangle", O.C("NativeLibHelper getAllSoZipEntries, zipFile=", zipFile.getName(), ", soEntries=", map.toString()));
        return map;
    }

    public static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void a(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        String name = zipEntry.getName();
        if (name.contains("..")) {
            return;
        }
        File file2 = new File(file, name.substring(name.lastIndexOf(File.separator) + 1));
        int i = 0;
        while (true) {
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            try {
                ZeusLogger.i("Zeus/install_pangle", "NativeLibHelper copySoZipEntry, soZipEntry=" + zipEntry + ", targetSoFile=" + file2);
                g.a(zipFile.getInputStream(zipEntry), new FileOutputStream(file2));
                return;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.d.b", "a", "java/io/IOException", ProfileManager.VERSION);
                if (i < 3) {
                    i++;
                } else {
                    throw e;
                }
            }
        }
    }

    public static void a(Map<String, List<ZipEntry>> map, String str, List<ZipEntry> list, Set<String> set) {
        List<ZipEntry> list2 = map.get(str);
        if (list2 != null && list2.size() != 0) {
            for (ZipEntry zipEntry : list2) {
                String strSubstring = zipEntry.getName().substring(zipEntry.getName().lastIndexOf(File.separator) + 1);
                if (!set.contains(strSubstring)) {
                    list.add(zipEntry);
                    set.add(strSubstring);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void a(File file, File file2, String str, Map<String, List<ZipEntry>> map) throws IOException {
        Plugin plugin = Zeus.getPlugin(str);
        if (plugin.mSharedHostSos.size() != 0) {
            ArrayList arrayList = new ArrayList(plugin.mSharedHostSos);
            String str2 = Zeus.getAppApplication().getApplicationInfo().nativeLibraryDir;
            if (!TextUtils.isEmpty(str2)) {
                String[] strArrSplit = str2.split(File.pathSeparator);
                for (String str3 : plugin.mSharedHostSos) {
                    for (String str4 : strArrSplit) {
                        File file3 = new File(str4, str3);
                        if (arrayList.contains(str3) && file3.exists()) {
                            h.a(file3.getAbsolutePath(), new File(file2, str3).getAbsolutePath());
                            ZeusLogger.i("Zeus/install_pangle", "NativeLibHelper copySoFromHost, hostSoPath=" + file3.getAbsolutePath());
                            arrayList.remove(str3);
                        }
                    }
                }
            }
        }
        ZipFile zipFile = new ZipFile(file);
        if (map == null) {
            try {
                map = a(zipFile);
            } finally {
                zipFile.close();
            }
        }
        boolean zA = a(map, a);
        ZeusLogger.i("Zeus/so_pangle", "NativeLibHelper copyNativeLib pre-verify-matchHostAbi[" + zA + "], pkg=" + str);
        if (zA) {
            if (map != null && !map.isEmpty()) {
                LinkedList linkedList = new LinkedList();
                HashSet hashSet = new HashSet();
                String str5 = a;
                switch (str5.hashCode()) {
                    case -1073971299:
                        if (str5.equals("mips64")) {
                            a(map, "mips64", linkedList, hashSet);
                            break;
                        }
                        break;
                    case -806050265:
                        if (str5.equals("x86_64")) {
                            a(map, "x86_64", linkedList, hashSet);
                            break;
                        }
                        break;
                    case -738963905:
                        if (str5.equals("armeabi")) {
                            a(map, "armeabi", linkedList, hashSet);
                            a(map, "armeabi-v7a", linkedList, hashSet);
                            break;
                        }
                        break;
                    case 117110:
                        if (str5.equals("x86")) {
                            a(map, "x86", linkedList, hashSet);
                            break;
                        }
                        break;
                    case 3351711:
                        if (str5.equals("mips")) {
                            a(map, "mips", linkedList, hashSet);
                            break;
                        }
                        break;
                    case 145444210:
                        if (str5.equals("armeabi-v7a")) {
                            a(map, "armeabi-v7a", linkedList, hashSet);
                            a(map, "armeabi", linkedList, hashSet);
                            break;
                        }
                        break;
                    case 1431565292:
                        if (str5.equals("arm64-v8a")) {
                            a(map, "arm64-v8a", linkedList, hashSet);
                            break;
                        }
                        break;
                }
                if (!linkedList.isEmpty()) {
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        a(zipFile, (ZipEntry) it.next(), file2);
                    }
                }
            }
            ZeusLogger.i("Zeus/install_pangle", "NativeLibHelper copyNativeLib, supportedSoEntries empty, pkg=".concat(String.valueOf(str)));
        }
    }
}
