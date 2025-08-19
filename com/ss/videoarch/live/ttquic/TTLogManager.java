package com.ss.videoarch.live.ttquic;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class TTLogManager implements TTLogListener {
    public static final String TAG = TTLogManager.class.getCanonicalName();
    public static final String[] mAlogEventKey = {"live_client_log_reserved", "live_client_log_request_start", "live_client_log_response", "live_client_log_net_info", "live_client_log_request_end"};
    public TTLogListener mListener;
    public Handler mLogHandler;
    public final Object mLogLock;
    public HandlerThread mLogThread;

    public static class Inner {
        public static final TTLogManager LIZ = new TTLogManager();
    }

    public static TTLogManager getInstance() {
        return Inner.LIZ;
    }

    public static int sdk_int() {
        return Build.VERSION.SDK_INT;
    }

    public TTLogManager() {
        this.mLogLock = new Object();
        init();
    }

    private void deInit() {
        Handler handler = this.mLogHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.mLogHandler = null;
        }
        HandlerThread handlerThread = this.mLogThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mLogThread = null;
        }
    }

    private void init() {
        if (this.mLogThread == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ttquic_log_manager");
            this.mLogThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (this.mLogHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(this.mLogThread.getLooper());
            QmiHandler.setName2(transmitHandler, "TTLogManager_init_mLogHandler");
            this.mLogHandler = transmitHandler;
        }
    }

    public void setLogListener(TTLogListener tTLogListener) {
        synchronized (this.mLogLock) {
            this.mListener = tTLogListener;
        }
    }

    @Override // com.ss.videoarch.live.ttquic.TTLogListener
    public void onMonitoryLog(final int i, final int i2, final String str) {
        Handler handler = this.mLogHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.videoarch.live.ttquic.TTLogManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (TTLogManager.this.mLogLock) {
                        TTLogListener tTLogListener = TTLogManager.this.mListener;
                        if (tTLogListener != null) {
                            tTLogListener.onMonitoryLog(i, i2, str);
                        }
                    }
                }
            });
        }
    }

    public void onAlog(final int i, final int i2, String str) {
        final JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.l.ttquic.TTLogManager", "onAlog", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = null;
        }
        Handler handler = this.mLogHandler;
        if (handler != null && jSONObject != null) {
            handler.post(new Runnable() { // from class: com.ss.videoarch.live.ttquic.TTLogManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (TTLogManager.this.mLogLock) {
                        int i3 = i;
                        if (i3 == 1 || i3 == 101) {
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(TTLogManager.mAlogEventKey[i2], jSONObject, "com.ss.videoarch.live.ttquic.TTLogManager", "com.ss.videoarch.live.ttquic.TTLogManager$1", "run", "()V", "0");
                        }
                    }
                }
            });
        }
    }
}
