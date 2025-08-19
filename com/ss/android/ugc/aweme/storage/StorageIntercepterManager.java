package com.ss.android.ugc.aweme.storage;

import O.O;
import X.C1267120iyB;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class StorageIntercepterManager {
    public static final String LIZ = File.separator;
    public static StorageIntercepterConfig LIZIZ;

    public enum MountedType {
        INTERNAL,
        EXTERNAL,
        ROOT
    }

    public enum OperateRule {
        BELONG,
        EXACT,
        REGEXP
    }

    public static StorageIntercepterConfig getConfig() {
        return LIZIZ;
    }

    public static class StorageIntercepterConfig {

        @SerializedName("enabled")
        public boolean LIZ;

        @SerializedName("enable_exception_path")
        public boolean LIZIZ;

        @SerializedName("watch")
        public List<C1267120iyB> LIZJ;

        @SerializedName("downgrade")
        public List<C1267120iyB> LIZLLL;

        public StorageIntercepterConfig() {
            this.LIZ = false;
            this.LIZJ = new ArrayList();
            this.LIZLLL = null;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("enabled=");
            sb.append(this.LIZ);
            List<C1267120iyB> list = this.LIZJ;
            if (list != null && list.size() > 0) {
                Iterator<C1267120iyB> it = this.LIZJ.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().toString());
                }
            }
            List<C1267120iyB> list2 = this.LIZLLL;
            if (list2 != null && list2.size() > 0) {
                Iterator<C1267120iyB> it2 = this.LIZLLL.iterator();
                while (it2.hasNext()) {
                    sb.append(it2.next().toString());
                }
            }
            return sb.toString();
        }

        public StorageIntercepterConfig(int i) {
            this.LIZ = false;
            ArrayList arrayList = new ArrayList();
            this.LIZJ = arrayList;
            this.LIZLLL = null;
            arrayList.add(new C1267120iyB());
        }
    }

    public static boolean LIZ(StorageIntercepterConfig storageIntercepterConfig) {
        if (storageIntercepterConfig == null) {
            return false;
        }
        return storageIntercepterConfig.LIZ;
    }

    public static boolean reportPath(StorageIntercepterConfig storageIntercepterConfig) {
        if (storageIntercepterConfig == null) {
            return false;
        }
        return storageIntercepterConfig.LIZIZ;
    }

    public static String LIZIZ(Throwable th) {
        if (th == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null && stackTraceElement.getClassName() != null && stackTraceElement.getMethodName() != null) {
                    sb.append(stackTraceElement.getClassName());
                    sb.append('.');
                    sb.append(stackTraceElement.getMethodName());
                    sb.append(':');
                    sb.append(stackTraceElement.getLineNumber());
                    sb.append('#');
                }
            }
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.toString();
    }

    public static boolean needDowngradeOnDelete(String str, StorageIntercepterConfig storageIntercepterConfig) {
        if (storageIntercepterConfig != null && storageIntercepterConfig.LIZ) {
            return LIZJ(str, storageIntercepterConfig.LIZLLL);
        }
        return false;
    }

    public static boolean needReportOnDelete(String str, StorageIntercepterConfig storageIntercepterConfig) {
        if (storageIntercepterConfig != null && storageIntercepterConfig.LIZ) {
            return LIZJ(str, storageIntercepterConfig.LIZJ);
        }
        return false;
    }

    public static boolean LIZLLL(File file, File file2) throws IOException {
        if (file2 != null) {
            try {
                String canonicalPath = file.getCanonicalPath();
                if (canonicalPath != null) {
                    return canonicalPath.contains(file2.getCanonicalPath());
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto1.sto5", "ismat", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static boolean LJ(C1267120iyB c1267120iyB, String str) {
        if (str != null) {
            try {
                if (c1267120iyB.LJ == null) {
                    return true;
                }
                return !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r1).matcher(str).matches();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.sto5", "ismatpasb", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LIZJ(String str, List list) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext != null && str != null && !LIZLLL(new File(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getParentFile()) && list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1267120iyB c1267120iyB = (C1267120iyB) it.next();
                if (c1267120iyB != null && (c1267120iyB.LIZJ & 4) != 0 && c1267120iyB.LIZ != null) {
                    int i = c1267120iyB.LIZLLL;
                    OperateRule operateRule = OperateRule.REGEXP;
                    if (i != operateRule.ordinal()) {
                        if (c1267120iyB.LIZIZ == MountedType.INTERNAL.ordinal()) {
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext) == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getParent() == null) {
                                return false;
                            }
                            if (!c1267120iyB.LIZ.startsWith(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getParent())) {
                                new StringBuilder();
                                c1267120iyB.LIZ = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getParent(), c1267120iyB.LIZ);
                            }
                        } else if (c1267120iyB.LIZIZ == MountedType.EXTERNAL.ordinal()) {
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext) == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext).getParent() == null) {
                                return false;
                            }
                            if (!c1267120iyB.LIZ.startsWith(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext).getParent())) {
                                new StringBuilder();
                                c1267120iyB.LIZ = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext).getParent(), c1267120iyB.LIZ);
                            }
                        }
                    }
                    if (c1267120iyB.LIZLLL == OperateRule.BELONG.ordinal()) {
                        if (LIZ.equals(c1267120iyB.LIZ)) {
                            if (!str.startsWith("/system/") && !str.startsWith("/sys/") && !str.startsWith("/data/") && !str.startsWith("/vendor/") && !str.startsWith("/product/")) {
                                if (applicationContext.getPackageName() != null) {
                                    new StringBuilder();
                                    String str2 = File.separator;
                                    if (str.contains(O.C(str2, applicationContext.getPackageName(), str2))) {
                                    }
                                }
                            }
                            return false;
                        }
                        if (LIZLLL(new File(str), new File(c1267120iyB.LIZ))) {
                            return LJ(c1267120iyB, str);
                        }
                    }
                    if (c1267120iyB.LIZLLL == OperateRule.EXACT.ordinal() && str.equals(c1267120iyB.LIZ)) {
                        return LJ(c1267120iyB, str);
                    }
                    if (c1267120iyB.LIZLLL == operateRule.ordinal()) {
                        try {
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(c1267120iyB.LIZ).matcher(str).matches()) {
                                return LJ(c1267120iyB, str);
                            }
                            continue;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.sto5", "isena2", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public static void tryUploadDelete(File file, Throwable th, String str, boolean z) {
        LJFF(file, str, null, th, z);
    }

    public static void LJFF(final File file, final String str, final String str2, final Throwable th, final boolean z) {
        if (file != null && file.getAbsolutePath() != null) {
            Task.callInBackground(new Callable() { // from class: X.0iy9
                @Override // java.util.concurrent.Callable
                public final Object call() throws JSONException {
                    String absolutePath;
                    String strSubstring;
                    String str3;
                    int iLastIndexOf;
                    String strSubstring2;
                    Throwable th2 = th;
                    String str4 = str2;
                    File file2 = file;
                    String str5 = str;
                    boolean z2 = z;
                    String strLIZIZ = StorageIntercepterManager.LIZIZ(th2);
                    if (strLIZIZ != null) {
                        if (str4 != null) {
                            int iLastIndexOf2 = str4.lastIndexOf(File.separator);
                            if (iLastIndexOf2 > 0 && iLastIndexOf2 < str4.length()) {
                                strSubstring2 = str4.substring(iLastIndexOf2 + 1);
                            } else {
                                strSubstring2 = str4;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strSubstring2);
                            sb.append('#');
                            sb.append(strLIZIZ);
                            strLIZIZ = StringBuilderCache.release(sb);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("delete: ");
                        if (file2 == null) {
                            absolutePath = "null";
                        } else {
                            absolutePath = file2.getAbsolutePath();
                        }
                        sb2.append(absolutePath);
                        sb2.append(" ");
                        sb2.append(str5);
                        sb2.append("\n");
                        sb2.append(strLIZIZ);
                        StringBuilderCache.release(sb2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("stack", strLIZIZ);
                        String name = file2.getName();
                        if (name != null && (iLastIndexOf = name.lastIndexOf(46)) > 0) {
                            strSubstring = name.substring(iLastIndexOf);
                        } else {
                            strSubstring = null;
                        }
                        if (!TextUtils.isEmpty(strSubstring)) {
                            jSONObject.put("name", strSubstring);
                        }
                        if (z2) {
                            jSONObject.put("data_uri", file2.getAbsolutePath());
                        }
                        if (str4 == null) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        jSONObject.put("call_type", str3);
                        ApmAgent.monitorEvent("exception_delete_log", jSONObject, null, null);
                    }
                    return null;
                }
            });
        }
    }
}
