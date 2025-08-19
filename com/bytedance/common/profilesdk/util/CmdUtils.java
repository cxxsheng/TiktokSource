package com.bytedance.common.profilesdk.util;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.deximage.Deximage;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class CmdUtils {
    public static Process com_bytedance_common_profilesdk_util_CmdUtils_1053969257_java_lang_Runtime_exec(Runtime runtime, String[] strArr) throws IOException {
        if (HeliosOptimize.shouldSkip(102900, runtime)) {
            return runtime.exec(strArr);
        }
        Object[] objArr = {strArr};
        if (HeliosOptimize.shouldSkip(102900, runtime, objArr)) {
            return runtime.exec(strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/lang/String;)Ljava/lang/Process;");
        extraInfo.setHashTokenValue(1053969257);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, "java.lang.Process", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Process) resultPreInvoke.getReturnValue();
        }
        Process processExec = runtime.exec(strArr);
        heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, processExec, extraInfo, true);
        return processExec;
    }

    public static void consumeInputStream(final InputStream inputStream) {
        Deximage.sExecutor.execute(new Runnable() { // from class: com.bytedance.common.profilesdk.util.CmdUtils.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws IOException {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("exec cmd info : ");
                                    sb.append(line);
                                    Logger.d(StringBuilderCache.release(sb));
                                } else {
                                    bufferedReader.close();
                                    return;
                                }
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.CmdUtils$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("execCmd consumeInputStream failed : ");
                                sb2.append(e);
                                Logger.d(StringBuilderCache.release(sb2));
                                bufferedReader.close();
                                return;
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.com.pro41.uti.CmdUtils$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                throw th;
                            }
                        }
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.com.pro41.uti.CmdUtils$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        return;
                    }
                }
            }
        });
    }

    public static Process exec(String[] strArr) {
        return com_bytedance_common_profilesdk_util_CmdUtils_1053969257_java_lang_Runtime_exec(Runtime.getRuntime(), strArr);
    }

    public static boolean execCmd(String[] strArr) {
        long jUptimeMillis;
        StringBuilder sb;
        if (strArr.length <= 0) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            sb2.append(str);
            sb2.append(" ");
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        int iWaitFor = -1;
        try {
            try {
                try {
                    Process processExec = exec(strArr);
                    InputStream errorStream = processExec.getErrorStream();
                    InputStream inputStream = processExec.getInputStream();
                    consumeInputStream(errorStream);
                    consumeInputStream(inputStream);
                    iWaitFor = processExec.waitFor();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.CmdUtils", "execCmd", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    Logger.d("Exec failed InterruptedException: " + e.toString());
                    jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                    sb = new StringBuilder("Reture: ");
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.pro41.uti.CmdUtils", "execCmd", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                Logger.d("Exec failed IOException: " + e2.toString());
                jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                sb = new StringBuilder("Reture: ");
            }
            if (iWaitFor != 0) {
                Logger.d("Exec failed: " + Arrays.toString(strArr));
                jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                sb = new StringBuilder("Reture: ");
                sb.append(iWaitFor);
                sb.append(" cmd: ");
                sb.append(sb2.toString());
                sb.append(jUptimeMillis);
                sb.append("ms");
                Logger.d(sb.toString());
                return false;
            }
            Logger.d("Reture: " + iWaitFor + " cmd: " + sb2.toString() + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms");
            return true;
        } catch (Throwable th) {
            Logger.d("Reture: " + iWaitFor + " cmd: " + sb2.toString() + (SystemClock.uptimeMillis() - jUptimeMillis2) + "ms");
            throw th;
        }
    }
}
