package com.bytedance.common.profilesdk.core;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.CmdUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class Oatdump {
    public File classListOutput;
    public File imageOutput;
    public List<String> options;
    public List<String> outClassNames;

    public static class Builder {
        public File classListOutput;
        public File imageOutput;
        public List<String> options = new ArrayList();
        public List<String> outClassNames;

        public Oatdump build() {
            Oatdump oatdump = new Oatdump();
            oatdump.options = this.options;
            oatdump.imageOutput = this.imageOutput;
            oatdump.classListOutput = this.classListOutput;
            oatdump.outClassNames = this.outClassNames;
            return oatdump;
        }

        public Builder outClassList(List<String> list) {
            this.outClassNames = list;
            return this;
        }

        public Builder outputClassList(File file) {
            this.classListOutput = file;
            return this;
        }

        public Builder outputImage(File file) {
            this.imageOutput = file;
            return this;
        }

        public Builder addOption(String str) {
            this.options.add(str);
            return this;
        }
    }

    public static boolean dumpAppImage() {
        Builder builder = new Builder();
        builder.addOption("--image=/system/framework/boot.art");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--instruction-set=");
        sb.append(AppContext.getInstructionSet());
        builder.addOption(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("--app-oat=");
        sb2.append(AppContext.getPackageOdexPath());
        builder.addOption(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("--app-image=");
        sb3.append(AppContext.getPackageImagePath());
        builder.addOption(StringBuilderCache.release(sb3));
        builder.addOption("--no-disassemble");
        builder.addOption("--list-classes");
        if (builder.build().run() == 0) {
            return true;
        }
        return false;
    }

    public int run() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("oatdump");
        arrayList.addAll(this.options);
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(" ");
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            try {
                Logger.d("Oatdump: " + sb.toString());
                int iExecCmd = execCmd((String[]) arrayList.toArray(new String[0]));
                Logger.d("oatdump took " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms, ret=" + iExecCmd + ", cmd=" + sb.toString());
                return iExecCmd;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.co.Oatdump", "ru", "java/lang/Exception", ProfileManager.VERSION);
                Logger.d(e.toString());
                Logger.d("oatdump took " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms, ret=-1, cmd=" + sb.toString());
                return -1;
            }
        } catch (Throwable th) {
            Logger.d("oatdump took " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms, ret=-1, cmd=" + sb.toString());
            throw th;
        }
    }

    private int execCmd(String[] strArr) throws Throwable {
        try {
            Process processExec = CmdUtils.exec(strArr);
            comsumeInput(processExec.getInputStream());
            return processExec.waitFor();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.co.Oatdump", "execCmd", "java/io/IOException", ProfileManager.VERSION);
            Logger.e("Exec failed IOException: ", e);
            return -1;
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.pro41.co.Oatdump", "execCmd", "java/lang/InterruptedException", ProfileManager.VERSION);
            Logger.e("Exec failed InterruptedException: ", e2);
            return -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x005a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void comsumeInput(java.io.InputStream r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.core.Oatdump.comsumeInput(java.io.InputStream):void");
    }
}
