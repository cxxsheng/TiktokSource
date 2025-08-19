package com.bytedance.common.profilesdk.core;

import android.os.Build;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class Dex2oat {
    public static File sBinary;
    public List<String> options;
    public File redirectOutput;

    public static boolean isValid() {
        return VersionUtils.isNOP();
    }

    public static class Builder {
        public List<String> mOptions = new ArrayList();
        public File redirectOutput;

        public Dex2oat build() {
            Dex2oat dex2oat = new Dex2oat();
            dex2oat.options = this.mOptions;
            dex2oat.redirectOutput = this.redirectOutput;
            return dex2oat;
        }

        public Builder redirectOutput(File file) {
            this.redirectOutput = file;
            return this;
        }

        public Builder addOption(String str) {
            this.mOptions.add(str);
            return this;
        }

        public Builder addOptions(List<String> list) {
            this.mOptions.addAll(list);
            return this;
        }
    }

    public static File install() {
        if (VersionUtils.isR()) {
            return FileUtils.getSo("dxo11");
        }
        return FileUtils.getSo("dxo10");
    }

    public int run() throws InterruptedException {
        boolean z;
        if (VersionUtils.isNOP()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("dex2oat");
            arrayList.addAll(this.options);
            int iWaitFor = -1;
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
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
                iWaitFor = processBuilder.start().waitFor();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append(" ");
                }
                if (iWaitFor == 0) {
                    z = true;
                } else {
                    z = false;
                }
                EnsureManager.ensureTrue(z, "dex2oat return " + iWaitFor);
                Logger.d("dex2oat took " + jUptimeMillis2 + "ms, ret=" + iWaitFor + ", cmd=" + sb.toString());
                return iWaitFor;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.co.Dex2oat", "ru", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                Logger.d(e.toString());
                return iWaitFor;
            }
        }
        return -100;
    }
}
