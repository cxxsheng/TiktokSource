package com.bytedance.ies.ugc.aweme.evil.script;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.exception.ScriptException;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodContext;
import com.bytedance.ies.ugc.aweme.script.core.method.NativeScriptMethodContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ScriptEngineNew {
    public static final ScriptEngineNew LIZ = new ScriptEngineNew();

    private final native Object native_execute(String str, long j, long j2, long j3, long j4, long j5, IScriptMethodContext iScriptMethodContext, LogMonitor logMonitor);

    private final native Object native_execute_unsafe(String str, long j, long j2, long j3, IScriptMethodContext iScriptMethodContext, LogMonitor logMonitor);

    public final void LIZ(String scriptStr, long j, long j2, long j3, long j4, NativeScriptMethodContext nativeScriptContext, IScriptMethodContext scriptContext, LogMonitor logMonitor) {
        char c;
        Intrinsics.checkNotNullParameter(scriptStr, "scriptStr");
        Intrinsics.checkNotNullParameter(nativeScriptContext, "nativeScriptContext");
        Intrinsics.checkNotNullParameter(scriptContext, "scriptContext");
        try {
            try {
                native_execute(scriptStr, j, j2, j3, j4, nativeScriptContext.LIZ, scriptContext, logMonitor);
            } catch (ScriptException e) {
                e = e;
                c = 3;
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.scr8.ScriptEngineNew", "executeOpt", "com/bytedance/ies/ugc/aweme/script/core/exception/ScriptException", ProfileManager.VERSION);
                if (e.isShouldReport() && logMonitor != null) {
                    int iCode = e.code();
                    String message = e.getMessage();
                    if (message == null) {
                        message = "no message";
                    }
                    Pair<String, String>[] pairArr = new Pair[4];
                    pairArr[0] = new Pair<>("source", scriptStr);
                    String message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    pairArr[1] = new Pair<>(MiPushCommandMessage.KEY_REASON, message2);
                    pairArr[2] = new Pair<>("location", e.getLocation());
                    pairArr[c] = new Pair<>("context", scriptContext.toString());
                    logMonitor.logExpressionWarn(iCode, message, pairArr);
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.scr8.ScriptEngineNew", "executeOpt", "java/lang/Exception", ProfileManager.VERSION);
                if (logMonitor != null) {
                    String message3 = e.getMessage();
                    if (message3 == null) {
                        message3 = "no message";
                    }
                    Pair<String, String>[] pairArr2 = new Pair[3];
                    pairArr2[0] = new Pair<>("source", scriptStr);
                    String message4 = e.getMessage();
                    if (message4 == null) {
                        message4 = "";
                    }
                    pairArr2[1] = new Pair<>(MiPushCommandMessage.KEY_REASON, message4);
                    pairArr2[2] = new Pair<>("context", scriptContext.toString());
                    logMonitor.logExpressionWarn(-30000, message3, pairArr2);
                }
            }
        } catch (ScriptException e3) {
            e = e3;
            c = 3;
        } catch (Exception e4) {
            e = e4;
        }
    }
}
