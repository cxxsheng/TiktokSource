package com.bytedance.crash.upload;

import X.C0IPV;
import X.C1264990iuk;
import X.C1265320ivH;
import X.C1265410ivQ;
import X.C1265480ivX;
import X.C1265600ivj;
import X.C1266000iwN;
import X.C1266010iwO;
import X.C1266030iwQ;
import X.InterfaceC1264850iuW;
import X.InterfaceC1264860iuX;
import X.InterfaceC1264900iub;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CrashUploader {
    public static InterfaceC1264850iuW sRequestIntercept;
    public static InterfaceC1264860iuX sRequestPermission;
    public static InterfaceC1264900iub sUrlConnectionInterceptor;

    public static boolean checkPermission(String str, String str2, String str3, String str4, String str5, byte[] bArr, File file, List<String> list) {
        return true;
    }

    public static InterfaceC1264850iuW getRequestIntercept() {
        return null;
    }

    public static void setRequestIntercept(InterfaceC1264850iuW interfaceC1264850iuW) {
    }

    public static void setRequestPermission(InterfaceC1264860iuX interfaceC1264860iuX) {
    }

    public static void setUrlConnectionInterceptor(InterfaceC1264900iub interfaceC1264900iub) {
    }

    public static String getJavaUploadUrl() {
        return NetConfig.getJavaCrashUploadUrl();
    }

    public static HttpURLConnection getUrlConnection(URL url) {
        return (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url);
    }

    public static byte[] doGet(String str) {
        return executeRequest(str, null, "gzip", "GET", false, false).LIZLLL;
    }

    public static boolean uploadCommonFilesZip(File file) {
        C1265600ivj appMonitor = MonitorManager.getAppMonitor();
        if (appMonitor == null) {
            return false;
        }
        return uploadCommonFilesZip(NetConfig.getAlogUploadUrl(), appMonitor.getAppId(), appMonitor.getDeviceId("0"), C1264990iuk.LIZJ().getPackageName(), file);
    }

    public static byte[] wrapDeflateData(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] wrapGzipData(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "wrapGzipData", "java/lang/Throwable", ProfileManager.VERSION);
                gZIPOutputStream.close();
                return null;
            } catch (Throwable th2) {
                gZIPOutputStream.close();
                throw th2;
            }
        }
    }

    public static byte[] getResponse(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
        GZIPInputStream gZIPInputStream;
        byte[] bArrLIZ;
        InputStream inputStream = null;
        try {
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
        } catch (Exception e) {
            e = e;
            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                try {
                    gZIPInputStream = new GZIPInputStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPInputStream = null;
                }
                try {
                    bArrLIZ = C1266010iwO.LIZ(gZIPInputStream);
                    C1266030iwQ.LIZ(gZIPInputStream);
                } catch (Throwable th3) {
                    th = th3;
                    C1266030iwQ.LIZ(gZIPInputStream);
                    throw th;
                }
            } else {
                bArrLIZ = C1266010iwO.LIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
            }
            C1265480ivX.LIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
            return bArrLIZ;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "gres1", "java/lang/Exception", ProfileManager.VERSION);
            C1265480ivX.LIZ(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
            return null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream;
            C1265480ivX.LIZ(inputStream);
            throw th;
        }
    }

    public static boolean uploadRaphealFile(File file) {
        try {
            return uploadRawFile("raphael", NetConfig.getNativeMemUrl(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(Header.createEventHeader(MonitorManager.getAppMonitor(), new Date(file.lastModified()).getTime(), CrashType.ENSURE, Process.myPid()).getJson()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("event_type", "raphael_file").put("timestamp", System.currentTimeMillis())), file);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "uploadRaphealFile", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean uploadCommonFile(File file) {
        C1265600ivj appMonitor;
        if (file == null || !file.exists() || (appMonitor = MonitorManager.getAppMonitor()) == null) {
            return false;
        }
        String alogUploadUrl = NetConfig.getAlogUploadUrl();
        String appId = appMonitor.getAppId();
        String deviceId = appMonitor.getDeviceId("0");
        String packageName = C1264990iuk.LIZJ().getPackageName();
        try {
            C1266000iwN c1266000iwN = new C1266000iwN(alogUploadUrl, false);
            c1266000iwN.LJ("aid", appId, false);
            c1266000iwN.LJ("device_id", deviceId, false);
            c1266000iwN.LJ("os", "Android", false);
            c1266000iwN.LJ("process_name", packageName, false);
            HashMap map = new HashMap();
            map.put("logtype", "common");
            map.put(Scene.SCENE_SERVICE, "common");
            c1266000iwN.LIZLLL(file.getName(), map);
            c1266000iwN.LIZ(file);
            c1266000iwN.LJFF("custom_common_file");
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "uploadCommonFile", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!c1266000iwN.LJI().LIZ()) {
                return false;
            }
            return true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.up.CrashUploader", "uploadCommonFile", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return false;
        }
    }

    public static C0IPV getQuotaState(String str, String str2) {
        return uploadCrashLog(str, str2, false);
    }

    public static C0IPV getResponse(int i, String str) {
        JSONObject jSONObject;
        C0IPV c0ipv = new C0IPV(i);
        if (i != 200) {
            c0ipv.LIZ = 207;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "gres1", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
            c0ipv.LIZ = 207;
        }
        c0ipv.LIZIZ(jSONObject);
        c0ipv.LIZLLL = str.getBytes();
        return c0ipv;
    }

    public static boolean uploadEvent(String str, JSONArray jSONArray) {
        if (!TextUtils.isEmpty(str) && !C1265410ivQ.LJI(jSONArray)) {
            try {
                return doPost(str, jSONArray.toString().getBytes(), CompressType.GZIP, true).LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "uploadEvent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static C0IPV uploadJavaCrashLog(String str, String str2) {
        try {
            str2.toString();
            if (doPost(str, str2.getBytes(), CompressType.GZIP, true).LIZ()) {
                return new C0IPV(0);
            }
            return new C0IPV(207);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "uploadJavaCrashLog", "java/io/IOException", ProfileManager.VERSION);
            return new C0IPV(207);
        }
    }

    public static boolean uploadEvent(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && !C1265410ivQ.LJII(jSONObject)) {
            try {
                return doPost(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), CompressType.GZIP, true).LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "uploadEvent", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        public final int nativeInt;

        CompressType(int i) {
            this.nativeInt = i;
        }
    }

    public static boolean uploadNativeExceptionLog(String str, String str2, File... fileArr) {
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            arrayList.add(file);
        }
        return uploadCrashLogWithAttachment("ensure_zip", str, str2, arrayList).LIZ();
    }

    public static C0IPV uploadCrashLog(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return doPost(str, str2.getBytes(), CompressType.GZIP, z);
            }
            return new C0IPV(201);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "uploadCrashLog", "java/lang/Throwable", ProfileManager.VERSION);
            return new C0IPV(th);
        }
    }

    public static C0IPV uploadNativeCrashLog(String str, String str2, File... fileArr) {
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            arrayList.add(file);
        }
        if (uploadCrashLogWithAttachment("unknown_old", str, str2, arrayList).LIZ()) {
            return new C0IPV(0);
        }
        return new C0IPV(207);
    }

    public static C0IPV uploadCrashLogWithAttachment(String str, String str2, String str3, List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().getAbsolutePath();
        }
        try {
            long jLIZIZ = C1265320ivH.LIZIZ(null, new URL(str2));
            if (jLIZIZ < 0) {
                return new C0IPV(213);
            }
            if (jLIZIZ > 0) {
                return new C0IPV(214);
            }
            C1266000iwN c1266000iwN = new C1266000iwN(UploaderUrl.urlAppendParam(str2, "have_dump=true&encrypt=true"), true);
            c1266000iwN.LJ("json", str3, true);
            c1266000iwN.LIZJ(list);
            c1266000iwN.LJFF(str);
            return c1266000iwN.LJI();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "uploadCrashLogWithAttachment", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            e.toString();
            return new C0IPV(207);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0IPV doPost(java.lang.String r5, byte[] r6, com.bytedance.crash.upload.CrashUploader.CompressType r7, boolean r8) throws java.io.IOException {
        /*
            r3 = r5
            if (r3 == 0) goto L91
            if (r6 == 0) goto L91
            int r2 = r6.length
            com.bytedance.crash.upload.CrashUploader$CompressType r0 = com.bytedance.crash.upload.CrashUploader.CompressType.GZIP
            r1 = 128(0x80, float:1.794E-43)
            r5 = 0
            if (r0 != r7) goto L1f
            if (r2 <= r1) goto L1f
            byte[] r6 = wrapGzipData(r6)
            java.lang.String r5 = "gzip"
        L15:
            if (r6 != 0) goto L2c
            X.0IPV r1 = new X.0IPV
            r0 = 202(0xca, float:2.83E-43)
            r1.<init>(r0)
            return r1
        L1f:
            com.bytedance.crash.upload.CrashUploader$CompressType r0 = com.bytedance.crash.upload.CrashUploader.CompressType.DEFLATER
            if (r0 != r7) goto L2c
            if (r2 <= r1) goto L2c
            byte[] r6 = wrapDeflateData(r6)
            java.lang.String r5 = "deflate"
            goto L15
        L2c:
            r8 = r8
            if (r8 == 0) goto L8f
            X.0iuS r0 = X.C1264610iu8.LIZLLL
            r0.getClass()
            int r0 = r6.length
            byte[] r4 = com.bytedance.frameworks.core.encrypt.TTEncryptUtils.encrypt(r6, r0)
            if (r4 == 0) goto L8f
            java.net.URL r0 = new java.net.URL
            r0.<init>(r3)
            java.lang.String r0 = r0.getQuery()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L78
            java.lang.String r1 = "?"
            boolean r0 = r3.endsWith(r1)
            if (r0 != 0) goto L60
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L60:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "tt_data=a"
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L70:
            java.lang.String r6 = "POST"
            r7 = 1
            X.0IPV r0 = executeRequest(r3, r4, r5, r6, r7, r8)
            return r0
        L78:
            java.lang.String r1 = "&"
            boolean r0 = r3.endsWith(r1)
            if (r0 != 0) goto L60
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L60
        L8f:
            r4 = r6
            goto L70
        L91:
            X.0IPV r1 = new X.0IPV
            r0 = 201(0xc9, float:2.82E-43)
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.upload.CrashUploader.doPost(java.lang.String, byte[], com.bytedance.crash.upload.CrashUploader$CompressType, boolean):X.0IPV");
    }

    public static boolean uploadCoreFile(String str, String str2, String str3, String str4, File file) {
        try {
            C1266000iwN c1266000iwN = new C1266000iwN(str2, false);
            c1266000iwN.LJ("data", str4, false);
            c1266000iwN.LJ("header", str3, false);
            c1266000iwN.LIZIZ(file);
            c1266000iwN.LJFF(str);
            try {
                C0IPV c0ipvLJI = c1266000iwN.LJI();
                JSONObject jSONObject = c0ipvLJI.LIZJ;
                if (jSONObject == null) {
                    return false;
                }
                if (!"success".equals(JSONObjectProtectorUtils.getString(jSONObject, "message"))) {
                    c0ipvLJI.toString();
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "uploadCoreFile", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                e.toString();
                return true;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.up.CrashUploader", "uploadCoreFile", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            e2.toString();
            return false;
        }
    }

    public static boolean uploadRawFile(String str, String str2, String str3, String str4, File file) {
        try {
            C1266000iwN c1266000iwN = new C1266000iwN(str2, false);
            c1266000iwN.LJ("data", str4, false);
            c1266000iwN.LJ("header", str3, false);
            c1266000iwN.LIZIZ(file);
            c1266000iwN.LJFF(str);
            try {
                C0IPV c0ipvLJI = c1266000iwN.LJI();
                JSONObject jSONObject = c0ipvLJI.LIZJ;
                if (jSONObject == null) {
                    return false;
                }
                if (!"success".equals(JSONObjectProtectorUtils.getString(jSONObject, "message"))) {
                    c0ipvLJI.toString();
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "uploadRawFile", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
                return true;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.up.CrashUploader", "uploadRawFile", "java/io/IOException", ProfileManager.VERSION);
            e2.toString();
            return false;
        }
    }

    public static boolean uploadAlogFiles(String str, int i, String str2, String str3, List<String> list) {
        JSONObject jSONObject;
        try {
            C1266000iwN c1266000iwN = new C1266000iwN(str, false);
            c1266000iwN.LJ("aid", String.valueOf(i), false);
            c1266000iwN.LJ("device_id", str2, false);
            c1266000iwN.LJ("os", "Android", false);
            c1266000iwN.LJ("process_name", str3, false);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    HashMap map = new HashMap();
                    map.put("logtype", "alog");
                    map.put(Scene.SCENE_SERVICE, "npth");
                    c1266000iwN.LIZLLL(file.getName(), map);
                    c1266000iwN.LIZ(file);
                }
            }
            c1266000iwN.LJFF("alog");
            try {
                jSONObject = c1266000iwN.LJI().LIZJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "uploadAlogFiles", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jSONObject == null) {
                return false;
            }
            if (jSONObject.optInt("errno", -1) != 200) {
                return false;
            }
            return true;
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cr.up.CrashUploader", "uploadAlogFiles", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4 A[Catch: all -> 0x00d9, TryCatch #4 {all -> 0x00d9, blocks: (B:19:0x006c, B:21:0x00a4, B:22:0x00bd, B:27:0x00d5, B:23:0x00c6), top: B:40:0x006c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean uploadCommonFilesZip(java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.io.File r33) {
        /*
            java.lang.String r10 = "common"
            java.lang.String r9 = " "
            java.lang.String r8 = "process_name"
            java.lang.String r7 = "Android"
            java.lang.String r6 = "os"
            java.lang.String r5 = "device_id"
            java.lang.String r4 = "aid"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "uploadCommonFilesZip"
            java.lang.String r0 = "c.b.cr.up.CrashUploader"
            r19 = 1
            r26 = r33
            r13 = r32
            r28 = r31
            r11 = r30
            r23 = r29
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L64
            r12.<init>()     // Catch: java.lang.Throwable -> L64
            r12.put(r4, r11)     // Catch: java.lang.Throwable -> L64
            r14 = r28
            r12.put(r5, r14)     // Catch: java.lang.Throwable -> L64
            r12.put(r6, r7)     // Catch: java.lang.Throwable -> L64
            r12.put(r8, r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r20 = "POST"
            java.lang.String r21 = "multipart/form-data"
            r22 = 0
            java.lang.String r24 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r12)     // Catch: java.lang.Throwable -> L64
            r23 = r23
            r25 = r22
            r26 = r26
            r27 = r22
            boolean r12 = checkPermission(r20, r21, r22, r23, r24, r25, r26, r27)     // Catch: java.lang.Throwable -> L67
            if (r12 != 0) goto L4f
            r0 = 0
            return r0
        L4f:
            r14 = 0
            java.net.URL r15 = new java.net.URL     // Catch: java.lang.Throwable -> L62
            r12 = r23
            r15.<init>(r12)     // Catch: java.lang.Throwable -> L62
            long r17 = X.C1265320ivH.LIZIZ(r11, r15)     // Catch: java.lang.Throwable -> L62
            r15 = 0
            int r12 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r12 == 0) goto L6c
            return r19
        L62:
            r12 = move-exception
            goto L69
        L64:
            r12 = move-exception
            r14 = 0
            goto L69
        L67:
            r12 = move-exception
            r14 = 0
        L69:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, r0, r1, r2, r3)
        L6c:
            X.0iwN r12 = new X.0iwN     // Catch: java.lang.Throwable -> Ld9
            r15 = r23
            r12.<init>(r15, r14)     // Catch: java.lang.Throwable -> Ld9
            r12.LJ(r4, r11, r14)     // Catch: java.lang.Throwable -> Ld9
            r4 = r28
            r12.LJ(r5, r4, r14)     // Catch: java.lang.Throwable -> Ld9
            r12.LJ(r6, r7, r14)     // Catch: java.lang.Throwable -> Ld9
            r12.LJ(r8, r13, r14)     // Catch: java.lang.Throwable -> Ld9
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r4 = "upload common file "
            r5.append(r4)     // Catch: java.lang.Throwable -> Ld9
            r5.append(r11)     // Catch: java.lang.Throwable -> Ld9
            r5.append(r9)     // Catch: java.lang.Throwable -> Ld9
            r4 = r28
            r5.append(r4)     // Catch: java.lang.Throwable -> Ld9
            r5.append(r9)     // Catch: java.lang.Throwable -> Ld9
            r5.append(r13)     // Catch: java.lang.Throwable -> Ld9
            com.bytedance.memoryx.StringBuilderCache.release(r5)     // Catch: java.lang.Throwable -> Ld9
            boolean r4 = r26.exists()     // Catch: java.lang.Throwable -> Ld9
            if (r4 == 0) goto Lbd
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Throwable -> Ld9
            r5.<init>()     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r4 = "logtype"
            r5.put(r4, r10)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r4 = "scene"
            r5.put(r4, r10)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r4 = "customFile.zip"
            r12.LIZLLL(r4, r5)     // Catch: java.lang.Throwable -> Ld9
            r4 = r26
            r12.LIZ(r4)     // Catch: java.lang.Throwable -> Ld9
        Lbd:
            java.lang.String r4 = "custom_common_zip"
            r12.LJFF(r4)     // Catch: java.lang.Throwable -> Ld9
            X.0IPV r4 = r12.LJI()     // Catch: java.lang.Throwable -> Ld9
            org.json.JSONObject r6 = r4.LIZJ     // Catch: java.lang.Throwable -> Ld4
            java.lang.String r5 = "errno"
            r4 = -1
            int r1 = r6.optInt(r5, r4)     // Catch: java.lang.Throwable -> Ld4
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 != r0) goto Ld8
            return r19
        Ld4:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r1, r2, r3)     // Catch: java.lang.Throwable -> Ld9
        Ld8:
            return r14
        Ld9:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r0, r1, r2, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.upload.CrashUploader.uploadCommonFilesZip(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.io.File):boolean");
    }

    public static C0IPV executeRequest(String str, byte[] bArr, String str2, String str3, boolean z, boolean z2) {
        DataOutputStream dataOutputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeRequest:upload:");
        sb.append(str);
        StringBuilderCache.release(sb);
        HttpURLConnection httpURLConnection = null;
        DataOutputStream dataOutputStream2 = null;
        try {
            getRequestIntercept();
            try {
                SSLContext.getInstance("TLS").init(null, null, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "executeRequest", "java/lang/Throwable", ProfileManager.VERSION);
            }
            URL url = new URL(str);
            long jLIZIZ = C1265320ivH.LIZIZ(null, url);
            if (jLIZIZ < 0) {
                return new C0IPV(213);
            }
            if (jLIZIZ > 0) {
                return new C0IPV(214);
            }
            HttpURLConnection urlConnection = getUrlConnection(url);
            try {
                urlConnection.setDoOutput(z);
                if (z2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(urlConnection, "Content-Type", "application/octet-stream;tt-data=a");
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(urlConnection, "Content-Type", "application/json; charset=utf-8");
                }
                if (str2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(urlConnection, "Content-Encoding", str2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(urlConnection, "Accept-Encoding", "gzip");
                urlConnection.setRequestMethod(str3);
                if (bArr != null && bArr.length > 0) {
                    try {
                        dataOutputStream = new DataOutputStream(urlConnection.getOutputStream());
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        C1265480ivX.LIZ(dataOutputStream);
                    } catch (Throwable th3) {
                        th = th3;
                        dataOutputStream2 = dataOutputStream;
                        C1265480ivX.LIZ(dataOutputStream2);
                        throw th;
                    }
                }
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(urlConnection);
                C0IPV c0ipv = new C0IPV(0);
                c0ipv.LIZIZ = iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode;
                c0ipv.LJ = urlConnection.getHeaderFields();
                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                    byte[] response = getResponse(urlConnection);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = new JSONObject(new String(response));
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.cr.up.CrashUploader", "executeRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    jSONObject.toString();
                    c0ipv.LIZIZ(jSONObject);
                    c0ipv.LIZLLL = response;
                    C1265320ivH.LJIJI(url, c0ipv);
                } else {
                    C1265320ivH.LJIJI(url, c0ipv);
                    c0ipv.LIZ = 207;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("http response code ");
                    sb2.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                    StringBuilderCache.release(sb2);
                }
                try {
                    urlConnection.disconnect();
                    return c0ipv;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cr.up.CrashUploader", "executeRequest", "java/lang/Exception", ProfileManager.VERSION);
                    return c0ipv;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = urlConnection;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploader", "executeRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    C0IPV c0ipv2 = new C0IPV(207);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                            return c0ipv2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.cr.up.CrashUploader", "executeRequest", "java/lang/Exception", ProfileManager.VERSION);
                            return c0ipv2;
                        }
                    }
                    return c0ipv2;
                } catch (Throwable th6) {
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                            throw th6;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.cr.up.CrashUploader", "executeRequest", "java/lang/Exception", ProfileManager.VERSION);
                            throw th6;
                        }
                    }
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
