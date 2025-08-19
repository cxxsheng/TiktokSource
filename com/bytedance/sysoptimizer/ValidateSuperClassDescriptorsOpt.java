package com.bytedance.sysoptimizer;

import X.C698802hL;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ValidateSuperClassDescriptorsOpt {
    public static final AtomicBoolean sInit = new AtomicBoolean(false);
    public static volatile ICallback sCallback = null;

    public interface ICallback {
        int d(String str, String str2);

        int e(String str, String str2);

        int e(String str, String str2, Throwable th);
    }

    public static native int nStart();

    public static synchronized ICallback getCallback() {
        ICallback iCallback;
        iCallback = sCallback;
        if (iCallback == null) {
            iCallback = new ICallback() { // from class: com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.1
                @Override // com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.ICallback
                public int d(String str, String str2) {
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.ICallback
                public int e(String str, String str2) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.bytedance.sysoptimizer.ValidateSuperClassDescriptorsOpt.ICallback
                public int e(String str, String str2, Throwable th) {
                    PrintStream printStream = System.err;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(", ");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(th);
                    printStream.println(StringBuilderCache.release(sb));
                    return 0;
                }
            };
            updateCallback(iCallback);
        }
        return iCallback;
    }

    public static boolean isEnable() {
        ICallback callback = getCallback();
        int i = Build.VERSION.SDK_INT;
        if (i >= 27 && i <= 34) {
            if (!Process.is64Bit()) {
                callback.e("ValidateSuperClassDescriptorsOpt", "NOT SUPPORT 32Bit");
                return false;
            }
            for (String str : Build.SUPPORTED_ABIS) {
                if (!TextUtils.isEmpty(str) && str.startsWith("x86")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ONLY SUPPORT arm64-v8a.But current are ");
                    sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Build.SUPPORTED_ABIS));
                    callback.e("ValidateSuperClassDescriptorsOpt", StringBuilderCache.release(sb));
                    return false;
                }
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NOT SUPPORT API LEVEL ");
        sb2.append(i);
        callback.e("ValidateSuperClassDescriptorsOpt", StringBuilderCache.release(sb2));
        return false;
    }

    public static synchronized void updateCallback(ICallback iCallback) {
        sCallback = iCallback;
    }

    public static void start(boolean z, boolean z2, ICallback iCallback) {
        if (sInit.getAndSet(true)) {
            getCallback().e("ValidateSuperClassDescriptorsOpt", "Already init");
            return;
        }
        if (!isEnable()) {
            return;
        }
        updateCallback(iCallback);
        if (z) {
            LogVerbosityUtil.open();
        }
        if (z2) {
            C698802hL.LIZ();
        }
        if (SysOptimizer.loadOptimizerLibrary(null)) {
            nStart();
        }
    }
}
