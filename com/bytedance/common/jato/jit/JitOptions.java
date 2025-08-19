package com.bytedance.common.jato.jit;

import android.os.Build;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class JitOptions {
    public static native void compilerOptionsSupport14();

    public static native long[] getCompileThreshold();

    public static native int getJitTaskCount();

    public static native void setCompileThreshold(int i, int i2, int i3, int i4, int i5);

    public static native void setCompilerOptions(String[] strArr);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static class CompileThreshold {
        public long compileThreshold;
        public long invokeTransitionWeight;
        public long osrThreshold;
        public long priorityThreadWeight;
        public long warmupThreshold;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.compileThreshold);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.warmupThreshold);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.osrThreshold);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.priorityThreadWeight);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.invokeTransitionWeight);
            return StringBuilderCache.release(sb);
        }
    }

    public static CompileThreshold getCompileThresholdExplicit() {
        long[] compileThreshold;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || i > 32 || (compileThreshold = getCompileThreshold()) == null || compileThreshold.length != 5) {
            return null;
        }
        CompileThreshold compileThreshold2 = new CompileThreshold();
        compileThreshold2.compileThreshold = compileThreshold[0];
        compileThreshold2.warmupThreshold = compileThreshold[1];
        compileThreshold2.osrThreshold = compileThreshold[2];
        compileThreshold2.priorityThreadWeight = compileThreshold[3];
        compileThreshold2.invokeTransitionWeight = compileThreshold[4];
        return compileThreshold2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setCompilerOptionsDebugInfoExplicit(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.add("--no-generate-debug-info");
            arrayList.add("--no-generate-mini-debug-info");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String[] strArr = new String[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            i++;
        }
        setCompilerOptions(strArr);
    }

    public static void setCompilerOptionsExplicit(boolean z, boolean z2) {
        int i;
        if (z) {
            i = 32;
        } else {
            i = 0;
        }
        setCompilerOptionsExplicit(i, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void setCompilerOptionsExplicit(int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("--inline-max-code-units=");
            sb.append(i);
            arrayList.add(StringBuilderCache.release(sb));
        }
        if (!z) {
            arrayList.add("--no-generate-debug-info");
            arrayList.add("--no-generate-mini-debug-info");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String[] strArr = new String[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        setCompilerOptions(strArr);
    }

    public static void setCompileThresholdExplicit(int i, int i2, int i3, int i4, int i5) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29 && i6 <= 32) {
            setCompileThreshold(i, i2, i3, i4, i5);
        }
    }
}
