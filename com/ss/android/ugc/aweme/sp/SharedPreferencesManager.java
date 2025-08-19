package com.ss.android.ugc.aweme.sp;

import X.C0I2X;
import X.C1259950imc;
import X.C14JV;
import X.C997103oM;
import android.app.Instrumentation;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class SharedPreferencesManager {
    public Constructor constructor;
    public boolean hasObtained;
    public HashMap lockMap;
    public Map<String, File> mOrignalSharedPrefsPaths;
    public File mPreferencesDir;
    public Map<String, File> mSharedPrefsPaths;
    public Map<File, SharedPreferences> sSharedPrefsCache;
    public Class<?> sharedPreferencesImplClass;

    public static SharedPreferencesManager getInstance() {
        return C0I2X.LIZ;
    }

    public SharedPreferencesManager() {
        this.sSharedPrefsCache = Collections.synchronizedMap(new HashMap());
        this.mSharedPrefsPaths = Collections.synchronizedMap(new HashMap());
        this.lockMap = new HashMap();
    }

    public static void hookInstrumentation() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Field declaredField;
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
            if (declaredMethod == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || (declaredField = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("mInstrumentation")) == null) {
                return;
            }
            declaredField.setAccessible(true);
            Instrumentation instrumentation = (Instrumentation) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            if (instrumentation != null && !(instrumentation instanceof SpInstrumentationWrapper)) {
                declaredField.set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new SpInstrumentationWrapper(instrumentation));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.sha18", "hoins5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private File getDataDirAbove24(Context context) {
        return context.getDataDir();
    }

    public static File ensurePrivateDirExists(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private File getDataDir(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return getDataDirAbove24(context);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParentFile();
    }

    private File getPreferencesDir(Context context) {
        if (this.mPreferencesDir == null) {
            this.mPreferencesDir = new File(getDataDir(context), "shared_prefs");
        }
        File file = this.mPreferencesDir;
        ensurePrivateDirExists(file);
        return file;
    }

    private File getSharedPreferencesPath(Context context, String str) {
        File preferencesDir = getPreferencesDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".xml");
        return makeFilename(preferencesDir, StringBuilderCache.release(sb));
    }

    private File makeFilename(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("File ");
        sb.append(str);
        sb.append(" contains a path separator");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public SharedPreferences getSharedPreferences(Context context, String str) {
        long jUptimeMillis;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        File sharedPreferencesPath = this.mSharedPrefsPaths.get(str);
        if (sharedPreferencesPath == null) {
            jUptimeMillis = SystemClock.uptimeMillis();
            Object obj = this.lockMap.get(str);
            if (obj == null) {
                synchronized (this.lockMap) {
                    obj = this.lockMap.get(str);
                    if (obj == null) {
                        obj = new Object();
                        this.lockMap.put(str, obj);
                    }
                }
            }
            synchronized (obj) {
                sharedPreferencesPath = this.mSharedPrefsPaths.get(str);
                if (sharedPreferencesPath == null) {
                    sharedPreferencesPath = getSharedPreferencesPath(context, str);
                    if (!this.hasObtained && this.mOrignalSharedPrefsPaths == null) {
                        Context context2 = (Context) JavaCalls.getField(context, "mBase");
                        if (context2 != null) {
                            this.mOrignalSharedPrefsPaths = (Map) JavaCalls.getField(context2, "mSharedPrefsPaths");
                        }
                        this.hasObtained = true;
                    }
                    Map<String, File> map = this.mOrignalSharedPrefsPaths;
                    if (map != null && map.containsValue(sharedPreferencesPath)) {
                        return null;
                    }
                    this.mSharedPrefsPaths.put(str, sharedPreferencesPath);
                }
            }
        } else {
            jUptimeMillis = 0;
        }
        return getSharedPreferences(str, sharedPreferencesPath, jUptimeMillis);
    }

    public SharedPreferences getSharedPreferences(String str, File file, long j) {
        SharedPreferences c14jv = this.sSharedPrefsCache.get(file);
        if (c14jv == null) {
            if (j == 0) {
                j = SystemClock.uptimeMillis();
            }
            synchronized (file) {
                c14jv = this.sSharedPrefsCache.get(file);
                if (c14jv == null) {
                    c14jv = new C14JV(str, file);
                    this.sSharedPrefsCache.put(file, c14jv);
                }
            }
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.getClass();
        if (j > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            c1259950imc.LJIJJLI.put(str, Long.valueOf(SystemClock.uptimeMillis() - j));
        }
        return c14jv;
    }
}
