package com.ss.android.ugc.aweme.hamlet.impl.vbridge.module;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface BaseModule extends IVBridgeModule {
    public static final Gson GSON = new Gson();

    /* renamed from: com.ss.android.ugc.aweme.hamlet.impl.vbridge.module.BaseModule$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Gson gson = BaseModule.GSON;
        }

        public static String toJson(Object obj) {
            try {
                return BaseModule.GSON.toJson(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.vbridge.mod.BaseModule", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }

        public static <T> T fromJson(String str, Type type) {
            try {
                return (T) BaseModule.GSON.fromJson(str, type);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.vbridge.mod.BaseModule", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }

        public static <T> T fromJson(String str, Class<T> cls) {
            try {
                return (T) BaseModule.GSON.fromJson(str, (Class) cls);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.vbridge.mod.BaseModule", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }

        public static void add(JSONObject jSONObject, String str, int i) throws JSONException {
            try {
                jSONObject.put(str, i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.mod.BaseModule", "a", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public static void add(JSONObject jSONObject, String str, Object obj) throws JSONException {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.mod.BaseModule", "a", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public static void add(JSONObject jSONObject, String str, String str2) throws JSONException {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.mod.BaseModule", "a", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
