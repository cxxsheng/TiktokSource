package com.bytedance.mira.helper;

import X.C21714919rs;
import X.C444690HPc;
import X.C457700HqP;
import X.C457880Hqh;
import X.C458010Hqu;
import X.C458640Hrv;
import X.C458800HsB;
import X.C459140Hsj;
import X.RunnableC458730Hs4;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NativeLibHelper {
    public static String sHostAbi;
    public static Map<String, Integer> sAllSupportedAbiTypes = new HashMap();
    public static Pattern sLibSoPattern = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/([^/]+)/(lib[^/]+.so)?$");
    public static String sMostPreferredAbi = Build.SUPPORTED_ABIS[0];

    public static String getHostAbi() {
        String str = sHostAbi;
        if (str != null) {
            return str;
        }
        String strInferHostAbi = inferHostAbi();
        sHostAbi = strInferHostAbi;
        return strInferHostAbi;
    }

    public static String inferHostAbi() {
        String strInferHostAbiAuto = inferHostAbiAuto(null);
        if (strInferHostAbiAuto == null) {
            return inferHostAbiManual(null);
        }
        return strInferHostAbiAuto;
    }

    public static int getHostAbiBit() {
        return sAllSupportedAbiTypes.get(getHostAbi()).intValue();
    }

    static {
        sAllSupportedAbiTypes.put("arm64-v8a", 64);
        sAllSupportedAbiTypes.put("armeabi-v7a", 32);
        sAllSupportedAbiTypes.put("armeabi", 32);
        sAllSupportedAbiTypes.put("x86_64", 64);
        sAllSupportedAbiTypes.put("x86", 32);
        sAllSupportedAbiTypes.put("mips64", 64);
        sAllSupportedAbiTypes.put("mips", 32);
        sHostAbi = inferHostAbi();
    }

    public static long calculateFileCrc32(File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                CRC32 crc32 = new CRC32();
                byte[] bArr = new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP];
                while (true) {
                    int i = fileInputStream2.read(bArr, 0, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                    if (i != -1) {
                        crc32.update(bArr, 0, i);
                    } else {
                        long value = crc32.getValue();
                        C444690HPc.LIZ(fileInputStream2);
                        return value;
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                C444690HPc.LIZ(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Map<String, List<ZipEntry>> getAllSoZipEntries(ZipFile zipFile) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            try {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory() && patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(zipEntryNextElement.getName()).matches() && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                    String str = strArrSplit[strArrSplit.length - 2];
                    if (sAllSupportedAbiTypes.containsKey(str)) {
                        if (map.get(str) == null) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(zipEntryNextElement);
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeLibHelper entries.nextElement failed.");
                sb.append(zipFile.getName());
                MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb), th);
                C459140Hsj.LIZIZ().LIZJ(22997, 0, System.currentTimeMillis(), null, th);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NativeLibHelper getAllSoZipEntries, zipFile=");
        sb2.append(zipFile.getName());
        sb2.append(", soEntries=");
        sb2.append(map.toString());
        MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb2));
        return map;
    }

    public static Set<String> getNativeLibNames(ZipFile zipFile) {
        HashSet hashSet = new HashSet();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/([^/]+)/(lib[^/]+.so)?$").matcher(enumerationEntries.nextElement().getName());
                if (matcher.find() && matcher.groupCount() >= 1) {
                    String strGroup = matcher.group(1);
                    if (sAllSupportedAbiTypes.containsKey(strGroup)) {
                        hashSet.add(strGroup);
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeLibHelper entries.nextElement failed.");
                sb.append(zipFile.getName());
                MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb), th);
                C459140Hsj.LIZIZ().LIZJ(22997, 0, System.currentTimeMillis(), null, th);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NativeLibHelper getNativeLibNames, zipFile=");
        sb2.append(zipFile.getName());
        sb2.append(", soEntries=");
        sb2.append(hashSet.toString());
        MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb2));
        return hashSet;
    }

    public static Set<String> getNativeLibNamesNew(ZipFile zipFile) {
        HashSet hashSet = new HashSet();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            try {
                String name = enumerationEntries.nextElement().getName();
                if (name.startsWith("lib/")) {
                    Matcher matcher = sLibSoPattern.matcher(name);
                    if (matcher.find() && matcher.groupCount() >= 1) {
                        String strGroup = matcher.group(1);
                        if (sAllSupportedAbiTypes.containsKey(strGroup)) {
                            hashSet.add(strGroup);
                        }
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeLibHelper entries.nextElement failed.");
                sb.append(zipFile.getName());
                MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb), th);
                C459140Hsj.LIZIZ().LIZJ(22997, 0, System.currentTimeMillis(), null, th);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NativeLibHelper getNativeLibNamesNew, zipFile=");
        sb2.append(zipFile.getName());
        sb2.append(", soEntries=");
        sb2.append(hashSet.toString());
        MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb2));
        return hashSet;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static List<ZipEntry> getSupportSo(Map<String, List<ZipEntry>> map) {
        if (map != null && !map.isEmpty()) {
            LinkedList linkedList = new LinkedList();
            HashSet hashSet = new HashSet();
            String str = sHostAbi;
            if (str == null) {
                str = sMostPreferredAbi;
            }
            str.getClass();
            switch (str.hashCode()) {
                case -1073971299:
                    if (str.equals("mips64")) {
                        addCpuSos(map, "mips64", linkedList, hashSet);
                        return linkedList;
                    }
                    return linkedList;
                case -806050265:
                    if (str.equals("x86_64")) {
                        addCpuSos(map, "x86_64", linkedList, hashSet);
                        if (linkedList.size() == 0) {
                            addCpuSos(map, "arm64-v8a", linkedList, hashSet);
                            return linkedList;
                        }
                    }
                    return linkedList;
                case -738963905:
                    if (str.equals("armeabi")) {
                        addCpuSos(map, "armeabi", linkedList, hashSet);
                        return linkedList;
                    }
                    return linkedList;
                case 117110:
                    if (str.equals("x86")) {
                        addCpuSos(map, "x86", linkedList, hashSet);
                        if (linkedList.size() == 0) {
                            addCpuSos(map, "armeabi-v7a", linkedList, hashSet);
                            addCpuSos(map, "armeabi", linkedList, hashSet);
                            return linkedList;
                        }
                    }
                    return linkedList;
                case 3351711:
                    if (str.equals("mips")) {
                        addCpuSos(map, "mips", linkedList, hashSet);
                        return linkedList;
                    }
                    return linkedList;
                case 145444210:
                    if (str.equals("armeabi-v7a")) {
                        addCpuSos(map, "armeabi-v7a", linkedList, hashSet);
                        addCpuSos(map, "armeabi", linkedList, hashSet);
                        return linkedList;
                    }
                    return linkedList;
                case 1431565292:
                    if (str.equals("arm64-v8a")) {
                        addCpuSos(map, "arm64-v8a", linkedList, hashSet);
                        return linkedList;
                    }
                    return linkedList;
                default:
                    return linkedList;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074 A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:3:0x0005, B:12:0x005c, B:14:0x0074, B:16:0x0082, B:18:0x0096, B:11:0x0049), top: B:25:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096 A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:3:0x0005, B:12:0x005c, B:14:0x0074, B:16:0x0082, B:18:0x0096, B:11:0x0049), top: B:25:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String inferHostAbiAuto(org.json.JSONObject r6) {
        /*
            java.lang.String r3 = "primaryCpuAbi"
            java.lang.String r2 = "mira/so"
            android.content.Context r0 = com.bytedance.mira.Mira.LIZ     // Catch: java.lang.Exception -> Laa
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()     // Catch: java.lang.Exception -> Laa
            java.lang.Object r4 = X.C02TL.LIZIZ(r0, r3)     // Catch: java.lang.Exception -> Laa
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> Laa
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto, primaryCpuAbi="
            r1.append(r0)     // Catch: java.lang.Exception -> Laa
            r1.append(r4)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Laa
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> Laa
            X.RunnableC458730Hs4.LIZ(r3, r4, r6)     // Catch: java.lang.Exception -> Laa
            if (r4 == 0) goto Lb7
            boolean r0 = android.os.Process.is64Bit()     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L32
            r5 = 64
            goto L34
        L32:
            r5 = 32
        L34:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto, processMode="
            r1.append(r0)     // Catch: java.lang.Exception -> L49
            r1.append(r5)     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L49
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> L49
            goto L5c
        L48:
            r5 = 0
        L49:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto, processMode exception default="
            r1.append(r0)     // Catch: java.lang.Exception -> Laa
            r1.append(r5)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Laa
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> Laa
        L5c:
            java.lang.String r3 = "processMode"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = ""
            r1.append(r0)     // Catch: java.lang.Exception -> Laa
            r1.append(r5)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Laa
            X.RunnableC458730Hs4.LIZ(r3, r0, r6)     // Catch: java.lang.Exception -> Laa
            if (r5 == 0) goto L96
            java.util.Map<java.lang.String, java.lang.Integer> r0 = com.bytedance.mira.helper.NativeLibHelper.sAllSupportedAbiTypes     // Catch: java.lang.Exception -> Laa
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Exception -> Laa
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> Laa
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> Laa
            if (r0 != r5) goto Lb7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto2, sHostAbi="
            r1.append(r0)     // Catch: java.lang.Exception -> Laa
            r1.append(r4)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Laa
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> Laa
            return r4
        L96:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto1, sHostAbi="
            r1.append(r0)     // Catch: java.lang.Exception -> Laa
            r1.append(r4)     // Catch: java.lang.Exception -> Laa
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Laa
            com.bytedance.mira.log.MiraLogger.LJ(r2, r0)     // Catch: java.lang.Exception -> Laa
            return r4
        Laa:
            r1 = move-exception
            java.lang.String r0 = "NativeLibHelper inferHostAbiAuto failed!"
            com.bytedance.mira.log.MiraLogger.LIZIZ(r2, r0, r1)
            java.lang.String r1 = "autoError"
            java.lang.String r0 = "1"
            X.RunnableC458730Hs4.LIZ(r1, r0, r6)
        Lb7:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.helper.NativeLibHelper.inferHostAbiAuto(org.json.JSONObject):java.lang.String");
    }

    public static String inferHostAbiManual(JSONObject jSONObject) {
        HashSet hashSet;
        String[] strArr;
        try {
            ZipFile zipFile = new ZipFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Mira.LIZ.getPackageManager(), Mira.LIZ.getPackageName(), 0).applicationInfo.sourceDir));
            hashSet = new HashSet(getAllSoZipEntries(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                MiraLogger.LJ("mira/so", "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            strArr = Build.SUPPORTED_ABIS;
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/so", "NativeLibHelper inferHostAbiManual failed!", th);
            RunnableC458730Hs4.LIZ("manualError", ProfileManager.VERSION, jSONObject);
        }
        if (hashSet.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=");
            sb.append(strArr[0]);
            MiraLogger.LJ("mira/so", StringBuilderCache.release(sb));
            RunnableC458730Hs4.LIZ("supportedABI0", strArr[0], jSONObject);
            return strArr[0];
        }
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NativeLibHelper inferHostAbiManual, match cpuAbi=");
                sb2.append(str);
                MiraLogger.LJ("mira/so", StringBuilderCache.release(sb2));
                RunnableC458730Hs4.LIZ("matchCpuAbi", str, jSONObject);
                return str;
            }
        }
        String[] strArr2 = Build.SUPPORTED_ABIS;
        RunnableC458730Hs4.LIZ("defaultABI0", strArr2[0], jSONObject);
        return strArr2[0];
    }

    public static boolean isPluginApkMatchHostAbi(File file) {
        ZipFile zipFile;
        Set<String> nativeLibNames;
        boolean zContains;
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
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJJIJIIJIL) {
                nativeLibNames = getNativeLibNamesNew(zipFile);
            } else {
                nativeLibNames = getNativeLibNames(zipFile);
            }
            if (nativeLibNames.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeLibHelper isPluginApkMatchHostAbi [");
                zContains = true;
                sb.append(true);
                sb.append("] soEntries empty, ");
                sb.append(file);
                MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb));
            } else {
                zContains = nativeLibNames.contains(sHostAbi);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NativeLibHelper isPluginApkMatchHostAbi [");
                sb2.append(zContains);
                sb2.append("], ");
                sb2.append(file);
                MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb2));
            }
            try {
                zipFile.close();
                return zContains;
            } catch (IOException unused) {
                MiraLogger.LJ("mira/so", "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                return zContains;
            }
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            MiraLogger.LIZIZ("mira/so", "NativeLibHelper isPluginApkMatchHostAbi, get sourceApk ZipFile failed!", e);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                    return false;
                } catch (IOException unused2) {
                    MiraLogger.LJ("mira/so", "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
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
            } catch (IOException unused3) {
                MiraLogger.LJ("mira/so", "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0136 -> B:87:0x0139). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean deleteZipEntry(java.io.File r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.helper.NativeLibHelper.deleteZipEntry(java.io.File):boolean");
    }

    public static void copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        byte[] bArr = new byte[8192];
        while (true) {
            int i = bufferedInputStream.read(bArr, 0, 8192);
            if (-1 != i) {
                bufferedOutputStream.write(bArr, 0, i);
            } else {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                bufferedInputStream.close();
                return;
            }
        }
    }

    public static boolean unpackLibrary(String str, String str2) throws IOException {
        boolean zUnpackLibraryInnerLock;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(", pkg=");
        sb.append(str);
        sb.append(", soName=");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(str) && C457880Hqh.LIZ(str)) {
            Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJIIIZ && pluginLIZJ != null && pluginLIZJ.s) {
                return false;
            }
            int iLJFF = C457880Hqh.LJFF(str);
            String strLJII = C458640Hrv.LJII(str, iLJFF);
            File file = new File(strLJII, str2);
            File file2 = new File(C458640Hrv.LJIIL(iLJFF, str));
            Closeable closeable = null;
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append(".lock");
                final File file3 = new File(strLJII, StringBuilderCache.release(sb2));
                Closeable closeable2 = new Closeable(file3) { // from class: X.0HUf
                    public final FileOutputStream a;
                    public final FileLock b;

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() throws IOException {
                        try {
                            FileLock fileLock = this.b;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                        } finally {
                            this.a.close();
                        }
                    }

                    {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        this.a = fileOutputStream;
                        try {
                            FileLock fileLockLock = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).lock();
                            if (fileLockLock == null) {
                                fileOutputStream.close();
                            }
                            this.b = fileLockLock;
                        } catch (Throwable th) {
                            this.a.close();
                            throw th;
                        }
                    }
                };
                try {
                    synchronized (pluginLIZJ.B) {
                        zUnpackLibraryInnerLock = unpackLibraryInnerLock(file2, str2, file, strRelease);
                    }
                    C444690HPc.LIZ(closeable2);
                    return zUnpackLibraryInnerLock;
                } catch (Throwable unused) {
                    closeable = closeable2;
                    C444690HPc.LIZ(closeable);
                    return false;
                }
            } catch (Throwable unused2) {
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NativeLibHelper unpackLibrary, plugin unInstalled");
            sb3.append(strRelease);
            MiraLogger.LJ("mira/so", StringBuilderCache.release(sb3));
            return false;
        }
    }

    public static void copyNativeLib(File file, File file2, String str) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        try {
            Map<String, List<ZipEntry>> allSoZipEntries = getAllSoZipEntries(zipFile);
            boolean zContainsKey = allSoZipEntries.containsKey(sHostAbi);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NativeLibHelper copyNativeLib pre-verify-matchHostAbi[");
            sb.append(zContainsKey);
            sb.append("], pkg=");
            sb.append(str);
            MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb));
            if (zContainsKey) {
                List<ZipEntry> supportSo = getSupportSo(allSoZipEntries);
                if (supportSo != null && !supportSo.isEmpty()) {
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    Iterator<ZipEntry> it = supportSo.iterator();
                    while (it.hasNext()) {
                        copySoZipEntry(zipFile, it.next(), file2);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NativeLibHelper copyNativeLib, supportedSoEntries empty, pkg=");
                    sb2.append(str);
                    MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb2));
                }
            }
        } finally {
            zipFile.close();
        }
    }

    public static void copyNew(long j, InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP];
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
                crc32.update(bArr, 0, i);
            } finally {
                C444690HPc.LIZ(fileOutputStream);
                C444690HPc.LIZ(inputStream);
            }
        }
        fileOutputStream.flush();
        long value = crc32.getValue();
        if (value == j) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CRC32 mismatch: calculated=");
        sb.append(value);
        sb.append(", expected=");
        sb.append(j);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public static void copySoZipEntry(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        File file2 = new File(file, zipEntry.getName().substring(zipEntry.getName().lastIndexOf(File.separator) + 1));
        int i = 0;
        while (true) {
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeLibHelper copySoZipEntry, soZipEntry=");
                sb.append(zipEntry);
                sb.append(", targetSoFile=");
                sb.append(file2);
                MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb));
                C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
                if (c458800HsB != null && c458800HsB.LJJJJI) {
                    copyNew(zipEntry.getCrc(), zipFile.getInputStream(zipEntry), new FileOutputStream(file2));
                    return;
                } else {
                    copy(zipFile.getInputStream(zipEntry), new FileOutputStream(file2));
                    return;
                }
            } catch (IOException e) {
                if (i < 3) {
                    i++;
                } else {
                    throw e;
                }
            }
        }
    }

    public static void addCpuSos(Map<String, List<ZipEntry>> map, String str, List<ZipEntry> list, Set<String> set) {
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

    public static boolean unpackLibraryInnerLock(File file, String str, File file2, String str2) throws IOException {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file, 1);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib/");
                sb.append(getHostAbi());
                sb.append("/");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                ZipEntry entry = zipFile2.getEntry(strRelease);
                if (entry == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NativeLibHelper unpackLibrary zipEntry[");
                    sb2.append(strRelease);
                    sb2.append("] null, apk=");
                    sb2.append(file);
                    sb2.append(str2);
                    MiraLogger.LJ("mira/so", StringBuilderCache.release(sb2));
                    C444690HPc.LIZIZ(zipFile2);
                    C21714919rs.LIZ(file2);
                    return false;
                }
                if (file2.exists() && file2.canRead()) {
                    if (file2.length() == entry.getSize()) {
                        if (System.currentTimeMillis() - file2.lastModified() <= 3600000) {
                            if (calculateFileCrc32(file2) == entry.getCrc()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("NativeLibHelper unpackLibrary file is valid, no need to unpack");
                                sb3.append(str2);
                                MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb3));
                                C444690HPc.LIZIZ(zipFile2);
                                return true;
                            }
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("NativeLibHelper unpackLibrary file check failed, proceed to unpack");
                    sb4.append(str2);
                    MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb4));
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("NativeLibHelper unpackLibrary file not exists or not readable, proceed to unpack");
                    sb5.append(str2);
                    MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb5));
                }
                if (file2.exists()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("NativeLibHelper unpackLibrary delete exist soFile");
                    sb6.append(file2.getAbsolutePath());
                    sb6.append(str2);
                    MiraLogger.LJ("mira/so", StringBuilderCache.release(sb6));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                file2.createNewFile();
                inputStream = zipFile2.getInputStream(entry);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable unused) {
                    fileOutputStream = null;
                }
                try {
                    long crc = entry.getCrc();
                    CRC32 crc32 = new CRC32();
                    byte[] bArr = new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP];
                    while (true) {
                        int i = inputStream.read(bArr, 0, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                        if (i <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        crc32.update(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    long value = crc32.getValue();
                    if (value != crc) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("NativeLibHelper unpackLibrary throwable, apk=");
                        sb7.append(file);
                        sb7.append(str2);
                        sb7.append(" >>> CRC32 mismatch: calculated=");
                        sb7.append(value);
                        sb7.append(", expected=");
                        sb7.append(crc);
                        MiraLogger.LJ("mira/so", StringBuilderCache.release(sb7));
                        C444690HPc.LIZ(inputStream);
                        C444690HPc.LIZ(fileOutputStream);
                        C444690HPc.LIZIZ(zipFile2);
                        C21714919rs.LIZ(file2);
                        return false;
                    }
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("NativeLibHelper unpackLibrary success apk=");
                    sb8.append(file);
                    sb8.append(str2);
                    MiraLogger.LIZJ("mira/so", StringBuilderCache.release(sb8));
                    C444690HPc.LIZ(inputStream);
                    C444690HPc.LIZ(fileOutputStream);
                    C444690HPc.LIZIZ(zipFile2);
                    return true;
                } catch (Throwable unused2) {
                    zipFile = zipFile2;
                    try {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("NativeLibHelper unpackLibrary throwable, apk=");
                        sb9.append(file);
                        sb9.append(str2);
                        MiraLogger.LJ("mira/so", StringBuilderCache.release(sb9));
                        return false;
                    } finally {
                        C444690HPc.LIZ(inputStream);
                        C444690HPc.LIZ(fileOutputStream);
                        C444690HPc.LIZIZ(zipFile);
                        C21714919rs.LIZ(file2);
                    }
                }
            } catch (Throwable unused3) {
                inputStream = null;
                fileOutputStream = null;
            }
        } catch (Throwable unused4) {
            inputStream = null;
            fileOutputStream = null;
        }
    }
}
