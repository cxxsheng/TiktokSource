package com.bytedance.common.profilesdk.core;

import android.os.Build;
import android.os.SystemClock;
import android.system.Os;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.SoUtils;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class Profman {
    public static File sBinary;
    public static boolean sInited;
    public static boolean sPreloadSo;
    public List<String> options;
    public File redirectOutput;

    public static String messageReturnCode(int i) {
        return i != 0 ? i != 1 ? i != 2 ? (i == 3 || i == 4) ? "IO error while reading profiles" : "Unknown error code" : "Bad profiles in merging, do clean-up." : "There is not enough new information added by the current profiles, skip." : "Profiles merged successfully.";
    }

    public static boolean isValid() {
        return VersionUtils.isPQR();
    }

    public static class Builder {
        public List<String> options = new ArrayList();
        public File redirectOutput;

        public Profman build() {
            Profman profman = new Profman();
            profman.options = this.options;
            profman.redirectOutput = this.redirectOutput;
            return profman;
        }

        public Builder redirectOutput(File file) {
            this.redirectOutput = file;
            return this;
        }

        public Builder addOption(String str) {
            this.options.add(str);
            return this;
        }
    }

    public static File install() {
        if (VersionUtils.isPQR()) {
            if (sPreloadSo) {
                File appSo = SoUtils.getAppSo("cvt");
                if (appSo.exists()) {
                    return appSo;
                }
                SoUtils.checkAndUnpackSo("cvt", "2");
                return new File(SoUtils.getUnpackedSoPath("cvt"));
            }
            return SoUtils.getAppSo("cvt");
        }
        return null;
    }

    public static File installConverter() {
        if (sInited) {
            return new File(AppContext.getContext().getDir("imageloader", 0), "converter");
        }
        File dir = AppContext.getContext().getDir("imageloader", 0);
        if (!dir.exists()) {
            dir.mkdir();
        }
        File file = new File(dir, "converter");
        if (!file.exists() && !FileUtils.extractAssetsFile("converter", file)) {
            Logger.d("extract failed.");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Os.chmod(file.getAbsolutePath(), 744);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.pro41.co.Profman", "installConverter", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.d("failed to chmod, go on anyway.");
            }
        }
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("install s3 converter not exist ");
            sb.append(file);
            Logger.d(StringBuilderCache.release(sb));
            return null;
        }
        sInited = true;
        return file;
    }

    public int loadso() throws InterruptedException, IOException {
        Logger.d("profman loadso");
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.options.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(" ");
        }
        sb.trimToSize();
        int iWaitFor = -1;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            ProcessBuilder processBuilder = new ProcessBuilder("/system/bin/app_process32");
            processBuilder.environment().put("LD_PRELOAD", sBinary.getAbsolutePath());
            if (VersionUtils.isQ()) {
                processBuilder.environment().put("LD_LIBRARY_PATH", "/apex/com.android.runtime/lib");
            }
            if (VersionUtils.isR()) {
                processBuilder.environment().put("LD_LIBRARY_PATH", "/apex/com.android.art/lib");
            }
            File file = this.redirectOutput;
            if (file != null && Build.VERSION.SDK_INT >= 26) {
                processBuilder.redirectOutput(file);
            }
            Process processStart = processBuilder.start();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(processStart.getOutputStream()));
            try {
                bufferedWriter.write(sb.toString());
                bufferedWriter.newLine();
                bufferedWriter.flush();
                bufferedWriter.close();
                iWaitFor = processStart.waitFor();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("profking took ");
                sb2.append(jUptimeMillis2);
                sb2.append("ms, ret=");
                sb2.append(iWaitFor);
                sb2.append(", options=");
                sb2.append(sb.toString());
                Logger.d(StringBuilderCache.release(sb2));
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.com.pro41.co.Profman", "loadso", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            bufferedWriter.close();
                            throw th2;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.com.pro41.co.Profman", "loadso", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    bufferedWriter.close();
                    throw th4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.co.Profman", "loadso", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Logger.d(e.toString());
        }
        if (iWaitFor != 0 && iWaitFor != 1) {
            EnsureManager.ensureNotReachHere("profking return " + iWaitFor + ". " + messageReturnCode(iWaitFor));
        }
        return iWaitFor;
    }

    public int run() {
        if (!isValid()) {
            return -100;
        }
        if (sBinary == null) {
            sBinary = install();
            Logger.d("install profman, path=" + sBinary);
        }
        File file = sBinary;
        int iWaitFor = -1;
        if (file != null && file.exists()) {
            if (VersionUtils.isPQR() && sPreloadSo) {
                return loadso();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(sBinary.getAbsolutePath());
            arrayList.addAll(this.options);
            synchronized (Profman.class) {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
                    if (VersionUtils.isQ()) {
                        processBuilder.environment().put("LD_LIBRARY_PATH", "/apex/com.android.runtime/lib");
                    }
                    if (VersionUtils.isR()) {
                        processBuilder.environment().put("LD_LIBRARY_PATH", "/apex/com.android.art/lib");
                    }
                    File file2 = this.redirectOutput;
                    if (file2 != null && Build.VERSION.SDK_INT >= 26) {
                        processBuilder.redirectOutput(file2);
                    }
                    iWaitFor = processBuilder.start().waitFor();
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(" ");
                    }
                    Logger.d("profman took " + jUptimeMillis2 + "ms, ret=" + iWaitFor + ", cmd=" + sb.toString());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.pro41.co.Profman", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    Logger.d(e.toString());
                }
                if (iWaitFor != 0 && iWaitFor != 1) {
                    EnsureManager.ensureNotReachHere("Profman return " + iWaitFor + ". " + messageReturnCode(iWaitFor));
                }
            }
            return iWaitFor;
        }
        EnsureManager.ensureNotReachHere("profman not exists");
        return -1;
    }
}
