package com.bytedance.ieslivestreamsdk.tools;

import O.O;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.velivepusher.engine.ByteLoggerUtil;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.LibraryLoader;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class IESLiveJNITools {
    public static native void nativeIntJNI();

    public static void intJNI() {
        nativeIntJNI();
    }

    static {
        try {
            LibraryLoader.addExtendSo("IESLiveStreamSDK");
            MediaEngineFactory.getVersion();
            LibraryLoader.loadLibrary("IESLiveStreamSDK");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.t.IESLiveJNITools", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void onJniException(Object obj) throws JSONException {
        if (obj instanceof Throwable) {
            try {
                String strC = O.C("Jni Exception Cause:", Log.getStackTraceString((Throwable) obj));
                JSONObject jSONObjectPut = new JSONObject().put("product_line", "live").put("live_sdk_version", "19.1.0.6").put("report_version", 5).put("timestamp", System.currentTimeMillis()).put("mode", "push").put("project_key", "");
                jSONObjectPut.put("api", "LiveJNIExceptionTracer");
                jSONObjectPut.put("tag", "LiveJNIExceptionTracer");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("level", 0);
                jSONObject.put("tag", "LiveJNIExceptionTracer");
                jSONObject.put("msg", strC);
                jSONObjectPut.put("event_key", "jni_exception").put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                ByteLoggerUtil.onEventJSON(jSONObjectPut);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.t.IESLiveJNITools", "onJniException", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
