package com.bytedance.pangle.plugin;

import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.a.a;
import com.bytedance.pangle.c.b;
import com.bytedance.pangle.e.f;
import com.bytedance.pangle.e.g;
import com.bytedance.pangle.g.e;
import com.bytedance.pangle.j;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.h;
import com.bytedance.pangle.util.i;
import com.bytedance.pangle.util.l;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    public static final j a = j.a();

    public static /* synthetic */ void a(File file, String str, int i, StringBuffer stringBuffer) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
            } catch (Exception e) {
                e = e;
            }
            try {
                if (e.a(file.getAbsolutePath(), str)) {
                } else {
                    throw new RuntimeException("安装包签名校验失败[1]");
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "a", "java/lang/Exception", ProfileManager.VERSION);
                a(com.bytedance.pangle.c.b.f, b.a.u, str, i, -1L, null);
                a.a(1100, -3, str, i, e);
                throw new a(e.getMessage(), e, (byte) 0);
            }
        } finally {
            stringBuffer.append("checkSignature cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static /* synthetic */ void a(String str, String str2, int i, StringBuffer stringBuffer) throws a, JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        int iA = new com.bytedance.pangle.res.a.c().a(new File(str), false, sb);
        stringBuffer.append(iA == 100 ? "modifyRes" : "noModifyRes");
        stringBuffer.append(" cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
        if (iA != 100 && iA != 200) {
            String string = sb.toString();
            a(com.bytedance.pangle.c.b.f, b.a.B, str2, i, -1L, string);
            a.a(1100, -2, str2, i, null);
            throw new a("modifyRes failed. result = " + iA + ", errorLog = " + string, b);
        }
    }

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public /* synthetic */ a(String str, byte b) {
            this(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }

        public /* synthetic */ a(String str, Throwable th, byte b) {
            this(str, th);
        }
    }

    public static /* synthetic */ void a(String str, int i) throws a, JSONException {
        byte b = 0;
        try {
            if (i.e() || i.g()) {
                l.a().b(str, i, false);
                com.bytedance.pangle.e.b.a(Zeus.getAppApplication()).edit().putInt(str, i).apply();
                f.a();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "a", "java/lang/Exception", ProfileManager.VERSION);
            a(com.bytedance.pangle.c.b.f, b.a.z, str, i, -1L, null);
            throw new a("dexOpt2失败", e, b);
        }
    }

    public static boolean a(final File file, final String str, final int i) throws JSONException {
        final StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("useOpt;");
        final boolean[] zArr = {false};
        try {
            j jVar = a;
            jVar.a(1000, 0, str, i, null);
            com.bytedance.pangle.log.a aVarA = com.bytedance.pangle.log.a.a("Zeus/install_pangle", "PluginInstaller", "install:".concat(String.valueOf(str)));
            a(com.bytedance.pangle.c.b.e, b.a.r, str, i, -1L, null);
            int iB = l.a().b(str, i, "install");
            int iB2 = l.a().b(str, i, TrackLoadSettingsAtom.TYPE);
            int removeApkEntryFlag = GlobalParam.getInstance().getRemoveApkEntryFlag(str);
            if (iB > 3 || iB2 > 3) {
                removeApkEntryFlag = 0;
            }
            SharedPreferences.Editor editorEdit = l.a().a.edit();
            editorEdit.putInt("remove_entry_flag_" + str + "_" + i, removeApkEntryFlag);
            editorEdit.apply();
            l.a().c(str, i, false);
            g.a(com.bytedance.pangle.d.c.a(str, i));
            com.bytedance.pangle.a.a.a(new a.InterfaceC0111a() { // from class: com.bytedance.pangle.plugin.b.1
                @Override // com.bytedance.pangle.a.a.InterfaceC0111a
                public final void a() {
                    b.a(file, str, i, stringBuffer);
                }
            }, new a.InterfaceC0111a() { // from class: com.bytedance.pangle.plugin.b.2
                @Override // com.bytedance.pangle.a.a.InterfaceC0111a
                public final void a() throws Throwable {
                    final Map mapF = b.f(file, str, i, stringBuffer);
                    b.c(file, str, i, stringBuffer);
                    b.a(b.g(file, str, i, stringBuffer), str, i, stringBuffer);
                    if (!i.f() && !i.b()) {
                        b.a(str, i, mapF, stringBuffer);
                        zArr[0] = b.a(str, i, false, stringBuffer);
                        b.a(str, i);
                    } else {
                        final boolean[] zArr2 = {false};
                        com.bytedance.pangle.a.a.a(new a.InterfaceC0111a() { // from class: com.bytedance.pangle.plugin.b.2.1
                            @Override // com.bytedance.pangle.a.a.InterfaceC0111a
                            public final void a() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                b.a(str, i, mapF, stringBuffer);
                            }
                        }, new a.InterfaceC0111a() { // from class: com.bytedance.pangle.plugin.b.2.2
                            @Override // com.bytedance.pangle.a.a.InterfaceC0111a
                            public final void a() {
                                boolean[] zArr3 = zArr2;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                zArr3[0] = b.h(file, str, i, stringBuffer);
                            }
                        });
                        zArr[0] = b.a(str, i, zArr2[0], stringBuffer);
                    }
                }
            });
            g.a(file);
            a(com.bytedance.pangle.c.b.f, b.a.s, str, i, aVarA.a(), stringBuffer.toString());
            aVarA.a("success");
            jVar.a(1100, 0, str, i, null);
            return true;
        } catch (Throwable th) {
            if (th instanceof a) {
                ZeusLogger.w("Zeus/install_pangle", "PluginInstaller " + str + " install failed.", th);
            } else {
                ZeusLogger.w("Zeus/install_pangle", "PluginInstaller " + str + " install failed unknown error.", th);
                a(com.bytedance.pangle.c.b.f, b.a.f8095t, str, i, -1L, stringBuffer.toString());
                a.a(1100, -1, str, i, th);
            }
            if (zArr[0]) {
                l.a().a(str, i, "install");
            }
            return false;
        }
    }

    public static /* synthetic */ boolean a(String str, int i, boolean z, StringBuffer stringBuffer) {
        boolean z2;
        boolean z3;
        boolean z4;
        int iB = l.a().b(str, i);
        if ((iB & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((iB & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 && !z3) {
            stringBuffer.append("removeEntry skip;");
            return false;
        }
        if (z && z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        String strB = com.bytedance.pangle.d.c.b(str, i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zA = com.bytedance.pangle.util.b.b.a(strB, z4, z3, str, i, 1);
        stringBuffer.append("removeEntry cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
        return zA;
    }

    public static String g(File file, String str, int i, StringBuffer stringBuffer) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = com.bytedance.pangle.d.c.b(str, i);
        try {
            try {
                h.a(file.getAbsolutePath(), strB);
                return strB;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "g", "java/lang/Exception", ProfileManager.VERSION);
                a(com.bytedance.pangle.c.b.f, b.a.w, str, i, -1L, null);
                a.a(1100, -6, str, i, e);
                throw new a("安装包拷贝失败", e, (byte) 0);
            }
        } finally {
            stringBuffer.append("copyApk cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static /* synthetic */ void c(File file, String str, int i, StringBuffer stringBuffer) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte b = 0;
        try {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Zeus.getAppApplication().getPackageManager(), Zeus.getAppApplication().getPackageName(), 4096);
                PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 4096);
                List listAsList = Arrays.asList(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.requestedPermissions);
                String[] strArr = packageArchiveInfo.requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : packageArchiveInfo.requestedPermissions) {
                        if (!listAsList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ZeusLogger.w("PluginInstaller", "The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                        if (GlobalParam.getInstance().checkPermission()) {
                            throw new a("The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)), b);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "c", "java/lang/Exception", ProfileManager.VERSION);
                a(com.bytedance.pangle.c.b.f, b.a.v, str, i, -1L, null);
                a.a(1100, -4, str, i, e);
                throw new a("安装包权限校验失败", e, b);
            }
        } finally {
            stringBuffer.append("checkPermissions cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static Map<String, List<ZipEntry>> f(File file, String str, int i, StringBuffer stringBuffer) {
        String str2 = "插件包包含so不符合宿主ABI类型";
        if (GlobalParam.getInstance().checkMatchHostAbi()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte b = 0;
            try {
                try {
                    com.bytedance.pangle.util.e<Boolean, Map<String, List<ZipEntry>>> eVarA = com.bytedance.pangle.d.b.a(file);
                    boolean zBooleanValue = eVarA.a.booleanValue();
                    Map<String, List<ZipEntry>> map = eVarA.b;
                    if (zBooleanValue) {
                        return map;
                    }
                    throw new a(str2, b);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "f", "java/lang/Exception", ProfileManager.VERSION);
                    a(com.bytedance.pangle.c.b.f, b.a.A, str, i, -1L, null);
                    a.a(1100, -5, str, i, e);
                    throw new a(str2, e, b);
                }
            } finally {
                stringBuffer.append("checkMatchHostAbi cost:");
                stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                stringBuffer.append(";");
            }
        }
        return null;
    }

    public static boolean h(File file, String str, int i, StringBuffer stringBuffer) throws Throwable {
        Object objValueOf;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (i.b()) {
                    try {
                        if (file.exists() && str != null) {
                            ZipFile zipFile = null;
                            try {
                                ZipFile zipFile2 = new ZipFile(file);
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    try {
                                        File file2 = new File(com.bytedance.pangle.d.c.i(str, i));
                                        com.bytedance.pangle.e.g.a(file2);
                                        int i2 = 1;
                                        while (true) {
                                            try {
                                                StringBuilder sb = new StringBuilder("classes");
                                                Object objValueOf2 = "";
                                                if (i2 == 1) {
                                                    objValueOf = "";
                                                } else {
                                                    objValueOf = Integer.valueOf(i2);
                                                }
                                                sb.append(objValueOf);
                                                sb.append(".dex");
                                                ZipEntry entry = zipFile2.getEntry(sb.toString());
                                                if (entry != null) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("classes");
                                                    if (i2 != 1) {
                                                        objValueOf2 = Integer.valueOf(i2);
                                                    }
                                                    sb2.append(objValueOf2);
                                                    sb2.append(".dex");
                                                    g.a aVar = new g.a(file2, StringBuilderCache.release(sb2));
                                                    int i3 = 0;
                                                    boolean z = false;
                                                    while (true) {
                                                        try {
                                                            com.bytedance.pangle.e.g.a(zipFile2, entry, aVar, "classes");
                                                            z = true;
                                                        } catch (IOException e) {
                                                            CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "h", "java/io/IOException", ProfileManager.VERSION);
                                                            ZeusLogger.w("Zeus/install_pangle", "Plugin-MultiDex Failed to extract entry from " + aVar.getAbsolutePath(), e);
                                                        }
                                                        i3++;
                                                        StringBuilder sb3 = new StringBuilder("Plugin-MultiDex Extraction ");
                                                        if (z) {
                                                            str2 = "succeeded";
                                                        } else {
                                                            str2 = "failed";
                                                        }
                                                        sb3.append(str2);
                                                        sb3.append(" '");
                                                        sb3.append(aVar.getAbsolutePath());
                                                        sb3.append("': length ");
                                                        sb3.append(aVar.length());
                                                        ZeusLogger.i("Zeus/install_pangle", sb3.toString());
                                                        if (!z) {
                                                            aVar.delete();
                                                            if (aVar.exists()) {
                                                                ZeusLogger.w("Zeus/install_pangle", "Plugin-MultiDex Failed to delete corrupted secondary dex '" + aVar.getPath() + "'");
                                                            }
                                                        }
                                                        if (i3 < 3) {
                                                            if (!z) {
                                                            }
                                                        } else if (!z) {
                                                            throw new IOException("Could not create zip file " + aVar.getAbsolutePath() + " for secondary dex (" + i2 + ")");
                                                        }
                                                    }
                                                    arrayList.add(aVar);
                                                    i2++;
                                                } else {
                                                    file.getName();
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append(str);
                                                    sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                                    sb4.append(i);
                                                    String strRelease = StringBuilderCache.release(sb4);
                                                    SharedPreferences.Editor editorEdit = com.bytedance.pangle.e.g.a().edit();
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append(strRelease);
                                                    sb5.append(".dex.number");
                                                    editorEdit.putInt(StringBuilderCache.release(sb5), arrayList.size());
                                                    editorEdit.commit();
                                                    com.bytedance.pangle.util.g.a(zipFile2);
                                                    com.bytedance.pangle.e.b.a(Zeus.getAppApplication()).edit().putInt(str, i).apply();
                                                    f.a();
                                                    break;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                zipFile = zipFile2;
                                                com.bytedance.pangle.util.g.a(zipFile);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            throw new IOException("Could not check apk info " + file.getAbsolutePath());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        try {
                            CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "h", "java/lang/Exception", ProfileManager.VERSION);
                            a(com.bytedance.pangle.c.b.f, b.a.z, str, i, -1L, null);
                            throw new a("dexOpt1失败", e, (byte) 0);
                        } catch (Throwable th5) {
                            th = th5;
                            stringBuffer.append("dexOpt1 cost:");
                            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            stringBuffer.append(";");
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        stringBuffer.append("dexOpt1 cost:");
                        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        stringBuffer.append(";");
                        throw th;
                    }
                } else if (i.f()) {
                    String strC = com.bytedance.pangle.d.c.c(str, i);
                    String strB = com.bytedance.pangle.d.c.b(str, i);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strC);
                    String str3 = File.separator;
                    sb6.append(str3);
                    sb6.append(com.bytedance.pangle.e.b.a(strB));
                    String strRelease2 = StringBuilderCache.release(sb6);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strC);
                    sb7.append(str3);
                    sb7.append(com.bytedance.pangle.e.b.a(strB));
                    if (com.bytedance.pangle.e.b.a(strB, StringBuilderCache.release(sb7)) && com.bytedance.pangle.e.b.a(strRelease2)) {
                        stringBuffer.append("dexOpt1 cost:");
                        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        stringBuffer.append(";");
                        return true;
                    }
                }
                stringBuffer.append("dexOpt1 cost:");
                stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
                stringBuffer.append(";");
                return false;
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0067: INVOKE (r4 I:java.lang.StringBuffer), (r5 I:java.lang.String) VIRTUAL call: java.lang.StringBuffer.append(java.lang.String):java.lang.StringBuffer A[MD:(java.lang.String):java.lang.StringBuffer (c)] (LINE:67698791), block:B:13:0x0067 */
    public static /* synthetic */ void a(String str, int i, Map map, StringBuffer stringBuffer) {
        StringBuffer stringBufferAppend;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
            } catch (Throwable th) {
                stringBufferAppend.append("copySo cost:");
                stringBufferAppend.append(System.currentTimeMillis() - jCurrentTimeMillis);
                stringBufferAppend.append(";");
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            com.bytedance.pangle.d.b.a(new File(com.bytedance.pangle.d.c.b(str, i)), new File(com.bytedance.pangle.d.c.d(str, i)), str, (Map<String, List<ZipEntry>>) map);
            stringBuffer.append("copySo cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.plu.b", "a", "java/lang/Exception", ProfileManager.VERSION);
            a(com.bytedance.pangle.c.b.f, b.a.x, str, i, -1L, null);
            a.a(1100, -7, str, i, e);
            throw new a("安装包动态库拷贝失败", e, (byte) 0);
        }
    }

    public static void a(String str, int i, String str2, int i2, long j, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", com.bytedance.pangle.log.b.a(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", com.bytedance.pangle.log.b.a(str2));
            jSONObject.putOpt("version_code", com.bytedance.pangle.log.b.a(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(com.bytedance.pangle.log.b.b(Long.valueOf(j))));
            jSONObject2.putOpt("message", com.bytedance.pangle.log.b.a(str3));
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        com.bytedance.pangle.c.b.a().a(str, jSONObject, jSONObject3, jSONObject2);
    }
}
