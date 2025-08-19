package com.ss.avframework.utils;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class LibraryLoader {
    public static ArrayList<String> sExtendSoList = new ArrayList<>();
    public static Loader sLoader;
    public static File sPrivateLibsDir;
    public static WeakReference<Context> sWeakContext;

    public interface Loader {
        boolean loadLibrary(String str);

        boolean loadLibraryFromPath(String str);
    }

    public static ArrayList<String> extendsSo() {
        return sExtendSoList;
    }

    public static void addExtendSo(String str) {
        if (!sExtendSoList.contains(str)) {
            sExtendSoList.add(str);
        }
    }

    public static void loadLibraryFromPath(String str) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists()) {
                Loader loader = sLoader;
                String absolutePath = file.getAbsolutePath();
                if (loader != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Loading so path [");
                    sb.append(absolutePath);
                    sb.append("] with external loader ");
                    sb.append(loader);
                    EarlyAVLog.println(5, "LibraryLoader", StringBuilderCache.release(sb), null);
                    loader.loadLibraryFromPath(file.getAbsolutePath());
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Loading so path [");
                sb2.append(absolutePath);
                sb2.append("] with System.load");
                EarlyAVLog.println(5, "LibraryLoader", StringBuilderCache.release(sb2), null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(absolutePath);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Not found library '");
            sb3.append(str);
            sb3.append("' file.");
            throw new Exception(StringBuilderCache.release(sb3));
        }
        throw new Exception("Invalid library name.");
    }

    public static boolean loadLibrary(String str) throws Exception {
        if (!TextUtils.isEmpty(str)) {
            boolean zLoadLibrary = true;
            if (loadLocalLibrary("lib" + str + ".so")) {
                return true;
            }
            Loader loader = sLoader;
            String str2 = "] with System.loadLibrary: ret false, exception ";
            try {
                try {
                    if (loader != null) {
                        zLoadLibrary = loader.loadLibrary(str);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                    }
                    str2 = ", exception ";
                    if (loader != null) {
                        EarlyAVLog.println(5, "LibraryLoader", "Loading [" + str + "] with external loader " + loader + ": ret " + zLoadLibrary + ", exception null", null);
                        return zLoadLibrary;
                    }
                    EarlyAVLog.println(5, "LibraryLoader", "Loading [" + str + "] with System.loadLibrary: ret " + zLoadLibrary + ", exception null", null);
                    return zLoadLibrary;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.ut.LibraryLoader", "lolib", "java/lang/Exception", ProfileManager.VERSION);
                    if (loader != null) {
                        EarlyAVLog.println(5, "LibraryLoader", "Loading [" + str + "] with external loader " + loader + ": ret false, exception " + e.getMessage(), e);
                        throw e;
                    }
                    EarlyAVLog.println(5, "LibraryLoader", "Loading [" + str + str2 + e.getMessage(), e);
                    throw e;
                }
            } catch (Throwable th) {
                if (loader != null) {
                    EarlyAVLog.println(5, "LibraryLoader", "Loading [" + str + "] with external loader " + loader + ": ret false, exception null", null);
                    throw th;
                }
                EarlyAVLog.println(5, "LibraryLoader", "Loading [" + str + str2 + "null", null);
                throw th;
            }
        }
        throw new Exception("Invalid library name.");
    }

    public static boolean loadLocalLibrary(String str) {
        Context context;
        try {
            if (!new File("/sdcard/livecoreLoadLocalLibrary").exists()) {
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Loading [");
            sb.append(str);
            sb.append("] with loadLocalLibrary");
            EarlyAVLog.println(5, "LibraryLoader", StringBuilderCache.release(sb), null);
            WeakReference<Context> weakReference = sWeakContext;
            if (weakReference != null && (context = weakReference.get()) != null) {
                if (sPrivateLibsDir == null) {
                    File dir = context.getDir("libs", 0);
                    sPrivateLibsDir = dir;
                    if (dir == null) {
                        EarlyAVLog.println(6, "LibraryLoader", "loadLocalLibrary failed: get private libs dir returns null", null);
                        return false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadLocalLibrary sPrivateLibsDir: ");
                    sb2.append(sPrivateLibsDir.getAbsolutePath());
                    EarlyAVLog.println(5, "LibraryLoader", StringBuilderCache.release(sb2), null);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(sPrivateLibsDir.getPath());
                sb3.append("/");
                sb3.append(str);
                String strRelease = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(sWeakContext.get(), null).getAbsolutePath());
                sb4.append("/");
                sb4.append(str);
                if (!copyLibrary(strRelease, StringBuilderCache.release(sb4))) {
                    return false;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(strRelease);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.ut.LibraryLoader", "loadLocalLibrary", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("loadLocalLibrary failed: System.load(\"");
                    sb5.append(strRelease);
                    sb5.append("\") exception: ");
                    sb5.append(e.getMessage());
                    EarlyAVLog.println(6, "LibraryLoader", StringBuilderCache.release(sb5), e);
                    return false;
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("loadLocalLibrary failed: sWeakContext is ");
            sb6.append(sWeakContext);
            sb6.append(", context is null");
            EarlyAVLog.println(6, "LibraryLoader", StringBuilderCache.release(sb6), null);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.ut.LibraryLoader", "loadLocalLibrary", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Loading [");
            sb7.append(str);
            sb7.append("] with loadLocalLibrary failed: ");
            sb7.append(th.getMessage());
            EarlyAVLog.println(6, "LibraryLoader", StringBuilderCache.release(sb7), th);
            return false;
        }
    }

    public static void setupLibraryLoader(Loader loader, Context context) {
        sLoader = loader;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setupLibraryLoader: Loader ");
        sb.append(loader);
        sb.append(", Context ");
        sb.append(context);
        EarlyAVLog.println(5, "LibraryLoader", StringBuilderCache.release(sb), new Throwable("calling stack: "));
        addExtendSo("IESLiveStreamSDK");
        sWeakContext = new WeakReference<>(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean copyLibrary(java.lang.String r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            java.lang.String r11 = "LibraryLoader"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "copyLibrary"
            java.lang.String r3 = "c.s.av.ut.LibraryLoader"
            java.lang.String r7 = "copyLibrary failed: source so file \""
            r10 = 6
            r9 = 0
            r8 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            r1.<init>(r12)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            r2.<init>(r13)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            boolean r0 = r2.exists()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            if (r0 != 0) goto L34
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            r1.<init>(r7)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            r1.append(r2)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            java.lang.String r0 = "\" not exists"
            r1.append(r0)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            com.ss.avframework.utils.EarlyAVLog.println(r10, r11, r0, r8)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            return r9
        L34:
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            if (r0 == 0) goto L3d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
        L3d:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            r7.<init>(r2)     // Catch: java.lang.Exception -> L6d java.lang.Throwable -> Lbc
            java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> La6
            r12.<init>(r1)     // Catch: java.lang.Exception -> L6b java.lang.Throwable -> La6
            r0 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L68
        L4b:
            int r1 = r7.read(r2)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L68
            r0 = -1
            if (r1 == r0) goto L56
            r12.write(r2, r9, r1)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L68
            goto L4b
        L56:
            r12.flush()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L68
            r12.close()     // Catch: java.lang.Exception -> L5d
            goto L61
        L5d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L61:
            r7.close()     // Catch: java.lang.Exception -> La0
            goto La4
        L65:
            r1 = move-exception
            r8 = r12
            goto La9
        L68:
            r2 = move-exception
            r8 = r12
            goto L6f
        L6b:
            r2 = move-exception
            goto L6f
        L6d:
            r2 = move-exception
            r7 = r8
        L6f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r1.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = "copyLibrary failed: "
            r1.append(r0)     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> La6
            r1.append(r0)     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> La6
            com.ss.avframework.utils.EarlyAVLog.println(r10, r11, r0, r2)     // Catch: java.lang.Throwable -> La6
            if (r8 == 0) goto L94
            r8.close()     // Catch: java.lang.Exception -> L90
            goto L94
        L90:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L94:
            if (r7 == 0) goto La5
            r7.close()     // Catch: java.lang.Exception -> L9a
            goto L9f
        L9a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            return r9
        L9f:
            return r9
        La0:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        La4:
            r9 = 1
        La5:
            return r9
        La6:
            r1 = move-exception
            if (r8 == 0) goto Lb1
        La9:
            r8.close()     // Catch: java.lang.Exception -> Lad
            goto Lb1
        Lad:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        Lb1:
            if (r7 == 0) goto Lbd
            r7.close()     // Catch: java.lang.Exception -> Lb7
            throw r1
        Lb7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            throw r1
        Lbc:
            r1 = move-exception
        Lbd:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.utils.LibraryLoader.copyLibrary(java.lang.String, java.lang.String):boolean");
    }
}
