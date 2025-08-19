package com.bytedance.method_discover;

import O.O;
import X.C0HQ4;
import X.C1259720imF;
import X.C1259740imH;
import X.C698802hL;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.method_discover.report.IReporter;
import com.bytedance.method_discover.stub.Stub1;
import com.bytedance.method_discover.stub.Stub2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MethodDiscover {
    public static final C1259740imH Companion = new Object() { // from class: X.0imH
    };
    public String cachePath;
    public IReporter reporter;
    public final ReentrantLock lock = new ReentrantLock();
    public final AtomicBoolean inRecord = new AtomicBoolean(false);

    private final native MethodInfo[] getAllExecutedMethodInternal();

    private final native boolean initNative(Map<String, Integer> map, String str, int i, String str2, long j, IReporter iReporter, boolean z, boolean z2, boolean z3, boolean z4);

    private final native String recordAllExecutedMethodsFastNative();

    public final native int getTestFunHotnessCount();

    public final native String recordAllExecutedMethods();

    public final native void registerMethodRecordWhenArtMethodRefresh(String str, int i);

    public final native void startHookAndLog();

    public final native boolean whenRecordAvailable(RecordCallback recordCallback);

    public final MethodInfo[] getAllExecutedMethod() {
        return getAllExecutedMethodInternal();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0imH] */
    static {
        ShadowHook.init();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("method_discover");
    }

    private final long getClassTableAddress() throws SecurityException {
        ClassLoader classLoader = Stub1.class.getClassLoader();
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), ClassLoader.class, new Object[]{"classTable"});
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type java.lang.reflect.Field");
        Field field = (Field) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        field.setAccessible(true);
        return field.getLong(classLoader);
    }

    public final String recordAllExecutedMethodsJavaLock() {
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            iReporter.onInfo("start recordAllExecutedMethodsJavaLock");
        }
        if (!this.inRecord.getAndSet(true)) {
            this.lock.lock();
            try {
                String strRecordAllExecutedMethodsFastNative = recordAllExecutedMethodsFastNative();
                IReporter iReporter2 = this.reporter;
                if (iReporter2 != null) {
                    iReporter2.onInfo("recordAllExecutedMethods success");
                }
                return strRecordAllExecutedMethodsFastNative;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.method_discover.MethodDiscover", "recordAllExecutedMethodsJavaLock", "java/lang/Throwable", ProfileManager.VERSION);
                    IReporter iReporter3 = this.reporter;
                    if (iReporter3 != null) {
                        iReporter3.onError(O.C("recordAllExecutedMethodsJavaLock error: ", Log.getStackTraceString(th)));
                    }
                    this.lock.unlock();
                    this.inRecord.set(false);
                    return "";
                } finally {
                    this.lock.unlock();
                }
            }
        }
        this.lock.lock();
        this.lock.unlock();
        IReporter iReporter4 = this.reporter;
        if (iReporter4 != null) {
            iReporter4.onInfo("recordAllExecutedMethods success");
        }
        String str = this.cachePath;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean whenRecordAvailableJavaLock(RecordCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.lock.lock();
        try {
            String str = this.cachePath;
            if (str == null) {
                str = "";
            }
            callback.whenRecordAvailable(str);
            this.lock.unlock();
            return true;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.method_discover.MethodDiscover", "whenRecordAvailableJavaLock", "java/lang/Throwable", ProfileManager.VERSION);
                IReporter iReporter = this.reporter;
                if (iReporter != null) {
                    iReporter.onError(O.C("whenRecordAvailableJavaLock error: ", Log.getStackTraceString(th)));
                }
                this.lock.unlock();
                return false;
            } catch (Throwable th2) {
                this.lock.unlock();
                throw th2;
            }
        }
    }

    public final boolean init(C1259720imF params) {
        String str;
        String str2;
        IReporter iReporter;
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = params.LIZJ;
        if (context == null || (str = params.LIZIZ) == null || (str2 = params.LIZLLL) == null || (iReporter = params.LIZ) == null) {
            return false;
        }
        this.reporter = iReporter;
        this.cachePath = str2;
        C698802hL.LIZ();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.assets.open(offsetFileName)");
            Map<String, Integer> mapLIZ = C0HQ4.LIZ(inputStreamOpen);
            Integer num = (Integer) ((HashMap) mapLIZ).get("total");
            if (num == null) {
                return false;
            }
            int iIntValue = num.intValue();
            File parentFile = new File(str2).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            Stub1 stub1 = new Stub1();
            Stub2 stub2 = new Stub2();
            stub1.m1();
            stub2.m1();
            String str3 = context.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(str3, "context.applicationInfo.sourceDir");
            return initNative(mapLIZ, str2, iIntValue, str3, getClassTableAddress(), iReporter, params.LJ, params.LJFF, params.LJI, params.LJII);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.method_discover.MethodDiscover", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
