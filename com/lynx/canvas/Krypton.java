package com.lynx.canvas;

import android.app.ActivityManager;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public class Krypton {
    public static volatile Krypton LJ;
    public volatile boolean LIZ;
    public IKryptonNativeLibraryLoader LIZIZ;
    public Context LIZJ;
    public final ConcurrentHashMap<String, IKryptonJavaLogger> LIZLLL = new ConcurrentHashMap<>();

    public interface IKryptonJavaLogger {
        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void v(String str, String str2);

        void w(String str, String str2);
    }

    public interface IKryptonNativeLibraryLoader {
        void loadLibrary(String str);
    }

    public native void nativeRegisterLogger(String str, long j);

    public static Krypton inst() {
        if (LJ == null) {
            synchronized (Krypton.class) {
                if (LJ == null) {
                    LJ = new Krypton();
                }
            }
        }
        return LJ;
    }

    public static boolean triggerLoadLibrary(String str, boolean z) {
        return inst().loadLibrary(str, z);
    }

    public void registerLogger(String str, IKryptonJavaLogger iKryptonJavaLogger) {
        if (str == null) {
            return;
        }
        if (iKryptonJavaLogger == null) {
            this.LIZLLL.remove(str);
        } else {
            this.LIZLLL.put(str, iKryptonJavaLogger);
        }
    }

    public synchronized void init(IKryptonNativeLibraryLoader iKryptonNativeLibraryLoader, Context context) {
        try {
            if (((ActivityManager) context.getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                if (this.LIZ) {
                    KryptonLLog.w("Krypton", "Krypton has already been initialized");
                    return;
                }
                this.LIZIZ = iKryptonNativeLibraryLoader;
                this.LIZJ = context;
                if (!loadLibrary("krypton", true)) {
                    return;
                }
                KryptonLLog.i("Krypton", "Native Krypton Library load success ");
                this.LIZ = true;
                return;
            }
        } catch (Throwable unused) {
        }
        KryptonLLog.e("Krypton", "Krypton not support with device do not support ES3");
    }

    public boolean loadLibrary(String str, boolean z) {
        try {
            IKryptonNativeLibraryLoader iKryptonNativeLibraryLoader = this.LIZIZ;
            if (iKryptonNativeLibraryLoader != null) {
                iKryptonNativeLibraryLoader.loadLibrary(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Native library load ");
                sb.append(str);
                sb.append(" success with native library loader");
                KryptonLLog.i("Krypton", StringBuilderCache.release(sb));
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Native library load ");
            sb2.append(str);
            sb2.append(" success with System.loadLibrary");
            KryptonLLog.i("Krypton", StringBuilderCache.release(sb2));
            return true;
        } catch (RuntimeException e) {
            if (z) {
                if (this.LIZIZ == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Native library load ");
                    sb3.append(str);
                    sb3.append("from system with runtime exception ");
                    sb3.append(e.getMessage());
                    KryptonLLog.e("Krypton", StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Native Library load from ");
                    sb4.append(this.LIZIZ.getClass().getName());
                    sb4.append(" with runtime exception ");
                    sb4.append(e.getMessage());
                    KryptonLLog.e("Krypton", StringBuilderCache.release(sb4));
                    return false;
                }
            }
            return false;
        } catch (UnsatisfiedLinkError e2) {
            if (z) {
                if (this.LIZIZ == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Native library load ");
                    sb5.append(str);
                    sb5.append("from system with error message ");
                    sb5.append(e2.getMessage());
                    KryptonLLog.e("Krypton", StringBuilderCache.release(sb5));
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Native Library load from ");
                    sb6.append(this.LIZIZ.getClass().getName());
                    sb6.append(" with error message ");
                    sb6.append(e2.getMessage());
                    KryptonLLog.e("Krypton", StringBuilderCache.release(sb6));
                    return false;
                }
            }
            return false;
        }
    }
}
