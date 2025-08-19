package com.bytedance.kite_device.worker.loader.utils;

import O.O;
import X.C0HQY;
import X.C0I6A;
import X.C0I6F;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.worker.loader.utils.MiDetectHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.security.xsof.IMiSafetyDetectCallback;
import com.xiaomi.security.xsof.IMiSafetyDetectServer;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MiDetectHelper {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static Context LIZJ;
    public static Throwable LIZLLL;
    public static final Object LJ = new Object();
    public static volatile boolean LJFF = false;
    public static volatile boolean LJI = false;
    public static volatile IMiSafetyDetectServer LJII = null;
    public static final C0I6A LJIIIIZZ = new ServiceConnection() { // from class: X.0I6A
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            MiDetectHelper.LJI = false;
            MiDetectHelper.LJFF = false;
            MiDetectHelper.LJII = null;
            Object obj = MiDetectHelper.LJ;
            synchronized (obj) {
                obj.notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ThreadMethodProxy.start(new TransmitThread(new C0I6B(this, iBinder)));
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public static final Set<Map.Entry<C0I6F, IMiSafetyDetectCallback.Stub>> LJIIIZ = Collections.newSetFromMap(new ConcurrentHashMap());

    public static String LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PACKAGE_NAME", LIZJ.getPackageName());
            jSONObject.put("APP_KEY", LIZIZ);
            jSONObject.put("APP_ID", LIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.ut.MiDetectHelper", "gcompj", "org/json/JSONException", ProfileManager.VERSION);
            C0HQY.LIZJ("MiDetectHelper# ", e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static class BindServiceException extends RuntimeException {
        public BindServiceException(String str) {
            super(str);
        }

        public BindServiceException(String str, Throwable th) {
            super(str, th);
        }
    }

    public static synchronized boolean LIZJ(Context context) {
        C0HQY.LIZ("MiDetectHelper# ", "initMiSafety");
        if (LIZJ == null) {
            LIZJ = context.getApplicationContext();
        }
        if (TextUtils.isEmpty(LIZ)) {
            LIZ = "2882303761517509924";
        }
        if (TextUtils.isEmpty(LIZIZ)) {
            LIZIZ = "5571750917924";
        }
        return LIZ(LIZJ);
    }

    public static boolean LIZ(Context context) {
        if (LJI) {
            C0HQY.LIZLLL("MiDetectHelper# ", "Already bound.");
            return true;
        }
        try {
            LJFF = true;
            Intent intent = new Intent("com.xiaomi.security.xsof.SAFETY_DETECT_SERVICE");
            intent.setPackage("com.miui.securitycenter");
            LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, LJIIIIZZ, 1);
            if (LJI) {
                C0HQY.LIZLLL("MiDetectHelper# ", "bind success!");
                return true;
            }
            throw new BindServiceException("bind service failed");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.ut.MiDetectHelper", "bindMiSafetyService", "java/lang/Exception", ProfileManager.VERSION);
            LJFF = false;
            C0HQY.LIZIZ("MiDetectHelper# ", O.C("bind service error: ", e.getMessage()));
            LIZLLL = e;
            LJI = false;
            LJII = null;
            return false;
        }
    }

    public static boolean LIZLLL(C0I6F c0i6f) {
        if (LJFF) {
            Object obj = LJ;
            synchronized (obj) {
                try {
                    obj.wait(8000L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.loa.ut.MiDetectHelper", "waitForBindService", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                    c0i6f.onFailure(new BindServiceException("wait for bind service interrupted", e));
                    return false;
                }
            }
        }
        if (!LJI) {
            c0i6f.onFailure(new BindServiceException("bind service failed after timeout", LIZLLL));
            return false;
        }
        return true;
    }
}
