package com.bytedance.timon.ext.alog;

import X.C1248120iTX;
import X.InterfaceC1286490jTQ;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class AlogLoggerImpl implements ILogger {
    public static volatile AlogLoggerImpl LIZ;

    public static AlogLoggerImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (AlogLoggerImpl.class) {
                if (LIZ == null) {
                    LIZ = new AlogLoggerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void LIZ() {
        ALog.setDebug(true);
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final boolean LIZIZ() {
        if (ALog.isInitSuccess() && ALog.sConfig != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void d(String str, String str2) {
        ALog.d(str, str2);
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void i(String str, String str2) {
        ALog.i(str, str2);
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void v(String str, String str2) {
        ALog.v(str, str2);
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void e(String str, String str2, Throwable th) {
        ALog.e(str, str2, th);
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void w(String str, String str2, Throwable th) {
        ALog.w(str, str2, th);
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void LIZJ(long j, long j2, final C1248120iTX c1248120iTX) {
        ALog.syncFlush();
        ALogConfig aLogConfig = ALog.sConfig;
        Intrinsics.checkExpressionValueIsNotNull(aLogConfig, "ALog.sConfig");
        long j3 = 1000;
        ApmAgent.activeUploadAlog(aLogConfig.getLogDirPath(), j / j3, j2 / j3, "sky_eye_alog_scene", new IALogActiveUploadObserver() { // from class: X.0imR
            @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
            public final void flushAlogDataToFile() {
                ALog.syncFlush();
            }
        }, new InterfaceC1286490jTQ() { // from class: X.0iTx
            @Override // X.InterfaceC1286490jTQ
            public final void LIZ(JSONObject jSONObject, boolean z) {
                Object objOpt;
                if (jSONObject != null) {
                    objOpt = jSONObject.opt("code");
                } else {
                    objOpt = null;
                }
                c1248120iTX.LIZ(String.valueOf(objOpt), String.valueOf(jSONObject), z);
            }
        });
    }
}
