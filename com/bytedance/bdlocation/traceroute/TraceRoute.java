package com.bytedance.bdlocation.traceroute;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes41.dex */
public class TraceRoute {
    public static volatile boolean loadLibrary;
    public static TraceRoute mInstance;
    public TraceRouteCallback callback;
    public int maxTtl = 64;
    public int queryCount = 3;

    public native int execute(String[] strArr);

    public static TraceRoute getInstance() {
        if (mInstance == null) {
            synchronized (TraceRoute.class) {
                if (mInstance == null) {
                    mInstance = new TraceRoute();
                }
            }
        }
        return mInstance;
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("traceroute-lib");
            loadLibrary = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.traceroute.TraceRoute", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e(O.C("traceroute-lib load error:", th.getMessage()));
        }
    }

    public void setCallback(TraceRouteCallback traceRouteCallback) {
        this.callback = traceRouteCallback;
    }

    public void setMaxTtl(int i) {
        this.maxTtl = i;
    }

    public void setQueryCount(int i) {
        this.queryCount = i;
    }

    public void appendResult(String str) {
        TraceRouteCallback traceRouteCallback = this.callback;
        if (traceRouteCallback != null) {
            traceRouteCallback.onUpdate(str);
        }
    }

    public synchronized void traceRoute(String str) {
        if (!loadLibrary) {
            return;
        }
        try {
            traceRoute(new String[]{str, String.valueOf(this.queryCount), String.valueOf(this.maxTtl)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.traceroute.TraceRoute", "traceRoute", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("traceRoute TraceRoute：exception:");
        }
    }

    private TraceRouteResult traceRoute(String[] strArr) {
        if (!loadLibrary) {
            return null;
        }
        try {
            TraceRouteResult traceRouteResult = new TraceRouteResult();
            traceRouteResult.setCode(execute(strArr));
            if (traceRouteResult.getCode() == 0) {
                traceRouteResult.setMessage("execute traceroute successed");
                this.callback.onSuccess(traceRouteResult);
                return traceRouteResult;
            }
            traceRouteResult.setMessage("execute traceroute failed.");
            this.callback.onFailed(traceRouteResult.getCode(), traceRouteResult.getMessage());
            return traceRouteResult;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.traceroute.TraceRoute", "traceRoute", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e(O.C("traceroute-lib load error:", th.getMessage()));
            return null;
        }
    }
}
