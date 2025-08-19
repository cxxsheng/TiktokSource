package com.xiaomi.clientreport.processor;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.push.v;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class e {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.util.HashMap<java.lang.String, java.lang.String> r8, java.lang.String r9, long r10, long r12) {
        /*
            java.lang.Object r1 = r8.get(r9)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r5 = "#"
            if (r0 == 0) goto L23
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r10)
            r0.append(r5)
            r0.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r8.put(r9, r0)
            return
        L23:
            long[] r1 = m1134a(r1)
            if (r1 == 0) goto L50
            r0 = 0
            r6 = r1[r0]
            r3 = 0
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 <= 0) goto L50
            r0 = 1
            r1 = r1[r0]
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 < 0) goto L50
            long r10 = r10 + r6
            long r12 = r12 + r1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r10)
            r0.append(r5)
            r0.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L4c:
            r8.put(r9, r0)
            return
        L50:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r10)
            r0.append(r5)
            r0.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.clientreport.processor.e.a(java.util.HashMap, java.lang.String, long, long):void");
    }

    /* renamed from: a, reason: collision with other method in class */
    public static long[] m1134a(String str) {
        long[] jArr = new long[2];
        try {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length >= 2) {
                jArr[0] = Long.parseLong(strArrSplit[0].trim());
                jArr[1] = Long.parseLong(strArrSplit[1].trim());
            }
            return jArr;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String[] m1135a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("#");
    }

    public static String a(PerfClientReport perfClientReport) {
        return perfClientReport.production + "#" + perfClientReport.clientInterfaceId + "#" + perfClientReport.reportType + "#" + perfClientReport.code;
    }

    public static PerfClientReport a(String str) {
        PerfClientReport blankInstance = null;
        try {
            String[] strArrM1135a = m1135a(str);
            if (strArrM1135a != null && strArrM1135a.length >= 4 && !TextUtils.isEmpty(strArrM1135a[0]) && !TextUtils.isEmpty(strArrM1135a[1]) && !TextUtils.isEmpty(strArrM1135a[2]) && !TextUtils.isEmpty(strArrM1135a[3])) {
                blankInstance = PerfClientReport.getBlankInstance();
                blankInstance.production = Integer.parseInt(strArrM1135a[0]);
                blankInstance.clientInterfaceId = strArrM1135a[1];
                blankInstance.reportType = Integer.parseInt(strArrM1135a[2]);
                blankInstance.code = Integer.parseInt(strArrM1135a[3]);
                return blankInstance;
            }
        } catch (Exception unused) {
            com.xiaomi.channel.commonutils.logger.b.c("parse per key error");
        }
        return blankInstance;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static HashMap<String, String> m1133a(String str) throws Throwable {
        HashMap<String, String> map = new HashMap<>();
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                String[] strArrSplit = line.split("%%%");
                                if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                                    map.put(strArrSplit[0], strArrSplit[1]);
                                }
                            } else {
                                v.a(bufferedReader2);
                                return map;
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                            v.a(bufferedReader);
                            return map;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            v.a(bufferedReader);
                            throw th;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return map;
        }
    }

    public static PerfClientReport a(PerfClientReport perfClientReport, String str) {
        long[] jArrM1134a;
        if (perfClientReport == null || (jArrM1134a = m1134a(str)) == null) {
            return null;
        }
        perfClientReport.perfCounts = jArrM1134a[0];
        perfClientReport.perfLatencies = jArrM1134a[1];
        return perfClientReport;
    }

    public static void a(String str, com.xiaomi.clientreport.data.a[] aVarArr) throws IOException {
        RandomAccessFile randomAccessFile;
        if (aVarArr != null && aVarArr.length > 0 && !TextUtils.isEmpty(str)) {
            FileLock fileLockLock = null;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".lock");
                File file = new File(StringBuilderCache.release(sb));
                v.m1844a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Throwable unused) {
                randomAccessFile = null;
            }
            try {
                fileLockLock = randomAccessFile.getChannel().lock();
                HashMap<String, String> mapM1133a = m1133a(str);
                for (com.xiaomi.clientreport.data.a aVar : aVarArr) {
                    if (aVar != null) {
                        String strA = a((PerfClientReport) aVar);
                        long j = ((PerfClientReport) aVar).perfCounts;
                        long j2 = ((PerfClientReport) aVar).perfLatencies;
                        if (!TextUtils.isEmpty(strA) && j > 0 && j2 >= 0) {
                            a(mapM1133a, strA, j, j2);
                        }
                    }
                }
                a(str, mapM1133a);
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e) {
                        e = e;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        v.a(randomAccessFile);
                    }
                }
            } catch (Throwable unused2) {
                try {
                    com.xiaomi.channel.commonutils.logger.b.c("failed to write perf to file ");
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e2) {
                            e = e2;
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                            v.a(randomAccessFile);
                        }
                    }
                    v.a(randomAccessFile);
                } catch (Throwable th) {
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e3) {
                            com.xiaomi.channel.commonutils.logger.b.a(e3);
                        }
                    }
                    v.a(randomAccessFile);
                    throw th;
                }
            }
            v.a(randomAccessFile);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2 A[PHI: r4
      0x00f2: PHI (r4v6 java.io.File) = (r4v5 java.io.File), (r4v7 java.io.File) binds: [B:73:0x00f0, B:28:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<java.lang.String> a(android.content.Context r8, java.lang.String r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.clientreport.processor.e.a(android.content.Context, java.lang.String):java.util.List");
    }

    public static void a(String str, HashMap<String, String> map) throws Throwable {
        BufferedWriter bufferedWriter;
        if (!TextUtils.isEmpty(str) && map != null && map.size() != 0) {
            File file = new File(str);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    try {
                        for (String str2 : map.keySet()) {
                            String str3 = map.get(str2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append("%%%");
                            sb.append(str3);
                            bufferedWriter.write(StringBuilderCache.release(sb));
                            bufferedWriter.newLine();
                        }
                    } catch (Exception e) {
                        e = e;
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        v.a(bufferedWriter);
                    }
                } catch (Throwable th) {
                    th = th;
                    v.a(bufferedWriter);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedWriter = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
                v.a(bufferedWriter);
                throw th;
            }
            v.a(bufferedWriter);
        }
    }
}
