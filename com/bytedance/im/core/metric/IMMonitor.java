package com.bytedance.im.core.metric;

import O.O;
import X.InterfaceC20422714ow;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.optimize.IMMonitorOptHelper;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.base.WCDBException;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class IMMonitor implements IIMMonitor {
    public static final IMMonitor LIZ = new IMMonitor();
    public static IImMonitor LIZIZ;

    @JvmStatic
    public static final String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        if (stackTrace != null) {
            for (int i = 0; i < stackTrace.length; i++) {
                if (i > 0) {
                    sb.append("\n");
                }
                sb.append(stackTrace[i].getClassName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTrace[i].getMethodName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTrace[i].getLineNumber());
            }
        }
        if (sb.length() > 1000) {
            sb.substring(0, 999);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final boolean LJFF(IMSdkContext imSdkContext, String str) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        LIZ.getClass();
        IImMonitor iImMonitor = LIZIZ;
        if (iImMonitor != null) {
            return iImMonitor.needDropEventBySampling(str);
        }
        return false;
    }

    @Override // com.bytedance.im.core.metric.IIMMonitor
    public final void monitorException2(IIMSdkClientInternal imSdkContext, Throwable e) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(e, "e");
        if (imSdkContext instanceof IMSdkContext) {
            LIZLLL((IMSdkContext) imSdkContext, e);
        }
    }

    @JvmStatic
    public static final IMEventMonitorBuilder LJI(RequestItem requestItem, boolean z) {
        Map<IMCMD, InterfaceC20422714ow> map = IMMonitorOptHelper.LIZ;
        IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(requestItem.imSdkContext);
        iMEventMonitorBuilderLIZIZ.LIZJ.put("duration", Long.valueOf(SystemClock.uptimeMillis() - requestItem.i));
        IMCMD imcmdFromValue = IMCMD.fromValue(requestItem.h3());
        if (imcmdFromValue == null) {
            imcmdFromValue = IMCMD.IMCMD_NOT_USED;
        }
        InterfaceC20422714ow interfaceC20422714ow = (InterfaceC20422714ow) ((HashMap) IMMonitorOptHelper.LIZ).get(imcmdFromValue);
        if (interfaceC20422714ow != null) {
            interfaceC20422714ow.LIZ(iMEventMonitorBuilderLIZIZ);
        } else {
            iMEventMonitorBuilderLIZIZ.LIZ = "unknown";
            iMEventMonitorBuilderLIZIZ.LIZIZ = "not_use";
        }
        if (z) {
            iMEventMonitorBuilderLIZIZ.LIZJ.put("success", 1);
        } else {
            iMEventMonitorBuilderLIZIZ.LIZJ.put("error", Integer.valueOf(requestItem.h));
            iMEventMonitorBuilderLIZIZ.LIZJ.put("success", 0);
            if (requestItem.d != null) {
                iMEventMonitorBuilderLIZIZ.LIZLLL.put("origin_request", requestItem.d);
            }
            if (requestItem.e != null) {
                iMEventMonitorBuilderLIZIZ.LIZLLL.put("origin_response", requestItem.e);
                return iMEventMonitorBuilderLIZIZ;
            }
        }
        return iMEventMonitorBuilderLIZIZ;
    }

    @JvmStatic
    public static final void LIZLLL(IMSdkContext imSdkContext, Throwable e) {
        Integer numValueOf;
        WCDBException wCDBException;
        WCDBException wCDBException2;
        WCDBException.Code code;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(e, "e");
        LIZ.getClass();
        if (LIZIZ(imSdkContext, "im_sdk_db_monitor_exception", 1.0f)) {
            boolean z = false;
            String message = "";
            try {
                if (e.getMessage() != null) {
                    message = e.getMessage();
                }
                String stackTraceString = Log.getStackTraceString(e);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                if (stackTraceString.length() > 2000) {
                    stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "substring(...)");
                }
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_db_monitor_exception";
                teaEventMonitorBuilder.LIZ(message, "error_msg");
                if (e instanceof WCDBException) {
                    z = true;
                }
                teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "use_wcdb2");
                String stringForLog = null;
                if ((e instanceof WCDBException) && (wCDBException2 = (WCDBException) e) != null && (code = wCDBException2.code) != null) {
                    numValueOf = Integer.valueOf(code.value());
                } else {
                    numValueOf = null;
                }
                teaEventMonitorBuilder.LIZ(numValueOf, "wcdb_error_code");
                if ((e instanceof WCDBException) && (wCDBException = (WCDBException) e) != null) {
                    stringForLog = wCDBException.toStringForLog();
                }
                teaEventMonitorBuilder.LIZ(stringForLog, "wcdb_error_msg");
                teaEventMonitorBuilder.LIZ(stackTraceString, "error_stack");
                teaEventMonitorBuilder.LJFF();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.met5.imm10", "rttea1", "java/lang/Exception", ProfileManager.VERSION);
                IImMonitor iImMonitor = LIZIZ;
                if (iImMonitor != null) {
                    iImMonitor.LIZ(e2);
                }
            }
        }
        LIZ.getClass();
        IImMonitor iImMonitor2 = LIZIZ;
        if (iImMonitor2 != null && imSdkContext.LJIIIZ.getOptions().monitorExceptionByBiz) {
            iImMonitor2.LIZ(e);
            return;
        }
        IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(imSdkContext);
        iMEventMonitorBuilderLIZIZ.LIZ = "core";
        iMEventMonitorBuilderLIZIZ.LIZIZ = "task_exception";
        iMEventMonitorBuilderLIZIZ.LIZJ.put("error", e.toString());
        iMEventMonitorBuilderLIZIZ.LIZJ.put("error_stack", LIZ(e));
        iMEventMonitorBuilderLIZIZ.LIZ();
    }

    @JvmStatic
    public static final boolean LIZIZ(IMSdkContext imSdkContext, String str, float f) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (imSdkContext.getOptions().isMonitorSampleBySDK) {
            if (f <= 0.0f || new SecureRandom().nextDouble() >= f) {
                return false;
            }
            return true;
        }
        LIZ.getClass();
        IImMonitor iImMonitor = LIZIZ;
        if (iImMonitor == null) {
            return false;
        }
        return iImMonitor.LJI(f, str);
    }

    @JvmStatic
    public static final void LIZJ(IMSdkContext imSdkContext, String serviceName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        LIZ.getClass();
        IImMonitor iImMonitor = LIZIZ;
        if (iImMonitor != null) {
            iImMonitor.LIZJ(serviceName, jSONObject);
        }
        IMLogInternal iMLogInternalLJIILIIL = imSdkContext.getIMLogInternal();
        if (iMLogInternalLJIILIIL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("serviceName=");
            sb.append(serviceName);
            sb.append(" duration=");
            sb.append(jSONObject);
            sb.append(" logExtra=");
            sb.append((Object) null);
            iMLogInternalLJIILIIL.LJFF("monitor", StringBuilderCache.release(sb), null);
        }
    }

    @JvmStatic
    public static final void LJ(IMSdkContext imSdkContext, String serviceName, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(key, 1.0f);
            jSONObject.put("service", serviceName);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.met5.imm10", "moocou", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IImMonitor iImMonitor = LIZIZ;
        if (iImMonitor != null) {
            iImMonitor.LIZIZ(jSONObject);
        }
        IMLogInternal iMLogInternalLJIILIIL = imSdkContext.getIMLogInternal();
        if (iMLogInternalLJIILIIL != null) {
            iMLogInternalLJIILIIL.LJFF("monitor", O.C("serviceName=", serviceName, " key=", key, " value=1.0"), null);
        }
    }
}
