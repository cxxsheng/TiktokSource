package com.bytedance.pangle.e;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class a {
    /* renamed from: com_bytedance_pangle_e_a_-1183078356_java_lang_Runtime_exec, reason: not valid java name */
    public static Process m619com_bytedance_pangle_e_a_1183078356_java_lang_Runtime_exec(Runtime runtime, String[] strArr) throws IOException {
        if (HeliosOptimize.shouldSkip(102900, runtime)) {
            return runtime.exec(strArr);
        }
        Object[] objArr = {strArr};
        if (HeliosOptimize.shouldSkip(102900, runtime, objArr)) {
            return runtime.exec(strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/lang/String;)Ljava/lang/Process;");
        extraInfo.setHashTokenValue(-1183078356);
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

    public static void a(final InputStream inputStream) {
        com.bytedance.pangle.d.e.a(new Runnable() { // from class: com.bytedance.pangle.e.a.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            ZeusLogger.d("Zeus/install_pangle", "exec cmd info : ".concat(line));
                        } else {
                            return;
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pan24.e.a$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        ZeusLogger.errReport("Zeus/install_pangle", "execCmd consumeInputStream failed : ".concat(String.valueOf(e)));
                        return;
                    } finally {
                        com.bytedance.pangle.util.g.a(bufferedReader);
                    }
                }
            }
        });
    }

    public static boolean a(String[] strArr) {
        if (strArr.length <= 0) {
            return false;
        }
        try {
            Process processM619com_bytedance_pangle_e_a_1183078356_java_lang_Runtime_exec = m619com_bytedance_pangle_e_a_1183078356_java_lang_Runtime_exec(Runtime.getRuntime(), strArr);
            InputStream errorStream = processM619com_bytedance_pangle_e_a_1183078356_java_lang_Runtime_exec.getErrorStream();
            InputStream inputStream = processM619com_bytedance_pangle_e_a_1183078356_java_lang_Runtime_exec.getInputStream();
            a(errorStream);
            a(inputStream);
            if (processM619com_bytedance_pangle_e_a_1183078356_java_lang_Runtime_exec.waitFor() != 0) {
                ZeusLogger.errReport("Zeus/install_pangle", O.C("exec dex2oat failed : ", Arrays.toString(strArr)));
                return false;
            }
            return true;
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } catch (InterruptedException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }
}
