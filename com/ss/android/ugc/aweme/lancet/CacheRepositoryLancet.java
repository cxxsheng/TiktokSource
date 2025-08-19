package com.ss.android.ugc.aweme.lancet;

import O.O;
import X.C1258500ikH;
import X.C284700Az3;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.concurrent.Future;
import me.ele.lancet.base.Origin;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CacheRepositoryLancet {
    public static Method runMethod;
    public static Class workerClass;

    public static class SaveJSONObjectRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public JSONObject jsonObject;

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = this.jsonObject;
            if (C1258500ikH.LIZIZ) {
                try {
                    byte[] bArrLIZIZ = C284700Az3.LIZIZ(jSONObject);
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = C1258500ikH.LIZLLL;
                    if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync == null) {
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("pson_opt_keva_repo", 1);
                        C1258500ikH.LIZLLL = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
                    }
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBytesJustDisk("SP_EXPERIMENT_CACHE_COPY", bArrLIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.jso.pso", "sajsonob", "java/lang/Exception", ProfileManager.VERSION);
                    if (C1258500ikH.LIZJ) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }

        public SaveJSONObjectRunnable(JSONObject jSONObject) {
            this.jsonObject = jSONObject;
        }
    }

    public static Future run(Runnable runnable) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = workerClass;
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.dataplatform.Worker");
                workerClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            }
            Method declaredMethod = runMethod;
            if (declaredMethod == null) {
                declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("run", Runnable.class);
                declaredMethod.setAccessible(true);
                runMethod = declaredMethod;
            }
            return (Future) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{runnable});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.cac9", "ru", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static SharedPreferences getSharedPreferences(Context context, String str) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.cac9", "gsha1pre36", "java/lang/Exception", ProfileManager.VERSION);
            if (Build.VERSION.SDK_INT >= 24) {
                return KevaSpAopHook.getSharedPreferences(context.createDeviceProtectedStorageContext(), str, 0);
            }
            throw new RuntimeException(O.C("abtest SharedPreferences :", str));
        }
    }

    public static JSONObject getJSONObject(Context context, String str, String str2) {
        if (C1258500ikH.LIZIZ && "SP_EXPERIMENT_CACHE".equals(str) && "SP_EXPERIMENT_CACHE".equals(str2)) {
            boolean z = true;
            JSONObject jSONObjectLIZ = null;
            if (C1258500ikH.LIZIZ) {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = C1258500ikH.LIZLLL;
                if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync == null) {
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("pson_opt_keva_repo", 1);
                    C1258500ikH.LIZLLL = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
                }
                byte[] bArr = C1258500ikH.LIZ;
                byte[] bytesJustDisk = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getBytesJustDisk("SP_EXPERIMENT_CACHE_COPY", bArr);
                if (bytesJustDisk != bArr) {
                    jSONObjectLIZ = C284700Az3.LIZ(bytesJustDisk);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getJSONObject ");
            if (jSONObjectLIZ != null) {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            if (jSONObjectLIZ != null) {
                return jSONObjectLIZ;
            }
        }
        return (JSONObject) Origin.call();
    }

    public static void saveJSONObject(Context context, String str, String str2, JSONObject jSONObject) {
        if (C1258500ikH.LIZIZ && "SP_EXPERIMENT_CACHE".equals(str) && "SP_EXPERIMENT_CACHE".equals(str2)) {
            run(new SaveJSONObjectRunnable(jSONObject));
        }
        Origin.callVoid();
    }
}
